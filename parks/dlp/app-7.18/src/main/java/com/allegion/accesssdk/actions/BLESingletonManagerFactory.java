package com.allegion.accesssdk.actions;

import android.app.Application;
import com.allegion.accesssdk.R;
import com.allegion.accesssdk.assemblies.PayloadManagerDependenciesAssembly;
import com.allegion.accesssdk.assemblies.RightsManagerDependenciesAssembly;
import com.allegion.accesssdk.configuration.SDKConfiguration;
import com.allegion.accesssdk.enums.AlSdkEnvironment;
import com.allegion.accesssdk.enums.MobileAccessBLEState;
import com.allegion.accesssdk.exceptions.MobileAccessException;
import com.allegion.accesssdk.exceptions.MobileAccessExceptionType;
import com.allegion.accesssdk.interfaces.InitializableAccountManagement;
import com.allegion.accesssdk.interfaces.InitializableNoTourPayloadManagement;
import com.allegion.accesssdk.interfaces.InitializableRightsManagement;
import com.allegion.accesssdk.interfaces.MobileAccessBLEStateManagement;
import com.allegion.accesssdk.interfaces.PayloadManagement;
import com.allegion.accesssdk.interfaces.Publisher;
import com.allegion.accesssdk.interfaces.RightsManagement;
import com.allegion.accesssdk.managers.AccountManager;
import com.allegion.accesssdk.managers.MobileAccessBLEStateManager;
import com.allegion.accesssdk.managers.PayloadManager;
import com.allegion.accesssdk.managers.RightsManager;
import com.allegion.accesssdk.models.Account;
import com.allegion.accesssdk.utilities.StringHelper;
import com.allegion.analytics.appcenter.AlAnalytics;
import com.allegion.analytics.appcenter.AlAppCenterAnalytics;
import com.allegion.analytics.appcenter.IAlAnalyticsProvider;
import com.allegion.analytics.appcenter.config.AlAppCenterAnalyticsConfig;
import com.allegion.logging.AlLog;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J\u0016\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0016\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0019\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u001c\u001a\u00020\u001d8F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010 \u001a\u00020!8F¢\u0006\u0006\u001a\u0004\b\"\u0010#R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010$\u001a\u00020%¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'¨\u0006."}, d2 = {"Lcom/allegion/accesssdk/actions/BLESingletonManagerFactory;", "", "sdkConfiguration", "Lcom/allegion/accesssdk/configuration/SDKConfiguration;", "accountPublisher", "Lcom/allegion/accesssdk/interfaces/Publisher;", "Lcom/allegion/accesssdk/models/Account;", "(Lcom/allegion/accesssdk/configuration/SDKConfiguration;Lcom/allegion/accesssdk/interfaces/Publisher;)V", "_initializableNoTourPayloadManager", "Lcom/allegion/accesssdk/interfaces/InitializableNoTourPayloadManagement;", "_initializableRightsManager", "Lcom/allegion/accesssdk/interfaces/InitializableRightsManagement;", "analyticsProvider", "Lcom/allegion/analytics/appcenter/IAlAnalyticsProvider;", "getAnalyticsProvider", "()Lcom/allegion/analytics/appcenter/IAlAnalyticsProvider;", "setAnalyticsProvider", "(Lcom/allegion/analytics/appcenter/IAlAnalyticsProvider;)V", "initializableAccountManager", "Lcom/allegion/accesssdk/interfaces/InitializableAccountManagement;", "getInitializableAccountManager", "()Lcom/allegion/accesssdk/interfaces/InitializableAccountManagement;", "initializableNoTourPayloadManager", "getInitializableNoTourPayloadManager", "()Lcom/allegion/accesssdk/interfaces/InitializableNoTourPayloadManagement;", "initializableRightsManager", "getInitializableRightsManager", "()Lcom/allegion/accesssdk/interfaces/InitializableRightsManagement;", "payloadManager", "Lcom/allegion/accesssdk/interfaces/PayloadManagement;", "getPayloadManager", "()Lcom/allegion/accesssdk/interfaces/PayloadManagement;", "rightsManager", "Lcom/allegion/accesssdk/interfaces/RightsManagement;", "getRightsManager", "()Lcom/allegion/accesssdk/interfaces/RightsManagement;", "stateManager", "Lcom/allegion/accesssdk/interfaces/MobileAccessBLEStateManagement;", "getStateManager", "()Lcom/allegion/accesssdk/interfaces/MobileAccessBLEStateManagement;", "processApplicationContext", "", "applicationContext", "Landroid/app/Application;", "bleManagerFactory", "Lcom/allegion/accesssdk/actions/BLEManagerFactory;", "AccessSdk_prodRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class BLESingletonManagerFactory {

    @Nullable
    private InitializableNoTourPayloadManagement _initializableNoTourPayloadManager;

    @Nullable
    private InitializableRightsManagement _initializableRightsManager;

    @NotNull
    private final Publisher<Account> accountPublisher;

    @Nullable
    private IAlAnalyticsProvider analyticsProvider;

    @NotNull
    private final InitializableAccountManagement initializableAccountManager;

    @NotNull
    private final SDKConfiguration sdkConfiguration;

    @NotNull
    private final MobileAccessBLEStateManagement stateManager;

    /* JADX WARN: Multi-variable type inference failed */
    public BLESingletonManagerFactory(@NotNull SDKConfiguration sDKConfiguration, @NotNull Publisher<Account> publisher) {
        Intrinsics.checkNotNullParameter(sDKConfiguration, "sdkConfiguration");
        Intrinsics.checkNotNullParameter(publisher, "accountPublisher");
        this.sdkConfiguration = sDKConfiguration;
        this.accountPublisher = publisher;
        MobileAccessBLEState mobileAccessBLEState = null;
        this.stateManager = new MobileAccessBLEStateManager(mobileAccessBLEState, 1, mobileAccessBLEState);
        Object[] objArr = 0 == true ? 1 : 0;
        this.initializableAccountManager = new AccountManager(new AccountPersister(new ConnectedAccountPersistenceManager(new StorageProvider(sDKConfiguration, null, null, 6, null)), new AccountPersistenceManager(new StorageProvider(sDKConfiguration, objArr, null, 6, null)), publisher));
    }

    @NotNull
    public final PayloadManagement getPayloadManager() throws MobileAccessException {
        return getInitializableNoTourPayloadManager();
    }

    @NotNull
    public final InitializableNoTourPayloadManagement getInitializableNoTourPayloadManager() throws MobileAccessException {
        InitializableNoTourPayloadManagement initializableNoTourPayloadManagement = this._initializableNoTourPayloadManager;
        if (initializableNoTourPayloadManagement != null) {
            return initializableNoTourPayloadManagement;
        }
        Exception exc = new Exception();
        MobileAccessExceptionType mobileAccessExceptionType = MobileAccessExceptionType.GENERAL_ERROR;
        StringHelper.Companion companion = StringHelper.INSTANCE;
        throw new MobileAccessException(exc, mobileAccessExceptionType, companion.getString(R.string.ble_manager_factory_failed_to_instantiate_error_description), companion.getString(R.string.ble_manager_factory_payload_manager_not_instantiated_failure_reason), companion.getString(R.string.default_recovery_suggestion), null, 32, null);
    }

    @NotNull
    public final RightsManagement getRightsManager() throws MobileAccessException {
        return getInitializableRightsManager();
    }

    @NotNull
    public final InitializableRightsManagement getInitializableRightsManager() throws MobileAccessException {
        InitializableRightsManagement initializableRightsManagement = this._initializableRightsManager;
        if (initializableRightsManagement != null) {
            return initializableRightsManagement;
        }
        Exception exc = new Exception();
        MobileAccessExceptionType mobileAccessExceptionType = MobileAccessExceptionType.GENERAL_ERROR;
        StringHelper.Companion companion = StringHelper.INSTANCE;
        throw new MobileAccessException(exc, mobileAccessExceptionType, companion.getString(R.string.ble_manager_factory_failed_to_instantiate_error_description), companion.getString(R.string.ble_manager_factory_payload_manager_not_instantiated_failure_reason), companion.getString(R.string.default_recovery_suggestion), null, 32, null);
    }

    @NotNull
    public final MobileAccessBLEStateManagement getStateManager() {
        return this.stateManager;
    }

    @NotNull
    public final InitializableAccountManagement getInitializableAccountManager() {
        return this.initializableAccountManager;
    }

    @Nullable
    public final IAlAnalyticsProvider getAnalyticsProvider() {
        return this.analyticsProvider;
    }

    public final void setAnalyticsProvider(@Nullable IAlAnalyticsProvider iAlAnalyticsProvider) {
        this.analyticsProvider = iAlAnalyticsProvider;
    }

    public final void processApplicationContext(@NotNull Application applicationContext, @NotNull BLEManagerFactory bleManagerFactory) {
        Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
        Intrinsics.checkNotNullParameter(bleManagerFactory, "bleManagerFactory");
        if (this.analyticsProvider == null) {
            AlSdkEnvironment.Companion companion = AlSdkEnvironment.INSTANCE;
            AlAppCenterAnalytics alAppCenterAnalyticsInitialize = AlAnalytics.initialize(new AlAppCenterAnalyticsConfig(applicationContext, companion.getCurrent().getAppCenterAppId(), companion.getCurrent().getTrackCrashes()));
            this.analyticsProvider = alAppCenterAnalyticsInitialize;
            if (alAppCenterAnalyticsInitialize == null || alAppCenterAnalyticsInitialize.track() == null) {
                AlLog.e("Analytics was unable to instantiate in BLESingletonManagerFactory", new Object[0]);
                NullPointerException nullPointerException = new NullPointerException();
                MobileAccessExceptionType mobileAccessExceptionType = MobileAccessExceptionType.GENERAL_ERROR;
                StringHelper.Companion companion2 = StringHelper.INSTANCE;
                throw new MobileAccessException(nullPointerException, mobileAccessExceptionType, companion2.getString(R.string.ble_manager_factory_failed_to_instantiate_error_description), companion2.getString(R.string.ble_manager_factory_analytics_failed_to_instantiate_failure_reason), companion2.getString(R.string.default_recovery_suggestion), null, 32, null);
            }
        }
        SDKConfiguration sDKConfiguration = this.sdkConfiguration;
        int i = 6;
        DefaultConstructorMarker defaultConstructorMarker = null;
        AccessPayloadPersistenceManager accessPayloadPersistenceManager = new AccessPayloadPersistenceManager(new StorageProvider(sDKConfiguration, null, null, i, defaultConstructorMarker), sDKConfiguration);
        SDKConfiguration sDKConfiguration2 = this.sdkConfiguration;
        this._initializableNoTourPayloadManager = new PayloadManager(new PayloadManagerDependenciesAssembly(bleManagerFactory, new BLEPayloadPersister(accessPayloadPersistenceManager, new NoTourPayloadPersistenceManager(new StorageProvider(sDKConfiguration2, null, null, 6, null), sDKConfiguration2)), new PayloadsProvider(this.sdkConfiguration), this.sdkConfiguration));
        SDKConfiguration sDKConfiguration3 = this.sdkConfiguration;
        this._initializableRightsManager = new RightsManager(new RightsManagerDependenciesAssembly(bleManagerFactory, new BLEConnectedAccountRightPersister(new BLEConnectedAccountRightPersistenceManager(new StorageProvider(sDKConfiguration3, null, null, i, defaultConstructorMarker), sDKConfiguration3)), new RightsProvider(this.sdkConfiguration)));
    }
}
