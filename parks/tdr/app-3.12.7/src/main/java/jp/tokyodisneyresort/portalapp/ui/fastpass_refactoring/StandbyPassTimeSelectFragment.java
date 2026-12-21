package jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring;

import K8.C0989u;
import K8.Z;
import Ka.l;
import P8.ContentTimeAvailableEntry;
import P8.ContentTimeRangeEntry;
import P8.s;
import R7.FastPassTicket;
import R7.StandbyPassOffer;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.ActivityC2321u;
import androidx.fragment.app.FragmentManager;
import androidx.p013lifecycle.InterfaceC2340m;
import androidx.p013lifecycle.LiveData;
import java.util.Date;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore;
import jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.StandbyPassTimeSelectFragment;
import jp.tokyodisneyresort.portalapp.utils.M;
import p050d9.e0;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p243s7.C4877d;
import p243s7.EnumC4875b;
import p243s7.U;
import p283v8.ActionCreate;
import p283v8.v;
import p296w8.V3;
import p311xa.A0;
import p311xa.C5742s;
import p311xa.H;
import p337za.G;

/* JADX INFO: compiled from: StandbyPassTimeSelectFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\"\u0010 \u001a\u00020\u00198\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010(\u001a\u00020!8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\"\u00100\u001a\u00020)8\u0016@\u0016X\u0097.¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\"\u00108\u001a\u0002018\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R \u0010>\u001a\b\u0012\u0004\u0012\u00020\u0006098\u0016X\u0096\u0004¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R \u0010A\u001a\b\u0012\u0004\u0012\u00020\u0006098\u0016X\u0096\u0004¢\u0006\f\n\u0004\b?\u0010;\u001a\u0004\b@\u0010=¨\u0006B"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/StandbyPassTimeSelectFragment;", "LP8/s;", "<init>", "()V", "", "errorTag", "Lza/G;", "D0", "(Ljava/lang/String;)V", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Ljava/util/Date;", "targetDate", "Lv8/b;", "L", "(Ljava/util/Date;)Lv8/b;", "LA8/b;", "actionError", "", "Z", "(LA8/b;)Z", "Lw8/V3;", "k", "Lw8/V3;", "A0", "()Lw8/V3;", "setActivityActionCreator", "(Lw8/V3;)V", "activityActionCreator", "Ljp/tokyodisneyresort/portalapp/flux/stores/RefactoredFastPassScreenStore;", "l", "Ljp/tokyodisneyresort/portalapp/flux/stores/RefactoredFastPassScreenStore;", "B0", "()Ljp/tokyodisneyresort/portalapp/flux/stores/RefactoredFastPassScreenStore;", "setActivityStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/RefactoredFastPassScreenStore;)V", "activityStore", "Lv8/d;", "m", "Lv8/d;", "Q", "()Lv8/d;", "setDispatcher", "(Lv8/d;)V", "dispatcher", "Ls7/U;", "n", "Ls7/U;", "C0", "()Ls7/U;", "setGaTracker", "(Ls7/U;)V", "gaTracker", "Lkotlin/Function0;", "o", "LKa/a;", "T", "()LKa/a;", "onNextStepClick", "p", "R", "onBack", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class StandbyPassTimeSelectFragment extends s {

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public V3 activityActionCreator;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public RefactoredFastPassScreenStore activityStore;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public p283v8.d dispatcher;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public U gaTracker;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final Ka.a<G> onNextStepClick = new Ka.a() { // from class: d9.r0
        @Override // Ka.a
        public final Object invoke() {
            return StandbyPassTimeSelectFragment.H0(this.f32939a);
        }
    };

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final Ka.a<G> onBack = new Ka.a() { // from class: d9.s0
        @Override // Ka.a
        public final Object invoke() {
            return StandbyPassTimeSelectFragment.G0(this.f32941a);
        }
    };

    private final void D0(String errorTag) {
        ContentTimeAvailableEntry contentTimeAvailableEntryE = W().H().e();
        if (!C4448t.a(errorTag, "tag_dispatch_request_content_time_and_offer_for_time_entry")) {
            p283v8.d.c(Q(), new ActionCreate[]{A0().L(), A0().e()}, null, null, 6, null);
        } else if (contentTimeAvailableEntryE != null) {
            contentTimeAvailableEntryE.c(false);
            Y().F(contentTimeAvailableEntryE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G E0(StandbyPassTimeSelectFragment standbyPassTimeSelectFragment, String it) {
        C4448t.f(it, "it");
        standbyPassTimeSelectFragment.R().invoke();
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G F0(A8.b bVar, StandbyPassTimeSelectFragment standbyPassTimeSelectFragment, String it) {
        ActionCreate actionCreateM;
        C4448t.f(it, "it");
        if (!C4448t.a(bVar.getErrorTag(), "tag_dispatch_request_content_time_and_offer_for_time_entry") && (actionCreateM = s.M(standbyPassTimeSelectFragment, null, 1, null)) != null) {
            p283v8.d.c(standbyPassTimeSelectFragment.Q(), new ActionCreate[]{actionCreateM}, v.FULL_SCREEN, null, 4, null);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G G0(StandbyPassTimeSelectFragment standbyPassTimeSelectFragment) {
        String strE = standbyPassTimeSelectFragment.B0().d().e();
        if (strE != null) {
            p283v8.d.c(standbyPassTimeSelectFragment.Q(), new ActionCreate[]{standbyPassTimeSelectFragment.A0().I(strE, standbyPassTimeSelectFragment.B0().c().e())}, null, null, 6, null);
        }
        p283v8.d.c(standbyPassTimeSelectFragment.Q(), new ActionCreate[]{standbyPassTimeSelectFragment.A0().L()}, null, null, 6, null);
        O1.d.a(standbyPassTimeSelectFragment).R();
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G H0(StandbyPassTimeSelectFragment standbyPassTimeSelectFragment) {
        M7.a facility;
        R7.v vVarE = standbyPassTimeSelectFragment.B0().e().e();
        String strA4 = (vVarE == null || (facility = vVarE.getFacility()) == null) ? null : facility.a4();
        List<FastPassTicket> listE = standbyPassTimeSelectFragment.B0().b().e();
        ContentTimeRangeEntry contentTimeRangeEntryE = standbyPassTimeSelectFragment.W().I().e();
        b bVarE = standbyPassTimeSelectFragment.B0().c().e();
        if (strA4 != null && listE != null && contentTimeRangeEntryE != null && bVarE != null) {
            p283v8.d.c(standbyPassTimeSelectFragment.Q(), new ActionCreate[]{standbyPassTimeSelectFragment.A0().T(strA4, listE, contentTimeRangeEntryE.getStartDate(), contentTimeRangeEntryE.getEndDate(), null, b.INSTANCE.a(bVarE))}, null, null, 6, null);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G I0(final StandbyPassTimeSelectFragment standbyPassTimeSelectFragment, boolean z10) {
        String caution;
        FragmentManager supportFragmentManager;
        List<FastPassTicket> listE = standbyPassTimeSelectFragment.B0().K0().e();
        if (listE == null) {
            listE = C4423q.k();
        }
        if (listE.isEmpty()) {
            final StandbyPassOffer standbyPassOfferE = standbyPassTimeSelectFragment.B0().Q0().e();
            C0989u.Companion companion = C0989u.INSTANCE;
            C0989u.b bVar = C0989u.b.STANDBY_PASS_SHOP_RESTAURANT;
            N8.c cVarE = standbyPassTimeSelectFragment.V().e().e();
            if (cVarE == null || (caution = cVarE.getCaution()) == null) {
                caution = "";
            }
            C0989u c0989uA = companion.a(bVar, caution);
            c0989uA.W(new Ka.a() { // from class: d9.t0
                @Override // Ka.a
                public final Object invoke() {
                    return StandbyPassTimeSelectFragment.J0(standbyPassOfferE, standbyPassTimeSelectFragment);
                }
            });
            c0989uA.Y(new Ka.a() { // from class: d9.u0
                @Override // Ka.a
                public final Object invoke() {
                    return StandbyPassTimeSelectFragment.K0(this.f32946a);
                }
            });
            ActivityC2321u activity = standbyPassTimeSelectFragment.getActivity();
            if (activity != null && (supportFragmentManager = activity.getSupportFragmentManager()) != null) {
                c0989uA.L(supportFragmentManager, "OlcBlurDialogFragment");
            }
        } else {
            p283v8.d.c(standbyPassTimeSelectFragment.Q(), new ActionCreate[]{standbyPassTimeSelectFragment.A0().W(e0.STAND_BY_PASS_REQUEST)}, null, null, 6, null);
            O1.d.a(standbyPassTimeSelectFragment).L(R$id.action_refactoredStandbyPassTimeSelectFragment_to_refactoredStandbyPassTicketReSelectFragment);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G J0(StandbyPassOffer standbyPassOffer, StandbyPassTimeSelectFragment standbyPassTimeSelectFragment) {
        if (standbyPassOffer != null) {
            p283v8.d.c(standbyPassTimeSelectFragment.Q(), new ActionCreate[]{standbyPassTimeSelectFragment.A0().J(standbyPassOffer.getStartAt(), standbyPassOffer.getEndAt()), standbyPassTimeSelectFragment.A0().V(true)}, null, null, 6, null);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G K0(StandbyPassTimeSelectFragment standbyPassTimeSelectFragment) {
        String strE = standbyPassTimeSelectFragment.B0().d().e();
        if (strE != null) {
            p283v8.d.c(standbyPassTimeSelectFragment.Q(), new ActionCreate[]{standbyPassTimeSelectFragment.A0().I(strE, standbyPassTimeSelectFragment.B0().c().e())}, null, null, 6, null);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G L0(StandbyPassTimeSelectFragment standbyPassTimeSelectFragment) {
        standbyPassTimeSelectFragment.R().invoke();
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G N0(StandbyPassTimeSelectFragment standbyPassTimeSelectFragment, boolean z10) {
        List<String> listK;
        if (!z10) {
            return G.f62060a;
        }
        List<FastPassTicket> listE = standbyPassTimeSelectFragment.B0().b().e();
        if (listE == null) {
            listE = C4423q.k();
        }
        StandbyPassOffer standbyPassOfferE = standbyPassTimeSelectFragment.B0().Q0().e();
        if (standbyPassOfferE == null || (listK = standbyPassOfferE.a()) == null) {
            listK = C4423q.k();
        }
        p283v8.d.c(standbyPassTimeSelectFragment.Q(), new ActionCreate[]{standbyPassTimeSelectFragment.A0().K(listE, listK)}, null, null, 6, null);
        return G.f62060a;
    }

    public final V3 A0() {
        V3 v10 = this.activityActionCreator;
        if (v10 != null) {
            return v10;
        }
        C4448t.w("activityActionCreator");
        return null;
    }

    public final RefactoredFastPassScreenStore B0() {
        RefactoredFastPassScreenStore refactoredFastPassScreenStore = this.activityStore;
        if (refactoredFastPassScreenStore != null) {
            return refactoredFastPassScreenStore;
        }
        C4448t.w("activityStore");
        return null;
    }

    public final U C0() {
        U u10 = this.gaTracker;
        if (u10 != null) {
            return u10;
        }
        C4448t.w("gaTracker");
        return null;
    }

    @Override // P8.s
    public ActionCreate L(Date targetDate) {
        M7.a facility;
        R7.v vVarE = B0().e().e();
        String strA4 = (vVarE == null || (facility = vVarE.getFacility()) == null) ? null : facility.a4();
        List<FastPassTicket> listE = B0().b().e();
        b bVarE = B0().c().e();
        if (strA4 == null || listE == null || bVarE == null) {
            return null;
        }
        return A0().S(strA4, listE.size(), targetDate, b.INSTANCE.a(bVarE));
    }

    @Override // P8.s
    public p283v8.d Q() {
        p283v8.d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C4448t.w("dispatcher");
        return null;
    }

    @Override // P8.s
    public Ka.a<G> R() {
        return this.onBack;
    }

    @Override // P8.s
    public Ka.a<G> T() {
        return this.onNextStepClick;
    }

    @Override // P8.s
    public boolean Z(final A8.b actionError) {
        C4448t.f(actionError, "actionError");
        if (C5742s.h1(actionError.getError())) {
            Throwable error = actionError.getError();
            Context contextRequireContext = requireContext();
            C4448t.e(contextRequireContext, "requireContext(...)");
            String strH = C5742s.h(error, contextRequireContext, false, null, 6, null);
            String string = getString(R$string.label_standby_pass_reselect_facility);
            C4448t.e(string, "getString(...)");
            H(strH, string, Z.b.SECONDARY, new l() { // from class: d9.v0
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return StandbyPassTimeSelectFragment.E0(this.f32949a, (String) obj);
                }
            });
            return true;
        }
        if (!C5742s.i1(actionError.getError())) {
            if (!C5742s.f1(actionError.getError()) && !C5742s.g1(actionError.getError())) {
                return false;
            }
            Throwable error2 = actionError.getError();
            Context contextRequireContext2 = requireContext();
            C4448t.e(contextRequireContext2, "requireContext(...)");
            M.S(C5742s.h(error2, contextRequireContext2, false, null, 6, null));
            return true;
        }
        D0(actionError.getErrorTag());
        Throwable error3 = actionError.getError();
        Context contextRequireContext3 = requireContext();
        C4448t.e(contextRequireContext3, "requireContext(...)");
        String strH2 = C5742s.h(error3, contextRequireContext3, false, null, 6, null);
        String string2 = getString(R$string.label_standby_pass_reselect_time);
        C4448t.e(string2, "getString(...)");
        H(strH2, string2, Z.b.SECONDARY, new l() { // from class: d9.w0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return StandbyPassTimeSelectFragment.F0(actionError, this, (String) obj);
            }
        });
        return true;
    }

    @Override // P8.s, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        C4448t.f(view, "view");
        super.onViewCreated(view, savedInstanceState);
        H.a(this, new Ka.a() { // from class: d9.o0
            @Override // Ka.a
            public final Object invoke() {
                return StandbyPassTimeSelectFragment.L0(this.f32933a);
            }
        });
        O().f52160x.setTitle(getString(R$string.label_standby_pass_time_title));
        LiveData<Boolean> liveDataY = A0.y(B0().Q0());
        InterfaceC2340m viewLifecycleOwner = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        A0.z(liveDataY, viewLifecycleOwner, new l() { // from class: d9.p0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return StandbyPassTimeSelectFragment.N0(this.f32935a, ((Boolean) obj).booleanValue());
            }
        });
        LiveData<Boolean> liveDataY2 = A0.y(B0().K0());
        InterfaceC2340m viewLifecycleOwner2 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        A0.z(liveDataY2, viewLifecycleOwner2, new l() { // from class: d9.q0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return StandbyPassTimeSelectFragment.I0(this.f32937a, ((Boolean) obj).booleanValue());
            }
        });
        U.x1(C0(), "StandbyPass_TimeSelect", null, 2, null);
        C4877d c4877d = C4877d.f51552a;
        Context contextRequireContext = requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        c4877d.k(contextRequireContext, EnumC4875b.STANDBY_PASS_SELECT_TIME);
    }
}
