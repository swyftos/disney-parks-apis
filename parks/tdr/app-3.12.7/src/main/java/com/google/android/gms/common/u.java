package com.google.android.gms.common;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.internal.zzz;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class u extends p305x4.a {
    public static final Parcelable.Creator<u> CREATOR = new v();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f26837a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final zzj f26838b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f26839c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f26840d;

    u(String str, zzj zzjVar, boolean z10, boolean z11) {
        this.f26837a = str;
        this.f26838b = zzjVar;
        this.f26839c = z10;
        this.f26840d = z11;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        String str = this.f26837a;
        int iA = p305x4.b.a(parcel);
        p305x4.b.u(parcel, 1, str, false);
        zzj zzjVar = this.f26838b;
        if (zzjVar == null) {
            Log.w("GoogleCertificatesQuery", "certificate binder is null");
            zzjVar = null;
        }
        p305x4.b.m(parcel, 2, zzjVar, false);
        p305x4.b.c(parcel, 3, this.f26839c);
        p305x4.b.c(parcel, 4, this.f26840d);
        p305x4.b.b(parcel, iA);
    }

    u(String str, IBinder iBinder, boolean z10, boolean z11) {
        this.f26837a = str;
        zzk zzkVar = null;
        if (iBinder != null) {
            try {
                IObjectWrapper iObjectWrapperD = zzz.S(iBinder).d();
                byte[] bArr = iObjectWrapperD == null ? null : (byte[]) ObjectWrapper.V(iObjectWrapperD);
                if (bArr != null) {
                    zzkVar = new zzk(bArr);
                } else {
                    Log.e("GoogleCertificatesQuery", "Could not unwrap certificate");
                }
            } catch (RemoteException e10) {
                Log.e("GoogleCertificatesQuery", "Could not unwrap certificate", e10);
            }
        }
        this.f26838b = zzkVar;
        this.f26839c = z10;
        this.f26840d = z11;
    }
}
