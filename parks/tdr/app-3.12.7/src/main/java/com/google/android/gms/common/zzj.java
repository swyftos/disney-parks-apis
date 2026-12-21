package com.google.android.gms.common;

import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.internal.C2608m;
import com.google.android.gms.common.internal.zzaa;
import com.google.android.gms.common.internal.zzz;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
abstract class zzj extends zzz {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f26847f;

    protected zzj(byte[] bArr) {
        C2608m.a(bArr.length == 25);
        this.f26847f = Arrays.hashCode(bArr);
    }

    protected static byte[] V(String str) {
        try {
            return str.getBytes("ISO-8859-1");
        } catch (UnsupportedEncodingException e10) {
            throw new AssertionError(e10);
        }
    }

    @Override // com.google.android.gms.common.internal.zzaa
    public final int c() {
        return this.f26847f;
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
                if (zzaaVar.c() == this.f26847f && (iObjectWrapperD = zzaaVar.d()) != null) {
                    return Arrays.equals(r4(), (byte[]) ObjectWrapper.V(iObjectWrapperD));
                }
                return false;
            } catch (RemoteException e10) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e10);
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f26847f;
    }

    abstract byte[] r4();
}
