package jp.tokyodisneyresort.portalapp.ui.main.buy;

import G7.I;
import Ka.l;
import Ka.p;
import O7.n0;
import O7.o0;
import U7.q1;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.u;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.ui.main.buy.RecommendGoodsCardListView;
import jp.tokyodisneyresort.portalapp.utils.Z;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p079za.G;
import x7.F2;

/* JADX INFO: compiled from: RecommendGoodsCardListView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 %2\u00020\u0001:\u0001&B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R4\u0010$\u001a\u0014\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\f0\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u0006'"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/buy/RecommendGoodsCardListView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "LG7/I;", "recommendGoodsInformation", "Lza/G;", "setListData", "(LG7/I;)V", "Lx7/F2;", "y", "Lx7/F2;", "binding", "Ljp/tokyodisneyresort/portalapp/ui/main/buy/c;", "z", "Ljp/tokyodisneyresort/portalapp/ui/main/buy/c;", "recommendGoodsCardListAdapter", "Landroidx/recyclerview/widget/u;", "A", "Landroidx/recyclerview/widget/u;", "pagerSnapHelper", "Lkotlin/Function2;", "LO7/o0;", "LO7/n0;", "B", "LKa/p;", "getOnClickRecommendGoodsListener", "()LKa/p;", "setOnClickRecommendGoodsListener", "(LKa/p;)V", "onClickRecommendGoodsListener", "C", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class RecommendGoodsCardListView extends ConstraintLayout {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final u pagerSnapHelper;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private p<? super o0, ? super n0, G> onClickRecommendGoodsListener;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private final F2 binding;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private final c recommendGoodsCardListAdapter;

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ RecommendGoodsCardListView b;
        final /* synthetic */ o0 c;
        final /* synthetic */ I d;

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

        public b(View view, RecommendGoodsCardListView recommendGoodsCardListView, o0 o0Var, I i) {
            this.a = view;
            this.b = recommendGoodsCardListView;
            this.c = o0Var;
            this.d = i;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            this.a.setOnClickListener(null);
            Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new Z(new a(this.a, this)));
            this.b.getOnClickRecommendGoodsListener().invoke(this.c, this.d.a());
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RecommendGoodsCardListView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        C1346t.f(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G H(o0 o0Var, n0 n0Var) {
        C1346t.f(o0Var, "<unused var>");
        C1346t.f(n0Var, "<unused var>");
        return G.a;
    }

    public final p<o0, n0, G> getOnClickRecommendGoodsListener() {
        return this.onClickRecommendGoodsListener;
    }

    public final void setListData(I recommendGoodsInformation) {
        C1346t.f(recommendGoodsInformation, "recommendGoodsInformation");
        if (recommendGoodsInformation.b().size() != 1) {
            this.recommendGoodsCardListAdapter.s(recommendGoodsInformation);
            this.recommendGoodsCardListAdapter.r(this.onClickRecommendGoodsListener);
            RecyclerView recommendGoodsList = this.binding.y;
            C1346t.e(recommendGoodsList, "recommendGoodsList");
            recommendGoodsList.setVisibility(0);
            ConstraintLayout recommendGoods = this.binding.x;
            C1346t.e(recommendGoods, "recommendGoods");
            recommendGoods.setVisibility(8);
            return;
        }
        o0 o0Var = (o0) recommendGoodsInformation.b().get(0);
        this.binding.x.setData(o0Var);
        ConstraintLayout recommendGoods2 = this.binding.x;
        C1346t.e(recommendGoods2, "recommendGoods");
        recommendGoods2.setOnClickListener(new b(recommendGoods2, this, o0Var, recommendGoodsInformation));
        ConstraintLayout recommendGoods3 = this.binding.x;
        C1346t.e(recommendGoods3, "recommendGoods");
        recommendGoods3.setVisibility(0);
        RecyclerView recommendGoodsList2 = this.binding.y;
        C1346t.e(recommendGoodsList2, "recommendGoodsList");
        recommendGoodsList2.setVisibility(8);
    }

    public final void setOnClickRecommendGoodsListener(p<? super o0, ? super n0, G> pVar) {
        C1346t.f(pVar, "<set-?>");
        this.onClickRecommendGoodsListener = pVar;
    }

    public /* synthetic */ RecommendGoodsCardListView(Context context, AttributeSet attributeSet, int i, int i2, C1338k c1338k) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public RecommendGoodsCardListView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C1346t.f(context, "context");
        F2 f2D = F2.D(LayoutInflater.from(context), this, true);
        C1346t.e(f2D, "inflate(...)");
        this.binding = f2D;
        c cVar = new c();
        this.recommendGoodsCardListAdapter = cVar;
        u uVar = new u();
        this.pagerSnapHelper = uVar;
        this.onClickRecommendGoodsListener = new p() { // from class: p9.N
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return RecommendGoodsCardListView.H((o0) obj, (n0) obj2);
            }
        };
        RecyclerView recyclerView = f2D.y;
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context);
        linearLayoutManager.K2(0);
        recyclerView.setLayoutManager(linearLayoutManager);
        f2D.y.setAdapter(cVar);
        uVar.b(f2D.y);
        f2D.w.d(f2D.y);
    }
}
