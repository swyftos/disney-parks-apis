package jp.tokyodisneyresort.portalapp.ui.main.eat;

import Ka.l;
import Tb.c;
import U7.q1;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.u;
import java.util.List;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.domain.data.RecommendFoodsInfo;
import jp.tokyodisneyresort.portalapp.ui.main.eat.RecommendFoodsCardListView;
import jp.tokyodisneyresort.portalapp.utils.Z;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p079za.G;
import ru.tinkoff.scrollingpagerindicator.ScrollingPagerIndicator;
import x7.B2;

/* JADX INFO: compiled from: RecommendFoodsCardListView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 $2\u00020\u0001:\u0001%B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\u000e\u001a\u00020\r2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001b\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR.\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\r0\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"¨\u0006&"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/eat/RecommendFoodsCardListView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "Ljp/tokyodisneyresort/portalapp/domain/data/RecommendFoodsInfo;", "recommendFoodsInfoList", "Lza/G;", "setListData", "(Ljava/util/List;)V", "Lx7/B2;", "y", "Lx7/B2;", "binding", "Ljp/tokyodisneyresort/portalapp/ui/main/eat/b;", "z", "Ljp/tokyodisneyresort/portalapp/ui/main/eat/b;", "recommendFoodsCardListAdapter", "Landroidx/recyclerview/widget/u;", "A", "Landroidx/recyclerview/widget/u;", "pagerSnapHelper", "Lkotlin/Function1;", "B", "LKa/l;", "getOnClickRecommendFoodsListener", "()LKa/l;", "setOnClickRecommendFoodsListener", "(LKa/l;)V", "onClickRecommendFoodsListener", "C", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class RecommendFoodsCardListView extends ConstraintLayout {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final u pagerSnapHelper;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private l<? super RecommendFoodsInfo, G> onClickRecommendFoodsListener;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private final B2 binding;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private final jp.tokyodisneyresort.portalapp.ui.main.eat.b recommendFoodsCardListAdapter;

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ RecommendFoodsCardListView b;
        final /* synthetic */ RecommendFoodsInfo c;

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

        public b(View view, RecommendFoodsCardListView recommendFoodsCardListView, RecommendFoodsInfo recommendFoodsInfo) {
            this.a = view;
            this.b = recommendFoodsCardListView;
            this.c = recommendFoodsInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            this.a.setOnClickListener(null);
            c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new Z(new a(this.a, this)));
            this.b.getOnClickRecommendFoodsListener().invoke(this.c);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RecommendFoodsCardListView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        C1346t.f(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G H(RecommendFoodsInfo recommendFoodsInfo) {
        C1346t.f(recommendFoodsInfo, "<unused var>");
        return G.a;
    }

    public final l<RecommendFoodsInfo, G> getOnClickRecommendFoodsListener() {
        return this.onClickRecommendFoodsListener;
    }

    public final void setListData(List<? extends RecommendFoodsInfo> recommendFoodsInfoList) {
        C1346t.f(recommendFoodsInfoList, "recommendFoodsInfoList");
        this.binding.y.C1(0);
        if (recommendFoodsInfoList.size() != 1) {
            this.recommendFoodsCardListAdapter.s(recommendFoodsInfoList);
            this.recommendFoodsCardListAdapter.r(this.onClickRecommendFoodsListener);
            RecyclerView recommendFoodsList = this.binding.y;
            C1346t.e(recommendFoodsList, "recommendFoodsList");
            recommendFoodsList.setVisibility(0);
            ConstraintLayout recommendFoods = this.binding.x;
            C1346t.e(recommendFoods, "recommendFoods");
            recommendFoods.setVisibility(8);
            ScrollingPagerIndicator indicator = this.binding.w;
            C1346t.e(indicator, "indicator");
            indicator.setVisibility(0);
            return;
        }
        RecommendFoodsInfo recommendFoodsInfo = recommendFoodsInfoList.get(0);
        this.binding.x.setData(recommendFoodsInfo);
        ConstraintLayout recommendFoods2 = this.binding.x;
        C1346t.e(recommendFoods2, "recommendFoods");
        recommendFoods2.setOnClickListener(new b(recommendFoods2, this, recommendFoodsInfo));
        ConstraintLayout recommendFoods3 = this.binding.x;
        C1346t.e(recommendFoods3, "recommendFoods");
        recommendFoods3.setVisibility(0);
        RecyclerView recommendFoodsList2 = this.binding.y;
        C1346t.e(recommendFoodsList2, "recommendFoodsList");
        recommendFoodsList2.setVisibility(8);
        ScrollingPagerIndicator indicator2 = this.binding.w;
        C1346t.e(indicator2, "indicator");
        indicator2.setVisibility(8);
    }

    public final void setOnClickRecommendFoodsListener(l<? super RecommendFoodsInfo, G> lVar) {
        C1346t.f(lVar, "<set-?>");
        this.onClickRecommendFoodsListener = lVar;
    }

    public /* synthetic */ RecommendFoodsCardListView(Context context, AttributeSet attributeSet, int i, int i2, C1338k c1338k) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public RecommendFoodsCardListView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C1346t.f(context, "context");
        B2 b2D = B2.D(LayoutInflater.from(context), this, true);
        C1346t.e(b2D, "inflate(...)");
        this.binding = b2D;
        jp.tokyodisneyresort.portalapp.ui.main.eat.b bVar = new jp.tokyodisneyresort.portalapp.ui.main.eat.b();
        this.recommendFoodsCardListAdapter = bVar;
        u uVar = new u();
        this.pagerSnapHelper = uVar;
        this.onClickRecommendFoodsListener = new l() { // from class: q9.M
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return RecommendFoodsCardListView.H((RecommendFoodsInfo) obj);
            }
        };
        RecyclerView recyclerView = b2D.y;
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context);
        linearLayoutManager.K2(0);
        recyclerView.setLayoutManager(linearLayoutManager);
        b2D.y.setAdapter(bVar);
        uVar.b(b2D.y);
        b2D.w.d(b2D.y);
    }
}
