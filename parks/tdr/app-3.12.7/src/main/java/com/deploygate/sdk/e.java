package com.deploygate.sdk;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.text.TextUtils;
import com.deploygate.service.IDeployGateSdkService;
import java.util.LinkedList;

/* JADX INFO: compiled from: CustomLogInstructionSerializer.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f25573a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d f25574b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final HandlerThread f25575c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private a f25576d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f25577e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile IDeployGateSdkService f25578f;

    /* JADX INFO: compiled from: CustomLogInstructionSerializer.java */
    private static class a extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final e f25579a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final d.b f25580b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f25581c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final LinkedList<c> f25582d;

        a(Looper looper, e eVar, d.b bVar, int i10) {
            super(looper);
            this.f25579a = eVar;
            this.f25580b = bVar;
            this.f25581c = i10;
            this.f25582d = new LinkedList<>();
        }

        void a(c cVar) {
            boolean z10 = this.f25580b == d.b.DROP_BUFFER_BY_OLDEST;
            while (this.f25582d.size() >= this.f25581c) {
                if (!z10) {
                    return;
                } else {
                    this.f25582d.poll();
                }
            }
            this.f25582d.addLast(cVar);
            if (this.f25579a.d()) {
                d();
            }
        }

        void b() {
            removeMessages(48);
        }

        void c() {
            if (hasMessages(48)) {
                return;
            }
            sendEmptyMessage(48);
        }

        void d() {
            while (!this.f25582d.isEmpty()) {
                c cVarPoll = this.f25582d.poll();
                if (this.f25579a.e(cVarPoll) == -1) {
                    this.f25582d.addFirst(cVarPoll);
                    try {
                        removeMessages(48);
                        sendMessageAtFrontOfQueue(obtainMessage(48));
                        Thread.sleep(600L);
                        return;
                    } catch (InterruptedException unused) {
                        return;
                    }
                }
            }
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i10 = message.what;
            if (i10 == 48) {
                d();
            } else {
                if (i10 != 256) {
                    return;
                }
                a((c) message.obj);
            }
        }
    }

    e(String str, d dVar) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("packageName must be present");
        }
        if (dVar == null) {
            throw new IllegalArgumentException("configuration must not be null");
        }
        this.f25573a = str;
        this.f25574b = dVar;
        this.f25577e = false;
        HandlerThread handlerThread = new HandlerThread("deploygate-sdk-custom-log");
        this.f25575c = handlerThread;
        handlerThread.start();
    }

    private void c() {
        if (this.f25576d != null) {
            return;
        }
        synchronized (this.f25574b) {
            try {
                if (this.f25576d != null) {
                    return;
                }
                Looper looper = this.f25575c.getLooper();
                d dVar = this.f25574b;
                this.f25576d = new a(looper, this, dVar.f25566a, dVar.f25567b);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final synchronized void a(IDeployGateSdkService iDeployGateSdkService) {
        try {
            if (iDeployGateSdkService == null) {
                throw new IllegalArgumentException("service must not be null");
            }
            c();
            this.f25576d.b();
            this.f25578f = iDeployGateSdkService;
            this.f25576d.c();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void b() {
        c();
        this.f25576d.b();
        this.f25578f = null;
    }

    public final boolean d() {
        return this.f25578f != null;
    }

    int e(c cVar) {
        IDeployGateSdkService iDeployGateSdkService = this.f25578f;
        if (iDeployGateSdkService == null) {
            return -1;
        }
        try {
            iDeployGateSdkService.p2(this.f25573a, "customLog", cVar.b());
            return 0;
        } catch (RemoteException e10) {
            if (cVar.c() >= 2) {
                e10.getMessage();
                return -2;
            }
            e10.getMessage();
            return -1;
        }
    }

    public final void f(boolean z10) {
        this.f25577e = z10;
    }
}
