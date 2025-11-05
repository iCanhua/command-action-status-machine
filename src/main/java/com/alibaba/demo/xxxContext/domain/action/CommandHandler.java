package com.alibaba.demo.xxxContext.domain.action;

import com.alibaba.demo.xxxContext.domain.Application;
import com.alibaba.demo.xxxContext.domain.command.Command;
import com.alibaba.demo.xxxContext.domain.command.CommandResult;

public interface CommandHandler<T> {


    CommandResult onCommand(T view, Command<T> command);

}
