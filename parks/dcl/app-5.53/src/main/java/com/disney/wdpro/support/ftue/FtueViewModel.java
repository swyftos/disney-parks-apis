package com.disney.wdpro.support.ftue;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.commons.permissions.Permissions;
import com.disney.wdpro.facility.feature.permissions.PermissionsRepository;
import com.disney.wdpro.facility.feature.permissions.model.FlowModel;
import com.disney.wdpro.facility.model.DynamicAnalytics;
import com.disney.wdpro.support.dashboard.Action;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: FtueViewModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000b\b&\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ#\u0010\u000f\u001a\u00020\u000e2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0013\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0013\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\f0\u0011¢\u0006\u0004\b\u0015\u0010\u0014J\u0013\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\f0\u0011¢\u0006\u0004\b\u0016\u0010\u0014J\u0013\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\f0\u0011¢\u0006\u0004\b\u0017\u0010\u0014J\u0013\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0011¢\u0006\u0004\b\u0018\u0010\u0014J\u0013\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\f0\u0011¢\u0006\u0004\b\u0019\u0010\u0014J\u0013\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\f0\u0011¢\u0006\u0004\b\u001a\u0010\u0014J\r\u0010\u001b\u001a\u00020\u000e¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u000eH\u0004¢\u0006\u0004\b\u001d\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001e\u0010\u001cJ\u0017\u0010!\u001a\u00020\f2\u0006\u0010 \u001a\u00020\u001fH\u0004¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u000eH\u0004¢\u0006\u0004\b#\u0010\u001cJ7\u0010%\u001a\u00020\f2\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n2\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nH\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u000eH\u0016¢\u0006\u0004\b'\u0010\u001cJ\u0017\u0010*\u001a\u00020\u000e2\b\u0010)\u001a\u0004\u0018\u00010(¢\u0006\u0004\b*\u0010+J\u0019\u0010,\u001a\u00020\u000e2\b\u0010)\u001a\u0004\u0018\u00010(H\u0004¢\u0006\u0004\b,\u0010+J\u000f\u0010-\u001a\u00020\u000eH\u0016¢\u0006\u0004\b-\u0010\u001cJ\r\u0010.\u001a\u00020\u000e¢\u0006\u0004\b.\u0010\u001cR\u001a\u0010\u0003\u001a\u00020\u00028\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0003\u0010/\u001a\u0004\b0\u00101R\u001a\u0010\u0007\u001a\u00020\u00068\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0007\u00102\u001a\u0004\b3\u00104R\u001a\u00106\u001a\b\u0012\u0004\u0012\u00020\f058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u001a\u00108\u001a\b\u0012\u0004\u0012\u00020\f058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00107R\u001a\u00109\u001a\b\u0012\u0004\u0012\u00020\f058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u00107R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000b058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u00107R\u001a\u0010:\u001a\b\u0012\u0004\u0012\u00020\f058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u00107R \u0010;\u001a\b\u0012\u0004\u0012\u00020\u0012058\u0004X\u0084\u0004¢\u0006\f\n\u0004\b;\u00107\u001a\u0004\b\u0013\u0010<R\u001a\u0010=\u001a\b\u0012\u0004\u0012\u00020\f058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u00107R\u0016\u0010>\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u001c\u0010E\u001a\u00020@8&@&X¦\u000e¢\u0006\f\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\u001e\u0010J\u001a\u0004\u0018\u00010\u000b8&@&X¦\u000e¢\u0006\f\u001a\u0004\bF\u0010G\"\u0004\bH\u0010I¨\u0006K"}, d2 = {"Lcom/disney/wdpro/support/ftue/FtueViewModel;", "Landroidx/lifecycle/ViewModel;", "Lcom/disney/wdpro/facility/feature/permissions/PermissionsRepository;", "repository", "Lcom/disney/wdpro/support/ftue/FtueActionHelper;", "ftueActionHelper", "Lcom/disney/wdpro/analytics/AnalyticsHelper;", "analyticsHelper", "<init>", "(Lcom/disney/wdpro/facility/feature/permissions/PermissionsRepository;Lcom/disney/wdpro/support/ftue/FtueActionHelper;Lcom/disney/wdpro/analytics/AnalyticsHelper;)V", "", "", "", "permissions", "", "checkNotifyHasLocation", "(Ljava/util/Map;)V", "Landroidx/lifecycle/LiveData;", "", "getResult", "()Landroidx/lifecycle/LiveData;", "getFinish", "getIsDismissed", "getPermanentlyDenied", "getOnSuccess", "getHasLocation", "getLocationRequested", "onSuccess", "()V", "finish", "onBackPressed", "Lcom/disney/wdpro/support/ftue/ActionModel;", "action", "isGranted", "(Lcom/disney/wdpro/support/ftue/ActionModel;)Z", "dismiss", "shouldShowRationale", "onRequestPermissionsResult", "(Ljava/util/Map;Ljava/util/Map;)Z", "onResume", "Lcom/disney/wdpro/facility/model/DynamicAnalytics;", "analytics", "trackAction", "(Lcom/disney/wdpro/facility/model/DynamicAnalytics;)V", "trackState", "completedAnimationFinished", "setLocationRequested", "Lcom/disney/wdpro/facility/feature/permissions/PermissionsRepository;", "getRepository", "()Lcom/disney/wdpro/facility/feature/permissions/PermissionsRepository;", "Lcom/disney/wdpro/analytics/AnalyticsHelper;", "getAnalyticsHelper", "()Lcom/disney/wdpro/analytics/AnalyticsHelper;", "Landroidx/lifecycle/MutableLiveData;", "shouldFinish", "Landroidx/lifecycle/MutableLiveData;", "isDismissed", "permanentlyDenied", "hasLocation", "result", "()Landroidx/lifecycle/MutableLiveData;", "locationPermissionRequested", "successDone", "Z", "Lcom/disney/wdpro/facility/feature/permissions/model/FlowModel;", "getFtueLob", "()Lcom/disney/wdpro/facility/feature/permissions/model/FlowModel;", "setFtueLob", "(Lcom/disney/wdpro/facility/feature/permissions/model/FlowModel;)V", "ftueLob", "getSuccessUrl", "()Ljava/lang/String;", "setSuccessUrl", "(Ljava/lang/String;)V", "successUrl", "disney-support-lib_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nFtueViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FtueViewModel.kt\ncom/disney/wdpro/support/ftue/FtueViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,182:1\n1#2:183\n*E\n"})
public abstract class FtueViewModel extends ViewModel {
    private final AnalyticsHelper analyticsHelper;
    private final MutableLiveData<Boolean> hasLocation;
    private final MutableLiveData<Boolean> isDismissed;
    private final MutableLiveData<Boolean> locationPermissionRequested;
    private final MutableLiveData<String> onSuccess;
    private final MutableLiveData<Boolean> permanentlyDenied;
    private final PermissionsRepository repository;
    private final MutableLiveData<Integer> result;
    private final MutableLiveData<Boolean> shouldFinish;
    private boolean successDone;

