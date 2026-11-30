package hl0;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import com.snap.camerakit.internal.n36;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public class p {
    private static boolean a = false;
    private static Boolean b;

    static boolean a(Context context) {
        if (!a && b == null) {
            h hVarH = h.h(context);
            if (hVarH.m(h.a.useTestInstance)) {
                Boolean boolK = hVarH.k();
                a = boolK != null ? boolK.booleanValue() : false;
            } else {
                a = k(context);
            }
            b = Boolean.valueOf(a);
        }
        return a;
    }

    public static boolean b(Context context) {
        h hVarH = h.h(context);
        if (hVarH.l()) {
            return Boolean.TRUE.equals(hVarH.d());
        }
        return false;
    }

    public static boolean c(Context context) {
        h hVarH = h.h(context);
        if (hVarH.l()) {
            return Boolean.TRUE.equals(hVarH.e());
        }
        return false;
    }

    private static String d(Context context, ApplicationInfo applicationInfo) {
        String str;
        if (!e()) {
            j.l("Branch key not found for live mode in manifest");
            return null;
        }
        j.l("Test mode enabled but test key not found, attempting fallback to live key...");
        String string = applicationInfo.metaData.getString("io.branch.sdk.BranchKey");
        if (string == null) {
            j.l("No live key found for test mode fallback");
            return string;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Found live branch key for test mode fallback: ");
        if (string.length() > 10) {
            str = string.substring(0, 10) + "...";
        } else {
            str = string;
        }
        sb.append(str);
        j.l(sb.toString());
        m(context, string, "manifest_test_fallback");
        return string;
    }

    public static boolean e() {
        return a;
    }

    public static String f(Context context) {
        j.l("Reading branch key from available sources...");
        j.l("Attempting to read branch key from branch.json configuration...");
        String strG = g(context);
        if (strG != null) {
            j.l("Successfully read branch key from branch.json configuration");
            m(context, strG, "branch_json");
            return strG;
        }
        j.l("Branch key not found in branch.json, falling back to manifest...");
        j.l("Attempting to read branch key from manifest meta-data...");
        String strH = h(context);
        if (strH != null) {
            j.l("Successfully read branch key from manifest meta-data");
            return strH;
        }
        j.l("Branch key not found in manifest, falling back to string resources...");
        j.l("Attempting to read branch key from string resources...");
        String strJ = j(context);
        if (strJ != null) {
            j.l("Successfully read branch key from string resources");
            return strJ;
        }
        j.m("Branch key not found in any source (branch.json, manifest, or string resources)");
        return strJ;
    }

    private static String g(Context context) {
        String str;
        h hVarH = h.h(context);
        String strB = hVarH.l() ? hVarH.b() : null;
        if (strB == null) {
            j.l("branch.json configuration not valid or branch key not present");
            return strB;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Found branch key in branch.json: ");
        if (strB.length() > 10) {
            str = strB.substring(0, 10) + "...";
        } else {
            str = strB;
        }
        sb.append(str);
        j.l(sb.toString());
        return strB;
    }

    private static String h(Context context) {
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), n36.LENSSTUDIO_STARTSCREEN_VIEW_FIELD_NUMBER);
            if (applicationInfo.metaData != null) {
                return i(context, applicationInfo);
            }
            j.l("No meta-data found in manifest");
            return null;
        } catch (PackageManager.NameNotFoundException e) {
            j.a("Error reading manifest: " + e.getMessage());
            return null;
        }
    }

    private static String i(Context context, ApplicationInfo applicationInfo) {
        String str;
        String str2 = e() ? "io.branch.sdk.BranchKey.test" : "io.branch.sdk.BranchKey";
        j.l("Looking for branch key in manifest with key: " + str2 + " (test mode: " + e() + ")");
        String string = applicationInfo.metaData.getString(str2);
        if (string == null) {
            return d(context, applicationInfo);
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Found branch key in manifest meta-data: ");
        if (string.length() > 10) {
            str = string.substring(0, 10) + "...";
        } else {
            str = string;
        }
        sb.append(str);
        j.l(sb.toString());
        m(context, string, "manifest");
        return string;
    }

    private static String j(Context context) {
        String str;
        String str2 = e() ? "io.branch.sdk.BranchKey.test" : "io.branch.sdk.BranchKey";
        j.l("Looking for branch key in string resources with key: " + str2 + " (test mode: " + e() + ")");
        try {
            Resources resources = context.getResources();
            String string = resources.getString(resources.getIdentifier(str2, "string", context.getPackageName()));
            if (TextUtils.isEmpty(string)) {
                j.l("Branch key string resource is empty");
                return string;
            }
            StringBuilder sb = new StringBuilder();
            sb.append("Found branch key in string resources: ");
            if (string.length() > 10) {
                str = string.substring(0, 10) + "...";
            } else {
                str = string;
            }
            sb.append(str);
            j.l(sb.toString());
            m(context, string, "strings");
            return string;
        } catch (Resources.NotFoundException unused) {
            j.l("Branch key string resource not found: " + str2);
            return null;
        }
    }

    private static boolean k(Context context) {
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), n36.LENSSTUDIO_STARTSCREEN_VIEW_FIELD_NUMBER);
            Bundle bundle = applicationInfo.metaData;
            if (bundle != null && bundle.containsKey("io.branch.sdk.TestMode")) {
                return applicationInfo.metaData.getBoolean("io.branch.sdk.TestMode", false);
            }
            Resources resources = context.getResources();
            return Boolean.parseBoolean(resources.getString(resources.getIdentifier("io.branch.sdk.TestMode", "string", context.getPackageName())));
        } catch (Exception unused) {
            return a;
        }
    }

    public static void l(Context context) {
        String strA = h.h(context).a();
        if (TextUtils.isEmpty(strA)) {
            return;
        }
        c.u0(strA);
    }

    private static void m(Context context, String str, String str2) {
        y yVarD = y.D(context);
        yVarD.s0(str);
        yVarD.t0(str2);
    }

    public static void n(Context context) {
        String strC = h.h(context).c();
        if (TextUtils.isEmpty(strC)) {
            return;
        }
        c.P().w0(q.valueOf(strC));
    }

    public static void o(Context context) {
        String strF = h.h(context).f();
        if (TextUtils.isEmpty(strF)) {
            return;
        }
        c.y0(strF);
    }

    public static void p(Context context) {
        Integer numG = h.h(context).g();
        if (numG == null || numG.intValue() < 0) {
            return;
        }
        y.D(context).C0(numG.intValue());
    }

    static void q(boolean z) {
        a = z;
    }
}
