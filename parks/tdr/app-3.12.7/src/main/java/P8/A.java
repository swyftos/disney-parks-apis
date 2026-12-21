package P8;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.utils.C4363b0;
import p144kotlin.Metadata;
import p144kotlin.NoWhenBranchMatchedException;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p256t7.H3;
import p311xa.f1;
import p311xa.s1;
import p337za.G;

/* JADX INFO: compiled from: ContentTimeSelectRecyclerAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 O2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u001cPB\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J-\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\b2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0018\u0010\u0019R6\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00020\u001a2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00020\u001a8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!RR\u0010,\u001a\u0016\u0012\u0004\u0012\u00020$\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0\u001a\u0018\u00010#2\u001a\u0010\u001b\u001a\u0016\u0012\u0004\u0012\u00020$\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0\u001a\u0018\u00010#8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R.\u00103\u001a\u0004\u0018\u00010%2\b\u0010\u001b\u001a\u0004\u0018\u00010%8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R.\u0010:\u001a\u0004\u0018\u00010$2\b\u0010\u001b\u001a\u0004\u0018\u00010$8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R.\u0010B\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u000e0;8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR.\u0010F\u001a\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u000e0;8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bC\u0010=\u001a\u0004\bD\u0010?\"\u0004\bE\u0010AR(\u0010N\u001a\b\u0012\u0004\u0012\u00020\u000e0G8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010M¨\u0006Q"}, d2 = {"LP8/A;", "Landroidx/recyclerview/widget/q;", "LP8/b;", "LP8/A$c;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "x", "(Landroid/view/ViewGroup;I)LP8/A$c;", "holder", "position", "Lza/G;", "v", "(LP8/A$c;I)V", "", "", "payloads", "w", "(LP8/A$c;ILjava/util/List;)V", "getItemViewType", "(I)I", "getItemCount", "()I", "", "value", "c", "Ljava/util/List;", "s", "()Ljava/util/List;", "B", "(Ljava/util/List;)V", "items", "Lza/q;", "LP8/a;", "LP8/c;", "d", "Lza/q;", "r", "()Lza/q;", "A", "(Lza/q;)V", "availableTimeRanges", "e", "LP8/c;", "getSelectedRange", "()LP8/c;", "G", "(LP8/c;)V", "selectedRange", "f", "LP8/a;", "getSelectedError", "()LP8/a;", "F", "(LP8/a;)V", "selectedError", "Lkotlin/Function1;", "g", "LKa/l;", "t", "()LKa/l;", "C", "(LKa/l;)V", "onAvailableSelectedListener", "h", "getOnTimeSelectedListener", "E", "onTimeSelectedListener", "Lkotlin/Function0;", "i", "LKa/a;", "getOnRangeDisplay", "()LKa/a;", "D", "(LKa/a;)V", "onRangeDisplay", "j", "b", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class A extends androidx.recyclerview.widget.q<AbstractC1680b, c> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final a f9880k = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private List<? extends AbstractC1680b> items;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private p337za.q<ContentTimeAvailableEntry, ? extends List<ContentTimeRangeEntry>> availableTimeRanges;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private ContentTimeRangeEntry selectedRange;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private ContentTimeAvailableEntry selectedError;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private Ka.l<? super ContentTimeAvailableEntry, G> onAvailableSelectedListener;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private Ka.l<? super ContentTimeRangeEntry, G> onTimeSelectedListener;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private Ka.a<G> onRangeDisplay;

    /* JADX INFO: compiled from: ContentTimeSelectRecyclerAdapter.kt */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\b\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0007¨\u0006\t"}, d2 = {"P8/A$a", "Landroidx/recyclerview/widget/h$f;", "LP8/b;", "oldItem", "newItem", "", "e", "(LP8/b;LP8/b;)Z", "d", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a extends androidx.recyclerview.widget.h.f<AbstractC1680b> {
        a() {
        }

        @Override // androidx.recyclerview.widget.h.f
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean a(AbstractC1680b oldItem, AbstractC1680b newItem) {
            C4448t.f(oldItem, "oldItem");
            C4448t.f(newItem, "newItem");
            return C4448t.a(oldItem, newItem);
        }

        @Override // androidx.recyclerview.widget.h.f
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public boolean b(AbstractC1680b oldItem, AbstractC1680b newItem) {
            C4448t.f(oldItem, "oldItem");
            C4448t.f(newItem, "newItem");
            return oldItem.hashCode() == newItem.hashCode();
        }
    }

    /* JADX INFO: compiled from: ContentTimeSelectRecyclerAdapter.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0006\u0007B\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0002\b\t¨\u0006\n"}, d2 = {"LP8/A$c;", "Landroidx/recyclerview/widget/RecyclerView$F;", "Landroid/view/View;", "view", "<init>", "(Landroid/view/View;)V", "a", "b", "LP8/A$c$a;", "LP8/A$c$b;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static abstract class c extends RecyclerView.F {

        /* JADX INFO: renamed from: P8.A$c$a, reason: from toString */
        /* JADX INFO: compiled from: ContentTimeSelectRecyclerAdapter.kt */
        @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"LP8/A$c$a;", "LP8/A$c;", "Lt7/H3;", "binding", "<init>", "(Lt7/H3;)V", "LP8/b;", "standbyPassTimeItem", "Lza/G;", "e", "(LP8/b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lt7/H3;", "getBinding", "()Lt7/H3;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class HeaderViewHolder extends c {

            /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
            private final H3 binding;

            /* JADX WARN: Illegal instructions before constructor call */
            public HeaderViewHolder(H3 binding) {
                C4448t.f(binding, "binding");
                View viewO = binding.o();
                C4448t.e(viewO, "getRoot(...)");
                super(viewO, null);
                this.binding = binding;
            }

            public final void e(AbstractC1680b standbyPassTimeItem) {
                N8.c contentFacilityInfo;
                M7.a facility;
                C4448t.f(standbyPassTimeItem, "standbyPassTimeItem");
                AbstractC1680b.Header header = standbyPassTimeItem instanceof AbstractC1680b.Header ? (AbstractC1680b.Header) standbyPassTimeItem : null;
                if (header == null || (contentFacilityInfo = header.getContentFacilityInfo()) == null || (facility = contentFacilityInfo.getFacility()) == null) {
                    return;
                }
                this.binding.f52156w.setVisibility(4);
                TextView titleText = this.binding.f52158y;
                C4448t.e(titleText, "titleText");
                f1.j(titleText, facility.getName());
                this.binding.f52157x.K(facility.Hh(), facility.getParkType(), header.getCategoryType().getSelectedIconRes());
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof HeaderViewHolder) && C4448t.a(this.binding, ((HeaderViewHolder) other).binding);
            }

            public int hashCode() {
                return this.binding.hashCode();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.F
            public String toString() {
                return "HeaderViewHolder(binding=" + this.binding + ")";
            }
        }

        /* JADX INFO: renamed from: P8.A$c$b, reason: from toString */
        /* JADX INFO: compiled from: ContentTimeSelectRecyclerAdapter.kt */
        @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J1\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u001a\u0010\u000b\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0018\u00010\b¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u0010\u001a\u00020\f2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u0010\u0010\u0011J;\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00062\u001a\u0010\u0013\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0018\u00010\b2\b\u0010\u0014\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dHÖ\u0003¢\u0006\u0004\b \u0010!R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%¨\u0006&"}, d2 = {"LP8/A$c$b;", "LP8/A$c;", "LP8/w;", "view", "<init>", "(LP8/w;)V", "LP8/a;", "availableTime", "Lza/q;", "", "LP8/c;", "availableOffer", "Lza/G;", "e", "(LP8/a;Lza/q;)V", "offers", "f", "(Ljava/util/List;)V", "availableHour", "availableOffers", "selectedOffer", "g", "(LP8/a;Lza/q;LP8/c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "LP8/w;", "getView", "()LP8/w;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class TimeSelectViewHolder extends c {

            /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
            private final w view;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public TimeSelectViewHolder(w view) {
                super(view, null);
                C4448t.f(view, "view");
                this.view = view;
            }

            public final void e(ContentTimeAvailableEntry availableTime, p337za.q<ContentTimeAvailableEntry, ? extends List<ContentTimeRangeEntry>> availableOffer) {
                C4448t.f(availableTime, "availableTime");
                List<ContentTimeRangeEntry> listD = C4448t.a(availableOffer != null ? availableOffer.c() : null, availableTime) ? availableOffer.d() : C4423q.k();
                this.view.setAvailableTime(availableTime);
                this.view.setTimeRange(listD);
                this.view.setHasSelectedError(!availableTime.getAvailable());
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof TimeSelectViewHolder) && C4448t.a(this.view, ((TimeSelectViewHolder) other).view);
            }

            public final void f(List<ContentTimeRangeEntry> offers) {
                C4448t.f(offers, "offers");
                this.view.setTimeRange(offers);
            }

            public final void g(ContentTimeAvailableEntry availableHour, p337za.q<ContentTimeAvailableEntry, ? extends List<ContentTimeRangeEntry>> availableOffers, ContentTimeRangeEntry selectedOffer) {
                C4448t.f(availableHour, "availableHour");
                if (!C4448t.a(availableHour, availableOffers != null ? availableOffers.c() : null)) {
                    selectedOffer = null;
                }
                this.view.setSelectedRange(selectedOffer);
            }

            public int hashCode() {
                return this.view.hashCode();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.F
            public String toString() {
                return "TimeSelectViewHolder(view=" + this.view + ")";
            }
        }

        public /* synthetic */ c(View view, C4440k c4440k) {
            this(view);
        }

        private c(View view) {
            super(view);
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/c0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class d implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f9890a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ A f9891b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ c.TimeSelectViewHolder f9892c;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a implements Ka.l<Long, G> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ View f9893a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ d f9894b;

            public a(View view, d dVar) {
                this.f9893a = view;
                this.f9894b = dVar;
            }

            public final void a(Long l10) {
                this.f9893a.setOnClickListener(this.f9894b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l10) {
                a(l10);
                return G.f62060a;
            }
        }

        public d(View view, A a10, c.TimeSelectViewHolder timeSelectViewHolder) {
            this.f9890a = view;
            this.f9891b = a10;
            this.f9892c = timeSelectViewHolder;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v10) {
            ContentTimeAvailableEntry contentTimeAvailableEntry;
            this.f9890a.setOnClickListener(null);
            Tb.c.y(s1.o(this.f9890a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new C4363b0(new a(this.f9890a, this)));
            AbstractC1680b abstractC1680b = this.f9891b.s().get(this.f9892c.getAdapterPosition());
            AbstractC1680b.TimeRow timeRow = abstractC1680b instanceof AbstractC1680b.TimeRow ? (AbstractC1680b.TimeRow) abstractC1680b : null;
            if (timeRow == null || (contentTimeAvailableEntry = timeRow.getContentTimeAvailableEntry()) == null) {
                return;
            }
            p337za.q<ContentTimeAvailableEntry, List<ContentTimeRangeEntry>> qVarR = this.f9891b.r();
            if (C4448t.a(contentTimeAvailableEntry, qVarR != null ? qVarR.c() : null)) {
                return;
            }
            this.f9891b.t().invoke(contentTimeAvailableEntry);
        }
    }

    @p139k7.a
    public A() {
        super(f9880k);
        this.items = C4423q.k();
        this.onAvailableSelectedListener = new Ka.l() { // from class: P8.x
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return A.u((ContentTimeAvailableEntry) obj);
            }
        };
        this.onTimeSelectedListener = new Ka.l() { // from class: P8.y
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return A.z((ContentTimeRangeEntry) obj);
            }
        };
        this.onRangeDisplay = new Ka.a() { // from class: P8.z
            @Override // Ka.a
            public final Object invoke() {
                return A.y();
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G u(ContentTimeAvailableEntry it) {
        C4448t.f(it, "it");
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G y() {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G z(ContentTimeRangeEntry it) {
        C4448t.f(it, "it");
        return G.f62060a;
    }

    public final void A(p337za.q<ContentTimeAvailableEntry, ? extends List<ContentTimeRangeEntry>> qVar) {
        Object obj;
        if (C4448t.a(this.availableTimeRanges, qVar)) {
            return;
        }
        p337za.q<ContentTimeAvailableEntry, ? extends List<ContentTimeRangeEntry>> qVar2 = this.availableTimeRanges;
        this.availableTimeRanges = qVar;
        for (p337za.q qVar3 : C4423q.n(qVar2, qVar)) {
            Iterator<T> it = this.items.iterator();
            while (true) {
                obj = null;
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                AbstractC1680b abstractC1680b = (AbstractC1680b) next;
                AbstractC1680b.TimeRow timeRow = abstractC1680b instanceof AbstractC1680b.TimeRow ? (AbstractC1680b.TimeRow) abstractC1680b : null;
                if (C4448t.a(timeRow != null ? timeRow.getContentTimeAvailableEntry() : null, qVar3 != null ? (ContentTimeAvailableEntry) qVar3.c() : null)) {
                    obj = next;
                    break;
                }
            }
            AbstractC1680b abstractC1680b2 = (AbstractC1680b) obj;
            int iIndexOf = abstractC1680b2 != null ? this.items.indexOf(abstractC1680b2) : -1;
            if (iIndexOf >= 0) {
                notifyItemChanged(iIndexOf, C4448t.a(qVar3, qVar2) ? "payload_change_avaiable_offers_hide" : "payload_change_avaiable_offers_show");
            }
        }
    }

    public final void B(List<? extends AbstractC1680b> value) {
        Object next;
        Date targetDate;
        ContentTimeAvailableEntry contentTimeAvailableEntry;
        C4448t.f(value, "value");
        if (C4448t.a(this.items, value)) {
            return;
        }
        this.items = value;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = value.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            AbstractC1680b abstractC1680b = (AbstractC1680b) it.next();
            AbstractC1680b.TimeRow timeRow = abstractC1680b instanceof AbstractC1680b.TimeRow ? (AbstractC1680b.TimeRow) abstractC1680b : null;
            if (timeRow != null) {
                arrayList.add(timeRow);
            }
        }
        ArrayList arrayList2 = new ArrayList(C4423q.v(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((AbstractC1680b.TimeRow) it2.next()).getContentTimeAvailableEntry());
        }
        Iterator it3 = arrayList2.iterator();
        do {
            if (!it3.hasNext()) {
                next = null;
                break;
            } else {
                next = it3.next();
                targetDate = ((ContentTimeAvailableEntry) next).getTargetDate();
                contentTimeAvailableEntry = this.selectedError;
            }
        } while (!C4448t.a(targetDate, contentTimeAvailableEntry != null ? contentTimeAvailableEntry.getTargetDate() : null));
        ContentTimeAvailableEntry contentTimeAvailableEntry2 = (ContentTimeAvailableEntry) next;
        if (contentTimeAvailableEntry2 == null || contentTimeAvailableEntry2.getAvailable()) {
            F(null);
        }
        m(value);
    }

    public final void C(Ka.l<? super ContentTimeAvailableEntry, G> lVar) {
        C4448t.f(lVar, "<set-?>");
        this.onAvailableSelectedListener = lVar;
    }

    public final void D(Ka.a<G> aVar) {
        C4448t.f(aVar, "<set-?>");
        this.onRangeDisplay = aVar;
    }

    public final void E(Ka.l<? super ContentTimeRangeEntry, G> lVar) {
        C4448t.f(lVar, "<set-?>");
        this.onTimeSelectedListener = lVar;
    }

    public final void F(ContentTimeAvailableEntry contentTimeAvailableEntry) {
        Object obj;
        if (C4448t.a(this.selectedError, contentTimeAvailableEntry)) {
            return;
        }
        this.selectedError = contentTimeAvailableEntry;
        if (contentTimeAvailableEntry != null) {
            Iterator<T> it = this.items.iterator();
            while (true) {
                obj = null;
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                AbstractC1680b abstractC1680b = (AbstractC1680b) next;
                AbstractC1680b.TimeRow timeRow = abstractC1680b instanceof AbstractC1680b.TimeRow ? (AbstractC1680b.TimeRow) abstractC1680b : null;
                if (C4448t.a(timeRow != null ? timeRow.getContentTimeAvailableEntry() : null, contentTimeAvailableEntry)) {
                    obj = next;
                    break;
                }
            }
            AbstractC1680b abstractC1680b2 = (AbstractC1680b) obj;
            int iIndexOf = abstractC1680b2 != null ? this.items.indexOf(abstractC1680b2) : -1;
            if (iIndexOf >= 0) {
                notifyItemChanged(iIndexOf);
            }
        }
    }

    public final void G(ContentTimeRangeEntry contentTimeRangeEntry) {
        if (C4448t.a(this.selectedRange, contentTimeRangeEntry)) {
            return;
        }
        this.selectedRange = contentTimeRangeEntry;
        notifyItemRangeChanged(0, getGlobalSize(), "payload_change_selected_offer");
    }

    @Override // androidx.recyclerview.widget.q, androidx.recyclerview.widget.RecyclerView.h
    /* JADX INFO: renamed from: getItemCount */
    public int getGlobalSize() {
        return this.items.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public int getItemViewType(int position) {
        AbstractC1680b abstractC1680b = this.items.get(position);
        if (abstractC1680b instanceof AbstractC1680b.Header) {
            return 1001;
        }
        if (abstractC1680b instanceof AbstractC1680b.TimeRow) {
            return 1002;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final p337za.q<ContentTimeAvailableEntry, List<ContentTimeRangeEntry>> r() {
        return this.availableTimeRanges;
    }

    public final List<AbstractC1680b> s() {
        return this.items;
    }

    public final Ka.l<ContentTimeAvailableEntry, G> t() {
        return this.onAvailableSelectedListener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(c holder, int position) {
        ContentTimeAvailableEntry contentTimeAvailableEntry;
        C4448t.f(holder, "holder");
        if (holder instanceof c.HeaderViewHolder) {
            ((c.HeaderViewHolder) holder).e(this.items.get(position));
            return;
        }
        if (!(holder instanceof c.TimeSelectViewHolder)) {
            throw new NoWhenBranchMatchedException();
        }
        AbstractC1680b abstractC1680b = this.items.get(position);
        AbstractC1680b.TimeRow timeRow = abstractC1680b instanceof AbstractC1680b.TimeRow ? (AbstractC1680b.TimeRow) abstractC1680b : null;
        if (timeRow == null || (contentTimeAvailableEntry = timeRow.getContentTimeAvailableEntry()) == null) {
            return;
        }
        c.TimeSelectViewHolder timeSelectViewHolder = (c.TimeSelectViewHolder) holder;
        timeSelectViewHolder.e(contentTimeAvailableEntry, this.availableTimeRanges);
        timeSelectViewHolder.g(contentTimeAvailableEntry, this.availableTimeRanges, this.selectedRange);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(c holder, int position, List<Object> payloads) {
        ContentTimeAvailableEntry contentTimeAvailableEntry;
        List<ContentTimeRangeEntry> listK;
        C4448t.f(holder, "holder");
        C4448t.f(payloads, "payloads");
        if (!C4423q.X(payloads) || !(holder instanceof c.TimeSelectViewHolder)) {
            super.onBindViewHolder(holder, position, payloads);
            return;
        }
        AbstractC1680b abstractC1680b = this.items.get(position);
        AbstractC1680b.TimeRow timeRow = abstractC1680b instanceof AbstractC1680b.TimeRow ? (AbstractC1680b.TimeRow) abstractC1680b : null;
        if (timeRow == null || (contentTimeAvailableEntry = timeRow.getContentTimeAvailableEntry()) == null) {
            return;
        }
        for (Object obj : payloads) {
            if (C4448t.a(obj, "payload_change_avaiable_offers_show")) {
                c.TimeSelectViewHolder timeSelectViewHolder = (c.TimeSelectViewHolder) holder;
                p337za.q<ContentTimeAvailableEntry, ? extends List<ContentTimeRangeEntry>> qVar = this.availableTimeRanges;
                if (qVar == null || (listK = qVar.d()) == null) {
                    listK = C4423q.k();
                }
                timeSelectViewHolder.f(listK);
            } else if (C4448t.a(obj, "payload_change_avaiable_offers_hide")) {
                ((c.TimeSelectViewHolder) holder).f(C4423q.k());
            } else if (C4448t.a(obj, "payload_change_selected_offer")) {
                ((c.TimeSelectViewHolder) holder).g(contentTimeAvailableEntry, this.availableTimeRanges, this.selectedRange);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public c onCreateViewHolder(ViewGroup parent, int viewType) {
        C4448t.f(parent, "parent");
        if (viewType == 1001) {
            H3 h3D = H3.D(LayoutInflater.from(parent.getContext()));
            C4448t.e(h3D, "inflate(...)");
            h3D.o().setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
            return new c.HeaderViewHolder(h3D);
        }
        if (viewType != 1002) {
            throw new Resources.NotFoundException("ViewType not found.");
        }
        Context context = parent.getContext();
        C4448t.e(context, "getContext(...)");
        w wVar = new w(context, null, 0, 6, null);
        wVar.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        c.TimeSelectViewHolder timeSelectViewHolder = new c.TimeSelectViewHolder(wVar);
        TextView timeSelectHeader = wVar.getBinding().f53980x;
        C4448t.e(timeSelectHeader, "timeSelectHeader");
        timeSelectHeader.setOnClickListener(new d(timeSelectHeader, this, timeSelectViewHolder));
        wVar.getTimeRangeAdapter().v(this.onTimeSelectedListener);
        wVar.setOnRangeDisplay(this.onRangeDisplay);
        return timeSelectViewHolder;
    }
}
