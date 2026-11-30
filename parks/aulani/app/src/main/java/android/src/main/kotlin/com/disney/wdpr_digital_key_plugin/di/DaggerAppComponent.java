package android.src.main.kotlin.com.disney.wdpr_digital_key_plugin.di;

import com.assaabloy.mobilekeys.api.ApiConfiguration;
import com.assaabloy.mobilekeys.api.MobileKeys;
import com.assaabloy.mobilekeys.api.MobileKeysApi;
import com.assaabloy.mobilekeys.api.ReaderConnectionController;
import com.assaabloy.mobilekeys.api.ble.ReaderConnectionCallback;
import com.assaabloy.mobilekeys.api.ble.ScanConfiguration;
import com.disney.wdpr_digital_key_plugin.WdprDigitalKeyPlugin;
import com.disney.wdpr_digital_key_plugin.WdprDigitalKeyPlugin_MembersInjector;
import com.disney.wdpr_digital_key_plugin.controller.DigitalKeyPluginController;
import com.disney.wdpr_digital_key_plugin.controller.DigitalKeyPluginController_Factory;
import com.disney.wdpr_digital_key_plugin.controller.FlutterMethodHandler_Factory;
import com.disney.wdpr_digital_key_plugin.controller.StateHandler_Factory;
import com.disney.wdpr_digital_key_plugin.di.DigitalKeyPluginComponent;
import com.disney.wdpr_digital_key_plugin.utils.DateUtils_Factory;
import com.disney.wdpro.commons.Time;
import com.disney.wdpro.digital_key_core.di.DigitalKeyComponent;
import com.disney.wdpro.digital_key_core.di.DigitalKeyModule;
import com.disney.wdpro.digital_key_core.di.DigitalKeyModule_ProvideApiConfigurationFactory;
import com.disney.wdpro.digital_key_core.di.DigitalKeyModule_ProvideBleControllerFactory;
import com.disney.wdpro.digital_key_core.di.DigitalKeyModule_ProvideDigitalKeyManagerFactory;
import com.disney.wdpro.digital_key_core.di.DigitalKeyModule_ProvideErrorCodeUtilsFactory;
import com.disney.wdpro.digital_key_core.di.DigitalKeyModule_ProvideGsonBuilderFactory;
import com.disney.wdpro.digital_key_core.di.DigitalKeyModule_ProvideGsonFactory;
import com.disney.wdpro.digital_key_core.di.DigitalKeyModule_ProvideMobileKeysApiFactory;
import com.disney.wdpro.digital_key_core.di.DigitalKeyModule_ProvideMobileKeysFactory;
import com.disney.wdpro.digital_key_core.di.DigitalKeyModule_ProvideNewRelicUtilFactory;
import com.disney.wdpro.digital_key_core.di.DigitalKeyModule_ProvideReaderConnectionCallbackFactory;
import com.disney.wdpro.digital_key_core.di.DigitalKeyModule_ProvideReaderConnectionControllerFactory;
import com.disney.wdpro.digital_key_core.di.DigitalKeyModule_ProvideScanConfigurationFactory;
import com.disney.wdpro.digital_key_core.di.DigitalKeyModule_ProvideSilentPushUtilsFactory;
import com.disney.wdpro.digital_key_core.di.DigitalKeyModule_ProvideSystemTimeFactory;
import com.disney.wdpro.digital_key_core.di.KeyCommonsComponent;
import com.disney.wdpro.digital_key_core.di.KeyCommonsModule;
import com.disney.wdpro.digital_key_core.di.KeyCommonsModule_ProvideBusFactory;
import com.disney.wdpro.digital_key_core.di.KeyCommonsModule_ProvideStickyBusFactory;
import com.disney.wdpro.digital_key_core.domain.BleController;
import com.disney.wdpro.digital_key_core.domain.BluetoothController_Factory;
import com.disney.wdpro.digital_key_core.domain.BluetoothStateChangeReceiver_Factory;
import com.disney.wdpro.digital_key_core.domain.DigitalKeyConfiguration;
import com.disney.wdpro.digital_key_core.domain.DigitalKeyManager;
import com.disney.wdpro.digital_key_core.mobilekeys.ReaderPayloadHelper_Factory;
import com.disney.wdpro.digital_key_core.services.ActivationService;
import com.disney.wdpro.digital_key_core.services.ActivationService_MembersInjector;
import com.disney.wdpro.digital_key_core.services.DigitalKeyService;
import com.disney.wdpro.digital_key_core.services.DigitalKeyService_MembersInjector;
import com.disney.wdpro.digital_key_core.utils.DateTimeUtils_Factory;
import com.disney.wdpro.digital_key_core.utils.DeviceUtils;
import com.disney.wdpro.digital_key_core.utils.DeviceUtils_Factory;
import com.disney.wdpro.digital_key_core.utils.ErrorCodeUtils;
import com.disney.wdpro.digital_key_core.utils.NewRelicUtils;
import com.disney.wdpro.digital_key_core.utils.PreferencesUtils;
import com.disney.wdpro.digital_key_core.utils.PreferencesUtils_Factory;
import com.disney.wdpro.digital_key_core.utils.ServiceUtils_Factory;
import com.disney.wdpro.digital_key_core.utils.SilentPushUtils;
import com.disney.wdpro.digital_key_core.utils.SystemTime;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.squareup.otto.Bus;
import com.squareup.otto.StickyEventBus;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
public final class DaggerAppComponent implements AppComponent {
    private AppModule appModule;
    private DateTimeUtils_Factory dateTimeUtilsProvider;
    private DeviceUtils_Factory deviceUtilsProvider;
    private Provider<DigitalKeyPluginController> digitalKeyPluginControllerProvider;
    private FlutterMethodHandler_Factory flutterMethodHandlerProvider;
    private PreferencesUtils_Factory preferencesUtilsProvider;
    private Provider<ApiConfiguration> provideApiConfigurationProvider;
    private Provider<BleController> provideBleControllerProvider;
    private Provider<Bus> provideBusProvider;
    private AppModule_ProvideContextFactory provideContextProvider;
    private Provider<DigitalKeyConfiguration> provideDigitalKeyConfigurationProvider;
    private Provider<DigitalKeyManager> provideDigitalKeyManagerProvider;
    private Provider<ErrorCodeUtils> provideErrorCodeUtilsProvider;
    private Provider<GsonBuilder> provideGsonBuilderProvider;
    private Provider<Gson> provideGsonProvider;
    private Provider<MobileKeysApi> provideMobileKeysApiProvider;
    private Provider<MobileKeys> provideMobileKeysProvider;
    private Provider<NewRelicUtils> provideNewRelicUtilProvider;
    private Provider<ReaderConnectionCallback> provideReaderConnectionCallbackProvider;
    private Provider<ReaderConnectionController> provideReaderConnectionControllerProvider;
    private Provider<ScanConfiguration> provideScanConfigurationProvider;
    private Provider<SilentPushUtils> provideSilentPushUtilsProvider;
    private Provider<StickyEventBus> provideStickyBusProvider;
    private Provider<SystemTime> provideSystemTimeProvider;
    private Provider<Time> providesTimeProvider;
    private ServiceUtils_Factory serviceUtilsProvider;

