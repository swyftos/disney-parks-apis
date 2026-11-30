package com.launchdarkly.sdk.android;

import java.io.Closeable;
import java.io.File;

/* JADX INFO: loaded from: classes3.dex */
interface o1 extends Closeable {

    public interface a {
        void onConnectivityChanged(boolean z);
    }

    public interface b {
        void a(boolean z);
    }

    void N1(a aVar);

    boolean R1();

    void W(b bVar);

    void d1(b bVar);

    File o();

    void s0(a aVar);

    boolean v0();
}
