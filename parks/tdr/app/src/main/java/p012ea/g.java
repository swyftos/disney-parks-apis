package p012ea;

import Sb.b;
import androidx.core.app.a;
import java.util.Arrays;
import jp.tokyodisneyresort.portalapp.ui.photomap.PhotoMapActivity;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: PhotoMapActivityPermissionsDispatcher.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\"\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0002\u0010\u0006¨\u0006\b"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/photomap/PhotoMapActivity;", "Lza/G;", "a", "(Ljp/tokyodisneyresort/portalapp/ui/photomap/PhotoMapActivity;)V", "", "", "[Ljava/lang/String;", "PERMISSION_ENABLEMYLOCATION", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class g {
    private static final String[] a = {"android.permission.ACCESS_FINE_LOCATION"};

    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(PhotoMapActivity photoMapActivity) {
        C1346t.f(photoMapActivity, "<this>");
        String[] strArr = a;
        if (b.b(photoMapActivity, (String[]) Arrays.copyOf(strArr, strArr.length))) {
            photoMapActivity.F4();
        } else if (b.d(photoMapActivity, (String[]) Arrays.copyOf(strArr, strArr.length))) {
            photoMapActivity.P4(new f(photoMapActivity));
        } else {
            a.o(photoMapActivity, strArr, 4);
        }
    }
}
