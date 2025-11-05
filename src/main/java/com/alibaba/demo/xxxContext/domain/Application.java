package com.alibaba.demo.xxxContext.domain;

import com.alibaba.demo.xxxContext.domain.customer.ChangeNameCommand;
import com.alibaba.demo.xxxContext.domain.customer.CustomerAggregation;

public class Application {

    public static void main(String[] args) {
        CustomerAggregation aggregation = new CustomerAggregation();
        ChangeNameCommand changeNameCommand = new ChangeNameCommand();
        changeNameCommand.setNewName("Ethan");
        aggregation.execute(changeNameCommand);
        System.out.println("after command:" + aggregation.getCustomerName());
    }
}
