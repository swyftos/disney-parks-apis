package jp.tokyodisneyresort.portalapp.ui.user;

import D8.User;
import I8.q0;
import L8.Y;
import L8.h0;
import U7.C1946s;
import U7.C1960z0;
import U7.q1;
import U7.y0;
import Y8.ShowBeforeLoginDialogEvent;
import Y8.y;
import Z7.g;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.id.android.OneIDError;
import com.disney.id.android.P;
import com.disney.id.android.Q;
import com.disney.id.android.UpdateProfileCallbackData;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R;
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
import jp.tokyodisneyresort.portalapp.utils.C0;
import jp.tokyodisneyresort.portalapp.utils.K;
import jp.tokyodisneyresort.portalapp.utils.L;
import jp.tokyodisneyresort.portalapp.utils.Z;
import jp.tokyodisneyresort.portalapp.utils.l0;
import o7.a;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p066w8.ActionCreate;
import p066w8.RequestStatus;
import p068wa.P0;
import p070x8.o4;
import p070x8.p4;
import p079za.G;
import x7.N0;

/* JADX INFO: compiled from: UserSettingsActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0007\u0018\u0000 Y2\u00020\u0001:\u0002Z[B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\tJ%\u0010\u000f\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\u0003J\u0019\u0010\u0015\u001a\u00020\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J)\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00172\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0014¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u001e\u0010\u0003J\u000f\u0010\u001f\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u001f\u0010\u0003J\u000f\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b!\u0010\"R\u0016\u0010&\u001a\u00020#8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b$\u0010%R\"\u0010.\u001a\u00020'8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\"\u00106\u001a\u00020/8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\"\u0010>\u001a\u0002078\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\"\u0010F\u001a\u00020?8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER.\u0010P\u001a\b\u0012\u0004\u0012\u00020H0G8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\bI\u0010J\u0012\u0004\bO\u0010\u0003\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR\u0016\u0010T\u001a\u00020Q8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bR\u0010SR\u0018\u0010X\u001a\u0004\u0018\u00010U8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010W¨\u0006\\"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/user/UserSettingsActivity;", "LI8/q0;", "<init>", "()V", "Lza/G;", "j5", "", "isLoggedIn", "C5", "(Z)V", "D5", "", "error", "Lkotlin/Function0;", "retry", "E5", "(Ljava/lang/Throwable;LKa/a;)V", "N5", "L5", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "onResume", "onPause", "Landroid/view/View;", "V2", "()Landroid/view/View;", "Lx7/N0;", "F", "Lx7/N0;", "binding", "Ljp/tokyodisneyresort/portalapp/flux/stores/UserSettingsScreenStore;", "G", "Ljp/tokyodisneyresort/portalapp/flux/stores/UserSettingsScreenStore;", "h5", "()Ljp/tokyodisneyresort/portalapp/flux/stores/UserSettingsScreenStore;", "setStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/UserSettingsScreenStore;)V", "store", "Lx8/p4;", "H", "Lx8/p4;", "e5", "()Lx8/p4;", "setActionCreator", "(Lx8/p4;)V", "actionCreator", "Lw8/d;", "I", "Lw8/d;", "g5", "()Lw8/d;", "setDispatcher", "(Lw8/d;)V", "dispatcher", "Lx8/o4;", "J", "Lx8/o4;", "i5", "()Lx8/o4;", "setUserActionCreator", "(Lx8/o4;)V", "userActionCreator", "Lw8/q;", "LD8/O;", "V", "Lw8/q;", "f5", "()Lw8/q;", "setAsyncUserDispatcher", "(Lw8/q;)V", "getAsyncUserDispatcher$annotations", "asyncUserDispatcher", "Lic/b;", "W", "Lic/b;", "compositeSubscription", "", "X", "Ljava/lang/Long;", "newAvatarId", "Y", "b", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class UserSettingsActivity extends q0 {

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private N0 binding;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    @a
    public UserSettingsScreenStore store;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    @a
    public p4 actionCreator;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    @a
    public p066w8.d dispatcher;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    @a
    public o4 userActionCreator;

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
    @a
    public p066w8.q<User> asyncUserDispatcher;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    private ic.b compositeSubscription;

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    private Long newAvatarId = -1L;

    /* JADX INFO: compiled from: UserSettingsActivity.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/user/UserSettingsActivity$b;", "Lcom/disney/id/android/Q;", "<init>", "(Ljp/tokyodisneyresort/portalapp/ui/user/UserSettingsActivity;)V", "Lcom/disney/id/android/P;", "state", "Lza/G;", "a", "(Lcom/disney/id/android/P;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public final class b implements Q {
        public b() {
        }

        public void a(P state) {
            C1346t.f(state, "state");
            if (state == P.d) {
                UserSettingsActivity.this.L5();
            }
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            UserSettingsActivity.this.getOnBackPressedDispatcher().l();
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class d implements View.OnClickListener {
        final /* synthetic */ View a;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a implements Ka.l<Long, G> {
            final /* synthetic */ View a;
            final /* synthetic */ d b;

            public a(View view, d dVar) {
                this.a = view;
                this.b = dVar;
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

        public d(View view) {
            this.a = view;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            this.a.setOnClickListener(null);
            Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new Z(new a(this.a, this)));
            X8.a.a.b(new ShowBeforeLoginDialogEvent(1000));
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class e implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ UserSettingsActivity b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a implements Ka.l<Long, G> {
            final /* synthetic */ View a;
            final /* synthetic */ e b;

            public a(View view, e eVar) {
                this.a = view;
                this.b = eVar;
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

        public e(View view, UserSettingsActivity userSettingsActivity) {
            this.a = view;
            this.b = userSettingsActivity;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            this.a.setOnClickListener(null);
            Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new Z(new a(this.a, this)));
            androidx.appcompat.app.c cVar = this.b;
            cVar.startActivity(WebViewActivity.Companion.b(WebViewActivity.INSTANCE, cVar, y0.a(O7.y0.r), false, null, 12, null));
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class f implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ UserSettingsActivity b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a implements Ka.l<Long, G> {
            final /* synthetic */ View a;
            final /* synthetic */ f b;

            public a(View view, f fVar) {
                this.a = view;
                this.b = fVar;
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

        public f(View view, UserSettingsActivity userSettingsActivity) {
            this.a = view;
            this.b = userSettingsActivity;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            this.a.setOnClickListener(null);
            Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new Z(new a(this.a, this)));
            androidx.appcompat.app.c cVar = this.b;
            cVar.startActivity(WebViewActivity.Companion.b(WebViewActivity.INSTANCE, cVar, y0.a(O7.y0.t), false, null, 12, null));
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class g implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ UserSettingsActivity b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a implements Ka.l<Long, G> {
            final /* synthetic */ View a;
            final /* synthetic */ g b;

            public a(View view, g gVar) {
                this.a = view;
                this.b = gVar;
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

        public g(View view, UserSettingsActivity userSettingsActivity) {
            this.a = view;
            this.b = userSettingsActivity;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            this.a.setOnClickListener(null);
            Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new Z(new a(this.a, this)));
            androidx.appcompat.app.c cVar = this.b;
            cVar.startActivity(WebViewActivity.Companion.b(WebViewActivity.INSTANCE, cVar, y0.a(O7.y0.F), false, null, 12, null));
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class h implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ UserSettingsActivity b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a implements Ka.l<Long, G> {
            final /* synthetic */ View a;
            final /* synthetic */ h b;

            public a(View view, h hVar) {
                this.a = view;
                this.b = hVar;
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

        public h(View view, UserSettingsActivity userSettingsActivity) {
            this.a = view;
            this.b = userSettingsActivity;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            this.a.setOnClickListener(null);
            Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new Z(new a(this.a, this)));
            this.b.startActivity(new Intent((Context) this.b, (Class<?>) OtherInformationActivity.class));
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class i implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ UserSettingsActivity b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a implements Ka.l<Long, G> {
            final /* synthetic */ View a;
            final /* synthetic */ i b;

            public a(View view, i iVar) {
                this.a = view;
                this.b = iVar;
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

        public i(View view, UserSettingsActivity userSettingsActivity) {
            this.a = view;
            this.b = userSettingsActivity;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            this.a.setOnClickListener(null);
            Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new Z(new a(this.a, this)));
            Y yB = Y.INSTANCE.b(this.b.new s());
            yB.o(new t(yB, this.b));
            yB.N(this.b.getSupportFragmentManager(), "OlcBlurDialogFragment");
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class j implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ UserSettingsActivity b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a implements Ka.l<Long, G> {
            final /* synthetic */ View a;
            final /* synthetic */ j b;

            public a(View view, j jVar) {
                this.a = view;
                this.b = jVar;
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

        public j(View view, UserSettingsActivity userSettingsActivity) {
            this.a = view;
            this.b = userSettingsActivity;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            this.a.setOnClickListener(null);
            Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new Z(new a(this.a, this)));
            this.b.N5();
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class k implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ UserSettingsActivity b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a implements Ka.l<Long, G> {
            final /* synthetic */ View a;
            final /* synthetic */ k b;

            public a(View view, k kVar) {
                this.a = view;
                this.b = kVar;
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

        public k(View view, UserSettingsActivity userSettingsActivity) {
            this.a = view;
            this.b = userSettingsActivity;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            this.a.setOnClickListener(null);
            Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new Z(new a(this.a, this)));
            this.b.startActivityForResult(new Intent((Context) this.b, (Class<?>) PurchaseHistoryActivity.class), 1002);
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class l implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ UserSettingsActivity b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a implements Ka.l<Long, G> {
            final /* synthetic */ View a;
            final /* synthetic */ l b;

            public a(View view, l lVar) {
                this.a = view;
                this.b = lVar;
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

        public l(View view, UserSettingsActivity userSettingsActivity) {
            this.a = view;
            this.b = userSettingsActivity;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            this.a.setOnClickListener(null);
            Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new Z(new a(this.a, this)));
            androidx.appcompat.app.c cVar = this.b;
            cVar.startActivity(NotificationSettingsActivity.Companion.b(NotificationSettingsActivity.INSTANCE, cVar, null, 2, null));
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class m implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ UserSettingsActivity b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a implements Ka.l<Long, G> {
            final /* synthetic */ View a;
            final /* synthetic */ m b;

            public a(View view, m mVar) {
                this.a = view;
                this.b = mVar;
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

        public m(View view, UserSettingsActivity userSettingsActivity) {
            this.a = view;
            this.b = userSettingsActivity;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            this.a.setOnClickListener(null);
            Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new Z(new a(this.a, this)));
            this.b.startActivity(new Intent((Context) this.b, (Class<?>) NewsListActivity.class));
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class n implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ UserSettingsActivity b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a implements Ka.l<Long, G> {
            final /* synthetic */ View a;
            final /* synthetic */ n b;

            public a(View view, n nVar) {
                this.a = view;
                this.b = nVar;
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

        public n(View view, UserSettingsActivity userSettingsActivity) {
            this.a = view;
            this.b = userSettingsActivity;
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
        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            this.a.setOnClickListener(null);
            Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new Z(new a(this.a, this)));
            androidx.appcompat.app.c cVar = this.b;
            cVar.startActivity(MessageListActivity.INSTANCE.a(cVar));
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class o implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ UserSettingsActivity b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a implements Ka.l<Long, G> {
            final /* synthetic */ View a;
            final /* synthetic */ o b;

            public a(View view, o oVar) {
                this.a = view;
                this.b = oVar;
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

        public o(View view, UserSettingsActivity userSettingsActivity) {
            this.a = view;
            this.b = userSettingsActivity;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            this.a.setOnClickListener(null);
            Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new Z(new a(this.a, this)));
            androidx.appcompat.app.c cVar = this.b;
            cVar.startActivity(WebViewActivity.Companion.b(WebViewActivity.INSTANCE, cVar, y0.a(O7.y0.m), false, null, 12, null));
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class p implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ UserSettingsActivity b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a implements Ka.l<Long, G> {
            final /* synthetic */ View a;
            final /* synthetic */ p b;

            public a(View view, p pVar) {
                this.a = view;
                this.b = pVar;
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

        public p(View view, UserSettingsActivity userSettingsActivity) {
            this.a = view;
            this.b = userSettingsActivity;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            this.a.setOnClickListener(null);
            Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new Z(new a(this.a, this)));
            androidx.appcompat.app.c cVar = this.b;
            cVar.startActivity(WebViewActivity.Companion.b(WebViewActivity.INSTANCE, cVar, y0.a(O7.y0.u), false, null, 12, null));
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class q implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ UserSettingsActivity b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a implements Ka.l<Long, G> {
            final /* synthetic */ View a;
            final /* synthetic */ q b;

            public a(View view, q qVar) {
                this.a = view;
                this.b = qVar;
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

        public q(View view, UserSettingsActivity userSettingsActivity) {
            this.a = view;
            this.b = userSettingsActivity;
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
        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            this.a.setOnClickListener(null);
            Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new Z(new a(this.a, this)));
            P0.a.m(this.b, y0.a(O7.y0.n), this.b.new r());
        }
    }

    /* JADX INFO: compiled from: UserSettingsActivity.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    static final class r implements Ka.l<Intent, G> {
        r() {
        }

        public final void a(Intent intent) {
            C1346t.f(intent, "intent");
            UserSettingsActivity.this.startActivity(intent);
        }

        @Override // Ka.l
        public /* bridge */ /* synthetic */ G invoke(Intent intent) {
            a(intent);
            return G.a;
        }
    }

    /* JADX INFO: compiled from: UserSettingsActivity.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    static final class s implements Ka.l<Y.a, G> {
        s() {
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        public final void a(Y.a build) {
            C1346t.f(build, "$this$build");
            build.f(UserSettingsActivity.this.getString(R.string.title_logout_dialog));
            String string = UserSettingsActivity.this.getString(R.string.label_ok);
            C1346t.e(string, "getString(...)");
            build.a(string, Y.b.TERTIARY);
            String string2 = UserSettingsActivity.this.getString(R.string.label_cancel);
            C1346t.e(string2, "getString(...)");
            build.a(string2, Y.b.PRIMARY);
            build.c(false);
        }

        @Override // Ka.l
        public /* bridge */ /* synthetic */ G invoke(Y.a aVar) {
            a(aVar);
            return G.a;
        }
    }

    /* JADX INFO: compiled from: UserSettingsActivity.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    static final class t implements Ka.l<String, G> {
        final /* synthetic */ Y a;
        final /* synthetic */ UserSettingsActivity b;

        t(Y y, UserSettingsActivity userSettingsActivity) {
            this.a = y;
            this.b = userSettingsActivity;
        }

        public final void a(String label) {
            C1346t.f(label, "label");
            if (C1346t.a(label, this.a.getString(R.string.label_ok))) {
                this.b.j5();
            } else if (C1346t.a(label, this.a.getString(R.string.label_cancel))) {
                this.a.w();
            }
        }

        @Override // Ka.l
        public /* bridge */ /* synthetic */ G invoke(String str) {
            a(str);
            return G.a;
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class u implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ UserSettingsActivity b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a implements Ka.l<Long, G> {
            final /* synthetic */ View a;
            final /* synthetic */ u b;

            public a(View view, u uVar) {
                this.a = view;
                this.b = uVar;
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

        public u(View view, UserSettingsActivity userSettingsActivity) {
            this.a = view;
            this.b = userSettingsActivity;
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
        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            this.a.setOnClickListener(null);
            Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new Z(new a(this.a, this)));
            androidx.appcompat.app.c cVar = this.b;
            cVar.startActivityForResult(UserAgreementItemsActivity.INSTANCE.a(cVar), 1040);
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class v implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ UserSettingsActivity b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a implements Ka.l<Long, G> {
            final /* synthetic */ View a;
            final /* synthetic */ v b;

            public a(View view, v vVar) {
                this.a = view;
                this.b = vVar;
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

        public v(View view, UserSettingsActivity userSettingsActivity) {
            this.a = view;
            this.b = userSettingsActivity;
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
        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            this.a.setOnClickListener(null);
            Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new Z(new a(this.a, this)));
            androidx.appcompat.app.c cVar = this.b;
            cVar.startActivity(UserCommercialDisplayItemsActivity.INSTANCE.a(cVar));
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class w implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ UserSettingsActivity b;
        final /* synthetic */ UserInfoRealmObject c;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a implements Ka.l<Long, G> {
            final /* synthetic */ View a;
            final /* synthetic */ w b;

            public a(View view, w wVar) {
                this.a = view;
                this.b = wVar;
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

        public w(View view, UserSettingsActivity userSettingsActivity, UserInfoRealmObject userInfoRealmObject) {
            this.a = view;
            this.b = userSettingsActivity;
            this.c = userInfoRealmObject;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            this.a.setOnClickListener(null);
            Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new Z(new a(this.a, this)));
            UserSettingsActivity.q5(this.b, this.c);
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class x implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ UserSettingsActivity b;
        final /* synthetic */ UserInfoRealmObject c;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a implements Ka.l<Long, G> {
            final /* synthetic */ View a;
            final /* synthetic */ x b;

            public a(View view, x xVar) {
                this.a = view;
                this.b = xVar;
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

        public x(View view, UserSettingsActivity userSettingsActivity, UserInfoRealmObject userInfoRealmObject) {
            this.a = view;
            this.b = userSettingsActivity;
            this.c = userInfoRealmObject;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            this.a.setOnClickListener(null);
            Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new Z(new a(this.a, this)));
            UserSettingsActivity.q5(this.b, this.c);
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class y implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ boolean b;
        final /* synthetic */ UserSettingsActivity c;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a implements Ka.l<Long, G> {
            final /* synthetic */ View a;
            final /* synthetic */ y b;

            public a(View view, y yVar) {
                this.a = view;
                this.b = yVar;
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

        public y(View view, boolean z, UserSettingsActivity userSettingsActivity) {
            this.a = view;
            this.b = z;
            this.c = userSettingsActivity;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            this.a.setOnClickListener(null);
            Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new Z(new a(this.a, this)));
            if (this.b) {
                this.c.startActivity(new Intent((Context) this.c, (Class<?>) JoinGroupIdActivity.class));
            } else {
                X8.a.a.b(new ShowBeforeLoginDialogEvent(1003));
            }
        }
    }

    /* JADX INFO: compiled from: UserSettingsActivity.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/user/UserSettingsActivity$z", "Lcom/disney/id/android/u;", "Lcom/disney/id/android/UpdateProfileCallbackData;", "data", "Lza/G;", "f", "(Lcom/disney/id/android/UpdateProfileCallbackData;)V", "i", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class z implements com.disney.id.android.u<UpdateProfileCallbackData> {
        z() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final G g() {
            return G.a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final G h() {
            return G.a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void j(UserSettingsActivity userSettingsActivity) {
            userSettingsActivity.j5();
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void b(UpdateProfileCallbackData data) {
            C1346t.f(data, "data");
            OneIDError error = data.getError();
            String code = error != null ? error.getCode() : null;
            if (code != null) {
                switch (code.hashCode()) {
                    case -1466757626:
                        if (!code.equals("TIMED_OUT")) {
                            return;
                        }
                        break;
                    case -909729162:
                        if (code.equals("NOT_LOGGED_IN")) {
                            K.s(UserSettingsActivity.this, new ApiException(C1321q.e(new O7.a("error.invalidRefreshToken", (String) null, (String) null, (String) null, (Date) null, (Date) null, 62, (C1338k) null))), new Ka.a() { // from class: va.X
                                @Override // Ka.a
                                public final Object invoke() {
                                    return UserSettingsActivity.z.g();
                                }
                            }, new Ka.a() { // from class: va.Y
                                @Override // Ka.a
                                public final Object invoke() {
                                    return UserSettingsActivity.z.h();
                                }
                            }, null, null, false, 112, null);
                            return;
                        }
                        return;
                    case 994755612:
                        if (!code.equals("NO_CONNECTION")) {
                            return;
                        }
                        break;
                    case 1776037267:
                        if (!code.equals("UNKNOWN_ERROR")) {
                            return;
                        }
                        break;
                    default:
                        return;
                }
                UserSettingsActivity.this.L5();
            }
        }

        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public void a(UpdateProfileCallbackData data) {
            C1346t.f(data, "data");
            if (data.getGuest() != null) {
                p066w8.q.g(UserSettingsActivity.this.f5(), new Ka.a[]{UserSettingsActivity.this.i5().H()}, null, null, 6, null);
            } else {
                final UserSettingsActivity userSettingsActivity = UserSettingsActivity.this;
                new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: va.Z
                    @Override // java.lang.Runnable
                    public final void run() {
                        UserSettingsActivity.z.j(userSettingsActivity);
                    }
                }, 1000L);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G A5(UserSettingsActivity userSettingsActivity, Y8.y yVar) {
        userSettingsActivity.f5().f(new Ka.a[]{userSettingsActivity.i5().j0()}, p066w8.u.FULL_SCREEN, "error_tag_logout");
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void B5(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    private final void C5(boolean isLoggedIn) {
        N0 n0 = this.binding;
        N0 n1 = null;
        if (n0 == null) {
            C1346t.w("binding");
            n0 = null;
        }
        Button loginButton = n0.G;
        C1346t.e(loginButton, "loginButton");
        loginButton.setVisibility(!isLoggedIn ? 0 : 8);
        N0 n2 = this.binding;
        if (n2 == null) {
            C1346t.w("binding");
            n2 = null;
        }
        ConstraintLayout userInfoLayout = n2.X;
        C1346t.e(userInfoLayout, "userInfoLayout");
        userInfoLayout.setVisibility(isLoggedIn ? 0 : 8);
        N0 n3 = this.binding;
        if (n3 == null) {
            C1346t.w("binding");
            n3 = null;
        }
        TextView userInfoHeaderText = n3.W;
        C1346t.e(userInfoHeaderText, "userInfoHeaderText");
        userInfoHeaderText.setVisibility(isLoggedIn ? 0 : 8);
        N0 n4 = this.binding;
        if (n4 == null) {
            C1346t.w("binding");
            n4 = null;
        }
        TextView userInfoText = n4.Y;
        C1346t.e(userInfoText, "userInfoText");
        userInfoText.setVisibility(isLoggedIn ? 0 : 8);
        N0 n5 = this.binding;
        if (n5 == null) {
            C1346t.w("binding");
            n5 = null;
        }
        TextView purchaseHistoryText = n5.Q;
        C1346t.e(purchaseHistoryText, "purchaseHistoryText");
        purchaseHistoryText.setVisibility(isLoggedIn ? 0 : 8);
        N0 n6 = this.binding;
        if (n6 == null) {
            C1346t.w("binding");
            n6 = null;
        }
        TextView configurationHeaderText = n6.B;
        C1346t.e(configurationHeaderText, "configurationHeaderText");
        configurationHeaderText.setVisibility(isLoggedIn ? 0 : 8);
        N0 n7 = this.binding;
        if (n7 == null) {
            C1346t.w("binding");
            n7 = null;
        }
        TextView notificationText = n7.M;
        C1346t.e(notificationText, "notificationText");
        notificationText.setVisibility(isLoggedIn ? 0 : 8);
        N0 n8 = this.binding;
        if (n8 == null) {
            C1346t.w("binding");
            n8 = null;
        }
        TextView brazeNewsText = n8.z;
        C1346t.e(brazeNewsText, "brazeNewsText");
        brazeNewsText.setVisibility(isLoggedIn ? 0 : 8);
        N0 n10 = this.binding;
        if (n10 == null) {
            C1346t.w("binding");
            n10 = null;
        }
        View logoutBorder = n10.H;
        C1346t.e(logoutBorder, "logoutBorder");
        logoutBorder.setVisibility(isLoggedIn ? 0 : 8);
        N0 n11 = this.binding;
        if (n11 == null) {
            C1346t.w("binding");
        } else {
            n1 = n11;
        }
        TextView logoutText = n1.I;
        C1346t.e(logoutText, "logoutText");
        logoutText.setVisibility(isLoggedIn ? 0 : 8);
    }

    private final void D5(boolean isLoggedIn) {
        N0 n0 = this.binding;
        if (n0 == null) {
            C1346t.w("binding");
            n0 = null;
        }
        TextView joinGroupText = n0.F;
        C1346t.e(joinGroupText, "joinGroupText");
        joinGroupText.setOnClickListener(new y(joinGroupText, isLoggedIn, this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void E5(final Throwable error, Ka.a<G> retry) {
        if (C1946s.P(error)) {
            final Y yB = Y.INSTANCE.b(new Ka.l() { // from class: va.G
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return UserSettingsActivity.F5(error, this, (Y.a) obj);
                }
            });
            yB.f0(new Ka.a() { // from class: va.H
                @Override // Ka.a
                public final Object invoke() {
                    return UserSettingsActivity.G5(this.a);
                }
            });
            yB.o(new Ka.l() { // from class: va.J
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return UserSettingsActivity.H5(yB, this, (String) obj);
                }
            });
            yB.N(getSupportFragmentManager(), "OlcBlurDialogFragment");
            return;
        }
        if (C1946s.R(error)) {
            final String string = getString(R.string.label_dialog_title_error);
            C1346t.e(string, "getString(...)");
            final String strH = C1946s.h(error, this, false, null, 4, null);
            Y.INSTANCE.b(new Ka.l() { // from class: va.K
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return UserSettingsActivity.I5(string, strH, (Y.a) obj);
                }
            }).N(getSupportFragmentManager(), "OlcBlurDialogFragment");
            return;
        }
        if (C1946s.s(error)) {
            String string2 = getString(R.string.label_dialog_title_error);
            C1346t.e(string2, "getString(...)");
            K.N(this, string2, C1946s.h(error, this, false, null, 4, null), retry, new Ka.a() { // from class: va.L
                @Override // Ka.a
                public final Object invoke() {
                    return UserSettingsActivity.J5();
                }
            }, false);
        } else {
            String strH2 = C1946s.h(error, this, false, null, 4, null);
            String string3 = getString(R.string.label_dialog_title_error);
            C1346t.e(string3, "getString(...)");
            K.N(this, string3, strH2, retry, new Ka.a() { // from class: va.M
                @Override // Ka.a
                public final Object invoke() {
                    return UserSettingsActivity.K5();
                }
            }, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G F5(Throwable th, UserSettingsActivity userSettingsActivity, Y.a build) {
        C1346t.f(build, "$this$build");
        build.f(C1946s.h(th, userSettingsActivity, false, null, 6, null));
        build.c(false);
        String string = userSettingsActivity.getString(R.string.label_dialog_button_store);
        C1346t.e(string, "getString(...)");
        build.a(string, Y.b.TERTIARY);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G G5(UserSettingsActivity userSettingsActivity) {
        userSettingsActivity.finish();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G H5(Y y2, UserSettingsActivity userSettingsActivity, String it) {
        C1346t.f(it, "it");
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse(y2.getString(R.string.store_uri, new Object[]{userSettingsActivity.getPackageName()})));
        y2.startActivity(intent);
        userSettingsActivity.finish();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G I5(String str, String str2, Y.a build) {
        C1346t.f(build, "$this$build");
        build.i(str);
        build.f(str2);
        build.c(false);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G J5() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G K5() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void L5() {
        Y.INSTANCE.b(new Ka.l() { // from class: va.N
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return UserSettingsActivity.M5(this.a, (Y.a) obj);
            }
        }).N(getSupportFragmentManager(), "OlcBlurDialogFragment");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G M5(UserSettingsActivity userSettingsActivity, Y.a build) {
        C1346t.f(build, "$this$build");
        build.i(userSettingsActivity.getString(R.string.label_dialog_oneid_sdk_error_title));
        build.f(userSettingsActivity.getString(R.string.label_dialog_oneid_sdk_error_message));
        build.c(true);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void N5() {
        l0.a.b(new b(), new Ka.a() { // from class: va.D
            @Override // Ka.a
            public final Object invoke() {
                return UserSettingsActivity.O5(this.a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G O5(UserSettingsActivity userSettingsActivity) {
        l0.a.c(userSettingsActivity, userSettingsActivity.new z());
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j5() {
        if (Ua.s.g0("prd", "dev", 0, false, 6, null) != -1) {
            p066w8.q.g(f5(), new Ka.a[]{i5().j0()}, p066w8.u.FULL_SCREEN, null, 4, null);
        } else {
            l0.a.d();
        }
        ic.b bVar = this.compositeSubscription;
        if (bVar == null) {
            C1346t.w("compositeSubscription");
            bVar = null;
        }
        Tb.c<R> cVarF = g3().getUserStore().c.f(new C0());
        final Ka.l lVar = new Ka.l() { // from class: va.x
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return UserSettingsActivity.k5(this.a, (g) obj);
            }
        };
        Tb.h hVarV = cVarF.v(new Xb.b() { // from class: va.I
            @Override // Xb.b
            public final void a(Object obj) {
                UserSettingsActivity.l5(lVar, obj);
            }
        });
        C1346t.e(hVarV, "subscribe(...)");
        dc.b.a(bVar, hVarV);
        X2().F0();
        X2().T();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G k5(UserSettingsActivity userSettingsActivity, Z7.g gVar) {
        if (!gVar.f()) {
            userSettingsActivity.getOnBackPressedDispatcher().l();
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l5(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G m5(UserSettingsActivity userSettingsActivity, RequestStatus requestStatus) {
        p066w8.s progress = requestStatus.getProgress();
        p066w8.u displayType = requestStatus.getDisplayType();
        p066w8.u uVar = p066w8.u.FULL_SCREEN;
        if (displayType == uVar && progress == p066w8.s.REQUESTING) {
            userSettingsActivity.x4(userSettingsActivity);
        } else if (displayType == uVar && progress == p066w8.s.SUCCEEDED) {
            userSettingsActivity.o();
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n5(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G o5(UserSettingsActivity userSettingsActivity, List news) {
        C1346t.f(news, "news");
        N0 n0 = userSettingsActivity.binding;
        if (n0 == null) {
            C1346t.w("binding");
            n0 = null;
        }
        TextView textView = n0.J;
        C1346t.c(textView);
        textView.setVisibility(!news.isEmpty() ? 0 : 8);
        textView.setText(String.valueOf(news.size()));
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G p5(UserSettingsActivity userSettingsActivity, UserInfoRealmObject userInfoRealmObject) {
        String strCn;
        Long l2;
        if (userInfoRealmObject == null || (strCn = userInfoRealmObject.cn()) == null) {
            strCn = "";
        }
        N0 n0 = userSettingsActivity.binding;
        N0 n1 = null;
        if (n0 == null) {
            C1346t.w("binding");
            n0 = null;
        }
        n0.Z.setText(Ua.s.i0(strCn) ? userSettingsActivity.getString(R.string.label_my_tab_guest) : userSettingsActivity.getString(R.string.label_user_name, strCn));
        if (userInfoRealmObject != null) {
            long jAn = userInfoRealmObject.an();
            Long l3 = userSettingsActivity.newAvatarId;
            if (l3 != null && jAn == l3.longValue() && ((l2 = userSettingsActivity.newAvatarId) == null || l2.longValue() != -1)) {
                N0 n2 = userSettingsActivity.binding;
                if (n2 == null) {
                    C1346t.w("binding");
                    n2 = null;
                }
                n2.y.b(userInfoRealmObject.bn(), userInfoRealmObject.Zm());
                userSettingsActivity.newAvatarId = -1L;
            } else {
                N0 n3 = userSettingsActivity.binding;
                if (n3 == null) {
                    C1346t.w("binding");
                    n3 = null;
                }
                n3.y.setImageUrlWithCookies(userInfoRealmObject.bn());
            }
        }
        N0 n4 = userSettingsActivity.binding;
        if (n4 == null) {
            C1346t.w("binding");
            n4 = null;
        }
        AvatarIconView avatarIcon = n4.y;
        C1346t.e(avatarIcon, "avatarIcon");
        avatarIcon.setOnClickListener(new w(avatarIcon, userSettingsActivity, userInfoRealmObject));
        N0 n5 = userSettingsActivity.binding;
        if (n5 == null) {
            C1346t.w("binding");
        } else {
            n1 = n5;
        }
        TextView avatarChangeText = n1.x;
        C1346t.e(avatarChangeText, "avatarChangeText");
        avatarChangeText.setOnClickListener(new x(avatarChangeText, userSettingsActivity, userInfoRealmObject));
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void q5(UserSettingsActivity userSettingsActivity, UserInfoRealmObject userInfoRealmObject) {
        userSettingsActivity.startActivityForResult(AvatarSelectActivity.INSTANCE.a(userSettingsActivity, userInfoRealmObject != null ? userInfoRealmObject.an() : -1L, ta.n.c.b), 1001);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r5(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G s5(UserSettingsActivity userSettingsActivity, Z7.g gVar) {
        boolean zF = gVar.f();
        if (zF) {
            p066w8.q.g(userSettingsActivity.f5(), new Ka.a[]{userSettingsActivity.i5().a0()}, null, null, 6, null);
        }
        userSettingsActivity.C5(zF);
        userSettingsActivity.D5(zF);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t5(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean u5(B8.a aVar) {
        return Boolean.valueOf(aVar != null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean v5(Ka.l lVar, Object obj) {
        return (Boolean) lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G w5(final UserSettingsActivity userSettingsActivity, final B8.a aVar) {
        p066w8.q.g(userSettingsActivity.f5(), new Ka.a[]{userSettingsActivity.i5().B()}, null, null, 6, null);
        userSettingsActivity.o();
        Ka.a aVar2 = new Ka.a() { // from class: va.E
            @Override // Ka.a
            public final Object invoke() {
                return UserSettingsActivity.x5(this.a, aVar);
            }
        };
        if (C1346t.a(aVar.getErrorTag(), "error_tag_logout")) {
            userSettingsActivity.E5(aVar.getError(), aVar2);
        } else {
            Throwable error = aVar.getError();
            Ka.a aVar3 = new Ka.a() { // from class: va.F
                @Override // Ka.a
                public final Object invoke() {
                    return UserSettingsActivity.y5();
                }
            };
            L l2 = L.DIALOG;
            String string = userSettingsActivity.getString(R.string.label_dialog_title_error);
            C1346t.e(string, "getString(...)");
            K.s(userSettingsActivity, error, aVar3, aVar2, l2, string, false, 64, null);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G x5(UserSettingsActivity userSettingsActivity, B8.a aVar) {
        p066w8.q<User> qVarF5 = userSettingsActivity.f5();
        Ka.a[] aVarArrA = aVar.a();
        p066w8.q.g(qVarF5, (Ka.a[]) Arrays.copyOf(aVarArrA, aVarArrA.length), null, null, 6, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G y5() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void z5(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    @Override // I8.q0
    public View V2() {
        N0 n0 = this.binding;
        if (n0 == null) {
            C1346t.w("binding");
            n0 = null;
        }
        ConstraintLayout container = n0.D;
        C1346t.e(container, "container");
        return container;
    }

    public final p4 e5() {
        p4 p4Var = this.actionCreator;
        if (p4Var != null) {
            return p4Var;
        }
        C1346t.w("actionCreator");
        return null;
    }

    public final p066w8.q<User> f5() {
        p066w8.q<User> qVar = this.asyncUserDispatcher;
        if (qVar != null) {
            return qVar;
        }
        C1346t.w("asyncUserDispatcher");
        return null;
    }

    public final p066w8.d g5() {
        p066w8.d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C1346t.w("dispatcher");
        return null;
    }

    public final UserSettingsScreenStore h5() {
        UserSettingsScreenStore userSettingsScreenStore = this.store;
        if (userSettingsScreenStore != null) {
            return userSettingsScreenStore;
        }
        C1346t.w("store");
        return null;
    }

    public final o4 i5() {
        o4 o4Var = this.userActionCreator;
        if (o4Var != null) {
            return o4Var;
        }
        C1346t.w("userActionCreator");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // I8.q0
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        Bundle extras;
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode != -1) {
            return;
        }
        if (requestCode == 1040) {
            if (h0.INSTANCE.a(data) == h0.MOBILE_ORDER_ADDED) {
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
                startActivity(new Intent((Context) this, (Class<?>) JoinGroupIdActivity.class));
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // I8.q0
    protected void onCreate(Bundle savedInstanceState) {
        d7.a.a(this);
        super.onCreate(savedInstanceState);
        N0 n0G = androidx.databinding.f.g(this, R.layout.activity_user_settings);
        this.binding = n0G;
        N0 n0 = null;
        if (n0G == null) {
            C1346t.w("binding");
            n0G = null;
        }
        OlcToolbar toolbar = n0G.U;
        C1346t.e(toolbar, "toolbar");
        toolbar.setNavigationOnClickListener(new c());
        N0 n1 = this.binding;
        if (n1 == null) {
            C1346t.w("binding");
            n1 = null;
        }
        Button loginButton = n1.G;
        C1346t.e(loginButton, "loginButton");
        loginButton.setOnClickListener(new d(loginButton));
        N0 n2 = this.binding;
        if (n2 == null) {
            C1346t.w("binding");
            n2 = null;
        }
        TextView userInfoText = n2.Y;
        C1346t.e(userInfoText, "userInfoText");
        userInfoText.setOnClickListener(new j(userInfoText, this));
        N0 n3 = this.binding;
        if (n3 == null) {
            C1346t.w("binding");
            n3 = null;
        }
        TextView purchaseHistoryText = n3.Q;
        C1346t.e(purchaseHistoryText, "purchaseHistoryText");
        purchaseHistoryText.setOnClickListener(new k(purchaseHistoryText, this));
        N0 n4 = this.binding;
        if (n4 == null) {
            C1346t.w("binding");
            n4 = null;
        }
        TextView notificationText = n4.M;
        C1346t.e(notificationText, "notificationText");
        notificationText.setOnClickListener(new l(notificationText, this));
        N0 n5 = this.binding;
        if (n5 == null) {
            C1346t.w("binding");
            n5 = null;
        }
        ConstraintLayout newsLayout = n5.K;
        C1346t.e(newsLayout, "newsLayout");
        newsLayout.setOnClickListener(new m(newsLayout, this));
        N0 n6 = this.binding;
        if (n6 == null) {
            C1346t.w("binding");
            n6 = null;
        }
        TextView brazeNewsText = n6.z;
        C1346t.e(brazeNewsText, "brazeNewsText");
        brazeNewsText.setOnClickListener(new n(brazeNewsText, this));
        N0 n7 = this.binding;
        if (n7 == null) {
            C1346t.w("binding");
            n7 = null;
        }
        TextView usageApplicationText = n7.V;
        C1346t.e(usageApplicationText, "usageApplicationText");
        usageApplicationText.setOnClickListener(new o(usageApplicationText, this));
        N0 n8 = this.binding;
        if (n8 == null) {
            C1346t.w("binding");
            n8 = null;
        }
        TextView faqText = n8.E;
        C1346t.e(faqText, "faqText");
        faqText.setOnClickListener(new p(faqText, this));
        N0 n10 = this.binding;
        if (n10 == null) {
            C1346t.w("binding");
            n10 = null;
        }
        TextView contactText = n10.C;
        C1346t.e(contactText, "contactText");
        contactText.setOnClickListener(new q(contactText, this));
        N0 n11 = this.binding;
        if (n11 == null) {
            C1346t.w("binding");
            n11 = null;
        }
        TextView privacyPolicyText = n11.P;
        C1346t.e(privacyPolicyText, "privacyPolicyText");
        privacyPolicyText.setOnClickListener(new e(privacyPolicyText, this));
        N0 n12 = this.binding;
        if (n12 == null) {
            C1346t.w("binding");
            n12 = null;
        }
        TextView termsOfUseText = n12.S;
        C1346t.e(termsOfUseText, "termsOfUseText");
        termsOfUseText.setOnClickListener(new f(termsOfUseText, this));
        N0 n13 = this.binding;
        if (n13 == null) {
            C1346t.w("binding");
            n13 = null;
        }
        TextView textView = n13.w;
        C1346t.c(textView);
        v8.b bVar = v8.b.a;
        textView.setVisibility(bVar.d() ? 0 : 8);
        textView.setOnClickListener(new u(textView, this));
        N0 n14 = this.binding;
        if (n14 == null) {
            C1346t.w("binding");
            n14 = null;
        }
        TextView textView2 = n14.A;
        C1346t.c(textView2);
        textView2.setVisibility(bVar.d() ? 0 : 8);
        textView2.setOnClickListener(new v(textView2, this));
        N0 n15 = this.binding;
        if (n15 == null) {
            C1346t.w("binding");
            n15 = null;
        }
        TextView themeParkTermsOfUseText = n15.T;
        C1346t.e(themeParkTermsOfUseText, "themeParkTermsOfUseText");
        themeParkTermsOfUseText.setOnClickListener(new g(themeParkTermsOfUseText, this));
        N0 n16 = this.binding;
        if (n16 == null) {
            C1346t.w("binding");
            n16 = null;
        }
        TextView otherInfoText = n16.O;
        C1346t.e(otherInfoText, "otherInfoText");
        otherInfoText.setOnClickListener(new h(otherInfoText, this));
        N0 n17 = this.binding;
        if (n17 == null) {
            C1346t.w("binding");
        } else {
            n0 = n17;
        }
        TextView logoutText = n0.I;
        C1346t.e(logoutText, "logoutText");
        logoutText.setOnClickListener(new i(logoutText, this));
        X2().w1("UserSetting");
        w7.d.a.k(this, w7.b.u0);
    }

    @Override // I8.q0
    protected void onPause() {
        super.onPause();
        ic.b bVar = this.compositeSubscription;
        if (bVar == null) {
            C1346t.w("compositeSubscription");
            bVar = null;
        }
        bVar.d();
        A4();
    }

    @Override // I8.q0
    protected void onResume() {
        super.onResume();
        y4();
        ic.b bVar = new ic.b();
        this.compositeSubscription = bVar;
        Tb.c<R> cVarF = g3().getUserStore().b.f(new C0());
        final Ka.l lVar = new Ka.l() { // from class: va.O
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return UserSettingsActivity.m5(this.a, (RequestStatus) obj);
            }
        };
        Tb.h hVarV = cVarF.v(new Xb.b() { // from class: va.T
            @Override // Xb.b
            public final void a(Object obj) {
                UserSettingsActivity.n5(lVar, obj);
            }
        });
        C1346t.e(hVarV, "subscribe(...)");
        dc.b.a(bVar, hVarV);
        C1960z0.z(h5().C(), this, new Ka.l() { // from class: va.U
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return UserSettingsActivity.o5(this.a, (List) obj);
            }
        });
        ic.b bVar2 = this.compositeSubscription;
        ic.b bVar3 = null;
        if (bVar2 == null) {
            C1346t.w("compositeSubscription");
            bVar2 = null;
        }
        Tb.c<R> cVarF2 = g3().getUserStore().d.f(new C0());
        final Ka.l lVar2 = new Ka.l() { // from class: va.V
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return UserSettingsActivity.p5(this.a, (UserInfoRealmObject) obj);
            }
        };
        Tb.h hVarV2 = cVarF2.v(new Xb.b() { // from class: va.W
            @Override // Xb.b
            public final void a(Object obj) {
                UserSettingsActivity.r5(lVar2, obj);
            }
        });
        C1346t.e(hVarV2, "subscribe(...)");
        dc.b.a(bVar2, hVarV2);
        ic.b bVar4 = this.compositeSubscription;
        if (bVar4 == null) {
            C1346t.w("compositeSubscription");
            bVar4 = null;
        }
        Tb.c<R> cVarF3 = g3().getUserStore().c.f(new C0());
        final Ka.l lVar3 = new Ka.l() { // from class: va.y
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return UserSettingsActivity.s5(this.a, (g) obj);
            }
        };
        Tb.h hVarV3 = cVarF3.v(new Xb.b() { // from class: va.z
            @Override // Xb.b
            public final void a(Object obj) {
                UserSettingsActivity.t5(lVar3, obj);
            }
        });
        C1346t.e(hVarV3, "subscribe(...)");
        dc.b.a(bVar4, hVarV3);
        ic.b bVar5 = this.compositeSubscription;
        if (bVar5 == null) {
            C1346t.w("compositeSubscription");
            bVar5 = null;
        }
        hc.a<B8.a<User>> aVar = g3().getUserStore().g;
        final Ka.l lVar4 = new Ka.l() { // from class: va.A
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return UserSettingsActivity.u5((B8.a) obj);
            }
        };
        Tb.c<R> cVarF4 = aVar.k(new Xb.d() { // from class: va.B
            @Override // Xb.d
            public final Object a(Object obj) {
                return UserSettingsActivity.v5(lVar4, obj);
            }
        }).f(new C0());
        final Ka.l lVar5 = new Ka.l() { // from class: va.C
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return UserSettingsActivity.w5(this.a, (B8.a) obj);
            }
        };
        Tb.h hVarV4 = cVarF4.v(new Xb.b() { // from class: va.P
            @Override // Xb.b
            public final void a(Object obj) {
                UserSettingsActivity.z5(lVar5, obj);
            }
        });
        C1346t.e(hVarV4, "subscribe(...)");
        dc.b.a(bVar5, hVarV4);
        ic.b bVar6 = this.compositeSubscription;
        if (bVar6 == null) {
            C1346t.w("compositeSubscription");
        } else {
            bVar3 = bVar6;
        }
        Tb.c cVarF5 = X8.a.a.a(Y8.y.class).f(new C0());
        final Ka.l lVar6 = new Ka.l() { // from class: va.Q
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return UserSettingsActivity.A5(this.a, (y) obj);
            }
        };
        Tb.h hVarV5 = cVarF5.v(new Xb.b() { // from class: va.S
            @Override // Xb.b
            public final void a(Object obj) {
                UserSettingsActivity.B5(lVar6, obj);
            }
        });
        C1346t.e(hVarV5, "subscribe(...)");
        dc.b.a(bVar3, hVarV5);
        v7.f fVar = v7.f.a;
        if (fVar.z()) {
            p066w8.d.c(g5(), new ActionCreate[]{e5().c()}, null, null, 6, null);
            fVar.T0(false);
        }
        p066w8.d.c(g5(), new ActionCreate[]{e5().b()}, null, null, 6, null);
    }
}
