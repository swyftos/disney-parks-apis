package com.disney.wdpro.android.mdx.application;

import android.content.Context;

/* JADX INFO: loaded from: classes32.dex */
public final class m implements jm0.e<l> {
    private final jm0.j<Context> contextProvider;
    private final jm0.j<com.disney.wdpro.facilityui.fragments.finder.d> facilityDetailsNavigationProvider;

    private m(jm0.j<Context> jVar, jm0.j<com.disney.wdpro.facilityui.fragments.finder.d> jVar2) {
        this.contextProvider = jVar;
        this.facilityDetailsNavigationProvider = jVar2;
    }

    public static m a(jm0.j<Context> jVar, jm0.j<com.disney.wdpro.facilityui.fragments.finder.d> jVar2) {
        return new m(jVar, jVar2);
    }

    public static l c(Context context, com.disney.wdpro.facilityui.fragments.finder.d dVar) {
        return new l(context, dVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public l get() {
        return c((Context) this.contextProvider.get(), (com.disney.wdpro.facilityui.fragments.finder.d) this.facilityDetailsNavigationProvider.get());
    }
}
