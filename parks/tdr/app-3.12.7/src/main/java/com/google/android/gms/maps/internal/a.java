package com.google.android.gms.maps.internal;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.f;
import com.google.android.gms.common.internal.C2608m;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.maps.e;
import com.google.android.gms.maps.model.RuntimeRemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@18.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f29369a = "a";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SuppressLint({"StaticFieldLeak"})
    private static Context f29370b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static zzf f29371c;

    public static zzf a(Context context, e.a aVar) throws GooglePlayServicesNotAvailableException {
        zzf zzeVar;
        C2608m.l(context);
        String str = f29369a;
        Log.d(str, "preferredRenderer: ".concat(String.valueOf(aVar)));
        zzf zzfVar = f29371c;
        if (zzfVar != null) {
            return zzfVar;
        }
        int iF = f.f(context, 13400000);
        if (iF != 0) {
            throw new GooglePlayServicesNotAvailableException(iF);
        }
        Log.i(str, "Making Creator dynamically");
        try {
            IBinder iBinder = (IBinder) d(((ClassLoader) C2608m.l(c(context, aVar).getClassLoader())).loadClass("com.google.android.gms.maps.internal.CreatorImpl"));
            if (iBinder == null) {
                zzeVar = null;
            } else {
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.maps.internal.ICreator");
                zzeVar = iInterfaceQueryLocalInterface instanceof zzf ? (zzf) iInterfaceQueryLocalInterface : new zze(iBinder);
            }
            f29371c = zzeVar;
            try {
                Context contextC = c(context, aVar);
                contextC.getClass();
                zzeVar.J2(ObjectWrapper.r4(contextC.getResources()), f.f26582f);
                return f29371c;
            } catch (RemoteException e10) {
                throw new RuntimeRemoteException(e10);
            }
        } catch (ClassNotFoundException unused) {
            throw new IllegalStateException("Unable to find dynamic class com.google.android.gms.maps.internal.CreatorImpl");
        }
    }

    private static Context b(Exception exc, Context context) {
        Log.e(f29369a, "Failed to load maps module, use pre-Chimera", exc);
        return f.c(context);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x001b  */
    private static Context c(Context context, e.a aVar) {
        String str;
        Context contextB;
        Context context2 = f29370b;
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
            contextB = DynamiteModule.e(context, DynamiteModule.f26854b, str).b();
        } catch (Exception e10) {
            if (str.equals("com.google.android.gms.maps_dynamite")) {
                contextB = b(e10, context);
            } else {
                try {
                    Log.d(f29369a, "Attempting to load maps_dynamite again.");
                    contextB = DynamiteModule.e(context, DynamiteModule.f26854b, "com.google.android.gms.maps_dynamite").b();
                } catch (Exception e11) {
                    contextB = b(e11, context);
                }
            }
        }
        f29370b = contextB;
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
