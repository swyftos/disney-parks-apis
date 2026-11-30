package com.onetrust.otpublishers.headless.gpp;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.onetrust.otpublishers.headless.Internal.Helper.a0;
import com.onetrust.otpublishers.headless.Internal.Helper.c0;
import com.onetrust.otpublishers.headless.Internal.Helper.g0;
import com.onetrust.otpublishers.headless.Internal.Helper.h0;
import com.onetrust.otpublishers.headless.Internal.Helper.k0;
import com.onetrust.otpublishers.headless.Internal.Helper.m;
import com.onetrust.otpublishers.headless.Internal.Helper.n0;
import com.onetrust.otpublishers.headless.Internal.Helper.u;
import com.onetrust.otpublishers.headless.Internal.Helper.x;
import com.onetrust.otpublishers.headless.Internal.Helper.y;
import com.onetrust.otpublishers.headless.Internal.Helper.z;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.Keys.OTGppKeys;
import com.onetrust.otpublishers.headless.Public.Keys.OTIABCCPAKeys;
import com.onetrust.otpublishers.headless.Public.Keys.OTIABTCFKeys;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.cmp.h;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
@Instrumented
public final class d {
    public final com.onetrust.otpublishers.headless.Internal.Preferences.e a;
    public final Context b;
    public final c c;

    public d(Context context) {
        this.b = context;
        this.a = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER");
        this.c = new c(context);
    }

    public static String a(String str, String str2) {
        if (com.onetrust.otpublishers.headless.Internal.d.v(str)) {
            return str2;
        }
        return str2 + "~" + str;
    }

    public static String b(String str, ArrayList arrayList, int i) {
        if (com.onetrust.otpublishers.headless.Internal.d.v(str)) {
            return "";
        }
        arrayList.add(Integer.valueOf(i));
        return str;
    }

    public static String c(ArrayList<Integer> arrayList) {
        StringBuilder sb = new StringBuilder("");
        for (int i = 0; i < arrayList.size(); i++) {
            String string = arrayList.get(i).toString();
            if (sb.toString().equals("")) {
                sb.append(string);
            } else {
                sb.append(ComposeSessionReplayConstants.CacheKeys.SEPARATOR);
                sb.append(string);
            }
        }
        return sb.toString();
    }

