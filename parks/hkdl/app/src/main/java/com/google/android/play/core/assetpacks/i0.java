package com.google.android.play.core.assetpacks;

import android.content.Context;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public final class i0 implements xa0.t {
    private final xa0.t a;
    private final xa0.t b;
    private final xa0.t c;
    private final xa0.t d;
    private final xa0.t e;
    private final xa0.t f;
    private final xa0.t g;
    private final xa0.t h;
    private final xa0.t i;

    public i0(xa0.t tVar, xa0.t tVar2, xa0.t tVar3, xa0.t tVar4, xa0.t tVar5, xa0.t tVar6, xa0.t tVar7, xa0.t tVar8, xa0.t tVar9) {
        this.a = tVar;
        this.b = tVar2;
        this.c = tVar3;
        this.d = tVar4;
        this.e = tVar5;
        this.f = tVar6;
        this.g = tVar7;
        this.h = tVar8;
        this.i = tVar9;
    }

    @Override // xa0.t
    public final /* bridge */ /* synthetic */ Object a() {
        Context contextB = ((g4) this.a).b();
        Object objA = this.b.a();
        Object objA2 = this.c.a();
        xa0.r rVarC = xa0.r.c(this.d);
        Object objA3 = this.e.a();
        Object objA4 = this.f.a();
        return new h0(contextB, (h2) objA, (n1) objA2, rVarC, (q1) objA3, (a1) objA4, xa0.r.c(this.g), xa0.r.c(this.h), (c3) this.i.a());
    }
}
