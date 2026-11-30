package com.disney.wdpro.park.dashboard.manager;

import android.content.Context;

/* JADX INFO: loaded from: classes22.dex */
public final class j implements jm0.e<i> {
    private final jm0.j<Context> contextProvider;

    private j(jm0.j<Context> jVar) {
        this.contextProvider = jVar;
    }

    public static j a(jm0.j<Context> jVar) {
        return new j(jVar);
    }

    public static i c(Context context) {
        return new i(context);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public i get() {
        return c((Context) this.contextProvider.get());
    }
}
