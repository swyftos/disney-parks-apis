package com.google.vr.dynamite.client;

import android.content.Context;
import android.os.RemoteException;
import android.util.ArrayMap;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import dalvik.system.DexClassLoader;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
@UsedByNative
@Instrumented
public final class DynamiteClient {
    private static final ArrayMap a = new ArrayMap();

    private DynamiteClient() {
    }

    @UsedByNative
    public static synchronized int checkVersion(Context context, String str, String str2, String str3) {
        d dVar = new d(str, str2);
        c remoteLibraryLoaderFromInfo = getRemoteLibraryLoaderFromInfo(dVar);
        try {
            INativeLibraryLoader iNativeLibraryLoaderNewNativeLibraryLoader = remoteLibraryLoaderFromInfo.a(context).newNativeLibraryLoader(ObjectWrapper.Y(remoteLibraryLoaderFromInfo.b(context)), ObjectWrapper.Y(context));
            if (iNativeLibraryLoaderNewNativeLibraryLoader != null) {
                return iNativeLibraryLoaderNewNativeLibraryLoader.checkVersion(str3);
            }
            String string = dVar.toString();
            StringBuilder sb = new StringBuilder(string.length() + 72);
            sb.append("Failed to load native library ");
            sb.append(string);
            sb.append(" from remote package: no loader available.");
            LogInstrumentation.e("DynamiteClient", sb.toString());
            return -1;
        } catch (RemoteException | IllegalArgumentException | IllegalStateException | SecurityException | UnsatisfiedLinkError | td0.b e) {
            String string2 = dVar.toString();
            StringBuilder sb2 = new StringBuilder(string2.length() + 54);
            sb2.append("Failed to load native library ");
            sb2.append(string2);
            sb2.append(" from remote package:\n  ");
            LogInstrumentation.e("DynamiteClient", sb2.toString(), e);
            return -1;
        }
    }

    @UsedByNative
    public static synchronized ClassLoader getRemoteClassLoader(Context context, String str, String str2) {
        Context remoteContext = getRemoteContext(context, str, str2);
        if (remoteContext == null) {
            return null;
        }
        return remoteContext.getClassLoader();
    }

    @UsedByNative
    public static synchronized Context getRemoteContext(Context context, String str, String str2) {
        d dVar;
        dVar = new d(str, str2);
        try {
        } catch (td0.b e) {
            String string = dVar.toString();
            StringBuilder sb = new StringBuilder(string.length() + 52);
            sb.append("Failed to get remote Context");
            sb.append(string);
            sb.append(" from remote package:\n  ");
            LogInstrumentation.e("DynamiteClient", sb.toString(), e);
            return null;
        }
        return getRemoteLibraryLoaderFromInfo(dVar).b(context);
    }

    @UsedByNative
    public static synchronized ClassLoader getRemoteDexClassLoader(Context context, String str) {
        Context remoteContext = getRemoteContext(context, str, null);
        if (remoteContext == null) {
            return null;
        }
        try {
            return new DexClassLoader(remoteContext.getPackageCodePath(), context.getCodeCacheDir().getAbsolutePath(), remoteContext.getApplicationInfo().nativeLibraryDir, context.getClassLoader());
        } catch (RuntimeException e) {
            LogInstrumentation.e("DynamiteClient", "Failed to create class loader for remote package\n ", e);
            return null;
        }
    }

    @UsedByNative
    private static synchronized c getRemoteLibraryLoaderFromInfo(d dVar) {
        ArrayMap arrayMap = a;
        c cVar = (c) arrayMap.get(dVar);
        if (cVar != null) {
            return cVar;
        }
        c cVar2 = new c(dVar);
        arrayMap.put(dVar, cVar2);
        return cVar2;
    }

    @UsedByNative
    public static synchronized long loadNativeRemoteLibrary(Context context, String str, String str2) {
        d dVar = new d(str, str2);
        c remoteLibraryLoaderFromInfo = getRemoteLibraryLoaderFromInfo(dVar);
        try {
            INativeLibraryLoader iNativeLibraryLoaderNewNativeLibraryLoader = remoteLibraryLoaderFromInfo.a(context).newNativeLibraryLoader(ObjectWrapper.Y(remoteLibraryLoaderFromInfo.b(context)), ObjectWrapper.Y(context));
            if (iNativeLibraryLoaderNewNativeLibraryLoader != null) {
                return iNativeLibraryLoaderNewNativeLibraryLoader.initializeAndLoadNativeLibrary(str2);
            }
            String string = dVar.toString();
            StringBuilder sb = new StringBuilder(string.length() + 72);
            sb.append("Failed to load native library ");
            sb.append(string);
            sb.append(" from remote package: no loader available.");
            LogInstrumentation.e("DynamiteClient", sb.toString());
            return 0L;
        } catch (RemoteException | IllegalArgumentException | IllegalStateException | SecurityException | UnsatisfiedLinkError | td0.b e) {
            String string2 = dVar.toString();
            StringBuilder sb2 = new StringBuilder(string2.length() + 54);
            sb2.append("Failed to load native library ");
            sb2.append(string2);
            sb2.append(" from remote package:\n  ");
            LogInstrumentation.e("DynamiteClient", sb2.toString(), e);
            return 0L;
        }
    }
}
