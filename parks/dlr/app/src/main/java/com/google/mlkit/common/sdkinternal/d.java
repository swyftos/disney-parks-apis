package com.google.mlkit.common.sdkinternal;

import com.google.android.gms.common.annotation.KeepForSdk;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@KeepForSdk
public class d {
    private final rb0.b a;

    public d(rb0.b bVar) {
        this.a = bVar;
    }

    @KeepForSdk
    public Executor a(Executor executor) {
        return executor != null ? executor : (Executor) this.a.get();
    }
}
