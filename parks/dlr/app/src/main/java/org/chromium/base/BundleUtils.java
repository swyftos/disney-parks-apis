package org.chromium.base;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.util.ArrayMap;
import dalvik.system.BaseDexClassLoader;
import dalvik.system.PathClassLoader;
import internal.org.jni_zero.CalledByNative;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
public class BundleUtils {
    private static final ArrayMap<String, ClassLoader> a = new ArrayMap<>();
    private static final Map<String, ClassLoader> b = Collections.synchronizedMap(new ArrayMap());
    private static Boolean c;

    public static void a(Context context, String str) {
        ClassLoader parent = context.getClassLoader().getParent();
        Context contextD = f.d();
        boolean z = true;
        boolean z2 = (parent.equals(BundleUtils.class.getClassLoader()) || contextD == null || parent.equals(contextD.getClassLoader())) ? false : true;
        ArrayMap<String, ClassLoader> arrayMap = a;
        synchronized (arrayMap) {
            if (z2) {
                try {
                    if (!arrayMap.containsKey(str)) {
                        arrayMap.put(str, new PathClassLoader(e(str), contextD.getClassLoader()));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            ClassLoader classLoader = arrayMap.get(str);
            if (classLoader == null) {
                arrayMap.put(str, context.getClassLoader());
            } else if (!classLoader.equals(context.getClassLoader())) {
                g(context, classLoader);
            }
            z = z2;
        }
        jo0.b.a("Android.IsolatedSplits.ClassLoaderReplaced." + str, z);
    }

    public static Context b(String str) {
        if (!f(str)) {
            return f.d();
        }
        try {
            s sVarN = s.n();
            try {
                Context contextCreateContextForSplit = f.d().createContextForSplit(str);
                if (sVarN != null) {
                    sVarN.close();
                }
                a(contextCreateContextForSplit, str);
                return contextCreateContextForSplit;
            } catch (Throwable th) {
                if (sVarN != null) {
                    try {
                        sVarN.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } catch (PackageManager.NameNotFoundException e) {
            throw k.a(e);
        }
    }

    public static ClassLoader c(String str) {
        ClassLoader classLoader;
        ClassLoader classLoader2;
        if (!f(str)) {
            return BundleUtils.class.getClassLoader();
        }
        ArrayMap<String, ClassLoader> arrayMap = a;
        synchronized (arrayMap) {
            classLoader = arrayMap.get(str);
        }
        if (classLoader != null) {
            return classLoader;
        }
        b(str);
        synchronized (arrayMap) {
            classLoader2 = arrayMap.get(str);
        }
        return classLoader2;
    }

    private static String d(String str, String str2) {
        String strE = e(str2);
        if (strE == null) {
            return null;
        }
        try {
            ApplicationInfo applicationInfo = f.d().getApplicationInfo();
            return strE + "!/lib/" + ((String) applicationInfo.getClass().getField("primaryCpuAbi").get(applicationInfo)) + "/" + System.mapLibraryName(str);
        } catch (ReflectiveOperationException e) {
            throw k.a(e);
        }
    }

    private static String e(String str) {
        int iBinarySearch;
        ApplicationInfo applicationInfo = f.d().getApplicationInfo();
        String[] strArr = applicationInfo.splitNames;
        if (strArr != null && (iBinarySearch = Arrays.binarySearch(strArr, str)) >= 0) {
            return applicationInfo.splitSourceDirs[iBinarySearch];
        }
        return null;
    }

    public static boolean f(String str) {
        return hasAnyInstalledSplits() && e(str) != null;
    }

    public static void g(Context context, ClassLoader classLoader) {
        while (context instanceof ContextWrapper) {
            context = ((ContextWrapper) context).getBaseContext();
        }
        try {
            Field declaredField = context.getClass().getDeclaredField("mClassLoader");
            declaredField.setAccessible(true);
            declaredField.set(context, classLoader);
        } catch (ReflectiveOperationException e) {
            throw k.a(e);
        }
    }

    @CalledByNative
    public static String getNativeLibraryPath(String str, String str2) {
        s sVarN = s.n();
        try {
            String strFindLibrary = ((BaseDexClassLoader) BundleUtils.class.getClassLoader()).findLibrary(str);
            if (strFindLibrary != null) {
                if (sVarN != null) {
                    sVarN.close();
                }
                return strFindLibrary;
            }
            ClassLoader classLoader = f.d().getClassLoader();
            if (classLoader instanceof BaseDexClassLoader) {
                strFindLibrary = ((BaseDexClassLoader) classLoader).findLibrary(str);
            } else if (classLoader instanceof a0) {
                strFindLibrary = ((a0) classLoader).findLibrary(str);
            }
            if (strFindLibrary != null) {
                if (sVarN != null) {
                    sVarN.close();
                }
                return strFindLibrary;
            }
            String strD = d(str, str2);
            if (sVarN != null) {
                sVarN.close();
            }
            return strD;
        } catch (Throwable th) {
            if (sVarN != null) {
                try {
                    sVarN.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @CalledByNative
    public static boolean hasAnyInstalledSplits() {
        if (c == null) {
            String[] strArr = f.d().getApplicationInfo().splitNames;
            c = Boolean.valueOf(strArr != null && strArr.length > 0);
        }
        return c.booleanValue();
    }
}
