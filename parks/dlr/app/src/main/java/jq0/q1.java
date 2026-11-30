package jq0;

import android.content.pm.PackageManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\u001c\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¨\u0006\u0006"}, d2 = {"permissionGranted", "", "Landroid/content/pm/PackageManager;", "permission", "", "packageName", "sse_stNormalRelease"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class q1 {
    public static int a = 96;
    public static int b = 0;
    public static int c = 1;
    public static int d = 2;

    public static int a() {
        return 85;
    }

    public static final boolean b(@NotNull PackageManager packageManager, @NotNull String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(packageManager, "<this>");
        Intrinsics.checkNotNullParameter(str, "permission");
        Intrinsics.checkNotNullParameter(str2, "packageName");
        if (packageManager.checkPermission(str, str2) != 0) {
            return false;
        }
        int i = a;
        int i2 = c;
        int i3 = d;
        if (((i + i2) * i) % i3 != b) {
            if ((i * (i2 + i)) % i3 != 0) {
                a = a();
                b = 92;
            }
            a = a();
            b = a();
        }
        return true;
    }
}
