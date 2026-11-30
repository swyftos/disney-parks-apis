package com.disney.wdpr_digital_key_plugin.controller;

import com.disney.wdpro.digital_key_core.domain.DigitalKeyManager;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class DigitalKeyPluginController_Factory implements Factory<DigitalKeyPluginController> {
    private final Provider<DigitalKeyManager> managerProvider;
    private final Provider<FlutterMethodHandler> methodHandlerProvider;
    private final Provider<StateHandler> stateHandlerProvider;

    public DigitalKeyPluginController_Factory(Provider<DigitalKeyManager> provider, Provider<StateHandler> provider2, Provider<FlutterMethodHandler> provider3) {
        this.managerProvider = provider;
        this.stateHandlerProvider = provider2;
        this.methodHandlerProvider = provider3;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DigitalKeyPluginController m418get() {
        return provideInstance(this.managerProvider, this.stateHandlerProvider, this.methodHandlerProvider);
    }

    public static DigitalKeyPluginController provideInstance(Provider<DigitalKeyManager> provider, Provider<StateHandler> provider2, Provider<FlutterMethodHandler> provider3) {
        return new DigitalKeyPluginController((DigitalKeyManager) provider.get(), (StateHandler) provider2.get(), (FlutterMethodHandler) provider3.get());
    }

    public static DigitalKeyPluginController_Factory create(Provider<DigitalKeyManager> provider, Provider<StateHandler> provider2, Provider<FlutterMethodHandler> provider3) {
        return new DigitalKeyPluginController_Factory(provider, provider2, provider3);
    }

    public static DigitalKeyPluginController newDigitalKeyPluginController(DigitalKeyManager digitalKeyManager, StateHandler stateHandler, FlutterMethodHandler flutterMethodHandler) {
        return new DigitalKeyPluginController(digitalKeyManager, stateHandler, flutterMethodHandler);
    }
}
