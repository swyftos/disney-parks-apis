package com.disney.wdpro.digital_key_core.services;

import com.assaabloy.mobilekeys.api.MobileKeys;
import com.disney.wdpro.digital_key_core.utils.DeviceUtils;
import com.disney.wdpro.digital_key_core.utils.ErrorCodeUtils;
import com.disney.wdpro.digital_key_core.utils.NewRelicUtils;
import com.disney.wdpro.digital_key_core.utils.PreferencesUtils;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class ActivationService_MembersInjector implements MembersInjector<ActivationService> {
    private final Provider<DeviceUtils> deviceUtilsProvider;
    private final Provider<ErrorCodeUtils> errorCodeUtilsProvider;
    private final Provider<MobileKeys> mobileKeysProvider;
    private final Provider<NewRelicUtils> newRelicUtilsProvider;
    private final Provider<PreferencesUtils> preferencesUtilsProvider;

    public ActivationService_MembersInjector(Provider<MobileKeys> provider, Provider<PreferencesUtils> provider2, Provider<DeviceUtils> provider3, Provider<NewRelicUtils> provider4, Provider<ErrorCodeUtils> provider5) {
        this.mobileKeysProvider = provider;
        this.preferencesUtilsProvider = provider2;
        this.deviceUtilsProvider = provider3;
        this.newRelicUtilsProvider = provider4;
        this.errorCodeUtilsProvider = provider5;
    }

    public static MembersInjector<ActivationService> create(Provider<MobileKeys> provider, Provider<PreferencesUtils> provider2, Provider<DeviceUtils> provider3, Provider<NewRelicUtils> provider4, Provider<ErrorCodeUtils> provider5) {
        return new ActivationService_MembersInjector(provider, provider2, provider3, provider4, provider5);
    }

    public void injectMembers(ActivationService activationService) {
        injectMobileKeys(activationService, (MobileKeys) this.mobileKeysProvider.get());
        injectPreferencesUtils(activationService, (PreferencesUtils) this.preferencesUtilsProvider.get());
        injectDeviceUtils(activationService, (DeviceUtils) this.deviceUtilsProvider.get());
        injectNewRelicUtils(activationService, (NewRelicUtils) this.newRelicUtilsProvider.get());
        injectErrorCodeUtils(activationService, (ErrorCodeUtils) this.errorCodeUtilsProvider.get());
    }

    public static void injectMobileKeys(ActivationService activationService, MobileKeys mobileKeys) {
        activationService.mobileKeys = mobileKeys;
    }

    public static void injectPreferencesUtils(ActivationService activationService, PreferencesUtils preferencesUtils) {
        activationService.preferencesUtils = preferencesUtils;
    }

    public static void injectDeviceUtils(ActivationService activationService, DeviceUtils deviceUtils) {
        activationService.deviceUtils = deviceUtils;
    }

    public static void injectNewRelicUtils(ActivationService activationService, NewRelicUtils newRelicUtils) {
        activationService.newRelicUtils = newRelicUtils;
    }

    public static void injectErrorCodeUtils(ActivationService activationService, ErrorCodeUtils errorCodeUtils) {
        activationService.errorCodeUtils = errorCodeUtils;
    }
}
