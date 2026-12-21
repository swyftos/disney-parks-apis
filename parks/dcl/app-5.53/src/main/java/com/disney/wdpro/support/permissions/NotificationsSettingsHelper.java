package com.disney.wdpro.support.permissions;

import android.content.Context;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.commons.permissions.Permissions;
import com.disney.wdpro.commons.permissions.ResultLauncher;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: NotificationsSettingsHelper.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0017\u0018\u0000 \u00142\u00020\u0001:\u0002\u0013\u0014B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\n\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\nH\u0016J\u0010\u0010\u0010\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0012\u0010\u0011\u001a\u00020\u00122\b\u0010\u000f\u001a\u0004\u0018\u00010\nH\u0012R\u000e\u0010\u0006\u001a\u00020\u0007X\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0092\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/support/permissions/NotificationsSettingsHelper;", "", "context", "Landroid/content/Context;", "permissionsUtil", "Lcom/disney/wdpro/support/permissions/PermissionsUtil;", "analyticsHelper", "Lcom/disney/wdpro/analytics/AnalyticsHelper;", "(Landroid/content/Context;Lcom/disney/wdpro/support/permissions/PermissionsUtil;Lcom/disney/wdpro/analytics/AnalyticsHelper;)V", "nextAction", "Lcom/disney/wdpro/support/permissions/NotificationsSettingsHelper$Action;", "runAction", "", "target", "Lcom/disney/wdpro/commons/permissions/ResultLauncher;", "action", "runNextAction", "trackNotificationsState", "", "Action", "Companion", "disney-support-lib_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nNotificationsSettingsHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NotificationsSettingsHelper.kt\ncom/disney/wdpro/support/permissions/NotificationsSettingsHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,59:1\n1#2:60\n*E\n"})
public class NotificationsSettingsHelper {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final AnalyticsHelper analyticsHelper;
    private final Context context;
    private final PermissionsUtil permissionsUtil;

    /* JADX INFO: compiled from: NotificationsSettingsHelper.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0003\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/support/permissions/NotificationsSettingsHelper$Action;", "", "(Ljava/lang/String;I)V", "Enable", "disney-support-lib_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public enum Action {
        Enable
    }

    public NotificationsSettingsHelper(Context context, PermissionsUtil permissionsUtil, AnalyticsHelper analyticsHelper) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(permissionsUtil, "permissionsUtil");
        Intrinsics.checkNotNullParameter(analyticsHelper, "analyticsHelper");
        this.context = context;
        this.permissionsUtil = permissionsUtil;
        this.analyticsHelper = analyticsHelper;
    }

    /* JADX INFO: compiled from: NotificationsSettingsHelper.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0005\u001a\u00020\u0006H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/support/permissions/NotificationsSettingsHelper$Companion;", "", "()V", "ANALYTICS_ALLOW_MODAL", "", "isSupported", "", "disney-support-lib_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean isSupported() {
            return true;
        }

        private Companion() {
        }
    }

    public Action nextAction() {
        if ((!this.permissionsUtil.isPermissionGranted(this.context, Permissions.NOTIFICATIONS)) && INSTANCE.isSupported()) {
            return Action.Enable;
        }
        return null;
    }

    public boolean runAction(ResultLauncher target, Action action) {
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(action, "action");
        trackNotificationsState(action);
        this.permissionsUtil.checkOrRequestPermission(target, Permissions.NOTIFICATIONS);
        return true;
    }

    public boolean runNextAction(ResultLauncher target) {
        Intrinsics.checkNotNullParameter(target, "target");
        Action actionNextAction = nextAction();
        if (actionNextAction != null) {
            return runAction(target, actionNextAction);
        }
        return false;
    }

    private void trackNotificationsState(Action action) {
        if (action != null) {
            this.analyticsHelper.trackStateWithSTEM("tools/onboardtutorial/notificationscustomprompt/allownotifications", getClass().getSimpleName(), MapsKt.emptyMap());
        }
    }
}
