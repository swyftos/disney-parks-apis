package com.disney.wdpro.transportation.car_finder_ui.di;

import android.content.Context;
import com.disney.wdpro.commons.deeplink.a0;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class CarFinderModule_ProvideCarFinderLinksFactory implements e<a0> {
    private final j<Context> contextProvider;
    private final CarFinderModule module;

    private CarFinderModule_ProvideCarFinderLinksFactory(CarFinderModule carFinderModule, j<Context> jVar) {
        this.module = carFinderModule;
        this.contextProvider = jVar;
    }

    public static CarFinderModule_ProvideCarFinderLinksFactory create(CarFinderModule carFinderModule, j<Context> jVar) {
        return new CarFinderModule_ProvideCarFinderLinksFactory(carFinderModule, jVar);
    }

    public static a0 provideCarFinderLinks(CarFinderModule carFinderModule, Context context) {
        return (a0) i.e(carFinderModule.provideCarFinderLinks(context));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public a0 m81get() {
        return provideCarFinderLinks(this.module, (Context) this.contextProvider.get());
    }
}
