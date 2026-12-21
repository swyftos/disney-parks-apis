package androidx.core.app;

import android.app.PendingIntent;
import androidx.core.graphics.drawable.IconCompat;
import androidx.versionedparcelable.VersionedParcel;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(VersionedParcel versionedParcel) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        remoteActionCompat.f17726a = (IconCompat) versionedParcel.v(remoteActionCompat.f17726a, 1);
        remoteActionCompat.f17727b = versionedParcel.l(remoteActionCompat.f17727b, 2);
        remoteActionCompat.f17728c = versionedParcel.l(remoteActionCompat.f17728c, 3);
        remoteActionCompat.f17729d = (PendingIntent) versionedParcel.r(remoteActionCompat.f17729d, 4);
        remoteActionCompat.f17730e = versionedParcel.h(remoteActionCompat.f17730e, 5);
        remoteActionCompat.f17731f = versionedParcel.h(remoteActionCompat.f17731f, 6);
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, VersionedParcel versionedParcel) {
        versionedParcel.x(false, false);
        versionedParcel.M(remoteActionCompat.f17726a, 1);
        versionedParcel.D(remoteActionCompat.f17727b, 2);
        versionedParcel.D(remoteActionCompat.f17728c, 3);
        versionedParcel.H(remoteActionCompat.f17729d, 4);
        versionedParcel.z(remoteActionCompat.f17730e, 5);
        versionedParcel.z(remoteActionCompat.f17731f, 6);
    }
}
