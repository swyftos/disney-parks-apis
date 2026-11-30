package com.baidu.mapsdkplatform.comapi.util;

import android.content.Context;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class d {
    private static final ExecutorService a = Executors.newSingleThreadExecutor();
    private static int b = -1;
    private static int c = -1;
    private final List<com.baidu.mapsdkplatform.comapi.util.c> d;
    private int e;
    private int f;
    private Context g;

    class a implements Runnable {
        final /* synthetic */ String a;

        a(String str) {
            this.a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            int unused = d.b = d.this.g.getSharedPreferences("ad_auth", 0).getInt(this.a, 0);
        }
    }

    class b implements Runnable {
        final /* synthetic */ String a;

        b(String str) {
            this.a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            int unused = d.c = d.this.g.getSharedPreferences("ad_auth", 0).getInt(this.a, 0);
        }
    }

    class c implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ int b;

        c(String str, int i) {
            this.a = str;
            this.b = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            d.this.g.getSharedPreferences("ad_auth", 0).edit().putInt(this.a, this.b).apply();
        }
    }

    /* JADX INFO: renamed from: com.baidu.mapsdkplatform.comapi.util.d$d, reason: collision with other inner class name */
    class RunnableC0105d implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ int b;

        RunnableC0105d(String str, int i) {
            this.a = str;
            this.b = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            d.this.g.getSharedPreferences("ad_auth", 0).edit().putInt(this.a, this.b).apply();
        }
    }

    private static class e {
        private static final d a = new d(null);
    }

    /* synthetic */ d(a aVar) {
        this();
    }

    private void k() {
        synchronized (this.d) {
            for (int i = 0; i < this.d.size(); i++) {
                try {
                    this.d.get(i).onAdvPermissionUpdate(this.e);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public void c(int i) {
        if (i == -1 && (i = a("ad_key")) == -101) {
            return;
        }
        this.e = i;
        a("ad_key", i);
        k();
    }

    public void d(int i) {
        if (i == -1 && (i = b("ad_key_user")) == -101) {
            return;
        }
        this.f = i;
        b("ad_key_user", i);
    }

    public boolean e() {
        int i = this.e;
        return i >= 0 && (i & 134217728) == 134217728;
    }

    public boolean f() {
        int i = this.e;
        return i >= 0 && (i & 65536) == 65536;
    }

    public boolean g() {
        int i = this.e;
        return i >= 0 && (i & 1073741824) == 1073741824;
    }

    public boolean h() {
        int i = this.e;
        return i >= 0 && (i & 1) == 1;
    }

    public boolean i() {
        int i = this.f;
        return i >= 0 && (i & 268435456) == 268435456;
    }

    public boolean j() {
        int i = this.e;
        return i >= 0 && (i & BmLocated.HALF_TOP) == 1024;
    }

    private d() {
        this.d = new CopyOnWriteArrayList();
        this.e = -1;
    }

    public static d b() {
        return e.a;
    }

    public void a(Context context) {
        this.g = context;
    }

    public void b(com.baidu.mapsdkplatform.comapi.util.c cVar) {
        synchronized (this.d) {
            this.d.remove(cVar);
        }
    }

    public void a(com.baidu.mapsdkplatform.comapi.util.c cVar) {
        synchronized (this.d) {
            try {
                if (!this.d.contains(cVar)) {
                    this.d.add(cVar);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public boolean d() {
        int i = this.e;
        return i >= 0 && (i & 67108864) == 67108864;
    }

    public boolean c() {
        int i = this.e;
        return i >= 0 && (i & 33554432) == 33554432;
    }

    private int b(String str) {
        if (this.g == null) {
            return -101;
        }
        if (c == -1) {
            a.execute(new b(str));
        }
        return c;
    }

    public int a() {
        return this.e;
    }

    private int a(String str) {
        if (this.g == null) {
            return -101;
        }
        if (b == -1) {
            a.execute(new a(str));
        }
        return b;
    }

    private void b(String str, int i) {
        if (this.g == null) {
            return;
        }
        c = i;
        a.execute(new RunnableC0105d(str, i));
    }

    private void a(String str, int i) {
        if (this.g == null) {
            return;
        }
        b = i;
        a.execute(new c(str, i));
    }
}
