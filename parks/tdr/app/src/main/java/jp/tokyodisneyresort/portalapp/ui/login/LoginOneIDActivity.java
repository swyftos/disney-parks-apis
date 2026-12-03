package jp.tokyodisneyresort.portalapp.ui.login;

import B8.a;
import D8.User;
import I8.q0;
import Ka.l;
import L8.I;
import L8.Y;
import Tb.h;
import U7.C1946s;
import Y8.y;
import Z7.g;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import androidx.activity.B;
import androidx.activity.D;
import androidx.lifecycle.m;
import c.c;
import com.disney.id.android.GuestCallbackData;
import com.disney.id.android.OneIDError;
import com.disney.id.android.OptionalConfigs;
import com.disney.id.android.P;
import com.disney.id.android.Q;
import com.disney.id.android.Token;
import com.disney.id.android.TokenCallbackData;
import com.disney.id.android.p;
import com.disney.id.android.u;
import java.util.Arrays;
import java.util.Date;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.apis.exceptions.ApiException;
import jp.tokyodisneyresort.portalapp.domain.realm.RadioNodeTokenRealmObject;
import jp.tokyodisneyresort.portalapp.domain.realm.UserInfoRealmObject;
import jp.tokyodisneyresort.portalapp.ui.login.LoginOneIDActivity;
import jp.tokyodisneyresort.portalapp.ui.webview.TpsWebView;
import jp.tokyodisneyresort.portalapp.utils.C0;
import jp.tokyodisneyresort.portalapp.utils.K;
import jp.tokyodisneyresort.portalapp.utils.l0;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p066w8.RequestStatus;
import p066w8.q;
import p066w8.s;
import p070x8.o4;
import p079za.G;
import w7.d;

