package com.disney.wdpro.hybrid_framework.hybridactions.utils;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.disney.wdpro.hybrid_framework.bridge.CallBackFunction;
import com.disney.wdpro.hybrid_framework.hybridactions.HybridAction;
import com.disney.wdpro.hybrid_framework.model.response.CameraPermissionCheckResponse;
import com.disney.wdpro.hybrid_framework.ui.HybridListener;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.permission.AndPermission;
import com.disney.wdpro.support.permission.Permission;
import com.disney.wdpro.support.permission.PermissionUtils;
import com.disney.wdpro.support.permission.action.Action;
import com.disney.wdpro.support.permission.action.Request;
import com.disney.wdpro.support.permission.checker.DoubleChecker;
import com.disney.wdpro.support.permission.model.PermissionModel;
import com.disney.wdpro.support.permission.setting.SystemSetting;
import com.google.gson.Gson;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\u001a\u0010\u000e\u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/hybrid_framework/hybridactions/utils/CameraPermissionCheckAction;", "Lcom/disney/wdpro/hybrid_framework/hybridactions/HybridAction;", "<init>", "()V", "systemSetting", "Lcom/disney/wdpro/support/permission/setting/SystemSetting;", "onAction", "", "listener", "Lcom/disney/wdpro/hybrid_framework/ui/HybridListener;", "data", "", "function", "Lcom/disney/wdpro/hybrid_framework/bridge/CallBackFunction;", "onCameraPermissionCallback", "cameraGranted", "", "disney-hybrid-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CameraPermissionCheckAction implements HybridAction {
    private SystemSetting systemSetting;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void onAction$lambda$2$lambda$1(FragmentActivity fragmentActivity, CameraPermissionCheckAction cameraPermissionCheckAction, CallBackFunction callBackFunction, List list) {
        SystemSetting systemSetting;
        if (AndPermission.hasAlwaysDeniedPermission((Activity) fragmentActivity, (List<String>) list) && (systemSetting = cameraPermissionCheckAction.systemSetting) != null) {
            systemSetting.showSetting(R.string.camera_permissions, R.string.camera_permissions_setting);
        }
        cameraPermissionCheckAction.onCameraPermissionCallback(callBackFunction, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onCameraPermissionCallback(CallBackFunction function, boolean cameraGranted) {
        CameraPermissionCheckResponse cameraPermissionCheckResponse = new CameraPermissionCheckResponse(Boolean.valueOf(cameraGranted));
        cameraPermissionCheckResponse.setResultCode(0);
        if (function != null) {
            function.onCallBack(new Gson().toJson(cameraPermissionCheckResponse));
        }
    }

    /* JADX WARN: Type inference failed for: r5v2, types: [android.app.Activity, android.content.Context, androidx.fragment.app.FragmentActivity, java.lang.Object] */
    @Override // com.disney.wdpro.hybrid_framework.hybridactions.HybridAction
    public void onAction(HybridListener listener, String data, final CallBackFunction function) {
        if (listener != null) {
            listener.setMediaPlaybackRequiresUserGestureStatus(false);
            final ?? hybridActivity = listener.getHybridActivity();
            this.systemSetting = new SystemSetting(hybridActivity);
            if (PermissionUtils.cameraGranted(listener.getHybridActivity(), new DoubleChecker())) {
                onCameraPermissionCallback(function, true);
                return;
            }
            PermissionModel permissionModel = new PermissionModel(hybridActivity != 0 ? hybridActivity.getString(R.string.camera_permissions) : null, hybridActivity != 0 ? hybridActivity.getString(R.string.camera_permissions_msg) : null);
            Intrinsics.checkNotNull(hybridActivity);
            Request requestWith = AndPermission.with((Activity) hybridActivity);
            String[] strArr = Permission.Group.CAMERA;
            requestWith.permission((String[]) Arrays.copyOf(strArr, strArr.length)).onGranted(new Action() { // from class: com.disney.wdpro.hybrid_framework.hybridactions.utils.CameraPermissionCheckAction$$ExternalSyntheticLambda0
                @Override // com.disney.wdpro.support.permission.action.Action
                public final void onAction(List list) {
                    this.f$0.onCameraPermissionCallback(function, true);
                }
            }).onDenied(new Action() { // from class: com.disney.wdpro.hybrid_framework.hybridactions.utils.CameraPermissionCheckAction$$ExternalSyntheticLambda1
                @Override // com.disney.wdpro.support.permission.action.Action
                public final void onAction(List list) {
                    CameraPermissionCheckAction.onAction$lambda$2$lambda$1(hybridActivity, this, function, list);
                }
            }).displayTipDialog(permissionModel).start();
        }
    }
}
