package com.baidu.mapsdkplatform.comapi.util;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import com.baidu.lbsapi.auth.LBSAuthManager;
import com.baidu.lbsapi.auth.LBSAuthManagerListener;
import com.baidu.mapapi.CommonInfo;
import com.baidu.mapapi.RequestAuthResultListener;
import com.baidu.mshield.x6.EngineImpl;
import com.baidu.platform.comapi.UIMsg;
import com.baidu.platform.comapi.bmsdk.animation.BmTrackAnimation;
import com.baidu.platform.comapi.license.LicenseCode;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.HashSet;
import java.util.Hashtable;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Instrumented
public class PermissionCheck {
    private static final String a = "PermissionCheck";
    private static Context b;
    private static String c;
    private static Hashtable<String, String> d;
    private static LBSAuthManager e;
    private static LBSAuthManagerListener f;
    private static d g;
    private static final Set<RequestAuthResultListener> h = new HashSet();
    private static final Object i = new Object();
    private static int j = UIMsg.MSG_MAP_PANO_ROUTE_DATA;
    public static int k = LicenseCode.CODE_LICENSE_SERVICE_NO_PERMISSION;
    public static int l = LicenseCode.CODE_LICENSE_SERVICE_LICENSE_SIGN_ERROR;
    public static int m = 252;
    public static int n = -11;
    public static int o = -10;

    @Instrumented
    private static class b implements LBSAuthManagerListener {
        private b() {
        }