/* JADX INFO: compiled from: LoginOneIDActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000o\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\b\u0006*\u0001E\u0018\u00002\u00020\u00012\u00020\u0002:\u0001IB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J%\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\r\u001a\u00020\n2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\u0004J\u0019\u0010\u0012\u001a\u00020\n2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\nH\u0014¢\u0006\u0004\b\u0014\u0010\u0004J\u000f\u0010\u0015\u001a\u00020\nH\u0014¢\u0006\u0004\b\u0015\u0010\u0004J\u0011\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\"\u0010 \u001a\u00020\u00198\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u0016\u0010$\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010&\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010#R\"\u0010.\u001a\u00020'8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R.\u00107\u001a\b\u0012\u0004\u0012\u00020\b0/8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b0\u00101\u0012\u0004\b6\u0010\u0004\u001a\u0004\b2\u00103\"\u0004\b4\u00105R \u0010=\u001a\b\u0012\u0004\u0012\u00020\u0005088\u0016X\u0096\u0004¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<R(\u0010D\u001a\b\u0012\u0004\u0012\u00020\n0>8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\b\"\u0010A\"\u0004\bB\u0010CR\u0014\u0010H\u001a\u00020E8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010G¨\u0006J"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/login/LoginOneIDActivity;", "LI8/q0;", "Ljp/tokyodisneyresort/portalapp/ui/login/a;", "<init>", "()V", "", "descriptionText", "LB8/a;", "LD8/O;", "actionsError", "Lza/G;", "U5", "(Ljava/lang/String;LB8/a;)V", "I5", "(LB8/a;)V", "S5", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onResume", "onPause", "Landroid/view/View;", "V2", "()Landroid/view/View;", "Lic/b;", "F", "Lic/b;", "i5", "()Lic/b;", "H5", "(Lic/b;)V", "subscription", "", "G", "Z", "isRefreshTokenExpired", "H", "isRetryRequesting", "Lx8/o4;", "I", "Lx8/o4;", "j5", "()Lx8/o4;", "setUserActions", "(Lx8/o4;)V", "userActions", "Lw8/q;", "J", "Lw8/q;", "k5", "()Lw8/q;", "setUserAsyncDispatcher", "(Lw8/q;)V", "getUserAsyncDispatcher$annotations", "userAsyncDispatcher", "Lc/c;", "V", "Lc/c;", "B0", "()Lc/c;", "requestBluetoothPermissionLauncher", "Lkotlin/Function0;", "W", "LKa/a;", "()LKa/a;", "q", "(LKa/a;)V", "onGrantedBluetoothPermission", "jp/tokyodisneyresort/portalapp/ui/login/LoginOneIDActivity$b", "X", "Ljp/tokyodisneyresort/portalapp/ui/login/LoginOneIDActivity$b;", "loginGuestCallbackData", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class LoginOneIDActivity extends q0 implements jp.tokyodisneyresort.portalapp.ui.login.a {

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public ic.b subscription;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    private boolean isRefreshTokenExpired;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private boolean isRetryRequesting;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    @o7.a
    public o4 userActions;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    @o7.a
    public q<User> userAsyncDispatcher;

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
    private final c<String> requestBluetoothPermissionLauncher = registerForActivityResult(new d.c(), new c.b() { // from class: n9.P
        public final void a(Object obj) {
            LoginOneIDActivity.F5(this.a, ((Boolean) obj).booleanValue());
        }
    });

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    private Ka.a<G> onGrantedBluetoothPermission = new Ka.a() { // from class: n9.Q
        @Override // Ka.a
        public final Object invoke() {
            return LoginOneIDActivity.o5();
        }
    };

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    private final b loginGuestCallbackData = new b();

    /* JADX INFO: compiled from: LoginOneIDActivity.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000b¨\u0006\f"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/login/LoginOneIDActivity$a;", "Lcom/disney/id/android/Q;", "", "oneIDExecType", "<init>", "(Ljp/tokyodisneyresort/portalapp/ui/login/LoginOneIDActivity;Ljava/lang/String;)V", "Lcom/disney/id/android/P;", "state", "Lza/G;", "a", "(Lcom/disney/id/android/P;)V", "Ljava/lang/String;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public final class a implements Q {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final String oneIDExecType;
        final /* synthetic */ LoginOneIDActivity b;

        /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.login.LoginOneIDActivity$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: LoginOneIDActivity.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public /* synthetic */ class C0117a {
            public static final /* synthetic */ int[] a;

            static {
                int[] iArr = new int[P.values().length];
                try {
                    iArr[P.a.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[P.b.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[P.d.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                a = iArr;
            }
        }

        public a(LoginOneIDActivity loginOneIDActivity, String oneIDExecType) {
            C1346t.f(oneIDExecType, "oneIDExecType");
            this.b = loginOneIDActivity;
            this.oneIDExecType = oneIDExecType;
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        public void a(P state) {
            C1346t.f(state, "state");
            if (!C1346t.a(this.oneIDExecType, "one_id_type_launch_login")) {
                if (state != P.b) {
                    this.b.S5();
                    return;
                }
                return;
            }
            int i = C0117a.a[state.ordinal()];
            if (i == 1) {
                LoginOneIDActivity loginOneIDActivity = this.b;
                loginOneIDActivity.x4(loginOneIDActivity);
            } else if (i == 2) {
                this.b.o();
            } else if (i != 3) {
                this.b.o();
                this.b.finish();
            } else {
                this.b.o();
                this.b.S5();
            }
        }

        public /* synthetic */ a(LoginOneIDActivity loginOneIDActivity, String str, int i, C1338k c1338k) {
            this(loginOneIDActivity, (i & 1) != 0 ? "" : str);
        }
    }

    /* JADX INFO: compiled from: LoginOneIDActivity.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/login/LoginOneIDActivity$b", "Lcom/disney/id/android/u;", "Lcom/disney/id/android/GuestCallbackData;", "data", "Lza/G;", "d", "(Lcom/disney/id/android/GuestCallbackData;)V", "c", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b implements u<GuestCallbackData> {

        /* JADX INFO: compiled from: LoginOneIDActivity.kt */
        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/login/LoginOneIDActivity$b$a", "Lcom/disney/id/android/u;", "Lcom/disney/id/android/TokenCallbackData;", "data", "Lza/G;", "h", "(Lcom/disney/id/android/TokenCallbackData;)V", "e", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a implements u<TokenCallbackData> {
            final /* synthetic */ LoginOneIDActivity a;

            a(LoginOneIDActivity loginOneIDActivity) {
                this.a = loginOneIDActivity;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final G f() {
                return G.a;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final G g() {
                return G.a;
            }

            /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
            public void b(TokenCallbackData data) {
                C1346t.f(data, "data");
                OneIDError error = data.getError();
                if (C1346t.a(error != null ? error.getCode() : null, "NOT_LOGGED_IN")) {
                    K.s(this.a, new ApiException(C1321q.e(new O7.a("error.invalidRefreshToken", (String) null, (String) null, (String) null, (Date) null, (Date) null, 62, (C1338k) null))), new Ka.a() { // from class: n9.r0
                        @Override // Ka.a
                        public final Object invoke() {
                            return LoginOneIDActivity.b.a.f();
                        }
                    }, new Ka.a() { // from class: n9.s0
                        @Override // Ka.a
                        public final Object invoke() {
                            return LoginOneIDActivity.b.a.g();
                        }
                    }, null, null, false, 112, null);
                }
                this.a.finish();
            }

            /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
            public void a(TokenCallbackData data) {
                C1346t.f(data, "data");
                Token token = data.getToken();
                if (token == null) {
                    this.a.finish();
                } else {
                    LoginOneIDActivity loginOneIDActivity = this.a;
                    l0.a.e(token, loginOneIDActivity.k5(), loginOneIDActivity.j5(), loginOneIDActivity.X2());
                }
            }
        }

        b() {
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(GuestCallbackData data) {
            C1346t.f(data, "data");
            OneIDError error = data.getError();
            String code = error != null ? error.getCode() : null;
            if (C1346t.a(code, "USER_CANCELLED") || C1346t.a(code, "TIMED_OUT")) {
                LoginOneIDActivity.this.finish();
            } else {
                LoginOneIDActivity.this.finish();
            }
        }

        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void a(GuestCallbackData data) {
            C1346t.f(data, "data");
            p.G(p.w.g(), new a(LoginOneIDActivity.this), (OptionalConfigs) null, false, 6, (Object) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void A5(l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G B5(final LoginOneIDActivity loginOneIDActivity, RequestStatus requestStatus) {
        s progress = requestStatus.getProgress();
        p066w8.u displayType = requestStatus.getDisplayType();
        p066w8.u uVar = p066w8.u.FULL_SCREEN;
        if (displayType == uVar && progress == s.REQUESTING) {
            loginOneIDActivity.x4(loginOneIDActivity);
        } else if (displayType == uVar && progress == s.SUCCEEDED) {
            loginOneIDActivity.o();
            if (loginOneIDActivity.isRetryRequesting) {
                final B8.a<User> aVarF = ((User) loginOneIDActivity.g3().getUserStore().b()).f();
                if (aVarF != null) {
                    loginOneIDActivity.Q5(loginOneIDActivity, aVarF, new Ka.a() { // from class: n9.V
                        @Override // Ka.a
                        public final Object invoke() {
                            return LoginOneIDActivity.C5(this.a, aVarF);
                        }
                    });
                } else {
                    loginOneIDActivity.finish();
                }
            }
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G C5(LoginOneIDActivity loginOneIDActivity, B8.a aVar) {
        loginOneIDActivity.isRetryRequesting = true;
        q<User> qVarK5 = loginOneIDActivity.k5();
        Ka.a[] aVarArrA = aVar.a();
        q.g(qVarK5, (Ka.a[]) Arrays.copyOf(aVarArrA, aVarArrA.length), p066w8.u.FULL_SCREEN, null, 4, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void D5(l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G E5(LoginOneIDActivity loginOneIDActivity, g gVar) {
        if (!gVar.f()) {
            loginOneIDActivity.isRefreshTokenExpired = false;
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void F5(LoginOneIDActivity loginOneIDActivity, boolean z) {
        if (z) {
            loginOneIDActivity.G().invoke();
        } else {
            loginOneIDActivity.finish();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void I5(B8.a<User> actionsError) {
        final String strH = C1946s.h(actionsError.getError(), this, false, null, 6, null);
        if (C1946s.P(actionsError.getError())) {
            final Y yB = Y.INSTANCE.b(new l() { // from class: n9.b0
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return LoginOneIDActivity.J5(strH, this, (Y.a) obj);
                }
            });
            yB.o(new l() { // from class: n9.c0
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return LoginOneIDActivity.K5(yB, this, (String) obj);
                }
            });
            yB.g0(new Ka.a() { // from class: n9.d0
                @Override // Ka.a
                public final Object invoke() {
                    return LoginOneIDActivity.L5(this.a);
                }
            });
            yB.N(getSupportFragmentManager(), "OlcBlurDialogFragment");
            return;
        }
        if (C1946s.p(actionsError.getError()) || C1946s.q(actionsError.getError()) || C1946s.r(actionsError.getError())) {
            Y yB2 = Y.INSTANCE.b(new l() { // from class: n9.e0
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return LoginOneIDActivity.M5(strH, (Y.a) obj);
                }
            });
            yB2.g0(new Ka.a() { // from class: n9.f0
                @Override // Ka.a
                public final Object invoke() {
                    return LoginOneIDActivity.N5(this.a);
                }
            });
            yB2.N(getSupportFragmentManager(), "OlcBlurDialogFragment");
        } else {
            if (!C1946s.R(actionsError.getError())) {
                U5(C1946s.h(actionsError.getError(), this, false, null, 6, null), actionsError);
                return;
            }
            final String strH2 = C1946s.h(actionsError.getError(), this, false, null, 4, null);
            Y yB3 = Y.INSTANCE.b(new l() { // from class: n9.g0
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return LoginOneIDActivity.O5(this.a, strH2, (Y.a) obj);
                }
            });
            yB3.g0(new Ka.a() { // from class: n9.i0
                @Override // Ka.a
                public final Object invoke() {
                    return LoginOneIDActivity.P5(this.a);
                }
            });
            yB3.N(getSupportFragmentManager(), "OlcBlurDialogFragment");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G J5(String str, LoginOneIDActivity loginOneIDActivity, Y.a build) {
        C1346t.f(build, "$this$build");
        build.f(str);
        build.c(true);
        String string = loginOneIDActivity.getString(R.string.label_dialog_button_store);
        C1346t.e(string, "getString(...)");
        build.a(string, Y.b.TERTIARY);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G K5(Y y, LoginOneIDActivity loginOneIDActivity, String it) {
        C1346t.f(it, "it");
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse(y.getString(R.string.store_uri, new Object[]{loginOneIDActivity.getPackageName()})));
        y.startActivity(intent);
        loginOneIDActivity.finish();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G L5(LoginOneIDActivity loginOneIDActivity) {
        loginOneIDActivity.finish();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G M5(String str, Y.a build) {
        C1346t.f(build, "$this$build");
        build.f(str);
        build.c(true);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G N5(LoginOneIDActivity loginOneIDActivity) {
        loginOneIDActivity.finish();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G O5(LoginOneIDActivity loginOneIDActivity, String str, Y.a build) {
        C1346t.f(build, "$this$build");
        build.i(loginOneIDActivity.getString(R.string.label_dialog_title_error));
        build.f(str);
        build.c(true);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G P5(LoginOneIDActivity loginOneIDActivity) {
        loginOneIDActivity.finish();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void S5() {
        Y.INSTANCE.b(new l() { // from class: n9.j0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return LoginOneIDActivity.T5(this.a, (Y.a) obj);
            }
        }).N(getSupportFragmentManager(), "OlcBlurDialogFragment");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G T5(LoginOneIDActivity loginOneIDActivity, Y.a build) {
        C1346t.f(build, "$this$build");
        build.i(loginOneIDActivity.getString(R.string.label_dialog_oneid_sdk_error_title));
        build.f(loginOneIDActivity.getString(R.string.label_dialog_oneid_sdk_error_message));
        build.c(true);
        return G.a;
    }

    private final void U5(final String descriptionText, final B8.a<User> actionsError) {
        Y yB = Y.INSTANCE.b(new l() { // from class: n9.X
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return LoginOneIDActivity.V5(this.a, descriptionText, (Y.a) obj);
            }
        });
        yB.o(new l() { // from class: n9.Y
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return LoginOneIDActivity.W5(this.a, actionsError, (String) obj);
            }
        });
        yB.g0(new Ka.a() { // from class: n9.Z
            @Override // Ka.a
            public final Object invoke() {
                return LoginOneIDActivity.X5(this.a);
            }
        });
        yB.N(getSupportFragmentManager(), "OlcBlurDialogFragment");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G V5(LoginOneIDActivity loginOneIDActivity, String str, Y.a build) {
        C1346t.f(build, "$this$build");
        build.i(loginOneIDActivity.getString(R.string.label_snack_bar_title_error));
        build.f(str);
        build.c(true);
        String string = loginOneIDActivity.getString(R.string.label_reload);
        C1346t.e(string, "getString(...)");
        build.a(string, Y.b.PRIMARY);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G W5(LoginOneIDActivity loginOneIDActivity, B8.a aVar, String it) {
        C1346t.f(it, "it");
        q<User> qVarK5 = loginOneIDActivity.k5();
        Ka.a[] aVarArrA = aVar.a();
        q.g(qVarK5, (Ka.a[]) Arrays.copyOf(aVarArrA, aVarArrA.length), null, null, 6, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G X5(LoginOneIDActivity loginOneIDActivity) {
        loginOneIDActivity.finish();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G l5() {
        l0.a.d();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G m5(LoginOneIDActivity loginOneIDActivity) {
        p.N(p.w.g(), loginOneIDActivity, (String) null, loginOneIDActivity.loginGuestCallbackData, (OptionalConfigs) null, 10, (Object) null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G n5(LoginOneIDActivity loginOneIDActivity, B addCallback) {
        C1346t.f(addCallback, "$this$addCallback");
        Intent intent = new Intent();
        intent.putExtra("key_result_error_for_tps", TpsWebView.a.CANCEL.getCode());
        loginOneIDActivity.setResult(0, intent);
        loginOneIDActivity.finish();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G o5() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void p5(l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean q5(UserInfoRealmObject userInfoRealmObject) {
        return Boolean.valueOf(userInfoRealmObject != null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean r5(l lVar, Object obj) {
        return (Boolean) lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G s5(final LoginOneIDActivity loginOneIDActivity, UserInfoRealmObject userInfoRealmObject) {
        if (!loginOneIDActivity.isRefreshTokenExpired) {
            loginOneIDActivity.G5(loginOneIDActivity, ((User) loginOneIDActivity.g3().getUserStore().b()).getLoginSession());
            final B8.a<User> aVarF = ((User) loginOneIDActivity.g3().getUserStore().b()).f();
            if (aVarF != null) {
                loginOneIDActivity.Q5(loginOneIDActivity, aVarF, new Ka.a() { // from class: n9.a0
                    @Override // Ka.a
                    public final Object invoke() {
                        return LoginOneIDActivity.t5(this.a, aVarF);
                    }
                });
            } else {
                loginOneIDActivity.Y5(loginOneIDActivity, ((User) loginOneIDActivity.g3().getUserStore().b()).getRadioNodeToken());
            }
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G t5(LoginOneIDActivity loginOneIDActivity, B8.a aVar) {
        loginOneIDActivity.isRetryRequesting = true;
        q<User> qVarK5 = loginOneIDActivity.k5();
        Ka.a[] aVarArrA = aVar.a();
        q.g(qVarK5, (Ka.a[]) Arrays.copyOf(aVarArrA, aVarArrA.length), p066w8.u.FULL_SCREEN, null, 4, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u5(l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G v5(LoginOneIDActivity loginOneIDActivity, y yVar) {
        q.g(loginOneIDActivity.k5(), new Ka.a[]{loginOneIDActivity.j5().j0()}, null, null, 6, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void w5(l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean x5(B8.a aVar) {
        return Boolean.valueOf(aVar != null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean y5(l lVar, Object obj) {
        return (Boolean) lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G z5(LoginOneIDActivity loginOneIDActivity, B8.a aVar) {
        q.g(loginOneIDActivity.k5(), new Ka.a[]{loginOneIDActivity.j5().B()}, null, null, 6, null);
        Log.e("LoginActivity", aVar.getError().getMessage(), aVar.getError());
        I loadingDialogFragment = loginOneIDActivity.getLoadingDialogFragment();
        if (loadingDialogFragment != null) {
            loadingDialogFragment.P(true);
        }
        loginOneIDActivity.E0(null);
        if (C1946s.Q(aVar.getError())) {
            C1346t.c(aVar);
            loginOneIDActivity.R5(loginOneIDActivity, aVar);
        } else if (C1946s.s(aVar.getError())) {
            String strH = C1946s.h(aVar.getError(), loginOneIDActivity, false, Integer.valueOf(R.string.label_error_server_unavailable), 2, null);
            C1346t.c(aVar);
            loginOneIDActivity.U5(strH, aVar);
        } else {
            C1346t.c(aVar);
            loginOneIDActivity.I5(aVar);
        }
        return G.a;
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.login.a
    public c<String> B0() {
        return this.requestBluetoothPermissionLauncher;
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.login.a
    public Ka.a<G> G() {
        return this.onGrantedBluetoothPermission;
    }

    public void G5(androidx.appcompat.app.c cVar, g gVar) {
        jp.tokyodisneyresort.portalapp.ui.login.a.b.g(this, cVar, gVar);
    }

    public final void H5(ic.b bVar) {
        C1346t.f(bVar, "<set-?>");
        this.subscription = bVar;
    }

    public void Q5(androidx.appcompat.app.c cVar, B8.a<User> aVar, Ka.a<G> aVar2) {
        jp.tokyodisneyresort.portalapp.ui.login.a.b.h(this, cVar, aVar, aVar2);
    }

    public void R5(androidx.appcompat.app.c cVar, B8.a<User> aVar) {
        jp.tokyodisneyresort.portalapp.ui.login.a.b.j(this, cVar, aVar);
    }

    @Override // I8.q0
    public View V2() {
        return null;
    }

    public void Y5(androidx.appcompat.app.c cVar, RadioNodeTokenRealmObject radioNodeTokenRealmObject) {
        jp.tokyodisneyresort.portalapp.ui.login.a.b.m(this, cVar, radioNodeTokenRealmObject);
    }

    public final ic.b i5() {
        ic.b bVar = this.subscription;
        if (bVar != null) {
            return bVar;
        }
        C1346t.w("subscription");
        return null;
    }

    public final o4 j5() {
        o4 o4Var = this.userActions;
        if (o4Var != null) {
            return o4Var;
        }
        C1346t.w("userActions");
        return null;
    }

    public final q<User> k5() {
        q<User> qVar = this.userAsyncDispatcher;
        if (qVar != null) {
            return qVar;
        }
        C1346t.w("userAsyncDispatcher");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // I8.q0
    protected void onCreate(Bundle savedInstanceState) {
        d7.a.a(this);
        super.onCreate(savedInstanceState);
        g loginSession = ((User) g3().getUserStore().b()).getLoginSession();
        boolean zF = loginSession != null ? loginSession.f() : false;
        this.isRefreshTokenExpired = zF;
        if (zF) {
            l0.a.b(new a(this, null, 1, 0 == true ? 1 : 0), new Ka.a() { // from class: n9.S
                @Override // Ka.a
                public final Object invoke() {
                    return LoginOneIDActivity.l5();
                }
            });
        }
        l0.a.b(new a(this, "one_id_type_launch_login"), new Ka.a() { // from class: n9.T
            @Override // Ka.a
            public final Object invoke() {
                return LoginOneIDActivity.m5(this.a);
            }
        });
        D.b(getOnBackPressedDispatcher(), (m) null, false, new l() { // from class: n9.U
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return LoginOneIDActivity.n5(this.a, (B) obj);
            }
        }, 3, (Object) null);
        X2().w1("Login");
        d.a.k(this, w7.b.t0);
    }

    @Override // I8.q0
    protected void onPause() {
        super.onPause();
        i5().d();
        A4();
    }

    @Override // I8.q0
    protected void onResume() {
        super.onResume();
        y4();
        H5(new ic.b());
        ic.b bVarI5 = i5();
        Tb.c<R> cVarF = g3().getUserStore().b.f(new C0());
        final l lVar = new l() { // from class: n9.K
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return LoginOneIDActivity.B5(this.a, (RequestStatus) obj);
            }
        };
        h hVarV = cVarF.v(new Xb.b() { // from class: n9.m0
            @Override // Xb.b
            public final void a(Object obj) {
                LoginOneIDActivity.D5(lVar, obj);
            }
        });
        C1346t.e(hVarV, "subscribe(...)");
        dc.b.a(bVarI5, hVarV);
        ic.b bVarI6 = i5();
        Tb.c<R> cVarF2 = g3().getUserStore().c.f(new C0());
        final l lVar2 = new l() { // from class: n9.n0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return LoginOneIDActivity.E5(this.a, (g) obj);
            }
        };
        h hVarV2 = cVarF2.v(new Xb.b() { // from class: n9.o0
            @Override // Xb.b
            public final void a(Object obj) {
                LoginOneIDActivity.p5(lVar2, obj);
            }
        });
        C1346t.e(hVarV2, "subscribe(...)");
        dc.b.a(bVarI6, hVarV2);
        ic.b bVarI7 = i5();
        hc.a<UserInfoRealmObject> aVar = g3().getUserStore().d;
        final l lVar3 = new l() { // from class: n9.p0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return LoginOneIDActivity.q5((UserInfoRealmObject) obj);
            }
        };
        Tb.c<R> cVarF3 = aVar.k(new Xb.d() { // from class: n9.q0
            @Override // Xb.d
            public final Object a(Object obj) {
                return LoginOneIDActivity.r5(lVar3, obj);
            }
        }).f(new C0());
        final l lVar4 = new l() { // from class: n9.L
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return LoginOneIDActivity.s5(this.a, (UserInfoRealmObject) obj);
            }
        };
        h hVarV3 = cVarF3.v(new Xb.b() { // from class: n9.M
            @Override // Xb.b
            public final void a(Object obj) {
                LoginOneIDActivity.u5(lVar4, obj);
            }
        });
        C1346t.e(hVarV3, "subscribe(...)");
        dc.b.a(bVarI7, hVarV3);
        ic.b bVarI8 = i5();
        Tb.c cVarF4 = X8.a.a.a(y.class).f(new C0());
        final l lVar5 = new l() { // from class: n9.N
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return LoginOneIDActivity.v5(this.a, (y) obj);
            }
        };
        h hVarV4 = cVarF4.v(new Xb.b() { // from class: n9.O
            @Override // Xb.b
            public final void a(Object obj) {
                LoginOneIDActivity.w5(lVar5, obj);
            }
        });
        C1346t.e(hVarV4, "subscribe(...)");
        dc.b.a(bVarI8, hVarV4);
        ic.b bVarI9 = i5();
        hc.a<B8.a<User>> aVar2 = g3().getUserStore().g;
        final l lVar6 = new l() { // from class: n9.W
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return LoginOneIDActivity.x5((a) obj);
            }
        };
        Tb.c<R> cVarF5 = aVar2.k(new Xb.d() { // from class: n9.h0
            @Override // Xb.d
            public final Object a(Object obj) {
                return LoginOneIDActivity.y5(lVar6, obj);
            }
        }).f(new C0());
        final l lVar7 = new l() { // from class: n9.k0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return LoginOneIDActivity.z5(this.a, (a) obj);
            }
        };
        h hVarV5 = cVarF5.v(new Xb.b() { // from class: n9.l0
            @Override // Xb.b
            public final void a(Object obj) {
                LoginOneIDActivity.A5(lVar7, obj);
            }
        });
        C1346t.e(hVarV5, "subscribe(...)");
        dc.b.a(bVarI9, hVarV5);
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.login.a
    public void q(Ka.a<G> aVar) {
        C1346t.f(aVar, "<set-?>");
        this.onGrantedBluetoothPermission = aVar;
    }
}
