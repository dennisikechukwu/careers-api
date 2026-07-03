package winich_careers_api.com.winichfarms.careers.email;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.multipart.MultipartFile;
import winich_careers_api.com.winichfarms.careers.application.dto.ApplicationRequest;
import winich_careers_api.com.winichfarms.careers.email.dto.ResendEmailRequest;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;

@Service
@RequiredArgsConstructor
public class EmailService {

    private final RestClient resendClient;

    @Value("${resend.careers-email}")
    private String careersEmail;

    // Sends a confirmation email to the candidate acknowledging receipt of their application
    public void sendCandidateConfirmation(ApplicationRequest request) {
        String subject = "Application Received: " + request.getRole() + " - Winich Farms";

        String html = """
                <!DOCTYPE html>
                <html>
                <head><meta charset="UTF-8"></head>
                <body style="margin:0; padding:0; background-color:#f4f4f4; font-family: Arial, sans-serif;">
                  <table width="100%%" cellpadding="0" cellspacing="0" style="background-color:#f4f4f4; padding: 40px 0;">
                    <tr>
                      <td align="center">
                        <table width="600" cellpadding="0" cellspacing="0" style="background-color:#ffffff; border-radius:8px; overflow:hidden; box-shadow: 0 2px 8px rgba(0,0,0,0.08);">

                          <!-- Header -->
                          <tr>
                            <td style="background-color:#1a3c1e; padding: 32px 40px; text-align:center;">
                              <h1 style="color:#ffffff; margin:0; font-size:22px; letter-spacing:1px;">WINICH FARMS</h1>
                              <p style="color:#7db87f; margin: 6px 0 0 0; font-size:13px; letter-spacing:2px;">CAREERS PORTAL</p>
                            </td>
                          </tr>

                          <!-- Body -->
                          <tr>
                            <td style="padding: 40px;">
                              <h2 style="color:#1a3c1e; font-size:20px; margin: 0 0 16px 0;">Application Received</h2>
                              <p style="color:#444; font-size:15px; line-height:1.6; margin: 0 0 16px 0;">Dear <strong>%s %s</strong>,</p>
                              <p style="color:#444; font-size:15px; line-height:1.6; margin: 0 0 16px 0;">
                                Thank you for applying for the <strong style="color:#1a3c1e;">%s</strong> position at Winich Farms.
                              </p>
                              <p style="color:#444; font-size:15px; line-height:1.6; margin: 0 0 24px 0;">
                                We have successfully received your application and CV. Our recruitment team will carefully
                                review your profile and reach out to you if your qualifications align with our requirements.
                              </p>

                              <!-- Divider -->
                              <hr style="border:none; border-top:1px solid #e8e8e8; margin: 24px 0;">

                              <p style="color:#888; font-size:13px; line-height:1.6; margin:0;">
                                If you have any questions, feel free to reach out to us at
                                <a href="mailto:careers@winichfarms.com" style="color:#2c7a30;">careers@winichfarms.com</a>.
                              </p>
                            </td>
                          </tr>

                          <!-- Footer -->
                          <tr>
                            <td style="background-color:#f9f9f9; padding: 24px 40px; border-top: 1px solid #e8e8e8; text-align:center;">
                              <p style="color:#aaa; font-size:12px; margin:0;">
                                &copy; 2025 Winich Farms Limited. All rights reserved.
                              </p>
                              <p style="color:#aaa; font-size:12px; margin: 4px 0 0 0;">Lagos, Nigeria</p>
                            </td>
                          </tr>

                        </table>
                      </td>
                    </tr>
                  </table>
                </body>
                </html>
                """.formatted(request.getFirstName(), request.getLastName(), request.getRole());

        ResendEmailRequest email = ResendEmailRequest.builder()
                .from("Winich Farms Careers <onboarding@resend.dev>")
                .to(List.of(request.getEmail()))
                .subject(subject)
                .html(html)
                .build();

        dispatch(email);
    }

