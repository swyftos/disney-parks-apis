package jp.tokyodisneyresort.portalapp.ui.entryrequest;

import L7.K0;
import L7.N;
import O8.FetchTicketGroupResult;
import V8.h1;
import X8.ShowSnackbarEvent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.p013lifecycle.InterfaceC2340m;
import androidx.p013lifecycle.LiveData;
import androidx.p013lifecycle.u;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.disney.id.android.Guest;
import com.google.android.material.tabs.TabLayout;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.R$menu;
import jp.tokyodisneyresort.portalapp.R$plurals;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityV2;
import jp.tokyodisneyresort.portalapp.domain.data.TicketGroupTicketV3;
import jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore;
import jp.tokyodisneyresort.portalapp.flux.stores.LocationStoreWrapper;
import jp.tokyodisneyresort.portalapp.ui.common.LocationTabLayoutView;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.entryrequest.EntryRequestTicketSelectFragment;
import jp.tokyodisneyresort.portalapp.ui.qr.TicketQRScanActivity;
import jp.tokyodisneyresort.portalapp.utils.M;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p144kotlin.jvm.internal.InterfaceC4443n;
import p243s7.C4877d;
import p243s7.EnumC4875b;
import p243s7.U;
import p246sa.n;
import p256t7.AbstractC4910b5;
import p283v8.ActionCreate;
import p283v8.RequestStatus;
import p283v8.t;
import p283v8.v;
import p296w8.P;
import p311xa.A0;
import p311xa.C5742s;
import p311xa.i1;
import p337za.G;
import p337za.InterfaceC5828g;
import p337za.k;
import p337za.l;

