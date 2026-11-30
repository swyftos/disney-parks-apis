package com.disney.wdpro.support.permissions;

import android.content.Context;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.commons.Mockable;
import com.disney.wdpro.commons.permissions.Permissions;
import com.disney.wdpro.commons.permissions.ResultLauncher;
import com.disney.wdpro.support.util.AnalyticsConstants;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BluetoothSettingsHelper.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Mockable
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0017\u0018\u0000 \u001c2\u00020\u0001:\u0002\u001b\u001cB\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0012J\u0010\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0014H\u0012J\n\u0010\u0015\u001a\u0004\u0018\u00010\u000bH\u0016J\u0018\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u000bH\u0016J\u0010\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0012\u0010\u001a\u001a\u00020\u000e2\b\u0010\u0018\u001a\u0004\u0018\u00010\u000bH\u0012R\u000e\u0010\u0006\u001a\u00020\u0007X\u0092\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nX\u0092\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0092\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/support/permissions/BluetoothSettingsHelper;", "", "context", "Landroid/content/Context;", "permissionsUtil", "Lcom/disney/wdpro/support/permissions/PermissionsUtil;", "analyticsHelper", "Lcom/disney/wdpro/analytics/AnalyticsHelper;", "(Landroid/content/Context;Lcom/disney/wdpro/support/permissions/PermissionsUtil;Lcom/disney/wdpro/analytics/AnalyticsHelper;)V", "bluetoothPromptAnalytics", "", "Lcom/disney/wdpro/support/permissions/BluetoothSettingsHelper$Action;", "", "callAction", "", "target", "Lcom/disney/wdpro/commons/permissions/ResultLauncher;", "permissions", "Lcom/disney/wdpro/commons/permissions/Permissions;", "callEnableBluetooth", "Lcom/disney/wdpro/support/permissions/BluetoothServiceLauncher;", "nextAction", "runAction", "", AnalyticsConstants.ACTION, "runNextAction", "trackBluetoothState", "Action", "Companion", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public class BluetoothSettingsHelper {
    public static final String ANALYTICS_CONNECT_MODAL = "tools/onboardtutorial/bluetoothcustomprompt/devicediscover";
    public static final String ANALYTICS_ENABLE_MODAL = "tools/onboardtutorial/bluetoothcustomprompt/turnonbluetooth";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final AnalyticsHelper analyticsHelper;
    private Map<Action, String> bluetoothPromptAnalytics;
    private final Context context;
    private final PermissionsUtil permissionsUtil;

    /* JADX INFO: compiled from: BluetoothSettingsHelper.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/support/permissions/BluetoothSettingsHelper$Action;", "", "(Ljava/lang/String;I)V", "Connect", "Enable", "Scan", "Advertise", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public enum Action {
        Connect,
        Enable,
        Scan,
        Advertise
    }

    /* JADX INFO: compiled from: BluetoothSettingsHelper.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Action.values().length];
            try {
                iArr[Action.Connect.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Action.Enable.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Action.Scan.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Action.Advertise.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public BluetoothSettingsHelper(Context context, PermissionsUtil permissionsUtil, AnalyticsHelper analyticsHelper) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(permissionsUtil, "permissionsUtil");
        Intrinsics.checkNotNullParameter(analyticsHelper, "analyticsHelper");
        this.context = context;
        this.permissionsUtil = permissionsUtil;
        this.analyticsHelper = analyticsHelper;
        this.bluetoothPromptAnalytics = MapsKt.mapOf(new Pair[]{TuplesKt.to(Action.Connect, ANALYTICS_CONNECT_MODAL), TuplesKt.to(Action.Enable, ANALYTICS_ENABLE_MODAL)});
    }

    private void trackBluetoothState(Action action) {
        String str;
        if (action == null || (str = this.bluetoothPromptAnalytics.get(action)) == null) {
            return;
        }
        this.analyticsHelper.trackStateWithSTEM(str, getClass().getSimpleName(), MapsKt.emptyMap());
    }

    public Action nextAction() {
        Companion companion = INSTANCE;
        if (companion.isSupported(Action.Connect) && !this.permissionsUtil.isPermissionGranted(this.context, Permissions.BLUETOOTH_CONNECT)) {
            return Action.Connect;
        }
        if (companion.isSupported(Action.Enable) && !this.permissionsUtil.isBluetoothServiceEnabled()) {
            return Action.Enable;
        }
        if (companion.isSupported(Action.Scan) && !this.permissionsUtil.isPermissionGranted(this.context, Permissions.BLUETOOTH_SCAN)) {
            return Action.Scan;
        }
        if (!companion.isSupported(Action.Advertise) || this.permissionsUtil.isPermissionGranted(this.context, Permissions.BLUETOOTH_ADVERTISE)) {
            return null;
        }
        return Action.Advertise;
    }

    private void callAction(ResultLauncher target, Permissions permissions) {
        this.permissionsUtil.checkOrRequestPermission(target, permissions);
    }

    private void callEnableBluetooth(BluetoothServiceLauncher target) {
        this.permissionsUtil.enableBluetooth(target);
    }

    public boolean runAction(ResultLauncher target, Action action) {
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(action, AnalyticsConstants.ACTION);
        trackBluetoothState(action);
        int i = WhenMappings.$EnumSwitchMapping$0[action.ordinal()];
        if (i == 1) {
            callAction(target, Permissions.BLUETOOTH_CONNECT);
        } else if (i == 2) {
            callEnableBluetooth((BluetoothServiceLauncher) target);
        } else if (i == 3) {
            callAction(target, Permissions.BLUETOOTH_SCAN);
        } else if (i == 4) {
            callAction(target, Permissions.BLUETOOTH_ADVERTISE);
        }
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

    /* JADX INFO: compiled from: BluetoothSettingsHelper.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/support/permissions/BluetoothSettingsHelper$Companion;", "", "()V", "ANALYTICS_CONNECT_MODAL", "", "ANALYTICS_ENABLE_MODAL", "isSupported", "", AnalyticsConstants.ACTION, "Lcom/disney/wdpro/support/permissions/BluetoothSettingsHelper$Action;", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {

        /* JADX INFO: compiled from: BluetoothSettingsHelper.kt */
        @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[Action.values().length];
                try {
                    iArr[Action.Connect.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[Action.Enable.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[Action.Scan.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[Action.Advertise.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final boolean isSupported(Action action) throws NoWhenBranchMatchedException {
            Intrinsics.checkNotNullParameter(action, AnalyticsConstants.ACTION);
            int i = WhenMappings.$EnumSwitchMapping$0[action.ordinal()];
            if (i == 1 || i == 2 || i == 3 || i == 4) {
                return true;
            }
            throw new NoWhenBranchMatchedException();
        }
    }
}
