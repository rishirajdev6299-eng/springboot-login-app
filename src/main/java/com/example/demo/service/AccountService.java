package com.example.demo.service;
import java.util.List;
import com.example.demo.entity.TransactionHistory;
import com.example.demo.entity.Account;

public interface AccountService {
	public Account createAccounts(Account account);
	//Account getAccounts(Integer id);

	List<Account> searchAccount(
	        Integer accountNo,
	        String name,
	        String accountType
	);

	void deleteAccount(Integer id);

	Account updateAccount(
	        Integer id,
	        Account account
	);
	
	Account creditAmount(
	        Integer id,
	        Double amount
	);

	Account debitAmount(
	        Integer id,
	        Double amount
	);
	
	Account checkBalance(int accountNo);
	
	List<TransactionHistory> getHistory(int accountNo);
}
