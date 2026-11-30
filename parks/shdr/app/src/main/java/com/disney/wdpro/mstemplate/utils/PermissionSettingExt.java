package com.disney.wdpro.mstemplate.utils;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import com.networkbench.agent.impl.kshark.AndroidReferenceMatchers;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\b\u0010\n\u001a\u00020\u000bH\u0002J\b\u0010\f\u001a\u00020\u000bH\u0002J\b\u0010\r\u001a\u00020\u000bH\u0002J\b\u0010\u000e\u001a\u00020\u000bH\u0002¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/mstemplate/utils/PermissionSettingExt;", "", "<init>", "()V", "open", "", "context", "Landroid/content/Context;", "defaultIntent", "Landroid/content/Intent;", "isHuawei", "", "isXiaomi", "isOppo", "isVivo", "msTemplate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PermissionSettingExt {
    public static final PermissionSettingExt INSTANCE = new PermissionSettingExt();

    private PermissionSettingExt() {
    }

    private final Intent defaultIntent(Context context) {
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.fromParts("package", context.getPackageName(), null));
        intent.addFlags(268435456);
        return intent;
    }

    private final boolean isHuawei() {
        return StringsKt.equals(Build.MANUFACTURER, "huawei", true);
    }

    private final boolean isOppo() {
        return StringsKt.equals(Build.MANUFACTURER, "oppo", true);
    }

    private final boolean isVivo() {
        return StringsKt.equals(Build.MANUFACTURER, AndroidReferenceMatchers.VIVO, true);
    }

    private final boolean isXiaomi() {
        return StringsKt.equals(Build.MANUFACTURER, "xiaomi", true);
    }

    public final void open(Context context) {
        Intent intentDefaultIntent;
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            if (isHuawei()) {
                intentDefaultIntent = new Intent();
                intentDefaultIntent.setComponent(new ComponentName("com.huawei.systemmanager", "com.huawei.permissionmanager.ui.MainActivity"));
            } else if (isXiaomi()) {
                intentDefaultIntent = new Intent("miui.intent.action.APP_PERM_EDITOR");
                intentDefaultIntent.setClassName("com.miui.securitycenter", "com.miui.permcenter.permissions.PermissionsEditorActivity");
                intentDefaultIntent.putExtra("extra_pkgname", context.getPackageName());
            } else if (isOppo()) {
                intentDefaultIntent = new Intent();
                intentDefaultIntent.setComponent(new ComponentName("com.coloros.securitypermission", "com.coloros.securitypermission.permission.PermissionAppAllPermissionActivity"));
                intentDefaultIntent.putExtra("packageName", context.getPackageName());
            } else if (isVivo()) {
                intentDefaultIntent = new Intent();
                intentDefaultIntent.setComponent(new ComponentName("com.vivo.permissionmanager", "com.vivo.permissionmanager.activity.SoftPermissionDetailActivity"));
                intentDefaultIntent.putExtra("packagename", context.getPackageName());
            } else {
                intentDefaultIntent = defaultIntent(context);
            }
            intentDefaultIntent.addFlags(268435456);
            context.startActivity(intentDefaultIntent);
        } catch (Exception unused) {
            context.startActivity(defaultIntent(context));
        }
    }
}
