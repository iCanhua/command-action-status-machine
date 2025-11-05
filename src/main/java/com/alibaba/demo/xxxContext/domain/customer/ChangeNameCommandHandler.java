package com.alibaba.demo.xxxContext.domain.customer;

import com.alibaba.demo.xxxContext.domain.action.CommandHandler;
import com.alibaba.demo.xxxContext.domain.command.Command;
import com.alibaba.demo.xxxContext.domain.command.CommandResult;

public class ChangeNameCommandHandler implements CommandHandler<CustomerAggregation> {

    private ChangeNameCommandHandler() {
    }


    private static final ChangeNameCommandHandler INSTANCE = new ChangeNameCommandHandler();

    public static ChangeNameCommandHandler getINSTANCE() {
        return INSTANCE;
    }

    @Override
    public CommandResult onCommand(CustomerAggregation view, Command<CustomerAggregation> command) {
        if (!(command instanceof ChangeNameCommand changeNameCommand)) {
            return null;
        }
        if (view.getCustomerName() == null) {
            ChangeNameCommandResult changeNameCommandResult = new ChangeNameCommandResult();
            changeNameCommandResult.setCustomerName(changeNameCommand.getNewName());
            return changeNameCommandResult;
        }
        return null;
    }

}
