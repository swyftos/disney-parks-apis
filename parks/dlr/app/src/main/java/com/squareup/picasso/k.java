package com.squareup.picasso;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
class k extends a<Object> {
    private final Object m;
    private e n;

    k(v vVar, b0 b0Var, int i, int i2, Object obj, String str, e eVar) {
        super(vVar, null, b0Var, i, i2, 0, null, str, obj, false);
        this.m = new Object();
        this.n = eVar;
    }

    @Override // com.squareup.picasso.a
    void a() {
        super.a();
        this.n = null;
    }

    @Override // com.squareup.picasso.a
    void b(Bitmap bitmap, v.e eVar) {
        e eVar2 = this.n;
        if (eVar2 != null) {
            eVar2.onSuccess();
        }
    }

    @Override // com.squareup.picasso.a
    void c(Exception exc) {
        e eVar = this.n;
        if (eVar != null) {
            eVar.onError(exc);
        }
    }

    @Override // com.squareup.picasso.a
    Object k() {
        return this.m;
    }
}
