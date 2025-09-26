package br.com.apidemensagens.apidemensagens.Email.Service;

import br.com.apidemensagens.apidemensagens.Email.Model.EmailRecord;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {
    private final JavaMailSender mailSender; // Chama o ma

    public EmailService(JavaMailSender mailSender){
        this.mailSender = mailSender;
    }

    public ResponseEntity<?> SendEmai(EmailRecord email){
       var message = new SimpleMailMessage(); //Mota a mensagem apartir do record
       message.setFrom("pedropeixotovz@gmail.com"); //Coloca para quem envia a mensagem
       message.setSubject(email.subject()); //
       message.setTo(email.to()); // Mensagem para quem
       message.setText(email.body()); //Seta o corpo do texto

       mailSender.send(message); //Monta a mensagem
        return ResponseEntity.status(HttpStatus.OK).body("Mail send!");
    }
}
