package com.disney.wdpro.digital_key_core.di;

import android.content.Context;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.assaabloy.mobilekeys.api.ApiConfiguration;
import com.assaabloy.mobilekeys.api.MobileKeys;
import com.assaabloy.mobilekeys.api.MobileKeysApi;
import com.assaabloy.mobilekeys.api.ReaderConnectionController;
import com.assaabloy.mobilekeys.api.ble.OpeningTrigger;
import com.assaabloy.mobilekeys.api.ble.ReaderConnectionCallback;
import com.assaabloy.mobilekeys.api.ble.RssiSensitivity;
import com.assaabloy.mobilekeys.api.ble.ScanConfiguration;
import com.assaabloy.mobilekeys.api.ble.ScanMode;
import com.assaabloy.mobilekeys.api.ble.TapOpeningTrigger;
import com.disney.wdpro.digital_key_core.domain.BleController;
import com.disney.wdpro.digital_key_core.domain.BleControllerImpl;
import com.disney.wdpro.digital_key_core.domain.BluetoothController;
import com.disney.wdpro.digital_key_core.domain.BluetoothStateChangeReceiver;
import com.disney.wdpro.digital_key_core.domain.DigitalKeyConfiguration;
import com.disney.wdpro.digital_key_core.domain.DigitalKeyManager;
import com.disney.wdpro.digital_key_core.domain.DigitalKeyManagerImpl;
import com.disney.wdpro.digital_key_core.mobilekeys.ReaderPayloadHelper;
import com.disney.wdpro.digital_key_core.utils.DateTimeUtils;
import com.disney.wdpro.digital_key_core.utils.DeviceUtils;
import com.disney.wdpro.digital_key_core.utils.ErrorCodeUtils;
import com.disney.wdpro.digital_key_core.utils.NewRelicUtils;
import com.disney.wdpro.digital_key_core.utils.PreferencesUtils;
import com.disney.wdpro.digital_key_core.utils.ServiceUtils;
import com.disney.wdpro.digital_key_core.utils.SilentPushUtils;
import com.disney.wdpro.digital_key_core.utils.SystemTime;
import com.disney.wdpro.digital_key_core.utils.SystemTimeImpl;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.squareup.otto.StickyEventBus;
import dagger.Module;
import dagger.Provides;
import java.util.Arrays;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DigitalKeyModule.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0007J\u0080\u0001\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\b2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)H\u0007J\u0010\u0010*\u001a\u00020\u001c2\u0006\u0010+\u001a\u00020,H\u0007J\u0010\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u000200H\u0007J\b\u00101\u001a\u000200H\u0007J\u0010\u00102\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u000203H\u0007J \u00104\u001a\u0002032\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u00105\u001a\u00020\u00042\u0006\u00106\u001a\u000207H\u0007J\u0010\u00108\u001a\u00020)2\u0006\u0010\u0011\u001a\u00020\u0012H\u0007J\u0010\u00109\u001a\u00020%2\u0006\u0010\u0011\u001a\u00020\u0012H\u0007J\u0010\u0010:\u001a\u00020\"2\u0006\u0010\u0017\u001a\u000203H\u0007J\u0018\u0010;\u001a\u0002072\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\b\u0010<\u001a\u00020'H\u0007J\b\u0010=\u001a\u00020\fH\u0007¨\u0006>"}, d2 = {"Lcom/disney/wdpro/digital_key_core/di/DigitalKeyModule;", "", "()V", "provideApiConfiguration", "Lcom/assaabloy/mobilekeys/api/ApiConfiguration;", "configuration", "Lcom/disney/wdpro/digital_key_core/domain/DigitalKeyConfiguration;", "provideBleController", "Lcom/disney/wdpro/digital_key_core/domain/BleController;", "preferencesUtils", "Lcom/disney/wdpro/digital_key_core/utils/PreferencesUtils;", "systemTime", "Lcom/disney/wdpro/digital_key_core/utils/SystemTime;", "provideDigitalKeyManager", "Lcom/disney/wdpro/digital_key_core/domain/DigitalKeyManager;", "deviceUtils", "Lcom/disney/wdpro/digital_key_core/utils/DeviceUtils;", "context", "Landroid/content/Context;", "serviceUtils", "Lcom/disney/wdpro/digital_key_core/utils/ServiceUtils;", "dateTimeUtils", "Lcom/disney/wdpro/digital_key_core/utils/DateTimeUtils;", "mobileKeysApi", "Lcom/assaabloy/mobilekeys/api/MobileKeys;", "bus", "Lcom/squareup/otto/StickyEventBus;", "errorCodeUtils", "Lcom/disney/wdpro/digital_key_core/utils/ErrorCodeUtils;", "bluetoothController", "Lcom/disney/wdpro/digital_key_core/domain/BluetoothController;", "bluetoothStateChangeReceiver", "Lcom/disney/wdpro/digital_key_core/domain/BluetoothStateChangeReceiver;", "readerConnectionController", "Lcom/assaabloy/mobilekeys/api/ReaderConnectionController;", "bleController", "readerConnectionCallback", "Lcom/assaabloy/mobilekeys/api/ble/ReaderConnectionCallback;", "silentPushUtils", "Lcom/disney/wdpro/digital_key_core/utils/SilentPushUtils;", "newRelicUtils", "Lcom/disney/wdpro/digital_key_core/utils/NewRelicUtils;", "provideErrorCodeUtils", "readerPayloadHelper", "Lcom/disney/wdpro/digital_key_core/mobilekeys/ReaderPayloadHelper;", "provideGson", "Lcom/google/gson/Gson;", "gsonBuilder", "Lcom/google/gson/GsonBuilder;", "provideGsonBuilder", "provideMobileKeys", "Lcom/assaabloy/mobilekeys/api/MobileKeysApi;", "provideMobileKeysApi", "apiConfiguration", "scanConfiguration", "Lcom/assaabloy/mobilekeys/api/ble/ScanConfiguration;", "provideNewRelicUtil", "provideReaderConnectionCallback", "provideReaderConnectionController", "provideScanConfiguration", "provideSilentPushUtils", "provideSystemTime", "digital-key-core_release"}, k = 1, mv = {1, 8, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
@Module
public final class DigitalKeyModule {
    @Provides
    @Singleton
    public final MobileKeysApi provideMobileKeysApi(Context context, ApiConfiguration apiConfiguration, ScanConfiguration scanConfiguration) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(apiConfiguration, "apiConfiguration");
        Intrinsics.checkNotNullParameter(scanConfiguration, "scanConfiguration");
        MobileKeysApi mobileKeysApi = MobileKeysApi.getInstance();
        if (!mobileKeysApi.isInitialized()) {
            mobileKeysApi.initialize(context, apiConfiguration, scanConfiguration);
        }
        Intrinsics.checkNotNullExpressionValue(mobileKeysApi, "mobileKeysApi");
        return mobileKeysApi;
    }

    @Provides
    @Singleton
    public final ScanConfiguration provideScanConfiguration(Context context, DigitalKeyConfiguration configuration) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        OpeningTrigger[] openingTriggerArr = {new TapOpeningTrigger(context)};
        Integer[] lockServiceCodes = configuration.getLockServiceCodes();
        ScanConfiguration scanConfigurationBuild = new ScanConfiguration.Builder(openingTriggerArr, (Integer[]) Arrays.copyOf(lockServiceCodes, lockServiceCodes.length)).setRssiSensitivity(RssiSensitivity.HIGH).setScanMode(ScanMode.OPTIMIZE_PERFORMANCE).setAllowBackgroundScanning(true).build();
        Intrinsics.checkNotNullExpressionValue(scanConfigurationBuild, "Builder(\n            arr…rue)\n            .build()");
        return scanConfigurationBuild;
    }

    @Provides
    @Singleton
    public final ReaderConnectionCallback provideReaderConnectionCallback(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new ReaderConnectionCallback(context);
    }

    @Provides
    @Singleton
    public final ApiConfiguration provideApiConfiguration(DigitalKeyConfiguration configuration) {
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        ApiConfiguration apiConfigurationBuild = new ApiConfiguration.Builder().setApplicationId(configuration.getApplicationId()).setApplicationDescription(String.format("%s-%s", "1.0", "ESERVICES-4120")).build();
        Intrinsics.checkNotNullExpressionValue(apiConfigurationBuild, "Builder()\n            .s…0\"))\n            .build()");
        return apiConfigurationBuild;
    }

    @Provides
    @Singleton
    public final MobileKeys provideMobileKeys(MobileKeysApi mobileKeysApi) {
        Intrinsics.checkNotNullParameter(mobileKeysApi, "mobileKeysApi");
        MobileKeys mobileKeys = mobileKeysApi.getMobileKeys();
        Intrinsics.checkNotNullExpressionValue(mobileKeys, "mobileKeysApi.mobileKeys");
        return mobileKeys;
    }

    @Provides
    @Singleton
    public final ErrorCodeUtils provideErrorCodeUtils(ReaderPayloadHelper readerPayloadHelper) {
        Intrinsics.checkNotNullParameter(readerPayloadHelper, "readerPayloadHelper");
        return new ErrorCodeUtils(readerPayloadHelper);
    }

    @Provides
    @Singleton
    public final DigitalKeyManager provideDigitalKeyManager(DeviceUtils deviceUtils, Context context, PreferencesUtils preferencesUtils, ServiceUtils serviceUtils, DateTimeUtils dateTimeUtils, MobileKeys mobileKeysApi, StickyEventBus bus, ErrorCodeUtils errorCodeUtils, BluetoothController bluetoothController, BluetoothStateChangeReceiver bluetoothStateChangeReceiver, ReaderConnectionController readerConnectionController, BleController bleController, ReaderConnectionCallback readerConnectionCallback, SilentPushUtils silentPushUtils, NewRelicUtils newRelicUtils) {
        Intrinsics.checkNotNullParameter(deviceUtils, "deviceUtils");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(preferencesUtils, "preferencesUtils");
        Intrinsics.checkNotNullParameter(serviceUtils, "serviceUtils");
        Intrinsics.checkNotNullParameter(dateTimeUtils, "dateTimeUtils");
        Intrinsics.checkNotNullParameter(mobileKeysApi, "mobileKeysApi");
        Intrinsics.checkNotNullParameter(bus, "bus");
        Intrinsics.checkNotNullParameter(errorCodeUtils, "errorCodeUtils");
        Intrinsics.checkNotNullParameter(bluetoothController, "bluetoothController");
        Intrinsics.checkNotNullParameter(bluetoothStateChangeReceiver, "bluetoothStateChangeReceiver");
        Intrinsics.checkNotNullParameter(readerConnectionController, "readerConnectionController");
        Intrinsics.checkNotNullParameter(bleController, "bleController");
        Intrinsics.checkNotNullParameter(readerConnectionCallback, "readerConnectionCallback");
        Intrinsics.checkNotNullParameter(silentPushUtils, "silentPushUtils");
        Intrinsics.checkNotNullParameter(newRelicUtils, "newRelicUtils");
        return new DigitalKeyManagerImpl(deviceUtils, context, preferencesUtils, serviceUtils, dateTimeUtils, mobileKeysApi, bus, errorCodeUtils, bluetoothController, bluetoothStateChangeReceiver, readerConnectionController, bleController, readerConnectionCallback, silentPushUtils, newRelicUtils);
    }

    @Provides
    @Singleton
    public final BleController provideBleController(PreferencesUtils preferencesUtils, SystemTime systemTime) {
        Intrinsics.checkNotNullParameter(preferencesUtils, "preferencesUtils");
        Intrinsics.checkNotNullParameter(systemTime, "systemTime");
        return new BleControllerImpl(preferencesUtils, systemTime);
    }

    @Provides
    @Singleton
    public final ReaderConnectionController provideReaderConnectionController(MobileKeysApi mobileKeysApi) {
        Intrinsics.checkNotNullParameter(mobileKeysApi, "mobileKeysApi");
        ReaderConnectionController readerConnectionController = mobileKeysApi.getReaderConnectionController();
        Intrinsics.checkNotNullExpressionValue(readerConnectionController, "mobileKeysApi.readerConnectionController");
        return readerConnectionController;
    }

    @Provides
    @Singleton
    public final NewRelicUtils provideNewRelicUtil(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new NewRelicUtils(context);
    }

    @Provides
    @Singleton
    public final GsonBuilder provideGsonBuilder() {
        return new GsonBuilder();
    }

    @Provides
    @Singleton
    public final SystemTime provideSystemTime() {
        return new SystemTimeImpl();
    }

    @Provides
    @Singleton
    public final Gson provideGson(GsonBuilder gsonBuilder) {
        Intrinsics.checkNotNullParameter(gsonBuilder, "gsonBuilder");
        Gson gsonCreate = gsonBuilder.create();
        Intrinsics.checkNotNullExpressionValue(gsonCreate, "gsonBuilder.create()");
        return gsonCreate;
    }

    @Provides
    @Singleton
    public final SilentPushUtils provideSilentPushUtils() {
        return new SilentPushUtils();
    }
}
