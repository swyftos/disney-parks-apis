package rrdmyaixwdidvtq;

import android.content.pm.PackageManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.ϕϕϕϕΰϕϕ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\u001c\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¨\u0006\u0006"}, d2 = {"permissionGranted", "", "Landroid/content/pm/PackageManager;", "permission", "", "packageName", "sse_stNormalRelease"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class C0722 {

    /* JADX INFO: renamed from: Ѭ046C046C046CѬѬѬ, reason: contains not printable characters */
    public static int f4655046C046C046C = 2;

    /* JADX INFO: renamed from: Ѭ046CѬ046CѬѬѬ, reason: contains not printable characters */
    public static int f4656046C046C = 0;

    /* JADX INFO: renamed from: ѬѬ046C046CѬѬѬ, reason: contains not printable characters */
    public static int f4657046C046C = 1;

    /* JADX INFO: renamed from: ѬѬѬ046CѬѬѬ, reason: contains not printable characters */
    public static int f4658046C = 96;

    /* JADX INFO: renamed from: ѬѬѬѬ046CѬѬ, reason: contains not printable characters */
    public static int m11332046C() {
        return 85;
    }

    /* JADX INFO: renamed from: ѿ047F047Fѿ047Fѿѿ, reason: contains not printable characters */
    public static final boolean m11333047F047F047F(PackageManager packageManager, String permission, String packageName) {
        Intrinsics.checkNotNullParameter(packageManager, "<this>");
        Intrinsics.checkNotNullParameter(permission, "permission");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        if (packageManager.checkPermission(permission, packageName) != 0) {
            return false;
        }
        int i = f4658046C;
        int i2 = f4657046C046C;
        int i3 = f4655046C046C046C;
        if (((i + i2) * i) % i3 != f4656046C046C) {
            if ((i * (i2 + i)) % i3 != 0) {
                f4658046C = m11332046C();
                f4656046C046C = 92;
            }
            f4658046C = m11332046C();
            f4656046C046C = m11332046C();
        }
        return true;
    }
}
