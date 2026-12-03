package com.google.android.gms.maps;

import android.content.Context;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.internal.C0819m;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.maps.model.C1308b;
import com.google.android.gms.maps.model.RuntimeRemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@18.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class e {
    private static final String a = "e";
    private static boolean b = false;
    private static a c = a.LEGACY;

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
        C0819m.m(context, "Context is null");
        Log.d(a, "preferredRenderer: ".concat(String.valueOf(aVar)));
        if (b) {
            if (gVar != null) {
                gVar.a(c);
            }
            return 0;
        }
        try {
            com.google.android.gms.maps.internal.zzf zzfVarA = com.google.android.gms.maps.internal.a.a(context, aVar);
            try {
                b.e(zzfVarA.e());
                C1308b.c(zzfVarA.i());
                int i = 1;
                b = true;
                if (aVar == null) {
                    i = 0;
                } else {
                    int iOrdinal = aVar.ordinal();
                    if (iOrdinal != 0) {
                        if (iOrdinal != 1) {
                            i = 0;
                        } else {
                            i = 2;
                        }
                    }
                }
                try {
                    if (zzfVarA.d() == 2) {
                        c = a.LATEST;
                    }
                    zzfVarA.Y2(ObjectWrapper.r4(context), i);
                } catch (RemoteException e) {
                    Log.e(a, "Failed to retrieve renderer type or log initialization.", e);
                }
                Log.d(a, "loadedRenderer: ".concat(String.valueOf(c)));
                if (gVar != null) {
                    gVar.a(c);
                }
                return 0;
            } catch (RemoteException e2) {
                throw new RuntimeRemoteException(e2);
            }
        } catch (GooglePlayServicesNotAvailableException e3) {
            return e3.a;
        }
    }
}