    public static final class Builder {
        private AppModule appModule;
        private DigitalKeyModule digitalKeyModule;
        private KeyCommonsModule keyCommonsModule;

        /* JADX INFO: renamed from: -$$Nest$fgetappModule, reason: not valid java name */
        static /* bridge */ /* synthetic */ AppModule m10$$Nest$fgetappModule(Builder r0) {
            return r0.appModule;
        }

        /* JADX INFO: renamed from: -$$Nest$fgetdigitalKeyModule, reason: not valid java name */
        static /* bridge */ /* synthetic */ DigitalKeyModule m11$$Nest$fgetdigitalKeyModule(Builder r0) {
            return r0.digitalKeyModule;
        }

        /* JADX INFO: renamed from: -$$Nest$fgetkeyCommonsModule, reason: not valid java name */
        static /* bridge */ /* synthetic */ KeyCommonsModule m12$$Nest$fgetkeyCommonsModule(Builder r0) {
            return r0.keyCommonsModule;
        }

        /* synthetic */ Builder(DaggerAppComponentIA r1) {
            this();
        }

        private Builder() {
        }

        public AppComponent build() {
            if (this.digitalKeyModule != null) goto L6;
            this.digitalKeyModule = new DigitalKeyModule();
        L6:
            if (this.appModule == null) goto L13;
            if (this.keyCommonsModule != null) goto L11;
            this.keyCommonsModule = new KeyCommonsModule();
        L11:
            return new DaggerAppComponent(this, null);
        L13:
            throw new IllegalStateException(AppModule.class.getCanonicalName() + " must be set");
        }

