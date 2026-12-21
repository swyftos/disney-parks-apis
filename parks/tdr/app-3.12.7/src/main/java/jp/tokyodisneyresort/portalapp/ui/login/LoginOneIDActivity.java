package jp.tokyodisneyresort.portalapp.ui.login;

import A8.a;
import C8.User;
import H8.p0;
import K8.J;
import K8.Z;
import Ka.l;
import L7.APIError;
import Tb.h;
import X8.y;
import Xb.d;
import Y7.LoginSession;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import androidx.view.B;
import androidx.view.D;
import com.disney.id.android.C2552p;
import com.disney.id.android.Guest;
import com.disney.id.android.GuestCallbackData;
import com.disney.id.android.InterfaceC2556u;
import com.disney.id.android.NotInitialized;
import com.disney.id.android.OneIDError;
import com.disney.id.android.P;
import com.disney.id.android.Q;
import com.disney.id.android.Token;
import com.disney.id.android.TokenCallbackData;
import java.util.Arrays;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.domain.apis.exceptions.ApiException;
import jp.tokyodisneyresort.portalapp.domain.realm.RadioNodeTokenRealmObject;
import jp.tokyodisneyresort.portalapp.domain.realm.UserInfoRealmObject;
import jp.tokyodisneyresort.portalapp.ui.login.LoginOneIDActivity;
import jp.tokyodisneyresort.portalapp.ui.webview.TpsWebView;
import jp.tokyodisneyresort.portalapp.utils.E0;
import jp.tokyodisneyresort.portalapp.utils.M;
import jp.tokyodisneyresort.portalapp.utils.n0;
import org.json.JSONException;
import p027c.c;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p243s7.C4877d;
import p243s7.EnumC4875b;
import p243s7.U;
import p283v8.RequestStatus;
import p283v8.r;
import p283v8.t;
import p283v8.v;
import p296w8.Q4;
import p311xa.C5742s;
import p337za.G;

