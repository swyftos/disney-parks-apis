package com.bumptech.glide.load.engine;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: compiled from: ResourceRecycler.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f25361a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Handler f25362b = new Handler(Looper.getMainLooper(), new a());

    /* JADX INFO: compiled from: ResourceRecycler.java */
    private static final class a implements Handler.Callback {
        a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 1) {
                return false;
            }
            ((p317y3.c) message.obj).b();
            return true;
        }
    }

    u() {
    }

    synchronized void a(p317y3.c<?> cVar, boolean z10) {
        try {
            if (this.f25361a || z10) {
                this.f25362b.obtainMessage(1, cVar).sendToTarget();
            } else {
                this.f25361a = true;
                cVar.b();
                this.f25361a = false;
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
