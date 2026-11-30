package com.disney.wdpro.transportation.car_finder_ui.di;

import com.disney.wdpro.transportation.car_finder_ui.util.Executor;
import jm0.e;
import jm0.i;

/* JADX INFO: loaded from: classes29.dex */
public final class CarFinderModule_ProvideExecutorFactory implements e<Executor> {
    private final CarFinderModule module;

    private CarFinderModule_ProvideExecutorFactory(CarFinderModule carFinderModule) {
        this.module = carFinderModule;
    }

    public static CarFinderModule_ProvideExecutorFactory create(CarFinderModule carFinderModule) {
        return new CarFinderModule_ProvideExecutorFactory(carFinderModule);
    }

    public static Executor provideExecutor(CarFinderModule carFinderModule) {
        return (Executor) i.e(carFinderModule.provideExecutor());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public Executor m91get() {
        return provideExecutor(this.module);
    }
}