    public abstract FlowModel getFtueLob();

    public abstract String getSuccessUrl();

    public void onResume() {
    }

    protected final PermissionsRepository getRepository() {
        return this.repository;
    }

    public FtueViewModel(PermissionsRepository permissionsRepository, FtueActionHelper ftueActionHelper, AnalyticsHelper analyticsHelper) {
        Intrinsics.checkNotNullParameter(permissionsRepository, "repository");
        Intrinsics.checkNotNullParameter(ftueActionHelper, "ftueActionHelper");
        Intrinsics.checkNotNullParameter(analyticsHelper, "analyticsHelper");
        this.repository = permissionsRepository;
        this.analyticsHelper = analyticsHelper;
        this.shouldFinish = new MutableLiveData<>();
        this.isDismissed = new MutableLiveData<>();
        this.permanentlyDenied = new MutableLiveData<>();
        this.onSuccess = new MutableLiveData<>();
        this.hasLocation = new MutableLiveData<>();
        this.result = new MutableLiveData<>();
        this.locationPermissionRequested = new MutableLiveData<>();
    }

    /* JADX INFO: renamed from: getResult, reason: collision with other method in class */
    protected final MutableLiveData<Integer> m1208getResult() {
        return this.result;
    }

    public final LiveData<Integer> getResult() {
        return this.result;
    }

