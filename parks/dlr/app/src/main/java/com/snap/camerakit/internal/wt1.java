package com.snap.camerakit.internal;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.provider.Settings;
import com.venuenext.vncoredata.utils.Utils;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class wt1 {
    /* JADX WARN: Code duplicated, block: B:100:0x0127 A[PHI: r17
  0x0127: PHI (r17v2 java.lang.String) = (r17v1 java.lang.String), (r17v16 java.lang.String), (r17v17 java.lang.String) binds: [B:89:0x0104, B:95:0x0115, B:99:0x0125] A[DONT_GENERATE, DONT_INLINE]] */
    public static i42 a(Context context, String str, Map map) {
        PackageInfo packageInfo;
        String string;
        String str2;
        Bundle bundle;
        Bundle bundle2;
        Bundle bundle3;
        Bundle bundle4;
        Bundle bundle5;
        Bundle bundle6;
        Bundle bundle7;
        Bundle bundle8;
        String string2;
        Bundle bundle9;
        String string3;
        Bundle bundle10;
        String string4;
        Bundle bundle11;
        String string5;
        Bundle bundle12;
        vc0.j(context, "context");
        vc0.j(map, "additionalConfiguration");
        String packageName = context.getPackageName();
        vc0.i(packageName, "it");
        String str3 = !rn.l(packageName) ? packageName : null;
        if (str3 != null) {
            try {
                packageInfo = context.getPackageManager().getPackageInfo(str3, n36.LENSSTUDIO_STARTSCREEN_VIEW_FIELD_NUMBER);
            } catch (PackageManager.NameNotFoundException e) {
                fu0.a.d("ApplicationInfo", e, "Failure while interacting with PackageManager", new Object[0]);
                packageInfo = null;
            }
        } else {
            packageInfo = null;
        }
        ApplicationInfo applicationInfo = packageInfo != null ? packageInfo.applicationInfo : null;
        if (str != null) {
            string = str;
        } else if (applicationInfo == null || (bundle12 = applicationInfo.metaData) == null || (string = bundle12.getString("com.snap.camerakit.api.token")) == null || rn.l(string)) {
            string = null;
        }
        if (string == null || rn.l(string)) {
            throw new IllegalStateException("CameraKit API token is missing, please provide it either via Session.Builder#apiToken method or add it to the manifest meta-data as: <meta-data android:name=\"com.snap.camerakit.api.token\" android:value=\"your-api-token-here\" />");
        }
        String str4 = (applicationInfo == null || (bundle11 = applicationInfo.metaData) == null || (string5 = bundle11.getString("com.snap.camerakit.remote.service.gateway")) == null || rn.l(string5)) ? null : string5;
        String str5 = (applicationInfo == null || (bundle10 = applicationInfo.metaData) == null || (string4 = bundle10.getString("com.snap.camerakit.remote.service.authority")) == null || rn.l(string4)) ? null : string4;
        String str6 = (applicationInfo == null || (bundle9 = applicationInfo.metaData) == null || (string3 = bundle9.getString("com.snap.camerakit.remote.access.token")) == null || rn.l(string3)) ? null : string3;
        String str7 = (applicationInfo == null || (bundle8 = applicationInfo.metaData) == null || (string2 = bundle8.getString("com.snap.camerakit.remote.route.tag")) == null || rn.l(string2)) ? null : string2;
        String string6 = (String) map.get("com.snap.camerakit.legal.prompt.bypass");
        if (string6 == null && (applicationInfo == null || (bundle7 = applicationInfo.metaData) == null || (string6 = bundle7.getString("com.snap.camerakit.legal.prompt.bypass")) == null || rn.l(string6))) {
            string6 = null;
        }
        String string7 = (String) map.get("com.snap.camerakit.watermark.bypass");
        if (string7 == null && (applicationInfo == null || (bundle6 = applicationInfo.metaData) == null || (string7 = bundle6.getString("com.snap.camerakit.watermark.bypass")) == null || rn.l(string7))) {
            string7 = null;
        }
        String string8 = (String) map.get("com.snap.camerakit.diagnostics.enable");
        if (string8 != null) {
            str2 = string8;
        } else {
            string8 = (applicationInfo == null || (bundle5 = applicationInfo.metaData) == null) ? null : bundle5.getString("com.snap.camerakit.diagnostics.enable");
            if (string8 == null && ((string8 = Settings.Secure.getString(context.getContentResolver(), "com.snap.camerakit.diagnostics.enable")) == null || rn.l(string8))) {
                str2 = null;
            } else {
                str2 = string8;
            }
        }
        String string9 = (String) map.get("com.snap.camerakit.cpa.restriction.force");
        String str8 = str3;
        String str9 = (string9 == null && (applicationInfo == null || (bundle4 = applicationInfo.metaData) == null || (string9 = bundle4.getString("com.snap.camerakit.cpa.restriction.force")) == null || rn.l(string9))) ? null : string9;
        String string10 = (String) map.get("com.snap.camerakit.remote.service.transport.security.bypass");
        String str10 = str5;
        String str11 = (string10 == null && (applicationInfo == null || (bundle3 = applicationInfo.metaData) == null || (string10 = bundle3.getString("com.snap.camerakit.remote.service.transport.security.bypass")) == null || rn.l(string10))) ? null : string10;
        String string11 = (String) map.get("com.snap.camerakit.app.vendor.id.force");
        String str12 = str7;
        String str13 = (string11 == null && (applicationInfo == null || (bundle2 = applicationInfo.metaData) == null || (string11 = bundle2.getString("com.snap.camerakit.app.vendor.id.force")) == null || rn.l(string11))) ? null : string11;
        String string12 = (String) map.get("com.snap.camerakit.cof.internal.enable");
        if (string12 == null && (applicationInfo == null || (bundle = applicationInfo.metaData) == null || (string12 = bundle.getString("com.snap.camerakit.cof.internal.enable")) == null || rn.l(string12))) {
            string12 = null;
        }
        String str14 = packageInfo != null ? packageInfo.versionName : null;
        Long lValueOf = packageInfo != null ? Long.valueOf(packageInfo.getLongVersionCode()) : null;
        return new i42(string, str8, str14, lValueOf != null ? lValueOf.longValue() : -1L, (applicationInfo == null || (applicationInfo.flags & 2) == 0) ? false : true, str4, str10, str6, str12, xd2.a(string6, string, "com.snap.camerakit.legal.prompt.bypass"), xd2.a(string7, string, "com.snap.camerakit.watermark.bypass"), xd2.a(str2, string, "com.snap.camerakit.diagnostics.enable"), xd2.a(str9, string, "com.snap.camerakit.cpa.restriction.force"), xd2.a(str11, string, "com.snap.camerakit.remote.service.transport.security.bypass"), xd2.a(str13, string, "com.snap.camerakit.app.vendor.id.force"), xd2.a(string12, str8 == null ? Utils.Str.EMPTY_STRING : str8, "com.snap.camerakit.cof.internal.enable"));
    }
}
