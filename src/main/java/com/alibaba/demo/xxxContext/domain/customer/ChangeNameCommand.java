package com.alibaba.demo.xxxContext.domain.customer;

import com.alibaba.demo.xxxContext.domain.action.CommandHandler;

public class ChangeNameCommand implements CustomerCommand {

    private String newName;

    public String getNewName() {
        return newName;
    }

    public void setNewName(String newName) {
        this.newName = newName;
    }

    @Override
    public CommandHandler<CustomerAggregation> getHandler() {
        return ChangeNameCommandHandler.getINSTANCE();
    }


    @Override
    public String toString() {
        return "ChangeNameCommand{" +
                "newName='" + newName + '\'' +
                '}';
    }
}
