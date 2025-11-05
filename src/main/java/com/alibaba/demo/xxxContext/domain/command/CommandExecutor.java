package com.alibaba.demo.xxxContext.domain.command;

import com.alibaba.demo.xxxContext.domain.action.CommandHandler;
import com.alibaba.demo.xxxContext.domain.customer.CustomerAggregation;

public interface CommandExecutor<T> {

    T getView();

    void apply(CommandResult commandResult);

    default void execute(Command<T> command) {
        T view = getView();
        CommandHandler<T> handler = command.getHandler();
        CommandResult commandResult = handler.onCommand(view, command);
        apply(commandResult);
        doRecord(command, commandResult);
    }

    default void doRecord(Command<T> command, CommandResult commandResult) {
        //.....
        System.out.println("record command:" + command);
        System.out.println("record commandResult:" + commandResult);
    }

}
