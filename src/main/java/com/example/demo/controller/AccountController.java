package com.example.demo.controller;
import com.example.demo.entity.TransactionHistory;
import java.util.List;
import com.example.demo.entity.Account;
import com.example.demo.entity.TransactionHistory;
import com.example.demo.service.AccountService;
import com.example.demo.repository.AccountRepository;
import com.example.demo.repository.TransactionRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RequestParam;
import java.io.ByteArrayOutputStream;

import com.itextpdf.text.*;
import com.itextpdf.text.pdf.*;

import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
@RestController
@CrossOrigin(origins = "http://localhost:4200")
@RequestMapping("/api")
public class AccountController {
	
	    @Autowired
	    AccountService accountService;

	    @Autowired
	    AccountRepository repo;

	    @Autowired
	    TransactionRepository transactionRepo;
	    
	    /* INSERT */

	    @PostMapping("/save")
	    public Object saveData(@RequestBody Account accounts){
	    	Account account = accountService.createAccounts(accounts);
	    	
	    	 if(account == null){

	    	        return  "Account Already Exists";

	    	    }
	    	return account;
	    }

	    /* SEARCH */

	   // @GetMapping("/search/{id}")
	    //public Account searchData(@PathVariable(value="id") Integer identity){
	    	//Account accs = accountService.getAccounts(  identity );
	    	//return accs;
	        //return repo.findById(id).orElse(null);
	    //}
	    
	    //@GetMapping("/search/{accountNo}")
	  // public Account searchByAccountNo(@PathVariable Integer accountNo) {
	    //	Account csss = accountService.getByAccountNo(accountNo);
	    	//return csss;n
	   // }
	    @GetMapping("/search")
	    public List<Account> searchAccount(

	            @RequestParam(required = false) Integer accountNo,

	            @RequestParam(required = false) String name,

	            @RequestParam(required = false) String accountType
	    ) {

	        return accountService.searchAccount(
	                accountNo,
	                name,
	                accountType
	        );
	    } 
	    
	    @DeleteMapping("/delete/{id}")
	    public String deleteAccount(
	            @PathVariable Integer id){

	        accountService.deleteAccount(id);

	        return "Account Deleted Successfully";
	    } 
	    
	    @PutMapping("/update/{id}")
	    public Account updateAccount(

	            @PathVariable Integer id,

	            @RequestBody Account account
	    ){

	        return accountService.updateAccount(
	                id,
	                account
	        );
	    }
	    
	    @PutMapping("/credit/{id}/{amount}")
	    public Account creditAmount(

	            @PathVariable Integer id,

	            @PathVariable double amount
	    ){

	        return accountService.creditAmount(id, amount);
	    }
	    
	    @PutMapping("/debit/{id}/{amount}")
	    public Account debitAmount(

	            @PathVariable Integer id,

	            @PathVariable double amount
	    ){

	        return accountService.debitAmount(id, amount);
	    }
	    
	    @GetMapping("/balance/{accountNo}")
	    public Account checkBalance(
	            @PathVariable int accountNo){

	        return accountService.checkBalance(accountNo);
	    }
	    
	    @GetMapping("/history/{accountNo}")
	    public List<TransactionHistory> getHistory(
	            @PathVariable int accountNo){

	        return accountService.getHistory(accountNo);

	    }
	    
	    @GetMapping("/statement/{accountNo}")
	    public ResponseEntity<byte[]> downloadStatement(
	            @PathVariable int accountNo
	    ) {

	        try {

	            // ACCOUNT
	            Account acc =
	                    repo.findByAccountNo(accountNo);

	            // HISTORY
	            List<TransactionHistory> history =
	                    transactionRepo.findByAccountNo(accountNo);

	            ByteArrayOutputStream out =
	                    new ByteArrayOutputStream();

	            Document document =
	                    new Document();

	            PdfWriter.getInstance(document, out);

	            document.open();

	            // TITLE
	            Font font =
	                    FontFactory.getFont(
	                            FontFactory.HELVETICA_BOLD,
	                            18
	                    );

	            Paragraph title =
	                    new Paragraph(
	                            "SBANK ACCOUNT STATEMENT",
	                            font
	                    );

	            title.setAlignment(Element.ALIGN_CENTER);

	            document.add(title);

	            document.add(new Paragraph(" "));

	            // ACCOUNT DETAILS
	            document.add(
	                    new Paragraph(
	                            "Name : " + acc.getName()
	                    )
	            );

	            document.add(
	                    new Paragraph(
	                            "Account Number : "
	                                    + acc.getAccountNo()
	                    )
	            );

	            document.add(
	                    new Paragraph(
	                            "Balance : ₹ "
	                                    + acc.getBalance()
	                    )
	            );

	            document.add(new Paragraph(" "));

	            // TABLE
	            PdfPTable table =
	                    new PdfPTable(4);

	            table.addCell("Type");

	            table.addCell("Amount");

	            table.addCell("Date");

	            table.addCell("Time");

	            // LOOP HISTORY
	            for(TransactionHistory h : history){

	                table.addCell(h.getType());

	                table.addCell(
	                        String.valueOf(h.getAmount())
	                );

	                table.addCell(
	                        String.valueOf(h.getDate())
	                );

	                table.addCell(
	                        String.valueOf(h.getTime())
	                );
	            }

	            document.add(table);

	            document.close();

	            return ResponseEntity.ok()

	                    .header(
	                            HttpHeaders.CONTENT_DISPOSITION,
	                            "attachment; filename=statement.pdf"
	                    )

	                    .contentType(
	                            MediaType.APPLICATION_PDF
	                    )

	                    .body(out.toByteArray());

	        }

	        catch (Exception e){

	            e.printStackTrace();

	            return ResponseEntity.internalServerError()
	                    .build();
	        }
	    }
	    
}
