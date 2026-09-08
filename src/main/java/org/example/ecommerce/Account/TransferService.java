package org.example.ecommerce.Account;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
@Transactional
public class TransferService {

    public List<Account> getAllAccounts(){
        return accountRepositoryOld.findAllAccounts();
    }
    private final AccountRepositoryOld accountRepositoryOld;

    public TransferService(AccountRepositoryOld accountRepositoryOld) {
        this.accountRepositoryOld = accountRepositoryOld;
    }

    @Transactional
    public void transferMoney(long idSender,
                         long idReceiver,
                         BigDecimal amount) {
        Account sender =
                accountRepositoryOld.findAccountByID(idSender);
        Account receiver =
                accountRepositoryOld.findAccountByID(idReceiver);

        BigDecimal senderNewAmount =
                sender.getAmount().subtract(amount);
        BigDecimal receiverNewAmount =
                receiver.getAmount().add(amount);

        accountRepositoryOld.changeAmount(idSender, senderNewAmount);
        accountRepositoryOld.changeAmount(idReceiver, receiverNewAmount);
        
    }
}
