package jp.tokyodisneyresort.portalapp.ui.premieraccess;

import K8.C0989u;
import K8.Z;
import Ka.l;
import M8.e;
import N8.c;
import X8.ShowDialogEvent;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.ActivityC2321u;
import androidx.p013lifecycle.InterfaceC2340m;
import androidx.p013lifecycle.LiveData;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.flux.stores.PremierAccessScreenStore;
import jp.tokyodisneyresort.portalapp.ui.premieraccess.PremierAccessFacilityDetailFragment;
import jp.tokyodisneyresort.portalapp.utils.M;
import kotlin.C1653a;
import kotlin.m;
import p088g8.PremierAccessEntertainment;
import p088g8.PremierAccessTicket;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p243s7.C4877d;
import p243s7.EnumC4875b;
import p283v8.ActionCreate;
import p283v8.v;
import p296w8.O3;
import p311xa.A0;
import p311xa.C5742s;
import p337za.G;

/* JADX INFO: compiled from: PremierAccessFacilityDetailFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rR\"\u0010\u0015\u001a\u00020\u000e8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\u001d\u001a\u00020\u00168\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR(\u0010&\u001a\u00020\u001e8\u0016@\u0016X\u0097.¢\u0006\u0018\n\u0004\b\u001f\u0010 \u0012\u0004\b%\u0010\u0003\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R.\u0010/\u001a\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020\u000b0'8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R.\u00104\u001a\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u0002000'8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b1\u0010*\u001a\u0004\b2\u0010,\"\u0004\b3\u0010.¨\u00065"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/premieraccess/PremierAccessFacilityDetailFragment;", "LM8/e;", "<init>", "()V", "LA8/b;", "coroutineActionError", "", "H", "(LA8/b;)Z", "Landroid/os/Bundle;", "savedInstanceState", "Lza/G;", "onActivityCreated", "(Landroid/os/Bundle;)V", "Ljp/tokyodisneyresort/portalapp/flux/stores/PremierAccessScreenStore;", "f", "Ljp/tokyodisneyresort/portalapp/flux/stores/PremierAccessScreenStore;", "i0", "()Ljp/tokyodisneyresort/portalapp/flux/stores/PremierAccessScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/PremierAccessScreenStore;)V", "sharedStore", "Lw8/O3;", "g", "Lw8/O3;", "g0", "()Lw8/O3;", "setActionCreator", "(Lw8/O3;)V", "actionCreator", "Lv8/d;", "h", "Lv8/d;", "A", "()Lv8/d;", "setDispatcher", "(Lv8/d;)V", "getDispatcher$annotations", "dispatcher", "Lkotlin/Function1;", "LN8/c;", "i", "LKa/l;", "F", "()LKa/l;", "setOnNextStepClick", "(LKa/l;)V", "onNextStepClick", "", "j", "D", "setGetNextStepLabel", "getNextStepLabel", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PremierAccessFacilityDetailFragment extends e {

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public PremierAccessScreenStore sharedStore;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public O3 actionCreator;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public p283v8.d dispatcher;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private l<? super N8.c, G> onNextStepClick = new l() { // from class: ha.f0
        @Override // Ka.l
        public final Object invoke(Object obj) {
            return PremierAccessFacilityDetailFragment.w0(this.f34211a, (c) obj);
        }
    };

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private l<? super N8.c, String> getNextStepLabel = new l() { // from class: ha.g0
        @Override // Ka.l
        public final Object invoke(Object obj) {
            return PremierAccessFacilityDetailFragment.h0(this.f34214a, (c) obj);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public static final String h0(PremierAccessFacilityDetailFragment premierAccessFacilityDetailFragment, N8.c it) {
        C4448t.f(it, "it");
        p088g8.d dVar = it instanceof p088g8.d ? (p088g8.d) it : null;
        if (dVar == null) {
            return "";
        }
        String string = dVar instanceof PremierAccessEntertainment ? premierAccessFacilityDetailFragment.getString(R$string.label_premier_access_entertainment_next_step) : premierAccessFacilityDetailFragment.getString(R$string.label_premier_access_next_step, Integer.valueOf(dVar.getPerItemPrice()));
        return string == null ? "" : string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G l0(A8.b bVar, PremierAccessFacilityDetailFragment premierAccessFacilityDetailFragment, Z.a build) {
        C4448t.f(build, "$this$build");
        Throwable error = bVar.getError();
        Context contextRequireContext = premierAccessFacilityDetailFragment.requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        build.f(C5742s.h(error, contextRequireContext, false, null, 6, null));
        String string = premierAccessFacilityDetailFragment.getString(R$string.label_premier_access_reselect_begin);
        C4448t.e(string, "getString(...)");
        build.a(string, Z.b.SECONDARY);
        build.e(false);
        build.d(false);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G m0(Z z10, String it) {
        C4448t.f(it, "it");
        O1.d.a(z10).L(R$id.action_premierAccessFacilityDetailFragment_to_premierAccessTicketSelectFragment);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G n0(A8.b bVar, PremierAccessFacilityDetailFragment premierAccessFacilityDetailFragment, Z.a build) {
        C4448t.f(build, "$this$build");
        Throwable error = bVar.getError();
        Context contextRequireContext = premierAccessFacilityDetailFragment.requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        build.f(C5742s.h(error, contextRequireContext, false, null, 6, null));
        build.c(false);
        build.d(false);
        String string = premierAccessFacilityDetailFragment.getString(R$string.label_premier_access_reselect_facility_for_show_and_parade);
        C4448t.e(string, "getString(...)");
        build.a(string, Z.b.SECONDARY);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G o0(Z z10, String it) {
        C4448t.f(it, "it");
        O1.d.a(z10).R();
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G p0(A8.b bVar, PremierAccessFacilityDetailFragment premierAccessFacilityDetailFragment, Z.a build) {
        C4448t.f(build, "$this$build");
        Throwable error = bVar.getError();
        Context contextRequireContext = premierAccessFacilityDetailFragment.requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        build.f(C5742s.h(error, contextRequireContext, false, null, 6, null));
        build.c(false);
        build.d(false);
        String string = premierAccessFacilityDetailFragment.getString(R$string.label_premier_access_reselect_facility);
        C4448t.e(string, "getString(...)");
        build.a(string, Z.b.SECONDARY);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G q0(Z z10, String it) {
        C4448t.f(it, "it");
        O1.d.a(z10).R();
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G s0(PremierAccessFacilityDetailFragment premierAccessFacilityDetailFragment, boolean z10) {
        if (z10) {
            O1.d.a(premierAccessFacilityDetailFragment).L(R$id.action_premierAccessFacilityDetailFragment_to_premierAccessTimeSelectFragment);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G t0(PremierAccessFacilityDetailFragment premierAccessFacilityDetailFragment, boolean z10) {
        p088g8.d dVarE = premierAccessFacilityDetailFragment.i0().e().e();
        if (dVarE == null) {
            return G.f62060a;
        }
        if (!z10) {
            return G.f62060a;
        }
        List<PremierAccessTicket> listE = premierAccessFacilityDetailFragment.i0().t1().e();
        if (listE == null) {
            listE = C4423q.k();
        }
        if (!listE.isEmpty()) {
            O1.d.a(premierAccessFacilityDetailFragment).L(R$id.action_premierAccessFacilityDetailFragment_to_premierAccessTicketConfirmFragment);
        } else if (dVarE instanceof PremierAccessEntertainment) {
            p283v8.d dVarA = premierAccessFacilityDetailFragment.A();
            O3 o3G0 = premierAccessFacilityDetailFragment.g0();
            String strA4 = dVarE.getFacility().a4();
            List<PremierAccessTicket> listE2 = premierAccessFacilityDetailFragment.i0().b().e();
            if (listE2 == null) {
                listE2 = C4423q.k();
            }
            Integer numE = premierAccessFacilityDetailFragment.i0().p1().e();
            dVarA.b(new ActionCreate[]{o3G0.d0(strA4, listE2, numE != null ? numE.intValue() : 0)}, v.FULL_SCREEN, "TAG_DISPATCH_AVAILABLE_PERFORMANCE");
        } else {
            p283v8.d dVarA2 = premierAccessFacilityDetailFragment.A();
            O3 o3G1 = premierAccessFacilityDetailFragment.g0();
            String strA5 = dVarE.getFacility().a4();
            List<PremierAccessTicket> listE3 = premierAccessFacilityDetailFragment.i0().b().e();
            if (listE3 == null) {
                listE3 = C4423q.k();
            }
            dVarA2.b(new ActionCreate[]{o3G1.c0(strA5, listE3)}, v.FULL_SCREEN, "TAG_DISPATCH_CONTENT_OFFER");
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G u0(PremierAccessFacilityDetailFragment premierAccessFacilityDetailFragment, boolean z10) {
        if (z10) {
            O1.d.a(premierAccessFacilityDetailFragment).L(R$id.action_premierAccessFacilityDetailFragment_to_premierAccessSelectDurationFragment);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G w0(final PremierAccessFacilityDetailFragment premierAccessFacilityDetailFragment, N8.c facilityInfo) {
        C4448t.f(facilityInfo, "facilityInfo");
        final p088g8.d dVar = facilityInfo instanceof p088g8.d ? (p088g8.d) facilityInfo : null;
        if (dVar != null) {
            final C0989u c0989uA = C0989u.INSTANCE.a(facilityInfo instanceof PremierAccessEntertainment ? C0989u.b.PREMIER_ACCESS_SHOW : C0989u.b.PREMIER_ACCESS, dVar.getCaution());
            c0989uA.W(new Ka.a() { // from class: ha.h0
                @Override // Ka.a
                public final Object invoke() {
                    return PremierAccessFacilityDetailFragment.x0(this.f34217a, dVar);
                }
            });
            c0989uA.Y(new Ka.a() { // from class: ha.i0
                @Override // Ka.a
                public final Object invoke() {
                    return PremierAccessFacilityDetailFragment.y0(c0989uA);
                }
            });
            c0989uA.L(premierAccessFacilityDetailFragment.getChildFragmentManager(), "OlcBlurDialogFragment");
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G x0(PremierAccessFacilityDetailFragment premierAccessFacilityDetailFragment, p088g8.d dVar) {
        List<PremierAccessTicket> listE = premierAccessFacilityDetailFragment.i0().b().e();
        if (listE == null) {
            listE = C4423q.k();
        }
        p283v8.d.c(premierAccessFacilityDetailFragment.A(), new ActionCreate[]{premierAccessFacilityDetailFragment.g0().L(listE, dVar.a())}, null, null, 6, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G y0(C0989u c0989u) {
        m mVarA;
        ActivityC2321u activity = c0989u.getActivity();
        if (activity != null && (mVarA = C1653a.a(activity, R$id.nav_host_fragment)) != null) {
            mVarA.R();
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
    public boolean H(final A8.b coroutineActionError) {
        C4448t.f(coroutineActionError, "coroutineActionError");
        if (C5742s.x0(coroutineActionError.getError())) {
            Throwable error = coroutineActionError.getError();
            Context contextRequireContext = requireContext();
            C4448t.e(contextRequireContext, "requireContext(...)");
            M.S(C5742s.h(error, contextRequireContext, false, null, 6, null));
            return true;
        }
        if (C5742s.E0(coroutineActionError.getError())) {
            final Z zB = Z.INSTANCE.b(new l() { // from class: ha.j0
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return PremierAccessFacilityDetailFragment.p0(coroutineActionError, this, (Z.a) obj);
                }
            });
            zB.p(new l() { // from class: ha.k0
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return PremierAccessFacilityDetailFragment.q0(zB, (String) obj);
                }
            });
            W8.a.f12775a.b(new ShowDialogEvent(zB, "OlcBlurDialogFragment"));
            return true;
        }
        if (C5742s.C0(coroutineActionError.getError())) {
            final Z zB2 = Z.INSTANCE.b(new l() { // from class: ha.l0
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return PremierAccessFacilityDetailFragment.l0(coroutineActionError, this, (Z.a) obj);
                }
            });
            zB2.p(new l() { // from class: ha.a0
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return PremierAccessFacilityDetailFragment.m0(zB2, (String) obj);
                }
            });
            W8.a.f12775a.b(new ShowDialogEvent(zB2, "OlcBlurDialogFragment"));
            return true;
        }
        if (!C5742s.D0(coroutineActionError.getError())) {
            return false;
        }
        final Z zB3 = Z.INSTANCE.b(new l() { // from class: ha.b0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PremierAccessFacilityDetailFragment.n0(coroutineActionError, this, (Z.a) obj);
            }
        });
        zB3.p(new l() { // from class: ha.c0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PremierAccessFacilityDetailFragment.o0(zB3, (String) obj);
            }
        });
        zB3.L(getChildFragmentManager(), "OlcBlurDialogFragment");
        return true;
    }

    public final O3 g0() {
        O3 o10 = this.actionCreator;
        if (o10 != null) {
            return o10;
        }
        C4448t.w("actionCreator");
        return null;
    }

    public final PremierAccessScreenStore i0() {
        PremierAccessScreenStore premierAccessScreenStore = this.sharedStore;
        if (premierAccessScreenStore != null) {
            return premierAccessScreenStore;
        }
        C4448t.w("sharedStore");
        return null;
    }

    @Override // M8.e, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        p088g8.d dVarE = i0().e().e();
        if (dVarE != null) {
            C4877d c4877d = C4877d.f51552a;
            Context contextRequireContext = requireContext();
            C4448t.e(contextRequireContext, "requireContext(...)");
            c4877d.l(contextRequireContext, EnumC4875b.PREMIER_ACCESS_DETAIL_FACILITY, dVarE.getFacility().a4());
        }
        LiveData<Boolean> liveDataY = A0.y(i0().n());
        InterfaceC2340m viewLifecycleOwner = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        A0.z(liveDataY, viewLifecycleOwner, new l() { // from class: ha.Z
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PremierAccessFacilityDetailFragment.s0(this.f34194a, ((Boolean) obj).booleanValue());
            }
        });
        LiveData<Boolean> liveDataY2 = A0.y(i0().t1());
        InterfaceC2340m viewLifecycleOwner2 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        A0.z(liveDataY2, viewLifecycleOwner2, new l() { // from class: ha.d0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PremierAccessFacilityDetailFragment.t0(this.f34207a, ((Boolean) obj).booleanValue());
            }
        });
        LiveData<Boolean> liveDataY3 = A0.y(i0().B1());
        InterfaceC2340m viewLifecycleOwner3 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
        A0.z(liveDataY3, viewLifecycleOwner3, new l() { // from class: ha.e0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PremierAccessFacilityDetailFragment.u0(this.f34209a, ((Boolean) obj).booleanValue());
            }
        });
    }
}
