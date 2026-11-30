package com.disney.flutter.permissions.dse_flutter_permissions;

import android.app.Activity;
import android.bluetooth.BluetoothManager;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.nfc.NfcAdapter;
import android.nfc.NfcManager;
import android.os.Build;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.activity.ActivityAware;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.common.PluginRegistry;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DseFlutterPermissionsPlugin.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\u0010H\u0002J\u0018\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u000eH\u0016J\u0018\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0003J\u0018\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u0010\u0010\u001f\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u001bH\u0003J\u0010\u0010 \u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u001bH\u0003J\u0010\u0010!\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u001bH\u0003J\u0010\u0010\"\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u0010\u0010#\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\b\u0010$\u001a\u00020\u0010H\u0002J-\u0010%\u001a\u00020\u001d2\u0006\u0010&\u001a\u00020'2\u000e\u0010(\u001a\n\u0012\u0006\b\u0001\u0012\u00020*0)2\u0006\u0010+\u001a\u00020,H\u0016¢\u0006\u0002\u0010-J\u0010\u0010.\u001a\u00020\u00102\u0006\u0010/\u001a\u00020\u0012H\u0016J\u0010\u00100\u001a\u00020\u00102\u0006\u0010/\u001a\u000201H\u0016J\b\u00102\u001a\u00020\u0010H\u0016J\u0010\u00103\u001a\u00020\u00102\u0006\u0010/\u001a\u000201H\u0016J\b\u00104\u001a\u00020\u0010H\u0016R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00065"}, d2 = {"Lcom/disney/flutter/permissions/dse_flutter_permissions/DseFlutterPermissionsPlugin;", "Lio/flutter/embedding/engine/plugins/FlutterPlugin;", "Lio/flutter/plugin/common/MethodChannel$MethodCallHandler;", "Lio/flutter/embedding/engine/plugins/activity/ActivityAware;", "Lio/flutter/plugin/common/PluginRegistry$RequestPermissionsResultListener;", "<init>", "()V", "channel", "Lio/flutter/plugin/common/MethodChannel;", "flutterActivity", "Landroid/app/Activity;", "context", "Landroid/content/Context;", "storedResult", "Lio/flutter/plugin/common/MethodChannel$Result;", "onAttachedToEngine", "", "flutterPluginBinding", "Lio/flutter/embedding/engine/plugins/FlutterPlugin$FlutterPluginBinding;", "openAppSettings", "onMethodCall", "call", "Lio/flutter/plugin/common/MethodCall;", "result", "checkPermission", "Lcom/disney/flutter/permissions/dse_flutter_permissions/PermissionStatus;", "permission", "Lcom/disney/flutter/permissions/dse_flutter_permissions/Permission;", "sendEvent", "", "isGranted", "askForPermission", "ask", "showPermissionPopUp", "decidePopUpResult", "checkNfc", "askNfc", "onRequestPermissionsResult", "requestCode", "", "permissions", "", "", "grantResults", "", "(I[Ljava/lang/String;[I)Z", "onDetachedFromEngine", "binding", "onAttachedToActivity", "Lio/flutter/embedding/engine/plugins/activity/ActivityPluginBinding;", "onDetachedFromActivityForConfigChanges", "onReattachedToActivityForConfigChanges", "onDetachedFromActivity", "dse_flutter_permissions_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class DseFlutterPermissionsPlugin implements FlutterPlugin, MethodChannel.MethodCallHandler, ActivityAware, PluginRegistry.RequestPermissionsResultListener {
    private MethodChannel channel;
    private Context context;
    private Activity flutterActivity;
    private MethodChannel.Result storedResult;

    /* JADX INFO: compiled from: DseFlutterPermissionsPlugin.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;

        static {
            int[] iArr = new int[MethodName.values().length];
            try {
                iArr[MethodName.AskPermission.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MethodName.ShowPermissionPopUp.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[MethodName.CheckPermission.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[MethodName.OpenSettings.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[Permission.values().length];
            try {
                iArr2[Permission.Notifications.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[Permission.Bluetooth.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[Permission.Nfc.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[PermissionStatus.values().length];
            try {
                iArr3[PermissionStatus.Denied.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$2 = iArr3;
        }
    }

    public void onDetachedFromActivity() {
    }

    public void onDetachedFromActivityForConfigChanges() {
    }

    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        Intrinsics.checkNotNullParameter(flutterPluginBinding, "flutterPluginBinding");
        Context applicationContext = flutterPluginBinding.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        this.context = applicationContext;
        MethodChannel methodChannel = new MethodChannel(flutterPluginBinding.getBinaryMessenger(), "dse_flutter_permissions");
        this.channel = methodChannel;
        methodChannel.setMethodCallHandler(this);
    }

    private final void openAppSettings() {
        Intent intent = new Intent();
        intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.addFlags(268435456);
        intent.addFlags(1073741824);
        intent.addFlags(8388608);
        Activity activity = this.flutterActivity;
        Context context = null;
        if (activity == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flutterActivity");
            activity = null;
        }
        intent.setData(Uri.fromParts("package", activity.getPackageName(), null));
        Context context2 = this.context;
        if (context2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
        } else {
            context = context2;
        }
        context.startActivity(intent);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void onMethodCall(MethodCall call, MethodChannel.Result result) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(result, "result");
        this.storedResult = result;
        MethodName.Companion companion = MethodName.INSTANCE;
        String str = call.method;
        Intrinsics.checkNotNullExpressionValue(str, "method");
        int i = WhenMappings.$EnumSwitchMapping$0[companion.fromMethodName(str).ordinal()];
        if (i == 1) {
            Object obj = call.arguments;
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
            askForPermission(Permission.INSTANCE.getPermissionFromString((String) obj));
            return;
        }
        if (i == 2) {
            Object obj2 = call.arguments;
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
            showPermissionPopUp(Permission.INSTANCE.getPermissionFromString((String) obj2));
            return;
        }
        if (i != 3) {
            if (i != 4) {
                throw new NoWhenBranchMatchedException();
            }
            openAppSettings();
        } else {
            Object obj3 = call.arguments;
            Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.String");
            checkPermission(Permission.INSTANCE.getPermissionFromString((String) obj3), true);
        }
    }

    private final PermissionStatus checkPermission(Permission permission, boolean sendEvent) {
        int i = WhenMappings.$EnumSwitchMapping$1[permission.ordinal()];
        if (i != 1) {
            if (i == 2) {
                return isGranted(Permission.BluetoothApi31, sendEvent);
            }
            if (i == 3) {
                return checkNfc(true);
            }
            return isGranted(permission, sendEvent);
        }
        if (Build.VERSION.SDK_INT >= 33) {
            return isGranted(permission, sendEvent);
        }
        MethodChannel.Result result = this.storedResult;
        if (result != null) {
            result.success(PermissionStatus.Unknown.getEventName());
        }
        return PermissionStatus.Unknown;
    }

    private final PermissionStatus isGranted(Permission permission, boolean sendEvent) {
        PermissionStatus permissionStatus;
        MethodChannel.Result result;
        String[] permissions = permission.getPermissions();
        int length = permissions.length;
        int i = 0;
        while (true) {
            if (i < length) {
                String str = permissions[i];
                Context context = this.context;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context = null;
                }
                if (context.checkSelfPermission(str) != 0) {
                    permissionStatus = PermissionStatus.Denied;
                    break;
                }
                i++;
            } else {
                permissionStatus = PermissionStatus.Granted;
                break;
            }
        }
        if (sendEvent && (result = this.storedResult) != null) {
            result.success(permissionStatus.getEventName());
        }
        return permissionStatus;
    }

    private final void askForPermission(Permission permission) {
        int i = WhenMappings.$EnumSwitchMapping$1[permission.ordinal()];
        if (i == 1) {
            if (Build.VERSION.SDK_INT >= 33) {
                ask(permission);
                return;
            }
            MethodChannel.Result result = this.storedResult;
            if (result != null) {
                result.success(PermissionStatus.Unknown.getEventName());
                return;
            }
            return;
        }
        if (i != 2) {
            if (i == 3) {
                askNfc();
                return;
            } else {
                ask(permission);
                return;
            }
        }
        Activity activity = this.flutterActivity;
        if (activity == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flutterActivity");
            activity = null;
        }
        Object systemService = activity.getApplicationContext().getSystemService("bluetooth");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.bluetooth.BluetoothManager");
        if (((BluetoothManager) systemService).getAdapter() != null) {
            ask(Permission.BluetoothApi31);
            return;
        }
        MethodChannel.Result result2 = this.storedResult;
        if (result2 != null) {
            result2.success(PermissionStatus.NotSupported.getEventName());
        }
    }

    private final void ask(Permission permission) {
        Activity activity = this.flutterActivity;
        if (activity == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flutterActivity");
            activity = null;
        }
        activity.requestPermissions(permission.getPermissions(), permission.getPermissionCode());
    }

    private final void showPermissionPopUp(Permission permission) {
        int i = WhenMappings.$EnumSwitchMapping$1[permission.ordinal()];
        if (i == 1) {
            if (Build.VERSION.SDK_INT >= 33) {
                decidePopUpResult(permission);
                return;
            }
            MethodChannel.Result result = this.storedResult;
            if (result != null) {
                result.success(PermissionStatus.Unknown.getEventName());
                return;
            }
            return;
        }
        if (i == 2) {
            decidePopUpResult(Permission.BluetoothApi31);
            return;
        }
        if (i == 3) {
            if (checkNfc(false) == PermissionStatus.Disabled) {
                MethodChannel.Result result2 = this.storedResult;
                if (result2 != null) {
                    result2.success(PermissionStatus.GoSettings.getEventName());
                    return;
                }
                return;
            }
            checkNfc(true);
            return;
        }
        decidePopUpResult(permission);
    }

    private final void decidePopUpResult(Permission permission) {
        if (WhenMappings.$EnumSwitchMapping$2[checkPermission(permission, false).ordinal()] == 1) {
            for (String str : permission.getPermissions()) {
                Activity activity = this.flutterActivity;
                if (activity == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("flutterActivity");
                    activity = null;
                }
                if (activity.shouldShowRequestPermissionRationale(str)) {
                    MethodChannel.Result result = this.storedResult;
                    if (result != null) {
                        result.success(PermissionStatus.GoSettings.getEventName());
                        return;
                    }
                    return;
                }
            }
            MethodChannel.Result result2 = this.storedResult;
            if (result2 != null) {
                result2.success(PermissionStatus.AskPermission.getEventName());
                return;
            }
            return;
        }
        MethodChannel.Result result3 = this.storedResult;
        if (result3 != null) {
            result3.success(PermissionStatus.Granted.getEventName());
        }
    }

    private final PermissionStatus checkNfc(boolean sendEvent) {
        MethodChannel.Result result;
        MethodChannel.Result result2;
        MethodChannel.Result result3;
        Context context = this.context;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        NfcManager nfcManager = (NfcManager) context.getSystemService("nfc");
        NfcAdapter defaultAdapter = nfcManager != null ? nfcManager.getDefaultAdapter() : null;
        if (defaultAdapter == null) {
            if (sendEvent && (result3 = this.storedResult) != null) {
                result3.success(PermissionStatus.NotSupported.getEventName());
            }
            return PermissionStatus.NotSupported;
        }
        if (defaultAdapter.isEnabled()) {
            if (sendEvent && (result2 = this.storedResult) != null) {
                result2.success(PermissionStatus.Enabled.getEventName());
            }
            return PermissionStatus.Enabled;
        }
        if (sendEvent && (result = this.storedResult) != null) {
            result.success(PermissionStatus.Disabled.getEventName());
        }
        return PermissionStatus.Disabled;
    }

    private final void askNfc() {
        Context context = this.context;
        Activity activity = null;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        NfcManager nfcManager = (NfcManager) context.getSystemService("nfc");
        NfcAdapter defaultAdapter = nfcManager != null ? nfcManager.getDefaultAdapter() : null;
        if (defaultAdapter == null) {
            MethodChannel.Result result = this.storedResult;
            if (result != null) {
                result.success(PermissionStatus.NotSupported.getEventName());
                return;
            }
            return;
        }
        if (!defaultAdapter.isEnabled()) {
            Intent intent = new Intent();
            intent.setAction("android.settings.NFC_SETTINGS");
            intent.addFlags(268435456);
            Activity activity2 = this.flutterActivity;
            if (activity2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("flutterActivity");
                activity2 = null;
            }
            intent.putExtra("app_package", activity2.getPackageName());
            Activity activity3 = this.flutterActivity;
            if (activity3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("flutterActivity");
                activity3 = null;
            }
            intent.putExtra("app_uid", activity3.getApplicationInfo().uid);
            Activity activity4 = this.flutterActivity;
            if (activity4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("flutterActivity");
                activity4 = null;
            }
            intent.putExtra("android.provider.extra.APP_PACKAGE", activity4.getPackageName());
            Activity activity5 = this.flutterActivity;
            if (activity5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("flutterActivity");
            } else {
                activity = activity5;
            }
            activity.startActivity(intent);
        }
        if (defaultAdapter.isEnabled()) {
            MethodChannel.Result result2 = this.storedResult;
            if (result2 != null) {
                result2.success(PermissionStatus.Granted.getEventName());
                return;
            }
            return;
        }
        MethodChannel.Result result3 = this.storedResult;
        if (result3 != null) {
            result3.success(PermissionStatus.Denied.getEventName());
        }
    }

    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding binding) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        Context applicationContext = binding.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        this.context = applicationContext;
        MethodChannel methodChannel = this.channel;
        if (methodChannel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("channel");
            methodChannel = null;
        }
        methodChannel.setMethodCallHandler((MethodChannel.MethodCallHandler) null);
    }

    public void onAttachedToActivity(ActivityPluginBinding binding) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        binding.addRequestPermissionsResultListener(this);
        Activity activity = binding.getActivity();
        Intrinsics.checkNotNullExpressionValue(activity, "getActivity(...)");
        this.flutterActivity = activity;
    }

    public void onReattachedToActivityForConfigChanges(ActivityPluginBinding binding) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        Activity activity = binding.getActivity();
        Intrinsics.checkNotNullExpressionValue(activity, "getActivity(...)");
        this.flutterActivity = activity;
    }

    public boolean onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        int length = grantResults.length;
        boolean z = false;
        int i = 0;
        while (true) {
            if (i >= length) {
                z = true;
                break;
            }
            if (grantResults[i] != 0) {
                break;
            }
            i++;
        }
        if (z) {
            MethodChannel.Result result = this.storedResult;
            if (result != null) {
                result.success(PermissionStatus.Granted.getEventName());
                return z;
            }
        } else {
            MethodChannel.Result result2 = this.storedResult;
            if (result2 != null) {
                result2.success(PermissionStatus.Denied.getEventName());
            }
        }
        return z;
    }
}
