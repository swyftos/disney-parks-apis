package com.disney.wdpro.support.permission;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.PopupWindow;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.commons.BaseActivity;
import com.disney.wdpro.commons.di.CommonsComponentProvider;
import com.disney.wdpro.commons.utils.SharedPreferenceUtility;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.permission.action.ClickAction;
import com.disney.wdpro.support.permission.model.PermissionModel;
import java.util.Arrays;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class PermissionActivity extends BaseActivity {
    private static final String KEY_INPUT_PERMISSIONS = "KEY_INPUT_PERMISSIONS";
    private static final String KEY_PERMISSION_BUNDLE = "key_permission_bundle";
    private static final String KEY_PERMISSION_MODEL = "permissionModel";
    private static PermissionListener sPermissionListener;
    protected AnalyticsHelper analyticsHelper;
    private Context context = this;
    private PopupWindow popupWindow = null;

    interface PermissionListener {
        void onRequestPermissionsResult(String[] strArr);
    }

    private static void invasionStatusBar(Activity activity) {
        Window window = activity.getWindow();
        View decorView = window.getDecorView();
        decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 1280);
        window.addFlags(Integer.MIN_VALUE);
        window.setStatusBarColor(0);
    }

    public static void requestPermission(Context context, String[] strArr, PermissionListener permissionListener) {
        sPermissionListener = permissionListener;
        Intent intent = new Intent(context, (Class<?>) PermissionActivity.class);
        intent.setFlags(268435456);
        Bundle bundle = new Bundle();
        bundle.putStringArray(KEY_INPUT_PERMISSIONS, strArr);
        intent.putExtra(KEY_PERMISSION_BUNDLE, bundle);
        context.startActivity(intent);
    }

    public static void requestPermission(Context context, String[] strArr, PermissionListener permissionListener, PermissionModel permissionModel) {
        sPermissionListener = permissionListener;
        Intent intent = new Intent(context, (Class<?>) PermissionActivity.class);
        intent.setFlags(268435456);
        Bundle bundle = new Bundle();
        bundle.putStringArray(KEY_INPUT_PERMISSIONS, strArr);
        bundle.putParcelable(KEY_PERMISSION_MODEL, permissionModel);
        intent.putExtra(KEY_PERMISSION_BUNDLE, bundle);
        context.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void showLocationPopupWindow() {
        View viewInflate = LayoutInflater.from(this.context).inflate(R.layout.location_popup_window, (ViewGroup) null);
        PopupWindow popupWindow = new PopupWindow(viewInflate, -1, -2, true);
        this.popupWindow = popupWindow;
        popupWindow.setBackgroundDrawable(new ColorDrawable(0));
        viewInflate.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        this.popupWindow.showAtLocation(getWindow().getDecorView(), 48, 0, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        invasionStatusBar(this);
        Bundle bundleExtra = getIntent().getBundleExtra(KEY_PERMISSION_BUNDLE);
        if (bundleExtra == null) {
            finish();
        }
        final String[] stringArray = bundleExtra.getStringArray(KEY_INPUT_PERMISSIONS);
        final PermissionModel permissionModel = (PermissionModel) bundleExtra.getParcelable(KEY_PERMISSION_MODEL);
        this.analyticsHelper = ((CommonsComponentProvider) getApplication()).getCommonsComponent().getAnalyticsHelper();
        if (stringArray == null || sPermissionListener == null) {
            finish();
            return;
        }
        if (permissionModel == null || !(PermissionUtils.isDisplayTipDialogFirstTime(this.context) || !SharedPreferenceUtility.getBoolean(this.context, PermissionUtils.FIRST_DISPLAY_LOCATION_TIP_DIALOG, false) || Arrays.toString(stringArray).contains(Permission.CAMERA) || Arrays.toString(stringArray).contains("android.permission.WRITE_EXTERNAL_STORAGE") || Arrays.toString(stringArray).contains(Permission.READ_PHONE_STATE))) {
            requestPermissions(stringArray, 1);
        } else {
            DisneyAlterTipDialog.show(this.context, permissionModel, this.analyticsHelper, new ClickAction() { // from class: com.disney.wdpro.support.permission.PermissionActivity.1
                /* JADX WARN: Type inference fix 'apply assigned field type' failed
                java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
                	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                 */
                @Override // com.disney.wdpro.support.permission.action.ClickAction
                public void clickOKAction() {
                    if (permissionModel.getPermissionType() == PermissionModel.PermissionType.Location) {
                        PermissionActivity.this.showLocationPopupWindow();
                    }
                    PermissionActivity.this.requestPermissions(stringArray, 1);
                }
            });
        }
    }

    @Override // com.disney.wdpro.commons.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity
    protected void onDestroy() {
        super.onDestroy();
        sPermissionListener = null;
    }

    @Override // androidx.appcompat.app.AppCompatActivity
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i == 4) {
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.FragmentActivity, androidx.core.app.ActivityCompat.OnRequestPermissionsResultCallback
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        PermissionListener permissionListener = sPermissionListener;
        if (permissionListener != null) {
            permissionListener.onRequestPermissionsResult(strArr);
        }
        PopupWindow popupWindow = this.popupWindow;
        if (popupWindow != null) {
            popupWindow.dismiss();
        }
        finish();
    }
}
