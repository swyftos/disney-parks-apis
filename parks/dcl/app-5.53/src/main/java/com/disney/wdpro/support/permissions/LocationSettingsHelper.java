package com.disney.wdpro.support.permissions;

import android.content.Context;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.commons.permissions.Permissions;
import com.disney.wdpro.commons.permissions.ResultLauncher;
import com.disney.wdpro.dlog.DLog;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LocationSettingsHelper.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\n\b\u0017\u0018\u0000  2\u00020\u0001:\u0002! B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0012¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0012¢\u0006\u0004\b\u000e\u0010\rJ\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u000b\u001a\u00020\nH\u0012¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u000fH\u0012¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0012H\u0012¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001dR\u0014\u0010\u0005\u001a\u00020\u00048\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001eR\u0014\u0010\u0007\u001a\u00020\u00068\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001f¨\u0006\""}, d2 = {"Lcom/disney/wdpro/support/permissions/LocationSettingsHelper;", "", "Lcom/disney/wdpro/support/permissions/PermissionsUtil;", "permissionsUtil", "", "useBackgroundPermission", "Lcom/disney/wdpro/analytics/AnalyticsHelper;", "analyticsHelper", "<init>", "(Lcom/disney/wdpro/support/permissions/PermissionsUtil;ZLcom/disney/wdpro/analytics/AnalyticsHelper;)V", "Landroid/content/Context;", "context", "hasForegroundPermission", "(Landroid/content/Context;)Z", "hasBackgroundPermission", "Lcom/disney/wdpro/support/permissions/LocationSettingsHelper$Action;", "nextAction", "(Landroid/content/Context;)Lcom/disney/wdpro/support/permissions/LocationSettingsHelper$Action;", "Lcom/disney/wdpro/commons/permissions/ResultLauncher;", "target", "action", "runAction", "(Lcom/disney/wdpro/commons/permissions/ResultLauncher;Lcom/disney/wdpro/support/permissions/LocationSettingsHelper$Action;)Z", "launcher", "", "enableService", "(Lcom/disney/wdpro/commons/permissions/ResultLauncher;)V", "runNextAction", "(Lcom/disney/wdpro/commons/permissions/ResultLauncher;)Z", "Lcom/disney/wdpro/support/permissions/PermissionsUtil;", "Z", "Lcom/disney/wdpro/analytics/AnalyticsHelper;", "Companion", "Action", "disney-support-lib_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Deprecated(message = "not supported after 7.13, this will be resurrected to use runNextAction() only")
@SourceDebugExtension({"SMAP\nLocationSettingsHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LocationSettingsHelper.kt\ncom/disney/wdpro/support/permissions/LocationSettingsHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,184:1\n1#2:185\n*E\n"})
public class LocationSettingsHelper {
    private final AnalyticsHelper analyticsHelper;
    private final PermissionsUtil permissionsUtil;
    private final boolean useBackgroundPermission;

    /* JADX INFO: compiled from: LocationSettingsHelper.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0082\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/support/permissions/LocationSettingsHelper$Action;", "", "(Ljava/lang/String;I)V", "Enable", "Foreground", "Background", "disney-support-lib_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    private enum Action {
        Enable,
        Foreground,
        Background
    }

    /* JADX INFO: compiled from: LocationSettingsHelper.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Action.values().length];
            try {
                iArr[Action.Enable.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Action.Foreground.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Action.Background.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public LocationSettingsHelper(PermissionsUtil permissionsUtil, boolean z, AnalyticsHelper analyticsHelper) {
        Intrinsics.checkNotNullParameter(permissionsUtil, "permissionsUtil");
        Intrinsics.checkNotNullParameter(analyticsHelper, "analyticsHelper");
        this.permissionsUtil = permissionsUtil;
        this.useBackgroundPermission = z;
        this.analyticsHelper = analyticsHelper;
    }

    private boolean hasForegroundPermission(Context context) {
        return this.permissionsUtil.isPermissionGranted(context, Permissions.LOCATION);
    }

    private boolean hasBackgroundPermission(Context context) {
        if (!this.useBackgroundPermission) {
            return hasForegroundPermission(context);
        }
        return this.permissionsUtil.isPermissionGranted(context, Permissions.BACKGROUND_LOCATION);
    }

    private Action nextAction(Context context) {
        if (!this.permissionsUtil.isLocationServiceEnabled(context)) {
            return Action.Enable;
        }
        if (!hasForegroundPermission(context)) {
            return Action.Foreground;
        }
        if (hasBackgroundPermission(context) || !this.useBackgroundPermission) {
            return null;
        }
        return Action.Background;
    }

    private boolean runAction(ResultLauncher target, Action action) {
        int i = WhenMappings.$EnumSwitchMapping$0[action.ordinal()];
        if (i == 1) {
            enableService(target);
        } else if (i == 2) {
            this.permissionsUtil.checkOrRequestPermission(target, Permissions.LOCATION);
        } else if (i == 3) {
            this.permissionsUtil.checkOrRequestPermission(target, Permissions.BACKGROUND_LOCATION);
        }
        return true;
    }

    public boolean runNextAction(ResultLauncher target) {
        Intrinsics.checkNotNullParameter(target, "target");
        Action actionNextAction = nextAction(target.asContext());
        if (actionNextAction != null) {
            return runAction(target, actionNextAction);
        }
        return false;
    }

    private void enableService(ResultLauncher launcher) {
        DLog.d("FTUE_DEBUG: action: launcher, check or enable location service", new Object[0]);
        if (launcher instanceof LocationServiceLauncher) {
            PermissionsUtil.checkOrEnableLocationService$default(this.permissionsUtil, (LocationServiceLauncher) launcher, null, 2, null);
            return;
        }
        throw new UnsupportedOperationException("LocationServiceLauncher not implemented by launcher:" + launcher);
    }
}
