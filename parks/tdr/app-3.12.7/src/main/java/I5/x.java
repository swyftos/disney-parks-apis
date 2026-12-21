package I5;

import android.content.Context;

/* JADX INFO: compiled from: InstallerPackageNameProvider.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f2969a;

    x() {
    }

    private static String b(Context context) {
        String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
        return installerPackageName == null ? "" : installerPackageName;
    }

    synchronized String a(Context context) {
        try {
            if (this.f2969a == null) {
                this.f2969a = b(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return "".equals(this.f2969a) ? null : this.f2969a;
    }
}
