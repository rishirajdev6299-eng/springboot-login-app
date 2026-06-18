package com.example.demo.serviceimpl;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.criteria.Predicate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Account;
import com.example.demo.entity.TransactionHistory;
import com.example.demo.repository.AccountRepository;
import com.example.demo.service.AccountService;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import com.example.demo.entity.TransactionHistory;
import com.example.demo.repository.TransactionRepository;

import java.time.LocalDate;
import java.time.LocalTime;

@Service
public class AccountServiceImpl implements AccountService {
	
	 @Autowired
	 AccountRepository repo;
	
	 @Autowired
	 TransactionRepository transactionRepo;
	 
	 @Override
	 public Account createAccounts(Account account) {
		 
		// TODO Auto-generated method stub
		 Account existingAccount =
		            repo.findByAccountNo(
		                    account.getAccountNo()
		            );

		    // IF ACCOUNT EXISTS
		    if(existingAccount != null){

		        return null;

		    }

		    // DEFAULT BALANCE
		    if(account.getBalance() == null){

		        account.setBalance(0.0);

		    }
		 
		Account acc = repo.save(account);
		return acc;
	 }

	// @Override
	 //public Account getAccounts(Integer id) {
		// Account accs = repo.findById(id).get();
		 // return accs;
	// }
	 
	//@Override
	// public Account getByAccountNo(Integer accountNo) {
		// Account csss = repo.findByAccountNo(accountNo);
		 //return csss;
	// }
	 @PersistenceContext
	    private EntityManager entityManager;
	 
	 @Override
	 public List<Account> searchAccount(

	         Integer accountNo,
	         String name,
	         String accountType
	 ) {

	     CriteriaBuilder cb =
	             entityManager.getCriteriaBuilder();

	     CriteriaQuery<Account> cq =
	             cb.createQuery(Account.class);

	     Root<Account> root =
	             cq.from(Account.class);

	     List<Predicate> predicates = new ArrayList<>();

	     // ACCOUNT NUMBER
	     if(accountNo != null) {

	         predicates.add(

	             cb.equal(
	                 root.get("accountNo"),
	                 accountNo
	             )

	         );
	     }

	     // NAME
	     if(name != null && !name.isEmpty()) {

	         predicates.add(

	             cb.like(

	                 cb.lower(root.get("name")),

	                 "%" + name.toLowerCase() + "%"

	             )

	         );
	     }

	     // ACCOUNT TYPE
	     if(accountType != null && !accountType.isEmpty()) {

	         predicates.add(

	             cb.like(

	                 cb.lower(root.get("accountType")),

	                 "%" + accountType.toLowerCase() + "%"

	             )

	         );
	     }

	     cq.select(root)
	       .where(
	           cb.and(
	               predicates.toArray(new Predicate[0])
	           )
	       );

	     return entityManager
	             .createQuery(cq)
	             .getResultList();
	 }
	 
	 @Override
	 public void deleteAccount(Integer id) {

	     Account acc =
	             repo.findById(id).orElse(null);

	     if(acc != null){

	         repo.delete(acc);

	     }
	 }
	 
	 @Override
	 public Account updateAccount(

	         Integer id,
	         Account account
	 ) {

	     Account oldAccount =
	             repo.findById(id).orElse(null);

	     if(oldAccount != null){

	         oldAccount.setName(account.getName());

	         oldAccount.setEmail(account.getEmail());

	         oldAccount.setAccountType(account.getAccountType());

	         oldAccount.setPhone(account.getPhone());

	         oldAccount.setAddress(account.getAddress());

	         return repo.save(oldAccount);
	     }

	     return null;
	 }
	 
	 @Override
	 public Account creditAmount(

	         Integer id,
	         Double amount
	 ) {

	     Account acc =
	             repo.findById(id).orElse(null);

	     if(acc != null){

	         acc.setBalance(

	             acc.getBalance() + amount

	         );

	          repo.save(acc);
	         
	          TransactionHistory history =
	        	        new TransactionHistory();

	        	history.setAccountNo(
	        	        acc.getAccountNo()
	        	);

	        	history.setType("CREDIT");

	        	history.setAmount(amount);

	        	history.setDate(LocalDate.now());

	        	history.setTime(LocalTime.now());

	        	transactionRepo.save(history);
	        	
	        	return acc;
	         
	     }

	     return null;
	 }
	 
	 @Override
	 public Account debitAmount(

	         Integer id,
	         Double amount
	 ) {

	     Account acc =
	             repo.findById(id).orElse(null);

	     if(acc != null){

	         // CHECK BALANCE
	         if(acc.getBalance() >= amount){

	             acc.setBalance(

	                 acc.getBalance() - amount

	             );

	              repo.save(acc);
	              
	              TransactionHistory history =
	            	        new TransactionHistory();

	            	history.setAccountNo(
	            	        acc.getAccountNo()
	            	);

	            	history.setType("DEBIT");

	            	history.setAmount(amount);

	            	history.setDate(LocalDate.now());

	            	history.setTime(LocalTime.now());

	            	transactionRepo.save(history);
	            	
	            	return acc;
	         }
	     }

	     return null;
	 }
	 
	 @Override
	 public Account checkBalance(int accountNo) {

	     Account acc =
	             repo.findByAccountNo(accountNo);
	     
	     return acc;
	 }
	    
	 @Override
	 public List<TransactionHistory> getHistory(int accountNo) {

	     return transactionRepo.findByAccountNo(accountNo);

	 }
	 
}
