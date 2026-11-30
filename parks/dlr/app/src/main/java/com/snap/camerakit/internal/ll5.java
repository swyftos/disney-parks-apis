package com.snap.camerakit.internal;

import android.content.Context;
import java.net.URI;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ll5 implements yd1 {
    public final pl5 a;

    public ll5(pl5 pl5Var) {
        this.a = pl5Var;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        URI uriCreate = URI.create("content://" + ((Context) this.a.get()).getPackageName() + ".provider");
        vc0.i(uriCreate, "create(\"content://${cont…t.packageName}.provider\")");
        return uriCreate;
    }
}
