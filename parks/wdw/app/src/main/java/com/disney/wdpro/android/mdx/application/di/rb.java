package com.disney.wdpro.android.mdx.application.di;

import android.content.Context;
import com.disney.wdpro.my_plans_ui.adapter.NonStandardFastPassDelegateAdapter;

/* JADX INFO: loaded from: classes32.dex */
public final class rb implements jm0.e<com.disney.wdpro.commons.adapter.c> {
    private final jm0.j<Context> contextProvider;
    private final jm0.j<NonStandardFastPassDelegateAdapter> fastPassDelegateAdapterProvider;
    private final gb module;
    private final jm0.j<com.disney.wdpro.support.recyclerview.d> recyclerViewAnalyticsModelProvider;

    private rb(gb gbVar, jm0.j<Context> jVar, jm0.j<com.disney.wdpro.support.recyclerview.d> jVar2, jm0.j<NonStandardFastPassDelegateAdapter> jVar3) {
        this.module = gbVar;
        this.contextProvider = jVar;
        this.recyclerViewAnalyticsModelProvider = jVar2;
        this.fastPassDelegateAdapterProvider = jVar3;
    }

    public static rb a(gb gbVar, jm0.j<Context> jVar, jm0.j<com.disney.wdpro.support.recyclerview.d> jVar2, jm0.j<NonStandardFastPassDelegateAdapter> jVar3) {
        return new rb(gbVar, jVar, jVar2, jVar3);
    }

    public static com.disney.wdpro.commons.adapter.c c(gb gbVar, Context context, com.disney.wdpro.support.recyclerview.d dVar, NonStandardFastPassDelegateAdapter nonStandardFastPassDelegateAdapter) {
        return (com.disney.wdpro.commons.adapter.c) jm0.i.e(gbVar.G(context, dVar, nonStandardFastPassDelegateAdapter));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c get() {
        return c(this.module, (Context) this.contextProvider.get(), (com.disney.wdpro.support.recyclerview.d) this.recyclerViewAnalyticsModelProvider.get(), (NonStandardFastPassDelegateAdapter) this.fastPassDelegateAdapterProvider.get());
    }
}
