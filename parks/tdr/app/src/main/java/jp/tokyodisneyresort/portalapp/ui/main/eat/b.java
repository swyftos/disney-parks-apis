package jp.tokyodisneyresort.portalapp.ui.main.eat;

import Ka.l;
import L8.AbstractC0360a;
import Tb.c;
import U7.q1;
import android.view.View;
import android.view.ViewGroup;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.data.RecommendFoodsInfo;
import jp.tokyodisneyresort.portalapp.ui.main.eat.b;
import jp.tokyodisneyresort.portalapp.utils.Z;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;
import p079za.G;
import x7.z2;

/* JADX INFO: compiled from: RecommendFoodsCardListAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u00012\u00020\u0003:\u0001\u0016B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u000f\u001a\u00020\u000e2\n\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\r\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R6\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00138\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR.\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u000e0\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u0006%"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/eat/b;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Ljp/tokyodisneyresort/portalapp/ui/main/eat/b$a;", "Ljp/tokyodisneyresort/portalapp/ui/main/eat/a;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "o", "(Landroid/view/ViewGroup;I)Ljp/tokyodisneyresort/portalapp/ui/main/eat/b$a;", "holder", "position", "Lza/G;", "m", "(Ljp/tokyodisneyresort/portalapp/ui/main/eat/b$a;I)V", "getItemCount", "()I", "", "Ljp/tokyodisneyresort/portalapp/domain/data/RecommendFoodsInfo;", "value", "a", "Ljava/util/List;", "l", "()Ljava/util/List;", "s", "(Ljava/util/List;)V", "recommendFoodsInfoList", "Lkotlin/Function1;", "b", "LKa/l;", "k", "()LKa/l;", "r", "(LKa/l;)V", "onClickRecommendFoodsListener", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class b extends RecyclerView.h<a> implements jp.tokyodisneyresort.portalapp.ui.main.eat.a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private List<? extends RecommendFoodsInfo> recommendFoodsInfoList = C1321q.k();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private l<? super RecommendFoodsInfo, G> onClickRecommendFoodsListener = new l() { // from class: q9.K
        @Override // Ka.l
        public final Object invoke(Object obj) {
            return b.n((RecommendFoodsInfo) obj);
        }
    };

    /* JADX INFO: compiled from: RecommendFoodsCardListAdapter.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/eat/b$a;", "LL8/a;", "Lx7/z2;", "Landroid/view/ViewGroup;", "parent", "<init>", "(Ljp/tokyodisneyresort/portalapp/ui/main/eat/b;Landroid/view/ViewGroup;)V", "Ljp/tokyodisneyresort/portalapp/domain/data/RecommendFoodsInfo;", "recommendFoodsInfo", "Lza/G;", "h", "(Ljp/tokyodisneyresort/portalapp/domain/data/RecommendFoodsInfo;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public final class a extends AbstractC0360a<z2> {
        final /* synthetic */ b b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(b bVar, ViewGroup parent) {
            super(parent, R.layout.custom_recommend_foods_card);
            C1346t.f(parent, "parent");
            this.b = bVar;
            bVar.q(f());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final G i(b bVar, a aVar, RecommendFoodsInfo recommendFoodsInfo, z2 bind) {
            C1346t.f(bind, "$this$bind");
            bVar.p(aVar.f(), recommendFoodsInfo);
            return G.a;
        }

        public final void h(final RecommendFoodsInfo recommendFoodsInfo) {
            C1346t.f(recommendFoodsInfo, "recommendFoodsInfo");
            final b bVar = this.b;
            e(new l() { // from class: q9.L
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return b.a.i(bVar, this, recommendFoodsInfo, (z2) obj);
                }
            });
        }
    }

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.main.eat.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class ViewOnClickListenerC0125b implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ b b;
        final /* synthetic */ a c;

        /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.main.eat.b$b$a */
        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a implements l<Long, G> {
            final /* synthetic */ View a;
            final /* synthetic */ ViewOnClickListenerC0125b b;

            public a(View view, ViewOnClickListenerC0125b viewOnClickListenerC0125b) {
                this.a = view;
                this.b = viewOnClickListenerC0125b;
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

        public ViewOnClickListenerC0125b(View view, b bVar, a aVar) {
            this.a = view;
            this.b = bVar;
            this.c = aVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            this.a.setOnClickListener(null);
            c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new Z(new a(this.a, this)));
            this.b.k().invoke(this.b.l().get(this.c.getAdapterPosition()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G n(RecommendFoodsInfo recommendFoodsInfo) {
        C1346t.f(recommendFoodsInfo, "<unused var>");
        return G.a;
    }

    public int getItemCount() {
        return this.recommendFoodsInfoList.size();
    }

    public final l<RecommendFoodsInfo, G> k() {
        return this.onClickRecommendFoodsListener;
    }

    public final List<RecommendFoodsInfo> l() {
        return this.recommendFoodsInfoList;
    }

    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(a holder, int position) {
        C1346t.f(holder, "holder");
        holder.h(this.recommendFoodsInfoList.get(position));
    }

    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(ViewGroup parent, int viewType) {
        C1346t.f(parent, "parent");
        a aVar = new a(this, parent);
        CardView card = aVar.f().w;
        C1346t.e(card, "card");
        card.setOnClickListener(new ViewOnClickListenerC0125b(card, this, aVar));
        return aVar;
    }

    public void p(z2 z2Var, RecommendFoodsInfo recommendFoodsInfo) {
        jp.tokyodisneyresort.portalapp.ui.main.eat.a.C0124a.a(this, z2Var, recommendFoodsInfo);
    }

    public void q(z2 z2Var) {
        jp.tokyodisneyresort.portalapp.ui.main.eat.a.C0124a.b(this, z2Var);
    }

    public final void r(l<? super RecommendFoodsInfo, G> lVar) {
        C1346t.f(lVar, "<set-?>");
        this.onClickRecommendFoodsListener = lVar;
    }

    public final void s(List<? extends RecommendFoodsInfo> value) {
        C1346t.f(value, "value");
        if (C1346t.a(this.recommendFoodsInfoList, value)) {
            return;
        }
        this.recommendFoodsInfoList = value;
        notifyDataSetChanged();
    }
}