/* JADX INFO: compiled from: LoginOneIDActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000o\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\b\u0006*\u0001E\u0018\u00002\u00020\u00012\u00020\u0002:\u0001IB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J%\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\r\u001a\u00020\n2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\u0004J\u0019\u0010\u0012\u001a\u00020\n2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\nH\u0014¢\u0006\u0004\b\u0014\u0010\u0004J\u000f\u0010\u0015\u001a\u00020\nH\u0014¢\u0006\u0004\b\u0015\u0010\u0004J\u0011\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\"\u0010 \u001a\u00020\u00198\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u0016\u0010$\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010&\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010#R\"\u0010.\u001a\u00020'8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R.\u00107\u001a\b\u0012\u0004\u0012\u00020\b0/8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b0\u00101\u0012\u0004\b6\u0010\u0004\u001a\u0004\b2\u00103\"\u0004\b4\u00105R \u0010=\u001a\b\u0012\u0004\u0012\u00020\u0005088\u0016X\u0096\u0004¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<R(\u0010D\u001a\b\u0012\u0004\u0012\u00020\n0>8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\b(\u0010A\"\u0004\bB\u0010CR\u0014\u0010H\u001a\u00020E8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010G¨\u0006J"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/login/LoginOneIDActivity;", "LH8/p0;", "Ljp/tokyodisneyresort/portalapp/ui/login/a;", "<init>", "()V", "", "descriptionText", "LA8/a;", "LC8/P;", "actionsError", "Lza/G;", "R5", "(Ljava/lang/String;LA8/a;)V", "F5", "(LA8/a;)V", "P5", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onResume", "onPause", "Landroid/view/View;", "U2", "()Landroid/view/View;", "Lic/b;", "E", "Lic/b;", "g5", "()Lic/b;", "E5", "(Lic/b;)V", "subscription", "", "F", "Z", "isRefreshTokenExpired", "G", "isRetryRequesting", "Lw8/Q4;", "H", "Lw8/Q4;", "h5", "()Lw8/Q4;", "setUserActions", "(Lw8/Q4;)V", "userActions", "Lv8/r;", "I", "Lv8/r;", "i5", "()Lv8/r;", "setUserAsyncDispatcher", "(Lv8/r;)V", "getUserAsyncDispatcher$annotations", "userAsyncDispatcher", "Lc/c;", "J", "Lc/c;", "C0", "()Lc/c;", "requestBluetoothPermissionLauncher", "Lkotlin/Function0;", "V", "LKa/a;", "()LKa/a;", "r", "(LKa/a;)V", "onGrantedBluetoothPermission", "jp/tokyodisneyresort/portalapp/ui/login/LoginOneIDActivity$b", "W", "Ljp/tokyodisneyresort/portalapp/ui/login/LoginOneIDActivity$b;", "loginGuestCallbackData", "a", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LoginOneIDActivity extends p0 implements jp.tokyodisneyresort.portalapp.ui.login.a {

    /* JADX INFO: renamed from: E, reason: collision with root package name and from kotlin metadata */
    public ic.b subscription;

    /* JADX INFO: renamed from: F, reason: collision with root package name and from kotlin metadata */
    private boolean isRefreshTokenExpired;

    /* JADX INFO: renamed from: G, reason: collision with root package name and from kotlin metadata */
    private boolean isRetryRequesting;

    /* JADX INFO: renamed from: H, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public Q4 userActions;

    /* JADX INFO: renamed from: I, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public r<User> userAsyncDispatcher;

    /* JADX INFO: renamed from: J, reason: collision with root package name and from kotlin metadata */
    private final c<String> requestBluetoothPermissionLauncher = registerForActivityResult(new p040d.c(), new p027c.b() { // from class: m9.P
        @Override // p027c.b
        public final void a(Object obj) {
            LoginOneIDActivity.C5(this.f47921a, ((Boolean) obj).booleanValue());
        }
    });

    /* JADX INFO: renamed from: V, reason: collision with root package name and from kotlin metadata */
    private Ka.a<G> onGrantedBluetoothPermission = new Ka.a() { // from class: m9.Q
        @Override // Ka.a
        public final Object invoke() {
            return LoginOneIDActivity.m5();
        }
    };

    /* JADX INFO: renamed from: W, reason: collision with root package name and from kotlin metadata */
    private final b loginGuestCallbackData = new b();

    /* JADX INFO: compiled from: LoginOneIDActivity.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000b¨\u0006\f"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/login/LoginOneIDActivity$a;", "Lcom/disney/id/android/Q;", "", "oneIDExecType", "<init>", "(Ljp/tokyodisneyresort/portalapp/ui/login/LoginOneIDActivity;Ljava/lang/String;)V", "Lcom/disney/id/android/P;", "state", "Lza/G;", "a", "(Lcom/disney/id/android/P;)V", "Ljava/lang/String;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class a implements Q {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final String oneIDExecType;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ LoginOneIDActivity f44307b;

        /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.login.LoginOneIDActivity$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: LoginOneIDActivity.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class C0386a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f44308a;

            static {
                int[] iArr = new int[P.values().length];
                try {
                    iArr[P.Initializing.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[P.Ready.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[P.PermanentFailure.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f44308a = iArr;
            }
        }

        public a(LoginOneIDActivity loginOneIDActivity, String oneIDExecType) {
            C4448t.f(oneIDExecType, "oneIDExecType");
            this.f44307b = loginOneIDActivity;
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
        @Override // com.disney.id.android.Q
        public void a(P state) {
            C4448t.f(state, "state");
            if (!C4448t.a(this.oneIDExecType, "one_id_type_launch_login")) {
                if (state != P.Ready) {
                    this.f44307b.P5();
                    return;
                }
                return;
            }
            int i10 = C0386a.f44308a[state.ordinal()];
            if (i10 == 1) {
                LoginOneIDActivity loginOneIDActivity = this.f44307b;
                loginOneIDActivity.v4(loginOneIDActivity);
            } else if (i10 == 2) {
                this.f44307b.q();
            } else if (i10 != 3) {
                this.f44307b.q();
                this.f44307b.finish();
            } else {
                this.f44307b.q();
                this.f44307b.P5();
            }
        }

        public /* synthetic */ a(LoginOneIDActivity loginOneIDActivity, String str, int i10, C4440k c4440k) {
            this(loginOneIDActivity, (i10 & 1) != 0 ? "" : str);
        }
    }

    /* JADX INFO: compiled from: LoginOneIDActivity.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/login/LoginOneIDActivity$b", "Lcom/disney/id/android/u;", "Lcom/disney/id/android/GuestCallbackData;", Guest.DATA, "Lza/G;", "d", "(Lcom/disney/id/android/GuestCallbackData;)V", "c", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b implements InterfaceC2556u<GuestCallbackData> {

        /* JADX INFO: compiled from: LoginOneIDActivity.kt */
        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/login/LoginOneIDActivity$b$a", "Lcom/disney/id/android/u;", "Lcom/disney/id/android/TokenCallbackData;", Guest.DATA, "Lza/G;", "h", "(Lcom/disney/id/android/TokenCallbackData;)V", "e", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class a implements InterfaceC2556u<TokenCallbackData> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ LoginOneIDActivity f44310a;

            a(LoginOneIDActivity loginOneIDActivity) {
                this.f44310a = loginOneIDActivity;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final G f() {
                return G.f62060a;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final G g() {
                return G.f62060a;
            }

            @Override // com.disney.id.android.InterfaceC2556u
            /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
            public void b(TokenCallbackData data) {
                C4448t.f(data, "data");
                OneIDError error = data.getError();
                if (C4448t.a(error != null ? error.getCode() : null, OneIDError.NOT_LOGGED_IN)) {
                    M.s(this.f44310a, new ApiException(C4423q.e(new APIError("error.invalidRefreshToken", null, null, null, null, null, 62, null))), new Ka.a() { // from class: m9.r0
                        @Override // Ka.a
                        public final Object invoke() {
                            return LoginOneIDActivity.b.a.f();
                        }
                    }, new Ka.a() { // from class: m9.s0
                        @Override // Ka.a
                        public final Object invoke() {
                            return LoginOneIDActivity.b.a.g();
                        }
                    }, null, null, false, 112, null);
                }
                this.f44310a.finish();
            }

            @Override // com.disney.id.android.InterfaceC2556u
            /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
            public void a(TokenCallbackData data) {
                C4448t.f(data, "data");
                Token token = data.getToken();
                if (token == null) {
                    this.f44310a.finish();
                } else {
                    LoginOneIDActivity loginOneIDActivity = this.f44310a;
                    n0.f46936a.e(token, loginOneIDActivity.i5(), loginOneIDActivity.h5(), loginOneIDActivity.W2());
                }
            }
        }

        b() {
        }

        @Override // com.disney.id.android.InterfaceC2556u
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(GuestCallbackData data) {
            C4448t.f(data, "data");
            OneIDError error = data.getError();
            String code = error != null ? error.getCode() : null;
            if (C4448t.a(code, OneIDError.USER_CANCELLED) || C4448t.a(code, OneIDError.TIMED_OUT)) {
                LoginOneIDActivity.this.finish();
            } else {
                LoginOneIDActivity.this.finish();
            }
        }

        @Override // com.disney.id.android.InterfaceC2556u
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void a(GuestCallbackData data) {
            C4448t.f(data, "data");
            C2552p.G(C2552p.INSTANCE.g(), new a(LoginOneIDActivity.this), null, false, 6, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void A5(l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G B5(LoginOneIDActivity loginOneIDActivity, LoginSession loginSession) {
        if (!loginSession.f()) {
            loginOneIDActivity.isRefreshTokenExpired = false;
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void C5(LoginOneIDActivity loginOneIDActivity, boolean z10) {
        if (z10) {
            loginOneIDActivity.H().invoke();
        } else {
            loginOneIDActivity.finish();
        }
    }

    private final void F5(A8.a<User> actionsError) {
        final String strH = C5742s.h(actionsError.getError(), this, false, null, 6, null);
        if (C5742s.O(actionsError.getError())) {
            final Z zB = Z.INSTANCE.b(new l() { // from class: m9.b0
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return LoginOneIDActivity.G5(strH, this, (Z.a) obj);
                }
            });
            zB.p(new l() { // from class: m9.c0
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return LoginOneIDActivity.H5(zB, this, (String) obj);
                }
            });
            zB.g0(new Ka.a() { // from class: m9.d0
                @Override // Ka.a
                public final Object invoke() {
                    return LoginOneIDActivity.I5(this.f47940a);
                }
            });
            zB.L(getSupportFragmentManager(), "OlcBlurDialogFragment");
            return;
        }
        if (C5742s.o(actionsError.getError()) || C5742s.p(actionsError.getError()) || C5742s.q(actionsError.getError())) {
            Z zB2 = Z.INSTANCE.b(new l() { // from class: m9.e0
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return LoginOneIDActivity.J5(strH, (Z.a) obj);
                }
            });
            zB2.g0(new Ka.a() { // from class: m9.f0
                @Override // Ka.a
                public final Object invoke() {
                    return LoginOneIDActivity.K5(this.f47951a);
                }
            });
            zB2.L(getSupportFragmentManager(), "OlcBlurDialogFragment");
        } else {
            if (!C5742s.Q(actionsError.getError())) {
                R5(C5742s.h(actionsError.getError(), this, false, null, 6, null), actionsError);
                return;
            }
            final String strH2 = C5742s.h(actionsError.getError(), this, false, null, 4, null);
            Z zB3 = Z.INSTANCE.b(new l() { // from class: m9.g0
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return LoginOneIDActivity.L5(this.f47953a, strH2, (Z.a) obj);
                }
            });
            zB3.g0(new Ka.a() { // from class: m9.i0
                @Override // Ka.a
                public final Object invoke() {
                    return LoginOneIDActivity.M5(this.f47959a);
                }
            });
            zB3.L(getSupportFragmentManager(), "OlcBlurDialogFragment");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G G5(String str, LoginOneIDActivity loginOneIDActivity, Z.a build) {
        C4448t.f(build, "$this$build");
        build.f(str);
        build.c(true);
        String string = loginOneIDActivity.getString(R$string.label_dialog_button_store);
        C4448t.e(string, "getString(...)");
        build.a(string, Z.b.TERTIARY);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G H5(Z z10, LoginOneIDActivity loginOneIDActivity, String it) {
        C4448t.f(it, "it");
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse(z10.getString(R$string.store_uri, loginOneIDActivity.getPackageName())));
        z10.startActivity(intent);
        loginOneIDActivity.finish();
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G I5(LoginOneIDActivity loginOneIDActivity) {
        loginOneIDActivity.finish();
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G J5(String str, Z.a build) {
        C4448t.f(build, "$this$build");
        build.f(str);
        build.c(true);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G K5(LoginOneIDActivity loginOneIDActivity) {
        loginOneIDActivity.finish();
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G L5(LoginOneIDActivity loginOneIDActivity, String str, Z.a build) {
        C4448t.f(build, "$this$build");
        build.i(loginOneIDActivity.getString(R$string.label_dialog_title_error));
        build.f(str);
        build.c(true);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G M5(LoginOneIDActivity loginOneIDActivity) {
        loginOneIDActivity.finish();
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void P5() {
        Z.INSTANCE.b(new l() { // from class: m9.j0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return LoginOneIDActivity.Q5(this.f47961a, (Z.a) obj);
            }
        }).L(getSupportFragmentManager(), "OlcBlurDialogFragment");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Q5(LoginOneIDActivity loginOneIDActivity, Z.a build) {
        C4448t.f(build, "$this$build");
        build.i(loginOneIDActivity.getString(R$string.label_dialog_oneid_sdk_error_title));
        build.f(loginOneIDActivity.getString(R$string.label_dialog_oneid_sdk_error_message));
        build.c(true);
        return G.f62060a;
    }

    private final void R5(final String descriptionText, final A8.a<User> actionsError) {
        Z zB = Z.INSTANCE.b(new l() { // from class: m9.X
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return LoginOneIDActivity.S5(this.f47926a, descriptionText, (Z.a) obj);
            }
        });
        zB.p(new l() { // from class: m9.Y
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return LoginOneIDActivity.T5(this.f47928a, actionsError, (String) obj);
            }
        });
        zB.g0(new Ka.a() { // from class: m9.Z
            @Override // Ka.a
            public final Object invoke() {
                return LoginOneIDActivity.U5(this.f47930a);
            }
        });
        zB.L(getSupportFragmentManager(), "OlcBlurDialogFragment");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G S5(LoginOneIDActivity loginOneIDActivity, String str, Z.a build) {
        C4448t.f(build, "$this$build");
        build.i(loginOneIDActivity.getString(R$string.label_snack_bar_title_error));
        build.f(str);
        build.c(true);
        String string = loginOneIDActivity.getString(R$string.label_reload);
        C4448t.e(string, "getString(...)");
        build.a(string, Z.b.PRIMARY);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G T5(LoginOneIDActivity loginOneIDActivity, A8.a aVar, String it) {
        C4448t.f(it, "it");
        r<User> rVarI5 = loginOneIDActivity.i5();
        Ka.a[] aVarArrA = aVar.a();
        r.g(rVarI5, (Ka.a[]) Arrays.copyOf(aVarArrA, aVarArrA.length), null, null, 6, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G U5(LoginOneIDActivity loginOneIDActivity) {
        loginOneIDActivity.finish();
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G j5() throws NotInitialized {
        n0.f46936a.d();
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G k5(LoginOneIDActivity loginOneIDActivity) throws JSONException {
        C2552p.N(C2552p.INSTANCE.g(), loginOneIDActivity, null, loginOneIDActivity.loginGuestCallbackData, null, 10, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G l5(LoginOneIDActivity loginOneIDActivity, B addCallback) {
        C4448t.f(addCallback, "$this$addCallback");
        Intent intent = new Intent();
        intent.putExtra("key_result_error_for_tps", TpsWebView.a.CANCEL.getCode());
        loginOneIDActivity.setResult(0, intent);
        loginOneIDActivity.finish();
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G m5() {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n5(l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean o5(UserInfoRealmObject userInfoRealmObject) {
        return Boolean.valueOf(userInfoRealmObject != null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean p5(l lVar, Object obj) {
        return (Boolean) lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G q5(final LoginOneIDActivity loginOneIDActivity, UserInfoRealmObject userInfoRealmObject) {
        if (!loginOneIDActivity.isRefreshTokenExpired) {
            loginOneIDActivity.D5(loginOneIDActivity, loginOneIDActivity.f3().getUserStore().b().getLoginSession());
            final A8.a<User> aVarF = loginOneIDActivity.f3().getUserStore().b().f();
            if (aVarF != null) {
                loginOneIDActivity.N5(loginOneIDActivity, aVarF, new Ka.a() { // from class: m9.a0
                    @Override // Ka.a
                    public final Object invoke() {
                        return LoginOneIDActivity.r5(this.f47931a, aVarF);
                    }
                });
            } else {
                loginOneIDActivity.V5(loginOneIDActivity, loginOneIDActivity.f3().getUserStore().b().getRadioNodeToken());
            }
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G r5(LoginOneIDActivity loginOneIDActivity, A8.a aVar) {
        loginOneIDActivity.isRetryRequesting = true;
        r<User> rVarI5 = loginOneIDActivity.i5();
        Ka.a[] aVarArrA = aVar.a();
        r.g(rVarI5, (Ka.a[]) Arrays.copyOf(aVarArrA, aVarArrA.length), v.FULL_SCREEN, null, 4, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s5(l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G t5(LoginOneIDActivity loginOneIDActivity, y yVar) {
        r.g(loginOneIDActivity.i5(), new Ka.a[]{loginOneIDActivity.h5().k0()}, null, null, 6, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u5(l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v3(l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean v5(A8.a aVar) {
        return Boolean.valueOf(aVar != null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean w5(l lVar, Object obj) {
        return (Boolean) lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G x5(LoginOneIDActivity loginOneIDActivity, A8.a aVar) {
        r.g(loginOneIDActivity.i5(), new Ka.a[]{loginOneIDActivity.h5().C()}, null, null, 6, null);
        Log.e("LoginActivity", aVar.getError().getMessage(), aVar.getError());
        J loadingDialogFragment = loginOneIDActivity.getLoadingDialogFragment();
        if (loadingDialogFragment != null) {
            loadingDialogFragment.N(true);
        }
        loginOneIDActivity.W(null);
        if (C5742s.P(aVar.getError())) {
            C4448t.c(aVar);
            loginOneIDActivity.O5(loginOneIDActivity, aVar);
        } else if (C5742s.r(aVar.getError())) {
            String strH = C5742s.h(aVar.getError(), loginOneIDActivity, false, Integer.valueOf(R$string.label_error_server_unavailable), 2, null);
            C4448t.c(aVar);
            loginOneIDActivity.R5(strH, aVar);
        } else {
            C4448t.c(aVar);
            loginOneIDActivity.F5(aVar);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G y5(final LoginOneIDActivity loginOneIDActivity, RequestStatus requestStatus) {
        t progress = requestStatus.getProgress();
        v displayType = requestStatus.getDisplayType();
        v vVar = v.FULL_SCREEN;
        if (displayType == vVar && progress == t.REQUESTING) {
            loginOneIDActivity.v4(loginOneIDActivity);
        } else if (displayType == vVar && progress == t.SUCCEEDED) {
            loginOneIDActivity.q();
            if (loginOneIDActivity.isRetryRequesting) {
                final A8.a<User> aVarF = loginOneIDActivity.f3().getUserStore().b().f();
                if (aVarF != null) {
                    loginOneIDActivity.N5(loginOneIDActivity, aVarF, new Ka.a() { // from class: m9.V
                        @Override // Ka.a
                        public final Object invoke() {
                            return LoginOneIDActivity.z5(this.f47924a, aVarF);
                        }
                    });
                } else {
                    loginOneIDActivity.finish();
                }
            }
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G z5(LoginOneIDActivity loginOneIDActivity, A8.a aVar) {
        loginOneIDActivity.isRetryRequesting = true;
        r<User> rVarI5 = loginOneIDActivity.i5();
        Ka.a[] aVarArrA = aVar.a();
        r.g(rVarI5, (Ka.a[]) Arrays.copyOf(aVarArrA, aVarArrA.length), v.FULL_SCREEN, null, 4, null);
        return G.f62060a;
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.login.a
    public c<String> C0() {
        return this.requestBluetoothPermissionLauncher;
    }

    public void D5(androidx.appcompat.app.c cVar, LoginSession loginSession) {
        jp.tokyodisneyresort.portalapp.ui.login.a.b.g(this, cVar, loginSession);
    }

    public final void E5(ic.b bVar) {
        C4448t.f(bVar, "<set-?>");
        this.subscription = bVar;
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.login.a
    public Ka.a<G> H() {
        return this.onGrantedBluetoothPermission;
    }

    public void N5(androidx.appcompat.app.c cVar, A8.a<User> aVar, Ka.a<G> aVar2) {
        jp.tokyodisneyresort.portalapp.ui.login.a.b.h(this, cVar, aVar, aVar2);
    }

    public void O5(androidx.appcompat.app.c cVar, A8.a<User> aVar) {
        jp.tokyodisneyresort.portalapp.ui.login.a.b.j(this, cVar, aVar);
    }

    @Override // H8.p0
    public View U2() {
        return null;
    }

    public void V5(androidx.appcompat.app.c cVar, RadioNodeTokenRealmObject radioNodeTokenRealmObject) {
        jp.tokyodisneyresort.portalapp.ui.login.a.b.m(this, cVar, radioNodeTokenRealmObject);
    }

    public final ic.b g5() {
        ic.b bVar = this.subscription;
        if (bVar != null) {
            return bVar;
        }
        C4448t.w("subscription");
        return null;
    }

    public final Q4 h5() {
        Q4 q10 = this.userActions;
        if (q10 != null) {
            return q10;
        }
        C4448t.w("userActions");
        return null;
    }

    public final r<User> i5() {
        r<User> rVar = this.userAsyncDispatcher;
        if (rVar != null) {
            return rVar;
        }
        C4448t.w("userAsyncDispatcher");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // H8.p0, androidx.fragment.app.ActivityC2321u, androidx.view.ComponentActivity, androidx.core.app.e, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        Z6.a.a(this);
        super.onCreate(savedInstanceState);
        LoginSession loginSession = f3().getUserStore().b().getLoginSession();
        boolean zF = loginSession != null ? loginSession.f() : false;
        this.isRefreshTokenExpired = zF;
        String str = null;
        Object[] objArr = 0;
        if (zF) {
            n0.f46936a.b(new a(this, str, 1, objArr == true ? 1 : 0), new Ka.a() { // from class: m9.S
                @Override // Ka.a
                public final Object invoke() {
                    return LoginOneIDActivity.j5();
                }
            });
        }
        n0.f46936a.b(new a(this, "one_id_type_launch_login"), new Ka.a() { // from class: m9.T
            @Override // Ka.a
            public final Object invoke() {
                return LoginOneIDActivity.k5(this.f47922a);
            }
        });
        D.b(getOnBackPressedDispatcher(), null, false, new l() { // from class: m9.U
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return LoginOneIDActivity.l5(this.f47923a, (B) obj);
            }
        }, 3, null);
        U.x1(W2(), "Login", null, 2, null);
        C4877d.f51552a.k(this, EnumC4875b.LOGIN);
    }

    @Override // H8.p0, androidx.fragment.app.ActivityC2321u, android.app.Activity
    protected void onPause() {
        super.onPause();
        g5().d();
        y4();
    }

    @Override // H8.p0, androidx.fragment.app.ActivityC2321u, android.app.Activity
    protected void onResume() {
        super.onResume();
        w4();
        E5(new ic.b());
        ic.b bVarG5 = g5();
        Tb.c<R> cVarF = f3().getUserStore().f1216b.f(new E0());
        final l lVar = new l() { // from class: m9.K
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return LoginOneIDActivity.y5(this.f47916a, (RequestStatus) obj);
            }
        };
        h hVarV = cVarF.v(new Xb.b() { // from class: m9.m0
            @Override // Xb.b
            public final void a(Object obj) {
                LoginOneIDActivity.A5(lVar, obj);
            }
        });
        C4448t.e(hVarV, "subscribe(...)");
        dc.b.a(bVarG5, hVarV);
        ic.b bVarG6 = g5();
        Tb.c<R> cVarF2 = f3().getUserStore().f1217c.f(new E0());
        final l lVar2 = new l() { // from class: m9.n0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return LoginOneIDActivity.B5(this.f47968a, (LoginSession) obj);
            }
        };
        h hVarV2 = cVarF2.v(new Xb.b() { // from class: m9.o0
            @Override // Xb.b
            public final void a(Object obj) {
                LoginOneIDActivity.n5(lVar2, obj);
            }
        });
        C4448t.e(hVarV2, "subscribe(...)");
        dc.b.a(bVarG6, hVarV2);
        ic.b bVarG7 = g5();
        hc.a<UserInfoRealmObject> aVar = f3().getUserStore().f1218d;
        final l lVar3 = new l() { // from class: m9.p0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return LoginOneIDActivity.o5((UserInfoRealmObject) obj);
            }
        };
        Tb.c<R> cVarF3 = aVar.k(new d() { // from class: m9.q0
            @Override // Xb.d
            public final Object a(Object obj) {
                return LoginOneIDActivity.p5(lVar3, obj);
            }
        }).f(new E0());
        final l lVar4 = new l() { // from class: m9.L
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return LoginOneIDActivity.q5(this.f47917a, (UserInfoRealmObject) obj);
            }
        };
        h hVarV3 = cVarF3.v(new Xb.b() { // from class: m9.M
            @Override // Xb.b
            public final void a(Object obj) {
                LoginOneIDActivity.s5(lVar4, obj);
            }
        });
        C4448t.e(hVarV3, "subscribe(...)");
        dc.b.a(bVarG7, hVarV3);
        ic.b bVarG8 = g5();
        Tb.c cVarF4 = W8.a.f12775a.a(y.class).f(new E0());
        final l lVar5 = new l() { // from class: m9.N
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return LoginOneIDActivity.t5(this.f47919a, (y) obj);
            }
        };
        h hVarV4 = cVarF4.v(new Xb.b() { // from class: m9.O
            @Override // Xb.b
            public final void a(Object obj) {
                LoginOneIDActivity.u5(lVar5, obj);
            }
        });
        C4448t.e(hVarV4, "subscribe(...)");
        dc.b.a(bVarG8, hVarV4);
        ic.b bVarG9 = g5();
        hc.a<A8.a<User>> aVar2 = f3().getUserStore().f1221g;
        final l lVar6 = new l() { // from class: m9.W
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return LoginOneIDActivity.v5((a) obj);
            }
        };
        Tb.c<R> cVarF5 = aVar2.k(new d() { // from class: m9.h0
            @Override // Xb.d
            public final Object a(Object obj) {
                return LoginOneIDActivity.w5(lVar6, obj);
            }
        }).f(new E0());
        final l lVar7 = new l() { // from class: m9.k0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return LoginOneIDActivity.x5(this.f47963a, (a) obj);
            }
        };
        h hVarV5 = cVarF5.v(new Xb.b() { // from class: m9.l0
            @Override // Xb.b
            public final void a(Object obj) {
                LoginOneIDActivity.v3(lVar7, obj);
            }
        });
        C4448t.e(hVarV5, "subscribe(...)");
        dc.b.a(bVarG9, hVarV5);
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.login.a
    public void r(Ka.a<G> aVar) {
        C4448t.f(aVar, "<set-?>");
        this.onGrantedBluetoothPermission = aVar;
    }
}
