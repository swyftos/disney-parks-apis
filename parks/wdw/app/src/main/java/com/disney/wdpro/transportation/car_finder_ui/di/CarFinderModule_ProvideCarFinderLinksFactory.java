package com.disney.wdpro.transportation.car_finder_ui.di;

import android.content.Context;
import com.disney.wdpro.commons.deeplink.c0;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes29.dex */
public final class CarFinderModule_ProvideCarFinderLinksFactory implements e<c0> {
    private final j<Context> contextProvider;
    private final CarFinderModule module;

    private CarFinderModule_ProvideCarFinderLinksFactory(CarFinderModule carFinderModule, j<Context> jVar) {
        this.module = carFinderModule;
        this.contextProvider = jVar;
    }

    public static CarFinderModule_ProvideCarFinderLinksFactory create(CarFinderModule carFinderModule, j<Context> jVar) {
        return new CarFinderModule_ProvideCarFinderLinksFactory(carFinderModule, jVar);
    }

    public static c0 provideCarFinderLinks(CarFinderModule carFinderModule, Context context) {
        return (c0) i.e(carFinderModule.provideCarFinderLinks(context));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c0 m88get() {
        return provideCarFinderLinks(this.module, (Context) this.contextProvider.get());
    }
}
