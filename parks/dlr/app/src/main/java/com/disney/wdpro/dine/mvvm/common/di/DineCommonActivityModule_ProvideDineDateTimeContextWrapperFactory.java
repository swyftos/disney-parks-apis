package com.disney.wdpro.dine.mvvm.common.di;

import android.content.Context;
import com.disney.wdpro.dine.util.resource.DineDateTimeResourceContextWrapper;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class DineCommonActivityModule_ProvideDineDateTimeContextWrapperFactory implements e<DineDateTimeResourceContextWrapper> {
    private final j<Context> contextProvider;
    private final DineCommonActivityModule module;

    private DineCommonActivityModule_ProvideDineDateTimeContextWrapperFactory(DineCommonActivityModule dineCommonActivityModule, j<Context> jVar) {
        this.module = dineCommonActivityModule;
        this.contextProvider = jVar;
    }

    public static DineCommonActivityModule_ProvideDineDateTimeContextWrapperFactory create(DineCommonActivityModule dineCommonActivityModule, j<Context> jVar) {
        return new DineCommonActivityModule_ProvideDineDateTimeContextWrapperFactory(dineCommonActivityModule, jVar);
    }

    public static DineDateTimeResourceContextWrapper provideDineDateTimeContextWrapper(DineCommonActivityModule dineCommonActivityModule, Context context) {
        return (DineDateTimeResourceContextWrapper) i.e(dineCommonActivityModule.provideDineDateTimeContextWrapper(context));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DineDateTimeResourceContextWrapper m260get() {
        return provideDineDateTimeContextWrapper(this.module, (Context) this.contextProvider.get());
    }
}
