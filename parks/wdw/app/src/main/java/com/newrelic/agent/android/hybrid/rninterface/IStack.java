package com.newrelic.agent.android.hybrid.rninterface;

/* JADX INFO: loaded from: classes4.dex */
public interface IStack {
    String getId();

    IStackFrame[] getStackFrames();

    boolean isThrowingThread();
}
