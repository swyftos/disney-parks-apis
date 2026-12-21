package com.allegion.accesssdk.managers;

import android.content.Context;
import android.util.Pair;
import com.allegion.accessblecredential.ble.CredentialBLEDevice;
import com.allegion.accessblecredential.controllers.AlBLEController;
import com.allegion.accesssdk.BuildConfig;
import com.allegion.accesssdk.R;
import com.allegion.accesssdk.actions.PlatinumDevice;
import com.allegion.accesssdk.actions.factories.PlatinumDeviceFactory;
import com.allegion.accesssdk.assemblies.DeviceSearchManagerDependenciesAssembly;
import com.allegion.accesssdk.assemblies.PlatinumDeviceDependenciesAssembly;
import com.allegion.accesssdk.enums.MobileAccessBLEState;
import com.allegion.accesssdk.exceptions.MobileAccessException;
import com.allegion.accesssdk.exceptions.MobileAccessExceptionType;
import com.allegion.accesssdk.interfaces.DeviceSearchDelegate;
import com.allegion.accesssdk.interfaces.DeviceSearchManagement;
import com.allegion.accesssdk.interfaces.MobileAccessBLEStateManagement;
import com.allegion.accesssdk.models.DeviceSearchContext;
import com.allegion.accesssdk.models.requests.DeviceSearchRequest;
import com.allegion.accesssdk.utilities.AnalyticsConstants;
import com.allegion.accesssdk.utilities.StringHelper;
import com.allegion.analytics.appcenter.tracker.IAlEventTracker;
import com.allegion.core.exception.BleException;
import com.allegion.logging.AlLog;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000 )2\u00020\u0001:\u0001)B\u0019\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u0013\u001a\u00020\u0014H\u0002J\b\u0010\u0015\u001a\u00020\u0014H\u0016J\r\u0010\u0016\u001a\u00020\u0017H\u0000¢\u0006\u0002\b\u0018J\u0010\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u0010\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\u0018\u0010\u001f\u001a\u00020\u00142\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#H\u0016J\b\u0010$\u001a\u00020\u0014H\u0002J\b\u0010%\u001a\u00020\u0014H\u0002J\u0010\u0010&\u001a\u00020\u00142\u0006\u0010'\u001a\u00020(H\u0002R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u00020\nX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Lcom/allegion/accesssdk/managers/DeviceSearchManager;", "Lcom/allegion/accesssdk/interfaces/DeviceSearchManagement;", "dependencies", "Lcom/allegion/accesssdk/assemblies/DeviceSearchManagerDependenciesAssembly;", "platinumDeviceFactory", "Lcom/allegion/accesssdk/actions/factories/PlatinumDeviceFactory;", "(Lcom/allegion/accesssdk/assemblies/DeviceSearchManagerDependenciesAssembly;Lcom/allegion/accesssdk/actions/factories/PlatinumDeviceFactory;)V", "analyticsProvider", "Lcom/allegion/analytics/appcenter/tracker/IAlEventTracker;", "bleController", "Lcom/allegion/accessblecredential/controllers/AlBLEController;", "getBleController$AccessSdk_prodRelease", "()Lcom/allegion/accessblecredential/controllers/AlBLEController;", "setBleController$AccessSdk_prodRelease", "(Lcom/allegion/accessblecredential/controllers/AlBLEController;)V", "searchContext", "Lcom/allegion/accesssdk/models/DeviceSearchContext;", "stateManager", "Lcom/allegion/accesssdk/interfaces/MobileAccessBLEStateManagement;", "attemptRecovery", "", "cancelSearch", "createBleControllerListener", "Lcom/allegion/accessblecredential/controllers/AlBLEController$IBleControllerListener;", "createBleControllerListener$AccessSdk_prodRelease", "notifyDelegateOfIsScanningStateChange", "isScanning", "", "notifyDelegateOfNewDeviceFound", BuildConfig.DEVICE_KEY_REFERENCE, "Lcom/allegion/accesssdk/actions/PlatinumDevice;", "searchForDevices", "request", "Lcom/allegion/accesssdk/models/requests/DeviceSearchRequest;", "completion", "Lcom/allegion/accesssdk/interfaces/DeviceSearchDelegate;", "transitionToIdle", "transitionToSearchingForDevicesIfValid", "transitionToState", "state", "Lcom/allegion/accesssdk/enums/MobileAccessBLEState;", "Companion", "AccessSdk_prodRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class DeviceSearchManager implements DeviceSearchManagement {

    @NotNull
    public static final String ANALYTIC_TAG = "DeviceSearchManager";

    @NotNull
    private IAlEventTracker analyticsProvider;

    @NotNull
    private AlBLEController bleController;

    @NotNull
    private final DeviceSearchManagerDependenciesAssembly dependencies;

    @NotNull
    private final PlatinumDeviceFactory platinumDeviceFactory;
    private DeviceSearchContext searchContext;

    @NotNull
    private MobileAccessBLEStateManagement stateManager;

    public DeviceSearchManager(@NotNull DeviceSearchManagerDependenciesAssembly deviceSearchManagerDependenciesAssembly, @NotNull PlatinumDeviceFactory platinumDeviceFactory) {
        Intrinsics.checkNotNullParameter(deviceSearchManagerDependenciesAssembly, "dependencies");
        Intrinsics.checkNotNullParameter(platinumDeviceFactory, "platinumDeviceFactory");
        this.dependencies = deviceSearchManagerDependenciesAssembly;
        this.platinumDeviceFactory = platinumDeviceFactory;
        Context applicationContext = deviceSearchManagerDependenciesAssembly.getSdkConfiguration().getApplication().getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        this.bleController = new AlBLEController(applicationContext, createBleControllerListener$AccessSdk_prodRelease());
        this.stateManager = deviceSearchManagerDependenciesAssembly.getStateManager();
        this.analyticsProvider = deviceSearchManagerDependenciesAssembly.getAnalyticsProvider().track();
    }

    public /* synthetic */ DeviceSearchManager(DeviceSearchManagerDependenciesAssembly deviceSearchManagerDependenciesAssembly, PlatinumDeviceFactory platinumDeviceFactory, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(deviceSearchManagerDependenciesAssembly, (i & 2) != 0 ? new PlatinumDeviceFactory() : platinumDeviceFactory);
    }

    @NotNull
    /* JADX INFO: renamed from: getBleController$AccessSdk_prodRelease, reason: from getter */
    public final AlBLEController getBleController() {
        return this.bleController;
    }

    public final void setBleController$AccessSdk_prodRelease(@NotNull AlBLEController alBLEController) {
        Intrinsics.checkNotNullParameter(alBLEController, "<set-?>");
        this.bleController = alBLEController;
    }

    @Override // com.allegion.accesssdk.interfaces.DeviceSearchManagement
    public void searchForDevices(@NotNull DeviceSearchRequest request, @NotNull DeviceSearchDelegate completion) throws MobileAccessException {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(completion, "completion");
        transitionToSearchingForDevicesIfValid();
        this.searchContext = new DeviceSearchContext(request.getSearchDurationSeconds(), completion);
        if (request.getSearchDurationSeconds() > 0) {
            this.bleController.startScanner(request.getSearchDurationSeconds());
        } else {
            this.bleController.startScanner();
        }
    }

    @Override // com.allegion.accesssdk.interfaces.DeviceSearchManagement
    public void cancelSearch() throws MobileAccessException {
        if (this.stateManager.getCurrentState() == MobileAccessBLEState.SEARCHING_FOR_DEVICES) {
            this.bleController.stopScanner();
            return;
        }
        AlLog.e("An attempt was made to cancel a search while no search was in progress", new Object[0]);
        Exception exc = new Exception();
        MobileAccessExceptionType mobileAccessExceptionType = MobileAccessExceptionType.OPERATION_FAILED;
        StringHelper.Companion companion = StringHelper.INSTANCE;
        throw new MobileAccessException(exc, mobileAccessExceptionType, companion.getString(R.string.cancel_search_failed_error_description), companion.getString(R.string.cancel_search_failed_failure_reason), null, null, 48, null);
    }

    private final void transitionToSearchingForDevicesIfValid() {
        transitionToState(MobileAccessBLEState.SEARCHING_FOR_DEVICES);
        if (!this.stateManager.getLocalIsInitialized()) {
            AlLog.e("An attempt was made to search for devices prior to initialization", new Object[0]);
            Exception exc = new Exception();
            MobileAccessExceptionType mobileAccessExceptionType = MobileAccessExceptionType.OPERATION_FAILED;
            StringHelper.Companion companion = StringHelper.INSTANCE;
            MobileAccessException mobileAccessException = new MobileAccessException(exc, mobileAccessExceptionType, companion.getString(R.string.search_for_devices_failed_error_description), companion.getString(R.string.not_initialized_failure_reason), companion.getString(R.string.initialize_the_sdk_recovery_suggestion), null, 32, null);
            this.analyticsProvider.failureEvent(ANALYTIC_TAG, AnalyticsConstants.SEARCH_FOR_DEVICES_FAILURE_ACTION, new Pair("Description", "The SDK was not initialized prior to a request to search for devices"));
            attemptRecovery();
            throw mobileAccessException;
        }
        if (this.stateManager.getLocalIsAuthenticated()) {
            return;
        }
        AlLog.e("An attempt was made to search for devices prior to authentication", new Object[0]);
        Exception exc2 = new Exception();
        MobileAccessExceptionType mobileAccessExceptionType2 = MobileAccessExceptionType.OPERATION_FAILED;
        StringHelper.Companion companion2 = StringHelper.INSTANCE;
        MobileAccessException mobileAccessException2 = new MobileAccessException(exc2, mobileAccessExceptionType2, companion2.getString(R.string.search_for_devices_failed_error_description), companion2.getString(R.string.not_authenticated_failure_reason), companion2.getString(R.string.authenticate_the_sdk_recovery_suggestion), null, 32, null);
        this.analyticsProvider.failureEvent(ANALYTIC_TAG, AnalyticsConstants.SEARCH_FOR_DEVICES_FAILURE_ACTION, new Pair("Description", "The SDK was not authenticated prior to a request to search for devices"));
        attemptRecovery();
        throw mobileAccessException2;
    }

    private final void transitionToIdle() {
        MobileAccessBLEStateManagement mobileAccessBLEStateManagement = this.stateManager;
        MobileAccessBLEState mobileAccessBLEState = MobileAccessBLEState.IDLE;
        StateManager.TransitionResult transitionResultTransitionToState = mobileAccessBLEStateManagement.transitionToState(mobileAccessBLEState);
        if (!transitionResultTransitionToState.getTransitionResult() || transitionResultTransitionToState.getPreTransitionState() == mobileAccessBLEState) {
            AlLog.e("Failed to transition to idle state.", new Object[0]);
            Exception exc = new Exception();
            MobileAccessExceptionType mobileAccessExceptionType = MobileAccessExceptionType.ILLEGAL_STATE;
            StringHelper.Companion companion = StringHelper.INSTANCE;
            throw new MobileAccessException(exc, mobileAccessExceptionType, companion.getString(R.string.unable_to_transition_to_idle_error_description), companion.getString(R.string.unable_to_transition_to_idle_failure_reason), companion.getString(R.string.default_recovery_suggestion), null, 32, null);
        }
    }

    private final void transitionToState(MobileAccessBLEState state) {
        StateManager.TransitionResult transitionResultTransitionToState = this.stateManager.transitionToState(state);
        if (transitionResultTransitionToState.getPreTransitionState() == state) {
            AlLog.e("Already in the " + state.name() + " state.", new Object[0]);
            this.analyticsProvider.failureEvent(ANALYTIC_TAG, state.name(), new Pair("Description", "Already in the " + state.name() + " state."));
            Exception exc = new Exception();
            MobileAccessExceptionType mobileAccessExceptionType = MobileAccessExceptionType.REQUESTED_OPERATION_IN_PROGRESS;
            StringHelper.Companion companion = StringHelper.INSTANCE;
            throw new MobileAccessException(exc, mobileAccessExceptionType, companion.getString(R.string.unable_to_transition_states_error_description), companion.getString(R.string.already_in_selected_state_failure_reason), companion.getString(R.string.default_recovery_suggestion), null, 32, null);
        }
        if (transitionResultTransitionToState.getTransitionResult()) {
            return;
        }
        AlLog.e("Failed to transition to " + state.name() + " state.", new Object[0]);
        this.analyticsProvider.failureEvent(ANALYTIC_TAG, state.name(), new Pair("Description", "Failed to transition to the " + state.name() + " state."));
        Exception exc2 = new Exception();
        MobileAccessExceptionType mobileAccessExceptionType2 = MobileAccessExceptionType.ILLEGAL_STATE;
        StringHelper.Companion companion2 = StringHelper.INSTANCE;
        throw new MobileAccessException(exc2, mobileAccessExceptionType2, companion2.getString(R.string.transition_to_specific_state_failed_error_description, state.name()), companion2.getString(R.string.transition_to_specific_state_failed_failure_reason, state.name()), companion2.getString(R.string.default_recovery_suggestion), null, 32, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void attemptRecovery() {
        AlLog.d("Attempting to recover from error state", new Object[0]);
        try {
            transitionToIdle();
        } catch (MobileAccessException unused) {
            AlLog.e("Unable to transition to '" + MobileAccessBLEState.IDLE + "' state - SDK instance may be an in unknown / incorrect state", new Object[0]);
        }
    }

    /* JADX INFO: renamed from: com.allegion.accesssdk.managers.DeviceSearchManager$notifyDelegateOfNewDeviceFound$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.allegion.accesssdk.managers.DeviceSearchManager$notifyDelegateOfNewDeviceFound$1", f = "DeviceSearchManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C00631 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ PlatinumDevice $device;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00631(PlatinumDevice platinumDevice, Continuation<? super C00631> continuation) {
            super(2, continuation);
            this.$device = platinumDevice;
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return DeviceSearchManager.this.new C00631(this.$device, continuation);
        }

        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                DeviceSearchContext deviceSearchContext = DeviceSearchManager.this.searchContext;
                if (deviceSearchContext == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("searchContext");
                    deviceSearchContext = null;
                }
                deviceSearchContext.getDelegate().onAccessDeviceFound(this.$device);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void notifyDelegateOfNewDeviceFound(PlatinumDevice device) {
        BuildersKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), (CoroutineStart) null, new C00631(device, null), 2, (Object) null);
    }

    /* JADX INFO: renamed from: com.allegion.accesssdk.managers.DeviceSearchManager$notifyDelegateOfIsScanningStateChange$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.allegion.accesssdk.managers.DeviceSearchManager$notifyDelegateOfIsScanningStateChange$1", f = "DeviceSearchManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $isScanning;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(boolean z, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$isScanning = z;
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return DeviceSearchManager.this.new AnonymousClass1(this.$isScanning, continuation);
        }

        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                DeviceSearchContext deviceSearchContext = DeviceSearchManager.this.searchContext;
                if (deviceSearchContext == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("searchContext");
                    deviceSearchContext = null;
                }
                deviceSearchContext.getDelegate().onScanStateChange(this.$isScanning);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void notifyDelegateOfIsScanningStateChange(boolean isScanning) {
        BuildersKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), (CoroutineStart) null, new AnonymousClass1(isScanning, null), 2, (Object) null);
    }

    @NotNull
    public final AlBLEController.IBleControllerListener createBleControllerListener$AccessSdk_prodRelease() {
        return new AlBLEController.IBleControllerListener() { // from class: com.allegion.accesssdk.managers.DeviceSearchManager$createBleControllerListener$1
            @Override // com.allegion.accessblecredential.controllers.AlBLEController.IBleControllerListener
            public void onNewDeviceFound(@NotNull CredentialBLEDevice device) {
                Intrinsics.checkNotNullParameter(device, BuildConfig.DEVICE_KEY_REFERENCE);
                DeviceSearchManager deviceSearchManager = this.this$0;
                deviceSearchManager.notifyDelegateOfNewDeviceFound(deviceSearchManager.platinumDeviceFactory.get(new PlatinumDeviceDependenciesAssembly(this.this$0.dependencies.getManagerFactory(), device, this.this$0.dependencies.getSdkConfiguration())));
            }

            @Override // com.allegion.accessblecredential.controllers.AlBLEController.IBleControllerListener
            public void onScanningStateChanged(boolean isScanning) {
                if (this.this$0.stateManager.getCurrentState() == MobileAccessBLEState.SEARCHING_FOR_DEVICES) {
                    this.this$0.notifyDelegateOfIsScanningStateChange(isScanning);
                    if (!isScanning) {
                        this.this$0.attemptRecovery();
                    } else {
                        this.this$0.analyticsProvider.successEvent(DeviceSearchManager.ANALYTIC_TAG, AnalyticsConstants.SEARCH_FOR_DEVICES_STARTED_ACTION, new Pair("Description", "Started a search for devices"));
                    }
                }
            }

            @Override // com.allegion.accessblecredential.controllers.AlBLEController.IBleControllerListener
            public void onError(@NotNull BleException except) {
                Intrinsics.checkNotNullParameter(except, "except");
                if (this.this$0.stateManager.getCurrentState() == MobileAccessBLEState.SEARCHING_FOR_DEVICES) {
                    this.this$0.getBleController().stopScanner();
                    this.this$0.notifyDelegateOfIsScanningStateChange(false);
                    this.this$0.attemptRecovery();
                }
                this.this$0.analyticsProvider.failureEvent(DeviceSearchManager.ANALYTIC_TAG, AnalyticsConstants.SEARCH_FOR_DEVICES_FAILURE_ACTION, new Pair("Description", "Encountered an error while attempting to scan for devices: " + except.getLocalizedMessage()));
            }
        };
    }
}
