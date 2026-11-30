package com.newrelic.agent.android.hybrid.rninterface;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public interface IStack {
    String getId();

    IStackFrame[] getStackFrames();

    boolean isThrowingThread();
}