/* JADX INFO: compiled from: EntryRequestTicketSelectFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 Z2\u00020\u0001:\u0001[B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ+\u0010\r\u001a\u00020\u00062\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0002¢\u0006\u0004\b\r\u0010\u000eJ+\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001b\u001a\u00020\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ)\u0010\"\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001d2\b\u0010!\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b\"\u0010#R\u0016\u0010'\u001a\u00020$8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b%\u0010&R\"\u0010/\u001a\u00020(8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\"\u00107\u001a\u0002008\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\"\u0010?\u001a\u0002088\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\"\u0010G\u001a\u00020@8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\u0016\u0010K\u001a\u00020H8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bI\u0010JR\u001d\u0010Q\u001a\u0004\u0018\u00010L8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bM\u0010N\u001a\u0004\bO\u0010PR\"\u0010Y\u001a\u00020R8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bS\u0010T\u001a\u0004\bU\u0010V\"\u0004\bW\u0010X¨\u0006\\"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/entryrequest/EntryRequestTicketSelectFragment;", "La7/b;", "<init>", "()V", "LA8/b;", "actionError", "Lza/G;", "W", "(LA8/b;)V", "", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupTicketV3;", "selectedTickets", "tickets", "L", "(Ljava/util/List;Ljava/util/List;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onActivityCreated", "(Landroid/os/Bundle;)V", "", "requestCode", "resultCode", "Landroid/content/Intent;", Guest.DATA, "onActivityResult", "(IILandroid/content/Intent;)V", "Lt7/b5;", "b", "Lt7/b5;", "binding", "Lv8/d;", "c", "Lv8/d;", "O", "()Lv8/d;", "setDispatcher", "(Lv8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/EntryRequestScreenStore;", "d", "Ljp/tokyodisneyresort/portalapp/flux/stores/EntryRequestScreenStore;", "V", "()Ljp/tokyodisneyresort/portalapp/flux/stores/EntryRequestScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/EntryRequestScreenStore;)V", "sharedStore", "Lw8/P;", "e", "Lw8/P;", "N", "()Lw8/P;", "setActionCreator", "(Lw8/P;)V", "actionCreator", "Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;", "f", "Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;", "T", "()Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;", "setLocationStoreWrapper", "(Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;)V", "locationStoreWrapper", "LV8/h1;", "g", "LV8/h1;", "adapterEntryRequest", "", "h", "Lza/k;", "Q", "()Ljava/lang/String;", "facilityCode", "Ls7/U;", "i", "Ls7/U;", "R", "()Ls7/U;", "setGaTracker", "(Ls7/U;)V", "gaTracker", "j", "a", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EntryRequestTicketSelectFragment extends p008a7.b {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Pa.e f43935k = new Pa.e(1, 100);

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private AbstractC4910b5 binding;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public p283v8.d dispatcher;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public EntryRequestScreenStore sharedStore;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public P actionCreator;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public LocationStoreWrapper locationStoreWrapper;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private h1 adapterEntryRequest;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final k facilityCode = l.a(new Ka.a() { // from class: V8.O0
        @Override // Ka.a
        public final Object invoke() {
            return EntryRequestTicketSelectFragment.M(this.f12243a);
        }
    });

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public U gaTracker;

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            p283v8.d.c(EntryRequestTicketSelectFragment.this.O(), new ActionCreate[]{EntryRequestTicketSelectFragment.this.N().y(EntryRequestTicketSelectFragment.this.Q()), EntryRequestTicketSelectFragment.this.N().E((N) A0.E(EntryRequestTicketSelectFragment.this.V().j())), EntryRequestTicketSelectFragment.this.N().I((List) A0.E(EntryRequestTicketSelectFragment.this.V().b()))}, null, null, 6, null);
            O1.d.a(EntryRequestTicketSelectFragment.this).L(R$id.action_entryRequestTicketSelectFragment_to_entryRequestSelectFragment);
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class c implements SwipeRefreshLayout.j {
        public c() {
        }

        @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.j
        public final void onRefresh() {
            p283v8.d.c(EntryRequestTicketSelectFragment.this.O(), new ActionCreate[]{EntryRequestTicketSelectFragment.this.N().l(true)}, null, null, 6, null);
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/entryrequest/EntryRequestTicketSelectFragment$d", "Lcom/google/android/material/tabs/TabLayout$d;", "Lcom/google/android/material/tabs/TabLayout$g;", "tab", "Lza/G;", "c", "(Lcom/google/android/material/tabs/TabLayout$g;)V", "b", "a", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class d implements TabLayout.d {
        public d() {
        }

        @Override // com.google.android.material.tabs.TabLayout.c
        public void a(TabLayout.g tab) {
            C4448t.f(tab, "tab");
            p283v8.d.c(EntryRequestTicketSelectFragment.this.O(), new ActionCreate[]{EntryRequestTicketSelectFragment.this.N().t(N.values()[tab.g()])}, null, null, 6, null);
        }

        @Override // com.google.android.material.tabs.TabLayout.c
        public void b(TabLayout.g tab) {
            C4448t.f(tab, "tab");
        }

        @Override // com.google.android.material.tabs.TabLayout.c
        public void c(TabLayout.g tab) {
            C4448t.f(tab, "tab");
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class e implements View.OnClickListener {
        public e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            EntryRequestTicketSelectFragment.this.requireActivity().finish();
        }
    }

    /* JADX INFO: compiled from: EntryRequestTicketSelectFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class f implements u, InterfaceC4443n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final /* synthetic */ Ka.l f43948a;

        f(Ka.l function) {
            C4448t.f(function, "function");
            this.f43948a = function;
        }

        @Override // p144kotlin.jvm.internal.InterfaceC4443n
        public final InterfaceC5828g<?> a() {
            return this.f43948a;
        }

        @Override // androidx.p013lifecycle.u
        public final /* synthetic */ void b(Object obj) {
            this.f43948a.invoke(obj);
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof u) && (obj instanceof InterfaceC4443n)) {
                return C4448t.a(a(), ((InterfaceC4443n) obj).a());
            }
            return false;
        }

        public final int hashCode() {
            return a().hashCode();
        }
    }

    private final void L(List<? extends TicketGroupTicketV3> selectedTickets, List<? extends TicketGroupTicketV3> tickets) {
        AbstractC4910b5 abstractC4910b5 = this.binding;
        AbstractC4910b5 abstractC4910b6 = null;
        if (abstractC4910b5 == null) {
            C4448t.w("binding");
            abstractC4910b5 = null;
        }
        abstractC4910b5.f53183A.getMenu().clear();
        if (tickets.isEmpty()) {
            return;
        }
        int i10 = selectedTickets.size() == tickets.size() ? R$menu.toolbar_deselect_all_right : R$menu.toolbar_select_all_right;
        AbstractC4910b5 abstractC4910b7 = this.binding;
        if (abstractC4910b7 == null) {
            C4448t.w("binding");
            abstractC4910b7 = null;
        }
        abstractC4910b7.f53183A.x(i10);
        if (selectedTickets.isEmpty()) {
            AbstractC4910b5 abstractC4910b8 = this.binding;
            if (abstractC4910b8 == null) {
                C4448t.w("binding");
                abstractC4910b8 = null;
            }
            abstractC4910b8.f53184w.setText(getString(R$string.label_select_ticket_submit_empty));
        } else {
            int size = selectedTickets.size();
            String quantityString = getResources().getQuantityString(R$plurals.label_select_ticket_submit, size, Integer.valueOf(size));
            C4448t.e(quantityString, "getQuantityString(...)");
            AbstractC4910b5 abstractC4910b9 = this.binding;
            if (abstractC4910b9 == null) {
                C4448t.w("binding");
                abstractC4910b9 = null;
            }
            abstractC4910b9.f53184w.setText(quantityString);
        }
        AbstractC4910b5 abstractC4910b10 = this.binding;
        if (abstractC4910b10 == null) {
            C4448t.w("binding");
        } else {
            abstractC4910b6 = abstractC4910b10;
        }
        TextView textView = abstractC4910b6.f53184w;
        Pa.e eVar = f43935k;
        int first = eVar.getFirst();
        int last = eVar.getLast();
        int size2 = selectedTickets.size();
        boolean z10 = false;
        if (first <= size2 && size2 <= last) {
            z10 = true;
        }
        textView.setEnabled(z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String M(EntryRequestTicketSelectFragment entryRequestTicketSelectFragment) {
        return entryRequestTicketSelectFragment.requireActivity().getIntent().getStringExtra("key_facility_code");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String Q() {
        return (String) this.facilityCode.getValue();
    }

    private final void W(final A8.b actionError) {
        if (!C5742s.S(actionError.getError())) {
            Ka.a aVar = new Ka.a() { // from class: V8.T0
                @Override // Ka.a
                public final Object invoke() {
                    return EntryRequestTicketSelectFragment.Z(this.f12251a, actionError);
                }
            };
            Context contextRequireContext = requireContext();
            C4448t.e(contextRequireContext, "requireContext(...)");
            M.s(contextRequireContext, actionError.getError(), new Ka.a() { // from class: V8.U0
                @Override // Ka.a
                public final Object invoke() {
                    return EntryRequestTicketSelectFragment.b0();
                }
            }, aVar, null, null, false, 112, null);
            return;
        }
        String string = getString(R$string.label_snack_bar_title_error);
        C4448t.e(string, "getString(...)");
        Throwable error = actionError.getError();
        Context contextRequireContext2 = requireContext();
        C4448t.e(contextRequireContext2, "requireContext(...)");
        W8.a.f12775a.b(new ShowSnackbarEvent(new p336z9.a.ErrorNotice(string, C5742s.h(error, contextRequireContext2, false, Integer.valueOf(R$string.label_not_found_ticket_error), 2, null), new Ka.a() { // from class: V8.S0
            @Override // Ka.a
            public final Object invoke() {
                return EntryRequestTicketSelectFragment.Y();
            }
        }, null)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Y() {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Z(EntryRequestTicketSelectFragment entryRequestTicketSelectFragment, A8.b bVar) {
        p283v8.d dVarO = entryRequestTicketSelectFragment.O();
        ActionCreate[] actions = bVar.getActions();
        p283v8.d.c(dVarO, (ActionCreate[]) Arrays.copyOf(actions, actions.length), null, null, 6, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G b0() {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G c0(EntryRequestTicketSelectFragment entryRequestTicketSelectFragment, RequestStatus it) {
        C4448t.f(it, "it");
        if (it.d() != t.REQUESTING) {
            AbstractC4910b5 abstractC4910b5 = entryRequestTicketSelectFragment.binding;
            if (abstractC4910b5 == null) {
                C4448t.w("binding");
                abstractC4910b5 = null;
            }
            abstractC4910b5.f53185x.setRefreshing(false);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G d0(EntryRequestTicketSelectFragment entryRequestTicketSelectFragment, List it) {
        C4448t.f(it, "it");
        AbstractC4910b5 abstractC4910b5 = entryRequestTicketSelectFragment.binding;
        h1 h1Var = null;
        if (abstractC4910b5 == null) {
            C4448t.w("binding");
            abstractC4910b5 = null;
        }
        abstractC4910b5.f53183A.getMenu().clear();
        if (!it.isEmpty()) {
            AbstractC4910b5 abstractC4910b6 = entryRequestTicketSelectFragment.binding;
            if (abstractC4910b6 == null) {
                C4448t.w("binding");
                abstractC4910b6 = null;
            }
            abstractC4910b6.f53183A.x(R$menu.toolbar_select_all_right);
        }
        String strE = entryRequestTicketSelectFragment.V().o().e();
        if (strE == null) {
            strE = "";
        }
        if (!C4448t.a(strE, "")) {
            h1 h1Var2 = entryRequestTicketSelectFragment.adapterEntryRequest;
            if (h1Var2 == null) {
                C4448t.w("adapterEntryRequest");
                h1Var2 = null;
            }
            h1Var2.t(strE);
        }
        h1 h1Var3 = entryRequestTicketSelectFragment.adapterEntryRequest;
        if (h1Var3 == null) {
            C4448t.w("adapterEntryRequest");
        } else {
            h1Var = h1Var3;
        }
        h1Var.y(it);
        p283v8.d.c(entryRequestTicketSelectFragment.O(), new ActionCreate[]{entryRequestTicketSelectFragment.N().B("")}, null, null, 6, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G e0(EntryRequestTicketSelectFragment entryRequestTicketSelectFragment, List selectedTickets) {
        C4448t.f(selectedTickets, "selectedTickets");
        List<TicketGroupTicketV3> listE = entryRequestTicketSelectFragment.V().p().e();
        if (listE != null) {
            entryRequestTicketSelectFragment.L(selectedTickets, listE);
            h1 h1Var = entryRequestTicketSelectFragment.adapterEntryRequest;
            AbstractC4910b5 abstractC4910b5 = null;
            if (h1Var == null) {
                C4448t.w("adapterEntryRequest");
                h1Var = null;
            }
            h1Var.x(selectedTickets);
            EntryRequestFacilityV2 entryRequestFacilityV2E = entryRequestTicketSelectFragment.V().j1().e();
            if (entryRequestFacilityV2E != null && entryRequestTicketSelectFragment.V().j().e() != entryRequestFacilityV2E.K6()) {
                AbstractC4910b5 abstractC4910b6 = entryRequestTicketSelectFragment.binding;
                if (abstractC4910b6 == null) {
                    C4448t.w("binding");
                } else {
                    abstractC4910b5 = abstractC4910b6;
                }
                abstractC4910b5.f53183A.getMenu().clear();
            }
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G f0(EntryRequestTicketSelectFragment entryRequestTicketSelectFragment, N it) {
        C4448t.f(it, "it");
        AbstractC4910b5 abstractC4910b5 = entryRequestTicketSelectFragment.binding;
        if (abstractC4910b5 == null) {
            C4448t.w("binding");
            abstractC4910b5 = null;
        }
        abstractC4910b5.f53186y.S(it.ordinal());
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G g0(EntryRequestTicketSelectFragment entryRequestTicketSelectFragment, List it) {
        C4448t.f(it, "it");
        h1 h1Var = entryRequestTicketSelectFragment.adapterEntryRequest;
        if (h1Var == null) {
            C4448t.w("adapterEntryRequest");
            h1Var = null;
        }
        h1Var.u(it);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G h0(EntryRequestTicketSelectFragment entryRequestTicketSelectFragment, List it) {
        C4448t.f(it, "it");
        ArrayList arrayList = new ArrayList(C4423q.v(it, 10));
        Iterator it2 = it.iterator();
        while (it2.hasNext()) {
            p246sa.l lVar = (p246sa.l) it2.next();
            Context contextRequireContext = entryRequestTicketSelectFragment.requireContext();
            C4448t.e(contextRequireContext, "requireContext(...)");
            arrayList.add(lVar.j(contextRequireContext));
        }
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            W8.a.f12775a.b(new ShowSnackbarEvent((p336z9.a.TicketDeleteNotice) it3.next()));
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G i0(EntryRequestTicketSelectFragment entryRequestTicketSelectFragment, List it) {
        C4448t.f(it, "it");
        ArrayList arrayList = new ArrayList();
        Iterator it2 = it.iterator();
        while (it2.hasNext()) {
            K0 k10 = (K0) it2.next();
            Context contextRequireContext = entryRequestTicketSelectFragment.requireContext();
            C4448t.e(contextRequireContext, "requireContext(...)");
            p336z9.a.TicketDeleteNotice ticketDeleteNoticeB = i1.b(k10, contextRequireContext);
            if (ticketDeleteNoticeB != null) {
                arrayList.add(ticketDeleteNoticeB);
            }
        }
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            W8.a.f12775a.b(new ShowSnackbarEvent((p336z9.a.TicketDeleteNotice) it3.next()));
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G l0(EntryRequestTicketSelectFragment entryRequestTicketSelectFragment, Boolean bool) {
        A8.b actionError;
        if (bool.booleanValue()) {
            p283v8.d.c(entryRequestTicketSelectFragment.O(), new ActionCreate[]{entryRequestTicketSelectFragment.N().p(), entryRequestTicketSelectFragment.N().r()}, null, null, 6, null);
            FetchTicketGroupResult fetchTicketGroupResultE = entryRequestTicketSelectFragment.V().m().e();
            if (fetchTicketGroupResultE != null && (actionError = fetchTicketGroupResultE.getActionError()) != null) {
                entryRequestTicketSelectFragment.W(actionError);
            }
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G m0(EntryRequestTicketSelectFragment entryRequestTicketSelectFragment, A8.b it) {
        C4448t.f(it, "it");
        entryRequestTicketSelectFragment.W(it);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean n0(EntryRequestTicketSelectFragment entryRequestTicketSelectFragment, MenuItem menuItem) {
        int itemId = menuItem.getItemId();
        if (itemId == R$id.select_all) {
            p283v8.d.c(entryRequestTicketSelectFragment.O(), new ActionCreate[]{entryRequestTicketSelectFragment.N().q()}, null, null, 6, null);
            return true;
        }
        if (itemId != R$id.deselect_all) {
            return false;
        }
        p283v8.d.c(entryRequestTicketSelectFragment.O(), new ActionCreate[]{entryRequestTicketSelectFragment.N().k()}, null, null, 6, null);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G o0(EntryRequestTicketSelectFragment entryRequestTicketSelectFragment, TicketGroupTicketV3 it) {
        C4448t.f(it, "it");
        p283v8.d.c(entryRequestTicketSelectFragment.O(), new ActionCreate[]{entryRequestTicketSelectFragment.N().x(it)}, null, null, 6, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G p0(EntryRequestTicketSelectFragment entryRequestTicketSelectFragment) {
        TicketQRScanActivity.Companion companion = TicketQRScanActivity.INSTANCE;
        Context contextRequireContext = entryRequestTicketSelectFragment.requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        p246sa.f fVar = p246sa.f.ENTRY_REQUEST;
        N nE = entryRequestTicketSelectFragment.V().j().e();
        if (nE == null) {
            nE = N.TDL;
        }
        entryRequestTicketSelectFragment.startActivityForResult(companion.a(contextRequireContext, fVar, nE, n.e.f51692b), 1);
        return G.f62060a;
    }

    public final P N() {
        P p10 = this.actionCreator;
        if (p10 != null) {
            return p10;
        }
        C4448t.w("actionCreator");
        return null;
    }

    public final p283v8.d O() {
        p283v8.d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C4448t.w("dispatcher");
        return null;
    }

    public final U R() {
        U u10 = this.gaTracker;
        if (u10 != null) {
            return u10;
        }
        C4448t.w("gaTracker");
        return null;
    }

    public final LocationStoreWrapper T() {
        LocationStoreWrapper locationStoreWrapper = this.locationStoreWrapper;
        if (locationStoreWrapper != null) {
            return locationStoreWrapper;
        }
        C4448t.w("locationStoreWrapper");
        return null;
    }

    public final EntryRequestScreenStore V() {
        EntryRequestScreenStore entryRequestScreenStore = this.sharedStore;
        if (entryRequestScreenStore != null) {
            return entryRequestScreenStore;
        }
        C4448t.w("sharedStore");
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        LiveData<RequestStatus> liveDataF = V().f();
        InterfaceC2340m viewLifecycleOwner = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        A0.z(liveDataF, viewLifecycleOwner, new Ka.l() { // from class: V8.Y0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestTicketSelectFragment.c0(this.f12261a, (RequestStatus) obj);
            }
        });
        LiveData<List<TicketGroupTicketV3>> liveDataP = V().p();
        InterfaceC2340m viewLifecycleOwner2 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        A0.z(liveDataP, viewLifecycleOwner2, new Ka.l() { // from class: V8.Z0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestTicketSelectFragment.d0(this.f12263a, (List) obj);
            }
        });
        LiveData<List<TicketGroupTicketV3>> liveDataB = V().b();
        InterfaceC2340m viewLifecycleOwner3 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
        A0.z(liveDataB, viewLifecycleOwner3, new Ka.l() { // from class: V8.a1
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestTicketSelectFragment.e0(this.f12266a, (List) obj);
            }
        });
        LiveData<N> liveDataJ = V().j();
        InterfaceC2340m viewLifecycleOwner4 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner4, "getViewLifecycleOwner(...)");
        A0.z(liveDataJ, viewLifecycleOwner4, new Ka.l() { // from class: V8.b1
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestTicketSelectFragment.f0(this.f12270a, (L7.N) obj);
            }
        });
        LiveData<List<TicketGroupTicketV3>> liveDataM1 = V().m1();
        InterfaceC2340m viewLifecycleOwner5 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner5, "getViewLifecycleOwner(...)");
        A0.z(liveDataM1, viewLifecycleOwner5, new Ka.l() { // from class: V8.c1
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestTicketSelectFragment.g0(this.f12273a, (List) obj);
            }
        });
        LiveData<List<p246sa.l>> liveDataG = V().g();
        InterfaceC2340m viewLifecycleOwner6 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner6, "getViewLifecycleOwner(...)");
        A0.z(liveDataG, viewLifecycleOwner6, new Ka.l() { // from class: V8.d1
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestTicketSelectFragment.h0(this.f12275a, (List) obj);
            }
        });
        LiveData<List<K0>> liveDataQ = V().q();
        InterfaceC2340m viewLifecycleOwner7 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner7, "getViewLifecycleOwner(...)");
        A0.z(liveDataQ, viewLifecycleOwner7, new Ka.l() { // from class: V8.P0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestTicketSelectFragment.i0(this.f12244a, (List) obj);
            }
        });
        A0.y(V().m()).i(getViewLifecycleOwner(), new f(new Ka.l() { // from class: V8.Q0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestTicketSelectFragment.l0(this.f12248a, (Boolean) obj);
            }
        }));
        LiveData<A8.b> liveDataA = V().a();
        InterfaceC2340m viewLifecycleOwner8 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner8, "getViewLifecycleOwner(...)");
        A0.z(liveDataA, viewLifecycleOwner8, new Ka.l() { // from class: V8.R0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestTicketSelectFragment.m0(this.f12249a, (A8.b) obj);
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        String stringExtra;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1 && resultCode == -1) {
            if (data == null || (stringExtra = data.getStringExtra("key_scanned_ticket_no")) == null) {
                stringExtra = "";
            }
            p283v8.d.c(O(), new ActionCreate[]{N().B(stringExtra), N().p(), N().w(stringExtra)}, null, null, 6, null);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C4448t.f(inflater, "inflater");
        this.binding = AbstractC4910b5.D(inflater);
        if (C4448t.a(V().isInitialized().e(), Boolean.FALSE)) {
            p283v8.d.c(O(), new ActionCreate[]{N().n(Q(), T().getStore().b().getParkType()), N().l(true)}, v.FULL_SCREEN, null, 4, null);
        }
        AbstractC4910b5 abstractC4910b5 = this.binding;
        if (abstractC4910b5 == null) {
            C4448t.w("binding");
            abstractC4910b5 = null;
        }
        View viewO = abstractC4910b5.o();
        C4448t.e(viewO, "getRoot(...)");
        return viewO;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        C4448t.f(view, "view");
        super.onViewCreated(view, savedInstanceState);
        AbstractC4910b5 abstractC4910b5 = this.binding;
        if (abstractC4910b5 == null) {
            C4448t.w("binding");
            abstractC4910b5 = null;
        }
        OlcToolbar olcToolbar = abstractC4910b5.f53183A;
        C4448t.c(olcToolbar);
        olcToolbar.setNavigationOnClickListener(new e());
        olcToolbar.setOnMenuItemClickListener(new Toolbar.h() { // from class: V8.V0
            @Override // androidx.appcompat.widget.Toolbar.h
            public final boolean onMenuItemClick(MenuItem menuItem) {
                return EntryRequestTicketSelectFragment.n0(this.f12255a, menuItem);
            }
        });
        AbstractC4910b5 abstractC4910b6 = this.binding;
        if (abstractC4910b6 == null) {
            C4448t.w("binding");
            abstractC4910b6 = null;
        }
        TextView nextStepText = abstractC4910b6.f53184w;
        C4448t.e(nextStepText, "nextStepText");
        nextStepText.setOnClickListener(new b());
        Context contextRequireContext = requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        h1 h1Var = new h1(contextRequireContext);
        h1Var.w(new Ka.l() { // from class: V8.W0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestTicketSelectFragment.o0(this.f12257a, (TicketGroupTicketV3) obj);
            }
        });
        h1Var.v(new Ka.a() { // from class: V8.X0
            @Override // Ka.a
            public final Object invoke() {
                return EntryRequestTicketSelectFragment.p0(this.f12259a);
            }
        });
        this.adapterEntryRequest = h1Var;
        AbstractC4910b5 abstractC4910b7 = this.binding;
        if (abstractC4910b7 == null) {
            C4448t.w("binding");
            abstractC4910b7 = null;
        }
        RecyclerView recyclerView = abstractC4910b7.f53187z;
        h1 h1Var2 = this.adapterEntryRequest;
        if (h1Var2 == null) {
            C4448t.w("adapterEntryRequest");
            h1Var2 = null;
        }
        recyclerView.setAdapter(h1Var2);
        AbstractC4910b5 abstractC4910b8 = this.binding;
        if (abstractC4910b8 == null) {
            C4448t.w("binding");
            abstractC4910b8 = null;
        }
        LocationTabLayoutView tabLocation = abstractC4910b8.f53186y;
        C4448t.e(tabLocation, "tabLocation");
        tabLocation.d(new d());
        AbstractC4910b5 abstractC4910b9 = this.binding;
        if (abstractC4910b9 == null) {
            C4448t.w("binding");
            abstractC4910b9 = null;
        }
        SwipeRefreshLayout swipeContainer = abstractC4910b9.f53185x;
        C4448t.e(swipeContainer, "swipeContainer");
        swipeContainer.setOnRefreshListener(new c());
        U.x1(R(), "EntryRequest_TicketSelect", null, 2, null);
        C4877d c4877d = C4877d.f51552a;
        Context contextRequireContext2 = requireContext();
        C4448t.e(contextRequireContext2, "requireContext(...)");
        c4877d.k(contextRequireContext2, EnumC4875b.ENTRY_REQUEST_SELECT_TICKET);
    }
}
