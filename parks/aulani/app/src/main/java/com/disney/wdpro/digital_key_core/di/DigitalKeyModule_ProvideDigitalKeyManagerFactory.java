package com.disney.wdpro.digital_key_core.di;

import android.content.Context;
import com.assaabloy.mobilekeys.api.MobileKeys;
import com.assaabloy.mobilekeys.api.ReaderConnectionController;
import com.assaabloy.mobilekeys.api.ble.ReaderConnectionCallback;
import com.disney.wdpro.digital_key_core.domain.BleController;
import com.disney.wdpro.digital_key_core.domain.BluetoothController;
import com.disney.wdpro.digital_key_core.domain.BluetoothStateChangeReceiver;
import com.disney.wdpro.digital_key_core.domain.DigitalKeyManager;
import com.disney.wdpro.digital_key_core.utils.DateTimeUtils;
import com.disney.wdpro.digital_key_core.utils.DeviceUtils;
import com.disney.wdpro.digital_key_core.utils.ErrorCodeUtils;
import com.disney.wdpro.digital_key_core.utils.NewRelicUtils;
import com.disney.wdpro.digital_key_core.utils.PreferencesUtils;
import com.disney.wdpro.digital_key_core.utils.ServiceUtils;
import com.disney.wdpro.digital_key_core.utils.SilentPushUtils;
import com.squareup.otto.StickyEventBus;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class DigitalKeyModule_ProvideDigitalKeyManagerFactory implements Factory<DigitalKeyManager> {
    private final Provider<BleController> bleControllerProvider;
    private final Provider<BluetoothController> bluetoothControllerProvider;
    private final Provider<BluetoothStateChangeReceiver> bluetoothStateChangeReceiverProvider;
    private final Provider<StickyEventBus> busProvider;
    private final Provider<Context> contextProvider;
    private final Provider<DateTimeUtils> dateTimeUtilsProvider;
    private final Provider<DeviceUtils> deviceUtilsProvider;
    private final Provider<ErrorCodeUtils> errorCodeUtilsProvider;
    private final Provider<MobileKeys> mobileKeysApiProvider;
    private final DigitalKeyModule module;
    private final Provider<NewRelicUtils> newRelicUtilsProvider;
    private final Provider<PreferencesUtils> preferencesUtilsProvider;
    private final Provider<ReaderConnectionCallback> readerConnectionCallbackProvider;
    private final Provider<ReaderConnectionController> readerConnectionControllerProvider;
    private final Provider<ServiceUtils> serviceUtilsProvider;
    private final Provider<SilentPushUtils> silentPushUtilsProvider;

    public DigitalKeyModule_ProvideDigitalKeyManagerFactory(DigitalKeyModule digitalKeyModule, Provider<DeviceUtils> provider, Provider<Context> provider2, Provider<PreferencesUtils> provider3, Provider<ServiceUtils> provider4, Provider<DateTimeUtils> provider5, Provider<MobileKeys> provider6, Provider<StickyEventBus> provider7, Provider<ErrorCodeUtils> provider8, Provider<BluetoothController> provider9, Provider<BluetoothStateChangeReceiver> provider10, Provider<ReaderConnectionController> provider11, Provider<BleController> provider12, Provider<ReaderConnectionCallback> provider13, Provider<SilentPushUtils> provider14, Provider<NewRelicUtils> provider15) {
        this.module = digitalKeyModule;
        this.deviceUtilsProvider = provider;
        this.contextProvider = provider2;
        this.preferencesUtilsProvider = provider3;
        this.serviceUtilsProvider = provider4;
        this.dateTimeUtilsProvider = provider5;
        this.mobileKeysApiProvider = provider6;
        this.busProvider = provider7;
        this.errorCodeUtilsProvider = provider8;
        this.bluetoothControllerProvider = provider9;
        this.bluetoothStateChangeReceiverProvider = provider10;
        this.readerConnectionControllerProvider = provider11;
        this.bleControllerProvider = provider12;
        this.readerConnectionCallbackProvider = provider13;
        this.silentPushUtilsProvider = provider14;
        this.newRelicUtilsProvider = provider15;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DigitalKeyManager m470get() {
        return provideInstance(this.module, this.deviceUtilsProvider, this.contextProvider, this.preferencesUtilsProvider, this.serviceUtilsProvider, this.dateTimeUtilsProvider, this.mobileKeysApiProvider, this.busProvider, this.errorCodeUtilsProvider, this.bluetoothControllerProvider, this.bluetoothStateChangeReceiverProvider, this.readerConnectionControllerProvider, this.bleControllerProvider, this.readerConnectionCallbackProvider, this.silentPushUtilsProvider, this.newRelicUtilsProvider);
    }

    public static DigitalKeyManager provideInstance(DigitalKeyModule digitalKeyModule, Provider<DeviceUtils> provider, Provider<Context> provider2, Provider<PreferencesUtils> provider3, Provider<ServiceUtils> provider4, Provider<DateTimeUtils> provider5, Provider<MobileKeys> provider6, Provider<StickyEventBus> provider7, Provider<ErrorCodeUtils> provider8, Provider<BluetoothController> provider9, Provider<BluetoothStateChangeReceiver> provider10, Provider<ReaderConnectionController> provider11, Provider<BleController> provider12, Provider<ReaderConnectionCallback> provider13, Provider<SilentPushUtils> provider14, Provider<NewRelicUtils> provider15) {
        return proxyProvideDigitalKeyManager(digitalKeyModule, (DeviceUtils) provider.get(), (Context) provider2.get(), (PreferencesUtils) provider3.get(), (ServiceUtils) provider4.get(), (DateTimeUtils) provider5.get(), (MobileKeys) provider6.get(), (StickyEventBus) provider7.get(), (ErrorCodeUtils) provider8.get(), (BluetoothController) provider9.get(), (BluetoothStateChangeReceiver) provider10.get(), (ReaderConnectionController) provider11.get(), (BleController) provider12.get(), (ReaderConnectionCallback) provider13.get(), (SilentPushUtils) provider14.get(), (NewRelicUtils) provider15.get());
    }

    public static DigitalKeyModule_ProvideDigitalKeyManagerFactory create(DigitalKeyModule digitalKeyModule, Provider<DeviceUtils> provider, Provider<Context> provider2, Provider<PreferencesUtils> provider3, Provider<ServiceUtils> provider4, Provider<DateTimeUtils> provider5, Provider<MobileKeys> provider6, Provider<StickyEventBus> provider7, Provider<ErrorCodeUtils> provider8, Provider<BluetoothController> provider9, Provider<BluetoothStateChangeReceiver> provider10, Provider<ReaderConnectionController> provider11, Provider<BleController> provider12, Provider<ReaderConnectionCallback> provider13, Provider<SilentPushUtils> provider14, Provider<NewRelicUtils> provider15) {
        return new DigitalKeyModule_ProvideDigitalKeyManagerFactory(digitalKeyModule, provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10, provider11, provider12, provider13, provider14, provider15);
    }

    public static DigitalKeyManager proxyProvideDigitalKeyManager(DigitalKeyModule digitalKeyModule, DeviceUtils deviceUtils, Context context, PreferencesUtils preferencesUtils, ServiceUtils serviceUtils, DateTimeUtils dateTimeUtils, MobileKeys mobileKeys, StickyEventBus stickyEventBus, ErrorCodeUtils errorCodeUtils, BluetoothController bluetoothController, BluetoothStateChangeReceiver bluetoothStateChangeReceiver, ReaderConnectionController readerConnectionController, BleController bleController, ReaderConnectionCallback readerConnectionCallback, SilentPushUtils silentPushUtils, NewRelicUtils newRelicUtils) {
        return (DigitalKeyManager) Preconditions.checkNotNull(digitalKeyModule.provideDigitalKeyManager(deviceUtils, context, preferencesUtils, serviceUtils, dateTimeUtils, mobileKeys, stickyEventBus, errorCodeUtils, bluetoothController, bluetoothStateChangeReceiver, readerConnectionController, bleController, readerConnectionCallback, silentPushUtils, newRelicUtils), "Cannot return null from a non-@Nullable @Provides method");
    }
}
