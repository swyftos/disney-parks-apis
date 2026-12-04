package androidx.core.app;

import android.app.PendingIntent;
import androidx.core.graphics.drawable.IconCompat;
import androidx.versionedparcelable.VersionedParcel;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(VersionedParcel versionedParcel) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        remoteActionCompat.f8374a = (IconCompat) versionedParcel.v(remoteActionCompat.f8374a, 1);
        remoteActionCompat.f8375b = versionedParcel.l(remoteActionCompat.f8375b, 2);
        remoteActionCompat.f8376c = versionedParcel.l(remoteActionCompat.f8376c, 3);
        remoteActionCompat.f8377d = (PendingIntent) versionedParcel.r(remoteActionCompat.f8377d, 4);
        remoteActionCompat.f8378e = versionedParcel.h(remoteActionCompat.f8378e, 5);
        remoteActionCompat.f8379f = versionedParcel.h(remoteActionCompat.f8379f, 6);
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, VersionedParcel versionedParcel) {
        versionedParcel.x(false, false);
        versionedParcel.M(remoteActionCompat.f8374a, 1);
        versionedParcel.D(remoteActionCompat.f8375b, 2);
        versionedParcel.D(remoteActionCompat.f8376c, 3);
        versionedParcel.H(remoteActionCompat.f8377d, 4);
        versionedParcel.z(remoteActionCompat.f8378e, 5);
        versionedParcel.z(remoteActionCompat.f8379f, 6);
    }
}
