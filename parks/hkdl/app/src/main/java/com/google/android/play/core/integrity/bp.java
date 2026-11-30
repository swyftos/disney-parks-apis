package com.google.android.play.core.integrity;

import android.content.Context;
import com.google.android.play.integrity.internal.e0;
import com.google.android.play.integrity.internal.v0;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public final class bp implements com.google.android.play.integrity.internal.z {
    private final e0 a;
    private final e0 b;
    private final e0 c;

    public bp(e0 e0Var, e0 e0Var2, e0 e0Var3, e0 e0Var4) {
        this.a = e0Var;
        this.b = e0Var2;
        this.c = e0Var3;
    }

    @Override // com.google.android.play.integrity.internal.e0
    public final /* bridge */ /* synthetic */ Object a() {
        return new bn((Context) this.a.a(), (v0) this.b.a(), ((au) this.c).a(), new j());
    }
}
