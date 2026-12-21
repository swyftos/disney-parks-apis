package com.google.android.gms.internal.identity;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.C2608m;
import java.util.List;
import p305x4.a;
import p305x4.b;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class K extends a {
    public static final Parcelable.Creator<K> CREATOR = new L();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f26917a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final PendingIntent f26918b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f26919c;

    K(List list, PendingIntent pendingIntent, String str) {
        this.f26917a = list == null ? W.r() : W.s(list);
        this.f26918b = pendingIntent;
        this.f26919c = str;
    }

    public static K X(PendingIntent pendingIntent) {
        C2608m.m(pendingIntent, "PendingIntent can not be null.");
        return new K(null, pendingIntent, "");
    }

    public static K h(List list) {
        C2608m.m(list, "geofence can't be null.");
        C2608m.b(!list.isEmpty(), "Geofences must contains at least one id.");
        return new K(list, null, "");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        List list = this.f26917a;
        int iA = b.a(parcel);
        b.w(parcel, 1, list, false);
        b.s(parcel, 2, this.f26918b, i10, false);
        b.u(parcel, 3, this.f26919c, false);
        b.b(parcel, iA);
    }
}
