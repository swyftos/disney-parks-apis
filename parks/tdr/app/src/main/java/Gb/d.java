package Gb;

import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;

/* JADX INFO: compiled from: InternalBeaconConsumer.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public interface d {
    void a(ServiceConnection serviceConnection);

    void b();

    Context c();

    boolean d(Intent intent, ServiceConnection serviceConnection, int i);
}
