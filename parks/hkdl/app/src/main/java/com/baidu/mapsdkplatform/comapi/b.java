package com.baidu.mapsdkplatform.comapi;

import android.app.Application;
import android.content.Context;
import com.baidu.lbsapi.auth.LBSAuthManager;
import com.baidu.mapapi.CommonInfo;
import com.baidu.mapapi.ISDKInitializerListener;
import com.baidu.mapapi.JNIInitializer;
import com.baidu.mapapi.OpenLogUtil;
import com.baidu.mapapi.RequestAuthResultListener;
import com.baidu.mapapi.common.EnvironmentUtilities;
import com.baidu.mapapi.common.SysOSUtil;
import com.baidu.mapsdkplatform.comapi.util.PermissionCheck;
import com.baidu.mapsdkplatform.comapi.util.g;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Instrumented
public class b {
    private static boolean a = false;
    private static CommonInfo b = null;
    private static boolean c = false;

    static class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SysOSUtil.updateCuid();
        }
    }

    public static void a(Context context, boolean z, String str, String str2, String str3, ISDKInitializerListener iSDKInitializerListener) {
        if (a) {
            return;
        }
        if (context == null) {
            throw new IllegalArgumentException("BDMapSDKException: context can not be null");
        }
        if (!(context instanceof Application)) {
            throw new RuntimeException("BDMapSDKException: context must be an ApplicationContext");
        }
        NativeLoader.setContext(context);
        NativeLoader.a(z, str);
        JNIInitializer.setContext((Application) context);
        com.baidu.platform.comapi.util.SysOSUtil.getInstance().init(new com.baidu.platform.comapi.util.l.b(), new com.baidu.platform.comapi.util.l.a());
        if (a(str2)) {
            EnvironmentUtilities.setSDCardPath(str2);
        }
        EnvironmentUtilities.initAppDirectory(context);
        com.baidu.mapsdkplatform.comapi.a.e().a(context);
        com.baidu.mapsdkplatform.comapi.a.e().g();
        if (OpenLogUtil.isNativeLogAnalysisEnable()) {
            com.baidu.mapsdkplatform.comapi.f.a.b.c().a(context);
        }
        a = true;
        if (iSDKInitializerListener != null) {
            iSDKInitializerListener.initializerFinish();
        }
    }

    public static void b(RequestAuthResultListener requestAuthResultListener) {
        PermissionCheck.removeRequestAuthResultListener(requestAuthResultListener);
    }

    public static boolean c() {
        return a;
    }

    public static void d() {
        g.a(false);
    }

    public static void e() {
        g.a(true);
    }

    public static boolean b() {
        return c;
    }

    public static void a(CommonInfo commonInfo) {
        b = commonInfo;
    }

    public static CommonInfo a() {
        return b;
    }

    public static void a(Context context, boolean z) {
        if (context != null) {
            if (context instanceof Application) {
                c = z;
                LBSAuthManager.getInstance(context).setPrivacyMode(z);
                PermissionCheck.setPrivacyMode(z);
                g.b(z);
                com.baidu.mapapi.a.a().submit(new a());
                return;
            }
            throw new RuntimeException("BDMapSDKException: context must be an ApplicationContext");
        }
        throw new IllegalArgumentException("BDMapSDKException: context can not be null");
    }

    public static void a(RequestAuthResultListener requestAuthResultListener) {
        PermissionCheck.addRequestAuthResultListener(requestAuthResultListener);
    }

    private static boolean a(String str) {
        if (str == null || str.isEmpty()) {
            return false;
        }
        try {
            File file = new File(str + "/check.0");
            if (file.exists()) {
                file.delete();
            }
            file.createNewFile();
            if (!file.exists()) {
                return true;
            }
            file.delete();
            return true;
        } catch (IOException e) {
            LogInstrumentation.e("SDKInitializer", "SDCard cache path invalid", e);
            throw new IllegalArgumentException("BDMapSDKException: Provided sdcard cache path invalid can not used.");
        }
    }
}
