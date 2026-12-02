package jp.tokyodisneyresort.portalapp.utils;

import android.content.Context;
import androidx.fragment.app.FragmentManager;
import com.disney.id.android.OneIDError;
import com.disney.id.android.OptionalConfigs;
import com.disney.id.android.TokenCallbackData;
import com.disney.id.android.UpdateProfileCallbackData;
import java.util.Date;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.apis.exceptions.ApiException;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.utils.h0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: OneIDSDKListener.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u0000 \f2\u00020\u0001:\u0001\rJ\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\n¨\u0006\u000e"}, d2 = {"Ljp/tokyodisneyresort/portalapp/utils/h0;", "", "Lcom/disney/id/android/TokenCallbackData;", "data", "Lza/G;", "j", "(Lcom/disney/id/android/TokenCallbackData;)V", "N0", "Lcom/disney/id/android/UpdateProfileCallbackData;", "t0", "(Lcom/disney/id/android/UpdateProfileCallbackData;)V", "W", "f0", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public interface InterfaceC1284h0 {

    /* JADX INFO: renamed from: f0, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.a;

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.utils.h0$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: OneIDSDKListener.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Ljp/tokyodisneyresort/portalapp/utils/h0$a;", "", "<init>", "()V", "", "", "b", "Ljava/util/List;", "a", "()Ljava/util/List;", "ONE_ID_NETWORK_ERROR_CODES", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion a = new Companion();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private static final List<String> ONE_ID_NETWORK_ERROR_CODES = C1321q.n("NO_CONNECTION", "TIMED_OUT", "UNKNOWN_ERROR");

        private Companion() {
        }

        public final List<String> a() {
            return ONE_ID_NETWORK_ERROR_CODES;
        }
    }

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.utils.h0$b */
    /* JADX INFO: compiled from: OneIDSDKListener.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b {

        /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.utils.h0$b$a */
        /* JADX INFO: compiled from: OneIDSDKListener.kt */
        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/h0$b$a", "Lcom/disney/id/android/u;", "Lcom/disney/id/android/UpdateProfileCallbackData;", "data", "Lza/G;", "h", "(Lcom/disney/id/android/UpdateProfileCallbackData;)V", "e", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a implements com.disney.id.android.u<UpdateProfileCallbackData> {
            final /* synthetic */ InterfaceC1284h0 a;
            final /* synthetic */ Context b;

            a(InterfaceC1284h0 interfaceC1284h0, Context context) {
                this.a = interfaceC1284h0;
                this.b = context;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final p079za.G f() {
                return p079za.G.a;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final p079za.G g() {
                return p079za.G.a;
            }

            /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
            public void b(UpdateProfileCallbackData data) {
                C1346t.f(data, "data");
                OneIDError error = data.getError();
                if (C1346t.a(error != null ? error.getCode() : null, "NOT_LOGGED_IN")) {
                    K.s(this.b, new ApiException(C1321q.e(new O7.a("error.invalidRefreshToken", (String) null, (String) null, (String) null, (Date) null, (Date) null, 62, (C1338k) null))), new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.utils.j0
                        @Override // Ka.a
                        public final Object invoke() {
                            return InterfaceC1284h0.b.a.f();
                        }
                    }, new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.utils.k0
                        @Override // Ka.a
                        public final Object invoke() {
                            return InterfaceC1284h0.b.a.g();
                        }
                    }, null, null, false, 112, null);
                }
                this.a.W(data);
            }

            /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
            public void a(UpdateProfileCallbackData data) {
                C1346t.f(data, "data");
                this.a.t0(data);
            }
        }

        /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.utils.h0$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: OneIDSDKListener.kt */
        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/h0$b$b", "Lcom/disney/id/android/u;", "Lcom/disney/id/android/TokenCallbackData;", "data", "Lza/G;", "d", "(Lcom/disney/id/android/TokenCallbackData;)V", "c", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class C0165b implements com.disney.id.android.u<TokenCallbackData> {
            final /* synthetic */ InterfaceC1284h0 a;

            C0165b(InterfaceC1284h0 interfaceC1284h0) {
                this.a = interfaceC1284h0;
            }

            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public void b(TokenCallbackData data) {
                C1346t.f(data, "data");
                this.a.N0(data);
            }

            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public void a(TokenCallbackData data) {
                C1346t.f(data, "data");
                this.a.j(data);
            }
        }

        public static void b(InterfaceC1284h0 interfaceC1284h0, Context context, w7.U gaTracker) {
            C1346t.f(context, "context");
            C1346t.f(gaTracker, "gaTracker");
            gaTracker.w1("ChangeUserInfo");
            l0.a.c(context, new a(interfaceC1284h0, context));
        }

        public static void c(InterfaceC1284h0 interfaceC1284h0, TokenCallbackData data) {
            C1346t.f(data, "data");
        }

        public static void d(InterfaceC1284h0 interfaceC1284h0, UpdateProfileCallbackData data) {
            C1346t.f(data, "data");
        }

        public static void e(InterfaceC1284h0 interfaceC1284h0, TokenCallbackData data) {
            C1346t.f(data, "data");
        }

        public static void f(InterfaceC1284h0 interfaceC1284h0, UpdateProfileCallbackData data) {
            C1346t.f(data, "data");
        }

        public static void g(InterfaceC1284h0 interfaceC1284h0) {
            com.disney.id.android.p.G(com.disney.id.android.p.w.g(), new C0165b(interfaceC1284h0), (OptionalConfigs) null, false, 6, (Object) null);
        }

        public static void h(InterfaceC1284h0 interfaceC1284h0, final Context context, FragmentManager fragmentManager) {
            C1346t.f(context, "context");
            C1346t.f(fragmentManager, "fragmentManager");
            L8.Y.INSTANCE.b(new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.utils.i0
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return InterfaceC1284h0.b.i(context, (L8.Y.a) obj);
                }
            }).N(fragmentManager, "OlcBlurDialogFragment");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static p079za.G i(Context context, L8.Y.a build) {
            C1346t.f(build, "$this$build");
            build.i(context.getString(R.string.label_dialog_oneid_sdk_error_title));
            build.f(context.getString(R.string.label_dialog_oneid_sdk_error_message));
            build.c(true);
            return p079za.G.a;
        }
    }

    void N0(TokenCallbackData data);

    void W(UpdateProfileCallbackData data);

    void j(TokenCallbackData data);

    void t0(UpdateProfileCallbackData data);
}
