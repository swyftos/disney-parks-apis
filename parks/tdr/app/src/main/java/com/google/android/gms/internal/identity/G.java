package com.google.android.gms.internal.identity;

import android.app.PendingIntent;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.location.zzv;
import com.google.android.gms.location.zzw;
import com.google.android.gms.location.zzy;
import com.google.android.gms.location.zzz;
import p074y4.a;
import p074y4.b;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Deprecated
public final class G extends a {
    public static final Parcelable.Creator<G> CREATOR = new H();
    private final int a;
    private final E b;
    private final zzz c;
    private final zzw d;
    private final PendingIntent e;
    private final zzr f;
    private final String g;

    G(int i, E e, IBinder iBinder, IBinder iBinder2, PendingIntent pendingIntent, IBinder iBinder3, String str) {
        this.a = i;
        this.b = e;
        zzr zzpVar = null;
        this.c = iBinder != null ? zzy.S(iBinder) : null;
        this.e = pendingIntent;
        this.d = iBinder2 != null ? zzv.S(iBinder2) : null;
        if (iBinder3 != null) {
            IInterface iInterfaceQueryLocalInterface = iBinder3.queryLocalInterface("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
            zzpVar = iInterfaceQueryLocalInterface instanceof zzr ? (zzr) iInterfaceQueryLocalInterface : new zzp(iBinder3);
        }
        this.f = zzpVar;
        this.g = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = this.a;
        int iA = b.a(parcel);
        b.n(parcel, 1, i2);
        b.s(parcel, 2, this.b, i, false);
        zzz zzzVar = this.c;
        b.m(parcel, 3, zzzVar == null ? null : zzzVar.asBinder(), false);
        b.s(parcel, 4, this.e, i, false);
        zzw zzwVar = this.d;
        b.m(parcel, 5, zzwVar == null ? null : zzwVar.asBinder(), false);
        zzr zzrVar = this.f;
        b.m(parcel, 6, zzrVar != null ? zzrVar.asBinder() : null, false);
        b.u(parcel, 8, this.g, false);
        b.b(parcel, iA);
    }
}
