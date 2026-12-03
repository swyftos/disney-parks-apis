package W8;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.cardview.widget.CardView;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestOfferHistoryTicketInfo;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: renamed from: W8.f0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: EntryRequestInfoPagerAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR.\u0010%\u001a\u0004\u0018\u00010\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R6\u0010-\u001a\b\u0012\u0004\u0012\u00020'0&2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020'0&8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R.\u00105\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00150.8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104¨\u00066"}, d2 = {"LW8/f0;", "Landroidx/viewpager/widget/a;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/view/ViewGroup;", "container", "", "position", "", "h", "(Landroid/view/ViewGroup;I)Ljava/lang/Object;", "Landroid/view/View;", "view", "object", "", "i", "(Landroid/view/View;Ljava/lang/Object;)Z", "d", "()I", "Lza/G;", "a", "(Landroid/view/ViewGroup;ILjava/lang/Object;)V", "e", "(Ljava/lang/Object;)I", "c", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "LR7/h;", "value", "LR7/h;", "getWinningEntryRequest", "()LR7/h;", "y", "(LR7/h;)V", "winningEntryRequest", "", "Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestOfferHistoryTicketInfo;", "Ljava/util/List;", "getTickets", "()Ljava/util/List;", "x", "(Ljava/util/List;)V", "tickets", "Lkotlin/Function1;", "f", "LKa/l;", "u", "()LKa/l;", "w", "(LKa/l;)V", "onPreDrawInfoContainer", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class C0484f0 extends androidx.viewpager.widget.a {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private R7.h winningEntryRequest;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private List<? extends EntryRequestOfferHistoryTicketInfo> tickets;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private Ka.l<? super View, p079za.G> onPreDrawInfoContainer;

    /* JADX INFO: renamed from: W8.f0$a */
    /* JADX INFO: compiled from: View.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lza/G;", "run", "()V", "<anonymous>"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    public static final class a implements Runnable {
        final /* synthetic */ View a;
        final /* synthetic */ C0484f0 b;

        public a(View view, C0484f0 c0484f0) {
            this.a = view;
            this.b = c0484f0;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.b.u().invoke(this.a);
        }
    }

    public C0484f0(Context context) {
        C1346t.f(context, "context");
        this.context = context;
        this.tickets = C1321q.k();
        this.onPreDrawInfoContainer = new Ka.l() { // from class: W8.e0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return C0484f0.v((View) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G v(View it) {
        C1346t.f(it, "it");
        return p079za.G.a;
    }

    public void a(ViewGroup container, int position, Object view) {
        C1346t.f(container, "container");
        C1346t.f(view, "view");
        container.removeView((View) view);
    }

    public int d() {
        return this.tickets.size();
    }

    public int e(Object object) {
        C1346t.f(object, "object");
        return -2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [W8.N0, android.view.View, java.lang.Object] */
    public Object h(ViewGroup container, int position) {
        C1346t.f(container, "container");
        ?? n0 = new N0(this.context, null, 0, 6, null);
        CardView infoContainer = n0.getInfoContainer();
        n0.J.a(infoContainer, new a(infoContainer, this));
        R7.h hVar = this.winningEntryRequest;
        if (hVar != null) {
            n0.H(hVar, this.tickets.get(position));
        }
        container.addView(n0);
        return n0;
    }

    public boolean i(View view, Object object) {
        C1346t.f(view, "view");
        C1346t.f(object, "object");
        return C1346t.a(view, object);
    }

    public final Ka.l<View, p079za.G> u() {
        return this.onPreDrawInfoContainer;
    }

    public final void w(Ka.l<? super View, p079za.G> lVar) {
        C1346t.f(lVar, "<set-?>");
        this.onPreDrawInfoContainer = lVar;
    }

    public final void x(List<? extends EntryRequestOfferHistoryTicketInfo> value) {
        C1346t.f(value, "value");
        if (C1346t.a(this.tickets, value)) {
            return;
        }
        this.tickets = value;
        j();
    }

    public final void y(R7.h hVar) {
        if (C1346t.a(this.winningEntryRequest, hVar)) {
            return;
        }
        this.winningEntryRequest = hVar;
        j();
    }
}
