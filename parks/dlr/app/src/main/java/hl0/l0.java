package hl0;

import android.annotation.SuppressLint;
import android.app.UiModeManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.hardware.display.DisplayManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.Display;
import com.google.android.gms.common.GoogleApiAvailability;
import com.huawei.hms.ads.identifier.AdvertisingIdClient;
import com.venuenext.vncoredata.utils.Utils;
import fl0.InstallReferrerResult;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.util.Collections;
import java.util.Iterator;
import java.util.Locale;
import java.util.UUID;
import kotlin.Pair;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
abstract class l0 {
    private String a = null;
    private int b = 0;

    class a implements Continuation<AdvertisingIdClient.Info> {
        final /* synthetic */ e a;

        a(e eVar) {
            this.a = eVar;
        }

        @Override // kotlin.coroutines.Continuation
        public CoroutineContext getContext() {
            return EmptyCoroutineContext.INSTANCE;
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // kotlin.coroutines.Continuation
        public void resumeWith(Object obj) {
            e eVar;
            if (obj != null) {
                try {
                    AdvertisingIdClient.Info info = (AdvertisingIdClient.Info) obj;
                    boolean zIsLimitAdTrackingEnabled = info.isLimitAdTrackingEnabled();
                    String id = !zIsLimitAdTrackingEnabled ? info.getId() : null;
                    l0.this.J(zIsLimitAdTrackingEnabled ? 1 : 0);
                    l0.this.I(id);
                } catch (Exception e) {
                    j.b("Error in continuation: " + e);
                    if (eVar != null) {
                        return;
                    } else {
                        return;
                    }
                } finally {
                    e eVar2 = this.a;
                    if (eVar2 != null) {
                        eVar2.a();
                    }
                }
            }
        }
    }

    class b implements Continuation<com.google.android.gms.ads.identifier.AdvertisingIdClient.Info> {
        final /* synthetic */ e a;

        b(e eVar) {
            this.a = eVar;
        }

        @Override // kotlin.coroutines.Continuation
        public CoroutineContext getContext() {
            return EmptyCoroutineContext.INSTANCE;
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // kotlin.coroutines.Continuation
        public void resumeWith(Object obj) {
            e eVar;
            if (obj != null) {
                try {
                    com.google.android.gms.ads.identifier.AdvertisingIdClient.Info info = (com.google.android.gms.ads.identifier.AdvertisingIdClient.Info) obj;
                    boolean zIsLimitAdTrackingEnabled = info.isLimitAdTrackingEnabled();
                    String id = !zIsLimitAdTrackingEnabled ? info.getId() : null;
                    l0.this.J(zIsLimitAdTrackingEnabled ? 1 : 0);
                    l0.this.I(id);
                } catch (Exception e) {
                    j.b("Error in continuation: " + e);
                    if (eVar != null) {
                        return;
                    } else {
                        return;
                    }
                } finally {
                    e eVar2 = this.a;
                    if (eVar2 != null) {
                        eVar2.a();
                    }
                }
            }
        }
    }

    class c implements Continuation<Pair<? extends Integer, ? extends String>> {
        final /* synthetic */ e a;

        c(e eVar) {
            this.a = eVar;
        }

        @Override // kotlin.coroutines.Continuation
        public CoroutineContext getContext() {
            return EmptyCoroutineContext.INSTANCE;
        }

        @Override // kotlin.coroutines.Continuation
        public void resumeWith(Object obj) {
            e eVar;
            if (obj != null) {
                try {
                    Pair pair = (Pair) obj;
                    l0.this.J(((Integer) pair.component1()).intValue());
                    if (((Integer) pair.component1()).intValue() == 0) {
                        l0.this.I((String) pair.component2());
                    } else {
                        l0.this.I((String) pair.component2());
                    }
                } catch (Exception e) {
                    j.b("Error in continuation: " + e);
                    if (eVar != null) {
                        return;
                    } else {
                        return;
                    }
                } finally {
                    eVar = this.a;
                    if (eVar != null) {
                        eVar.a();
                    }
                }
            }
        }
    }

    class d implements Continuation<InstallReferrerResult> {
        final /* synthetic */ Context a;
        final /* synthetic */ f b;

        d(Context context, f fVar) {
            this.a = context;
            this.b = fVar;
        }

        @Override // kotlin.coroutines.Continuation
        public CoroutineContext getContext() {
            return EmptyCoroutineContext.INSTANCE;
        }

        @Override // kotlin.coroutines.Continuation
        public void resumeWith(Object obj) {
            if (obj != null) {
                j.l("fetchInstallReferrer resumeWith got result: " + obj);
                InstallReferrerResult installReferrerResult = (InstallReferrerResult) obj;
                hl0.a.b(this.a, installReferrerResult.getInstallReferrer(), installReferrerResult.getReferrerClickTimestampSeconds(), installReferrerResult.getInstallBeginTimestampSeconds(), installReferrerResult.getAppStore(), Boolean.valueOf(installReferrerResult.getIsClickThrough()), installReferrerResult.getInstallBeginTimestampServerSeconds(), installReferrerResult.getReferrerClickTimestampServerSeconds());
            } else {
                j.l("fetchInstallReferrer resumeWith got null result");
            }
            f fVar = this.b;
            if (fVar != null) {
                fVar.a();
            }
        }
    }

