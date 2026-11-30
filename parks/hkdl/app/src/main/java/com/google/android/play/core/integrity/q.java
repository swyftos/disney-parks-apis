package com.google.android.play.core.integrity;

import android.content.Context;
import com.google.android.play.integrity.internal.c0;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
final class q implements x {
    private Context a;

    private q() {
        throw null;
    }

    public final q a(Context context) {
        context.getClass();
        this.a = context;
        return this;
    }

    @Override // com.google.android.play.core.integrity.x
    public final s b() {
        c0.a(this.a, Context.class);
        return new s(this.a, null);
    }

    /* synthetic */ q(p pVar) {
    }
}
