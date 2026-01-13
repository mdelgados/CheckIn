package com.example.log_service.consumer;

import com.example.log_service.model.LogEntity;
import com.example.log_service.repository.LogRepository;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import java.util.Map;
import java.time.LocalDateTime;

@Component
public class LogConsumer {

    @Autowired
    private LogRepository logRepository;

    @RabbitListener(queues = "login_logs_queue")
    public void receber(Map<String, Object> dados) {
        LogEntity log = new LogEntity();
        log.setMensagem((String) dados.get("mensagem"));
        log.setNome((String) dados.get("nome"));
        log.setSobrenome((String) dados.get("sobrenome"));
        log.setCpf((String) dados.get("cpf"));
        log.setDataHora(LocalDateTime.now()); // Registra o momento exato do log

        logRepository.save(log);
        
        System.out.println(">>> LOG SALVO NO BANCO PARA O CPF: " + log.getCpf());
    }
}