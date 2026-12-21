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
import p305x4.a;
import p305x4.b;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Deprecated
public final class G extends a {
    public static final Parcelable.Creator<G> CREATOR = new H();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f26901a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final E f26902b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final zzz f26903c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final zzw f26904d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final PendingIntent f26905e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final zzr f26906f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f26907g;

    G(int i10, E e10, IBinder iBinder, IBinder iBinder2, PendingIntent pendingIntent, IBinder iBinder3, String str) {
        this.f26901a = i10;
        this.f26902b = e10;
        zzr zzpVar = null;
        this.f26903c = iBinder != null ? zzy.S(iBinder) : null;
        this.f26905e = pendingIntent;
        this.f26904d = iBinder2 != null ? zzv.S(iBinder2) : null;
        if (iBinder3 != null) {
            IInterface iInterfaceQueryLocalInterface = iBinder3.queryLocalInterface("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
            zzpVar = iInterfaceQueryLocalInterface instanceof zzr ? (zzr) iInterfaceQueryLocalInterface : new zzp(iBinder3);
        }
        this.f26906f = zzpVar;
        this.f26907g = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int i11 = this.f26901a;
        int iA = b.a(parcel);
        b.n(parcel, 1, i11);
        b.s(parcel, 2, this.f26902b, i10, false);
        zzz zzzVar = this.f26903c;
        b.m(parcel, 3, zzzVar == null ? null : zzzVar.asBinder(), false);
        b.s(parcel, 4, this.f26905e, i10, false);
        zzw zzwVar = this.f26904d;
        b.m(parcel, 5, zzwVar == null ? null : zzwVar.asBinder(), false);
        zzr zzrVar = this.f26906f;
        b.m(parcel, 6, zzrVar != null ? zzrVar.asBinder() : null, false);
        b.u(parcel, 8, this.f26907g, false);
        b.b(parcel, iA);
    }
}
