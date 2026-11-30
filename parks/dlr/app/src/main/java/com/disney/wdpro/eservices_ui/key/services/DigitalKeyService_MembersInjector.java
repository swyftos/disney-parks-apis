package com.disney.wdpro.eservices_ui.key.services;

import com.assaabloy.mobilekeys.api.MobileKeys;
import com.disney.wdpro.eservices_ui.commons.domain.ProfileUserInfoManager;
import com.disney.wdpro.eservices_ui.commons.utils.CommonAnalyticsUtils;
import com.disney.wdpro.eservices_ui.commons.utils.CommonNewRelicUtils;
import com.disney.wdpro.eservices_ui.commons.utils.DateTimeUtils;
import com.disney.wdpro.eservices_ui.key.business.ResortKeyValidations;
import com.disney.wdpro.eservices_ui.key.utils.DeviceUtils;
import com.disney.wdpro.eservices_ui.key.utils.ErrorCodesUtils;
import com.disney.wdpro.eservices_ui.key.utils.KeyAnalyticsUtils;
import com.disney.wdpro.eservices_ui.key.utils.PreferencesUtils;
import sk0.b;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class DigitalKeyService_MembersInjector implements b<DigitalKeyService> {
    private final j<CommonAnalyticsUtils> commonAnalyticsUtilsProvider;
    private final j<CommonNewRelicUtils> commonNewRelicUtilsProvider;
    private final j<DateTimeUtils> dateTimeUtilsProvider;
    private final j<DeviceUtils> deviceUtilsProvider;
    private final j<ErrorCodesUtils> errorCodesUtilsProvider;
    private final j<KeyAnalyticsUtils> keyAnalyticsUtilsProvider;
    private final j<MobileKeys> mobileKeysProvider;
    private final j<PreferencesUtils> preferencesUtilsProvider;
    private final j<ProfileUserInfoManager> profileUserInfoManagerProvider;
    private final j<ResortKeyValidations> resortKeyValidationsProvider;

    private DigitalKeyService_MembersInjector(j<PreferencesUtils> jVar, j<DeviceUtils> jVar2, j<MobileKeys> jVar3, j<ProfileUserInfoManager> jVar4, j<ResortKeyValidations> jVar5, j<ErrorCodesUtils> jVar6, j<CommonAnalyticsUtils> jVar7, j<CommonNewRelicUtils> jVar8, j<KeyAnalyticsUtils> jVar9, j<DateTimeUtils> jVar10) {
        this.preferencesUtilsProvider = jVar;
        this.deviceUtilsProvider = jVar2;
        this.mobileKeysProvider = jVar3;
        this.profileUserInfoManagerProvider = jVar4;
        this.resortKeyValidationsProvider = jVar5;
        this.errorCodesUtilsProvider = jVar6;
        this.commonAnalyticsUtilsProvider = jVar7;
        this.commonNewRelicUtilsProvider = jVar8;
        this.keyAnalyticsUtilsProvider = jVar9;
        this.dateTimeUtilsProvider = jVar10;
    }

    public static b<DigitalKeyService> create(j<PreferencesUtils> jVar, j<DeviceUtils> jVar2, j<MobileKeys> jVar3, j<ProfileUserInfoManager> jVar4, j<ResortKeyValidations> jVar5, j<ErrorCodesUtils> jVar6, j<CommonAnalyticsUtils> jVar7, j<CommonNewRelicUtils> jVar8, j<KeyAnalyticsUtils> jVar9, j<DateTimeUtils> jVar10) {
        return new DigitalKeyService_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10);
    }

    public static void injectCommonAnalyticsUtils(DigitalKeyService digitalKeyService, CommonAnalyticsUtils commonAnalyticsUtils) {
        digitalKeyService.commonAnalyticsUtils = commonAnalyticsUtils;
    }

    public static void injectCommonNewRelicUtils(DigitalKeyService digitalKeyService, CommonNewRelicUtils commonNewRelicUtils) {
        digitalKeyService.commonNewRelicUtils = commonNewRelicUtils;
    }

    public static void injectDateTimeUtils(DigitalKeyService digitalKeyService, DateTimeUtils dateTimeUtils) {
        digitalKeyService.dateTimeUtils = dateTimeUtils;
    }

    public static void injectDeviceUtils(DigitalKeyService digitalKeyService, DeviceUtils deviceUtils) {
        digitalKeyService.deviceUtils = deviceUtils;
    }

    public static void injectErrorCodesUtils(DigitalKeyService digitalKeyService, ErrorCodesUtils errorCodesUtils) {
        digitalKeyService.errorCodesUtils = errorCodesUtils;
    }

    public static void injectKeyAnalyticsUtils(DigitalKeyService digitalKeyService, KeyAnalyticsUtils keyAnalyticsUtils) {
        digitalKeyService.keyAnalyticsUtils = keyAnalyticsUtils;
    }

    public static void injectMobileKeys(DigitalKeyService digitalKeyService, MobileKeys mobileKeys) {
        digitalKeyService.mobileKeys = mobileKeys;
    }

    public static void injectPreferencesUtils(DigitalKeyService digitalKeyService, PreferencesUtils preferencesUtils) {
        digitalKeyService.preferencesUtils = preferencesUtils;
    }

    public static void injectProfileUserInfoManager(DigitalKeyService digitalKeyService, ProfileUserInfoManager profileUserInfoManager) {
        digitalKeyService.profileUserInfoManager = profileUserInfoManager;
    }

    public static void injectResortKeyValidations(DigitalKeyService digitalKeyService, ResortKeyValidations resortKeyValidations) {
        digitalKeyService.resortKeyValidations = resortKeyValidations;
    }

    public void injectMembers(DigitalKeyService digitalKeyService) {
        injectPreferencesUtils(digitalKeyService, (PreferencesUtils) this.preferencesUtilsProvider.get());
        injectDeviceUtils(digitalKeyService, (DeviceUtils) this.deviceUtilsProvider.get());
        injectMobileKeys(digitalKeyService, (MobileKeys) this.mobileKeysProvider.get());
        injectProfileUserInfoManager(digitalKeyService, (ProfileUserInfoManager) this.profileUserInfoManagerProvider.get());
        injectResortKeyValidations(digitalKeyService, (ResortKeyValidations) this.resortKeyValidationsProvider.get());
        injectErrorCodesUtils(digitalKeyService, (ErrorCodesUtils) this.errorCodesUtilsProvider.get());
        injectCommonAnalyticsUtils(digitalKeyService, (CommonAnalyticsUtils) this.commonAnalyticsUtilsProvider.get());
        injectCommonNewRelicUtils(digitalKeyService, (CommonNewRelicUtils) this.commonNewRelicUtilsProvider.get());
        injectKeyAnalyticsUtils(digitalKeyService, (KeyAnalyticsUtils) this.keyAnalyticsUtilsProvider.get());
        injectDateTimeUtils(digitalKeyService, (DateTimeUtils) this.dateTimeUtilsProvider.get());
    }
}
