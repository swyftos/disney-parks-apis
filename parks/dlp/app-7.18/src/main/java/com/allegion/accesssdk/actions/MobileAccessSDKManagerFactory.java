package com.allegion.accesssdk.actions;

import android.app.Application;
import ch.qos.logback.core.CoreConstants;
import com.allegion.accesssdk.R;
import com.allegion.accesssdk.actions.factories.PlatinumDeviceFactory;
import com.allegion.accesssdk.assemblies.AuthenticationManagerDependenciesAssembly;
import com.allegion.accesssdk.assemblies.DeviceSearchManagerDependenciesAssembly;
import com.allegion.accesssdk.assemblies.InitializationManagerDependenciesAssembly;
import com.allegion.accesssdk.configuration.SDKConfiguration;
import com.allegion.accesssdk.exceptions.MobileAccessException;
import com.allegion.accesssdk.exceptions.MobileAccessExceptionType;
import com.allegion.accesssdk.interfaces.AuthenticationManagement;
import com.allegion.accesssdk.interfaces.DeviceSearchManagement;
import com.allegion.accesssdk.interfaces.InitializationManagement;
import com.allegion.accesssdk.interfaces.InitializationStatusListener;
import com.allegion.accesssdk.interfaces.PayloadManagement;
import com.allegion.accesssdk.interfaces.Publisher;
import com.allegion.accesssdk.interfaces.RightsManagement;
import com.allegion.accesssdk.managers.AuthenticationManager;
import com.allegion.accesssdk.managers.DeviceSearchManager;
import com.allegion.accesssdk.models.Account;
import com.allegion.accesssdk.publishers.AccountPublisher;
import com.allegion.accesssdk.publishers.MobileAccessConfigurationPublisher;
import com.allegion.accesssdk.utilities.StringHelper;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 02\u00020\u0001:\u000201BI\b\u0000\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0002\u0010\rJ\u0015\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.H\u0000¢\u0006\u0002\b/R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0013\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u000e\u0010\u0016\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0017\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001a\u001a\u00020\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u0011\u0010 \u001a\u00020!8F¢\u0006\u0006\u001a\u0004\b\"\u0010#R\u0011\u0010$\u001a\u00020%8F¢\u0006\u0006\u001a\u0004\b&\u0010'R\u000e\u0010(\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00062"}, d2 = {"Lcom/allegion/accesssdk/actions/MobileAccessSDKManagerFactory;", "", "injectableBLEManagerFactory", "Lcom/allegion/accesssdk/actions/BLEManagerFactory;", "injectableConfiguration", "Lcom/allegion/accesssdk/configuration/SDKConfiguration;", "injectableAccountPublisher", "Lcom/allegion/accesssdk/interfaces/Publisher;", "Lcom/allegion/accesssdk/models/Account;", "injectableMobileAccessConfigurationPublisher", "Lcom/allegion/accesssdk/publishers/MobileAccessConfigurationPublisher;", "injectableStatusListener", "Lcom/allegion/accesssdk/interfaces/InitializationStatusListener;", "(Lcom/allegion/accesssdk/actions/BLEManagerFactory;Lcom/allegion/accesssdk/configuration/SDKConfiguration;Lcom/allegion/accesssdk/interfaces/Publisher;Lcom/allegion/accesssdk/publishers/MobileAccessConfigurationPublisher;Lcom/allegion/accesssdk/interfaces/InitializationStatusListener;)V", "_authenticationManager", "Lcom/allegion/accesssdk/interfaces/AuthenticationManagement;", "_deviceSearchManager", "Lcom/allegion/accesssdk/interfaces/DeviceSearchManagement;", "accountPublisher", "authenticationManager", "getAuthenticationManager", "()Lcom/allegion/accesssdk/interfaces/AuthenticationManagement;", "bleManagerFactory", "deviceSearchManager", "getDeviceSearchManager", "()Lcom/allegion/accesssdk/interfaces/DeviceSearchManagement;", "initializationManager", "Lcom/allegion/accesssdk/interfaces/InitializationManagement;", "getInitializationManager", "()Lcom/allegion/accesssdk/interfaces/InitializationManagement;", "setInitializationManager", "(Lcom/allegion/accesssdk/interfaces/InitializationManagement;)V", "payloadManager", "Lcom/allegion/accesssdk/interfaces/PayloadManagement;", "getPayloadManager", "()Lcom/allegion/accesssdk/interfaces/PayloadManagement;", "rightsManager", "Lcom/allegion/accesssdk/interfaces/RightsManagement;", "getRightsManager", "()Lcom/allegion/accesssdk/interfaces/RightsManagement;", "sdkConfiguration", "statusListener", "userConfigPublisher", "processApplicationContext", "Lcom/allegion/accesssdk/assemblies/InitializationManagerDependenciesAssembly;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/app/Application;", "processApplicationContext$AccessSdk_prodRelease", "Companion", "InitializationStatusListenerImpl", "AccessSdk_prodRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class MobileAccessSDKManagerFactory {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final MobileAccessSDKManagerFactory instance = new MobileAccessSDKManagerFactory(null, null, null, null, null, 31, null);

    @Nullable
    private AuthenticationManagement _authenticationManager;

    @Nullable
    private DeviceSearchManagement _deviceSearchManager;

    @NotNull
    private Publisher<Account> accountPublisher;

    @NotNull
    private BLEManagerFactory bleManagerFactory;

    @NotNull
    private InitializationManagement initializationManager;

    @NotNull
    private SDKConfiguration sdkConfiguration;

    @NotNull
    private InitializationStatusListener statusListener;

    @NotNull
    private MobileAccessConfigurationPublisher userConfigPublisher;

    public MobileAccessSDKManagerFactory() {
        this(null, null, null, null, null, 31, null);
    }

    public MobileAccessSDKManagerFactory(@Nullable BLEManagerFactory bLEManagerFactory, @Nullable SDKConfiguration sDKConfiguration, @Nullable Publisher<Account> publisher, @Nullable MobileAccessConfigurationPublisher mobileAccessConfigurationPublisher, @Nullable InitializationStatusListener initializationStatusListener) {
        if (sDKConfiguration == null) {
            sDKConfiguration = new SDKConfiguration(null, null, null, null, null, 31, null);
        }
        this.sdkConfiguration = sDKConfiguration;
        this.accountPublisher = publisher == null ? new AccountPublisher() : publisher;
        this.userConfigPublisher = mobileAccessConfigurationPublisher == null ? new MobileAccessConfigurationPublisher() : mobileAccessConfigurationPublisher;
        this.bleManagerFactory = bLEManagerFactory == null ? new BLEManagerFactory(this.sdkConfiguration, this.accountPublisher) : bLEManagerFactory;
        this.statusListener = initializationStatusListener == null ? new InitializationStatusListenerImpl() : initializationStatusListener;
        this.accountPublisher.subscribe(this.sdkConfiguration.getAccountSubscriber());
        this.userConfigPublisher.subscribe(this.sdkConfiguration.getMobileAccessConfigSubscriber());
        this.initializationManager = new InitializationManager(this.statusListener, this.userConfigPublisher);
    }

    public /* synthetic */ MobileAccessSDKManagerFactory(BLEManagerFactory bLEManagerFactory, SDKConfiguration sDKConfiguration, Publisher publisher, MobileAccessConfigurationPublisher mobileAccessConfigurationPublisher, InitializationStatusListener initializationStatusListener, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : bLEManagerFactory, (i & 2) != 0 ? null : sDKConfiguration, (i & 4) != 0 ? null : publisher, (i & 8) != 0 ? null : mobileAccessConfigurationPublisher, (i & 16) != 0 ? null : initializationStatusListener);
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/allegion/accesssdk/actions/MobileAccessSDKManagerFactory$Companion;", "", "()V", "instance", "Lcom/allegion/accesssdk/actions/MobileAccessSDKManagerFactory;", "getInstance", "()Lcom/allegion/accesssdk/actions/MobileAccessSDKManagerFactory;", "AccessSdk_prodRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @NotNull
        public final MobileAccessSDKManagerFactory getInstance() {
            return MobileAccessSDKManagerFactory.instance;
        }
    }

    @NotNull
    public final InitializationManagement getInitializationManager() {
        return this.initializationManager;
    }

    public final void setInitializationManager(@NotNull InitializationManagement initializationManagement) {
        Intrinsics.checkNotNullParameter(initializationManagement, "<set-?>");
        this.initializationManager = initializationManagement;
    }

    @NotNull
    public final AuthenticationManagement getAuthenticationManager() throws MobileAccessException {
        if (!this.bleManagerFactory.getSingletonManagerFactory().getStateManager().getLocalIsInitialized()) {
            Exception exc = new Exception();
            MobileAccessExceptionType mobileAccessExceptionType = MobileAccessExceptionType.OPERATION_FAILED;
            StringHelper.Companion companion = StringHelper.INSTANCE;
            throw new MobileAccessException(exc, mobileAccessExceptionType, companion.getString(R.string.unable_to_retrieve_authentication_manager_error_description), companion.getString(R.string.not_initialized_failure_reason), companion.getString(R.string.attempt_authentication_after_initializing_recovery_suggestion), null, 32, null);
        }
        if (this._authenticationManager == null) {
            this._authenticationManager = new AuthenticationManager(new AuthenticationManagerDependenciesAssembly(this.bleManagerFactory));
        }
        AuthenticationManagement authenticationManagement = this._authenticationManager;
        Intrinsics.checkNotNull(authenticationManagement);
        return authenticationManagement;
    }

    @NotNull
    public final RightsManagement getRightsManager() throws MobileAccessException {
        if (!this.bleManagerFactory.getSingletonManagerFactory().getStateManager().getLocalIsInitialized()) {
            Exception exc = new Exception();
            MobileAccessExceptionType mobileAccessExceptionType = MobileAccessExceptionType.OPERATION_FAILED;
            StringHelper.Companion companion = StringHelper.INSTANCE;
            throw new MobileAccessException(exc, mobileAccessExceptionType, companion.getString(R.string.unable_to_retrieve_rights_manager_error_description), companion.getString(R.string.not_initialized_failure_reason), companion.getString(R.string.initialize_the_sdk_recovery_suggestion), null, 32, null);
        }
        if (!this.bleManagerFactory.getSingletonManagerFactory().getStateManager().getLocalIsAuthenticated()) {
            Exception exc2 = new Exception();
            MobileAccessExceptionType mobileAccessExceptionType2 = MobileAccessExceptionType.OPERATION_FAILED;
            StringHelper.Companion companion2 = StringHelper.INSTANCE;
            throw new MobileAccessException(exc2, mobileAccessExceptionType2, companion2.getString(R.string.unable_to_retrieve_rights_manager_error_description), companion2.getString(R.string.not_authenticated_failure_reason), companion2.getString(R.string.authenticate_the_sdk_recovery_suggestion), null, 32, null);
        }
        return this.bleManagerFactory.getSingletonManagerFactory().getRightsManager();
    }

    @NotNull
    public final PayloadManagement getPayloadManager() throws MobileAccessException {
        if (!this.bleManagerFactory.getSingletonManagerFactory().getStateManager().getLocalIsInitialized()) {
            Exception exc = new Exception();
            MobileAccessExceptionType mobileAccessExceptionType = MobileAccessExceptionType.OPERATION_FAILED;
            StringHelper.Companion companion = StringHelper.INSTANCE;
            throw new MobileAccessException(exc, mobileAccessExceptionType, companion.getString(R.string.unable_to_retrieve_payload_manager_error_description), companion.getString(R.string.not_initialized_failure_reason), companion.getString(R.string.initialize_the_sdk_recovery_suggestion), null, 32, null);
        }
        if (!this.bleManagerFactory.getSingletonManagerFactory().getStateManager().getLocalIsAuthenticated()) {
            Exception exc2 = new Exception();
            MobileAccessExceptionType mobileAccessExceptionType2 = MobileAccessExceptionType.OPERATION_FAILED;
            StringHelper.Companion companion2 = StringHelper.INSTANCE;
            throw new MobileAccessException(exc2, mobileAccessExceptionType2, companion2.getString(R.string.unable_to_retrieve_payload_manager_error_description), companion2.getString(R.string.not_authenticated_failure_reason), companion2.getString(R.string.authenticate_the_sdk_recovery_suggestion), null, 32, null);
        }
        return this.bleManagerFactory.getSingletonManagerFactory().getPayloadManager();
    }

    @NotNull
    public final DeviceSearchManagement getDeviceSearchManager() throws MobileAccessException {
        if (!this.bleManagerFactory.getSingletonManagerFactory().getStateManager().getLocalIsInitialized()) {
            Exception exc = new Exception();
            MobileAccessExceptionType mobileAccessExceptionType = MobileAccessExceptionType.OPERATION_FAILED;
            StringHelper.Companion companion = StringHelper.INSTANCE;
            throw new MobileAccessException(exc, mobileAccessExceptionType, companion.getString(R.string.unable_to_retrieve_device_search_manager_error_description), companion.getString(R.string.not_initialized_failure_reason), companion.getString(R.string.initialize_the_sdk_recovery_suggestion), null, 32, null);
        }
        if (!this.bleManagerFactory.getSingletonManagerFactory().getStateManager().getLocalIsAuthenticated()) {
            Exception exc2 = new Exception();
            MobileAccessExceptionType mobileAccessExceptionType2 = MobileAccessExceptionType.OPERATION_FAILED;
            StringHelper.Companion companion2 = StringHelper.INSTANCE;
            throw new MobileAccessException(exc2, mobileAccessExceptionType2, companion2.getString(R.string.unable_to_retrieve_device_search_manager_error_description), companion2.getString(R.string.not_authenticated_failure_reason), companion2.getString(R.string.authenticate_the_sdk_recovery_suggestion), null, 32, null);
        }
        if (this._deviceSearchManager == null) {
            PlatinumDeviceFactory platinumDeviceFactory = null;
            this._deviceSearchManager = new DeviceSearchManager(new DeviceSearchManagerDependenciesAssembly(this.bleManagerFactory, this.sdkConfiguration), platinumDeviceFactory, 2, platinumDeviceFactory);
        }
        DeviceSearchManagement deviceSearchManagement = this._deviceSearchManager;
        Intrinsics.checkNotNull(deviceSearchManagement);
        return deviceSearchManagement;
    }

    @NotNull
    public final InitializationManagerDependenciesAssembly processApplicationContext$AccessSdk_prodRelease(@NotNull Application context) {
        Intrinsics.checkNotNullParameter(context, CoreConstants.CONTEXT_SCOPE_VALUE);
        this.bleManagerFactory.processApplicationContext(context);
        return new InitializationManagerDependenciesAssembly(this.bleManagerFactory);
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0080\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"Lcom/allegion/accesssdk/actions/MobileAccessSDKManagerFactory$InitializationStatusListenerImpl;", "Lcom/allegion/accesssdk/interfaces/InitializationStatusListener;", "(Lcom/allegion/accesssdk/actions/MobileAccessSDKManagerFactory;)V", "initializationStarted", "Lcom/allegion/accesssdk/assemblies/InitializationManagerDependenciesAssembly;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/app/Application;", "AccessSdk_prodRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class InitializationStatusListenerImpl implements InitializationStatusListener {
        public InitializationStatusListenerImpl() {
        }

        @Override // com.allegion.accesssdk.interfaces.InitializationStatusListener
        @NotNull
        public InitializationManagerDependenciesAssembly initializationStarted(@NotNull Application context) {
            Intrinsics.checkNotNullParameter(context, CoreConstants.CONTEXT_SCOPE_VALUE);
            return MobileAccessSDKManagerFactory.this.processApplicationContext$AccessSdk_prodRelease(context);
        }
    }
}
