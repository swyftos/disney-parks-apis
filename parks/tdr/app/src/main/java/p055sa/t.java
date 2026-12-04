package p055sa;

import Ka.a;
import Ka.l;
import U7.c1;
import U7.d1;
import U7.e1;
import U7.q1;
import Ua.s;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.data.TicketGroupTicketV3;
import jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7;
import jp.tokyodisneyresort.portalapp.ui.main.my.z4;
import jp.tokyodisneyresort.portalapp.utils.C1287j;
import jp.tokyodisneyresort.portalapp.utils.X;
import n0.J;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;
import p079za.G;
import p079za.k;

/* JADX INFO: compiled from: TpsTicketSelectRecyclerAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 R2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003+$\u001dB\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J-\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u00072\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H\u0016¢\u0006\u0004\b\u0015\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R6\u0010*\u001a\b\u0012\u0004\u0012\u00020\"0!2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0!8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R.\u00101\u001a\u0004\u0018\u00010\"2\b\u0010#\u001a\u0004\u0018\u00010\"8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\"\u00109\u001a\u0002028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R.\u0010A\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\u00140:8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R(\u0010I\u001a\b\u0012\u0004\u0012\u00020\u00140B8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR.\u0010M\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00140:8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bJ\u0010<\u001a\u0004\bK\u0010>\"\u0004\bL\u0010@R\u0014\u0010Q\u001a\u00020N8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010P¨\u0006S"}, d2 = {"Lsa/t;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Landroidx/recyclerview/widget/RecyclerView$F;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "getItemCount", "()I", "position", "", "getItemId", "(I)J", "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$F;", "holder", "Lza/G;", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$F;I)V", "", "", "payloads", "(Landroidx/recyclerview/widget/RecyclerView$F;ILjava/util/List;)V", "getItemViewType", "(I)I", "a", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupTicketV3;", "value", "b", "Ljava/util/List;", "getTickets", "()Ljava/util/List;", "x", "(Ljava/util/List;)V", "tickets", "c", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupTicketV3;", "getSelectedTicket", "()Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupTicketV3;", "w", "(Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupTicketV3;)V", "selectedTicket", "", "d", "Ljava/lang/String;", "getScannedTicketNo", "()Ljava/lang/String;", "v", "(Ljava/lang/String;)V", "scannedTicketNo", "Lkotlin/Function1;", "e", "LKa/l;", "getOnSelectTicketListener", "()LKa/l;", "u", "(LKa/l;)V", "onSelectTicketListener", "Lkotlin/Function0;", "f", "LKa/a;", "getOnClickScanListener", "()LKa/a;", "s", "(LKa/a;)V", "onClickScanListener", "g", "n", "t", "onScannedAnimation", "Landroid/view/LayoutInflater;", "h", "Landroid/view/LayoutInflater;", "inflater", "i", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class t extends RecyclerView.h<RecyclerView.F> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private List<? extends TicketGroupTicketV3> tickets;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private TicketGroupTicketV3 selectedTicket;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private String scannedTicketNo;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private l<? super TicketGroupTicketV3, G> onSelectTicketListener;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private a<G> onClickScanListener;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private l<? super Integer, G> onScannedAnimation;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final LayoutInflater inflater;

    /* JADX INFO: compiled from: TpsTicketSelectRecyclerAdapter.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lsa/t$b;", "Landroidx/recyclerview/widget/RecyclerView$F;", "Landroid/view/View;", "view", "<init>", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b extends RecyclerView.F {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(View view) {
            super(view);
            C1346t.f(view, "view");
        }
    }

    /* JADX INFO: compiled from: TpsTicketSelectRecyclerAdapter.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\f\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\f\u0010\u000bR\u001c\u0010\u0011\u001a\n \u000e*\u0004\u0018\u00010\r0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0017\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001b\u0010\u001c\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u001a\u0010\u001bR\u001b\u0010\u001f\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u0014\u001a\u0004\b\u001e\u0010\u001bR\u001b\u0010!\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u0014\u001a\u0004\b \u0010\u001b¨\u0006\""}, d2 = {"Lsa/t$c;", "Landroidx/recyclerview/widget/RecyclerView$F;", "Landroid/view/View;", "view", "<init>", "(Landroid/view/View;)V", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupTicketV3;", "ticket", "selectedTicket", "Lza/G;", "e", "(Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupTicketV3;Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupTicketV3;)V", "f", "Landroid/content/Context;", "kotlin.jvm.PlatformType", "a", "Landroid/content/Context;", "context", "Landroid/widget/RadioButton;", "b", "Lza/k;", "i", "()Landroid/widget/RadioButton;", "radioButton", "Landroid/widget/TextView;", "c", "h", "()Landroid/widget/TextView;", "nicknameText", "d", "g", "ageAndTicketTypeText", "j", "ticketNoText", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class c extends RecyclerView.F {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final Context context;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final k radioButton;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final k nicknameText;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private final k ageAndTicketTypeText;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private final k ticketNoText;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(View view) {
            super(view);
            C1346t.f(view, "view");
            this.context = view.getContext();
            this.radioButton = C1287j.f(this, R.id.radio_button);
            this.nicknameText = C1287j.f(this, R.id.nickname_text);
            this.ageAndTicketTypeText = C1287j.f(this, R.id.age_and_ticket_name_text);
            this.ticketNoText = C1287j.f(this, R.id.ticket_no_text);
        }

        private final TextView g() {
            return (TextView) this.ageAndTicketTypeText.getValue();
        }

        private final TextView h() {
            return (TextView) this.nicknameText.getValue();
        }

        private final RadioButton i() {
            return (RadioButton) this.radioButton.getValue();
        }

        private final TextView j() {
            return (TextView) this.ticketNoText.getValue();
        }

        /* JADX WARN: Code duplicated, block: B:16:0x0038  */
        public final void e(TicketGroupTicketV3 ticket, TicketGroupTicketV3 selectedTicket) {
            String string;
            C1346t.f(ticket, "ticket");
            TicketInfoV7 ticketInfoV7Bn = ticket.bn();
            if (ticketInfoV7Bn == null) {
                return;
            }
            i().setChecked(C1346t.a(ticket.Zm(), selectedTicket != null ? selectedTicket.Zm() : null));
            TextView textViewH = h();
            String strGi = ticketInfoV7Bn.Gi();
            if (strGi == null) {
                string = this.context.getString(R.string.label_tps_ticket_nickname);
                C1346t.e(string, "getString(...)");
            } else {
                string = s.i0(strGi) ? null : strGi;
                if (string == null) {
                    string = this.context.getString(R.string.label_tps_ticket_nickname);
                    C1346t.e(string, "getString(...)");
                }
            }
            textViewH.setText(string);
            TextView textViewG = g();
            Context context = this.context;
            C1346t.e(context, "context");
            d1.j(textViewG, e1.e(ticketInfoV7Bn, context));
            j().setText(c1.f(ticketInfoV7Bn.eh()));
        }

        public final void f(TicketGroupTicketV3 ticket, TicketGroupTicketV3 selectedTicket) {
            C1346t.f(ticket, "ticket");
            i().setChecked(C1346t.a(ticket.Zm(), selectedTicket != null ? selectedTicket.Zm() : null));
        }
    }

    /* JADX INFO: compiled from: View.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lza/G;", "run", "()V", "<anonymous>"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    public static final class d implements Runnable {
        final /* synthetic */ View a;
        final /* synthetic */ t b;
        final /* synthetic */ int c;

        public d(View view, t tVar, int i) {
            this.a = view;
            this.b = tVar;
            this.c = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            View view = this.a;
            this.b.n().invoke(Integer.valueOf(this.c));
            q1.B(view, 0L, 1, null);
        }
    }

    public t(Context context) {
        C1346t.f(context, "context");
        this.context = context;
        this.tickets = C1321q.k();
        this.scannedTicketNo = "";
        this.onSelectTicketListener = new l() { // from class: sa.q
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return t.r((TicketGroupTicketV3) obj);
            }
        };
        this.onClickScanListener = new a() { // from class: sa.r
            @Override // Ka.a
            public final Object invoke() {
                return t.o();
            }
        };
        this.onScannedAnimation = new l() { // from class: sa.s
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return t.q(((Integer) obj).intValue());
            }
        };
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        C1346t.e(layoutInflaterFrom, "from(...)");
        this.inflater = layoutInflaterFrom;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G o() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void p(t tVar, c cVar, View view) {
        tVar.onSelectTicketListener.invoke(tVar.tickets.get(cVar.getAdapterPosition()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G q(int i) {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G r(TicketGroupTicketV3 it) {
        C1346t.f(it, "it");
        return G.a;
    }

    public int getItemCount() {
        return this.tickets.size() + 1;
    }

    public long getItemId(int position) {
        return position;
    }

    public int getItemViewType(int position) {
        return position == this.tickets.size() ? 2 : 1;
    }

    public final l<Integer, G> n() {
        return this.onScannedAnimation;
    }

    public void onBindViewHolder(RecyclerView.F holder, int position) {
        C1346t.f(holder, "holder");
        if (!(holder instanceof c)) {
            boolean z = holder instanceof b;
            return;
        }
        TicketGroupTicketV3 ticketGroupTicketV3 = this.tickets.get(position);
        boolean zA = C1346t.a(ticketGroupTicketV3.Zm(), this.scannedTicketNo);
        ((c) holder).e(ticketGroupTicketV3, this.selectedTicket);
        if (zA) {
            View itemView = holder.itemView;
            C1346t.e(itemView, "itemView");
            J.a(itemView, new d(itemView, this, position));
        }
    }

    public RecyclerView.F onCreateViewHolder(ViewGroup parent, int viewType) {
        C1346t.f(parent, "parent");
        if (viewType == 1) {
            View viewInflate = this.inflater.inflate(R.layout.list_item_tps_ticket, parent, false);
            C1346t.e(viewInflate, "inflate(...)");
            final c cVar = new c(viewInflate);
            ((RecyclerView.F) cVar).itemView.setOnClickListener(new View.OnClickListener() { // from class: sa.p
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    t.p(this.a, cVar, view);
                }
            });
            return cVar;
        }
        if (viewType != 2) {
            return new c(new z4(this.context, null, 0, 6, null));
        }
        View viewInflate2 = this.inflater.inflate(R.layout.list_item_ticket_scan, parent, false);
        C1346t.e(viewInflate2, "inflate(...)");
        b bVar = new b(viewInflate2);
        View itemView = ((RecyclerView.F) bVar).itemView;
        C1346t.e(itemView, "itemView");
        itemView.setOnClickListener(new X(this.onClickScanListener));
        return bVar;
    }

    public final void s(a<G> aVar) {
        C1346t.f(aVar, "<set-?>");
        this.onClickScanListener = aVar;
    }

    public final void t(l<? super Integer, G> lVar) {
        C1346t.f(lVar, "<set-?>");
        this.onScannedAnimation = lVar;
    }

    public final void u(l<? super TicketGroupTicketV3, G> lVar) {
        C1346t.f(lVar, "<set-?>");
        this.onSelectTicketListener = lVar;
    }

    public final void v(String str) {
        C1346t.f(str, "<set-?>");
        this.scannedTicketNo = str;
    }

    public final void w(TicketGroupTicketV3 ticketGroupTicketV3) {
        if (C1346t.a(this.selectedTicket, ticketGroupTicketV3)) {
            return;
        }
        this.selectedTicket = ticketGroupTicketV3;
        notifyItemRangeChanged(0, this.tickets.size(), "payload_change_selected_state");
    }

    public final void x(List<? extends TicketGroupTicketV3> value) {
        C1346t.f(value, "value");
        if (C1346t.a(this.tickets, value)) {
            return;
        }
        this.tickets = value;
        notifyDataSetChanged();
    }

    public void onBindViewHolder(RecyclerView.F holder, int position, List<Object> payloads) {
        C1346t.f(holder, "holder");
        C1346t.f(payloads, "payloads");
        if (C1321q.X(payloads)) {
            Iterator<T> it = payloads.iterator();
            while (it.hasNext()) {
                if (C1346t.a(it.next(), "payload_change_selected_state") && (holder instanceof c)) {
                    ((c) holder).f(this.tickets.get(position), this.selectedTicket);
                }
            }
            return;
        }
        super.onBindViewHolder(holder, position, payloads);
    }
}
