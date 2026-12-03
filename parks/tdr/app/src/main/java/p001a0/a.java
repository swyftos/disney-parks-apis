package p001a0;

import android.content.pm.PackageInfo;

/* JADX INFO: compiled from: PackageInfoCompat.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class a {

    /* JADX INFO: renamed from: a0.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: PackageInfoCompat.java */
    private static class C0065a {
        static long a(PackageInfo packageInfo) {
            return packageInfo.getLongVersionCode();
        }
    }

    public static long a(PackageInfo packageInfo) {
        return C0065a.a(packageInfo);
    }
}
