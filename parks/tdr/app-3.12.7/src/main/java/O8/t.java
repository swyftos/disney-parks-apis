package O8;

import L7.K0;
import L7.N;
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
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.disney.id.android.Guest;
import com.google.android.material.tabs.TabLayout;
import java.net.SocketTimeoutException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.R$menu;
import jp.tokyodisneyresort.portalapp.R$plurals;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.domain.apis.exceptions.ApiException;
import jp.tokyodisneyresort.portalapp.domain.apis.exceptions.UnavailableException;
import jp.tokyodisneyresort.portalapp.exceptions.OfflineException;
import jp.tokyodisneyresort.portalapp.flux.stores.ticketselect.TicketSelectScreenStore;
import jp.tokyodisneyresort.portalapp.ui.common.LocationTabLayoutView;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.qr.TicketQRScanActivity;
import jp.tokyodisneyresort.portalapp.utils.M;
import jp.tokyodisneyresort.portalapp.utils.ViewOnClickListenerC4365c0;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p144kotlin.jvm.internal.InterfaceC4443n;
import p205p8.InterfaceC4805a;
import p256t7.AbstractC5090v6;
import p283v8.ActionCreate;
import p283v8.RequestStatus;
import p283v8.v;
import p311xa.A0;
import p311xa.C5742s;
import p311xa.i1;
import p337za.G;
import p337za.InterfaceC5828g;

