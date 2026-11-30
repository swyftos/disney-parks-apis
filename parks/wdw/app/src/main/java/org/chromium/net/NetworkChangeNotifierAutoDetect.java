package org.chromium.net;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.net.NetworkRequest;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.io.IOException;
import java.net.Socket;
import java.util.Arrays;
import org.chromium.base.ApplicationStatus;
import org.chromium.base.TraceEvent;
import org.chromium.net.impl.proto.RequestContextConfigOptions;

/* JADX INFO: loaded from: classes10.dex */
@SuppressLint({"NewApi"})
public class NetworkChangeNotifierAutoDetect extends BroadcastReceiver {
    private static final String p = "NetworkChangeNotifierAutoDetect";
    private final Looper a;
    private final Handler b;
    private final NetworkConnectivityIntentFilter c;
    private final g d;
    private final h e;
    private ConnectivityManager.NetworkCallback f;
    private c g;
    private i h;
    private e i;
    private final NetworkRequest j;
    private boolean k;
    private f l;
    private boolean m;
    private boolean n;
    private boolean o;

    private static class NetworkConnectivityIntentFilter extends IntentFilter {
        NetworkConnectivityIntentFilter() {
            addAction("android.net.conn.CONNECTIVITY_CHANGE");
        }
    }

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (NetworkChangeNotifierAutoDetect.this.m) {
                NetworkChangeNotifierAutoDetect.this.m = false;
            } else {
                NetworkChangeNotifierAutoDetect.this.n();
            }
        }
    }

    private class b extends ConnectivityManager.NetworkCallback {
        LinkProperties a;
        p b;

        private f a(Network network) {
            int i;
            int subtype;
            int type;
            if (!this.b.b(1) && !this.b.b(5)) {
                if (this.b.b(0)) {
                    NetworkInfo networkInfoG = NetworkChangeNotifierAutoDetect.this.g.g(network);
                    subtype = networkInfoG != null ? networkInfoG.getSubtype() : -1;
                    i = 0;
                } else {
                    if (this.b.b(3)) {
                        type = 9;
                    } else if (this.b.b(2)) {
                        type = 7;
                    } else if (this.b.b(4)) {
                        NetworkInfo networkInfoE = NetworkChangeNotifierAutoDetect.this.g.e(network);
                        type = networkInfoE != null ? networkInfoE.getType() : 17;
                    } else {
                        i = -1;
                        subtype = -1;
                    }
                    i = type;
                }
                return new f(true, i, subtype, !this.b.a(11), String.valueOf(NetworkChangeNotifierAutoDetect.x(network)), this.a.isPrivateDnsActive(), this.a.getPrivateDnsServerName());
            }
            i = 1;
            subtype = -1;
            return new f(true, i, subtype, !this.b.a(11), String.valueOf(NetworkChangeNotifierAutoDetect.x(network)), this.a.isPrivateDnsActive(), this.a.getPrivateDnsServerName());
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(Network network) {
            this.a = null;
            this.b = null;
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
            this.b = new p(networkCapabilities);
            if (!NetworkChangeNotifierAutoDetect.this.k || this.a == null || this.b == null) {
                return;
            }
            NetworkChangeNotifierAutoDetect.this.o(a(network));
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLinkPropertiesChanged(Network network, LinkProperties linkProperties) {
            this.a = linkProperties;
            if (!NetworkChangeNotifierAutoDetect.this.k || this.a == null || this.b == null) {
                return;
            }
            NetworkChangeNotifierAutoDetect.this.o(a(network));
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network network) {
            this.a = null;
            this.b = null;
            if (NetworkChangeNotifierAutoDetect.this.k) {
                NetworkChangeNotifierAutoDetect.this.o(new f(false, -1, -1, false, null, false, ""));
            }
        }

        private b() {
        }
    }

    static class c {
        private final ConnectivityManager a;

        c(Context context) {
            this.a = (ConnectivityManager) context.getSystemService("connectivity");
        }

        private NetworkInfo h(NetworkInfo networkInfo) {
            if (networkInfo == null) {
                return null;
            }
            if (networkInfo.isConnected() || (networkInfo.getDetailedState() == NetworkInfo.DetailedState.BLOCKED && ApplicationStatus.getStateForApplication() == 1)) {
                return networkInfo;
            }
            return null;
        }

        protected Network[] a() {
            Network[] allNetworks = this.a.getAllNetworks();
            return allNetworks == null ? new Network[0] : allNetworks;
        }

        int b(Network network) {
            NetworkInfo networkInfoE = e(network);
            if (networkInfoE == null || !networkInfoE.isConnected()) {
                return 6;
            }
            return NetworkChangeNotifierAutoDetect.p(networkInfoE.getType(), networkInfoE.getSubtype());
        }

        /* JADX WARN: Code duplicated, block: B:26:0x004f  */
        Network c() {
            Network activeNetwork = this.a.getActiveNetwork();
            if (activeNetwork != null) {
                return activeNetwork;
            }
            NetworkInfo activeNetworkInfo = this.a.getActiveNetworkInfo();
            if (activeNetworkInfo == null) {
                return null;
            }
            for (Network network : NetworkChangeNotifierAutoDetect.r(this, null)) {
                NetworkInfo networkInfoG = g(network);
                if (networkInfoG != null && (networkInfoG.getType() == activeNetworkInfo.getType() || networkInfoG.getType() == 17)) {
                    if (activeNetwork != null) {
                        NetworkInfo.DetailedState detailedState = networkInfoG.getDetailedState();
                        NetworkInfo.DetailedState detailedState2 = NetworkInfo.DetailedState.CONNECTING;
                        if (detailedState != detailedState2) {
                            NetworkInfo networkInfoG2 = g(activeNetwork);
                            if (networkInfoG2 != null && networkInfoG2.getDetailedState() == detailedState2) {
                                activeNetwork = null;
                            }
                            if (activeNetwork != null) {
                                org.chromium.base.m.b(NetworkChangeNotifierAutoDetect.p, "There should not be multiple connected networks of the same type. At least as of Android Marshmallow this is not supported. If this becomes supported this assertion may trigger.");
                            }
                            activeNetwork = network;
                        }
                    } else {
                        if (activeNetwork != null) {
                            org.chromium.base.m.b(NetworkChangeNotifierAutoDetect.p, "There should not be multiple connected networks of the same type. At least as of Android Marshmallow this is not supported. If this becomes supported this assertion may trigger.");
                        }
                        activeNetwork = network;
                    }
                }
            }
            return activeNetwork;
        }

        protected p d(Network network) {
            for (int i = 0; i < 2; i++) {
                try {
                    return new p(this.a.getNetworkCapabilities(network));
                } catch (SecurityException unused) {
                }
            }
            return null;
        }

        NetworkInfo e(Network network) {
            NetworkInfo networkInfoG = g(network);
            return (networkInfoG == null || networkInfoG.getType() != 17) ? networkInfoG : this.a.getActiveNetworkInfo();
        }

        f f(i iVar) {
            Network networkC = c();
            NetworkInfo networkInfoH = h(e(networkC));
            if (networkInfoH == null) {
                return new f(false, -1, -1, false, null, false, "");
            }
            if (networkC == null) {
                if (networkInfoH.getType() == 1) {
                    return (networkInfoH.getExtraInfo() == null || "".equals(networkInfoH.getExtraInfo())) ? new f(true, networkInfoH.getType(), networkInfoH.getSubtype(), false, ((i) sm0.b.a(iVar)).b(), false, "") : new f(true, networkInfoH.getType(), networkInfoH.getSubtype(), false, networkInfoH.getExtraInfo(), false, "");
                }
                return new f(true, networkInfoH.getType(), networkInfoH.getSubtype(), false, null, false, "");
            }
            p pVarD = d(networkC);
            boolean z = (pVarD == null || pVarD.a(11)) ? false : true;
            DnsStatus dnsStatusA = AndroidNetworkLibrary.a(networkC);
            return dnsStatusA == null ? new f(true, networkInfoH.getType(), networkInfoH.getSubtype(), z, String.valueOf(NetworkChangeNotifierAutoDetect.x(networkC)), false, "") : new f(true, networkInfoH.getType(), networkInfoH.getSubtype(), z, String.valueOf(NetworkChangeNotifierAutoDetect.x(networkC)), dnsStatusA.getPrivateDnsActive(), dnsStatusA.getPrivateDnsServerName());
        }

        NetworkInfo g(Network network) {
            try {
                try {
                    return this.a.getNetworkInfo(network);
                } catch (NullPointerException unused) {
                    return null;
                }
            } catch (NullPointerException unused2) {
                return this.a.getNetworkInfo(network);
            }
        }

        void i(ConnectivityManager.NetworkCallback networkCallback, Handler handler) {
            this.a.registerDefaultNetworkCallback(networkCallback, handler);
        }

        void j(NetworkRequest networkRequest, ConnectivityManager.NetworkCallback networkCallback, Handler handler) {
            org.chromium.base.s sVarN = org.chromium.base.s.n();
            try {
                this.a.registerNetworkCallback(networkRequest, networkCallback, handler);
                if (sVarN != null) {
                    sVarN.close();
                }
            } catch (Throwable th) {
                if (sVarN != null) {
                    try {
                        sVarN.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        }

        void k(ConnectivityManager.NetworkCallback networkCallback) {
            this.a.unregisterNetworkCallback(networkCallback);
        }

        protected boolean l(Network network) {
            Socket socket = new Socket();
            try {
                try {
                    org.chromium.base.s sVarB = org.chromium.base.s.b();
                    try {
                        network.bindSocket(socket);
                        if (sVarB != null) {
                            sVarB.close();
                        }
                        try {
                            socket.close();
                            return true;
                        } catch (IOException unused) {
                            return true;
                        }
                    } catch (Throwable th) {
                        if (sVarB != null) {
                            try {
                                sVarB.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                        }
                        throw th;
                    }
                } catch (IOException unused2) {
                    return false;
                }
            } catch (IOException unused3) {
                socket.close();
                return false;
            } catch (Throwable th3) {
                try {
                    socket.close();
                } catch (IOException unused4) {
                }
                throw th3;
            }
        }
    }

    private class d extends ConnectivityManager.NetworkCallback {
        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(Network network) {
            if (NetworkChangeNotifierAutoDetect.this.k) {
                NetworkChangeNotifierAutoDetect.this.n();
            }
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLinkPropertiesChanged(Network network, LinkProperties linkProperties) {
            onAvailable(null);
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network network) {
            onAvailable(null);
        }

        private d() {
        }
    }

    private class e extends ConnectivityManager.NetworkCallback {
        private Network a;

        class a implements Runnable {
            final /* synthetic */ long a;
            final /* synthetic */ int b;
            final /* synthetic */ boolean c;
            final /* synthetic */ e d;

            a(e eVar, long j, int i, boolean z) {
                this.a = j;
                this.b = i;
                this.c = z;
                this.d = eVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                NetworkChangeNotifierAutoDetect.this.d.d(this.a, this.b);
                if (this.c) {
                    NetworkChangeNotifierAutoDetect.this.d.a(this.b);
                    NetworkChangeNotifierAutoDetect.this.d.g(new long[]{this.a});
                }
            }
        }

        class b implements Runnable {
            final /* synthetic */ long a;
            final /* synthetic */ int b;
            final /* synthetic */ e c;

            b(e eVar, long j, int i) {
                this.a = j;
                this.b = i;
                this.c = eVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                NetworkChangeNotifierAutoDetect.this.d.d(this.a, this.b);
            }
        }

        class c implements Runnable {
            final /* synthetic */ long a;
            final /* synthetic */ e b;

            c(e eVar, long j) {
                this.a = j;
                this.b = eVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                NetworkChangeNotifierAutoDetect.this.d.b(this.a);
            }
        }

        class d implements Runnable {
            final /* synthetic */ Network a;
            final /* synthetic */ e b;

            d(e eVar, Network network) {
                this.a = network;
                this.b = eVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                NetworkChangeNotifierAutoDetect.this.d.c(NetworkChangeNotifierAutoDetect.x(this.a));
            }
        }

        /* JADX INFO: renamed from: org.chromium.net.NetworkChangeNotifierAutoDetect$e$e, reason: collision with other inner class name */
        class RunnableC0026e implements Runnable {
            final /* synthetic */ int a;
            final /* synthetic */ e b;

            RunnableC0026e(e eVar, int i) {
                this.a = i;
                this.b = eVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                NetworkChangeNotifierAutoDetect.this.d.a(this.a);
            }
        }

        private boolean a(Network network, p pVar) {
            if (pVar != null) {
                return pVar.b(4) && !NetworkChangeNotifierAutoDetect.this.g.l(network);
            }
            return true;
        }

        private boolean b(Network network, p pVar) {
            return c(network) || a(network, pVar);
        }

        private boolean c(Network network) {
            Network network2 = this.a;
            return (network2 == null || network2.equals(network)) ? false : true;
        }

        void d() {
            p pVarD;
            zp0.c cVarB = zp0.c.b("NetworkChangeNotifierAutoDetect.initializeVpnInPlace");
            try {
                Network[] networkArrR = NetworkChangeNotifierAutoDetect.r(NetworkChangeNotifierAutoDetect.this.g, null);
                this.a = null;
                if (networkArrR.length == 1 && (pVarD = NetworkChangeNotifierAutoDetect.this.g.d(networkArrR[0])) != null && pVarD.b(4)) {
                    this.a = networkArrR[0];
                }
                if (cVarB != null) {
                    cVarB.close();
                }
            } catch (Throwable th) {
                if (cVarB != null) {
                    try {
                        cVarB.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(Network network) {
            Network network2;
            TraceEvent traceEventB0 = TraceEvent.b0("NetworkChangeNotifierCallback::onAvailable");
            try {
                p pVarD = NetworkChangeNotifierAutoDetect.this.g.d(network);
                if (b(network, pVarD)) {
                    if (traceEventB0 != null) {
                        traceEventB0.close();
                        return;
                    }
                    return;
                }
                boolean z = ((p) sm0.b.a(pVarD)).b(4) && ((network2 = this.a) == null || !network.equals(network2));
                if (z) {
                    this.a = network;
                }
                NetworkChangeNotifierAutoDetect.this.B(new a(this, NetworkChangeNotifierAutoDetect.x(network), NetworkChangeNotifierAutoDetect.this.g.b(network), z));
                if (traceEventB0 != null) {
                    traceEventB0.close();
                }
            } catch (Throwable th) {
                if (traceEventB0 == null) {
                    throw th;
                }
                try {
                    traceEventB0.close();
                    throw th;
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                    throw th;
                }
            }
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
            TraceEvent traceEventB0 = TraceEvent.b0("NetworkChangeNotifierCallback::onCapabilitiesChanged");
            try {
                if (b(network, new p(networkCapabilities))) {
                    if (traceEventB0 != null) {
                        traceEventB0.close();
                    }
                } else {
                    NetworkChangeNotifierAutoDetect.this.B(new b(this, NetworkChangeNotifierAutoDetect.x(network), NetworkChangeNotifierAutoDetect.this.g.b(network)));
                    if (traceEventB0 != null) {
                        traceEventB0.close();
                    }
                }
            } catch (Throwable th) {
                if (traceEventB0 != null) {
                    try {
                        traceEventB0.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLosing(Network network, int i) {
            TraceEvent traceEventB0 = TraceEvent.b0("NetworkChangeNotifierCallback::onLosing");
            try {
                if (b(network, NetworkChangeNotifierAutoDetect.this.g.d(network))) {
                    if (traceEventB0 != null) {
                        traceEventB0.close();
                    }
                } else {
                    NetworkChangeNotifierAutoDetect.this.B(new c(this, NetworkChangeNotifierAutoDetect.x(network)));
                    if (traceEventB0 != null) {
                        traceEventB0.close();
                    }
                }
            } catch (Throwable th) {
                if (traceEventB0 != null) {
                    try {
                        traceEventB0.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network network) {
            TraceEvent traceEventB0 = TraceEvent.b0("NetworkChangeNotifierCallback::onLost");
            try {
                if (c(network)) {
                    if (traceEventB0 != null) {
                        traceEventB0.close();
                        return;
                    }
                    return;
                }
                NetworkChangeNotifierAutoDetect.this.B(new d(this, network));
                if (this.a != null) {
                    this.a = null;
                    for (Network network2 : NetworkChangeNotifierAutoDetect.r(NetworkChangeNotifierAutoDetect.this.g, network)) {
                        onAvailable(network2);
                    }
                    NetworkChangeNotifierAutoDetect.this.D();
                    NetworkChangeNotifierAutoDetect.this.B(new RunnableC0026e(this, NetworkChangeNotifierAutoDetect.this.s().c()));
                }
                if (traceEventB0 != null) {
                    traceEventB0.close();
                }
            } catch (Throwable th) {
                if (traceEventB0 != null) {
                    try {
                        traceEventB0.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        }

        private e() {
        }
    }

    public static class f {
        private final boolean a;
        private final int b;
        private final int c;
        private final boolean d;
        private final String e;
        private final boolean f;
        private final String g;

        public f(boolean z, int i, int i2, boolean z2, String str, boolean z3, String str2) {
            this.a = z;
            this.b = i;
            this.c = i2;
            this.d = z2;
            this.e = str == null ? "" : str;
            this.f = z3;
            this.g = str2 == null ? "" : str2;
        }

        public int a() {
            return i() ? 2 : 1;
        }

        public int b() {
            if (!h()) {
                return 1;
            }
            int iF = f();
            if (iF != 0 && iF != 4 && iF != 5) {
                return 0;
            }
            switch (e()) {
                case 1:
                    return 7;
                case 2:
                    return 8;
                case 3:
                    return 9;
                case 4:
                    return 5;
                case 5:
                    return 10;
                case 6:
                    return 11;
                case 7:
                    return 6;
                case 8:
                    return 14;
                case 9:
                    return 15;
                case 10:
                    return 12;
                case 11:
                    return 4;
                case 12:
                    return 13;
                case 13:
                    return 18;
                case RequestContextConfigOptions.NETWORK_THREAD_PRIORITY_FIELD_NUMBER /* 14 */:
                    return 16;
                case RequestContextConfigOptions.PROXY_OPTIONS_FIELD_NUMBER /* 15 */:
                    return 17;
                default:
                    return 0;
            }
        }

        public int c() {
            if (h()) {
                return NetworkChangeNotifierAutoDetect.p(f(), e());
            }
            return 6;
        }

        public String d() {
            return this.e;
        }

        public int e() {
            return this.c;
        }

        public int f() {
            return this.b;
        }

        public String g() {
            return this.g;
        }

        public boolean h() {
            return this.a;
        }

        public boolean i() {
            return this.d;
        }

        public boolean j() {
            return this.f;
        }
    }

    public interface g {
        void a(int i);

        void b(long j);

        void c(long j);

        void d(long j, int i);

        void e(int i);

        void f(int i);

        void g(long[] jArr);
    }

    public static abstract class h {
        private NetworkChangeNotifierAutoDetect a;

        protected abstract void a();

        protected void b(NetworkChangeNotifierAutoDetect networkChangeNotifierAutoDetect) {
            this.a = networkChangeNotifierAutoDetect;
        }

        protected final void c() {
            this.a.z();
        }

        protected final void d() {
            this.a.C();
        }
    }

    static class i {
        private boolean c;
        private boolean d;
        private WifiManager e;
        private final Object b = new Object();
        private final Context a = null;

        i() {
        }

        private WifiInfo a() {
            try {
                try {
                    return this.e.getConnectionInfo();
                } catch (NullPointerException unused) {
                    return null;
                }
            } catch (NullPointerException unused2) {
                return this.e.getConnectionInfo();
            }
        }

        @SuppressLint({"WifiManagerPotentialLeak"})
        private boolean c() {
            if (this.c) {
                return this.d;
            }
            boolean z = this.a.getPackageManager().checkPermission("android.permission.ACCESS_WIFI_STATE", this.a.getPackageName()) == 0;
            this.d = z;
            this.e = z ? (WifiManager) this.a.getSystemService("wifi") : null;
            this.c = true;
            return this.d;
        }

        String b() {
            synchronized (this.b) {
                try {
                    if (!c()) {
                        return AndroidNetworkLibrary.getWifiSSID();
                    }
                    WifiInfo wifiInfoA = a();
                    if (wifiInfoA == null) {
                        return "";
                    }
                    return wifiInfoA.getSSID();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public NetworkChangeNotifierAutoDetect(g gVar, h hVar) {
        zp0.c cVarB = zp0.c.b("NetworkChangeNotifierAutoDetect.constructor");
        try {
            Looper looperMyLooper = Looper.myLooper();
            this.a = looperMyLooper;
            this.b = new Handler(looperMyLooper);
            this.d = gVar;
            this.g = new c(org.chromium.base.f.d());
            int i2 = Build.VERSION.SDK_INT;
            this.i = new e();
            this.j = new NetworkRequest.Builder().addCapability(12).removeCapability(15).build();
            if (i2 >= 30) {
                this.f = new b();
            } else {
                this.f = new d();
            }
            D();
            this.c = new NetworkConnectivityIntentFilter();
            this.m = false;
            this.n = false;
            this.e = hVar;
            hVar.b(this);
            this.n = true;
            if (cVarB != null) {
                cVarB.close();
            }
        } catch (Throwable th) {
            if (cVarB != null) {
                try {
                    cVarB.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void B(final Runnable runnable) {
        if (y()) {
            runnable.run();
        } else {
            this.b.post(new Runnable() { // from class: org.chromium.net.q
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.w(runnable);
                }
            });
        }
    }

    private void m() {
        if (sm0.a.a && !y()) {
            throw new IllegalStateException("Must be called on NetworkChangeNotifierAutoDetect thread.");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n() {
        zp0.c cVarB = zp0.c.b("NetworkChangeNotifierAutoDetect.connectionTypeChanged");
        try {
            o(this.g.f(this.h));
            if (cVarB != null) {
                cVarB.close();
            }
        } catch (Throwable th) {
            if (cVarB != null) {
                try {
                    cVarB.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o(f fVar) {
        if (fVar.c() != this.l.c() || !fVar.d().equals(this.l.d()) || fVar.j() != this.l.j() || !fVar.g().equals(this.l.g())) {
            this.d.a(fVar.c());
        }
        if (fVar.c() != this.l.c() || fVar.b() != this.l.b()) {
            this.d.e(fVar.b());
        }
        if (fVar.a() != this.l.a()) {
            this.d.f(fVar.a());
        }
        this.l = fVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int p(int i2, int i3) {
        if (i2 != 0) {
            if (i2 == 1) {
                return 2;
            }
            if (i2 != 4 && i2 != 5) {
                if (i2 == 6) {
                    return 5;
                }
                if (i2 != 7) {
                    return i2 != 9 ? 0 : 1;
                }
                return 7;
            }
        }
        if (i3 == 20) {
            return 8;
        }
        switch (i3) {
            case 1:
            case 2:
            case 4:
            case 7:
            case 11:
                return 3;
            case 3:
            case 5:
            case 6:
            case 8:
            case 9:
            case 10:
            case 12:
            case RequestContextConfigOptions.NETWORK_THREAD_PRIORITY_FIELD_NUMBER /* 14 */:
            case RequestContextConfigOptions.PROXY_OPTIONS_FIELD_NUMBER /* 15 */:
                return 4;
            case 13:
                return 5;
            default:
                return 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Network[] r(c cVar, Network network) {
        p pVarD;
        Network[] networkArrA = cVar.a();
        int i2 = 0;
        for (Network network2 : networkArrA) {
            if (!network2.equals(network) && (pVarD = cVar.d(network2)) != null && pVarD.a(12)) {
                if (!pVarD.b(4)) {
                    networkArrA[i2] = network2;
                    i2++;
                } else if (cVar.l(network2)) {
                    return new Network[]{network2};
                }
            }
        }
        return (Network[]) Arrays.copyOf(networkArrA, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w(Runnable runnable) {
        if (this.k) {
            runnable.run();
        }
    }

    public static long x(Network network) {
        return network.getNetworkHandle();
    }

    private boolean y() {
        return this.a == Looper.myLooper();
    }

    public boolean A() {
        return this.o;
    }

    public void C() {
        m();
        if (this.k) {
            this.k = false;
            e eVar = this.i;
            if (eVar != null) {
                this.g.k(eVar);
            }
            ConnectivityManager.NetworkCallback networkCallback = this.f;
            if (networkCallback != null) {
                this.g.k(networkCallback);
            } else {
                org.chromium.base.f.d().unregisterReceiver(this);
            }
        }
    }

    public void D() {
        zp0.c cVarB = zp0.c.b("NetworkChangeNotifierAutoDetect.updateCurrentNetworkState");
        try {
            this.l = this.g.f(this.h);
            if (cVarB != null) {
                cVarB.close();
            }
        } catch (Throwable th) {
            if (cVarB != null) {
                try {
                    cVarB.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        B(new a());
    }

    public void q() {
        m();
        this.e.a();
        C();
    }

    public f s() {
        zp0.c cVarB = zp0.c.b("NetworkChangeNotifierAutoDetect.getCurrentNetworkState");
        try {
            f fVar = this.l;
            if (cVarB != null) {
                cVarB.close();
            }
            return fVar;
        } catch (Throwable th) {
            if (cVarB != null) {
                try {
                    cVarB.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public long t() {
        Network networkU = u();
        if (networkU == null) {
            return -1L;
        }
        return x(networkU);
    }

    public Network u() {
        return this.g.c();
    }

    public long[] v() {
        zp0.c cVarB = zp0.c.b("NetworkChangeNotifierAutoDetect.getNetworksAndTypes");
        try {
            Network[] networkArrR = r(this.g, null);
            long[] jArr = new long[networkArrR.length * 2];
            int i2 = 0;
            for (Network network : networkArrR) {
                int i3 = i2 + 1;
                jArr[i2] = x(network);
                i2 += 2;
                jArr[i3] = this.g.b(network);
            }
            if (cVarB != null) {
                cVarB.close();
            }
            return jArr;
        } catch (Throwable th) {
            if (cVarB != null) {
                try {
                    cVarB.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public void z() {
        zp0.c cVarB = zp0.c.b("NetworkChangeNotifierAutoDetect.register");
        try {
            m();
            if (this.k) {
                n();
                if (cVarB != null) {
                    cVarB.close();
                    return;
                }
                return;
            }
            if (this.n) {
                n();
            }
            ConnectivityManager.NetworkCallback networkCallback = this.f;
            if (networkCallback != null) {
                try {
                    this.g.i(networkCallback, this.b);
                } catch (RuntimeException unused) {
                    this.f = null;
                }
            }
            if (this.f == null) {
                this.m = org.chromium.base.f.j(org.chromium.base.f.d(), this, this.c) != null;
            }
            this.k = true;
            e eVar = this.i;
            if (eVar != null) {
                eVar.d();
                try {
                    this.g.j(this.j, this.i, this.b);
                } catch (RuntimeException unused2) {
                    this.o = true;
                    this.i = null;
                }
                if (!this.o && this.n) {
                    Network[] networkArrR = r(this.g, null);
                    long[] jArr = new long[networkArrR.length];
                    for (int i2 = 0; i2 < networkArrR.length; i2++) {
                        jArr[i2] = x(networkArrR[i2]);
                    }
                    this.d.g(jArr);
                }
            }
            if (cVarB != null) {
                cVarB.close();
            }
        } catch (Throwable th) {
            if (cVarB != null) {
                try {
                    cVarB.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }
}
