package com.baidu.mshield.utility;

import android.content.ContentProviderClient;
import android.content.Context;
import android.content.pm.ProviderInfo;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class g {
    public static final String[] a = {"On7h9W1_KIkIa50wk9Fnl1friw1cdOsubmr_O-Hrgss=", "73Ry_SRX9WDHPoeAkGWfJbuntGR7RQ3rde1s6KyyCoo=", "iQirV45vitYDQfzxgr68ylBY1DWLBKje2Pl428sE27Q=", "czwe2zUrt14MfnaeH474T5prOCIik3agOnBud_KwFa0=", "JzLix2JtXzSSsVkQFD0Cnf37028Rco5rGb7_-t_C8Qk=", "lUApGLCwwTIqYrpC4ZaqkVItjc8DeoJ5fB_pxizrjnc=", "6PzPHS4JINi0q8yUj180JTMbpq1Q44DuQggknxVmVPA=", "fCbyLrInjq1BOByP4wH4mUGBidquiIKIy6zcJCBuKtk=", "qEeaB7chq_oSIUyWhq_EwETFQIu3w3myIFyGD80p_u8=", "UNzyljxPfmKANfePasqvdfmpLS4aJ1v0S1Aj2BGl75o=", "8aRmj9NoeaLTFLe54rCmNLYIZoWE7hrVdjvM3xBfHQ4=", "WtGvBTWjt2PyMX5rQclkgiNR3aDxFtoBNe1UnNpbL1I="};

    public static Bundle a(Context context, String str, Bundle bundle) {
        return a(context, str, bundle, "mshield");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Bundle a(Context context, String str, Bundle bundle, boolean z, String str2, boolean z2) {
        ProviderInfo[] providerInfoArr;
        Bundle bundle2;
        String str3;
        Bundle bundle3;
        Bundle bundle4 = null;
        try {
            try {
                providerInfoArr = context.getPackageManager().getPackageInfo(context.getPackageName(), 8).providers;
            } catch (Throwable th2) {
                a.a(th2);
                providerInfoArr = null;
            }
            if (providerInfoArr == null || providerInfoArr.length <= 0) {
                return null;
            }
            String[] strArr = a;
            int length = strArr.length;
            int i = 0;
            boolean z3 = false;
            while (i < length) {
                try {
                    str3 = new String(com.baidu.mshield.b.f.d.a(Base64.decode(strArr[i], 10), com.baidu.mshield.b.f.a.a(16)), "UTF-8");
                } catch (Throwable th3) {
                    a.a(th3);
                    str3 = bundle4;
                }
                if (TextUtils.isEmpty(str3)) {
                    bundle3 = bundle4;
                } else {
                    if ("mshield".equals(str3)) {
                        if (!z) {
                            return bundle4;
                        }
                        z3 = true;
                    }
                    StringBuilder sb = new StringBuilder("content://");
                    sb.append(context.getPackageName());
                    sb.append(".");
                    sb.append(str3);
                    sb.append(".ac.provider");
                    String string = sb.toString();
                    com.baidu.mshield.b.c.a.b("request targetUri=" + string);
                    int length2 = providerInfoArr.length;
                    int i2 = 0;
                    while (i2 < length2) {
                        String str4 = providerInfoArr[i2].authority;
                        com.baidu.mshield.b.c.a.b("request authority=" + str4);
                        if (string.contains(str4)) {
                            Bundle bundleA = a(context, str, bundle, Uri.parse(sb.toString()));
                            if (!z2) {
                                return bundleA;
                            }
                            boolean z4 = bundleA.getBoolean("handle_flag");
                            bundle2 = bundle4;
                            try {
                                String string2 = bundleA.getString("server_version");
                                if (z4 && a(string2, str2)) {
                                    return bundleA;
                                }
                            } catch (Throwable th4) {
                                th = th4;
                            }
                        } else {
                            bundle2 = bundle4;
                        }
                        i2++;
                        bundle4 = bundle2;
                    }
                    bundle3 = bundle4;
                    if (z3) {
                        return bundle3;
                    }
                }
                i++;
                bundle4 = bundle3;
            }
            return bundle4;
        } catch (Throwable th5) {
            th = th5;
            bundle2 = bundle4;
        }
        a.a(th);
        return bundle2;
    }

    public static Bundle a(Context context, String str, Bundle bundle, String str2) {
        try {
            context.getApplicationContext().getContentResolver();
            return a(context, str, bundle, Uri.parse("content://" + context.getPackageName() + "." + str2 + ".ac.provider"));
        } catch (Throwable th2) {
            a.a(th2);
            return null;
        }
    }

    public static Bundle a(Context context, String str, Bundle bundle, Uri uri) {
        ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient;
        try {
            try {
                contentProviderClientAcquireUnstableContentProviderClient = context.getApplicationContext().getContentResolver().acquireUnstableContentProviderClient(uri);
                try {
                    Bundle bundleCall = contentProviderClientAcquireUnstableContentProviderClient.call(str, null, bundle);
                    contentProviderClientAcquireUnstableContentProviderClient.close();
                    return bundleCall;
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        a.a(th);
                        return null;
                    } finally {
                        if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                            contentProviderClientAcquireUnstableContentProviderClient.close();
                        }
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                contentProviderClientAcquireUnstableContentProviderClient = null;
            }
        } catch (Throwable th4) {
            a.a(th4);
            return null;
        }
    }

    public static boolean a(String str, String str2) {
        try {
            if (str.equals(str2)) {
                return true;
            }
            String[] strArrSplit = str.split("\\.");
            String[] strArrSplit2 = str2.split("\\.");
            for (int i = 0; i < strArrSplit.length && i < strArrSplit2.length; i++) {
                int iIntValue = Integer.valueOf(strArrSplit[i]).intValue() - Integer.valueOf(strArrSplit2[i]).intValue();
                if (iIntValue != 0) {
                    return iIntValue > 0;
                }
            }
            if (strArrSplit.length > strArrSplit2.length) {
                return true;
            }
        } catch (Throwable unused) {
        }
        return false;
    }
}
