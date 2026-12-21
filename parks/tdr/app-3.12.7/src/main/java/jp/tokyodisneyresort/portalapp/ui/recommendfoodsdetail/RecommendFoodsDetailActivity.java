package jp.tokyodisneyresort.portalapp.ui.recommendfoodsdetail;

import A8.b;
import C8.User;
import H8.p0;
import K8.Z;
import K8.i0;
import L7.y0;
import Tb.h;
import Ua.s;
import X8.ShowDialogEvent;
import Y7.LoginSession;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.id.android.Guest;
import io.realm.W;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R$drawable;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.domain.data.RecommendFoodsInfo;
import jp.tokyodisneyresort.portalapp.domain.data.RecommendFoodsPrice;
import jp.tokyodisneyresort.portalapp.domain.data.RecommendFoodsPriceInfo;
import jp.tokyodisneyresort.portalapp.domain.data.RecommendFoodsPriceRange;
import jp.tokyodisneyresort.portalapp.domain.data.RecommendFoodsSalesFacility;
import jp.tokyodisneyresort.portalapp.flux.stores.RecommendFoodsDetailScreenStore;
import jp.tokyodisneyresort.portalapp.ui.details.map.DetailMapActivity;
import jp.tokyodisneyresort.portalapp.ui.qr.TicketQRScanActivity;
import jp.tokyodisneyresort.portalapp.ui.recommendfoodsdetail.RecommendFoodsDetailActivity;
import jp.tokyodisneyresort.portalapp.utils.C4363b0;
import jp.tokyodisneyresort.portalapp.utils.E0;
import jp.tokyodisneyresort.portalapp.utils.InterfaceC4367d0;
import jp.tokyodisneyresort.portalapp.utils.InterfaceC4386o;
import jp.tokyodisneyresort.portalapp.utils.M;
import jp.tokyodisneyresort.portalapp.utils.N;
import p139k7.a;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p243s7.C4877d;
import p243s7.EnumC4875b;
import p246sa.f;
import p246sa.n;
import p256t7.AbstractC5084v0;
import p283v8.ActionCreate;
import p283v8.r;
import p283v8.v;
import p296w8.Q4;
import p296w8.U3;
import p311xa.A0;
import p311xa.K;
import p311xa.f1;
import p311xa.s1;
import p337za.G;
import p337za.k;
import p337za.l;

