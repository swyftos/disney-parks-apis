package com.baidu.mapsdkplatform.comapi;

import android.content.Context;
import android.content.IntentFilter;
import com.baidu.mapapi.JNIInitializer;
import com.baidu.mapapi.VersionInfo;
import com.baidu.mapapi.common.BaiduMapSDKException;
import com.baidu.mapsdkplatform.comapi.util.PermissionCheck;
import com.baidu.mapsdkplatform.comapi.util.SysUpdateObservable;
import com.baidu.mapsdkplatform.comapi.util.g;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Instrumented
public class a implements PermissionCheck.d {
    private static a a;
    private Context b;
    private d c;
    private int d;
    private CopyOnWriteArrayList<c> e = new CopyOnWriteArrayList<>();

    static {
        NativeLoader.getInstance().loadLibrary(VersionInfo.getKitName());
        com.baidu.mapsdkplatform.comjni.tools.a.a();
    }

    private a() {
    }

    public static a e() {
        if (a == null) {
            a = new a();
        }
        return a;
    }

    public void a(c cVar) {
        if (cVar != null) {
            this.e.remove(cVar);
        }
    }

    public void b(c cVar) {
        if (cVar != null) {
            this.e.add(cVar);
        }
    }

    public void c() {
        int i = this.d - 1;
        this.d = i;
        if (i == 0) {
            b();
            Iterator<c> it = this.e.iterator();
            while (it.hasNext()) {
                this.e.remove(it.next());
            }
            g.v();
        }
    }

    public Context d() {
        if (this.b == null) {
            this.b = JNIInitializer.getCachedContext();
        }
        return this.b;
    }

    public void f() {
        if (this.d == 0) {
            if (this.b == null) {
                Context cachedContext = JNIInitializer.getCachedContext();
                this.b = cachedContext;
                if (cachedContext == null) {
                    LogInstrumentation.e("BDMapSDK", "BDMapSDKException: you have not supplyed the global app context info from SDKInitializer.initialize(Context) function.");
                    return;
                }
            }
            this.c = new d();
            a();
            SysUpdateObservable.getInstance().updateNetworkInfo(this.b);
        }
        this.d++;
    }

    public boolean g() {
        if (this.b == null) {
            Context cachedContext = JNIInitializer.getCachedContext();
            this.b = cachedContext;
            if (cachedContext == null) {
                LogInstrumentation.e("BDMapSDK", "BDMapSDKException: you have not supplyed the global app context info from SDKInitializer.initialize(Context) function.");
                return false;
            }
        }
        g.e(this.b);
        if (b.b()) {
            PermissionCheck.setPrivacyMode(true);
        } else {
            PermissionCheck.setPrivacyMode(false);
        }
        g.b(this.b);
        com.baidu.mapsdkplatform.comapi.util.d.b().a(this.b);
        g.w();
        PermissionCheck.init(this.b);
        PermissionCheck.setPermissionCheckResultListener(this);
        PermissionCheck.permissionCheck();
        if (b.b()) {
            return true;
        }
        throw new BaiduMapSDKException("not agree privacyMode, please invoke SDKInitializer.setAgreePrivacy(Context, boolean) function");
    }

    private void b() {
        Context context;
        d dVar = this.c;
        if (dVar == null || (context = this.b) == null) {
            return;
        }
        context.unregisterReceiver(dVar);
    }

    public void a(Context context) {
        this.b = context;
    }

    private void a() {
        d dVar;
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        intentFilter.addAction("android.net.wifi.WIFI_STATE_CHANGED");
        Context context = this.b;
        if (context == null || (dVar = this.c) == null) {
            return;
        }
        context.registerReceiver(dVar, intentFilter);
    }

    @Override // com.baidu.mapsdkplatform.comapi.util.PermissionCheck.d
    public void a(PermissionCheck.c cVar) {
        if (cVar == null) {
            return;
        }
        if (cVar.a == 0) {
            g.F = cVar.e;
            for (c cVar2 : this.e) {
                if (cVar2 != null) {
                    cVar2.a(g.F);
                }
            }
            g.a(cVar.b, cVar.c);
        } else {
            LogInstrumentation.e("baidumapsdk", "Authentication Error\n" + cVar.toString());
        }
        int i = cVar.a;
        if (i == PermissionCheck.l || i == PermissionCheck.k || i == PermissionCheck.m || i == PermissionCheck.n || i == PermissionCheck.o) {
            return;
        }
        com.baidu.mapsdkplatform.comapi.util.d.b().c(cVar.f);
        com.baidu.mapsdkplatform.comapi.util.d.b().d(cVar.g);
    }
}
