package com.disney.wdpro.support.permission;

import android.content.Context;
import android.text.TextUtils;
import com.disney.wdpro.commons.utils.SharedPreferenceUtility;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.permission.action.Action;
import com.disney.wdpro.support.permission.action.Request;
import com.disney.wdpro.support.permission.action.RequestExecutor;
import com.disney.wdpro.support.permission.checker.DoubleChecker;
import com.disney.wdpro.support.permission.checker.PermissionChecker;
import com.disney.wdpro.support.permission.checker.StandardChecker;
import com.disney.wdpro.support.permission.model.PermissionModel;
import com.disney.wdpro.support.permission.source.Source;
import com.disney.wdpro.support.util.AndroidVersionUtil;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class MarshmallowRequest implements Request, RequestExecutor, PermissionActivity.PermissionListener {
    private static final PermissionChecker CHECKER = new StandardChecker();
    private Action mDenied;
    private String[] mDeniedPermissions;
    private Action mGranted;
    private String[] mPermissions;
    private Source mSource;
    private PermissionModel model;
    private PermissionChecker permissionChecker = new DoubleChecker();
    private boolean withoutPermissionModel = false;

    MarshmallowRequest(Source source) {
        this.mSource = source;
    }

    private void callbackFailed(List<String> list) {
        Action action = this.mDenied;
        if (action != null) {
            action.onAction(list);
        }
    }

    private void callbackSucceed() {
        if (this.mGranted != null) {
            List<String> listAsList = Arrays.asList(this.mPermissions);
            try {
                this.mGranted.onAction(listAsList);
            } catch (Exception unused) {
                Action action = this.mDenied;
                if (action != null) {
                    action.onAction(listAsList);
                }
            }
        }
    }

    private void createPermissionModel(PermissionModel permissionModel) {
        Context context;
        int i;
        if ("Location".equals(permissionModel.getAnalyticsConstant())) {
            context = this.mSource.getContext();
            i = R.string.permission_location_ok;
        } else {
            context = this.mSource.getContext();
            i = R.string.ok;
        }
        permissionModel.setOkMessage(context.getString(i));
        if (TextUtils.isEmpty(permissionModel.getNextMessage())) {
            permissionModel.setNextMessage(this.mSource.getContext().getString(R.string.next));
        }
        if (permissionModel.getNextModel() != null) {
            createPermissionModel(permissionModel.getNextModel());
        }
    }

    private static List<String> getDeniedPermissions(PermissionChecker permissionChecker, Source source, String... strArr) {
        ArrayList arrayList = new ArrayList(1);
        for (String str : strArr) {
            if (!permissionChecker.hasPermission(source.getContext(), str)) {
                arrayList.add(str);
            }
        }
        return arrayList;
    }

    @Override // com.disney.wdpro.support.permission.action.RequestExecutor
    public void cancel() {
        onRequestPermissionsResult(this.mDeniedPermissions);
    }

    @Override // com.disney.wdpro.support.permission.action.Request
    public Request displayTipDialog(PermissionModel permissionModel) {
        this.model = permissionModel;
        return this;
    }

    @Override // com.disney.wdpro.support.permission.action.RequestExecutor
    public void execute() {
        if (this.model == null) {
            this.model = new PermissionModel("", "");
        }
        createPermissionModel(this.model);
        if (Arrays.toString(this.mDeniedPermissions).contains(Permission.CAMERA) && SharedPreferenceUtility.getBoolean(this.mSource.getContext(), PermissionUtils.HAS_DISPLAY_CAMERA_TIP_DIALOG, false)) {
            PermissionActivity.requestPermission(this.mSource.getContext(), this.mDeniedPermissions, this);
        } else if (SharedPreferenceUtility.getBoolean(this.mSource.getContext(), PermissionUtils.HAS_DISPLAY_ALBUM_TIP_DIALOG, false)) {
            if ((AndroidVersionUtil.isTiramisuOrAbove() && Arrays.toString(this.mDeniedPermissions).contains(Permission.READ_MEDIA_IMAGES)) || Arrays.toString(this.mDeniedPermissions).contains("android.permission.WRITE_EXTERNAL_STORAGE")) {
                PermissionActivity.requestPermission(this.mSource.getContext(), this.mDeniedPermissions, this);
            }
        } else if (this.withoutPermissionModel || !(PermissionUtils.isDisplayTipDialogFirstTime(this.mSource.getContext()) || !SharedPreferenceUtility.getBoolean(this.mSource.getContext(), PermissionUtils.FIRST_DISPLAY_LOCATION_TIP_DIALOG, false) || Arrays.toString(this.mDeniedPermissions).contains(Permission.CAMERA) || Arrays.toString(this.mDeniedPermissions).contains("android.permission.WRITE_EXTERNAL_STORAGE") || Arrays.toString(this.mDeniedPermissions).contains(Permission.READ_PHONE_STATE) || Arrays.toString(this.mDeniedPermissions).contains(Permission.READ_MEDIA_IMAGES))) {
            PermissionActivity.requestPermission(this.mSource.getContext(), this.mDeniedPermissions, this);
        } else {
            PermissionActivity.requestPermission(this.mSource.getContext(), this.mDeniedPermissions, this, this.model);
        }
        if (!AndPermission.hasAlwaysDeniedPermission(this.mSource.getContext(), this.mDeniedPermissions) || PermissionUtils.isDisplayTipDialogFirstTime(this.mSource.getContext())) {
            return;
        }
        SharedPreferenceUtility.putBoolean(this.mSource.getContext(), PermissionUtils.FIRST_DISPLAY_LOCATION_TIP_DIALOG, true);
    }

    @Override // com.disney.wdpro.support.permission.action.Request
    public Request onDenied(Action action) {
        this.mDenied = action;
        return this;
    }

    @Override // com.disney.wdpro.support.permission.action.Request
    public Request onGranted(Action action) {
        this.mGranted = action;
        return this;
    }

    @Override // com.disney.wdpro.support.permission.PermissionActivity.PermissionListener
    public void onRequestPermissionsResult(String[] strArr) {
        List<String> deniedPermissions = getDeniedPermissions(this.permissionChecker, this.mSource, strArr);
        if (deniedPermissions.isEmpty()) {
            callbackSucceed();
        } else {
            callbackFailed(deniedPermissions);
        }
    }

    @Override // com.disney.wdpro.support.permission.action.Request
    public Request permission(String... strArr) {
        this.mPermissions = strArr;
        return this;
    }

    @Override // com.disney.wdpro.support.permission.action.Request
    public Request permission(String[]... strArr) {
        ArrayList arrayList = new ArrayList();
        for (String[] strArr2 : strArr) {
            arrayList.addAll(Arrays.asList(strArr2));
        }
        this.mPermissions = (String[]) arrayList.toArray(new String[arrayList.size()]);
        return this;
    }

    @Override // com.disney.wdpro.support.permission.action.Request
    public Request setPermissionChecker(PermissionChecker permissionChecker) {
        this.permissionChecker = permissionChecker;
        return this;
    }

    @Override // com.disney.wdpro.support.permission.action.Request
    public Request setWithoutPermissionModel(boolean z) {
        this.withoutPermissionModel = z;
        return this;
    }

    @Override // com.disney.wdpro.support.permission.action.Request
    public void start() {
        List<String> deniedPermissions = getDeniedPermissions(CHECKER, this.mSource, this.mPermissions);
        String[] strArr = (String[]) deniedPermissions.toArray(new String[deniedPermissions.size()]);
        this.mDeniedPermissions = strArr;
        if (strArr.length > 0) {
            execute();
        } else {
            callbackSucceed();
        }
    }
}
