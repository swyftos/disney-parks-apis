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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f16095a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d f16096b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final HandlerThread f16097c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private a f16098d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f16099e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile IDeployGateSdkService f16100f;

    /* JADX INFO: compiled from: CustomLogInstructionSerializer.java */
    private static class a extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final e f16101a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final d.b f16102b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f16103c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final LinkedList<c> f16104d;

        a(Looper looper, e eVar, d.b bVar, int i5) {
            super(looper);
            this.f16101a = eVar;
            this.f16102b = bVar;
            this.f16103c = i5;
            this.f16104d = new LinkedList<>();
        }

        void a(c cVar) {
            boolean z4 = this.f16102b == d.b.DROP_BUFFER_BY_OLDEST;
            while (this.f16104d.size() >= this.f16103c) {
                if (!z4) {
                    return;
                } else {
                    this.f16104d.poll();
                }
            }
            this.f16104d.addLast(cVar);
            if (this.f16101a.d()) {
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
            while (!this.f16104d.isEmpty()) {
                c cVarPoll = this.f16104d.poll();
                if (this.f16101a.e(cVarPoll) == -1) {
                    this.f16104d.addFirst(cVarPoll);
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
            int i5 = message.what;
            if (i5 == 48) {
                d();
            } else {
                if (i5 != 256) {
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
        this.f16095a = str;
        this.f16096b = dVar;
        this.f16099e = false;
        HandlerThread handlerThread = new HandlerThread("deploygate-sdk-custom-log");
        this.f16097c = handlerThread;
        handlerThread.start();
    }

    private void c() {
        if (this.f16098d != null) {
            return;
        }
        synchronized (this.f16096b) {
            try {
                if (this.f16098d != null) {
                    return;
                }
                Looper looper = this.f16097c.getLooper();
                d dVar = this.f16096b;
                this.f16098d = new a(looper, this, dVar.f16088a, dVar.f16089b);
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
            this.f16098d.b();
            this.f16100f = iDeployGateSdkService;
            this.f16098d.c();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void b() {
        c();
        this.f16098d.b();
        this.f16100f = null;
    }

    public final boolean d() {
        return this.f16100f != null;
    }

    int e(c cVar) {
        IDeployGateSdkService iDeployGateSdkService = this.f16100f;
        if (iDeployGateSdkService == null) {
            return -1;
        }
        try {
            iDeployGateSdkService.n2(this.f16095a, "customLog", cVar.b());
            return 0;
        } catch (RemoteException e5) {
            if (cVar.c() >= 2) {
                e5.getMessage();
                return -2;
            }
            e5.getMessage();
            return -1;
        }
    }

    public final void f(boolean z4) {
        this.f16099e = z4;
    }
}
