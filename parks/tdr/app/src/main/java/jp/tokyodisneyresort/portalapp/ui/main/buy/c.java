package jp.tokyodisneyresort.portalapp.ui.main.buy;

import G7.I;
import Ka.l;
import Ka.p;
import L8.AbstractC0360a;
import O7.n0;
import O7.o0;
import U7.q1;
import android.view.View;
import android.view.ViewGroup;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.ui.main.buy.c;
import jp.tokyodisneyresort.portalapp.utils.Z;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p079za.G;
import x7.D2;

/* JADX INFO: compiled from: RecommendGoodsCardListAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u00012\u00020\u0003:\u0001\u0015B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u000f\u001a\u00020\u000e2\n\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\r\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R*\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00138\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR4\u0010%\u001a\u0014\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u000e0\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$¨\u0006&"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/buy/c;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Ljp/tokyodisneyresort/portalapp/ui/main/buy/c$a;", "Ljp/tokyodisneyresort/portalapp/ui/main/buy/b;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "o", "(Landroid/view/ViewGroup;I)Ljp/tokyodisneyresort/portalapp/ui/main/buy/c$a;", "holder", "position", "Lza/G;", "m", "(Ljp/tokyodisneyresort/portalapp/ui/main/buy/c$a;I)V", "getItemCount", "()I", "LG7/I;", "value", "a", "LG7/I;", "l", "()LG7/I;", "s", "(LG7/I;)V", "recommendGoodsInformation", "Lkotlin/Function2;", "LO7/o0;", "LO7/n0;", "b", "LKa/p;", "k", "()LKa/p;", "r", "(LKa/p;)V", "onClickRecommendGoodsListener", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class c extends RecyclerView.h<a> implements jp.tokyodisneyresort.portalapp.ui.main.buy.b {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private I recommendGoodsInformation = new I((List) null, (n0) null, 3, (C1338k) null);

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private p<? super o0, ? super n0, G> onClickRecommendGoodsListener = new p() { // from class: p9.L
        @Override // Ka.p
        public final Object invoke(Object obj, Object obj2) {
            return c.n((o0) obj, (n0) obj2);
        }
    };

    /* JADX INFO: compiled from: RecommendGoodsCardListAdapter.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/buy/c$a;", "LL8/a;", "Lx7/D2;", "Landroid/view/ViewGroup;", "parent", "<init>", "(Ljp/tokyodisneyresort/portalapp/ui/main/buy/c;Landroid/view/ViewGroup;)V", "LO7/o0;", "recommendGoodsInfo", "Lza/G;", "h", "(LO7/o0;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public final class a extends AbstractC0360a<D2> {
        final /* synthetic */ c b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(c cVar, ViewGroup parent) {
            super(parent, R.layout.custom_recommend_goods_card);
            C1346t.f(parent, "parent");
            this.b = cVar;
            cVar.q(f());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final G i(c cVar, a aVar, o0 o0Var, D2 bind) {
            C1346t.f(bind, "$this$bind");
            cVar.p(aVar.f(), o0Var);
            return G.a;
        }

        public final void h(final o0 recommendGoodsInfo) {
            C1346t.f(recommendGoodsInfo, "recommendGoodsInfo");
            final c cVar = this.b;
            e(new l() { // from class: p9.M
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return c.a.i(cVar, this, recommendGoodsInfo, (D2) obj);
                }
            });
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ c b;
        final /* synthetic */ a c;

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

        public b(View view, c cVar, a aVar) {
            this.a = view;
            this.b = cVar;
            this.c = aVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            this.a.setOnClickListener(null);
            Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new Z(new a(this.a, this)));
            this.b.k().invoke(this.b.getRecommendGoodsInformation().b().get(this.c.getAdapterPosition()), this.b.getRecommendGoodsInformation().a());
        }
    }

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.main.buy.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class C0122c<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return Ba.a.d(Long.valueOf(((o0) t).e()), Long.valueOf(((o0) t2).e()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G n(o0 o0Var, n0 n0Var) {
        C1346t.f(o0Var, "<unused var>");
        C1346t.f(n0Var, "<unused var>");
        return G.a;
    }

    public int getItemCount() {
        return this.recommendGoodsInformation.b().size();
    }

    public final p<o0, n0, G> k() {
        return this.onClickRecommendGoodsListener;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final I getRecommendGoodsInformation() {
        return this.recommendGoodsInformation;
    }

    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(a holder, int position) {
        C1346t.f(holder, "holder");
        holder.h((o0) this.recommendGoodsInformation.b().get(position));
    }

    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(ViewGroup parent, int viewType) {
        C1346t.f(parent, "parent");
        a aVar = new a(this, parent);
        CardView card = aVar.f().w;
        C1346t.e(card, "card");
        card.setOnClickListener(new b(card, this, aVar));
        return aVar;
    }

    public void p(D2 d2, o0 o0Var) {
        jp.tokyodisneyresort.portalapp.ui.main.buy.b.a.a(this, d2, o0Var);
    }

    public void q(D2 d2) {
        jp.tokyodisneyresort.portalapp.ui.main.buy.b.a.b(this, d2);
    }

    public final void r(p<? super o0, ? super n0, G> pVar) {
        C1346t.f(pVar, "<set-?>");
        this.onClickRecommendGoodsListener = pVar;
    }

    public final void s(I value) {
        C1346t.f(value, "value");
        if (C1346t.a(this.recommendGoodsInformation, value)) {
            return;
        }
        this.recommendGoodsInformation = value;
        value.c(C1321q.T0(value.b(), new C0122c()));
        notifyDataSetChanged();
    }
}
