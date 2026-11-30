package com.google.android.play.core.assetpacks;

import android.content.Context;
import java.io.File;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public final class r2 implements xa0.t {
    private final xa0.t a;
    private final xa0.t b;
    private final xa0.t c;
    private final xa0.t d;
    private final xa0.t e;
    private final xa0.t f;
    private final xa0.t g;

    public r2(xa0.t tVar, xa0.t tVar2, xa0.t tVar3, xa0.t tVar4, xa0.t tVar5, xa0.t tVar6, xa0.t tVar7) {
        this.a = tVar;
        this.b = tVar2;
        this.c = tVar3;
        this.d = tVar4;
        this.e = tVar5;
        this.f = tVar6;
        this.g = tVar7;
    }

    @Override // xa0.t
    public final /* bridge */ /* synthetic */ Object a() {
        String str = (String) this.a.a();
        Object objA = this.b.a();
        Object objA2 = this.c.a();
        Context contextB = ((g4) this.d).b();
        Object objA3 = this.e.a();
        return new q2(str != null ? new File(contextB.getExternalFilesDir(null), str) : contextB.getExternalFilesDir(null), (h0) objA, (q1) objA2, contextB, (e3) objA3, xa0.r.c(this.f), (c3) this.g.a());
    }
}
