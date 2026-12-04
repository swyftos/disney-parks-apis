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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class u extends p074y4.a {
    public static final Parcelable.Creator<u> CREATOR = new v();
    private final String a;
    private final zzj b;
    private final boolean c;
    private final boolean d;

    u(String str, zzj zzjVar, boolean z, boolean z2) {
        this.a = str;
        this.b = zzjVar;
        this.c = z;
        this.d = z2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        String str = this.a;
        int iA = p074y4.b.a(parcel);
        p074y4.b.u(parcel, 1, str, false);
        zzj zzjVar = this.b;
        if (zzjVar == null) {
            Log.w("GoogleCertificatesQuery", "certificate binder is null");
            zzjVar = null;
        }
        p074y4.b.m(parcel, 2, zzjVar, false);
        p074y4.b.c(parcel, 3, this.c);
        p074y4.b.c(parcel, 4, this.d);
        p074y4.b.b(parcel, iA);
    }

    u(String str, IBinder iBinder, boolean z, boolean z2) {
        this.a = str;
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
            } catch (RemoteException e) {
                Log.e("GoogleCertificatesQuery", "Could not unwrap certificate", e);
            }
        }
        this.b = zzkVar;
        this.c = z;
        this.d = z2;
    }
}
