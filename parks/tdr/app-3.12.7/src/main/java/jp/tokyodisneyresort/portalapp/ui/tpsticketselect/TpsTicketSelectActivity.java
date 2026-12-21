package jp.tokyodisneyresort.portalapp.ui.tpsticketselect;

import A8.b;
import H8.p0;
import L7.K0;
import L7.N;
import O8.FetchTicketGroupResult;
import X8.ShowSnackbarEvent;
import Y7.LoginSession;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.p013lifecycle.LiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.disney.id.android.Guest;
import com.google.android.material.tabs.TabLayout;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.domain.data.TicketGroupTicketV3;
import jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7;
import jp.tokyodisneyresort.portalapp.flux.stores.TpsTicketSelectScreenStore;
import jp.tokyodisneyresort.portalapp.ui.common.LocationTabLayoutView;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.qr.TicketQRScanActivity;
import jp.tokyodisneyresort.portalapp.ui.tpsticketselect.TpsTicketSelectActivity;
import jp.tokyodisneyresort.portalapp.utils.M;
import p139k7.a;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p144kotlin.jvm.internal.InterfaceC4443n;
import p230r7.g;
import p233ra.u;
import p243s7.C4877d;
import p243s7.EnumC4875b;
import p243s7.U;
import p246sa.n;
import p256t7.D0;
import p283v8.ActionCreate;
import p296w8.C5532i4;
import p311xa.A0;
import p311xa.C5742s;
import p311xa.i1;
import p337za.G;
import p337za.InterfaceC5828g;
import p337za.k;
import p337za.l;

