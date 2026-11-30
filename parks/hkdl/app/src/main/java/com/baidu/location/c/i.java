package com.baidu.location.c;

import android.content.Context;
import android.net.wifi.WifiInfo;
import android.telephony.CellInfo;
import android.telephony.TelephonyManager;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class i {
    private static boolean a = false;
    private static g b;
    private boolean c = true;
    private boolean d = true;
    private boolean e = false;

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[b.values().length];
            a = iArr;
            try {
                iArr[b.ONLY_CELL_MODE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[b.ONLY_WIFI_MODE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[b.GET_ALL_DATA.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public enum b {
        ONLY_CELL_MODE,
        ONLY_WIFI_MODE,
        GET_ALL_DATA
    }

    public static g i() {
        return b;
    }

    public com.baidu.location.c.b a(com.baidu.location.c.b bVar, TelephonyManager telephonyManager) {
        return com.baidu.location.c.a.a.a().b(bVar, telephonyManager);
    }

    public HashSet<String> b(com.baidu.location.c.b bVar) {
        return com.baidu.location.c.a.a.a().c(bVar);
    }

    public long c() {
        return com.baidu.location.c.a.b.a().c();
    }

    public List<CellInfo> d() {
        return com.baidu.location.c.a.a.a().d();
    }

    public com.baidu.location.c.b e(int i) {
        if (this.e && this.c) {
            return com.baidu.location.c.a.a.a().d(i);
        }
        return null;
    }

    public m f(int i) {
        if (this.e && this.d) {
            return com.baidu.location.c.a.b.a().a(i);
        }
        return null;
    }

    public WifiInfo g() {
        return com.baidu.location.c.a.b.a().f();
    }

    public m h() {
        return com.baidu.location.c.a.b.a().d();
    }

    public String a(int i, boolean z, m mVar, int i2) {
        return com.baidu.location.c.a.b.a().a(i, z, mVar, i2);
    }

    public void b() {
        if (this.c) {
            com.baidu.location.c.a.a.a().b();
        }
        if (this.d) {
            com.baidu.location.c.a.b.a().b();
        }
        this.e = false;
    }

    public String c(com.baidu.location.c.b bVar) {
        return com.baidu.location.c.a.a.a().b(bVar);
    }

    public void d(int i) {
        com.baidu.location.c.a.a.a().b(Math.max(i, 29));
    }

    public boolean e() {
        return com.baidu.location.c.a.a.a().c();
    }

    public String f() {
        return com.baidu.location.c.a.b.a().e();
    }

    public String a(WifiInfo wifiInfo, String str) {
        return com.baidu.location.c.a.b.a().a(wifiInfo, str);
    }

    public void b(int i) {
        com.baidu.location.c.a.a.a().c(i);
    }

    public void c(int i) {
        if (i >= 0) {
            com.baidu.location.c.a.b.a().a(i);
        }
    }

    public String a(com.baidu.location.c.b bVar) {
        return com.baidu.location.c.a.a.a().a(bVar);
    }

    public void b(boolean z) {
        com.baidu.location.c.a.a.a().b(z);
    }

    public String a(m mVar, int i, String str, boolean z, int i2) {
        return com.baidu.location.c.a.b.a().a(mVar, i, str, z, i2);
    }

    public void a(int i) {
        if (i >= 0) {
            com.baidu.location.c.a.a.a().a(i);
        }
    }

    public void a(Context context, List<String> list) {
        if (this.c) {
            com.baidu.location.c.a.a.a().a(context);
        }
        if (this.d) {
            com.baidu.location.c.a.b.a().a(context, list);
        }
        this.e = true;
    }

    public void a(g gVar) {
        b = gVar;
    }

    public void a(b bVar) {
        int i = a.a[bVar.ordinal()];
        if (i == 1) {
            this.c = true;
            this.d = false;
            return;
        }
        if (i == 2) {
            this.c = false;
            this.d = true;
        } else if (i == 3) {
            this.c = true;
            this.d = true;
        } else {
            throw new IllegalArgumentException("Illegal this mode : " + bVar);
        }
    }

    public void a(boolean z) {
        com.baidu.location.c.a.a.a().a(z);
    }

    public static boolean a() {
        return a;
    }

    public boolean a(com.baidu.location.c.b bVar, com.baidu.location.c.b bVar2) {
        return com.baidu.location.c.a.a.a().a(bVar, bVar2);
    }
}
