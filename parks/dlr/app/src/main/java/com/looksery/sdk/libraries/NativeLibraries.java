package com.looksery.sdk.libraries;

import com.looksery.sdk.BuildConfig;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class NativeLibraries {
    private static final String CLIENT_LIBRARY_RESOLUTION_NAME = "client";
    private static NativeLibraryLoader nativeLibraryLoader;

    public static class DefaultNativeLibraryLoader implements NativeLibraryLoader {
        private static final String LIBRARY_SO_TEMPLATE = "lib%s.so";
        private final Map<String, String> resolutionNames;
        private final Map<String, String> resolvedLibraries = new HashMap();

        public DefaultNativeLibraryLoader(Map<String, String> map) {
            this.resolutionNames = map;
        }

        @Override // com.looksery.sdk.libraries.NativeLibraryLoader
        public String loadLibrary(String str) {
            String str2;
            synchronized (this.resolvedLibraries) {
                if (!this.resolvedLibraries.containsKey(str)) {
                    String str3 = this.resolutionNames.containsKey(str) ? this.resolutionNames.get(str) : null;
                    try {
                        System.loadLibrary(str3 != null ? str3 : str);
                        this.resolvedLibraries.put(str, "lib" + str3 + ".so");
                    } catch (UnsatisfiedLinkError unused) {
                        return null;
                    }
                }
                str2 = this.resolvedLibraries.get(str);
            }
            return str2;
        }
    }

    private NativeLibraries() {
    }

    public static NativeLibraryLoader defaultNativeLibraryLoader(Map<String, String> map) {
        return new DefaultNativeLibraryLoader(map);
    }

    public static synchronized String loadLibrary(String str) {
        try {
            if (nativeLibraryLoader == null) {
                HashMap map = new HashMap();
                map.put(BuildConfig.LIB_GAMES_CLIENT_NAME, CLIENT_LIBRARY_RESOLUTION_NAME);
                map.put(BuildConfig.LIB_VOICEML_CLIENT_NAME, CLIENT_LIBRARY_RESOLUTION_NAME);
                map.put(BuildConfig.LIB_MAPS_CLIENT_NAME, CLIENT_LIBRARY_RESOLUTION_NAME);
                setNativeLibraryLoaderDelegate(defaultNativeLibraryLoader(map));
            }
        } catch (Throwable th) {
            throw th;
        }
        return nativeLibraryLoader.loadLibrary(str);
    }

    public static synchronized void setNativeLibraryLoaderDelegate(NativeLibraryLoader nativeLibraryLoader2) {
        if (nativeLibraryLoader != null) {
            throw new IllegalStateException("NativeLibraryLoader was set already.");
        }
        nativeLibraryLoader = nativeLibraryLoader2;
    }
}