        public Builder appModule(AppModule r1) {
            this.appModule = (AppModule) Preconditions.checkNotNull(r1);
            return this;
        }

        public Builder digitalKeyModule(DigitalKeyModule r1) {
            this.digitalKeyModule = (DigitalKeyModule) Preconditions.checkNotNull(r1);
            return this;
        }

        public Builder keyCommonsModule(KeyCommonsModule r1) {
            this.keyCommonsModule = (KeyCommonsModule) Preconditions.checkNotNull(r1);
            return this;
        }
    }

    private final class DigitalKeyComponentImpl implements DigitalKeyComponent {
        final /* synthetic */ DaggerAppComponent this$0;

        /* synthetic */ DigitalKeyComponentImpl(DaggerAppComponent r1, DaggerAppComponentIA r2) {
            this(r1);
        }

        private DigitalKeyComponentImpl(DaggerAppComponent r1) {
            this.this$0 = r1;
        }

        public void inject(DigitalKeyService r1) {
            injectDigitalKeyService(r1);
        }

        public void inject(ActivationService r1) {
            injectActivationService(r1);
        }

        private DigitalKeyService injectDigitalKeyService(DigitalKeyService r2) {
            DigitalKeyService_MembersInjector.injectDeviceUtils(r2, DaggerAppComponent.m8$$Nest$mgetDeviceUtils(this.this$0));
            DigitalKeyService_MembersInjector.injectMobileKeys(r2, (MobileKeys) DaggerAppComponent.m5$$Nest$fgetprovideMobileKeysProvider(this.this$0).get());
            DigitalKeyService_MembersInjector.injectPreferencesUtils(r2, DaggerAppComponent.m9$$Nest$mgetPreferencesUtils(this.this$0));
            DigitalKeyService_MembersInjector.injectErrorCodeUtils(r2, (ErrorCodeUtils) DaggerAppComponent.m4$$Nest$fgetprovideErrorCodeUtilsProvider(this.this$0).get());
            DigitalKeyService_MembersInjector.injectNewRelicUtils(r2, (NewRelicUtils) DaggerAppComponent.m6$$Nest$fgetprovideNewRelicUtilProvider(this.this$0).get());
            return r2;
        }

        private ActivationService injectActivationService(ActivationService r2) {
            ActivationService_MembersInjector.injectMobileKeys(r2, (MobileKeys) DaggerAppComponent.m5$$Nest$fgetprovideMobileKeysProvider(this.this$0).get());
            ActivationService_MembersInjector.injectPreferencesUtils(r2, DaggerAppComponent.m9$$Nest$mgetPreferencesUtils(this.this$0));
            ActivationService_MembersInjector.injectDeviceUtils(r2, DaggerAppComponent.m8$$Nest$mgetDeviceUtils(this.this$0));
            ActivationService_MembersInjector.injectNewRelicUtils(r2, (NewRelicUtils) DaggerAppComponent.m6$$Nest$fgetprovideNewRelicUtilProvider(this.this$0).get());
            ActivationService_MembersInjector.injectErrorCodeUtils(r2, (ErrorCodeUtils) DaggerAppComponent.m4$$Nest$fgetprovideErrorCodeUtilsProvider(this.this$0).get());
            return r2;
        }
    }

