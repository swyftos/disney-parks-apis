package s4;

import android.net.ConnectivityManager;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public final class a {
    @Deprecated
    public static boolean a(ConnectivityManager connectivityManager) {
        return connectivityManager.isActiveNetworkMetered();
    }
}
