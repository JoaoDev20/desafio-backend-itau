package desafio.itau_banco.springboot.controller;

import desafio.itau_banco.springboot.dto.StatisticsResponse;
import desafio.itau_banco.springboot.service.TransactionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.DoubleSummaryStatistics;

@RestController
@RequestMapping("/estatistica")
public class StatisticsController {
   private final TransactionService transactionService;

   public StatisticsController(TransactionService transactionService){
         this.transactionService = new TransactionService();
   }

   @GetMapping
    public ResponseEntity<StatisticsResponse> getStatistics(){
       DoubleSummaryStatistics stats = transactionService.getStatistics();
       return ResponseEntity.ok(new StatisticsResponse(stats));
   }
}
