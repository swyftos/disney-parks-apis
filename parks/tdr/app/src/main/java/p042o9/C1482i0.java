package p042o9;

import Sb.b;
import androidx.core.app.a;
import java.util.Arrays;
import jp.tokyodisneyresort.portalapp.ui.main.MainActivity;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: renamed from: o9.i0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MainActivityPermissionsDispatcher.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0004\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0003\u001a!\u0010\t\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\n\"\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0002\u0010\r\"\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\r¨\u0006\u0010"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/MainActivity;", "Lza/G;", "a", "(Ljp/tokyodisneyresort/portalapp/ui/main/MainActivity;)V", "b", "", "requestCode", "", "grantResults", "c", "(Ljp/tokyodisneyresort/portalapp/ui/main/MainActivity;I[I)V", "", "", "[Ljava/lang/String;", "PERMISSION_ENABLEMYLOCATION", "PERMISSION_ENABLEPOSTNOTIFICATION", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class C1482i0 {
    private static final String[] a = {"android.permission.ACCESS_FINE_LOCATION"};
    private static final String[] b = {"android.permission.POST_NOTIFICATIONS"};

    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(MainActivity mainActivity) {
        C1346t.f(mainActivity, "<this>");
        String[] strArr = a;
        if (b.b(mainActivity, (String[]) Arrays.copyOf(strArr, strArr.length))) {
            mainActivity.W5();
        } else if (b.d(mainActivity, (String[]) Arrays.copyOf(strArr, strArr.length))) {
            mainActivity.A6(new C1476g0(mainActivity));
        } else {
            a.o(mainActivity, strArr, 2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void b(MainActivity mainActivity) {
        C1346t.f(mainActivity, "<this>");
        String[] strArr = b;
        if (b.b(mainActivity, (String[]) Arrays.copyOf(strArr, strArr.length))) {
            mainActivity.X5();
        } else if (b.d(mainActivity, (String[]) Arrays.copyOf(strArr, strArr.length))) {
            mainActivity.C6(new C1479h0(mainActivity));
        } else {
            a.o(mainActivity, strArr, 3);
        }
    }

    public static final void c(MainActivity mainActivity, int i, int[] grantResults) {
        C1346t.f(mainActivity, "<this>");
        C1346t.f(grantResults, "grantResults");
        if (i == 2) {
            if (b.e(Arrays.copyOf(grantResults, grantResults.length))) {
                mainActivity.W5();
                return;
            } else {
                mainActivity.z6();
                return;
            }
        }
        if (i != 3) {
            return;
        }
        if (b.e(Arrays.copyOf(grantResults, grantResults.length))) {
            mainActivity.X5();
        } else {
            mainActivity.B6();
        }
    }
}
