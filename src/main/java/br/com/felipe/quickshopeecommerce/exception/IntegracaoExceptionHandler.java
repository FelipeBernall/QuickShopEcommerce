package br.com.felipe.quickshopeecommerce.exception;

import feign.FeignException;
import feign.RetryableException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;

import java.net.SocketTimeoutException;

@RestControllerAdvice
public class IntegracaoExceptionHandler {

    private static final Logger log =
            LoggerFactory.getLogger(IntegracaoExceptionHandler.class);

    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<ProblemDetail> tratarErroAplicacao(
            ResponseStatusException ex) {

        ProblemDetail problema = ProblemDetail.forStatusAndDetail(
                ex.getStatusCode(),
                ex.getReason() == null ? "Erro na requisicao" : ex.getReason()
        );

        return ResponseEntity.status(ex.getStatusCode()).body(problema);
    }

    @ExceptionHandler(RetryableException.class)
    public ResponseEntity<ProblemDetail> tratarFalhaConexao(
            RetryableException ex) {

        boolean timeout = ex.getCause() instanceof SocketTimeoutException;

        HttpStatus status = timeout
                ? HttpStatus.GATEWAY_TIMEOUT
                : HttpStatus.SERVICE_UNAVAILABLE;

        String mensagem = timeout
                ? "Tempo de resposta da API externa excedido"
                : "Nao foi possivel conectar a API externa";

        return criarResposta(status, mensagem);
    }

    @ExceptionHandler(FeignException.class)
    public ResponseEntity<ProblemDetail> tratarErroExterno(
            FeignException ex
    ) {
        log.error(
                "Falha no Feign: tipo={}, status={}",
                ex.getClass().getSimpleName(),
                ex.status(),
                ex
        );

        return criarResposta(
                HttpStatus.BAD_GATEWAY,
                "Falha ao consultar a API externa"
        );
    }

    private ResponseEntity<ProblemDetail> criarResposta(
            HttpStatus status,
            String mensagem) {

        ProblemDetail problema =
                ProblemDetail.forStatusAndDetail(status, mensagem);

        problema.setTitle("Erro de integracao");

        return ResponseEntity.status(status).body(problema);
    }
}