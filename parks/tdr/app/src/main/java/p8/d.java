package P8;

import O7.N;
import U7.d1;
import U7.e1;
import U7.q1;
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
import jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7;
import jp.tokyodisneyresort.portalapp.ui.main.my.z4;
import jp.tokyodisneyresort.portalapp.utils.C1287j;
import jp.tokyodisneyresort.portalapp.utils.X;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;
import p079za.G;

/* JADX INFO: compiled from: TicketSelectAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u001f2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003+$\u001dB\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J-\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u00072\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H\u0016¢\u0006\u0004\b\u0015\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R6\u0010*\u001a\b\u0012\u0004\u0012\u00020\"0!2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0!8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R6\u0010.\u001a\b\u0012\u0004\u0012\u00020\"0!2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0!8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010%\u001a\u0004\b,\u0010'\"\u0004\b-\u0010)R6\u00102\u001a\b\u0012\u0004\u0012\u00020\"0!2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0!8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b/\u0010%\u001a\u0004\b0\u0010'\"\u0004\b1\u0010)R.\u0010:\u001a\u0004\u0018\u0001032\b\u0010#\u001a\u0004\u0018\u0001038\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R.\u0010B\u001a\u0004\u0018\u00010;2\b\u0010#\u001a\u0004\u0018\u00010;8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\"\u0010J\u001a\u00020C8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR.\u0010R\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\u00140K8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bL\u0010M\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR(\u0010Z\u001a\b\u0012\u0004\u0012\u00020\u00140S8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bT\u0010U\u001a\u0004\bV\u0010W\"\u0004\bX\u0010YR\"\u0010^\u001a\u00020[8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_\"\u0004\b`\u0010aR\u0014\u0010e\u001a\u00020b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bc\u0010d¨\u0006f"}, d2 = {"LP8/d;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Landroidx/recyclerview/widget/RecyclerView$F;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "getItemCount", "()I", "position", "", "getItemId", "(I)J", "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$F;", "holder", "Lza/G;", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$F;I)V", "", "", "payloads", "(Landroidx/recyclerview/widget/RecyclerView$F;ILjava/util/List;)V", "getItemViewType", "(I)I", "a", "Landroid/content/Context;", "l", "()Landroid/content/Context;", "", "Lp8/a;", "value", "b", "Ljava/util/List;", "q", "()Ljava/util/List;", "A", "(Ljava/util/List;)V", "tickets", "c", "p", "z", "selectedTickets", "d", "n", "v", "errorTickets", "LO7/N;", "e", "LO7/N;", "getParkType", "()LO7/N;", "y", "(LO7/N;)V", "parkType", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "f", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "getCategory", "()Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "t", "(Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;)V", "category", "", "g", "Ljava/lang/String;", "m", "()Ljava/lang/String;", "u", "(Ljava/lang/String;)V", "encryptTicketNo", "Lkotlin/Function1;", "h", "LKa/l;", "o", "()LKa/l;", "x", "(LKa/l;)V", "onSelectTicketListener", "Lkotlin/Function0;", "i", "LKa/a;", "getOnClickScanListener", "()LKa/a;", "w", "(LKa/a;)V", "onClickScanListener", "", "j", "Z", "isNeedScan", "()Z", "setNeedScan", "(Z)V", "Landroid/view/LayoutInflater;", "k", "Landroid/view/LayoutInflater;", "inflater", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class d extends RecyclerView.h<RecyclerView.F> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private List<? extends p8.a> tickets;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private List<? extends p8.a> selectedTickets;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private List<? extends p8.a> errorTickets;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private N parkType;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b category;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private String encryptTicketNo;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private Ka.l<? super p8.a, G> onSelectTicketListener;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private Ka.a<G> onClickScanListener;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private boolean isNeedScan;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final LayoutInflater inflater;

    /* JADX INFO: compiled from: TicketSelectAdapter.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"LP8/d$b;", "Landroidx/recyclerview/widget/RecyclerView$F;", "Landroid/view/View;", "view", "<init>", "(LP8/d;Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public final class b extends RecyclerView.F {
        final /* synthetic */ d a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(d dVar, View view) {
            super(view);
            C1346t.f(view, "view");
            this.a = dVar;
        }
    }

    /* JADX INFO: compiled from: TicketSelectAdapter.kt */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J)\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001b\u0010\u001b\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001b\u0010\u001e\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u0018\u001a\u0004\b\u001d\u0010\u001aR\u001b\u0010!\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010\u0018\u001a\u0004\b \u0010\u001aR\u001b\u0010%\u001a\u00020\"8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u0018\u001a\u0004\b#\u0010$R\u001b\u0010)\u001a\u00020&8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0018\u001a\u0004\b'\u0010(R\u001b\u0010+\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010\u0018\u001a\u0004\b*\u0010\u001a¨\u0006,"}, d2 = {"LP8/d$c;", "Landroidx/recyclerview/widget/RecyclerView$F;", "Landroid/view/View;", "view", "<init>", "(LP8/d;Landroid/view/View;)V", "Lp8/a;", "fastPassTicket", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "categoryType", "LO7/N;", "parkType", "Lza/G;", "e", "(Lp8/a;Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;LO7/N;)V", "ticket", "f", "(Lp8/a;)V", "a", "Landroid/view/View;", "getView", "()Landroid/view/View;", "Landroid/widget/TextView;", "b", "Lza/k;", "i", "()Landroid/widget/TextView;", "nameText", "c", "h", "descriptionText", "d", "k", "ticketNo", "Landroid/widget/CheckBox;", "g", "()Landroid/widget/CheckBox;", "checkBox", "Landroid/widget/ImageView;", "l", "()Landroid/widget/ImageView;", "unavailableCheckImage", "j", "nextSelectionTimeText", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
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

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        private final p079za.k nextSelectionTimeText;
        final /* synthetic */ d h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(d dVar, View view) {
            super(view);
            C1346t.f(view, "view");
            this.h = dVar;
            this.view = view;
            this.nameText = C1287j.f(this, R.id.name);
            this.descriptionText = C1287j.f(this, R.id.description);
            this.ticketNo = C1287j.f(this, R.id.ticket_no);
            this.checkBox = C1287j.f(this, R.id.check_box);
            this.unavailableCheckImage = C1287j.f(this, R.id.unavailable_check);
            this.nextSelectionTimeText = C1287j.f(this, R.id.next_selection_time);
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
            return (TextView) this.nextSelectionTimeText.getValue();
        }

        private final TextView k() {
            return (TextView) this.ticketNo.getValue();
        }

        private final ImageView l() {
            return (ImageView) this.unavailableCheckImage.getValue();
        }

        public final void e(p8.a fastPassTicket, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b categoryType, N parkType) {
            C1346t.f(fastPassTicket, "fastPassTicket");
            TicketInfoV7 ticketInfoV7Bn = fastPassTicket.g().bn();
            String strGi = ticketInfoV7Bn != null ? ticketInfoV7Bn.Gi() : null;
            TextView textViewI = i();
            if (strGi == null || strGi.length() <= 0) {
                strGi = this.h.getContext().getString(R.string.label_fastpass_nickname_empty);
                C1346t.c(strGi);
            }
            textViewI.setText(strGi);
            TextView textViewH = h();
            TicketInfoV7 ticketInfoV7Bn2 = fastPassTicket.g().bn();
            d1.j(textViewH, ticketInfoV7Bn2 != null ? e1.e(ticketInfoV7Bn2, this.h.getContext()) : null);
            TextView textViewK = k();
            TicketInfoV7 ticketInfoV7Bn3 = fastPassTicket.g().bn();
            textViewK.setText(ticketInfoV7Bn3 != null ? e1.f(ticketInfoV7Bn3) : null);
            boolean zContains = this.h.n().contains(fastPassTicket);
            g().setVisibility(zContains ? 4 : 0);
            l().setVisibility(zContains ? 0 : 4);
            g().setChecked(this.h.p().contains(fastPassTicket));
            boolean zC = fastPassTicket.c(parkType);
            if (categoryType == jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.g && zC) {
                j().setVisibility(0);
                j().setText(this.h.getContext().getString(fastPassTicket instanceof i8.k ? R.string.label_priority_pass_acquired_all_facilities : R.string.label_standby_pass_acquired_all_facilities));
            } else if (fastPassTicket.b()) {
                d1.j(j(), fastPassTicket.e(this.h.getContext()));
            } else {
                j().setVisibility(8);
            }
            Boolean boolF = fastPassTicket.f();
            d dVar = this.h;
            if (C1346t.a(boolF, Boolean.TRUE)) {
                j().setVisibility(boolF.booleanValue() ? 0 : 8);
                j().setText(dVar.getContext().getString(R.string.label_priority_pass_unavailable));
            }
            if (fastPassTicket instanceof U7.r) {
                String strH = ((U7.r) fastPassTicket).h(parkType);
                if (strH != null) {
                    d1.j(j(), strH);
                }
            } else if (fastPassTicket.d() != null) {
                d1.j(j(), fastPassTicket.d());
            }
            if (C1346t.a(fastPassTicket.g().Zm(), this.h.getEncryptTicketNo())) {
                q1.H(this.view, R.animator.fade_in, 0, 0, null, null, 28, null);
                this.h.u("");
            }
        }

        public final void f(p8.a ticket) {
            C1346t.f(ticket, "ticket");
            g().setChecked(this.h.p().contains(ticket));
        }
    }

    /* JADX INFO: renamed from: P8.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class ViewOnClickListenerC0038d implements View.OnClickListener {
        final /* synthetic */ c b;

        public ViewOnClickListenerC0038d(c cVar) {
            this.b = cVar;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            p8.a aVar = d.this.q().get(this.b.getAdapterPosition());
            if (d.this.n().contains(aVar)) {
                return;
            }
            d.this.o().invoke(aVar);
        }
    }

    public d(Context context) {
        C1346t.f(context, "context");
        this.context = context;
        this.tickets = C1321q.k();
        this.selectedTickets = C1321q.k();
        this.errorTickets = C1321q.k();
        this.encryptTicketNo = "";
        this.onSelectTicketListener = new Ka.l() { // from class: P8.b
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return d.s((p8.a) obj);
            }
        };
        this.onClickScanListener = new Ka.a() { // from class: P8.c
            @Override // Ka.a
            public final Object invoke() {
                return d.r();
            }
        };
        this.isNeedScan = true;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        C1346t.e(layoutInflaterFrom, "from(...)");
        this.inflater = layoutInflaterFrom;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G r() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G s(p8.a it) {
        C1346t.f(it, "it");
        return G.a;
    }

    public final void A(List<? extends p8.a> value) {
        C1346t.f(value, "value");
        if (C1346t.a(this.tickets, value)) {
            return;
        }
        this.tickets = value;
        notifyDataSetChanged();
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
        return position == this.tickets.size() ? 2 : 1;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final Context getContext() {
        return this.context;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final String getEncryptTicketNo() {
        return this.encryptTicketNo;
    }

    public final List<p8.a> n() {
        return this.errorTickets;
    }

    public final Ka.l<p8.a, G> o() {
        return this.onSelectTicketListener;
    }

    public void onBindViewHolder(RecyclerView.F holder, int position) {
        C1346t.f(holder, "holder");
        if (holder instanceof c) {
            ((c) holder).e(this.tickets.get(position), this.category, this.parkType);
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
            itemView.setOnClickListener(new ViewOnClickListenerC0038d(cVar));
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
        itemView2.setOnClickListener(new X(this.onClickScanListener));
        return bVar;
    }

    public final List<p8.a> p() {
        return this.selectedTickets;
    }

    public final List<p8.a> q() {
        return this.tickets;
    }

    public final void t(jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar) {
        if (this.category == bVar) {
            return;
        }
        this.category = bVar;
        notifyDataSetChanged();
    }

    public final void u(String str) {
        C1346t.f(str, "<set-?>");
        this.encryptTicketNo = str;
    }

    public final void v(List<? extends p8.a> value) {
        C1346t.f(value, "value");
        if (C1346t.a(this.errorTickets, value)) {
            return;
        }
        this.errorTickets = value;
        notifyDataSetChanged();
    }

    public final void w(Ka.a<G> aVar) {
        C1346t.f(aVar, "<set-?>");
        this.onClickScanListener = aVar;
    }

    public final void x(Ka.l<? super p8.a, G> lVar) {
        C1346t.f(lVar, "<set-?>");
        this.onSelectTicketListener = lVar;
    }

    public final void y(N n) {
        if (this.parkType == n) {
            return;
        }
        this.parkType = n;
        notifyDataSetChanged();
    }

    public final void z(List<? extends p8.a> value) {
        C1346t.f(value, "value");
        if (C1346t.a(this.selectedTickets, value)) {
            return;
        }
        this.selectedTickets = value;
        notifyItemRangeChanged(0, this.tickets.size(), "payload_change_selected_state");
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
