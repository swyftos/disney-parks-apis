package com.snap.camerakit.internal;

import android.net.Uri;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public interface dv3 extends nq2 {
    Uri a();

    long b(fi4 fi4Var);

    default Map b() {
        return Collections.EMPTY_MAP;
    }

    void c(il4 il4Var);

    void close();
}
