package com.github.dart_lang.jni;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.g1;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public class PortContinuation<T> implements Continuation<T> {
    private final long port;

    static {
        System.loadLibrary("dartjni");
    }

    public PortContinuation(long j) {
        this.port = j;
    }

    private native void _resumeWith(long j, Object obj);

    public CoroutineContext getContext() {
        return g1.b();
    }

    public void resumeWith(Object obj) {
        _resumeWith(this.port, obj);
    }
}
