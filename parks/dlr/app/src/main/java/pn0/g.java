package pn0;

import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public interface g {
    void a(ServiceConnection serviceConnection);

    void b();

    boolean c(Intent intent, ServiceConnection serviceConnection, int i);

    Context getApplicationContext();
}
