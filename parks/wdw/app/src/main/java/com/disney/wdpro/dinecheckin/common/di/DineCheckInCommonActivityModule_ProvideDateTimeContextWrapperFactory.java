package com.disney.wdpro.dinecheckin.common.di;

import android.content.Context;
import com.disney.wdpro.dinecheckin.resources.DateTimeResourceContextWrapper;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes36.dex */
public final class DineCheckInCommonActivityModule_ProvideDateTimeContextWrapperFactory implements e<DateTimeResourceContextWrapper> {
    private final j<Context> contextProvider;
    private final DineCheckInCommonActivityModule module;

    private DineCheckInCommonActivityModule_ProvideDateTimeContextWrapperFactory(DineCheckInCommonActivityModule dineCheckInCommonActivityModule, j<Context> jVar) {
        this.module = dineCheckInCommonActivityModule;
        this.contextProvider = jVar;
    }

    public static DineCheckInCommonActivityModule_ProvideDateTimeContextWrapperFactory create(DineCheckInCommonActivityModule dineCheckInCommonActivityModule, j<Context> jVar) {
        return new DineCheckInCommonActivityModule_ProvideDateTimeContextWrapperFactory(dineCheckInCommonActivityModule, jVar);
    }

    public static DateTimeResourceContextWrapper provideDateTimeContextWrapper(DineCheckInCommonActivityModule dineCheckInCommonActivityModule, Context context) {
        return (DateTimeResourceContextWrapper) i.e(dineCheckInCommonActivityModule.provideDateTimeContextWrapper(context));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DateTimeResourceContextWrapper m25get() {
        return provideDateTimeContextWrapper(this.module, (Context) this.contextProvider.get());
    }
}
