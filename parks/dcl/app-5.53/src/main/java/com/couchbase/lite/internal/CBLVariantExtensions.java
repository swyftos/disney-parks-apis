package com.couchbase.lite.internal;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.os.Build;
import com.couchbase.lite.CouchbaseLiteException;
import com.couchbase.lite.LiteCoreException;
import com.couchbase.lite.LogDomain;
import com.couchbase.lite.internal.core.C4;
import com.couchbase.lite.internal.logging.Log;
import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class CBLVariantExtensions {
    private static final String VS_EXTENSION_LIB = "libCouchbaseLiteVectorSearch.so";
    private static final String VS_EXTENSION_NAME = "CouchbaseLiteVectorSearch";

    private CBLVariantExtensions() {
    }

    public static class VSVersion {
        public final String libVersion;
        public final String vsVersion;

        public VSVersion(String str, String str2) {
            this.libVersion = str;
            this.vsVersion = str2;
        }

        public String toString() {
            return "VSVersion{" + this.libVersion + '/' + this.vsVersion + '}';
        }
    }

    public static void enableVectorSearch() throws CouchbaseLiteException {
        String arch = getArch();
        if (arch == null) {
            throw new CouchbaseLiteException("Vector search not supported for this architecture");
        }
        Context context = CouchbaseLiteInternal.getContext();
        String packageResourcePath = context.getPackageResourcePath();
        if (packageResourcePath != null) {
            String str = "lib/" + arch + "/" + VS_EXTENSION_LIB;
            try {
                AssetFileDescriptor assetFileDescriptorOpenNonAssetFd = context.getAssets().openNonAssetFd(str);
                try {
                    Log.i(LogDomain.DATABASE, "Found vector search library (asset): %s", str);
                    enableExtension(VS_EXTENSION_NAME, packageResourcePath + "!/lib/" + arch);
                    if (assetFileDescriptorOpenNonAssetFd != null) {
                        assetFileDescriptorOpenNonAssetFd.close();
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    if (assetFileDescriptorOpenNonAssetFd != null) {
                        try {
                            assetFileDescriptorOpenNonAssetFd.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            } catch (IOException unused) {
            }
        }
        String str2 = context.getApplicationInfo().nativeLibraryDir;
        if (new File(str2, VS_EXTENSION_LIB).exists()) {
            Log.i(LogDomain.DATABASE, "Found vector search library (legacy): %s", str2);
            enableExtension(VS_EXTENSION_NAME, str2);
            return;
        }
        throw new CouchbaseLiteException("No vector search library found");
    }

    public static VSVersion getVSVersion() {
        try {
            Class<?> cls = Class.forName("com.couchbase.lite.vectorsearch.BuildConfig");
            return new VSVersion((String) cls.getField("VERSION").get(null), (String) cls.getField("VS_VERSION").get(null));
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException unused) {
            return null;
        }
    }

    private static void enableExtension(String str, String str2) throws CouchbaseLiteException {
        Log.d(LogDomain.DATABASE, "Enabling extension %s at %s", str, str2);
        try {
            synchronized (CouchbaseLiteInternal.LOCK) {
                C4.enableExtension(str, str2);
            }
        } catch (LiteCoreException e) {
            throw CouchbaseLiteException.convertException(e, "Failed to enable extension " + str + " at " + str2);
        }
    }

    private static String getArch() {
        List listAsList = Arrays.asList(Build.SUPPORTED_ABIS);
        if (listAsList.contains("arm64-v8a")) {
            return "arm64-v8a";
        }
        if (listAsList.contains("x86_64")) {
            return "x86_64";
        }
        return null;
    }
}
