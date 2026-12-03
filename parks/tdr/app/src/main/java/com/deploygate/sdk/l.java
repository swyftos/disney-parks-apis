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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class l implements j {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Object f16118h = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f16119b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final m f16120c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final HandlerThread f16121d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private b f16122e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f16123f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private volatile IDeployGateSdkService f16124g;

    /* JADX INFO: compiled from: LogcatInstructionSerializer.java */
    class a implements m.a {
        a() {
        }

        @Override // com.deploygate.sdk.m.a
        public void a(String str, ArrayList<String> arrayList) {
            l.this.i();
            l.this.f16122e.e(new n(str, arrayList));
        }

        @Override // com.deploygate.sdk.m.a
        public void b(String str) {
            l.this.f16122e.e(n.d(str));
        }

        @Override // com.deploygate.sdk.m.a
        public void c(String str) {
            l.this.f16122e.e(n.c(str));
        }
    }

    /* JADX INFO: compiled from: LogcatInstructionSerializer.java */
    private static class b extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final l f16126a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Map<String, LinkedList<n>> f16127b;

        b(Looper looper, l lVar) {
            super(looper);
            this.f16126a = lVar;
            this.f16127b = new HashMap();
        }

        private LinkedList<n> a(String str) {
            LinkedList<n> linkedListRemove;
            synchronized (this.f16127b) {
                linkedListRemove = this.f16127b.remove(str);
            }
            return linkedListRemove;
        }

        private boolean b(n nVar) {
            synchronized (this.f16127b) {
                try {
                    LinkedList<n> linkedList = this.f16127b.get(nVar.f16116a);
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
            synchronized (this.f16127b) {
                this.f16127b.clear();
            }
            removeMessages(32);
            removeMessages(48);
        }

        void d(String str) {
            a(str);
            removeMessages(32, str);
        }

        void e(n nVar) {
            synchronized (this.f16127b) {
                try {
                    if (!this.f16127b.containsKey(nVar.f16116a)) {
                        this.f16127b.put(nVar.f16116a, new LinkedList<>());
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
                if (this.f16126a.l(0, linkedListA) == -1) {
                    synchronized (this.f16127b) {
                        try {
                            LinkedList<n> linkedListRemove = this.f16127b.remove(str);
                            if (linkedListRemove != null) {
                                linkedListA.addAll(linkedListRemove);
                            }
                            this.f16127b.put(str, linkedListA);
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
            int i5 = message.what;
            if (i5 == 32) {
                f((String) message.obj);
                return;
            }
            if (i5 != 48) {
                return;
            }
            n nVar = (n) message.obj;
            if (b(nVar) && this.f16126a.j()) {
                f(nVar.f16116a);
            }
        }
    }

    l(String str) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("packageName must be present");
        }
        this.f16119b = str;
        this.f16123f = true;
        this.f16120c = new m(new a());
        HandlerThread handlerThread = new HandlerThread("deploygate-sdk-logcat");
        this.f16121d = handlerThread;
        handlerThread.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        synchronized (f16118h) {
            try {
                if (this.f16122e != null) {
                    return;
                }
                this.f16122e = new b(this.f16121d.getLooper(), this);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private boolean k(String str) {
        i();
        if (!this.f16123f) {
            return false;
        }
        Pair<String, String> pairA = this.f16120c.a(str);
        String str2 = (String) pairA.first;
        String str3 = (String) pairA.second;
        if (str2.equals(str3)) {
            return false;
        }
        if (!"UNKNOWN".equals(str2)) {
            this.f16122e.d(str2);
        }
        return !"UNKNOWN".equals(str3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int l(int i5, LinkedList<n> linkedList) {
        n nVarRemoveFirst = linkedList.removeFirst();
        int iM = m(nVarRemoveFirst);
        if (iM != -2) {
            return iM;
        }
        if (i5 >= 2) {
            linkedList.addFirst(nVarRemoveFirst);
            return -1;
        }
        linkedList.addAll(0, nVarRemoveFirst.f(2));
        return l(i5 + 1, linkedList);
    }

    @Override // com.deploygate.sdk.j
    public final void a() {
        c();
        this.f16124g = null;
    }

    @Override // com.deploygate.sdk.j
    public final synchronized void b(IDeployGateSdkService iDeployGateSdkService) {
        try {
            if (iDeployGateSdkService == null) {
                throw new IllegalArgumentException("service must not be null");
            }
            i();
            this.f16124g = iDeployGateSdkService;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.deploygate.sdk.j
    public final void c() {
        i();
        this.f16120c.b();
        this.f16122e.c();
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
        return this.f16124g != null;
    }

    int m(n nVar) {
        IDeployGateSdkService iDeployGateSdkService = this.f16124g;
        if (iDeployGateSdkService == null) {
            return -1;
        }
        if (!DeployGate.M(com.deploygate.sdk.b.LOGCAT_BUNDLE) && nVar.f16138d != n.b.Content) {
            return 0;
        }
        try {
            iDeployGateSdkService.n2(this.f16119b, "sendLogcat", nVar.b());
            return 0;
        } catch (RemoteException e5) {
            if (nVar.e() >= 2) {
                e5.getMessage();
                return -3;
            }
            e5.getMessage();
            return (nVar.f16138d == n.b.Content && (e5 instanceof TransactionTooLargeException) && DeployGate.M(com.deploygate.sdk.b.LOGCAT_BUNDLE)) ? -2 : -1;
        }
    }

    @Override // com.deploygate.sdk.j
    public final void setEnabled(boolean z4) {
        this.f16123f = z4;
    }
}
