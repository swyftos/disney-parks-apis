package com.allegion.accesssdk.actions;

import android.util.Pair;
import com.allegion.accesssdk.R;
import com.allegion.accesssdk.assemblies.InitializationManagerDependenciesAssembly;
import com.allegion.accesssdk.enums.AlSdkEnvironment;
import com.allegion.accesssdk.enums.MobileAccessBLEState;
import com.allegion.accesssdk.exceptions.MobileAccessException;
import com.allegion.accesssdk.exceptions.MobileAccessExceptionType;
import com.allegion.accesssdk.interfaces.InitializableAccountManagement;
import com.allegion.accesssdk.interfaces.InitializableNoTourPayloadManagement;
import com.allegion.accesssdk.interfaces.InitializableRightsManagement;
import com.allegion.accesssdk.interfaces.InitializationManagement;
import com.allegion.accesssdk.interfaces.InitializationStatusListener;
import com.allegion.accesssdk.interfaces.MobileAccessBLEStateManagement;
import com.allegion.accesssdk.managers.StateManager;
import com.allegion.accesssdk.models.MobileAccessConfiguration;
import com.allegion.accesssdk.publishers.MobileAccessConfigurationPublisher;
import com.allegion.accesssdk.utilities.LoggingUtility;
import com.allegion.accesssdk.utilities.StringHelper;
import com.allegion.analytics.appcenter.IAlAnalyticsProvider;
import com.allegion.analytics.appcenter.tracker.IAlEventTracker;
import com.allegion.logging.AlLog;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0017\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\b\u0010\u001a\u001a\u00020\u0017H\u0002J\u0010\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\nH\u0002J\u0018\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\nH\u0002J\b\u0010!\u001a\u00020\u0017H\u0002J\b\u0010\"\u001a\u00020\u0017H\u0002J\b\u0010#\u001a\u00020\u0017H\u0002J\b\u0010$\u001a\u00020\u0017H\u0016R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\u00020\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0013R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/allegion/accesssdk/actions/InitializationManager;", "Lcom/allegion/accesssdk/interfaces/InitializationManagement;", "statusListener", "Lcom/allegion/accesssdk/interfaces/InitializationStatusListener;", "mobileAccessConfigurationPublisher", "Lcom/allegion/accesssdk/publishers/MobileAccessConfigurationPublisher;", "(Lcom/allegion/accesssdk/interfaces/InitializationStatusListener;Lcom/allegion/accesssdk/publishers/MobileAccessConfigurationPublisher;)V", "analyticsProvider", "Lcom/allegion/analytics/appcenter/IAlAnalyticsProvider;", "analyticsTag", "", "initializableAccountManager", "Lcom/allegion/accesssdk/interfaces/InitializableAccountManagement;", "initializablePayloadManager", "Lcom/allegion/accesssdk/interfaces/InitializableNoTourPayloadManagement;", "initializableRightsManager", "Lcom/allegion/accesssdk/interfaces/InitializableRightsManagement;", "isSDKInitialized", "", "()Z", "stateManager", "Lcom/allegion/accesssdk/interfaces/MobileAccessBLEStateManagement;", "initialize", "", "userConfiguration", "Lcom/allegion/accesssdk/models/MobileAccessConfiguration;", "removeLegacyDataFromManagers", "setEnvironment", "environment", "trackFailureInAnalytics", "e", "", "action", "transitionToIdle", "transitionToInitializingIfValid", "transitionToUninitializingIfValid", "uninitialize", "AccessSdk_prodRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class InitializationManager implements InitializationManagement {

    @Nullable
    private IAlAnalyticsProvider analyticsProvider;

    @NotNull
    private final String analyticsTag;
    private InitializableAccountManagement initializableAccountManager;
    private InitializableNoTourPayloadManagement initializablePayloadManager;
    private InitializableRightsManagement initializableRightsManager;

    @NotNull
    private final MobileAccessConfigurationPublisher mobileAccessConfigurationPublisher;
    private MobileAccessBLEStateManagement stateManager;

    @NotNull
    private final InitializationStatusListener statusListener;

    public InitializationManager(@NotNull InitializationStatusListener initializationStatusListener, @NotNull MobileAccessConfigurationPublisher mobileAccessConfigurationPublisher) {
        Intrinsics.checkNotNullParameter(initializationStatusListener, "statusListener");
        Intrinsics.checkNotNullParameter(mobileAccessConfigurationPublisher, "mobileAccessConfigurationPublisher");
        this.statusListener = initializationStatusListener;
        this.mobileAccessConfigurationPublisher = mobileAccessConfigurationPublisher;
        this.analyticsTag = "InitializationManager";
    }

    @Override // com.allegion.accesssdk.interfaces.InitializationManagement
    public boolean isSDKInitialized() {
        MobileAccessBLEStateManagement mobileAccessBLEStateManagement = this.stateManager;
        if (mobileAccessBLEStateManagement == null) {
            return false;
        }
        if (mobileAccessBLEStateManagement == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stateManager");
            mobileAccessBLEStateManagement = null;
        }
        return mobileAccessBLEStateManagement.getLocalIsInitialized();
    }

    @Override // com.allegion.accesssdk.interfaces.InitializationManagement
    public void initialize(@NotNull MobileAccessConfiguration userConfiguration) {
        Intrinsics.checkNotNullParameter(userConfiguration, "userConfiguration");
        LoggingUtility.Companion companion = LoggingUtility.INSTANCE;
        LoggingUtility.Companion.logMethodEntry$default(companion, "initialize", null, 2, null);
        setEnvironment(userConfiguration.getEnvironment());
        this.mobileAccessConfigurationPublisher.publishUpdate(userConfiguration);
        InitializationManagerDependenciesAssembly initializationManagerDependenciesAssemblyInitializationStarted = this.statusListener.initializationStarted(userConfiguration.getApplicationContext());
        StringHelper.INSTANCE.setApplication(userConfiguration.getApplicationContext());
        this.analyticsProvider = initializationManagerDependenciesAssemblyInitializationStarted.getAnalyticsProvider();
        this.stateManager = initializationManagerDependenciesAssemblyInitializationStarted.getStateManager();
        this.initializableAccountManager = initializationManagerDependenciesAssemblyInitializationStarted.getInitializableAccountManager();
        this.initializableRightsManager = initializationManagerDependenciesAssemblyInitializationStarted.getInitializableRightsManager();
        this.initializablePayloadManager = initializationManagerDependenciesAssemblyInitializationStarted.getInitializablePayloadManager();
        transitionToInitializingIfValid();
        initializationManagerDependenciesAssemblyInitializationStarted.getInitializableAccountManager().initialize();
        initializationManagerDependenciesAssemblyInitializationStarted.getInitializableRightsManager().initialize();
        initializationManagerDependenciesAssemblyInitializationStarted.getInitializablePayloadManager().initialize();
        initializationManagerDependenciesAssemblyInitializationStarted.getStateManager().initializationCompleted();
        if (userConfiguration.getRemoveLegacyData()) {
            removeLegacyDataFromManagers();
        }
        transitionToIdle();
        LoggingUtility.Companion.logMethodExit$default(companion, "initialize", null, null, 6, null);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0050  */
    private final void setEnvironment(String environment) {
        AlSdkEnvironment alSdkEnvironment;
        AlSdkEnvironment.Companion companion = AlSdkEnvironment.INSTANCE;
        String lowerCase = environment.toLowerCase();
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        int iHashCode = lowerCase.hashCode();
        if (iHashCode != 3600) {
            if (iHashCode != 99349) {
                if (iHashCode != 3020272) {
                    if (iHashCode == 106669752 && lowerCase.equals("pilot")) {
                        alSdkEnvironment = AlSdkEnvironment.PILOT;
                    } else {
                        alSdkEnvironment = AlSdkEnvironment.PRODUCTION;
                    }
                } else if (lowerCase.equals("beta")) {
                    alSdkEnvironment = AlSdkEnvironment.BETA;
                } else {
                    alSdkEnvironment = AlSdkEnvironment.PRODUCTION;
                }
            } else if (lowerCase.equals("dev")) {
                alSdkEnvironment = AlSdkEnvironment.DEV;
            } else {
                alSdkEnvironment = AlSdkEnvironment.PRODUCTION;
            }
        } else if (lowerCase.equals("qa")) {
            alSdkEnvironment = AlSdkEnvironment.QA;
        } else {
            alSdkEnvironment = AlSdkEnvironment.PRODUCTION;
        }
        companion.setCurrent(alSdkEnvironment);
    }

    @Override // com.allegion.accesssdk.interfaces.InitializationManagement
    public void uninitialize() {
        LoggingUtility.Companion companion = LoggingUtility.INSTANCE;
        InitializableNoTourPayloadManagement initializableNoTourPayloadManagement = null;
        LoggingUtility.Companion.logMethodEntry$default(companion, "uninitialize", null, 2, null);
        transitionToUninitializingIfValid();
        MobileAccessBLEStateManagement mobileAccessBLEStateManagement = this.stateManager;
        if (mobileAccessBLEStateManagement == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stateManager");
            mobileAccessBLEStateManagement = null;
        }
        mobileAccessBLEStateManagement.uninitializationCompleted();
        MobileAccessBLEStateManagement mobileAccessBLEStateManagement2 = this.stateManager;
        if (mobileAccessBLEStateManagement2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stateManager");
            mobileAccessBLEStateManagement2 = null;
        }
        mobileAccessBLEStateManagement2.authenticationCleared();
        InitializableAccountManagement initializableAccountManagement = this.initializableAccountManager;
        if (initializableAccountManagement == null) {
            Intrinsics.throwUninitializedPropertyAccessException("initializableAccountManager");
            initializableAccountManagement = null;
        }
        initializableAccountManagement.uninitialize();
        InitializableRightsManagement initializableRightsManagement = this.initializableRightsManager;
        if (initializableRightsManagement == null) {
            Intrinsics.throwUninitializedPropertyAccessException("initializableRightsManager");
            initializableRightsManagement = null;
        }
        initializableRightsManagement.uninitialize();
        InitializableNoTourPayloadManagement initializableNoTourPayloadManagement2 = this.initializablePayloadManager;
        if (initializableNoTourPayloadManagement2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("initializablePayloadManager");
        } else {
            initializableNoTourPayloadManagement = initializableNoTourPayloadManagement2;
        }
        initializableNoTourPayloadManagement.uninitialize();
        transitionToIdle();
        LoggingUtility.Companion.logMethodExit$default(companion, "uninitialize", null, null, 6, null);
    }

    private final synchronized void transitionToInitializingIfValid() {
        try {
            LoggingUtility.Companion companion = LoggingUtility.INSTANCE;
            MobileAccessBLEStateManagement mobileAccessBLEStateManagement = null;
            LoggingUtility.Companion.logMethodEntry$default(companion, "transitionToInitializingIfValid", null, 2, null);
            if (isSDKInitialized()) {
                AlLog.e("An attempt to initialize an already initialized SDK instance was made in InitializationManager", new Object[0]);
                IllegalStateException illegalStateException = new IllegalStateException();
                MobileAccessExceptionType mobileAccessExceptionType = MobileAccessExceptionType.OPERATION_FAILED;
                StringHelper.Companion companion2 = StringHelper.INSTANCE;
                MobileAccessException mobileAccessException = new MobileAccessException(illegalStateException, mobileAccessExceptionType, companion2.getString(R.string.initialization_manager_failed_to_initialize_error_description), companion2.getString(R.string.initialization_manager_already_initialized_failure_reason), companion2.getString(R.string.initialization_manager_already_initialized_recovery_suggestion), null, 32, null);
                if (this.analyticsProvider != null) {
                    trackFailureInAnalytics(mobileAccessException, this.analyticsTag + " initialize");
                    throw mobileAccessException;
                }
                throw mobileAccessException;
            }
            MobileAccessBLEStateManagement mobileAccessBLEStateManagement2 = this.stateManager;
            if (mobileAccessBLEStateManagement2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stateManager");
            } else {
                mobileAccessBLEStateManagement = mobileAccessBLEStateManagement2;
            }
            MobileAccessBLEState mobileAccessBLEState = MobileAccessBLEState.INITIALIZING;
            StateManager.TransitionResult transitionResultTransitionToState = mobileAccessBLEStateManagement.transitionToState(mobileAccessBLEState);
            if (transitionResultTransitionToState.getPreTransitionState() == mobileAccessBLEState) {
                Exception exc = new Exception();
                MobileAccessExceptionType mobileAccessExceptionType2 = MobileAccessExceptionType.REQUESTED_OPERATION_IN_PROGRESS;
                StringHelper.Companion companion3 = StringHelper.INSTANCE;
                MobileAccessException mobileAccessException2 = new MobileAccessException(exc, mobileAccessExceptionType2, companion3.getString(R.string.transition_to_specific_state_failed_error_description, mobileAccessBLEState.toString()), companion3.getString(R.string.transition_to_specific_state_failed_failure_reason, mobileAccessBLEState.toString()), companion3.getString(R.string.wait_for_operation_to_complete_recovery_suggestion), null, 32, null);
                AlLog.e(mobileAccessException2, "An attempt to initialize while already initializing was made", new Object[0]);
                trackFailureInAnalytics(mobileAccessException2, this.analyticsTag + " transitionToInitializingIfValid");
                throw mobileAccessException2;
            }
            if (!transitionResultTransitionToState.getTransitionResult()) {
                IllegalStateException illegalStateException2 = new IllegalStateException();
                MobileAccessExceptionType mobileAccessExceptionType3 = MobileAccessExceptionType.ILLEGAL_STATE;
                StringHelper.Companion companion4 = StringHelper.INSTANCE;
                MobileAccessException mobileAccessException3 = new MobileAccessException(illegalStateException2, mobileAccessExceptionType3, companion4.getString(R.string.transition_to_specific_state_failed_error_description, mobileAccessBLEState.toString()), companion4.getString(R.string.transition_to_specific_state_failed_failure_reason, mobileAccessBLEState.toString()), companion4.getString(R.string.wait_for_operation_to_complete_recovery_suggestion), null, 32, null);
                AlLog.e(mobileAccessException3, "An attempt to initialize while performing another operation was made", new Object[0]);
                trackFailureInAnalytics(mobileAccessException3, this.analyticsTag + " transitionToInitializingIfValid");
                throw mobileAccessException3;
            }
            LoggingUtility.Companion.logMethodExit$default(companion, "transitionToInitializingIfValid", null, null, 6, null);
        } catch (Throwable th) {
            throw th;
        }
    }

    private final synchronized void transitionToUninitializingIfValid() {
        try {
            LoggingUtility.Companion companion = LoggingUtility.INSTANCE;
            MobileAccessBLEStateManagement mobileAccessBLEStateManagement = null;
            LoggingUtility.Companion.logMethodEntry$default(companion, "transitionToUninitializingIfValid", null, 2, null);
            if (!isSDKInitialized()) {
                AlLog.e("An attempt to uninitialize an already uninitialized SDK instance was made in InitializationManager", new Object[0]);
                IllegalStateException illegalStateException = new IllegalStateException();
                MobileAccessExceptionType mobileAccessExceptionType = MobileAccessExceptionType.OPERATION_FAILED;
                StringHelper.Companion companion2 = StringHelper.INSTANCE;
                throw new MobileAccessException(illegalStateException, mobileAccessExceptionType, companion2.getString(R.string.initialization_manager_failed_to_uninitialize_error_description), companion2.getString(R.string.initialization_manager_already_uninitialized_failure_reason), companion2.getString(R.string.initialization_manager_initialize_the_sdk_recovery_suggestion), null, 32, null);
            }
            MobileAccessBLEStateManagement mobileAccessBLEStateManagement2 = this.stateManager;
            if (mobileAccessBLEStateManagement2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stateManager");
            } else {
                mobileAccessBLEStateManagement = mobileAccessBLEStateManagement2;
            }
            MobileAccessBLEState mobileAccessBLEState = MobileAccessBLEState.UNINITIALIZING;
            StateManager.TransitionResult transitionResultTransitionToState = mobileAccessBLEStateManagement.transitionToState(mobileAccessBLEState);
            Intrinsics.checkNotNull(transitionResultTransitionToState);
            if (transitionResultTransitionToState.getPreTransitionState() == mobileAccessBLEState) {
                IllegalStateException illegalStateException2 = new IllegalStateException();
                MobileAccessExceptionType mobileAccessExceptionType2 = MobileAccessExceptionType.REQUESTED_OPERATION_IN_PROGRESS;
                StringHelper.Companion companion3 = StringHelper.INSTANCE;
                MobileAccessException mobileAccessException = new MobileAccessException(illegalStateException2, mobileAccessExceptionType2, companion3.getString(R.string.transition_to_specific_state_failed_error_description, mobileAccessBLEState.toString()), companion3.getString(R.string.transition_to_specific_state_failed_failure_reason, mobileAccessBLEState.toString()), companion3.getString(R.string.wait_for_operation_to_complete_recovery_suggestion), null, 32, null);
                AlLog.e(mobileAccessException, "An attempt to uninitialize while already uninitializing was made", new Object[0]);
                trackFailureInAnalytics(mobileAccessException, this.analyticsTag + " transitionToUninitializingIfValid");
                throw mobileAccessException;
            }
            if (!transitionResultTransitionToState.getTransitionResult()) {
                IllegalStateException illegalStateException3 = new IllegalStateException();
                MobileAccessExceptionType mobileAccessExceptionType3 = MobileAccessExceptionType.ILLEGAL_STATE;
                StringHelper.Companion companion4 = StringHelper.INSTANCE;
                MobileAccessException mobileAccessException2 = new MobileAccessException(illegalStateException3, mobileAccessExceptionType3, companion4.getString(R.string.transition_to_specific_state_failed_error_description, mobileAccessBLEState.toString()), companion4.getString(R.string.transition_to_specific_state_failed_failure_reason, mobileAccessBLEState.toString()), companion4.getString(R.string.wait_for_operation_to_complete_recovery_suggestion), null, 32, null);
                AlLog.e(mobileAccessException2, "transition to " + mobileAccessBLEState + " did not occur, the previous state was " + transitionResultTransitionToState.getPreTransitionState(), new Object[0]);
                String str = this.analyticsTag;
                StringBuilder sb = new StringBuilder();
                sb.append(str);
                sb.append(" transitionToUninitializingIfValid");
                trackFailureInAnalytics(mobileAccessException2, sb.toString());
                throw mobileAccessException2;
            }
            LoggingUtility.Companion.logMethodExit$default(companion, "transitionToUninitializingIfValid", null, null, 6, null);
        } catch (Throwable th) {
            throw th;
        }
    }

    private final synchronized void transitionToIdle() {
        try {
            LoggingUtility.Companion companion = LoggingUtility.INSTANCE;
            MobileAccessBLEStateManagement mobileAccessBLEStateManagement = null;
            LoggingUtility.Companion.logMethodEntry$default(companion, "transitionToIdle", null, 2, null);
            MobileAccessBLEStateManagement mobileAccessBLEStateManagement2 = this.stateManager;
            if (mobileAccessBLEStateManagement2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stateManager");
            } else {
                mobileAccessBLEStateManagement = mobileAccessBLEStateManagement2;
            }
            MobileAccessBLEState mobileAccessBLEState = MobileAccessBLEState.IDLE;
            StateManager.TransitionResult transitionResultTransitionToState = mobileAccessBLEStateManagement.transitionToState(mobileAccessBLEState);
            Intrinsics.checkNotNull(transitionResultTransitionToState);
            if (!transitionResultTransitionToState.getTransitionResult()) {
                IllegalStateException illegalStateException = new IllegalStateException();
                MobileAccessExceptionType mobileAccessExceptionType = MobileAccessExceptionType.ILLEGAL_STATE;
                StringHelper.Companion companion2 = StringHelper.INSTANCE;
                MobileAccessException mobileAccessException = new MobileAccessException(illegalStateException, mobileAccessExceptionType, companion2.getString(R.string.transition_to_specific_state_failed_error_description, mobileAccessBLEState.toString()), companion2.getString(R.string.transition_to_specific_state_failed_failure_reason, mobileAccessBLEState.toString()), companion2.getString(R.string.wait_for_operation_to_complete_recovery_suggestion), null, 32, null);
                AlLog.e(mobileAccessException, "transition to " + mobileAccessBLEState + " did not occur, the previous state was " + transitionResultTransitionToState.getPreTransitionState(), new Object[0]);
                String str = this.analyticsTag;
                StringBuilder sb = new StringBuilder();
                sb.append(str);
                sb.append(" transitionToIdle");
                trackFailureInAnalytics(mobileAccessException, sb.toString());
                throw mobileAccessException;
            }
            LoggingUtility.Companion.logMethodExit$default(companion, "transitionToIdle", null, null, 6, null);
        } catch (Throwable th) {
            throw th;
        }
    }

    private final void trackFailureInAnalytics(Throwable e, String action) {
        IAlEventTracker iAlEventTrackerTrack;
        IAlAnalyticsProvider iAlAnalyticsProvider = this.analyticsProvider;
        if (iAlAnalyticsProvider == null || (iAlEventTrackerTrack = iAlAnalyticsProvider.track()) == null) {
            return;
        }
        iAlEventTrackerTrack.failureEvent(this.analyticsTag, action, new Pair(this.analyticsTag, e.getMessage()));
    }

    private final void removeLegacyDataFromManagers() {
        LoggingUtility.Companion companion = LoggingUtility.INSTANCE;
        InitializableRightsManagement initializableRightsManagement = null;
        LoggingUtility.Companion.logMethodEntry$default(companion, "removeLegacyDataFromManagers", null, 2, null);
        InitializableAccountManagement initializableAccountManagement = this.initializableAccountManager;
        if (initializableAccountManagement == null) {
            Intrinsics.throwUninitializedPropertyAccessException("initializableAccountManager");
            initializableAccountManagement = null;
        }
        initializableAccountManagement.removeLegacyData();
        InitializableNoTourPayloadManagement initializableNoTourPayloadManagement = this.initializablePayloadManager;
        if (initializableNoTourPayloadManagement == null) {
            Intrinsics.throwUninitializedPropertyAccessException("initializablePayloadManager");
            initializableNoTourPayloadManagement = null;
        }
        initializableNoTourPayloadManagement.removeLegacyData();
        InitializableRightsManagement initializableRightsManagement2 = this.initializableRightsManager;
        if (initializableRightsManagement2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("initializableRightsManager");
        } else {
            initializableRightsManagement = initializableRightsManagement2;
        }
        initializableRightsManagement.removeLegacyData();
        LoggingUtility.Companion.logMethodExit$default(companion, "removeLegacyDataFromManagers", null, null, 6, null);
    }
}
