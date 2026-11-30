package hq0;

import IZf.KRT.Mpf.EBj;
import android.annotation.SuppressLint;
import android.app.Application;
import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public class t {
    private static ConnectivityManager.NetworkCallback a;
    private static Application b;
    private static EBj c;
    private static final Handler d = new Handler(Looper.getMainLooper());
    private static final Runnable e = new s();

    class a extends ConnectivityManager.NetworkCallback {
        a() {
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(Network network) {
            try {
                t.d.removeCallbacks(t.e);
                t.d.postDelayed(t.e, 200L);
            } catch (Exception unused) {
            }
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLinkPropertiesChanged(Network network, LinkProperties linkProperties) {
            if (linkProperties != null) {
                try {
                    if (linkProperties.getLinkAddresses().isEmpty()) {
                        return;
                    }
                    LinkProperties unused = t.c = linkProperties;
                } catch (Exception unused2) {
                }
            }
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network network) {
        }
    }

    public static boolean f() {
        ConnectivityManager connectivityManager;
        NetworkCapabilities networkCapabilities;
        Application application = b;
        if (application == null) {
            return true;
        }
        try {
            if (androidx.core.content.a.checkSelfPermission(application, s0.b("@s|}ZkE\rZLZJG^_Bl^\u0000ICsw`ifvrjjsiy~SjuuA")) != 0 || (connectivityManager = (ConnectivityManager) b.getSystemService(s0.b("BrvaPaUJ\\@\\^"))) == null) {
                return true;
            }
            Network activeNetwork = connectivityManager.getActiveNetwork();
            if (activeNetwork == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) == null) {
                return false;
            }
            return networkCapabilities.hasTransport(1) || networkCapabilities.hasTransport(0) || networkCapabilities.hasTransport(3) || networkCapabilities.hasTransport(4);
        } catch (Exception e2) {
            a.a.d(s0.b("bD^KfAoF^^GUExXBo"), s0.b("Hn[`[lD@^LLsAdB_fB@mt\u0018\u001b\u0013_KJXL\u0007\u001c") + e2.getMessage(), new Throwable[0]);
            return true;
        }
    }

    @SuppressLint({"MissingPermission"})
    public static void g() {
        if (b == null) {
            return;
        }
        try {
            if (com.cyberfend.cyfsecurity.c.f()) {
                return;
            }
            j();
            ConnectivityManager connectivityManager = (ConnectivityManager) b.getSystemService(s0.b("BrvaPaUJ\\@\\^"));
            if (connectivityManager != null) {
                connectivityManager.registerNetworkCallback(new NetworkRequest.Builder().addCapability(12).build(), a);
            }
        } catch (Exception e2) {
            a.a.d(s0.b("bD^KfAoF^^GUExXBo"), s0.b("Sx\u007ffFvDQlFZiKY[Dq[mil\\PRYR\u0018RLOSI\b\u0001") + e2.getMessage(), new Throwable[0]);
        }
    }

    public static void h(Application application) {
        b = application;
    }

    public static void i() {
        Application application = b;
        if (application == null || a == null) {
            return;
        }
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) application.getSystemService(s0.b("BrvaPaUJ\\@\\^"));
            if (connectivityManager != null) {
                connectivityManager.unregisterNetworkCallback(a);
            }
        } catch (Exception e2) {
            a.a.d(s0.b("bD^KfAoF^^GUExXBo"), s0.b("TsjjRkRWO[kFBAnJ`[\u000emrB]A\u0000\u0019") + e2.getMessage(), new Throwable[0]);
        } finally {
            a = null;
        }
    }

    private static void j() {
        if (a != null) {
            return;
        }
        a = new a();
    }
}
