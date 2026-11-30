package com.disney.wdpro.support.activityresult;

import android.content.Intent;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.ActivityResultRegistry;
import androidx.activity.result.IntentSenderRequest;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.lifecycle.LifecycleOwner;
import com.disney.wdpro.commons.permissions.ResultLauncher;
import com.disney.wdpro.dlog.DLog;
import com.disney.wdpro.support.permissions.BluetoothSettingsHelper;
import com.disney.wdpro.support.permissions.LocationSettingsHelper;
import com.disney.wdpro.support.permissions.NotificationsSettingsHelper;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ActivityResultLauncherRegistration.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u0000  2\u00020\u0001:\u0001 B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJN\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\n2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\"\b\u0002\u0010\u0013\u001a\u001c\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00160\u0015\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0014J<\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\n2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0016\b\u0002\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0014JN\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\n2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\"\b\u0002\u0010\u0013\u001a\u001c\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00160\u0015\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0014J<\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\n2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0016\b\u0002\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0014J<\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\f0\n2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0016\b\u0002\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0014JF\u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\n2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\"\b\u0002\u0010\u0013\u001a\u001c\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00160\u0015\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/disney/wdpro/support/activityresult/ActivityResultLauncherRegistration;", "", "locationSettingsHelper", "Lcom/disney/wdpro/support/permissions/LocationSettingsHelper;", "bluetoothSettingsHelper", "Lcom/disney/wdpro/support/permissions/BluetoothSettingsHelper;", "notificationsSettingsHelper", "Lcom/disney/wdpro/support/permissions/NotificationsSettingsHelper;", "(Lcom/disney/wdpro/support/permissions/LocationSettingsHelper;Lcom/disney/wdpro/support/permissions/BluetoothSettingsHelper;Lcom/disney/wdpro/support/permissions/NotificationsSettingsHelper;)V", "createBluetoothPermissionLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "", "", "launcher", "Lcom/disney/wdpro/commons/permissions/ResultLauncher;", "owner", "Landroidx/lifecycle/LifecycleOwner;", "registry", "Landroidx/activity/result/ActivityResultRegistry;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lkotlin/Function1;", "", "", "createBluetoothServiceLauncher", "Landroid/content/Intent;", "Landroidx/activity/result/ActivityResult;", "createLocationPermissionLauncher", "createLocationServiceLauncher", "Landroidx/activity/result/IntentSenderRequest;", "createNotificationsPermissionLauncher", "createPermissionLauncher", "", "Companion", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class ActivityResultLauncherRegistration {
    private static final String BLUETOOTH_PERMISSION_KEY = "bluetoothPermission";
    private static final String BLUETOOTH_SERVICE_KEY = "bluetoothService";
    private static final String LOCATION_PERMISSION_KEY = "locationPermission";
    private static final String LOCATION_SERVICE_KEY = "locationService";
    private static final String NOTIFICATIONS_PERMISSION_KEY = "notificationsPermission";
    private static final String PERMISSION_KEY = "permission";
    private final BluetoothSettingsHelper bluetoothSettingsHelper;
    private final LocationSettingsHelper locationSettingsHelper;
    private final NotificationsSettingsHelper notificationsSettingsHelper;

    @Inject
    public ActivityResultLauncherRegistration(LocationSettingsHelper locationSettingsHelper, BluetoothSettingsHelper bluetoothSettingsHelper, NotificationsSettingsHelper notificationsSettingsHelper) {
        Intrinsics.checkNotNullParameter(locationSettingsHelper, "locationSettingsHelper");
        Intrinsics.checkNotNullParameter(bluetoothSettingsHelper, "bluetoothSettingsHelper");
        Intrinsics.checkNotNullParameter(notificationsSettingsHelper, "notificationsSettingsHelper");
        this.locationSettingsHelper = locationSettingsHelper;
        this.bluetoothSettingsHelper = bluetoothSettingsHelper;
        this.notificationsSettingsHelper = notificationsSettingsHelper;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ActivityResultLauncher createLocationServiceLauncher$default(ActivityResultLauncherRegistration activityResultLauncherRegistration, ResultLauncher resultLauncher, LifecycleOwner lifecycleOwner, ActivityResultRegistry activityResultRegistry, Function1 function1, int i, Object obj) {
        if ((i & 8) != 0) {
            function1 = null;
        }
        return activityResultLauncherRegistration.createLocationServiceLauncher(resultLauncher, lifecycleOwner, activityResultRegistry, function1);
    }

    public final ActivityResultLauncher<IntentSenderRequest> createLocationServiceLauncher(final ResultLauncher launcher, LifecycleOwner owner, ActivityResultRegistry registry, final Function1<? super ActivityResult, Boolean> listener) {
        Intrinsics.checkNotNullParameter(launcher, "launcher");
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(registry, "registry");
        ActivityResultLauncher<IntentSenderRequest> activityResultLauncherRegister = registry.register(LOCATION_SERVICE_KEY, owner, new ActivityResultContracts.StartIntentSenderForResult(), new ActivityResultCallback() { // from class: com.disney.wdpro.support.activityresult.ActivityResultLauncherRegistration$$ExternalSyntheticLambda0
            public final void onActivityResult(Object obj) {
                ActivityResultLauncherRegistration.createLocationServiceLauncher$lambda$2(listener, this, launcher, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(activityResultLauncherRegister, "registry.register(LOCATI…}\n            }\n        }");
        return activityResultLauncherRegister;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createLocationServiceLauncher$lambda$2(Function1 function1, ActivityResultLauncherRegistration activityResultLauncherRegistration, ResultLauncher resultLauncher, ActivityResult activityResult) {
        Intrinsics.checkNotNullParameter(activityResultLauncherRegistration, "this$0");
        Intrinsics.checkNotNullParameter(resultLauncher, "$launcher");
        DLog.d("FTUE_DEBUG: location service: " + ActivityResult.resultCodeToString(activityResult.getResultCode()), new Object[0]);
        if (function1 != null) {
            Intrinsics.checkNotNullExpressionValue(activityResult, "activityResult");
            if (((Boolean) function1.invoke(activityResult)).booleanValue()) {
                activityResultLauncherRegistration.locationSettingsHelper.runNextAction(resultLauncher);
                return;
            }
            return;
        }
        if (activityResult.getResultCode() == -1) {
            activityResultLauncherRegistration.locationSettingsHelper.runNextAction(resultLauncher);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ActivityResultLauncher createLocationPermissionLauncher$default(ActivityResultLauncherRegistration activityResultLauncherRegistration, ResultLauncher resultLauncher, LifecycleOwner lifecycleOwner, ActivityResultRegistry activityResultRegistry, Function1 function1, int i, Object obj) {
        if ((i & 8) != 0) {
            function1 = null;
        }
        return activityResultLauncherRegistration.createLocationPermissionLauncher(resultLauncher, lifecycleOwner, activityResultRegistry, function1);
    }

    public final ActivityResultLauncher<String[]> createLocationPermissionLauncher(final ResultLauncher launcher, LifecycleOwner owner, ActivityResultRegistry registry, final Function1<? super Map<String, Boolean>, Boolean> listener) {
        Intrinsics.checkNotNullParameter(launcher, "launcher");
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(registry, "registry");
        ActivityResultLauncher<String[]> activityResultLauncherRegister = registry.register(LOCATION_PERMISSION_KEY, owner, new ActivityResultContracts.RequestMultiplePermissions(), new ActivityResultCallback() { // from class: com.disney.wdpro.support.activityresult.ActivityResultLauncherRegistration$$ExternalSyntheticLambda3
            public final void onActivityResult(Object obj) {
                ActivityResultLauncherRegistration.createLocationPermissionLauncher$lambda$5(listener, this, launcher, (Map) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(activityResultLauncherRegister, "registry.register(LOCATI…}\n            }\n        }");
        return activityResultLauncherRegister;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createLocationPermissionLauncher$lambda$5(Function1 function1, ActivityResultLauncherRegistration activityResultLauncherRegistration, ResultLauncher resultLauncher, Map map) {
        Intrinsics.checkNotNullParameter(activityResultLauncherRegistration, "this$0");
        Intrinsics.checkNotNullParameter(resultLauncher, "$launcher");
        DLog.d("FTUE_DEBUG: " + ((String) ((Map.Entry) CollectionsKt.first(map.entrySet())).getKey()) + ": GRANTED: " + ((Boolean) ((Map.Entry) CollectionsKt.first(map.entrySet())).getValue()).booleanValue(), new Object[0]);
        if (function1 != null) {
            Intrinsics.checkNotNullExpressionValue(map, "isGranted");
            if (((Boolean) function1.invoke(map)).booleanValue()) {
                activityResultLauncherRegistration.locationSettingsHelper.runNextAction(resultLauncher);
                return;
            }
            return;
        }
        if (((Boolean) ((Map.Entry) CollectionsKt.first(map.entrySet())).getValue()).booleanValue()) {
            activityResultLauncherRegistration.locationSettingsHelper.runNextAction(resultLauncher);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ActivityResultLauncher createBluetoothServiceLauncher$default(ActivityResultLauncherRegistration activityResultLauncherRegistration, ResultLauncher resultLauncher, LifecycleOwner lifecycleOwner, ActivityResultRegistry activityResultRegistry, Function1 function1, int i, Object obj) {
        if ((i & 8) != 0) {
            function1 = null;
        }
        return activityResultLauncherRegistration.createBluetoothServiceLauncher(resultLauncher, lifecycleOwner, activityResultRegistry, function1);
    }

    public final ActivityResultLauncher<Intent> createBluetoothServiceLauncher(final ResultLauncher launcher, LifecycleOwner owner, ActivityResultRegistry registry, final Function1<? super ActivityResult, Boolean> listener) {
        Intrinsics.checkNotNullParameter(launcher, "launcher");
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(registry, "registry");
        ActivityResultLauncher<Intent> activityResultLauncherRegister = registry.register(BLUETOOTH_SERVICE_KEY, owner, new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.disney.wdpro.support.activityresult.ActivityResultLauncherRegistration$$ExternalSyntheticLambda2
            public final void onActivityResult(Object obj) {
                ActivityResultLauncherRegistration.createBluetoothServiceLauncher$lambda$8(listener, this, launcher, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(activityResultLauncherRegister, "registry.register(BLUETO…}\n            }\n        }");
        return activityResultLauncherRegister;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createBluetoothServiceLauncher$lambda$8(Function1 function1, ActivityResultLauncherRegistration activityResultLauncherRegistration, ResultLauncher resultLauncher, ActivityResult activityResult) {
        Intrinsics.checkNotNullParameter(activityResultLauncherRegistration, "this$0");
        Intrinsics.checkNotNullParameter(resultLauncher, "$launcher");
        DLog.d("FTUE_DEBUG: bluetooth service: " + ActivityResult.resultCodeToString(activityResult.getResultCode()), new Object[0]);
        if (function1 != null) {
            Intrinsics.checkNotNullExpressionValue(activityResult, "activityResult");
            if (((Boolean) function1.invoke(activityResult)).booleanValue()) {
                activityResultLauncherRegistration.bluetoothSettingsHelper.runNextAction(resultLauncher);
                return;
            }
            return;
        }
        if (activityResult.getResultCode() == -1) {
            activityResultLauncherRegistration.bluetoothSettingsHelper.runNextAction(resultLauncher);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ActivityResultLauncher createBluetoothPermissionLauncher$default(ActivityResultLauncherRegistration activityResultLauncherRegistration, ResultLauncher resultLauncher, LifecycleOwner lifecycleOwner, ActivityResultRegistry activityResultRegistry, Function1 function1, int i, Object obj) {
        if ((i & 8) != 0) {
            function1 = null;
        }
        return activityResultLauncherRegistration.createBluetoothPermissionLauncher(resultLauncher, lifecycleOwner, activityResultRegistry, function1);
    }

    public final ActivityResultLauncher<String[]> createBluetoothPermissionLauncher(final ResultLauncher launcher, LifecycleOwner owner, ActivityResultRegistry registry, final Function1<? super Map<String, Boolean>, Boolean> listener) {
        Intrinsics.checkNotNullParameter(launcher, "launcher");
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(registry, "registry");
        ActivityResultLauncher<String[]> activityResultLauncherRegister = registry.register(BLUETOOTH_PERMISSION_KEY, owner, new ActivityResultContracts.RequestMultiplePermissions(), new ActivityResultCallback() { // from class: com.disney.wdpro.support.activityresult.ActivityResultLauncherRegistration$$ExternalSyntheticLambda5
            public final void onActivityResult(Object obj) {
                ActivityResultLauncherRegistration.createBluetoothPermissionLauncher$lambda$11(listener, this, launcher, (Map) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(activityResultLauncherRegister, "registry.register(BLUETO…}\n            }\n        }");
        return activityResultLauncherRegister;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createBluetoothPermissionLauncher$lambda$11(Function1 function1, ActivityResultLauncherRegistration activityResultLauncherRegistration, ResultLauncher resultLauncher, Map map) {
        Intrinsics.checkNotNullParameter(activityResultLauncherRegistration, "this$0");
        Intrinsics.checkNotNullParameter(resultLauncher, "$launcher");
        DLog.d("FTUE_DEBUG: " + ((String) ((Map.Entry) CollectionsKt.first(map.entrySet())).getKey()) + ": GRANTED: " + ((Boolean) ((Map.Entry) CollectionsKt.first(map.entrySet())).getValue()).booleanValue(), new Object[0]);
        if (function1 != null) {
            Intrinsics.checkNotNullExpressionValue(map, "isGranted");
            if (((Boolean) function1.invoke(map)).booleanValue()) {
                activityResultLauncherRegistration.bluetoothSettingsHelper.runNextAction(resultLauncher);
                return;
            }
            return;
        }
        if (((Boolean) ((Map.Entry) CollectionsKt.first(map.entrySet())).getValue()).booleanValue()) {
            activityResultLauncherRegistration.bluetoothSettingsHelper.runNextAction(resultLauncher);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ActivityResultLauncher createNotificationsPermissionLauncher$default(ActivityResultLauncherRegistration activityResultLauncherRegistration, ResultLauncher resultLauncher, LifecycleOwner lifecycleOwner, ActivityResultRegistry activityResultRegistry, Function1 function1, int i, Object obj) {
        if ((i & 8) != 0) {
            function1 = null;
        }
        return activityResultLauncherRegistration.createNotificationsPermissionLauncher(resultLauncher, lifecycleOwner, activityResultRegistry, function1);
    }

    public final ActivityResultLauncher<String> createNotificationsPermissionLauncher(final ResultLauncher launcher, LifecycleOwner owner, ActivityResultRegistry registry, final Function1<? super Boolean, Boolean> listener) {
        Intrinsics.checkNotNullParameter(launcher, "launcher");
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(registry, "registry");
        ActivityResultLauncher<String> activityResultLauncherRegister = registry.register(NOTIFICATIONS_PERMISSION_KEY, owner, new ActivityResultContracts.RequestPermission(), new ActivityResultCallback() { // from class: com.disney.wdpro.support.activityresult.ActivityResultLauncherRegistration$$ExternalSyntheticLambda4
            public final void onActivityResult(Object obj) {
                ActivityResultLauncherRegistration.createNotificationsPermissionLauncher$lambda$14(listener, this, launcher, (Boolean) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(activityResultLauncherRegister, "registry.register(NOTIFI…}\n            }\n        }");
        return activityResultLauncherRegister;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createNotificationsPermissionLauncher$lambda$14(Function1 function1, ActivityResultLauncherRegistration activityResultLauncherRegistration, ResultLauncher resultLauncher, Boolean bool) {
        Intrinsics.checkNotNullParameter(activityResultLauncherRegistration, "this$0");
        Intrinsics.checkNotNullParameter(resultLauncher, "$launcher");
        DLog.d("FTUE_DEBUG: notifications permission: GRANTED: " + bool, new Object[0]);
        if (function1 != null) {
            Intrinsics.checkNotNullExpressionValue(bool, "isGranted");
            if (((Boolean) function1.invoke(bool)).booleanValue()) {
                activityResultLauncherRegistration.notificationsSettingsHelper.runNextAction(resultLauncher);
                return;
            }
            return;
        }
        Intrinsics.checkNotNullExpressionValue(bool, "isGranted");
        if (bool.booleanValue()) {
            activityResultLauncherRegistration.notificationsSettingsHelper.runNextAction(resultLauncher);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ActivityResultLauncher createPermissionLauncher$default(ActivityResultLauncherRegistration activityResultLauncherRegistration, LifecycleOwner lifecycleOwner, ActivityResultRegistry activityResultRegistry, Function1 function1, int i, Object obj) {
        if ((i & 4) != 0) {
            function1 = null;
        }
        return activityResultLauncherRegistration.createPermissionLauncher(lifecycleOwner, activityResultRegistry, function1);
    }

    public final ActivityResultLauncher<String[]> createPermissionLauncher(LifecycleOwner owner, ActivityResultRegistry registry, final Function1<? super Map<String, Boolean>, Unit> listener) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(registry, "registry");
        ActivityResultLauncher<String[]> activityResultLauncherRegister = registry.register(PERMISSION_KEY, owner, new ActivityResultContracts.RequestMultiplePermissions(), new ActivityResultCallback() { // from class: com.disney.wdpro.support.activityresult.ActivityResultLauncherRegistration$$ExternalSyntheticLambda1
            public final void onActivityResult(Object obj) {
                ActivityResultLauncherRegistration.createPermissionLauncher$lambda$15(listener, (Map) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(activityResultLauncherRegister, "registry.register(PERMIS…voke(isGranted)\n        }");
        return activityResultLauncherRegister;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createPermissionLauncher$lambda$15(Function1 function1, Map map) {
        DLog.d("FTUE_DEBUG: " + ((String) ((Map.Entry) CollectionsKt.first(map.entrySet())).getKey()) + ": GRANTED: " + ((Boolean) ((Map.Entry) CollectionsKt.first(map.entrySet())).getValue()).booleanValue(), new Object[0]);
        if (function1 != null) {
            Intrinsics.checkNotNullExpressionValue(map, "isGranted");
            function1.invoke(map);
        }
    }
}
