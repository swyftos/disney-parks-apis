package com.disney.wdpro.reservations_linking_ui.adapters;

import android.content.Context;

/* JADX INFO: loaded from: classes26.dex */
public final class p implements jm0.e<o> {
    private final jm0.j<Context> contextProvider;

    private p(jm0.j<Context> jVar) {
        this.contextProvider = jVar;
    }

    public static p a(jm0.j<Context> jVar) {
        return new p(jVar);
    }

    public static o c(Context context) {
        return new o(context);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public o get() {
        return c((Context) this.contextProvider.get());
    }
}