    // Sends the applicant's details and file attachments to the recruiting team inbox
    public void sendRecruitingTeamNotification(ApplicationRequest request) throws IOException {
        String candidateName = request.getFirstName() + " " + request.getLastName();
        String subject = "New Application: " + request.getRole() + " — " + candidateName;

        String html = """
                <!DOCTYPE html>
                <html>
                <head><meta charset="UTF-8"></head>
                <body style="margin:0; padding:0; background-color:#f4f4f4; font-family: Arial, sans-serif;">
                  <table width="100%%" cellpadding="0" cellspacing="0" style="background-color:#f4f4f4; padding: 40px 0;">
                    <tr>
                      <td align="center">
                        <table width="600" cellpadding="0" cellspacing="0" style="background-color:#ffffff; border-radius:8px; overflow:hidden; box-shadow: 0 2px 8px rgba(0,0,0,0.08);">

                          <!-- Header -->
                          <tr>
                            <td style="background-color:#1a3c1e; padding: 32px 40px; text-align:center;">
                              <h1 style="color:#ffffff; margin:0; font-size:22px; letter-spacing:1px;">WINICH FARMS</h1>
                              <p style="color:#7db87f; margin: 6px 0 0 0; font-size:13px; letter-spacing:2px;">NEW JOB APPLICATION</p>
                            </td>
                          </tr>

                          <!-- Alert Banner -->
                          <tr>
                            <td style="background-color:#eaf4eb; padding: 16px 40px; border-left: 4px solid #2c7a30;">
                              <p style="margin:0; color:#1a3c1e; font-size:14px;">
                                A new application has been submitted via the Winich Farms careers portal.
                              </p>
                            </td>
                          </tr>

                          <!-- Applicant Details -->
                          <tr>
                            <td style="padding: 40px;">
                              <h2 style="color:#1a3c1e; font-size:16px; margin: 0 0 20px 0; text-transform:uppercase; letter-spacing:1px;">Applicant Details</h2>
                              <table width="100%%" cellpadding="0" cellspacing="0" style="border-collapse:collapse; font-size:14px;">
                                <tr>
                                  <td style="padding: 12px 16px; background-color:#f9f9f9; font-weight:bold; color:#555; width:160px; border-bottom:1px solid #eee;">Full Name</td>
                                  <td style="padding: 12px 16px; background-color:#f9f9f9; color:#222; border-bottom:1px solid #eee;">%s</td>
                                </tr>
                                <tr>
                                  <td style="padding: 12px 16px; font-weight:bold; color:#555; border-bottom:1px solid #eee;">Email</td>
                                  <td style="padding: 12px 16px; color:#222; border-bottom:1px solid #eee;">
                                    <a href="mailto:%s" style="color:#2c7a30; text-decoration:none;">%s</a>
                                  </td>
                                </tr>
                                <tr>
                                  <td style="padding: 12px 16px; background-color:#f9f9f9; font-weight:bold; color:#555; border-bottom:1px solid #eee;">Phone</td>
                                  <td style="padding: 12px 16px; background-color:#f9f9f9; color:#222; border-bottom:1px solid #eee;">%s</td>
                                </tr>
                                <tr>
                                  <td style="padding: 12px 16px; font-weight:bold; color:#555;">Role Applied For</td>
                                  <td style="padding: 12px 16px; color:#222;">
                                    <span style="background-color:#eaf4eb; color:#1a3c1e; padding: 3px 10px; border-radius:12px; font-size:13px; font-weight:bold;">%s</span>
                                  </td>
                                </tr>
                              </table>

                              <hr style="border:none; border-top:1px solid #e8e8e8; margin: 28px 0;">

                              <p style="color:#888; font-size:13px; margin:0; line-height:1.6;">
                                Please find the applicant's CV and cover letter attached to this email.
                              </p>
                            </td>
                          </tr>

                          <!-- Footer -->
                          <tr>
                            <td style="background-color:#f9f9f9; padding: 24px 40px; border-top: 1px solid #e8e8e8; text-align:center;">
                              <p style="color:#aaa; font-size:12px; margin:0;">&copy; 2025 Winich Farms Limited. All rights reserved.</p>
                              <p style="color:#aaa; font-size:12px; margin: 4px 0 0 0;">Lagos, Nigeria</p>
                            </td>
                          </tr>

                        </table>
                      </td>
                    </tr>
                  </table>
                </body>
                </html>
                """.formatted(candidateName, request.getEmail(), request.getEmail(), request.getPhone(), request.getRole());

        // Build attachments list — cover letter is optional
        List<ResendEmailRequest.Attachment> attachments = new ArrayList<>();
        attachments.add(ResendEmailRequest.Attachment.builder()
                .content(toBase64(request.getCv()))
                .filename("CV_" + candidateName.replace(" ", "_") + ".pdf")
                .build());

        if (request.getCoverLetter() != null && !request.getCoverLetter().isEmpty()) {
            attachments.add(ResendEmailRequest.Attachment.builder()
                    .content(toBase64(request.getCoverLetter()))
                    .filename("CoverLetter_" + candidateName.replace(" ", "_") + ".pdf")
                    .build());
        }

        ResendEmailRequest email = ResendEmailRequest.builder()
                .from("Careers Portal <onboarding@resend.dev>")
                .to(List.of(careersEmail))
                .subject(subject)
                .html(html)
                .attachments(attachments)
                .build();

        dispatch(email);
    }

    // Converts a multipart file's bytes to a Base64 string for email attachment
    private String toBase64(MultipartFile file) throws IOException {
        return Base64.getEncoder().encodeToString(file.getBytes());
    }

    // Posts the email payload to the Resend API
    private void dispatch(ResendEmailRequest emailRequest) {
        resendClient.post()
                .uri("/emails")
                .body(emailRequest)
                .retrieve()
                .toBodilessEntity();
    }
}
