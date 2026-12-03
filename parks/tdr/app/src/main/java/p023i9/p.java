package p023i9;

import Sb.b;
import androidx.core.app.a;
import java.util.Arrays;
import jp.tokyodisneyresort.portalapp.ui.funderful.FunderfulQRScanActivity;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: FunderfulQRScanActivityPermissionsDispatcher.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a!\u0010\b\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t\"\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0002\u0010\f¨\u0006\u000e"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/funderful/FunderfulQRScanActivity;", "Lza/G;", "a", "(Ljp/tokyodisneyresort/portalapp/ui/funderful/FunderfulQRScanActivity;)V", "", "requestCode", "", "grantResults", "b", "(Ljp/tokyodisneyresort/portalapp/ui/funderful/FunderfulQRScanActivity;I[I)V", "", "", "[Ljava/lang/String;", "PERMISSION_ADDSCANVIEW", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class p {
    private static final String[] a = {"android.permission.CAMERA"};

    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(FunderfulQRScanActivity funderfulQRScanActivity) {
        C1346t.f(funderfulQRScanActivity, "<this>");
        String[] strArr = a;
        if (b.b(funderfulQRScanActivity, (String[]) Arrays.copyOf(strArr, strArr.length))) {
            funderfulQRScanActivity.S4();
        } else {
            a.o(funderfulQRScanActivity, strArr, 1);
        }
    }

    public static final void b(FunderfulQRScanActivity funderfulQRScanActivity, int i, int[] grantResults) {
        C1346t.f(funderfulQRScanActivity, "<this>");
        C1346t.f(grantResults, "grantResults");
        if (i == 1) {
            if (b.e(Arrays.copyOf(grantResults, grantResults.length))) {
                funderfulQRScanActivity.S4();
            } else {
                funderfulQRScanActivity.Z4();
            }
        }
    }
}
