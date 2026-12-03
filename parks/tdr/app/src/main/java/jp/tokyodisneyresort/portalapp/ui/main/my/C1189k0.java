package jp.tokyodisneyresort.portalapp.ui.main.my;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.data.Spotlight;
import jp.tokyodisneyresort.portalapp.utils.C1287j;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;
import ru.tinkoff.scrollingpagerindicator.ScrollingPagerIndicator;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.main.my.k0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MyRecyclerViewHolders.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J1\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0015\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001b\u0010\u001a\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0012\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001e\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/my/k0;", "Landroidx/recyclerview/widget/RecyclerView$F;", "Landroid/view/View;", "view", "<init>", "(Landroid/view/View;)V", "Landroid/content/Context;", "context", "Ljp/tokyodisneyresort/portalapp/ui/main/my/y$l;", "item", "Lkotlin/Function1;", "Ljp/tokyodisneyresort/portalapp/domain/data/Spotlight;", "Lza/G;", "onClickSpotLightListener", "f", "(Landroid/content/Context;Ljp/tokyodisneyresort/portalapp/ui/main/my/y$l;LKa/l;)V", "Landroidx/recyclerview/widget/RecyclerView;", "a", "Lza/k;", "i", "()Landroidx/recyclerview/widget/RecyclerView;", "spotLightRecyclerView", "Lru/tinkoff/scrollingpagerindicator/ScrollingPagerIndicator;", "b", "h", "()Lru/tinkoff/scrollingpagerindicator/ScrollingPagerIndicator;", "indicator", "Landroidx/recyclerview/widget/u;", "c", "Landroidx/recyclerview/widget/u;", "pagerSnapHelper", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class C1189k0 extends RecyclerView.F {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final p079za.k spotLightRecyclerView;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final p079za.k indicator;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final androidx.recyclerview.widget.u pagerSnapHelper;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1189k0(View view) {
        super(view);
        C1346t.f(view, "view");
        this.spotLightRecyclerView = C1287j.f(this, R.id.spotlight_recycler_view);
        this.indicator = C1287j.f(this, R.id.indicator_spotlight);
        this.pagerSnapHelper = new androidx.recyclerview.widget.u();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G g(Ka.l lVar, Spotlight it) {
        C1346t.f(it, "it");
        lVar.invoke(it);
        return p079za.G.a;
    }

    private final ScrollingPagerIndicator h() {
        return (ScrollingPagerIndicator) this.indicator.getValue();
    }

    private final RecyclerView i() {
        return (RecyclerView) this.spotLightRecyclerView.getValue();
    }

    public final void f(Context context, AbstractC1257y.SpotLightItem item, final Ka.l<? super Spotlight, p079za.G> onClickSpotLightListener) {
        C1346t.f(context, "context");
        C1346t.f(item, "item");
        C1346t.f(onClickSpotLightListener, "onClickSpotLightListener");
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
                return C1189k0.g(onClickSpotLightListener, (Spotlight) obj);
            }
        });
        this.pagerSnapHelper.b(i());
        h().d(i());
    }
}
