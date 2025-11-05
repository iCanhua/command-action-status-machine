package com.alibaba.demo.xxxContext.domain.customer;

import com.alibaba.demo.xxxContext.domain.command.Command;
import com.alibaba.demo.xxxContext.domain.command.CommandExecutor;
import com.alibaba.demo.xxxContext.domain.command.CommandResult;

/**
 * 一般不用Aggregation结尾，这里侧重一下
 */
public class CustomerAggregation implements CommandExecutor<CustomerAggregation> {

    private String customerName;

    public String getCustomerName() {
        return customerName;
    }

    @Override
    public CustomerAggregation getView() {
        return new CustomerAggregation();
    }

    @Override
    public void apply(CommandResult commandResult) {
        if (commandResult instanceof ChangeNameCommandResult changeNameCommandResult) {
            customerName = changeNameCommandResult.customerName;
        }
    }

    private CustomerAggregation copyOne() {
        CustomerAggregation customerAggregationCopy = new CustomerAggregation();
        customerAggregationCopy.customerName = customerName;
        return customerAggregationCopy;
    }
}
