package com.disney.wdpro.digital_key_core.di;

import com.disney.wdpro.digital_key_core.domain.BleController;
import com.disney.wdpro.digital_key_core.utils.PreferencesUtils;
import com.disney.wdpro.digital_key_core.utils.SystemTime;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class DigitalKeyModule_ProvideBleControllerFactory implements Factory<BleController> {
    private final DigitalKeyModule module;
    private final Provider<PreferencesUtils> preferencesUtilsProvider;
    private final Provider<SystemTime> systemTimeProvider;

    public DigitalKeyModule_ProvideBleControllerFactory(DigitalKeyModule digitalKeyModule, Provider<PreferencesUtils> provider, Provider<SystemTime> provider2) {
        this.module = digitalKeyModule;
        this.preferencesUtilsProvider = provider;
        this.systemTimeProvider = provider2;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public BleController m469get() {
        return provideInstance(this.module, this.preferencesUtilsProvider, this.systemTimeProvider);
    }

    public static BleController provideInstance(DigitalKeyModule digitalKeyModule, Provider<PreferencesUtils> provider, Provider<SystemTime> provider2) {
        return proxyProvideBleController(digitalKeyModule, (PreferencesUtils) provider.get(), (SystemTime) provider2.get());
    }

    public static DigitalKeyModule_ProvideBleControllerFactory create(DigitalKeyModule digitalKeyModule, Provider<PreferencesUtils> provider, Provider<SystemTime> provider2) {
        return new DigitalKeyModule_ProvideBleControllerFactory(digitalKeyModule, provider, provider2);
    }

    public static BleController proxyProvideBleController(DigitalKeyModule digitalKeyModule, PreferencesUtils preferencesUtils, SystemTime systemTime) {
        return (BleController) Preconditions.checkNotNull(digitalKeyModule.provideBleController(preferencesUtils, systemTime), "Cannot return null from a non-@Nullable @Provides method");
    }
}
