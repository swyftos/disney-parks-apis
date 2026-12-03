package Q8;

import U7.d1;
import U7.q1;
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
import jp.tokyodisneyresort.portalapp.utils.Z;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.NoWhenBranchMatchedException;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p079za.G;
import x7.J3;

/* JADX INFO: compiled from: ContentTimeSelectRecyclerAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 O2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u001cPB\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J-\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\b2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0018\u0010\u0019R6\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00020\u001a2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00020\u001a8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!RR\u0010,\u001a\u0016\u0012\u0004\u0012\u00020$\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0\u001a\u0018\u00010#2\u001a\u0010\u001b\u001a\u0016\u0012\u0004\u0012\u00020$\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0\u001a\u0018\u00010#8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R.\u00103\u001a\u0004\u0018\u00010%2\b\u0010\u001b\u001a\u0004\u0018\u00010%8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R.\u0010:\u001a\u0004\u0018\u00010$2\b\u0010\u001b\u001a\u0004\u0018\u00010$8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R.\u0010B\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u000e0;8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR.\u0010F\u001a\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u000e0;8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bC\u0010=\u001a\u0004\bD\u0010?\"\u0004\bE\u0010AR(\u0010N\u001a\b\u0012\u0004\u0012\u00020\u000e0G8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010M¨\u0006Q"}, d2 = {"LQ8/A;", "Landroidx/recyclerview/widget/q;", "LQ8/b;", "LQ8/A$c;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "x", "(Landroid/view/ViewGroup;I)LQ8/A$c;", "holder", "position", "Lza/G;", "v", "(LQ8/A$c;I)V", "", "", "payloads", "w", "(LQ8/A$c;ILjava/util/List;)V", "getItemViewType", "(I)I", "getItemCount", "()I", "", "value", "c", "Ljava/util/List;", "s", "()Ljava/util/List;", "B", "(Ljava/util/List;)V", "items", "Lza/q;", "LQ8/a;", "LQ8/c;", "d", "Lza/q;", "r", "()Lza/q;", "A", "(Lza/q;)V", "availableTimeRanges", "e", "LQ8/c;", "getSelectedRange", "()LQ8/c;", "G", "(LQ8/c;)V", "selectedRange", "f", "LQ8/a;", "getSelectedError", "()LQ8/a;", "F", "(LQ8/a;)V", "selectedError", "Lkotlin/Function1;", "g", "LKa/l;", "t", "()LKa/l;", "C", "(LKa/l;)V", "onAvailableSelectedListener", "h", "getOnTimeSelectedListener", "E", "onTimeSelectedListener", "Lkotlin/Function0;", "i", "LKa/a;", "getOnRangeDisplay", "()LKa/a;", "D", "(LKa/a;)V", "onRangeDisplay", "j", "b", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class A extends androidx.recyclerview.widget.q<AbstractC0400b, c> {
    private static final a k = new a();

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private List<? extends AbstractC0400b> items;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private p079za.q<ContentTimeAvailableEntry, ? extends List<ContentTimeRangeEntry>> availableTimeRanges;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private ContentTimeRangeEntry selectedRange;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private ContentTimeAvailableEntry selectedError;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private Ka.l<? super ContentTimeAvailableEntry, G> onAvailableSelectedListener;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private Ka.l<? super ContentTimeRangeEntry, G> onTimeSelectedListener;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private Ka.a<G> onRangeDisplay;

    /* JADX INFO: compiled from: ContentTimeSelectRecyclerAdapter.kt */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\b\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0007¨\u0006\t"}, d2 = {"Q8/A$a", "Landroidx/recyclerview/widget/h$f;", "LQ8/b;", "oldItem", "newItem", "", "e", "(LQ8/b;LQ8/b;)Z", "d", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class a extends androidx.recyclerview.widget.h.f<AbstractC0400b> {
        a() {
        }

        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean a(AbstractC0400b oldItem, AbstractC0400b newItem) {
            C1346t.f(oldItem, "oldItem");
            C1346t.f(newItem, "newItem");
            return C1346t.a(oldItem, newItem);
        }

        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public boolean b(AbstractC0400b oldItem, AbstractC0400b newItem) {
            C1346t.f(oldItem, "oldItem");
            C1346t.f(newItem, "newItem");
            return oldItem.hashCode() == newItem.hashCode();
        }
    }

    /* JADX INFO: compiled from: ContentTimeSelectRecyclerAdapter.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0006\u0007B\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0002\b\t¨\u0006\n"}, d2 = {"LQ8/A$c;", "Landroidx/recyclerview/widget/RecyclerView$F;", "Landroid/view/View;", "view", "<init>", "(Landroid/view/View;)V", "a", "b", "LQ8/A$c$a;", "LQ8/A$c$b;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static abstract class c extends RecyclerView.F {

        /* JADX INFO: renamed from: Q8.A$c$a, reason: from toString */
        /* JADX INFO: compiled from: ContentTimeSelectRecyclerAdapter.kt */
        @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"LQ8/A$c$a;", "LQ8/A$c;", "Lx7/J3;", "binding", "<init>", "(Lx7/J3;)V", "LQ8/b;", "standbyPassTimeItem", "Lza/G;", "e", "(LQ8/b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lx7/J3;", "getBinding", "()Lx7/J3;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final /* data */ class HeaderViewHolder extends c {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            private final J3 binding;

            /* JADX WARN: Illegal instructions before constructor call */
            public HeaderViewHolder(J3 binding) {
                C1346t.f(binding, "binding");
                View viewO = binding.o();
                C1346t.e(viewO, "getRoot(...)");
                super(viewO, null);
                this.binding = binding;
            }

            public final void e(AbstractC0400b standbyPassTimeItem) {
                O8.c contentFacilityInfo;
                P7.a aVarL4;
                C1346t.f(standbyPassTimeItem, "standbyPassTimeItem");
                AbstractC0400b.Header header = standbyPassTimeItem instanceof AbstractC0400b.Header ? (AbstractC0400b.Header) standbyPassTimeItem : null;
                if (header == null || (contentFacilityInfo = header.getContentFacilityInfo()) == null || (aVarL4 = contentFacilityInfo.L4()) == null) {
                    return;
                }
                this.binding.w.setVisibility(4);
                TextView titleText = this.binding.y;
                C1346t.e(titleText, "titleText");
                d1.j(titleText, aVarL4.getName());
                this.binding.x.J(aVarL4.mh(), aVarL4.K6(), header.getCategoryType().getSelectedIconRes());
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof HeaderViewHolder) && C1346t.a(this.binding, ((HeaderViewHolder) other).binding);
            }

            public int hashCode() {
                return this.binding.hashCode();
            }

            public String toString() {
                return "HeaderViewHolder(binding=" + this.binding + ")";
            }
        }

        /* JADX INFO: renamed from: Q8.A$c$b, reason: from toString */
        /* JADX INFO: compiled from: ContentTimeSelectRecyclerAdapter.kt */
        @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J1\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u001a\u0010\u000b\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0018\u00010\b¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u0010\u001a\u00020\f2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u0010\u0010\u0011J;\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00062\u001a\u0010\u0013\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0018\u00010\b2\b\u0010\u0014\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dHÖ\u0003¢\u0006\u0004\b \u0010!R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%¨\u0006&"}, d2 = {"LQ8/A$c$b;", "LQ8/A$c;", "LQ8/w;", "view", "<init>", "(LQ8/w;)V", "LQ8/a;", "availableTime", "Lza/q;", "", "LQ8/c;", "availableOffer", "Lza/G;", "e", "(LQ8/a;Lza/q;)V", "offers", "f", "(Ljava/util/List;)V", "availableHour", "availableOffers", "selectedOffer", "g", "(LQ8/a;Lza/q;LQ8/c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "LQ8/w;", "getView", "()LQ8/w;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final /* data */ class TimeSelectViewHolder extends c {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            private final w view;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public TimeSelectViewHolder(w view) {
                super(view, null);
                C1346t.f(view, "view");
                this.view = view;
            }

            public final void e(ContentTimeAvailableEntry availableTime, p079za.q<ContentTimeAvailableEntry, ? extends List<ContentTimeRangeEntry>> availableOffer) {
                C1346t.f(availableTime, "availableTime");
                List<ContentTimeRangeEntry> listD = C1346t.a(availableOffer != null ? availableOffer.c() : null, availableTime) ? availableOffer.d() : C1321q.k();
                this.view.setAvailableTime(availableTime);
                this.view.setTimeRange(listD);
                this.view.setHasSelectedError(!availableTime.getAvailable());
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof TimeSelectViewHolder) && C1346t.a(this.view, ((TimeSelectViewHolder) other).view);
            }

            public final void f(List<ContentTimeRangeEntry> offers) {
                C1346t.f(offers, "offers");
                this.view.setTimeRange(offers);
            }

            public final void g(ContentTimeAvailableEntry availableHour, p079za.q<ContentTimeAvailableEntry, ? extends List<ContentTimeRangeEntry>> availableOffers, ContentTimeRangeEntry selectedOffer) {
                C1346t.f(availableHour, "availableHour");
                if (!C1346t.a(availableHour, availableOffers != null ? availableOffers.c() : null)) {
                    selectedOffer = null;
                }
                this.view.setSelectedRange(selectedOffer);
            }

            public int hashCode() {
                return this.view.hashCode();
            }

            public String toString() {
                return "TimeSelectViewHolder(view=" + this.view + ")";
            }
        }

        public /* synthetic */ c(View view, C1338k c1338k) {
            this(view);
        }

        private c(View view) {
            super(view);
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class d implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ A b;
        final /* synthetic */ c.TimeSelectViewHolder c;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a implements Ka.l<Long, G> {
            final /* synthetic */ View a;
            final /* synthetic */ d b;

            public a(View view, d dVar) {
                this.a = view;
                this.b = dVar;
            }

            public final void a(Long l) {
                this.a.setOnClickListener(this.b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l) {
                a(l);
                return G.a;
            }
        }

        public d(View view, A a2, c.TimeSelectViewHolder timeSelectViewHolder) {
            this.a = view;
            this.b = a2;
            this.c = timeSelectViewHolder;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            ContentTimeAvailableEntry contentTimeAvailableEntry;
            this.a.setOnClickListener(null);
            Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new Z(new a(this.a, this)));
            AbstractC0400b abstractC0400b = this.b.s().get(this.c.getAdapterPosition());
            AbstractC0400b.TimeRow timeRow = abstractC0400b instanceof AbstractC0400b.TimeRow ? (AbstractC0400b.TimeRow) abstractC0400b : null;
            if (timeRow == null || (contentTimeAvailableEntry = timeRow.getContentTimeAvailableEntry()) == null) {
                return;
            }
            p079za.q<ContentTimeAvailableEntry, List<ContentTimeRangeEntry>> qVarR = this.b.r();
            if (C1346t.a(contentTimeAvailableEntry, qVarR != null ? qVarR.c() : null)) {
                return;
            }
            this.b.t().invoke(contentTimeAvailableEntry);
        }
    }

    @o7.a
    public A() {
        super(k);
        this.items = C1321q.k();
        this.onAvailableSelectedListener = new Ka.l() { // from class: Q8.x
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return A.u((ContentTimeAvailableEntry) obj);
            }
        };
        this.onTimeSelectedListener = new Ka.l() { // from class: Q8.y
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return A.z((ContentTimeRangeEntry) obj);
            }
        };
        this.onRangeDisplay = new Ka.a() { // from class: Q8.z
            @Override // Ka.a
            public final Object invoke() {
                return A.y();
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G u(ContentTimeAvailableEntry it) {
        C1346t.f(it, "it");
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G y() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G z(ContentTimeRangeEntry it) {
        C1346t.f(it, "it");
        return G.a;
    }

    public final void A(p079za.q<ContentTimeAvailableEntry, ? extends List<ContentTimeRangeEntry>> qVar) {
        Object obj;
        if (C1346t.a(this.availableTimeRanges, qVar)) {
            return;
        }
        p079za.q<ContentTimeAvailableEntry, ? extends List<ContentTimeRangeEntry>> qVar2 = this.availableTimeRanges;
        this.availableTimeRanges = qVar;
        for (p079za.q qVar3 : C1321q.n(qVar2, qVar)) {
            Iterator<T> it = this.items.iterator();
            while (true) {
                obj = null;
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                AbstractC0400b abstractC0400b = (AbstractC0400b) next;
                AbstractC0400b.TimeRow timeRow = abstractC0400b instanceof AbstractC0400b.TimeRow ? (AbstractC0400b.TimeRow) abstractC0400b : null;
                if (C1346t.a(timeRow != null ? timeRow.getContentTimeAvailableEntry() : null, qVar3 != null ? (ContentTimeAvailableEntry) qVar3.c() : null)) {
                    obj = next;
                    break;
                }
            }
            AbstractC0400b abstractC0400b2 = (AbstractC0400b) obj;
            int iIndexOf = abstractC0400b2 != null ? this.items.indexOf(abstractC0400b2) : -1;
            if (iIndexOf >= 0) {
                notifyItemChanged(iIndexOf, C1346t.a(qVar3, qVar2) ? "payload_change_avaiable_offers_hide" : "payload_change_avaiable_offers_show");
            }
        }
    }

    public final void B(List<? extends AbstractC0400b> value) {
        Object next;
        Date targetDate;
        ContentTimeAvailableEntry contentTimeAvailableEntry;
        C1346t.f(value, "value");
        if (C1346t.a(this.items, value)) {
            return;
        }
        this.items = value;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = value.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            AbstractC0400b abstractC0400b = (AbstractC0400b) it.next();
            AbstractC0400b.TimeRow timeRow = abstractC0400b instanceof AbstractC0400b.TimeRow ? (AbstractC0400b.TimeRow) abstractC0400b : null;
            if (timeRow != null) {
                arrayList.add(timeRow);
            }
        }
        ArrayList arrayList2 = new ArrayList(C1321q.v(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((AbstractC0400b.TimeRow) it2.next()).getContentTimeAvailableEntry());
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
        } while (!C1346t.a(targetDate, contentTimeAvailableEntry != null ? contentTimeAvailableEntry.getTargetDate() : null));
        ContentTimeAvailableEntry contentTimeAvailableEntry2 = (ContentTimeAvailableEntry) next;
        if (contentTimeAvailableEntry2 == null || contentTimeAvailableEntry2.getAvailable()) {
            F(null);
        }
        m(value);
    }

    public final void C(Ka.l<? super ContentTimeAvailableEntry, G> lVar) {
        C1346t.f(lVar, "<set-?>");
        this.onAvailableSelectedListener = lVar;
    }

    public final void D(Ka.a<G> aVar) {
        C1346t.f(aVar, "<set-?>");
        this.onRangeDisplay = aVar;
    }

    public final void E(Ka.l<? super ContentTimeRangeEntry, G> lVar) {
        C1346t.f(lVar, "<set-?>");
        this.onTimeSelectedListener = lVar;
    }

    public final void F(ContentTimeAvailableEntry contentTimeAvailableEntry) {
        Object obj;
        if (C1346t.a(this.selectedError, contentTimeAvailableEntry)) {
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
                AbstractC0400b abstractC0400b = (AbstractC0400b) next;
                AbstractC0400b.TimeRow timeRow = abstractC0400b instanceof AbstractC0400b.TimeRow ? (AbstractC0400b.TimeRow) abstractC0400b : null;
                if (C1346t.a(timeRow != null ? timeRow.getContentTimeAvailableEntry() : null, contentTimeAvailableEntry)) {
                    obj = next;
                    break;
                }
            }
            AbstractC0400b abstractC0400b2 = (AbstractC0400b) obj;
            int iIndexOf = abstractC0400b2 != null ? this.items.indexOf(abstractC0400b2) : -1;
            if (iIndexOf >= 0) {
                notifyItemChanged(iIndexOf);
            }
        }
    }

    public final void G(ContentTimeRangeEntry contentTimeRangeEntry) {
        if (C1346t.a(this.selectedRange, contentTimeRangeEntry)) {
            return;
        }
        this.selectedRange = contentTimeRangeEntry;
        notifyItemRangeChanged(0, getItemCount(), "payload_change_selected_offer");
    }

    public int getItemCount() {
        return this.items.size();
    }

    public int getItemViewType(int position) {
        AbstractC0400b abstractC0400b = this.items.get(position);
        if (abstractC0400b instanceof AbstractC0400b.Header) {
            return 1001;
        }
        if (abstractC0400b instanceof AbstractC0400b.TimeRow) {
            return 1002;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final p079za.q<ContentTimeAvailableEntry, List<ContentTimeRangeEntry>> r() {
        return this.availableTimeRanges;
    }

    public final List<AbstractC0400b> s() {
        return this.items;
    }

    public final Ka.l<ContentTimeAvailableEntry, G> t() {
        return this.onAvailableSelectedListener;
    }

    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(c holder, int position) {
        ContentTimeAvailableEntry contentTimeAvailableEntry;
        C1346t.f(holder, "holder");
        if (holder instanceof c.HeaderViewHolder) {
            ((c.HeaderViewHolder) holder).e(this.items.get(position));
            return;
        }
        if (!(holder instanceof c.TimeSelectViewHolder)) {
            throw new NoWhenBranchMatchedException();
        }
        AbstractC0400b abstractC0400b = this.items.get(position);
        AbstractC0400b.TimeRow timeRow = abstractC0400b instanceof AbstractC0400b.TimeRow ? (AbstractC0400b.TimeRow) abstractC0400b : null;
        if (timeRow == null || (contentTimeAvailableEntry = timeRow.getContentTimeAvailableEntry()) == null) {
            return;
        }
        c.TimeSelectViewHolder timeSelectViewHolder = (c.TimeSelectViewHolder) holder;
        timeSelectViewHolder.e(contentTimeAvailableEntry, this.availableTimeRanges);
        timeSelectViewHolder.g(contentTimeAvailableEntry, this.availableTimeRanges, this.selectedRange);
    }

    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(c holder, int position, List<Object> payloads) {
        ContentTimeAvailableEntry contentTimeAvailableEntry;
        List<ContentTimeRangeEntry> listK;
        C1346t.f(holder, "holder");
        C1346t.f(payloads, "payloads");
        if (!C1321q.X(payloads) || !(holder instanceof c.TimeSelectViewHolder)) {
            super/*androidx.recyclerview.widget.RecyclerView.h*/.onBindViewHolder(holder, position, payloads);
            return;
        }
        AbstractC0400b abstractC0400b = this.items.get(position);
        AbstractC0400b.TimeRow timeRow = abstractC0400b instanceof AbstractC0400b.TimeRow ? (AbstractC0400b.TimeRow) abstractC0400b : null;
        if (timeRow == null || (contentTimeAvailableEntry = timeRow.getContentTimeAvailableEntry()) == null) {
            return;
        }
        for (Object obj : payloads) {
            if (C1346t.a(obj, "payload_change_avaiable_offers_show")) {
                c.TimeSelectViewHolder timeSelectViewHolder = (c.TimeSelectViewHolder) holder;
                p079za.q<ContentTimeAvailableEntry, ? extends List<ContentTimeRangeEntry>> qVar = this.availableTimeRanges;
                if (qVar == null || (listK = qVar.d()) == null) {
                    listK = C1321q.k();
                }
                timeSelectViewHolder.f(listK);
            } else if (C1346t.a(obj, "payload_change_avaiable_offers_hide")) {
                ((c.TimeSelectViewHolder) holder).f(C1321q.k());
            } else if (C1346t.a(obj, "payload_change_selected_offer")) {
                ((c.TimeSelectViewHolder) holder).g(contentTimeAvailableEntry, this.availableTimeRanges, this.selectedRange);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [Q8.w, android.view.View] */
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public c onCreateViewHolder(ViewGroup parent, int viewType) {
        C1346t.f(parent, "parent");
        if (viewType == 1001) {
            J3 j3D = J3.D(LayoutInflater.from(parent.getContext()));
            C1346t.e(j3D, "inflate(...)");
            j3D.o().setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
            return new c.HeaderViewHolder(j3D);
        }
        if (viewType != 1002) {
            throw new Resources.NotFoundException("ViewType not found.");
        }
        Context context = parent.getContext();
        C1346t.e(context, "getContext(...)");
        ?? wVar = new w(context, null, 0, 6, null);
        wVar.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        c.TimeSelectViewHolder timeSelectViewHolder = new c.TimeSelectViewHolder(wVar);
        TextView timeSelectHeader = wVar.getBinding().x;
        C1346t.e(timeSelectHeader, "timeSelectHeader");
        timeSelectHeader.setOnClickListener(new d(timeSelectHeader, this, timeSelectViewHolder));
        wVar.getTimeRangeAdapter().v(this.onTimeSelectedListener);
        wVar.setOnRangeDisplay(this.onRangeDisplay);
        return timeSelectViewHolder;
    }
}
