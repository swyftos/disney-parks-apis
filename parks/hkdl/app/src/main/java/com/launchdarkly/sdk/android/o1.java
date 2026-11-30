package com.launchdarkly.sdk.android;

import java.io.Closeable;
import java.io.File;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
interface o1 extends Closeable {

    public interface a {
        void onConnectivityChanged(boolean z);
    }

    public interface b {
        void a(boolean z);
    }

    void U(b bVar);

    void Z1(a aVar);

    boolean c2();

    void e1(b bVar);

    File g();

    void r0(a aVar);

    boolean u0();
}
