package com.squareup.picasso;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
class f0 {
    final HandlerThread a;
    final d b;
    final Handler c;
    long d;
    long e;
    long f;
    long g;
    long h;
    long i;
    long j;
    long k;
    int l;
    int m;
    int n;

    private static class a extends Handler {
        private final f0 a;

        /* JADX INFO: renamed from: com.squareup.picasso.f0$a$a, reason: collision with other inner class name */
        class RunnableC0007a implements Runnable {
            final /* synthetic */ Message a;

            RunnableC0007a(Message message) {
                this.a = message;
            }

            @Override // java.lang.Runnable
            public void run() {
                throw new AssertionError("Unhandled stats message." + this.a.what);
            }
        }

        a(Looper looper, f0 f0Var) {
            super(looper);
            this.a = f0Var;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i = message.what;
            if (i == 0) {
                this.a.j();
                return;
            }
            if (i == 1) {
                this.a.k();
                return;
            }
            if (i == 2) {
                this.a.h(message.arg1);
                return;
            }
            if (i == 3) {
                this.a.i(message.arg1);
            } else if (i != 4) {
                v.o.post(new RunnableC0007a(message));
            } else {
                this.a.l((Long) message.obj);
            }
        }
    }

    f0(d dVar) {
        this.b = dVar;
        HandlerThread handlerThread = new HandlerThread("Picasso-Stats", 10);
        this.a = handlerThread;
        handlerThread.start();
        k0.i(handlerThread.getLooper());
        this.c = new a(handlerThread.getLooper(), this);
    }

    private static long g(int i, long j) {
        return j / ((long) i);
    }

    private void m(Bitmap bitmap, int i) {
        int iJ = k0.j(bitmap);
        Handler handler = this.c;
        handler.sendMessage(handler.obtainMessage(i, iJ, 0));
    }

    g0 a() {
        return new g0(this.b.a(), this.b.size(), this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, System.currentTimeMillis());
    }

    void b(Bitmap bitmap) {
        m(bitmap, 2);
    }

    void c(Bitmap bitmap) {
        m(bitmap, 3);
    }

    void d() {
        this.c.sendEmptyMessage(0);
    }

    void e() {
        this.c.sendEmptyMessage(1);
    }

    void f(long j) {
        Handler handler = this.c;
        handler.sendMessage(handler.obtainMessage(4, Long.valueOf(j)));
    }

    void h(long j) {
        int i = this.m + 1;
        this.m = i;
        long j2 = this.g + j;
        this.g = j2;
        this.j = g(i, j2);
    }

    void i(long j) {
        this.n++;
        long j2 = this.h + j;
        this.h = j2;
        this.k = g(this.m, j2);
    }

    void j() {
        this.d++;
    }

    void k() {
        this.e++;
    }

    void l(Long l) {
        this.l++;
        long jLongValue = this.f + l.longValue();
        this.f = jLongValue;
        this.i = g(this.l, jLongValue);
    }
}
