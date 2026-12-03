package jp.tokyodisneyresort.portalapp.utils;

import D8.User;
import android.content.Context;
import com.disney.id.android.OptionalConfigs;
import com.disney.id.android.Token;
import com.disney.id.android.UpdateProfileCallbackData;
import java.net.URL;
import jp.tokyodisneyresort.portalapp.OlcApplication;
import jp.tokyodisneyresort.portalapp.R;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p070x8.o4;

/* JADX INFO: compiled from: OneIDWrapper.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ#\u0010\u0010\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u0010\u0010\u0011J3\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00122\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ'\u0010 \u001a\u00020\b2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00062\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\b0\u001e¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\b¢\u0006\u0004\b\"\u0010\u0003¨\u0006#"}, d2 = {"Ljp/tokyodisneyresort/portalapp/utils/l0;", "", "<init>", "()V", "Lcom/disney/id/android/E;", "delegate", "Lcom/disney/id/android/Q;", "stateListener", "Lza/G;", "a", "(Lcom/disney/id/android/E;Lcom/disney/id/android/Q;)V", "Landroid/content/Context;", "context", "Lcom/disney/id/android/u;", "Lcom/disney/id/android/UpdateProfileCallbackData;", "callback", "c", "(Landroid/content/Context;Lcom/disney/id/android/u;)V", "Lcom/disney/id/android/Token;", "token", "Lw8/q;", "LD8/O;", "asyncDispatcher", "Lx8/o4;", "actionCreator", "Lw7/U;", "gaTracker", "e", "(Lcom/disney/id/android/Token;Lw8/q;Lx8/o4;Lw7/U;)V", "initializeOneIDListener", "Lkotlin/Function0;", "action", "b", "(Lcom/disney/id/android/Q;LKa/a;)V", "d", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class l0 {
    public static final l0 a = new l0();

    /* JADX INFO: compiled from: OneIDWrapper.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/l0$a", "Lcom/disney/id/android/Q;", "Lcom/disney/id/android/P;", "state", "Lza/G;", "a", "(Lcom/disney/id/android/P;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class a implements com.disney.id.android.Q {
        final /* synthetic */ com.disney.id.android.Q a;
        final /* synthetic */ Ka.a<p079za.G> b;

        a(com.disney.id.android.Q q, Ka.a<p079za.G> aVar) {
            this.a = q;
            this.b = aVar;
        }

        public void a(com.disney.id.android.P state) {
            C1346t.f(state, "state");
            com.disney.id.android.Q q = this.a;
            if (q != null) {
                q.a(state);
            }
            if (state == com.disney.id.android.P.b) {
                this.b.invoke();
            }
        }
    }

    private l0() {
    }

    public final void a(com.disney.id.android.E delegate, com.disney.id.android.Q stateListener) {
        C1346t.f(delegate, "delegate");
        C1346t.f(stateListener, "stateListener");
        Context contextA = OlcApplication.g.a();
        com.disney.id.android.p.c cVar = com.disney.id.android.p.c.f;
        String string = contextA.getString(R.string.disney_one_id_client_id);
        C1346t.e(string, "getString(...)");
        String string2 = contextA.getString(R.string.LANG_PREF);
        C1346t.e(string2, "getString(...)");
        com.disney.id.android.p.b.f(com.disney.id.android.p.w, new com.disney.id.android.d(cVar, string, string2, new URL("https://contents-portal.tokyodisneyresort.jp/public/disney-account/css/tdr.css"), (com.disney.id.android.p.d) null, 16, (C1338k) null), delegate, contextA, (String) null, stateListener, 8, (Object) null);
    }

    public final void b(com.disney.id.android.Q initializeOneIDListener, Ka.a<p079za.G> action) {
        C1346t.f(action, "action");
        try {
            action.invoke();
        } catch (Exception unused) {
            a(B9.a.a, new a(initializeOneIDListener, action));
        }
    }

    public final void c(Context context, com.disney.id.android.u<UpdateProfileCallbackData> callback) {
        C1346t.f(context, "context");
        C1346t.f(callback, "callback");
        com.disney.id.android.p.S(com.disney.id.android.p.w.g(), context, callback, (OptionalConfigs) null, 4, (Object) null);
    }

    public final void d() {
        com.disney.id.android.p pVarG = com.disney.id.android.p.w.g();
        if (!pVarG.I()) {
            pVarG = null;
        }
        if (pVarG != null) {
            com.disney.id.android.p.U(pVarG, (OptionalConfigs) null, 1, (Object) null);
        } else {
            X8.a.a.b(Y8.y.a);
        }
    }

    public final void e(Token token, p066w8.q<User> asyncDispatcher, o4 actionCreator, w7.U gaTracker) {
        C1346t.f(token, "token");
        C1346t.f(asyncDispatcher, "asyncDispatcher");
        C1346t.f(actionCreator, "actionCreator");
        C1346t.f(gaTracker, "gaTracker");
        String swid = token.getSwid();
        String accessToken = token.getAccessToken();
        if (swid == null || accessToken == null) {
            return;
        }
        p066w8.q.g(asyncDispatcher, new Ka.a[]{actionCreator.c0(swid, accessToken)}, p066w8.u.FULL_SCREEN, null, 4, null);
        gaTracker.D0();
    }
}
