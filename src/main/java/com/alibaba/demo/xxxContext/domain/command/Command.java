package com.alibaba.demo.xxxContext.domain.command;

import com.alibaba.demo.xxxContext.domain.action.CommandHandler;

public interface Command<T> {

    CommandHandler<T> getHandler();

}
