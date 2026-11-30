package com.disney.wdpro.support.permission.setting;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import com.disney.wdpro.support.permission.action.SettingService;
import com.disney.wdpro.support.permission.source.Source;
import com.networkbench.agent.impl.kshark.AndroidReferenceMatchers;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class PermissionSetting implements SettingService {
    private static final String MARK = Build.MANUFACTURER.toLowerCase();
    private Source mSource;

    public PermissionSetting(Source source) {
        this.mSource = source;
    }

    private static Intent defaultApi(Context context) {
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setFlags(268435456);
        intent.setData(Uri.fromParts("package", context.getPackageName(), null));
        return intent;
    }

    private static Intent huaweiApi(Context context) {
        return defaultApi(context);
    }

    private static Intent meizuApi(Context context) {
        return defaultApi(context);
    }

    private Intent obtainSettingIntent() {
        String str = MARK;
        if (str.contains("huawei")) {
            return huaweiApi(this.mSource.getContext());
        }
        if (str.contains("xiaomi")) {
            return xiaomiApi(this.mSource.getContext());
        }
        if (str.contains("oppo")) {
            return oppoApi(this.mSource.getContext());
        }
        if (str.contains(AndroidReferenceMatchers.VIVO)) {
            return vivoApi(this.mSource.getContext());
        }
        if (str.contains(AndroidReferenceMatchers.SAMSUNG)) {
            return samsungApi(this.mSource.getContext());
        }
        if (str.contains("meizu")) {
            return meizuApi(this.mSource.getContext());
        }
        return str.contains("smartisan") ? smartisanApi(this.mSource.getContext()) : defaultApi(this.mSource.getContext());
    }

    private static Intent oppoApi(Context context) {
        return defaultApi(context);
    }

    private static Intent samsungApi(Context context) {
        return defaultApi(context);
    }

    private static Intent smartisanApi(Context context) {
        return defaultApi(context);
    }

    private static Intent vivoApi(Context context) {
        Intent intent = new Intent();
        intent.setFlags(268435456);
        intent.putExtra("packagename", context.getPackageName());
        intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
        return intent;
    }

    private static Intent xiaomiApi(Context context) {
        Intent intent = new Intent("miui.intent.action.APP_PERM_EDITOR");
        intent.setFlags(268435456);
        intent.putExtra("extra_pkgname", context.getPackageName());
        return intent;
    }

    @Override // com.disney.wdpro.support.permission.action.SettingService
    public void cancel() {
    }

    @Override // com.disney.wdpro.support.permission.action.SettingService
    public void execute() {
        try {
            this.mSource.startActivity(obtainSettingIntent());
        } catch (Exception unused) {
            Source source = this.mSource;
            source.startActivity(defaultApi(source.getContext()));
        }
    }

    @Override // com.disney.wdpro.support.permission.action.SettingService
    public void execute(int i) {
        try {
            this.mSource.startActivityForResult(obtainSettingIntent(), i);
        } catch (Exception unused) {
            Source source = this.mSource;
            source.startActivityForResult(defaultApi(source.getContext()), i);
        }
    }
}
