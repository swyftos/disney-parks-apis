package org.chromium.base;

import internal.org.jni_zero.CalledByNative;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class JNIUtils {
    private static final a a = new a();

    private static class a extends ClassLoader {
        ClassLoader a;

        a() {
            super(JNIUtils.class.getClassLoader());
        }

        @Override // java.lang.ClassLoader
        public Class<?> findClass(String str) throws ClassNotFoundException {
            ClassLoader classLoader = this.a;
            return classLoader != null ? classLoader.loadClass(str) : super.findClass(str);
        }
    }

    @CalledByNative
    private static ClassLoader getSplitClassLoader(String str) {
        if (!str.isEmpty()) {
            boolean zF = BundleUtils.f(str);
            n.j("JNIUtils", "Init JNI Classloader for %s. isInstalled=%b", str, Boolean.valueOf(zF));
            if (zF) {
                return BundleUtils.c(str);
            }
        }
        return a;
    }
}
