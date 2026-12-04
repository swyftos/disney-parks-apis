package jp.tokyodisneyresort.portalapp.ui.ticket;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import io.realm.W;
import java.util.Comparator;
import java.util.Date;
import jp.tokyodisneyresort.portalapp.domain.data.TicketGroupTicketV3;
import jp.tokyodisneyresort.portalapp.domain.data.TicketGroupV3;
import jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: TicketDetailFrontViewPagerAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0016B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR.\u0010%\u001a\u0004\u0018\u00010\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R.\u0010,\u001a\u0004\u0018\u00010&2\b\u0010\u001f\u001a\u0004\u0018\u00010&8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+¨\u0006-"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/ticket/a;", "Landroidx/viewpager/widget/a;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/view/ViewGroup;", "container", "", "position", "", "h", "(Landroid/view/ViewGroup;I)Ljava/lang/Object;", "Landroid/view/View;", "view", "object", "", "i", "(Landroid/view/View;Ljava/lang/Object;)Z", "d", "()I", "Lza/G;", "a", "(Landroid/view/ViewGroup;ILjava/lang/Object;)V", "e", "(Ljava/lang/Object;)I", "c", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Ljp/tokyodisneyresort/portalapp/ui/ticket/b$b;", "value", "Ljp/tokyodisneyresort/portalapp/ui/ticket/b$b;", "getOnClickListener", "()Ljp/tokyodisneyresort/portalapp/ui/ticket/b$b;", "t", "(Ljp/tokyodisneyresort/portalapp/ui/ticket/b$b;)V", "onClickListener", "Ljp/tokyodisneyresort/portalapp/ui/ticket/a$a;", "Ljp/tokyodisneyresort/portalapp/ui/ticket/a$a;", "getViewPagerAdapterData", "()Ljp/tokyodisneyresort/portalapp/ui/ticket/a$a;", "u", "(Ljp/tokyodisneyresort/portalapp/ui/ticket/a$a;)V", "viewPagerAdapterData", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class a extends androidx.viewpager.widget.a {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private jp.tokyodisneyresort.portalapp.ui.ticket.b.InterfaceC0160b onClickListener;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private ViewPagerAdapterData viewPagerAdapterData;

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.ticket.a$a, reason: collision with other inner class name and from toString */
    /* JADX INFO: compiled from: TicketDetailFrontViewPagerAdapter.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012\"\u0004\b\u0013\u0010\u0005¨\u0006\u0014"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/ticket/a$a;", "", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupV3;", "ticketGroup", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupV3;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupV3;", "()Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupV3;", "setTicketGroup", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class ViewPagerAdapterData {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private TicketGroupV3 ticketGroup;

        public ViewPagerAdapterData(TicketGroupV3 ticketGroupV3) {
            this.ticketGroup = ticketGroupV3;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final TicketGroupV3 getTicketGroup() {
            return this.ticketGroup;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ViewPagerAdapterData) && C1346t.a(this.ticketGroup, ((ViewPagerAdapterData) other).ticketGroup);
        }

        public int hashCode() {
            TicketGroupV3 ticketGroupV3 = this.ticketGroup;
            if (ticketGroupV3 == null) {
                return 0;
            }
            return ticketGroupV3.hashCode();
        }

        public String toString() {
            return "ViewPagerAdapterData(ticketGroup=" + this.ticketGroup + ")";
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            TicketInfoV7 ticketInfoV7Bn = ((TicketGroupTicketV3) t).bn();
            String strEh = ticketInfoV7Bn != null ? ticketInfoV7Bn.eh() : null;
            TicketInfoV7 ticketInfoV7Bn2 = ((TicketGroupTicketV3) t2).bn();
            return Ba.a.d(strEh, ticketInfoV7Bn2 != null ? ticketInfoV7Bn2.eh() : null);
        }
    }

    public a(Context context) {
        C1346t.f(context, "context");
        this.context = context;
    }

    public void a(ViewGroup container, int position, Object view) {
        C1346t.f(container, "container");
        C1346t.f(view, "view");
        container.removeView((View) view);
    }

    public int d() {
        TicketGroupV3 ticketGroup;
        W wAn;
        ViewPagerAdapterData viewPagerAdapterData = this.viewPagerAdapterData;
        if (viewPagerAdapterData == null || (ticketGroup = viewPagerAdapterData.getTicketGroup()) == null || (wAn = ticketGroup.an()) == null) {
            return 0;
        }
        return wAn.size();
    }

    public int e(Object object) {
        C1346t.f(object, "object");
        return -2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [android.view.View, java.lang.Object, jp.tokyodisneyresort.portalapp.ui.ticket.b] */
    public Object h(ViewGroup container, int position) {
        Date date;
        W wAn;
        C1346t.f(container, "container");
        ?? bVar = new jp.tokyodisneyresort.portalapp.ui.ticket.b(this.context, null, 0, 6, null);
        bVar.setOnClickListener(this.onClickListener);
        ViewPagerAdapterData viewPagerAdapterData = this.viewPagerAdapterData;
        if (viewPagerAdapterData != null) {
            TicketGroupV3 ticketGroup = viewPagerAdapterData.getTicketGroup();
            if (ticketGroup == null || (date = ticketGroup.Zm()) == null) {
                date = new Date();
            }
            bVar.setTicketUseDate(date);
            TicketGroupV3 ticketGroup2 = viewPagerAdapterData.getTicketGroup();
            bVar.setTicket(new jp.tokyodisneyresort.portalapp.ui.ticket.b.TicketDetailViewData((ticketGroup2 == null || (wAn = ticketGroup2.an()) == null) ? null : (TicketGroupTicketV3) wAn.get(position)));
        }
        container.addView(bVar);
        return bVar;
    }

    public boolean i(View view, Object object) {
        C1346t.f(view, "view");
        C1346t.f(object, "object");
        return C1346t.a(view, object);
    }

    public final void t(jp.tokyodisneyresort.portalapp.ui.ticket.b.InterfaceC0160b interfaceC0160b) {
        if (C1346t.a(this.onClickListener, interfaceC0160b)) {
            return;
        }
        this.onClickListener = interfaceC0160b;
        j();
    }

    public final void u(ViewPagerAdapterData viewPagerAdapterData) {
        W wAn;
        if (C1346t.a(this.viewPagerAdapterData, viewPagerAdapterData)) {
            return;
        }
        if (viewPagerAdapterData != null) {
            TicketGroupV3 ticketGroup = viewPagerAdapterData.getTicketGroup();
            if (ticketGroup != null && (wAn = ticketGroup.an()) != null && wAn.size() > 1) {
                C1321q.A(wAn, new b());
            }
        } else {
            viewPagerAdapterData = null;
        }
        this.viewPagerAdapterData = viewPagerAdapterData;
        j();
    }
}