/* JADX INFO: compiled from: RecommendFoodsDetailActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 _2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001`B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0014¢\u0006\u0004\b\r\u0010\u0005J\u000f\u0010\u000e\u001a\u00020\fH\u0014¢\u0006\u0004\b\u000e\u0010\u0005J\u0019\u0010\u0011\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0014¢\u0006\u0004\b\u0011\u0010\u0012J)\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00132\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001a\u0010\u0005J\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0016\u0010!\u001a\u00020\u001e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001f\u0010 R\"\u0010)\u001a\u00020\"8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\"\u00101\u001a\u00020*8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\"\u00109\u001a\u0002028\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\"\u0010A\u001a\u00020:8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R.\u0010K\u001a\b\u0012\u0004\u0012\u00020C0B8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\bD\u0010E\u0012\u0004\bJ\u0010\u0005\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR\u0016\u0010O\u001a\u00020L8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bM\u0010NR\u001d\u0010T\u001a\u0004\u0018\u00010\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010SR#\u0010Y\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010U8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bV\u0010Q\u001a\u0004\bW\u0010XR\u001d\u0010^\u001a\u0004\u0018\u00010Z8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b[\u0010Q\u001a\u0004\b\\\u0010]¨\u0006a"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/recommendfoodsdetail/RecommendFoodsDetailActivity;", "LH8/p0;", "Ljp/tokyodisneyresort/portalapp/utils/o;", "Ljp/tokyodisneyresort/portalapp/utils/d0;", "<init>", "()V", "Ljp/tokyodisneyresort/portalapp/domain/data/RecommendFoodsPriceInfo;", "priceInfo", "", "", "R4", "(Ljp/tokyodisneyresort/portalapp/domain/data/RecommendFoodsPriceInfo;)Ljava/util/List;", "Lza/G;", "onStart", "onStop", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "", "requestCode", "resultCode", "Landroid/content/Intent;", Guest.DATA, "onActivityResult", "(IILandroid/content/Intent;)V", "finish", "Landroid/view/View;", "U2", "()Landroid/view/View;", "Lt7/v0;", "E", "Lt7/v0;", "binding", "Lv8/d;", "F", "Lv8/d;", "T4", "()Lv8/d;", "setDispatcher", "(Lv8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/RecommendFoodsDetailScreenStore;", "G", "Ljp/tokyodisneyresort/portalapp/flux/stores/RecommendFoodsDetailScreenStore;", "W4", "()Ljp/tokyodisneyresort/portalapp/flux/stores/RecommendFoodsDetailScreenStore;", "setStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/RecommendFoodsDetailScreenStore;)V", "store", "Lw8/U3;", "H", "Lw8/U3;", "S4", "()Lw8/U3;", "setActionCreator", "(Lw8/U3;)V", "actionCreator", "Lw8/Q4;", "I", "Lw8/Q4;", "Y4", "()Lw8/Q4;", "setUserActionCreator", "(Lw8/Q4;)V", "userActionCreator", "Lv8/r;", "LC8/P;", "J", "Lv8/r;", "Z4", "()Lv8/r;", "setUserAsyncDispatcher", "(Lv8/r;)V", "getUserAsyncDispatcher$annotations", "userAsyncDispatcher", "Lic/b;", "V", "Lic/b;", "subscriptions", "W", "Lza/k;", "U4", "()Ljava/lang/String;", "menuId", "", "X", "V4", "()[Ljava/lang/String;", "sortedSalesFacilityCodes", "Lsa/n;", "Y", "X4", "()Lsa/n;", "transitionType", "Z", "a", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RecommendFoodsDetailActivity extends p0 implements InterfaceC4386o, InterfaceC4367d0 {

    /* JADX INFO: renamed from: Z, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: E, reason: collision with root package name and from kotlin metadata */
    private AbstractC5084v0 binding;

    /* JADX INFO: renamed from: F, reason: collision with root package name and from kotlin metadata */
    @a
    public p283v8.d dispatcher;

    /* JADX INFO: renamed from: G, reason: collision with root package name and from kotlin metadata */
    @a
    public RecommendFoodsDetailScreenStore store;

    /* JADX INFO: renamed from: H, reason: collision with root package name and from kotlin metadata */
    @a
    public U3 actionCreator;

    /* JADX INFO: renamed from: I, reason: collision with root package name and from kotlin metadata */
    @a
    public Q4 userActionCreator;

    /* JADX INFO: renamed from: J, reason: collision with root package name and from kotlin metadata */
    @a
    public r<User> userAsyncDispatcher;

    /* JADX INFO: renamed from: V, reason: collision with root package name and from kotlin metadata */
    private ic.b subscriptions;

    /* JADX INFO: renamed from: W, reason: collision with root package name and from kotlin metadata */
    private final k menuId = l.a(new Ka.a() { // from class: ma.p
        @Override // Ka.a
        public final Object invoke() {
            return RecommendFoodsDetailActivity.a5(this.f47999a);
        }
    });

    /* JADX INFO: renamed from: X, reason: collision with root package name and from kotlin metadata */
    private final k sortedSalesFacilityCodes = l.a(new Ka.a() { // from class: ma.b
        @Override // Ka.a
        public final Object invoke() {
            return RecommendFoodsDetailActivity.o5(this.f47985a);
        }
    });

    /* JADX INFO: renamed from: Y, reason: collision with root package name and from kotlin metadata */
    private final k transitionType = l.a(new Ka.a() { // from class: ma.c
        @Override // Ka.a
        public final Object invoke() {
            return RecommendFoodsDetailActivity.p5(this.f47986a);
        }
    });

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.recommendfoodsdetail.RecommendFoodsDetailActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RecommendFoodsDetailActivity.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\b¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0012¨\u0006\u0014"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/recommendfoodsdetail/RecommendFoodsDetailActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "menuId", "", "sortedSalesFacilityCodes", "Landroid/content/Intent;", "a", "(Landroid/content/Context;Ljava/lang/String;[Ljava/lang/String;)Landroid/content/Intent;", "KEY_RECOMMEND_FOODS_INFO_MENU_ID", "Ljava/lang/String;", "KEY_RECOMMEND_FOODS_INFO_SORTED_SALES_FACILITY_CODES", "", "REQUEST_LOGIN_MOBILE_ORDER", "I", "REQUEST_TICKET_SCAN_MOBILE_ORDER", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C4440k c4440k) {
            this();
        }

        public final Intent a(Context context, String menuId, String[] sortedSalesFacilityCodes) {
            C4448t.f(context, "context");
            C4448t.f(menuId, "menuId");
            C4448t.f(sortedSalesFacilityCodes, "sortedSalesFacilityCodes");
            Intent intent = new Intent(context, (Class<?>) RecommendFoodsDetailActivity.class);
            intent.putExtra("key_recommend_foods_info_menu_id", menuId);
            intent.putExtra("key_recommend_foods_info_sorted_sales_facility_codes", sortedSalesFacilityCodes);
            intent.putExtra("key_transition_type", n.e.f51692b);
            return intent;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/c0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f46359a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ RecommendFoodsDetailActivity f46360b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a implements Ka.l<Long, G> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ View f46361a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ b f46362b;

            public a(View view, b bVar) {
                this.f46361a = view;
                this.f46362b = bVar;
            }

            public final void a(Long l10) {
                this.f46361a.setOnClickListener(this.f46362b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l10) {
                a(l10);
                return G.f62060a;
            }
        }

        public b(View view, RecommendFoodsDetailActivity recommendFoodsDetailActivity) {
            this.f46359a = view;
            this.f46360b = recommendFoodsDetailActivity;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v10) {
            this.f46359a.setOnClickListener(null);
            Tb.c.y(s1.o(this.f46359a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new C4363b0(new a(this.f46359a, this)));
            this.f46360b.getOnBackPressedDispatcher().l();
        }
    }

    /* JADX INFO: compiled from: RecommendFoodsDetailActivity.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class c implements Ka.a<G> {
        c() {
        }

        public final void a() {
            r.g(RecommendFoodsDetailActivity.this.Z4(), new Ka.a[]{Q4.A(RecommendFoodsDetailActivity.this.Y4(), null, 1, null)}, v.FULL_SCREEN, null, 4, null);
        }

        @Override // Ka.a
        public /* bridge */ /* synthetic */ G invoke() {
            a();
            return G.f62060a;
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/c0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class d implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f46364a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ RecommendFoodsDetailActivity f46365b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a implements Ka.l<Long, G> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ View f46366a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ d f46367b;

            public a(View view, d dVar) {
                this.f46366a = view;
                this.f46367b = dVar;
            }

            public final void a(Long l10) {
                this.f46366a.setOnClickListener(this.f46367b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l10) {
                a(l10);
                return G.f62060a;
            }
        }

        public d(View view, RecommendFoodsDetailActivity recommendFoodsDetailActivity) {
            this.f46364a = view;
            this.f46365b = recommendFoodsDetailActivity;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v10) {
            this.f46364a.setOnClickListener(null);
            Tb.c.y(s1.o(this.f46364a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new C4363b0(new a(this.f46364a, this)));
            String[] strArrV4 = this.f46365b.V4();
            if (strArrV4 != null) {
                RecommendFoodsDetailActivity recommendFoodsDetailActivity = this.f46365b;
                recommendFoodsDetailActivity.startActivity(DetailMapActivity.Companion.f(DetailMapActivity.INSTANCE, recommendFoodsDetailActivity, strArrV4, null, 4, null));
            }
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/c0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class e implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f46368a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ RecommendFoodsDetailActivity f46369b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a implements Ka.l<Long, G> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ View f46370a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ e f46371b;

            public a(View view, e eVar) {
                this.f46370a = view;
                this.f46371b = eVar;
            }

            public final void a(Long l10) {
                this.f46370a.setOnClickListener(this.f46371b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l10) {
                a(l10);
                return G.f62060a;
            }
        }

        public e(View view, RecommendFoodsDetailActivity recommendFoodsDetailActivity) {
            this.f46368a = view;
            this.f46369b = recommendFoodsDetailActivity;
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
        public void onClick(View v10) {
            this.f46368a.setOnClickListener(null);
            Tb.c.y(s1.o(this.f46368a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new C4363b0(new a(this.f46368a, this)));
            boolean isInPark = this.f46369b.X2().getStore().b().getIsInPark();
            LoginSession loginSession = this.f46369b.f3().getUserStore().b().getLoginSession();
            boolean zF = loginSession != null ? loginSession.f() : false;
            RecommendFoodsDetailActivity recommendFoodsDetailActivity = this.f46369b;
            recommendFoodsDetailActivity.Q4(recommendFoodsDetailActivity, zF, isInPark, 1000, R$string.label_error_mobile_order_within_park, recommendFoodsDetailActivity.new c());
        }
    }

    private final List<String> R4(RecommendFoodsPriceInfo priceInfo) {
        String string;
        ArrayList arrayList = new ArrayList();
        List<RecommendFoodsPrice> listKn = priceInfo.Kn();
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it = listKn.iterator();
        while (true) {
            string = null;
            if (!it.hasNext()) {
                break;
            }
            RecommendFoodsPrice recommendFoodsPrice = (RecommendFoodsPrice) it.next();
            String strUa = recommendFoodsPrice.ua();
            if (strUa != null && (!s.i0(strUa)) && recommendFoodsPrice.Fn() != null) {
                string = getString(R$string.label_recommend_foods_price_with_note, recommendFoodsPrice.ua(), recommendFoodsPrice.Fn());
            } else if (recommendFoodsPrice.Fn() != null) {
                string = getString(R$string.label_recommend_foods_price, recommendFoodsPrice.Fn());
            }
            if (string != null) {
                arrayList2.add(string);
            }
        }
        arrayList.addAll(arrayList2);
        RecommendFoodsPriceRange recommendFoodsPriceRangeLn = priceInfo.Ln();
        if (recommendFoodsPriceRangeLn != null) {
            if (recommendFoodsPriceRangeLn.Gn() != null && recommendFoodsPriceRangeLn.Fn() != null) {
                string = getString(R$string.label_recommend_foods_price_range_min_max, recommendFoodsPriceRangeLn.Gn(), recommendFoodsPriceRangeLn.Fn());
            } else if (recommendFoodsPriceRangeLn.Gn() != null) {
                string = getString(R$string.label_recommend_foods_price_range_min, recommendFoodsPriceRangeLn.Gn());
            } else if (recommendFoodsPriceRangeLn.Fn() != null) {
                string = getString(R$string.label_recommend_foods_price_range_max, recommendFoodsPriceRangeLn.Fn());
            }
            if (string != null) {
                arrayList.add(string);
            }
        }
        return arrayList;
    }

    private final String U4() {
        return (String) this.menuId.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String[] V4() {
        return (String[]) this.sortedSalesFacilityCodes.getValue();
    }

    private final n X4() {
        return (n) this.transitionType.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String a5(RecommendFoodsDetailActivity recommendFoodsDetailActivity) {
        return recommendFoodsDetailActivity.getIntent().getStringExtra("key_recommend_foods_info_menu_id");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G b5(RecommendFoodsDetailActivity recommendFoodsDetailActivity, RecommendFoodsInfo it) {
        List<String> listK;
        C4448t.f(it, "it");
        AbstractC5084v0 abstractC5084v0 = recommendFoodsDetailActivity.binding;
        AbstractC5084v0 abstractC5084v1 = null;
        if (abstractC5084v0 == null) {
            C4448t.w("binding");
            abstractC5084v0 = null;
        }
        ImageView image = abstractC5084v0.f54180z;
        C4448t.e(image, "image");
        K.i(image, it.Jn(), R$drawable.ic_item_eating_noimage_4_3, null, null, false, 28, null);
        AbstractC5084v0 abstractC5084v2 = recommendFoodsDetailActivity.binding;
        if (abstractC5084v2 == null) {
            C4448t.w("binding");
            abstractC5084v2 = null;
        }
        TextView nameText = abstractC5084v2.f54173D;
        C4448t.e(nameText, "nameText");
        f1.j(nameText, it.Kn());
        RecommendFoodsPriceInfo recommendFoodsPriceInfoLn = it.Ln();
        if (recommendFoodsPriceInfoLn == null || (listK = recommendFoodsDetailActivity.R4(recommendFoodsPriceInfoLn)) == null) {
            listK = C4423q.k();
        }
        List<String> list = listK;
        AbstractC5084v0 abstractC5084v3 = recommendFoodsDetailActivity.binding;
        if (abstractC5084v3 == null) {
            C4448t.w("binding");
            abstractC5084v3 = null;
        }
        TextView priceText = abstractC5084v3.f54175F;
        C4448t.e(priceText, "priceText");
        f1.j(priceText, C4423q.v0(list, "\n", null, null, 0, null, null, 62, null));
        AbstractC5084v0 abstractC5084v4 = recommendFoodsDetailActivity.binding;
        if (abstractC5084v4 == null) {
            C4448t.w("binding");
            abstractC5084v4 = null;
        }
        Button mapButton = abstractC5084v4.f54170A;
        C4448t.e(mapButton, "mapButton");
        mapButton.setOnClickListener(new d(mapButton, recommendFoodsDetailActivity));
        p283v8.d dVarT4 = recommendFoodsDetailActivity.T4();
        U3 u3S4 = recommendFoodsDetailActivity.S4();
        W<RecommendFoodsSalesFacility> wMn = it.Mn();
        ArrayList arrayList = new ArrayList(C4423q.v(wMn, 10));
        Iterator<RecommendFoodsSalesFacility> it2 = wMn.iterator();
        while (it2.hasNext()) {
            arrayList.add(it2.next().a4());
        }
        p283v8.d.c(dVarT4, new ActionCreate[]{u3S4.c(arrayList)}, null, null, 6, null);
        AbstractC5084v0 abstractC5084v5 = recommendFoodsDetailActivity.binding;
        if (abstractC5084v5 == null) {
            C4448t.w("binding");
            abstractC5084v5 = null;
        }
        Button mobileOrderButton = abstractC5084v5.f54172C;
        C4448t.e(mobileOrderButton, "mobileOrderButton");
        mobileOrderButton.setOnClickListener(new e(mobileOrderButton, recommendFoodsDetailActivity));
        AbstractC5084v0 abstractC5084v6 = recommendFoodsDetailActivity.binding;
        if (abstractC5084v6 == null) {
            C4448t.w("binding");
            abstractC5084v6 = null;
        }
        TextView detailText = abstractC5084v6.f54179y;
        C4448t.e(detailText, "detailText");
        f1.j(detailText, it.Gn());
        AbstractC5084v0 abstractC5084v7 = recommendFoodsDetailActivity.binding;
        if (abstractC5084v7 == null) {
            C4448t.w("binding");
        } else {
            abstractC5084v1 = abstractC5084v7;
        }
        TextView overviewText = abstractC5084v1.f54174E;
        C4448t.e(overviewText, "overviewText");
        f1.j(overviewText, it.Hn());
        if (it.Fn().length() > 0) {
            recommendFoodsDetailActivity.W2().Y("Food_Feature_", it.Fn());
        }
        C4877d.f51552a.k(recommendFoodsDetailActivity, EnumC4875b.EAT_RECOMMEND_FOODS_DETAIL);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G c5(RecommendFoodsDetailActivity recommendFoodsDetailActivity, A8.b it) {
        C4448t.f(it, "it");
        recommendFoodsDetailActivity.finish();
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G d5(RecommendFoodsDetailActivity recommendFoodsDetailActivity, boolean z10) {
        AbstractC5084v0 abstractC5084v0 = recommendFoodsDetailActivity.binding;
        if (abstractC5084v0 == null) {
            C4448t.w("binding");
            abstractC5084v0 = null;
        }
        Button mobileOrderButton = abstractC5084v0.f54172C;
        C4448t.e(mobileOrderButton, "mobileOrderButton");
        mobileOrderButton.setVisibility(z10 ? 0 : 8);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G e5(final RecommendFoodsDetailActivity recommendFoodsDetailActivity, final A8.a aVar) {
        r.g(recommendFoodsDetailActivity.Z4(), new Ka.a[]{recommendFoodsDetailActivity.Y4().C()}, null, null, 6, null);
        recommendFoodsDetailActivity.q();
        Ka.a aVar2 = new Ka.a() { // from class: ma.f
            @Override // Ka.a
            public final Object invoke() {
                return RecommendFoodsDetailActivity.f5(this.f47990a, aVar);
            }
        };
        Throwable error = aVar.getError();
        Ka.a aVar3 = new Ka.a() { // from class: ma.g
            @Override // Ka.a
            public final Object invoke() {
                return RecommendFoodsDetailActivity.g5();
            }
        };
        N n10 = N.DIALOG;
        String string = recommendFoodsDetailActivity.getString(R$string.label_dialog_title_error);
        C4448t.e(string, "getString(...)");
        M.s(recommendFoodsDetailActivity, error, aVar3, aVar2, n10, string, false, 64, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G f5(RecommendFoodsDetailActivity recommendFoodsDetailActivity, A8.a aVar) {
        r<User> rVarZ4 = recommendFoodsDetailActivity.Z4();
        Ka.a[] aVarArrA = aVar.a();
        r.g(rVarZ4, (Ka.a[]) Arrays.copyOf(aVarArrA, aVarArrA.length), null, null, 6, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G g5() {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h5(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G i5(final RecommendFoodsDetailActivity recommendFoodsDetailActivity, Boolean bool) {
        if (bool == null) {
            return G.f62060a;
        }
        r.g(recommendFoodsDetailActivity.Z4(), new Ka.a[]{recommendFoodsDetailActivity.Y4().E()}, null, null, 6, null);
        if (bool.booleanValue()) {
            InterfaceC4367d0.a.d(recommendFoodsDetailActivity, recommendFoodsDetailActivity, y0.APP_MOBILE_ORDER_STORE, null, null, n.c.f51690b, 12, null);
        } else {
            final Z zB = Z.INSTANCE.b(new Ka.l() { // from class: ma.d
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return RecommendFoodsDetailActivity.j5(this.f47987a, (Z.a) obj);
                }
            });
            zB.p(new Ka.l() { // from class: ma.e
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return RecommendFoodsDetailActivity.k5(this.f47988a, zB, (String) obj);
                }
            });
            W8.a.f12775a.b(new ShowDialogEvent(zB, "OlcBlurDialogFragment"));
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G j5(RecommendFoodsDetailActivity recommendFoodsDetailActivity, Z.a build) {
        C4448t.f(build, "$this$build");
        build.f(recommendFoodsDetailActivity.getString(R$string.label_mobile_order_has_not_visited_ticket_dialog_message));
        build.d(false);
        build.c(true);
        String string = recommendFoodsDetailActivity.getString(R$string.label_mobile_order_ticket_scan);
        C4448t.e(string, "getString(...)");
        build.a(string, Z.b.PRIMARY);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G k5(RecommendFoodsDetailActivity recommendFoodsDetailActivity, Z z10, String it) {
        C4448t.f(it, "it");
        L7.N parkType = recommendFoodsDetailActivity.X2().getStore().b().getParkType();
        if (parkType == null) {
            parkType = L7.N.TDL;
        }
        TicketQRScanActivity.Companion aVar = TicketQRScanActivity.INSTANCE;
        Context contextRequireContext = z10.requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        recommendFoodsDetailActivity.startActivityForResult(aVar.a(contextRequireContext, f.MOBILE_ORDER_PARK, parkType, n.e.f51692b), 1001);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l5(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean m5(A8.a aVar) {
        return Boolean.valueOf(aVar != null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean n5(Ka.l lVar, Object obj) {
        return (Boolean) lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String[] o5(RecommendFoodsDetailActivity recommendFoodsDetailActivity) {
        return recommendFoodsDetailActivity.getIntent().getStringArrayExtra("key_recommend_foods_info_sorted_sales_facility_codes");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n p5(RecommendFoodsDetailActivity recommendFoodsDetailActivity) {
        Object serializableExtra;
        Intent intent = recommendFoodsDetailActivity.getIntent();
        C4448t.e(intent, "getIntent(...)");
        if (Build.VERSION.SDK_INT >= 33) {
            serializableExtra = intent.getSerializableExtra("key_transition_type", n.class);
        } else {
            Object serializableExtra2 = intent.getSerializableExtra("key_transition_type");
            if (!(serializableExtra2 instanceof n)) {
                serializableExtra2 = null;
            }
            serializableExtra = (n) serializableExtra2;
        }
        return (n) serializableExtra;
    }

    public void Q4(Object obj, boolean z10, boolean z11, int i10, int i11, Ka.a<G> aVar) {
        InterfaceC4386o.b.a(this, obj, z10, z11, i10, i11, aVar);
    }

    public final U3 S4() {
        U3 u10 = this.actionCreator;
        if (u10 != null) {
            return u10;
        }
        C4448t.w("actionCreator");
        return null;
    }

    public final p283v8.d T4() {
        p283v8.d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C4448t.w("dispatcher");
        return null;
    }

    @Override // H8.p0
    public View U2() {
        AbstractC5084v0 abstractC5084v0 = this.binding;
        if (abstractC5084v0 == null) {
            C4448t.w("binding");
            abstractC5084v0 = null;
        }
        ConstraintLayout container = abstractC5084v0.f54178x;
        C4448t.e(container, "container");
        return container;
    }

    public final RecommendFoodsDetailScreenStore W4() {
        RecommendFoodsDetailScreenStore recommendFoodsDetailScreenStore = this.store;
        if (recommendFoodsDetailScreenStore != null) {
            return recommendFoodsDetailScreenStore;
        }
        C4448t.w("store");
        return null;
    }

    public final Q4 Y4() {
        Q4 q10 = this.userActionCreator;
        if (q10 != null) {
            return q10;
        }
        C4448t.w("userActionCreator");
        return null;
    }

    public final r<User> Z4() {
        r<User> rVar = this.userAsyncDispatcher;
        if (rVar != null) {
            return rVar;
        }
        C4448t.w("userAsyncDispatcher");
        return null;
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        n nVarX4 = X4();
        if (nVarX4 != null) {
            nVarX4.a(this);
        }
    }

    @Override // H8.p0, androidx.fragment.app.ActivityC2321u, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1000) {
            if (resultCode == -1) {
                if (X2().getStore().b().getIsInPark()) {
                    r.g(Z4(), new Ka.a[]{Q4.A(Y4(), null, 1, null)}, v.FULL_SCREEN, null, 4, null);
                    return;
                }
                Z.Companion companion = Z.INSTANCE;
                String string = getString(R$string.label_error_mobile_order_within_park);
                C4448t.e(string, "getString(...)");
                companion.d(string).L(getSupportFragmentManager(), "OlcBlurDialogFragment");
                return;
            }
            return;
        }
        if (requestCode == 1001) {
            if ((data != null ? data.getStringExtra("key_scanned_ticket_no") : null) != null) {
                InterfaceC4367d0.a.d(this, this, y0.APP_MOBILE_ORDER_STORE, null, null, n.c.f51690b, 12, null);
            }
        } else if (requestCode == 1040 && i0.INSTANCE.a(data) == i0.MOBILE_ORDER_ADDED) {
            setResult(resultCode, data);
            finish();
        }
    }

    @Override // H8.p0, androidx.fragment.app.ActivityC2321u, androidx.view.ComponentActivity, androidx.core.app.e, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        Z6.a.a(this);
        super.onCreate(savedInstanceState);
        AbstractC5084v0 abstractC5084v0 = (AbstractC5084v0) androidx.databinding.f.g(this, R$layout.activity_recommend_foods_detail);
        this.binding = abstractC5084v0;
        if (abstractC5084v0 == null) {
            C4448t.w("binding");
            abstractC5084v0 = null;
        }
        ImageView closeButton = abstractC5084v0.f54177w;
        C4448t.e(closeButton, "closeButton");
        closeButton.setOnClickListener(new b(closeButton, this));
        A0.z(W4().E(), this, new Ka.l() { // from class: ma.m
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return RecommendFoodsDetailActivity.b5(this.f47996a, (RecommendFoodsInfo) obj);
            }
        });
        A0.z(W4().a(), this, new Ka.l() { // from class: ma.n
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return RecommendFoodsDetailActivity.c5(this.f47997a, (b) obj);
            }
        });
        p283v8.d.c(T4(), new ActionCreate[]{S4().d(U4())}, null, null, 6, null);
        A0.z(W4().D(), this, new Ka.l() { // from class: ma.o
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return RecommendFoodsDetailActivity.d5(this.f47998a, ((Boolean) obj).booleanValue());
            }
        });
        n nVarX4 = X4();
        if (nVarX4 != null) {
            nVarX4.c(this);
        }
    }

    @Override // H8.p0, androidx.appcompat.app.c, androidx.fragment.app.ActivityC2321u, android.app.Activity
    protected void onStart() {
        super.onStart();
        ic.b bVar = new ic.b();
        this.subscriptions = bVar;
        Tb.c<R> cVarF = f3().getUserStore().f1227m.f(new E0());
        final Ka.l lVar = new Ka.l() { // from class: ma.a
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return RecommendFoodsDetailActivity.i5(this.f47984a, (Boolean) obj);
            }
        };
        h hVarV = cVarF.v(new Xb.b() { // from class: ma.h
            @Override // Xb.b
            public final void a(Object obj) {
                RecommendFoodsDetailActivity.l5(lVar, obj);
            }
        });
        C4448t.e(hVarV, "subscribe(...)");
        dc.b.a(bVar, hVarV);
        ic.b bVar2 = this.subscriptions;
        if (bVar2 == null) {
            C4448t.w("subscriptions");
            bVar2 = null;
        }
        hc.a<A8.a<User>> aVar = f3().getUserStore().f1221g;
        final Ka.l lVar2 = new Ka.l() { // from class: ma.i
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return RecommendFoodsDetailActivity.m5((A8.a) obj);
            }
        };
        Tb.c<R> cVarF2 = aVar.k(new Xb.d() { // from class: ma.j
            @Override // Xb.d
            public final Object a(Object obj) {
                return RecommendFoodsDetailActivity.n5(lVar2, obj);
            }
        }).f(new E0());
        final Ka.l lVar3 = new Ka.l() { // from class: ma.k
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return RecommendFoodsDetailActivity.e5(this.f47994a, (A8.a) obj);
            }
        };
        h hVarV2 = cVarF2.v(new Xb.b() { // from class: ma.l
            @Override // Xb.b
            public final void a(Object obj) {
                RecommendFoodsDetailActivity.h5(lVar3, obj);
            }
        });
        C4448t.e(hVarV2, "subscribe(...)");
        dc.b.a(bVar2, hVarV2);
    }

    @Override // androidx.appcompat.app.c, androidx.fragment.app.ActivityC2321u, android.app.Activity
    protected void onStop() {
        super.onStop();
        ic.b bVar = this.subscriptions;
        if (bVar == null) {
            C4448t.w("subscriptions");
            bVar = null;
        }
        bVar.d();
    }
}
