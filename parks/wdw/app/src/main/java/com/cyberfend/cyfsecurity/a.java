package com.cyberfend.cyfsecurity;

import android.os.Handler;
import android.os.Looper;
import xr0.d0;
import xr0.f0;

/* JADX INFO: loaded from: classes32.dex */
class a implements d0.a {
    final /* synthetic */ CCADialogActivity a;

    /* JADX INFO: renamed from: com.cyberfend.cyfsecurity.a$a, reason: collision with other inner class name */
    class RunnableC0008a implements Runnable {
        final /* synthetic */ float a;

        RunnableC0008a(float f) {
            this.a = f;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.a.d.setProgress(this.a);
        }
    }

    a(CCADialogActivity cCADialogActivity) {
        this.a = cCADialogActivity;
    }

    public void a() {
        try {
            this.a.d.g();
            this.a.finish();
        } catch (Exception e) {
            f0.b(e);
        }
    }

    public void b(float f) {
        try {
            new Handler(Looper.getMainLooper()).post(new RunnableC0008a(f));
        } catch (Exception e) {
            f0.b(e);
        }
    }
}
