package com.baidu.mshield.x6.e;

import android.content.Context;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class f {
    public static volatile f a;
    public final Context b;
    public final Runnable c = new a();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                f fVar = f.this;
                fVar.a(fVar.b);
            } catch (Throwable th2) {
                com.baidu.mshield.x6.f.f.b(th2);
            }
        }
    }

    public f(Context context) {
        this.b = context;
    }

    public static f b(Context context) {
        if (a == null) {
            synchronized (f.class) {
                try {
                    if (a == null) {
                        a = new f(context);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return a;
    }

    public synchronized void a(long j) {
        try {
            com.baidu.mshield.b.c.a.a("startCheckDelayTime=" + j);
            com.baidu.mshield.x6.f.c.b().postDelayed(this.c, j);
        } catch (Throwable th2) {
            com.baidu.mshield.x6.f.f.b(th2);
        }
    }

    public final void a(Context context) {
        try {
            if (com.baidu.mshield.b.a.d.b(context)) {
                com.baidu.mshield.b.c.a.a(" doDelayWork ");
                com.baidu.mshield.x6.b.b bVar = new com.baidu.mshield.x6.b.b(context);
                if (!com.baidu.mshield.x6.f.f.c().equals(bVar.c())) {
                    h.a(context).a(1, true);
                }
                if (bVar.n() || h.b) {
                    return;
                }
                h.a(context).a(4);
            }
        } catch (Throwable th2) {
            com.baidu.mshield.x6.f.f.b(th2);
        }
    }
}
