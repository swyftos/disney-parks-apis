package com.baidu.lbsapi.auth;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
class h extends Thread {
    Handler a;
    private Object b;
    private boolean c;

    h(String str) {
        super(str);
        this.a = null;
        this.b = new Object();
        this.c = false;
    }

    public void a() {
        synchronized (this.b) {
            this.c = true;
            this.b.notifyAll();
        }
    }

    public void b() {
        synchronized (this.b) {
            try {
                if (!this.c) {
                    this.b.wait();
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    public void c() {
        if (b.a) {
            b.a("Looper thread quit()");
        }
        Handler handler = this.a;
        if (handler == null || handler.getLooper() == null) {
            return;
        }
        this.a.getLooper().quit();
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        Looper.prepare();
        this.a = new Handler();
        if (b.a) {
            b.a("new Handler() finish!!");
        }
        Looper.loop();
        if (b.a) {
            b.a("LooperThread run() thread id:" + String.valueOf(Thread.currentThread().getId()));
        }
    }
}
