package Q8;

import U7.C1940p;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.utils.M;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;
import p079za.G;
import x7.V7;

/* JADX INFO: compiled from: ContentTimeRangeRecyclerAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 &2\u0012\u0012\u0004\u0012\u00020\u0002\u0012\b\u0012\u00060\u0003R\u00020\u00000\u0001:\u0002'\u0017B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\n\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u000f\u001a\u00020\u000e2\n\u0010\f\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\r\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J1\u0010\u0014\u001a\u00020\u000e2\n\u0010\f\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\r\u001a\u00020\b2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R.\u0010\u001d\u001a\u0004\u0018\u00010\u00022\b\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR.\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000e0\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$¨\u0006("}, d2 = {"LQ8/e;", "Landroidx/recyclerview/widget/q;", "LQ8/c;", "LQ8/e$c;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "t", "(Landroid/view/ViewGroup;I)LQ8/e$c;", "holder", "position", "Lza/G;", "r", "(LQ8/e$c;I)V", "", "", "payloads", "s", "(LQ8/e$c;ILjava/util/List;)V", "value", "c", "LQ8/c;", "getSelectedRange", "()LQ8/c;", "w", "(LQ8/c;)V", "selectedRange", "Lkotlin/Function1;", "d", "LKa/l;", "q", "()LKa/l;", "v", "(LKa/l;)V", "onTimeRangeSelectedListener", "e", "b", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class e extends androidx.recyclerview.widget.q<ContentTimeRangeEntry, c> {
    private static final a f = new a();

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private ContentTimeRangeEntry selectedRange;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private Ka.l<? super ContentTimeRangeEntry, G> onTimeRangeSelectedListener;

    /* JADX INFO: compiled from: ContentTimeRangeRecyclerAdapter.kt */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\b\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0007¨\u0006\t"}, d2 = {"Q8/e$a", "Landroidx/recyclerview/widget/h$f;", "LQ8/c;", "oldItem", "newItem", "", "e", "(LQ8/c;LQ8/c;)Z", "d", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class a extends androidx.recyclerview.widget.h.f<ContentTimeRangeEntry> {
        a() {
        }

        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean a(ContentTimeRangeEntry oldItem, ContentTimeRangeEntry newItem) {
            C1346t.f(oldItem, "oldItem");
            C1346t.f(newItem, "newItem");
            return oldItem.a(newItem, TimeUnit.MINUTES);
        }

        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public boolean b(ContentTimeRangeEntry oldItem, ContentTimeRangeEntry newItem) {
            C1346t.f(oldItem, "oldItem");
            C1346t.f(newItem, "newItem");
            return C1940p.f(oldItem.getStartDate(), newItem.getStartDate(), TimeUnit.MINUTES);
        }
    }

    /* JADX INFO: compiled from: ContentTimeRangeRecyclerAdapter.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"LQ8/e$c;", "Landroidx/recyclerview/widget/RecyclerView$F;", "Lx7/V7;", "binding", "<init>", "(LQ8/e;Lx7/V7;)V", "LQ8/c;", "entry", "Lza/G;", "e", "(LQ8/c;)V", "bindEntry", "selectedEntry", "f", "(LQ8/c;LQ8/c;)V", "a", "Lx7/V7;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public final class c extends RecyclerView.F {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final V7 binding;
        final /* synthetic */ e b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(e eVar, V7 binding) {
            super(binding.o());
            C1346t.f(binding, "binding");
            this.b = eVar;
            this.binding = binding;
        }

        public final void e(ContentTimeRangeEntry entry) {
            C1346t.f(entry, "entry");
            Date startDate = entry.getStartDate();
            String string = ((RecyclerView.F) this).itemView.getContext().getString(R.string.label_time);
            C1346t.e(string, "getString(...)");
            String strA = M.a(startDate, string);
            Date endDate = entry.getEndDate();
            String string2 = ((RecyclerView.F) this).itemView.getContext().getString(R.string.label_time);
            C1346t.e(string2, "getString(...)");
            this.binding.w.setText(((RecyclerView.F) this).itemView.getContext().getString(R.string.label_fastpass_time_format, strA, M.a(endDate, string2)));
        }

        public final void f(ContentTimeRangeEntry bindEntry, ContentTimeRangeEntry selectedEntry) {
            C1346t.f(bindEntry, "bindEntry");
            this.binding.x.setChecked(selectedEntry != null && bindEntry.a(selectedEntry, TimeUnit.MINUTES));
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class d implements View.OnClickListener {
        final /* synthetic */ c b;

        public d(c cVar) {
            this.b = cVar;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Ka.l<ContentTimeRangeEntry, G> lVarQ = e.this.q();
            ContentTimeRangeEntry contentTimeRangeEntryP = e.p(e.this, this.b.getAdapterPosition());
            C1346t.e(contentTimeRangeEntryP, "access$getItem(...)");
            lVarQ.invoke(contentTimeRangeEntryP);
        }
    }

    public e() {
        super(f);
        this.onTimeRangeSelectedListener = new Ka.l() { // from class: Q8.d
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return e.u((ContentTimeRangeEntry) obj);
            }
        };
    }

    public static final /* synthetic */ ContentTimeRangeEntry p(e eVar, int i) {
        return (ContentTimeRangeEntry) eVar.k(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G u(ContentTimeRangeEntry it) {
        C1346t.f(it, "it");
        return G.a;
    }

    public final Ka.l<ContentTimeRangeEntry, G> q() {
        return this.onTimeRangeSelectedListener;
    }

    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(c holder, int position) {
        C1346t.f(holder, "holder");
        Object objK = k(position);
        C1346t.e(objK, "getItem(...)");
        holder.e((ContentTimeRangeEntry) objK);
        Object objK2 = k(position);
        C1346t.e(objK2, "getItem(...)");
        holder.f((ContentTimeRangeEntry) objK2, this.selectedRange);
    }

    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(c holder, int position, List<Object> payloads) {
        C1346t.f(holder, "holder");
        C1346t.f(payloads, "payloads");
        if (!C1321q.X(payloads)) {
            super/*androidx.recyclerview.widget.RecyclerView.h*/.onBindViewHolder(holder, position, payloads);
            return;
        }
        Iterator<T> it = payloads.iterator();
        while (it.hasNext()) {
            if (C1346t.a(it.next(), "payload_change_selected_offer")) {
                Object objK = k(position);
                C1346t.e(objK, "getItem(...)");
                holder.f((ContentTimeRangeEntry) objK, this.selectedRange);
            }
        }
    }

    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public c onCreateViewHolder(ViewGroup parent, int viewType) {
        C1346t.f(parent, "parent");
        V7 v7D = V7.D(LayoutInflater.from(parent.getContext()), parent, false);
        C1346t.e(v7D, "inflate(...)");
        c cVar = new c(this, v7D);
        View itemView = ((RecyclerView.F) cVar).itemView;
        C1346t.e(itemView, "itemView");
        itemView.setOnClickListener(new d(cVar));
        return cVar;
    }

    public final void v(Ka.l<? super ContentTimeRangeEntry, G> lVar) {
        C1346t.f(lVar, "<set-?>");
        this.onTimeRangeSelectedListener = lVar;
    }

    public final void w(ContentTimeRangeEntry contentTimeRangeEntry) {
        if (C1346t.a(this.selectedRange, contentTimeRangeEntry)) {
            return;
        }
        this.selectedRange = contentTimeRangeEntry;
        notifyItemRangeChanged(0, getItemCount(), "payload_change_selected_offer");
    }
}
