package p128j9;

import K8.Z;
import Ka.l;
import android.content.Context;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.utils.U;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p311xa.C5733n;
import p337za.G;

/* JADX INFO: compiled from: CameraImageReadable.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lj9/e;", "", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface e {

    /* JADX INFO: compiled from: CameraImageReadable.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        public static Z c(e eVar, final Context context, Ka.a<G> onCancel) {
            C4448t.f(context, "context");
            C4448t.f(onCancel, "onCancel");
            Z zB = Z.INSTANCE.b(new l() { // from class: j9.c
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return e.a.d(context, (Z.a) obj);
                }
            });
            zB.p(new l() { // from class: j9.d
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return e.a.e(context, (String) obj);
                }
            });
            zB.f0(onCancel);
            return zB;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static G d(Context context, Z.a build) {
            C4448t.f(build, "$this$build");
            build.f(context.getString(R$string.label_error_camera_permission_denied));
            build.c(true);
            String string = context.getString(R$string.label_to_setting);
            C4448t.e(string, "getString(...)");
            build.a(string, Z.b.TERTIARY);
            return G.f62060a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static G e(Context context, String it) {
            C4448t.f(it, "it");
            U.a(context);
            return G.f62060a;
        }

        public static boolean f(e eVar, Context context) {
            C4448t.f(context, "context");
            return C5733n.k(context, "android.permission.CAMERA");
        }
    }
}
