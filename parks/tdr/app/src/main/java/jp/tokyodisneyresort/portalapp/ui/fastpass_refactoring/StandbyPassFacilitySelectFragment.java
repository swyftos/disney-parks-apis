package jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring;

import Ka.l;
import O7.N;
import O8.c;
import O8.k;
import U7.C1940p;
import U7.C1946s;
import U7.C1960z0;
import U7.r;
import U7.s;
import U7.v;
import U7.x;
import U7.y;
import U7.z;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7;
import jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore;
import jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.StandbyPassFacilitySelectFragment;
import jp.tokyodisneyresort.portalapp.utils.K;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p011e9.EnumC0687a;
import p011e9.e0;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;
import p066w8.ActionCreate;
import p066w8.u;
import p070x8.C1847v3;
import p079za.G;
import w7.U;

/* JADX INFO: compiled from: StandbyPassFacilitySelectFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J!\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0011\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J/\u0010\u001c\u001a\u0014\u0012\u0004\u0012\u00020\u001b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u00170\u001a2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\"\u0010%\u001a\u00020\u001e8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\"\u0010-\u001a\u00020&8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\"\u00105\u001a\u00020.8\u0016@\u0016X\u0097.¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\"\u0010=\u001a\u0002068\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\u001a\u0010B\u001a\u00020\u001b8\u0016X\u0097\u0004¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010AR.\u0010J\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\t0C8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR.\u0010N\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\t0C8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bK\u0010E\u001a\u0004\bL\u0010G\"\u0004\bM\u0010IR\u0014\u0010R\u001a\u00020O8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bP\u0010QR\u0014\u0010S\u001a\u00020O8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b7\u0010QR\u0014\u0010U\u001a\u00020O8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bT\u0010Q¨\u0006V"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/StandbyPassFacilitySelectFragment;", "LO8/k;", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/d;", "<init>", "()V", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "Lza/G;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "LB8/b;", "coroutineActionError", "", "L", "(LB8/b;)Z", "onActivityCreated", "(Landroid/os/Bundle;)V", "Le9/a;", "errorTag", "R", "(Le9/a;)V", "", "LO8/c;", "facilityList", "", "", "F", "(Ljava/util/List;)Ljava/util/Map;", "Lx8/v3;", "e", "Lx8/v3;", "g0", "()Lx8/v3;", "setActionCreator", "(Lx8/v3;)V", "actionCreator", "Ljp/tokyodisneyresort/portalapp/flux/stores/RefactoredFastPassScreenStore;", "f", "Ljp/tokyodisneyresort/portalapp/flux/stores/RefactoredFastPassScreenStore;", "i0", "()Ljp/tokyodisneyresort/portalapp/flux/stores/RefactoredFastPassScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/RefactoredFastPassScreenStore;)V", "sharedStore", "Lw8/d;", "g", "Lw8/d;", "C", "()Lw8/d;", "setDispatcher", "(Lw8/d;)V", "dispatcher", "Lw7/U;", "h", "Lw7/U;", "h0", "()Lw7/U;", "setGaTracker", "(Lw7/U;)V", "gaTracker", "i", "I", "D", "()I", "emptyViewResId", "Lkotlin/Function1;", "j", "LKa/l;", "H", "()LKa/l;", "setOnClickFacility", "(LKa/l;)V", "onClickFacility", "k", "G", "setOnClickAction", "onClickAction", "Lw7/b;", "q", "()Lw7/b;", "attractionScreenName", "shopScreenName", "m", "restaurantScreenName", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class StandbyPassFacilitySelectFragment extends k implements d {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @o7.a
    public C1847v3 actionCreator;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @o7.a
    public RefactoredFastPassScreenStore sharedStore;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @o7.a
    public p066w8.d dispatcher;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @o7.a
    public U gaTracker;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final int emptyViewResId = R.string.label_fastpass_select_empty;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private l<? super O8.c, G> onClickFacility = new l() { // from class: e9.X
        @Override // Ka.l
        public final Object invoke(Object obj) {
            return StandbyPassFacilitySelectFragment.o0(this.a, (c) obj);
        }
    };

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private l<? super O8.c, G> onClickAction = new l() { // from class: e9.Y
        @Override // Ka.l
        public final Object invoke(Object obj) {
            return StandbyPassFacilitySelectFragment.n0(this.a, (c) obj);
        }
    };

    /* JADX INFO: compiled from: StandbyPassFacilitySelectFragment.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[b.values().length];
            try {
                iArr[b.g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[b.h.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[b.i.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[b.j.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            a = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G j0(StandbyPassFacilitySelectFragment standbyPassFacilitySelectFragment, boolean z) {
        if (z) {
            P1.d.a(standbyPassFacilitySelectFragment).L(R.id.action_standbyPassFacilitySelectFragment_to_refactoredStandbyPassTimeSelectFragment);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G m0(StandbyPassFacilitySelectFragment standbyPassFacilitySelectFragment, boolean z) {
        List<String> listK;
        if (!z) {
            return G.a;
        }
        List listK2 = (List) standbyPassFacilitySelectFragment.i0().K0().e();
        if (listK2 == null) {
            listK2 = C1321q.k();
        }
        p066w8.d dVarC = standbyPassFacilitySelectFragment.C();
        C1847v3 c1847v3G0 = standbyPassFacilitySelectFragment.g0();
        e0 e0Var = e0.STANDBY_PASS_ATTRACTION_REQUEST;
        p066w8.d.c(dVarC, new ActionCreate[]{c1847v3G0.X(e0Var)}, null, null, 6, null);
        if (listK2.isEmpty()) {
            String str = (String) standbyPassFacilitySelectFragment.i0().d().e();
            if (str == null) {
                str = "";
            }
            String str2 = str;
            List list = (List) standbyPassFacilitySelectFragment.i0().b().e();
            if (list != null) {
                listK = new ArrayList<>(C1321q.v(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    listK.add(((r) it.next()).g().Zm());
                }
            } else {
                listK = C1321q.k();
            }
            List<String> list2 = listK;
            Object objE = standbyPassFacilitySelectFragment.i0().e().e();
            s sVar = objE instanceof s ? (s) objE : null;
            if (sVar != null) {
                p066w8.d dVarC2 = standbyPassFacilitySelectFragment.C();
                C1847v3 c1847v3G1 = standbyPassFacilitySelectFragment.g0();
                String strG = sVar.g();
                Date dateH = sVar.h();
                Context contextRequireContext = standbyPassFacilitySelectFragment.requireContext();
                C1346t.e(contextRequireContext, "requireContext(...)");
                dVarC2.b(new ActionCreate[]{c1847v3G1.Q(strG, str2, C1940p.g(dateH, contextRequireContext), list2, sVar.f().a4())}, u.FULL_SCREEN, "TAG_DISPATCH_CONTENT_OFFER");
            }
        } else {
            b bVar = (b) standbyPassFacilitySelectFragment.i0().c().e();
            int i = bVar == null ? -1 : a.a[bVar.ordinal()];
            if (i == 1) {
                p066w8.d.c(standbyPassFacilitySelectFragment.C(), new ActionCreate[]{standbyPassFacilitySelectFragment.g0().X(e0Var)}, null, null, 6, null);
            } else if (i == 2 || i == 3 || i == 4) {
                p066w8.d.c(standbyPassFacilitySelectFragment.C(), new ActionCreate[]{standbyPassFacilitySelectFragment.g0().X(e0.STAND_BY_PASS_REQUEST)}, null, null, 6, null);
            }
            P1.d.a(standbyPassFacilitySelectFragment).L(R.id.action_standbyPassFacilitySelectFragment_to_standbyPassTicketConfirmFragment);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G n0(StandbyPassFacilitySelectFragment standbyPassFacilitySelectFragment, O8.c facilityInfo) {
        C1346t.f(facilityInfo, "facilityInfo");
        if (facilityInfo instanceof s) {
            List<r> listK = (List) standbyPassFacilitySelectFragment.i0().b().e();
            if (listK == null) {
                listK = C1321q.k();
            }
            p066w8.d.c(standbyPassFacilitySelectFragment.C(), new ActionCreate[]{standbyPassFacilitySelectFragment.g0().V((v) facilityInfo), standbyPassFacilitySelectFragment.g0().L(listK, ((s) facilityInfo).a())}, null, null, 6, null);
        } else {
            if (facilityInfo instanceof y) {
                p066w8.d dVarC = standbyPassFacilitySelectFragment.C();
                ActionCreate actionCreateV = standbyPassFacilitySelectFragment.g0().V((v) facilityInfo);
                C1847v3 c1847v3G0 = standbyPassFacilitySelectFragment.g0();
                String strA4 = ((y) facilityInfo).e().a4();
                List list = (List) standbyPassFacilitySelectFragment.i0().b().e();
                p066w8.d.c(dVarC, new ActionCreate[]{actionCreateV, c1847v3G0.T(strA4, list != null ? list.size() : 0, null, b.INSTANCE.a(b.i))}, null, null, 6, null);
            } else if (facilityInfo instanceof x) {
                p066w8.d dVarC2 = standbyPassFacilitySelectFragment.C();
                ActionCreate actionCreateV2 = standbyPassFacilitySelectFragment.g0().V((v) facilityInfo);
                C1847v3 c1847v3G1 = standbyPassFacilitySelectFragment.g0();
                String strA5 = ((x) facilityInfo).e().a4();
                List list2 = (List) standbyPassFacilitySelectFragment.i0().b().e();
                p066w8.d.c(dVarC2, new ActionCreate[]{actionCreateV2, c1847v3G1.T(strA5, list2 != null ? list2.size() : 0, null, b.INSTANCE.a(b.j))}, null, null, 6, null);
            }
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G o0(StandbyPassFacilitySelectFragment standbyPassFacilitySelectFragment, O8.c facilityInfo) {
        C1346t.f(facilityInfo, "facilityInfo");
        if ((facilityInfo instanceof v ? (v) facilityInfo : null) != null) {
            p066w8.d.c(standbyPassFacilitySelectFragment.C(), new ActionCreate[]{standbyPassFacilitySelectFragment.g0().V((v) facilityInfo)}, null, null, 6, null);
            P1.d.a(standbyPassFacilitySelectFragment).L(R.id.action_standbyPassFacilitySelectFragment_to_standbyPassFacilityDetailFragment);
        }
        return G.a;
    }

    @Override // O8.k
    public p066w8.d C() {
        p066w8.d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C1346t.w("dispatcher");
        return null;
    }

    @Override // O8.k
    /* JADX INFO: renamed from: D, reason: from getter */
    public int getEmptyViewResId() {
        return this.emptyViewResId;
    }

    @Override // O8.k
    public Map<Integer, List<O8.c>> F(List<? extends O8.c> facilityList) {
        List<String> listK;
        C1346t.f(facilityList, "facilityList");
        List list = (List) i0().b().e();
        if (list != null) {
            listK = new ArrayList<>();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                TicketInfoV7 ticketInfoV7Bn = ((r) it.next()).g().bn();
                String strEh = ticketInfoV7Bn != null ? ticketInfoV7Bn.eh() : null;
                if (strEh != null) {
                    listK.add(strEh);
                }
            }
        } else {
            listK = C1321q.k();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : facilityList) {
            s sVar = (O8.c) obj;
            int i = 1000;
            if ((!(sVar instanceof s) || !sVar.D4()) && ((!(sVar instanceof y) && !(sVar instanceof x)) || !sVar.K4(listK))) {
                boolean z = sVar instanceof z;
                i = 2000;
            }
            Integer numValueOf = Integer.valueOf(i);
            Object arrayList = linkedHashMap.get(numValueOf);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(numValueOf, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        return linkedHashMap;
    }

    @Override // O8.k
    public l<O8.c, G> G() {
        return this.onClickAction;
    }

    @Override // O8.k
    public l<O8.c, G> H() {
        return this.onClickFacility;
    }

    @Override // O8.k
    public boolean L(B8.b coroutineActionError) {
        C1346t.f(coroutineActionError, "coroutineActionError");
        if (!C1946s.e1(coroutineActionError.getError())) {
            if (!C1946s.c1(coroutineActionError.getError()) && !C1946s.j1(coroutineActionError.getError())) {
                return C1946s.i1(coroutineActionError.getError());
            }
            R(EnumC0687a.TAG_DISPATCH_CONTENT_RESELECT);
            return true;
        }
        Throwable error = coroutineActionError.getError();
        Context contextRequireContext = requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        String strH = C1946s.h(error, contextRequireContext, false, null, 6, null);
        Context contextRequireContext2 = requireContext();
        C1346t.e(contextRequireContext2, "requireContext(...)");
        K.H(contextRequireContext2, null, strH, null, 8, null);
        return true;
    }

    @Override // O8.k
    public void R(EnumC0687a errorTag) {
        List<String> listK;
        C1346t.f(errorTag, "errorTag");
        b bVar = (b) i0().c().e();
        if (bVar != null) {
            int i = a.a[bVar.ordinal()];
            if (i == 1) {
                p066w8.d dVarC = C();
                C1847v3 c1847v3G0 = g0();
                N n = (N) i0().j().e();
                if (n == null) {
                    n = N.b;
                }
                List<r> listK2 = (List) i0().b().e();
                if (listK2 == null) {
                    listK2 = C1321q.k();
                }
                dVarC.b(new ActionCreate[]{c1847v3G0.R(n, listK2)}, u.FULL_SCREEN, errorTag.name());
                return;
            }
            if (i == 3 || i == 4) {
                p066w8.d dVarC2 = C();
                C1847v3 c1847v3G1 = g0();
                N n2 = (N) i0().j().e();
                if (n2 == null) {
                    n2 = N.b;
                }
                O7.l lVarA = b.INSTANCE.a(bVar);
                List list = (List) i0().b().e();
                if (list != null) {
                    listK = new ArrayList<>(C1321q.v(list, 10));
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        listK.add(((r) it.next()).g().Zm());
                    }
                } else {
                    listK = C1321q.k();
                }
                dVarC2.b(new ActionCreate[]{c1847v3G1.S(n2, lVarA, listK)}, u.FULL_SCREEN, errorTag.name());
            }
        }
    }

    public void f0(Context context, b bVar) {
        d.a.a(this, context, bVar);
    }

    public final C1847v3 g0() {
        C1847v3 c1847v3 = this.actionCreator;
        if (c1847v3 != null) {
            return c1847v3;
        }
        C1346t.w("actionCreator");
        return null;
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.d
    public w7.b h() {
        return w7.b.E1;
    }

    public final U h0() {
        U u = this.gaTracker;
        if (u != null) {
            return u;
        }
        C1346t.w("gaTracker");
        return null;
    }

    public final RefactoredFastPassScreenStore i0() {
        RefactoredFastPassScreenStore refactoredFastPassScreenStore = this.sharedStore;
        if (refactoredFastPassScreenStore != null) {
            return refactoredFastPassScreenStore;
        }
        C1346t.w("sharedStore");
        return null;
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.d
    public w7.b m() {
        return w7.b.E1;
    }

    @Override // O8.k
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        LiveData<Boolean> liveDataY = C1960z0.y(i0().n());
        m viewLifecycleOwner = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataY, viewLifecycleOwner, new l() { // from class: e9.V
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return StandbyPassFacilitySelectFragment.j0(this.a, ((Boolean) obj).booleanValue());
            }
        });
        LiveData<Boolean> liveDataY2 = C1960z0.y(i0().K0());
        m viewLifecycleOwner2 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataY2, viewLifecycleOwner2, new l() { // from class: e9.W
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return StandbyPassFacilitySelectFragment.m0(this.a, ((Boolean) obj).booleanValue());
            }
        });
    }

    @Override // O8.k
    public void onViewCreated(View view, Bundle savedInstanceState) {
        C1346t.f(view, "view");
        super.onViewCreated(view, savedInstanceState);
        h0().w1("StandbyPass_ExperienceSelect");
        Context contextRequireContext = requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        f0(contextRequireContext, (b) i0().c().e());
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.d
    public w7.b q() {
        return w7.b.k2;
    }
}
