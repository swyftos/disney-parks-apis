package com.disney.wdpro.eservices_ui.key.mvp.model;

import com.assaabloy.mobilekeys.api.MobileKeys;
import com.assaabloy.mobilekeys.api.ReaderConnectionController;
import com.assaabloy.mobilekeys.api.ble.ReaderConnectionCallback;
import com.disney.wdpro.commons.utils.a;
import com.disney.wdpro.eservices_ui.commons.domain.AccessManager;
import com.disney.wdpro.eservices_ui.commons.domain.ProfileUserInfoManager;
import com.disney.wdpro.eservices_ui.commons.manager.CommonsManager;
import com.disney.wdpro.eservices_ui.commons.manager.ReservationRetriever;
import com.disney.wdpro.eservices_ui.commons.manager.ResortManager;
import com.disney.wdpro.eservices_ui.commons.utils.CommonNewRelicUtils;
import com.disney.wdpro.eservices_ui.commons.utils.DateTimeUtils;
import com.disney.wdpro.eservices_ui.commons.utils.ResortConfigurationHelper;
import com.disney.wdpro.eservices_ui.key.business.ResortKeyValidations;
import com.disney.wdpro.eservices_ui.key.domain.BleController;
import com.disney.wdpro.eservices_ui.key.domain.BluetoothController;
import com.disney.wdpro.eservices_ui.key.dto.theming.Theme;
import com.disney.wdpro.eservices_ui.key.manager.ResortKeyManager;
import com.disney.wdpro.eservices_ui.key.receivers.BluetoothStateChangedReceiver;
import com.disney.wdpro.eservices_ui.key.utils.DeviceUtils;
import com.disney.wdpro.eservices_ui.key.utils.ErrorCodesUtils;
import com.disney.wdpro.eservices_ui.key.utils.KeyAnalyticsUtils;
import com.disney.wdpro.eservices_ui.key.utils.KeyNewRelicUtils;
import com.disney.wdpro.eservices_ui.key.utils.PreferencesUtils;
import com.disney.wdpro.eservices_ui.key.utils.ServiceUtils;
import com.disney.wdpro.eservices_ui.key.utils.SoundPlayerUtils;
import com.disney.wdpro.eservices_ui.key.utils.VibrationUtils;
import com.disney.wdpro.profile_ui.model.AffiliationsCache;
import java.util.Map;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class ResortKeyModel_Factory implements e<ResortKeyModel> {
    private final j<AccessManager> accessManagerProvider;
    private final j<AffiliationsCache> affiliationsCacheProvider;
    private final j<KeyAnalyticsUtils> analyticsUtilsProvider;
    private final j<a> appVersionUtilsProvider;
    private final j<BleController> bleControllerProvider;
    private final j<BluetoothController> bluetoothControllerProvider;
    private final j<BluetoothStateChangedReceiver> bluetoothStateChangedReceiverProvider;
    private final j<CommonNewRelicUtils> commonNewRelicUtilsProvider;
    private final j<CommonsManager> commonsManagerProvider;
    private final j<DateTimeUtils> dateTimeUtilsProvider;
    private final j<DeviceUtils> deviceUtilsProvider;
    private final j<ErrorCodesUtils> errorCodesUtilsProvider;
    private final j<KeyNewRelicUtils> keyNewRelicUtilsProvider;
    private final j<MobileKeys> mobileKeysProvider;
    private final j<PreferencesUtils> preferencesUtilsProvider;
    private final j<ProfileUserInfoManager> profileUserInfoManagerProvider;
    private final j<ReaderConnectionCallback> readerConnectionCallbackProvider;
    private final j<ReaderConnectionController> readerConnectionControllerProvider;
    private final j<ReservationRetriever> reservationRetrieverProvider;
    private final j<ResortConfigurationHelper> resortConfigurationHelperProvider;
    private final j<ResortKeyManager> resortKeyManagerProvider;
    private final j<ResortKeyValidations> resortKeyValidationsProvider;
    private final j<ResortManager> resortManagerProvider;
    private final j<ServiceUtils> serviceUtilsProvider;
    private final j<SoundPlayerUtils> soundPlayerUtilsProvider;
    private final j<Map<String, Theme>> themesProvider;
    private final j<VibrationUtils> vibrationUtilsProvider;

    private ResortKeyModel_Factory(j<ServiceUtils> jVar, j<PreferencesUtils> jVar2, j<DeviceUtils> jVar3, j<BluetoothStateChangedReceiver> jVar4, j<ResortKeyManager> jVar5, j<MobileKeys> jVar6, j<ReaderConnectionController> jVar7, j<ReaderConnectionCallback> jVar8, j<DateTimeUtils> jVar9, j<ProfileUserInfoManager> jVar10, j<SoundPlayerUtils> jVar11, j<VibrationUtils> jVar12, j<KeyAnalyticsUtils> jVar13, j<KeyNewRelicUtils> jVar14, j<AccessManager> jVar15, j<ErrorCodesUtils> jVar16, j<CommonNewRelicUtils> jVar17, j<BluetoothController> jVar18, j<ReservationRetriever> jVar19, j<CommonsManager> jVar20, j<BleController> jVar21, j<Map<String, Theme>> jVar22, j<AffiliationsCache> jVar23, j<ResortManager> jVar24, j<ResortKeyValidations> jVar25, j<ResortConfigurationHelper> jVar26, j<a> jVar27) {
        this.serviceUtilsProvider = jVar;
        this.preferencesUtilsProvider = jVar2;
        this.deviceUtilsProvider = jVar3;
        this.bluetoothStateChangedReceiverProvider = jVar4;
        this.resortKeyManagerProvider = jVar5;
        this.mobileKeysProvider = jVar6;
        this.readerConnectionControllerProvider = jVar7;
        this.readerConnectionCallbackProvider = jVar8;
        this.dateTimeUtilsProvider = jVar9;
        this.profileUserInfoManagerProvider = jVar10;
        this.soundPlayerUtilsProvider = jVar11;
        this.vibrationUtilsProvider = jVar12;
        this.analyticsUtilsProvider = jVar13;
        this.keyNewRelicUtilsProvider = jVar14;
        this.accessManagerProvider = jVar15;
        this.errorCodesUtilsProvider = jVar16;
        this.commonNewRelicUtilsProvider = jVar17;
        this.bluetoothControllerProvider = jVar18;
        this.reservationRetrieverProvider = jVar19;
        this.commonsManagerProvider = jVar20;
        this.bleControllerProvider = jVar21;
        this.themesProvider = jVar22;
        this.affiliationsCacheProvider = jVar23;
        this.resortManagerProvider = jVar24;
        this.resortKeyValidationsProvider = jVar25;
        this.resortConfigurationHelperProvider = jVar26;
        this.appVersionUtilsProvider = jVar27;
    }

    public static ResortKeyModel_Factory create(j<ServiceUtils> jVar, j<PreferencesUtils> jVar2, j<DeviceUtils> jVar3, j<BluetoothStateChangedReceiver> jVar4, j<ResortKeyManager> jVar5, j<MobileKeys> jVar6, j<ReaderConnectionController> jVar7, j<ReaderConnectionCallback> jVar8, j<DateTimeUtils> jVar9, j<ProfileUserInfoManager> jVar10, j<SoundPlayerUtils> jVar11, j<VibrationUtils> jVar12, j<KeyAnalyticsUtils> jVar13, j<KeyNewRelicUtils> jVar14, j<AccessManager> jVar15, j<ErrorCodesUtils> jVar16, j<CommonNewRelicUtils> jVar17, j<BluetoothController> jVar18, j<ReservationRetriever> jVar19, j<CommonsManager> jVar20, j<BleController> jVar21, j<Map<String, Theme>> jVar22, j<AffiliationsCache> jVar23, j<ResortManager> jVar24, j<ResortKeyValidations> jVar25, j<ResortConfigurationHelper> jVar26, j<a> jVar27) {
        return new ResortKeyModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, jVar17, jVar18, jVar19, jVar20, jVar21, jVar22, jVar23, jVar24, jVar25, jVar26, jVar27);
    }

    public static ResortKeyModel newInstance(ServiceUtils serviceUtils, PreferencesUtils preferencesUtils, DeviceUtils deviceUtils, BluetoothStateChangedReceiver bluetoothStateChangedReceiver, ResortKeyManager resortKeyManager, MobileKeys mobileKeys, ReaderConnectionController readerConnectionController, ReaderConnectionCallback readerConnectionCallback, DateTimeUtils dateTimeUtils, ProfileUserInfoManager profileUserInfoManager, SoundPlayerUtils soundPlayerUtils, VibrationUtils vibrationUtils, KeyAnalyticsUtils keyAnalyticsUtils, KeyNewRelicUtils keyNewRelicUtils, AccessManager accessManager, ErrorCodesUtils errorCodesUtils, CommonNewRelicUtils commonNewRelicUtils, BluetoothController bluetoothController, ReservationRetriever reservationRetriever, CommonsManager commonsManager, BleController bleController, Map<String, Theme> map, AffiliationsCache affiliationsCache, ResortManager resortManager, ResortKeyValidations resortKeyValidations, ResortConfigurationHelper resortConfigurationHelper, a aVar) {
        return new ResortKeyModel(serviceUtils, preferencesUtils, deviceUtils, bluetoothStateChangedReceiver, resortKeyManager, mobileKeys, readerConnectionController, readerConnectionCallback, dateTimeUtils, profileUserInfoManager, soundPlayerUtils, vibrationUtils, keyAnalyticsUtils, keyNewRelicUtils, accessManager, errorCodesUtils, commonNewRelicUtils, bluetoothController, reservationRetriever, commonsManager, bleController, map, affiliationsCache, resortManager, resortKeyValidations, resortConfigurationHelper, aVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ResortKeyModel m80get() {
        return newInstance((ServiceUtils) this.serviceUtilsProvider.get(), (PreferencesUtils) this.preferencesUtilsProvider.get(), (DeviceUtils) this.deviceUtilsProvider.get(), (BluetoothStateChangedReceiver) this.bluetoothStateChangedReceiverProvider.get(), (ResortKeyManager) this.resortKeyManagerProvider.get(), (MobileKeys) this.mobileKeysProvider.get(), (ReaderConnectionController) this.readerConnectionControllerProvider.get(), (ReaderConnectionCallback) this.readerConnectionCallbackProvider.get(), (DateTimeUtils) this.dateTimeUtilsProvider.get(), (ProfileUserInfoManager) this.profileUserInfoManagerProvider.get(), (SoundPlayerUtils) this.soundPlayerUtilsProvider.get(), (VibrationUtils) this.vibrationUtilsProvider.get(), (KeyAnalyticsUtils) this.analyticsUtilsProvider.get(), (KeyNewRelicUtils) this.keyNewRelicUtilsProvider.get(), (AccessManager) this.accessManagerProvider.get(), (ErrorCodesUtils) this.errorCodesUtilsProvider.get(), (CommonNewRelicUtils) this.commonNewRelicUtilsProvider.get(), (BluetoothController) this.bluetoothControllerProvider.get(), (ReservationRetriever) this.reservationRetrieverProvider.get(), (CommonsManager) this.commonsManagerProvider.get(), (BleController) this.bleControllerProvider.get(), (Map) this.themesProvider.get(), (AffiliationsCache) this.affiliationsCacheProvider.get(), (ResortManager) this.resortManagerProvider.get(), (ResortKeyValidations) this.resortKeyValidationsProvider.get(), (ResortConfigurationHelper) this.resortConfigurationHelperProvider.get(), (a) this.appVersionUtilsProvider.get());
    }
}
