package jp.tokyodisneyresort.portalapp.ui.login;

import D8.User;
import Ka.l;
import L8.Y;
import U7.C1936n;
import U7.C1946s;
import Ua.s;
import Y8.RadioNodeAdvertiseEvent;
import Z7.g;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import androidx.appcompat.app.c;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.apis.exceptions.ApiException;
import jp.tokyodisneyresort.portalapp.domain.realm.RadioNodeTokenRealmObject;
import jp.tokyodisneyresort.portalapp.ui.login.a;
import jp.tokyodisneyresort.portalapp.utils.C0;
import jp.tokyodisneyresort.portalapp.utils.K;
import jp.tokyodisneyresort.portalapp.utils.y0;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;
import p079za.G;
import v7.f;

/* JADX INFO: compiled from: CommonLogin.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\bf\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000fR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\"\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\u00078&@&X¦\u000e¢\u0006\f\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\u0010"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/login/a;", "", "Lc/c;", "", "B0", "()Lc/c;", "requestBluetoothPermissionLauncher", "Lkotlin/Function0;", "Lza/G;", "G", "()LKa/a;", "q", "(LKa/a;)V", "onGrantedBluetoothPermission", "d0", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public interface a {

    /* JADX INFO: renamed from: d0, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.a;

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.login.a$a, reason: collision with other inner class name and from kotlin metadata */
    /* JADX INFO: compiled from: CommonLogin.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/login/a$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/content/Intent;", "a", "(Landroid/content/Context;)Landroid/content/Intent;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion a = new Companion();

        private Companion() {
        }

        public final Intent a(Context context) {
            C1346t.f(context, "context");
            return s.T("prd", "dev", false, 2, null) ? new Intent(context, (Class<?>) LoginActivity.class) : new Intent(context, (Class<?>) LoginOneIDActivity.class);
        }
    }

    /* JADX INFO: compiled from: CommonLogin.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b {
        public static void g(a aVar, c receiver, g gVar) {
            C1346t.f(receiver, "$receiver");
            Intent intent = new Intent();
            intent.putExtra("key_result_cid", gVar != null ? gVar.a() : null);
            intent.putExtra("key_result_ctoken", gVar != null ? gVar.d() : null);
            intent.putExtra("key_result_refresh_token", gVar != null ? gVar.c() : null);
            intent.putExtra("key_result_is_logged_in", gVar != null ? Boolean.valueOf(gVar.f()) : null);
            receiver.setResult(-1, intent);
        }

        public static void h(a aVar, final c receiver, B8.a<User> actionsError, Ka.a<G> retry) {
            C1346t.f(receiver, "$receiver");
            C1346t.f(actionsError, "actionsError");
            C1346t.f(retry, "retry");
            String strH = C1946s.h(actionsError.getError(), receiver, true, null, 4, null);
            Ka.a aVar2 = new Ka.a() { // from class: n9.h
                @Override // Ka.a
                public final Object invoke() {
                    return a.b.i(receiver);
                }
            };
            if (C1946s.T(actionsError.getError()) || C1946s.R(actionsError.getError())) {
                K.H(receiver, null, strH, aVar2, 2, null);
                return;
            }
            String string = receiver.getString(R.string.label_dialog_title_error);
            C1346t.e(string, "getString(...)");
            K.O(receiver, string, strH, retry, aVar2, false, 32, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static G i(c cVar) {
            cVar.finish();
            return G.a;
        }

        public static void j(a aVar, final c receiver, B8.a<User> actionsError) {
            C1346t.f(receiver, "$receiver");
            C1346t.f(actionsError, "actionsError");
            final ApiException apiExceptionA = C1946s.a(actionsError);
            C1346t.d(apiExceptionA, "null cannot be cast to non-null type jp.tokyodisneyresort.portalapp.domain.apis.exceptions.ApiException");
            Y yB = Y.INSTANCE.b(new l() { // from class: n9.f
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return a.b.k(apiExceptionA, receiver, (Y.a) obj);
                }
            });
            yB.g0(new Ka.a() { // from class: n9.g
                @Override // Ka.a
                public final Object invoke() {
                    return a.b.l(receiver);
                }
            });
            yB.N(receiver.getSupportFragmentManager(), "OlcBlurDialogFragment");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static G k(ApiException apiException, c cVar, Y.a build) {
            C1346t.f(build, "$this$build");
            build.f(C1946s.g(apiException.a(), cVar, false, null, 4, null));
            build.c(true);
            return G.a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static G l(c cVar) {
            cVar.finish();
            return G.a;
        }

        public static void m(a aVar, final c receiver, final RadioNodeTokenRealmObject radioNodeTokenRealmObject) {
            C1346t.f(receiver, "$receiver");
            if (radioNodeTokenRealmObject == null || !radioNodeTokenRealmObject.cn()) {
                receiver.finish();
                return;
            }
            aVar.q(new Ka.a() { // from class: n9.i
                @Override // Ka.a
                public final Object invoke() {
                    return a.b.n(receiver, radioNodeTokenRealmObject);
                }
            });
            if (Build.VERSION.SDK_INT < 31 || C1936n.l(receiver, "android.permission.BLUETOOTH_ADVERTISE")) {
                aVar.G().invoke();
            } else if (f.a.c0()) {
                receiver.finish();
            } else {
                y0.c(receiver, aVar.B0());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static G n(c cVar, final RadioNodeTokenRealmObject radioNodeTokenRealmObject) {
            Tb.c<R> cVarF = Tb.c.y(6000L, TimeUnit.MILLISECONDS).f(new C0());
            final l lVar = new l() { // from class: n9.j
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return a.b.o(radioNodeTokenRealmObject, (Long) obj);
                }
            };
            cVarF.v(new Xb.b() { // from class: n9.k
                @Override // Xb.b
                public final void a(Object obj) {
                    a.b.p(lVar, obj);
                }
            });
            cVar.finish();
            return G.a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static G o(RadioNodeTokenRealmObject radioNodeTokenRealmObject, Long l) {
            X8.a.a.b(new RadioNodeAdvertiseEvent(true, radioNodeTokenRealmObject.an()));
            return G.a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void p(l lVar, Object obj) {
            lVar.invoke(obj);
        }
    }

    c.c<String> B0();

    Ka.a<G> G();

    void q(Ka.a<G> aVar);
}