    interface e {
        void a();
    }

    interface f {
        void a();
    }

    static class g {
        private String a;
        private boolean b;

        @SuppressLint({"HardwareIds"})
        g(Context context, boolean z) {
            this.b = !z;
            this.a = "bnc_no_value";
            String string = (context == null || z || !TextUtils.isEmpty(w.d().f().e())) ? null : Settings.Secure.getString(context.getContentResolver(), "android_id");
            if (string == null) {
                if (z) {
                    string = UUID.randomUUID().toString();
                } else {
                    String strO = y.D(context).O();
                    if (TextUtils.isEmpty(strO) || strO.equals("bnc_no_value")) {
                        strO = UUID.randomUUID().toString();
                        y.D(context).M0(strO);
                    }
                    string = strO;
                }
                this.b = false;
            }
            this.a = string;
        }

        String a() {
            return this.a;
        }

        boolean b() {
            return this.b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            g gVar = (g) obj;
            return this.a.equals(gVar.a) && this.b == gVar.b;
        }

        public int hashCode() {
            int i = ((this.b ? 1 : 0) + 1) * 31;
            String str = this.a;
            return i + (str == null ? 0 : str.hashCode());
        }
    }

    l0() {
    }

    static g A(Context context, boolean z) {
        return new g(context, z);
    }

    static boolean B(Context context) {
        return "wifi".equalsIgnoreCase(k(context));
    }

    static boolean C() {
        return w().equalsIgnoreCase("amazon");
    }

    static boolean D(Context context) {
        try {
            int i = GoogleApiAvailability.GOOGLE_PLAY_SERVICES_VERSION_CODE;
            Object objInvoke = GoogleApiAvailability.class.getDeclaredMethod("isGooglePlayServicesAvailable", Context.class).invoke(GoogleApiAvailability.class.getDeclaredMethod("getInstance", null).invoke(null, null), context);
            return (objInvoke instanceof Integer) && ((Integer) objInvoke).intValue() == 0;
        } catch (Exception e2) {
            j.b("Caught Exception isGooglePlayServicesAvailable: " + e2.getMessage());
            return false;
        }
    }

    static boolean E() {
        return w().equalsIgnoreCase("huawei");
    }

    static boolean F(Context context) {
        return E() && !D(context);
    }

    static boolean G(Context context) {
        if (context != null) {
            try {
                PackageManager packageManager = context.getPackageManager();
                Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(context.getPackageName());
                if (launchIntentForPackage == null) {
                    return false;
                }
                return !packageManager.queryIntentActivities(launchIntentForPackage, 65536).isEmpty();
            } catch (Exception e2) {
                j.b("Caught Exception, error obtaining PackageInfo " + e2.getMessage());
            }
        }
        return false;
    }

    private void H(Context context, e eVar) {
        j.l("Begin setFireAdId");
        el0.a.a(context, new c(eVar));
    }

    private void b(Context context, e eVar) {
        j.l("Begin fetchGoogleAdId");
        if (jl0.a.a("com.google.android.gms.ads.identifier.AdvertisingIdClient")) {
            el0.a.b(context, new b(eVar));
            return;
        }
        if (eVar != null) {
            eVar.a();
        }
        j.l("Play Store advertising service not found. If not expected, import com.google.android.gms.ads.identifier.AdvertisingIdClient into your gradle dependencies");
    }

    private void c(Context context, e eVar) {
        j.l("Begin fetchHuaweiAdId");
        if (jl0.a.a("com.huawei.hms.ads.identifier.AdvertisingIdClient")) {
            el0.a.c(context, new a(eVar));
            return;
        }
        if (eVar != null) {
            eVar.a();
        }
        j.l("Huawei advertising service not found. If not expected, import com.huawei.hms.ads.identifier.AdvertisingIdClient into your gradle dependencies");
    }

    static int f() {
        return Build.VERSION.SDK_INT;
    }

    static String g(Context context) {
        String strH = y.D(context).h();
        if (!TextUtils.isEmpty(strH) && !strH.equals("bnc_no_value")) {
            return strH;
        }
        String string = UUID.randomUUID().toString();
        y.D(context).m0(string);
        return string;
    }

    static String h(Context context) {
        String str;
        if (context != null) {
            try {
                str = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
            } catch (Exception e2) {
                j.b("Caught Exception, error obtaining AppVersion " + e2.getMessage());
                str = Utils.Str.EMPTY_STRING;
            }
        } else {
            str = Utils.Str.EMPTY_STRING;
        }
        return TextUtils.isEmpty(str) ? "bnc_no_value" : str;
    }

    static String i() {
        return System.getProperty("os.arch");
    }

    static String j(Context context) {
        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
        if (telephonyManager == null) {
            return null;
        }
        String networkOperatorName = telephonyManager.getNetworkOperatorName();
        if (TextUtils.isEmpty(networkOperatorName)) {
            return null;
        }
        return networkOperatorName;
    }

