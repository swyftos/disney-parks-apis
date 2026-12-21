package com.google.android.gms.maps;

import android.content.Context;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.internal.C2608m;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.maps.model.C3097b;
import com.google.android.gms.maps.model.RuntimeRemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@18.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f29361a = "e";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f29362b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static a f29363c = a.LEGACY;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@18.1.0 */
    public enum a {
        LEGACY,
        LATEST
    }

    private e() {
    }

    public static synchronized int a(Context context) {
        return b(context, null, null);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0048  */
    public static synchronized int b(Context context, a aVar, g gVar) {
        C2608m.m(context, "Context is null");
        Log.d(f29361a, "preferredRenderer: ".concat(String.valueOf(aVar)));
        if (f29362b) {
            if (gVar != null) {
                gVar.a(f29363c);
            }
            return 0;
        }
        try {
            com.google.android.gms.maps.internal.zzf zzfVarA = com.google.android.gms.maps.internal.a.a(context, aVar);
            try {
                b.e(zzfVarA.e());
                C3097b.c(zzfVarA.i());
                int i10 = 1;
                f29362b = true;
                if (aVar == null) {
                    i10 = 0;
                } else {
                    int iOrdinal = aVar.ordinal();
                    if (iOrdinal != 0) {
                        if (iOrdinal != 1) {
                            i10 = 0;
                        } else {
                            i10 = 2;
                        }
                    }
                }
                try {
                    if (zzfVarA.d() == 2) {
                        f29363c = a.LATEST;
                    }
                    zzfVarA.Z2(ObjectWrapper.r4(context), i10);
                } catch (RemoteException e10) {
                    Log.e(f29361a, "Failed to retrieve renderer type or log initialization.", e10);
                }
                Log.d(f29361a, "loadedRenderer: ".concat(String.valueOf(f29363c)));
                if (gVar != null) {
                    gVar.a(f29363c);
                }
                return 0;
            } catch (RemoteException e11) {
                throw new RuntimeRemoteException(e11);
            }
        } catch (GooglePlayServicesNotAvailableException e12) {
            return e12.f26342a;
        }
    }
}
