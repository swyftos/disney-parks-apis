package com.google.mlkit.common.sdkinternal;

import com.google.android.gms.common.annotation.KeepForSdk;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes36.dex */
@KeepForSdk
public class d {
    private final zc0.b a;

    public d(zc0.b bVar) {
        this.a = bVar;
    }

    @KeepForSdk
    public Executor a(Executor executor) {
        return executor != null ? executor : (Executor) this.a.get();
    }
}
