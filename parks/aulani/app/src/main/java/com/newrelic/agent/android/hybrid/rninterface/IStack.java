package com.newrelic.agent.android.hybrid.rninterface;

/* JADX INFO: loaded from: aulani-dex\classes3.dex */
public interface IStack {
    String getId();

    IStackFrame[] getStackFrames();

    boolean isThrowingThread();
}
