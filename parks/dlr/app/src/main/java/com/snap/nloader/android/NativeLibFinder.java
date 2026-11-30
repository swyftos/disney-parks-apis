package com.snap.nloader.android;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import com.wdpr.ee.ra.rahybrid.util.Constants;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import kotlin.UByte;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
final class NativeLibFinder {
    private static final String EMBEDDED_LIB_APK_PATH_TOKEN = "!/";
    private static String currentAbi;
    private final ApkSorter apkSorter = new ApkSorter();
    private Method findLibrary;

    private static String getCurrentAbi() {
        if (currentAbi == null) {
            try {
                FileInputStream fileInputStream = new FileInputStream("/proc/self/exe");
                try {
                    byte[] bArr = new byte[20];
                    if (fileInputStream.read(bArr) != 20) {
                        throw new RuntimeException("Could not read ELF header from the process exe");
                    }
                    int i = ((bArr[19] & UByte.MAX_VALUE) << 8) | (bArr[18] & UByte.MAX_VALUE);
                    if (i == 3) {
                        currentAbi = "x86";
                    } else if (i == 40) {
                        currentAbi = "armeabi-v7a";
                    } else if (i == 62) {
                        currentAbi = "x86_64";
                    } else {
                        if (i != 183) {
                            throw new RuntimeException("Unexpected e_machine: " + i);
                        }
                        currentAbi = "arm64-v8a";
                    }
                    fileInputStream.close();
                } catch (Throwable th) {
                    try {
                        fileInputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
        return currentAbi;
    }

    private boolean zipHasMemberStored(String str, String str2) {
        try {
            ZipFile zipFile = new ZipFile(str);
            try {
                ZipEntry entry = zipFile.getEntry(str2);
                boolean z = entry != null && entry.getMethod() == 0;
                zipFile.close();
                return z;
            } catch (Throwable th) {
                try {
                    zipFile.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException unused) {
            return false;
        }
    }

    public String findByAppSourceScan(String str, Context context) {
        String strMapLibraryName = System.mapLibraryName(str);
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        if (applicationInfo.nativeLibraryDir != null) {
            File file = new File(applicationInfo.nativeLibraryDir, strMapLibraryName);
            if (file.isFile()) {
                return file.getAbsolutePath();
            }
        }
        String str2 = "lib/" + getCurrentAbi() + Constants.SEPARATOR + strMapLibraryName;
        String str3 = applicationInfo.sourceDir;
        String[] strArr = applicationInfo.splitSourceDirs;
        if (strArr == null) {
            strArr = new String[0];
        }
        for (String str4 : this.apkSorter.sortForNativeLibSearch(strArr, str3, getCurrentAbi())) {
            if (zipHasMemberStored(str4, str2)) {
                return str4 + EMBEDDED_LIB_APK_PATH_TOKEN + str2;
            }
        }
        return System.mapLibraryName(str);
    }

    public String findWithClassloader(String str, ClassLoader classLoader) {
        try {
            if (this.findLibrary == null) {
                this.findLibrary = classLoader.getClass().getMethod("findLibrary", String.class);
            }
            String str2 = (String) this.findLibrary.invoke(classLoader, str);
            if (str2 != null && !str2.isEmpty()) {
                return str2;
            }
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
        }
        return System.mapLibraryName(str);
    }
}