    static String k(Context context) {
        ConnectivityManager connectivityManager;
        NetworkInfo activeNetworkInfo;
        if (context == null || context.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") != 0 || (connectivityManager = (ConnectivityManager) context.getSystemService("connectivity")) == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null || !activeNetworkInfo.isConnected()) {
            return null;
        }
        return activeNetworkInfo.getType() == 1 ? "wifi" : "mobile";
    }

    static String l() {
        return Build.DISPLAY;
    }

    static long m(Context context) {
        if (context == null) {
            return 0L;
        }
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).firstInstallTime;
        } catch (Exception e2) {
            j.b("Caught Exception, error obtaining FirstInstallTime " + e2.getMessage());
            return 0L;
        }
    }

    static String n() {
        return Locale.getDefault().getCountry();
    }

    static String o() {
        return Locale.getDefault().getLanguage();
    }

    static long q(Context context) {
        if (context == null) {
            return 0L;
        }
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).lastUpdateTime;
        } catch (Exception e2) {
            j.b("Caught Exception, error obtaining LastUpdateTime " + e2.getMessage());
            return 0L;
        }
    }

    static String r() {
        String str = Utils.Str.EMPTY_STRING;
        try {
            Iterator it = Collections.list(NetworkInterface.getNetworkInterfaces()).iterator();
            while (it.hasNext()) {
                for (InetAddress inetAddress : Collections.list(((NetworkInterface) it.next()).getInetAddresses())) {
                    if (!inetAddress.isLoopbackAddress()) {
                        String hostAddress = inetAddress.getHostAddress();
                        if (hostAddress.indexOf(58) < 0) {
                            str = hostAddress;
                            break;
                        }
                    }
                }
            }
            return str;
        } catch (Exception e2) {
            j.b("Caught Exception SystemObserver getLocalIPAddress: " + e2.getMessage());
            return str;
        }
    }

    static String s() {
        return Locale.getDefault().getLanguage() + "_" + Locale.getDefault().getCountry();
    }

    static String t(Context context) {
        if (!C()) {
            return "Android";
        }
        if (context == null) {
            return x().contains("AFT") ? "AMAZON_FIRE_TV" : "AMAZON_FIRE";
        }
        return context.getPackageManager().hasSystemFeature("amazon.hardware.fire_tv") ? "AMAZON_FIRE_TV" : "AMAZON_FIRE";
    }

    static String u() {
        return Build.VERSION.RELEASE;
    }

    static String v(Context context) {
        if (context == null) {
            return Utils.Str.EMPTY_STRING;
        }
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).packageName;
        } catch (Exception e2) {
            j.b("Caught Exception, error obtaining PackageName " + e2.getMessage());
            return Utils.Str.EMPTY_STRING;
        }
    }

    static String w() {
        return Build.MANUFACTURER;
    }

    static String x() {
        return Build.MODEL;
    }

    static DisplayMetrics y(Context context) {
        DisplayManager displayManager;
        DisplayMetrics displayMetrics = new DisplayMetrics();
        Display display = null;
        if (context != null && (displayManager = (DisplayManager) context.getSystemService("display")) != null) {
            display = displayManager.getDisplay(0);
        }
        if (display != null) {
            display.getMetrics(displayMetrics);
        }
        return displayMetrics;
    }

    static String z(Context context) {
        UiModeManager uiModeManager;
        if (context != null) {
            try {
                uiModeManager = (UiModeManager) context.getSystemService("uimode");
            } catch (Exception e2) {
                j.b("Caught Exception SystemObserver getUIMode" + e2.getMessage());
            }
        } else {
            uiModeManager = null;
        }
        if (uiModeManager != null) {
            switch (uiModeManager.getCurrentModeType()) {
                case 1:
                    return "UI_MODE_TYPE_NORMAL";
                case 2:
                    return "UI_MODE_TYPE_DESK";
                case 3:
                    return "UI_MODE_TYPE_CAR";
                case 4:
                    return "UI_MODE_TYPE_TELEVISION";
                case 5:
                    return "UI_MODE_TYPE_APPLIANCE";
                case 6:
                    return "UI_MODE_TYPE_WATCH";
                default:
                    break;
            }
        }
        return "UI_MODE_TYPE_UNDEFINED";
    }

    void I(String str) {
        this.a = str;
    }

    void J(int i) {
        this.b = i;
    }

    public void a(Context context, e eVar) {
        if (C()) {
            H(context, eVar);
        } else if (F(context)) {
            c(context, eVar);
        } else {
            b(context, eVar);
        }
    }

    public void d(Context context, f fVar) {
        j.l("Begin fetchInstallReferrer");
        try {
            el0.c.c(context, new d(context, fVar));
        } catch (Exception e2) {
            j.b("Caught Exception SystemObserver fetchInstallReferrer " + e2.getMessage());
            if (fVar != null) {
                fVar.a();
            }
        }
    }

    String e() {
        return this.a;
    }

    int p() {
        return this.b;
    }
}
