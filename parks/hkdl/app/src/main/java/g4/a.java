package g4;

import android.content.pm.PackageInfo;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class a {

    /* JADX INFO: renamed from: g4.a$a, reason: collision with other inner class name */
    private static class C0208a {
        static long a(PackageInfo packageInfo) {
            return packageInfo.getLongVersionCode();
        }
    }

    public static long a(PackageInfo packageInfo) {
        return C0208a.a(packageInfo);
    }
}
