package com.google.android.play.core.integrity;

import android.content.Context;
import com.google.android.play.integrity.internal.c0;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
final class u implements av {
    private Context a;

    private u() {
        throw null;
    }

    public final u a(Context context) {
        context.getClass();
        this.a = context;
        return this;
    }

    @Override // com.google.android.play.core.integrity.av
    public final aw b() {
        c0.a(this.a, Context.class);
        return new w(this.a, null);
    }

    /* synthetic */ u(t tVar) {
    }
}
