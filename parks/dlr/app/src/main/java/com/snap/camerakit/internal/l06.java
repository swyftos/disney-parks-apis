package com.snap.camerakit.internal;

import android.content.Context;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class l06 implements jz4 {
    public final /* synthetic */ Context a;
    public final /* synthetic */ jr b;
    public final /* synthetic */ z40 c;

    public l06(Context context, jr jrVar, z40 z40Var) {
        this.a = context;
        this.b = jrVar;
        this.c = z40Var;
    }

    @Override // com.snap.camerakit.internal.jz4
    public final void run() {
        this.a.unregisterReceiver(this.b);
        d04.a(this.c.a);
    }
}
