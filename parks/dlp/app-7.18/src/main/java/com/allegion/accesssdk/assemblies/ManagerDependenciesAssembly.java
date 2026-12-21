package com.allegion.accesssdk.assemblies;

import com.allegion.accesssdk.R;
import com.allegion.accesssdk.actions.BLEManagerFactory;
import com.allegion.accesssdk.exceptions.MobileAccessException;
import com.allegion.accesssdk.exceptions.MobileAccessExceptionType;
import com.allegion.accesssdk.interfaces.MobileAccessBLEStateManagement;
import com.allegion.accesssdk.utilities.StringHelper;
import com.allegion.analytics.appcenter.IAlAnalyticsProvider;
import com.allegion.logging.AlLog;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b \u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u001e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0006@BX\u0086.¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001e\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\n@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/allegion/accesssdk/assemblies/ManagerDependenciesAssembly;", "", "managerFactory", "Lcom/allegion/accesssdk/actions/BLEManagerFactory;", "(Lcom/allegion/accesssdk/actions/BLEManagerFactory;)V", "<set-?>", "Lcom/allegion/analytics/appcenter/IAlAnalyticsProvider;", "analyticsProvider", "getAnalyticsProvider", "()Lcom/allegion/analytics/appcenter/IAlAnalyticsProvider;", "Lcom/allegion/accesssdk/interfaces/MobileAccessBLEStateManagement;", "stateManager", "getStateManager", "()Lcom/allegion/accesssdk/interfaces/MobileAccessBLEStateManagement;", "AccessSdk_prodRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public abstract class ManagerDependenciesAssembly {
    private IAlAnalyticsProvider analyticsProvider;

    @NotNull
    private MobileAccessBLEStateManagement stateManager;

    public ManagerDependenciesAssembly(@NotNull BLEManagerFactory bLEManagerFactory) {
        Unit unit;
        Intrinsics.checkNotNullParameter(bLEManagerFactory, "managerFactory");
        IAlAnalyticsProvider analyticsProvider = bLEManagerFactory.getSingletonManagerFactory().getAnalyticsProvider();
        if (analyticsProvider != null) {
            this.analyticsProvider = analyticsProvider;
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            AlLog.e("A ManagerDependenciesAssembly was unable to instantiate as an analyticsProvider was null in the provided BLEManagerFactory", new Object[0]);
            NullPointerException nullPointerException = new NullPointerException();
            MobileAccessExceptionType mobileAccessExceptionType = MobileAccessExceptionType.GENERAL_ERROR;
            StringHelper.Companion companion = StringHelper.INSTANCE;
            throw new MobileAccessException(nullPointerException, mobileAccessExceptionType, companion.getString(R.string.setup_objects_instantiation_error_description), companion.getString(R.string.dependency_assembly_instantiation_failure_reason), companion.getString(R.string.default_recovery_suggestion), null, 32, null);
        }
        this.stateManager = bLEManagerFactory.getSingletonManagerFactory().getStateManager();
    }

    @NotNull
    public final IAlAnalyticsProvider getAnalyticsProvider() {
        IAlAnalyticsProvider iAlAnalyticsProvider = this.analyticsProvider;
        if (iAlAnalyticsProvider != null) {
            return iAlAnalyticsProvider;
        }
        Intrinsics.throwUninitializedPropertyAccessException("analyticsProvider");
        return null;
    }

    @NotNull
    public final MobileAccessBLEStateManagement getStateManager() {
        return this.stateManager;
    }
}
