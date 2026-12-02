package jp.tokyodisneyresort.portalapp.ui.recommendfoodsdetail;

import B8.b;
import D8.LocationState;
import D8.User;
import I8.q0;
import L8.Y;
import L8.h0;
import O7.N;
import O7.y0;
import Tb.h;
import U7.C1960z0;
import U7.J;
import U7.d1;
import U7.q1;
import Ua.s;
import Y8.ShowDialogEvent;
import Z7.g;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import io.realm.W;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.data.RecommendFoodsInfo;
import jp.tokyodisneyresort.portalapp.domain.data.RecommendFoodsPrice;
import jp.tokyodisneyresort.portalapp.domain.data.RecommendFoodsPriceInfo;
import jp.tokyodisneyresort.portalapp.domain.data.RecommendFoodsPriceRange;
import jp.tokyodisneyresort.portalapp.domain.data.RecommendFoodsSalesFacility;
import jp.tokyodisneyresort.portalapp.flux.stores.RecommendFoodsDetailScreenStore;
import jp.tokyodisneyresort.portalapp.ui.details.map.DetailMapActivity;
import jp.tokyodisneyresort.portalapp.ui.qr.TicketQRScanActivity;
import jp.tokyodisneyresort.portalapp.ui.recommendfoodsdetail.RecommendFoodsDetailActivity;
import jp.tokyodisneyresort.portalapp.utils.C0;
import jp.tokyodisneyresort.portalapp.utils.InterfaceC1272b0;
import jp.tokyodisneyresort.portalapp.utils.InterfaceC1291m;
import jp.tokyodisneyresort.portalapp.utils.K;
import jp.tokyodisneyresort.portalapp.utils.L;
import jp.tokyodisneyresort.portalapp.utils.Z;
import o7.a;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p058ta.f;
import p058ta.n;
import p066w8.ActionCreate;
import p066w8.q;
import p066w8.u;
import p070x8.C1842u3;
import p070x8.o4;
import p079za.G;
import p079za.k;
import p079za.l;
import x7.v0;

