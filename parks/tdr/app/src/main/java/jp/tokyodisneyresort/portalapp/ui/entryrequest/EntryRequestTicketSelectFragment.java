package jp.tokyodisneyresort.portalapp.ui.entryrequest;

import D8.LocationState;
import O7.K0;
import O7.N;
import P8.FetchTicketGroupResult;
import U7.C1925g1;
import U7.C1946s;
import U7.C1960z0;
import W8.h1;
import Y8.ShowSnackbarEvent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m;
import androidx.lifecycle.u;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.google.android.material.tabs.TabLayout;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityV2;
import jp.tokyodisneyresort.portalapp.domain.data.TicketGroupTicketV3;
import jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore;
import jp.tokyodisneyresort.portalapp.flux.stores.LocationStoreWrapper;
import jp.tokyodisneyresort.portalapp.ui.common.LocationTabLayoutView;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.entryrequest.EntryRequestTicketSelectFragment;
import jp.tokyodisneyresort.portalapp.ui.qr.TicketQRScanActivity;
import jp.tokyodisneyresort.portalapp.utils.K;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;
import p032kotlin.jvm.internal.InterfaceC1341n;
import p058ta.n;
import p066w8.ActionCreate;
import p066w8.RequestStatus;
import p066w8.s;
import p070x8.P;
import p079za.G;
import p079za.InterfaceC1967g;
import p079za.k;
import p079za.l;
import w7.U;
import x7.d5;

