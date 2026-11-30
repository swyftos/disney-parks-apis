package lo;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class a extends BroadcastReceiver {
    private final InterfaceC0096a listener;

    /* JADX INFO: renamed from: lo.a$a, reason: collision with other inner class name */
    public interface InterfaceC0096a {
        void a(b bVar);
    }

    public static class b {
        private final NetworkInfo networkInfo;

        public NetworkInfo a() {
            return this.networkInfo;
        }

        public boolean b() {
            NetworkInfo networkInfo = this.networkInfo;
            if (networkInfo != null) {
                return networkInfo.isConnected();
            }
            return false;
        }

        private b(NetworkInfo networkInfo) {
            this.networkInfo = networkInfo;
        }
    }

    public a(InterfaceC0096a interfaceC0096a) {
        this.listener = interfaceC0096a;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        this.listener.a(new b(((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo()));
    }
}
