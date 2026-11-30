package com.assaabloy.seos.access;

import com.assaabloy.seos.access.commands.CommandResult;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
class PartialCommandResult<T> {
    private final CommandResult<T> result;
    private final State state;

    enum State {
        FULL,
        PARTIAL_RESPONSE,
        PARTIAL_COMMAND
    }

    PartialCommandResult(CommandResult<T> commandResult, State state) {
        this.result = commandResult;
        this.state = state;
    }

    boolean isPartial() {
        return this.state != State.FULL;
    }

    CommandResult<T> result() {
        return this.result;
    }

    State state() {
        return this.state;
    }
}
