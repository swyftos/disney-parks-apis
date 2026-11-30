package com.assaabloy.mobilekeys.api.session;

import java.io.Closeable;

/* JADX INFO: loaded from: classes13.dex */
public interface SessionBase extends Closeable {
    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    boolean isSessionOpen();
}
