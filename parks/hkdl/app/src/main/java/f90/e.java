package f90;

import android.annotation.SuppressLint;
import android.os.Build;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
final class e implements c.b {
    e() {
    }

    @Override // f90.c.b
    public String a(String str) {
        return str.substring(3, str.length() - 3);
    }

    @Override // f90.c.b
    public String[] b() {
        String[] strArr = Build.SUPPORTED_ABIS;
        if (strArr.length > 0) {
            return strArr;
        }
        String str = Build.CPU_ABI2;
        return !f.a(str) ? new String[]{Build.CPU_ABI, str} : new String[]{Build.CPU_ABI};
    }

    @Override // f90.c.b
    @SuppressLint({"UnsafeDynamicallyLoadedCode"})
    public void c(String str) {
        System.load(str);
    }

    @Override // f90.c.b
    public void d(String str) {
        System.loadLibrary(str);
    }

    @Override // f90.c.b
    public String e(String str) {
        return (str.startsWith("lib") && str.endsWith(".so")) ? str : System.mapLibraryName(str);
    }
}
