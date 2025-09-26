package br.com.apidemensagens.apidemensagens.Email.Controller;

import br.com.apidemensagens.apidemensagens.Email.Model.EmailRecord;
import br.com.apidemensagens.apidemensagens.Email.Service.EmailService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/email")
public class EmailController {
    private final EmailService service;

    public EmailController(EmailService service){
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<?> sendingEmail(@RequestBody EmailRecord record){
        return ResponseEntity.ok(service.SendEmai(record));
    }
}
