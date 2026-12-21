package jp.tokyodisneyresort.portalapp.ui.main.my;

import K8.AbstractC0970a;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R$drawable;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.domain.data.Spotlight;
import jp.tokyodisneyresort.portalapp.domain.data.SpotlightBanner;
import jp.tokyodisneyresort.portalapp.utils.C4363b0;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p256t7.AbstractC5034p3;

/* JADX INFO: compiled from: SpotLightListAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 $2\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0002\u001d\u0015B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J#\u0010\t\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ#\u0010\u000e\u001a\u00020\r2\n\u0010\u000b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0010\u0010\u0011R6\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR.\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\r0\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"¨\u0006%"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/my/n4;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Ljp/tokyodisneyresort/portalapp/ui/main/my/n4$b;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "o", "(Landroid/view/ViewGroup;I)Ljp/tokyodisneyresort/portalapp/ui/main/my/n4$b;", "holder", "position", "Lza/G;", "m", "(Ljp/tokyodisneyresort/portalapp/ui/main/my/n4$b;I)V", "getItemCount", "()I", "", "Ljp/tokyodisneyresort/portalapp/domain/data/Spotlight;", "value", "a", "Ljava/util/List;", "k", "()Ljava/util/List;", "p", "(Ljava/util/List;)V", "itemList", "Lkotlin/Function1;", "b", "LKa/l;", "l", "()LKa/l;", "q", "(LKa/l;)V", "onClickSpotLightListener", "c", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class n4 extends RecyclerView.h<b> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private List<? extends Spotlight> itemList = C4423q.k();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private Ka.l<? super Spotlight, p337za.G> onClickSpotLightListener = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.m4
        @Override // Ka.l
        public final Object invoke(Object obj) {
            return n4.n((Spotlight) obj);
        }
    };

    /* JADX INFO: compiled from: SpotLightListAdapter.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/my/n4$b;", "LK8/a;", "Lt7/p3;", "Landroid/view/ViewGroup;", "parent", "<init>", "(Ljp/tokyodisneyresort/portalapp/ui/main/my/n4;Landroid/view/ViewGroup;)V", "Ljp/tokyodisneyresort/portalapp/domain/data/Spotlight;", "item", "Lza/G;", "h", "(Ljp/tokyodisneyresort/portalapp/domain/data/Spotlight;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class b extends AbstractC0970a<AbstractC5034p3> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ n4 f45147b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(n4 n4Var, ViewGroup parent) {
            super(parent, R$layout.custom_spotlight_item);
            C4448t.f(parent, "parent");
            this.f45147b = n4Var;
            ConstraintLayout container = f().f53890x;
            C4448t.e(container, "container");
            p311xa.s1.s(container, 85.1f);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final p337za.G i(b bVar, Spotlight spotlight, AbstractC5034p3 bind) {
            String strGn;
            C4448t.f(bind, "$this$bind");
            ImageView image = bVar.f().f53892z;
            C4448t.e(image, "image");
            SpotlightBanner spotlightBannerGn = spotlight.Gn();
            p311xa.K.i(image, spotlightBannerGn != null ? spotlightBannerGn.Fn() : null, R$drawable.spotlight_noimage_16_9, null, null, false, 28, null);
            TextView textView = bVar.f().f53891y;
            SpotlightBanner spotlightBannerGn2 = spotlight.Gn();
            if (spotlightBannerGn2 == null || (strGn = spotlightBannerGn2.Gn()) == null) {
                strGn = "";
            }
            textView.setText(strGn);
            return p337za.G.f62060a;
        }

        public final void h(final Spotlight item) {
            C4448t.f(item, "item");
            e(new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.o4
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return n4.b.i(this.f45161a, item, (AbstractC5034p3) obj);
                }
            });
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/c0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f45148a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ n4 f45149b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ b f45150c;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a implements Ka.l<Long, p337za.G> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ View f45151a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ c f45152b;

            public a(View view, c cVar) {
                this.f45151a = view;
                this.f45152b = cVar;
            }

            public final void a(Long l10) {
                this.f45151a.setOnClickListener(this.f45152b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ p337za.G invoke(Long l10) {
                a(l10);
                return p337za.G.f62060a;
            }
        }

        public c(View view, n4 n4Var, b bVar) {
            this.f45148a = view;
            this.f45149b = n4Var;
            this.f45150c = bVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v10) {
            this.f45148a.setOnClickListener(null);
            Tb.c.y(p311xa.s1.o(this.f45148a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new C4363b0(new a(this.f45148a, this)));
            this.f45149b.l().invoke(this.f45149b.k().get(this.f45150c.getAdapterPosition()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G n(Spotlight it) {
        C4448t.f(it, "it");
        return p337za.G.f62060a;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* JADX INFO: renamed from: getItemCount */
    public int getGlobalSize() {
        return this.itemList.size();
    }

    public final List<Spotlight> k() {
        return this.itemList;
    }

    public final Ka.l<Spotlight, p337za.G> l() {
        return this.onClickSpotLightListener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(b holder, int position) {
        C4448t.f(holder, "holder");
        holder.h(this.itemList.get(position));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(ViewGroup parent, int viewType) {
        C4448t.f(parent, "parent");
        b bVar = new b(this, parent);
        CardView card = bVar.f().f53889w;
        C4448t.e(card, "card");
        card.setOnClickListener(new c(card, this, bVar));
        return bVar;
    }

    public final void p(List<? extends Spotlight> value) {
        C4448t.f(value, "value");
        if (C4448t.a(this.itemList, value)) {
            return;
        }
        this.itemList = value;
        notifyDataSetChanged();
    }

    public final void q(Ka.l<? super Spotlight, p337za.G> lVar) {
        C4448t.f(lVar, "<set-?>");
        this.onClickSpotLightListener = lVar;
    }
}
