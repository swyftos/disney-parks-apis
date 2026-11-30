package com.disney.wdpro.dinecheckin.precheckin.common.di;

import com.disney.wdpro.dinecheckin.precheckin.common.DinePreCheckInActivityNavigator;
import com.disney.wdpro.dinecheckin.precheckin.common.DinePreCheckInNavigator;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes36.dex */
public final class PreCheckInActivityModule_ProvideDinePreCheckInActivityNavigatorFactory implements e<DinePreCheckInNavigator> {
    private final PreCheckInActivityModule module;
    private final j<DinePreCheckInActivityNavigator> navigatorProvider;

    private PreCheckInActivityModule_ProvideDinePreCheckInActivityNavigatorFactory(PreCheckInActivityModule preCheckInActivityModule, j<DinePreCheckInActivityNavigator> jVar) {
        this.module = preCheckInActivityModule;
        this.navigatorProvider = jVar;
    }

    public static PreCheckInActivityModule_ProvideDinePreCheckInActivityNavigatorFactory create(PreCheckInActivityModule preCheckInActivityModule, j<DinePreCheckInActivityNavigator> jVar) {
        return new PreCheckInActivityModule_ProvideDinePreCheckInActivityNavigatorFactory(preCheckInActivityModule, jVar);
    }

    public static DinePreCheckInNavigator provideDinePreCheckInActivityNavigator(PreCheckInActivityModule preCheckInActivityModule, DinePreCheckInActivityNavigator dinePreCheckInActivityNavigator) {
        return (DinePreCheckInNavigator) i.e(preCheckInActivityModule.provideDinePreCheckInActivityNavigator(dinePreCheckInActivityNavigator));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DinePreCheckInNavigator m155get() {
        return provideDinePreCheckInActivityNavigator(this.module, (DinePreCheckInActivityNavigator) this.navigatorProvider.get());
    }
}