/* JADX INFO: compiled from: TicketSelectFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\b&\u0018\u0000 m2\u00020\u0001:\u0001nB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0003J+\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0016\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J)\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00182\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\"\u0010&\u001a\u00020\u001f8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\"\u0010.\u001a\u00020'8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\"\u00106\u001a\u00020/8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u0016\u0010:\u001a\u0002078\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b8\u00109R$\u0010B\u001a\u0004\u0018\u00010;8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\"\u0010J\u001a\u00020C8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR\"\u0010Q\u001a\u00020\u00188\u0014@\u0014X\u0095\u000e¢\u0006\u0012\n\u0004\bK\u0010L\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR(\u0010Y\u001a\b\u0012\u0004\u0012\u00020\u00060R8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bS\u0010T\u001a\u0004\bU\u0010V\"\u0004\bW\u0010XR(\u0010]\u001a\b\u0012\u0004\u0012\u00020\u00060R8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bZ\u0010T\u001a\u0004\b[\u0010V\"\u0004\b\\\u0010XR.\u0010f\u001a\u000e\u0012\u0004\u0012\u00020_\u0012\u0004\u0012\u00020\u00060^8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b`\u0010a\u001a\u0004\bb\u0010c\"\u0004\bd\u0010eR\u001c\u0010l\u001a\u00020g8&@&X¦\u000e¢\u0006\f\u001a\u0004\bh\u0010i\"\u0004\bj\u0010k¨\u0006o"}, d2 = {"LO8/t;", "La7/b;", "<init>", "()V", "LA8/b;", "actionError", "Lza/G;", "b0", "(LA8/b;)V", "L", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onActivityCreated", "(Landroid/os/Bundle;)V", "", "requestCode", "resultCode", "Landroid/content/Intent;", Guest.DATA, "onActivityResult", "(IILandroid/content/Intent;)V", "Lt7/v6;", "b", "Lt7/v6;", "O", "()Lt7/v6;", "t0", "(Lt7/v6;)V", "binding", "Ljp/tokyodisneyresort/portalapp/flux/stores/ticketselect/TicketSelectScreenStore;", "c", "Ljp/tokyodisneyresort/portalapp/flux/stores/ticketselect/TicketSelectScreenStore;", "Y", "()Ljp/tokyodisneyresort/portalapp/flux/stores/ticketselect/TicketSelectScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/ticketselect/TicketSelectScreenStore;)V", "sharedStore", "Lx8/b;", "d", "Lx8/b;", "N", "()Lx8/b;", "setActionCreator", "(Lx8/b;)V", "actionCreator", "LO8/d;", "e", "LO8/d;", "ticketSelectAdapter", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "f", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "Q", "()Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "u0", "(Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;)V", "categoryType", "Lsa/f;", "g", "Lsa/f;", "getScanType", "()Lsa/f;", "w0", "(Lsa/f;)V", "scanType", "h", "I", "Z", "()I", "setSubmitButtonQuantityStrResId", "(I)V", "submitButtonQuantityStrResId", "Lkotlin/Function0;", "i", "LKa/a;", "V", "()LKa/a;", "setOnNextStepClick", "(LKa/a;)V", "onNextStepClick", "j", "T", "setFetchTicketGroup", "fetchTicketGroup", "Lkotlin/Function1;", "", "k", "LKa/l;", "W", "()LKa/l;", "setOnTicketScanResult", "(LKa/l;)V", "onTicketScanResult", "Lv8/d;", "R", "()Lv8/d;", "setDispatcher", "(Lv8/d;)V", "dispatcher", "l", "a", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class t extends p008a7.b {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final Pa.e f9604m = new Pa.e(1, 100);

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    protected AbstractC5090v6 binding;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public TicketSelectScreenStore sharedStore;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public p309x8.b actionCreator;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private O8.d ticketSelectAdapter;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b categoryType;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private p246sa.f scanType = p246sa.f.FASTPASS;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private int submitButtonQuantityStrResId = R$plurals.label_select_ticket_submit;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private Ka.a<G> onNextStepClick = new Ka.a() { // from class: O8.s
        @Override // Ka.a
        public final Object invoke() {
            return t.n0();
        }
    };

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private Ka.a<G> fetchTicketGroup = new Ka.a() { // from class: O8.f
        @Override // Ka.a
        public final Object invoke() {
            return t.M(this.f9591a);
        }
    };

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private Ka.l<? super String, G> onTicketScanResult = new Ka.l() { // from class: O8.g
        @Override // Ka.l
        public final Object invoke(Object obj) {
            return t.o0(this.f9592a, (String) obj);
        }
    };

    /* JADX INFO: compiled from: TicketSelectFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class b implements Ka.l<?, G> {
        b() {
        }

        public final void a(List<? extends InterfaceC4805a> it) {
            C4448t.f(it, "it");
            t.this.L();
            String strE = t.this.Y().o().e();
            O8.d dVar = null;
            if (strE != null && strE.length() != 0) {
                O8.d dVar2 = t.this.ticketSelectAdapter;
                if (dVar2 == null) {
                    C4448t.w("ticketSelectAdapter");
                    dVar2 = null;
                }
                dVar2.u(strE);
            }
            O8.d dVar3 = t.this.ticketSelectAdapter;
            if (dVar3 == null) {
                C4448t.w("ticketSelectAdapter");
            } else {
                dVar = dVar3;
            }
            dVar.A(it);
            p283v8.d.c(t.this.R(), new ActionCreate[]{t.this.N().y()}, null, null, 6, null);
        }

        @Override // Ka.l
        public /* bridge */ /* synthetic */ G invoke(Object obj) {
            a((List) obj);
            return G.f62060a;
        }
    }

    /* JADX INFO: compiled from: TicketSelectFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class c implements Ka.l<?, G> {
        c() {
        }

        public final void a(List<? extends InterfaceC4805a> it) {
            C4448t.f(it, "it");
            t.this.L();
            O8.d dVar = t.this.ticketSelectAdapter;
            if (dVar == null) {
                C4448t.w("ticketSelectAdapter");
                dVar = null;
            }
            dVar.z(it);
        }

        @Override // Ka.l
        public /* bridge */ /* synthetic */ G invoke(Object obj) {
            a((List) obj);
            return G.f62060a;
        }
    }

    /* JADX INFO: compiled from: TicketSelectFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class d implements Ka.l<?, G> {
        d() {
        }

        public final void a(List<? extends InterfaceC4805a> it) {
            C4448t.f(it, "it");
            O8.d dVar = t.this.ticketSelectAdapter;
            if (dVar == null) {
                C4448t.w("ticketSelectAdapter");
                dVar = null;
            }
            dVar.v(it);
        }

        @Override // Ka.l
        public /* bridge */ /* synthetic */ G invoke(Object obj) {
            a((List) obj);
            return G.f62060a;
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class e implements View.OnClickListener {
        public e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            O1.d.a(t.this).L(R$id.action_refactoredFastPassTicketSelectFragment_to_refactoredFastPassAttractionSelectFragment);
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class f implements SwipeRefreshLayout.j {
        public f() {
        }

        @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.j
        public final void onRefresh() {
            t.this.T().invoke();
            p283v8.d.c(t.this.R(), new ActionCreate[]{t.this.N().r()}, null, null, 6, null);
            p283v8.d.c(t.this.R(), new ActionCreate[]{t.this.N().h()}, null, null, 6, null);
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"O8/t$g", "Lcom/google/android/material/tabs/TabLayout$d;", "Lcom/google/android/material/tabs/TabLayout$g;", "tab", "Lza/G;", "c", "(Lcom/google/android/material/tabs/TabLayout$g;)V", "b", "a", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class g implements TabLayout.d {
        public g() {
        }

        @Override // com.google.android.material.tabs.TabLayout.c
        public void a(TabLayout.g tab) {
            C4448t.f(tab, "tab");
            p283v8.d.c(t.this.R(), new ActionCreate[]{t.this.N().t(N.values()[tab.g()])}, null, null, 6, null);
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
    public static final class h implements View.OnClickListener {
        public h() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            t.this.requireActivity().finish();
        }
    }

    /* JADX INFO: compiled from: TicketSelectFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class i implements androidx.p013lifecycle.u, InterfaceC4443n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final /* synthetic */ Ka.l f9622a;

        i(Ka.l function) {
            C4448t.f(function, "function");
            this.f9622a = function;
        }

        @Override // p144kotlin.jvm.internal.InterfaceC4443n
        public final InterfaceC5828g<?> a() {
            return this.f9622a;
        }

        @Override // androidx.p013lifecycle.u
        public final /* synthetic */ void b(Object obj) {
            this.f9622a.invoke(obj);
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof androidx.p013lifecycle.u) && (obj instanceof InterfaceC4443n)) {
                return C4448t.a(a(), ((InterfaceC4443n) obj).a());
            }
            return false;
        }

        public final int hashCode() {
            return a().hashCode();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void L() {
        List<InterfaceC4805a> listE = Y().p().e();
        if (listE == null) {
            listE = C4423q.k();
        }
        List<InterfaceC4805a> listE2 = Y().b().e();
        if (listE2 == null) {
            listE2 = C4423q.k();
        }
        List<InterfaceC4805a> listE3 = Y().k().e();
        if (listE3 == null) {
            listE3 = C4423q.k();
        }
        List listF0 = C4423q.F0(listE, listE3);
        O().f54233B.getMenu().clear();
        boolean z10 = false;
        if (listE.isEmpty() || listE3.containsAll(listE)) {
            O().f54236x.setText(getString(R$string.label_select_ticket_submit_empty));
            O().f54236x.setEnabled(false);
            return;
        }
        O().f54233B.x(listE2.size() == listF0.size() ? R$menu.toolbar_deselect_all_right : R$menu.toolbar_select_all_right);
        if (listE2.isEmpty()) {
            O().f54236x.setText(getString(R$string.label_select_ticket_submit_empty));
        } else {
            int size = listE2.size();
            String quantityString = getResources().getQuantityString(getSubmitButtonQuantityStrResId(), size, Integer.valueOf(size));
            C4448t.e(quantityString, "getQuantityString(...)");
            O().f54236x.setText(quantityString);
        }
        TextView textView = O().f54236x;
        Pa.e eVar = f9604m;
        int first = eVar.getFirst();
        int last = eVar.getLast();
        int size2 = listE2.size();
        if (first <= size2 && size2 <= last) {
            z10 = true;
        }
        textView.setEnabled(z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G M(t tVar) {
        p283v8.d.c(tVar.R(), new ActionCreate[]{p309x8.b.C0570b.h(tVar.N(), tVar.categoryType, null, null, 6, null)}, v.FULL_SCREEN, null, 4, null);
        return G.f62060a;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:35:0x009a  */
    private final void b0(final A8.b actionError) {
        jp.tokyodisneyresort.portalapp.utils.N n10;
        Throwable error = actionError.getError();
        if (C5742s.S(error)) {
            String string = getString(R$string.label_snack_bar_title_error);
            C4448t.e(string, "getString(...)");
            Context contextRequireContext = requireContext();
            C4448t.e(contextRequireContext, "requireContext(...)");
            W8.a.f12775a.b(new ShowSnackbarEvent(new p336z9.a.ErrorNotice(string, C5742s.h(error, contextRequireContext, false, Integer.valueOf(R$string.label_not_found_ticket_error), 2, null), new Ka.a() { // from class: O8.h
                @Override // Ka.a
                public final Object invoke() {
                    return t.c0();
                }
            }, null)));
            return;
        }
        if ((error instanceof OfflineException) || (error instanceof SocketTimeoutException) || (error instanceof UnavailableException)) {
            n10 = jp.tokyodisneyresort.portalapp.utils.N.SNACKBAR;
        } else if (error instanceof ApiException) {
            switch (((ApiException) error).a().getCode()) {
                case "error.systemMaintenance":
                    n10 = jp.tokyodisneyresort.portalapp.utils.N.SNACKBAR;
                    break;
                case "error.invalidVersion":
                    n10 = jp.tokyodisneyresort.portalapp.utils.N.DIALOG;
                    break;
                case "error.invalidRefreshToken":
                    n10 = jp.tokyodisneyresort.portalapp.utils.N.DIALOG;
                    break;
                case "error.ticketNotFound":
                    n10 = jp.tokyodisneyresort.portalapp.utils.N.SNACKBAR;
                    break;
                default:
                    n10 = jp.tokyodisneyresort.portalapp.utils.N.DIALOG;
                    break;
            }
        } else {
            n10 = jp.tokyodisneyresort.portalapp.utils.N.DIALOG;
        }
        jp.tokyodisneyresort.portalapp.utils.N n11 = n10;
        Ka.a aVar = new Ka.a() { // from class: O8.i
            @Override // Ka.a
            public final Object invoke() {
                return t.d0(this.f9593a, actionError);
            }
        };
        Context contextRequireContext2 = requireContext();
        C4448t.e(contextRequireContext2, "requireContext(...)");
        M.s(contextRequireContext2, error, new Ka.a() { // from class: O8.j
            @Override // Ka.a
            public final Object invoke() {
                return t.e0();
            }
        }, aVar, n11, null, false, 96, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G c0() {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G d0(t tVar, A8.b bVar) {
        p283v8.d dVarR = tVar.R();
        ActionCreate[] actions = bVar.getActions();
        p283v8.d.c(dVarR, (ActionCreate[]) Arrays.copyOf(actions, actions.length), null, bVar.getErrorTag(), 2, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G e0() {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G f0(t tVar, RequestStatus it) {
        C4448t.f(it, "it");
        if (it.d() != p283v8.t.REQUESTING) {
            tVar.O().f54237y.setRefreshing(false);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G g0(t tVar, N it) {
        C4448t.f(it, "it");
        tVar.O().f54238z.S(it.ordinal());
        tVar.L();
        O8.d dVar = tVar.ticketSelectAdapter;
        if (dVar == null) {
            C4448t.w("ticketSelectAdapter");
            dVar = null;
        }
        dVar.y(it);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G h0(t tVar, List it) {
        C4448t.f(it, "it");
        Iterator it2 = it.iterator();
        while (it2.hasNext()) {
            p246sa.l lVar = (p246sa.l) it2.next();
            W8.a aVar = W8.a.f12775a;
            Context contextRequireContext = tVar.requireContext();
            C4448t.e(contextRequireContext, "requireContext(...)");
            aVar.b(new ShowSnackbarEvent(lVar.j(contextRequireContext)));
        }
        p283v8.d.c(tVar.R(), new ActionCreate[]{tVar.N().j()}, null, null, 6, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G i0(t tVar, List it) {
        C4448t.f(it, "it");
        ArrayList arrayList = new ArrayList();
        Iterator it2 = it.iterator();
        while (it2.hasNext()) {
            K0 k10 = (K0) it2.next();
            Context contextRequireContext = tVar.requireContext();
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
        p283v8.d.c(tVar.R(), new ActionCreate[]{tVar.N().B()}, null, null, 6, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G l0(t tVar, Boolean bool) {
        A8.b actionError;
        if (bool.booleanValue()) {
            p283v8.d.c(tVar.R(), new ActionCreate[]{tVar.N().q(tVar.categoryType), tVar.N().n()}, null, null, 6, null);
            FetchTicketGroupResult fetchTicketGroupResultE = tVar.Y().m().e();
            if (fetchTicketGroupResultE != null && (actionError = fetchTicketGroupResultE.getActionError()) != null) {
                tVar.b0(actionError);
            }
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G m0(t tVar, A8.b it) {
        C4448t.f(it, "it");
        tVar.b0(it);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G n0() {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G o0(t tVar, String encryptTicketNo) {
        C4448t.f(encryptTicketNo, "encryptTicketNo");
        p283v8.d.c(tVar.R(), new ActionCreate[]{tVar.N().q(tVar.categoryType), tVar.N().f(encryptTicketNo)}, null, null, 6, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G p0(t tVar) {
        N nE = tVar.Y().j().e();
        if (nE != null) {
            TicketQRScanActivity.Companion aVar = TicketQRScanActivity.INSTANCE;
            Context contextRequireContext = tVar.requireContext();
            C4448t.e(contextRequireContext, "requireContext(...)");
            tVar.startActivityForResult(aVar.a(contextRequireContext, tVar.scanType, nE, sa.n.e.f51692b), 1);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G q0(t tVar, InterfaceC4805a it) {
        C4448t.f(it, "it");
        p283v8.d.c(tVar.R(), new ActionCreate[]{tVar.N().C(it)}, null, null, 6, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean s0(t tVar, MenuItem menuItem) {
        int itemId = menuItem.getItemId();
        if (itemId == R$id.select_all) {
            p283v8.d.c(tVar.R(), new ActionCreate[]{tVar.N().p()}, null, null, 6, null);
            return true;
        }
        if (itemId != R$id.deselect_all) {
            return false;
        }
        p283v8.d.c(tVar.R(), new ActionCreate[]{tVar.N().k()}, null, null, 6, null);
        return true;
    }

    public final p309x8.b N() {
        p309x8.b bVar = this.actionCreator;
        if (bVar != null) {
            return bVar;
        }
        C4448t.w("actionCreator");
        return null;
    }

    protected final AbstractC5090v6 O() {
        AbstractC5090v6 abstractC5090v6 = this.binding;
        if (abstractC5090v6 != null) {
            return abstractC5090v6;
        }
        C4448t.w("binding");
        return null;
    }

    /* JADX INFO: renamed from: Q, reason: from getter */
    protected final jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b getCategoryType() {
        return this.categoryType;
    }

    public abstract p283v8.d R();

    public Ka.a<G> T() {
        return this.fetchTicketGroup;
    }

    public Ka.a<G> V() {
        return this.onNextStepClick;
    }

    public Ka.l<String, G> W() {
        return this.onTicketScanResult;
    }

    public final TicketSelectScreenStore Y() {
        TicketSelectScreenStore ticketSelectScreenStore = this.sharedStore;
        if (ticketSelectScreenStore != null) {
            return ticketSelectScreenStore;
        }
        C4448t.w("sharedStore");
        return null;
    }

    /* JADX INFO: renamed from: Z, reason: from getter */
    protected int getSubmitButtonQuantityStrResId() {
        return this.submitButtonQuantityStrResId;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        LiveData<RequestStatus> liveDataF = Y().f();
        InterfaceC2340m viewLifecycleOwner = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        A0.z(liveDataF, viewLifecycleOwner, new Ka.l() { // from class: O8.e
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return t.f0(this.f9590a, (RequestStatus) obj);
            }
        });
        LiveData<? extends List<InterfaceC4805a>> liveDataP = Y().p();
        InterfaceC2340m viewLifecycleOwner2 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        A0.z(liveDataP, viewLifecycleOwner2, new b());
        LiveData<? extends List<InterfaceC4805a>> liveDataB = Y().b();
        InterfaceC2340m viewLifecycleOwner3 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
        A0.z(liveDataB, viewLifecycleOwner3, new c());
        LiveData<? extends List<InterfaceC4805a>> liveDataK = Y().k();
        InterfaceC2340m viewLifecycleOwner4 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner4, "getViewLifecycleOwner(...)");
        A0.z(liveDataK, viewLifecycleOwner4, new d());
        LiveData<N> liveDataJ = Y().j();
        InterfaceC2340m viewLifecycleOwner5 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner5, "getViewLifecycleOwner(...)");
        A0.z(liveDataJ, viewLifecycleOwner5, new Ka.l() { // from class: O8.k
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return t.g0(this.f9595a, (N) obj);
            }
        });
        LiveData<List<p246sa.l>> liveDataG = Y().g();
        InterfaceC2340m viewLifecycleOwner6 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner6, "getViewLifecycleOwner(...)");
        A0.z(liveDataG, viewLifecycleOwner6, new Ka.l() { // from class: O8.l
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return t.h0(this.f9596a, (List) obj);
            }
        });
        LiveData<List<K0>> liveDataQ = Y().q();
        InterfaceC2340m viewLifecycleOwner7 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner7, "getViewLifecycleOwner(...)");
        A0.z(liveDataQ, viewLifecycleOwner7, new Ka.l() { // from class: O8.m
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return t.i0(this.f9597a, (List) obj);
            }
        });
        A0.y(Y().m()).i(getViewLifecycleOwner(), new i(new Ka.l() { // from class: O8.n
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return t.l0(this.f9598a, (Boolean) obj);
            }
        }));
        LiveData<A8.b> liveDataA = Y().a();
        InterfaceC2340m viewLifecycleOwner8 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner8, "getViewLifecycleOwner(...)");
        A0.z(liveDataA, viewLifecycleOwner8, new Ka.l() { // from class: O8.o
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return t.m0(this.f9599a, (A8.b) obj);
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        String stringExtra;
        if (requestCode == 1 && resultCode == -1) {
            if (data == null || (stringExtra = data.getStringExtra("key_scanned_ticket_no")) == null) {
                stringExtra = "";
            }
            W().invoke(stringExtra);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C4448t.f(inflater, "inflater");
        t0(AbstractC5090v6.D(inflater));
        View viewO = O().o();
        C4448t.e(viewO, "getRoot(...)");
        return viewO;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        C4448t.f(view, "view");
        super.onViewCreated(view, savedInstanceState);
        OlcToolbar olcToolbar = O().f54233B;
        C4448t.c(olcToolbar);
        olcToolbar.setNavigationOnClickListener(new h());
        olcToolbar.setOnMenuItemClickListener(new Toolbar.h() { // from class: O8.p
            @Override // androidx.appcompat.widget.Toolbar.h
            public final boolean onMenuItemClick(MenuItem menuItem) {
                return t.s0(this.f9600a, menuItem);
            }
        });
        TextView nextStepText = O().f54236x;
        C4448t.e(nextStepText, "nextStepText");
        nextStepText.setOnClickListener(new e());
        SwipeRefreshLayout swipeContainer = O().f54237y;
        C4448t.e(swipeContainer, "swipeContainer");
        swipeContainer.setOnRefreshListener(new f());
        LocationTabLayoutView tabLocation = O().f54238z;
        C4448t.e(tabLocation, "tabLocation");
        tabLocation.d(new g());
        Context contextRequireContext = requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        O8.d dVar = new O8.d(contextRequireContext);
        dVar.x(new Ka.l() { // from class: O8.q
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return t.q0(this.f9601a, (InterfaceC4805a) obj);
            }
        });
        dVar.w(new Ka.a() { // from class: O8.r
            @Override // Ka.a
            public final Object invoke() {
                return t.p0(this.f9602a);
            }
        });
        dVar.t(this.categoryType);
        this.ticketSelectAdapter = dVar;
        RecyclerView recyclerView = O().f54232A;
        O8.d dVar2 = this.ticketSelectAdapter;
        if (dVar2 == null) {
            C4448t.w("ticketSelectAdapter");
            dVar2 = null;
        }
        recyclerView.setAdapter(dVar2);
        O().f54232A.setItemAnimator(null);
        TextView nextStepText2 = O().f54236x;
        C4448t.e(nextStepText2, "nextStepText");
        nextStepText2.setOnClickListener(new ViewOnClickListenerC4365c0(nextStepText2, V()));
        LocationTabLayoutView locationTabLayoutView = O().f54238z;
        N nE = Y().j().e();
        locationTabLayoutView.S(nE != null ? nE.ordinal() : 0);
        if (C4448t.a(Y().isInitialized().e(), Boolean.FALSE)) {
            T().invoke();
            p283v8.d.c(R(), new ActionCreate[]{N().r()}, null, null, 6, null);
            p283v8.d.c(R(), new ActionCreate[]{N().h()}, null, null, 6, null);
        }
    }

    protected final void t0(AbstractC5090v6 abstractC5090v6) {
        C4448t.f(abstractC5090v6, "<set-?>");
        this.binding = abstractC5090v6;
    }

    protected final void u0(jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar) {
        this.categoryType = bVar;
    }

    protected final void w0(p246sa.f fVar) {
        C4448t.f(fVar, "<set-?>");
        this.scanType = fVar;
    }
}
