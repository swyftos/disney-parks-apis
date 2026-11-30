package com.google.common.util.concurrent;

/* JADX INFO: loaded from: classes6.dex */
public class ExecutionError extends Error {
    private static final long serialVersionUID = 0;

    protected ExecutionError() {
    }

    public ExecutionError(Error cause) {
        super(cause);
    }
}
