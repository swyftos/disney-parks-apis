package com.google.android.play.core.assetpacks;

import android.content.ComponentName;
import android.content.Context;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public final class e4 implements xa0.t {
    private final xa0.t a;
    private final xa0.t b;

    public e4(xa0.t tVar, xa0.t tVar2) {
        this.a = tVar;
        this.b = tVar2;
    }

    @Override // xa0.t
    public final /* bridge */ /* synthetic */ Object a() {
        Object objA = this.a.a();
        Context contextB = ((g4) this.b).b();
        a4 a4Var = (a4) objA;
        xa0.g.a(contextB.getPackageManager(), new ComponentName(contextB.getPackageName(), "com.google.android.play.core.assetpacks.AssetPackExtractionService"), 4);
        xa0.g.a(contextB.getPackageManager(), new ComponentName(contextB.getPackageName(), "com.google.android.play.core.assetpacks.ExtractionForegroundService"), 4);
        xa0.s.a(a4Var);
        return a4Var;
    }
}