    public static void e(String str, int i, boolean z, StringBuilder sb) {
        if (str.equals(String.valueOf(i)) && z) {
            if (com.onetrust.otpublishers.headless.Internal.d.v(sb.toString())) {
                sb.append(str);
            } else {
                sb.append(ComposeSessionReplayConstants.CacheKeys.SEPARATOR);
                sb.append(str);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x03d9 A[Catch: Exception -> 0x0099, TRY_LEAVE, TryCatch #1 {Exception -> 0x0099, blocks: (B:20:0x0090, B:32:0x00d2, B:35:0x00e5, B:38:0x00f4, B:41:0x0119, B:43:0x011f, B:45:0x0131, B:47:0x0137, B:50:0x0153, B:52:0x015e, B:54:0x0172, B:62:0x01bb, B:64:0x01c7, B:65:0x01cd, B:68:0x01d4, B:80:0x0285, B:83:0x028c, B:85:0x0294, B:89:0x02b9, B:90:0x02c6, B:91:0x02d3, B:93:0x02d9, B:95:0x02e9, B:98:0x03ba, B:97:0x032e, B:99:0x03c0, B:101:0x03d9, B:51:0x0159, B:55:0x018c, B:57:0x0190, B:59:0x019e, B:61:0x01b2, B:58:0x0197, B:25:0x00a4, B:27:0x00a8, B:29:0x00b5, B:31:0x00c9, B:28:0x00af), top: B:106:0x0050 }] */
    /* JADX WARN: Code duplicated, block: B:111:0x02b9 A[EDGE_INSN: B:111:0x02b9->B:89:0x02b9 BREAK  A[LOOP:1: B:83:0x028c->B:87:0x02b2], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:112:0x02b7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:114:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:37:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:40:0x0118  */
    /* JADX WARN: Code duplicated, block: B:43:0x011f A[Catch: Exception -> 0x0099, TryCatch #1 {Exception -> 0x0099, blocks: (B:20:0x0090, B:32:0x00d2, B:35:0x00e5, B:38:0x00f4, B:41:0x0119, B:43:0x011f, B:45:0x0131, B:47:0x0137, B:50:0x0153, B:52:0x015e, B:54:0x0172, B:62:0x01bb, B:64:0x01c7, B:65:0x01cd, B:68:0x01d4, B:80:0x0285, B:83:0x028c, B:85:0x0294, B:89:0x02b9, B:90:0x02c6, B:91:0x02d3, B:93:0x02d9, B:95:0x02e9, B:98:0x03ba, B:97:0x032e, B:99:0x03c0, B:101:0x03d9, B:51:0x0159, B:55:0x018c, B:57:0x0190, B:59:0x019e, B:61:0x01b2, B:58:0x0197, B:25:0x00a4, B:27:0x00a8, B:29:0x00b5, B:31:0x00c9, B:28:0x00af), top: B:106:0x0050 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x0130  */
    /* JADX WARN: Code duplicated, block: B:47:0x0137 A[Catch: Exception -> 0x0099, TryCatch #1 {Exception -> 0x0099, blocks: (B:20:0x0090, B:32:0x00d2, B:35:0x00e5, B:38:0x00f4, B:41:0x0119, B:43:0x011f, B:45:0x0131, B:47:0x0137, B:50:0x0153, B:52:0x015e, B:54:0x0172, B:62:0x01bb, B:64:0x01c7, B:65:0x01cd, B:68:0x01d4, B:80:0x0285, B:83:0x028c, B:85:0x0294, B:89:0x02b9, B:90:0x02c6, B:91:0x02d3, B:93:0x02d9, B:95:0x02e9, B:98:0x03ba, B:97:0x032e, B:99:0x03c0, B:101:0x03d9, B:51:0x0159, B:55:0x018c, B:57:0x0190, B:59:0x019e, B:61:0x01b2, B:58:0x0197, B:25:0x00a4, B:27:0x00a8, B:29:0x00b5, B:31:0x00c9, B:28:0x00af), top: B:106:0x0050 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x0151 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x0153 A[Catch: Exception -> 0x0099, TryCatch #1 {Exception -> 0x0099, blocks: (B:20:0x0090, B:32:0x00d2, B:35:0x00e5, B:38:0x00f4, B:41:0x0119, B:43:0x011f, B:45:0x0131, B:47:0x0137, B:50:0x0153, B:52:0x015e, B:54:0x0172, B:62:0x01bb, B:64:0x01c7, B:65:0x01cd, B:68:0x01d4, B:80:0x0285, B:83:0x028c, B:85:0x0294, B:89:0x02b9, B:90:0x02c6, B:91:0x02d3, B:93:0x02d9, B:95:0x02e9, B:98:0x03ba, B:97:0x032e, B:99:0x03c0, B:101:0x03d9, B:51:0x0159, B:55:0x018c, B:57:0x0190, B:59:0x019e, B:61:0x01b2, B:58:0x0197, B:25:0x00a4, B:27:0x00a8, B:29:0x00b5, B:31:0x00c9, B:28:0x00af), top: B:106:0x0050 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x0159 A[Catch: Exception -> 0x0099, TryCatch #1 {Exception -> 0x0099, blocks: (B:20:0x0090, B:32:0x00d2, B:35:0x00e5, B:38:0x00f4, B:41:0x0119, B:43:0x011f, B:45:0x0131, B:47:0x0137, B:50:0x0153, B:52:0x015e, B:54:0x0172, B:62:0x01bb, B:64:0x01c7, B:65:0x01cd, B:68:0x01d4, B:80:0x0285, B:83:0x028c, B:85:0x0294, B:89:0x02b9, B:90:0x02c6, B:91:0x02d3, B:93:0x02d9, B:95:0x02e9, B:98:0x03ba, B:97:0x032e, B:99:0x03c0, B:101:0x03d9, B:51:0x0159, B:55:0x018c, B:57:0x0190, B:59:0x019e, B:61:0x01b2, B:58:0x0197, B:25:0x00a4, B:27:0x00a8, B:29:0x00b5, B:31:0x00c9, B:28:0x00af), top: B:106:0x0050 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x0172 A[Catch: Exception -> 0x0099, TryCatch #1 {Exception -> 0x0099, blocks: (B:20:0x0090, B:32:0x00d2, B:35:0x00e5, B:38:0x00f4, B:41:0x0119, B:43:0x011f, B:45:0x0131, B:47:0x0137, B:50:0x0153, B:52:0x015e, B:54:0x0172, B:62:0x01bb, B:64:0x01c7, B:65:0x01cd, B:68:0x01d4, B:80:0x0285, B:83:0x028c, B:85:0x0294, B:89:0x02b9, B:90:0x02c6, B:91:0x02d3, B:93:0x02d9, B:95:0x02e9, B:98:0x03ba, B:97:0x032e, B:99:0x03c0, B:101:0x03d9, B:51:0x0159, B:55:0x018c, B:57:0x0190, B:59:0x019e, B:61:0x01b2, B:58:0x0197, B:25:0x00a4, B:27:0x00a8, B:29:0x00b5, B:31:0x00c9, B:28:0x00af), top: B:106:0x0050 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x018c A[Catch: Exception -> 0x0099, TryCatch #1 {Exception -> 0x0099, blocks: (B:20:0x0090, B:32:0x00d2, B:35:0x00e5, B:38:0x00f4, B:41:0x0119, B:43:0x011f, B:45:0x0131, B:47:0x0137, B:50:0x0153, B:52:0x015e, B:54:0x0172, B:62:0x01bb, B:64:0x01c7, B:65:0x01cd, B:68:0x01d4, B:80:0x0285, B:83:0x028c, B:85:0x0294, B:89:0x02b9, B:90:0x02c6, B:91:0x02d3, B:93:0x02d9, B:95:0x02e9, B:98:0x03ba, B:97:0x032e, B:99:0x03c0, B:101:0x03d9, B:51:0x0159, B:55:0x018c, B:57:0x0190, B:59:0x019e, B:61:0x01b2, B:58:0x0197, B:25:0x00a4, B:27:0x00a8, B:29:0x00b5, B:31:0x00c9, B:28:0x00af), top: B:106:0x0050 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x0190 A[Catch: Exception -> 0x0099, TryCatch #1 {Exception -> 0x0099, blocks: (B:20:0x0090, B:32:0x00d2, B:35:0x00e5, B:38:0x00f4, B:41:0x0119, B:43:0x011f, B:45:0x0131, B:47:0x0137, B:50:0x0153, B:52:0x015e, B:54:0x0172, B:62:0x01bb, B:64:0x01c7, B:65:0x01cd, B:68:0x01d4, B:80:0x0285, B:83:0x028c, B:85:0x0294, B:89:0x02b9, B:90:0x02c6, B:91:0x02d3, B:93:0x02d9, B:95:0x02e9, B:98:0x03ba, B:97:0x032e, B:99:0x03c0, B:101:0x03d9, B:51:0x0159, B:55:0x018c, B:57:0x0190, B:59:0x019e, B:61:0x01b2, B:58:0x0197, B:25:0x00a4, B:27:0x00a8, B:29:0x00b5, B:31:0x00c9, B:28:0x00af), top: B:106:0x0050 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x0197 A[Catch: Exception -> 0x0099, TryCatch #1 {Exception -> 0x0099, blocks: (B:20:0x0090, B:32:0x00d2, B:35:0x00e5, B:38:0x00f4, B:41:0x0119, B:43:0x011f, B:45:0x0131, B:47:0x0137, B:50:0x0153, B:52:0x015e, B:54:0x0172, B:62:0x01bb, B:64:0x01c7, B:65:0x01cd, B:68:0x01d4, B:80:0x0285, B:83:0x028c, B:85:0x0294, B:89:0x02b9, B:90:0x02c6, B:91:0x02d3, B:93:0x02d9, B:95:0x02e9, B:98:0x03ba, B:97:0x032e, B:99:0x03c0, B:101:0x03d9, B:51:0x0159, B:55:0x018c, B:57:0x0190, B:59:0x019e, B:61:0x01b2, B:58:0x0197, B:25:0x00a4, B:27:0x00a8, B:29:0x00b5, B:31:0x00c9, B:28:0x00af), top: B:106:0x0050 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x01b2 A[Catch: Exception -> 0x0099, TryCatch #1 {Exception -> 0x0099, blocks: (B:20:0x0090, B:32:0x00d2, B:35:0x00e5, B:38:0x00f4, B:41:0x0119, B:43:0x011f, B:45:0x0131, B:47:0x0137, B:50:0x0153, B:52:0x015e, B:54:0x0172, B:62:0x01bb, B:64:0x01c7, B:65:0x01cd, B:68:0x01d4, B:80:0x0285, B:83:0x028c, B:85:0x0294, B:89:0x02b9, B:90:0x02c6, B:91:0x02d3, B:93:0x02d9, B:95:0x02e9, B:98:0x03ba, B:97:0x032e, B:99:0x03c0, B:101:0x03d9, B:51:0x0159, B:55:0x018c, B:57:0x0190, B:59:0x019e, B:61:0x01b2, B:58:0x0197, B:25:0x00a4, B:27:0x00a8, B:29:0x00b5, B:31:0x00c9, B:28:0x00af), top: B:106:0x0050 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x01c7 A[Catch: Exception -> 0x0099, TryCatch #1 {Exception -> 0x0099, blocks: (B:20:0x0090, B:32:0x00d2, B:35:0x00e5, B:38:0x00f4, B:41:0x0119, B:43:0x011f, B:45:0x0131, B:47:0x0137, B:50:0x0153, B:52:0x015e, B:54:0x0172, B:62:0x01bb, B:64:0x01c7, B:65:0x01cd, B:68:0x01d4, B:80:0x0285, B:83:0x028c, B:85:0x0294, B:89:0x02b9, B:90:0x02c6, B:91:0x02d3, B:93:0x02d9, B:95:0x02e9, B:98:0x03ba, B:97:0x032e, B:99:0x03c0, B:101:0x03d9, B:51:0x0159, B:55:0x018c, B:57:0x0190, B:59:0x019e, B:61:0x01b2, B:58:0x0197, B:25:0x00a4, B:27:0x00a8, B:29:0x00b5, B:31:0x00c9, B:28:0x00af), top: B:106:0x0050 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:70:0x0245  */
    /* JADX WARN: Code duplicated, block: B:78:0x025b A[Catch: Exception -> 0x024f, TRY_LEAVE, TryCatch #0 {Exception -> 0x024f, blocks: (B:72:0x024b, B:78:0x025b), top: B:105:0x0243 }] */
    /* JADX WARN: Code duplicated, block: B:82:0x028b  */
    /* JADX WARN: Code duplicated, block: B:85:0x0294 A[Catch: Exception -> 0x0099, TryCatch #1 {Exception -> 0x0099, blocks: (B:20:0x0090, B:32:0x00d2, B:35:0x00e5, B:38:0x00f4, B:41:0x0119, B:43:0x011f, B:45:0x0131, B:47:0x0137, B:50:0x0153, B:52:0x015e, B:54:0x0172, B:62:0x01bb, B:64:0x01c7, B:65:0x01cd, B:68:0x01d4, B:80:0x0285, B:83:0x028c, B:85:0x0294, B:89:0x02b9, B:90:0x02c6, B:91:0x02d3, B:93:0x02d9, B:95:0x02e9, B:98:0x03ba, B:97:0x032e, B:99:0x03c0, B:101:0x03d9, B:51:0x0159, B:55:0x018c, B:57:0x0190, B:59:0x019e, B:61:0x01b2, B:58:0x0197, B:25:0x00a4, B:27:0x00a8, B:29:0x00b5, B:31:0x00c9, B:28:0x00af), top: B:106:0x0050 }] */
    /* JADX WARN: Code duplicated, block: B:87:0x02b2 A[LOOP:1: B:83:0x028c->B:87:0x02b2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:93:0x02d9 A[Catch: Exception -> 0x0099, TryCatch #1 {Exception -> 0x0099, blocks: (B:20:0x0090, B:32:0x00d2, B:35:0x00e5, B:38:0x00f4, B:41:0x0119, B:43:0x011f, B:45:0x0131, B:47:0x0137, B:50:0x0153, B:52:0x015e, B:54:0x0172, B:62:0x01bb, B:64:0x01c7, B:65:0x01cd, B:68:0x01d4, B:80:0x0285, B:83:0x028c, B:85:0x0294, B:89:0x02b9, B:90:0x02c6, B:91:0x02d3, B:93:0x02d9, B:95:0x02e9, B:98:0x03ba, B:97:0x032e, B:99:0x03c0, B:101:0x03d9, B:51:0x0159, B:55:0x018c, B:57:0x0190, B:59:0x019e, B:61:0x01b2, B:58:0x0197, B:25:0x00a4, B:27:0x00a8, B:29:0x00b5, B:31:0x00c9, B:28:0x00af), top: B:106:0x0050 }] */
    /* JADX WARN: Code duplicated, block: B:95:0x02e9 A[Catch: Exception -> 0x0099, TryCatch #1 {Exception -> 0x0099, blocks: (B:20:0x0090, B:32:0x00d2, B:35:0x00e5, B:38:0x00f4, B:41:0x0119, B:43:0x011f, B:45:0x0131, B:47:0x0137, B:50:0x0153, B:52:0x015e, B:54:0x0172, B:62:0x01bb, B:64:0x01c7, B:65:0x01cd, B:68:0x01d4, B:80:0x0285, B:83:0x028c, B:85:0x0294, B:89:0x02b9, B:90:0x02c6, B:91:0x02d3, B:93:0x02d9, B:95:0x02e9, B:98:0x03ba, B:97:0x032e, B:99:0x03c0, B:101:0x03d9, B:51:0x0159, B:55:0x018c, B:57:0x0190, B:59:0x019e, B:61:0x01b2, B:58:0x0197, B:25:0x00a4, B:27:0x00a8, B:29:0x00b5, B:31:0x00c9, B:28:0x00af), top: B:106:0x0050 }] */
    /* JADX WARN: Code duplicated, block: B:97:0x032e A[Catch: Exception -> 0x0099, TryCatch #1 {Exception -> 0x0099, blocks: (B:20:0x0090, B:32:0x00d2, B:35:0x00e5, B:38:0x00f4, B:41:0x0119, B:43:0x011f, B:45:0x0131, B:47:0x0137, B:50:0x0153, B:52:0x015e, B:54:0x0172, B:62:0x01bb, B:64:0x01c7, B:65:0x01cd, B:68:0x01d4, B:80:0x0285, B:83:0x028c, B:85:0x0294, B:89:0x02b9, B:90:0x02c6, B:91:0x02d3, B:93:0x02d9, B:95:0x02e9, B:98:0x03ba, B:97:0x032e, B:99:0x03c0, B:101:0x03d9, B:51:0x0159, B:55:0x018c, B:57:0x0190, B:59:0x019e, B:61:0x01b2, B:58:0x0197, B:25:0x00a4, B:27:0x00a8, B:29:0x00b5, B:31:0x00c9, B:28:0x00af), top: B:106:0x0050 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:54:0x0172, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:95:0x02e9, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:97:0x032e, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v6, types: [boolean] */
    /* JADX WARN: Type inference failed for: r22v0 */
    /* JADX WARN: Type inference failed for: r22v1 */
    /* JADX WARN: Type inference failed for: r22v5 */
    /* JADX WARN: Type inference failed for: r22v6 */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 4 */
    public final void d() {
        ?? r22;
        String str;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        String string;
        ArrayList<Integer> arrayList;
        String string2;
        String strR;
        String string3;
        String strB;
        String strB2;
        String strB3;
        String strB4;
        String strB5;
        String strB6;
        ?? IsEmpty;
        ArrayList arrayList2;
        int i;
        int i2;
        String strA;
        int i3;
        int i4;
        ArrayList<Integer> arrayList3;
        String strA2;
        int iIntValue;
        int i5;
        int i6;
        int iIntValue2;
        int i7;
        Context context;
        SharedPreferences defaultSharedPreferences;
        SharedPreferences sharedPreferences;
        boolean z;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar3;
        String str2 = "Version";
        String str3 = "Id";
        try {
            if (!this.a.b().getBoolean("OT_GPP_IS_ENABLED", false)) {
                OTLogger.a("OneTrust", 5, "Gpp disabled for this region, not computing Gpp string.");
                return;
            }
            StringBuilder sb = new StringBuilder("Gpp template applied: ");
            Context context2 = this.b;
            SharedPreferences sharedPreferences2 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
            boolean z2 = h.a;
            try {
                try {
                    if (z2) {
                        if (com.onetrust.otpublishers.headless.Internal.b.b((z2 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0)).b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                            String string4 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                            str = "OneTrust";
                            OTLogger.a("OTCMP", 3, "activeprofileId = " + string4);
                            new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences2, string4);
                        }
                        eVar = this.a;
                        string = eVar.b().getString("OT_TEMPLATE_TYPE", "");
                        if (com.onetrust.otpublishers.headless.Internal.d.v(string)) {
                            string = "";
                        }
                        if (eVar.b().getBoolean("OT_USE_GPP_USNATIONAL", false)) {
                            string = "USNATIONAL";
                        }
                        sb.append(string);
                        OTLogger.a("GPPStringHandler", 3, sb.toString());
                        arrayList = new ArrayList<>();
                        string2 = PreferenceManager.getDefaultSharedPreferences(this.b).getString(OTGppKeys.IAB_GPP_TCFEU2_STRING, "");
                        if (com.onetrust.otpublishers.headless.Internal.d.v(string2)) {
                            string2 = "";
                        }
                        if (com.onetrust.otpublishers.headless.Internal.d.v(string2)) {
                            strR = "";
                        } else {
                            arrayList.add(2);
                            strR = com.onetrust.otpublishers.headless.Internal.d.r(this.b);
                        }
                        if (i()) {
                            arrayList.add(6);
                            context = this.b;
                            defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
                            sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
                            z = h.a;
                            if (z) {
                                if (z) {
                                    eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                                }
                                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar3.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                    String string5 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string5);
                                    new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string5);
                                } else {
                                    if (h.a) {
                                        eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                                    }
                                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar2.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                        new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                                    }
                                }
                            } else {
                                if (h.a) {
                                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                                }
                                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar2.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                    new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                                }
                            }
                            string3 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_USP1_STRING, "");
                            if (com.onetrust.otpublishers.headless.Internal.d.v(string3)) {
                                string3 = defaultSharedPreferences.getString(OTIABCCPAKeys.OT_IAB_US_PRIVACY_STRING, "");
                            }
                            if (com.onetrust.otpublishers.headless.Internal.d.v(string3)) {
                                string3 = "";
                            }
                        } else {
                            string3 = "";
                        }
                        strB = b(PreferenceManager.getDefaultSharedPreferences(this.b).getString(OTGppKeys.IAB_GPP_US_NAT_STRING, ""), arrayList, 7);
                        strB2 = b(PreferenceManager.getDefaultSharedPreferences(this.b).getString(OTGppKeys.IAB_GPP_CALIFORNIA_STRING, ""), arrayList, 8);
                        strB3 = b(PreferenceManager.getDefaultSharedPreferences(this.b).getString(OTGppKeys.IAB_GPP_USVA_STRING, ""), arrayList, 9);
                        strB4 = b(PreferenceManager.getDefaultSharedPreferences(this.b).getString(OTGppKeys.IAB_GPP_USCO_STRING, ""), arrayList, 10);
                        strB5 = b(PreferenceManager.getDefaultSharedPreferences(this.b).getString(OTGppKeys.IAB_GPP_USCT_STRING, ""), arrayList, 12);
                        strB6 = b(PreferenceManager.getDefaultSharedPreferences(this.b).getString(OTGppKeys.IAB_GPP_USUT_STRING, ""), arrayList, 11);
                        IsEmpty = arrayList.isEmpty();
                        if (IsEmpty != 0) {
                            OTLogger.a(str, 6, "createGppString: Cannot create gpp string as no sections found");
                            return;
                        }
                        String str4 = str;
                        HashMap map = new HashMap();
                        String str5 = str3;
                        map.put(str5, g.a(3, 6));
                        String str6 = str2;
                        map.put(str6, g.a(1, 6));
                        Collections.sort(arrayList);
                        arrayList2 = new ArrayList();
                        r22 = str4;
                        i = 1;
                        i2 = 0;
                        while (i2 < arrayList.size()) {
                            i5 = i2;
                            while (true) {
                                if (i5 < arrayList.size() - 1) {
                                    i6 = i5;
                                    break;
                                }
                                iIntValue2 = arrayList.get(i5).intValue() + 1;
                                i6 = i5;
                                i7 = i6 + 1;
                                if (iIntValue2 == arrayList.get(i7).intValue()) {
                                    break;
                                } else {
                                    i5 = i7;
                                }
                            }
                            int i8 = i6 + 1;
                            arrayList2.add(arrayList.subList(i2, i8));
                            i2 = i8;
                        }
                        strA = g.a(arrayList2.size(), 12);
                        i3 = 0;
                        i4 = 0;
                        while (i3 < arrayList2.size()) {
                            ArrayList<Integer> arrayList4 = arrayList;
                            if (((List) arrayList2.get(i3)).size() == i) {
                                int iIntValue3 = ((Integer) ((List) arrayList2.get(i3)).get(0)).intValue() - i4;
                                iIntValue = ((Integer) ((List) arrayList2.get(i3)).get(0)).intValue();
                                strA = strA + "0" + b.a(iIntValue3);
                                i = 1;
                            } else {
                                int iIntValue4 = ((Integer) ((List) arrayList2.get(i3)).get(0)).intValue() - i4;
                                int iIntValue5 = ((Integer) ((List) arrayList2.get(i3)).get(((List) arrayList2.get(i3)).size() - 1)).intValue() - ((Integer) ((List) arrayList2.get(i3)).get(0)).intValue();
                                i = 1;
                                iIntValue = ((Integer) ((List) arrayList2.get(i3)).get(((List) arrayList2.get(i3)).size() - 1)).intValue();
                                strA = strA + "1" + b.a(iIntValue4) + b.a(iIntValue5);
                            }
                            i4 = iIntValue;
                            i3++;
                            arrayList = arrayList4;
                        }
                        arrayList3 = arrayList;
                        map.put("SectionIds", strA);
                        strA2 = a.a(f.a(map, new String[]{str5, str6, "SectionIds"}));
                        if (com.onetrust.otpublishers.headless.Internal.d.v(strA2)) {
                            return;
                        }
                        this.c.b(a(strB5, a(strB6, a(strB4, a(strB3, a(strB2, a(strB, a(string3, a(strR, strA2)))))))), c(arrayList3), g(arrayList3));
                        return;
                        OTLogger.a(r22, 6, "createGppString failed: " + e);
                    }
                    str2 = "Version";
                    str3 = "Id";
                    if (IsEmpty != 0) {
                        OTLogger.a(str, 6, "createGppString: Cannot create gpp string as no sections found");
                        return;
                    }
                    String str7 = str;
                    HashMap map2 = new HashMap();
                    String str8 = str3;
                    map2.put(str8, g.a(3, 6));
                    String str9 = str2;
                    map2.put(str9, g.a(1, 6));
                    Collections.sort(arrayList);
                    arrayList2 = new ArrayList();
                    r22 = str7;
                    i = 1;
                    i2 = 0;
                    while (i2 < arrayList.size()) {
                        i5 = i2;
                        while (true) {
                            if (i5 < arrayList.size() - 1) {
                                i6 = i5;
                                break;
                                break;
                            }
                            iIntValue2 = arrayList.get(i5).intValue() + 1;
                            i6 = i5;
                            i7 = i6 + 1;
                            if (iIntValue2 == arrayList.get(i7).intValue()) {
                                break;
                                break;
                            }
                            i5 = i7;
                        }
                        int i9 = i6 + 1;
                        arrayList2.add(arrayList.subList(i2, i9));
                        i2 = i9;
                    }
                    strA = g.a(arrayList2.size(), 12);
                    i3 = 0;
                    i4 = 0;
                    while (i3 < arrayList2.size()) {
                        ArrayList<Integer> arrayList5 = arrayList;
                        if (((List) arrayList2.get(i3)).size() == i) {
                            int iIntValue6 = ((Integer) ((List) arrayList2.get(i3)).get(0)).intValue() - i4;
                            iIntValue = ((Integer) ((List) arrayList2.get(i3)).get(0)).intValue();
                            strA = strA + "0" + b.a(iIntValue6);
                            i = 1;
                        } else {
                            int iIntValue7 = ((Integer) ((List) arrayList2.get(i3)).get(0)).intValue() - i4;
                            int iIntValue8 = ((Integer) ((List) arrayList2.get(i3)).get(((List) arrayList2.get(i3)).size() - 1)).intValue() - ((Integer) ((List) arrayList2.get(i3)).get(0)).intValue();
                            i = 1;
                            iIntValue = ((Integer) ((List) arrayList2.get(i3)).get(((List) arrayList2.get(i3)).size() - 1)).intValue();
                            strA = strA + "1" + b.a(iIntValue7) + b.a(iIntValue8);
                        }
                        i4 = iIntValue;
                        i3++;
                        arrayList = arrayList5;
                    }
                    arrayList3 = arrayList;
                    map2.put("SectionIds", strA);
                    strA2 = a.a(f.a(map2, new String[]{str8, str9, "SectionIds"}));
                    if (com.onetrust.otpublishers.headless.Internal.d.v(strA2)) {
                        this.c.b(a(strB5, a(strB6, a(strB4, a(strB3, a(strB2, a(strB, a(string3, a(strR, strA2)))))))), c(arrayList3), g(arrayList3));
                        return;
                    }
                    return;
                } catch (Exception e) {
                    e = e;
                    r22 = IsEmpty;
                }
                str = "OneTrust";
                if (com.onetrust.otpublishers.headless.Internal.b.b((h.a ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0)).b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                    new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                }
                eVar = this.a;
                string = eVar.b().getString("OT_TEMPLATE_TYPE", "");
                if (com.onetrust.otpublishers.headless.Internal.d.v(string)) {
                    string = "";
                }
                if (eVar.b().getBoolean("OT_USE_GPP_USNATIONAL", false)) {
                    string = "USNATIONAL";
                }
                sb.append(string);
                OTLogger.a("GPPStringHandler", 3, sb.toString());
                arrayList = new ArrayList<>();
                string2 = PreferenceManager.getDefaultSharedPreferences(this.b).getString(OTGppKeys.IAB_GPP_TCFEU2_STRING, "");
                if (com.onetrust.otpublishers.headless.Internal.d.v(string2)) {
                    string2 = "";
                }
                if (com.onetrust.otpublishers.headless.Internal.d.v(string2)) {
                    arrayList.add(2);
                    strR = com.onetrust.otpublishers.headless.Internal.d.r(this.b);
                } else {
                    strR = "";
                }
                if (i()) {
                    arrayList.add(6);
                    context = this.b;
                    defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
                    sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
                    z = h.a;
                    if (z) {
                        if (h.a) {
                            eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar2.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                            new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                        }
                    } else {
                        if (z) {
                            eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar3.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                            String string6 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                            OTLogger.a("OTCMP", 3, "activeprofileId = " + string6);
                            new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string6);
                        } else {
                            if (h.a) {
                                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                            }
                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar2.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                            }
                        }
                    }
                    string3 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_USP1_STRING, "");
                    if (com.onetrust.otpublishers.headless.Internal.d.v(string3)) {
                        string3 = defaultSharedPreferences.getString(OTIABCCPAKeys.OT_IAB_US_PRIVACY_STRING, "");
                    }
                    if (com.onetrust.otpublishers.headless.Internal.d.v(string3)) {
                        string3 = "";
                    }
                } else {
                    string3 = "";
                }
                strB = b(PreferenceManager.getDefaultSharedPreferences(this.b).getString(OTGppKeys.IAB_GPP_US_NAT_STRING, ""), arrayList, 7);
                strB2 = b(PreferenceManager.getDefaultSharedPreferences(this.b).getString(OTGppKeys.IAB_GPP_CALIFORNIA_STRING, ""), arrayList, 8);
                strB3 = b(PreferenceManager.getDefaultSharedPreferences(this.b).getString(OTGppKeys.IAB_GPP_USVA_STRING, ""), arrayList, 9);
                strB4 = b(PreferenceManager.getDefaultSharedPreferences(this.b).getString(OTGppKeys.IAB_GPP_USCO_STRING, ""), arrayList, 10);
                strB5 = b(PreferenceManager.getDefaultSharedPreferences(this.b).getString(OTGppKeys.IAB_GPP_USCT_STRING, ""), arrayList, 12);
                strB6 = b(PreferenceManager.getDefaultSharedPreferences(this.b).getString(OTGppKeys.IAB_GPP_USUT_STRING, ""), arrayList, 11);
                IsEmpty = arrayList.isEmpty();
            } catch (Exception e2) {
                e = e2;
            }
            OTLogger.a(r22, 6, "createGppString failed: " + e);
        } catch (Exception e3) {
            e = e3;
            r22 = "OneTrust";
        }
    }

    /* JADX WARN: Code duplicated, block: B:110:0x031f  */
    /* JADX WARN: Code duplicated, block: B:112:0x032b  */
    /* JADX WARN: Code duplicated, block: B:143:0x03e8  */
    /* JADX WARN: Code duplicated, block: B:196:0x053c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:197:0x053e  */
    /* JADX WARN: Code duplicated, block: B:198:0x0546  */
    /* JADX WARN: Code duplicated, block: B:201:0x0559  */
    /* JADX WARN: Code duplicated, block: B:204:0x0571  */
    /* JADX WARN: Code duplicated, block: B:206:0x0580  */
    /* JADX WARN: Code duplicated, block: B:208:0x0584  */
    /* JADX WARN: Code duplicated, block: B:211:0x058b  */
    /* JADX WARN: Code duplicated, block: B:212:0x0591  */
    /* JADX WARN: Code duplicated, block: B:215:0x05a2  */
    /* JADX WARN: Code duplicated, block: B:218:0x05ba  */
    /* JADX WARN: Code duplicated, block: B:222:0x05cc A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:225:0x05d4  */
    /* JADX WARN: Code duplicated, block: B:227:0x05d8  */
    /* JADX WARN: Code duplicated, block: B:228:0x05db  */
    /* JADX WARN: Code duplicated, block: B:265:0x06ea  */
    /* JADX WARN: Code duplicated, block: B:267:0x06f4  */
    /* JADX WARN: Code duplicated, block: B:269:0x0702  */
    /* JADX WARN: Code duplicated, block: B:271:0x0708  */
    /* JADX WARN: Code duplicated, block: B:273:0x0710  */
    /* JADX WARN: Code duplicated, block: B:275:0x071a  */
    /* JADX WARN: Code duplicated, block: B:276:0x0726  */
    /* JADX WARN: Code duplicated, block: B:295:0x07f2  */
    /* JADX WARN: Code duplicated, block: B:297:0x07f6  */
    /* JADX WARN: Code duplicated, block: B:298:0x07fd  */
    /* JADX WARN: Code duplicated, block: B:301:0x080f  */
    /* JADX WARN: Code duplicated, block: B:303:0x081e  */
    /* JADX WARN: Code duplicated, block: B:335:0x08bd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:336:0x08bf  */
    /* JADX WARN: Code duplicated, block: B:337:0x08c1  */
    /* JADX WARN: Code duplicated, block: B:352:0x0917  */
    /* JADX WARN: Code duplicated, block: B:353:0x091e  */
    /* JADX WARN: Code duplicated, block: B:36:0x0117 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:372:0x09b3 A[Catch: JSONException -> 0x0a12, TryCatch #0 {JSONException -> 0x0a12, blocks: (B:363:0x095b, B:366:0x0979, B:368:0x0984, B:370:0x0998, B:380:0x09ea, B:386:0x09f6, B:388:0x09fe, B:390:0x0a07, B:389:0x0a03, B:367:0x097f, B:372:0x09b3, B:374:0x09b7, B:376:0x09c4, B:378:0x09d8, B:375:0x09be), top: B:395:0x095b }] */
    /* JADX WARN: Code duplicated, block: B:374:0x09b7 A[Catch: JSONException -> 0x0a12, TryCatch #0 {JSONException -> 0x0a12, blocks: (B:363:0x095b, B:366:0x0979, B:368:0x0984, B:370:0x0998, B:380:0x09ea, B:386:0x09f6, B:388:0x09fe, B:390:0x0a07, B:389:0x0a03, B:367:0x097f, B:372:0x09b3, B:374:0x09b7, B:376:0x09c4, B:378:0x09d8, B:375:0x09be), top: B:395:0x095b }] */
    /* JADX WARN: Code duplicated, block: B:375:0x09be A[Catch: JSONException -> 0x0a12, TryCatch #0 {JSONException -> 0x0a12, blocks: (B:363:0x095b, B:366:0x0979, B:368:0x0984, B:370:0x0998, B:380:0x09ea, B:386:0x09f6, B:388:0x09fe, B:390:0x0a07, B:389:0x0a03, B:367:0x097f, B:372:0x09b3, B:374:0x09b7, B:376:0x09c4, B:378:0x09d8, B:375:0x09be), top: B:395:0x095b }] */
    /* JADX WARN: Code duplicated, block: B:378:0x09d8 A[Catch: JSONException -> 0x0a12, TryCatch #0 {JSONException -> 0x0a12, blocks: (B:363:0x095b, B:366:0x0979, B:368:0x0984, B:370:0x0998, B:380:0x09ea, B:386:0x09f6, B:388:0x09fe, B:390:0x0a07, B:389:0x0a03, B:367:0x097f, B:372:0x09b3, B:374:0x09b7, B:376:0x09c4, B:378:0x09d8, B:375:0x09be), top: B:395:0x095b }] */
    /* JADX WARN: Code duplicated, block: B:379:0x09e7  */
    /* JADX WARN: Code duplicated, block: B:37:0x0119  */
    /* JADX WARN: Code duplicated, block: B:38:0x0121  */
    /* JADX WARN: Code duplicated, block: B:41:0x0134  */
    /* JADX WARN: Code duplicated, block: B:44:0x014c  */
    /* JADX WARN: Code duplicated, block: B:46:0x0155  */
    /* JADX WARN: Code duplicated, block: B:48:0x0159  */
    /* JADX WARN: Code duplicated, block: B:51:0x0160  */
    /* JADX WARN: Code duplicated, block: B:52:0x0166  */
    /* JADX WARN: Code duplicated, block: B:55:0x0177  */
    /* JADX WARN: Code duplicated, block: B:58:0x018d  */
    /* JADX WARN: Code duplicated, block: B:62:0x0199 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:65:0x019f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:67:0x01a4  */
    public final void f(JSONObject jSONObject, boolean z, boolean z2) {
        String str;
        SharedPreferences sharedPreferences;
        String str2;
        boolean z3;
        String str3;
        SharedPreferences sharedPreferences2;
        int i;
        String str4;
        String str5;
        d dVar;
        SharedPreferences sharedPreferences3;
        Context context;
        boolean z4;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        boolean z5;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2;
        int i2;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar3;
        int i3;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar2;
        SharedPreferences sharedPreferences4;
        d dVar2;
        String str6;
        String str7;
        int i4;
        String string;
        SharedPreferences defaultSharedPreferences;
        SharedPreferences defaultSharedPreferences2;
        int i5;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar4;
        int i6;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar2;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar3;
        SharedPreferences sharedPreferences5;
        boolean z6;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar5;
        com.onetrust.otpublishers.headless.Internal.profile.d dVar3;
        String strP;
        SharedPreferences sharedPreferences6;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar6;
        com.onetrust.otpublishers.headless.Internal.profile.d dVar4;
        String strP2;
        SharedPreferences sharedPreferences7;
        String str8;
        Integer num;
        SharedPreferences defaultSharedPreferences3;
        String str9;
        int i7;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar7;
        int i8;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar4;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar3;
        SharedPreferences sharedPreferences8;
        boolean z7;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar5;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar8;
        com.onetrust.otpublishers.headless.Internal.profile.d dVar5;
        String strP3;
        SharedPreferences sharedPreferences9;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar9;
        com.onetrust.otpublishers.headless.Internal.profile.d dVar6;
        String strP4;
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("gppData");
        if (com.onetrust.otpublishers.headless.Internal.a.d(jSONObjectOptJSONObject)) {
            return;
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(OTVendorListMode.GENERAL);
        if (com.onetrust.otpublishers.headless.Internal.a.d(jSONObjectOptJSONObject2)) {
            return;
        }
        boolean zOptBoolean = jSONObjectOptJSONObject2.optBoolean("isEnabled");
        boolean z8 = this.a.b().getBoolean("OT_GPP_IS_ENABLED", false);
        JSONObject jSONObjectH = h();
        if (z8 && !zOptBoolean) {
            this.c.c(jSONObjectH);
        }
        String string2 = PreferenceManager.getDefaultSharedPreferences(this.b).getString(OTIABTCFKeys.IABTCF_TCSTRING, "");
        if (com.onetrust.otpublishers.headless.Internal.d.v(string2)) {
            string2 = "";
        }
        String str10 = "Is iab2V2TypeFlag = ";
        String str11 = "IAB2V2Flow";
        String str12 = "com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER";
        String str13 = "com.onetrust.otpublishers.headless.preference.OTT_USER_";
        String str14 = "com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER";
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar4 = null;
        if (com.onetrust.otpublishers.headless.Internal.d.v(string2) || !zOptBoolean) {
            str14 = "com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER";
        } else {
            c cVar = this.c;
            Context context2 = cVar.a;
            SharedPreferences sharedPreferences10 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
            boolean z9 = h.a;
            if (z9) {
                if (a0.a(Boolean.FALSE, (z9 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string3 = sharedPreferences10.getString("OT_ACTIVE_PROFILE_ID", "");
                    str9 = "Is iab2V2TypeFlag = ";
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string3);
                    aVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences10, string3);
                    hVar3 = null;
                    i8 = 1;
                    i7 = 0;
                }
                sharedPreferences8 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", i7);
                z7 = h.a;
                if (z7) {
                    if (z7) {
                        eVar9 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", i7);
                    } else {
                        eVar9 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", i7);
                    }
                    if (a0.a(Boolean.FALSE, eVar9.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string4 = sharedPreferences8.getString("OT_ACTIVE_PROFILE_ID", "");
                        aVar5 = aVar4;
                        StringBuilder sbA = u.a("activeprofileId = ", string4, 3, "OTCMP", "com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                        dVar6 = new com.onetrust.otpublishers.headless.Internal.profile.d(context2);
                        strP4 = dVar6.p(string4);
                        if (strP4 == null) {
                            strP4 = dVar6.o();
                        }
                        y.a(sbA, strP4, context2, 0, sharedPreferences8);
                    } else {
                        i7 = 0;
                    }
                    if (!h.a && i8 != 0) {
                        sharedPreferences9 = aVar5;
                    } else if (i8 != 0) {
                        sharedPreferences9 = hVar3;
                    } else {
                        sharedPreferences9 = sharedPreferences10;
                    }
                    boolean z10 = sharedPreferences9.getBoolean("IS_IAB2_V2_TEMPLATE_FLAG", false);
                    str10 = str9;
                    str11 = "IAB2V2Flow";
                    OTLogger.a(str11, 3, str10 + z10);
                    m mVarB = m.b(z10);
                    Context context3 = cVar.a;
                    com.onetrust.otpublishers.headless.Internal.Preferences.b bVar = cVar.c;
                    mVarB.getClass();
                    m.i(context3, jSONObjectH, bVar);
                } else {
                    i8 = i8;
                }
                aVar5 = aVar4;
                if (h.a) {
                    eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", i7);
                } else {
                    eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", i7);
                }
                if (a0.a(Boolean.FALSE, eVar8.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string5 = sharedPreferences8.getString("OT_ACTIVE_PROFILE_ID", "");
                    StringBuilder sb = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                    dVar5 = new com.onetrust.otpublishers.headless.Internal.profile.d(context2);
                    strP3 = dVar5.p(string5);
                    if (strP3 == null) {
                        strP3 = dVar5.o();
                    }
                    y.a(sb, strP3, context2, 0, sharedPreferences8);
                }
                if (!h.a) {
                    if (i8 != 0) {
                        sharedPreferences9 = hVar3;
                    } else {
                        sharedPreferences9 = sharedPreferences10;
                    }
                } else if (i8 != 0) {
                    sharedPreferences9 = hVar3;
                } else {
                    sharedPreferences9 = sharedPreferences10;
                }
                boolean z11 = sharedPreferences9.getBoolean("IS_IAB2_V2_TEMPLATE_FLAG", false);
                str10 = str9;
                str11 = "IAB2V2Flow";
                OTLogger.a(str11, 3, str10 + z11);
                m mVarB2 = m.b(z11);
                Context context4 = cVar.a;
                com.onetrust.otpublishers.headless.Internal.Preferences.b bVar2 = cVar.c;
                mVarB2.getClass();
                m.i(context4, jSONObjectH, bVar2);
            } else {
                str14 = "com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER";
            }
            str9 = "Is iab2V2TypeFlag = ";
            if (h.a) {
                i7 = 0;
                eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                i7 = 0;
                eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
            }
            if (a0.a(Boolean.FALSE, eVar7.b(), "OT_ENABLE_MULTI_PROFILE")) {
                hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences10, sharedPreferences10.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar4 = null;
                i8 = 1;
            } else {
                i8 = i7;
                aVar4 = null;
                hVar3 = null;
            }
            sharedPreferences8 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", i7);
            z7 = h.a;
            if (z7) {
                if (z7) {
                    eVar9 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", i7);
                } else {
                    eVar9 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", i7);
                }
                if (a0.a(Boolean.FALSE, eVar9.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string6 = sharedPreferences8.getString("OT_ACTIVE_PROFILE_ID", "");
                    aVar5 = aVar4;
                    StringBuilder sbA2 = u.a("activeprofileId = ", string6, 3, "OTCMP", "com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                    dVar6 = new com.onetrust.otpublishers.headless.Internal.profile.d(context2);
                    strP4 = dVar6.p(string6);
                    if (strP4 == null) {
                        strP4 = dVar6.o();
                    }
                    y.a(sbA2, strP4, context2, 0, sharedPreferences8);
                } else {
                    i7 = 0;
                }
                if (!h.a) {
                    if (i8 != 0) {
                        sharedPreferences9 = hVar3;
                    } else {
                        sharedPreferences9 = sharedPreferences10;
                    }
                } else if (i8 != 0) {
                    sharedPreferences9 = hVar3;
                } else {
                    sharedPreferences9 = sharedPreferences10;
                }
                boolean z12 = sharedPreferences9.getBoolean("IS_IAB2_V2_TEMPLATE_FLAG", false);
                str10 = str9;
                str11 = "IAB2V2Flow";
                OTLogger.a(str11, 3, str10 + z12);
                m mVarB3 = m.b(z12);
                Context context5 = cVar.a;
                com.onetrust.otpublishers.headless.Internal.Preferences.b bVar3 = cVar.c;
                mVarB3.getClass();
                m.i(context5, jSONObjectH, bVar3);
            } else {
                i8 = i8;
            }
            aVar5 = aVar4;
            if (h.a) {
                eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", i7);
            } else {
                eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", i7);
            }
            if (a0.a(Boolean.FALSE, eVar8.b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string7 = sharedPreferences8.getString("OT_ACTIVE_PROFILE_ID", "");
                StringBuilder sb2 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                dVar5 = new com.onetrust.otpublishers.headless.Internal.profile.d(context2);
                strP3 = dVar5.p(string7);
                if (strP3 == null) {
                    strP3 = dVar5.o();
                }
                y.a(sb2, strP3, context2, 0, sharedPreferences8);
            }
            if (!h.a) {
                if (i8 != 0) {
                    sharedPreferences9 = hVar3;
                } else {
                    sharedPreferences9 = sharedPreferences10;
                }
            } else if (i8 != 0) {
                sharedPreferences9 = hVar3;
            } else {
                sharedPreferences9 = sharedPreferences10;
            }
            boolean z13 = sharedPreferences9.getBoolean("IS_IAB2_V2_TEMPLATE_FLAG", false);
            str10 = str9;
            str11 = "IAB2V2Flow";
            OTLogger.a(str11, 3, str10 + z13);
            m mVarB4 = m.b(z13);
            Context context6 = cVar.a;
            com.onetrust.otpublishers.headless.Internal.Preferences.b bVar4 = cVar.c;
            mVarB4.getClass();
            m.i(context6, jSONObjectH, bVar4);
        }
        if (!zOptBoolean && PreferenceManager.getDefaultSharedPreferences(this.b).contains(OTGppKeys.IAB_GPP_HDR_GPP_STRING)) {
            this.c.a();
        }
        String str15 = str10;
        String str16 = str11;
        x.a("GPPStringHandler: Gpp enabled - ", zOptBoolean, 3, "OneTrust");
        this.a.b().edit().putBoolean("OT_GPP_IS_ENABLED", zOptBoolean).apply();
        String str17 = "IS_IAB2_V2_TEMPLATE_FLAG";
        OTLogger.a("OneTrust", 3, "GPPStringHandler: Gpp data - " + jSONObjectOptJSONObject);
        z.a(jSONObjectOptJSONObject, this.a.b().edit(), "OT_GPP_SERVER_DATA");
        String string8 = this.a.b().getString("OT_TEMPLATE_TYPE", "");
        if (com.onetrust.otpublishers.headless.Internal.d.v(string8)) {
            string8 = "";
        }
        boolean zH = k0.h(string8);
        boolean z14 = this.a.b().getBoolean("OT_COMPUTE_CCPA_REGION", false);
        boolean z15 = this.a.b().getBoolean("OT_GPP_IS_ENABLED", false);
        boolean zD = com.onetrust.otpublishers.headless.Internal.a.d(h());
        SharedPreferences defaultSharedPreferences4 = PreferenceManager.getDefaultSharedPreferences(this.b);
        String str18 = OTIABCCPAKeys.OT_IAB_US_PRIVACY_STRING;
        if (zD || !z15 || defaultSharedPreferences4.contains(OTGppKeys.IAB_GPP_HDR_GPP_STRING)) {
            z14 = z14;
            str12 = "com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER";
            str = "com.onetrust.otpublishers.headless.preference.OTT_USER_";
            sharedPreferences = defaultSharedPreferences4;
            str2 = OTIABCCPAKeys.OT_IAB_US_PRIVACY_STRING;
            z3 = false;
        } else {
            JSONObject jSONObjectH2 = h();
            if (zH) {
                this.c.h(jSONObjectH2);
            } else {
                c cVar2 = this.c;
                Iterator it = cVar2.b.keySet().iterator();
                while (it.hasNext()) {
                    it = it;
                    String str19 = (String) it.next();
                    if (!com.onetrust.otpublishers.headless.Internal.d.v(str19)) {
                        if (com.onetrust.otpublishers.headless.Internal.d.v(str19)) {
                            sharedPreferences7 = defaultSharedPreferences4;
                        } else {
                            sharedPreferences7 = defaultSharedPreferences4;
                            if (str19.startsWith("IABGPP_TCFEU2_")) {
                            }
                            defaultSharedPreferences4 = sharedPreferences7;
                        }
                        if (str19.equals(OTGppKeys.IAB_GPP_TCFEU2_STRING)) {
                            defaultSharedPreferences4 = sharedPreferences7;
                        } else {
                            Integer num2 = (Integer) cVar2.b.get(str19);
                            if (jSONObjectH2.has(str19)) {
                                str8 = str18;
                                Integer num3 = 10;
                                if (num3.equals(num2)) {
                                    cVar2.c.a.edit().putInt(str19, jSONObjectH2.optInt(str19)).apply();
                                }
                                if (jSONObjectH2.has(str19)) {
                                    num = 30;
                                    if (num.equals(num2)) {
                                        h0.a(cVar2.c.a, str19, jSONObjectH2.optString(str19));
                                    }
                                }
                                defaultSharedPreferences4 = sharedPreferences7;
                                str13 = str13;
                                str18 = str8;
                            } else {
                                str8 = str18;
                            }
                            if (jSONObjectH2.has(str19)) {
                                num = 30;
                                if (num.equals(num2)) {
                                    h0.a(cVar2.c.a, str19, jSONObjectH2.optString(str19));
                                }
                            }
                            defaultSharedPreferences4 = sharedPreferences7;
                            str13 = str13;
                            str18 = str8;
                        }
                    }
                }
            }
            String str20 = str18;
            str = str13;
            sharedPreferences = defaultSharedPreferences4;
            c cVar3 = this.c;
            cVar3.getClass();
            if (jSONObjectH2.optString(OTGppKeys.IAB_GPP_USP1_STRING).equals("1---")) {
                Context context7 = cVar3.a;
                PreferenceManager.getDefaultSharedPreferences(context7);
                str14 = str14;
                int i9 = 0;
                SharedPreferences sharedPreferences11 = context7.getSharedPreferences(str14, 0);
                boolean z16 = h.a;
                if (z16) {
                    if (a0.a(Boolean.FALSE, (z16 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context7, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context7, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string9 = sharedPreferences11.getString("OT_ACTIVE_PROFILE_ID", "");
                        StringBuilder sbA3 = u.a("activeprofileId = ", string9, 3, "OTCMP", "com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                        com.onetrust.otpublishers.headless.Internal.profile.d dVar7 = new com.onetrust.otpublishers.headless.Internal.profile.d(context7);
                        String strP5 = dVar7.p(string9);
                        if (strP5 == null) {
                            strP5 = dVar7.o();
                        }
                        y.a(sbA3, strP5, context7, 0, sharedPreferences11);
                    } else {
                        i9 = 0;
                    }
                    defaultSharedPreferences3 = PreferenceManager.getDefaultSharedPreferences(context7);
                    str2 = str20;
                    if (defaultSharedPreferences3.contains(str2)) {
                        defaultSharedPreferences3.edit().remove(str2).apply();
                    }
                } else {
                    str14 = str14;
                }
                if (a0.a(Boolean.FALSE, (h.a ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context7, ".OT_CMP_DEFAULT_USER", i9) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context7, "OTT_DEFAULT_USER", i9)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string10 = sharedPreferences11.getString("OT_ACTIVE_PROFILE_ID", "");
                    StringBuilder sb3 = new StringBuilder(str);
                    com.onetrust.otpublishers.headless.Internal.profile.d dVar8 = new com.onetrust.otpublishers.headless.Internal.profile.d(context7);
                    String strP6 = dVar8.p(string10);
                    if (strP6 == null) {
                        strP6 = dVar8.o();
                    }
                    y.a(sb3, strP6, context7, 0, sharedPreferences11);
                }
                defaultSharedPreferences3 = PreferenceManager.getDefaultSharedPreferences(context7);
                str2 = str20;
                if (defaultSharedPreferences3.contains(str2)) {
                    defaultSharedPreferences3.edit().remove(str2).apply();
                }
            } else {
                str2 = str20;
                if (jSONObjectH2.has(OTGppKeys.IAB_GPP_USP1_STRING)) {
                    h0.a(cVar3.c.a, OTGppKeys.IAB_GPP_USP1_STRING, jSONObjectH2.optString(OTGppKeys.IAB_GPP_USP1_STRING));
                }
            }
            if (jSONObjectH2.has(OTGppKeys.IAB_GPP_US_NAT_STRING)) {
                h0.a(cVar3.c.a, OTGppKeys.IAB_GPP_US_NAT_STRING, jSONObjectH2.optString(OTGppKeys.IAB_GPP_US_NAT_STRING));
            }
            if (jSONObjectH2.has(OTGppKeys.IAB_GPP_CALIFORNIA_STRING)) {
                h0.a(cVar3.c.a, OTGppKeys.IAB_GPP_CALIFORNIA_STRING, jSONObjectH2.optString(OTGppKeys.IAB_GPP_CALIFORNIA_STRING));
            }
            if (jSONObjectH2.has(OTGppKeys.IAB_GPP_USVA_STRING)) {
                h0.a(cVar3.c.a, OTGppKeys.IAB_GPP_USVA_STRING, jSONObjectH2.optString(OTGppKeys.IAB_GPP_USVA_STRING));
            }
            if (jSONObjectH2.has(OTGppKeys.IAB_GPP_USCO_STRING)) {
                h0.a(cVar3.c.a, OTGppKeys.IAB_GPP_USCO_STRING, jSONObjectH2.optString(OTGppKeys.IAB_GPP_USCO_STRING));
            }
            if (jSONObjectH2.has(OTGppKeys.IAB_GPP_USCT_STRING)) {
                h0.a(cVar3.c.a, OTGppKeys.IAB_GPP_USCT_STRING, jSONObjectH2.optString(OTGppKeys.IAB_GPP_USCT_STRING));
            }
            if (jSONObjectH2.has(OTGppKeys.IAB_GPP_USUT_STRING)) {
                h0.a(cVar3.c.a, OTGppKeys.IAB_GPP_USUT_STRING, jSONObjectH2.optString(OTGppKeys.IAB_GPP_USUT_STRING));
            }
            if (zH) {
                d();
            }
            z3 = true;
        }
        if (!z15 || z3) {
            str3 = str12;
            sharedPreferences2 = sharedPreferences;
            i = 1;
            str4 = str14;
            str5 = OTIABTCFKeys.IABTCF_TCSTRING;
            z3 = z3;
        } else {
            if (zH) {
                SharedPreferences sharedPreferences12 = sharedPreferences;
                if (!sharedPreferences12.contains(OTIABTCFKeys.IABTCF_TCSTRING) || sharedPreferences12.contains(OTGppKeys.IAB_GPP_TCFEU2_STRING)) {
                    dVar2 = this;
                    sharedPreferences2 = sharedPreferences12;
                    str17 = str17;
                    str6 = str16;
                    str4 = str14;
                    str7 = str15;
                    str3 = str12;
                    str5 = OTIABTCFKeys.IABTCF_TCSTRING;
                } else {
                    dVar2 = this;
                    Context context8 = dVar2.b;
                    str4 = str14;
                    str5 = OTIABTCFKeys.IABTCF_TCSTRING;
                    SharedPreferences sharedPreferences13 = context8.getSharedPreferences(str4, 0);
                    boolean z17 = h.a;
                    if (z17) {
                        if (a0.a(Boolean.FALSE, (z17 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context8, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context8, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                            String string11 = sharedPreferences13.getString("OT_ACTIVE_PROFILE_ID", "");
                            sharedPreferences2 = sharedPreferences12;
                            OTLogger.a("OTCMP", 3, "activeprofileId = " + string11);
                            hVar2 = null;
                            i5 = 0;
                            i6 = 1;
                            aVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context8, sharedPreferences13, string11);
                        }
                        sharedPreferences5 = context8.getSharedPreferences(str12, i5);
                        z6 = h.a;
                        if (z6) {
                            if (z6) {
                                eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context8, ".OT_CMP_DEFAULT_USER", i5);
                            } else {
                                eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context8, "OTT_DEFAULT_USER", i5);
                            }
                            if (a0.a(Boolean.FALSE, eVar6.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                String string12 = sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", "");
                                str3 = str12;
                                StringBuilder sbA4 = u.a("activeprofileId = ", string12, 3, "OTCMP", "com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                                dVar4 = new com.onetrust.otpublishers.headless.Internal.profile.d(context8);
                                strP2 = dVar4.p(string12);
                                if (strP2 == null) {
                                    strP2 = dVar4.o();
                                }
                                new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences5, n0.a(sbA4, strP2, context8, 0));
                            } else {
                                i5 = 0;
                            }
                            if (h.a || i6 == 0) {
                                str17 = str17;
                                if (i6 != 0) {
                                    sharedPreferences6 = hVar2;
                                } else {
                                    sharedPreferences6 = sharedPreferences13;
                                }
                            } else {
                                str17 = str17;
                                sharedPreferences6 = aVar3;
                            }
                            boolean z18 = sharedPreferences6.getBoolean(str17, false);
                            str7 = str15;
                            str6 = str16;
                            OTLogger.a(str6, 3, str7 + z18);
                            m mVarB5 = m.b(z18);
                            Context context9 = dVar2.b;
                            mVarB5.getClass();
                            m.o(context9);
                        } else {
                            sharedPreferences13 = sharedPreferences13;
                        }
                        str3 = str12;
                        if (h.a) {
                            eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context8, ".OT_CMP_DEFAULT_USER", i5);
                        } else {
                            eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context8, "OTT_DEFAULT_USER", i5);
                        }
                        if (a0.a(Boolean.FALSE, eVar5.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            String string13 = sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", "");
                            StringBuilder sb4 = new StringBuilder(str);
                            dVar3 = new com.onetrust.otpublishers.headless.Internal.profile.d(context8);
                            strP = dVar3.p(string13);
                            if (strP == null) {
                                strP = dVar3.o();
                            }
                            new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences5, n0.a(sb4, strP, context8, 0));
                        }
                        if (h.a) {
                            str17 = str17;
                            if (i6 != 0) {
                                sharedPreferences6 = hVar2;
                            } else {
                                sharedPreferences6 = sharedPreferences13;
                            }
                        } else {
                            str17 = str17;
                            if (i6 != 0) {
                                sharedPreferences6 = hVar2;
                            } else {
                                sharedPreferences6 = sharedPreferences13;
                            }
                        }
                        boolean z19 = sharedPreferences6.getBoolean(str17, false);
                        str7 = str15;
                        str6 = str16;
                        OTLogger.a(str6, 3, str7 + z19);
                        m mVarB6 = m.b(z19);
                        Context context10 = dVar2.b;
                        mVarB6.getClass();
                        m.o(context10);
                    } else {
                        str4 = str4;
                    }
                    sharedPreferences2 = sharedPreferences12;
                    if (h.a) {
                        i5 = 0;
                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context8, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        i5 = 0;
                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context8, "OTT_DEFAULT_USER", 0);
                    }
                    if (a0.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        hVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context8, sharedPreferences13, sharedPreferences13.getString("OT_ACTIVE_PROFILE_ID", ""));
                        i6 = 1;
                        aVar3 = null;
                    } else {
                        i6 = i5;
                        hVar2 = null;
                        aVar3 = null;
                    }
                    sharedPreferences5 = context8.getSharedPreferences(str12, i5);
                    z6 = h.a;
                    if (z6) {
                        if (z6) {
                            eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context8, ".OT_CMP_DEFAULT_USER", i5);
                        } else {
                            eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context8, "OTT_DEFAULT_USER", i5);
                        }
                        if (a0.a(Boolean.FALSE, eVar6.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            String string14 = sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", "");
                            str3 = str12;
                            StringBuilder sbA5 = u.a("activeprofileId = ", string14, 3, "OTCMP", "com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                            dVar4 = new com.onetrust.otpublishers.headless.Internal.profile.d(context8);
                            strP2 = dVar4.p(string14);
                            if (strP2 == null) {
                                strP2 = dVar4.o();
                            }
                            new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences5, n0.a(sbA5, strP2, context8, 0));
                        } else {
                            i5 = 0;
                        }
                        if (h.a) {
                            str17 = str17;
                            if (i6 != 0) {
                                sharedPreferences6 = hVar2;
                            } else {
                                sharedPreferences6 = sharedPreferences13;
                            }
                        } else {
                            str17 = str17;
                            if (i6 != 0) {
                                sharedPreferences6 = hVar2;
                            } else {
                                sharedPreferences6 = sharedPreferences13;
                            }
                        }
                        boolean z110 = sharedPreferences6.getBoolean(str17, false);
                        str7 = str15;
                        str6 = str16;
                        OTLogger.a(str6, 3, str7 + z110);
                        m mVarB7 = m.b(z110);
                        Context context11 = dVar2.b;
                        mVarB7.getClass();
                        m.o(context11);
                    } else {
                        sharedPreferences13 = sharedPreferences13;
                    }
                    str3 = str12;
                    if (h.a) {
                        eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context8, ".OT_CMP_DEFAULT_USER", i5);
                    } else {
                        eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context8, "OTT_DEFAULT_USER", i5);
                    }
                    if (a0.a(Boolean.FALSE, eVar5.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string15 = sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", "");
                        StringBuilder sb5 = new StringBuilder(str);
                        dVar3 = new com.onetrust.otpublishers.headless.Internal.profile.d(context8);
                        strP = dVar3.p(string15);
                        if (strP == null) {
                            strP = dVar3.o();
                        }
                        new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences5, n0.a(sb5, strP, context8, 0));
                    }
                    if (h.a) {
                        str17 = str17;
                        if (i6 != 0) {
                            sharedPreferences6 = hVar2;
                        } else {
                            sharedPreferences6 = sharedPreferences13;
                        }
                    } else {
                        str17 = str17;
                        if (i6 != 0) {
                            sharedPreferences6 = hVar2;
                        } else {
                            sharedPreferences6 = sharedPreferences13;
                        }
                    }
                    boolean z111 = sharedPreferences6.getBoolean(str17, false);
                    str7 = str15;
                    str6 = str16;
                    OTLogger.a(str6, 3, str7 + z111);
                    m mVarB8 = m.b(z111);
                    Context context12 = dVar2.b;
                    mVarB8.getClass();
                    m.o(context12);
                }
            } else {
                dVar2 = this;
                str6 = str16;
                str7 = str15;
                str3 = str12;
                sharedPreferences2 = sharedPreferences;
                str4 = str14;
                str5 = OTIABTCFKeys.IABTCF_TCSTRING;
                str17 = str17;
            }
            if (z14) {
                SharedPreferences sharedPreferences14 = sharedPreferences2;
                if (!sharedPreferences14.contains(str2) || sharedPreferences14.contains(OTGppKeys.IAB_GPP_USP1_STRING)) {
                    sharedPreferences2 = sharedPreferences14;
                } else {
                    Context context13 = dVar2.b;
                    str16 = str6;
                    SharedPreferences defaultSharedPreferences5 = PreferenceManager.getDefaultSharedPreferences(context13);
                    str17 = str17;
                    str15 = str7;
                    str4 = str4;
                    SharedPreferences sharedPreferences15 = context13.getSharedPreferences(str4, 0);
                    boolean z20 = h.a;
                    if (z20) {
                        if (a0.a(Boolean.FALSE, (z20 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context13, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context13, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                            String string16 = sharedPreferences15.getString("OT_ACTIVE_PROFILE_ID", "");
                            sharedPreferences2 = sharedPreferences14;
                            StringBuilder sbA6 = u.a("activeprofileId = ", string16, 3, "OTCMP", "com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                            com.onetrust.otpublishers.headless.Internal.profile.d dVar9 = new com.onetrust.otpublishers.headless.Internal.profile.d(context13);
                            String strP7 = dVar9.p(string16);
                            if (strP7 == null) {
                                strP7 = dVar9.o();
                            }
                            new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences15, n0.a(sbA6, strP7, context13, 0));
                        } else {
                            i4 = 0;
                        }
                        string = defaultSharedPreferences5.getString(str2, "");
                        if (string.equals("1---")) {
                            defaultSharedPreferences2 = PreferenceManager.getDefaultSharedPreferences(context13);
                            if (defaultSharedPreferences2.contains(str2)) {
                                defaultSharedPreferences2.edit().remove(str2).apply();
                            }
                        } else if (com.onetrust.otpublishers.headless.Internal.d.v(string)) {
                            if (string.equals("1---")) {
                                defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context13);
                                if (defaultSharedPreferences.contains(str2)) {
                                    defaultSharedPreferences.edit().remove(str2).apply();
                                }
                            } else {
                                SharedPreferences defaultSharedPreferences6 = PreferenceManager.getDefaultSharedPreferences(context13);
                                defaultSharedPreferences6.edit().putString(OTGppKeys.IAB_GPP_USP1_STRING, string).apply();
                                i = 1;
                                defaultSharedPreferences6.edit().putInt(OTGppKeys.IAB_GPP_USP1_VERSION, 1).apply();
                                defaultSharedPreferences6.edit().putString(OTGppKeys.IAB_GPP_USP1_NOTICE, String.valueOf(string.charAt(1))).apply();
                                defaultSharedPreferences6.edit().putString(OTGppKeys.IAB_GPP_USP1_OPT_OUT, String.valueOf(string.charAt(2))).apply();
                                h0.a(defaultSharedPreferences6, OTGppKeys.IAB_GPP_USP1_LSPA_COVERED, String.valueOf(string.charAt(3)));
                            }
                        }
                        i = 1;
                    } else {
                        str4 = str4;
                        i4 = 0;
                    }
                    sharedPreferences2 = sharedPreferences14;
                    if (a0.a(Boolean.FALSE, (h.a ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context13, ".OT_CMP_DEFAULT_USER", i4) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context13, "OTT_DEFAULT_USER", i4)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string17 = sharedPreferences15.getString("OT_ACTIVE_PROFILE_ID", "");
                        StringBuilder sb6 = new StringBuilder(str);
                        com.onetrust.otpublishers.headless.Internal.profile.d dVar10 = new com.onetrust.otpublishers.headless.Internal.profile.d(context13);
                        String strP8 = dVar10.p(string17);
                        if (strP8 == null) {
                            strP8 = dVar10.o();
                        }
                        new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences15, n0.a(sb6, strP8, context13, 0));
                    }
                    string = defaultSharedPreferences5.getString(str2, "");
                    if (string.equals("1---")) {
                        defaultSharedPreferences2 = PreferenceManager.getDefaultSharedPreferences(context13);
                        if (defaultSharedPreferences2.contains(str2)) {
                            defaultSharedPreferences2.edit().remove(str2).apply();
                        }
                    } else if (com.onetrust.otpublishers.headless.Internal.d.v(string)) {
                        if (string.equals("1---")) {
                            defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context13);
                            if (defaultSharedPreferences.contains(str2)) {
                                defaultSharedPreferences.edit().remove(str2).apply();
                            }
                        } else {
                            SharedPreferences defaultSharedPreferences7 = PreferenceManager.getDefaultSharedPreferences(context13);
                            defaultSharedPreferences7.edit().putString(OTGppKeys.IAB_GPP_USP1_STRING, string).apply();
                            i = 1;
                            defaultSharedPreferences7.edit().putInt(OTGppKeys.IAB_GPP_USP1_VERSION, 1).apply();
                            defaultSharedPreferences7.edit().putString(OTGppKeys.IAB_GPP_USP1_NOTICE, String.valueOf(string.charAt(1))).apply();
                            defaultSharedPreferences7.edit().putString(OTGppKeys.IAB_GPP_USP1_OPT_OUT, String.valueOf(string.charAt(2))).apply();
                            h0.a(defaultSharedPreferences7, OTGppKeys.IAB_GPP_USP1_LSPA_COVERED, String.valueOf(string.charAt(3)));
                        }
                    }
                    i = 1;
                }
                d();
            }
            str15 = str7;
            str16 = str6;
            i = 1;
            d();
        }
        if (z15 && zH && !z) {
            sharedPreferences3 = sharedPreferences2;
            dVar = this;
            if (sharedPreferences3.contains(str5)) {
                Context context14 = dVar.b;
                SharedPreferences sharedPreferences16 = context14.getSharedPreferences(str4, 0);
                boolean z21 = h.a;
                if (z21) {
                    if (a0.a(Boolean.FALSE, (z21 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context14, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context14, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string18 = sharedPreferences16.getString("OT_ACTIVE_PROFILE_ID", "");
                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string18);
                        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context14, sharedPreferences16, string18);
                        i3 = i;
                        aVar2 = aVar6;
                        hVar = null;
                        i2 = 0;
                    } else {
                        if (h.a) {
                            i2 = 0;
                            eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context14, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            i2 = 0;
                            eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context14, "OTT_DEFAULT_USER", 0);
                        }
                        if (a0.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context14, sharedPreferences16, sharedPreferences16.getString("OT_ACTIVE_PROFILE_ID", ""));
                            i3 = i;
                            aVar2 = null;
                        } else {
                            i3 = i2;
                            hVar = null;
                            aVar2 = null;
                        }
                    }
                } else {
                    if (h.a) {
                        i2 = 0;
                        eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context14, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        i2 = 0;
                        eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context14, "OTT_DEFAULT_USER", 0);
                    }
                    if (a0.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context14, sharedPreferences16, sharedPreferences16.getString("OT_ACTIVE_PROFILE_ID", ""));
                        i3 = i;
                        aVar2 = null;
                    } else {
                        i3 = i2;
                        hVar = null;
                        aVar2 = null;
                    }
                }
                SharedPreferences sharedPreferences17 = context14.getSharedPreferences(str3, i2);
                boolean z22 = h.a;
                if (z22) {
                    if (a0.a(Boolean.FALSE, (z22 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context14, ".OT_CMP_DEFAULT_USER", i2) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context14, "OTT_DEFAULT_USER", i2)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string19 = sharedPreferences17.getString("OT_ACTIVE_PROFILE_ID", "");
                        StringBuilder sbA7 = u.a("activeprofileId = ", string19, 3, "OTCMP", "com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                        com.onetrust.otpublishers.headless.Internal.profile.d dVar11 = new com.onetrust.otpublishers.headless.Internal.profile.d(context14);
                        String strP9 = dVar11.p(string19);
                        if (strP9 == null) {
                            strP9 = dVar11.o();
                        }
                        new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences17, n0.a(sbA7, strP9, context14, 0));
                    } else {
                        i2 = 0;
                    }
                    if (h.a || i3 == 0) {
                        if (i3 != 0) {
                            sharedPreferences4 = hVar;
                        } else {
                            sharedPreferences4 = sharedPreferences16;
                        }
                        boolean z23 = sharedPreferences4.getBoolean(str17, false);
                        OTLogger.a(str16, 3, str15 + z23);
                        m mVarB9 = m.b(z23);
                        Context context15 = dVar.b;
                        mVarB9.getClass();
                        m.o(context15);
                    } else {
                        sharedPreferences4 = aVar2;
                    }
                    boolean z24 = sharedPreferences4.getBoolean(str17, false);
                    OTLogger.a(str16, 3, str15 + z24);
                    m mVarB10 = m.b(z24);
                    Context context16 = dVar.b;
                    mVarB10.getClass();
                    m.o(context16);
                } else {
                    sharedPreferences16 = sharedPreferences16;
                }
                if (a0.a(Boolean.FALSE, (h.a ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context14, ".OT_CMP_DEFAULT_USER", i2) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context14, "OTT_DEFAULT_USER", i2)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string20 = sharedPreferences17.getString("OT_ACTIVE_PROFILE_ID", "");
                    StringBuilder sb7 = new StringBuilder(str);
                    com.onetrust.otpublishers.headless.Internal.profile.d dVar12 = new com.onetrust.otpublishers.headless.Internal.profile.d(context14);
                    String strP10 = dVar12.p(string20);
                    if (strP10 == null) {
                        strP10 = dVar12.o();
                    }
                    new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences17, n0.a(sb7, strP10, context14, 0));
                }
                if (h.a) {
                    if (i3 != 0) {
                        sharedPreferences4 = hVar;
                    } else {
                        sharedPreferences4 = sharedPreferences16;
                    }
                } else if (i3 != 0) {
                    sharedPreferences4 = hVar;
                } else {
                    sharedPreferences4 = sharedPreferences16;
                }
                boolean z25 = sharedPreferences4.getBoolean(str17, false);
                OTLogger.a(str16, 3, str15 + z25);
                m mVarB11 = m.b(z25);
                Context context17 = dVar.b;
                mVarB11.getClass();
                m.o(context17);
            }
            context = dVar.b;
            if (!z2 && z) {
                com.onetrust.otpublishers.headless.Internal.profile.a aVar7 = new com.onetrust.otpublishers.headless.Internal.profile.a(context);
                if (h.a) {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                try {
                    aVar7.d(eVar2.b().getString("OT_ACTIVE_PROFILE_ID", ""), true, true, false, false, false, true);
                } catch (Exception e) {
                    c0.a(e, new StringBuilder("Error on backupDataWithExceptionHandling,Error = "), 6, "OTSDKExceptions");
                }
            }
            if (zOptBoolean || z2 || !z) {
                return;
            }
            JSONObject jSONObjectH3 = dVar.h();
            c cVar4 = dVar.c;
            cVar4.getClass();
            try {
                cVar4.e(jSONObjectH3);
                Context context18 = cVar4.a;
                SharedPreferences sharedPreferences18 = context18.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                boolean z26 = h.a;
                if (z26) {
                    if (com.onetrust.otpublishers.headless.Internal.b.b((z26 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context18, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context18, "OTT_DEFAULT_USER", 0)).b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                        String string21 = sharedPreferences18.getString("OT_ACTIVE_PROFILE_ID", "");
                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string21);
                        aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context18, sharedPreferences18, string21);
                    } else {
                        if (h.a) {
                            z4 = false;
                            eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context18, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            z4 = false;
                            eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context18, "OTT_DEFAULT_USER", 0);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                            hVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context18, sharedPreferences18, sharedPreferences18.getString("OT_ACTIVE_PROFILE_ID", ""));
                            aVar = null;
                        } else {
                            z5 = z4;
                            aVar = null;
                        }
                    }
                    z5 = true;
                } else {
                    if (h.a) {
                        z4 = false;
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context18, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        z4 = false;
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context18, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                        hVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context18, sharedPreferences18, sharedPreferences18.getString("OT_ACTIVE_PROFILE_ID", ""));
                        aVar = null;
                        z5 = true;
                    } else {
                        z5 = z4;
                        aVar = null;
                    }
                }
                if (h.a && z5) {
                    sharedPreferences18 = aVar;
                } else if (z5) {
                    sharedPreferences18 = hVar4;
                }
                sharedPreferences18.edit().putString("OT_GPP_DATA_BACKUP", jSONObjectH3 == null ? jSONObjectH3.toString() : JSONObjectInstrumentation.toString(jSONObjectH3)).apply();
                cVar4.d();
                return;
            } catch (JSONException e2) {
                g0.a("GppDataStoragebackupAndClearDataFromGppKeys failed:", e2, 6, "OneTrust");
                return;
            }
        }
        dVar = this;
        sharedPreferences3 = sharedPreferences2;
        if (!z3 && z15 && zH && !z && sharedPreferences3.contains(OTGppKeys.IAB_GPP_TCFEU2_STRING)) {
            dVar.c.h(dVar.h());
        }
        context = dVar.b;
        if (!z2) {
            com.onetrust.otpublishers.headless.Internal.profile.a aVar8 = new com.onetrust.otpublishers.headless.Internal.profile.a(context);
            if (h.a) {
                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            }
            aVar8.d(eVar2.b().getString("OT_ACTIVE_PROFILE_ID", ""), true, true, false, false, false, true);
        }
        if (zOptBoolean) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0221  */
    /* JADX WARN: Code duplicated, block: B:102:0x0228  */
    /* JADX WARN: Code duplicated, block: B:105:0x023a  */
    /* JADX WARN: Code duplicated, block: B:106:0x0246  */
    /* JADX WARN: Code duplicated, block: B:111:0x0252 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:112:0x0254  */
    /* JADX WARN: Code duplicated, block: B:113:0x0256  */
    /* JADX WARN: Code duplicated, block: B:116:0x0261  */
    /* JADX WARN: Code duplicated, block: B:122:0x026b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:123:0x026d  */
    /* JADX WARN: Code duplicated, block: B:126:0x0275  */
    /* JADX WARN: Code duplicated, block: B:130:0x0280  */
    /* JADX WARN: Code duplicated, block: B:131:0x0282  */
    /* JADX WARN: Code duplicated, block: B:134:0x029c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:135:0x029e  */
    /* JADX WARN: Code duplicated, block: B:136:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:139:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:142:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:145:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:146:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:149:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:150:0x0308  */
    /* JADX WARN: Code duplicated, block: B:153:0x0310 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:155:0x0314 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:156:0x0316  */
    /* JADX WARN: Code duplicated, block: B:157:0x0318  */
    /* JADX WARN: Code duplicated, block: B:160:0x0323  */
    /* JADX WARN: Code duplicated, block: B:163:0x0328 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:166:0x032d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:167:0x032f  */
    /* JADX WARN: Code duplicated, block: B:170:0x0337  */
    /* JADX WARN: Code duplicated, block: B:173:0x0354 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:174:0x0356  */
    /* JADX WARN: Code duplicated, block: B:175:0x035c  */
    /* JADX WARN: Code duplicated, block: B:178:0x036d  */
    /* JADX WARN: Code duplicated, block: B:180:0x0390  */
    /* JADX WARN: Code duplicated, block: B:182:0x0396  */
    /* JADX WARN: Code duplicated, block: B:183:0x039d  */
    /* JADX WARN: Code duplicated, block: B:186:0x03af  */
    /* JADX WARN: Code duplicated, block: B:187:0x03bb  */
    /* JADX WARN: Code duplicated, block: B:190:0x03c3 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:192:0x03c7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:193:0x03c9  */
    /* JADX WARN: Code duplicated, block: B:194:0x03cb  */
    /* JADX WARN: Code duplicated, block: B:197:0x03d6  */
    /* JADX WARN: Code duplicated, block: B:200:0x03db A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:203:0x03e0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:204:0x03e2  */
    /* JADX WARN: Code duplicated, block: B:207:0x03ea  */
    /* JADX WARN: Code duplicated, block: B:210:0x0407 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:211:0x0409  */
    /* JADX WARN: Code duplicated, block: B:212:0x040f  */
    /* JADX WARN: Code duplicated, block: B:215:0x0420  */
    /* JADX WARN: Code duplicated, block: B:217:0x0443  */
    /* JADX WARN: Code duplicated, block: B:219:0x0449  */
    /* JADX WARN: Code duplicated, block: B:220:0x0450  */
    /* JADX WARN: Code duplicated, block: B:223:0x0462  */
    /* JADX WARN: Code duplicated, block: B:224:0x046e  */
    /* JADX WARN: Code duplicated, block: B:227:0x0476 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:229:0x047a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:230:0x047c  */
    /* JADX WARN: Code duplicated, block: B:231:0x047e  */
    /* JADX WARN: Code duplicated, block: B:234:0x0489  */
    /* JADX WARN: Code duplicated, block: B:237:0x048e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:240:0x0493 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:241:0x0495  */
    /* JADX WARN: Code duplicated, block: B:244:0x049d  */
    /* JADX WARN: Code duplicated, block: B:247:0x04ba A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:248:0x04bc  */
    /* JADX WARN: Code duplicated, block: B:249:0x04c2  */
    /* JADX WARN: Code duplicated, block: B:24:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:252:0x04d3  */
    /* JADX WARN: Code duplicated, block: B:253:0x04ef  */
    /* JADX WARN: Code duplicated, block: B:255:0x04f3  */
    /* JADX WARN: Code duplicated, block: B:256:0x04fa  */
    /* JADX WARN: Code duplicated, block: B:259:0x050c  */
    /* JADX WARN: Code duplicated, block: B:25:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:260:0x051c  */
    /* JADX WARN: Code duplicated, block: B:263:0x0524 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:265:0x0528 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:266:0x052a  */
    /* JADX WARN: Code duplicated, block: B:267:0x052d  */
    /* JADX WARN: Code duplicated, block: B:270:0x0538  */
    /* JADX WARN: Code duplicated, block: B:273:0x053d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:276:0x0542 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:277:0x0544  */
    /* JADX WARN: Code duplicated, block: B:280:0x054d  */
    /* JADX WARN: Code duplicated, block: B:286:0x054f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:28:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:29:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:72:0x01aa A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:73:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:74:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:77:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:83:0x01c3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:84:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:87:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:90:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:92:0x01e5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:93:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:94:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:97:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:99:0x021d  */
    /* JADX WARN: Instruction removed from duplicated block: B:139:0x02b9, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:178:0x036d, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:215:0x0420, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:252:0x04d3, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:97:0x01fe, please report this as an issue */
    public final String g(ArrayList<Integer> arrayList) {
        String str;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar;
        boolean z;
        SharedPreferences sharedPreferences;
        StringBuilder sb;
        String str2;
        String str3;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar2;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar2;
        boolean z2;
        SharedPreferences sharedPreferences2;
        String string;
        boolean z3;
        Context context;
        SharedPreferences sharedPreferences3;
        boolean z4;
        String str4;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar3;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar3;
        boolean z5;
        SharedPreferences sharedPreferences4;
        String string2;
        Context context2;
        String str5;
        SharedPreferences sharedPreferences5;
        boolean z6;
        String str6;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar3;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar4;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar4;
        boolean z7;
        SharedPreferences sharedPreferences6;
        String string3;
        Context context3;
        String str7;
        SharedPreferences sharedPreferences7;
        boolean z8;
        String str8;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar4;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar5;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar5;
        boolean z9;
        SharedPreferences sharedPreferences8;
        String string4;
        Context context4;
        SharedPreferences sharedPreferences9;
        boolean z10;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar5;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar6;
        SharedPreferences sharedPreferences10;
        String string5;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar6;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar7;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar8;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar9;
        Context context5;
        SharedPreferences sharedPreferences11;
        boolean z11;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar10;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar7;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar6;
        boolean z12;
        SharedPreferences sharedPreferences12;
        String string6;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar11;
        StringBuilder sb2 = new StringBuilder("");
        String string7 = this.a.b().getString("OT_TEMPLATE_TYPE", "");
        if (com.onetrust.otpublishers.headless.Internal.d.v(string7)) {
            string7 = "";
        }
        int i = 0;
        boolean z13 = this.a.b().getBoolean("OT_COMPUTE_CCPA_REGION", false);
        int i2 = 0;
        while (i2 < arrayList.size()) {
            String string8 = arrayList.get(i2).toString();
            if (string8.equals(String.valueOf(2)) && k0.h(string7)) {
                sb2.append(string8);
            }
            e(string8, 6, z13, sb2);
            Context context6 = this.b;
            String str9 = "com.onetrust.otpublishers.headless.preference";
            SharedPreferences sharedPreferences13 = context6.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), i);
            boolean z14 = h.a;
            String str10 = string7;
            boolean z15 = z13;
            int i3 = i2;
            com.onetrust.otpublishers.headless.Internal.Preferences.h hVar7 = null;
            boolean z16 = true;
            if (z14) {
                if (a0.a(Boolean.FALSE, (z14 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context6, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context6, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string9 = sharedPreferences13.getString("OT_ACTIVE_PROFILE_ID", "");
                    str = "activeprofileId = ";
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string9);
                    aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context6, sharedPreferences13, string9);
                    hVar = null;
                } else {
                    str = "activeprofileId = ";
                    if (h.a) {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context6, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context6, "OTT_DEFAULT_USER", 0);
                    }
                    if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context6, sharedPreferences13, sharedPreferences13.getString("OT_ACTIVE_PROFILE_ID", ""));
                        aVar = null;
                    } else {
                        aVar = null;
                        hVar = null;
                        z = false;
                    }
                }
                z = true;
            } else {
                str = "activeprofileId = ";
                if (h.a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context6, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context6, "OTT_DEFAULT_USER", 0);
                }
                if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context6, sharedPreferences13, sharedPreferences13.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                    z = true;
                } else {
                    aVar = null;
                    hVar = null;
                    z = false;
                }
            }
            if (h.a && z) {
                sharedPreferences = aVar;
            } else {
                sharedPreferences = z ? hVar : sharedPreferences13;
            }
            String string10 = sharedPreferences.getString("OT_TEMPLATE_TYPE", "");
            if (com.onetrust.otpublishers.headless.Internal.d.v(string10)) {
                string10 = "";
            }
            if (h.a && z) {
                sharedPreferences13 = aVar;
            } else if (z) {
                sharedPreferences13 = hVar;
            }
            boolean z17 = sharedPreferences13.getBoolean("OT_USE_GPP_USNATIONAL", false);
            String str11 = "USNATIONAL";
            if (z17) {
                string10 = "USNATIONAL";
            }
            e(string8, 7, "USNATIONAL".equalsIgnoreCase(string10), sb2);
            Context context7 = this.b;
            SharedPreferences sharedPreferences14 = context7.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
            boolean z18 = h.a;
            if (z18) {
                if (a0.a(Boolean.FALSE, (z18 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context7, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context7, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string11 = sharedPreferences14.getString("OT_ACTIVE_PROFILE_ID", "");
                    sb = sb2;
                    str2 = str;
                    str3 = string8;
                    OTLogger.a("OTCMP", 3, str2 + string11);
                    aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context7, sharedPreferences14, string11);
                    hVar2 = null;
                }
                z2 = true;
                if (!h.a && z2) {
                    sharedPreferences2 = aVar2;
                } else if (z2) {
                    sharedPreferences2 = hVar2;
                } else {
                    sharedPreferences2 = sharedPreferences14;
                }
                string = sharedPreferences2.getString("OT_TEMPLATE_TYPE", "");
                if (com.onetrust.otpublishers.headless.Internal.d.v(string)) {
                    string = "";
                }
                if (!h.a && z2) {
                    sharedPreferences14 = aVar2;
                } else if (z2) {
                    sharedPreferences14 = hVar2;
                }
                if (sharedPreferences14.getBoolean("OT_USE_GPP_USNATIONAL", false)) {
                    string = str11;
                }
                if ("CPRA".equalsIgnoreCase(string)) {
                    z3 = true;
                } else {
                    context5 = this.b;
                    sharedPreferences11 = context5.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
                    z11 = h.a;
                    if (z11) {
                        if (z11) {
                            eVar11 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context5, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar11 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context5, "OTT_DEFAULT_USER", 0);
                        }
                        if (a0.a(Boolean.FALSE, eVar11.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            String string12 = sharedPreferences11.getString("OT_ACTIVE_PROFILE_ID", "");
                            OTLogger.a("OTCMP", 3, str2 + string12);
                            aVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context5, sharedPreferences11, string12);
                            hVar6 = null;
                        } else {
                            if (h.a) {
                                eVar10 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context5, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar10 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context5, "OTT_DEFAULT_USER", 0);
                            }
                            if (a0.a(Boolean.FALSE, eVar10.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                hVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context5, sharedPreferences11, sharedPreferences11.getString("OT_ACTIVE_PROFILE_ID", ""));
                                aVar7 = null;
                            } else {
                                aVar7 = null;
                                hVar6 = null;
                                z12 = false;
                            }
                        }
                        z12 = true;
                    } else {
                        if (h.a) {
                            eVar10 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context5, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar10 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context5, "OTT_DEFAULT_USER", 0);
                        }
                        if (a0.a(Boolean.FALSE, eVar10.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            hVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context5, sharedPreferences11, sharedPreferences11.getString("OT_ACTIVE_PROFILE_ID", ""));
                            aVar7 = null;
                            z12 = true;
                        } else {
                            aVar7 = null;
                            hVar6 = null;
                            z12 = false;
                        }
                    }
                    if (!h.a && z12) {
                        sharedPreferences12 = aVar7;
                    } else if (z12) {
                        sharedPreferences12 = hVar6;
                    } else {
                        sharedPreferences12 = sharedPreferences11;
                    }
                    string6 = sharedPreferences12.getString("OT_TEMPLATE_TYPE", "");
                    if (com.onetrust.otpublishers.headless.Internal.d.v(string6)) {
                        string6 = "";
                    }
                    if (!h.a && z12) {
                        sharedPreferences11 = aVar7;
                    } else if (z12) {
                        sharedPreferences11 = hVar6;
                    }
                    if (sharedPreferences11.getBoolean("OT_USE_GPP_USNATIONAL", false)) {
                        string6 = str11;
                    }
                    if ("CCPA".equalsIgnoreCase(string6)) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                }
                String str12 = str3;
                StringBuilder sb3 = sb;
                e(str12, 8, z3, sb3);
                context = this.b;
                sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
                z4 = h.a;
                if (z4) {
                    if (z4) {
                        eVar9 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar9 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (a0.a(Boolean.FALSE, eVar9.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string13 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                        str4 = str2;
                        OTLogger.a("OTCMP", 3, str2 + string13);
                        aVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string13);
                        hVar3 = null;
                    }
                    z5 = true;
                    if (!h.a && z5) {
                        sharedPreferences4 = aVar3;
                    } else if (z5) {
                        sharedPreferences4 = hVar3;
                    } else {
                        sharedPreferences4 = sharedPreferences3;
                    }
                    string2 = sharedPreferences4.getString("OT_TEMPLATE_TYPE", "");
                    if (com.onetrust.otpublishers.headless.Internal.d.v(string2)) {
                        string2 = "";
                    }
                    if (!h.a && z5) {
                        sharedPreferences3 = aVar3;
                    } else if (z5) {
                        sharedPreferences3 = hVar3;
                    }
                    if (sharedPreferences3.getBoolean("OT_USE_GPP_USNATIONAL", false)) {
                        string2 = str11;
                    }
                    e(str12, 9, "CDPA".equalsIgnoreCase(string2), sb3);
                    context2 = this.b;
                    str5 = str9;
                    sharedPreferences5 = context2.getSharedPreferences(str5.concat("OTT_DEFAULT_USER"), 0);
                    z6 = h.a;
                    if (z6) {
                        if (z6) {
                            eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                        }
                        if (a0.a(Boolean.FALSE, eVar8.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            String string14 = sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", "");
                            str6 = str5;
                            OTLogger.a("OTCMP", 3, str4 + string14);
                            aVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences5, string14);
                            hVar4 = null;
                        } else {
                            str6 = str5;
                            if (h.a) {
                                eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                            }
                            if (a0.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                hVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences5, sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", ""));
                                aVar4 = null;
                            } else {
                                aVar4 = null;
                                hVar4 = null;
                                z7 = false;
                            }
                        }
                        z7 = true;
                    } else {
                        str6 = str5;
                        if (h.a) {
                            eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                        }
                        if (a0.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            hVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences5, sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", ""));
                            aVar4 = null;
                            z7 = true;
                        } else {
                            aVar4 = null;
                            hVar4 = null;
                            z7 = false;
                        }
                    }
                    if (!h.a && z7) {
                        sharedPreferences6 = aVar4;
                    } else if (z7) {
                        sharedPreferences6 = hVar4;
                    } else {
                        sharedPreferences6 = sharedPreferences5;
                    }
                    string3 = sharedPreferences6.getString("OT_TEMPLATE_TYPE", "");
                    if (com.onetrust.otpublishers.headless.Internal.d.v(string3)) {
                        string3 = "";
                    }
                    if (!h.a && z7) {
                        sharedPreferences5 = aVar4;
                    } else if (z7) {
                        sharedPreferences5 = hVar4;
                    }
                    if (sharedPreferences5.getBoolean("OT_USE_GPP_USNATIONAL", false)) {
                        string3 = str11;
                    }
                    e(str12, 10, "COLORADO".equalsIgnoreCase(string3), sb3);
                    context3 = this.b;
                    str7 = str6;
                    sharedPreferences7 = context3.getSharedPreferences(str7.concat("OTT_DEFAULT_USER"), 0);
                    z8 = h.a;
                    if (z8) {
                        if (z8) {
                            eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                        }
                        if (a0.a(Boolean.FALSE, eVar7.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            String string15 = sharedPreferences7.getString("OT_ACTIVE_PROFILE_ID", "");
                            str8 = str7;
                            OTLogger.a("OTCMP", 3, str4 + string15);
                            aVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context3, sharedPreferences7, string15);
                            hVar5 = null;
                        } else {
                            str8 = str7;
                            if (h.a) {
                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                            }
                            if (a0.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                hVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences7, sharedPreferences7.getString("OT_ACTIVE_PROFILE_ID", ""));
                                aVar5 = null;
                            } else {
                                aVar5 = null;
                                hVar5 = null;
                                z9 = false;
                            }
                        }
                        z9 = true;
                    } else {
                        str8 = str7;
                        if (h.a) {
                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                        }
                        if (a0.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            hVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences7, sharedPreferences7.getString("OT_ACTIVE_PROFILE_ID", ""));
                            aVar5 = null;
                            z9 = true;
                        } else {
                            aVar5 = null;
                            hVar5 = null;
                            z9 = false;
                        }
                    }
                    if (!h.a && z9) {
                        sharedPreferences8 = aVar5;
                    } else if (z9) {
                        sharedPreferences8 = hVar5;
                    } else {
                        sharedPreferences8 = sharedPreferences7;
                    }
                    string4 = sharedPreferences8.getString("OT_TEMPLATE_TYPE", "");
                    if (com.onetrust.otpublishers.headless.Internal.d.v(string4)) {
                        string4 = "";
                    }
                    if (!h.a && z9) {
                        sharedPreferences7 = aVar5;
                    } else if (z9) {
                        sharedPreferences7 = hVar5;
                    }
                    if (sharedPreferences7.getBoolean("OT_USE_GPP_USNATIONAL", false)) {
                        string4 = str11;
                    }
                    e(str12, 11, "UCPA".equalsIgnoreCase(string4), sb3);
                    context4 = this.b;
                    sharedPreferences9 = context4.getSharedPreferences(str8.concat("OTT_DEFAULT_USER"), 0);
                    z10 = h.a;
                    if (z10) {
                        if (z10) {
                            eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, "OTT_DEFAULT_USER", 0);
                        }
                        if (a0.a(Boolean.FALSE, eVar6.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            String string16 = sharedPreferences9.getString("OT_ACTIVE_PROFILE_ID", "");
                            OTLogger.a("OTCMP", 3, str4 + string16);
                            aVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context4, sharedPreferences9, string16);
                        } else {
                            if (h.a) {
                                eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, "OTT_DEFAULT_USER", 0);
                            }
                            if (a0.a(Boolean.FALSE, eVar5.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                hVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context4, sharedPreferences9, sharedPreferences9.getString("OT_ACTIVE_PROFILE_ID", ""));
                                aVar6 = null;
                            } else {
                                aVar6 = null;
                                z16 = false;
                            }
                        }
                    } else {
                        if (h.a) {
                            eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, "OTT_DEFAULT_USER", 0);
                        }
                        if (a0.a(Boolean.FALSE, eVar5.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            hVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context4, sharedPreferences9, sharedPreferences9.getString("OT_ACTIVE_PROFILE_ID", ""));
                            aVar6 = null;
                        } else {
                            aVar6 = null;
                            z16 = false;
                        }
                    }
                    if (!h.a && z16) {
                        sharedPreferences10 = aVar6;
                    } else if (z16) {
                        sharedPreferences10 = hVar7;
                    } else {
                        sharedPreferences10 = sharedPreferences9;
                    }
                    string5 = sharedPreferences10.getString("OT_TEMPLATE_TYPE", "");
                    if (com.onetrust.otpublishers.headless.Internal.d.v(string5)) {
                        string5 = "";
                    }
                    if (!h.a && z16) {
                        sharedPreferences9 = aVar6;
                    } else if (z16) {
                        sharedPreferences9 = hVar7;
                    }
                    if (sharedPreferences9.getBoolean("OT_USE_GPP_USNATIONAL", false)) {
                        string5 = str11;
                    }
                    e(str12, 12, "CTDPA".equalsIgnoreCase(string5), sb3);
                    i2 = i3 + 1;
                    sb2 = sb3;
                    i = 0;
                    string7 = str10;
                    z13 = z15;
                } else {
                    str9 = "com.onetrust.otpublishers.headless.preference";
                }
                str4 = str2;
                if (h.a) {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (a0.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar3 = null;
                    z5 = true;
                } else {
                    aVar3 = null;
                    hVar3 = null;
                    z5 = false;
                }
                if (!h.a) {
                    if (z5) {
                        sharedPreferences4 = hVar3;
                    } else {
                        sharedPreferences4 = sharedPreferences3;
                    }
                } else if (z5) {
                    sharedPreferences4 = hVar3;
                } else {
                    sharedPreferences4 = sharedPreferences3;
                }
                string2 = sharedPreferences4.getString("OT_TEMPLATE_TYPE", "");
                if (com.onetrust.otpublishers.headless.Internal.d.v(string2)) {
                    string2 = "";
                }
                if (!h.a) {
                    if (z5) {
                        sharedPreferences3 = hVar3;
                    }
                } else if (z5) {
                    sharedPreferences3 = hVar3;
                }
                if (sharedPreferences3.getBoolean("OT_USE_GPP_USNATIONAL", false)) {
                    string2 = str11;
                }
                e(str12, 9, "CDPA".equalsIgnoreCase(string2), sb3);
                context2 = this.b;
                str5 = str9;
                sharedPreferences5 = context2.getSharedPreferences(str5.concat("OTT_DEFAULT_USER"), 0);
                z6 = h.a;
                if (z6) {
                    str6 = str5;
                    if (h.a) {
                        eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                    }
                    if (a0.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        hVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences5, sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", ""));
                        aVar4 = null;
                        z7 = true;
                    } else {
                        aVar4 = null;
                        hVar4 = null;
                        z7 = false;
                    }
                } else {
                    if (z6) {
                        eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                    }
                    if (a0.a(Boolean.FALSE, eVar8.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string17 = sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", "");
                        str6 = str5;
                        OTLogger.a("OTCMP", 3, str4 + string17);
                        aVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences5, string17);
                        hVar4 = null;
                    } else {
                        str6 = str5;
                        if (h.a) {
                            eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                        }
                        if (a0.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            hVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences5, sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", ""));
                            aVar4 = null;
                        } else {
                            aVar4 = null;
                            hVar4 = null;
                            z7 = false;
                        }
                    }
                    z7 = true;
                }
                if (!h.a) {
                    if (z7) {
                        sharedPreferences6 = hVar4;
                    } else {
                        sharedPreferences6 = sharedPreferences5;
                    }
                } else if (z7) {
                    sharedPreferences6 = hVar4;
                } else {
                    sharedPreferences6 = sharedPreferences5;
                }
                string3 = sharedPreferences6.getString("OT_TEMPLATE_TYPE", "");
                if (com.onetrust.otpublishers.headless.Internal.d.v(string3)) {
                    string3 = "";
                }
                if (!h.a) {
                    if (z7) {
                        sharedPreferences5 = hVar4;
                    }
                } else if (z7) {
                    sharedPreferences5 = hVar4;
                }
                if (sharedPreferences5.getBoolean("OT_USE_GPP_USNATIONAL", false)) {
                    string3 = str11;
                }
                e(str12, 10, "COLORADO".equalsIgnoreCase(string3), sb3);
                context3 = this.b;
                str7 = str6;
                sharedPreferences7 = context3.getSharedPreferences(str7.concat("OTT_DEFAULT_USER"), 0);
                z8 = h.a;
                if (z8) {
                    str8 = str7;
                    if (h.a) {
                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                    }
                    if (a0.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        hVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences7, sharedPreferences7.getString("OT_ACTIVE_PROFILE_ID", ""));
                        aVar5 = null;
                        z9 = true;
                    } else {
                        aVar5 = null;
                        hVar5 = null;
                        z9 = false;
                    }
                } else {
                    if (z8) {
                        eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                    }
                    if (a0.a(Boolean.FALSE, eVar7.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string18 = sharedPreferences7.getString("OT_ACTIVE_PROFILE_ID", "");
                        str8 = str7;
                        OTLogger.a("OTCMP", 3, str4 + string18);
                        aVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context3, sharedPreferences7, string18);
                        hVar5 = null;
                    } else {
                        str8 = str7;
                        if (h.a) {
                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                        }
                        if (a0.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            hVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences7, sharedPreferences7.getString("OT_ACTIVE_PROFILE_ID", ""));
                            aVar5 = null;
                        } else {
                            aVar5 = null;
                            hVar5 = null;
                            z9 = false;
                        }
                    }
                    z9 = true;
                }
                if (!h.a) {
                    if (z9) {
                        sharedPreferences8 = hVar5;
                    } else {
                        sharedPreferences8 = sharedPreferences7;
                    }
                } else if (z9) {
                    sharedPreferences8 = hVar5;
                } else {
                    sharedPreferences8 = sharedPreferences7;
                }
                string4 = sharedPreferences8.getString("OT_TEMPLATE_TYPE", "");
                if (com.onetrust.otpublishers.headless.Internal.d.v(string4)) {
                    string4 = "";
                }
                if (!h.a) {
                    if (z9) {
                        sharedPreferences7 = hVar5;
                    }
                } else if (z9) {
                    sharedPreferences7 = hVar5;
                }
                if (sharedPreferences7.getBoolean("OT_USE_GPP_USNATIONAL", false)) {
                    string4 = str11;
                }
                e(str12, 11, "UCPA".equalsIgnoreCase(string4), sb3);
                context4 = this.b;
                sharedPreferences9 = context4.getSharedPreferences(str8.concat("OTT_DEFAULT_USER"), 0);
                z10 = h.a;
                if (z10) {
                    if (h.a) {
                        eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, "OTT_DEFAULT_USER", 0);
                    }
                    if (a0.a(Boolean.FALSE, eVar5.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        hVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context4, sharedPreferences9, sharedPreferences9.getString("OT_ACTIVE_PROFILE_ID", ""));
                        aVar6 = null;
                    } else {
                        aVar6 = null;
                        z16 = false;
                    }
                } else {
                    if (z10) {
                        eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, "OTT_DEFAULT_USER", 0);
                    }
                    if (a0.a(Boolean.FALSE, eVar6.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string19 = sharedPreferences9.getString("OT_ACTIVE_PROFILE_ID", "");
                        OTLogger.a("OTCMP", 3, str4 + string19);
                        aVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context4, sharedPreferences9, string19);
                    } else {
                        if (h.a) {
                            eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, "OTT_DEFAULT_USER", 0);
                        }
                        if (a0.a(Boolean.FALSE, eVar5.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            hVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context4, sharedPreferences9, sharedPreferences9.getString("OT_ACTIVE_PROFILE_ID", ""));
                            aVar6 = null;
                        } else {
                            aVar6 = null;
                            z16 = false;
                        }
                    }
                }
                if (!h.a) {
                    if (z16) {
                        sharedPreferences10 = hVar7;
                    } else {
                        sharedPreferences10 = sharedPreferences9;
                    }
                } else if (z16) {
                    sharedPreferences10 = hVar7;
                } else {
                    sharedPreferences10 = sharedPreferences9;
                }
                string5 = sharedPreferences10.getString("OT_TEMPLATE_TYPE", "");
                if (com.onetrust.otpublishers.headless.Internal.d.v(string5)) {
                    string5 = "";
                }
                if (!h.a) {
                    if (z16) {
                        sharedPreferences9 = hVar7;
                    }
                } else if (z16) {
                    sharedPreferences9 = hVar7;
                }
                if (sharedPreferences9.getBoolean("OT_USE_GPP_USNATIONAL", false)) {
                    string5 = str11;
                }
                e(str12, 12, "CTDPA".equalsIgnoreCase(string5), sb3);
                i2 = i3 + 1;
                sb2 = sb3;
                i = 0;
                string7 = str10;
                z13 = z15;
            } else {
                str11 = "USNATIONAL";
            }
            sb = sb2;
            str2 = str;
            str3 = string8;
            if (a0.a(Boolean.FALSE, (h.a ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context7, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context7, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                hVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context7, sharedPreferences14, sharedPreferences14.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar2 = null;
                z2 = true;
            } else {
                aVar2 = null;
                hVar2 = null;
                z2 = false;
            }
            if (!h.a) {
                if (z2) {
                    sharedPreferences2 = hVar2;
                } else {
                    sharedPreferences2 = sharedPreferences14;
                }
            } else if (z2) {
                sharedPreferences2 = hVar2;
            } else {
                sharedPreferences2 = sharedPreferences14;
            }
            string = sharedPreferences2.getString("OT_TEMPLATE_TYPE", "");
            if (com.onetrust.otpublishers.headless.Internal.d.v(string)) {
                string = "";
            }
            if (!h.a) {
                if (z2) {
                    sharedPreferences14 = hVar2;
                }
            } else if (z2) {
                sharedPreferences14 = hVar2;
            }
            if (sharedPreferences14.getBoolean("OT_USE_GPP_USNATIONAL", false)) {
                string = str11;
            }
            if ("CPRA".equalsIgnoreCase(string)) {
                context5 = this.b;
                sharedPreferences11 = context5.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
                z11 = h.a;
                if (z11) {
                    if (h.a) {
                        eVar10 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context5, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar10 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context5, "OTT_DEFAULT_USER", 0);
                    }
                    if (a0.a(Boolean.FALSE, eVar10.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        hVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context5, sharedPreferences11, sharedPreferences11.getString("OT_ACTIVE_PROFILE_ID", ""));
                        aVar7 = null;
                        z12 = true;
                    } else {
                        aVar7 = null;
                        hVar6 = null;
                        z12 = false;
                    }
                } else {
                    if (z11) {
                        eVar11 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context5, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar11 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context5, "OTT_DEFAULT_USER", 0);
                    }
                    if (a0.a(Boolean.FALSE, eVar11.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string110 = sharedPreferences11.getString("OT_ACTIVE_PROFILE_ID", "");
                        OTLogger.a("OTCMP", 3, str2 + string110);
                        aVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context5, sharedPreferences11, string110);
                        hVar6 = null;
                    } else {
                        if (h.a) {
                            eVar10 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context5, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar10 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context5, "OTT_DEFAULT_USER", 0);
                        }
                        if (a0.a(Boolean.FALSE, eVar10.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            hVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context5, sharedPreferences11, sharedPreferences11.getString("OT_ACTIVE_PROFILE_ID", ""));
                            aVar7 = null;
                        } else {
                            aVar7 = null;
                            hVar6 = null;
                            z12 = false;
                        }
                    }
                    z12 = true;
                }
                if (!h.a) {
                    if (z12) {
                        sharedPreferences12 = hVar6;
                    } else {
                        sharedPreferences12 = sharedPreferences11;
                    }
                } else if (z12) {
                    sharedPreferences12 = hVar6;
                } else {
                    sharedPreferences12 = sharedPreferences11;
                }
                string6 = sharedPreferences12.getString("OT_TEMPLATE_TYPE", "");
                if (com.onetrust.otpublishers.headless.Internal.d.v(string6)) {
                    string6 = "";
                }
                if (!h.a) {
                    if (z12) {
                        sharedPreferences11 = hVar6;
                    }
                } else if (z12) {
                    sharedPreferences11 = hVar6;
                }
                if (sharedPreferences11.getBoolean("OT_USE_GPP_USNATIONAL", false)) {
                    string6 = str11;
                }
                if ("CCPA".equalsIgnoreCase(string6)) {
                    z3 = true;
                } else {
                    z3 = false;
                }
            } else {
                z3 = true;
            }
            String str13 = str3;
            StringBuilder sb4 = sb;
            e(str13, 8, z3, sb4);
            context = this.b;
            sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
            z4 = h.a;
            if (z4) {
                if (z4) {
                    eVar9 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar9 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (a0.a(Boolean.FALSE, eVar9.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string111 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                    str4 = str2;
                    OTLogger.a("OTCMP", 3, str2 + string111);
                    aVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string111);
                    hVar3 = null;
                }
                z5 = true;
                if (!h.a) {
                    if (z5) {
                        sharedPreferences4 = hVar3;
                    } else {
                        sharedPreferences4 = sharedPreferences3;
                    }
                } else if (z5) {
                    sharedPreferences4 = hVar3;
                } else {
                    sharedPreferences4 = sharedPreferences3;
                }
                string2 = sharedPreferences4.getString("OT_TEMPLATE_TYPE", "");
                if (com.onetrust.otpublishers.headless.Internal.d.v(string2)) {
                    string2 = "";
                }
                if (!h.a) {
                    if (z5) {
                        sharedPreferences3 = hVar3;
                    }
                } else if (z5) {
                    sharedPreferences3 = hVar3;
                }
                if (sharedPreferences3.getBoolean("OT_USE_GPP_USNATIONAL", false)) {
                    string2 = str11;
                }
                e(str13, 9, "CDPA".equalsIgnoreCase(string2), sb4);
                context2 = this.b;
                str5 = str9;
                sharedPreferences5 = context2.getSharedPreferences(str5.concat("OTT_DEFAULT_USER"), 0);
                z6 = h.a;
                if (z6) {
                    str6 = str5;
                    if (h.a) {
                        eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                    }
                    if (a0.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        hVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences5, sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", ""));
                        aVar4 = null;
                        z7 = true;
                    } else {
                        aVar4 = null;
                        hVar4 = null;
                        z7 = false;
                    }
                } else {
                    if (z6) {
                        eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                    }
                    if (a0.a(Boolean.FALSE, eVar8.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string112 = sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", "");
                        str6 = str5;
                        OTLogger.a("OTCMP", 3, str4 + string112);
                        aVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences5, string112);
                        hVar4 = null;
                    } else {
                        str6 = str5;
                        if (h.a) {
                            eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                        }
                        if (a0.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            hVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences5, sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", ""));
                            aVar4 = null;
                        } else {
                            aVar4 = null;
                            hVar4 = null;
                            z7 = false;
                        }
                    }
                    z7 = true;
                }
                if (!h.a) {
                    if (z7) {
                        sharedPreferences6 = hVar4;
                    } else {
                        sharedPreferences6 = sharedPreferences5;
                    }
                } else if (z7) {
                    sharedPreferences6 = hVar4;
                } else {
                    sharedPreferences6 = sharedPreferences5;
                }
                string3 = sharedPreferences6.getString("OT_TEMPLATE_TYPE", "");
                if (com.onetrust.otpublishers.headless.Internal.d.v(string3)) {
                    string3 = "";
                }
                if (!h.a) {
                    if (z7) {
                        sharedPreferences5 = hVar4;
                    }
                } else if (z7) {
                    sharedPreferences5 = hVar4;
                }
                if (sharedPreferences5.getBoolean("OT_USE_GPP_USNATIONAL", false)) {
                    string3 = str11;
                }
                e(str13, 10, "COLORADO".equalsIgnoreCase(string3), sb4);
                context3 = this.b;
                str7 = str6;
                sharedPreferences7 = context3.getSharedPreferences(str7.concat("OTT_DEFAULT_USER"), 0);
                z8 = h.a;
                if (z8) {
                    str8 = str7;
                    if (h.a) {
                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                    }
                    if (a0.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        hVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences7, sharedPreferences7.getString("OT_ACTIVE_PROFILE_ID", ""));
                        aVar5 = null;
                        z9 = true;
                    } else {
                        aVar5 = null;
                        hVar5 = null;
                        z9 = false;
                    }
                } else {
                    if (z8) {
                        eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                    }
                    if (a0.a(Boolean.FALSE, eVar7.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string113 = sharedPreferences7.getString("OT_ACTIVE_PROFILE_ID", "");
                        str8 = str7;
                        OTLogger.a("OTCMP", 3, str4 + string113);
                        aVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context3, sharedPreferences7, string113);
                        hVar5 = null;
                    } else {
                        str8 = str7;
                        if (h.a) {
                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                        }
                        if (a0.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            hVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences7, sharedPreferences7.getString("OT_ACTIVE_PROFILE_ID", ""));
                            aVar5 = null;
                        } else {
                            aVar5 = null;
                            hVar5 = null;
                            z9 = false;
                        }
                    }
                    z9 = true;
                }
                if (!h.a) {
                    if (z9) {
                        sharedPreferences8 = hVar5;
                    } else {
                        sharedPreferences8 = sharedPreferences7;
                    }
                } else if (z9) {
                    sharedPreferences8 = hVar5;
                } else {
                    sharedPreferences8 = sharedPreferences7;
                }
                string4 = sharedPreferences8.getString("OT_TEMPLATE_TYPE", "");
                if (com.onetrust.otpublishers.headless.Internal.d.v(string4)) {
                    string4 = "";
                }
                if (!h.a) {
                    if (z9) {
                        sharedPreferences7 = hVar5;
                    }
                } else if (z9) {
                    sharedPreferences7 = hVar5;
                }
                if (sharedPreferences7.getBoolean("OT_USE_GPP_USNATIONAL", false)) {
                    string4 = str11;
                }
                e(str13, 11, "UCPA".equalsIgnoreCase(string4), sb4);
                context4 = this.b;
                sharedPreferences9 = context4.getSharedPreferences(str8.concat("OTT_DEFAULT_USER"), 0);
                z10 = h.a;
                if (z10) {
                    if (h.a) {
                        eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, "OTT_DEFAULT_USER", 0);
                    }
                    if (a0.a(Boolean.FALSE, eVar5.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        hVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context4, sharedPreferences9, sharedPreferences9.getString("OT_ACTIVE_PROFILE_ID", ""));
                        aVar6 = null;
                    } else {
                        aVar6 = null;
                        z16 = false;
                    }
                } else {
                    if (z10) {
                        eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, "OTT_DEFAULT_USER", 0);
                    }
                    if (a0.a(Boolean.FALSE, eVar6.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string114 = sharedPreferences9.getString("OT_ACTIVE_PROFILE_ID", "");
                        OTLogger.a("OTCMP", 3, str4 + string114);
                        aVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context4, sharedPreferences9, string114);
                    } else {
                        if (h.a) {
                            eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, "OTT_DEFAULT_USER", 0);
                        }
                        if (a0.a(Boolean.FALSE, eVar5.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            hVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context4, sharedPreferences9, sharedPreferences9.getString("OT_ACTIVE_PROFILE_ID", ""));
                            aVar6 = null;
                        } else {
                            aVar6 = null;
                            z16 = false;
                        }
                    }
                }
                if (!h.a) {
                    if (z16) {
                        sharedPreferences10 = hVar7;
                    } else {
                        sharedPreferences10 = sharedPreferences9;
                    }
                } else if (z16) {
                    sharedPreferences10 = hVar7;
                } else {
                    sharedPreferences10 = sharedPreferences9;
                }
                string5 = sharedPreferences10.getString("OT_TEMPLATE_TYPE", "");
                if (com.onetrust.otpublishers.headless.Internal.d.v(string5)) {
                    string5 = "";
                }
                if (!h.a) {
                    if (z16) {
                        sharedPreferences9 = hVar7;
                    }
                } else if (z16) {
                    sharedPreferences9 = hVar7;
                }
                if (sharedPreferences9.getBoolean("OT_USE_GPP_USNATIONAL", false)) {
                    string5 = str11;
                }
                e(str13, 12, "CTDPA".equalsIgnoreCase(string5), sb4);
                i2 = i3 + 1;
                sb2 = sb4;
                i = 0;
                string7 = str10;
                z13 = z15;
            } else {
                str9 = "com.onetrust.otpublishers.headless.preference";
            }
            str4 = str2;
            if (h.a) {
                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            }
            if (a0.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar3 = null;
                z5 = true;
            } else {
                aVar3 = null;
                hVar3 = null;
                z5 = false;
            }
            if (!h.a) {
                if (z5) {
                    sharedPreferences4 = hVar3;
                } else {
                    sharedPreferences4 = sharedPreferences3;
                }
            } else if (z5) {
                sharedPreferences4 = hVar3;
            } else {
                sharedPreferences4 = sharedPreferences3;
            }
            string2 = sharedPreferences4.getString("OT_TEMPLATE_TYPE", "");
            if (com.onetrust.otpublishers.headless.Internal.d.v(string2)) {
                string2 = "";
            }
            if (!h.a) {
                if (z5) {
                    sharedPreferences3 = hVar3;
                }
            } else if (z5) {
                sharedPreferences3 = hVar3;
            }
            if (sharedPreferences3.getBoolean("OT_USE_GPP_USNATIONAL", false)) {
                string2 = str11;
            }
            e(str13, 9, "CDPA".equalsIgnoreCase(string2), sb4);
            context2 = this.b;
            str5 = str9;
            sharedPreferences5 = context2.getSharedPreferences(str5.concat("OTT_DEFAULT_USER"), 0);
            z6 = h.a;
            if (z6) {
                str6 = str5;
                if (h.a) {
                    eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                }
                if (a0.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences5, sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar4 = null;
                    z7 = true;
                } else {
                    aVar4 = null;
                    hVar4 = null;
                    z7 = false;
                }
            } else {
                if (z6) {
                    eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                }
                if (a0.a(Boolean.FALSE, eVar8.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string115 = sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", "");
                    str6 = str5;
                    OTLogger.a("OTCMP", 3, str4 + string115);
                    aVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences5, string115);
                    hVar4 = null;
                } else {
                    str6 = str5;
                    if (h.a) {
                        eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                    }
                    if (a0.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        hVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences5, sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", ""));
                        aVar4 = null;
                    } else {
                        aVar4 = null;
                        hVar4 = null;
                        z7 = false;
                    }
                }
                z7 = true;
            }
            if (!h.a) {
                if (z7) {
                    sharedPreferences6 = hVar4;
                } else {
                    sharedPreferences6 = sharedPreferences5;
                }
            } else if (z7) {
                sharedPreferences6 = hVar4;
            } else {
                sharedPreferences6 = sharedPreferences5;
            }
            string3 = sharedPreferences6.getString("OT_TEMPLATE_TYPE", "");
            if (com.onetrust.otpublishers.headless.Internal.d.v(string3)) {
                string3 = "";
            }
            if (!h.a) {
                if (z7) {
                    sharedPreferences5 = hVar4;
                }
            } else if (z7) {
                sharedPreferences5 = hVar4;
            }
            if (sharedPreferences5.getBoolean("OT_USE_GPP_USNATIONAL", false)) {
                string3 = str11;
            }
            e(str13, 10, "COLORADO".equalsIgnoreCase(string3), sb4);
            context3 = this.b;
            str7 = str6;
            sharedPreferences7 = context3.getSharedPreferences(str7.concat("OTT_DEFAULT_USER"), 0);
            z8 = h.a;
            if (z8) {
                str8 = str7;
                if (h.a) {
                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                }
                if (a0.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences7, sharedPreferences7.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar5 = null;
                    z9 = true;
                } else {
                    aVar5 = null;
                    hVar5 = null;
                    z9 = false;
                }
            } else {
                if (z8) {
                    eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                }
                if (a0.a(Boolean.FALSE, eVar7.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string116 = sharedPreferences7.getString("OT_ACTIVE_PROFILE_ID", "");
                    str8 = str7;
                    OTLogger.a("OTCMP", 3, str4 + string116);
                    aVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context3, sharedPreferences7, string116);
                    hVar5 = null;
                } else {
                    str8 = str7;
                    if (h.a) {
                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                    }
                    if (a0.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        hVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences7, sharedPreferences7.getString("OT_ACTIVE_PROFILE_ID", ""));
                        aVar5 = null;
                    } else {
                        aVar5 = null;
                        hVar5 = null;
                        z9 = false;
                    }
                }
                z9 = true;
            }
            if (!h.a) {
                if (z9) {
                    sharedPreferences8 = hVar5;
                } else {
                    sharedPreferences8 = sharedPreferences7;
                }
            } else if (z9) {
                sharedPreferences8 = hVar5;
            } else {
                sharedPreferences8 = sharedPreferences7;
            }
            string4 = sharedPreferences8.getString("OT_TEMPLATE_TYPE", "");
            if (com.onetrust.otpublishers.headless.Internal.d.v(string4)) {
                string4 = "";
            }
            if (!h.a) {
                if (z9) {
                    sharedPreferences7 = hVar5;
                }
            } else if (z9) {
                sharedPreferences7 = hVar5;
            }
            if (sharedPreferences7.getBoolean("OT_USE_GPP_USNATIONAL", false)) {
                string4 = str11;
            }
            e(str13, 11, "UCPA".equalsIgnoreCase(string4), sb4);
            context4 = this.b;
            sharedPreferences9 = context4.getSharedPreferences(str8.concat("OTT_DEFAULT_USER"), 0);
            z10 = h.a;
            if (z10) {
                if (h.a) {
                    eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, "OTT_DEFAULT_USER", 0);
                }
                if (a0.a(Boolean.FALSE, eVar5.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context4, sharedPreferences9, sharedPreferences9.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar6 = null;
                } else {
                    aVar6 = null;
                    z16 = false;
                }
            } else {
                if (z10) {
                    eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, "OTT_DEFAULT_USER", 0);
                }
                if (a0.a(Boolean.FALSE, eVar6.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string117 = sharedPreferences9.getString("OT_ACTIVE_PROFILE_ID", "");
                    OTLogger.a("OTCMP", 3, str4 + string117);
                    aVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context4, sharedPreferences9, string117);
                } else {
                    if (h.a) {
                        eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, "OTT_DEFAULT_USER", 0);
                    }
                    if (a0.a(Boolean.FALSE, eVar5.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        hVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context4, sharedPreferences9, sharedPreferences9.getString("OT_ACTIVE_PROFILE_ID", ""));
                        aVar6 = null;
                    } else {
                        aVar6 = null;
                        z16 = false;
                    }
                }
            }
            if (!h.a) {
                if (z16) {
                    sharedPreferences10 = hVar7;
                } else {
                    sharedPreferences10 = sharedPreferences9;
                }
            } else if (z16) {
                sharedPreferences10 = hVar7;
            } else {
                sharedPreferences10 = sharedPreferences9;
            }
            string5 = sharedPreferences10.getString("OT_TEMPLATE_TYPE", "");
            if (com.onetrust.otpublishers.headless.Internal.d.v(string5)) {
                string5 = "";
            }
            if (!h.a) {
                if (z16) {
                    sharedPreferences9 = hVar7;
                }
            } else if (z16) {
                sharedPreferences9 = hVar7;
            }
            if (sharedPreferences9.getBoolean("OT_USE_GPP_USNATIONAL", false)) {
                string5 = str11;
            }
            e(str13, 12, "CTDPA".equalsIgnoreCase(string5), sb4);
            i2 = i3 + 1;
            sb2 = sb4;
            i = 0;
            string7 = str10;
            z13 = z15;
        }
        return sb2.toString();
    }

    public final JSONObject h() {
        String string = this.a.b().getString("OT_GPP_DATA_BACKUP", "");
        if (!com.onetrust.otpublishers.headless.Internal.d.v(string)) {
            try {
                return new JSONObject(string);
            } catch (JSONException e) {
                g0.a("getGppBackUpData: ", e, 6, "GPPStringHandler");
            }
        }
        return new JSONObject();
    }

    public final boolean i() {
        Context context = this.b;
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
        new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER");
        String string = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_USP1_STRING, "");
        if (com.onetrust.otpublishers.headless.Internal.d.v(string)) {
            string = defaultSharedPreferences.getString(OTIABCCPAKeys.OT_IAB_US_PRIVACY_STRING, "");
        }
        String str = com.onetrust.otpublishers.headless.Internal.d.v(string) ? "" : string;
        return (com.onetrust.otpublishers.headless.Internal.d.v(str) || str.equals("1---")) ? false : true;
    }
}
