package com.disney.wdpro.support.permissions;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.Fragment;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.commons.Mockable;
import com.disney.wdpro.commons.permissions.Permissions;
import com.disney.wdpro.commons.permissions.ResultLauncher;
import com.disney.wdpro.dlog.DLog;
import com.disney.wdpro.support.util.AnalyticsConstants;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: LocationSettingsHelper.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Mockable
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0017\u0018\u0000 \"2\u00020\u0001:\u0003!\"#B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ*\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0017J*\u0010\t\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0017J\u0010\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u0016H\u0012J\u0010\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0019H\u0012J\u0010\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0019H\u0012J\u0010\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u0018\u001a\u00020\u0019H\u0012J\u0018\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u00162\u0006\u0010\t\u001a\u00020\u001dH\u0012J\u0010\u0010 \u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u0016H\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0092\u0004¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/disney/wdpro/support/permissions/LocationSettingsHelper;", "Lcom/disney/wdpro/support/permissions/SettingsHelper;", "permissionsUtil", "Lcom/disney/wdpro/support/permissions/PermissionsUtil;", "useBackgroundPermission", "", "analyticsHelper", "Lcom/disney/wdpro/analytics/AnalyticsHelper;", "(Lcom/disney/wdpro/support/permissions/PermissionsUtil;ZLcom/disney/wdpro/analytics/AnalyticsHelper;)V", AnalyticsConstants.ACTION, "", "activity", "Landroid/app/Activity;", "settingsRequestCode", "", "permissionRequestCode", "permissionsListener", "Lcom/disney/wdpro/support/permissions/PermissionsListener;", "fragment", "Landroidx/fragment/app/Fragment;", "enableService", "launcher", "Lcom/disney/wdpro/commons/permissions/ResultLauncher;", "hasBackgroundPermission", "context", "Landroid/content/Context;", "hasForegroundPermission", "hasServiceAndPermission", "nextAction", "Lcom/disney/wdpro/support/permissions/LocationSettingsHelper$Action;", "runAction", "target", "runNextAction", "Action", "Companion", "MyDeviceCheckSuccessfulResponse", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
@Deprecated(message = "not supported after 7.13, this will be resurrected to use runNextAction() only")
public class LocationSettingsHelper implements SettingsHelper {
    public static final String ANALYTICS_PROMPT_MODAL_1 = "tools/onboardtutorial/locationcustomprompt/modal";
    private final AnalyticsHelper analyticsHelper;
    private final PermissionsUtil permissionsUtil;
    private final boolean useBackgroundPermission;

