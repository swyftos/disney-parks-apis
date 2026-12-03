package p071x9;

import Ka.l;
import L8.Y;
import P8.t;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentManager;
import com.google.android.material.tabs.TabLayout;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7;
import jp.tokyodisneyresort.portalapp.ui.mobileorder.MobileOrderTicketSelectActivity;
import o7.a;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;
import p066w8.ActionCreate;
import p066w8.d;
import p066w8.u;
import p079za.G;
import v7.f;

/* JADX INFO: renamed from: x9.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MobileOrderTicketSelectFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ+\u0010\r\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\n2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\"\u0010 \u001a\u00020\u00198\u0016@\u0016X\u0097.¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010(\u001a\u00020!8\u0014@\u0014X\u0095\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R(\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00070\n8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R(\u00103\u001a\b\u0012\u0004\u0012\u00020\u00070\n8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b0\u0010*\u001a\u0004\b1\u0010,\"\u0004\b2\u0010.R.\u0010<\u001a\u000e\u0012\u0004\u0012\u000205\u0012\u0004\u0012\u00020\u0007048\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;¨\u0006="}, d2 = {"Lx9/q;", "LP8/t;", "<init>", "()V", "", "Lp8/a;", "ticketList", "Lza/G;", "K0", "(Ljava/util/List;)V", "Lkotlin/Function0;", "onConfirmListener", "onCancelListener", "L0", "(LKa/a;LKa/a;)V", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lw8/d;", "n", "Lw8/d;", "S", "()Lw8/d;", "setDispatcher", "(Lw8/d;)V", "dispatcher", "", "o", "I", "a0", "()I", "setSubmitButtonQuantityStrResId", "(I)V", "submitButtonQuantityStrResId", "p", "LKa/a;", "X", "()LKa/a;", "setOnNextStepClick", "(LKa/a;)V", "onNextStepClick", "q", "V", "setFetchTicketGroup", "fetchTicketGroup", "Lkotlin/Function1;", "", "r", "LKa/l;", "Y", "()LKa/l;", "setOnTicketScanResult", "(LKa/l;)V", "onTicketScanResult", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class C1884q extends t {

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    @a
    public d dispatcher;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private int submitButtonQuantityStrResId = R.plurals.label_mobile_order_select_ticket_submit;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private Ka.a<G> onNextStepClick = new Ka.a() { // from class: x9.j
        @Override // Ka.a
        public final Object invoke() {
            return C1884q.G0(this.a);
        }
    };

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private Ka.a<G> fetchTicketGroup = new Ka.a() { // from class: x9.k
        @Override // Ka.a
        public final Object invoke() {
            return C1884q.F0(this.a);
        }
    };

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private l<? super String, G> onTicketScanResult = new l() { // from class: x9.l
        @Override // Ka.l
        public final Object invoke(Object obj) {
            return C1884q.J0(this.a, (String) obj);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public static final G F0(C1884q c1884q) {
        MobileOrderTicketSelectActivity activity = c1884q.getActivity();
        MobileOrderTicketSelectActivity mobileOrderTicketSelectActivity = activity instanceof MobileOrderTicketSelectActivity ? activity : null;
        String strI4 = mobileOrderTicketSelectActivity != null ? mobileOrderTicketSelectActivity.I4() : null;
        MobileOrderTicketSelectActivity activity2 = c1884q.getActivity();
        MobileOrderTicketSelectActivity mobileOrderTicketSelectActivity2 = activity2 instanceof MobileOrderTicketSelectActivity ? activity2 : null;
        String strJ4 = mobileOrderTicketSelectActivity2 != null ? mobileOrderTicketSelectActivity2.J4() : null;
        if (strI4 != null) {
            d.c(c1884q.S(), new ActionCreate[]{c1884q.P().c(null, strI4, strJ4)}, u.FULL_SCREEN, null, 4, null);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G G0(final C1884q c1884q) {
        final List<? extends p8.a> listK;
        List list = (List) c1884q.Z().b().e();
        if (list != null) {
            listK = new ArrayList<>();
            for (Object obj : list) {
                TicketInfoV7 ticketInfoV7Bn = ((p8.a) obj).g().bn();
                if ((ticketInfoV7Bn != null ? ticketInfoV7Bn.eh() : null) != null) {
                    listK.add(obj);
                }
            }
        } else {
            listK = C1321q.k();
        }
        androidx.fragment.app.u activity = c1884q.getActivity();
        MobileOrderTicketSelectActivity mobileOrderTicketSelectActivity = activity instanceof MobileOrderTicketSelectActivity ? (MobileOrderTicketSelectActivity) activity : null;
        int iK4 = mobileOrderTicketSelectActivity != null ? mobileOrderTicketSelectActivity.K4() : 0;
        if (iK4 == 0 || iK4 == listK.size()) {
            c1884q.K0(listK);
        } else {
            c1884q.L0(new Ka.a() { // from class: x9.m
                @Override // Ka.a
                public final Object invoke() {
                    return C1884q.H0(this.a, listK);
                }
            }, new Ka.a() { // from class: x9.n
                @Override // Ka.a
                public final Object invoke() {
                    return C1884q.I0(this.a);
                }
            });
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G H0(C1884q c1884q, List list) {
        c1884q.K0(list);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G I0(C1884q c1884q) {
        d.c(c1884q.S(), new ActionCreate[]{c1884q.P().n()}, null, null, 6, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G J0(C1884q c1884q, String encryptTicketNo) {
        C1346t.f(encryptTicketNo, "encryptTicketNo");
        MobileOrderTicketSelectActivity activity = c1884q.getActivity();
        MobileOrderTicketSelectActivity mobileOrderTicketSelectActivity = activity instanceof MobileOrderTicketSelectActivity ? activity : null;
        String strI4 = mobileOrderTicketSelectActivity != null ? mobileOrderTicketSelectActivity.I4() : null;
        MobileOrderTicketSelectActivity activity2 = c1884q.getActivity();
        MobileOrderTicketSelectActivity mobileOrderTicketSelectActivity2 = activity2 instanceof MobileOrderTicketSelectActivity ? activity2 : null;
        String strJ4 = mobileOrderTicketSelectActivity2 != null ? mobileOrderTicketSelectActivity2.J4() : null;
        if (strI4 != null) {
            d.c(c1884q.S(), new ActionCreate[]{c1884q.P().d(strI4, encryptTicketNo, strJ4), c1884q.P().s(c1884q.getCategoryType()), c1884q.P().g(encryptTicketNo)}, null, null, 6, null);
        } else {
            super.Y().invoke(encryptTicketNo);
        }
        return G.a;
    }

    private final void K0(List<? extends p8.a> ticketList) {
        f fVar = f.a;
        ArrayList arrayList = new ArrayList(C1321q.v(ticketList, 10));
        Iterator<T> it = ticketList.iterator();
        while (it.hasNext()) {
            arrayList.add(((p8.a) it.next()).g().Zm());
        }
        fVar.O0(arrayList);
        Intent intent = new Intent();
        ArrayList<String> arrayList2 = new ArrayList<>();
        ArrayList arrayList3 = new ArrayList();
        Iterator<T> it2 = ticketList.iterator();
        while (it2.hasNext()) {
            TicketInfoV7 ticketInfoV7Bn = ((p8.a) it2.next()).g().bn();
            String strEh = ticketInfoV7Bn != null ? ticketInfoV7Bn.eh() : null;
            if (strEh != null) {
                arrayList3.add(strEh);
            }
        }
        arrayList2.addAll(arrayList3);
        G g = G.a;
        intent.putStringArrayListExtra("key_result_selected_tickets", arrayList2);
        androidx.fragment.app.u activity = getActivity();
        if (activity != null) {
            activity.setResult(-1, intent);
            activity.finish();
        }
    }

    private final void L0(final Ka.a<G> onConfirmListener, final Ka.a<G> onCancelListener) {
        FragmentManager supportFragmentManager;
        final String string = getString(R.string.label_mobile_order_change_number_users_dialog_title);
        C1346t.e(string, "getString(...)");
        final String string2 = getString(R.string.label_mobile_order_change_number_users_dialog_description);
        C1346t.e(string2, "getString(...)");
        final String string3 = getString(R.string.label_mobile_order_change_number_users_dialog_confrim_button);
        C1346t.e(string3, "getString(...)");
        final String string4 = getString(R.string.label_mobile_order_change_number_users_dialog_cancel_button);
        C1346t.e(string4, "getString(...)");
        Y yB = Y.INSTANCE.b(new l() { // from class: x9.o
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return C1884q.O0(string, string2, string3, string4, (Y.a) obj);
            }
        });
        yB.o(new l() { // from class: x9.p
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return C1884q.M0(string3, onConfirmListener, onCancelListener, (String) obj);
            }
        });
        androidx.fragment.app.u activity = getActivity();
        if (activity == null || (supportFragmentManager = activity.getSupportFragmentManager()) == null) {
            return;
        }
        yB.N(supportFragmentManager, "OlcBlurDialogFragment");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G M0(String str, Ka.a aVar, Ka.a aVar2, String it) {
        C1346t.f(it, "it");
        if (C1346t.a(it, str)) {
            aVar.invoke();
        } else {
            aVar2.invoke();
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G O0(String str, String str2, String str3, String str4, Y.a build) {
        C1346t.f(build, "$this$build");
        build.i(str);
        build.f(str2);
        build.c(false);
        build.g(8388611);
        build.a(str3, Y.b.TERTIARY);
        build.a(str4, Y.b.SECONDARY);
        return G.a;
    }

    @Override // P8.t
    public d S() {
        d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C1346t.w("dispatcher");
        return null;
    }

    @Override // P8.t
    public Ka.a<G> V() {
        return this.fetchTicketGroup;
    }

    @Override // P8.t
    public Ka.a<G> X() {
        return this.onNextStepClick;
    }

    @Override // P8.t
    public l<String, G> Y() {
        return this.onTicketScanResult;
    }

    @Override // P8.t
    /* JADX INFO: renamed from: a0, reason: from getter */
    protected int getSubmitButtonQuantityStrResId() {
        return this.submitButtonQuantityStrResId;
    }

    public void onAttach(Context context) {
        C1346t.f(context, "context");
        super.onAttach(context);
        v0(p058ta.f.MOBILE_ORDER_PARK);
    }

    @Override // P8.t
    public void onViewCreated(View view, Bundle savedInstanceState) {
        C1346t.f(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Q().B.setTitle(getString(R.string.label_mobile_order_select_ticket_title));
        TabLayout tabLocation = Q().z;
        C1346t.e(tabLocation, "tabLocation");
        tabLocation.setVisibility(8);
        View topDivider = Q().C;
        C1346t.e(topDivider, "topDivider");
        topDivider.setVisibility(0);
    }
}