    private final class DigitalKeyPluginComponentImpl implements DigitalKeyPluginComponent {
        final /* synthetic */ DaggerAppComponent this$0;

        /* synthetic */ DigitalKeyPluginComponentImpl(DaggerAppComponent r1, DaggerAppComponentIA r2) {
            this(r1);
        }

        private DigitalKeyPluginComponentImpl(DaggerAppComponent r1) {
            this.this$0 = r1;
        }

        public void inject(WdprDigitalKeyPlugin r1) {
            injectWdprDigitalKeyPlugin(r1);
        }

        private WdprDigitalKeyPlugin injectWdprDigitalKeyPlugin(WdprDigitalKeyPlugin r1) {
            WdprDigitalKeyPlugin_MembersInjector.injectController(r1, (DigitalKeyPluginController) DaggerAppComponent.m3$$Nest$fgetdigitalKeyPluginControllerProvider(this.this$0).get());
            return r1;
        }
    }

    private final class KeyCommonsComponentImpl implements KeyCommonsComponent {
        final /* synthetic */ DaggerAppComponent this$0;

        /* synthetic */ KeyCommonsComponentImpl(DaggerAppComponent r1, DaggerAppComponentIA r2) {
            this(r1);
        }

        private KeyCommonsComponentImpl(DaggerAppComponent r1) {
            this.this$0 = r1;
        }

        public StickyEventBus getStickyEventBus() {
            return (StickyEventBus) DaggerAppComponent.m7$$Nest$fgetprovideStickyBusProvider(this.this$0).get();
        }
    }

    /* JADX INFO: renamed from: -$$Nest$fgetdigitalKeyPluginControllerProvider, reason: not valid java name */
    static /* bridge */ /* synthetic */ Provider m3$$Nest$fgetdigitalKeyPluginControllerProvider(DaggerAppComponent r0) {
        return r0.digitalKeyPluginControllerProvider;
    }

    /* JADX INFO: renamed from: -$$Nest$fgetprovideErrorCodeUtilsProvider, reason: not valid java name */
    static /* bridge */ /* synthetic */ Provider m4$$Nest$fgetprovideErrorCodeUtilsProvider(DaggerAppComponent r0) {
        return r0.provideErrorCodeUtilsProvider;
    }

    /* JADX INFO: renamed from: -$$Nest$fgetprovideMobileKeysProvider, reason: not valid java name */
    static /* bridge */ /* synthetic */ Provider m5$$Nest$fgetprovideMobileKeysProvider(DaggerAppComponent r0) {
        return r0.provideMobileKeysProvider;
    }

    /* JADX INFO: renamed from: -$$Nest$fgetprovideNewRelicUtilProvider, reason: not valid java name */
    static /* bridge */ /* synthetic */ Provider m6$$Nest$fgetprovideNewRelicUtilProvider(DaggerAppComponent r0) {
        return r0.provideNewRelicUtilProvider;
    }

    /* JADX INFO: renamed from: -$$Nest$fgetprovideStickyBusProvider, reason: not valid java name */
    static /* bridge */ /* synthetic */ Provider m7$$Nest$fgetprovideStickyBusProvider(DaggerAppComponent r0) {
        return r0.provideStickyBusProvider;
    }

    /* JADX INFO: renamed from: -$$Nest$mgetDeviceUtils, reason: not valid java name */
    static /* bridge */ /* synthetic */ DeviceUtils m8$$Nest$mgetDeviceUtils(DaggerAppComponent r0) {
        return r0.getDeviceUtils();
    }

    /* JADX INFO: renamed from: -$$Nest$mgetPreferencesUtils, reason: not valid java name */
    static /* bridge */ /* synthetic */ PreferencesUtils m9$$Nest$mgetPreferencesUtils(DaggerAppComponent r0) {
        return r0.getPreferencesUtils();
    }

