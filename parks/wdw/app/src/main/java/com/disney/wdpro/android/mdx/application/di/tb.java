package com.disney.wdpro.android.mdx.application.di;

import android.content.Context;
import com.disney.wdpro.my_plans_ui.adapter.PersonalScheduleDelegateAdapter;

/* JADX INFO: loaded from: classes32.dex */
public final class tb implements jm0.e<com.disney.wdpro.commons.adapter.c> {
    private final jm0.j<Context> contextProvider;
    private final gb module;
    private final jm0.j<PersonalScheduleDelegateAdapter> personalScheduleDelegateAdapterProvider;
    private final jm0.j<com.disney.wdpro.support.recyclerview.d> recyclerViewAnalyticsModelProvider;

    private tb(gb gbVar, jm0.j<Context> jVar, jm0.j<PersonalScheduleDelegateAdapter> jVar2, jm0.j<com.disney.wdpro.support.recyclerview.d> jVar3) {
        this.module = gbVar;
        this.contextProvider = jVar;
        this.personalScheduleDelegateAdapterProvider = jVar2;
        this.recyclerViewAnalyticsModelProvider = jVar3;
    }

    public static tb a(gb gbVar, jm0.j<Context> jVar, jm0.j<PersonalScheduleDelegateAdapter> jVar2, jm0.j<com.disney.wdpro.support.recyclerview.d> jVar3) {
        return new tb(gbVar, jVar, jVar2, jVar3);
    }

    public static com.disney.wdpro.commons.adapter.c c(gb gbVar, Context context, PersonalScheduleDelegateAdapter personalScheduleDelegateAdapter, com.disney.wdpro.support.recyclerview.d dVar) {
        return (com.disney.wdpro.commons.adapter.c) jm0.i.e(gbVar.I(context, personalScheduleDelegateAdapter, dVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c get() {
        return c(this.module, (Context) this.contextProvider.get(), (PersonalScheduleDelegateAdapter) this.personalScheduleDelegateAdapterProvider.get(), (com.disney.wdpro.support.recyclerview.d) this.recyclerViewAnalyticsModelProvider.get());
    }
}
