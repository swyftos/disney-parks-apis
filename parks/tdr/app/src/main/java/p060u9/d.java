package p060u9;

import Ka.a;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.data.ServiceSpot;
import jp.tokyodisneyresort.portalapp.ui.common.HorizontalLabelLayoutView;
import jp.tokyodisneyresort.portalapp.utils.C1287j;
import jp.tokyodisneyresort.portalapp.utils.X;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;
import p079za.G;
import p079za.k;

/* JADX INFO: compiled from: OtherTabRecyclerAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 ?2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0004\u0016\"*\u001cB\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\u000b\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001c\u0010\u001e\u001a\n \u001b*\u0004\u0018\u00010\u001a0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR6\u0010(\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001f8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\"\u0010,\u001a\u00020)8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R*\u00101\u001a\u00020)2\u0006\u0010!\u001a\u00020)8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b0\u0010+\u001a\u0004\b1\u0010-\"\u0004\b2\u0010/R(\u0010:\u001a\b\u0012\u0004\u0012\u00020\u000f038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R(\u0010>\u001a\b\u0012\u0004\u0012\u00020\u000f038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b;\u00105\u001a\u0004\b<\u00107\"\u0004\b=\u00109¨\u0006@"}, d2 = {"Lu9/d;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Landroidx/recyclerview/widget/RecyclerView$F;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$F;", "holder", "position", "Lza/G;", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$F;I)V", "getItemCount", "()I", "getItemViewType", "(I)I", "a", "Landroid/content/Context;", "m", "()Landroid/content/Context;", "Landroid/view/LayoutInflater;", "kotlin.jvm.PlatformType", "b", "Landroid/view/LayoutInflater;", "layoutInflater", "", "Ljp/tokyodisneyresort/portalapp/domain/data/ServiceSpot;", "value", "c", "Ljava/util/List;", "getList", "()Ljava/util/List;", "r", "(Ljava/util/List;)V", "list", "", "d", "Z", "isShowFooter", "()Z", "u", "(Z)V", "e", "isInPark", "q", "Lkotlin/Function0;", "f", "LKa/a;", "getOnBbqReservationSelectListener", "()LKa/a;", "t", "(LKa/a;)V", "onBbqReservationSelectListener", "g", "getMoreClickListener", "s", "moreClickListener", "h", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class d extends RecyclerView.h<RecyclerView.F> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final LayoutInflater layoutInflater;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private List<? extends ServiceSpot> list;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private boolean isShowFooter;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private boolean isInPark;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private a<G> onBbqReservationSelectListener;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private a<G> moreClickListener;

    /* JADX INFO: compiled from: OtherTabRecyclerAdapter.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lu9/d$b;", "Landroidx/recyclerview/widget/RecyclerView$F;", "Landroid/view/View;", "view", "<init>", "(Lu9/d;Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public final class b extends RecyclerView.F {
        final /* synthetic */ d a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(d dVar, View view) {
            super(view);
            C1346t.f(view, "view");
            this.a = dVar;
        }
    }

    /* JADX INFO: compiled from: OtherTabRecyclerAdapter.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001b\u0010\u000b\u001a\u00020\u00068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u001b\u0010\u0010\u001a\u00020\f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\b\u001a\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0014\u001a\u00020\u00028FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\b\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lu9/d$c;", "Landroidx/recyclerview/widget/RecyclerView$F;", "Landroid/view/View;", "view", "<init>", "(Lu9/d;Landroid/view/View;)V", "Ljp/tokyodisneyresort/portalapp/ui/common/HorizontalLabelLayoutView;", "a", "Lza/k;", "f", "()Ljp/tokyodisneyresort/portalapp/ui/common/HorizontalLabelLayoutView;", "labelLayout", "Landroid/widget/TextView;", "b", "g", "()Landroid/widget/TextView;", "outParkMessage", "c", "e", "()Landroid/view/View;", "divider", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public final class c extends RecyclerView.F {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final k labelLayout;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final k outParkMessage;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final k divider;
        final /* synthetic */ d d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(d dVar, View view) {
            super(view);
            C1346t.f(view, "view");
            this.d = dVar;
            this.labelLayout = C1287j.f(this, R.id.layout_label);
            this.outParkMessage = C1287j.f(this, R.id.out_park_message);
            this.divider = C1287j.f(this, R.id.header_divider);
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

    /* JADX INFO: renamed from: u9.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: OtherTabRecyclerAdapter.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lu9/d$d;", "Landroidx/recyclerview/widget/RecyclerView$F;", "Lu9/t;", "view", "<init>", "(Lu9/d;Lu9/t;)V", "Ljp/tokyodisneyresort/portalapp/domain/data/ServiceSpot;", "serviceSpot", "Lza/G;", "e", "(Ljp/tokyodisneyresort/portalapp/domain/data/ServiceSpot;)V", "a", "Lu9/t;", "getView", "()Lu9/t;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public final class C0189d extends RecyclerView.F {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final t view;
        final /* synthetic */ d b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0189d(d dVar, t view) {
            super(view);
            C1346t.f(view, "view");
            this.b = dVar;
            this.view = view;
        }

        public final void e(ServiceSpot serviceSpot) {
            C1346t.f(serviceSpot, "serviceSpot");
            this.view.setServiceSpot(serviceSpot);
        }
    }

    public d(Context context) {
        C1346t.f(context, "context");
        this.context = context;
        this.layoutInflater = LayoutInflater.from(context);
        this.list = C1321q.k();
        this.onBbqReservationSelectListener = new a() { // from class: u9.b
            @Override // Ka.a
            public final Object invoke() {
                return d.o();
            }
        };
        this.moreClickListener = new a() { // from class: u9.c
            @Override // Ka.a
            public final Object invoke() {
                return d.n();
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G n() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G o() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G p(d dVar) {
        dVar.onBbqReservationSelectListener.invoke();
        return G.a;
    }

    public int getItemCount() {
        if (!this.isInPark) {
            return 1;
        }
        int size = this.list.size();
        return this.isShowFooter ? size + 2 : size + 1;
    }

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

    public void onBindViewHolder(RecyclerView.F holder, int position) {
        C1346t.f(holder, "holder");
        if (holder instanceof c) {
            c cVar = (c) holder;
            cVar.e().setVisibility(this.isInPark ? 0 : 8);
            cVar.g().setVisibility(this.isInPark ? 8 : 0);
        } else if (holder instanceof C0189d) {
            ((C0189d) holder).e(this.list.get(position - 1));
        }
    }

    public RecyclerView.F onCreateViewHolder(ViewGroup parent, int viewType) {
        C1346t.f(parent, "parent");
        if (viewType == 0) {
            View viewInflate = this.layoutInflater.inflate(R.layout.layout_other_tab_header, parent, false);
            C1346t.e(viewInflate, "inflate(...)");
            c cVar = new c(this, viewInflate);
            HorizontalLabelLayoutView horizontalLabelLayoutViewF = cVar.f();
            horizontalLabelLayoutViewF.setLeftClickListener(new a() { // from class: u9.a
                @Override // Ka.a
                public final Object invoke() {
                    return d.p(this.a);
                }
            });
            horizontalLabelLayoutViewF.G();
            return cVar;
        }
        if (viewType == 1) {
            return new C0189d(this, new t(this.context, null, 0, 6, null));
        }
        if (viewType != 2) {
            throw new IllegalArgumentException("not support view_type:" + viewType);
        }
        View viewInflate2 = this.layoutInflater.inflate(R.layout.list_item_more_footer, parent, false);
        C1346t.e(viewInflate2, "inflate(...)");
        b bVar = new b(this, viewInflate2);
        View itemView = ((RecyclerView.F) bVar).itemView;
        C1346t.e(itemView, "itemView");
        itemView.setOnClickListener(new X(this.moreClickListener));
        return bVar;
    }

    public final void q(boolean z) {
        if (this.isInPark == z) {
            return;
        }
        this.isInPark = z;
        notifyDataSetChanged();
    }

    public final void r(List<? extends ServiceSpot> value) {
        C1346t.f(value, "value");
        if (C1346t.a(this.list, value)) {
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
        C1346t.f(aVar, "<set-?>");
        this.moreClickListener = aVar;
    }

    public final void t(a<G> aVar) {
        C1346t.f(aVar, "<set-?>");
        this.onBbqReservationSelectListener = aVar;
    }

    public final void u(boolean z) {
        this.isShowFooter = z;
    }
}
