package com.newrelic.agent.android.hybrid;

import com.newrelic.agent.android.hybrid.rninterface.IStackTraceException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class StackTraceException implements IStackTraceException {
    private final String cause;
    private final String name;

    StackTraceException(String str, String str2) {
        this.name = str;
        this.cause = str2;
    }

    @Override // com.newrelic.agent.android.hybrid.rninterface.IStackTraceException
    public String getExceptionName() {
        return this.name;
    }

    @Override // com.newrelic.agent.android.hybrid.rninterface.IStackTraceException
    public String getCause() {
        return this.cause;
    }
}
