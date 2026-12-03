package com.bumptech.glide.load.engine;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: compiled from: ResourceRecycler.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f15883a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Handler f15884b = new Handler(Looper.getMainLooper(), new a());

    /* JADX INFO: compiled from: ResourceRecycler.java */
    private static final class a implements Handler.Callback {
        a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 1) {
                return false;
            }
            ((p126z3.c) message.obj).b();
            return true;
        }
    }

    u() {
    }

    synchronized void a(p126z3.c<?> cVar, boolean z4) {
        try {
            if (this.f15883a || z4) {
                this.f15884b.obtainMessage(1, cVar).sendToTarget();
            } else {
                this.f15883a = true;
                cVar.b();
                this.f15883a = false;
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