    /* synthetic */ DaggerAppComponent(Builder r1, DaggerAppComponentIA r2) {
        this(r1);
    }

    private DaggerAppComponent(Builder r1) {
        initialize(r1);
    }

    public static Builder builder() {
        return new Builder(null);
    }

    private DeviceUtils getDeviceUtils() {
        return new DeviceUtils(AppModule_ProvideContextFactory.proxyProvideContext(this.appModule));
    }

    private PreferencesUtils getPreferencesUtils() {
        return new PreferencesUtils(AppModule_ProvideContextFactory.proxyProvideContext(this.appModule), (Gson) this.provideGsonProvider.get());
    }

    private void initialize(Builder r19) {
        AppModule_ProvideContextFactory r1 = AppModule_ProvideContextFactory.create(Builder.m10$$Nest$fgetappModule(r19));
        this.provideContextProvider = r1;
        this.deviceUtilsProvider = DeviceUtils_Factory.create(r1);
        this.provideGsonBuilderProvider = DoubleCheck.provider(DigitalKeyModule_ProvideGsonBuilderFactory.create(Builder.m11$$Nest$fgetdigitalKeyModule(r19)));
        Provider<Gson> r2 = DoubleCheck.provider(DigitalKeyModule_ProvideGsonFactory.create(Builder.m11$$Nest$fgetdigitalKeyModule(r19), this.provideGsonBuilderProvider));
        this.provideGsonProvider = r2;
        this.preferencesUtilsProvider = PreferencesUtils_Factory.create(this.provideContextProvider, r2);
        this.serviceUtilsProvider = ServiceUtils_Factory.create(this.provideContextProvider);
        Provider<Time> r3 = DoubleCheck.provider(AppModule_ProvidesTimeFactory.create(Builder.m10$$Nest$fgetappModule(r19)));
        this.providesTimeProvider = r3;
        this.dateTimeUtilsProvider = DateTimeUtils_Factory.create(this.provideContextProvider, r3);
        this.provideDigitalKeyConfigurationProvider = DoubleCheck.provider(AppModule_ProvideDigitalKeyConfigurationFactory.create(Builder.m10$$Nest$fgetappModule(r19)));
        this.provideApiConfigurationProvider = DoubleCheck.provider(DigitalKeyModule_ProvideApiConfigurationFactory.create(Builder.m11$$Nest$fgetdigitalKeyModule(r19), this.provideDigitalKeyConfigurationProvider));
        this.provideScanConfigurationProvider = DoubleCheck.provider(DigitalKeyModule_ProvideScanConfigurationFactory.create(Builder.m11$$Nest$fgetdigitalKeyModule(r19), this.provideContextProvider, this.provideDigitalKeyConfigurationProvider));
        this.provideMobileKeysApiProvider = DoubleCheck.provider(DigitalKeyModule_ProvideMobileKeysApiFactory.create(Builder.m11$$Nest$fgetdigitalKeyModule(r19), this.provideContextProvider, this.provideApiConfigurationProvider, this.provideScanConfigurationProvider));
        this.provideMobileKeysProvider = DoubleCheck.provider(DigitalKeyModule_ProvideMobileKeysFactory.create(Builder.m11$$Nest$fgetdigitalKeyModule(r19), this.provideMobileKeysApiProvider));
        this.provideBusProvider = DoubleCheck.provider(KeyCommonsModule_ProvideBusFactory.create(Builder.m12$$Nest$fgetkeyCommonsModule(r19)));
        this.provideStickyBusProvider = DoubleCheck.provider(KeyCommonsModule_ProvideStickyBusFactory.create(Builder.m12$$Nest$fgetkeyCommonsModule(r19), this.provideBusProvider));
        this.provideErrorCodeUtilsProvider = DoubleCheck.provider(DigitalKeyModule_ProvideErrorCodeUtilsFactory.create(Builder.m11$$Nest$fgetdigitalKeyModule(r19), ReaderPayloadHelper_Factory.create()));
        this.provideReaderConnectionControllerProvider = DoubleCheck.provider(DigitalKeyModule_ProvideReaderConnectionControllerFactory.create(Builder.m11$$Nest$fgetdigitalKeyModule(r19), this.provideMobileKeysApiProvider));
        this.provideSystemTimeProvider = DoubleCheck.provider(DigitalKeyModule_ProvideSystemTimeFactory.create(Builder.m11$$Nest$fgetdigitalKeyModule(r19)));
        this.provideBleControllerProvider = DoubleCheck.provider(DigitalKeyModule_ProvideBleControllerFactory.create(Builder.m11$$Nest$fgetdigitalKeyModule(r19), this.preferencesUtilsProvider, this.provideSystemTimeProvider));
        this.provideReaderConnectionCallbackProvider = DoubleCheck.provider(DigitalKeyModule_ProvideReaderConnectionCallbackFactory.create(Builder.m11$$Nest$fgetdigitalKeyModule(r19), this.provideContextProvider));
        this.provideSilentPushUtilsProvider = DoubleCheck.provider(DigitalKeyModule_ProvideSilentPushUtilsFactory.create(Builder.m11$$Nest$fgetdigitalKeyModule(r19)));
        this.provideNewRelicUtilProvider = DoubleCheck.provider(DigitalKeyModule_ProvideNewRelicUtilFactory.create(Builder.m11$$Nest$fgetdigitalKeyModule(r19), this.provideContextProvider));
        this.provideDigitalKeyManagerProvider = DoubleCheck.provider(DigitalKeyModule_ProvideDigitalKeyManagerFactory.create(Builder.m11$$Nest$fgetdigitalKeyModule(r19), this.deviceUtilsProvider, this.provideContextProvider, this.preferencesUtilsProvider, this.serviceUtilsProvider, this.dateTimeUtilsProvider, this.provideMobileKeysProvider, this.provideStickyBusProvider, this.provideErrorCodeUtilsProvider, BluetoothController_Factory.create(), BluetoothStateChangeReceiver_Factory.create(), this.provideReaderConnectionControllerProvider, this.provideBleControllerProvider, this.provideReaderConnectionCallbackProvider, this.provideSilentPushUtilsProvider, this.provideNewRelicUtilProvider));
        this.flutterMethodHandlerProvider = FlutterMethodHandler_Factory.create(DateUtils_Factory.create(), this.provideDigitalKeyManagerProvider);
        this.digitalKeyPluginControllerProvider = DoubleCheck.provider(DigitalKeyPluginController_Factory.create(this.provideDigitalKeyManagerProvider, StateHandler_Factory.create(), this.flutterMethodHandlerProvider));
        this.appModule = Builder.m10$$Nest$fgetappModule(r19);
    }

    @Override // android.src.main.kotlin.com.disney.wdpr_digital_key_plugin.di.AppComponent
    public void inject(WdprDigitalKeyPlugin r1) {
        injectWdprDigitalKeyPlugin(r1);
    }

    @Override // android.src.main.kotlin.com.disney.wdpr_digital_key_plugin.di.AppComponent
    public DigitalKeyPluginComponent getDigitalKeyPluginComponent() {
        return new DigitalKeyPluginComponentImpl(this, null);
    }

    @Override // android.src.main.kotlin.com.disney.wdpr_digital_key_plugin.di.AppComponent
    public DigitalKeyComponent getDigitalKeyComponent() {
        return new DigitalKeyComponentImpl(this, null);
    }

    @Override // android.src.main.kotlin.com.disney.wdpr_digital_key_plugin.di.AppComponent
    public KeyCommonsComponent getKeyCommonsComponent() {
        return new KeyCommonsComponentImpl(this, null);
    }

    private WdprDigitalKeyPlugin injectWdprDigitalKeyPlugin(WdprDigitalKeyPlugin r1) {
        WdprDigitalKeyPlugin_MembersInjector.injectController(r1, (DigitalKeyPluginController) this.digitalKeyPluginControllerProvider.get());
        return r1;
    }
}
