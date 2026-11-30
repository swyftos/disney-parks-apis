package com.google.android.play.core.integrity;

import com.google.android.play.integrity.internal.e0;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public final class au implements com.google.android.play.integrity.internal.z {
    private final e0 a;
    private final e0 b;

    public au(e0 e0Var, e0 e0Var2) {
        this.a = e0Var;
        this.b = e0Var2;
    }

    @Override // com.google.android.play.integrity.internal.e0
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final at a() {
        return new at(this.a, this.b);
    }
}
