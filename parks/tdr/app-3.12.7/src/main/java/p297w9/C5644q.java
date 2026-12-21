package p297w9;

import K8.Z;
import Ka.l;
import O8.t;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.ActivityC2321u;
import androidx.fragment.app.FragmentManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R$plurals;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7;
import jp.tokyodisneyresort.portalapp.ui.common.LocationTabLayoutView;
import jp.tokyodisneyresort.portalapp.ui.mobileorder.MobileOrderTicketSelectActivity;
import p139k7.a;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p205p8.InterfaceC4805a;
import p230r7.g;
import p246sa.f;
import p283v8.ActionCreate;
import p283v8.d;
import p283v8.v;
import p337za.G;

/* JADX INFO: renamed from: w9.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MobileOrderTicketSelectFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ+\u0010\r\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\n2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\"\u0010 \u001a\u00020\u00198\u0016@\u0016X\u0097.¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010(\u001a\u00020!8\u0014@\u0014X\u0095\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R(\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00070\n8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R(\u00103\u001a\b\u0012\u0004\u0012\u00020\u00070\n8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b0\u0010*\u001a\u0004\b1\u0010,\"\u0004\b2\u0010.R.\u0010<\u001a\u000e\u0012\u0004\u0012\u000205\u0012\u0004\u0012\u00020\u0007048\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;¨\u0006="}, d2 = {"Lw9/q;", "LO8/t;", "<init>", "()V", "", "Lp8/a;", "ticketList", "Lza/G;", "J0", "(Ljava/util/List;)V", "Lkotlin/Function0;", "onConfirmListener", "onCancelListener", "K0", "(LKa/a;LKa/a;)V", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lv8/d;", "n", "Lv8/d;", "R", "()Lv8/d;", "setDispatcher", "(Lv8/d;)V", "dispatcher", "", "o", "I", "Z", "()I", "setSubmitButtonQuantityStrResId", "(I)V", "submitButtonQuantityStrResId", "p", "LKa/a;", "V", "()LKa/a;", "setOnNextStepClick", "(LKa/a;)V", "onNextStepClick", "q", "T", "setFetchTicketGroup", "fetchTicketGroup", "Lkotlin/Function1;", "", "r", "LKa/l;", "W", "()LKa/l;", "setOnTicketScanResult", "(LKa/l;)V", "onTicketScanResult", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C5644q extends t {

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    @a
    public d dispatcher;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private int submitButtonQuantityStrResId = R$plurals.label_mobile_order_select_ticket_submit;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private Ka.a<G> onNextStepClick = new Ka.a() { // from class: w9.j
        @Override // Ka.a
        public final Object invoke() {
            return C5644q.F0(this.f59854a);
        }
    };

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private Ka.a<G> fetchTicketGroup = new Ka.a() { // from class: w9.k
        @Override // Ka.a
        public final Object invoke() {
            return C5644q.E0(this.f59855a);
        }
    };

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private l<? super String, G> onTicketScanResult = new l() { // from class: w9.l
        @Override // Ka.l
        public final Object invoke(Object obj) {
            return C5644q.I0(this.f59856a, (String) obj);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public static final G E0(C5644q c5644q) {
        ActivityC2321u activity = c5644q.getActivity();
        MobileOrderTicketSelectActivity mobileOrderTicketSelectActivity = activity instanceof MobileOrderTicketSelectActivity ? (MobileOrderTicketSelectActivity) activity : null;
        String strG4 = mobileOrderTicketSelectActivity != null ? mobileOrderTicketSelectActivity.G4() : null;
        ActivityC2321u activity2 = c5644q.getActivity();
        MobileOrderTicketSelectActivity mobileOrderTicketSelectActivity2 = activity2 instanceof MobileOrderTicketSelectActivity ? (MobileOrderTicketSelectActivity) activity2 : null;
        String strH4 = mobileOrderTicketSelectActivity2 != null ? mobileOrderTicketSelectActivity2.H4() : null;
        if (strG4 != null) {
            d.c(c5644q.R(), new ActionCreate[]{c5644q.N().c(null, strG4, strH4)}, v.FULL_SCREEN, null, 4, null);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G F0(final C5644q c5644q) {
        final List<? extends InterfaceC4805a> listK;
        List<InterfaceC4805a> listE = c5644q.Y().b().e();
        if (listE != null) {
            listK = new ArrayList<>();
            for (Object obj : listE) {
                TicketInfoV7 ticketInfoV7Hn = ((InterfaceC4805a) obj).getTicket().Hn();
                if ((ticketInfoV7Hn != null ? ticketInfoV7Hn.zh() : null) != null) {
                    listK.add(obj);
                }
            }
        } else {
            listK = C4423q.k();
        }
        ActivityC2321u activity = c5644q.getActivity();
        MobileOrderTicketSelectActivity mobileOrderTicketSelectActivity = activity instanceof MobileOrderTicketSelectActivity ? (MobileOrderTicketSelectActivity) activity : null;
        int iI4 = mobileOrderTicketSelectActivity != null ? mobileOrderTicketSelectActivity.I4() : 0;
        if (iI4 == 0 || iI4 == listK.size()) {
            c5644q.J0(listK);
        } else {
            c5644q.K0(new Ka.a() { // from class: w9.m
                @Override // Ka.a
                public final Object invoke() {
                    return C5644q.G0(this.f59857a, listK);
                }
            }, new Ka.a() { // from class: w9.n
                @Override // Ka.a
                public final Object invoke() {
                    return C5644q.H0(this.f59859a);
                }
            });
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G G0(C5644q c5644q, List list) {
        c5644q.J0(list);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G H0(C5644q c5644q) {
        d.c(c5644q.R(), new ActionCreate[]{c5644q.N().n()}, null, null, 6, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G I0(C5644q c5644q, String encryptTicketNo) {
        C4448t.f(encryptTicketNo, "encryptTicketNo");
        ActivityC2321u activity = c5644q.getActivity();
        MobileOrderTicketSelectActivity mobileOrderTicketSelectActivity = activity instanceof MobileOrderTicketSelectActivity ? (MobileOrderTicketSelectActivity) activity : null;
        String strG4 = mobileOrderTicketSelectActivity != null ? mobileOrderTicketSelectActivity.G4() : null;
        ActivityC2321u activity2 = c5644q.getActivity();
        MobileOrderTicketSelectActivity mobileOrderTicketSelectActivity2 = activity2 instanceof MobileOrderTicketSelectActivity ? (MobileOrderTicketSelectActivity) activity2 : null;
        String strH4 = mobileOrderTicketSelectActivity2 != null ? mobileOrderTicketSelectActivity2.H4() : null;
        if (strG4 != null) {
            d.c(c5644q.R(), new ActionCreate[]{c5644q.N().d(strG4, encryptTicketNo, strH4), c5644q.N().q(c5644q.getCategoryType()), c5644q.N().f(encryptTicketNo)}, null, null, 6, null);
        } else {
            super.W().invoke(encryptTicketNo);
        }
        return G.f62060a;
    }

    private final void J0(List<? extends InterfaceC4805a> ticketList) {
        g gVar = g.f51057a;
        ArrayList arrayList = new ArrayList(C4423q.v(ticketList, 10));
        Iterator<T> it = ticketList.iterator();
        while (it.hasNext()) {
            arrayList.add(((InterfaceC4805a) it.next()).getTicket().Fn());
        }
        gVar.O0(arrayList);
        Intent intent = new Intent();
        ArrayList<String> arrayList2 = new ArrayList<>();
        ArrayList arrayList3 = new ArrayList();
        Iterator<T> it2 = ticketList.iterator();
        while (it2.hasNext()) {
            TicketInfoV7 ticketInfoV7Hn = ((InterfaceC4805a) it2.next()).getTicket().Hn();
            String strZh = ticketInfoV7Hn != null ? ticketInfoV7Hn.zh() : null;
            if (strZh != null) {
                arrayList3.add(strZh);
            }
        }
        arrayList2.addAll(arrayList3);
        G g10 = G.f62060a;
        intent.putStringArrayListExtra("key_result_selected_tickets", arrayList2);
        ActivityC2321u activity = getActivity();
        if (activity != null) {
            activity.setResult(-1, intent);
            activity.finish();
        }
    }

    private final void K0(final Ka.a<G> onConfirmListener, final Ka.a<G> onCancelListener) {
        FragmentManager supportFragmentManager;
        final String string = getString(R$string.label_mobile_order_change_number_users_dialog_title);
        C4448t.e(string, "getString(...)");
        final String string2 = getString(R$string.label_mobile_order_change_number_users_dialog_description);
        C4448t.e(string2, "getString(...)");
        final String string3 = getString(R$string.label_mobile_order_change_number_users_dialog_confrim_button);
        C4448t.e(string3, "getString(...)");
        final String string4 = getString(R$string.label_mobile_order_change_number_users_dialog_cancel_button);
        C4448t.e(string4, "getString(...)");
        Z zB = Z.INSTANCE.b(new l() { // from class: w9.o
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return C5644q.N0(string, string2, string3, string4, (Z.a) obj);
            }
        });
        zB.p(new l() { // from class: w9.p
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return C5644q.L0(string3, onConfirmListener, onCancelListener, (String) obj);
            }
        });
        ActivityC2321u activity = getActivity();
        if (activity == null || (supportFragmentManager = activity.getSupportFragmentManager()) == null) {
            return;
        }
        zB.L(supportFragmentManager, "OlcBlurDialogFragment");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G L0(String str, Ka.a aVar, Ka.a aVar2, String it) {
        C4448t.f(it, "it");
        if (C4448t.a(it, str)) {
            aVar.invoke();
        } else {
            aVar2.invoke();
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G N0(String str, String str2, String str3, String str4, Z.a build) {
        C4448t.f(build, "$this$build");
        build.i(str);
        build.f(str2);
        build.c(false);
        build.g(8388611);
        build.a(str3, Z.b.TERTIARY);
        build.a(str4, Z.b.SECONDARY);
        return G.f62060a;
    }

    @Override // O8.t
    public d R() {
        d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C4448t.w("dispatcher");
        return null;
    }

    @Override // O8.t
    public Ka.a<G> T() {
        return this.fetchTicketGroup;
    }

    @Override // O8.t
    public Ka.a<G> V() {
        return this.onNextStepClick;
    }

    @Override // O8.t
    public l<String, G> W() {
        return this.onTicketScanResult;
    }

    @Override // O8.t
    /* JADX INFO: renamed from: Z, reason: from getter */
    protected int getSubmitButtonQuantityStrResId() {
        return this.submitButtonQuantityStrResId;
    }

    @Override // p008a7.b, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        C4448t.f(context, "context");
        super.onAttach(context);
        w0(f.MOBILE_ORDER_PARK);
    }

    @Override // O8.t, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        C4448t.f(view, "view");
        super.onViewCreated(view, savedInstanceState);
        O().f54233B.setTitle(getString(R$string.label_mobile_order_select_ticket_title));
        LocationTabLayoutView tabLocation = O().f54238z;
        C4448t.e(tabLocation, "tabLocation");
        tabLocation.setVisibility(8);
        View topDivider = O().f54234C;
        C4448t.e(topDivider, "topDivider");
        topDivider.setVisibility(0);
    }
}
