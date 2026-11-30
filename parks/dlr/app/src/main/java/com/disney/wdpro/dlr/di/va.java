package com.disney.wdpro.dlr.di;

import com.disney.wdpro.transportation.car_finder_ui.data.configuration.CarLocatorConfiguration;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class va implements tk0.e<CarLocatorConfiguration> {
    private final ua module;

    private va(ua uaVar) {
        this.module = uaVar;
    }

    public static va a(ua uaVar) {
        return new va(uaVar);
    }

    public static CarLocatorConfiguration c(ua uaVar) {
        return (CarLocatorConfiguration) tk0.i.e(uaVar.a());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public CarLocatorConfiguration get() {
        return c(this.module);
    }
}
