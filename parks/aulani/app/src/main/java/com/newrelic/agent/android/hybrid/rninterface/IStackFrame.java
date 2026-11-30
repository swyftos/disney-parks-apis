package com.newrelic.agent.android.hybrid.rninterface;

/* JADX INFO: loaded from: aulani-dex\classes3.dex */
public interface IStackFrame {
    String getClassName();

    int getColumnNumber();

    String getFileName();

    int getLineNumber();

    String getMethodName();

    String getRawSourceLine();
}
