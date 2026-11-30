package com.google.android.play.core.integrity;

import android.content.Context;
import com.google.android.play.integrity.internal.a0;
import com.google.android.play.integrity.internal.d0;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
final class s {
    private final d0 a;
    private final d0 b;
    private final d0 c;
    private final d0 d;
    private final d0 e;

    /* synthetic */ s(Context context, r rVar) {
        com.google.android.play.integrity.internal.z zVarB = a0.b(context);
        this.a = zVarB;
        d0 d0VarB = com.google.android.play.integrity.internal.y.b(ac.a);
        this.b = d0VarB;
        au auVar = new au(zVarB, l.a);
        this.c = auVar;
        d0 d0VarB2 = com.google.android.play.integrity.internal.y.b(new al(zVarB, d0VarB, auVar, l.a));
        this.d = d0VarB2;
        this.e = com.google.android.play.integrity.internal.y.b(new ab(d0VarB2));
    }

    public final IntegrityManager a() {
        return (IntegrityManager) this.e.a();
    }
}
