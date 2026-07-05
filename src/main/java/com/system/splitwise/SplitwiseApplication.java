package com.system.splitwise;

import com.system.splitwise.entities.Expense;
import com.system.splitwise.entities.Group;
import com.system.splitwise.entities.User;
import com.system.splitwise.enums.Currency;
import com.system.splitwise.enums.SplitType;
import com.system.splitwise.services.BalanceManager;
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
        var context = SpringApplication.run(SplitwiseApplication.class, args);
        log.info("Splitwise Application started successfully.");

        UserManager userManager = context.getBean(UserManager.class);
        GroupManager groupManager = context.getBean(GroupManager.class);
        ExpenseManager expenseManager = context.getBean(ExpenseManager.class);
        BalanceManager balanceManager = context.getBean(BalanceManager.class);

        User hitesh = new User("Hitesh", "hitesh@example.com", "98989898");
        User buddhi = new User("Buddhi", "buddhi@example.com", "98989898");
        User hari = new User("Hari", "hari@example.com", "98989898");
        User giri = new User("Giri", "giri@example.com", "98989898");
        User geet = new User("Geet", "geet@example.com", "98989898");

        userManager.addUser(hitesh);
        userManager.addUser(buddhi);
        userManager.addUser(hari);
        userManager.addUser(giri);
        userManager.addUser(geet);

        List<String> memberIds = List.of(
                hitesh.getUserId(),
                buddhi.getUserId(),
                hari.getUserId(),
                giri.getUserId(),
                geet.getUserId()
        );

        Group group = new Group("Friends Group", memberIds, balanceManager);
        groupManager.addGroup(group);

        // Test 1: EQUAL Split
        log.info("\n\n========== TEST 1: EQUAL SPLIT ==========");
        Expense equalExpense = new Expense("Food Order", 1000.0, hitesh.getUserId(), memberIds, Currency.INR, SplitType.EQUAL);
        expenseManager.addExpense(equalExpense, group.getGroupId());
        group.addExpense(equalExpense);
        displayExpenseDetails(equalExpense, "EQUAL Split (1000 ÷ 5 = 200 each)");

        // Test 2: PERCENT Split
        log.info("\n\n========== TEST 2: PERCENT SPLIT ==========");
        double[] percentages = {10, 20, 30, 20, 20};
        Expense percentExpense = new Expense("Party Expenses", 1000.0, buddhi.getUserId(), memberIds, Currency.INR, SplitType.PERCENT, percentages);
        expenseManager.addExpense(percentExpense, group.getGroupId());
        group.addExpense(percentExpense);
        displayExpenseDetails(percentExpense, "PERCENT Split (10%, 20%, 30%, 20%, 20%)");

        // Test 3: EXACT Split
        log.info("\n\n========== TEST 3: EXACT SPLIT ==========");
        double[] exactAmounts = {100, 150, 250, 200, 300};
        Expense exactExpense = new Expense("Trip Cost", 1000.0, hari.getUserId(), memberIds, Currency.INR, SplitType.EXACT, exactAmounts);
        expenseManager.addExpense(exactExpense, group.getGroupId());
        group.addExpense(exactExpense);
        displayExpenseDetails(exactExpense, "EXACT Split (100, 150, 250, 200, 300)");

        // Overall Balance Summary
        log.info("\n\n========== OVERALL BALANCE SUMMARY ==========");
        for(String userId : group.getMembers()) {
            User user = userManager.getUser(userId);
            double totalOwes = group.getTotalBalanceForUser(userId);
            log.info("User: {} | Total Owes: {}", user.getName(), totalOwes);
        }
    }

    private static void displayExpenseDetails(Expense expense, String title) {
        log.info(title);
        log.info("Expense: {} | Amount: {} | Paid By: {}", 
            expense.getExpenseName(), expense.getAmount(), expense.getPaidBy());
        log.info("Participant Breakdown:");
        expense.getParticipants().forEach((userId, amount) ->
            log.info("  User {} owes: {}", userId, amount)
        );
    }

}

