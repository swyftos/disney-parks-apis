package com.snap.nloader.android;

import com.snap.camerakit.internal.ej1;
import com.venuenext.vncoredata.utils.Utils;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public class DefaultLoadComponentDelegate implements LoadComponentDelegate {
    private static boolean dlfcnIsReady;
    private Method findLibrary;
    private final Map<String, LoadComponentDelegate.DlopenHandle> handles = new HashMap();
    private final ClassLoader classLoader = DefaultLoadComponentDelegate.class.getClassLoader();

    private String findLibraryWithClassLoader(String str) {
        try {
            if (this.findLibrary == null) {
                this.findLibrary = this.classLoader.getClass().getMethod("findLibrary", String.class);
            }
            String str2 = (String) this.findLibrary.invoke(this.classLoader, str);
            if (str2 == null || str2.isEmpty()) {
                return null;
            }
            return str2;
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
        }
    }

    @Override // com.snap.nloader.android.LoadComponentDelegate
    public LoadComponentDelegate.DlopenHandle getDlopenHandle(String str) {
        long jDlopen;
        LoadComponentDelegate.DlopenHandle dlopenHandle = this.handles.get(str);
        if (dlopenHandle != null) {
            return dlopenHandle;
        }
        if (!dlfcnIsReady) {
            loadLibrary(Dlfcn.nativeLibraryName());
            dlfcnIsReady = true;
        }
        String strFindLibraryWithClassLoader = findLibraryWithClassLoader(str);
        String strConcat = Utils.Str.EMPTY_STRING;
        if (strFindLibraryWithClassLoader != null) {
            jDlopen = Dlfcn.dlopen(strFindLibraryWithClassLoader);
            if (jDlopen == 0) {
                StringBuilder sb = new StringBuilder("failed to load ");
                sb.append(strFindLibraryWithClassLoader);
                sb.append(", dlerror: \"");
                strConcat = ej1.a(sb, Dlfcn.dlerror(), "\"");
            }
        } else {
            jDlopen = 0;
        }
        if (jDlopen == 0) {
            strFindLibraryWithClassLoader = System.mapLibraryName(str);
            jDlopen = Dlfcn.dlopen(strFindLibraryWithClassLoader);
        }
        if (jDlopen != 0) {
            LoadComponentDelegate.DlopenHandle dlopenHandle2 = new LoadComponentDelegate.DlopenHandle(jDlopen, strFindLibraryWithClassLoader);
            this.handles.put(str, dlopenHandle2);
            return dlopenHandle2;
        }
        if (!strConcat.isEmpty()) {
            strConcat = strConcat.concat("\nand then ");
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(strConcat);
        sb2.append("failed to load ");
        sb2.append(strFindLibraryWithClassLoader);
        sb2.append(", dlerror: \"");
        throw new RuntimeException(ej1.a(sb2, Dlfcn.dlerror(), "\""));
    }

    @Override // com.snap.nloader.android.LoadComponentDelegate
    public void loadLibrary(String str) {
        System.loadLibrary(str);
    }
}
