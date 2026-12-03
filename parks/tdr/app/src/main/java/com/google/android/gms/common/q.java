package com.google.android.gms.common;

import android.content.Context;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class q extends p074y4.a {
    public static final Parcelable.Creator<q> CREATOR = new r();
    private final String a;
    private final boolean b;
    private final boolean c;
    private final Context d;
    private final boolean e;
    private final boolean f;

    q(String str, boolean z, boolean z2, IBinder iBinder, boolean z3, boolean z8) {
        this.a = str;
        this.b = z;
        this.c = z2;
        this.d = (Context) ObjectWrapper.V(IObjectWrapper.Stub.S(iBinder));
        this.e = z3;
        this.f = z8;
    }

    /* JADX WARN: Type inference failed for: r5v5, types: [android.os.IBinder, com.google.android.gms.dynamic.IObjectWrapper] */
    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        String str = this.a;
        int iA = p074y4.b.a(parcel);
        p074y4.b.u(parcel, 1, str, false);
        p074y4.b.c(parcel, 2, this.b);
        p074y4.b.c(parcel, 3, this.c);
        p074y4.b.m(parcel, 4, ObjectWrapper.r4(this.d), false);
        p074y4.b.c(parcel, 5, this.e);
        p074y4.b.c(parcel, 6, this.f);
        p074y4.b.b(parcel, iA);
    }
}
