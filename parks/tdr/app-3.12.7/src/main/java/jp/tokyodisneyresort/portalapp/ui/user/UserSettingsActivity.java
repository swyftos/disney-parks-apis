package jp.tokyodisneyresort.portalapp.ui.user;

import C8.User;
import H8.p0;
import K8.Z;
import K8.i0;
import L7.APIError;
import L7.y0;
import X8.ShowBeforeLoginDialogEvent;
import X8.y;
import Y7.LoginSession;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.id.android.Guest;
import com.disney.id.android.InterfaceC2556u;
import com.disney.id.android.NotInitialized;
import com.disney.id.android.OneIDError;
import com.disney.id.android.P;
import com.disney.id.android.Q;
import com.disney.id.android.UpdateProfileCallbackData;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.domain.apis.exceptions.ApiException;
import jp.tokyodisneyresort.portalapp.domain.realm.UserInfoRealmObject;
import jp.tokyodisneyresort.portalapp.flux.stores.UserSettingsScreenStore;
import jp.tokyodisneyresort.portalapp.ui.avatar.AvatarSelectActivity;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.main.my.AvatarIconView;
import jp.tokyodisneyresort.portalapp.ui.news.MessageListActivity;
import jp.tokyodisneyresort.portalapp.ui.news.NewsListActivity;
import jp.tokyodisneyresort.portalapp.ui.otherInformation.OtherInformationActivity;
import jp.tokyodisneyresort.portalapp.ui.purchasehistory.PurchaseHistoryActivity;
import jp.tokyodisneyresort.portalapp.ui.user.UserSettingsActivity;
import jp.tokyodisneyresort.portalapp.ui.webview.WebViewActivity;
import jp.tokyodisneyresort.portalapp.utils.C4363b0;
import jp.tokyodisneyresort.portalapp.utils.E0;
import jp.tokyodisneyresort.portalapp.utils.M;
import jp.tokyodisneyresort.portalapp.utils.N;
import jp.tokyodisneyresort.portalapp.utils.n0;
import p139k7.a;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p243s7.C4877d;
import p243s7.EnumC4875b;
import p243s7.U;
import p256t7.N0;
import p283v8.ActionCreate;
import p283v8.RequestStatus;
import p285va.P0;
import p296w8.Q4;
import p296w8.R4;
import p311xa.A0;
import p311xa.C5742s;
import p311xa.Z0;
import p311xa.s1;
import p337za.G;

