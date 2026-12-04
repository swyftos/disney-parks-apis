package jp.tokyodisneyresort.portalapp.ui.login;

import B8.a;
import D8.User;
import I8.q0;
import Ka.l;
import L8.I;
import Tb.h;
import U7.C1946s;
import U7.C1960z0;
import U7.q1;
import Z7.g;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import androidx.activity.B;
import androidx.activity.D;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.m;
import c.c;
import java.util.Arrays;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.realm.RadioNodeTokenRealmObject;
import jp.tokyodisneyresort.portalapp.domain.realm.UserInfoRealmObject;
import jp.tokyodisneyresort.portalapp.firebase.DevLoginUtil;
import jp.tokyodisneyresort.portalapp.flux.stores.LoginScreenStore;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.common.UserIdEditLayout;
import jp.tokyodisneyresort.portalapp.ui.login.LoginActivity;
import jp.tokyodisneyresort.portalapp.ui.webview.TpsWebView;
import jp.tokyodisneyresort.portalapp.utils.C0;
import jp.tokyodisneyresort.portalapp.utils.L;
import jp.tokyodisneyresort.portalapp.utils.Z;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;
import p066w8.ActionCreate;
import p066w8.RequestStatus;
import p066w8.d;
import p066w8.q;
import p066w8.s;
import p066w8.u;
import p070x8.C1835t1;
import p070x8.o4;
import p079za.G;
import v7.f;
import x7.K;

