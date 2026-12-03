package jp.tokyodisneyresort.portalapp.ui.tpsticketselect;

import B8.b;
import D8.LocationState;
import D8.User;
import I8.q0;
import Ka.l;
import O7.K0;
import O7.N;
import P8.FetchTicketGroupResult;
import U7.C1925g1;
import U7.C1946s;
import U7.C1960z0;
import Y8.ShowSnackbarEvent;
import Z7.g;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.u;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.google.android.material.tabs.TabLayout;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.data.TicketGroupTicketV3;
import jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7;
import jp.tokyodisneyresort.portalapp.flux.stores.TpsTicketSelectScreenStore;
import jp.tokyodisneyresort.portalapp.ui.common.LocationTabLayoutView;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.qr.TicketQRScanActivity;
import jp.tokyodisneyresort.portalapp.ui.tpsticketselect.TpsTicketSelectActivity;
import jp.tokyodisneyresort.portalapp.utils.K;
import o7.a;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;
import p032kotlin.jvm.internal.InterfaceC1341n;
import p055sa.t;
import p058ta.n;
import p066w8.ActionCreate;
import p070x8.H3;
import p079za.G;
import p079za.InterfaceC1967g;
import x7.D0;

/* JADX INFO: compiled from: TpsTicketSelectActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 ?2\u00020\u00012\u00020\u0002:\u0001@B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u000e\u0010\u0004J\u000f\u0010\u000f\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u000f\u0010\u0004J)\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u0011\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001a\u0010\u0004R\u0016\u0010\u001e\u001a\u00020\u001b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010\"\u001a\u00020\u001f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010&\u001a\u00020#8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b$\u0010%R\"\u0010.\u001a\u00020'8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\"\u00106\u001a\u00020/8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\"\u0010>\u001a\u0002078\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=¨\u0006A"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/tpsticketselect/TpsTicketSelectActivity;", "LI8/q0;", "Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout$j;", "<init>", "()V", "LB8/b;", "actionError", "Lza/G;", "S4", "(LB8/b;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onStart", "onStop", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "Landroid/view/View;", "V2", "()Landroid/view/View;", "onRefresh", "Lx7/D0;", "F", "Lx7/D0;", "binding", "Lsa/t;", "G", "Lsa/t;", "recyclerAdapter", "Lic/b;", "H", "Lic/b;", "compositeSubscription", "Ljp/tokyodisneyresort/portalapp/flux/stores/TpsTicketSelectScreenStore;", "I", "Ljp/tokyodisneyresort/portalapp/flux/stores/TpsTicketSelectScreenStore;", "R4", "()Ljp/tokyodisneyresort/portalapp/flux/stores/TpsTicketSelectScreenStore;", "setStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/TpsTicketSelectScreenStore;)V", "store", "Lx8/H3;", "J", "Lx8/H3;", "P4", "()Lx8/H3;", "setActionCreator", "(Lx8/H3;)V", "actionCreator", "Lw8/d;", "V", "Lw8/d;", "Q4", "()Lw8/d;", "setDispatcher", "(Lw8/d;)V", "dispatcher", "W", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class TpsTicketSelectActivity extends q0 implements SwipeRefreshLayout.j {

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private D0 binding;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    private t recyclerAdapter;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private ic.b compositeSubscription;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    @a
    public TpsTicketSelectScreenStore store;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    @a
    public H3 actionCreator;

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
    @a
    public p066w8.d dispatcher;

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            LiveData<TicketGroupTicketV3> liveDataT = TpsTicketSelectActivity.this.R4().T();
            TpsTicketSelectActivity tpsTicketSelectActivity = TpsTicketSelectActivity.this;
            C1960z0.z(liveDataT, tpsTicketSelectActivity, tpsTicketSelectActivity.new e());
            TpsTicketSelectActivity.this.getOnBackPressedDispatcher().l();
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            TpsTicketSelectActivity.this.getOnBackPressedDispatcher().l();
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/tpsticketselect/TpsTicketSelectActivity$d", "Lcom/google/android/material/tabs/TabLayout$d;", "Lcom/google/android/material/tabs/TabLayout$g;", "tab", "Lza/G;", "c", "(Lcom/google/android/material/tabs/TabLayout$g;)V", "b", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class d implements TabLayout.d {
        public d() {
        }

        public void a(TabLayout.g tab) {
            C1346t.f(tab, "tab");
            p066w8.d.c(TpsTicketSelectActivity.this.Q4(), new ActionCreate[]{TpsTicketSelectActivity.this.P4().k(N.values()[tab.g()])}, null, null, 6, null);
        }

        public void b(TabLayout.g tab) {
            C1346t.f(tab, "tab");
        }

        public void c(TabLayout.g tab) {
            C1346t.f(tab, "tab");
        }
    }

    /* JADX INFO: compiled from: TpsTicketSelectActivity.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    static final class e implements l<TicketGroupTicketV3, G> {
        e() {
        }

        public final void a(TicketGroupTicketV3 ticketGroupTicketV3) {
            if (ticketGroupTicketV3 == null) {
                return;
            }
            v7.f.a.F1(ticketGroupTicketV3.Zm());
            Intent intent = new Intent();
            TicketInfoV7 ticketInfoV7Bn = ticketGroupTicketV3.bn();
            intent.putExtra("result_ticket_no", ticketInfoV7Bn != null ? ticketInfoV7Bn.eh() : null);
            TicketInfoV7 ticketInfoV7Bn2 = ticketGroupTicketV3.bn();
            intent.putExtra("result_encrypt_ticket_no", ticketInfoV7Bn2 != null ? ticketInfoV7Bn2.fn() : null);
            TpsTicketSelectActivity.this.setResult(-1, intent);
        }

        @Override // Ka.l
        public /* bridge */ /* synthetic */ G invoke(TicketGroupTicketV3 ticketGroupTicketV3) {
            a(ticketGroupTicketV3);
            return G.a;
        }
    }

    /* JADX INFO: compiled from: TpsTicketSelectActivity.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    static final class f implements u, InterfaceC1341n {
        private final /* synthetic */ l a;

        f(l function) {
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

    /* JADX WARN: Multi-variable type inference failed */
    private final void S4(final B8.b actionError) {
        if (C1946s.T(actionError.getError())) {
            K.A(this, C1946s.h(actionError.getError(), this, false, Integer.valueOf(R.string.label_not_found_ticket_error), 2, null), null, null, 12, null);
        } else {
            K.s(this, actionError.getError(), new Ka.a() { // from class: sa.d
                @Override // Ka.a
                public final Object invoke() {
                    return TpsTicketSelectActivity.T4(this.a, actionError);
                }
            }, new Ka.a() { // from class: sa.e
                @Override // Ka.a
                public final Object invoke() {
                    return TpsTicketSelectActivity.U4();
                }
            }, null, null, false, 112, null);
        }
        D0 d0 = this.binding;
        if (d0 == null) {
            C1346t.w("binding");
            d0 = null;
        }
        d0.z.setRefreshing(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G T4(TpsTicketSelectActivity tpsTicketSelectActivity, B8.b bVar) {
        p066w8.d dVarQ4 = tpsTicketSelectActivity.Q4();
        ActionCreate[] actions = bVar.getActions();
        p066w8.d.c(dVarQ4, (ActionCreate[]) Arrays.copyOf(actions, actions.length), null, null, 6, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G U4() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G V4(TpsTicketSelectActivity tpsTicketSelectActivity, TicketGroupTicketV3 it) {
        C1346t.f(it, "it");
        p066w8.d.c(tpsTicketSelectActivity.Q4(), new ActionCreate[]{tpsTicketSelectActivity.P4().m(it)}, null, null, 6, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G W4(TpsTicketSelectActivity tpsTicketSelectActivity) {
        TicketQRScanActivity.Companion companion = TicketQRScanActivity.INSTANCE;
        p058ta.f fVar = p058ta.f.TPS;
        N n = (N) tpsTicketSelectActivity.R4().j().e();
        if (n == null) {
            n = N.b;
        }
        tpsTicketSelectActivity.startActivityForResult(companion.a(tpsTicketSelectActivity, fVar, n, n.e.b), 1);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G X4(TpsTicketSelectActivity tpsTicketSelectActivity, int i) {
        p066w8.d.c(tpsTicketSelectActivity.Q4(), new ActionCreate[]{tpsTicketSelectActivity.P4().o("")}, null, null, 6, null);
        D0 d0 = tpsTicketSelectActivity.binding;
        if (d0 == null) {
            C1346t.w("binding");
            d0 = null;
        }
        LinearLayoutManager layoutManager = d0.A.getLayoutManager();
        C1346t.d(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        layoutManager.J2(i, 0);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Y4(TpsTicketSelectActivity tpsTicketSelectActivity, String it) {
        C1346t.f(it, "it");
        t tVar = tpsTicketSelectActivity.recyclerAdapter;
        if (tVar == null) {
            C1346t.w("recyclerAdapter");
            tVar = null;
        }
        tVar.v(it);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Z4(TpsTicketSelectActivity tpsTicketSelectActivity, Boolean bool) {
        B8.b actionError;
        if (bool.booleanValue()) {
            p066w8.d.c(tpsTicketSelectActivity.Q4(), new ActionCreate[]{tpsTicketSelectActivity.P4().i(), tpsTicketSelectActivity.P4().j()}, null, null, 6, null);
            FetchTicketGroupResult fetchTicketGroupResult = (FetchTicketGroupResult) tpsTicketSelectActivity.R4().m().e();
            if (fetchTicketGroupResult != null && (actionError = fetchTicketGroupResult.getActionError()) != null) {
                tpsTicketSelectActivity.S4(actionError);
            }
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G a5(TpsTicketSelectActivity tpsTicketSelectActivity, B8.b it) {
        C1346t.f(it, "it");
        tpsTicketSelectActivity.S4(it);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G b5(TpsTicketSelectActivity tpsTicketSelectActivity, List it) {
        C1346t.f(it, "it");
        Iterator it2 = it.iterator();
        while (it2.hasNext()) {
            X8.a.a.b(new ShowSnackbarEvent(((p058ta.l) it2.next()).j(tpsTicketSelectActivity)));
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G c5(TpsTicketSelectActivity tpsTicketSelectActivity, List ticketSpecificCategories) {
        C1346t.f(ticketSpecificCategories, "ticketSpecificCategories");
        ArrayList arrayList = new ArrayList();
        Iterator it = ticketSpecificCategories.iterator();
        while (it.hasNext()) {
            A9.a.TicketDeleteNotice ticketDeleteNoticeB = C1925g1.b((K0) it.next(), tpsTicketSelectActivity);
            if (ticketDeleteNoticeB != null) {
                arrayList.add(ticketDeleteNoticeB);
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            X8.a.a.b(new ShowSnackbarEvent((A9.a.TicketDeleteNotice) it2.next()));
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G d5(TpsTicketSelectActivity tpsTicketSelectActivity, boolean z) {
        if (!z) {
            D0 d0 = tpsTicketSelectActivity.binding;
            if (d0 == null) {
                C1346t.w("binding");
                d0 = null;
            }
            d0.z.setRefreshing(false);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G e5(TpsTicketSelectActivity tpsTicketSelectActivity, N it) {
        C1346t.f(it, "it");
        D0 d0 = tpsTicketSelectActivity.binding;
        if (d0 == null) {
            C1346t.w("binding");
            d0 = null;
        }
        d0.x.S(it.ordinal());
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G f5(TpsTicketSelectActivity tpsTicketSelectActivity, List it) {
        C1346t.f(it, "it");
        t tVar = tpsTicketSelectActivity.recyclerAdapter;
        if (tVar == null) {
            C1346t.w("recyclerAdapter");
            tVar = null;
        }
        tVar.x(it);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G g5(TpsTicketSelectActivity tpsTicketSelectActivity, TicketGroupTicketV3 ticketGroupTicketV3) {
        D0 d0 = tpsTicketSelectActivity.binding;
        t tVar = null;
        if (d0 == null) {
            C1346t.w("binding");
            d0 = null;
        }
        d0.y.setEnabled(ticketGroupTicketV3 != null);
        t tVar2 = tpsTicketSelectActivity.recyclerAdapter;
        if (tVar2 == null) {
            C1346t.w("recyclerAdapter");
        } else {
            tVar = tVar2;
        }
        tVar.w(ticketGroupTicketV3);
        return G.a;
    }

    public final H3 P4() {
        H3 h3 = this.actionCreator;
        if (h3 != null) {
            return h3;
        }
        C1346t.w("actionCreator");
        return null;
    }

    public final p066w8.d Q4() {
        p066w8.d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C1346t.w("dispatcher");
        return null;
    }

    public final TpsTicketSelectScreenStore R4() {
        TpsTicketSelectScreenStore tpsTicketSelectScreenStore = this.store;
        if (tpsTicketSelectScreenStore != null) {
            return tpsTicketSelectScreenStore;
        }
        C1346t.w("store");
        return null;
    }

    @Override // I8.q0
    public View V2() {
        D0 d0 = this.binding;
        if (d0 == null) {
            C1346t.w("binding");
            d0 = null;
        }
        return d0.w;
    }

    @Override // I8.q0
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        String stringExtra;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1 && resultCode == -1) {
            if (data == null || (stringExtra = data.getStringExtra("key_scanned_ticket_no")) == null) {
                stringExtra = "";
            }
            p066w8.d.c(Q4(), new ActionCreate[]{P4().o(stringExtra), P4().i(), P4().l()}, null, null, 6, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // I8.q0
    protected void onCreate(Bundle savedInstanceState) {
        d7.a.a(this);
        super.onCreate(savedInstanceState);
        ViewDataBinding viewDataBindingD = D0.D(getLayoutInflater());
        this.binding = viewDataBindingD;
        D0 d0 = null;
        if (viewDataBindingD == null) {
            C1346t.w("binding");
            viewDataBindingD = null;
        }
        setContentView(viewDataBindingD.o());
        D0 d1 = this.binding;
        if (d1 == null) {
            C1346t.w("binding");
            d1 = null;
        }
        OlcToolbar toolbar = d1.B;
        C1346t.e(toolbar, "toolbar");
        toolbar.setNavigationOnClickListener(new c());
        D0 d2 = this.binding;
        if (d2 == null) {
            C1346t.w("binding");
            d2 = null;
        }
        LocationTabLayoutView locationTab = d2.x;
        C1346t.e(locationTab, "locationTab");
        locationTab.d(new d());
        D0 d3 = this.binding;
        if (d3 == null) {
            C1346t.w("binding");
            d3 = null;
        }
        Button okButton = d3.y;
        C1346t.e(okButton, "okButton");
        okButton.setOnClickListener(new b());
        t tVar = new t(this);
        tVar.u(new l() { // from class: sa.n
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return TpsTicketSelectActivity.V4(this.a, (TicketGroupTicketV3) obj);
            }
        });
        tVar.s(new Ka.a() { // from class: sa.b
            @Override // Ka.a
            public final Object invoke() {
                return TpsTicketSelectActivity.W4(this.a);
            }
        });
        tVar.t(new l() { // from class: sa.c
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return TpsTicketSelectActivity.X4(this.a, ((Integer) obj).intValue());
            }
        });
        this.recyclerAdapter = tVar;
        D0 d4 = this.binding;
        if (d4 == null) {
            C1346t.w("binding");
            d4 = null;
        }
        RecyclerView recyclerView = d4.A;
        t tVar2 = this.recyclerAdapter;
        if (tVar2 == null) {
            C1346t.w("recyclerAdapter");
            tVar2 = null;
        }
        recyclerView.setAdapter(tVar2);
        D0 d5 = this.binding;
        if (d5 == null) {
            C1346t.w("binding");
        } else {
            d0 = d5;
        }
        d0.z.setOnRefreshListener(this);
        N parkType = ((LocationState) Y2().getStore().b()).getParkType();
        if (parkType == null) {
            parkType = N.b;
        }
        g loginSession = ((User) g3().getUserStore().b()).getLoginSession();
        p066w8.d.c(Q4(), new ActionCreate[]{P4().k(parkType), H3.g(P4(), ((LocationState) Y2().getStore().b()).getIsInPark(), loginSession != null ? loginSession.f() : false, null, 4, null)}, null, null, 6, null);
        X2().w1("ParkShopping_TicketSelect");
        w7.d.a.k(this, w7.b.W);
    }

    public void onRefresh() {
        g loginSession = ((User) g3().getUserStore().b()).getLoginSession();
        p066w8.d.c(Q4(), new ActionCreate[]{P4().n(), P4().f(((LocationState) Y2().getStore().b()).getIsInPark(), loginSession != null ? loginSession.f() : false, (N) R4().j().e())}, null, null, 6, null);
    }

    @Override // I8.q0
    protected void onStart() {
        super.onStart();
        y4();
        this.compositeSubscription = new ic.b();
        C1960z0.z(R4().j(), this, new l() { // from class: sa.a
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return TpsTicketSelectActivity.e5(this.a, (N) obj);
            }
        });
        C1960z0.z(R4().p(), this, new l() { // from class: sa.f
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return TpsTicketSelectActivity.f5(this.a, (List) obj);
            }
        });
        C1960z0.B(R4().T(), this, new l() { // from class: sa.g
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return TpsTicketSelectActivity.g5(this.a, (TicketGroupTicketV3) obj);
            }
        });
        C1960z0.z(R4().o(), this, new l() { // from class: sa.h
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return TpsTicketSelectActivity.Y4(this.a, (String) obj);
            }
        });
        C1960z0.y(R4().m()).i(this, new f(new l() { // from class: sa.i
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return TpsTicketSelectActivity.Z4(this.a, (Boolean) obj);
            }
        }));
        C1960z0.z(R4().a(), this, new l() { // from class: sa.j
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return TpsTicketSelectActivity.a5(this.a, (b) obj);
            }
        });
        C1960z0.z(R4().g(), this, new l() { // from class: sa.k
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return TpsTicketSelectActivity.b5(this.a, (List) obj);
            }
        });
        C1960z0.z(R4().q(), this, new l() { // from class: sa.l
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return TpsTicketSelectActivity.c5(this.a, (List) obj);
            }
        });
        C1960z0.z(R4().V(), this, new l() { // from class: sa.m
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return TpsTicketSelectActivity.d5(this.a, ((Boolean) obj).booleanValue());
            }
        });
    }

    protected void onStop() {
        super.onStop();
        ic.b bVar = this.compositeSubscription;
        if (bVar == null) {
            C1346t.w("compositeSubscription");
            bVar = null;
        }
        bVar.d();
        A4();
    }
}
