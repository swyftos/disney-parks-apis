package com.google.android.gms.internal.identity;

import android.app.PendingIntent;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.location.zzw;
import p305x4.a;
import p305x4.b;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C extends a {
    public static final Parcelable.Creator<C> CREATOR = new D();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f26895a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final IBinder f26896b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final IBinder f26897c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final PendingIntent f26898d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f26899e;

    C(int i10, IBinder iBinder, IBinder iBinder2, PendingIntent pendingIntent, String str) {
        this.f26895a = i10;
        this.f26896b = iBinder;
        this.f26897c = iBinder2;
        this.f26898d = pendingIntent;
        this.f26899e = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [android.os.IBinder] */
    /* JADX WARN: Type inference failed for: r7v0, types: [android.os.IBinder, com.google.android.gms.location.zzw] */
    public static C h(IInterface iInterface, zzw zzwVar, String str) {
        if (iInterface == null) {
            iInterface = null;
        }
        return new C(2, iInterface, zzwVar, null, str);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int i11 = this.f26895a;
        int iA = b.a(parcel);
        b.n(parcel, 1, i11);
        b.m(parcel, 2, this.f26896b, false);
        b.m(parcel, 3, this.f26897c, false);
        b.s(parcel, 4, this.f26898d, i10, false);
        b.u(parcel, 6, this.f26899e, false);
        b.b(parcel, iA);
    }
}
