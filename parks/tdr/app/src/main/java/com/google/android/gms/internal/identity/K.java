package com.google.android.gms.internal.identity;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.C0819m;
import java.util.List;
import p074y4.a;
import p074y4.b;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class K extends a {
    public static final Parcelable.Creator<K> CREATOR = new L();
    private final List a;
    private final PendingIntent b;
    private final String c;

    K(List list, PendingIntent pendingIntent, String str) {
        this.a = list == null ? W.r() : W.s(list);
        this.b = pendingIntent;
        this.c = str;
    }

    public static K X(PendingIntent pendingIntent) {
        C0819m.m(pendingIntent, "PendingIntent can not be null.");
        return new K(null, pendingIntent, "");
    }

    public static K h(List list) {
        C0819m.m(list, "geofence can't be null.");
        C0819m.b(!list.isEmpty(), "Geofences must contains at least one id.");
        return new K(list, null, "");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        List list = this.a;
        int iA = b.a(parcel);
        b.w(parcel, 1, list, false);
        b.s(parcel, 2, this.b, i, false);
        b.u(parcel, 3, this.c, false);
        b.b(parcel, iA);
    }
}
