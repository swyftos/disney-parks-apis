package jp.tokyodisneyresort.portalapp.ui.main.my;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.domain.data.Spotlight;
import jp.tokyodisneyresort.portalapp.utils.C4382l;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import ru.tinkoff.scrollingpagerindicator.ScrollingPagerIndicator;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.main.my.k0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MyRecyclerViewHolders.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J1\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0015\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001b\u0010\u001a\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0012\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001e\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/my/k0;", "Landroidx/recyclerview/widget/RecyclerView$F;", "Landroid/view/View;", "view", "<init>", "(Landroid/view/View;)V", "Landroid/content/Context;", "context", "Ljp/tokyodisneyresort/portalapp/ui/main/my/y$l;", "item", "Lkotlin/Function1;", "Ljp/tokyodisneyresort/portalapp/domain/data/Spotlight;", "Lza/G;", "onClickSpotLightListener", "f", "(Landroid/content/Context;Ljp/tokyodisneyresort/portalapp/ui/main/my/y$l;LKa/l;)V", "Landroidx/recyclerview/widget/RecyclerView;", "a", "Lza/k;", "i", "()Landroidx/recyclerview/widget/RecyclerView;", "spotLightRecyclerView", "Lru/tinkoff/scrollingpagerindicator/ScrollingPagerIndicator;", "b", "h", "()Lru/tinkoff/scrollingpagerindicator/ScrollingPagerIndicator;", "indicator", "Landroidx/recyclerview/widget/u;", "c", "Landroidx/recyclerview/widget/u;", "pagerSnapHelper", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C4280k0 extends RecyclerView.F {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final p337za.k spotLightRecyclerView;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final p337za.k indicator;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final androidx.recyclerview.widget.u pagerSnapHelper;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4280k0(View view) {
        super(view);
        C4448t.f(view, "view");
        this.spotLightRecyclerView = C4382l.f(this, R$id.spotlight_recycler_view);
        this.indicator = C4382l.f(this, R$id.indicator_spotlight);
        this.pagerSnapHelper = new androidx.recyclerview.widget.u();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G g(Ka.l lVar, Spotlight it) {
        C4448t.f(it, "it");
        lVar.invoke(it);
        return p337za.G.f62060a;
    }

    private final ScrollingPagerIndicator h() {
        return (ScrollingPagerIndicator) this.indicator.getValue();
    }

    private final RecyclerView i() {
        return (RecyclerView) this.spotLightRecyclerView.getValue();
    }

    public final void f(Context context, AbstractC4348y.SpotLightItem item, final Ka.l<? super Spotlight, p337za.G> onClickSpotLightListener) {
        C4448t.f(context, "context");
        C4448t.f(item, "item");
        C4448t.f(onClickSpotLightListener, "onClickSpotLightListener");
        n4 n4Var = new n4();
        RecyclerView recyclerViewI = i();
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context);
        linearLayoutManager.K2(0);
        recyclerViewI.setLayoutManager(linearLayoutManager);
        i().setAdapter(n4Var);
        n4Var.p(item.c());
        n4Var.q(new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.j0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return C4280k0.g(onClickSpotLightListener, (Spotlight) obj);
            }
        });
        this.pagerSnapHelper.b(i());
        h().d(i());
    }
}
