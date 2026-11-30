package com.launchdarkly.sdk.android;

import java.io.Closeable;
import java.io.File;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
interface o1 extends Closeable {

    public interface a {
        void onConnectivityChanged(boolean z);
    }

    public interface b {
        void a(boolean z);
    }

    void T1(a aVar);

    void X(b bVar);

    boolean X1();

    void i1(b bVar);

    File o();

    void t0(a aVar);

    boolean w0();
}