    /* JADX INFO: compiled from: LocationSettingsHelper.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0082\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/support/permissions/LocationSettingsHelper$Action;", "", "(Ljava/lang/String;I)V", "Enable", "Foreground", "Background", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    private enum Action {
        Enable,
        Foreground,
        Background
    }

    /* JADX INFO: compiled from: LocationSettingsHelper.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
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

    /* JADX INFO: Access modifiers changed from: private */
    public boolean hasForegroundPermission(Context context) {
        return this.permissionsUtil.isPermissionGranted(context, Permissions.LOCATION);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean hasBackgroundPermission(Context context) {
        if (!this.useBackgroundPermission) {
            return hasForegroundPermission(context);
        }
        return this.permissionsUtil.isPermissionGranted(context, Permissions.BACKGROUND_LOCATION);
    }

    /* JADX INFO: compiled from: LocationSettingsHelper.kt */
    @Deprecated(message = "redundant after other deprecations")
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0083\u0004\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ \u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\rH\u0002J\b\u0010\u000e\u001a\u00020\nH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/support/permissions/LocationSettingsHelper$MyDeviceCheckSuccessfulResponse;", "Lcom/disney/wdpro/support/permissions/DeviceCheckSuccessfulResponse;", "obj", "", "requestCode", "", "permissionsListener", "Lcom/disney/wdpro/support/permissions/PermissionsListener;", "(Lcom/disney/wdpro/support/permissions/LocationSettingsHelper;Ljava/lang/Object;ILcom/disney/wdpro/support/permissions/PermissionsListener;)V", "callCheckOrRequestPermission", "", "target", "permissions", "Lcom/disney/wdpro/commons/permissions/Permissions;", "onSuccess", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    private final class MyDeviceCheckSuccessfulResponse implements DeviceCheckSuccessfulResponse {
        private final Object obj;
        private final PermissionsListener permissionsListener;
        private final int requestCode;
        final /* synthetic */ LocationSettingsHelper this$0;

        public MyDeviceCheckSuccessfulResponse(LocationSettingsHelper locationSettingsHelper, Object obj, int i, PermissionsListener permissionsListener) {
            Intrinsics.checkNotNullParameter(obj, "obj");
            this.this$0 = locationSettingsHelper;
            this.obj = obj;
            this.requestCode = i;
            this.permissionsListener = permissionsListener;
        }

        @Override // com.disney.wdpro.support.permissions.DeviceCheckSuccessfulResponse
        public void onSuccess() {
            Context context;
            Object obj = this.obj;
            if (obj instanceof Activity) {
                context = (Context) obj;
            } else {
                context = obj instanceof Fragment ? ((Fragment) obj).getContext() : null;
            }
            if (context != null) {
                LocationSettingsHelper locationSettingsHelper = this.this$0;
                Object obj2 = this.obj;
                PermissionsListener permissionsListener = this.permissionsListener;
                if (permissionsListener != null && (permissionsListener instanceof Fragment)) {
                    obj2 = permissionsListener;
                }
                if (locationSettingsHelper.hasForegroundPermission(context)) {
                    if (locationSettingsHelper.hasBackgroundPermission(context)) {
                        return;
                    }
                    DLog.d("FTUE_DEBUG: action: " + Reflection.getOrCreateKotlinClass(this.obj.getClass()).getSimpleName() + ", has service, requesting background permission", new Object[0]);
                    callCheckOrRequestPermission(obj2, this.requestCode, Permissions.BACKGROUND_LOCATION);
                    return;
                }
                DLog.d("FTUE_DEBUG: action: " + Reflection.getOrCreateKotlinClass(obj2.getClass()).getSimpleName() + ", has service, requesting foreground permission", new Object[0]);
                callCheckOrRequestPermission(obj2, this.requestCode, Permissions.LOCATION);
            }
        }

        private final void callCheckOrRequestPermission(Object target, int requestCode, Permissions permissions) {
            this.this$0.analyticsHelper.trackStateWithSTEM(LocationSettingsHelper.ANALYTICS_PROMPT_MODAL_1, getClass().getSimpleName(), MapsKt.emptyMap());
            if (target instanceof Activity) {
                this.this$0.permissionsUtil.checkOrRequestPermission((Activity) target, requestCode, this.permissionsListener, permissions);
            } else if (target instanceof Fragment) {
                this.this$0.permissionsUtil.checkOrRequestPermission((Fragment) target, requestCode, this.permissionsListener, permissions);
            } else {
                DLog.e("FTUE_DEBUG: Cannot invoke checkOrRequestPermission on " + target, new Object[0]);
            }
        }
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

    @Override // com.disney.wdpro.support.permissions.SettingsHelper
    @Deprecated(message = "not supported after 7.13. Please use runNextAction()")
    public void action(Fragment fragment, int settingsRequestCode, int permissionRequestCode, PermissionsListener permissionsListener) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Context context = fragment.getContext();
        if (context != null) {
            DLog.d("FTUE_DEBUG: action: fragment, calling checkHighAccuracy", new Object[0]);
            this.permissionsUtil.checkOrEnableLocationService(context, settingsRequestCode, new MyDeviceCheckSuccessfulResponse(this, fragment, permissionRequestCode, permissionsListener), true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.support.permissions.SettingsHelper
    @Deprecated(message = "not supported after 7.13. Please use runNextAction()")
    public void action(Activity activity, int settingsRequestCode, int permissionRequestCode, PermissionsListener permissionsListener) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        DLog.d("FTUE_DEBUG: action: activity, calling checkHighAccuracy", new Object[0]);
        if (activity instanceof NotifyPermissionsListener) {
            ((NotifyPermissionsListener) activity).setPermissionsListener(permissionsListener);
        }
        this.permissionsUtil.checkOrEnableLocationService(activity, settingsRequestCode, new MyDeviceCheckSuccessfulResponse(this, activity, permissionRequestCode, permissionsListener), true);
    }

    @Override // com.disney.wdpro.support.permissions.SettingsHelper
    public boolean hasServiceAndPermission(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (this.permissionsUtil.isLocationServiceEnabled(context)) {
            return hasForegroundPermission(context);
        }
        return false;
    }
}