/* JADX INFO: compiled from: TpsTicketSelectActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 F2\u00020\u00012\u00020\u0002:\u0001GB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u000e\u0010\u0004J\u000f\u0010\u000f\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u000f\u0010\u0004J\u000f\u0010\u0010\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0010\u0010\u0004J)\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00112\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0011\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001b\u0010\u0004R\u0016\u0010\u001f\u001a\u00020\u001c8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010#\u001a\u00020 8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b!\u0010\"R\u0016\u0010'\u001a\u00020$8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b%\u0010&R\"\u0010/\u001a\u00020(8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\"\u00107\u001a\u0002008\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\"\u0010?\u001a\u0002088\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\u001d\u0010E\u001a\u0004\u0018\u00010@8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D¨\u0006H"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/tpsticketselect/TpsTicketSelectActivity;", "LH8/p0;", "Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout$j;", "<init>", "()V", "LA8/b;", "actionError", "Lza/G;", "S4", "(LA8/b;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onStart", "onStop", "finish", "", "requestCode", "resultCode", "Landroid/content/Intent;", Guest.DATA, "onActivityResult", "(IILandroid/content/Intent;)V", "Landroid/view/View;", "U2", "()Landroid/view/View;", "onRefresh", "Lt7/D0;", "E", "Lt7/D0;", "binding", "Lra/u;", "F", "Lra/u;", "recyclerAdapter", "Lic/b;", "G", "Lic/b;", "compositeSubscription", "Ljp/tokyodisneyresort/portalapp/flux/stores/TpsTicketSelectScreenStore;", "H", "Ljp/tokyodisneyresort/portalapp/flux/stores/TpsTicketSelectScreenStore;", "Q4", "()Ljp/tokyodisneyresort/portalapp/flux/stores/TpsTicketSelectScreenStore;", "setStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/TpsTicketSelectScreenStore;)V", "store", "Lw8/i4;", "I", "Lw8/i4;", "O4", "()Lw8/i4;", "setActionCreator", "(Lw8/i4;)V", "actionCreator", "Lv8/d;", "J", "Lv8/d;", "P4", "()Lv8/d;", "setDispatcher", "(Lv8/d;)V", "dispatcher", "Lsa/n;", "V", "Lza/k;", "R4", "()Lsa/n;", "transitionType", "W", "a", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TpsTicketSelectActivity extends p0 implements SwipeRefreshLayout.j {

    /* JADX INFO: renamed from: E, reason: collision with root package name and from kotlin metadata */
    private D0 binding;

    /* JADX INFO: renamed from: F, reason: collision with root package name and from kotlin metadata */
    private u recyclerAdapter;

    /* JADX INFO: renamed from: G, reason: collision with root package name and from kotlin metadata */
    private ic.b compositeSubscription;

    /* JADX INFO: renamed from: H, reason: collision with root package name and from kotlin metadata */
    @a
    public TpsTicketSelectScreenStore store;

    /* JADX INFO: renamed from: I, reason: collision with root package name and from kotlin metadata */
    @a
    public C5532i4 actionCreator;

    /* JADX INFO: renamed from: J, reason: collision with root package name and from kotlin metadata */
    @a
    public p283v8.d dispatcher;

    /* JADX INFO: renamed from: V, reason: collision with root package name and from kotlin metadata */
    private final k transitionType = l.a(new Ka.a() { // from class: ra.o
        @Override // Ka.a
        public final Object invoke() {
            return TpsTicketSelectActivity.h5(this.f51161a);
        }
    });

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            LiveData<TicketGroupTicketV3> liveDataT = TpsTicketSelectActivity.this.Q4().T();
            TpsTicketSelectActivity tpsTicketSelectActivity = TpsTicketSelectActivity.this;
            A0.z(liveDataT, tpsTicketSelectActivity, tpsTicketSelectActivity.new e());
            TpsTicketSelectActivity.this.getOnBackPressedDispatcher().l();
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            TpsTicketSelectActivity.this.getOnBackPressedDispatcher().l();
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/tpsticketselect/TpsTicketSelectActivity$d", "Lcom/google/android/material/tabs/TabLayout$d;", "Lcom/google/android/material/tabs/TabLayout$g;", "tab", "Lza/G;", "c", "(Lcom/google/android/material/tabs/TabLayout$g;)V", "b", "a", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class d implements TabLayout.d {
        public d() {
        }

        @Override // com.google.android.material.tabs.TabLayout.c
        public void a(TabLayout.g tab) {
            C4448t.f(tab, "tab");
            p283v8.d.c(TpsTicketSelectActivity.this.P4(), new ActionCreate[]{TpsTicketSelectActivity.this.O4().l(N.values()[tab.g()])}, null, null, 6, null);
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

    /* JADX INFO: compiled from: TpsTicketSelectActivity.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class e implements Ka.l<TicketGroupTicketV3, G> {
        e() {
        }

        public final void a(TicketGroupTicketV3 ticketGroupTicketV3) {
            if (ticketGroupTicketV3 == null) {
                return;
            }
            g.f51057a.F1(ticketGroupTicketV3.Fn());
            Intent intent = new Intent();
            TicketInfoV7 ticketInfoV7Hn = ticketGroupTicketV3.Hn();
            intent.putExtra("result_ticket_no", ticketInfoV7Hn != null ? ticketInfoV7Hn.zh() : null);
            TicketInfoV7 ticketInfoV7Hn2 = ticketGroupTicketV3.Hn();
            intent.putExtra("result_encrypt_ticket_no", ticketInfoV7Hn2 != null ? ticketInfoV7Hn2.Ln() : null);
            TpsTicketSelectActivity.this.setResult(-1, intent);
        }

        @Override // Ka.l
        public /* bridge */ /* synthetic */ G invoke(TicketGroupTicketV3 ticketGroupTicketV3) {
            a(ticketGroupTicketV3);
            return G.f62060a;
        }
    }

    /* JADX INFO: compiled from: TpsTicketSelectActivity.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class f implements androidx.p013lifecycle.u, InterfaceC4443n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final /* synthetic */ Ka.l f46522a;

        f(Ka.l function) {
            C4448t.f(function, "function");
            this.f46522a = function;
        }

        @Override // p144kotlin.jvm.internal.InterfaceC4443n
        public final InterfaceC5828g<?> a() {
            return this.f46522a;
        }

        @Override // androidx.p013lifecycle.u
        public final /* synthetic */ void b(Object obj) {
            this.f46522a.invoke(obj);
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

    private final n R4() {
        return (n) this.transitionType.getValue();
    }

    private final void S4(final A8.b actionError) {
        TpsTicketSelectActivity tpsTicketSelectActivity;
        Ka.a aVar = new Ka.a() { // from class: ra.e
            @Override // Ka.a
            public final Object invoke() {
                return TpsTicketSelectActivity.T4(this.f51151a, actionError);
            }
        };
        if (C5742s.S(actionError.getError())) {
            tpsTicketSelectActivity = this;
            M.A(tpsTicketSelectActivity, C5742s.h(actionError.getError(), this, false, Integer.valueOf(R$string.label_not_found_ticket_error), 2, null), null, aVar, 4, null);
        } else {
            tpsTicketSelectActivity = this;
            M.s(tpsTicketSelectActivity, actionError.getError(), new Ka.a() { // from class: ra.f
                @Override // Ka.a
                public final Object invoke() {
                    return TpsTicketSelectActivity.U4();
                }
            }, aVar, null, null, false, 112, null);
        }
        D0 d10 = tpsTicketSelectActivity.binding;
        if (d10 == null) {
            C4448t.w("binding");
            d10 = null;
        }
        d10.f52000z.setRefreshing(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G T4(TpsTicketSelectActivity tpsTicketSelectActivity, A8.b bVar) {
        p283v8.d dVarP4 = tpsTicketSelectActivity.P4();
        ActionCreate[] actions = bVar.getActions();
        p283v8.d.c(dVarP4, (ActionCreate[]) Arrays.copyOf(actions, actions.length), null, null, 6, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G U4() {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G V4(TpsTicketSelectActivity tpsTicketSelectActivity, TicketGroupTicketV3 it) {
        C4448t.f(it, "it");
        p283v8.d.c(tpsTicketSelectActivity.P4(), new ActionCreate[]{tpsTicketSelectActivity.O4().n(it)}, null, null, 6, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G W4(TpsTicketSelectActivity tpsTicketSelectActivity) {
        TicketQRScanActivity.Companion aVar = TicketQRScanActivity.INSTANCE;
        p246sa.f fVar = p246sa.f.TPS;
        N nE = tpsTicketSelectActivity.Q4().j().e();
        if (nE == null) {
            nE = N.TDL;
        }
        tpsTicketSelectActivity.startActivityForResult(aVar.a(tpsTicketSelectActivity, fVar, nE, n.e.f51692b), 1);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G X4(TpsTicketSelectActivity tpsTicketSelectActivity, int i10) {
        p283v8.d.c(tpsTicketSelectActivity.P4(), new ActionCreate[]{tpsTicketSelectActivity.O4().p("")}, null, null, 6, null);
        D0 d10 = tpsTicketSelectActivity.binding;
        if (d10 == null) {
            C4448t.w("binding");
            d10 = null;
        }
        RecyclerView.p layoutManager = d10.f51995A.getLayoutManager();
        C4448t.d(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        ((LinearLayoutManager) layoutManager).J2(i10, 0);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Y4(TpsTicketSelectActivity tpsTicketSelectActivity, TicketGroupTicketV3 ticketGroupTicketV3) {
        D0 d10 = tpsTicketSelectActivity.binding;
        u uVar = null;
        if (d10 == null) {
            C4448t.w("binding");
            d10 = null;
        }
        d10.f51999y.setEnabled(ticketGroupTicketV3 != null);
        u uVar2 = tpsTicketSelectActivity.recyclerAdapter;
        if (uVar2 == null) {
            C4448t.w("recyclerAdapter");
        } else {
            uVar = uVar2;
        }
        uVar.w(ticketGroupTicketV3);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Z4(TpsTicketSelectActivity tpsTicketSelectActivity, String it) {
        C4448t.f(it, "it");
        u uVar = tpsTicketSelectActivity.recyclerAdapter;
        if (uVar == null) {
            C4448t.w("recyclerAdapter");
            uVar = null;
        }
        uVar.v(it);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G a5(TpsTicketSelectActivity tpsTicketSelectActivity, Boolean bool) {
        A8.b actionError;
        if (bool.booleanValue()) {
            p283v8.d.c(tpsTicketSelectActivity.P4(), new ActionCreate[]{tpsTicketSelectActivity.O4().j(), tpsTicketSelectActivity.O4().k()}, null, null, 6, null);
            FetchTicketGroupResult fetchTicketGroupResultE = tpsTicketSelectActivity.Q4().m().e();
            if (fetchTicketGroupResultE != null && (actionError = fetchTicketGroupResultE.getActionError()) != null) {
                tpsTicketSelectActivity.S4(actionError);
            }
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G b5(TpsTicketSelectActivity tpsTicketSelectActivity, A8.b it) {
        C4448t.f(it, "it");
        tpsTicketSelectActivity.S4(it);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G c5(TpsTicketSelectActivity tpsTicketSelectActivity, List it) {
        C4448t.f(it, "it");
        Iterator it2 = it.iterator();
        while (it2.hasNext()) {
            W8.a.f12775a.b(new ShowSnackbarEvent(((p246sa.l) it2.next()).j(tpsTicketSelectActivity)));
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G d5(TpsTicketSelectActivity tpsTicketSelectActivity, List ticketSpecificCategories) {
        C4448t.f(ticketSpecificCategories, "ticketSpecificCategories");
        ArrayList arrayList = new ArrayList();
        Iterator it = ticketSpecificCategories.iterator();
        while (it.hasNext()) {
            p336z9.a.TicketDeleteNotice ticketDeleteNoticeB = i1.b((K0) it.next(), tpsTicketSelectActivity);
            if (ticketDeleteNoticeB != null) {
                arrayList.add(ticketDeleteNoticeB);
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            W8.a.f12775a.b(new ShowSnackbarEvent((p336z9.a.TicketDeleteNotice) it2.next()));
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G e5(TpsTicketSelectActivity tpsTicketSelectActivity, boolean z10) {
        if (!z10) {
            D0 d10 = tpsTicketSelectActivity.binding;
            if (d10 == null) {
                C4448t.w("binding");
                d10 = null;
            }
            d10.f52000z.setRefreshing(false);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G f5(TpsTicketSelectActivity tpsTicketSelectActivity, N it) {
        C4448t.f(it, "it");
        D0 d10 = tpsTicketSelectActivity.binding;
        if (d10 == null) {
            C4448t.w("binding");
            d10 = null;
        }
        d10.f51998x.S(it.ordinal());
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G g5(TpsTicketSelectActivity tpsTicketSelectActivity, List it) {
        C4448t.f(it, "it");
        u uVar = tpsTicketSelectActivity.recyclerAdapter;
        if (uVar == null) {
            C4448t.w("recyclerAdapter");
            uVar = null;
        }
        uVar.x(it);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n h5(TpsTicketSelectActivity tpsTicketSelectActivity) {
        Object serializableExtra;
        Intent intent = tpsTicketSelectActivity.getIntent();
        C4448t.e(intent, "getIntent(...)");
        if (Build.VERSION.SDK_INT >= 33) {
            serializableExtra = intent.getSerializableExtra("key_transition_type", n.class);
        } else {
            Object serializableExtra2 = intent.getSerializableExtra("key_transition_type");
            if (!(serializableExtra2 instanceof n)) {
                serializableExtra2 = null;
            }
            serializableExtra = (n) serializableExtra2;
        }
        return (n) serializableExtra;
    }

    public final C5532i4 O4() {
        C5532i4 c5532i4 = this.actionCreator;
        if (c5532i4 != null) {
            return c5532i4;
        }
        C4448t.w("actionCreator");
        return null;
    }

    public final p283v8.d P4() {
        p283v8.d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C4448t.w("dispatcher");
        return null;
    }

    public final TpsTicketSelectScreenStore Q4() {
        TpsTicketSelectScreenStore tpsTicketSelectScreenStore = this.store;
        if (tpsTicketSelectScreenStore != null) {
            return tpsTicketSelectScreenStore;
        }
        C4448t.w("store");
        return null;
    }

    @Override // H8.p0
    public View U2() {
        D0 d10 = this.binding;
        if (d10 == null) {
            C4448t.w("binding");
            d10 = null;
        }
        return d10.f51997w;
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        n nVarR4 = R4();
        if (nVarR4 != null) {
            nVarR4.a(this);
        }
    }

    @Override // H8.p0, androidx.fragment.app.ActivityC2321u, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        String stringExtra;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1 && resultCode == -1) {
            if (data == null || (stringExtra = data.getStringExtra("key_scanned_ticket_no")) == null) {
                stringExtra = "";
            }
            p283v8.d.c(P4(), new ActionCreate[]{O4().p(stringExtra), O4().j(), O4().m()}, null, null, 6, null);
        }
    }

    @Override // H8.p0, androidx.fragment.app.ActivityC2321u, androidx.view.ComponentActivity, androidx.core.app.e, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        Z6.a.a(this);
        super.onCreate(savedInstanceState);
        D0 d0D = D0.D(getLayoutInflater());
        this.binding = d0D;
        if (d0D == null) {
            C4448t.w("binding");
            d0D = null;
        }
        setContentView(d0D.o());
        D0 d10 = this.binding;
        if (d10 == null) {
            C4448t.w("binding");
            d10 = null;
        }
        OlcToolbar toolbar = d10.f51996B;
        C4448t.e(toolbar, "toolbar");
        toolbar.setNavigationOnClickListener(new c());
        D0 d11 = this.binding;
        if (d11 == null) {
            C4448t.w("binding");
            d11 = null;
        }
        LocationTabLayoutView locationTab = d11.f51998x;
        C4448t.e(locationTab, "locationTab");
        locationTab.d(new d());
        D0 d12 = this.binding;
        if (d12 == null) {
            C4448t.w("binding");
            d12 = null;
        }
        Button okButton = d12.f51999y;
        C4448t.e(okButton, "okButton");
        okButton.setOnClickListener(new b());
        u uVar = new u(this);
        uVar.u(new Ka.l() { // from class: ra.b
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return TpsTicketSelectActivity.V4(this.f51148a, (TicketGroupTicketV3) obj);
            }
        });
        uVar.s(new Ka.a() { // from class: ra.c
            @Override // Ka.a
            public final Object invoke() {
                return TpsTicketSelectActivity.W4(this.f51149a);
            }
        });
        uVar.t(new Ka.l() { // from class: ra.d
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return TpsTicketSelectActivity.X4(this.f51150a, ((Integer) obj).intValue());
            }
        });
        this.recyclerAdapter = uVar;
        D0 d13 = this.binding;
        if (d13 == null) {
            C4448t.w("binding");
            d13 = null;
        }
        RecyclerView recyclerView = d13.f51995A;
        u uVar2 = this.recyclerAdapter;
        if (uVar2 == null) {
            C4448t.w("recyclerAdapter");
            uVar2 = null;
        }
        recyclerView.setAdapter(uVar2);
        D0 d14 = this.binding;
        if (d14 == null) {
            C4448t.w("binding");
            d14 = null;
        }
        d14.f52000z.setOnRefreshListener(this);
        N parkType = X2().getStore().b().getParkType();
        if (parkType == null) {
            parkType = N.TDL;
        }
        LoginSession loginSession = f3().getUserStore().b().getLoginSession();
        p283v8.d.c(P4(), new ActionCreate[]{O4().l(parkType), C5532i4.h(O4(), X2().getStore().b().getIsInPark(), loginSession != null ? loginSession.f() : false, null, 4, null)}, null, null, 6, null);
        U.x1(W2(), "ParkShopping_TicketSelect", null, 2, null);
        C4877d.f51552a.k(this, EnumC4875b.BUY_SELECT_TPS_TICKET);
        n nVarR4 = R4();
        if (nVarR4 != null) {
            nVarR4.c(this);
        }
    }

    @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.j
    public void onRefresh() {
        LoginSession loginSession = f3().getUserStore().b().getLoginSession();
        p283v8.d.c(P4(), new ActionCreate[]{O4().o(), O4().g(X2().getStore().b().getIsInPark(), loginSession != null ? loginSession.f() : false, Q4().j().e())}, null, null, 6, null);
    }

    @Override // H8.p0, androidx.appcompat.app.c, androidx.fragment.app.ActivityC2321u, android.app.Activity
    protected void onStart() {
        super.onStart();
        w4();
        this.compositeSubscription = new ic.b();
        A0.z(Q4().j(), this, new Ka.l() { // from class: ra.a
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return TpsTicketSelectActivity.f5(this.f51147a, (N) obj);
            }
        });
        A0.z(Q4().p(), this, new Ka.l() { // from class: ra.g
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return TpsTicketSelectActivity.g5(this.f51153a, (List) obj);
            }
        });
        A0.B(Q4().T(), this, new Ka.l() { // from class: ra.h
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return TpsTicketSelectActivity.Y4(this.f51154a, (TicketGroupTicketV3) obj);
            }
        });
        A0.z(Q4().o(), this, new Ka.l() { // from class: ra.i
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return TpsTicketSelectActivity.Z4(this.f51155a, (String) obj);
            }
        });
        A0.y(Q4().m()).i(this, new f(new Ka.l() { // from class: ra.j
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return TpsTicketSelectActivity.a5(this.f51156a, (Boolean) obj);
            }
        }));
        A0.z(Q4().a(), this, new Ka.l() { // from class: ra.k
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return TpsTicketSelectActivity.b5(this.f51157a, (b) obj);
            }
        });
        A0.z(Q4().g(), this, new Ka.l() { // from class: ra.l
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return TpsTicketSelectActivity.c5(this.f51158a, (List) obj);
            }
        });
        A0.z(Q4().q(), this, new Ka.l() { // from class: ra.m
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return TpsTicketSelectActivity.d5(this.f51159a, (List) obj);
            }
        });
        A0.z(Q4().V(), this, new Ka.l() { // from class: ra.n
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return TpsTicketSelectActivity.e5(this.f51160a, ((Boolean) obj).booleanValue());
            }
        });
    }

    @Override // androidx.appcompat.app.c, androidx.fragment.app.ActivityC2321u, android.app.Activity
    protected void onStop() {
        super.onStop();
        ic.b bVar = this.compositeSubscription;
        if (bVar == null) {
            C4448t.w("compositeSubscription");
            bVar = null;
        }
        bVar.d();
        y4();
    }
}
