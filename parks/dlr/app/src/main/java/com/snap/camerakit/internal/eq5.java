package com.snap.camerakit.internal;

import android.content.Context;
import android.content.IntentFilter;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class eq5 implements d03 {
    public final /* synthetic */ Context a;
    public final /* synthetic */ rd0 b;
    public final /* synthetic */ r8 c;

    public eq5(Context context, rd0 rd0Var, r8 r8Var) {
        this.a = context;
        this.b = rd0Var;
        this.c = r8Var;
    }

    @Override // com.snap.camerakit.internal.d03
    public final bd4 a() {
        return rf2.a(this);
    }

    @Override // com.snap.camerakit.internal.d03
    public final gc0 b() {
        z40 z40Var = new z40(m16.INSTANCE);
        jr jrVar = new jr(z40Var, this.b, this.c);
        to2.a(this.a, jrVar, new IntentFilter("com.snap.camerakit.diagnostics.DUMP"), 2);
        return gc0.i(new l06(this.a, jrVar, z40Var));
    }
}
