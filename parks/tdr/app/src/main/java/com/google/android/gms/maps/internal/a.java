package com.google.android.gms.maps.internal;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.f;
import com.google.android.gms.common.internal.C0819m;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.maps.e;
import com.google.android.gms.maps.model.RuntimeRemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@18.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class a {
    private static final String a = "a";

    @SuppressLint({"StaticFieldLeak"})
    private static Context b;
    private static zzf c;

    public static zzf a(Context context, e.a aVar) throws GooglePlayServicesNotAvailableException {
        zzf zzeVar;
        C0819m.l(context);
        String str = a;
        Log.d(str, "preferredRenderer: ".concat(String.valueOf(aVar)));
        zzf zzfVar = c;
        if (zzfVar != null) {
            return zzfVar;
        }
        int iF = f.f(context, 13400000);
        if (iF != 0) {
            throw new GooglePlayServicesNotAvailableException(iF);
        }
        Log.i(str, "Making Creator dynamically");
        try {
            IBinder iBinder = (IBinder) d(((ClassLoader) C0819m.l(c(context, aVar).getClassLoader())).loadClass("com.google.android.gms.maps.internal.CreatorImpl"));
            if (iBinder == null) {
                zzeVar = null;
            } else {
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.maps.internal.ICreator");
                zzeVar = iInterfaceQueryLocalInterface instanceof zzf ? (zzf) iInterfaceQueryLocalInterface : new zze(iBinder);
            }
            c = zzeVar;
            try {
                Context contextC = c(context, aVar);
                contextC.getClass();
                zzeVar.H2(ObjectWrapper.r4(contextC.getResources()), f.f);
                return c;
            } catch (RemoteException e) {
                throw new RuntimeRemoteException(e);
            }
        } catch (ClassNotFoundException unused) {
            throw new IllegalStateException("Unable to find dynamic class com.google.android.gms.maps.internal.CreatorImpl");
        }
    }

    private static Context b(Exception exc, Context context) {
        Log.e(a, "Failed to load maps module, use pre-Chimera", exc);
        return f.c(context);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x001b  */
    private static Context c(Context context, e.a aVar) {
        String str;
        Context contextB;
        Context context2 = b;
        if (context2 != null) {
            return context2;
        }
        context.getApplicationContext();
        if (aVar == null) {
            str = "com.google.android.gms.maps_dynamite";
        } else {
            int iOrdinal = aVar.ordinal();
            if (iOrdinal == 0) {
                str = "com.google.android.gms.maps_legacy_dynamite";
            } else if (iOrdinal != 1) {
                str = "com.google.android.gms.maps_dynamite";
            } else {
                str = "com.google.android.gms.maps_core_dynamite";
            }
        }
        try {
            contextB = DynamiteModule.e(context, DynamiteModule.b, str).b();
        } catch (Exception e) {
            if (str.equals("com.google.android.gms.maps_dynamite")) {
                contextB = b(e, context);
            } else {
                try {
                    Log.d(a, "Attempting to load maps_dynamite again.");
                    contextB = DynamiteModule.e(context, DynamiteModule.b, "com.google.android.gms.maps_dynamite").b();
                } catch (Exception e2) {
                    contextB = b(e2, context);
                }
            }
        }
        b = contextB;
        return contextB;
    }

    private static Object d(Class cls) {
        try {
            return cls.newInstance();
        } catch (IllegalAccessException unused) {
            throw new IllegalStateException("Unable to call the default constructor of ".concat(cls.getName()));
        } catch (InstantiationException unused2) {
            throw new IllegalStateException("Unable to instantiate the dynamic class ".concat(cls.getName()));
        }
    }
}
