package jp.tokyodisneyresort.portalapp.utils;

import X8.ShowDialogEvent;
import android.content.Context;
import jp.tokyodisneyresort.portalapp.R$string;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: RadioNodeUtil.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a%\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroid/content/Context;", "context", "Lc/c;", "", "requestPermissionResultLauncher", "Lza/G;", "c", "(Landroid/content/Context;Lc/c;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class A0 {
    public static final void c(final Context context, final p027c.c<String> requestPermissionResultLauncher) {
        C4448t.f(context, "context");
        C4448t.f(requestPermissionResultLauncher, "requestPermissionResultLauncher");
        K8.Z zB = K8.Z.INSTANCE.b(new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.utils.y0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return A0.d(context, (K8.Z.a) obj);
            }
        });
        zB.g0(new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.utils.z0
            @Override // Ka.a
            public final Object invoke() {
                return A0.e(requestPermissionResultLauncher);
            }
        });
        W8.a.f12775a.b(new ShowDialogEvent(zB, "OlcBlurDialogFragment"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G d(Context context, K8.Z.a build) {
        C4448t.f(build, "$this$build");
        build.c(true);
        build.f(context.getString(R$string.label_bluetooth_permission_explanation_dialog_description));
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G e(p027c.c cVar) {
        p230r7.g.f51057a.C0(true);
        cVar.a("android.permission.BLUETOOTH_ADVERTISE");
        return p337za.G.f62060a;
    }
}
