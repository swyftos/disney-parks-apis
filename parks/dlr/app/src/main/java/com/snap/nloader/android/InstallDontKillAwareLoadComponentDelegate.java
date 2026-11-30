package com.snap.nloader.android;

import android.content.Context;
import com.snap.camerakit.internal.ej1;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public class InstallDontKillAwareLoadComponentDelegate implements LoadComponentDelegate {
    private static boolean dlfcnIsReady;
    private final Context applicationContext;
    private final ClassLoader classLoader = InstallDontKillAwareLoadComponentDelegate.class.getClassLoader();
    private final NativeLibFinder nativeLibFinder = new NativeLibFinder();
    private final Map<String, LibraryInfo> libraryInfoMap = new HashMap();

    public static class LibraryInfo {
        String latestPathname;
        boolean isJvmLoaded = false;
        LoadComponentDelegate.DlopenHandle dlopenHandle = null;

        public LibraryInfo(String str) {
            this.latestPathname = str;
        }
    }

    public InstallDontKillAwareLoadComponentDelegate(Context context) {
        this.applicationContext = context;
    }

    private LibraryInfo getLibraryInfo(String str) {
        LibraryInfo libraryInfo = this.libraryInfoMap.get(str);
        if (libraryInfo != null) {
            return libraryInfo;
        }
        LibraryInfo libraryInfo2 = new LibraryInfo(this.nativeLibFinder.findWithClassloader(str, this.classLoader));
        this.libraryInfoMap.put(str, libraryInfo2);
        return libraryInfo2;
    }

    @Override // com.snap.nloader.android.LoadComponentDelegate
    public LoadComponentDelegate.DlopenHandle getDlopenHandle(String str) {
        LibraryInfo libraryInfo = getLibraryInfo(str);
        if (libraryInfo.dlopenHandle == null) {
            if (!dlfcnIsReady) {
                loadLibrary(Dlfcn.nativeLibraryName());
                dlfcnIsReady = true;
            }
            long jDlopen = Dlfcn.dlopen(libraryInfo.latestPathname);
            if (jDlopen == 0) {
                StringBuilder sb = new StringBuilder("failed to load ");
                sb.append(libraryInfo.latestPathname);
                sb.append(", dlerror: \"");
                String strA = ej1.a(sb, Dlfcn.dlerror(), "\"");
                String strFindByAppSourceScan = this.nativeLibFinder.findByAppSourceScan(str, this.applicationContext);
                libraryInfo.latestPathname = strFindByAppSourceScan;
                long jDlopen2 = Dlfcn.dlopen(strFindByAppSourceScan);
                if (jDlopen2 == 0) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(strA);
                    sb2.append("\nand then failed to load ");
                    sb2.append(libraryInfo.latestPathname);
                    sb2.append(", dlerror: \"");
                    throw new RuntimeException(ej1.a(sb2, Dlfcn.dlerror(), "\""));
                }
                jDlopen = jDlopen2;
            }
            libraryInfo.dlopenHandle = new LoadComponentDelegate.DlopenHandle(jDlopen, libraryInfo.latestPathname);
        }
        return libraryInfo.dlopenHandle;
    }

    @Override // com.snap.nloader.android.LoadComponentDelegate
    public void loadLibrary(String str) {
        LibraryInfo libraryInfo = getLibraryInfo(str);
        if (libraryInfo.isJvmLoaded) {
            return;
        }
        try {
            System.load(libraryInfo.latestPathname);
        } catch (UnsatisfiedLinkError unused) {
            String strFindByAppSourceScan = this.nativeLibFinder.findByAppSourceScan(str, this.applicationContext);
            libraryInfo.latestPathname = strFindByAppSourceScan;
            System.load(strFindByAppSourceScan);
        }
        libraryInfo.isJvmLoaded = true;
    }
}
