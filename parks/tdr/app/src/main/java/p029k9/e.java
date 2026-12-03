package p029k9;

import Ka.l;
import L8.Y;
import U7.C1936n;
import android.content.Context;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.utils.S;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;
import p079za.G;

/* JADX INFO: compiled from: CameraImageReadable.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lk9/e;", "", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public interface e {

    /* JADX INFO: compiled from: CameraImageReadable.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class a {
        public static Y c(e eVar, final Context context, Ka.a<G> onCancel) {
            C1346t.f(context, "context");
            C1346t.f(onCancel, "onCancel");
            Y yB = Y.INSTANCE.b(new l() { // from class: k9.c
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return e.a.d(context, (Y.a) obj);
                }
            });
            yB.o(new l() { // from class: k9.d
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return e.a.e(context, (String) obj);
                }
            });
            yB.f0(onCancel);
            return yB;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static G d(Context context, Y.a build) {
            C1346t.f(build, "$this$build");
            build.f(context.getString(R.string.label_error_camera_permission_denied));
            build.c(true);
            String string = context.getString(R.string.label_to_setting);
            C1346t.e(string, "getString(...)");
            build.a(string, Y.b.TERTIARY);
            return G.a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static G e(Context context, String it) {
            C1346t.f(it, "it");
            S.a(context);
            return G.a;
        }

        public static boolean f(e eVar, Context context) {
            C1346t.f(context, "context");
            return C1936n.l(context, "android.permission.CAMERA");
        }
    }
}
