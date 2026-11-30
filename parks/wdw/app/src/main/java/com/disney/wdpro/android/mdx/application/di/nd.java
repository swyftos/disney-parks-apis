package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.transportation.car_finder_ui.data.configuration.CarLocatorConfiguration;

/* JADX INFO: loaded from: classes32.dex */
public final class nd implements jm0.e<CarLocatorConfiguration> {
    private final md module;

    private nd(md mdVar) {
        this.module = mdVar;
    }

    public static nd a(md mdVar) {
        return new nd(mdVar);
    }

    public static CarLocatorConfiguration c(md mdVar) {
        return (CarLocatorConfiguration) jm0.i.e(mdVar.a());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public CarLocatorConfiguration get() {
        return c(this.module);
    }
}
