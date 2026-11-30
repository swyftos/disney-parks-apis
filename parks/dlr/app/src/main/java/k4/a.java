package k4;

import android.content.pm.PackageInfo;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public final class a {

    /* JADX INFO: renamed from: k4.a$a, reason: collision with other inner class name */
    private static class C0220a {
        static long a(PackageInfo packageInfo) {
            return packageInfo.getLongVersionCode();
        }
    }

    public static long a(PackageInfo packageInfo) {
        return C0220a.a(packageInfo);
    }
}
