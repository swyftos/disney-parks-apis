package jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring;

import Ka.l;
import M8.e;
import N8.c;
import R7.FastPassTicket;
import R7.StandbyPassAttraction;
import R7.StandbyPassRestaurant;
import R7.StandbyPassShop;
import android.content.Context;
import android.os.Bundle;
import androidx.p013lifecycle.InterfaceC2340m;
import androidx.p013lifecycle.LiveData;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore;
import jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.StandbyPassFacilityDetailFragment;
import p050d9.e0;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p243s7.EnumC4875b;
import p243s7.U;
import p283v8.ActionCreate;
import p283v8.v;
import p296w8.V3;
import p311xa.A0;
import p311xa.C5737p;
import p337za.G;

/* JADX INFO: compiled from: StandbyPassFacilityDetailFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\"\u0010\u0016\u001a\u00020\u000f8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\"\u0010\u001e\u001a\u00020\u00178\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010&\u001a\u00020\u001f8\u0016@\u0016X\u0097.¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\"\u0010.\u001a\u00020'8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R.\u00107\u001a\u000e\u0012\u0004\u0012\u000200\u0012\u0004\u0012\u00020\f0/8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R.\u0010<\u001a\u000e\u0012\u0004\u0012\u000200\u0012\u0004\u0012\u0002080/8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b9\u00102\u001a\u0004\b:\u00104\"\u0004\b;\u00106R\u0014\u0010@\u001a\u00020=8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b>\u0010?R\u0014\u0010A\u001a\u00020=8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b(\u0010?R\u0014\u0010B\u001a\u00020=8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b1\u0010?¨\u0006C"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/StandbyPassFacilityDetailFragment;", "LM8/e;", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/d;", "<init>", "()V", "LA8/b;", "coroutineActionError", "", "H", "(LA8/b;)Z", "Landroid/os/Bundle;", "savedInstanceState", "Lza/G;", "onActivityCreated", "(Landroid/os/Bundle;)V", "Lw8/V3;", "f", "Lw8/V3;", "V", "()Lw8/V3;", "setActionCreator", "(Lw8/V3;)V", "actionCreator", "Ljp/tokyodisneyresort/portalapp/flux/stores/RefactoredFastPassScreenStore;", "g", "Ljp/tokyodisneyresort/portalapp/flux/stores/RefactoredFastPassScreenStore;", "Z", "()Ljp/tokyodisneyresort/portalapp/flux/stores/RefactoredFastPassScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/RefactoredFastPassScreenStore;)V", "sharedStore", "Lv8/d;", "h", "Lv8/d;", "A", "()Lv8/d;", "setDispatcher", "(Lv8/d;)V", "dispatcher", "Ls7/U;", "i", "Ls7/U;", "W", "()Ls7/U;", "setGaTracker", "(Ls7/U;)V", "gaTracker", "Lkotlin/Function1;", "LN8/c;", "j", "LKa/l;", "F", "()LKa/l;", "setOnNextStepClick", "(LKa/l;)V", "onNextStepClick", "", "k", "D", "setGetNextStepLabel", "getNextStepLabel", "Ls7/b;", "q", "()Ls7/b;", "attractionScreenName", "shopScreenName", "restaurantScreenName", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class StandbyPassFacilityDetailFragment extends e implements d {

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public V3 actionCreator;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public RefactoredFastPassScreenStore sharedStore;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public p283v8.d dispatcher;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public U gaTracker;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private l<? super N8.c, G> onNextStepClick = new l() { // from class: d9.Q
        @Override // Ka.l
        public final Object invoke(Object obj) {
            return StandbyPassFacilityDetailFragment.c0(this.f32878a, (c) obj);
        }
    };

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private l<? super N8.c, String> getNextStepLabel = new l() { // from class: d9.S
        @Override // Ka.l
        public final Object invoke(Object obj) {
            return StandbyPassFacilityDetailFragment.Y(this.f32879a, (c) obj);
        }
    };

    /* JADX INFO: compiled from: StandbyPassFacilityDetailFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f44150a;

        static {
            int[] iArr = new int[b.values().length];
            try {
                iArr[b.f44173g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[b.f44175i.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[b.f44176j.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f44150a = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String Y(StandbyPassFacilityDetailFragment standbyPassFacilityDetailFragment, N8.c cVar) {
        C4448t.f(cVar, "<unused var>");
        return standbyPassFacilityDetailFragment.getString(R$string.label_next_step);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G b0(StandbyPassFacilityDetailFragment standbyPassFacilityDetailFragment, boolean z10) {
        List<String> listK;
        if (!z10) {
            return G.f62060a;
        }
        List<FastPassTicket> listE = standbyPassFacilityDetailFragment.Z().K0().e();
        if (listE == null) {
            listE = C4423q.k();
        }
        if (listE.isEmpty()) {
            String strE = standbyPassFacilityDetailFragment.Z().d().e();
            if (strE == null) {
                strE = "";
            }
            String str = strE;
            N8.c cVarE = standbyPassFacilityDetailFragment.G().e().e();
            List<FastPassTicket> listE2 = standbyPassFacilityDetailFragment.Z().b().e();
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
            StandbyPassAttraction standbyPassAttraction = cVarE instanceof StandbyPassAttraction ? (StandbyPassAttraction) cVarE : null;
            if (standbyPassAttraction != null) {
                p283v8.d dVarA = standbyPassFacilityDetailFragment.A();
                V3 v3V = standbyPassFacilityDetailFragment.V();
                String offerId = standbyPassAttraction.getOfferId();
                Date startAt = standbyPassAttraction.getStartAt();
                Context contextRequireContext = standbyPassFacilityDetailFragment.requireContext();
                C4448t.e(contextRequireContext, "requireContext(...)");
                dVarA.b(new ActionCreate[]{v3V.P(offerId, str, C5737p.g(startAt, contextRequireContext), list, standbyPassAttraction.L4().a4())}, v.FULL_SCREEN, "TAG_DISPATCH_CONTENT_OFFER");
            }
        } else {
            b bVarE = standbyPassFacilityDetailFragment.Z().c().e();
            int i10 = bVarE == null ? -1 : a.f44150a[bVarE.ordinal()];
            if (i10 == 1) {
                p283v8.d.c(standbyPassFacilityDetailFragment.A(), new ActionCreate[]{standbyPassFacilityDetailFragment.V().W(e0.STANDBY_PASS_ATTRACTION_REQUEST)}, null, null, 6, null);
            } else if (i10 == 2 || i10 == 3) {
                p283v8.d.c(standbyPassFacilityDetailFragment.A(), new ActionCreate[]{standbyPassFacilityDetailFragment.V().W(e0.STAND_BY_PASS_REQUEST)}, null, null, 6, null);
            }
            O1.d.a(standbyPassFacilityDetailFragment).L(R$id.action_standbyPassFacilityDetailFragment_to_standbyPassTicketConfirmFragment);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G c0(StandbyPassFacilityDetailFragment standbyPassFacilityDetailFragment, N8.c it) {
        M7.a facility;
        C4448t.f(it, "it");
        if (it instanceof StandbyPassAttraction) {
            List<FastPassTicket> listE = standbyPassFacilityDetailFragment.Z().b().e();
            if (listE == null) {
                listE = C4423q.k();
            }
            List<String> listE2 = standbyPassFacilityDetailFragment.Z().J0().e();
            if (listE2 == null) {
                listE2 = C4423q.k();
            }
            p283v8.d.c(standbyPassFacilityDetailFragment.A(), new ActionCreate[]{standbyPassFacilityDetailFragment.V().K(listE, listE2)}, null, null, 6, null);
        } else if ((it instanceof StandbyPassShop) || (it instanceof StandbyPassRestaurant)) {
            R7.v vVarE = standbyPassFacilityDetailFragment.Z().e().e();
            String strA4 = (vVarE == null || (facility = vVarE.getFacility()) == null) ? null : facility.a4();
            List<FastPassTicket> listE3 = standbyPassFacilityDetailFragment.Z().b().e();
            if (listE3 == null) {
                listE3 = C4423q.k();
            }
            b bVarE = standbyPassFacilityDetailFragment.Z().c().e();
            if (strA4 != null && !listE3.isEmpty() && bVarE != null) {
                p283v8.d.c(standbyPassFacilityDetailFragment.A(), new ActionCreate[]{standbyPassFacilityDetailFragment.V().S(strA4, listE3.size(), null, b.INSTANCE.a(bVarE))}, null, null, 6, null);
                O1.d.a(standbyPassFacilityDetailFragment).L(R$id.action_standbyPassFacilityDetailFragment_to_refactoredStandbyPassTimeSelectFragment);
            }
        }
        return G.f62060a;
    }

    @Override // M8.e
    public p283v8.d A() {
        p283v8.d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C4448t.w("dispatcher");
        return null;
    }

    @Override // M8.e
    public l<N8.c, String> D() {
        return this.getNextStepLabel;
    }

    @Override // M8.e
    public l<N8.c, G> F() {
        return this.onNextStepClick;
    }

    @Override // M8.e
    public boolean H(A8.b coroutineActionError) {
        C4448t.f(coroutineActionError, "coroutineActionError");
        return false;
    }

    public void T(Context context, b bVar) {
        d.a.a(this, context, bVar);
    }

    public final V3 V() {
        V3 v10 = this.actionCreator;
        if (v10 != null) {
            return v10;
        }
        C4448t.w("actionCreator");
        return null;
    }

    public final U W() {
        U u10 = this.gaTracker;
        if (u10 != null) {
            return u10;
        }
        C4448t.w("gaTracker");
        return null;
    }

    public final RefactoredFastPassScreenStore Z() {
        RefactoredFastPassScreenStore refactoredFastPassScreenStore = this.sharedStore;
        if (refactoredFastPassScreenStore != null) {
            return refactoredFastPassScreenStore;
        }
        C4448t.w("sharedStore");
        return null;
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.d
    public EnumC4875b i() {
        return EnumC4875b.BUY_DETAIL_FACILITY;
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.d
    public EnumC4875b j() {
        return EnumC4875b.EAT_DETAIL_FACILITY;
    }

    @Override // M8.e, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        String strG4;
        super.onActivityCreated(savedInstanceState);
        LiveData<Boolean> liveDataY = A0.y(Z().K0());
        InterfaceC2340m viewLifecycleOwner = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        A0.z(liveDataY, viewLifecycleOwner, new l() { // from class: d9.T
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return StandbyPassFacilityDetailFragment.b0(this.f32880a, ((Boolean) obj).booleanValue());
            }
        });
        U uW = W();
        N8.c cVarE = G().e().e();
        if (cVarE == null || (strG4 = cVarE.G4()) == null) {
            strG4 = "";
        }
        uW.Y("Facility_Detail_Attraction_", strG4);
        Context contextRequireContext = requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        T(contextRequireContext, Z().c().e());
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.d
    public EnumC4875b q() {
        return EnumC4875b.PLAY_DETAIL_ATTRACTION;
    }
}
