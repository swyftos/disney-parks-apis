package jp.tokyodisneyresort.portalapp.ui.main.my;

import L8.AbstractC0360a;
import android.content.Context;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.braze.models.cards.Card;
import jp.tokyodisneyresort.portalapp.R;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;
import x7.v7;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.main.my.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MyRecyclerViewHolders.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J1\u0010\u000f\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/my/w;", "LL8/a;", "Lx7/v7;", "Landroid/view/ViewGroup;", "parent", "<init>", "(Landroid/view/ViewGroup;)V", "Landroid/content/Context;", "context", "Ljp/tokyodisneyresort/portalapp/ui/main/my/y$a;", "item", "Lkotlin/Function1;", "LO7/i;", "Lza/G;", "onClickDataUtilization", "j", "(Landroid/content/Context;Ljp/tokyodisneyresort/portalapp/ui/main/my/y$a;LKa/l;)V", "Landroidx/recyclerview/widget/u;", "b", "Landroidx/recyclerview/widget/u;", "pagerSnapHelper", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class C1247w extends AbstractC0360a<v7> {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final androidx.recyclerview.widget.u pagerSnapHelper;

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.main.my.w$a */
    /* JADX INFO: compiled from: MyRecyclerViewHolders.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J'\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/main/my/w$a", "Landroidx/recyclerview/widget/RecyclerView$u;", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "", "dx", "dy", "Lza/G;", "b", "(Landroidx/recyclerview/widget/RecyclerView;II)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class a extends RecyclerView.u {
        final /* synthetic */ AbstractC1257y.DataUtilizationItem b;

        a(AbstractC1257y.DataUtilizationItem dataUtilizationItem) {
            this.b = dataUtilizationItem;
        }

        public void b(RecyclerView recyclerView, int dx, int dy) {
            O7.i iVar;
            Card cardB;
            C1346t.f(recyclerView, "recyclerView");
            super.b(recyclerView, dx, dy);
            int iA = U7.Z0.a(C1247w.this.pagerSnapHelper, recyclerView);
            LinearLayoutManager layoutManager = recyclerView.getLayoutManager();
            C1346t.d(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            if (layoutManager.e2() == -1 || (iVar = (O7.i) C1321q.o0(this.b.c(), iA)) == null || (cardB = iVar.b()) == null) {
                return;
            }
            cardB.logImpression();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1247w(ViewGroup parent) {
        super(parent, R.layout.list_item_my_data_utilization);
        C1346t.f(parent, "parent");
        this.pagerSnapHelper = new androidx.recyclerview.widget.u();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G k(C1247w c1247w, Context context, AbstractC1257y.DataUtilizationItem dataUtilizationItem, final Ka.l lVar, v7 bind) {
        C1346t.f(bind, "$this$bind");
        RecyclerView recyclerView = c1247w.f().w;
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context);
        linearLayoutManager.K2(0);
        recyclerView.setLayoutManager(linearLayoutManager);
        C1148c c1148c = new C1148c();
        c1148c.m(dataUtilizationItem.c());
        c1148c.u(new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.v
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return C1247w.l(lVar, (O7.i) obj);
            }
        });
        c1247w.f().w.r(c1247w.new a(dataUtilizationItem));
        c1247w.f().w.setAdapter(c1148c);
        c1247w.pagerSnapHelper.b(c1247w.f().w);
        c1247w.f().x.d(c1247w.f().w);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G l(Ka.l lVar, O7.i it) {
        C1346t.f(it, "it");
        lVar.invoke(it);
        return p079za.G.a;
    }

    public final void j(final Context context, final AbstractC1257y.DataUtilizationItem item, final Ka.l<? super O7.i, p079za.G> onClickDataUtilization) {
        C1346t.f(context, "context");
        C1346t.f(item, "item");
        C1346t.f(onClickDataUtilization, "onClickDataUtilization");
        e(new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.u
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return C1247w.k(this.a, context, item, onClickDataUtilization, (v7) obj);
            }
        });
    }
}
