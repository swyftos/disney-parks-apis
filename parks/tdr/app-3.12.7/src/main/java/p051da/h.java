package p051da;

import Sb.b;
import androidx.core.app.a;
import java.util.Arrays;
import jp.tokyodisneyresort.portalapp.ui.photomap.PhotoMapActivity;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: PhotoMapActivityPermissionsDispatcher.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\"\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0002\u0010\u0006¨\u0006\b"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/photomap/PhotoMapActivity;", "Lza/G;", "a", "(Ljp/tokyodisneyresort/portalapp/ui/photomap/PhotoMapActivity;)V", "", "", "[Ljava/lang/String;", "PERMISSION_ENABLEMYLOCATION", "portalapp_v3.12.7_20261207_prdRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String[] f32962a = {"android.permission.ACCESS_FINE_LOCATION"};

    public static final void a(PhotoMapActivity photoMapActivity) {
        C4448t.f(photoMapActivity, "<this>");
        String[] strArr = f32962a;
        if (b.b(photoMapActivity, (String[]) Arrays.copyOf(strArr, strArr.length))) {
            photoMapActivity.E4();
        } else if (b.d(photoMapActivity, (String[]) Arrays.copyOf(strArr, strArr.length))) {
            photoMapActivity.P4(new g(photoMapActivity));
        } else {
            a.o(photoMapActivity, strArr, 4);
        }
    }
}
