package com.alibaba.demo.xxxContext.domain.customer;

import com.alibaba.demo.xxxContext.domain.command.CommandResult;

public class ChangeNameCommandResult implements CommandResult {

    String customerName;

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    @Override
    public String toString() {
        return "ChangeNameCommandResult{" +
                "customerName='" + customerName + '\'' +
                '}';
    }
}
