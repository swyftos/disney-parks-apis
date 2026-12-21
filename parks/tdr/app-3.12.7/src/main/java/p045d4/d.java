package p045d4;

import android.os.Build;

/* JADX INFO: compiled from: SystemLibraryLoader.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class d implements b.InterfaceC0320b {
    d() {
    }

    @Override // p045d4.b.InterfaceC0320b
    public void a(String str) {
        System.loadLibrary(str);
    }

    @Override // p045d4.b.InterfaceC0320b
    public String b(String str) {
        return (str.startsWith("lib") && str.endsWith(".so")) ? str : System.mapLibraryName(str);
    }

    @Override // p045d4.b.InterfaceC0320b
    public String c(String str) {
        return str.substring(3, str.length() - 3);
    }

    @Override // p045d4.b.InterfaceC0320b
    public String[] d() {
        String[] strArr = Build.SUPPORTED_ABIS;
        if (strArr.length > 0) {
            return strArr;
        }
        String str = Build.CPU_ABI2;
        return !e.a(str) ? new String[]{Build.CPU_ABI, str} : new String[]{Build.CPU_ABI};
    }

    @Override // p045d4.b.InterfaceC0320b
    public void e(String str) {
        System.load(str);
    }
}
