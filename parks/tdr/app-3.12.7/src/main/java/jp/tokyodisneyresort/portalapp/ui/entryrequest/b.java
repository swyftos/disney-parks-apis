package jp.tokyodisneyresort.portalapp.ui.entryrequest;

import Ka.l;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Iterator;
import java.util.List;
import p144kotlin.Metadata;
import p144kotlin.NoWhenBranchMatchedException;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p337za.G;

/* JADX INFO: compiled from: EntryRequestTimeRecyclerAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 52\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001fB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\u000b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J-\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u00052\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u000e\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR6\u0010%\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R.\u0010,\u001a\u0004\u0018\u00010\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R.\u00104\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u000f0-8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103¨\u00066"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/entryrequest/b;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Ljp/tokyodisneyresort/portalapp/ui/entryrequest/c;", "<init>", "()V", "", "getItemCount", "()I", "Landroid/view/ViewGroup;", "parent", "viewType", "p", "(Landroid/view/ViewGroup;I)Ljp/tokyodisneyresort/portalapp/ui/entryrequest/c;", "holder", "position", "Lza/G;", "m", "(Ljp/tokyodisneyresort/portalapp/ui/entryrequest/c;I)V", "", "", "payloads", "n", "(Ljp/tokyodisneyresort/portalapp/ui/entryrequest/c;ILjava/util/List;)V", "getItemViewType", "(I)I", "", "getItemId", "(I)J", "", "Ljp/tokyodisneyresort/portalapp/ui/entryrequest/a;", "value", "a", "Ljava/util/List;", "k", "()Ljava/util/List;", "q", "(Ljava/util/List;)V", "items", "b", "Ljp/tokyodisneyresort/portalapp/ui/entryrequest/a;", "getSelectedItem", "()Ljp/tokyodisneyresort/portalapp/ui/entryrequest/a;", "s", "(Ljp/tokyodisneyresort/portalapp/ui/entryrequest/a;)V", "selectedItem", "Lkotlin/Function1;", "c", "LKa/l;", "l", "()LKa/l;", "r", "(LKa/l;)V", "onClickRadioListener", "d", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class b extends RecyclerView.h<c> {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private a selectedItem;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private List<? extends a> items = C4423q.k();

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private l<? super a, G> onClickRadioListener = new l() { // from class: V8.i1
        @Override // Ka.l
        public final Object invoke(Object obj) {
            return jp.tokyodisneyresort.portalapp.ui.entryrequest.b.o((jp.tokyodisneyresort.portalapp.ui.entryrequest.a) obj);
        }
    };

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.entryrequest.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class ViewOnClickListenerC0375b implements View.OnClickListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ c.C0376c f43974b;

        public ViewOnClickListenerC0375b(c.C0376c c0376c) {
            this.f43974b = c0376c;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            b.this.l().invoke(b.this.k().get(this.f43974b.getAdapterPosition()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G o(a it) {
        C4448t.f(it, "it");
        return G.f62060a;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* JADX INFO: renamed from: getItemCount */
    public int getGlobalSize() {
        return this.items.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public long getItemId(int position) {
        return position;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public int getItemViewType(int position) {
        a aVar = this.items.get(position);
        if (aVar instanceof a.Header) {
            return 0;
        }
        if (aVar instanceof a.TimeRow) {
            return 1;
        }
        if (aVar instanceof a.Caution) {
            return 2;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final List<a> k() {
        return this.items;
    }

    public final l<a, G> l() {
        return this.onClickRadioListener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(c holder, int position) {
        C4448t.f(holder, "holder");
        if (holder instanceof c.C0376c) {
            ((c.C0376c) holder).h(this.items.get(position), this.selectedItem);
        }
        holder.g(this.items.get(position));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(c holder, int position, List<Object> payloads) {
        C4448t.f(holder, "holder");
        C4448t.f(payloads, "payloads");
        if (!C4423q.X(payloads)) {
            super.onBindViewHolder(holder, position, payloads);
            return;
        }
        Iterator<T> it = payloads.iterator();
        while (it.hasNext()) {
            if (C4448t.a(it.next(), "payload_change_selected_state") && (holder instanceof c.C0376c)) {
                ((c.C0376c) holder).h(this.items.get(position), this.selectedItem);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public c onCreateViewHolder(ViewGroup parent, int viewType) {
        C4448t.f(parent, "parent");
        if (viewType == 0) {
            return new c.b(parent);
        }
        if (viewType != 1) {
            if (viewType == 2) {
                return new c.a(parent);
            }
            throw new Resources.NotFoundException("ViewType not found.");
        }
        c.C0376c c0376c = new c.C0376c(parent);
        View itemView = c0376c.itemView;
        C4448t.e(itemView, "itemView");
        itemView.setOnClickListener(new ViewOnClickListenerC0375b(c0376c));
        return c0376c;
    }

    public final void q(List<? extends a> value) {
        C4448t.f(value, "value");
        if (C4448t.a(this.items, value)) {
            return;
        }
        this.items = value;
        notifyDataSetChanged();
    }

    public final void r(l<? super a, G> lVar) {
        C4448t.f(lVar, "<set-?>");
        this.onClickRadioListener = lVar;
    }

    public final void s(a aVar) {
        if (C4448t.a(this.selectedItem, aVar)) {
            return;
        }
        this.selectedItem = aVar;
        notifyItemRangeChanged(0, this.items.size(), "payload_change_selected_state");
    }
}
