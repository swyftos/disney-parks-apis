package p008d9;

import Ka.l;
import U7.c1;
import U7.d1;
import Ua.s;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassStandardEntitlementV2;
import jp.tokyodisneyresort.portalapp.utils.C1287j;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;
import p079za.G;
import p079za.k;

/* JADX INFO: renamed from: d9.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FastPassCancelTicketAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 :2\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0002#\u001cB\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\f\u0010\rJ#\u0010\u0011\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0015\u001a\u00020\u00142\n\u0010\u0013\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J1\u0010\u001a\u001a\u00020\u00142\n\u0010\u0013\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\n\u001a\u00020\u00072\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR6\u0010)\u001a\b\u0012\u0004\u0012\u00020!0 2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0 8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R6\u0010-\u001a\b\u0012\u0004\u0012\u00020!0 2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0 8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010$\u001a\u0004\b+\u0010&\"\u0004\b,\u0010(R.\u00105\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u00140.8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u0014\u00109\u001a\u0002068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108¨\u0006;"}, d2 = {"Ld9/w;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Ld9/w$b;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "getItemCount", "()I", "position", "", "getItemId", "(I)J", "Landroid/view/ViewGroup;", "parent", "viewType", "p", "(Landroid/view/ViewGroup;I)Ld9/w$b;", "holder", "Lza/G;", "n", "(Ld9/w$b;I)V", "", "", "payloads", "o", "(Ld9/w$b;ILjava/util/List;)V", "a", "Landroid/content/Context;", "k", "()Landroid/content/Context;", "", "Ljp/tokyodisneyresort/portalapp/domain/data/FastPassStandardEntitlementV2;", "value", "b", "Ljava/util/List;", "getTickets", "()Ljava/util/List;", "t", "(Ljava/util/List;)V", "tickets", "c", "m", "s", "selectedTickets", "Lkotlin/Function1;", "d", "LKa/l;", "l", "()LKa/l;", "r", "(LKa/l;)V", "onSelectTicketListener", "Landroid/view/LayoutInflater;", "e", "Landroid/view/LayoutInflater;", "inflater", "f", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class C0683w extends RecyclerView.h<b> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private List<? extends FastPassStandardEntitlementV2> tickets;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private List<? extends FastPassStandardEntitlementV2> selectedTickets;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private l<? super FastPassStandardEntitlementV2, G> onSelectTicketListener;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final LayoutInflater inflater;

    /* JADX INFO: renamed from: d9.w$b */
    /* JADX INFO: compiled from: FastPassCancelTicketAdapter.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\nR\u001b\u0010\u0011\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0014\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u000e\u001a\u0004\b\u0013\u0010\u0010R\u001b\u0010\u0017\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u000e\u001a\u0004\b\u0016\u0010\u0010R\u001b\u0010\u001c\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u000e\u001a\u0004\b\u001a\u0010\u001bR\u001b\u0010 \u001a\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\u000e\u001a\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Ld9/w$b;", "Landroidx/recyclerview/widget/RecyclerView$F;", "Landroid/view/View;", "view", "<init>", "(Ld9/w;Landroid/view/View;)V", "Ljp/tokyodisneyresort/portalapp/domain/data/FastPassStandardEntitlementV2;", "ticket", "Lza/G;", "e", "(Ljp/tokyodisneyresort/portalapp/domain/data/FastPassStandardEntitlementV2;)V", "f", "Landroid/widget/TextView;", "a", "Lza/k;", "i", "()Landroid/widget/TextView;", "nameText", "b", "h", "descriptionText", "c", "j", "ticketNo", "Landroid/widget/CheckBox;", "d", "g", "()Landroid/widget/CheckBox;", "checkBox", "Landroid/widget/ImageView;", "k", "()Landroid/widget/ImageView;", "unavailableCheckBox", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public final class b extends RecyclerView.F {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final k nameText;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final k descriptionText;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final k ticketNo;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private final k checkBox;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private final k unavailableCheckBox;
        final /* synthetic */ C0683w f;

        /* JADX INFO: renamed from: d9.w$b$a */
        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a implements View.OnClickListener {
            final /* synthetic */ C0683w a;
            final /* synthetic */ FastPassStandardEntitlementV2 b;

            public a(C0683w c0683w, FastPassStandardEntitlementV2 fastPassStandardEntitlementV2) {
                this.a = c0683w;
                this.b = fastPassStandardEntitlementV2;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.l().invoke(this.b);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C0683w c0683w, View view) {
            super(view);
            C1346t.f(view, "view");
            this.f = c0683w;
            this.nameText = C1287j.f(this, R.id.name);
            this.descriptionText = C1287j.f(this, R.id.description);
            this.ticketNo = C1287j.f(this, R.id.ticket_no);
            this.checkBox = C1287j.f(this, R.id.check_box);
            this.unavailableCheckBox = C1287j.f(this, R.id.unavailable_check);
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
            return (ImageView) this.unavailableCheckBox.getValue();
        }

        public final void e(FastPassStandardEntitlementV2 ticket) {
            C1346t.f(ticket, "ticket");
            String strGi = ticket.Gi();
            TextView textViewI = i();
            if (strGi == null || strGi.length() <= 0) {
                strGi = this.f.getContext().getString(R.string.label_fastpass_nickname_empty);
                C1346t.c(strGi);
            }
            textViewI.setText(strGi);
            List<String> listN = C1321q.n(ticket.Xj(), ticket.oe());
            ArrayList arrayList = new ArrayList();
            for (String str : listN) {
                if (str != null) {
                    arrayList.add(str);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (!s.i0((String) obj)) {
                    arrayList2.add(obj);
                }
            }
            String string = this.f.getContext().getString(R.string.label_fast_pass_age_and_ticket_separator);
            C1346t.e(string, "getString(...)");
            d1.j(h(), C1321q.v0(arrayList2, string, null, null, 0, null, null, 62, null));
            j().setText(c1.f(ticket.eh()));
            g().setChecked(this.f.m().contains(ticket));
            g().setVisibility(!ticket.Zm() ? 4 : 0);
            k().setVisibility(ticket.Zm() ? 4 : 0);
            View itemView = ((RecyclerView.F) this).itemView;
            C1346t.e(itemView, "itemView");
            itemView.setOnClickListener(new a(this.f, ticket));
            ((RecyclerView.F) this).itemView.setClickable(ticket.Zm());
        }

        public final void f(FastPassStandardEntitlementV2 ticket) {
            C1346t.f(ticket, "ticket");
            g().setChecked(this.f.m().contains(ticket));
        }
    }

    public C0683w(Context context) {
        C1346t.f(context, "context");
        this.context = context;
        this.tickets = C1321q.k();
        this.selectedTickets = C1321q.k();
        this.onSelectTicketListener = new l() { // from class: d9.v
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return C0683w.q((FastPassStandardEntitlementV2) obj);
            }
        };
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        C1346t.e(layoutInflaterFrom, "from(...)");
        this.inflater = layoutInflaterFrom;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G q(FastPassStandardEntitlementV2 it) {
        C1346t.f(it, "it");
        return G.a;
    }

    public int getItemCount() {
        return this.tickets.size();
    }

    public long getItemId(int position) {
        return position;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final Context getContext() {
        return this.context;
    }

    public final l<FastPassStandardEntitlementV2, G> l() {
        return this.onSelectTicketListener;
    }

    public final List<FastPassStandardEntitlementV2> m() {
        return this.selectedTickets;
    }

    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(b holder, int position) {
        C1346t.f(holder, "holder");
        holder.e(this.tickets.get(position));
    }

    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(b holder, int position, List<Object> payloads) {
        Object next;
        C1346t.f(holder, "holder");
        C1346t.f(payloads, "payloads");
        if (!C1321q.X(payloads)) {
            super.onBindViewHolder(holder, position, payloads);
            return;
        }
        Iterator<T> it = payloads.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!C1346t.a(next, "payload_change_selected_state"));
        if (next == null || holder == null) {
            return;
        }
        holder.f(this.tickets.get(position));
    }

    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(ViewGroup parent, int viewType) {
        C1346t.f(parent, "parent");
        View viewInflate = this.inflater.inflate(R.layout.list_item_select_ticket, parent, false);
        C1346t.e(viewInflate, "inflate(...)");
        return new b(this, viewInflate);
    }

    public final void r(l<? super FastPassStandardEntitlementV2, G> lVar) {
        C1346t.f(lVar, "<set-?>");
        this.onSelectTicketListener = lVar;
    }

    public final void s(List<? extends FastPassStandardEntitlementV2> value) {
        C1346t.f(value, "value");
        if (C1346t.a(this.selectedTickets, value)) {
            return;
        }
        this.selectedTickets = value;
        notifyItemRangeChanged(0, this.tickets.size(), "payload_change_selected_state");
    }

    public final void t(List<? extends FastPassStandardEntitlementV2> value) {
        C1346t.f(value, "value");
        if (C1346t.a(this.tickets, value)) {
            return;
        }
        this.tickets = value;
        notifyDataSetChanged();
    }
}
