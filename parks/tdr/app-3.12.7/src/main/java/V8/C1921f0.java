package V8;

import O7.WinningEntryRequest;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.cardview.widget.CardView;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestOfferHistoryTicketInfo;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: V8.f0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: EntryRequestInfoPagerAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR.\u0010%\u001a\u0004\u0018\u00010\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R6\u0010-\u001a\b\u0012\u0004\u0012\u00020'0&2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020'0&8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R.\u00105\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00150.8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104¨\u00066"}, d2 = {"LV8/f0;", "Landroidx/viewpager/widget/a;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/view/ViewGroup;", "container", "", "position", "", "h", "(Landroid/view/ViewGroup;I)Ljava/lang/Object;", "Landroid/view/View;", "view", "object", "", "i", "(Landroid/view/View;Ljava/lang/Object;)Z", "d", "()I", "Lza/G;", "a", "(Landroid/view/ViewGroup;ILjava/lang/Object;)V", "e", "(Ljava/lang/Object;)I", "c", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "LO7/h;", "value", "LO7/h;", "getWinningEntryRequest", "()LO7/h;", "y", "(LO7/h;)V", "winningEntryRequest", "", "Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestOfferHistoryTicketInfo;", "Ljava/util/List;", "getTickets", "()Ljava/util/List;", "x", "(Ljava/util/List;)V", "tickets", "Lkotlin/Function1;", "f", "LKa/l;", "u", "()LKa/l;", "w", "(LKa/l;)V", "onPreDrawInfoContainer", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C1921f0 extends androidx.viewpager.widget.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private WinningEntryRequest winningEntryRequest;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private List<? extends EntryRequestOfferHistoryTicketInfo> tickets;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private Ka.l<? super View, p337za.G> onPreDrawInfoContainer;

    /* JADX INFO: renamed from: V8.f0$a */
    /* JADX INFO: compiled from: View.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lza/G;", "run", "()V", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    public static final class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f12281a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C1921f0 f12282b;

        public a(View view, C1921f0 c1921f0) {
            this.f12281a = view;
            this.f12282b = c1921f0;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f12282b.u().invoke(this.f12281a);
        }
    }

    public C1921f0(Context context) {
        C4448t.f(context, "context");
        this.context = context;
        this.tickets = C4423q.k();
        this.onPreDrawInfoContainer = new Ka.l() { // from class: V8.e0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return C1921f0.v((View) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G v(View it) {
        C4448t.f(it, "it");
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
        return this.tickets.size();
    }

    @Override // androidx.viewpager.widget.a
    public int e(Object object) {
        C4448t.f(object, "object");
        return -2;
    }

    @Override // androidx.viewpager.widget.a
    public Object h(ViewGroup container, int position) {
        C4448t.f(container, "container");
        N0 n10 = new N0(this.context, null, 0, 6, null);
        CardView infoContainer = n10.getInfoContainer();
        p159m0.J.a(infoContainer, new a(infoContainer, this));
        WinningEntryRequest winningEntryRequest = this.winningEntryRequest;
        if (winningEntryRequest != null) {
            n10.I(winningEntryRequest, this.tickets.get(position));
        }
        container.addView(n10);
        return n10;
    }

    @Override // androidx.viewpager.widget.a
    public boolean i(View view, Object object) {
        C4448t.f(view, "view");
        C4448t.f(object, "object");
        return C4448t.a(view, object);
    }

    public final Ka.l<View, p337za.G> u() {
        return this.onPreDrawInfoContainer;
    }

    public final void w(Ka.l<? super View, p337za.G> lVar) {
        C4448t.f(lVar, "<set-?>");
        this.onPreDrawInfoContainer = lVar;
    }

    public final void x(List<? extends EntryRequestOfferHistoryTicketInfo> value) {
        C4448t.f(value, "value");
        if (C4448t.a(this.tickets, value)) {
            return;
        }
        this.tickets = value;
        j();
    }

    public final void y(WinningEntryRequest winningEntryRequest) {
        if (C4448t.a(this.winningEntryRequest, winningEntryRequest)) {
            return;
        }
        this.winningEntryRequest = winningEntryRequest;
        j();
    }
}
