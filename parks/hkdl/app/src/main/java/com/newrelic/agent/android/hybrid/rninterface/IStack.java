package com.newrelic.agent.android.hybrid.rninterface;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public interface IStack {
    String getId();

    IStackFrame[] getStackFrames();

    boolean isThrowingThread();
}
