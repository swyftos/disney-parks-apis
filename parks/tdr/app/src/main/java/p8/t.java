package P8;

import O7.K0;
import O7.N;
import U7.C1925g1;
import U7.C1946s;
import U7.C1960z0;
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
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.google.android.material.tabs.TabLayout;
import java.net.SocketTimeoutException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.apis.exceptions.ApiException;
import jp.tokyodisneyresort.portalapp.domain.apis.exceptions.UnavailableException;
import jp.tokyodisneyresort.portalapp.exceptions.OfflineException;
import jp.tokyodisneyresort.portalapp.flux.stores.ticketselect.TicketSelectScreenStore;
import jp.tokyodisneyresort.portalapp.ui.common.LocationTabLayoutView;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.qr.TicketQRScanActivity;
import jp.tokyodisneyresort.portalapp.utils.K;
import jp.tokyodisneyresort.portalapp.utils.L;
import jp.tokyodisneyresort.portalapp.utils.ViewOnClickListenerC1270a0;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;
import p032kotlin.jvm.internal.InterfaceC1341n;
import p066w8.ActionCreate;
import p066w8.RequestStatus;
import p079za.G;
import p079za.InterfaceC1967g;
import x7.x6;

/* JADX INFO: compiled from: TicketSelectFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\b&\u0018\u0000 m2\u00020\u0001:\u0001nB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0003J+\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0016\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J)\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00182\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\"\u0010&\u001a\u00020\u001f8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\"\u0010.\u001a\u00020'8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\"\u00106\u001a\u00020/8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u0016\u0010:\u001a\u0002078\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b8\u00109R$\u0010B\u001a\u0004\u0018\u00010;8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\"\u0010J\u001a\u00020C8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR\"\u0010Q\u001a\u00020\u00188\u0014@\u0014X\u0095\u000e¢\u0006\u0012\n\u0004\bK\u0010L\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR(\u0010Y\u001a\b\u0012\u0004\u0012\u00020\u00060R8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bS\u0010T\u001a\u0004\bU\u0010V\"\u0004\bW\u0010XR(\u0010]\u001a\b\u0012\u0004\u0012\u00020\u00060R8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bZ\u0010T\u001a\u0004\b[\u0010V\"\u0004\b\\\u0010XR.\u0010f\u001a\u000e\u0012\u0004\u0012\u00020_\u0012\u0004\u0012\u00020\u00060^8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b`\u0010a\u001a\u0004\bb\u0010c\"\u0004\bd\u0010eR\u001c\u0010l\u001a\u00020g8&@&X¦\u000e¢\u0006\f\u001a\u0004\bh\u0010i\"\u0004\bj\u0010k¨\u0006o"}, d2 = {"LP8/t;", "Le7/b;", "<init>", "()V", "LB8/b;", "actionError", "Lza/G;", "b0", "(LB8/b;)V", "N", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onActivityCreated", "(Landroid/os/Bundle;)V", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "Lx7/x6;", "b", "Lx7/x6;", "Q", "()Lx7/x6;", "s0", "(Lx7/x6;)V", "binding", "Ljp/tokyodisneyresort/portalapp/flux/stores/ticketselect/TicketSelectScreenStore;", "c", "Ljp/tokyodisneyresort/portalapp/flux/stores/ticketselect/TicketSelectScreenStore;", "Z", "()Ljp/tokyodisneyresort/portalapp/flux/stores/ticketselect/TicketSelectScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/ticketselect/TicketSelectScreenStore;)V", "sharedStore", "Ly8/b;", "d", "Ly8/b;", "P", "()Ly8/b;", "setActionCreator", "(Ly8/b;)V", "actionCreator", "LP8/d;", "e", "LP8/d;", "ticketSelectAdapter", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "f", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "R", "()Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "u0", "(Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;)V", "categoryType", "Lta/f;", "g", "Lta/f;", "getScanType", "()Lta/f;", "v0", "(Lta/f;)V", "scanType", "h", "I", "a0", "()I", "setSubmitButtonQuantityStrResId", "(I)V", "submitButtonQuantityStrResId", "Lkotlin/Function0;", "i", "LKa/a;", "X", "()LKa/a;", "setOnNextStepClick", "(LKa/a;)V", "onNextStepClick", "j", "V", "setFetchTicketGroup", "fetchTicketGroup", "Lkotlin/Function1;", "", "k", "LKa/l;", "Y", "()LKa/l;", "setOnTicketScanResult", "(LKa/l;)V", "onTicketScanResult", "Lw8/d;", "S", "()Lw8/d;", "setDispatcher", "(Lw8/d;)V", "dispatcher", "l", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public abstract class t extends e7.b {
    private static final Pa.e m = new Pa.e(1, 100);

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    protected x6 binding;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @o7.a
    public TicketSelectScreenStore sharedStore;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @o7.a
    public p074y8.b actionCreator;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private P8.d ticketSelectAdapter;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b categoryType;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private p058ta.f scanType = p058ta.f.FASTPASS;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private int submitButtonQuantityStrResId = R.plurals.label_select_ticket_submit;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private Ka.a<G> onNextStepClick = new Ka.a() { // from class: P8.s
        @Override // Ka.a
        public final Object invoke() {
            return t.n0();
        }
    };

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private Ka.a<G> fetchTicketGroup = new Ka.a() { // from class: P8.f
        @Override // Ka.a
        public final Object invoke() {
            return t.O(this.a);
        }
    };

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private Ka.l<? super String, G> onTicketScanResult = new Ka.l() { // from class: P8.g
        @Override // Ka.l
        public final Object invoke(Object obj) {
            return t.o0(this.a, (String) obj);
        }
    };

    /* JADX INFO: compiled from: TicketSelectFragment.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    static final class b implements Ka.l<?, G> {
        b() {
        }

        public final void a(List<? extends p8.a> it) {
            C1346t.f(it, "it");
            t.this.N();
            String str = (String) t.this.Z().o().e();
            P8.d dVar = null;
            if (str != null && str.length() != 0) {
                P8.d dVar2 = t.this.ticketSelectAdapter;
                if (dVar2 == null) {
                    C1346t.w("ticketSelectAdapter");
                    dVar2 = null;
                }
                dVar2.u(str);
            }
            P8.d dVar3 = t.this.ticketSelectAdapter;
            if (dVar3 == null) {
                C1346t.w("ticketSelectAdapter");
            } else {
                dVar = dVar3;
            }
            dVar.A(it);
            p066w8.d.c(t.this.S(), new ActionCreate[]{t.this.P().z()}, null, null, 6, null);
        }

        @Override // Ka.l
        public /* bridge */ /* synthetic */ G invoke(Object obj) {
            a((List) obj);
            return G.a;
        }
    }

    /* JADX INFO: compiled from: TicketSelectFragment.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    static final class c implements Ka.l<?, G> {
        c() {
        }

        public final void a(List<? extends p8.a> it) {
            C1346t.f(it, "it");
            t.this.N();
            P8.d dVar = t.this.ticketSelectAdapter;
            if (dVar == null) {
                C1346t.w("ticketSelectAdapter");
                dVar = null;
            }
            dVar.z(it);
        }

        @Override // Ka.l
        public /* bridge */ /* synthetic */ G invoke(Object obj) {
            a((List) obj);
            return G.a;
        }
    }

    /* JADX INFO: compiled from: TicketSelectFragment.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    static final class d implements Ka.l<?, G> {
        d() {
        }

        public final void a(List<? extends p8.a> it) {
            C1346t.f(it, "it");
            P8.d dVar = t.this.ticketSelectAdapter;
            if (dVar == null) {
                C1346t.w("ticketSelectAdapter");
                dVar = null;
            }
            dVar.v(it);
        }

        @Override // Ka.l
        public /* bridge */ /* synthetic */ G invoke(Object obj) {
            a((List) obj);
            return G.a;
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class e implements View.OnClickListener {
        public e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            P1.d.a(t.this).L(R.id.action_refactoredFastPassTicketSelectFragment_to_refactoredFastPassAttractionSelectFragment);
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class f implements SwipeRefreshLayout.j {
        public f() {
        }

        public final void onRefresh() {
            t.this.V().invoke();
            p066w8.d.c(t.this.S(), new ActionCreate[]{t.this.P().t()}, null, null, 6, null);
            p066w8.d.c(t.this.S(), new ActionCreate[]{t.this.P().i()}, null, null, 6, null);
            p066w8.d.c(t.this.S(), new ActionCreate[]{t.this.P().e()}, null, null, 6, null);
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"P8/t$g", "Lcom/google/android/material/tabs/TabLayout$d;", "Lcom/google/android/material/tabs/TabLayout$g;", "tab", "Lza/G;", "c", "(Lcom/google/android/material/tabs/TabLayout$g;)V", "b", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class g implements TabLayout.d {
        public g() {
        }

        public void a(TabLayout.g tab) {
            C1346t.f(tab, "tab");
            p066w8.d.c(t.this.S(), new ActionCreate[]{t.this.P().r(N.values()[tab.g()])}, null, null, 6, null);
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
    public static final class h implements View.OnClickListener {
        public h() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            t.this.requireActivity().finish();
        }
    }

    /* JADX INFO: compiled from: TicketSelectFragment.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    static final class i implements androidx.lifecycle.u, InterfaceC1341n {
        private final /* synthetic */ Ka.l a;

        i(Ka.l function) {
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
            if ((obj instanceof androidx.lifecycle.u) && (obj instanceof InterfaceC1341n)) {
                return C1346t.a(a(), ((InterfaceC1341n) obj).a());
            }
            return false;
        }

        public final int hashCode() {
            return a().hashCode();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void N() {
        List listK = (List) Z().p().e();
        if (listK == null) {
            listK = C1321q.k();
        }
        List listK2 = (List) Z().b().e();
        if (listK2 == null) {
            listK2 = C1321q.k();
        }
        List listK3 = (List) Z().k().e();
        if (listK3 == null) {
            listK3 = C1321q.k();
        }
        List listF0 = C1321q.F0(listK, listK3);
        Q().B.getMenu().clear();
        boolean z = false;
        if (listK.isEmpty() || listK3.containsAll(listK)) {
            Q().x.setText(getString(R.string.label_select_ticket_submit_empty));
            Q().x.setEnabled(false);
            return;
        }
        Q().B.x(listK2.size() == listF0.size() ? R.menu.toolbar_deselect_all_right : R.menu.toolbar_select_all_right);
        if (listK2.isEmpty()) {
            Q().x.setText(getString(R.string.label_select_ticket_submit_empty));
        } else {
            int size = listK2.size();
            String quantityString = getResources().getQuantityString(getSubmitButtonQuantityStrResId(), size, Integer.valueOf(size));
            C1346t.e(quantityString, "getQuantityString(...)");
            Q().x.setText(quantityString);
        }
        TextView textView = Q().x;
        Pa.e eVar = m;
        int first = eVar.getFirst();
        int last = eVar.getLast();
        int size2 = listK2.size();
        if (first <= size2 && size2 <= last) {
            z = true;
        }
        textView.setEnabled(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G O(t tVar) {
        p066w8.d.c(tVar.S(), new ActionCreate[]{p074y8.b.C0213b.i(tVar.P(), tVar.categoryType, null, null, 6, null)}, p066w8.u.FULL_SCREEN, null, 4, null);
        return G.a;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:35:0x009a  */
    private final void b0(final B8.b actionError) {
        L l;
        ApiException error = actionError.getError();
        if (C1946s.T(error)) {
            String string = getString(R.string.label_snack_bar_title_error);
            C1346t.e(string, "getString(...)");
            Context contextRequireContext = requireContext();
            C1346t.e(contextRequireContext, "requireContext(...)");
            X8.a.a.b(new ShowSnackbarEvent(new A9.a.ErrorNotice(string, C1946s.h(error, contextRequireContext, false, Integer.valueOf(R.string.label_not_found_ticket_error), 2, null), new Ka.a() { // from class: P8.h
                @Override // Ka.a
                public final Object invoke() {
                    return t.c0();
                }
            }, null)));
            return;
        }
        if ((error instanceof OfflineException) || (error instanceof SocketTimeoutException) || (error instanceof UnavailableException)) {
            l = L.SNACKBAR;
        } else if (error instanceof ApiException) {
            switch (error.a().a()) {
                case "error.systemMaintenance":
                    l = L.SNACKBAR;
                    break;
                case "error.invalidVersion":
                    l = L.DIALOG;
                    break;
                case "error.invalidRefreshToken":
                    l = L.DIALOG;
                    break;
                case "error.ticketNotFound":
                    l = L.SNACKBAR;
                    break;
                default:
                    l = L.DIALOG;
                    break;
            }
        } else {
            l = L.DIALOG;
        }
        L l2 = l;
        Ka.a aVar = new Ka.a() { // from class: P8.i
            @Override // Ka.a
            public final Object invoke() {
                return t.d0(this.a, actionError);
            }
        };
        Context contextRequireContext2 = requireContext();
        C1346t.e(contextRequireContext2, "requireContext(...)");
        K.s(contextRequireContext2, error, new Ka.a() { // from class: P8.j
            @Override // Ka.a
            public final Object invoke() {
                return t.e0();
            }
        }, aVar, l2, null, false, 96, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G c0() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G d0(t tVar, B8.b bVar) {
        p066w8.d dVarS = tVar.S();
        ActionCreate[] actions = bVar.getActions();
        p066w8.d.c(dVarS, (ActionCreate[]) Arrays.copyOf(actions, actions.length), null, bVar.getErrorTag(), 2, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G e0() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G f0(t tVar, RequestStatus it) {
        C1346t.f(it, "it");
        if (it.d() != p066w8.s.REQUESTING) {
            tVar.Q().y.setRefreshing(false);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G g0(t tVar, N it) {
        C1346t.f(it, "it");
        tVar.Q().z.S(it.ordinal());
        tVar.N();
        P8.d dVar = tVar.ticketSelectAdapter;
        if (dVar == null) {
            C1346t.w("ticketSelectAdapter");
            dVar = null;
        }
        dVar.y(it);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G h0(t tVar, List it) {
        C1346t.f(it, "it");
        Iterator it2 = it.iterator();
        while (it2.hasNext()) {
            p058ta.l lVar = (p058ta.l) it2.next();
            X8.a aVar = X8.a.a;
            Context contextRequireContext = tVar.requireContext();
            C1346t.e(contextRequireContext, "requireContext(...)");
            aVar.b(new ShowSnackbarEvent(lVar.j(contextRequireContext)));
        }
        p066w8.d.c(tVar.S(), new ActionCreate[]{tVar.P().k()}, null, null, 6, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G i0(t tVar, List it) {
        C1346t.f(it, "it");
        ArrayList arrayList = new ArrayList();
        Iterator it2 = it.iterator();
        while (it2.hasNext()) {
            K0 k0 = (K0) it2.next();
            Context contextRequireContext = tVar.requireContext();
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
        p066w8.d.c(tVar.S(), new ActionCreate[]{tVar.P().C()}, null, null, 6, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G j0(t tVar, Boolean bool) {
        B8.b actionError;
        if (bool.booleanValue()) {
            p066w8.d.c(tVar.S(), new ActionCreate[]{tVar.P().s(tVar.categoryType), tVar.P().n()}, null, null, 6, null);
            FetchTicketGroupResult fetchTicketGroupResult = (FetchTicketGroupResult) tVar.Z().m().e();
            if (fetchTicketGroupResult != null && (actionError = fetchTicketGroupResult.getActionError()) != null) {
                tVar.b0(actionError);
            }
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G m0(t tVar, B8.b it) {
        C1346t.f(it, "it");
        tVar.b0(it);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G n0() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G o0(t tVar, String encryptTicketNo) {
        C1346t.f(encryptTicketNo, "encryptTicketNo");
        p066w8.d.c(tVar.S(), new ActionCreate[]{tVar.P().s(tVar.categoryType), tVar.P().g(encryptTicketNo)}, null, null, 6, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G p0(t tVar) {
        N n = (N) tVar.Z().j().e();
        if (n != null) {
            TicketQRScanActivity.Companion aVar = TicketQRScanActivity.INSTANCE;
            Context contextRequireContext = tVar.requireContext();
            C1346t.e(contextRequireContext, "requireContext(...)");
            tVar.startActivityForResult(aVar.a(contextRequireContext, tVar.scanType, n, ta.n.e.b), 1);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G q0(t tVar, p8.a it) {
        C1346t.f(it, "it");
        p066w8.d.c(tVar.S(), new ActionCreate[]{tVar.P().D(it)}, null, null, 6, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean r0(t tVar, MenuItem menuItem) {
        int itemId = menuItem.getItemId();
        if (itemId == R.id.select_all) {
            p066w8.d.c(tVar.S(), new ActionCreate[]{tVar.P().q()}, null, null, 6, null);
            return true;
        }
        if (itemId != R.id.deselect_all) {
            return false;
        }
        p066w8.d.c(tVar.S(), new ActionCreate[]{tVar.P().l()}, null, null, 6, null);
        return true;
    }

    public final p074y8.b P() {
        p074y8.b bVar = this.actionCreator;
        if (bVar != null) {
            return bVar;
        }
        C1346t.w("actionCreator");
        return null;
    }

    protected final x6 Q() {
        x6 x6Var = this.binding;
        if (x6Var != null) {
            return x6Var;
        }
        C1346t.w("binding");
        return null;
    }

    /* JADX INFO: renamed from: R, reason: from getter */
    protected final jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b getCategoryType() {
        return this.categoryType;
    }

    public abstract p066w8.d S();

    public Ka.a<G> V() {
        return this.fetchTicketGroup;
    }

    public Ka.a<G> X() {
        return this.onNextStepClick;
    }

    public Ka.l<String, G> Y() {
        return this.onTicketScanResult;
    }

    public final TicketSelectScreenStore Z() {
        TicketSelectScreenStore ticketSelectScreenStore = this.sharedStore;
        if (ticketSelectScreenStore != null) {
            return ticketSelectScreenStore;
        }
        C1346t.w("sharedStore");
        return null;
    }

    /* JADX INFO: renamed from: a0, reason: from getter */
    protected int getSubmitButtonQuantityStrResId() {
        return this.submitButtonQuantityStrResId;
    }

    public void onActivityCreated(Bundle savedInstanceState) {
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(savedInstanceState);
        LiveData<RequestStatus> liveDataF = Z().f();
        androidx.lifecycle.m viewLifecycleOwner = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataF, viewLifecycleOwner, new Ka.l() { // from class: P8.e
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return t.f0(this.a, (RequestStatus) obj);
            }
        });
        LiveData<? extends List<p8.a>> liveDataP = Z().p();
        androidx.lifecycle.m viewLifecycleOwner2 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataP, viewLifecycleOwner2, new b());
        LiveData<? extends List<p8.a>> liveDataB = Z().b();
        androidx.lifecycle.m viewLifecycleOwner3 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataB, viewLifecycleOwner3, new c());
        LiveData<? extends List<p8.a>> liveDataK = Z().k();
        androidx.lifecycle.m viewLifecycleOwner4 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner4, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataK, viewLifecycleOwner4, new d());
        LiveData<N> liveDataJ = Z().j();
        androidx.lifecycle.m viewLifecycleOwner5 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner5, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataJ, viewLifecycleOwner5, new Ka.l() { // from class: P8.k
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return t.g0(this.a, (N) obj);
            }
        });
        LiveData<List<p058ta.l>> liveDataG = Z().g();
        androidx.lifecycle.m viewLifecycleOwner6 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner6, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataG, viewLifecycleOwner6, new Ka.l() { // from class: P8.l
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return t.h0(this.a, (List) obj);
            }
        });
        LiveData<List<K0>> liveDataQ = Z().q();
        androidx.lifecycle.m viewLifecycleOwner7 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner7, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataQ, viewLifecycleOwner7, new Ka.l() { // from class: P8.m
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return t.i0(this.a, (List) obj);
            }
        });
        C1960z0.y(Z().m()).i(getViewLifecycleOwner(), new i(new Ka.l() { // from class: P8.n
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return t.j0(this.a, (Boolean) obj);
            }
        }));
        LiveData<B8.b> liveDataA = Z().a();
        androidx.lifecycle.m viewLifecycleOwner8 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner8, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataA, viewLifecycleOwner8, new Ka.l() { // from class: P8.o
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return t.m0(this.a, (B8.b) obj);
            }
        });
    }

    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        String stringExtra;
        if (requestCode == 1 && resultCode == -1) {
            if (data == null || (stringExtra = data.getStringExtra("key_scanned_ticket_no")) == null) {
                stringExtra = "";
            }
            Y().invoke(stringExtra);
        }
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C1346t.f(inflater, "inflater");
        s0(x6.D(inflater));
        View viewO = Q().o();
        C1346t.e(viewO, "getRoot(...)");
        return viewO;
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        C1346t.f(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        OlcToolbar olcToolbar = Q().B;
        C1346t.c(olcToolbar);
        olcToolbar.setNavigationOnClickListener(new h());
        olcToolbar.setOnMenuItemClickListener(new Toolbar.h() { // from class: P8.p
            public final boolean onMenuItemClick(MenuItem menuItem) {
                return t.r0(this.a, menuItem);
            }
        });
        TextView nextStepText = Q().x;
        C1346t.e(nextStepText, "nextStepText");
        nextStepText.setOnClickListener(new e());
        SwipeRefreshLayout swipeContainer = Q().y;
        C1346t.e(swipeContainer, "swipeContainer");
        swipeContainer.setOnRefreshListener(new f());
        LocationTabLayoutView tabLocation = Q().z;
        C1346t.e(tabLocation, "tabLocation");
        tabLocation.d(new g());
        Context contextRequireContext = requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        P8.d dVar = new P8.d(contextRequireContext);
        dVar.x(new Ka.l() { // from class: P8.q
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return t.q0(this.a, (p8.a) obj);
            }
        });
        dVar.w(new Ka.a() { // from class: P8.r
            @Override // Ka.a
            public final Object invoke() {
                return t.p0(this.a);
            }
        });
        dVar.t(this.categoryType);
        this.ticketSelectAdapter = dVar;
        RecyclerView recyclerView = Q().A;
        P8.d dVar2 = this.ticketSelectAdapter;
        if (dVar2 == null) {
            C1346t.w("ticketSelectAdapter");
            dVar2 = null;
        }
        recyclerView.setAdapter(dVar2);
        Q().A.setItemAnimator((RecyclerView.m) null);
        TextView nextStepText2 = Q().x;
        C1346t.e(nextStepText2, "nextStepText");
        nextStepText2.setOnClickListener(new ViewOnClickListenerC1270a0(nextStepText2, X()));
        LocationTabLayoutView locationTabLayoutView = Q().z;
        N n = (N) Z().j().e();
        locationTabLayoutView.S(n != null ? n.ordinal() : 0);
        if (C1346t.a(Z().isInitialized().e(), Boolean.FALSE)) {
            V().invoke();
            p066w8.d.c(S(), new ActionCreate[]{P().t()}, null, null, 6, null);
            p066w8.d.c(S(), new ActionCreate[]{P().i()}, null, null, 6, null);
            p066w8.d.c(S(), new ActionCreate[]{P().e()}, null, null, 6, null);
        }
    }

    protected final void s0(x6 x6Var) {
        C1346t.f(x6Var, "<set-?>");
        this.binding = x6Var;
    }

    protected final void u0(jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar) {
        this.categoryType = bVar;
    }

    protected final void v0(p058ta.f fVar) {
        C1346t.f(fVar, "<set-?>");
        this.scanType = fVar;
    }
}
