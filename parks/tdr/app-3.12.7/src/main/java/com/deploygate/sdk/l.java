package com.deploygate.sdk;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.os.TransactionTooLargeException;
import android.text.TextUtils;
import android.util.Pair;
import com.deploygate.service.IDeployGateSdkService;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;

/* JADX INFO: compiled from: LogcatInstructionSerializer.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class l implements j {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Object f25596h = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f25597b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final m f25598c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final HandlerThread f25599d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private b f25600e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f25601f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private volatile IDeployGateSdkService f25602g;

    /* JADX INFO: compiled from: LogcatInstructionSerializer.java */
    class a implements m.a {
        a() {
        }

        @Override // com.deploygate.sdk.m.a
        public void a(String str, ArrayList<String> arrayList) {
            l.this.i();
            l.this.f25600e.e(new n(str, arrayList));
        }

        @Override // com.deploygate.sdk.m.a
        public void b(String str) {
            l.this.f25600e.e(n.d(str));
        }

        @Override // com.deploygate.sdk.m.a
        public void c(String str) {
            l.this.f25600e.e(n.c(str));
        }
    }

    /* JADX INFO: compiled from: LogcatInstructionSerializer.java */
    private static class b extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final l f25604a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Map<String, LinkedList<n>> f25605b;

        b(Looper looper, l lVar) {
            super(looper);
            this.f25604a = lVar;
            this.f25605b = new HashMap();
        }

        private LinkedList<n> a(String str) {
            LinkedList<n> linkedListRemove;
            synchronized (this.f25605b) {
                linkedListRemove = this.f25605b.remove(str);
            }
            return linkedListRemove;
        }

        private boolean b(n nVar) {
            synchronized (this.f25605b) {
                try {
                    LinkedList<n> linkedList = this.f25605b.get(nVar.f25594a);
                    if (linkedList == null) {
                        return false;
                    }
                    linkedList.add(nVar);
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        void c() {
            synchronized (this.f25605b) {
                this.f25605b.clear();
            }
            removeMessages(32);
            removeMessages(48);
        }

        void d(String str) {
            a(str);
            removeMessages(32, str);
        }

        void e(n nVar) {
            synchronized (this.f25605b) {
                try {
                    if (!this.f25605b.containsKey(nVar.f25594a)) {
                        this.f25605b.put(nVar.f25594a, new LinkedList<>());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            sendMessage(obtainMessage(48, nVar));
        }

        void f(String str) {
            LinkedList<n> linkedListA = a(str);
            if (linkedListA == null) {
                return;
            }
            while (!linkedListA.isEmpty()) {
                if (this.f25604a.l(0, linkedListA) == -1) {
                    synchronized (this.f25605b) {
                        try {
                            LinkedList<n> linkedListRemove = this.f25605b.remove(str);
                            if (linkedListRemove != null) {
                                linkedListA.addAll(linkedListRemove);
                            }
                            this.f25605b.put(str, linkedListA);
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    try {
                        removeMessages(32, str);
                        sendMessageAtFrontOfQueue(obtainMessage(32, str));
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
            if (i10 == 32) {
                f((String) message.obj);
                return;
            }
            if (i10 != 48) {
                return;
            }
            n nVar = (n) message.obj;
            if (b(nVar) && this.f25604a.j()) {
                f(nVar.f25594a);
            }
        }
    }

    l(String str) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("packageName must be present");
        }
        this.f25597b = str;
        this.f25601f = true;
        this.f25598c = new m(new a());
        HandlerThread handlerThread = new HandlerThread("deploygate-sdk-logcat");
        this.f25599d = handlerThread;
        handlerThread.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        synchronized (f25596h) {
            try {
                if (this.f25600e != null) {
                    return;
                }
                this.f25600e = new b(this.f25599d.getLooper(), this);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private boolean k(String str) {
        i();
        if (!this.f25601f) {
            return false;
        }
        Pair<String, String> pairA = this.f25598c.a(str);
        String str2 = (String) pairA.first;
        String str3 = (String) pairA.second;
        if (str2.equals(str3)) {
            return false;
        }
        if (!"UNKNOWN".equals(str2)) {
            this.f25600e.d(str2);
        }
        return !"UNKNOWN".equals(str3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int l(int i10, LinkedList<n> linkedList) {
        n nVarRemoveFirst = linkedList.removeFirst();
        int iM = m(nVarRemoveFirst);
        if (iM != -2) {
            return iM;
        }
        if (i10 >= 2) {
            linkedList.addFirst(nVarRemoveFirst);
            return -1;
        }
        linkedList.addAll(0, nVarRemoveFirst.f(2));
        return l(i10 + 1, linkedList);
    }

    @Override // com.deploygate.sdk.j
    public final void a() {
        c();
        this.f25602g = null;
    }

    @Override // com.deploygate.sdk.j
    public final synchronized void b(IDeployGateSdkService iDeployGateSdkService) {
        try {
            if (iDeployGateSdkService == null) {
                throw new IllegalArgumentException("service must not be null");
            }
            i();
            this.f25602g = iDeployGateSdkService;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.deploygate.sdk.j
    public final void c() {
        i();
        this.f25598c.b();
        this.f25600e.c();
    }

    @Override // com.deploygate.sdk.j
    public boolean d(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return k(str);
    }

    @Override // com.deploygate.sdk.j
    public final synchronized boolean e() {
        return k(null);
    }

    public final boolean j() {
        return this.f25602g != null;
    }

    int m(n nVar) {
        IDeployGateSdkService iDeployGateSdkService = this.f25602g;
        if (iDeployGateSdkService == null) {
            return -1;
        }
        if (!DeployGate.M(com.deploygate.sdk.b.LOGCAT_BUNDLE) && nVar.f25616d != n.b.Content) {
            return 0;
        }
        try {
            iDeployGateSdkService.p2(this.f25597b, "sendLogcat", nVar.b());
            return 0;
        } catch (RemoteException e10) {
            if (nVar.e() >= 2) {
                e10.getMessage();
                return -3;
            }
            e10.getMessage();
            return (nVar.f25616d == n.b.Content && (e10 instanceof TransactionTooLargeException) && DeployGate.M(com.deploygate.sdk.b.LOGCAT_BUNDLE)) ? -2 : -1;
        }
    }

    @Override // com.deploygate.sdk.j
    public final void setEnabled(boolean z10) {
        this.f25601f = z10;
    }
}
