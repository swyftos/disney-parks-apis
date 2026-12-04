package jp.tokyodisneyresort.portalapp.ui.main.my;

import L8.AbstractC0360a;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.data.Spotlight;
import jp.tokyodisneyresort.portalapp.domain.data.SpotlightBanner;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: SpotLightListAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 $2\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0002\u001d\u0015B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J#\u0010\t\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ#\u0010\u000e\u001a\u00020\r2\n\u0010\u000b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0010\u0010\u0011R6\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR.\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\r0\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"¨\u0006%"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/my/n4;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Ljp/tokyodisneyresort/portalapp/ui/main/my/n4$b;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "o", "(Landroid/view/ViewGroup;I)Ljp/tokyodisneyresort/portalapp/ui/main/my/n4$b;", "holder", "position", "Lza/G;", "m", "(Ljp/tokyodisneyresort/portalapp/ui/main/my/n4$b;I)V", "getItemCount", "()I", "", "Ljp/tokyodisneyresort/portalapp/domain/data/Spotlight;", "value", "a", "Ljava/util/List;", "k", "()Ljava/util/List;", "p", "(Ljava/util/List;)V", "itemList", "Lkotlin/Function1;", "b", "LKa/l;", "l", "()LKa/l;", "q", "(LKa/l;)V", "onClickSpotLightListener", "c", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class n4 extends RecyclerView.h<b> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private List<? extends Spotlight> itemList = C1321q.k();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private Ka.l<? super Spotlight, p079za.G> onClickSpotLightListener = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.m4
        @Override // Ka.l
        public final Object invoke(Object obj) {
            return n4.n((Spotlight) obj);
        }
    };

    /* JADX INFO: compiled from: SpotLightListAdapter.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/my/n4$b;", "LL8/a;", "Lx7/r3;", "Landroid/view/ViewGroup;", "parent", "<init>", "(Ljp/tokyodisneyresort/portalapp/ui/main/my/n4;Landroid/view/ViewGroup;)V", "Ljp/tokyodisneyresort/portalapp/domain/data/Spotlight;", "item", "Lza/G;", "h", "(Ljp/tokyodisneyresort/portalapp/domain/data/Spotlight;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public final class b extends AbstractC0360a<x7.r3> {
        final /* synthetic */ n4 b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(n4 n4Var, ViewGroup parent) {
            super(parent, R.layout.custom_spotlight_item);
            C1346t.f(parent, "parent");
            this.b = n4Var;
            ConstraintLayout container = f().x;
            C1346t.e(container, "container");
            U7.q1.s(container, 85.1f);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final p079za.G i(b bVar, Spotlight spotlight, x7.r3 bind) {
            String strAn;
            C1346t.f(bind, "$this$bind");
            ImageView image = bVar.f().z;
            C1346t.e(image, "image");
            SpotlightBanner spotlightBannerAn = spotlight.an();
            U7.J.i(image, spotlightBannerAn != null ? spotlightBannerAn.Zm() : null, R.drawable.spotlight_noimage_16_9, null, null, false, 28, null);
            TextView textView = bVar.f().y;
            SpotlightBanner spotlightBannerAn2 = spotlight.an();
            if (spotlightBannerAn2 == null || (strAn = spotlightBannerAn2.an()) == null) {
                strAn = "";
            }
            textView.setText(strAn);
            return p079za.G.a;
        }

        public final void h(final Spotlight item) {
            C1346t.f(item, "item");
            e(new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.o4
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return n4.b.i(this.a, item, (x7.r3) obj);
                }
            });
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class c implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ n4 b;
        final /* synthetic */ b c;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a implements Ka.l<Long, p079za.G> {
            final /* synthetic */ View a;
            final /* synthetic */ c b;

            public a(View view, c cVar) {
                this.a = view;
                this.b = cVar;
            }

            public final void a(Long l) {
                this.a.setOnClickListener(this.b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ p079za.G invoke(Long l) {
                a(l);
                return p079za.G.a;
            }
        }

        public c(View view, n4 n4Var, b bVar) {
            this.a = view;
            this.b = n4Var;
            this.c = bVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            this.a.setOnClickListener(null);
            Tb.c.y(U7.q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new jp.tokyodisneyresort.portalapp.utils.Z(new a(this.a, this)));
            this.b.l().invoke(this.b.k().get(this.c.getAdapterPosition()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G n(Spotlight it) {
        C1346t.f(it, "it");
        return p079za.G.a;
    }

    public int getItemCount() {
        return this.itemList.size();
    }

    public final List<Spotlight> k() {
        return this.itemList;
    }

    public final Ka.l<Spotlight, p079za.G> l() {
        return this.onClickSpotLightListener;
    }

    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(b holder, int position) {
        C1346t.f(holder, "holder");
        holder.h(this.itemList.get(position));
    }

    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(ViewGroup parent, int viewType) {
        C1346t.f(parent, "parent");
        b bVar = new b(this, parent);
        CardView card = bVar.f().w;
        C1346t.e(card, "card");
        card.setOnClickListener(new c(card, this, bVar));
        return bVar;
    }

    public final void p(List<? extends Spotlight> value) {
        C1346t.f(value, "value");
        if (C1346t.a(this.itemList, value)) {
            return;
        }
        this.itemList = value;
        notifyDataSetChanged();
    }

    public final void q(Ka.l<? super Spotlight, p079za.G> lVar) {
        C1346t.f(lVar, "<set-?>");
        this.onClickSpotLightListener = lVar;
    }
}
