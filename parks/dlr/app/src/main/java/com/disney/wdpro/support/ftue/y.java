package com.disney.wdpro.support.ftue;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import com.disney.wdpro.facility.feature.permissions.PermissionsRepository;
import com.disney.wdpro.facility.feature.permissions.model.FlowModel;
import com.disney.wdpro.facility.model.DynamicAnalytics;
import com.disney.wdpro.support.dashboard.Action;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000b\b'\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ#\u0010\u000f\u001a\u00020\u000e2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0013\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0013\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\f0\u0011¢\u0006\u0004\b\u0015\u0010\u0014J\u0013\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\f0\u0011¢\u0006\u0004\b\u0016\u0010\u0014J\u0013\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\f0\u0011¢\u0006\u0004\b\u0017\u0010\u0014J\u0013\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0011¢\u0006\u0004\b\u0018\u0010\u0014J\u0013\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\f0\u0011¢\u0006\u0004\b\u0019\u0010\u0014J\u0013\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\f0\u0011¢\u0006\u0004\b\u001a\u0010\u0014J\r\u0010\u001b\u001a\u00020\u000e¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u000eH\u0004¢\u0006\u0004\b\u001d\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001e\u0010\u001cJ\u0017\u0010!\u001a\u00020\f2\u0006\u0010 \u001a\u00020\u001fH\u0004¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u000eH\u0004¢\u0006\u0004\b#\u0010\u001cJ7\u0010&\u001a\u00020\f2\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n2\u0012\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nH\u0016¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u000eH\u0016¢\u0006\u0004\b(\u0010\u001cJ\u0017\u0010+\u001a\u00020\u000e2\b\u0010*\u001a\u0004\u0018\u00010)¢\u0006\u0004\b+\u0010,J\u0019\u0010-\u001a\u00020\u000e2\b\u0010*\u001a\u0004\u0018\u00010)H\u0004¢\u0006\u0004\b-\u0010,J\u000f\u0010.\u001a\u00020\u000eH\u0016¢\u0006\u0004\b.\u0010\u001cJ\r\u0010/\u001a\u00020\u000e¢\u0006\u0004\b/\u0010\u001cR\u001a\u0010\u0003\u001a\u00020\u00028\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0003\u00100\u001a\u0004\b1\u00102R\u001a\u0010\u0005\u001a\u00020\u00048\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0005\u00103\u001a\u0004\b4\u00105R\u001a\u0010\u0007\u001a\u00020\u00068\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0007\u00106\u001a\u0004\b7\u00108R\u001a\u0010:\u001a\b\u0012\u0004\u0012\u00020\f098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u001a\u0010<\u001a\b\u0012\u0004\u0012\u00020\f098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010;R\u001a\u0010=\u001a\b\u0012\u0004\u0012\u00020\f098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010;R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000b098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010;R\u001a\u0010>\u001a\b\u0012\u0004\u0012\u00020\f098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010;R \u0010?\u001a\b\u0012\u0004\u0012\u00020\u0012098\u0004X\u0084\u0004¢\u0006\f\n\u0004\b?\u0010;\u001a\u0004\b@\u0010AR\u001a\u0010B\u001a\b\u0012\u0004\u0012\u00020\f098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010;R\u0016\u0010C\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u001c\u0010J\u001a\u00020E8&@&X¦\u000e¢\u0006\f\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR\u001e\u0010O\u001a\u0004\u0018\u00010\u000b8&@&X¦\u000e¢\u0006\f\u001a\u0004\bK\u0010L\"\u0004\bM\u0010N¨\u0006P"}, d2 = {"Lcom/disney/wdpro/support/ftue/y;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/facility/feature/permissions/PermissionsRepository;", "repository", "Lcom/disney/wdpro/support/ftue/e;", "ftueActionHelper", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "<init>", "(Lcom/disney/wdpro/facility/feature/permissions/PermissionsRepository;Lcom/disney/wdpro/support/ftue/e;Lcom/disney/wdpro/analytics/k;)V", "", "", "", "permissions", "", "r", "(Ljava/util/Map;)V", "Landroidx/lifecycle/m0;", "", "C", "()Landroidx/lifecycle/m0;", "u", "x", "A", "z", "w", "y", "onSuccess", "()V", "t", "onBackPressed", "Lcom/disney/wdpro/support/ftue/a;", "action", "F", "(Lcom/disney/wdpro/support/ftue/a;)Z", "dismiss", "isGranted", "shouldShowRationale", "G", "(Ljava/util/Map;Ljava/util/Map;)Z", "onResume", "Lcom/disney/wdpro/facility/model/DynamicAnalytics;", "analytics", "I", "(Lcom/disney/wdpro/facility/model/DynamicAnalytics;)V", "J", "s", "H", "Lcom/disney/wdpro/facility/feature/permissions/PermissionsRepository;", "B", "()Lcom/disney/wdpro/facility/feature/permissions/PermissionsRepository;", "Lcom/disney/wdpro/support/ftue/e;", "getFtueActionHelper", "()Lcom/disney/wdpro/support/ftue/e;", "Lcom/disney/wdpro/analytics/k;", "getAnalyticsHelper", "()Lcom/disney/wdpro/analytics/k;", "Landroidx/lifecycle/r0;", "shouldFinish", "Landroidx/lifecycle/r0;", "isDismissed", "permanentlyDenied", "hasLocation", "result", "D", "()Landroidx/lifecycle/r0;", "locationPermissionRequested", "successDone", "Z", "Lcom/disney/wdpro/facility/feature/permissions/model/FlowModel;", "v", "()Lcom/disney/wdpro/facility/feature/permissions/model/FlowModel;", "setFtueLob", "(Lcom/disney/wdpro/facility/feature/permissions/model/FlowModel;)V", "ftueLob", "E", "()Ljava/lang/String;", "setSuccessUrl", "(Ljava/lang/String;)V", "successUrl", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFtueViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FtueViewModel.kt\ncom/disney/wdpro/support/ftue/FtueViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,182:1\n1#2:183\n*E\n"})
public abstract class y extends r1 {
    public static final int $stable = 8;

