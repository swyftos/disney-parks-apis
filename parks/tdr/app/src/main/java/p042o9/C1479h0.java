package p042o9;

import Sb.a;
import java.lang.ref.WeakReference;
import jp.tokyodisneyresort.portalapp.ui.main.MainActivity;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: renamed from: o9.h0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MainActivityPermissionsDispatcher.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lo9/h0;", "LSb/a;", "Ljp/tokyodisneyresort/portalapp/ui/main/MainActivity;", "target", "<init>", "(Ljp/tokyodisneyresort/portalapp/ui/main/MainActivity;)V", "Ljava/lang/ref/WeakReference;", "a", "Ljava/lang/ref/WeakReference;", "weakTarget", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
final class C1479h0 implements a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final WeakReference<MainActivity> weakTarget;

    public C1479h0(MainActivity target) {
        C1346t.f(target, "target");
        this.weakTarget = new WeakReference<>(target);
    }
}
