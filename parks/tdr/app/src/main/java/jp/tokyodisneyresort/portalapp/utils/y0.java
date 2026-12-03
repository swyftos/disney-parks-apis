package jp.tokyodisneyresort.portalapp.utils;

import Y8.ShowDialogEvent;
import android.content.Context;
import jp.tokyodisneyresort.portalapp.R;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: RadioNodeUtil.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a%\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroid/content/Context;", "context", "Lc/c;", "", "requestPermissionResultLauncher", "Lza/G;", "c", "(Landroid/content/Context;Lc/c;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class y0 {
    public static final void c(final Context context, final c.c<String> requestPermissionResultLauncher) {
        C1346t.f(context, "context");
        C1346t.f(requestPermissionResultLauncher, "requestPermissionResultLauncher");
        L8.Y yB = L8.Y.INSTANCE.b(new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.utils.w0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return y0.d(context, (L8.Y.a) obj);
            }
        });
        yB.g0(new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.utils.x0
            @Override // Ka.a
            public final Object invoke() {
                return y0.e(requestPermissionResultLauncher);
            }
        });
        X8.a.a.b(new ShowDialogEvent(yB, "OlcBlurDialogFragment"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G d(Context context, L8.Y.a build) {
        C1346t.f(build, "$this$build");
        build.c(true);
        build.f(context.getString(R.string.label_bluetooth_permission_explanation_dialog_description));
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G e(c.c cVar) {
        v7.f.a.C0(true);
        cVar.a("android.permission.BLUETOOTH_ADVERTISE");
        return p079za.G.a;
    }
}
