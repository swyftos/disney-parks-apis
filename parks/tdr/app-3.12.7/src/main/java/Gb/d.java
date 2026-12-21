package Gb;

import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;

/* JADX INFO: compiled from: InternalBeaconConsumer.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public interface d {
    void a(ServiceConnection serviceConnection);

    void b();

    Context c();

    boolean d(Intent intent, ServiceConnection serviceConnection, int i10);
}