/* JADX INFO: compiled from: EntryRequestTicketSelectFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 Z2\u00020\u0001:\u0001[B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ+\u0010\r\u001a\u00020\u00062\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0002¢\u0006\u0004\b\r\u0010\u000eJ+\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001b\u001a\u00020\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ)\u0010\"\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001d2\b\u0010!\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b\"\u0010#R\u0016\u0010'\u001a\u00020$8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b%\u0010&R\"\u0010/\u001a\u00020(8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\"\u00107\u001a\u0002008\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\"\u0010?\u001a\u0002088\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\"\u0010G\u001a\u00020@8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\u0016\u0010K\u001a\u00020H8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bI\u0010JR\u001d\u0010Q\u001a\u0004\u0018\u00010L8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bM\u0010N\u001a\u0004\bO\u0010PR\"\u0010Y\u001a\u00020R8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bS\u0010T\u001a\u0004\bU\u0010V\"\u0004\bW\u0010X¨\u0006\\"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/entryrequest/EntryRequestTicketSelectFragment;", "Le7/b;", "<init>", "()V", "LB8/b;", "actionError", "Lza/G;", "Y", "(LB8/b;)V", "", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupTicketV3;", "selectedTickets", "tickets", "N", "(Ljava/util/List;Ljava/util/List;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onActivityCreated", "(Landroid/os/Bundle;)V", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "Lx7/d5;", "b", "Lx7/d5;", "binding", "Lw8/d;", "c", "Lw8/d;", "Q", "()Lw8/d;", "setDispatcher", "(Lw8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/EntryRequestScreenStore;", "d", "Ljp/tokyodisneyresort/portalapp/flux/stores/EntryRequestScreenStore;", "X", "()Ljp/tokyodisneyresort/portalapp/flux/stores/EntryRequestScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/EntryRequestScreenStore;)V", "sharedStore", "Lx8/P;", "e", "Lx8/P;", "P", "()Lx8/P;", "setActionCreator", "(Lx8/P;)V", "actionCreator", "Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;", "f", "Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;", "V", "()Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;", "setLocationStoreWrapper", "(Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;)V", "locationStoreWrapper", "LW8/h1;", "g", "LW8/h1;", "adapterEntryRequest", "", "h", "Lza/k;", "R", "()Ljava/lang/String;", "facilityCode", "Lw7/U;", "i", "Lw7/U;", "S", "()Lw7/U;", "setGaTracker", "(Lw7/U;)V", "gaTracker", "j", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class EntryRequestTicketSelectFragment extends e7.b {
    private static final Pa.e k = new Pa.e(1, 100);

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private d5 binding;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @o7.a
    public p066w8.d dispatcher;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @o7.a
    public EntryRequestScreenStore sharedStore;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @o7.a
    public P actionCreator;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @o7.a
    public LocationStoreWrapper locationStoreWrapper;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private h1 adapterEntryRequest;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final k facilityCode = l.a(new Ka.a() { // from class: W8.O0
        @Override // Ka.a
        public final Object invoke() {
            return EntryRequestTicketSelectFragment.O(this.a);
        }
    });

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @o7.a
    public U gaTracker;

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            p066w8.d.c(EntryRequestTicketSelectFragment.this.Q(), new ActionCreate[]{EntryRequestTicketSelectFragment.this.P().x(EntryRequestTicketSelectFragment.this.R()), EntryRequestTicketSelectFragment.this.P().D((N) C1960z0.E(EntryRequestTicketSelectFragment.this.X().j())), EntryRequestTicketSelectFragment.this.P().H((List) C1960z0.E(EntryRequestTicketSelectFragment.this.X().b()))}, null, null, 6, null);
            P1.d.a(EntryRequestTicketSelectFragment.this).L(R.id.action_entryRequestTicketSelectFragment_to_entryRequestSelectFragment);
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class c implements SwipeRefreshLayout.j {
        public c() {
        }

        public final void onRefresh() {
            p066w8.d.c(EntryRequestTicketSelectFragment.this.Q(), new ActionCreate[]{EntryRequestTicketSelectFragment.this.P().k(true)}, null, null, 6, null);
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/entryrequest/EntryRequestTicketSelectFragment$d", "Lcom/google/android/material/tabs/TabLayout$d;", "Lcom/google/android/material/tabs/TabLayout$g;", "tab", "Lza/G;", "c", "(Lcom/google/android/material/tabs/TabLayout$g;)V", "b", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class d implements TabLayout.d {
        public d() {
        }

        public void a(TabLayout.g tab) {
            C1346t.f(tab, "tab");
            p066w8.d.c(EntryRequestTicketSelectFragment.this.Q(), new ActionCreate[]{EntryRequestTicketSelectFragment.this.P().s(N.values()[tab.g()])}, null, null, 6, null);
        }

        public void b(TabLayout.g tab) {
            C1346t.f(tab, "tab");
        }

        public void c(TabLayout.g tab) {
            C1346t.f(tab, "tab");
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class e implements View.OnClickListener {
        public e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            EntryRequestTicketSelectFragment.this.requireActivity().finish();
        }
    }

    /* JADX INFO: compiled from: EntryRequestTicketSelectFragment.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    static final class f implements u, InterfaceC1341n {
        private final /* synthetic */ Ka.l a;

        f(Ka.l function) {
            C1346t.f(function, "function");
            this.a = function;
        }

        @Override // p032kotlin.jvm.internal.InterfaceC1341n
        public final InterfaceC1967g<?> a() {
            return this.a;
        }

        public final /* synthetic */ void b(Object obj) {
            this.a.invoke(obj);
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof u) && (obj instanceof InterfaceC1341n)) {
                return C1346t.a(a(), ((InterfaceC1341n) obj).a());
            }
            return false;
        }

        public final int hashCode() {
            return a().hashCode();
        }
    }

    private final void N(List<? extends TicketGroupTicketV3> selectedTickets, List<? extends TicketGroupTicketV3> tickets) {
        d5 d5Var = this.binding;
        d5 d5Var2 = null;
        if (d5Var == null) {
            C1346t.w("binding");
            d5Var = null;
        }
        d5Var.A.getMenu().clear();
        if (tickets.isEmpty()) {
            return;
        }
        int i = selectedTickets.size() == tickets.size() ? R.menu.toolbar_deselect_all_right : R.menu.toolbar_select_all_right;
        d5 d5Var3 = this.binding;
        if (d5Var3 == null) {
            C1346t.w("binding");
            d5Var3 = null;
        }
        d5Var3.A.x(i);
        if (selectedTickets.isEmpty()) {
            d5 d5Var4 = this.binding;
            if (d5Var4 == null) {
                C1346t.w("binding");
                d5Var4 = null;
            }
            d5Var4.w.setText(getString(R.string.label_select_ticket_submit_empty));
        } else {
            int size = selectedTickets.size();
            String quantityString = getResources().getQuantityString(R.plurals.label_select_ticket_submit, size, Integer.valueOf(size));
            C1346t.e(quantityString, "getQuantityString(...)");
            d5 d5Var5 = this.binding;
            if (d5Var5 == null) {
                C1346t.w("binding");
                d5Var5 = null;
            }
            d5Var5.w.setText(quantityString);
        }
        d5 d5Var6 = this.binding;
        if (d5Var6 == null) {
            C1346t.w("binding");
        } else {
            d5Var2 = d5Var6;
        }
        TextView textView = d5Var2.w;
        Pa.e eVar = k;
        int first = eVar.getFirst();
        int last = eVar.getLast();
        int size2 = selectedTickets.size();
        boolean z = false;
        if (first <= size2 && size2 <= last) {
            z = true;
        }
        textView.setEnabled(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String O(EntryRequestTicketSelectFragment entryRequestTicketSelectFragment) {
        return entryRequestTicketSelectFragment.requireActivity().getIntent().getStringExtra("key_facility_code");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String R() {
        return (String) this.facilityCode.getValue();
    }

    private final void Y(final B8.b actionError) {
        if (!C1946s.T(actionError.getError())) {
            Ka.a aVar = new Ka.a() { // from class: W8.T0
                @Override // Ka.a
                public final Object invoke() {
                    return EntryRequestTicketSelectFragment.a0(this.a, actionError);
                }
            };
            Context contextRequireContext = requireContext();
            C1346t.e(contextRequireContext, "requireContext(...)");
            K.s(contextRequireContext, actionError.getError(), new Ka.a() { // from class: W8.U0
                @Override // Ka.a
                public final Object invoke() {
                    return EntryRequestTicketSelectFragment.b0();
                }
            }, aVar, null, null, false, 112, null);
            return;
        }
        String string = getString(R.string.label_snack_bar_title_error);
        C1346t.e(string, "getString(...)");
        Throwable error = actionError.getError();
        Context contextRequireContext2 = requireContext();
        C1346t.e(contextRequireContext2, "requireContext(...)");
        X8.a.a.b(new ShowSnackbarEvent(new A9.a.ErrorNotice(string, C1946s.h(error, contextRequireContext2, false, Integer.valueOf(R.string.label_not_found_ticket_error), 2, null), new Ka.a() { // from class: W8.S0
            @Override // Ka.a
            public final Object invoke() {
                return EntryRequestTicketSelectFragment.Z();
            }
        }, null)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Z() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G a0(EntryRequestTicketSelectFragment entryRequestTicketSelectFragment, B8.b bVar) {
        p066w8.d dVarQ = entryRequestTicketSelectFragment.Q();
        ActionCreate[] actions = bVar.getActions();
        p066w8.d.c(dVarQ, (ActionCreate[]) Arrays.copyOf(actions, actions.length), null, null, 6, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G b0() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G c0(EntryRequestTicketSelectFragment entryRequestTicketSelectFragment, RequestStatus it) {
        C1346t.f(it, "it");
        if (it.d() != s.REQUESTING) {
            d5 d5Var = entryRequestTicketSelectFragment.binding;
            if (d5Var == null) {
                C1346t.w("binding");
                d5Var = null;
            }
            d5Var.x.setRefreshing(false);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G d0(EntryRequestTicketSelectFragment entryRequestTicketSelectFragment, List it) {
        C1346t.f(it, "it");
        d5 d5Var = entryRequestTicketSelectFragment.binding;
        h1 h1Var = null;
        if (d5Var == null) {
            C1346t.w("binding");
            d5Var = null;
        }
        d5Var.A.getMenu().clear();
        if (!it.isEmpty()) {
            d5 d5Var2 = entryRequestTicketSelectFragment.binding;
            if (d5Var2 == null) {
                C1346t.w("binding");
                d5Var2 = null;
            }
            d5Var2.A.x(R.menu.toolbar_select_all_right);
        }
        String str = (String) entryRequestTicketSelectFragment.X().o().e();
        if (str == null) {
            str = "";
        }
        if (!C1346t.a(str, "")) {
            h1 h1Var2 = entryRequestTicketSelectFragment.adapterEntryRequest;
            if (h1Var2 == null) {
                C1346t.w("adapterEntryRequest");
                h1Var2 = null;
            }
            h1Var2.t(str);
        }
        h1 h1Var3 = entryRequestTicketSelectFragment.adapterEntryRequest;
        if (h1Var3 == null) {
            C1346t.w("adapterEntryRequest");
        } else {
            h1Var = h1Var3;
        }
        h1Var.y(it);
        p066w8.d.c(entryRequestTicketSelectFragment.Q(), new ActionCreate[]{entryRequestTicketSelectFragment.P().A("")}, null, null, 6, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G e0(EntryRequestTicketSelectFragment entryRequestTicketSelectFragment, List selectedTickets) {
        C1346t.f(selectedTickets, "selectedTickets");
        List<? extends TicketGroupTicketV3> list = (List) entryRequestTicketSelectFragment.X().p().e();
        if (list != null) {
            entryRequestTicketSelectFragment.N(selectedTickets, list);
            h1 h1Var = entryRequestTicketSelectFragment.adapterEntryRequest;
            d5 d5Var = null;
            if (h1Var == null) {
                C1346t.w("adapterEntryRequest");
                h1Var = null;
            }
            h1Var.x(selectedTickets);
            EntryRequestFacilityV2 entryRequestFacilityV2 = (EntryRequestFacilityV2) entryRequestTicketSelectFragment.X().j1().e();
            if (entryRequestFacilityV2 != null && entryRequestTicketSelectFragment.X().j().e() != entryRequestFacilityV2.K6()) {
                d5 d5Var2 = entryRequestTicketSelectFragment.binding;
                if (d5Var2 == null) {
                    C1346t.w("binding");
                } else {
                    d5Var = d5Var2;
                }
                d5Var.A.getMenu().clear();
            }
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G f0(EntryRequestTicketSelectFragment entryRequestTicketSelectFragment, N it) {
        C1346t.f(it, "it");
        d5 d5Var = entryRequestTicketSelectFragment.binding;
        if (d5Var == null) {
            C1346t.w("binding");
            d5Var = null;
        }
        d5Var.y.S(it.ordinal());
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G g0(EntryRequestTicketSelectFragment entryRequestTicketSelectFragment, List it) {
        C1346t.f(it, "it");
        h1 h1Var = entryRequestTicketSelectFragment.adapterEntryRequest;
        if (h1Var == null) {
            C1346t.w("adapterEntryRequest");
            h1Var = null;
        }
        h1Var.u(it);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G h0(EntryRequestTicketSelectFragment entryRequestTicketSelectFragment, List it) {
        C1346t.f(it, "it");
        ArrayList arrayList = new ArrayList(C1321q.v(it, 10));
        Iterator it2 = it.iterator();
        while (it2.hasNext()) {
            p058ta.l lVar = (p058ta.l) it2.next();
            Context contextRequireContext = entryRequestTicketSelectFragment.requireContext();
            C1346t.e(contextRequireContext, "requireContext(...)");
            arrayList.add(lVar.j(contextRequireContext));
        }
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            X8.a.a.b(new ShowSnackbarEvent((A9.a.TicketDeleteNotice) it3.next()));
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G i0(EntryRequestTicketSelectFragment entryRequestTicketSelectFragment, List it) {
        C1346t.f(it, "it");
        ArrayList arrayList = new ArrayList();
        Iterator it2 = it.iterator();
        while (it2.hasNext()) {
            K0 k0 = (K0) it2.next();
            Context contextRequireContext = entryRequestTicketSelectFragment.requireContext();
            C1346t.e(contextRequireContext, "requireContext(...)");
            A9.a.TicketDeleteNotice ticketDeleteNoticeB = C1925g1.b(k0, contextRequireContext);
            if (ticketDeleteNoticeB != null) {
                arrayList.add(ticketDeleteNoticeB);
            }
        }
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            X8.a.a.b(new ShowSnackbarEvent((A9.a.TicketDeleteNotice) it3.next()));
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G j0(EntryRequestTicketSelectFragment entryRequestTicketSelectFragment, Boolean bool) {
        B8.b actionError;
        if (bool.booleanValue()) {
            p066w8.d.c(entryRequestTicketSelectFragment.Q(), new ActionCreate[]{entryRequestTicketSelectFragment.P().o(), entryRequestTicketSelectFragment.P().q()}, null, null, 6, null);
            FetchTicketGroupResult fetchTicketGroupResult = (FetchTicketGroupResult) entryRequestTicketSelectFragment.X().m().e();
            if (fetchTicketGroupResult != null && (actionError = fetchTicketGroupResult.getActionError()) != null) {
                entryRequestTicketSelectFragment.Y(actionError);
            }
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G m0(EntryRequestTicketSelectFragment entryRequestTicketSelectFragment, B8.b it) {
        C1346t.f(it, "it");
        entryRequestTicketSelectFragment.Y(it);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean n0(EntryRequestTicketSelectFragment entryRequestTicketSelectFragment, MenuItem menuItem) {
        int itemId = menuItem.getItemId();
        if (itemId == R.id.select_all) {
            p066w8.d.c(entryRequestTicketSelectFragment.Q(), new ActionCreate[]{entryRequestTicketSelectFragment.P().p()}, null, null, 6, null);
            return true;
        }
        if (itemId != R.id.deselect_all) {
            return false;
        }
        p066w8.d.c(entryRequestTicketSelectFragment.Q(), new ActionCreate[]{entryRequestTicketSelectFragment.P().j()}, null, null, 6, null);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G o0(EntryRequestTicketSelectFragment entryRequestTicketSelectFragment, TicketGroupTicketV3 it) {
        C1346t.f(it, "it");
        p066w8.d.c(entryRequestTicketSelectFragment.Q(), new ActionCreate[]{entryRequestTicketSelectFragment.P().w(it)}, null, null, 6, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G p0(EntryRequestTicketSelectFragment entryRequestTicketSelectFragment) {
        TicketQRScanActivity.Companion companion = TicketQRScanActivity.INSTANCE;
        Context contextRequireContext = entryRequestTicketSelectFragment.requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        p058ta.f fVar = p058ta.f.ENTRY_REQUEST;
        N n = (N) entryRequestTicketSelectFragment.X().j().e();
        if (n == null) {
            n = N.b;
        }
        entryRequestTicketSelectFragment.startActivityForResult(companion.a(contextRequireContext, fVar, n, n.e.b), 1);
        return G.a;
    }

    public final P P() {
        P p = this.actionCreator;
        if (p != null) {
            return p;
        }
        C1346t.w("actionCreator");
        return null;
    }

    public final p066w8.d Q() {
        p066w8.d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C1346t.w("dispatcher");
        return null;
    }

    public final U S() {
        U u = this.gaTracker;
        if (u != null) {
            return u;
        }
        C1346t.w("gaTracker");
        return null;
    }

    public final LocationStoreWrapper V() {
        LocationStoreWrapper locationStoreWrapper = this.locationStoreWrapper;
        if (locationStoreWrapper != null) {
            return locationStoreWrapper;
        }
        C1346t.w("locationStoreWrapper");
        return null;
    }

    public final EntryRequestScreenStore X() {
        EntryRequestScreenStore entryRequestScreenStore = this.sharedStore;
        if (entryRequestScreenStore != null) {
            return entryRequestScreenStore;
        }
        C1346t.w("sharedStore");
        return null;
    }

    public void onActivityCreated(Bundle savedInstanceState) {
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(savedInstanceState);
        LiveData<RequestStatus> liveDataF = X().f();
        m viewLifecycleOwner = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataF, viewLifecycleOwner, new Ka.l() { // from class: W8.Y0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestTicketSelectFragment.c0(this.a, (RequestStatus) obj);
            }
        });
        LiveData<List<TicketGroupTicketV3>> liveDataP = X().p();
        m viewLifecycleOwner2 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataP, viewLifecycleOwner2, new Ka.l() { // from class: W8.Z0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestTicketSelectFragment.d0(this.a, (List) obj);
            }
        });
        LiveData<List<TicketGroupTicketV3>> liveDataB = X().b();
        m viewLifecycleOwner3 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataB, viewLifecycleOwner3, new Ka.l() { // from class: W8.a1
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestTicketSelectFragment.e0(this.a, (List) obj);
            }
        });
        LiveData<N> liveDataJ = X().j();
        m viewLifecycleOwner4 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner4, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataJ, viewLifecycleOwner4, new Ka.l() { // from class: W8.b1
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestTicketSelectFragment.f0(this.a, (O7.N) obj);
            }
        });
        LiveData<List<TicketGroupTicketV3>> liveDataM1 = X().m1();
        m viewLifecycleOwner5 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner5, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataM1, viewLifecycleOwner5, new Ka.l() { // from class: W8.c1
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestTicketSelectFragment.g0(this.a, (List) obj);
            }
        });
        LiveData<List<p058ta.l>> liveDataG = X().g();
        m viewLifecycleOwner6 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner6, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataG, viewLifecycleOwner6, new Ka.l() { // from class: W8.d1
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestTicketSelectFragment.h0(this.a, (List) obj);
            }
        });
        LiveData<List<K0>> liveDataQ = X().q();
        m viewLifecycleOwner7 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner7, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataQ, viewLifecycleOwner7, new Ka.l() { // from class: W8.P0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestTicketSelectFragment.i0(this.a, (List) obj);
            }
        });
        C1960z0.y(X().m()).i(getViewLifecycleOwner(), new f(new Ka.l() { // from class: W8.Q0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestTicketSelectFragment.j0(this.a, (Boolean) obj);
            }
        }));
        LiveData<B8.b> liveDataA = X().a();
        m viewLifecycleOwner8 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner8, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataA, viewLifecycleOwner8, new Ka.l() { // from class: W8.R0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestTicketSelectFragment.m0(this.a, (B8.b) obj);
            }
        });
    }

    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        String stringExtra;
        super/*androidx.fragment.app.Fragment*/.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1 && resultCode == -1) {
            if (data == null || (stringExtra = data.getStringExtra("key_scanned_ticket_no")) == null) {
                stringExtra = "";
            }
            p066w8.d.c(Q(), new ActionCreate[]{P().A(stringExtra), P().o(), P().v(stringExtra)}, null, null, 6, null);
        }
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C1346t.f(inflater, "inflater");
        this.binding = d5.D(inflater);
        if (C1346t.a(X().isInitialized().e(), Boolean.FALSE)) {
            p066w8.d.c(Q(), new ActionCreate[]{P().m(R(), ((LocationState) V().getStore().b()).getParkType()), P().k(true)}, p066w8.u.FULL_SCREEN, null, 4, null);
        }
        ViewDataBinding viewDataBinding = this.binding;
        if (viewDataBinding == null) {
            C1346t.w("binding");
            viewDataBinding = null;
        }
        View viewO = viewDataBinding.o();
        C1346t.e(viewO, "getRoot(...)");
        return viewO;
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        C1346t.f(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        d5 d5Var = this.binding;
        d5 d5Var2 = null;
        if (d5Var == null) {
            C1346t.w("binding");
            d5Var = null;
        }
        OlcToolbar olcToolbar = d5Var.A;
        C1346t.c(olcToolbar);
        olcToolbar.setNavigationOnClickListener(new e());
        olcToolbar.setOnMenuItemClickListener(new Toolbar.h() { // from class: W8.V0
            public final boolean onMenuItemClick(MenuItem menuItem) {
                return EntryRequestTicketSelectFragment.n0(this.a, menuItem);
            }
        });
        d5 d5Var3 = this.binding;
        if (d5Var3 == null) {
            C1346t.w("binding");
            d5Var3 = null;
        }
        TextView nextStepText = d5Var3.w;
        C1346t.e(nextStepText, "nextStepText");
        nextStepText.setOnClickListener(new b());
        Context contextRequireContext = requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        h1 h1Var = new h1(contextRequireContext);
        h1Var.w(new Ka.l() { // from class: W8.W0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestTicketSelectFragment.o0(this.a, (TicketGroupTicketV3) obj);
            }
        });
        h1Var.v(new Ka.a() { // from class: W8.X0
            @Override // Ka.a
            public final Object invoke() {
                return EntryRequestTicketSelectFragment.p0(this.a);
            }
        });
        this.adapterEntryRequest = h1Var;
        d5 d5Var4 = this.binding;
        if (d5Var4 == null) {
            C1346t.w("binding");
            d5Var4 = null;
        }
        RecyclerView recyclerView = d5Var4.z;
        h1 h1Var2 = this.adapterEntryRequest;
        if (h1Var2 == null) {
            C1346t.w("adapterEntryRequest");
            h1Var2 = null;
        }
        recyclerView.setAdapter(h1Var2);
        d5 d5Var5 = this.binding;
        if (d5Var5 == null) {
            C1346t.w("binding");
            d5Var5 = null;
        }
        LocationTabLayoutView tabLocation = d5Var5.y;
        C1346t.e(tabLocation, "tabLocation");
        tabLocation.d(new d());
        d5 d5Var6 = this.binding;
        if (d5Var6 == null) {
            C1346t.w("binding");
        } else {
            d5Var2 = d5Var6;
        }
        SwipeRefreshLayout swipeContainer = d5Var2.x;
        C1346t.e(swipeContainer, "swipeContainer");
        swipeContainer.setOnRefreshListener(new c());
        S().w1("EntryRequest_TicketSelect");
        w7.d dVar = w7.d.a;
        Context contextRequireContext2 = requireContext();
        C1346t.e(contextRequireContext2, "requireContext(...)");
        dVar.k(contextRequireContext2, w7.b.k0);
    }
}
