package jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring;

import Ka.l;
import L7.EnumC1451l;
import L7.N;
import N8.c;
import N8.k;
import R7.FastPassTicket;
import R7.StandbyPassAttraction;
import R7.StandbyPassRestaurant;
import R7.StandbyPassShop;
import R7.UnavailableStandbyPassAttraction;
import R7.v;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.p013lifecycle.InterfaceC2340m;
import androidx.p013lifecycle.LiveData;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7;
import jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore;
import jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.StandbyPassFacilitySelectFragment;
import jp.tokyodisneyresort.portalapp.utils.M;
import p050d9.EnumC3285a;
import p050d9.e0;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p243s7.EnumC4875b;
import p243s7.U;
import p283v8.ActionCreate;
import p296w8.V3;
import p311xa.A0;
import p311xa.C5737p;
import p311xa.C5742s;
import p337za.G;

/* JADX INFO: compiled from: StandbyPassFacilitySelectFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J!\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0011\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J/\u0010\u001c\u001a\u0014\u0012\u0004\u0012\u00020\u001b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u00170\u001a2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\"\u0010%\u001a\u00020\u001e8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\"\u0010-\u001a\u00020&8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\"\u00105\u001a\u00020.8\u0016@\u0016X\u0097.¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\"\u0010=\u001a\u0002068\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\u001a\u0010B\u001a\u00020\u001b8\u0016X\u0097\u0004¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010AR.\u0010J\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\t0C8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR.\u0010N\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\t0C8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bK\u0010E\u001a\u0004\bL\u0010G\"\u0004\bM\u0010IR\u0014\u0010R\u001a\u00020O8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bP\u0010QR\u0014\u0010S\u001a\u00020O8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b>\u0010QR\u0014\u0010T\u001a\u00020O8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bD\u0010Q¨\u0006U"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/StandbyPassFacilitySelectFragment;", "LN8/k;", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/d;", "<init>", "()V", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "Lza/G;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "LA8/b;", "coroutineActionError", "", "J", "(LA8/b;)Z", "onActivityCreated", "(Landroid/os/Bundle;)V", "Ld9/a;", "errorTag", "Q", "(Ld9/a;)V", "", "LN8/c;", "facilityList", "", "", "E", "(Ljava/util/List;)Ljava/util/Map;", "Lw8/V3;", "e", "Lw8/V3;", "g0", "()Lw8/V3;", "setActionCreator", "(Lw8/V3;)V", "actionCreator", "Ljp/tokyodisneyresort/portalapp/flux/stores/RefactoredFastPassScreenStore;", "f", "Ljp/tokyodisneyresort/portalapp/flux/stores/RefactoredFastPassScreenStore;", "i0", "()Ljp/tokyodisneyresort/portalapp/flux/stores/RefactoredFastPassScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/RefactoredFastPassScreenStore;)V", "sharedStore", "Lv8/d;", "g", "Lv8/d;", "C", "()Lv8/d;", "setDispatcher", "(Lv8/d;)V", "dispatcher", "Ls7/U;", "h", "Ls7/U;", "h0", "()Ls7/U;", "setGaTracker", "(Ls7/U;)V", "gaTracker", "i", "I", "D", "()I", "emptyViewResId", "Lkotlin/Function1;", "j", "LKa/l;", "G", "()LKa/l;", "setOnClickFacility", "(LKa/l;)V", "onClickFacility", "k", "F", "setOnClickAction", "onClickAction", "Ls7/b;", "q", "()Ls7/b;", "attractionScreenName", "shopScreenName", "restaurantScreenName", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class StandbyPassFacilitySelectFragment extends k implements d {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public V3 actionCreator;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public RefactoredFastPassScreenStore sharedStore;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public p283v8.d dispatcher;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public U gaTracker;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final int emptyViewResId = R$string.label_fastpass_select_empty;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private l<? super N8.c, G> onClickFacility = new l() { // from class: d9.X
        @Override // Ka.l
        public final Object invoke(Object obj) {
            return StandbyPassFacilitySelectFragment.o0(this.f32883a, (c) obj);
        }
    };

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private l<? super N8.c, G> onClickAction = new l() { // from class: d9.Y
        @Override // Ka.l
        public final Object invoke(Object obj) {
            return StandbyPassFacilitySelectFragment.n0(this.f32884a, (c) obj);
        }
    };

    /* JADX INFO: compiled from: StandbyPassFacilitySelectFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f44158a;

        static {
            int[] iArr = new int[b.values().length];
            try {
                iArr[b.f44173g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[b.f44174h.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[b.f44175i.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[b.f44176j.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f44158a = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G l0(StandbyPassFacilitySelectFragment standbyPassFacilitySelectFragment, boolean z10) {
        if (z10) {
            O1.d.a(standbyPassFacilitySelectFragment).L(R$id.action_standbyPassFacilitySelectFragment_to_refactoredStandbyPassTimeSelectFragment);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G m0(StandbyPassFacilitySelectFragment standbyPassFacilitySelectFragment, boolean z10) {
        List<String> listK;
        if (!z10) {
            return G.f62060a;
        }
        List<FastPassTicket> listE = standbyPassFacilitySelectFragment.i0().K0().e();
        if (listE == null) {
            listE = C4423q.k();
        }
        p283v8.d dVarC = standbyPassFacilitySelectFragment.C();
        V3 v3G0 = standbyPassFacilitySelectFragment.g0();
        e0 e0Var = e0.STANDBY_PASS_ATTRACTION_REQUEST;
        p283v8.d.c(dVarC, new ActionCreate[]{v3G0.W(e0Var)}, null, null, 6, null);
        if (listE.isEmpty()) {
            String strE = standbyPassFacilitySelectFragment.i0().d().e();
            if (strE == null) {
                strE = "";
            }
            String str = strE;
            List<FastPassTicket> listE2 = standbyPassFacilitySelectFragment.i0().b().e();
            if (listE2 != null) {
                listK = new ArrayList<>(C4423q.v(listE2, 10));
                Iterator<T> it = listE2.iterator();
                while (it.hasNext()) {
                    listK.add(((FastPassTicket) it.next()).getTicket().Fn());
                }
            } else {
                listK = C4423q.k();
            }
            List<String> list = listK;
            v vVarE = standbyPassFacilitySelectFragment.i0().e().e();
            StandbyPassAttraction standbyPassAttraction = vVarE instanceof StandbyPassAttraction ? (StandbyPassAttraction) vVarE : null;
            if (standbyPassAttraction != null) {
                p283v8.d dVarC2 = standbyPassFacilitySelectFragment.C();
                V3 v3G1 = standbyPassFacilitySelectFragment.g0();
                String offerId = standbyPassAttraction.getOfferId();
                Date startAt = standbyPassAttraction.getStartAt();
                Context contextRequireContext = standbyPassFacilitySelectFragment.requireContext();
                C4448t.e(contextRequireContext, "requireContext(...)");
                dVarC2.b(new ActionCreate[]{v3G1.P(offerId, str, C5737p.g(startAt, contextRequireContext), list, standbyPassAttraction.L4().a4())}, p283v8.v.FULL_SCREEN, "TAG_DISPATCH_CONTENT_OFFER");
            }
        } else {
            b bVarE = standbyPassFacilitySelectFragment.i0().c().e();
            int i10 = bVarE == null ? -1 : a.f44158a[bVarE.ordinal()];
            if (i10 == 1) {
                p283v8.d.c(standbyPassFacilitySelectFragment.C(), new ActionCreate[]{standbyPassFacilitySelectFragment.g0().W(e0Var)}, null, null, 6, null);
            } else if (i10 == 2 || i10 == 3 || i10 == 4) {
                p283v8.d.c(standbyPassFacilitySelectFragment.C(), new ActionCreate[]{standbyPassFacilitySelectFragment.g0().W(e0.STAND_BY_PASS_REQUEST)}, null, null, 6, null);
            }
            O1.d.a(standbyPassFacilitySelectFragment).L(R$id.action_standbyPassFacilitySelectFragment_to_standbyPassTicketConfirmFragment);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G n0(StandbyPassFacilitySelectFragment standbyPassFacilitySelectFragment, N8.c facilityInfo) {
        C4448t.f(facilityInfo, "facilityInfo");
        if (facilityInfo instanceof StandbyPassAttraction) {
            List<FastPassTicket> listE = standbyPassFacilitySelectFragment.i0().b().e();
            if (listE == null) {
                listE = C4423q.k();
            }
            p283v8.d.c(standbyPassFacilitySelectFragment.C(), new ActionCreate[]{standbyPassFacilitySelectFragment.g0().U((v) facilityInfo), standbyPassFacilitySelectFragment.g0().K(listE, ((StandbyPassAttraction) facilityInfo).a())}, null, null, 6, null);
        } else {
            if (facilityInfo instanceof StandbyPassShop) {
                p283v8.d dVarC = standbyPassFacilitySelectFragment.C();
                ActionCreate actionCreateU = standbyPassFacilitySelectFragment.g0().U((v) facilityInfo);
                V3 v3G0 = standbyPassFacilitySelectFragment.g0();
                String strA4 = ((StandbyPassShop) facilityInfo).getFacility().a4();
                List<FastPassTicket> listE2 = standbyPassFacilitySelectFragment.i0().b().e();
                p283v8.d.c(dVarC, new ActionCreate[]{actionCreateU, v3G0.S(strA4, listE2 != null ? listE2.size() : 0, null, b.INSTANCE.a(b.f44175i))}, null, null, 6, null);
            } else if (facilityInfo instanceof StandbyPassRestaurant) {
                p283v8.d dVarC2 = standbyPassFacilitySelectFragment.C();
                ActionCreate actionCreateU2 = standbyPassFacilitySelectFragment.g0().U((v) facilityInfo);
                V3 v3G1 = standbyPassFacilitySelectFragment.g0();
                String strA5 = ((StandbyPassRestaurant) facilityInfo).getFacility().a4();
                List<FastPassTicket> listE3 = standbyPassFacilitySelectFragment.i0().b().e();
                p283v8.d.c(dVarC2, new ActionCreate[]{actionCreateU2, v3G1.S(strA5, listE3 != null ? listE3.size() : 0, null, b.INSTANCE.a(b.f44176j))}, null, null, 6, null);
            }
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G o0(StandbyPassFacilitySelectFragment standbyPassFacilitySelectFragment, N8.c facilityInfo) {
        C4448t.f(facilityInfo, "facilityInfo");
        if ((facilityInfo instanceof v ? (v) facilityInfo : null) != null) {
            p283v8.d.c(standbyPassFacilitySelectFragment.C(), new ActionCreate[]{standbyPassFacilitySelectFragment.g0().U((v) facilityInfo)}, null, null, 6, null);
            O1.d.a(standbyPassFacilitySelectFragment).L(R$id.action_standbyPassFacilitySelectFragment_to_standbyPassFacilityDetailFragment);
        }
        return G.f62060a;
    }

    @Override // N8.k
    public p283v8.d C() {
        p283v8.d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C4448t.w("dispatcher");
        return null;
    }

    @Override // N8.k
    /* JADX INFO: renamed from: D, reason: from getter */
    public int getEmptyViewResId() {
        return this.emptyViewResId;
    }

    @Override // N8.k
    public Map<Integer, List<N8.c>> E(List<? extends N8.c> facilityList) {
        List<String> listK;
        C4448t.f(facilityList, "facilityList");
        List<FastPassTicket> listE = i0().b().e();
        if (listE != null) {
            listK = new ArrayList<>();
            Iterator<T> it = listE.iterator();
            while (it.hasNext()) {
                TicketInfoV7 ticketInfoV7Hn = ((FastPassTicket) it.next()).getTicket().Hn();
                String strZh = ticketInfoV7Hn != null ? ticketInfoV7Hn.zh() : null;
                if (strZh != null) {
                    listK.add(strZh);
                }
            }
        } else {
            listK = C4423q.k();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : facilityList) {
            N8.c cVar = (N8.c) obj;
            int i10 = 1000;
            if ((!(cVar instanceof StandbyPassAttraction) || !((StandbyPassAttraction) cVar).getAvailable()) && ((!(cVar instanceof StandbyPassShop) && !(cVar instanceof StandbyPassRestaurant)) || !cVar.K4(listK))) {
                boolean z10 = cVar instanceof UnavailableStandbyPassAttraction;
                i10 = 2000;
            }
            Integer numValueOf = Integer.valueOf(i10);
            Object arrayList = linkedHashMap.get(numValueOf);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(numValueOf, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        return linkedHashMap;
    }

    @Override // N8.k
    public l<N8.c, G> F() {
        return this.onClickAction;
    }

    @Override // N8.k
    public l<N8.c, G> G() {
        return this.onClickFacility;
    }

    @Override // N8.k
    public boolean J(A8.b coroutineActionError) {
        C4448t.f(coroutineActionError, "coroutineActionError");
        if (!C5742s.d1(coroutineActionError.getError())) {
            if (!C5742s.b1(coroutineActionError.getError()) && !C5742s.i1(coroutineActionError.getError())) {
                return C5742s.h1(coroutineActionError.getError());
            }
            Q(EnumC3285a.TAG_DISPATCH_CONTENT_RESELECT);
            return true;
        }
        Throwable error = coroutineActionError.getError();
        Context contextRequireContext = requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        String strH = C5742s.h(error, contextRequireContext, false, null, 6, null);
        Context contextRequireContext2 = requireContext();
        C4448t.e(contextRequireContext2, "requireContext(...)");
        M.H(contextRequireContext2, null, strH, null, 8, null);
        return true;
    }

    @Override // N8.k
    public void Q(EnumC3285a errorTag) {
        List<String> listK;
        C4448t.f(errorTag, "errorTag");
        b bVarE = i0().c().e();
        if (bVarE != null) {
            int i10 = a.f44158a[bVarE.ordinal()];
            if (i10 == 1) {
                p283v8.d dVarC = C();
                V3 v3G0 = g0();
                N nE = i0().j().e();
                if (nE == null) {
                    nE = N.TDL;
                }
                List<FastPassTicket> listE = i0().b().e();
                if (listE == null) {
                    listE = C4423q.k();
                }
                dVarC.b(new ActionCreate[]{v3G0.Q(nE, listE)}, p283v8.v.FULL_SCREEN, errorTag.name());
                return;
            }
            if (i10 == 3 || i10 == 4) {
                p283v8.d dVarC2 = C();
                V3 v3G1 = g0();
                N nE2 = i0().j().e();
                if (nE2 == null) {
                    nE2 = N.TDL;
                }
                EnumC1451l enumC1451lA = b.INSTANCE.a(bVarE);
                List<FastPassTicket> listE2 = i0().b().e();
                if (listE2 != null) {
                    listK = new ArrayList<>(C4423q.v(listE2, 10));
                    Iterator<T> it = listE2.iterator();
                    while (it.hasNext()) {
                        listK.add(((FastPassTicket) it.next()).getTicket().Fn());
                    }
                } else {
                    listK = C4423q.k();
                }
                dVarC2.b(new ActionCreate[]{v3G1.R(nE2, enumC1451lA, listK)}, p283v8.v.FULL_SCREEN, errorTag.name());
            }
        }
    }

    public void f0(Context context, b bVar) {
        d.a.a(this, context, bVar);
    }

    public final V3 g0() {
        V3 v10 = this.actionCreator;
        if (v10 != null) {
            return v10;
        }
        C4448t.w("actionCreator");
        return null;
    }

    public final U h0() {
        U u10 = this.gaTracker;
        if (u10 != null) {
            return u10;
        }
        C4448t.w("gaTracker");
        return null;
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.d
    public EnumC4875b i() {
        return EnumC4875b.STANDBY_PASS_SELECT_FACILITY;
    }

    public final RefactoredFastPassScreenStore i0() {
        RefactoredFastPassScreenStore refactoredFastPassScreenStore = this.sharedStore;
        if (refactoredFastPassScreenStore != null) {
            return refactoredFastPassScreenStore;
        }
        C4448t.w("sharedStore");
        return null;
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.d
    public EnumC4875b j() {
        return EnumC4875b.STANDBY_PASS_SELECT_FACILITY;
    }

    @Override // N8.k, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        LiveData<Boolean> liveDataY = A0.y(i0().n());
        InterfaceC2340m viewLifecycleOwner = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        A0.z(liveDataY, viewLifecycleOwner, new l() { // from class: d9.V
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return StandbyPassFacilitySelectFragment.l0(this.f32881a, ((Boolean) obj).booleanValue());
            }
        });
        LiveData<Boolean> liveDataY2 = A0.y(i0().K0());
        InterfaceC2340m viewLifecycleOwner2 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        A0.z(liveDataY2, viewLifecycleOwner2, new l() { // from class: d9.W
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return StandbyPassFacilitySelectFragment.m0(this.f32882a, ((Boolean) obj).booleanValue());
            }
        });
    }

    @Override // N8.k, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        C4448t.f(view, "view");
        super.onViewCreated(view, savedInstanceState);
        U.x1(h0(), "StandbyPass_ExperienceSelect", null, 2, null);
        Context contextRequireContext = requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        f0(contextRequireContext, i0().c().e());
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.d
    public EnumC4875b q() {
        return EnumC4875b.STANDBY_PASS_ATTRACTION_SELECT_FACILITY;
    }
}
