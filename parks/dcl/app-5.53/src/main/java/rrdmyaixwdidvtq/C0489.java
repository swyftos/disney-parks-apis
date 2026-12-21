package rrdmyaixwdidvtq;

import android.content.pm.PackageManager;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.ϕϕϕϕΰϕϕ, reason: contains not printable characters */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\u001c\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¨\u0006\u0006"}, d2 = {"permissionGranted", "", "Landroid/content/pm/PackageManager;", "permission", "", "packageName", "sse_stNormalRelease"}, k = 2, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class C0489 {

    /* JADX INFO: renamed from: Ѭ046C046C046CѬѬѬ, reason: contains not printable characters */
    public static int f1992046C046C046C = 2;

    /* JADX INFO: renamed from: Ѭ046CѬ046CѬѬѬ, reason: contains not printable characters */
    public static int f1993046C046C = 0;

    /* JADX INFO: renamed from: ѬѬ046C046CѬѬѬ, reason: contains not printable characters */
    public static int f1994046C046C = 1;

    /* JADX INFO: renamed from: ѬѬѬ046CѬѬѬ, reason: contains not printable characters */
    public static int f1995046C = 96;

    /* JADX INFO: renamed from: ѬѬѬѬ046CѬѬ, reason: contains not printable characters */
    public static int m4002046C() {
        return 85;
    }

    /* JADX INFO: renamed from: ѿ047F047Fѿ047Fѿѿ, reason: contains not printable characters */
    public static final boolean m4003047F047F047F(PackageManager packageManager, String str, String str2) {
        Intrinsics.checkNotNullParameter(packageManager, "<this>");
        Intrinsics.checkNotNullParameter(str, "permission");
        Intrinsics.checkNotNullParameter(str2, "packageName");
        if (packageManager.checkPermission(str, str2) != 0) {
            return false;
        }
        int i = f1995046C;
        int i2 = f1994046C046C;
        int i3 = f1992046C046C046C;
        if (((i + i2) * i) % i3 != f1993046C046C) {
            if ((i * (i2 + i)) % i3 != 0) {
                f1995046C = m4002046C();
                f1993046C046C = 92;
            }
            f1995046C = m4002046C();
            f1993046C046C = m4002046C();
        }
        return true;
    }
}
