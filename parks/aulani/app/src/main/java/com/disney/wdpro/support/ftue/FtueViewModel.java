package com.disney.wdpro.support.ftue;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.commons.permissions.Permissions;
import com.disney.wdpro.facility.feature.permissions.PermissionsRepository;
import com.disney.wdpro.facility.feature.permissions.model.FlowModel;
import com.disney.wdpro.facility.model.DynamicAnalytics;
import com.disney.wdpro.support.dashboard.Action;
import com.disney.wdpro.support.util.AnalyticsConstants;
import com.tekartik.sqflite.Constant;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FtueViewModel.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\b&\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u001c\u0010$\u001a\u00020%2\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00150'H\u0002J\b\u0010(\u001a\u00020%H\u0016J\b\u0010)\u001a\u00020%H\u0004J\b\u0010*\u001a\u00020%H\u0004J\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00150,J\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00150,J\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00150,J\u0006\u0010/\u001a\u00020\u000eJ\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u00180,J\f\u00101\u001a\b\u0012\u0004\u0012\u00020\u00150,J\f\u00102\u001a\b\u0012\u0004\u0012\u00020\u00150,J\u0010\u00103\u001a\u00020\u00152\u0006\u00104\u001a\u000205H\u0004J\u0006\u00106\u001a\u00020%J0\u00107\u001a\u00020\u00152\u0012\u00103\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00150'2\u0012\u00108\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00150'H\u0016J\b\u00109\u001a\u00020%H\u0016J\u0006\u0010\u0017\u001a\u00020%J\u0010\u0010:\u001a\u00020%2\b\u0010;\u001a\u0004\u0018\u00010<J\u0012\u0010=\u001a\u00020%2\b\u0010;\u001a\u0004\u0018\u00010<H\u0004R\u0014\u0010\u0006\u001a\u00020\u0007X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u0004\u001a\u00020\u0005X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0018\u0010\r\u001a\u00020\u000eX¦\u000e¢\u0006\f\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0002\u001a\u00020\u0003X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u001f\u001a\u0004\u0018\u00010\u0018X¦\u000e¢\u0006\f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u0006>"}, d2 = {"Lcom/disney/wdpro/support/ftue/FtueViewModel;", "Landroidx/lifecycle/ViewModel;", "repository", "Lcom/disney/wdpro/facility/feature/permissions/PermissionsRepository;", "ftueActionHelper", "Lcom/disney/wdpro/support/ftue/FtueActionHelper;", "analyticsHelper", "Lcom/disney/wdpro/analytics/AnalyticsHelper;", "(Lcom/disney/wdpro/facility/feature/permissions/PermissionsRepository;Lcom/disney/wdpro/support/ftue/FtueActionHelper;Lcom/disney/wdpro/analytics/AnalyticsHelper;)V", "getAnalyticsHelper", "()Lcom/disney/wdpro/analytics/AnalyticsHelper;", "getFtueActionHelper", "()Lcom/disney/wdpro/support/ftue/FtueActionHelper;", "ftueLob", "Lcom/disney/wdpro/facility/feature/permissions/model/FlowModel;", "getFtueLob", "()Lcom/disney/wdpro/facility/feature/permissions/model/FlowModel;", "setFtueLob", "(Lcom/disney/wdpro/facility/feature/permissions/model/FlowModel;)V", "hasLocation", "Landroidx/lifecycle/MutableLiveData;", "", "isDismissed", "onSuccess", "", "permanentlyDenied", "getRepository", "()Lcom/disney/wdpro/facility/feature/permissions/PermissionsRepository;", Constant.PARAM_RESULT, "shouldFinish", "successDone", "successUrl", "getSuccessUrl", "()Ljava/lang/String;", "setSuccessUrl", "(Ljava/lang/String;)V", "checkNotifyHasLocation", "", "permissions", "", "completedAnimationFinished", "dismiss", "finish", "getFinish", "Landroidx/lifecycle/LiveData;", "getHasLocation", "getIsDismissed", "getLob", "getOnSuccess", "getPermanentlyDenied", "getResult", "isGranted", AnalyticsConstants.ACTION, "Lcom/disney/wdpro/support/ftue/ActionModel;", "onBackPressed", "onRequestPermissionsResult", "shouldShowRationale", "onResume", "trackAction", "analytics", "Lcom/disney/wdpro/facility/model/DynamicAnalytics;", "trackState", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public abstract class FtueViewModel extends ViewModel {
    private final AnalyticsHelper analyticsHelper;
    private final FtueActionHelper ftueActionHelper;
    private final MutableLiveData<Boolean> hasLocation;
    private final MutableLiveData<Boolean> isDismissed;
    private final MutableLiveData<String> onSuccess;
    private final MutableLiveData<Boolean> permanentlyDenied;
    private final PermissionsRepository repository;
    private final MutableLiveData<Boolean> result;
    private final MutableLiveData<Boolean> shouldFinish;
    private boolean successDone;

    public abstract FlowModel getFtueLob();

    public abstract String getSuccessUrl();

    public void onResume() {
    }

    public abstract void setFtueLob(FlowModel flowModel);

    public abstract void setSuccessUrl(String str);

    protected final PermissionsRepository getRepository() {
        return this.repository;
    }

    protected final FtueActionHelper getFtueActionHelper() {
        return this.ftueActionHelper;
    }

    protected final AnalyticsHelper getAnalyticsHelper() {
        return this.analyticsHelper;
    }

    public FtueViewModel(PermissionsRepository permissionsRepository, FtueActionHelper ftueActionHelper, AnalyticsHelper analyticsHelper) {
        Intrinsics.checkNotNullParameter(permissionsRepository, "repository");
        Intrinsics.checkNotNullParameter(ftueActionHelper, "ftueActionHelper");
        Intrinsics.checkNotNullParameter(analyticsHelper, "analyticsHelper");
        this.repository = permissionsRepository;
        this.ftueActionHelper = ftueActionHelper;
        this.analyticsHelper = analyticsHelper;
        this.shouldFinish = new MutableLiveData<>();
        this.isDismissed = new MutableLiveData<>();
        this.permanentlyDenied = new MutableLiveData<>();
        this.onSuccess = new MutableLiveData<>();
        this.hasLocation = new MutableLiveData<>();
        this.result = new MutableLiveData<>();
    }

    public final LiveData<Boolean> getResult() {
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

    public final void onSuccess() {
        if (this.successDone) {
            return;
        }
        String successUrl = getSuccessUrl();
        if (successUrl != null) {
            this.onSuccess.setValue(successUrl);
        }
        this.successDone = true;
        this.result.setValue(true);
    }

    protected final void finish() {
        this.shouldFinish.setValue(true);
    }

    public final void onBackPressed() {
        this.isDismissed.setValue(true);
    }

    protected final boolean isGranted(ActionModel action) {
        Intrinsics.checkNotNullParameter(action, AnalyticsConstants.ACTION);
        return this.ftueActionHelper.isGranted(action.getActionIncomplete().getAction() instanceof Action.DeepLink ? ((Action.DeepLink) action.getActionIncomplete().getAction()).getUrl() : "");
    }

    protected final void dismiss() {
        this.isDismissed.setValue(true);
    }

    public final FlowModel getLob() {
        return getFtueLob();
    }

    private final void checkNotifyHasLocation(Map<String, Boolean> permissions) {
        if (Intrinsics.areEqual(((Map.Entry) CollectionsKt.first(permissions.entrySet())).getKey(), Permissions.LOCATION.getPermissionName()) && this.ftueActionHelper.isGranted(FtueActionHelper.LOCATION_REGEX)) {
            this.hasLocation.setValue(true);
        }
    }

    public boolean onRequestPermissionsResult(Map<String, Boolean> isGranted, Map<String, Boolean> shouldShowRationale) {
        Intrinsics.checkNotNullParameter(isGranted, "isGranted");
        Intrinsics.checkNotNullParameter(shouldShowRationale, "shouldShowRationale");
        Map.Entry entry = (Map.Entry) CollectionsKt.first(isGranted.entrySet());
        if (((Boolean) entry.getValue()).booleanValue()) {
            checkNotifyHasLocation(isGranted);
        }
        if (!((Boolean) entry.getValue()).booleanValue() && !((Boolean) ((Map.Entry) CollectionsKt.first(shouldShowRationale.entrySet())).getValue()).booleanValue()) {
            this.permanentlyDenied.setValue(true);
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
}