/* JADX INFO: compiled from: LoginActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\n\u0010\u0004J\u000f\u0010\u000b\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u000b\u0010\u0004J\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0016\u0010\u0012\u001a\u00020\u000f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\"\u0010\u001a\u001a\u00020\u00138\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001e\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010 \u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010\u001dR\"\u0010(\u001a\u00020!8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R.\u00102\u001a\b\u0012\u0004\u0012\u00020*0)8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b+\u0010,\u0012\u0004\b1\u0010\u0004\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\"\u0010:\u001a\u0002038\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\"\u0010B\u001a\u00020;8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\"\u0010J\u001a\u00020C8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR \u0010P\u001a\b\u0012\u0004\u0012\u00020L0K8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010M\u001a\u0004\bN\u0010OR(\u0010W\u001a\b\u0012\u0004\u0012\u00020\u00070Q8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bR\u0010S\u001a\u0004\b\u0014\u0010T\"\u0004\bU\u0010V¨\u0006X"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/login/LoginActivity;", "LI8/q0;", "Ljp/tokyodisneyresort/portalapp/ui/login/a;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lza/G;", "onCreate", "(Landroid/os/Bundle;)V", "onResume", "onPause", "Landroid/view/View;", "V2", "()Landroid/view/View;", "Lx7/K;", "F", "Lx7/K;", "binding", "Lic/b;", "G", "Lic/b;", "d5", "()Lic/b;", "F5", "(Lic/b;)V", "subscription", "", "H", "Z", "isRefreshTokenExpired", "I", "isRetryRequesting", "Lx8/o4;", "J", "Lx8/o4;", "e5", "()Lx8/o4;", "setUserActions", "(Lx8/o4;)V", "userActions", "Lw8/q;", "LD8/O;", "V", "Lw8/q;", "f5", "()Lw8/q;", "setUserAsyncDispatcher", "(Lw8/q;)V", "getUserAsyncDispatcher$annotations", "userAsyncDispatcher", "Lw8/d;", "W", "Lw8/d;", "a5", "()Lw8/d;", "setDispatcher", "(Lw8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/LoginScreenStore;", "X", "Ljp/tokyodisneyresort/portalapp/flux/stores/LoginScreenStore;", "c5", "()Ljp/tokyodisneyresort/portalapp/flux/stores/LoginScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/LoginScreenStore;)V", "sharedStore", "Lx8/t1;", "Y", "Lx8/t1;", "b5", "()Lx8/t1;", "setSharedActionCreator", "(Lx8/t1;)V", "sharedActionCreator", "Lc/c;", "", "Lc/c;", "B0", "()Lc/c;", "requestBluetoothPermissionLauncher", "Lkotlin/Function0;", "i0", "LKa/a;", "()LKa/a;", "q", "(LKa/a;)V", "onGrantedBluetoothPermission", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class LoginActivity extends q0 implements jp.tokyodisneyresort.portalapp.ui.login.a {

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private K binding;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public ic.b subscription;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private boolean isRefreshTokenExpired;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private boolean isRetryRequesting;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    @o7.a
    public o4 userActions;

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
    @o7.a
    public q<User> userAsyncDispatcher;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    @o7.a
    public d dispatcher;

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    @o7.a
    public LoginScreenStore sharedStore;

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    @o7.a
    public C1835t1 sharedActionCreator;

    /* JADX INFO: renamed from: Z, reason: from kotlin metadata */
    private final c<String> requestBluetoothPermissionLauncher = registerForActivityResult(new d.c(), new c.b() { // from class: n9.o
        public final void a(Object obj) {
            LoginActivity.D5(this.a, ((Boolean) obj).booleanValue());
        }
    });

    /* JADX INFO: renamed from: i0, reason: from kotlin metadata */
    private Ka.a<G> onGrantedBluetoothPermission = new Ka.a() { // from class: n9.p
        @Override // Ka.a
        public final Object invoke() {
            return LoginActivity.k5();
        }
    };

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            LoginActivity.this.getOnBackPressedDispatcher().l();
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ LoginActivity b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a implements l<Long, G> {
            final /* synthetic */ View a;
            final /* synthetic */ b b;

            public a(View view, b bVar) {
                this.a = view;
                this.b = bVar;
            }

            public final void a(Long l) {
                this.a.setOnClickListener(this.b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l) {
                a(l);
                return G.a;
            }
        }

        public b(View view, LoginActivity loginActivity) {
            this.a = view;
            this.b = loginActivity;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            K k = null;
            this.a.setOnClickListener(null);
            Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new Z(new a(this.a, this)));
            q<User> qVarF5 = this.b.f5();
            o4 o4VarE5 = this.b.e5();
            K k2 = this.b.binding;
            if (k2 == null) {
                C1346t.w("binding");
            } else {
                k = k2;
            }
            q.g(qVarF5, new Ka.a[]{o4VarE5.e0(k.A.getText())}, u.FULL_SCREEN, null, 4, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G A5(LoginActivity loginActivity, B8.a aVar) {
        q<User> qVarF5 = loginActivity.f5();
        Ka.a[] aVarArrA = aVar.a();
        q.g(qVarF5, (Ka.a[]) Arrays.copyOf(aVarArrA, aVarArrA.length), null, null, 6, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G B5() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void C5(l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void D5(LoginActivity loginActivity, boolean z) {
        if (z) {
            loginActivity.G().invoke();
        } else {
            loginActivity.finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G g5(UserIdEditLayout userIdEditLayout, LoginActivity loginActivity, EditText it) {
        C1346t.f(it, "it");
        d.c(loginActivity.a5(), new ActionCreate[]{loginActivity.b5().a(userIdEditLayout.getText())}, null, null, 6, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G h5(LoginActivity loginActivity, EditText it) {
        C1346t.f(it, "it");
        d.c(loginActivity.a5(), new ActionCreate[]{loginActivity.b5().b(it.getText().toString())}, null, null, 6, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G i5(LoginActivity loginActivity, p079za.q qVar) {
        C1346t.f(qVar, "<destruct>");
        String str = (String) qVar.a();
        String str2 = (String) qVar.b();
        K k = loginActivity.binding;
        if (k == null) {
            C1346t.w("binding");
            k = null;
        }
        k.B.setEnabled(str.length() > 0 && str2.length() > 0);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G j5(LoginActivity loginActivity, B addCallback) {
        C1346t.f(addCallback, "$this$addCallback");
        Intent intent = new Intent();
        intent.putExtra("key_result_error_for_tps", TpsWebView.a.CANCEL.getCode());
        loginActivity.setResult(0, intent);
        loginActivity.finish();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G k5() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G l5(final LoginActivity loginActivity, RequestStatus requestStatus) {
        s progress = requestStatus.getProgress();
        u displayType = requestStatus.getDisplayType();
        u uVar = u.FULL_SCREEN;
        if (displayType == uVar && progress == s.REQUESTING) {
            loginActivity.x4(loginActivity);
        } else if (displayType == uVar && progress == s.SUCCEEDED) {
            loginActivity.o();
            if (loginActivity.isRetryRequesting) {
                final B8.a<User> aVarF = ((User) loginActivity.g3().getUserStore().b()).f();
                if (aVarF != null) {
                    loginActivity.G5(loginActivity, aVarF, new Ka.a() { // from class: n9.z
                        @Override // Ka.a
                        public final Object invoke() {
                            return LoginActivity.m5(this.a, aVarF);
                        }
                    });
                } else {
                    loginActivity.finish();
                }
            }
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G m5(LoginActivity loginActivity, B8.a aVar) {
        loginActivity.isRetryRequesting = true;
        q<User> qVarF5 = loginActivity.f5();
        Ka.a[] aVarArrA = aVar.a();
        q.g(qVarF5, (Ka.a[]) Arrays.copyOf(aVarArrA, aVarArrA.length), u.FULL_SCREEN, null, 4, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n5(l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G o5(LoginActivity loginActivity, g gVar) {
        if (!gVar.f()) {
            loginActivity.isRefreshTokenExpired = false;
        }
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
    public static final G s5(final LoginActivity loginActivity, UserInfoRealmObject userInfoRealmObject) {
        loginActivity.X2().D0();
        if (!loginActivity.isRefreshTokenExpired) {
            loginActivity.X2().x1(userInfoRealmObject.en());
            f fVar = f.a;
            K k = loginActivity.binding;
            if (k == null) {
                C1346t.w("binding");
                k = null;
            }
            fVar.K0(k.A.getText());
            loginActivity.E5(loginActivity, ((User) loginActivity.g3().getUserStore().b()).getLoginSession());
            final B8.a<User> aVarF = ((User) loginActivity.g3().getUserStore().b()).f();
            if (aVarF != null) {
                loginActivity.G5(loginActivity, aVarF, new Ka.a() { // from class: n9.A
                    @Override // Ka.a
                    public final Object invoke() {
                        return LoginActivity.t5(this.a, aVarF);
                    }
                });
            } else {
                loginActivity.I5(loginActivity, ((User) loginActivity.g3().getUserStore().b()).getRadioNodeToken());
            }
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G t5(LoginActivity loginActivity, B8.a aVar) {
        loginActivity.isRetryRequesting = true;
        q<User> qVarF5 = loginActivity.f5();
        Ka.a[] aVarArrA = aVar.a();
        q.g(qVarF5, (Ka.a[]) Arrays.copyOf(aVarArrA, aVarArrA.length), u.FULL_SCREEN, null, 4, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u5(l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean v5(B8.a aVar) {
        return Boolean.valueOf(aVar != null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean w5(l lVar, Object obj) {
        return (Boolean) lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G x5(final LoginActivity loginActivity, final B8.a aVar) {
        q.g(loginActivity.f5(), new Ka.a[]{loginActivity.e5().B()}, null, null, 6, null);
        Log.e("LoginActivity", aVar.getError().getMessage(), aVar.getError());
        I loadingDialogFragment = loginActivity.getLoadingDialogFragment();
        if (loadingDialogFragment != null) {
            loadingDialogFragment.P(true);
        }
        loginActivity.E0(null);
        if (C1946s.Q(aVar.getError())) {
            C1346t.c(aVar);
            loginActivity.H5(loginActivity, aVar);
        } else if (C1946s.s(aVar.getError())) {
            String string = loginActivity.getString(R.string.label_snack_bar_title_error);
            C1346t.e(string, "getString(...)");
            jp.tokyodisneyresort.portalapp.utils.K.O(loginActivity, string, C1946s.h(aVar.getError(), loginActivity, false, Integer.valueOf(R.string.label_error_server_unavailable), 2, null), new Ka.a() { // from class: n9.u
                @Override // Ka.a
                public final Object invoke() {
                    return LoginActivity.y5(this.a, aVar);
                }
            }, new Ka.a() { // from class: n9.v
                @Override // Ka.a
                public final Object invoke() {
                    return LoginActivity.z5();
                }
            }, false, 32, null);
        } else if (aVar.getError() instanceof DevLoginUtil.DevUserLoginErrorException) {
            String string2 = loginActivity.getString(R.string.label_dialog_dev_id_error_message);
            C1346t.e(string2, "getString(...)");
            jp.tokyodisneyresort.portalapp.utils.K.H(loginActivity, null, string2, null, 8, null);
        } else {
            Ka.a aVar2 = new Ka.a() { // from class: n9.x
                @Override // Ka.a
                public final Object invoke() {
                    return LoginActivity.A5(this.a, aVar);
                }
            };
            Throwable error = aVar.getError();
            Ka.a aVar3 = new Ka.a() { // from class: n9.y
                @Override // Ka.a
                public final Object invoke() {
                    return LoginActivity.B5();
                }
            };
            L l = L.DIALOG;
            String string3 = loginActivity.getString(R.string.label_dialog_title_error);
            C1346t.e(string3, "getString(...)");
            jp.tokyodisneyresort.portalapp.utils.K.s(loginActivity, error, aVar3, aVar2, l, string3, false, 64, null);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G y5(LoginActivity loginActivity, B8.a aVar) {
        q<User> qVarF5 = loginActivity.f5();
        Ka.a[] aVarArrA = aVar.a();
        q.g(qVarF5, (Ka.a[]) Arrays.copyOf(aVarArrA, aVarArrA.length), null, null, 6, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G z5() {
        return G.a;
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.login.a
    public c<String> B0() {
        return this.requestBluetoothPermissionLauncher;
    }

    public void E5(androidx.appcompat.app.c cVar, g gVar) {
        jp.tokyodisneyresort.portalapp.ui.login.a.b.g(this, cVar, gVar);
    }

    public final void F5(ic.b bVar) {
        C1346t.f(bVar, "<set-?>");
        this.subscription = bVar;
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.login.a
    public Ka.a<G> G() {
        return this.onGrantedBluetoothPermission;
    }

    public void G5(androidx.appcompat.app.c cVar, B8.a<User> aVar, Ka.a<G> aVar2) {
        jp.tokyodisneyresort.portalapp.ui.login.a.b.h(this, cVar, aVar, aVar2);
    }

    public void H5(androidx.appcompat.app.c cVar, B8.a<User> aVar) {
        jp.tokyodisneyresort.portalapp.ui.login.a.b.j(this, cVar, aVar);
    }

    public void I5(androidx.appcompat.app.c cVar, RadioNodeTokenRealmObject radioNodeTokenRealmObject) {
        jp.tokyodisneyresort.portalapp.ui.login.a.b.m(this, cVar, radioNodeTokenRealmObject);
    }

    @Override // I8.q0
    public View V2() {
        K k = this.binding;
        if (k == null) {
            C1346t.w("binding");
            k = null;
        }
        ConstraintLayout container = k.w;
        C1346t.e(container, "container");
        return container;
    }

    public final d a5() {
        d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C1346t.w("dispatcher");
        return null;
    }

    public final C1835t1 b5() {
        C1835t1 c1835t1 = this.sharedActionCreator;
        if (c1835t1 != null) {
            return c1835t1;
        }
        C1346t.w("sharedActionCreator");
        return null;
    }

    public final LoginScreenStore c5() {
        LoginScreenStore loginScreenStore = this.sharedStore;
        if (loginScreenStore != null) {
            return loginScreenStore;
        }
        C1346t.w("sharedStore");
        return null;
    }

    public final ic.b d5() {
        ic.b bVar = this.subscription;
        if (bVar != null) {
            return bVar;
        }
        C1346t.w("subscription");
        return null;
    }

    public final o4 e5() {
        o4 o4Var = this.userActions;
        if (o4Var != null) {
            return o4Var;
        }
        C1346t.w("userActions");
        return null;
    }

    public final q<User> f5() {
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
        K kG = androidx.databinding.f.g(this, R.layout.activity_login);
        this.binding = kG;
        K k = null;
        if (kG == null) {
            C1346t.w("binding");
            kG = null;
        }
        kG.B.setEnabled(false);
        K k2 = this.binding;
        if (k2 == null) {
            C1346t.w("binding");
            k2 = null;
        }
        Button loginButton = k2.B;
        C1346t.e(loginButton, "loginButton");
        loginButton.setOnClickListener(new b(loginButton, this));
        K k3 = this.binding;
        if (k3 == null) {
            C1346t.w("binding");
            k3 = null;
        }
        OlcToolbar toolbar = k3.D;
        C1346t.e(toolbar, "toolbar");
        toolbar.setNavigationOnClickListener(new a());
        K k4 = this.binding;
        if (k4 == null) {
            C1346t.w("binding");
            k4 = null;
        }
        final UserIdEditLayout userIdEditLayout = k4.A;
        userIdEditLayout.setEditTextStateChanged(new l() { // from class: n9.q
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return LoginActivity.g5(userIdEditLayout, this, (EditText) obj);
            }
        });
        K k5 = this.binding;
        if (k5 == null) {
            C1346t.w("binding");
            k5 = null;
        }
        k5.C.setEditTextStateChanged(new l() { // from class: n9.r
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return LoginActivity.h5(this.a, (EditText) obj);
            }
        });
        String strR = f.a.r();
        if (!Ua.s.i0(strR)) {
            K k6 = this.binding;
            if (k6 == null) {
                C1346t.w("binding");
                k6 = null;
            }
            k6.A.setText(strR);
            K k7 = this.binding;
            if (k7 == null) {
                C1346t.w("binding");
            } else {
                k = k7;
            }
            k.A.K();
            d.c(a5(), new ActionCreate[]{b5().a(strR)}, null, null, 6, null);
        }
        g loginSession = ((User) g3().getUserStore().b()).getLoginSession();
        boolean zF = loginSession != null ? loginSession.f() : false;
        this.isRefreshTokenExpired = zF;
        if (zF) {
            q.g(f5(), new Ka.a[]{e5().j0()}, null, null, 6, null);
        }
        C1960z0.z(C1960z0.j(c5().D(), c5().E()), this, new l() { // from class: n9.s
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return LoginActivity.i5(this.a, (p079za.q) obj);
            }
        });
        D.b(getOnBackPressedDispatcher(), (m) null, false, new l() { // from class: n9.t
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return LoginActivity.j5(this.a, (B) obj);
            }
        }, 3, (Object) null);
        X2().w1("Login");
        w7.d.a.k(this, w7.b.t0);
    }

    @Override // I8.q0
    protected void onPause() {
        super.onPause();
        d5().d();
        A4();
    }

    @Override // I8.q0
    protected void onResume() {
        super.onResume();
        y4();
        F5(new ic.b());
        ic.b bVarD5 = d5();
        Tb.c<R> cVarF = g3().getUserStore().b.f(new C0());
        final l lVar = new l() { // from class: n9.l
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return LoginActivity.l5(this.a, (RequestStatus) obj);
            }
        };
        h hVarV = cVarF.v(new Xb.b() { // from class: n9.C
            @Override // Xb.b
            public final void a(Object obj) {
                LoginActivity.n5(lVar, obj);
            }
        });
        C1346t.e(hVarV, "subscribe(...)");
        dc.b.a(bVarD5, hVarV);
        ic.b bVarD6 = d5();
        Tb.c<R> cVarF2 = g3().getUserStore().c.f(new C0());
        final l lVar2 = new l() { // from class: n9.D
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return LoginActivity.o5(this.a, (g) obj);
            }
        };
        h hVarV2 = cVarF2.v(new Xb.b() { // from class: n9.E
            @Override // Xb.b
            public final void a(Object obj) {
                LoginActivity.p5(lVar2, obj);
            }
        });
        C1346t.e(hVarV2, "subscribe(...)");
        dc.b.a(bVarD6, hVarV2);
        ic.b bVarD7 = d5();
        hc.a<UserInfoRealmObject> aVar = g3().getUserStore().d;
        final l lVar3 = new l() { // from class: n9.F
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return LoginActivity.q5((UserInfoRealmObject) obj);
            }
        };
        Tb.c<R> cVarF3 = aVar.k(new Xb.d() { // from class: n9.G
            @Override // Xb.d
            public final Object a(Object obj) {
                return LoginActivity.r5(lVar3, obj);
            }
        }).f(new C0());
        final l lVar4 = new l() { // from class: n9.H
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return LoginActivity.s5(this.a, (UserInfoRealmObject) obj);
            }
        };
        h hVarV3 = cVarF3.v(new Xb.b() { // from class: n9.I
            @Override // Xb.b
            public final void a(Object obj) {
                LoginActivity.u5(lVar4, obj);
            }
        });
        C1346t.e(hVarV3, "subscribe(...)");
        dc.b.a(bVarD7, hVarV3);
        ic.b bVarD8 = d5();
        hc.a<B8.a<User>> aVar2 = g3().getUserStore().g;
        final l lVar5 = new l() { // from class: n9.m
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return LoginActivity.v5((a) obj);
            }
        };
        Tb.c<R> cVarF4 = aVar2.k(new Xb.d() { // from class: n9.n
            @Override // Xb.d
            public final Object a(Object obj) {
                return LoginActivity.w5(lVar5, obj);
            }
        }).f(new C0());
        final l lVar6 = new l() { // from class: n9.w
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return LoginActivity.x5(this.a, (a) obj);
            }
        };
        h hVarV4 = cVarF4.v(new Xb.b() { // from class: n9.B
            @Override // Xb.b
            public final void a(Object obj) {
                LoginActivity.C5(lVar6, obj);
            }
        });
        C1346t.e(hVarV4, "subscribe(...)");
        dc.b.a(bVarD8, hVarV4);
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.login.a
    public void q(Ka.a<G> aVar) {
        C1346t.f(aVar, "<set-?>");
        this.onGrantedBluetoothPermission = aVar;
    }
}