/* JADX INFO: compiled from: UserSettingsActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 `2\u00020\u0001:\u0002abB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\tJ%\u0010\u000f\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\u0003J\u0019\u0010\u0015\u001a\u00020\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J)\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00172\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0014¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u001e\u0010\u0003J\u000f\u0010\u001f\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u001f\u0010\u0003J\u000f\u0010 \u001a\u00020\u0004H\u0016¢\u0006\u0004\b \u0010\u0003J\u000f\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b\"\u0010#R\u0016\u0010'\u001a\u00020$8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b%\u0010&R\"\u0010/\u001a\u00020(8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\"\u00107\u001a\u0002008\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\"\u0010?\u001a\u0002088\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\"\u0010G\u001a\u00020@8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR.\u0010Q\u001a\b\u0012\u0004\u0012\u00020I0H8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\bJ\u0010K\u0012\u0004\bP\u0010\u0003\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR\u0016\u0010U\u001a\u00020R8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bS\u0010TR\u0018\u0010Y\u001a\u0004\u0018\u00010V8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010XR\u001d\u0010_\u001a\u0004\u0018\u00010Z8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010^¨\u0006c"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/user/UserSettingsActivity;", "LH8/p0;", "<init>", "()V", "Lza/G;", "j5", "", "isLoggedIn", "B5", "(Z)V", "C5", "", "error", "Lkotlin/Function0;", "retry", "D5", "(Ljava/lang/Throwable;LKa/a;)V", "M5", "K5", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "", "requestCode", "resultCode", "Landroid/content/Intent;", Guest.DATA, "onActivityResult", "(IILandroid/content/Intent;)V", "onResume", "onPause", "finish", "Landroid/view/View;", "U2", "()Landroid/view/View;", "Lt7/N0;", "E", "Lt7/N0;", "binding", "Ljp/tokyodisneyresort/portalapp/flux/stores/UserSettingsScreenStore;", "F", "Ljp/tokyodisneyresort/portalapp/flux/stores/UserSettingsScreenStore;", "g5", "()Ljp/tokyodisneyresort/portalapp/flux/stores/UserSettingsScreenStore;", "setStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/UserSettingsScreenStore;)V", "store", "Lw8/R4;", "G", "Lw8/R4;", "d5", "()Lw8/R4;", "setActionCreator", "(Lw8/R4;)V", "actionCreator", "Lv8/d;", "H", "Lv8/d;", "f5", "()Lv8/d;", "setDispatcher", "(Lv8/d;)V", "dispatcher", "Lw8/Q4;", "I", "Lw8/Q4;", "i5", "()Lw8/Q4;", "setUserActionCreator", "(Lw8/Q4;)V", "userActionCreator", "Lv8/r;", "LC8/P;", "J", "Lv8/r;", "e5", "()Lv8/r;", "setAsyncUserDispatcher", "(Lv8/r;)V", "getAsyncUserDispatcher$annotations", "asyncUserDispatcher", "Lic/b;", "V", "Lic/b;", "compositeSubscription", "", "W", "Ljava/lang/Long;", "newAvatarId", "Lsa/n;", "X", "Lza/k;", "h5", "()Lsa/n;", "transitionType", "Y", "b", "a", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UserSettingsActivity extends p0 {

    /* JADX INFO: renamed from: E, reason: collision with root package name and from kotlin metadata */
    private N0 binding;

    /* JADX INFO: renamed from: F, reason: collision with root package name and from kotlin metadata */
    @a
    public UserSettingsScreenStore store;

    /* JADX INFO: renamed from: G, reason: collision with root package name and from kotlin metadata */
    @a
    public R4 actionCreator;

    /* JADX INFO: renamed from: H, reason: collision with root package name and from kotlin metadata */
    @a
    public p283v8.d dispatcher;

    /* JADX INFO: renamed from: I, reason: collision with root package name and from kotlin metadata */
    @a
    public Q4 userActionCreator;

    /* JADX INFO: renamed from: J, reason: collision with root package name and from kotlin metadata */
    @a
    public p283v8.r<User> asyncUserDispatcher;

    /* JADX INFO: renamed from: V, reason: collision with root package name and from kotlin metadata */
    private ic.b compositeSubscription;

    /* JADX INFO: renamed from: W, reason: collision with root package name and from kotlin metadata */
    private Long newAvatarId = -1L;

    /* JADX INFO: renamed from: X, reason: collision with root package name and from kotlin metadata */
    private final p337za.k transitionType = p337za.l.a(new Ka.a() { // from class: ua.P
        @Override // Ka.a
        public final Object invoke() {
            return UserSettingsActivity.O5(this.f56737a);
        }
    });

    /* JADX INFO: compiled from: UserSettingsActivity.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/user/UserSettingsActivity$b;", "Lcom/disney/id/android/Q;", "<init>", "(Ljp/tokyodisneyresort/portalapp/ui/user/UserSettingsActivity;)V", "Lcom/disney/id/android/P;", "state", "Lza/G;", "a", "(Lcom/disney/id/android/P;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class b implements Q {
        public b() {
        }

        @Override // com.disney.id.android.Q
        public void a(P state) {
            C4448t.f(state, "state");
            if (state == P.PermanentFailure) {
                UserSettingsActivity.this.K5();
            }
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            UserSettingsActivity.this.getOnBackPressedDispatcher().l();
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/c0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class d implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f46609a;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a implements Ka.l<Long, G> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ View f46610a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ d f46611b;

            public a(View view, d dVar) {
                this.f46610a = view;
                this.f46611b = dVar;
            }

            public final void a(Long l10) {
                this.f46610a.setOnClickListener(this.f46611b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l10) {
                a(l10);
                return G.f62060a;
            }
        }

        public d(View view) {
            this.f46609a = view;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v10) {
            this.f46609a.setOnClickListener(null);
            Tb.c.y(s1.o(this.f46609a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new C4363b0(new a(this.f46609a, this)));
            W8.a.f12775a.b(new ShowBeforeLoginDialogEvent(1000));
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/c0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class e implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f46612a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ UserSettingsActivity f46613b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a implements Ka.l<Long, G> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ View f46614a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ e f46615b;

            public a(View view, e eVar) {
                this.f46614a = view;
                this.f46615b = eVar;
            }

            public final void a(Long l10) {
                this.f46614a.setOnClickListener(this.f46615b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l10) {
                a(l10);
                return G.f62060a;
            }
        }

        public e(View view, UserSettingsActivity userSettingsActivity) {
            this.f46612a = view;
            this.f46613b = userSettingsActivity;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v10) {
            this.f46612a.setOnClickListener(null);
            Tb.c.y(s1.o(this.f46612a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new C4363b0(new a(this.f46612a, this)));
            UserSettingsActivity userSettingsActivity = this.f46613b;
            userSettingsActivity.startActivity(WebViewActivity.Companion.b(WebViewActivity.INSTANCE, userSettingsActivity, Z0.a(y0.APP_PRIVACY), false, null, 12, null));
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/c0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class f implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f46616a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ UserSettingsActivity f46617b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a implements Ka.l<Long, G> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ View f46618a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ f f46619b;

            public a(View view, f fVar) {
                this.f46618a = view;
                this.f46619b = fVar;
            }

            public final void a(Long l10) {
                this.f46618a.setOnClickListener(this.f46619b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l10) {
                a(l10);
                return G.f62060a;
            }
        }

        public f(View view, UserSettingsActivity userSettingsActivity) {
            this.f46616a = view;
            this.f46617b = userSettingsActivity;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v10) {
            this.f46616a.setOnClickListener(null);
            Tb.c.y(s1.o(this.f46616a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new C4363b0(new a(this.f46616a, this)));
            UserSettingsActivity userSettingsActivity = this.f46617b;
            userSettingsActivity.startActivity(WebViewActivity.Companion.b(WebViewActivity.INSTANCE, userSettingsActivity, Z0.a(y0.APP_TERM), false, null, 12, null));
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/c0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class g implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f46620a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ UserSettingsActivity f46621b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a implements Ka.l<Long, G> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ View f46622a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ g f46623b;

            public a(View view, g gVar) {
                this.f46622a = view;
                this.f46623b = gVar;
            }

            public final void a(Long l10) {
                this.f46622a.setOnClickListener(this.f46623b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l10) {
                a(l10);
                return G.f62060a;
            }
        }

        public g(View view, UserSettingsActivity userSettingsActivity) {
            this.f46620a = view;
            this.f46621b = userSettingsActivity;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v10) {
            this.f46620a.setOnClickListener(null);
            Tb.c.y(s1.o(this.f46620a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new C4363b0(new a(this.f46620a, this)));
            UserSettingsActivity userSettingsActivity = this.f46621b;
            userSettingsActivity.startActivity(WebViewActivity.Companion.b(WebViewActivity.INSTANCE, userSettingsActivity, Z0.a(y0.APP_THEME_PARK_TERMS_OF_USE), false, null, 12, null));
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/c0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class h implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f46624a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ UserSettingsActivity f46625b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a implements Ka.l<Long, G> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ View f46626a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ h f46627b;

            public a(View view, h hVar) {
                this.f46626a = view;
                this.f46627b = hVar;
            }

            public final void a(Long l10) {
                this.f46626a.setOnClickListener(this.f46627b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l10) {
                a(l10);
                return G.f62060a;
            }
        }

        public h(View view, UserSettingsActivity userSettingsActivity) {
            this.f46624a = view;
            this.f46625b = userSettingsActivity;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v10) {
            this.f46624a.setOnClickListener(null);
            Tb.c.y(s1.o(this.f46624a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new C4363b0(new a(this.f46624a, this)));
            this.f46625b.startActivity(new Intent(this.f46625b, (Class<?>) OtherInformationActivity.class));
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/c0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class i implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f46628a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ UserSettingsActivity f46629b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a implements Ka.l<Long, G> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ View f46630a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ i f46631b;

            public a(View view, i iVar) {
                this.f46630a = view;
                this.f46631b = iVar;
            }

            public final void a(Long l10) {
                this.f46630a.setOnClickListener(this.f46631b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l10) {
                a(l10);
                return G.f62060a;
            }
        }

        public i(View view, UserSettingsActivity userSettingsActivity) {
            this.f46628a = view;
            this.f46629b = userSettingsActivity;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v10) {
            this.f46628a.setOnClickListener(null);
            Tb.c.y(s1.o(this.f46628a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new C4363b0(new a(this.f46628a, this)));
            Z zB = Z.INSTANCE.b(this.f46629b.new s());
            zB.p(new t(zB, this.f46629b));
            zB.L(this.f46629b.getSupportFragmentManager(), "OlcBlurDialogFragment");
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/c0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class j implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f46632a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ UserSettingsActivity f46633b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a implements Ka.l<Long, G> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ View f46634a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ j f46635b;

            public a(View view, j jVar) {
                this.f46634a = view;
                this.f46635b = jVar;
            }

            public final void a(Long l10) {
                this.f46634a.setOnClickListener(this.f46635b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l10) {
                a(l10);
                return G.f62060a;
            }
        }

        public j(View view, UserSettingsActivity userSettingsActivity) {
            this.f46632a = view;
            this.f46633b = userSettingsActivity;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v10) {
            this.f46632a.setOnClickListener(null);
            Tb.c.y(s1.o(this.f46632a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new C4363b0(new a(this.f46632a, this)));
            this.f46633b.M5();
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/c0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class k implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f46636a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ UserSettingsActivity f46637b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a implements Ka.l<Long, G> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ View f46638a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ k f46639b;

            public a(View view, k kVar) {
                this.f46638a = view;
                this.f46639b = kVar;
            }

            public final void a(Long l10) {
                this.f46638a.setOnClickListener(this.f46639b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l10) {
                a(l10);
                return G.f62060a;
            }
        }

        public k(View view, UserSettingsActivity userSettingsActivity) {
            this.f46636a = view;
            this.f46637b = userSettingsActivity;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v10) {
            this.f46636a.setOnClickListener(null);
            Tb.c.y(s1.o(this.f46636a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new C4363b0(new a(this.f46636a, this)));
            this.f46637b.startActivityForResult(new Intent(this.f46637b, (Class<?>) PurchaseHistoryActivity.class), 1002);
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/c0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class l implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f46640a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ UserSettingsActivity f46641b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a implements Ka.l<Long, G> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ View f46642a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ l f46643b;

            public a(View view, l lVar) {
                this.f46642a = view;
                this.f46643b = lVar;
            }

            public final void a(Long l10) {
                this.f46642a.setOnClickListener(this.f46643b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l10) {
                a(l10);
                return G.f62060a;
            }
        }

        public l(View view, UserSettingsActivity userSettingsActivity) {
            this.f46640a = view;
            this.f46641b = userSettingsActivity;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v10) {
            this.f46640a.setOnClickListener(null);
            Tb.c.y(s1.o(this.f46640a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new C4363b0(new a(this.f46640a, this)));
            UserSettingsActivity userSettingsActivity = this.f46641b;
            userSettingsActivity.startActivity(NotificationSettingsActivity.Companion.b(NotificationSettingsActivity.INSTANCE, userSettingsActivity, null, 2, null));
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/c0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class m implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f46644a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ UserSettingsActivity f46645b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a implements Ka.l<Long, G> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ View f46646a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ m f46647b;

            public a(View view, m mVar) {
                this.f46646a = view;
                this.f46647b = mVar;
            }

            public final void a(Long l10) {
                this.f46646a.setOnClickListener(this.f46647b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l10) {
                a(l10);
                return G.f62060a;
            }
        }

        public m(View view, UserSettingsActivity userSettingsActivity) {
            this.f46644a = view;
            this.f46645b = userSettingsActivity;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v10) {
            this.f46644a.setOnClickListener(null);
            Tb.c.y(s1.o(this.f46644a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new C4363b0(new a(this.f46644a, this)));
            UserSettingsActivity userSettingsActivity = this.f46645b;
            Intent intent = new Intent(this.f46645b, (Class<?>) NewsListActivity.class);
            intent.putExtra("key_transition_type", sa.n.e.f51692b);
            userSettingsActivity.startActivity(intent);
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/c0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class n implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f46648a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ UserSettingsActivity f46649b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a implements Ka.l<Long, G> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ View f46650a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ n f46651b;

            public a(View view, n nVar) {
                this.f46650a = view;
                this.f46651b = nVar;
            }

            public final void a(Long l10) {
                this.f46650a.setOnClickListener(this.f46651b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l10) {
                a(l10);
                return G.f62060a;
            }
        }

        public n(View view, UserSettingsActivity userSettingsActivity) {
            this.f46648a = view;
            this.f46649b = userSettingsActivity;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v10) {
            this.f46648a.setOnClickListener(null);
            Tb.c.y(s1.o(this.f46648a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new C4363b0(new a(this.f46648a, this)));
            UserSettingsActivity userSettingsActivity = this.f46649b;
            userSettingsActivity.startActivity(MessageListActivity.INSTANCE.a(userSettingsActivity));
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/c0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class o implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f46652a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ UserSettingsActivity f46653b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a implements Ka.l<Long, G> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ View f46654a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ o f46655b;

            public a(View view, o oVar) {
                this.f46654a = view;
                this.f46655b = oVar;
            }

            public final void a(Long l10) {
                this.f46654a.setOnClickListener(this.f46655b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l10) {
                a(l10);
                return G.f62060a;
            }
        }

        public o(View view, UserSettingsActivity userSettingsActivity) {
            this.f46652a = view;
            this.f46653b = userSettingsActivity;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v10) {
            this.f46652a.setOnClickListener(null);
            Tb.c.y(s1.o(this.f46652a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new C4363b0(new a(this.f46652a, this)));
            UserSettingsActivity userSettingsActivity = this.f46653b;
            userSettingsActivity.startActivity(WebViewActivity.Companion.b(WebViewActivity.INSTANCE, userSettingsActivity, Z0.a(y0.APP_USE), false, null, 12, null));
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/c0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class p implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f46656a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ UserSettingsActivity f46657b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a implements Ka.l<Long, G> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ View f46658a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ p f46659b;

            public a(View view, p pVar) {
                this.f46658a = view;
                this.f46659b = pVar;
            }

            public final void a(Long l10) {
                this.f46658a.setOnClickListener(this.f46659b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l10) {
                a(l10);
                return G.f62060a;
            }
        }

        public p(View view, UserSettingsActivity userSettingsActivity) {
            this.f46656a = view;
            this.f46657b = userSettingsActivity;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v10) {
            this.f46656a.setOnClickListener(null);
            Tb.c.y(s1.o(this.f46656a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new C4363b0(new a(this.f46656a, this)));
            UserSettingsActivity userSettingsActivity = this.f46657b;
            userSettingsActivity.startActivity(WebViewActivity.Companion.b(WebViewActivity.INSTANCE, userSettingsActivity, Z0.a(y0.APP_FAQ), false, null, 12, null));
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/c0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class q implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f46660a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ UserSettingsActivity f46661b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a implements Ka.l<Long, G> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ View f46662a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ q f46663b;

            public a(View view, q qVar) {
                this.f46662a = view;
                this.f46663b = qVar;
            }

            public final void a(Long l10) {
                this.f46662a.setOnClickListener(this.f46663b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l10) {
                a(l10);
                return G.f62060a;
            }
        }

        public q(View view, UserSettingsActivity userSettingsActivity) {
            this.f46660a = view;
            this.f46661b = userSettingsActivity;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v10) {
            this.f46660a.setOnClickListener(null);
            Tb.c.y(s1.o(this.f46660a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new C4363b0(new a(this.f46660a, this)));
            P0.f57553a.m(this.f46661b, Z0.a(y0.APP_INQUIRY), this.f46661b.new r());
        }
    }

    /* JADX INFO: compiled from: UserSettingsActivity.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class r implements Ka.l<Intent, G> {
        r() {
        }

        public final void a(Intent intent) {
            C4448t.f(intent, "intent");
            UserSettingsActivity.this.startActivity(intent);
        }

        @Override // Ka.l
        public /* bridge */ /* synthetic */ G invoke(Intent intent) {
            a(intent);
            return G.f62060a;
        }
    }

    /* JADX INFO: compiled from: UserSettingsActivity.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class s implements Ka.l<Z.a, G> {
        s() {
        }

        public final void a(Z.a build) {
            C4448t.f(build, "$this$build");
            build.f(UserSettingsActivity.this.getString(R$string.title_logout_dialog));
            String string = UserSettingsActivity.this.getString(R$string.label_ok);
            C4448t.e(string, "getString(...)");
            build.a(string, Z.b.TERTIARY);
            String string2 = UserSettingsActivity.this.getString(R$string.label_cancel);
            C4448t.e(string2, "getString(...)");
            build.a(string2, Z.b.PRIMARY);
            build.c(false);
        }

        @Override // Ka.l
        public /* bridge */ /* synthetic */ G invoke(Z.a aVar) {
            a(aVar);
            return G.f62060a;
        }
    }

    /* JADX INFO: compiled from: UserSettingsActivity.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class t implements Ka.l<String, G> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Z f46666a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ UserSettingsActivity f46667b;

        t(Z z10, UserSettingsActivity userSettingsActivity) {
            this.f46666a = z10;
            this.f46667b = userSettingsActivity;
        }

        public final void a(String label) throws NotInitialized {
            C4448t.f(label, "label");
            if (C4448t.a(label, this.f46666a.getString(R$string.label_ok))) {
                this.f46667b.j5();
            } else if (C4448t.a(label, this.f46666a.getString(R$string.label_cancel))) {
                this.f46666a.w();
            }
        }

        @Override // Ka.l
        public /* bridge */ /* synthetic */ G invoke(String str) throws NotInitialized {
            a(str);
            return G.f62060a;
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/c0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class u implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f46668a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ UserSettingsActivity f46669b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a implements Ka.l<Long, G> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ View f46670a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ u f46671b;

            public a(View view, u uVar) {
                this.f46670a = view;
                this.f46671b = uVar;
            }

            public final void a(Long l10) {
                this.f46670a.setOnClickListener(this.f46671b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l10) {
                a(l10);
                return G.f62060a;
            }
        }

        public u(View view, UserSettingsActivity userSettingsActivity) {
            this.f46668a = view;
            this.f46669b = userSettingsActivity;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v10) {
            this.f46668a.setOnClickListener(null);
            Tb.c.y(s1.o(this.f46668a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new C4363b0(new a(this.f46668a, this)));
            UserSettingsActivity userSettingsActivity = this.f46669b;
            userSettingsActivity.startActivityForResult(UserAgreementItemsActivity.INSTANCE.a(userSettingsActivity), 1040);
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/c0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class v implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f46672a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ UserSettingsActivity f46673b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a implements Ka.l<Long, G> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ View f46674a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ v f46675b;

            public a(View view, v vVar) {
                this.f46674a = view;
                this.f46675b = vVar;
            }

            public final void a(Long l10) {
                this.f46674a.setOnClickListener(this.f46675b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l10) {
                a(l10);
                return G.f62060a;
            }
        }

        public v(View view, UserSettingsActivity userSettingsActivity) {
            this.f46672a = view;
            this.f46673b = userSettingsActivity;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v10) {
            this.f46672a.setOnClickListener(null);
            Tb.c.y(s1.o(this.f46672a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new C4363b0(new a(this.f46672a, this)));
            UserSettingsActivity userSettingsActivity = this.f46673b;
            userSettingsActivity.startActivity(UserCommercialDisplayItemsActivity.INSTANCE.a(userSettingsActivity));
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/c0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class w implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f46676a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ UserSettingsActivity f46677b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ UserInfoRealmObject f46678c;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a implements Ka.l<Long, G> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ View f46679a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ w f46680b;

            public a(View view, w wVar) {
                this.f46679a = view;
                this.f46680b = wVar;
            }

            public final void a(Long l10) {
                this.f46679a.setOnClickListener(this.f46680b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l10) {
                a(l10);
                return G.f62060a;
            }
        }

        public w(View view, UserSettingsActivity userSettingsActivity, UserInfoRealmObject userInfoRealmObject) {
            this.f46676a = view;
            this.f46677b = userSettingsActivity;
            this.f46678c = userInfoRealmObject;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v10) {
            this.f46676a.setOnClickListener(null);
            Tb.c.y(s1.o(this.f46676a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new C4363b0(new a(this.f46676a, this)));
            UserSettingsActivity.q5(this.f46677b, this.f46678c);
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/c0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class x implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f46681a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ UserSettingsActivity f46682b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ UserInfoRealmObject f46683c;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a implements Ka.l<Long, G> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ View f46684a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ x f46685b;

            public a(View view, x xVar) {
                this.f46684a = view;
                this.f46685b = xVar;
            }

            public final void a(Long l10) {
                this.f46684a.setOnClickListener(this.f46685b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l10) {
                a(l10);
                return G.f62060a;
            }
        }

        public x(View view, UserSettingsActivity userSettingsActivity, UserInfoRealmObject userInfoRealmObject) {
            this.f46681a = view;
            this.f46682b = userSettingsActivity;
            this.f46683c = userInfoRealmObject;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v10) {
            this.f46681a.setOnClickListener(null);
            Tb.c.y(s1.o(this.f46681a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new C4363b0(new a(this.f46681a, this)));
            UserSettingsActivity.q5(this.f46682b, this.f46683c);
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/c0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class y implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f46686a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f46687b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ UserSettingsActivity f46688c;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a implements Ka.l<Long, G> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ View f46689a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ y f46690b;

            public a(View view, y yVar) {
                this.f46689a = view;
                this.f46690b = yVar;
            }

            public final void a(Long l10) {
                this.f46689a.setOnClickListener(this.f46690b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l10) {
                a(l10);
                return G.f62060a;
            }
        }

        public y(View view, boolean z10, UserSettingsActivity userSettingsActivity) {
            this.f46686a = view;
            this.f46687b = z10;
            this.f46688c = userSettingsActivity;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v10) {
            this.f46686a.setOnClickListener(null);
            Tb.c.y(s1.o(this.f46686a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new C4363b0(new a(this.f46686a, this)));
            if (this.f46687b) {
                this.f46688c.startActivity(new Intent(this.f46688c, (Class<?>) JoinGroupIdActivity.class));
            } else {
                W8.a.f12775a.b(new ShowBeforeLoginDialogEvent(1003));
            }
        }
    }

    /* JADX INFO: compiled from: UserSettingsActivity.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/user/UserSettingsActivity$z", "Lcom/disney/id/android/u;", "Lcom/disney/id/android/UpdateProfileCallbackData;", Guest.DATA, "Lza/G;", "f", "(Lcom/disney/id/android/UpdateProfileCallbackData;)V", "i", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class z implements InterfaceC2556u<UpdateProfileCallbackData> {
        z() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final G g() {
            return G.f62060a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final G h() {
            return G.f62060a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void j(UserSettingsActivity userSettingsActivity) throws NotInitialized {
            userSettingsActivity.j5();
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @Override // com.disney.id.android.InterfaceC2556u
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void b(UpdateProfileCallbackData data) {
            C4448t.f(data, "data");
            OneIDError error = data.getError();
            String code = error != null ? error.getCode() : null;
            if (code != null) {
                switch (code.hashCode()) {
                    case -1466757626:
                        if (!code.equals(OneIDError.TIMED_OUT)) {
                            return;
                        }
                        break;
                    case -909729162:
                        if (code.equals(OneIDError.NOT_LOGGED_IN)) {
                            M.s(UserSettingsActivity.this, new ApiException(C4423q.e(new APIError("error.invalidRefreshToken", null, null, null, null, null, 62, null))), new Ka.a() { // from class: ua.Y
                                @Override // Ka.a
                                public final Object invoke() {
                                    return UserSettingsActivity.z.g();
                                }
                            }, new Ka.a() { // from class: ua.Z
                                @Override // Ka.a
                                public final Object invoke() {
                                    return UserSettingsActivity.z.h();
                                }
                            }, null, null, false, 112, null);
                            return;
                        }
                        return;
                    case 994755612:
                        if (!code.equals(OneIDError.NO_CONNECTION)) {
                            return;
                        }
                        break;
                    case 1776037267:
                        if (!code.equals(OneIDError.UNKNOWN)) {
                            return;
                        }
                        break;
                    default:
                        return;
                }
                UserSettingsActivity.this.K5();
            }
        }

        @Override // com.disney.id.android.InterfaceC2556u
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public void a(UpdateProfileCallbackData data) {
            C4448t.f(data, "data");
            if (data.getGuest() != null) {
                p283v8.r.g(UserSettingsActivity.this.e5(), new Ka.a[]{UserSettingsActivity.this.i5().H()}, null, null, 6, null);
            } else {
                final UserSettingsActivity userSettingsActivity = UserSettingsActivity.this;
                new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: ua.a0
                    @Override // java.lang.Runnable
                    public final void run() throws NotInitialized {
                        UserSettingsActivity.z.j(userSettingsActivity);
                    }
                }, 1000L);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void A5(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    private final void B5(boolean isLoggedIn) {
        N0 n10 = this.binding;
        N0 n11 = null;
        if (n10 == null) {
            C4448t.w("binding");
            n10 = null;
        }
        Button loginButton = n10.f52449G;
        C4448t.e(loginButton, "loginButton");
        loginButton.setVisibility(!isLoggedIn ? 0 : 8);
        N0 n12 = this.binding;
        if (n12 == null) {
            C4448t.w("binding");
            n12 = null;
        }
        ConstraintLayout userInfoLayout = n12.f52466X;
        C4448t.e(userInfoLayout, "userInfoLayout");
        userInfoLayout.setVisibility(isLoggedIn ? 0 : 8);
        N0 n13 = this.binding;
        if (n13 == null) {
            C4448t.w("binding");
            n13 = null;
        }
        TextView userInfoHeaderText = n13.f52465W;
        C4448t.e(userInfoHeaderText, "userInfoHeaderText");
        userInfoHeaderText.setVisibility(isLoggedIn ? 0 : 8);
        N0 n14 = this.binding;
        if (n14 == null) {
            C4448t.w("binding");
            n14 = null;
        }
        TextView userInfoText = n14.f52467Y;
        C4448t.e(userInfoText, "userInfoText");
        userInfoText.setVisibility(isLoggedIn ? 0 : 8);
        N0 n15 = this.binding;
        if (n15 == null) {
            C4448t.w("binding");
            n15 = null;
        }
        TextView purchaseHistoryText = n15.f52459Q;
        C4448t.e(purchaseHistoryText, "purchaseHistoryText");
        purchaseHistoryText.setVisibility(isLoggedIn ? 0 : 8);
        N0 n16 = this.binding;
        if (n16 == null) {
            C4448t.w("binding");
            n16 = null;
        }
        TextView configurationHeaderText = n16.f52444B;
        C4448t.e(configurationHeaderText, "configurationHeaderText");
        configurationHeaderText.setVisibility(isLoggedIn ? 0 : 8);
        N0 n17 = this.binding;
        if (n17 == null) {
            C4448t.w("binding");
            n17 = null;
        }
        TextView notificationText = n17.f52455M;
        C4448t.e(notificationText, "notificationText");
        notificationText.setVisibility(isLoggedIn ? 0 : 8);
        N0 n18 = this.binding;
        if (n18 == null) {
            C4448t.w("binding");
            n18 = null;
        }
        TextView brazeNewsText = n18.f52472z;
        C4448t.e(brazeNewsText, "brazeNewsText");
        brazeNewsText.setVisibility(isLoggedIn ? 0 : 8);
        N0 n19 = this.binding;
        if (n19 == null) {
            C4448t.w("binding");
            n19 = null;
        }
        View logoutBorder = n19.f52450H;
        C4448t.e(logoutBorder, "logoutBorder");
        logoutBorder.setVisibility(isLoggedIn ? 0 : 8);
        N0 n20 = this.binding;
        if (n20 == null) {
            C4448t.w("binding");
        } else {
            n11 = n20;
        }
        TextView logoutText = n11.f52451I;
        C4448t.e(logoutText, "logoutText");
        logoutText.setVisibility(isLoggedIn ? 0 : 8);
    }

    private final void C5(boolean isLoggedIn) {
        N0 n10 = this.binding;
        if (n10 == null) {
            C4448t.w("binding");
            n10 = null;
        }
        TextView joinGroupText = n10.f52448F;
        C4448t.e(joinGroupText, "joinGroupText");
        joinGroupText.setOnClickListener(new y(joinGroupText, isLoggedIn, this));
    }

    private final void D5(final Throwable error, Ka.a<G> retry) {
        if (C5742s.O(error)) {
            final Z zB = Z.INSTANCE.b(new Ka.l() { // from class: ua.H
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return UserSettingsActivity.E5(error, this, (Z.a) obj);
                }
            });
            zB.f0(new Ka.a() { // from class: ua.J
                @Override // Ka.a
                public final Object invoke() {
                    return UserSettingsActivity.F5(this.f56731a);
                }
            });
            zB.p(new Ka.l() { // from class: ua.K
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return UserSettingsActivity.G5(zB, this, (String) obj);
                }
            });
            zB.L(getSupportFragmentManager(), "OlcBlurDialogFragment");
            return;
        }
        if (C5742s.Q(error)) {
            final String string = getString(R$string.label_dialog_title_error);
            C4448t.e(string, "getString(...)");
            final String strH = C5742s.h(error, this, false, null, 4, null);
            Z.INSTANCE.b(new Ka.l() { // from class: ua.L
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return UserSettingsActivity.H5(string, strH, (Z.a) obj);
                }
            }).L(getSupportFragmentManager(), "OlcBlurDialogFragment");
            return;
        }
        if (C5742s.r(error)) {
            String string2 = getString(R$string.label_dialog_title_error);
            C4448t.e(string2, "getString(...)");
            M.N(this, string2, C5742s.h(error, this, false, null, 4, null), retry, new Ka.a() { // from class: ua.M
                @Override // Ka.a
                public final Object invoke() {
                    return UserSettingsActivity.I5();
                }
            }, false);
        } else {
            String strH2 = C5742s.h(error, this, false, null, 4, null);
            String string3 = getString(R$string.label_dialog_title_error);
            C4448t.e(string3, "getString(...)");
            M.N(this, string3, strH2, retry, new Ka.a() { // from class: ua.N
                @Override // Ka.a
                public final Object invoke() {
                    return UserSettingsActivity.J5();
                }
            }, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G E5(Throwable th, UserSettingsActivity userSettingsActivity, Z.a build) {
        C4448t.f(build, "$this$build");
        build.f(C5742s.h(th, userSettingsActivity, false, null, 6, null));
        build.c(false);
        String string = userSettingsActivity.getString(R$string.label_dialog_button_store);
        C4448t.e(string, "getString(...)");
        build.a(string, Z.b.TERTIARY);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G F5(UserSettingsActivity userSettingsActivity) {
        userSettingsActivity.finish();
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void G3(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G G5(Z z10, UserSettingsActivity userSettingsActivity, String it) {
        C4448t.f(it, "it");
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse(z10.getString(R$string.store_uri, userSettingsActivity.getPackageName())));
        z10.startActivity(intent);
        userSettingsActivity.finish();
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G H5(String str, String str2, Z.a build) {
        C4448t.f(build, "$this$build");
        build.i(str);
        build.f(str2);
        build.c(false);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G I5() {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G J5() {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void K5() {
        Z.INSTANCE.b(new Ka.l() { // from class: ua.O
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return UserSettingsActivity.L5(this.f56736a, (Z.a) obj);
            }
        }).L(getSupportFragmentManager(), "OlcBlurDialogFragment");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G L5(UserSettingsActivity userSettingsActivity, Z.a build) {
        C4448t.f(build, "$this$build");
        build.i(userSettingsActivity.getString(R$string.label_dialog_oneid_sdk_error_title));
        build.f(userSettingsActivity.getString(R$string.label_dialog_oneid_sdk_error_message));
        build.c(true);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void M5() {
        n0.f46936a.b(new b(), new Ka.a() { // from class: ua.E
            @Override // Ka.a
            public final Object invoke() {
                return UserSettingsActivity.N5(this.f56725a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G N5(UserSettingsActivity userSettingsActivity) {
        n0.f46936a.c(userSettingsActivity, userSettingsActivity.new z());
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p246sa.n O5(UserSettingsActivity userSettingsActivity) {
        Object serializableExtra;
        Intent intent = userSettingsActivity.getIntent();
        C4448t.e(intent, "getIntent(...)");
        if (Build.VERSION.SDK_INT >= 33) {
            serializableExtra = intent.getSerializableExtra("key_transition_type", p246sa.n.class);
        } else {
            Object serializableExtra2 = intent.getSerializableExtra("key_transition_type");
            if (!(serializableExtra2 instanceof p246sa.n)) {
                serializableExtra2 = null;
            }
            serializableExtra = (p246sa.n) serializableExtra2;
        }
        return (p246sa.n) serializableExtra;
    }

    private final p246sa.n h5() {
        return (p246sa.n) this.transitionType.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j5() throws NotInitialized {
        if (Ua.s.g0("prd", "dev", 0, false, 6, null) != -1) {
            p283v8.r.g(e5(), new Ka.a[]{i5().k0()}, p283v8.v.FULL_SCREEN, null, 4, null);
        } else {
            n0.f46936a.d();
        }
        ic.b bVar = this.compositeSubscription;
        if (bVar == null) {
            C4448t.w("compositeSubscription");
            bVar = null;
        }
        Tb.c<R> cVarF = f3().getUserStore().f1217c.f(new E0());
        final Ka.l lVar = new Ka.l() { // from class: ua.x
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return UserSettingsActivity.k5(this.f56778a, (LoginSession) obj);
            }
        };
        Tb.h hVarV = cVarF.v(new Xb.b() { // from class: ua.I
            @Override // Xb.b
            public final void a(Object obj) {
                UserSettingsActivity.l5(lVar, obj);
            }
        });
        C4448t.e(hVarV, "subscribe(...)");
        dc.b.a(bVar, hVarV);
        W2().F0();
        W2().T();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G k5(UserSettingsActivity userSettingsActivity, LoginSession loginSession) {
        if (!loginSession.f()) {
            userSettingsActivity.getOnBackPressedDispatcher().l();
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l5(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G m5(UserSettingsActivity userSettingsActivity, RequestStatus requestStatus) {
        p283v8.t progress = requestStatus.getProgress();
        p283v8.v displayType = requestStatus.getDisplayType();
        p283v8.v vVar = p283v8.v.FULL_SCREEN;
        if (displayType == vVar && progress == p283v8.t.REQUESTING) {
            userSettingsActivity.v4(userSettingsActivity);
        } else if (displayType == vVar && progress == p283v8.t.SUCCEEDED) {
            userSettingsActivity.q();
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n5(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G o5(UserSettingsActivity userSettingsActivity, List news) {
        C4448t.f(news, "news");
        N0 n10 = userSettingsActivity.binding;
        if (n10 == null) {
            C4448t.w("binding");
            n10 = null;
        }
        TextView textView = n10.f52452J;
        C4448t.c(textView);
        textView.setVisibility(!news.isEmpty() ? 0 : 8);
        textView.setText(String.valueOf(news.size()));
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G p5(UserSettingsActivity userSettingsActivity, UserInfoRealmObject userInfoRealmObject) {
        String strIn;
        Long l10;
        if (userInfoRealmObject == null || (strIn = userInfoRealmObject.In()) == null) {
            strIn = "";
        }
        N0 n10 = userSettingsActivity.binding;
        N0 n11 = null;
        if (n10 == null) {
            C4448t.w("binding");
            n10 = null;
        }
        n10.f52468Z.setText(Ua.s.i0(strIn) ? userSettingsActivity.getString(R$string.label_my_tab_guest) : userSettingsActivity.getString(R$string.label_user_name, strIn));
        if (userInfoRealmObject != null) {
            long jGn = userInfoRealmObject.Gn();
            Long l11 = userSettingsActivity.newAvatarId;
            if (l11 != null && jGn == l11.longValue() && ((l10 = userSettingsActivity.newAvatarId) == null || l10.longValue() != -1)) {
                N0 n12 = userSettingsActivity.binding;
                if (n12 == null) {
                    C4448t.w("binding");
                    n12 = null;
                }
                n12.f52471y.b(userInfoRealmObject.Hn(), userInfoRealmObject.Fn());
                userSettingsActivity.newAvatarId = -1L;
            } else {
                N0 n13 = userSettingsActivity.binding;
                if (n13 == null) {
                    C4448t.w("binding");
                    n13 = null;
                }
                n13.f52471y.setImageUrlWithCookies(userInfoRealmObject.Hn());
            }
        }
        N0 n14 = userSettingsActivity.binding;
        if (n14 == null) {
            C4448t.w("binding");
            n14 = null;
        }
        AvatarIconView avatarIcon = n14.f52471y;
        C4448t.e(avatarIcon, "avatarIcon");
        avatarIcon.setOnClickListener(new w(avatarIcon, userSettingsActivity, userInfoRealmObject));
        N0 n15 = userSettingsActivity.binding;
        if (n15 == null) {
            C4448t.w("binding");
        } else {
            n11 = n15;
        }
        TextView avatarChangeText = n11.f52470x;
        C4448t.e(avatarChangeText, "avatarChangeText");
        avatarChangeText.setOnClickListener(new x(avatarChangeText, userSettingsActivity, userInfoRealmObject));
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q5(UserSettingsActivity userSettingsActivity, UserInfoRealmObject userInfoRealmObject) {
        userSettingsActivity.startActivityForResult(AvatarSelectActivity.INSTANCE.a(userSettingsActivity, userInfoRealmObject != null ? userInfoRealmObject.Gn() : -1L, sa.n.c.f51690b), 1001);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r5(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G s5(UserSettingsActivity userSettingsActivity, LoginSession loginSession) {
        boolean zF = loginSession.f();
        if (zF) {
            p283v8.r.g(userSettingsActivity.e5(), new Ka.a[]{userSettingsActivity.i5().b0()}, null, null, 6, null);
        }
        userSettingsActivity.B5(zF);
        userSettingsActivity.C5(zF);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean t5(A8.a aVar) {
        return Boolean.valueOf(aVar != null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean u5(Ka.l lVar, Object obj) {
        return (Boolean) lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G v5(final UserSettingsActivity userSettingsActivity, final A8.a aVar) {
        p283v8.r.g(userSettingsActivity.e5(), new Ka.a[]{userSettingsActivity.i5().C()}, null, null, 6, null);
        userSettingsActivity.q();
        Ka.a<G> aVar2 = new Ka.a() { // from class: ua.F
            @Override // Ka.a
            public final Object invoke() {
                return UserSettingsActivity.w5(this.f56726a, aVar);
            }
        };
        if (C4448t.a(aVar.getErrorTag(), "error_tag_logout")) {
            userSettingsActivity.D5(aVar.getError(), aVar2);
        } else {
            Throwable error = aVar.getError();
            Ka.a aVar3 = new Ka.a() { // from class: ua.G
                @Override // Ka.a
                public final Object invoke() {
                    return UserSettingsActivity.x5();
                }
            };
            N n10 = N.DIALOG;
            String string = userSettingsActivity.getString(R$string.label_dialog_title_error);
            C4448t.e(string, "getString(...)");
            M.s(userSettingsActivity, error, aVar3, aVar2, n10, string, false, 64, null);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G w5(UserSettingsActivity userSettingsActivity, A8.a aVar) {
        p283v8.r<User> rVarE5 = userSettingsActivity.e5();
        Ka.a[] aVarArrA = aVar.a();
        p283v8.r.g(rVarE5, (Ka.a[]) Arrays.copyOf(aVarArrA, aVarArrA.length), null, null, 6, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G x5() {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void y5(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G z5(UserSettingsActivity userSettingsActivity, X8.y yVar) {
        userSettingsActivity.e5().f(new Ka.a[]{userSettingsActivity.i5().k0()}, p283v8.v.FULL_SCREEN, "error_tag_logout");
        return G.f62060a;
    }

    @Override // H8.p0
    public View U2() {
        N0 n10 = this.binding;
        if (n10 == null) {
            C4448t.w("binding");
            n10 = null;
        }
        ConstraintLayout container = n10.f52446D;
        C4448t.e(container, "container");
        return container;
    }

    public final R4 d5() {
        R4 r10 = this.actionCreator;
        if (r10 != null) {
            return r10;
        }
        C4448t.w("actionCreator");
        return null;
    }

    public final p283v8.r<User> e5() {
        p283v8.r<User> rVar = this.asyncUserDispatcher;
        if (rVar != null) {
            return rVar;
        }
        C4448t.w("asyncUserDispatcher");
        return null;
    }

    public final p283v8.d f5() {
        p283v8.d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C4448t.w("dispatcher");
        return null;
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        p246sa.n nVarH5 = h5();
        if (nVarH5 != null) {
            nVarH5.a(this);
        }
    }

    public final UserSettingsScreenStore g5() {
        UserSettingsScreenStore userSettingsScreenStore = this.store;
        if (userSettingsScreenStore != null) {
            return userSettingsScreenStore;
        }
        C4448t.w("store");
        return null;
    }

    public final Q4 i5() {
        Q4 q10 = this.userActionCreator;
        if (q10 != null) {
            return q10;
        }
        C4448t.w("userActionCreator");
        return null;
    }

    @Override // H8.p0, androidx.fragment.app.ActivityC2321u, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        Bundle extras;
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode != -1) {
            return;
        }
        if (requestCode == 1040) {
            if (i0.INSTANCE.a(data) == i0.MOBILE_ORDER_ADDED) {
                setResult(resultCode, data);
                finish();
                return;
            }
            return;
        }
        switch (requestCode) {
            case 1000:
                finish();
                break;
            case 1001:
                this.newAvatarId = (data == null || (extras = data.getExtras()) == null) ? null : Long.valueOf(extras.getLong("key_result_new_avatar_id"));
                break;
            case 1002:
                if (data != null) {
                    setResult(-1, data);
                }
                getOnBackPressedDispatcher().l();
                break;
            case 1003:
                startActivity(new Intent(this, (Class<?>) JoinGroupIdActivity.class));
                break;
        }
    }

    @Override // H8.p0, androidx.fragment.app.ActivityC2321u, androidx.view.ComponentActivity, androidx.core.app.e, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        Z6.a.a(this);
        super.onCreate(savedInstanceState);
        N0 n10 = (N0) androidx.databinding.f.g(this, R$layout.activity_user_settings);
        this.binding = n10;
        if (n10 == null) {
            C4448t.w("binding");
            n10 = null;
        }
        OlcToolbar toolbar = n10.f52463U;
        C4448t.e(toolbar, "toolbar");
        toolbar.setNavigationOnClickListener(new c());
        N0 n11 = this.binding;
        if (n11 == null) {
            C4448t.w("binding");
            n11 = null;
        }
        Button loginButton = n11.f52449G;
        C4448t.e(loginButton, "loginButton");
        loginButton.setOnClickListener(new d(loginButton));
        N0 n12 = this.binding;
        if (n12 == null) {
            C4448t.w("binding");
            n12 = null;
        }
        TextView userInfoText = n12.f52467Y;
        C4448t.e(userInfoText, "userInfoText");
        userInfoText.setOnClickListener(new j(userInfoText, this));
        N0 n13 = this.binding;
        if (n13 == null) {
            C4448t.w("binding");
            n13 = null;
        }
        TextView purchaseHistoryText = n13.f52459Q;
        C4448t.e(purchaseHistoryText, "purchaseHistoryText");
        purchaseHistoryText.setOnClickListener(new k(purchaseHistoryText, this));
        N0 n14 = this.binding;
        if (n14 == null) {
            C4448t.w("binding");
            n14 = null;
        }
        TextView notificationText = n14.f52455M;
        C4448t.e(notificationText, "notificationText");
        notificationText.setOnClickListener(new l(notificationText, this));
        N0 n15 = this.binding;
        if (n15 == null) {
            C4448t.w("binding");
            n15 = null;
        }
        ConstraintLayout newsLayout = n15.f52453K;
        C4448t.e(newsLayout, "newsLayout");
        newsLayout.setOnClickListener(new m(newsLayout, this));
        N0 n16 = this.binding;
        if (n16 == null) {
            C4448t.w("binding");
            n16 = null;
        }
        TextView brazeNewsText = n16.f52472z;
        C4448t.e(brazeNewsText, "brazeNewsText");
        brazeNewsText.setOnClickListener(new n(brazeNewsText, this));
        N0 n17 = this.binding;
        if (n17 == null) {
            C4448t.w("binding");
            n17 = null;
        }
        TextView usageApplicationText = n17.f52464V;
        C4448t.e(usageApplicationText, "usageApplicationText");
        usageApplicationText.setOnClickListener(new o(usageApplicationText, this));
        N0 n18 = this.binding;
        if (n18 == null) {
            C4448t.w("binding");
            n18 = null;
        }
        TextView faqText = n18.f52447E;
        C4448t.e(faqText, "faqText");
        faqText.setOnClickListener(new p(faqText, this));
        N0 n19 = this.binding;
        if (n19 == null) {
            C4448t.w("binding");
            n19 = null;
        }
        TextView contactText = n19.f52445C;
        C4448t.e(contactText, "contactText");
        contactText.setOnClickListener(new q(contactText, this));
        N0 n20 = this.binding;
        if (n20 == null) {
            C4448t.w("binding");
            n20 = null;
        }
        TextView privacyPolicyText = n20.f52458P;
        C4448t.e(privacyPolicyText, "privacyPolicyText");
        privacyPolicyText.setOnClickListener(new e(privacyPolicyText, this));
        N0 n21 = this.binding;
        if (n21 == null) {
            C4448t.w("binding");
            n21 = null;
        }
        TextView termsOfUseText = n21.f52461S;
        C4448t.e(termsOfUseText, "termsOfUseText");
        termsOfUseText.setOnClickListener(new f(termsOfUseText, this));
        N0 n22 = this.binding;
        if (n22 == null) {
            C4448t.w("binding");
            n22 = null;
        }
        TextView textView = n22.f52469w;
        C4448t.c(textView);
        textView.setOnClickListener(new u(textView, this));
        N0 n23 = this.binding;
        if (n23 == null) {
            C4448t.w("binding");
            n23 = null;
        }
        TextView textView2 = n23.f52443A;
        C4448t.c(textView2);
        textView2.setOnClickListener(new v(textView2, this));
        N0 n24 = this.binding;
        if (n24 == null) {
            C4448t.w("binding");
            n24 = null;
        }
        TextView themeParkTermsOfUseText = n24.f52462T;
        C4448t.e(themeParkTermsOfUseText, "themeParkTermsOfUseText");
        themeParkTermsOfUseText.setOnClickListener(new g(themeParkTermsOfUseText, this));
        N0 n25 = this.binding;
        if (n25 == null) {
            C4448t.w("binding");
            n25 = null;
        }
        TextView otherInfoText = n25.f52457O;
        C4448t.e(otherInfoText, "otherInfoText");
        otherInfoText.setOnClickListener(new h(otherInfoText, this));
        N0 n26 = this.binding;
        if (n26 == null) {
            C4448t.w("binding");
            n26 = null;
        }
        TextView logoutText = n26.f52451I;
        C4448t.e(logoutText, "logoutText");
        logoutText.setOnClickListener(new i(logoutText, this));
        U.x1(W2(), "UserSetting", null, 2, null);
        C4877d.f51552a.k(this, EnumC4875b.USER_TOP);
        p246sa.n nVarH5 = h5();
        if (nVarH5 != null) {
            nVarH5.c(this);
        }
    }

    @Override // H8.p0, androidx.fragment.app.ActivityC2321u, android.app.Activity
    protected void onPause() {
        super.onPause();
        ic.b bVar = this.compositeSubscription;
        if (bVar == null) {
            C4448t.w("compositeSubscription");
            bVar = null;
        }
        bVar.d();
        y4();
    }

    @Override // H8.p0, androidx.fragment.app.ActivityC2321u, android.app.Activity
    protected void onResume() {
        super.onResume();
        w4();
        ic.b bVar = new ic.b();
        this.compositeSubscription = bVar;
        Tb.c<R> cVarF = f3().getUserStore().f1216b.f(new E0());
        final Ka.l lVar = new Ka.l() { // from class: ua.Q
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return UserSettingsActivity.m5(this.f56738a, (RequestStatus) obj);
            }
        };
        Tb.h hVarV = cVarF.v(new Xb.b() { // from class: ua.V
            @Override // Xb.b
            public final void a(Object obj) {
                UserSettingsActivity.n5(lVar, obj);
            }
        });
        C4448t.e(hVarV, "subscribe(...)");
        dc.b.a(bVar, hVarV);
        A0.z(g5().C(), this, new Ka.l() { // from class: ua.W
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return UserSettingsActivity.o5(this.f56743a, (List) obj);
            }
        });
        ic.b bVar2 = this.compositeSubscription;
        ic.b bVar3 = null;
        if (bVar2 == null) {
            C4448t.w("compositeSubscription");
            bVar2 = null;
        }
        Tb.c<R> cVarF2 = f3().getUserStore().f1218d.f(new E0());
        final Ka.l lVar2 = new Ka.l() { // from class: ua.X
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return UserSettingsActivity.p5(this.f56744a, (UserInfoRealmObject) obj);
            }
        };
        Tb.h hVarV2 = cVarF2.v(new Xb.b() { // from class: ua.y
            @Override // Xb.b
            public final void a(Object obj) {
                UserSettingsActivity.r5(lVar2, obj);
            }
        });
        C4448t.e(hVarV2, "subscribe(...)");
        dc.b.a(bVar2, hVarV2);
        ic.b bVar4 = this.compositeSubscription;
        if (bVar4 == null) {
            C4448t.w("compositeSubscription");
            bVar4 = null;
        }
        Tb.c<R> cVarF3 = f3().getUserStore().f1217c.f(new E0());
        final Ka.l lVar3 = new Ka.l() { // from class: ua.z
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return UserSettingsActivity.s5(this.f56780a, (LoginSession) obj);
            }
        };
        Tb.h hVarV3 = cVarF3.v(new Xb.b() { // from class: ua.A
            @Override // Xb.b
            public final void a(Object obj) {
                UserSettingsActivity.G3(lVar3, obj);
            }
        });
        C4448t.e(hVarV3, "subscribe(...)");
        dc.b.a(bVar4, hVarV3);
        ic.b bVar5 = this.compositeSubscription;
        if (bVar5 == null) {
            C4448t.w("compositeSubscription");
            bVar5 = null;
        }
        hc.a<A8.a<User>> aVar = f3().getUserStore().f1221g;
        final Ka.l lVar4 = new Ka.l() { // from class: ua.B
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return UserSettingsActivity.t5((A8.a) obj);
            }
        };
        Tb.c<R> cVarF4 = aVar.k(new Xb.d() { // from class: ua.C
            @Override // Xb.d
            public final Object a(Object obj) {
                return UserSettingsActivity.u5(lVar4, obj);
            }
        }).f(new E0());
        final Ka.l lVar5 = new Ka.l() { // from class: ua.D
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return UserSettingsActivity.v5(this.f56724a, (A8.a) obj);
            }
        };
        Tb.h hVarV4 = cVarF4.v(new Xb.b() { // from class: ua.S
            @Override // Xb.b
            public final void a(Object obj) {
                UserSettingsActivity.y5(lVar5, obj);
            }
        });
        C4448t.e(hVarV4, "subscribe(...)");
        dc.b.a(bVar5, hVarV4);
        ic.b bVar6 = this.compositeSubscription;
        if (bVar6 == null) {
            C4448t.w("compositeSubscription");
        } else {
            bVar3 = bVar6;
        }
        Tb.c cVarF5 = W8.a.f12775a.a(X8.y.class).f(new E0());
        final Ka.l lVar6 = new Ka.l() { // from class: ua.T
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return UserSettingsActivity.z5(this.f56740a, (y) obj);
            }
        };
        Tb.h hVarV5 = cVarF5.v(new Xb.b() { // from class: ua.U
            @Override // Xb.b
            public final void a(Object obj) {
                UserSettingsActivity.A5(lVar6, obj);
            }
        });
        C4448t.e(hVarV5, "subscribe(...)");
        dc.b.a(bVar3, hVarV5);
        p230r7.g gVar = p230r7.g.f51057a;
        if (gVar.z()) {
            p283v8.d.c(f5(), new ActionCreate[]{d5().c()}, null, null, 6, null);
            gVar.T0(false);
        }
        p283v8.d.c(f5(), new ActionCreate[]{d5().b()}, null, null, 6, null);
    }
}
