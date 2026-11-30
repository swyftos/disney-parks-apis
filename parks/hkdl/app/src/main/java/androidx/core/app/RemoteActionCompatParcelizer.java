package androidx.core.app;

import android.app.PendingIntent;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(androidx.versionedparcelable.a aVar) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        remoteActionCompat.f7222a = aVar.v(remoteActionCompat.f7222a, 1);
        remoteActionCompat.f7223b = aVar.l(remoteActionCompat.f7223b, 2);
        remoteActionCompat.f7224c = aVar.l(remoteActionCompat.f7224c, 3);
        remoteActionCompat.f7225d = (PendingIntent) aVar.r(remoteActionCompat.f7225d, 4);
        remoteActionCompat.f7226e = aVar.h(remoteActionCompat.f7226e, 5);
        remoteActionCompat.f7227f = aVar.h(remoteActionCompat.f7227f, 6);
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, androidx.versionedparcelable.a aVar) {
        aVar.x(false, false);
        aVar.M(remoteActionCompat.f7222a, 1);
        aVar.D(remoteActionCompat.f7223b, 2);
        aVar.D(remoteActionCompat.f7224c, 3);
        aVar.H(remoteActionCompat.f7225d, 4);
        aVar.z(remoteActionCompat.f7226e, 5);
        aVar.z(remoteActionCompat.f7227f, 6);
    }
}