        public void onAuthResult(int i, String str) {
            if (str == null) {
                LogInstrumentation.e(PermissionCheck.a, "The result is null");
                int iPermissionCheck = PermissionCheck.permissionCheck();
                LogInstrumentation.d(PermissionCheck.a, "onAuthResult try permissionCheck result is: " + iPermissionCheck);
                synchronized (PermissionCheck.i) {
                    try {
                        for (RequestAuthResultListener requestAuthResultListener : PermissionCheck.h) {
                            if (requestAuthResultListener != null) {
                                requestAuthResultListener.onAuthResult(2, RequestAuthResultListener.MESSAGE_AUTH_RESULT_NULL);
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return;
            }
            c cVar = new c();
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has("status")) {
                    cVar.a = jSONObject.optInt("status");
                }
                if (jSONObject.has("appid")) {
                    cVar.c = jSONObject.optString("appid");
                }
                if (jSONObject.has("uid")) {
                    cVar.b = jSONObject.optString("uid");
                }
                if (jSONObject.has("message")) {
                    cVar.d = jSONObject.optString("message");
                }
                if (jSONObject.has("token")) {
                    cVar.e = jSONObject.optString("token");
                }
                if (jSONObject.has("ak_permission")) {
                    cVar.f = jSONObject.optInt("ak_permission");
                }
                if (jSONObject.has("user_permission")) {
                    cVar.g = jSONObject.optInt("user_permission");
                }
                if (jSONObject.has("ap")) {
                    cVar.h = jSONObject.optLong("ap");
                }
                if (jSONObject.has(MapBundleKey.OfflineMapKey.OFFLINE_UPDATE)) {
                    cVar.i = jSONObject.optLong(MapBundleKey.OfflineMapKey.OFFLINE_UPDATE);
                }
            } catch (JSONException e) {
                e.printStackTrace();
            }
            int unused = PermissionCheck.j = cVar.a;
            if (PermissionCheck.g != null) {
                PermissionCheck.g.a(cVar);
            }
            synchronized (PermissionCheck.i) {
                try {
                    for (RequestAuthResultListener requestAuthResultListener2 : PermissionCheck.h) {
                        if (requestAuthResultListener2 != null) {
                            requestAuthResultListener2.onAuthResult(cVar.a, cVar.d);
                        }
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
    }

    public static class c {
        public int a = 0;
        public String b = "-1";
        public String c = "-1";
        public String d = "";
        public String e;
        public int f;
        public int g;
        public long h;
        public long i;

        public String toString() {
            return String.format("=============================================\n----------------- 鉴权错误信息 ------------\nsha1;package:%s\nkey:%s\nerrorcode: %d uid: %s appid %s msg: %s\n请仔细核查 SHA1、package与key申请信息是否对应，key是否删除，平台是否匹配\n=============================================\n", com.baidu.mapsdkplatform.comapi.util.a.a(PermissionCheck.b), PermissionCheck.c, Integer.valueOf(this.a), this.b, this.c, this.d);
        }
    }

    public interface d {
        void a(c cVar);
    }

    public static void addRequestAuthResultListener(RequestAuthResultListener requestAuthResultListener) {
        synchronized (i) {
            if (requestAuthResultListener != null) {
                try {
                    h.add(requestAuthResultListener);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public static void destory() {
        g = null;
        b = null;
        f = null;
    }

    public static String getApiKey() {
        return c;
    }

    public static int getPermissionResult() {
        return j;
    }

    public static void init(Context context) {
        ApplicationInfo applicationInfo;
        String string;
        b = context;
        try {
            applicationInfo = context.getPackageManager().getApplicationInfo(b.getPackageName(), BmTrackAnimation.TRACK_MOVE_FORWARD);
        } catch (PackageManager.NameNotFoundException e2) {
            e2.printStackTrace();
            applicationInfo = null;
        }
        if (applicationInfo != null && TextUtils.isEmpty(c)) {
            c = applicationInfo.metaData.getString("com.baidu.lbsapi.API_KEY");
        }
        if (d == null) {
            d = new Hashtable<>();
        }
        if (e == null) {
            e = LBSAuthManager.getInstance(b);
        }
        if (f == null) {
            f = new b();
        }
        try {
            string = context.getPackageManager().getPackageInfo(b.getPackageName(), 0).applicationInfo.loadLabel(b.getPackageManager()).toString();
        } catch (Exception e3) {
            e3.printStackTrace();
            string = "";
        }
        try {
            JSONObject jSONObject = new JSONObject(g.s());
            d.put("mb", jSONObject.optString("mb"));
            d.put("os", jSONObject.optString("os"));
            d.put("sv", jSONObject.optString("sv"));
            d.put("imt", "1");
            d.put("net", jSONObject.optString("net"));
            d.put("cpu", jSONObject.optString("cpu"));
            d.put("glr", jSONObject.optString("glr"));
            d.put("glv", jSONObject.optString("glv"));
            d.put("resid", jSONObject.optString("resid"));
            d.put("appid", "-1");
            d.put("ver", "1");
            d.put("screen", String.format("(%d,%d)", Integer.valueOf(jSONObject.optInt("screen_x")), Integer.valueOf(jSONObject.optInt("screen_y"))));
            d.put("dpi", String.format("(%d,%d)", Integer.valueOf(jSONObject.optInt("dpi_x")), Integer.valueOf(jSONObject.optInt("dpi_y"))));
            d.put("pcn", jSONObject.optString("pcn"));
            d.put(EngineImpl.KEY_CUID, jSONObject.optString(EngineImpl.KEY_CUID));
            d.put(MapBundleKey.OfflineMapKey.OFFLINE_CITYNAME, string);
        } catch (Exception unused) {
        }
    }

    public static synchronized int permissionCheck() {
        try {
            LBSAuthManager lBSAuthManager = e;
            if (lBSAuthManager != null && f != null && b != null) {
                lBSAuthManager.setKey(c);
                CommonInfo commonInfoA = com.baidu.mapsdkplatform.comapi.b.a();
                if (commonInfoA != null) {
                    String androidID = commonInfoA.getAndroidID();
                    if (!TextUtils.isEmpty(androidID)) {
                        e.setAndroidId(androidID);
                    }
                }
                int iAuthenticate = e.authenticate(false, "lbs_androidsdk", d, f);
                if (iAuthenticate != 0) {
                    LogInstrumentation.e(a, "permission check result is: " + iAuthenticate);
                }
                return iAuthenticate;
            }
            LogInstrumentation.e(a, "The authManager is: " + e + "; the authCallback is: " + f + "; the mContext is: " + b);
            return 0;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public static void removeRequestAuthResultListener(RequestAuthResultListener requestAuthResultListener) {
        synchronized (i) {
            if (requestAuthResultListener != null) {
                try {
                    h.remove(requestAuthResultListener);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public static void setApiKey(String str) {
        if (str == null || str.trim().length() <= 0) {
            return;
        }
        c = str;
    }

    public static void setPermissionCheckResultListener(d dVar) {
        g = dVar;
    }

    public static void setPrivacyMode(boolean z) {
        if (z) {
            permissionCheck();
        } else {
            g.u();
        }
    }
}
