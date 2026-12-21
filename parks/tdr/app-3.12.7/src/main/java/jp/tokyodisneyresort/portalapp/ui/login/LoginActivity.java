package jp.tokyodisneyresort.portalapp.ui.login;

import A8.a;
import C8.User;
import H8.p0;
import K8.J;
import Ka.l;
import Tb.h;
import Ua.s;
import Y7.LoginSession;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.f;
import androidx.view.B;
import androidx.view.D;
import java.util.Arrays;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.domain.login.DevLoginUtil;
import jp.tokyodisneyresort.portalapp.domain.realm.RadioNodeTokenRealmObject;
import jp.tokyodisneyresort.portalapp.domain.realm.UserInfoRealmObject;
import jp.tokyodisneyresort.portalapp.flux.stores.LoginScreenStore;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.common.UserIdEditLayout;
import jp.tokyodisneyresort.portalapp.ui.login.LoginActivity;
import jp.tokyodisneyresort.portalapp.ui.webview.TpsWebView;
import jp.tokyodisneyresort.portalapp.utils.C4363b0;
import jp.tokyodisneyresort.portalapp.utils.E0;
import jp.tokyodisneyresort.portalapp.utils.M;
import jp.tokyodisneyresort.portalapp.utils.N;
import p027c.c;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p230r7.g;
import p243s7.C4877d;
import p243s7.EnumC4875b;
import p243s7.U;
import p256t7.K;
import p283v8.ActionCreate;
import p283v8.RequestStatus;
import p283v8.d;
import p283v8.r;
import p283v8.t;
import p283v8.v;
import p296w8.C5620y1;
import p296w8.Q4;
import p311xa.A0;
import p311xa.C5742s;
import p311xa.s1;
import p337za.G;
import p337za.q;

