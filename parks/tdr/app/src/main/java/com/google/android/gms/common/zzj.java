package com.google.android.gms.common;

import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.internal.C0819m;
import com.google.android.gms.common.internal.zzaa;
import com.google.android.gms.common.internal.zzz;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
abstract class zzj extends zzz {
    private final int f;

    protected zzj(byte[] bArr) {
        C0819m.a(bArr.length == 25);
        this.f = Arrays.hashCode(bArr);
    }

    protected static byte[] V(String str) {
        try {
            return str.getBytes("ISO-8859-1");
        } catch (UnsupportedEncodingException e) {
            throw new AssertionError(e);
        }
    }

    @Override // com.google.android.gms.common.internal.zzaa
    public final int c() {
        return this.f;
    }

    @Override // com.google.android.gms.common.internal.zzaa
    public final IObjectWrapper d() {
        return ObjectWrapper.r4(r4());
    }

    public final boolean equals(Object obj) {
        IObjectWrapper iObjectWrapperD;
        if (obj != null && (obj instanceof zzaa)) {
            try {
                zzaa zzaaVar = (zzaa) obj;
                if (zzaaVar.c() == this.f && (iObjectWrapperD = zzaaVar.d()) != null) {
                    return Arrays.equals(r4(), (byte[]) ObjectWrapper.V(iObjectWrapperD));
                }
                return false;
            } catch (RemoteException e) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e);
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f;
    }

    abstract byte[] r4();
}
