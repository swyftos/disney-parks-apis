package jp.tokyodisneyresort.portalapp.ui.premieraccess;

import Ka.l;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import jp.tokyodisneyresort.portalapp.ui.premieraccess.c;
import jp.tokyodisneyresort.portalapp.ui.premieraccess.d;
import p144kotlin.Metadata;
import p144kotlin.NoWhenBranchMatchedException;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p337za.G;

/* JADX INFO: compiled from: PremierAccessRecyclerAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 ;2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001eB\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\r\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J-\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u00072\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0010\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R6\u0010+\u001a\b\u0012\u0004\u0012\u00020#0\"2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\"8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R.\u00102\u001a\u0004\u0018\u00010#2\b\u0010$\u001a\u0004\u0018\u00010#8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R.\u0010:\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\u0011038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109¨\u0006<"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/premieraccess/d;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Ljp/tokyodisneyresort/portalapp/ui/premieraccess/b;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "getItemCount", "()I", "Landroid/view/ViewGroup;", "parent", "viewType", "p", "(Landroid/view/ViewGroup;I)Ljp/tokyodisneyresort/portalapp/ui/premieraccess/b;", "holder", "position", "Lza/G;", "m", "(Ljp/tokyodisneyresort/portalapp/ui/premieraccess/b;I)V", "", "", "payloads", "n", "(Ljp/tokyodisneyresort/portalapp/ui/premieraccess/b;ILjava/util/List;)V", "getItemViewType", "(I)I", "", "getItemId", "(I)J", "a", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "", "Ljp/tokyodisneyresort/portalapp/ui/premieraccess/c;", "value", "b", "Ljava/util/List;", "k", "()Ljava/util/List;", "q", "(Ljava/util/List;)V", "items", "c", "Ljp/tokyodisneyresort/portalapp/ui/premieraccess/c;", "getSelectedItem", "()Ljp/tokyodisneyresort/portalapp/ui/premieraccess/c;", "s", "(Ljp/tokyodisneyresort/portalapp/ui/premieraccess/c;)V", "selectedItem", "Lkotlin/Function1;", "d", "LKa/l;", "l", "()LKa/l;", "r", "(LKa/l;)V", "onClickRadioListener", "e", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class d extends RecyclerView.h<jp.tokyodisneyresort.portalapp.ui.premieraccess.b> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private List<? extends jp.tokyodisneyresort.portalapp.ui.premieraccess.c> items;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private jp.tokyodisneyresort.portalapp.ui.premieraccess.c selectedItem;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private l<? super jp.tokyodisneyresort.portalapp.ui.premieraccess.c, G> onClickRadioListener;

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class b implements View.OnClickListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ jp.tokyodisneyresort.portalapp.ui.premieraccess.b.C0423b f46248b;

        public b(jp.tokyodisneyresort.portalapp.ui.premieraccess.b.C0423b c0423b) {
            this.f46248b = c0423b;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            d.this.l().invoke(d.this.k().get(this.f46248b.getBindingAdapterPosition()));
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class c implements View.OnClickListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ jp.tokyodisneyresort.portalapp.ui.premieraccess.b.a f46250b;

        public c(jp.tokyodisneyresort.portalapp.ui.premieraccess.b.a aVar) {
            this.f46250b = aVar;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            d.this.l().invoke(d.this.k().get(this.f46250b.getBindingAdapterPosition()));
        }
    }

    public d(Context context) {
        C4448t.f(context, "context");
        this.context = context;
        this.items = C4423q.k();
        this.onClickRadioListener = new l() { // from class: ha.J0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return d.o((c) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G o(jp.tokyodisneyresort.portalapp.ui.premieraccess.c it) {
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
        jp.tokyodisneyresort.portalapp.ui.premieraccess.c cVar = this.items.get(position);
        if (cVar instanceof jp.tokyodisneyresort.portalapp.ui.premieraccess.c.TimeView) {
            return 0;
        }
        if (cVar instanceof jp.tokyodisneyresort.portalapp.ui.premieraccess.c.AreaView) {
            return 1;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final List<jp.tokyodisneyresort.portalapp.ui.premieraccess.c> k() {
        return this.items;
    }

    public final l<jp.tokyodisneyresort.portalapp.ui.premieraccess.c, G> l() {
        return this.onClickRadioListener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(jp.tokyodisneyresort.portalapp.ui.premieraccess.b holder, int position) {
        C4448t.f(holder, "holder");
        if (holder instanceof jp.tokyodisneyresort.portalapp.ui.premieraccess.b.C0423b) {
            ((jp.tokyodisneyresort.portalapp.ui.premieraccess.b.C0423b) holder).h(this.items.get(position), this.selectedItem);
        } else {
            if (!(holder instanceof jp.tokyodisneyresort.portalapp.ui.premieraccess.b.a)) {
                throw new NoWhenBranchMatchedException();
            }
            ((jp.tokyodisneyresort.portalapp.ui.premieraccess.b.a) holder).h(this.items.get(position), this.selectedItem);
        }
        holder.g(this.items.get(position));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(jp.tokyodisneyresort.portalapp.ui.premieraccess.b holder, int position, List<Object> payloads) {
        C4448t.f(holder, "holder");
        C4448t.f(payloads, "payloads");
        if (!C4423q.X(payloads)) {
            super.onBindViewHolder(holder, position, payloads);
            return;
        }
        for (Object obj : payloads) {
            if (C4448t.a(obj, "payload_change_selected_state") && (holder instanceof jp.tokyodisneyresort.portalapp.ui.premieraccess.b.a)) {
                ((jp.tokyodisneyresort.portalapp.ui.premieraccess.b.a) holder).h(this.items.get(position), this.selectedItem);
            }
            if (C4448t.a(obj, "payload_change_selected_state") && (holder instanceof jp.tokyodisneyresort.portalapp.ui.premieraccess.b.C0423b)) {
                ((jp.tokyodisneyresort.portalapp.ui.premieraccess.b.C0423b) holder).h(this.items.get(position), this.selectedItem);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public jp.tokyodisneyresort.portalapp.ui.premieraccess.b onCreateViewHolder(ViewGroup parent, int viewType) {
        C4448t.f(parent, "parent");
        if (viewType == 0) {
            jp.tokyodisneyresort.portalapp.ui.premieraccess.b.C0423b c0423b = new jp.tokyodisneyresort.portalapp.ui.premieraccess.b.C0423b(parent, this.context);
            View itemView = c0423b.itemView;
            C4448t.e(itemView, "itemView");
            itemView.setOnClickListener(new b(c0423b));
            return c0423b;
        }
        if (viewType != 1) {
            throw new IllegalArgumentException("Unknown ViewType : " + viewType);
        }
        jp.tokyodisneyresort.portalapp.ui.premieraccess.b.a aVar = new jp.tokyodisneyresort.portalapp.ui.premieraccess.b.a(parent, this.context);
        View itemView2 = aVar.itemView;
        C4448t.e(itemView2, "itemView");
        itemView2.setOnClickListener(new c(aVar));
        return aVar;
    }

    public final void q(List<? extends jp.tokyodisneyresort.portalapp.ui.premieraccess.c> value) {
        C4448t.f(value, "value");
        if (C4448t.a(this.items, value)) {
            return;
        }
        this.items = value;
        notifyDataSetChanged();
    }

    public final void r(l<? super jp.tokyodisneyresort.portalapp.ui.premieraccess.c, G> lVar) {
        C4448t.f(lVar, "<set-?>");
        this.onClickRadioListener = lVar;
    }

    public final void s(jp.tokyodisneyresort.portalapp.ui.premieraccess.c cVar) {
        if (C4448t.a(this.selectedItem, cVar)) {
            return;
        }
        this.selectedItem = cVar;
        notifyItemRangeChanged(0, this.items.size(), "payload_change_selected_state");
    }
}
