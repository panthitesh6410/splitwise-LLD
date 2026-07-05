package com.system.splitwise;

import com.system.splitwise.entities.Expense;
import com.system.splitwise.entities.Group;
import com.system.splitwise.entities.User;
import com.system.splitwise.enums.Currency;
import com.system.splitwise.enums.SplitType;
import com.system.splitwise.services.ExpenseManager;
import com.system.splitwise.services.GroupManager;
import com.system.splitwise.services.UserManager;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.List;
import java.util.Map;

@Slf4j
@SpringBootApplication
public class SplitwiseApplication {

    public static void main(String[] args) {
        SpringApplication.run(SplitwiseApplication.class, args);
        log.info("Splitwise Application started successfully.");


        User hitesh = new User("Hitesh", "hitesh@example.com", "98989898");
        User buddhi = new User("Buddhi", "buddhi@example.com", "98989898");
        User hari = new User("Hari", "hari@example.com", "98989898");
        User giri = new User("Giri", "giri@example.com", "98989898");
        User geet = new User("Geet", "geet@example.com", "98989898");

        UserManager userManager = new UserManager();
        userManager.addUser(hitesh);
        userManager.addUser(buddhi);
        userManager.addUser(hari);
        userManager.addUser(giri);
        userManager.addUser(geet);


        Group group = new Group("Friends Group", List.of(
                hitesh.getUserId(),
                buddhi.getUserId(),
                hari.getUserId(),
                giri.getUserId(),
                geet.getUserId()
        ));

        GroupManager groupManager = new GroupManager();
        groupManager.addGroup(group);

        Expense foodOrder = new Expense("Food Order", 1000.0, hitesh.getUserId(), List.of(
                hitesh.getUserId(),
                buddhi.getUserId(),
                hari.getUserId(),
                giri.getUserId(),
                geet.getUserId()
        ), Currency.INR, SplitType.EQUAL);

        ExpenseManager expenseManager = new ExpenseManager();
        expenseManager.addExpense(foodOrder, group.getGroupId());



        // show for all participants how much they owe in group to whom overall (BalanceManager):


        // settle for one user and check its total balance

        // show balance sheet of this expense

        // check how much


    }

}
