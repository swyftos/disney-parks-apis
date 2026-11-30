package com.google.android.play.core.integrity;

import android.content.Context;
import com.google.android.play.integrity.internal.a0;
import com.google.android.play.integrity.internal.d0;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
final class w implements aw {
    private final d0 a;
    private final d0 b;
    private final d0 c;
    private final d0 d;
    private final d0 e;
    private final d0 f;

    /* synthetic */ w(Context context, v vVar) {
        com.google.android.play.integrity.internal.z zVarB = a0.b(context);
        this.a = zVarB;
        d0 d0VarB = com.google.android.play.integrity.internal.y.b(bb.a);
        this.b = d0VarB;
        au auVar = new au(zVarB, n.a);
        this.c = auVar;
        d0 d0VarB2 = com.google.android.play.integrity.internal.y.b(new bp(zVarB, d0VarB, auVar, n.a));
        this.d = d0VarB2;
        d0 d0VarB3 = com.google.android.play.integrity.internal.y.b(new bu(d0VarB2));
        this.e = d0VarB3;
        this.f = com.google.android.play.integrity.internal.y.b(new ba(d0VarB2, d0VarB3));
    }

    @Override // com.google.android.play.core.integrity.aw
    public final StandardIntegrityManager a() {
        return (StandardIntegrityManager) this.f.a();
    }
}