/* JADX INFO: compiled from: RecommendFoodsDetailActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0011\n\u0002\b\u0007\u0018\u0000 Y2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001ZB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0014¢\u0006\u0004\b\r\u0010\u0005J\u000f\u0010\u000e\u001a\u00020\fH\u0014¢\u0006\u0004\b\u000e\u0010\u0005J\u0019\u0010\u0011\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0014¢\u0006\u0004\b\u0011\u0010\u0012J)\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00132\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0016\u0010 \u001a\u00020\u001d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\"\u0010(\u001a\u00020!8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\"\u00100\u001a\u00020)8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\"\u00108\u001a\u0002018\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\"\u0010@\u001a\u0002098\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R.\u0010J\u001a\b\u0012\u0004\u0012\u00020B0A8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\bC\u0010D\u0012\u0004\bI\u0010\u0005\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR\u0016\u0010N\u001a\u00020K8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bL\u0010MR\u001d\u0010S\u001a\u0004\u0018\u00010\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010RR#\u0010X\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010T8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bU\u0010P\u001a\u0004\bV\u0010W¨\u0006["}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/recommendfoodsdetail/RecommendFoodsDetailActivity;", "LI8/q0;", "Ljp/tokyodisneyresort/portalapp/utils/m;", "Ljp/tokyodisneyresort/portalapp/utils/b0;", "<init>", "()V", "Ljp/tokyodisneyresort/portalapp/domain/data/RecommendFoodsPriceInfo;", "priceInfo", "", "", "S4", "(Ljp/tokyodisneyresort/portalapp/domain/data/RecommendFoodsPriceInfo;)Ljava/util/List;", "Lza/G;", "onStart", "onStop", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "Landroid/view/View;", "V2", "()Landroid/view/View;", "Lx7/v0;", "F", "Lx7/v0;", "binding", "Lw8/d;", "G", "Lw8/d;", "U4", "()Lw8/d;", "setDispatcher", "(Lw8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/RecommendFoodsDetailScreenStore;", "H", "Ljp/tokyodisneyresort/portalapp/flux/stores/RecommendFoodsDetailScreenStore;", "X4", "()Ljp/tokyodisneyresort/portalapp/flux/stores/RecommendFoodsDetailScreenStore;", "setStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/RecommendFoodsDetailScreenStore;)V", "store", "Lx8/u3;", "I", "Lx8/u3;", "T4", "()Lx8/u3;", "setActionCreator", "(Lx8/u3;)V", "actionCreator", "Lx8/o4;", "J", "Lx8/o4;", "Y4", "()Lx8/o4;", "setUserActionCreator", "(Lx8/o4;)V", "userActionCreator", "Lw8/q;", "LD8/O;", "V", "Lw8/q;", "Z4", "()Lw8/q;", "setUserAsyncDispatcher", "(Lw8/q;)V", "getUserAsyncDispatcher$annotations", "userAsyncDispatcher", "Lic/b;", "W", "Lic/b;", "subscriptions", "X", "Lza/k;", "V4", "()Ljava/lang/String;", "menuId", "", "Y", "W4", "()[Ljava/lang/String;", "sortedSalesFacilityCodes", "Z", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class RecommendFoodsDetailActivity extends q0 implements InterfaceC1291m, InterfaceC1272b0 {

    /* JADX INFO: renamed from: Z, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private v0 binding;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    @a
    public p066w8.d dispatcher;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    @a
    public RecommendFoodsDetailScreenStore store;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    @a
    public C1842u3 actionCreator;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    @a
    public o4 userActionCreator;

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
    @a
    public q<User> userAsyncDispatcher;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    private ic.b subscriptions;

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    private final k menuId = l.a(new Ka.a() { // from class: na.o
        @Override // Ka.a
        public final Object invoke() {
            return RecommendFoodsDetailActivity.a5(this.a);
        }
    });

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    private final k sortedSalesFacilityCodes = l.a(new Ka.a() { // from class: na.b
        @Override // Ka.a
        public final Object invoke() {
            return RecommendFoodsDetailActivity.o5(this.a);
        }
    });

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.recommendfoodsdetail.RecommendFoodsDetailActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RecommendFoodsDetailActivity.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\b¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0012¨\u0006\u0014"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/recommendfoodsdetail/RecommendFoodsDetailActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "menuId", "", "sortedSalesFacilityCodes", "Landroid/content/Intent;", "a", "(Landroid/content/Context;Ljava/lang/String;[Ljava/lang/String;)Landroid/content/Intent;", "KEY_RECOMMEND_FOODS_INFO_MENU_ID", "Ljava/lang/String;", "KEY_RECOMMEND_FOODS_INFO_SORTED_SALES_FACILITY_CODES", "", "REQUEST_LOGIN_MOBILE_ORDER", "I", "REQUEST_TICKET_SCAN_MOBILE_ORDER", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C1338k c1338k) {
            this();
        }

        public final Intent a(Context context, String menuId, String[] sortedSalesFacilityCodes) {
            C1346t.f(context, "context");
            C1346t.f(menuId, "menuId");
            C1346t.f(sortedSalesFacilityCodes, "sortedSalesFacilityCodes");
            Intent intent = new Intent(context, (Class<?>) RecommendFoodsDetailActivity.class);
            intent.putExtra("key_recommend_foods_info_menu_id", menuId);
            intent.putExtra("key_recommend_foods_info_sorted_sales_facility_codes", sortedSalesFacilityCodes);
            return intent;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ RecommendFoodsDetailActivity b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a implements Ka.l<Long, G> {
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

        public b(View view, RecommendFoodsDetailActivity recommendFoodsDetailActivity) {
            this.a = view;
            this.b = recommendFoodsDetailActivity;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            this.a.setOnClickListener(null);
            Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new Z(new a(this.a, this)));
            this.b.getOnBackPressedDispatcher().l();
        }
    }

    /* JADX INFO: compiled from: RecommendFoodsDetailActivity.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    static final class c implements Ka.a<G> {
        c() {
        }

        public final void a() {
            q.g(RecommendFoodsDetailActivity.this.Z4(), new Ka.a[]{o4.z(RecommendFoodsDetailActivity.this.Y4(), null, 1, null)}, u.FULL_SCREEN, null, 4, null);
        }

        @Override // Ka.a
        public /* bridge */ /* synthetic */ G invoke() {
            a();
            return G.a;
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class d implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ RecommendFoodsDetailActivity b;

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

        public d(View view, RecommendFoodsDetailActivity recommendFoodsDetailActivity) {
            this.a = view;
            this.b = recommendFoodsDetailActivity;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            this.a.setOnClickListener(null);
            Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new Z(new a(this.a, this)));
            String[] strArrW4 = this.b.W4();
            if (strArrW4 != null) {
                androidx.appcompat.app.c cVar = this.b;
                cVar.startActivity(DetailMapActivity.Companion.f(DetailMapActivity.INSTANCE, cVar, strArrW4, null, 4, null));
            }
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class e implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ RecommendFoodsDetailActivity b;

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

        public e(View view, RecommendFoodsDetailActivity recommendFoodsDetailActivity) {
            this.a = view;
            this.b = recommendFoodsDetailActivity;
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
            boolean isInPark = ((LocationState) this.b.Y2().getStore().b()).getIsInPark();
            g loginSession = ((User) this.b.g3().getUserStore().b()).getLoginSession();
            boolean zF = loginSession != null ? loginSession.f() : false;
            RecommendFoodsDetailActivity recommendFoodsDetailActivity = this.b;
            recommendFoodsDetailActivity.R4(recommendFoodsDetailActivity, zF, isInPark, 1000, R.string.label_error_mobile_order_within_park, recommendFoodsDetailActivity.new c());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final List<String> S4(RecommendFoodsPriceInfo priceInfo) {
        String string;
        ArrayList arrayList = new ArrayList();
        List listEn = priceInfo.en();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = listEn.iterator();
        while (true) {
            string = null;
            if (!it.hasNext()) {
                break;
            }
            RecommendFoodsPrice recommendFoodsPrice = (RecommendFoodsPrice) it.next();
            String strNa = recommendFoodsPrice.na();
            if (strNa != null && (!s.i0(strNa)) && recommendFoodsPrice.Zm() != null) {
                string = getString(R.string.label_recommend_foods_price_with_note, recommendFoodsPrice.na(), recommendFoodsPrice.Zm());
            } else if (recommendFoodsPrice.Zm() != null) {
                string = getString(R.string.label_recommend_foods_price, recommendFoodsPrice.Zm());
            }
            if (string != null) {
                arrayList2.add(string);
            }
        }
        arrayList.addAll(arrayList2);
        RecommendFoodsPriceRange recommendFoodsPriceRangeFn = priceInfo.fn();
        if (recommendFoodsPriceRangeFn != null) {
            if (recommendFoodsPriceRangeFn.an() != null && recommendFoodsPriceRangeFn.Zm() != null) {
                string = getString(R.string.label_recommend_foods_price_range_min_max, recommendFoodsPriceRangeFn.an(), recommendFoodsPriceRangeFn.Zm());
            } else if (recommendFoodsPriceRangeFn.an() != null) {
                string = getString(R.string.label_recommend_foods_price_range_min, recommendFoodsPriceRangeFn.an());
            } else if (recommendFoodsPriceRangeFn.Zm() != null) {
                string = getString(R.string.label_recommend_foods_price_range_max, recommendFoodsPriceRangeFn.Zm());
            }
            if (string != null) {
                arrayList.add(string);
            }
        }
        return arrayList;
    }

    private final String V4() {
        return (String) this.menuId.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String[] W4() {
        return (String[]) this.sortedSalesFacilityCodes.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final String a5(RecommendFoodsDetailActivity recommendFoodsDetailActivity) {
        return recommendFoodsDetailActivity.getIntent().getStringExtra("key_recommend_foods_info_menu_id");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G b5(RecommendFoodsDetailActivity recommendFoodsDetailActivity, RecommendFoodsInfo it) {
        List<String> listK;
        C1346t.f(it, "it");
        v0 v0Var = recommendFoodsDetailActivity.binding;
        v0 v0Var2 = null;
        if (v0Var == null) {
            C1346t.w("binding");
            v0Var = null;
        }
        ImageView image = v0Var.z;
        C1346t.e(image, "image");
        J.i(image, it.dn(), R.drawable.ic_item_eating_noimage_4_3, null, null, false, 28, null);
        v0 v0Var3 = recommendFoodsDetailActivity.binding;
        if (v0Var3 == null) {
            C1346t.w("binding");
            v0Var3 = null;
        }
        TextView nameText = v0Var3.D;
        C1346t.e(nameText, "nameText");
        d1.j(nameText, it.en());
        RecommendFoodsPriceInfo recommendFoodsPriceInfoFn = it.fn();
        if (recommendFoodsPriceInfoFn == null || (listK = recommendFoodsDetailActivity.S4(recommendFoodsPriceInfoFn)) == null) {
            listK = C1321q.k();
        }
        List<String> list = listK;
        v0 v0Var4 = recommendFoodsDetailActivity.binding;
        if (v0Var4 == null) {
            C1346t.w("binding");
            v0Var4 = null;
        }
        TextView priceText = v0Var4.F;
        C1346t.e(priceText, "priceText");
        d1.j(priceText, C1321q.v0(list, "\n", null, null, 0, null, null, 62, null));
        v0 v0Var5 = recommendFoodsDetailActivity.binding;
        if (v0Var5 == null) {
            C1346t.w("binding");
            v0Var5 = null;
        }
        Button mapButton = v0Var5.A;
        C1346t.e(mapButton, "mapButton");
        mapButton.setOnClickListener(new d(mapButton, recommendFoodsDetailActivity));
        p066w8.d dVarU4 = recommendFoodsDetailActivity.U4();
        C1842u3 c1842u3T4 = recommendFoodsDetailActivity.T4();
        W wGn = it.gn();
        ArrayList arrayList = new ArrayList(C1321q.v(wGn, 10));
        Iterator it2 = wGn.iterator();
        while (it2.hasNext()) {
            arrayList.add(((RecommendFoodsSalesFacility) it2.next()).a4());
        }
        p066w8.d.c(dVarU4, new ActionCreate[]{c1842u3T4.c(arrayList)}, null, null, 6, null);
        v0 v0Var6 = recommendFoodsDetailActivity.binding;
        if (v0Var6 == null) {
            C1346t.w("binding");
            v0Var6 = null;
        }
        Button mobileOrderButton = v0Var6.C;
        C1346t.e(mobileOrderButton, "mobileOrderButton");
        mobileOrderButton.setOnClickListener(new e(mobileOrderButton, recommendFoodsDetailActivity));
        v0 v0Var7 = recommendFoodsDetailActivity.binding;
        if (v0Var7 == null) {
            C1346t.w("binding");
            v0Var7 = null;
        }
        TextView detailText = v0Var7.y;
        C1346t.e(detailText, "detailText");
        d1.j(detailText, it.an());
        v0 v0Var8 = recommendFoodsDetailActivity.binding;
        if (v0Var8 == null) {
            C1346t.w("binding");
        } else {
            v0Var2 = v0Var8;
        }
        TextView overviewText = v0Var2.E;
        C1346t.e(overviewText, "overviewText");
        d1.j(overviewText, it.bn());
        if (it.Zm().length() > 0) {
            recommendFoodsDetailActivity.X2().Y("Food_Feature_", it.Zm());
        }
        w7.d.a.k(recommendFoodsDetailActivity, w7.b.F);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G c5(RecommendFoodsDetailActivity recommendFoodsDetailActivity, B8.b it) {
        C1346t.f(it, "it");
        recommendFoodsDetailActivity.finish();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G d5(RecommendFoodsDetailActivity recommendFoodsDetailActivity, boolean z) {
        v0 v0Var = recommendFoodsDetailActivity.binding;
        if (v0Var == null) {
            C1346t.w("binding");
            v0Var = null;
        }
        Button mobileOrderButton = v0Var.C;
        C1346t.e(mobileOrderButton, "mobileOrderButton");
        mobileOrderButton.setVisibility(z ? 0 : 8);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G e5(final RecommendFoodsDetailActivity recommendFoodsDetailActivity, final B8.a aVar) {
        q.g(recommendFoodsDetailActivity.Z4(), new Ka.a[]{recommendFoodsDetailActivity.Y4().B()}, null, null, 6, null);
        recommendFoodsDetailActivity.o();
        Ka.a aVar2 = new Ka.a() { // from class: na.c
            @Override // Ka.a
            public final Object invoke() {
                return RecommendFoodsDetailActivity.g5(this.a, aVar);
            }
        };
        Throwable error = aVar.getError();
        Ka.a aVar3 = new Ka.a() { // from class: na.d
            @Override // Ka.a
            public final Object invoke() {
                return RecommendFoodsDetailActivity.f5();
            }
        };
        L l = L.DIALOG;
        String string = recommendFoodsDetailActivity.getString(R.string.label_dialog_title_error);
        C1346t.e(string, "getString(...)");
        K.s(recommendFoodsDetailActivity, error, aVar3, aVar2, l, string, false, 64, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G f5() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G g5(RecommendFoodsDetailActivity recommendFoodsDetailActivity, B8.a aVar) {
        q<User> qVarZ4 = recommendFoodsDetailActivity.Z4();
        Ka.a[] aVarArrA = aVar.a();
        q.g(qVarZ4, (Ka.a[]) Arrays.copyOf(aVarArrA, aVarArrA.length), null, null, 6, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h5(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G i5(final RecommendFoodsDetailActivity recommendFoodsDetailActivity, Boolean bool) {
        if (bool == null) {
            return G.a;
        }
        q.g(recommendFoodsDetailActivity.Z4(), new Ka.a[]{recommendFoodsDetailActivity.Y4().D()}, null, null, 6, null);
        if (bool.booleanValue()) {
            InterfaceC1272b0.a.d(recommendFoodsDetailActivity, recommendFoodsDetailActivity, y0.G, null, null, n.c.b, 12, null);
        } else {
            final Y yB = Y.INSTANCE.b(new Ka.l() { // from class: na.e
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return RecommendFoodsDetailActivity.j5(this.a, (Y.a) obj);
                }
            });
            yB.o(new Ka.l() { // from class: na.f
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return RecommendFoodsDetailActivity.k5(this.a, yB, (String) obj);
                }
            });
            X8.a.a.b(new ShowDialogEvent(yB, "OlcBlurDialogFragment"));
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G j5(RecommendFoodsDetailActivity recommendFoodsDetailActivity, Y.a build) {
        C1346t.f(build, "$this$build");
        build.f(recommendFoodsDetailActivity.getString(R.string.label_mobile_order_has_not_visited_ticket_dialog_message));
        build.d(false);
        build.c(true);
        String string = recommendFoodsDetailActivity.getString(R.string.label_mobile_order_ticket_scan);
        C1346t.e(string, "getString(...)");
        build.a(string, Y.b.PRIMARY);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G k5(RecommendFoodsDetailActivity recommendFoodsDetailActivity, Y y, String it) {
        C1346t.f(it, "it");
        N parkType = ((LocationState) recommendFoodsDetailActivity.Y2().getStore().b()).getParkType();
        if (parkType == null) {
            parkType = N.b;
        }
        TicketQRScanActivity.Companion companion = TicketQRScanActivity.INSTANCE;
        Context contextRequireContext = y.requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        recommendFoodsDetailActivity.startActivityForResult(companion.a(contextRequireContext, f.MOBILE_ORDER_PARK, parkType, n.e.b), 1001);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l5(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean m5(B8.a aVar) {
        return Boolean.valueOf(aVar != null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean n5(Ka.l lVar, Object obj) {
        return (Boolean) lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final String[] o5(RecommendFoodsDetailActivity recommendFoodsDetailActivity) {
        return recommendFoodsDetailActivity.getIntent().getStringArrayExtra("key_recommend_foods_info_sorted_sales_facility_codes");
    }

    public void R4(Object obj, boolean z, boolean z2, int i, int i2, Ka.a<G> aVar) {
        InterfaceC1291m.b.a(this, obj, z, z2, i, i2, aVar);
    }

    public final C1842u3 T4() {
        C1842u3 c1842u3 = this.actionCreator;
        if (c1842u3 != null) {
            return c1842u3;
        }
        C1346t.w("actionCreator");
        return null;
    }

    public final p066w8.d U4() {
        p066w8.d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C1346t.w("dispatcher");
        return null;
    }

    @Override // I8.q0
    public View V2() {
        v0 v0Var = this.binding;
        if (v0Var == null) {
            C1346t.w("binding");
            v0Var = null;
        }
        ConstraintLayout container = v0Var.x;
        C1346t.e(container, "container");
        return container;
    }

    public final RecommendFoodsDetailScreenStore X4() {
        RecommendFoodsDetailScreenStore recommendFoodsDetailScreenStore = this.store;
        if (recommendFoodsDetailScreenStore != null) {
            return recommendFoodsDetailScreenStore;
        }
        C1346t.w("store");
        return null;
    }

    public final o4 Y4() {
        o4 o4Var = this.userActionCreator;
        if (o4Var != null) {
            return o4Var;
        }
        C1346t.w("userActionCreator");
        return null;
    }

    public final q<User> Z4() {
        q<User> qVar = this.userAsyncDispatcher;
        if (qVar != null) {
            return qVar;
        }
        C1346t.w("userAsyncDispatcher");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // I8.q0
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1000) {
            if (resultCode == -1) {
                if (((LocationState) Y2().getStore().b()).getIsInPark()) {
                    q.g(Z4(), new Ka.a[]{o4.z(Y4(), null, 1, null)}, u.FULL_SCREEN, null, 4, null);
                    return;
                }
                Y.Companion companion = Y.INSTANCE;
                String string = getString(R.string.label_error_mobile_order_within_park);
                C1346t.e(string, "getString(...)");
                companion.d(string).N(getSupportFragmentManager(), "OlcBlurDialogFragment");
                return;
            }
            return;
        }
        if (requestCode == 1001) {
            if ((data != null ? data.getStringExtra("key_scanned_ticket_no") : null) != null) {
                InterfaceC1272b0.a.d(this, this, y0.G, null, null, n.c.b, 12, null);
            }
        } else if (requestCode == 1040 && h0.INSTANCE.a(data) == h0.MOBILE_ORDER_ADDED) {
            setResult(resultCode, data);
            finish();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // I8.q0
    protected void onCreate(Bundle savedInstanceState) {
        d7.a.a(this);
        super.onCreate(savedInstanceState);
        v0 v0VarG = androidx.databinding.f.g(this, R.layout.activity_recommend_foods_detail);
        this.binding = v0VarG;
        if (v0VarG == null) {
            C1346t.w("binding");
            v0VarG = null;
        }
        ImageView closeButton = v0VarG.w;
        C1346t.e(closeButton, "closeButton");
        closeButton.setOnClickListener(new b(closeButton, this));
        C1960z0.z(X4().E(), this, new Ka.l() { // from class: na.l
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return RecommendFoodsDetailActivity.b5(this.a, (RecommendFoodsInfo) obj);
            }
        });
        C1960z0.z(X4().a(), this, new Ka.l() { // from class: na.m
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return RecommendFoodsDetailActivity.c5(this.a, (b) obj);
            }
        });
        p066w8.d.c(U4(), new ActionCreate[]{T4().d(V4())}, null, null, 6, null);
        C1960z0.z(X4().D(), this, new Ka.l() { // from class: na.n
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return RecommendFoodsDetailActivity.d5(this.a, ((Boolean) obj).booleanValue());
            }
        });
    }

    @Override // I8.q0
    protected void onStart() {
        super.onStart();
        ic.b bVar = new ic.b();
        this.subscriptions = bVar;
        Tb.c<R> cVarF = g3().getUserStore().m.f(new C0());
        final Ka.l lVar = new Ka.l() { // from class: na.a
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return RecommendFoodsDetailActivity.i5(this.a, (Boolean) obj);
            }
        };
        h hVarV = cVarF.v(new Xb.b() { // from class: na.g
            @Override // Xb.b
            public final void a(Object obj) {
                RecommendFoodsDetailActivity.l5(lVar, obj);
            }
        });
        C1346t.e(hVarV, "subscribe(...)");
        dc.b.a(bVar, hVarV);
        ic.b bVar2 = this.subscriptions;
        if (bVar2 == null) {
            C1346t.w("subscriptions");
            bVar2 = null;
        }
        hc.a<B8.a<User>> aVar = g3().getUserStore().g;
        final Ka.l lVar2 = new Ka.l() { // from class: na.h
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return RecommendFoodsDetailActivity.m5((B8.a) obj);
            }
        };
        Tb.c<R> cVarF2 = aVar.k(new Xb.d() { // from class: na.i
            @Override // Xb.d
            public final Object a(Object obj) {
                return RecommendFoodsDetailActivity.n5(lVar2, obj);
            }
        }).f(new C0());
        final Ka.l lVar3 = new Ka.l() { // from class: na.j
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return RecommendFoodsDetailActivity.e5(this.a, (B8.a) obj);
            }
        };
        h hVarV2 = cVarF2.v(new Xb.b() { // from class: na.k
            @Override // Xb.b
            public final void a(Object obj) {
                RecommendFoodsDetailActivity.h5(lVar3, obj);
            }
        });
        C1346t.e(hVarV2, "subscribe(...)");
        dc.b.a(bVar2, hVarV2);
    }

    protected void onStop() {
        super.onStop();
        ic.b bVar = this.subscriptions;
        if (bVar == null) {
            C1346t.w("subscriptions");
            bVar = null;
        }
        bVar.d();
    }
}
