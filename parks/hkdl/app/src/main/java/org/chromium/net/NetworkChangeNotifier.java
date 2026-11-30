package org.chromium.net;

import android.annotation.SuppressLint;
import internal.org.jni_zero.CalledByNative;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class NetworkChangeNotifier {

    @SuppressLint({"StaticFieldLeak"})
    private static NetworkChangeNotifier f;
    private NetworkChangeNotifierAutoDetect c;
    private int d = 0;
    private int e = 0;
    private final ArrayList<Long> a = new ArrayList<>();
    private final org.chromium.base.p<b> b = new org.chromium.base.p<>();

    class a implements NetworkChangeNotifierAutoDetect.g {
        a() {
        }

        @Override // org.chromium.net.NetworkChangeNotifierAutoDetect.g
        public void a(int i) {
            NetworkChangeNotifier.this.q(i);
        }

        @Override // org.chromium.net.NetworkChangeNotifierAutoDetect.g
        public void b(long j) {
            NetworkChangeNotifier.this.k(j);
        }

        @Override // org.chromium.net.NetworkChangeNotifierAutoDetect.g
        public void c(long j) {
            NetworkChangeNotifier.this.j(j);
        }

        @Override // org.chromium.net.NetworkChangeNotifierAutoDetect.g
        public void d(long j, int i) {
            NetworkChangeNotifier.this.i(j, i);
        }

        @Override // org.chromium.net.NetworkChangeNotifierAutoDetect.g
        public void e(int i) {
            NetworkChangeNotifier.this.f(i);
        }

        @Override // org.chromium.net.NetworkChangeNotifierAutoDetect.g
        public void f(int i) {
            NetworkChangeNotifier.this.e(i);
        }

        @Override // org.chromium.net.NetworkChangeNotifierAutoDetect.g
        public void g(long[] jArr) {
            NetworkChangeNotifier.this.l(jArr);
        }
    }

    public interface b {
        void a(int i);
    }

    interface c {
        void a(long j, long j2);

        void b(long j, long[] jArr);

        void c(long j, long j2);

        void d(long j, int i, long j2);

        void e(long j, int i);

        void f(long j, long j2, int i);

        void g(long j, int i);
    }

    protected NetworkChangeNotifier() {
    }

    private void b() {
        NetworkChangeNotifierAutoDetect networkChangeNotifierAutoDetect = this.c;
        if (networkChangeNotifierAutoDetect != null) {
            networkChangeNotifierAutoDetect.q();
            this.c = null;
        }
    }

    private void c(boolean z) {
        if ((this.d != 6) != z) {
            q(z ? 0 : 6);
            f(!z ? 1 : 0);
        }
    }

    public static NetworkChangeNotifier d() {
        return f;
    }

    @CalledByNative
    public static void fakeConnectionCostChanged(int i) {
        setAutoDetectConnectivityState(false);
        d().e(i);
    }

    @CalledByNative
    public static void fakeConnectionSubtypeChanged(int i) {
        setAutoDetectConnectivityState(false);
        d().f(i);
    }

    @CalledByNative
    public static void fakeDefaultNetwork(long j, int i) {
        setAutoDetectConnectivityState(false);
        d().h(i, j);
    }

    @CalledByNative
    public static void fakeNetworkConnected(long j, int i) {
        setAutoDetectConnectivityState(false);
        d().i(j, i);
    }

    @CalledByNative
    public static void fakeNetworkDisconnected(long j) {
        setAutoDetectConnectivityState(false);
        d().j(j);
    }

    @CalledByNative
    public static void fakeNetworkSoonToBeDisconnected(long j) {
        setAutoDetectConnectivityState(false);
        d().k(j);
    }

    @CalledByNative
    public static void fakePurgeActiveNetworkList(long[] jArr) {
        setAutoDetectConnectivityState(false);
        d().l(jArr);
    }

    @CalledByNative
    public static void forceConnectivityState(boolean z) {
        setAutoDetectConnectivityState(false);
        d().c(z);
    }

    private void h(int i, long j) {
        Iterator<Long> it = this.a.iterator();
        while (it.hasNext()) {
            s.h().d(it.next().longValue(), i, j);
        }
        Iterator<b> it2 = this.b.iterator();
        while (it2.hasNext()) {
            it2.next().a(i);
        }
    }

    @CalledByNative
    public static NetworkChangeNotifier init() {
        if (f == null) {
            f = new NetworkChangeNotifier();
        }
        return f;
    }

    public static void m(NetworkChangeNotifierAutoDetect.h hVar, boolean z) {
        d().o(true, hVar, z);
    }

    private void n(boolean z, NetworkChangeNotifierAutoDetect.h hVar) {
        o(z, hVar, true);
    }

    private void o(boolean z, NetworkChangeNotifierAutoDetect.h hVar, boolean z2) {
        go0.c cVarA = go0.c.a("NetworkChangeNotifier.setAutoDetectConnectivityStateInternal");
        try {
            if (!z) {
                b();
            } else if (this.c == null) {
                NetworkChangeNotifierAutoDetect networkChangeNotifierAutoDetect = new NetworkChangeNotifierAutoDetect(new a(), hVar);
                this.c = networkChangeNotifierAutoDetect;
                if (z2) {
                    networkChangeNotifierAutoDetect.D();
                }
                NetworkChangeNotifierAutoDetect.f fVarS = this.c.s();
                q(fVarS.c());
                p(fVarS.a());
                f(fVarS.b());
            }
            if (cVarA != null) {
                cVarA.close();
            }
        } catch (Throwable th) {
            if (cVarA != null) {
                try {
                    cVarA.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    private void p(int i) {
        this.e = i;
        e(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q(int i) {
        this.d = i;
        g(i);
    }

    @CalledByNative
    public static void setAutoDetectConnectivityState(boolean z) {
        d().n(z, new e0());
    }

    @CalledByNative
    public void addNativeObserver(long j) {
        this.a.add(Long.valueOf(j));
    }

    void e(int i) {
        Iterator<Long> it = this.a.iterator();
        while (it.hasNext()) {
            s.h().g(it.next().longValue(), i);
        }
    }

    void f(int i) {
        Iterator<Long> it = this.a.iterator();
        while (it.hasNext()) {
            s.h().e(it.next().longValue(), i);
        }
    }

    void g(int i) {
        h(i, getCurrentDefaultNetId());
    }

    @CalledByNative
    public int getCurrentConnectionCost() {
        return this.e;
    }

    @CalledByNative
    public int getCurrentConnectionSubtype(boolean z) {
        go0.c cVarA = go0.c.a("NetworkChangeNotifier.getCurrentConnectionSubtype");
        try {
            NetworkChangeNotifierAutoDetect networkChangeNotifierAutoDetect = this.c;
            if (networkChangeNotifierAutoDetect == null) {
                if (cVarA != null) {
                    cVarA.close();
                }
                return 0;
            }
            if (z) {
                networkChangeNotifierAutoDetect.D();
            }
            int iB = this.c.s().b();
            if (cVarA != null) {
                cVarA.close();
            }
            return iB;
        } catch (Throwable th) {
            if (cVarA != null) {
                try {
                    cVarA.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @CalledByNative
    public int getCurrentConnectionType() {
        return this.d;
    }

    @CalledByNative
    public long getCurrentDefaultNetId() {
        NetworkChangeNotifierAutoDetect networkChangeNotifierAutoDetect = this.c;
        if (networkChangeNotifierAutoDetect == null) {
            return -1L;
        }
        return networkChangeNotifierAutoDetect.t();
    }

    @CalledByNative
    public long[] getCurrentNetworksAndTypes() {
        go0.c cVarA = go0.c.a("NetworkChangeNotifierAutoDetect.getCurrentNetworksAndTypes");
        try {
            NetworkChangeNotifierAutoDetect networkChangeNotifierAutoDetect = this.c;
            long[] jArrV = networkChangeNotifierAutoDetect == null ? new long[0] : networkChangeNotifierAutoDetect.v();
            if (cVarA != null) {
                cVarA.close();
            }
            return jArrV;
        } catch (Throwable th) {
            if (cVarA != null) {
                try {
                    cVarA.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    void i(long j, int i) {
        Iterator<Long> it = this.a.iterator();
        while (it.hasNext()) {
            s.h().f(it.next().longValue(), j, i);
        }
    }

    void j(long j) {
        Iterator<Long> it = this.a.iterator();
        while (it.hasNext()) {
            s.h().c(it.next().longValue(), j);
        }
    }

    void k(long j) {
        Iterator<Long> it = this.a.iterator();
        while (it.hasNext()) {
            s.h().a(it.next().longValue(), j);
        }
    }

    void l(long[] jArr) {
        Iterator<Long> it = this.a.iterator();
        while (it.hasNext()) {
            s.h().b(it.next().longValue(), jArr);
        }
    }

    @CalledByNative
    public boolean registerNetworkCallbackFailed() {
        NetworkChangeNotifierAutoDetect networkChangeNotifierAutoDetect = this.c;
        if (networkChangeNotifierAutoDetect == null) {
            return false;
        }
        return networkChangeNotifierAutoDetect.A();
    }

    @CalledByNative
    public void removeNativeObserver(long j) {
        this.a.remove(Long.valueOf(j));
    }
}
