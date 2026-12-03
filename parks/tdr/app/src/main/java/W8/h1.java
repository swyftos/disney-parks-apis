package W8;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.data.TicketGroupTicketV3;
import jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7;
import jp.tokyodisneyresort.portalapp.ui.main.my.z4;
import jp.tokyodisneyresort.portalapp.utils.C1287j;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: EntryRequestTicketSelectRecyclerAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 V2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003+$\u001dB\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J-\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u00072\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H\u0016¢\u0006\u0004\b\u0015\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R6\u0010*\u001a\b\u0012\u0004\u0012\u00020\"0!2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0!8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R6\u0010.\u001a\b\u0012\u0004\u0012\u00020\"0!2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0!8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010%\u001a\u0004\b,\u0010'\"\u0004\b-\u0010)R6\u00102\u001a\b\u0012\u0004\u0012\u00020\"0!2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0!8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b/\u0010%\u001a\u0004\b0\u0010'\"\u0004\b1\u0010)R\"\u0010:\u001a\u0002038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R.\u0010B\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\u00140;8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR(\u0010J\u001a\b\u0012\u0004\u0012\u00020\u00140C8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR\"\u0010N\u001a\u00020K8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bL\u0010M\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR\u0014\u0010U\u001a\u00020R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010T¨\u0006W"}, d2 = {"LW8/h1;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Landroidx/recyclerview/widget/RecyclerView$F;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "getItemCount", "()I", "position", "", "getItemId", "(I)J", "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$F;", "holder", "Lza/G;", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$F;I)V", "", "", "payloads", "(Landroidx/recyclerview/widget/RecyclerView$F;ILjava/util/List;)V", "getItemViewType", "(I)I", "a", "Landroid/content/Context;", "l", "()Landroid/content/Context;", "", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupTicketV3;", "value", "b", "Ljava/util/List;", "q", "()Ljava/util/List;", "y", "(Ljava/util/List;)V", "tickets", "c", "p", "x", "selectedTickets", "d", "n", "u", "errorTickets", "", "e", "Ljava/lang/String;", "m", "()Ljava/lang/String;", "t", "(Ljava/lang/String;)V", "encryptTicketNo", "Lkotlin/Function1;", "f", "LKa/l;", "o", "()LKa/l;", "w", "(LKa/l;)V", "onSelectTicketListener", "Lkotlin/Function0;", "g", "LKa/a;", "getOnClickScanListener", "()LKa/a;", "v", "(LKa/a;)V", "onClickScanListener", "", "h", "Z", "isNeedScan", "()Z", "setNeedScan", "(Z)V", "Landroid/view/LayoutInflater;", "i", "Landroid/view/LayoutInflater;", "inflater", "j", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class h1 extends RecyclerView.h<RecyclerView.F> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private List<? extends TicketGroupTicketV3> tickets;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private List<? extends TicketGroupTicketV3> selectedTickets;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private List<? extends TicketGroupTicketV3> errorTickets;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private String encryptTicketNo;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private Ka.l<? super TicketGroupTicketV3, p079za.G> onSelectTicketListener;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private Ka.a<p079za.G> onClickScanListener;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private boolean isNeedScan;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final LayoutInflater inflater;

    /* JADX INFO: compiled from: EntryRequestTicketSelectRecyclerAdapter.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"LW8/h1$b;", "Landroidx/recyclerview/widget/RecyclerView$F;", "Landroid/view/View;", "view", "<init>", "(LW8/h1;Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public final class b extends RecyclerView.F {
        final /* synthetic */ h1 a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(h1 h1Var, View view) {
            super(view);
            C1346t.f(view, "view");
            this.a = h1Var;
        }
    }

    /* JADX INFO: compiled from: EntryRequestTicketSelectRecyclerAdapter.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0015\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001b\u0010\u0018\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0012\u001a\u0004\b\u0017\u0010\u0014R\u001b\u0010\u001b\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u0012\u001a\u0004\b\u001a\u0010\u0014R\u001b\u0010\u001f\u001a\u00020\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\u0012\u001a\u0004\b\u001d\u0010\u001eR\u001b\u0010#\u001a\u00020 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\u0012\u001a\u0004\b!\u0010\"¨\u0006$"}, d2 = {"LW8/h1$c;", "Landroidx/recyclerview/widget/RecyclerView$F;", "Landroid/view/View;", "view", "<init>", "(LW8/h1;Landroid/view/View;)V", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupTicketV3;", "ticket", "Lza/G;", "e", "(Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupTicketV3;)V", "f", "a", "Landroid/view/View;", "getView", "()Landroid/view/View;", "Landroid/widget/TextView;", "b", "Lza/k;", "i", "()Landroid/widget/TextView;", "nameText", "c", "h", "descriptionText", "d", "j", "ticketNo", "Landroid/widget/CheckBox;", "g", "()Landroid/widget/CheckBox;", "checkBox", "Landroid/widget/ImageView;", "k", "()Landroid/widget/ImageView;", "unavailableCheckImage", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public final class c extends RecyclerView.F {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final View view;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final p079za.k nameText;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final p079za.k descriptionText;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private final p079za.k ticketNo;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private final p079za.k checkBox;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        private final p079za.k unavailableCheckImage;
        final /* synthetic */ h1 g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(h1 h1Var, View view) {
            super(view);
            C1346t.f(view, "view");
            this.g = h1Var;
            this.view = view;
            this.nameText = C1287j.f(this, R.id.name);
            this.descriptionText = C1287j.f(this, R.id.description);
            this.ticketNo = C1287j.f(this, R.id.ticket_no);
            this.checkBox = C1287j.f(this, R.id.check_box);
            this.unavailableCheckImage = C1287j.f(this, R.id.unavailable_check);
        }

        private final CheckBox g() {
            return (CheckBox) this.checkBox.getValue();
        }

        private final TextView h() {
            return (TextView) this.descriptionText.getValue();
        }

        private final TextView i() {
            return (TextView) this.nameText.getValue();
        }

        private final TextView j() {
            return (TextView) this.ticketNo.getValue();
        }

        private final ImageView k() {
            return (ImageView) this.unavailableCheckImage.getValue();
        }

        public final void e(TicketGroupTicketV3 ticket) {
            C1346t.f(ticket, "ticket");
            TicketInfoV7 ticketInfoV7Bn = ticket.bn();
            String strGi = ticketInfoV7Bn != null ? ticketInfoV7Bn.Gi() : null;
            TextView textViewI = i();
            if (strGi == null || strGi.length() <= 0) {
                strGi = this.g.getContext().getString(R.string.label_fastpass_nickname_empty);
                C1346t.c(strGi);
            }
            textViewI.setText(strGi);
            TextView textViewH = h();
            TicketInfoV7 ticketInfoV7Bn2 = ticket.bn();
            U7.d1.j(textViewH, ticketInfoV7Bn2 != null ? U7.e1.e(ticketInfoV7Bn2, this.g.getContext()) : null);
            TextView textViewJ = j();
            TicketInfoV7 ticketInfoV7Bn3 = ticket.bn();
            textViewJ.setText(ticketInfoV7Bn3 != null ? U7.e1.f(ticketInfoV7Bn3) : null);
            boolean zContains = this.g.n().contains(ticket);
            g().setVisibility(zContains ? 4 : 0);
            k().setVisibility(zContains ? 0 : 4);
            g().setChecked(this.g.p().contains(ticket));
            if (C1346t.a(ticket.Zm(), this.g.getEncryptTicketNo())) {
                U7.q1.H(this.view, R.animator.fade_in, 0, 0, null, null, 28, null);
                this.g.t("");
            }
        }

        public final void f(TicketGroupTicketV3 ticket) {
            C1346t.f(ticket, "ticket");
            g().setChecked(this.g.p().contains(ticket));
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
            if (h1.this.n().contains(h1.this.q().get(this.b.getAdapterPosition()))) {
                return;
            }
            h1.this.o().invoke(h1.this.q().get(this.b.getAdapterPosition()));
        }
    }

    public h1(Context context) {
        C1346t.f(context, "context");
        this.context = context;
        this.tickets = C1321q.k();
        this.selectedTickets = C1321q.k();
        this.errorTickets = C1321q.k();
        this.encryptTicketNo = "";
        this.onSelectTicketListener = new Ka.l() { // from class: W8.f1
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return h1.s((TicketGroupTicketV3) obj);
            }
        };
        this.onClickScanListener = new Ka.a() { // from class: W8.g1
            @Override // Ka.a
            public final Object invoke() {
                return h1.r();
            }
        };
        this.isNeedScan = true;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        C1346t.e(layoutInflaterFrom, "from(...)");
        this.inflater = layoutInflaterFrom;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G r() {
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G s(TicketGroupTicketV3 it) {
        C1346t.f(it, "it");
        return p079za.G.a;
    }

    public int getItemCount() {
        boolean z = this.isNeedScan;
        int size = this.tickets.size();
        return z ? size + 1 : size;
    }

    public long getItemId(int position) {
        return position;
    }

    public int getItemViewType(int position) {
        return (position == this.tickets.size() && this.isNeedScan) ? 2 : 1;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final Context getContext() {
        return this.context;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final String getEncryptTicketNo() {
        return this.encryptTicketNo;
    }

    public final List<TicketGroupTicketV3> n() {
        return this.errorTickets;
    }

    public final Ka.l<TicketGroupTicketV3, p079za.G> o() {
        return this.onSelectTicketListener;
    }

    public void onBindViewHolder(RecyclerView.F holder, int position) {
        C1346t.f(holder, "holder");
        if (holder instanceof c) {
            ((c) holder).e(this.tickets.get(position));
        } else {
            boolean z = holder instanceof b;
        }
    }

    public RecyclerView.F onCreateViewHolder(ViewGroup parent, int viewType) {
        C1346t.f(parent, "parent");
        if (viewType == 1) {
            View viewInflate = this.inflater.inflate(R.layout.list_item_select_ticket, parent, false);
            C1346t.e(viewInflate, "inflate(...)");
            c cVar = new c(this, viewInflate);
            View itemView = ((RecyclerView.F) cVar).itemView;
            C1346t.e(itemView, "itemView");
            itemView.setOnClickListener(new d(cVar));
            return cVar;
        }
        if (viewType != 2) {
            return new c(this, new z4(this.context, null, 0, 6, null));
        }
        View viewInflate2 = this.inflater.inflate(R.layout.list_item_ticket_scan, parent, false);
        C1346t.e(viewInflate2, "inflate(...)");
        b bVar = new b(this, viewInflate2);
        View itemView2 = ((RecyclerView.F) bVar).itemView;
        C1346t.e(itemView2, "itemView");
        itemView2.setOnClickListener(new jp.tokyodisneyresort.portalapp.utils.X(this.onClickScanListener));
        return bVar;
    }

    public final List<TicketGroupTicketV3> p() {
        return this.selectedTickets;
    }

    public final List<TicketGroupTicketV3> q() {
        return this.tickets;
    }

    public final void t(String str) {
        C1346t.f(str, "<set-?>");
        this.encryptTicketNo = str;
    }

    public final void u(List<? extends TicketGroupTicketV3> value) {
        C1346t.f(value, "value");
        if (C1346t.a(this.errorTickets, value)) {
            return;
        }
        this.errorTickets = value;
        notifyDataSetChanged();
    }

    public final void v(Ka.a<p079za.G> aVar) {
        C1346t.f(aVar, "<set-?>");
        this.onClickScanListener = aVar;
    }

    public final void w(Ka.l<? super TicketGroupTicketV3, p079za.G> lVar) {
        C1346t.f(lVar, "<set-?>");
        this.onSelectTicketListener = lVar;
    }

    public final void x(List<? extends TicketGroupTicketV3> value) {
        C1346t.f(value, "value");
        if (C1346t.a(this.selectedTickets, value)) {
            return;
        }
        this.selectedTickets = value;
        notifyItemRangeChanged(0, this.tickets.size(), "payload_change_selected_state");
    }

    public final void y(List<? extends TicketGroupTicketV3> value) {
        C1346t.f(value, "value");
        if (C1346t.a(this.tickets, value)) {
            return;
        }
        this.tickets = value;
        notifyDataSetChanged();
    }

    public void onBindViewHolder(RecyclerView.F holder, int position, List<Object> payloads) {
        Object next;
        C1346t.f(holder, "holder");
        C1346t.f(payloads, "payloads");
        if (C1321q.X(payloads)) {
            Iterator<T> it = payloads.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!C1346t.a(next, "payload_change_selected_state"));
            if (next != null) {
                c cVar = holder instanceof c ? (c) holder : null;
                if (cVar != null) {
                    cVar.f(this.tickets.get(position));
                    return;
                }
                return;
            }
            return;
        }
        super.onBindViewHolder(holder, position, payloads);
    }
}
