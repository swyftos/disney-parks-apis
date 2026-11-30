package com.disney.wdpro.digital_key_core.services;

import com.assaabloy.mobilekeys.api.MobileKeys;
import com.disney.wdpro.digital_key_core.utils.DeviceUtils;
import com.disney.wdpro.digital_key_core.utils.ErrorCodeUtils;
import com.disney.wdpro.digital_key_core.utils.NewRelicUtils;
import com.disney.wdpro.digital_key_core.utils.PreferencesUtils;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class DigitalKeyService_MembersInjector implements MembersInjector<DigitalKeyService> {
    private final Provider<DeviceUtils> deviceUtilsProvider;
    private final Provider<ErrorCodeUtils> errorCodeUtilsProvider;
    private final Provider<MobileKeys> mobileKeysProvider;
    private final Provider<NewRelicUtils> newRelicUtilsProvider;
    private final Provider<PreferencesUtils> preferencesUtilsProvider;

    public DigitalKeyService_MembersInjector(Provider<DeviceUtils> provider, Provider<MobileKeys> provider2, Provider<PreferencesUtils> provider3, Provider<ErrorCodeUtils> provider4, Provider<NewRelicUtils> provider5) {
        this.deviceUtilsProvider = provider;
        this.mobileKeysProvider = provider2;
        this.preferencesUtilsProvider = provider3;
        this.errorCodeUtilsProvider = provider4;
        this.newRelicUtilsProvider = provider5;
    }

    public static MembersInjector<DigitalKeyService> create(Provider<DeviceUtils> provider, Provider<MobileKeys> provider2, Provider<PreferencesUtils> provider3, Provider<ErrorCodeUtils> provider4, Provider<NewRelicUtils> provider5) {
        return new DigitalKeyService_MembersInjector(provider, provider2, provider3, provider4, provider5);
    }

    public void injectMembers(DigitalKeyService digitalKeyService) {
        injectDeviceUtils(digitalKeyService, (DeviceUtils) this.deviceUtilsProvider.get());
        injectMobileKeys(digitalKeyService, (MobileKeys) this.mobileKeysProvider.get());
        injectPreferencesUtils(digitalKeyService, (PreferencesUtils) this.preferencesUtilsProvider.get());
        injectErrorCodeUtils(digitalKeyService, (ErrorCodeUtils) this.errorCodeUtilsProvider.get());
        injectNewRelicUtils(digitalKeyService, (NewRelicUtils) this.newRelicUtilsProvider.get());
    }

    public static void injectDeviceUtils(DigitalKeyService digitalKeyService, DeviceUtils deviceUtils) {
        digitalKeyService.deviceUtils = deviceUtils;
    }

    public static void injectMobileKeys(DigitalKeyService digitalKeyService, MobileKeys mobileKeys) {
        digitalKeyService.mobileKeys = mobileKeys;
    }

    public static void injectPreferencesUtils(DigitalKeyService digitalKeyService, PreferencesUtils preferencesUtils) {
        digitalKeyService.preferencesUtils = preferencesUtils;
    }

    public static void injectErrorCodeUtils(DigitalKeyService digitalKeyService, ErrorCodeUtils errorCodeUtils) {
        digitalKeyService.errorCodeUtils = errorCodeUtils;
    }

    public static void injectNewRelicUtils(DigitalKeyService digitalKeyService, NewRelicUtils newRelicUtils) {
        digitalKeyService.newRelicUtils = newRelicUtils;
    }
}