    @NotNull
    private final com.disney.wdpro.analytics.k analyticsHelper;

    @NotNull
    private final e ftueActionHelper;

    @NotNull
    private final r0<Boolean> hasLocation;

    @NotNull
    private final r0<Boolean> isDismissed;

    @NotNull
    private final r0<Boolean> locationPermissionRequested;

    @NotNull
    private final r0<String> onSuccess;

    @NotNull
    private final r0<Boolean> permanentlyDenied;

    @NotNull
    private final PermissionsRepository repository;

    @NotNull
    private final r0<Integer> result;

    @NotNull
    private final r0<Boolean> shouldFinish;
    private boolean successDone;

    public y(@NotNull PermissionsRepository permissionsRepository, @NotNull e eVar, @NotNull com.disney.wdpro.analytics.k kVar) {
        Intrinsics.checkNotNullParameter(permissionsRepository, "repository");
        Intrinsics.checkNotNullParameter(eVar, "ftueActionHelper");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        this.repository = permissionsRepository;
        this.ftueActionHelper = eVar;
        this.analyticsHelper = kVar;
        this.shouldFinish = new r0<>();
        this.isDismissed = new r0<>();
        this.permanentlyDenied = new r0<>();
        this.onSuccess = new r0<>();
        this.hasLocation = new r0<>();
        this.result = new r0<>();
        this.locationPermissionRequested = new r0<>();
    }

    private final void r(Map<String, Boolean> permissions) {
        if (Intrinsics.areEqual(((Map.Entry) CollectionsKt.first(permissions.entrySet())).getKey(), jm.f.LOCATION.getPermissionName()) && this.ftueActionHelper.c("location")) {
            this.hasLocation.setValue(Boolean.TRUE);
        }
    }

    @NotNull
    public final m0<Boolean> A() {
        return this.permanentlyDenied;
    }

    @NotNull
    /* JADX INFO: renamed from: B, reason: from getter */
    protected final PermissionsRepository getRepository() {
        return this.repository;
    }

    @NotNull
    public final m0<Integer> C() {
        return this.result;
    }

    @NotNull
    protected final r0<Integer> D() {
        return this.result;
    }

    @Nullable
    /* JADX INFO: renamed from: E */
    public abstract String getSuccessUrl();

    protected final boolean F(@NotNull ActionModel action) {
        Intrinsics.checkNotNullParameter(action, "action");
        return this.ftueActionHelper.c(action.getActionIncomplete().getAction() instanceof Action.DeepLink ? ((Action.DeepLink) action.getActionIncomplete().getAction()).getUrl() : "");
    }

    public boolean G(@NotNull Map<String, Boolean> isGranted, @NotNull Map<String, Boolean> shouldShowRationale) {
        Intrinsics.checkNotNullParameter(isGranted, "isGranted");
        Intrinsics.checkNotNullParameter(shouldShowRationale, "shouldShowRationale");
        if (isGranted.entrySet().isEmpty() || shouldShowRationale.entrySet().isEmpty()) {
            return false;
        }
        Map.Entry entry = (Map.Entry) CollectionsKt.first(isGranted.entrySet());
        if (((Boolean) entry.getValue()).booleanValue()) {
            r(isGranted);
        }
        if (!((Boolean) entry.getValue()).booleanValue() && !((Boolean) ((Map.Entry) CollectionsKt.first(shouldShowRationale.entrySet())).getValue()).booleanValue()) {
            this.permanentlyDenied.setValue(Boolean.TRUE);
        }
        return ((Boolean) entry.getValue()).booleanValue();
    }

    public final void H() {
        this.locationPermissionRequested.setValue(Boolean.TRUE);
    }

    public final void I(@Nullable DynamicAnalytics analytics) {
        if (analytics != null) {
            com.disney.wdpro.analytics.k kVar = this.analyticsHelper;
            String action = analytics.getAction();
            if (action == null) {
                action = "not set";
            }
            kVar.b(action, analytics.getData());
        }
    }

    protected final void J(@Nullable DynamicAnalytics analytics) {
        if (analytics != null) {
            com.disney.wdpro.analytics.k kVar = this.analyticsHelper;
            String state = analytics.getState();
            if (state == null) {
                state = "not set";
            }
            kVar.d(state, getClass().getCanonicalName(), analytics.getData());
        }
    }

    protected final void dismiss() {
        this.isDismissed.setValue(Boolean.TRUE);
    }

    public void onBackPressed() {
        this.isDismissed.setValue(Boolean.TRUE);
    }

    public void onResume() {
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

    public void s() {
        onSuccess();
        dismiss();
    }

    protected final void t() {
        this.shouldFinish.setValue(Boolean.TRUE);
    }

    @NotNull
    public final m0<Boolean> u() {
        return this.shouldFinish;
    }

    @NotNull
    public abstract FlowModel v();

    @NotNull
    public final m0<Boolean> w() {
        return this.hasLocation;
    }

    @NotNull
    public final m0<Boolean> x() {
        return this.isDismissed;
    }

    @NotNull
    public final m0<Boolean> y() {
        return this.locationPermissionRequested;
    }

    @NotNull
    public final m0<String> z() {
        return this.onSuccess;
    }
}
