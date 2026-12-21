package p258t9;

import Ka.a;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.domain.data.ServiceSpot;
import jp.tokyodisneyresort.portalapp.ui.common.HorizontalLabelLayoutView;
import jp.tokyodisneyresort.portalapp.utils.C4382l;
import jp.tokyodisneyresort.portalapp.utils.Z;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p337za.G;
import p337za.k;

/* JADX INFO: compiled from: OtherTabRecyclerAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 ?2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0004\u0016\"*\u001cB\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\u000b\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001c\u0010\u001e\u001a\n \u001b*\u0004\u0018\u00010\u001a0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR6\u0010(\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001f8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\"\u0010,\u001a\u00020)8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R*\u00101\u001a\u00020)2\u0006\u0010!\u001a\u00020)8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b0\u0010+\u001a\u0004\b1\u0010-\"\u0004\b2\u0010/R(\u0010:\u001a\b\u0012\u0004\u0012\u00020\u000f038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R(\u0010>\u001a\b\u0012\u0004\u0012\u00020\u000f038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b;\u00105\u001a\u0004\b<\u00107\"\u0004\b=\u00109¨\u0006@"}, d2 = {"Lt9/d;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Landroidx/recyclerview/widget/RecyclerView$F;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$F;", "holder", "position", "Lza/G;", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$F;I)V", "getItemCount", "()I", "getItemViewType", "(I)I", "a", "Landroid/content/Context;", "m", "()Landroid/content/Context;", "Landroid/view/LayoutInflater;", "kotlin.jvm.PlatformType", "b", "Landroid/view/LayoutInflater;", "layoutInflater", "", "Ljp/tokyodisneyresort/portalapp/domain/data/ServiceSpot;", "value", "c", "Ljava/util/List;", "getList", "()Ljava/util/List;", "r", "(Ljava/util/List;)V", "list", "", "d", "Z", "isShowFooter", "()Z", "u", "(Z)V", "e", "isInPark", "q", "Lkotlin/Function0;", "f", "LKa/a;", "getOnBbqReservationSelectListener", "()LKa/a;", "t", "(LKa/a;)V", "onBbqReservationSelectListener", "g", "getMoreClickListener", "s", "moreClickListener", "h", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class d extends RecyclerView.h<RecyclerView.F> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final LayoutInflater layoutInflater;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private List<? extends ServiceSpot> list;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private boolean isShowFooter;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private boolean isInPark;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private a<G> onBbqReservationSelectListener;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private a<G> moreClickListener;

    /* JADX INFO: compiled from: OtherTabRecyclerAdapter.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lt9/d$b;", "Landroidx/recyclerview/widget/RecyclerView$F;", "Landroid/view/View;", "view", "<init>", "(Lt9/d;Landroid/view/View;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class b extends RecyclerView.F {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ d f54469a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(d dVar, View view) {
            super(view);
            C4448t.f(view, "view");
            this.f54469a = dVar;
        }
    }

    /* JADX INFO: compiled from: OtherTabRecyclerAdapter.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001b\u0010\u000b\u001a\u00020\u00068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u001b\u0010\u0010\u001a\u00020\f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\b\u001a\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0014\u001a\u00020\u00028FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\b\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lt9/d$c;", "Landroidx/recyclerview/widget/RecyclerView$F;", "Landroid/view/View;", "view", "<init>", "(Lt9/d;Landroid/view/View;)V", "Ljp/tokyodisneyresort/portalapp/ui/common/HorizontalLabelLayoutView;", "a", "Lza/k;", "f", "()Ljp/tokyodisneyresort/portalapp/ui/common/HorizontalLabelLayoutView;", "labelLayout", "Landroid/widget/TextView;", "b", "g", "()Landroid/widget/TextView;", "outParkMessage", "c", "e", "()Landroid/view/View;", "divider", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class c extends RecyclerView.F {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final k labelLayout;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final k outParkMessage;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final k divider;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ d f54473d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(d dVar, View view) {
            super(view);
            C4448t.f(view, "view");
            this.f54473d = dVar;
            this.labelLayout = C4382l.f(this, R$id.layout_label);
            this.outParkMessage = C4382l.f(this, R$id.out_park_message);
            this.divider = C4382l.f(this, R$id.header_divider);
        }

        public final View e() {
            return (View) this.divider.getValue();
        }

        public final HorizontalLabelLayoutView f() {
            return (HorizontalLabelLayoutView) this.labelLayout.getValue();
        }

        public final TextView g() {
            return (TextView) this.outParkMessage.getValue();
        }
    }

    /* JADX INFO: renamed from: t9.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: OtherTabRecyclerAdapter.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lt9/d$d;", "Landroidx/recyclerview/widget/RecyclerView$F;", "Lt9/t;", "view", "<init>", "(Lt9/d;Lt9/t;)V", "Ljp/tokyodisneyresort/portalapp/domain/data/ServiceSpot;", "serviceSpot", "Lza/G;", "e", "(Ljp/tokyodisneyresort/portalapp/domain/data/ServiceSpot;)V", "a", "Lt9/t;", "getView", "()Lt9/t;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class C0500d extends RecyclerView.F {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final t view;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ d f54475b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0500d(d dVar, t view) {
            super(view);
            C4448t.f(view, "view");
            this.f54475b = dVar;
            this.view = view;
        }

        public final void e(ServiceSpot serviceSpot) {
            C4448t.f(serviceSpot, "serviceSpot");
            this.view.setServiceSpot(serviceSpot);
        }
    }

    public d(Context context) {
        C4448t.f(context, "context");
        this.context = context;
        this.layoutInflater = LayoutInflater.from(context);
        this.list = C4423q.k();
        this.onBbqReservationSelectListener = new a() { // from class: t9.b
            @Override // Ka.a
            public final Object invoke() {
                return d.o();
            }
        };
        this.moreClickListener = new a() { // from class: t9.c
            @Override // Ka.a
            public final Object invoke() {
                return d.n();
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G n() {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G o() {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G p(d dVar) {
        dVar.onBbqReservationSelectListener.invoke();
        return G.f62060a;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* JADX INFO: renamed from: getItemCount */
    public int getGlobalSize() {
        if (!this.isInPark) {
            return 1;
        }
        int size = this.list.size();
        return this.isShowFooter ? size + 2 : size + 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public int getItemViewType(int position) {
        if (position < 1) {
            return 0;
        }
        return position <= this.list.size() ? 1 : 2;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final Context getContext() {
        return this.context;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public void onBindViewHolder(RecyclerView.F holder, int position) {
        C4448t.f(holder, "holder");
        if (holder instanceof c) {
            c cVar = (c) holder;
            cVar.e().setVisibility(this.isInPark ? 0 : 8);
            cVar.g().setVisibility(this.isInPark ? 8 : 0);
        } else if (holder instanceof C0500d) {
            ((C0500d) holder).e(this.list.get(position - 1));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public RecyclerView.F onCreateViewHolder(ViewGroup parent, int viewType) {
        C4448t.f(parent, "parent");
        if (viewType == 0) {
            View viewInflate = this.layoutInflater.inflate(R$layout.layout_other_tab_header, parent, false);
            C4448t.e(viewInflate, "inflate(...)");
            c cVar = new c(this, viewInflate);
            HorizontalLabelLayoutView horizontalLabelLayoutViewF = cVar.f();
            horizontalLabelLayoutViewF.setLeftClickListener(new a() { // from class: t9.a
                @Override // Ka.a
                public final Object invoke() {
                    return d.p(this.f54460a);
                }
            });
            horizontalLabelLayoutViewF.H();
            return cVar;
        }
        if (viewType == 1) {
            return new C0500d(this, new t(this.context, null, 0, 6, null));
        }
        if (viewType != 2) {
            throw new IllegalArgumentException("not support view_type:" + viewType);
        }
        View viewInflate2 = this.layoutInflater.inflate(R$layout.list_item_more_footer, parent, false);
        C4448t.e(viewInflate2, "inflate(...)");
        b bVar = new b(this, viewInflate2);
        View itemView = bVar.itemView;
        C4448t.e(itemView, "itemView");
        itemView.setOnClickListener(new Z(this.moreClickListener));
        return bVar;
    }

    public final void q(boolean z10) {
        if (this.isInPark == z10) {
            return;
        }
        this.isInPark = z10;
        notifyDataSetChanged();
    }

    public final void r(List<? extends ServiceSpot> value) {
        C4448t.f(value, "value");
        if (C4448t.a(this.list, value)) {
            return;
        }
        if (this.list.isEmpty() || value.size() != this.list.size() + 5 || !this.isShowFooter) {
            this.list = value;
            notifyDataSetChanged();
        } else {
            int size = this.list.size();
            this.list = value;
            notifyItemRangeInserted(size + 1, 5);
        }
    }

    public final void s(a<G> aVar) {
        C4448t.f(aVar, "<set-?>");
        this.moreClickListener = aVar;
    }

    public final void t(a<G> aVar) {
        C4448t.f(aVar, "<set-?>");
        this.onBbqReservationSelectListener = aVar;
    }

    public final void u(boolean z10) {
        this.isShowFooter = z10;
    }
}
