package com.disney.wdpr_digital_key_plugin.controller;

import com.disney.wdpr_digital_key_plugin.utils.DateUtils;
import com.disney.wdpro.digital_key_core.domain.DigitalKeyManager;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class FlutterMethodHandler_Factory implements Factory<FlutterMethodHandler> {
    private final Provider<DateUtils> dateUtilsProvider;
    private final Provider<DigitalKeyManager> managerProvider;

    public FlutterMethodHandler_Factory(Provider<DateUtils> provider, Provider<DigitalKeyManager> provider2) {
        this.dateUtilsProvider = provider;
        this.managerProvider = provider2;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FlutterMethodHandler m419get() {
        return provideInstance(this.dateUtilsProvider, this.managerProvider);
    }

    public static FlutterMethodHandler provideInstance(Provider<DateUtils> provider, Provider<DigitalKeyManager> provider2) {
        return new FlutterMethodHandler((DateUtils) provider.get(), (DigitalKeyManager) provider2.get());
    }

    public static FlutterMethodHandler_Factory create(Provider<DateUtils> provider, Provider<DigitalKeyManager> provider2) {
        return new FlutterMethodHandler_Factory(provider, provider2);
    }

    public static FlutterMethodHandler newFlutterMethodHandler(DateUtils dateUtils, DigitalKeyManager digitalKeyManager) {
        return new FlutterMethodHandler(dateUtils, digitalKeyManager);
    }
}
