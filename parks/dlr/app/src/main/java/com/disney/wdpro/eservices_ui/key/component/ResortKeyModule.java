package com.disney.wdpro.eservices_ui.key.component;

import android.content.Context;
import android.media.MediaPlayer;
import android.net.Uri;
import com.assaabloy.mobilekeys.api.ApiConfiguration;
import com.assaabloy.mobilekeys.api.MobileKeys;
import com.assaabloy.mobilekeys.api.MobileKeysApi;
import com.assaabloy.mobilekeys.api.ReaderConnectionController;
import com.assaabloy.mobilekeys.api.analytics.AnalyticsConfiguration;
import com.assaabloy.mobilekeys.api.ble.OpeningTrigger;
import com.assaabloy.mobilekeys.api.ble.ReaderConnectionCallback;
import com.assaabloy.mobilekeys.api.ble.RssiSensitivity;
import com.assaabloy.mobilekeys.api.ble.ScanConfiguration;
import com.assaabloy.mobilekeys.api.ble.ScanMode;
import com.assaabloy.mobilekeys.api.ble.TapOpeningTrigger;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.commons.deeplink.a0;
import com.disney.wdpro.commons.deeplink.i0;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.eservices_ui.commons.component.ResortConfiguration;
import com.disney.wdpro.eservices_ui.commons.manager.CommonsManager;
import com.disney.wdpro.eservices_ui.commons.manager.impl.CommonsManagerImpl;
import com.disney.wdpro.eservices_ui.key.business.ResortKeyApiClient;
import com.disney.wdpro.eservices_ui.key.business.ResortKeyApiClientImpl;
import com.disney.wdpro.eservices_ui.key.business.ResortKeyValidations;
import com.disney.wdpro.eservices_ui.key.business.destination.DLRResortKeyValidation;
import com.disney.wdpro.eservices_ui.key.business.destination.WDWResortKeyValidation;
import com.disney.wdpro.eservices_ui.key.domain.BleController;
import com.disney.wdpro.eservices_ui.key.domain.BleControllerImpl;
import com.disney.wdpro.eservices_ui.key.domain.DigitalKeyConfiguration;
import com.disney.wdpro.eservices_ui.key.dto.theming.Theme;
import com.disney.wdpro.eservices_ui.key.dto.theming.ThemeBuilder;
import com.disney.wdpro.eservices_ui.key.manager.ResortKeyManager;
import com.disney.wdpro.eservices_ui.key.manager.ResortKeyManagerImpl;
import com.disney.wdpro.eservices_ui.key.ui.activities.BaseUnlockActivity;
import com.disney.wdpro.eservices_ui.key.utils.PreferencesUtils;
import com.disney.wdpro.eservices_ui.key.utils.SecureElementExceptionHandler;
import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.service.business.DestinationCode;
import java.util.Arrays;
import java.util.Map;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000Â\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\nH\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010#\u001a\u00020\"2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010!\u001a\u00020 H\u0007¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\u00020%2\u0006\u0010\u001c\u001a\u00020\nH\u0007¢\u0006\u0004\b&\u0010'J\u0019\u0010)\u001a\u00020(2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b)\u0010*J\u000f\u0010,\u001a\u00020+H\u0007¢\u0006\u0004\b,\u0010-J\u001f\u00101\u001a\u0002002\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010/\u001a\u00020.H\u0007¢\u0006\u0004\b1\u00102J\u0017\u00106\u001a\u0002052\u0006\u00104\u001a\u000203H\u0007¢\u0006\u0004\b6\u00107J+\u0010=\u001a\u000e\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020<0:2\u0006\u00109\u001a\u0002082\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b=\u0010>J'\u0010C\u001a\u00020B2\u0006\u0010@\u001a\u00020?2\u0006\u0010A\u001a\u0002002\u0006\u0010!\u001a\u00020\"H\u0007¢\u0006\u0004\bC\u0010DJ\u0017\u0010F\u001a\u00020E2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\bF\u0010G¨\u0006H"}, d2 = {"Lcom/disney/wdpro/eservices_ui/key/component/ResortKeyModule;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/assaabloy/mobilekeys/api/ApiConfiguration;", "apiConfiguration", "Lcom/assaabloy/mobilekeys/api/ble/ScanConfiguration;", "scanConfiguration", "Lcom/assaabloy/mobilekeys/api/MobileKeysApi;", "provideMobileKeysApi", "(Landroid/content/Context;Lcom/assaabloy/mobilekeys/api/ApiConfiguration;Lcom/assaabloy/mobilekeys/api/ble/ScanConfiguration;)Lcom/assaabloy/mobilekeys/api/MobileKeysApi;", "Lcom/disney/wdpro/eservices_ui/key/domain/DigitalKeyConfiguration;", "configuration", "provideScanConfiguration", "(Landroid/content/Context;Lcom/disney/wdpro/eservices_ui/key/domain/DigitalKeyConfiguration;)Lcom/assaabloy/mobilekeys/api/ble/ScanConfiguration;", "Lcom/disney/wdpro/commons/n;", "parkAppConfiguration", "provideApiConfiguration", "(Lcom/disney/wdpro/eservices_ui/key/domain/DigitalKeyConfiguration;Lcom/disney/wdpro/commons/n;)Lcom/assaabloy/mobilekeys/api/ApiConfiguration;", "Lcom/disney/wdpro/midichlorian/ProxyFactory;", "proxyFactory", "Lcom/disney/wdpro/eservices_ui/key/business/ResortKeyApiClientImpl;", "resortKeyApiApiClientImpl", "Lcom/disney/wdpro/eservices_ui/key/business/ResortKeyApiClient;", "provideResortKeyApiClient", "(Lcom/disney/wdpro/midichlorian/ProxyFactory;Lcom/disney/wdpro/eservices_ui/key/business/ResortKeyApiClientImpl;)Lcom/disney/wdpro/eservices_ui/key/business/ResortKeyApiClient;", "mobileKeysApi", "Lcom/assaabloy/mobilekeys/api/MobileKeys;", "provideMobileKeys", "(Lcom/assaabloy/mobilekeys/api/MobileKeysApi;)Lcom/assaabloy/mobilekeys/api/MobileKeys;", "Lcom/disney/wdpro/eservices_ui/key/manager/ResortKeyManagerImpl;", "resortKeyManager", "Lcom/disney/wdpro/eservices_ui/key/manager/ResortKeyManager;", "provideResortKeyManager", "(Lcom/disney/wdpro/midichlorian/ProxyFactory;Lcom/disney/wdpro/eservices_ui/key/manager/ResortKeyManagerImpl;)Lcom/disney/wdpro/eservices_ui/key/manager/ResortKeyManager;", "Lcom/assaabloy/mobilekeys/api/ReaderConnectionController;", "provideReaderConnectionController", "(Lcom/assaabloy/mobilekeys/api/MobileKeysApi;)Lcom/assaabloy/mobilekeys/api/ReaderConnectionController;", "Lcom/assaabloy/mobilekeys/api/ble/ReaderConnectionCallback;", "provideReaderConnectionCallback", "(Landroid/content/Context;)Lcom/assaabloy/mobilekeys/api/ble/ReaderConnectionCallback;", "Landroid/media/MediaPlayer;", "provideMediaPlayer", "()Landroid/media/MediaPlayer;", "Lcom/disney/wdpro/eservices_ui/commons/manager/impl/CommonsManagerImpl;", "roomDetailsManager", "Lcom/disney/wdpro/eservices_ui/commons/manager/CommonsManager;", "provideRoomDetailsManager", "(Lcom/disney/wdpro/midichlorian/ProxyFactory;Lcom/disney/wdpro/eservices_ui/commons/manager/impl/CommonsManagerImpl;)Lcom/disney/wdpro/eservices_ui/commons/manager/CommonsManager;", "Lcom/disney/wdpro/eservices_ui/key/utils/PreferencesUtils;", "preferencesUtils", "Lcom/disney/wdpro/eservices_ui/key/domain/BleController;", "provideBleController", "(Lcom/disney/wdpro/eservices_ui/key/utils/PreferencesUtils;)Lcom/disney/wdpro/eservices_ui/key/domain/BleController;", "Lcom/disney/wdpro/eservices_ui/key/dto/theming/ThemeBuilder;", "themeBuilder", "", "", "Lcom/disney/wdpro/eservices_ui/key/dto/theming/Theme;", "providesThemesMap", "(Lcom/disney/wdpro/eservices_ui/key/dto/theming/ThemeBuilder;Landroid/content/Context;)Ljava/util/Map;", "Lcom/disney/wdpro/eservices_ui/commons/component/ResortConfiguration;", "resortConfiguration", "commonsManager", "Lcom/disney/wdpro/eservices_ui/key/business/ResortKeyValidations;", "providesResortKeyValidations", "(Lcom/disney/wdpro/eservices_ui/commons/component/ResortConfiguration;Lcom/disney/wdpro/eservices_ui/commons/manager/CommonsManager;Lcom/disney/wdpro/eservices_ui/key/manager/ResortKeyManager;)Lcom/disney/wdpro/eservices_ui/key/business/ResortKeyValidations;", "Lcom/disney/wdpro/commons/deeplink/a0;", "provideDigitalKeyLinks", "(Landroid/content/Context;)Lcom/disney/wdpro/commons/deeplink/a0;", "resort-key_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ResortKeyModule {
    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry provideDigitalKeyLinks$lambda$0(Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return new IntentNavigationEntry.b(BaseUnlockActivity.createIntentForDigitalKey(context, uri)).m();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry provideDigitalKeyLinks$lambda$1(Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return new IntentNavigationEntry.b(BaseUnlockActivity.createIntentForDigitalKey(context, uri)).m();
    }

    @Singleton
    @NotNull
    public final ApiConfiguration provideApiConfiguration(@NotNull DigitalKeyConfiguration configuration, @NotNull n parkAppConfiguration) {
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        Intrinsics.checkNotNullParameter(parkAppConfiguration, "parkAppConfiguration");
        ApiConfiguration.Builder applicationId = new ApiConfiguration.Builder().setApplicationId(configuration.getApplicationId());
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("%s-%s", Arrays.copyOf(new Object[]{parkAppConfiguration.f(), parkAppConfiguration.b()}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        ApiConfiguration apiConfigurationBuild = applicationId.setApplicationDescription(str).setAnalyticsConfiguration(new AnalyticsConfiguration.Builder().enable(false).build()).build();
        Intrinsics.checkNotNullExpressionValue(apiConfigurationBuild, "build(...)");
        return apiConfigurationBuild;
    }

    @Singleton
    @NotNull
    public final BleController provideBleController(@NotNull PreferencesUtils preferencesUtils) {
        Intrinsics.checkNotNullParameter(preferencesUtils, "preferencesUtils");
        return new BleControllerImpl(preferencesUtils);
    }

    @Singleton
    @NotNull
    public final a0 provideDigitalKeyLinks(@NotNull final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        com.disney.wdpro.commons.deeplink.b bVar = new com.disney.wdpro.commons.deeplink.b();
        bVar.register(i0.DIGITAL_KEY.getLink(), new Function1() { // from class: com.disney.wdpro.eservices_ui.key.component.a
            public final Object invoke(Object obj) {
                return ResortKeyModule.provideDigitalKeyLinks$lambda$0(context, (Uri) obj);
            }
        });
        bVar.register(i0.DIGITAL_KEY_NEW.getLink(), new Function1() { // from class: com.disney.wdpro.eservices_ui.key.component.b
            public final Object invoke(Object obj) {
                return ResortKeyModule.provideDigitalKeyLinks$lambda$1(context, (Uri) obj);
            }
        });
        return bVar;
    }

    @Singleton
    @NotNull
    public final MediaPlayer provideMediaPlayer() {
        return new MediaPlayer();
    }

    @Singleton
    @NotNull
    public final MobileKeys provideMobileKeys(@NotNull MobileKeysApi mobileKeysApi) {
        Intrinsics.checkNotNullParameter(mobileKeysApi, "mobileKeysApi");
        MobileKeys mobileKeys = mobileKeysApi.getMobileKeys();
        Intrinsics.checkNotNullExpressionValue(mobileKeys, "getMobileKeys(...)");
        return mobileKeys;
    }

    @Singleton
    @NotNull
    public final MobileKeysApi provideMobileKeysApi(@NotNull Context context, @NotNull ApiConfiguration apiConfiguration, @NotNull ScanConfiguration scanConfiguration) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(apiConfiguration, "apiConfiguration");
        Intrinsics.checkNotNullParameter(scanConfiguration, "scanConfiguration");
        MobileKeysApi mobileKeysApi = MobileKeysApi.getInstance();
        if (!mobileKeysApi.isInitialized()) {
            mobileKeysApi.initialize(context, apiConfiguration, scanConfiguration);
            SecureElementExceptionHandler.INSTANCE.install();
        }
        Intrinsics.checkNotNull(mobileKeysApi);
        return mobileKeysApi;
    }

    @Singleton
    @NotNull
    public final ReaderConnectionCallback provideReaderConnectionCallback(@Nullable Context context) {
        return new ReaderConnectionCallback(context);
    }

    @Singleton
    @NotNull
    public final ReaderConnectionController provideReaderConnectionController(@NotNull MobileKeysApi mobileKeysApi) {
        Intrinsics.checkNotNullParameter(mobileKeysApi, "mobileKeysApi");
        ReaderConnectionController readerConnectionController = mobileKeysApi.getReaderConnectionController();
        Intrinsics.checkNotNullExpressionValue(readerConnectionController, "getReaderConnectionController(...)");
        return readerConnectionController;
    }

    @NotNull
    public final ResortKeyApiClient provideResortKeyApiClient(@NotNull ProxyFactory proxyFactory, @NotNull ResortKeyApiClientImpl resortKeyApiApiClientImpl) {
        Intrinsics.checkNotNullParameter(proxyFactory, "proxyFactory");
        Intrinsics.checkNotNullParameter(resortKeyApiApiClientImpl, "resortKeyApiApiClientImpl");
        Object objCreateProxy = proxyFactory.createProxy(resortKeyApiApiClientImpl);
        Intrinsics.checkNotNullExpressionValue(objCreateProxy, "createProxy(...)");
        return (ResortKeyApiClient) objCreateProxy;
    }

    @Singleton
    @NotNull
    public final ResortKeyManager provideResortKeyManager(@NotNull ProxyFactory proxyFactory, @NotNull ResortKeyManagerImpl resortKeyManager) {
        Intrinsics.checkNotNullParameter(proxyFactory, "proxyFactory");
        Intrinsics.checkNotNullParameter(resortKeyManager, "resortKeyManager");
        Object objCreateProxy = proxyFactory.createProxy(resortKeyManager);
        Intrinsics.checkNotNullExpressionValue(objCreateProxy, "createProxy(...)");
        return (ResortKeyManager) objCreateProxy;
    }

    @Singleton
    @NotNull
    public final CommonsManager provideRoomDetailsManager(@NotNull ProxyFactory proxyFactory, @NotNull CommonsManagerImpl roomDetailsManager) {
        Intrinsics.checkNotNullParameter(proxyFactory, "proxyFactory");
        Intrinsics.checkNotNullParameter(roomDetailsManager, "roomDetailsManager");
        Object objCreateProxy = proxyFactory.createProxy(roomDetailsManager);
        Intrinsics.checkNotNullExpressionValue(objCreateProxy, "createProxy(...)");
        return (CommonsManager) objCreateProxy;
    }

    @Singleton
    @NotNull
    public final ScanConfiguration provideScanConfiguration(@NotNull Context context, @NotNull DigitalKeyConfiguration configuration) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        OpeningTrigger[] openingTriggerArr = {new TapOpeningTrigger(context)};
        Integer[] lockServiceCodes = configuration.getLockServiceCodes();
        ScanConfiguration scanConfigurationBuild = new ScanConfiguration.Builder(openingTriggerArr, (Integer[]) Arrays.copyOf(lockServiceCodes, lockServiceCodes.length)).setRssiSensitivity(RssiSensitivity.HIGH).setScanMode(ScanMode.OPTIMIZE_PERFORMANCE).setAllowBackgroundScanning(true).build();
        Intrinsics.checkNotNullExpressionValue(scanConfigurationBuild, "build(...)");
        return scanConfigurationBuild;
    }

    @Singleton
    @NotNull
    public final ResortKeyValidations providesResortKeyValidations(@NotNull ResortConfiguration resortConfiguration, @NotNull CommonsManager commonsManager, @NotNull ResortKeyManager resortKeyManager) {
        String destinationCode;
        Intrinsics.checkNotNullParameter(resortConfiguration, "resortConfiguration");
        Intrinsics.checkNotNullParameter(commonsManager, "commonsManager");
        Intrinsics.checkNotNullParameter(resortKeyManager, "resortKeyManager");
        String destinationCode2 = DestinationCode.DLR.getDestinationCode();
        if (resortConfiguration.getDestinationCode() != null) {
            DestinationCode destinationCode3 = resortConfiguration.getDestinationCode();
            destinationCode = destinationCode3 != null ? destinationCode3.getDestinationCode() : null;
        } else {
            destinationCode = DestinationCode.WDW.getDestinationCode();
        }
        return StringsKt.equals(destinationCode2, destinationCode, true) ? new DLRResortKeyValidation(commonsManager, resortKeyManager) : new WDWResortKeyValidation(commonsManager, resortKeyManager);
    }

    @Singleton
    @NotNull
    public final Map<String, Theme> providesThemesMap(@NotNull ThemeBuilder themeBuilder, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(themeBuilder, "themeBuilder");
        Intrinsics.checkNotNullParameter(context, "context");
        return themeBuilder.fromLocalJSON(context, ThemeBuilder.THEMES_JSON_FILENAME);
    }
}
