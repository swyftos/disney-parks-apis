package com.google.android.gms.common;

import android.content.Context;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class q extends p305x4.a {
    public static final Parcelable.Creator<q> CREATOR = new r();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f26827a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f26828b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f26829c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Context f26830d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f26831e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f26832f;

    q(String str, boolean z10, boolean z11, IBinder iBinder, boolean z12, boolean z13) {
        this.f26827a = str;
        this.f26828b = z10;
        this.f26829c = z11;
        this.f26830d = (Context) ObjectWrapper.V(IObjectWrapper.Stub.S(iBinder));
        this.f26831e = z12;
        this.f26832f = z13;
    }

    /* JADX WARN: Type inference failed for: r5v5, types: [android.os.IBinder, com.google.android.gms.dynamic.IObjectWrapper] */
    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        String str = this.f26827a;
        int iA = p305x4.b.a(parcel);
        p305x4.b.u(parcel, 1, str, false);
        p305x4.b.c(parcel, 2, this.f26828b);
        p305x4.b.c(parcel, 3, this.f26829c);
        p305x4.b.m(parcel, 4, ObjectWrapper.r4(this.f26830d), false);
        p305x4.b.c(parcel, 5, this.f26831e);
        p305x4.b.c(parcel, 6, this.f26832f);
        p305x4.b.b(parcel, iA);
    }
}
