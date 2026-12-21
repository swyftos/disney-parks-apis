package YU;

import android.annotation.SuppressLint;
import android.app.Application;
import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import android.os.Handler;
import android.os.Looper;
import androidx.core.content.ContextCompat;
import com.cyberfend.cyfsecurity.CYFMonitor;
import com.cyberfend.cyfsecurity.CircleProgressBar;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
public class N {
    static LinkProperties UXkbFJ;
    static Application eGrLPH;
    static ConnectivityManager.NetworkCallback qmWmXU;
    static Handler xalOZW = new Handler(Looper.getMainLooper());
    static Runnable FQqxJD = new FG();

    class FG implements Runnable {
        FG() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!N.isConnectedToInternet().booleanValue() || N.UXkbFJ.getLinkAddresses().isEmpty()) {
                N.xalOZW.postDelayed(this, 100L);
                return;
            }
            if (!CYFMonitor._isDSCFetchingCompleted()) {
                CYFMonitor._fetchOrRefreshDSC(false, N.eGrLPH);
            }
            N.xalOZW.removeCallbacks(this);
            N.unregisterCallBack();
        }
    }

    class i extends ConnectivityManager.NetworkCallback {
        i() {
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(Network network) {
            try {
                super.onAvailable(network);
                N.xalOZW.removeCallbacks(N.FQqxJD);
                N.xalOZW.postDelayed(N.FQqxJD, 200L);
            } catch (Exception unused) {
            }
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
            super.onCapabilitiesChanged(network, networkCapabilities);
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLinkPropertiesChanged(Network network, LinkProperties linkProperties) {
            try {
                super.onLinkPropertiesChanged(network, linkProperties);
                linkProperties.getLinkAddresses().isEmpty();
                N.UXkbFJ = linkProperties;
            } catch (Exception unused) {
            }
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network network) {
            super.onLost(network);
        }
    }

    static void createCallBackInNeeded() {
        if (qmWmXU == null) {
            qmWmXU = new i();
        }
    }

    public static Boolean isConnectedToInternet() {
        try {
            if (ContextCompat.checkSelfPermission(eGrLPH, CircleProgressBar.zw("xk{}B@H\u0005RDRroWQJEW\u0016vm~yhan~jbb{aQv[S|}I")) != 0) {
                return Boolean.TRUE;
            }
            ConnectivityManager connectivityManager = (ConnectivityManager) eGrLPH.getSystemService(CircleProgressBar.zw("zjqaHJXBTHTf"));
            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
            if (networkCapabilities != null) {
                if (!networkCapabilities.hasTransport(1) && !networkCapabilities.hasTransport(0) && !networkCapabilities.hasTransport(3)) {
                    return Boolean.valueOf(networkCapabilities.hasTransport(4));
                }
                return Boolean.TRUE;
            }
            return Boolean.FALSE;
        } catch (Exception unused) {
        }
    }

    @SuppressLint({"MissingPermission"})
    public static void registerForNetworkCallbackAndRefreshDSC() {
        try {
            if (CYFMonitor._isDSCFetchingCompleted()) {
                return;
            }
            createCallBackInNeeded();
            ((ConnectivityManager) eGrLPH.getSystemService(CircleProgressBar.zw("zjqaHJXBTHTf"))).registerNetworkCallback(new NetworkRequest.Builder().addCapability(12).build(), qmWmXU);
        } catch (Exception unused) {
        }
    }

    public static void setAppContext(Application application) {
        eGrLPH = application;
    }

    public static void unregisterCallBack() {
        try {
            if (qmWmXU != null) {
                ((ConnectivityManager) eGrLPH.getSystemService(CircleProgressBar.zw("zjqaHJXBTHTf"))).unregisterNetworkCallback(qmWmXU);
                qmWmXU = null;
            }
        } catch (Exception unused) {
        }
    }
}
