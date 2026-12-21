package P8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.utils.O;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p256t7.T7;
import p311xa.C5737p;
import p337za.G;

/* JADX INFO: compiled from: ContentTimeRangeRecyclerAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 &2\u0012\u0012\u0004\u0012\u00020\u0002\u0012\b\u0012\u00060\u0003R\u00020\u00000\u0001:\u0002'\u0017B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\n\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u000f\u001a\u00020\u000e2\n\u0010\f\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\r\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J1\u0010\u0014\u001a\u00020\u000e2\n\u0010\f\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\r\u001a\u00020\b2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R.\u0010\u001d\u001a\u0004\u0018\u00010\u00022\b\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR.\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000e0\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$¨\u0006("}, d2 = {"LP8/e;", "Landroidx/recyclerview/widget/q;", "LP8/c;", "LP8/e$c;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "t", "(Landroid/view/ViewGroup;I)LP8/e$c;", "holder", "position", "Lza/G;", "r", "(LP8/e$c;I)V", "", "", "payloads", "s", "(LP8/e$c;ILjava/util/List;)V", "value", "c", "LP8/c;", "getSelectedRange", "()LP8/c;", "w", "(LP8/c;)V", "selectedRange", "Lkotlin/Function1;", "d", "LKa/l;", "q", "()LKa/l;", "v", "(LKa/l;)V", "onTimeRangeSelectedListener", "e", "b", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class e extends androidx.recyclerview.widget.q<ContentTimeRangeEntry, c> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final a f9904f = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private ContentTimeRangeEntry selectedRange;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private Ka.l<? super ContentTimeRangeEntry, G> onTimeRangeSelectedListener;

    /* JADX INFO: compiled from: ContentTimeRangeRecyclerAdapter.kt */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\b\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0007¨\u0006\t"}, d2 = {"P8/e$a", "Landroidx/recyclerview/widget/h$f;", "LP8/c;", "oldItem", "newItem", "", "e", "(LP8/c;LP8/c;)Z", "d", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a extends androidx.recyclerview.widget.h.f<ContentTimeRangeEntry> {
        a() {
        }

        @Override // androidx.recyclerview.widget.h.f
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean a(ContentTimeRangeEntry oldItem, ContentTimeRangeEntry newItem) {
            C4448t.f(oldItem, "oldItem");
            C4448t.f(newItem, "newItem");
            return oldItem.a(newItem, TimeUnit.MINUTES);
        }

        @Override // androidx.recyclerview.widget.h.f
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public boolean b(ContentTimeRangeEntry oldItem, ContentTimeRangeEntry newItem) {
            C4448t.f(oldItem, "oldItem");
            C4448t.f(newItem, "newItem");
            return C5737p.f(oldItem.getStartDate(), newItem.getStartDate(), TimeUnit.MINUTES);
        }
    }

    /* JADX INFO: compiled from: ContentTimeRangeRecyclerAdapter.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"LP8/e$c;", "Landroidx/recyclerview/widget/RecyclerView$F;", "Lt7/T7;", "binding", "<init>", "(LP8/e;Lt7/T7;)V", "LP8/c;", "entry", "Lza/G;", "e", "(LP8/c;)V", "bindEntry", "selectedEntry", "f", "(LP8/c;LP8/c;)V", "a", "Lt7/T7;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class c extends RecyclerView.F {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final T7 binding;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ e f9908b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(e eVar, T7 binding) {
            super(binding.o());
            C4448t.f(binding, "binding");
            this.f9908b = eVar;
            this.binding = binding;
        }

        public final void e(ContentTimeRangeEntry entry) {
            C4448t.f(entry, "entry");
            Date startDate = entry.getStartDate();
            String string = this.itemView.getContext().getString(R$string.label_time);
            C4448t.e(string, "getString(...)");
            String strA = O.a(startDate, string);
            Date endDate = entry.getEndDate();
            String string2 = this.itemView.getContext().getString(R$string.label_time);
            C4448t.e(string2, "getString(...)");
            this.binding.f52884w.setText(this.itemView.getContext().getString(R$string.label_fastpass_time_format, strA, O.a(endDate, string2)));
        }

        public final void f(ContentTimeRangeEntry bindEntry, ContentTimeRangeEntry selectedEntry) {
            C4448t.f(bindEntry, "bindEntry");
            this.binding.f52885x.setChecked(selectedEntry != null && bindEntry.a(selectedEntry, TimeUnit.MINUTES));
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class d implements View.OnClickListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ c f9910b;

        public d(c cVar) {
            this.f9910b = cVar;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Ka.l<ContentTimeRangeEntry, G> lVarQ = e.this.q();
            ContentTimeRangeEntry contentTimeRangeEntryP = e.p(e.this, this.f9910b.getAdapterPosition());
            C4448t.e(contentTimeRangeEntryP, "access$getItem(...)");
            lVarQ.invoke(contentTimeRangeEntryP);
        }
    }

    public e() {
        super(f9904f);
        this.onTimeRangeSelectedListener = new Ka.l() { // from class: P8.d
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return e.u((ContentTimeRangeEntry) obj);
            }
        };
    }

    public static final /* synthetic */ ContentTimeRangeEntry p(e eVar, int i10) {
        return eVar.k(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G u(ContentTimeRangeEntry it) {
        C4448t.f(it, "it");
        return G.f62060a;
    }

    public final Ka.l<ContentTimeRangeEntry, G> q() {
        return this.onTimeRangeSelectedListener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(c holder, int position) {
        C4448t.f(holder, "holder");
        ContentTimeRangeEntry contentTimeRangeEntryK = k(position);
        C4448t.e(contentTimeRangeEntryK, "getItem(...)");
        holder.e(contentTimeRangeEntryK);
        ContentTimeRangeEntry contentTimeRangeEntryK2 = k(position);
        C4448t.e(contentTimeRangeEntryK2, "getItem(...)");
        holder.f(contentTimeRangeEntryK2, this.selectedRange);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(c holder, int position, List<Object> payloads) {
        C4448t.f(holder, "holder");
        C4448t.f(payloads, "payloads");
        if (!C4423q.X(payloads)) {
            super.onBindViewHolder(holder, position, payloads);
            return;
        }
        Iterator<T> it = payloads.iterator();
        while (it.hasNext()) {
            if (C4448t.a(it.next(), "payload_change_selected_offer")) {
                ContentTimeRangeEntry contentTimeRangeEntryK = k(position);
                C4448t.e(contentTimeRangeEntryK, "getItem(...)");
                holder.f(contentTimeRangeEntryK, this.selectedRange);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public c onCreateViewHolder(ViewGroup parent, int viewType) {
        C4448t.f(parent, "parent");
        T7 t7D = T7.D(LayoutInflater.from(parent.getContext()), parent, false);
        C4448t.e(t7D, "inflate(...)");
        c cVar = new c(this, t7D);
        View itemView = cVar.itemView;
        C4448t.e(itemView, "itemView");
        itemView.setOnClickListener(new d(cVar));
        return cVar;
    }

    public final void v(Ka.l<? super ContentTimeRangeEntry, G> lVar) {
        C4448t.f(lVar, "<set-?>");
        this.onTimeRangeSelectedListener = lVar;
    }

    public final void w(ContentTimeRangeEntry contentTimeRangeEntry) {
        if (C4448t.a(this.selectedRange, contentTimeRangeEntry)) {
            return;
        }
        this.selectedRange = contentTimeRangeEntry;
        notifyItemRangeChanged(0, getGlobalSize(), "payload_change_selected_offer");
    }
}
