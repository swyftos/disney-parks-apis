package p102h9;

import Sb.b;
import androidx.core.app.a;
import java.util.Arrays;
import jp.tokyodisneyresort.portalapp.ui.funderful.FunderfulQRScanActivity;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: FunderfulQRScanActivityPermissionsDispatcher.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a!\u0010\b\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t\"\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0002\u0010\f¨\u0006\u000e"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/funderful/FunderfulQRScanActivity;", "Lza/G;", "a", "(Ljp/tokyodisneyresort/portalapp/ui/funderful/FunderfulQRScanActivity;)V", "", "requestCode", "", "grantResults", "b", "(Ljp/tokyodisneyresort/portalapp/ui/funderful/FunderfulQRScanActivity;I[I)V", "", "", "[Ljava/lang/String;", "PERMISSION_ADDSCANVIEW", "portalapp_v3.12.7_20261207_prdRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String[] f34130a = {"android.permission.CAMERA"};

    public static final void a(FunderfulQRScanActivity funderfulQRScanActivity) {
        C4448t.f(funderfulQRScanActivity, "<this>");
        String[] strArr = f34130a;
        if (b.b(funderfulQRScanActivity, (String[]) Arrays.copyOf(strArr, strArr.length))) {
            funderfulQRScanActivity.Q4();
        } else {
            a.o(funderfulQRScanActivity, strArr, 1);
        }
    }

    public static final void b(FunderfulQRScanActivity funderfulQRScanActivity, int i10, int[] grantResults) {
        C4448t.f(funderfulQRScanActivity, "<this>");
        C4448t.f(grantResults, "grantResults");
        if (i10 == 1) {
            if (b.e(Arrays.copyOf(grantResults, grantResults.length))) {
                funderfulQRScanActivity.Q4();
            } else {
                funderfulQRScanActivity.X4();
            }
        }
    }
}
