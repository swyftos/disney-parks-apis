package com.google.vr.dynamite.client;

import android.content.Context;
import android.os.RemoteException;
import android.util.ArrayMap;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import dalvik.system.DexClassLoader;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@UsedByNative
@Instrumented
public final class DynamiteClient {
    private static final ArrayMap a = new ArrayMap();

    private DynamiteClient() {
    }

    @UsedByNative
    public static synchronized int checkVersion(Context context, String str, String str2, String str3) {
        f fVar = new f(str, str2);
        e remoteLibraryLoaderFromInfo = getRemoteLibraryLoaderFromInfo(fVar);
        try {
            INativeLibraryLoader iNativeLibraryLoaderNewNativeLibraryLoader = remoteLibraryLoaderFromInfo.a(context).newNativeLibraryLoader(ObjectWrapper.b(remoteLibraryLoaderFromInfo.b(context)), ObjectWrapper.b(context));
            if (iNativeLibraryLoaderNewNativeLibraryLoader != null) {
                return iNativeLibraryLoaderNewNativeLibraryLoader.checkVersion(str3);
            }
            String string = fVar.toString();
            StringBuilder sb = new StringBuilder(string.length() + 72);
            sb.append("Failed to load native library ");
            sb.append(string);
            sb.append(" from remote package: no loader available.");
            LogInstrumentation.e("DynamiteClient", sb.toString());
            return -1;
        } catch (RemoteException | d | IllegalArgumentException | IllegalStateException | SecurityException | UnsatisfiedLinkError e) {
            String string2 = fVar.toString();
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
        f fVar;
        fVar = new f(str, str2);
        try {
        } catch (d e) {
            String string = fVar.toString();
            StringBuilder sb = new StringBuilder(string.length() + 52);
            sb.append("Failed to get remote Context");
            sb.append(string);
            sb.append(" from remote package:\n  ");
            LogInstrumentation.e("DynamiteClient", sb.toString(), e);
            return null;
        }
        return getRemoteLibraryLoaderFromInfo(fVar).b(context);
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
    private static synchronized e getRemoteLibraryLoaderFromInfo(f fVar) {
        ArrayMap arrayMap = a;
        e eVar = (e) arrayMap.get(fVar);
        if (eVar != null) {
            return eVar;
        }
        e eVar2 = new e(fVar);
        arrayMap.put(fVar, eVar2);
        return eVar2;
    }

    @UsedByNative
    public static synchronized long loadNativeRemoteLibrary(Context context, String str, String str2) {
        f fVar = new f(str, str2);
        e remoteLibraryLoaderFromInfo = getRemoteLibraryLoaderFromInfo(fVar);
        try {
            INativeLibraryLoader iNativeLibraryLoaderNewNativeLibraryLoader = remoteLibraryLoaderFromInfo.a(context).newNativeLibraryLoader(ObjectWrapper.b(remoteLibraryLoaderFromInfo.b(context)), ObjectWrapper.b(context));
            if (iNativeLibraryLoaderNewNativeLibraryLoader != null) {
                return iNativeLibraryLoaderNewNativeLibraryLoader.initializeAndLoadNativeLibrary(str2);
            }
            String string = fVar.toString();
            StringBuilder sb = new StringBuilder(string.length() + 72);
            sb.append("Failed to load native library ");
            sb.append(string);
            sb.append(" from remote package: no loader available.");
            LogInstrumentation.e("DynamiteClient", sb.toString());
            return 0L;
        } catch (RemoteException | d | IllegalArgumentException | IllegalStateException | SecurityException | UnsatisfiedLinkError e) {
            String string2 = fVar.toString();
            StringBuilder sb2 = new StringBuilder(string2.length() + 54);
            sb2.append("Failed to load native library ");
            sb2.append(string2);
            sb2.append(" from remote package:\n  ");
            LogInstrumentation.e("DynamiteClient", sb2.toString(), e);
            return 0L;
        }
    }
}
