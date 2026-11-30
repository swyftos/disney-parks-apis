package com.disney.wdpro.park.adobe;

import android.content.Context;

/* JADX INFO: loaded from: classes22.dex */
public final class k implements jm0.e<j> {
    private final jm0.j<Context> contextProvider;

    private k(jm0.j<Context> jVar) {
        this.contextProvider = jVar;
    }

    public static k a(jm0.j<Context> jVar) {
        return new k(jVar);
    }

    public static j c(Context context) {
        return new j(context);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public j get() {
        return c((Context) this.contextProvider.get());
    }
}