    public final LiveData<Boolean> getFinish() {
        return this.shouldFinish;
    }

    public final LiveData<Boolean> getIsDismissed() {
        return this.isDismissed;
    }

    public final LiveData<Boolean> getPermanentlyDenied() {
        return this.permanentlyDenied;
    }

    public final LiveData<String> getOnSuccess() {
        return this.onSuccess;
    }

    public final LiveData<Boolean> getHasLocation() {
        return this.hasLocation;
    }

    public final LiveData<Boolean> getLocationRequested() {
        return this.locationPermissionRequested;
    }

    public final void onSuccess() {
        if (this.successDone) {
            return;
        }
        String successUrl = getSuccessUrl();
        if (successUrl != null) {
            this.onSuccess.setValue(successUrl);
        }
        this.successDone = true;
        this.result.setValue(-1);
    }

    protected final void finish() {
        this.shouldFinish.setValue(Boolean.TRUE);
    }

    public void onBackPressed() {
        this.isDismissed.setValue(Boolean.TRUE);
    }

    protected final boolean isGranted(ActionModel action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (action.getActionIncomplete().getAction() instanceof Action.DeepLink) {
            ((Action.DeepLink) action.getActionIncomplete().getAction()).getUrl();
        }
        throw null;
    }

    protected final void dismiss() {
        this.isDismissed.setValue(Boolean.TRUE);
    }

    private final void checkNotifyHasLocation(Map<String, Boolean> permissions) {
        if (Intrinsics.areEqual(((Map.Entry) CollectionsKt.first(permissions.entrySet())).getKey(), Permissions.LOCATION.getPermissionName())) {
            throw null;
        }
    }

    public boolean onRequestPermissionsResult(Map<String, Boolean> isGranted, Map<String, Boolean> shouldShowRationale) {
        Intrinsics.checkNotNullParameter(isGranted, "isGranted");
        Intrinsics.checkNotNullParameter(shouldShowRationale, "shouldShowRationale");
        if (isGranted.entrySet().isEmpty() || shouldShowRationale.entrySet().isEmpty()) {
            return false;
        }
        Map.Entry entry = (Map.Entry) CollectionsKt.first(isGranted.entrySet());
        if (((Boolean) entry.getValue()).booleanValue()) {
            checkNotifyHasLocation(isGranted);
        }
        if (!((Boolean) entry.getValue()).booleanValue() && !((Boolean) ((Map.Entry) CollectionsKt.first(shouldShowRationale.entrySet())).getValue()).booleanValue()) {
            this.permanentlyDenied.setValue(Boolean.TRUE);
        }
        return ((Boolean) entry.getValue()).booleanValue();
    }

    public final void trackAction(DynamicAnalytics analytics) {
        if (analytics != null) {
            AnalyticsHelper analyticsHelper = this.analyticsHelper;
            String action = analytics.getAction();
            if (action == null) {
                action = "not set";
            }
            analyticsHelper.trackAction(action, analytics.getData());
        }
    }

    protected final void trackState(DynamicAnalytics analytics) {
        if (analytics != null) {
            AnalyticsHelper analyticsHelper = this.analyticsHelper;
            String state = analytics.getState();
            if (state == null) {
                state = "not set";
            }
            analyticsHelper.trackStateWithSTEM(state, getClass().getCanonicalName(), analytics.getData());
        }
    }

    public void completedAnimationFinished() {
        onSuccess();
        dismiss();
    }

    public final void setLocationRequested() {
        this.locationPermissionRequested.setValue(Boolean.TRUE);
    }
}
