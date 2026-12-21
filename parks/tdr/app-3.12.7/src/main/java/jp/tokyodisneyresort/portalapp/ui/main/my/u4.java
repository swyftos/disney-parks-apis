package jp.tokyodisneyresort.portalapp.ui.main.my;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.Date;
import jp.tokyodisneyresort.portalapp.domain.data.TicketGroupTicketV3;
import jp.tokyodisneyresort.portalapp.domain.data.TicketGroupV3;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: TicketListPagerAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR4\u0010%\u001a\u0014\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00150\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R.\u0010-\u001a\u0004\u0018\u00010&2\b\u0010'\u001a\u0004\u0018\u00010&8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,¨\u0006."}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/my/u4;", "Landroidx/viewpager/widget/a;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/view/ViewGroup;", "container", "", "position", "", "h", "(Landroid/view/ViewGroup;I)Ljava/lang/Object;", "Landroid/view/View;", "view", "object", "", "i", "(Landroid/view/View;Ljava/lang/Object;)Z", "d", "()I", "Lza/G;", "a", "(Landroid/view/ViewGroup;ILjava/lang/Object;)V", "e", "(Ljava/lang/Object;)I", "c", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Lkotlin/Function2;", "Ljava/util/Date;", "LKa/p;", "getOnClickTicketListener", "()LKa/p;", "v", "(LKa/p;)V", "onClickTicketListener", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupV3;", "value", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupV3;", "getTicketGroup", "()Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupV3;", "w", "(Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupV3;)V", "ticketGroup", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class u4 extends androidx.viewpager.widget.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private Ka.p<? super Date, ? super Integer, p337za.G> onClickTicketListener;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private TicketGroupV3 ticketGroup;

    public u4(Context context) {
        C4448t.f(context, "context");
        this.context = context;
        this.onClickTicketListener = new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.t4
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return u4.u((Date) obj, ((Integer) obj2).intValue());
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G u(Date date, int i10) {
        C4448t.f(date, "<unused var>");
        return p337za.G.f62060a;
    }

    @Override // androidx.viewpager.widget.a
    public void a(ViewGroup container, int position, Object view) {
        C4448t.f(container, "container");
        C4448t.f(view, "view");
        container.removeView((View) view);
    }

    @Override // androidx.viewpager.widget.a
    public int d() {
        io.realm.W<TicketGroupTicketV3> wGn;
        TicketGroupV3 ticketGroupV3 = this.ticketGroup;
        if (ticketGroupV3 == null || (wGn = ticketGroupV3.Gn()) == null) {
            return 0;
        }
        return wGn.size();
    }

    @Override // androidx.viewpager.widget.a
    public int e(Object object) {
        C4448t.f(object, "object");
        return -2;
    }

    @Override // androidx.viewpager.widget.a
    public Object h(ViewGroup container, int position) {
        C4448t.f(container, "container");
        z4 z4Var = new z4(this.context, null, 0, 6, null);
        TicketGroupV3 ticketGroupV3 = this.ticketGroup;
        if (ticketGroupV3 != null) {
            z4Var.setTicketPosition(position);
            z4Var.setTicketUseDate(ticketGroupV3.Fn());
            z4Var.setTicket(new z4.TicketViewData(ticketGroupV3.Gn().get(position)));
            z4Var.setOnClickTicketListener(this.onClickTicketListener);
            z4Var.setNeedWait(true);
        }
        container.addView(z4Var);
        return z4Var;
    }

    @Override // androidx.viewpager.widget.a
    public boolean i(View view, Object object) {
        C4448t.f(view, "view");
        C4448t.f(object, "object");
        return C4448t.a(view, object);
    }

    public final void v(Ka.p<? super Date, ? super Integer, p337za.G> pVar) {
        C4448t.f(pVar, "<set-?>");
        this.onClickTicketListener = pVar;
    }

    public final void w(TicketGroupV3 ticketGroupV3) {
        if (C4448t.a(this.ticketGroup, ticketGroupV3)) {
            return;
        }
        this.ticketGroup = ticketGroupV3;
        j();
    }
}
