package p037c9;

import Ka.l;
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
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassStandardEntitlementV2;
import jp.tokyodisneyresort.portalapp.utils.C4382l;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p311xa.e1;
import p311xa.f1;
import p337za.G;
import p337za.k;

/* JADX INFO: renamed from: c9.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FastPassCancelTicketAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 :2\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0002#\u001cB\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\f\u0010\rJ#\u0010\u0011\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0015\u001a\u00020\u00142\n\u0010\u0013\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J1\u0010\u001a\u001a\u00020\u00142\n\u0010\u0013\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\n\u001a\u00020\u00072\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR6\u0010)\u001a\b\u0012\u0004\u0012\u00020!0 2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0 8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R6\u0010-\u001a\b\u0012\u0004\u0012\u00020!0 2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0 8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010$\u001a\u0004\b+\u0010&\"\u0004\b,\u0010(R.\u00105\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u00140.8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u0014\u00109\u001a\u0002068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108¨\u0006;"}, d2 = {"Lc9/w;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Lc9/w$b;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "getItemCount", "()I", "position", "", "getItemId", "(I)J", "Landroid/view/ViewGroup;", "parent", "viewType", "p", "(Landroid/view/ViewGroup;I)Lc9/w$b;", "holder", "Lza/G;", "n", "(Lc9/w$b;I)V", "", "", "payloads", "o", "(Lc9/w$b;ILjava/util/List;)V", "a", "Landroid/content/Context;", "k", "()Landroid/content/Context;", "", "Ljp/tokyodisneyresort/portalapp/domain/data/FastPassStandardEntitlementV2;", "value", "b", "Ljava/util/List;", "getTickets", "()Ljava/util/List;", "t", "(Ljava/util/List;)V", "tickets", "c", "m", "s", "selectedTickets", "Lkotlin/Function1;", "d", "LKa/l;", "l", "()LKa/l;", "r", "(LKa/l;)V", "onSelectTicketListener", "Landroid/view/LayoutInflater;", "e", "Landroid/view/LayoutInflater;", "inflater", "f", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C2474w extends RecyclerView.h<b> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private List<? extends FastPassStandardEntitlementV2> tickets;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private List<? extends FastPassStandardEntitlementV2> selectedTickets;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private l<? super FastPassStandardEntitlementV2, G> onSelectTicketListener;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final LayoutInflater inflater;

    /* JADX INFO: renamed from: c9.w$b */
    /* JADX INFO: compiled from: FastPassCancelTicketAdapter.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\nR\u001b\u0010\u0011\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0014\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u000e\u001a\u0004\b\u0013\u0010\u0010R\u001b\u0010\u0017\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u000e\u001a\u0004\b\u0016\u0010\u0010R\u001b\u0010\u001c\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u000e\u001a\u0004\b\u001a\u0010\u001bR\u001b\u0010 \u001a\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\u000e\u001a\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Lc9/w$b;", "Landroidx/recyclerview/widget/RecyclerView$F;", "Landroid/view/View;", "view", "<init>", "(Lc9/w;Landroid/view/View;)V", "Ljp/tokyodisneyresort/portalapp/domain/data/FastPassStandardEntitlementV2;", "ticket", "Lza/G;", "e", "(Ljp/tokyodisneyresort/portalapp/domain/data/FastPassStandardEntitlementV2;)V", "f", "Landroid/widget/TextView;", "a", "Lza/k;", "i", "()Landroid/widget/TextView;", "nameText", "b", "h", "descriptionText", "c", "j", "ticketNo", "Landroid/widget/CheckBox;", "d", "g", "()Landroid/widget/CheckBox;", "checkBox", "Landroid/widget/ImageView;", "k", "()Landroid/widget/ImageView;", "unavailableCheckBox", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class b extends RecyclerView.F {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final k nameText;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final k descriptionText;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final k ticketNo;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private final k checkBox;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        private final k unavailableCheckBox;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ C2474w f23245f;

        /* JADX INFO: renamed from: c9.w$b$a */
        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a implements View.OnClickListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ C2474w f23246a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ FastPassStandardEntitlementV2 f23247b;

            public a(C2474w c2474w, FastPassStandardEntitlementV2 fastPassStandardEntitlementV2) {
                this.f23246a = c2474w;
                this.f23247b = fastPassStandardEntitlementV2;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f23246a.l().invoke(this.f23247b);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C2474w c2474w, View view) {
            super(view);
            C4448t.f(view, "view");
            this.f23245f = c2474w;
            this.nameText = C4382l.f(this, R$id.name);
            this.descriptionText = C4382l.f(this, R$id.description);
            this.ticketNo = C4382l.f(this, R$id.ticket_no);
            this.checkBox = C4382l.f(this, R$id.check_box);
            this.unavailableCheckBox = C4382l.f(this, R$id.unavailable_check);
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
            C4448t.f(ticket, "ticket");
            String nickname = ticket.getNickname();
            TextView textViewI = i();
            if (nickname == null || nickname.length() <= 0) {
                nickname = this.f23245f.getContext().getString(R$string.label_fastpass_nickname_empty);
                C4448t.c(nickname);
            }
            textViewI.setText(nickname);
            List<String> listN = C4423q.n(ticket.getAgeDivName(), ticket.getTicketName());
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
            String string = this.f23245f.getContext().getString(R$string.label_fast_pass_age_and_ticket_separator);
            C4448t.e(string, "getString(...)");
            f1.j(h(), C4423q.v0(arrayList2, string, null, null, 0, null, null, 62, null));
            j().setText(e1.f(ticket.getTicketNo()));
            g().setChecked(this.f23245f.m().contains(ticket));
            g().setVisibility(!ticket.Fn() ? 4 : 0);
            k().setVisibility(ticket.Fn() ? 4 : 0);
            View itemView = this.itemView;
            C4448t.e(itemView, "itemView");
            itemView.setOnClickListener(new a(this.f23245f, ticket));
            this.itemView.setClickable(ticket.Fn());
        }

        public final void f(FastPassStandardEntitlementV2 ticket) {
            C4448t.f(ticket, "ticket");
            g().setChecked(this.f23245f.m().contains(ticket));
        }
    }

    public C2474w(Context context) {
        C4448t.f(context, "context");
        this.context = context;
        this.tickets = C4423q.k();
        this.selectedTickets = C4423q.k();
        this.onSelectTicketListener = new l() { // from class: c9.v
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return C2474w.q((FastPassStandardEntitlementV2) obj);
            }
        };
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        C4448t.e(layoutInflaterFrom, "from(...)");
        this.inflater = layoutInflaterFrom;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G q(FastPassStandardEntitlementV2 it) {
        C4448t.f(it, "it");
        return G.f62060a;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* JADX INFO: renamed from: getItemCount */
    public int getGlobalSize() {
        return this.tickets.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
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

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(b holder, int position) {
        C4448t.f(holder, "holder");
        holder.e(this.tickets.get(position));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(b holder, int position, List<Object> payloads) {
        Object next;
        C4448t.f(holder, "holder");
        C4448t.f(payloads, "payloads");
        if (!C4423q.X(payloads)) {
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
        } while (!C4448t.a(next, "payload_change_selected_state"));
        if (next == null || holder == null) {
            return;
        }
        holder.f(this.tickets.get(position));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(ViewGroup parent, int viewType) {
        C4448t.f(parent, "parent");
        View viewInflate = this.inflater.inflate(R$layout.list_item_select_ticket, parent, false);
        C4448t.e(viewInflate, "inflate(...)");
        return new b(this, viewInflate);
    }

    public final void r(l<? super FastPassStandardEntitlementV2, G> lVar) {
        C4448t.f(lVar, "<set-?>");
        this.onSelectTicketListener = lVar;
    }

    public final void s(List<? extends FastPassStandardEntitlementV2> value) {
        C4448t.f(value, "value");
        if (C4448t.a(this.selectedTickets, value)) {
            return;
        }
        this.selectedTickets = value;
        notifyItemRangeChanged(0, this.tickets.size(), "payload_change_selected_state");
    }

    public final void t(List<? extends FastPassStandardEntitlementV2> value) {
        C4448t.f(value, "value");
        if (C4448t.a(this.tickets, value)) {
            return;
        }
        this.tickets = value;
        notifyDataSetChanged();
    }
}