/* JADX INFO: compiled from: LoginActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\n\u0010\u0004J\u000f\u0010\u000b\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u000b\u0010\u0004J\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0016\u0010\u0012\u001a\u00020\u000f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\"\u0010\u001a\u001a\u00020\u00138\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001e\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010 \u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010\u001dR\"\u0010(\u001a\u00020!8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R.\u00102\u001a\b\u0012\u0004\u0012\u00020*0)8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b+\u0010,\u0012\u0004\b1\u0010\u0004\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\"\u0010:\u001a\u0002038\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\"\u0010B\u001a\u00020;8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\"\u0010J\u001a\u00020C8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR \u0010Q\u001a\b\u0012\u0004\u0012\u00020L0K8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bM\u0010N\u001a\u0004\bO\u0010PR(\u0010W\u001a\b\u0012\u0004\u0012\u00020\u00070R8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010S\u001a\u0004\b\u001f\u0010T\"\u0004\bU\u0010V¨\u0006X"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/login/LoginActivity;", "LH8/p0;", "Ljp/tokyodisneyresort/portalapp/ui/login/a;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lza/G;", "onCreate", "(Landroid/os/Bundle;)V", "onResume", "onPause", "Landroid/view/View;", "U2", "()Landroid/view/View;", "Lt7/K;", "E", "Lt7/K;", "binding", "Lic/b;", "F", "Lic/b;", "b5", "()Lic/b;", "C5", "(Lic/b;)V", "subscription", "", "G", "Z", "isRefreshTokenExpired", "H", "isRetryRequesting", "Lw8/Q4;", "I", "Lw8/Q4;", "c5", "()Lw8/Q4;", "setUserActions", "(Lw8/Q4;)V", "userActions", "Lv8/r;", "LC8/P;", "J", "Lv8/r;", "d5", "()Lv8/r;", "setUserAsyncDispatcher", "(Lv8/r;)V", "getUserAsyncDispatcher$annotations", "userAsyncDispatcher", "Lv8/d;", "V", "Lv8/d;", "Y4", "()Lv8/d;", "setDispatcher", "(Lv8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/LoginScreenStore;", "W", "Ljp/tokyodisneyresort/portalapp/flux/stores/LoginScreenStore;", "a5", "()Ljp/tokyodisneyresort/portalapp/flux/stores/LoginScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/LoginScreenStore;)V", "sharedStore", "Lw8/y1;", "X", "Lw8/y1;", "Z4", "()Lw8/y1;", "setSharedActionCreator", "(Lw8/y1;)V", "sharedActionCreator", "Lc/c;", "", "Y", "Lc/c;", "C0", "()Lc/c;", "requestBluetoothPermissionLauncher", "Lkotlin/Function0;", "LKa/a;", "()LKa/a;", "r", "(LKa/a;)V", "onGrantedBluetoothPermission", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LoginActivity extends p0 implements jp.tokyodisneyresort.portalapp.ui.login.a {

    /* JADX INFO: renamed from: E, reason: collision with root package name and from kotlin metadata */
    private K binding;

    /* JADX INFO: renamed from: F, reason: collision with root package name and from kotlin metadata */
    public ic.b subscription;

    /* JADX INFO: renamed from: G, reason: collision with root package name and from kotlin metadata */
    private boolean isRefreshTokenExpired;

    /* JADX INFO: renamed from: H, reason: collision with root package name and from kotlin metadata */
    private boolean isRetryRequesting;

    /* JADX INFO: renamed from: I, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public Q4 userActions;

    /* JADX INFO: renamed from: J, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public r<User> userAsyncDispatcher;

    /* JADX INFO: renamed from: V, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public d dispatcher;

    /* JADX INFO: renamed from: W, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public LoginScreenStore sharedStore;

    /* JADX INFO: renamed from: X, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public C5620y1 sharedActionCreator;

    /* JADX INFO: renamed from: Y, reason: collision with root package name and from kotlin metadata */
    private final c<String> requestBluetoothPermissionLauncher = registerForActivityResult(new p040d.c(), new p027c.b() { // from class: m9.o
        @Override // p027c.b
        public final void a(Object obj) {
            LoginActivity.A5(this.f47969a, ((Boolean) obj).booleanValue());
        }
    });

    /* JADX INFO: renamed from: Z, reason: collision with root package name and from kotlin metadata */
    private Ka.a<G> onGrantedBluetoothPermission = new Ka.a() { // from class: m9.p
        @Override // Ka.a
        public final Object invoke() {
            return LoginActivity.i5();
        }
    };

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            LoginActivity.this.getOnBackPressedDispatcher().l();
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/c0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f44294a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ LoginActivity f44295b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a implements l<Long, G> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ View f44296a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ b f44297b;

            public a(View view, b bVar) {
                this.f44296a = view;
                this.f44297b = bVar;
            }

            public final void a(Long l10) {
                this.f44296a.setOnClickListener(this.f44297b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l10) {
                a(l10);
                return G.f62060a;
            }
        }

        public b(View view, LoginActivity loginActivity) {
            this.f44294a = view;
            this.f44295b = loginActivity;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v10) {
            K k10 = null;
            this.f44294a.setOnClickListener(null);
            Tb.c.y(s1.o(this.f44294a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new C4363b0(new a(this.f44294a, this)));
            r<User> rVarD5 = this.f44295b.d5();
            Q4 q4C5 = this.f44295b.c5();
            K k11 = this.f44295b.binding;
            if (k11 == null) {
                C4448t.w("binding");
            } else {
                k10 = k11;
            }
            r.g(rVarD5, new Ka.a[]{q4C5.f0(k10.f52288A.getText())}, v.FULL_SCREEN, null, 4, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void A3(l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void A5(LoginActivity loginActivity, boolean z10) {
        if (z10) {
            loginActivity.H().invoke();
        } else {
            loginActivity.finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G e5(UserIdEditLayout userIdEditLayout, LoginActivity loginActivity, EditText it) {
        C4448t.f(it, "it");
        d.c(loginActivity.Y4(), new ActionCreate[]{loginActivity.Z4().a(userIdEditLayout.getText())}, null, null, 6, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G f5(LoginActivity loginActivity, EditText it) {
        C4448t.f(it, "it");
        d.c(loginActivity.Y4(), new ActionCreate[]{loginActivity.Z4().b(it.getText().toString())}, null, null, 6, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G g5(LoginActivity loginActivity, q qVar) {
        C4448t.f(qVar, "<destruct>");
        String str = (String) qVar.a();
        String str2 = (String) qVar.b();
        K k10 = loginActivity.binding;
        if (k10 == null) {
            C4448t.w("binding");
            k10 = null;
        }
        k10.f52289B.setEnabled(str.length() > 0 && str2.length() > 0);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G h5(LoginActivity loginActivity, B addCallback) {
        C4448t.f(addCallback, "$this$addCallback");
        Intent intent = new Intent();
        intent.putExtra("key_result_error_for_tps", TpsWebView.a.CANCEL.getCode());
        loginActivity.setResult(0, intent);
        loginActivity.finish();
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G i5() {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G j5(final LoginActivity loginActivity, RequestStatus requestStatus) {
        t progress = requestStatus.getProgress();
        v displayType = requestStatus.getDisplayType();
        v vVar = v.FULL_SCREEN;
        if (displayType == vVar && progress == t.REQUESTING) {
            loginActivity.v4(loginActivity);
        } else if (displayType == vVar && progress == t.SUCCEEDED) {
            loginActivity.q();
            if (loginActivity.isRetryRequesting) {
                final A8.a<User> aVarF = loginActivity.f3().getUserStore().b().f();
                if (aVarF != null) {
                    loginActivity.D5(loginActivity, aVarF, new Ka.a() { // from class: m9.z
                        @Override // Ka.a
                        public final Object invoke() {
                            return LoginActivity.k5(this.f47982a, aVarF);
                        }
                    });
                } else {
                    loginActivity.finish();
                }
            }
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G k5(LoginActivity loginActivity, A8.a aVar) {
        loginActivity.isRetryRequesting = true;
        r<User> rVarD5 = loginActivity.d5();
        Ka.a[] aVarArrA = aVar.a();
        r.g(rVarD5, (Ka.a[]) Arrays.copyOf(aVarArrA, aVarArrA.length), v.FULL_SCREEN, null, 4, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l5(l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G m5(LoginActivity loginActivity, LoginSession loginSession) {
        if (!loginSession.f()) {
            loginActivity.isRefreshTokenExpired = false;
        }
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
    public static final G q5(final LoginActivity loginActivity, UserInfoRealmObject userInfoRealmObject) {
        loginActivity.W2().D0();
        if (!loginActivity.isRefreshTokenExpired) {
            loginActivity.W2().y1(userInfoRealmObject.Kn());
            g gVar = g.f51057a;
            K k10 = loginActivity.binding;
            if (k10 == null) {
                C4448t.w("binding");
                k10 = null;
            }
            gVar.K0(k10.f52288A.getText());
            loginActivity.B5(loginActivity, loginActivity.f3().getUserStore().b().getLoginSession());
            final A8.a<User> aVarF = loginActivity.f3().getUserStore().b().f();
            if (aVarF != null) {
                loginActivity.D5(loginActivity, aVarF, new Ka.a() { // from class: m9.A
                    @Override // Ka.a
                    public final Object invoke() {
                        return LoginActivity.r5(this.f47907a, aVarF);
                    }
                });
            } else {
                loginActivity.F5(loginActivity, loginActivity.f3().getUserStore().b().getRadioNodeToken());
            }
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G r5(LoginActivity loginActivity, A8.a aVar) {
        loginActivity.isRetryRequesting = true;
        r<User> rVarD5 = loginActivity.d5();
        Ka.a[] aVarArrA = aVar.a();
        r.g(rVarD5, (Ka.a[]) Arrays.copyOf(aVarArrA, aVarArrA.length), v.FULL_SCREEN, null, 4, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s5(l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean t5(A8.a aVar) {
        return Boolean.valueOf(aVar != null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean u5(l lVar, Object obj) {
        return (Boolean) lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G v5(final LoginActivity loginActivity, final A8.a aVar) {
        r.g(loginActivity.d5(), new Ka.a[]{loginActivity.c5().C()}, null, null, 6, null);
        Log.e("LoginActivity", aVar.getError().getMessage(), aVar.getError());
        J jS = loginActivity.getLoadingDialogFragment();
        if (jS != null) {
            jS.N(true);
        }
        loginActivity.W(null);
        if (C5742s.P(aVar.getError())) {
            C4448t.c(aVar);
            loginActivity.E5(loginActivity, aVar);
        } else if (C5742s.r(aVar.getError())) {
            String string = loginActivity.getString(R$string.label_snack_bar_title_error);
            C4448t.e(string, "getString(...)");
            M.O(loginActivity, string, C5742s.h(aVar.getError(), loginActivity, false, Integer.valueOf(R$string.label_error_server_unavailable), 2, null), new Ka.a() { // from class: m9.u
                @Override // Ka.a
                public final Object invoke() {
                    return LoginActivity.w5(this.f47977a, aVar);
                }
            }, new Ka.a() { // from class: m9.v
                @Override // Ka.a
                public final Object invoke() {
                    return LoginActivity.x5();
                }
            }, false, 32, null);
        } else if (aVar.getError() instanceof DevLoginUtil.DevUserLoginErrorException) {
            String string2 = loginActivity.getString(R$string.label_dialog_dev_id_error_message);
            C4448t.e(string2, "getString(...)");
            M.H(loginActivity, null, string2, null, 8, null);
        } else {
            Ka.a aVar2 = new Ka.a() { // from class: m9.x
                @Override // Ka.a
                public final Object invoke() {
                    return LoginActivity.y5(this.f47980a, aVar);
                }
            };
            Throwable error = aVar.getError();
            Ka.a aVar3 = new Ka.a() { // from class: m9.y
                @Override // Ka.a
                public final Object invoke() {
                    return LoginActivity.z5();
                }
            };
            N n10 = N.DIALOG;
            String string3 = loginActivity.getString(R$string.label_dialog_title_error);
            C4448t.e(string3, "getString(...)");
            M.s(loginActivity, error, aVar3, aVar2, n10, string3, false, 64, null);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G w5(LoginActivity loginActivity, A8.a aVar) {
        r<User> rVarD5 = loginActivity.d5();
        Ka.a[] aVarArrA = aVar.a();
        r.g(rVarD5, (Ka.a[]) Arrays.copyOf(aVarArrA, aVarArrA.length), null, null, 6, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G x5() {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G y5(LoginActivity loginActivity, A8.a aVar) {
        r<User> rVarD5 = loginActivity.d5();
        Ka.a[] aVarArrA = aVar.a();
        r.g(rVarD5, (Ka.a[]) Arrays.copyOf(aVarArrA, aVarArrA.length), null, null, 6, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G z5() {
        return G.f62060a;
    }

    public void B5(androidx.appcompat.app.c cVar, LoginSession loginSession) {
        jp.tokyodisneyresort.portalapp.ui.login.a.b.g(this, cVar, loginSession);
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.login.a
    public c<String> C0() {
        return this.requestBluetoothPermissionLauncher;
    }

    public final void C5(ic.b bVar) {
        C4448t.f(bVar, "<set-?>");
        this.subscription = bVar;
    }

    public void D5(androidx.appcompat.app.c cVar, A8.a<User> aVar, Ka.a<G> aVar2) {
        jp.tokyodisneyresort.portalapp.ui.login.a.b.h(this, cVar, aVar, aVar2);
    }

    public void E5(androidx.appcompat.app.c cVar, A8.a<User> aVar) {
        jp.tokyodisneyresort.portalapp.ui.login.a.b.j(this, cVar, aVar);
    }

    public void F5(androidx.appcompat.app.c cVar, RadioNodeTokenRealmObject radioNodeTokenRealmObject) {
        jp.tokyodisneyresort.portalapp.ui.login.a.b.m(this, cVar, radioNodeTokenRealmObject);
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.login.a
    public Ka.a<G> H() {
        return this.onGrantedBluetoothPermission;
    }

    @Override // H8.p0
    public View U2() {
        K k10 = this.binding;
        if (k10 == null) {
            C4448t.w("binding");
            k10 = null;
        }
        ConstraintLayout container = k10.f52292w;
        C4448t.e(container, "container");
        return container;
    }

    public final d Y4() {
        d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C4448t.w("dispatcher");
        return null;
    }

    public final C5620y1 Z4() {
        C5620y1 c5620y1 = this.sharedActionCreator;
        if (c5620y1 != null) {
            return c5620y1;
        }
        C4448t.w("sharedActionCreator");
        return null;
    }

    public final LoginScreenStore a5() {
        LoginScreenStore loginScreenStore = this.sharedStore;
        if (loginScreenStore != null) {
            return loginScreenStore;
        }
        C4448t.w("sharedStore");
        return null;
    }

    public final ic.b b5() {
        ic.b bVar = this.subscription;
        if (bVar != null) {
            return bVar;
        }
        C4448t.w("subscription");
        return null;
    }

    public final Q4 c5() {
        Q4 q10 = this.userActions;
        if (q10 != null) {
            return q10;
        }
        C4448t.w("userActions");
        return null;
    }

    public final r<User> d5() {
        r<User> rVar = this.userAsyncDispatcher;
        if (rVar != null) {
            return rVar;
        }
        C4448t.w("userAsyncDispatcher");
        return null;
    }

    @Override // H8.p0, androidx.fragment.app.ActivityC2321u, androidx.view.ComponentActivity, androidx.core.app.e, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        Z6.a.a(this);
        super.onCreate(savedInstanceState);
        K k10 = (K) f.g(this, R$layout.activity_login);
        this.binding = k10;
        if (k10 == null) {
            C4448t.w("binding");
            k10 = null;
        }
        k10.f52289B.setEnabled(false);
        K k11 = this.binding;
        if (k11 == null) {
            C4448t.w("binding");
            k11 = null;
        }
        Button loginButton = k11.f52289B;
        C4448t.e(loginButton, "loginButton");
        loginButton.setOnClickListener(new b(loginButton, this));
        K k12 = this.binding;
        if (k12 == null) {
            C4448t.w("binding");
            k12 = null;
        }
        OlcToolbar toolbar = k12.f52291D;
        C4448t.e(toolbar, "toolbar");
        toolbar.setNavigationOnClickListener(new a());
        K k13 = this.binding;
        if (k13 == null) {
            C4448t.w("binding");
            k13 = null;
        }
        final UserIdEditLayout userIdEditLayout = k13.f52288A;
        userIdEditLayout.setEditTextStateChanged(new l() { // from class: m9.q
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return LoginActivity.e5(userIdEditLayout, this, (EditText) obj);
            }
        });
        K k14 = this.binding;
        if (k14 == null) {
            C4448t.w("binding");
            k14 = null;
        }
        k14.f52290C.setEditTextStateChanged(new l() { // from class: m9.r
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return LoginActivity.f5(this.f47974a, (EditText) obj);
            }
        });
        String strR = g.f51057a.r();
        if (!s.i0(strR)) {
            K k15 = this.binding;
            if (k15 == null) {
                C4448t.w("binding");
                k15 = null;
            }
            k15.f52288A.setText(strR);
            K k16 = this.binding;
            if (k16 == null) {
                C4448t.w("binding");
                k16 = null;
            }
            k16.f52288A.L();
            d.c(Y4(), new ActionCreate[]{Z4().a(strR)}, null, null, 6, null);
        }
        LoginSession loginSession = f3().getUserStore().b().getLoginSession();
        boolean zF = loginSession != null ? loginSession.f() : false;
        this.isRefreshTokenExpired = zF;
        if (zF) {
            r.g(d5(), new Ka.a[]{c5().k0()}, null, null, 6, null);
        }
        A0.z(A0.j(a5().D(), a5().E()), this, new l() { // from class: m9.s
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return LoginActivity.g5(this.f47975a, (q) obj);
            }
        });
        D.b(getOnBackPressedDispatcher(), null, false, new l() { // from class: m9.t
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return LoginActivity.h5(this.f47976a, (B) obj);
            }
        }, 3, null);
        U.x1(W2(), "Login", null, 2, null);
        C4877d.f51552a.k(this, EnumC4875b.LOGIN);
    }

    @Override // H8.p0, androidx.fragment.app.ActivityC2321u, android.app.Activity
    protected void onPause() {
        super.onPause();
        b5().d();
        y4();
    }

    @Override // H8.p0, androidx.fragment.app.ActivityC2321u, android.app.Activity
    protected void onResume() {
        super.onResume();
        w4();
        C5(new ic.b());
        ic.b bVarB5 = b5();
        Tb.c<R> cVarF = f3().getUserStore().f1216b.f(new E0());
        final l lVar = new l() { // from class: m9.l
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return LoginActivity.j5(this.f47964a, (RequestStatus) obj);
            }
        };
        h hVarV = cVarF.v(new Xb.b() { // from class: m9.C
            @Override // Xb.b
            public final void a(Object obj) {
                LoginActivity.l5(lVar, obj);
            }
        });
        C4448t.e(hVarV, "subscribe(...)");
        dc.b.a(bVarB5, hVarV);
        ic.b bVarB6 = b5();
        Tb.c<R> cVarF2 = f3().getUserStore().f1217c.f(new E0());
        final l lVar2 = new l() { // from class: m9.D
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return LoginActivity.m5(this.f47911a, (LoginSession) obj);
            }
        };
        h hVarV2 = cVarF2.v(new Xb.b() { // from class: m9.E
            @Override // Xb.b
            public final void a(Object obj) {
                LoginActivity.n5(lVar2, obj);
            }
        });
        C4448t.e(hVarV2, "subscribe(...)");
        dc.b.a(bVarB6, hVarV2);
        ic.b bVarB7 = b5();
        hc.a<UserInfoRealmObject> aVar = f3().getUserStore().f1218d;
        final l lVar3 = new l() { // from class: m9.F
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return LoginActivity.o5((UserInfoRealmObject) obj);
            }
        };
        Tb.c<R> cVarF3 = aVar.k(new Xb.d() { // from class: m9.G
            @Override // Xb.d
            public final Object a(Object obj) {
                return LoginActivity.p5(lVar3, obj);
            }
        }).f(new E0());
        final l lVar4 = new l() { // from class: m9.H
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return LoginActivity.q5(this.f47914a, (UserInfoRealmObject) obj);
            }
        };
        h hVarV3 = cVarF3.v(new Xb.b() { // from class: m9.I
            @Override // Xb.b
            public final void a(Object obj) {
                LoginActivity.s5(lVar4, obj);
            }
        });
        C4448t.e(hVarV3, "subscribe(...)");
        dc.b.a(bVarB7, hVarV3);
        ic.b bVarB8 = b5();
        hc.a<A8.a<User>> aVar2 = f3().getUserStore().f1221g;
        final l lVar5 = new l() { // from class: m9.m
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return LoginActivity.t5((a) obj);
            }
        };
        Tb.c<R> cVarF4 = aVar2.k(new Xb.d() { // from class: m9.n
            @Override // Xb.d
            public final Object a(Object obj) {
                return LoginActivity.u5(lVar5, obj);
            }
        }).f(new E0());
        final l lVar6 = new l() { // from class: m9.w
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return LoginActivity.v5(this.f47979a, (a) obj);
            }
        };
        h hVarV4 = cVarF4.v(new Xb.b() { // from class: m9.B
            @Override // Xb.b
            public final void a(Object obj) {
                LoginActivity.A3(lVar6, obj);
            }
        });
        C4448t.e(hVarV4, "subscribe(...)");
        dc.b.a(bVarB8, hVarV4);
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.login.a
    public void r(Ka.a<G> aVar) {
        C4448t.f(aVar, "<set-?>");
        this.onGrantedBluetoothPermission = aVar;
    }
}
