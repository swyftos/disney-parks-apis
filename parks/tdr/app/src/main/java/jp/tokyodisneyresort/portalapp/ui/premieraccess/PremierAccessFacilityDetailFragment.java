package jp.tokyodisneyresort.portalapp.ui.premieraccess;

import Ka.l;
import L8.C0379u;
import L8.Y;
import N8.e;
import O1.m;
import O8.c;
import U7.C1946s;
import U7.C1960z0;
import Y8.ShowDialogEvent;
import android.content.Context;
import android.os.Bundle;
import androidx.lifecycle.LiveData;
import h8.n;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.flux.stores.PremierAccessScreenStore;
import jp.tokyodisneyresort.portalapp.ui.premieraccess.PremierAccessFacilityDetailFragment;
import jp.tokyodisneyresort.portalapp.utils.K;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;
import p066w8.ActionCreate;
import p066w8.u;
import p070x8.C1802o3;
import p079za.G;

/* JADX INFO: compiled from: PremierAccessFacilityDetailFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rR\"\u0010\u0015\u001a\u00020\u000e8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\u001d\u001a\u00020\u00168\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR(\u0010&\u001a\u00020\u001e8\u0016@\u0016X\u0097.¢\u0006\u0018\n\u0004\b\u001f\u0010 \u0012\u0004\b%\u0010\u0003\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R.\u0010/\u001a\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020\u000b0'8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R.\u00104\u001a\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u0002000'8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b1\u0010*\u001a\u0004\b2\u0010,\"\u0004\b3\u0010.¨\u00065"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/premieraccess/PremierAccessFacilityDetailFragment;", "LN8/e;", "<init>", "()V", "LB8/b;", "coroutineActionError", "", "J", "(LB8/b;)Z", "Landroid/os/Bundle;", "savedInstanceState", "Lza/G;", "onActivityCreated", "(Landroid/os/Bundle;)V", "Ljp/tokyodisneyresort/portalapp/flux/stores/PremierAccessScreenStore;", "f", "Ljp/tokyodisneyresort/portalapp/flux/stores/PremierAccessScreenStore;", "i0", "()Ljp/tokyodisneyresort/portalapp/flux/stores/PremierAccessScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/PremierAccessScreenStore;)V", "sharedStore", "Lx8/o3;", "g", "Lx8/o3;", "g0", "()Lx8/o3;", "setActionCreator", "(Lx8/o3;)V", "actionCreator", "Lw8/d;", "h", "Lw8/d;", "B", "()Lw8/d;", "setDispatcher", "(Lw8/d;)V", "getDispatcher$annotations", "dispatcher", "Lkotlin/Function1;", "LO8/c;", "i", "LKa/l;", "G", "()LKa/l;", "setOnNextStepClick", "(LKa/l;)V", "onNextStepClick", "", "j", "D", "setGetNextStepLabel", "getNextStepLabel", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class PremierAccessFacilityDetailFragment extends e {

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @o7.a
    public PremierAccessScreenStore sharedStore;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @o7.a
    public C1802o3 actionCreator;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @o7.a
    public p066w8.d dispatcher;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private l<? super O8.c, G> onNextStepClick = new l() { // from class: ia.e0
        @Override // Ka.l
        public final Object invoke(Object obj) {
            return PremierAccessFacilityDetailFragment.v0(this.a, (c) obj);
        }
    };

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private l<? super O8.c, String> getNextStepLabel = new l() { // from class: ia.f0
        @Override // Ka.l
        public final Object invoke(Object obj) {
            return PremierAccessFacilityDetailFragment.h0(this.a, (c) obj);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public static final String h0(PremierAccessFacilityDetailFragment premierAccessFacilityDetailFragment, O8.c it) {
        C1346t.f(it, "it");
        h8.d dVar = it instanceof h8.d ? (h8.d) it : null;
        if (dVar == null) {
            return "";
        }
        String string = dVar instanceof h8.b ? premierAccessFacilityDetailFragment.getString(R.string.label_premier_access_entertainment_next_step) : premierAccessFacilityDetailFragment.getString(R.string.label_premier_access_next_step, new Object[]{Integer.valueOf(dVar.d())});
        return string == null ? "" : string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G j0(B8.b bVar, PremierAccessFacilityDetailFragment premierAccessFacilityDetailFragment, Y.a build) {
        C1346t.f(build, "$this$build");
        Throwable error = bVar.getError();
        Context contextRequireContext = premierAccessFacilityDetailFragment.requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        build.f(C1946s.h(error, contextRequireContext, false, null, 6, null));
        String string = premierAccessFacilityDetailFragment.getString(R.string.label_premier_access_reselect_begin);
        C1346t.e(string, "getString(...)");
        build.a(string, Y.b.SECONDARY);
        build.e(false);
        build.d(false);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G m0(Y y, String it) {
        C1346t.f(it, "it");
        P1.d.a(y).L(R.id.action_premierAccessFacilityDetailFragment_to_premierAccessTicketSelectFragment);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G n0(B8.b bVar, PremierAccessFacilityDetailFragment premierAccessFacilityDetailFragment, Y.a build) {
        C1346t.f(build, "$this$build");
        Throwable error = bVar.getError();
        Context contextRequireContext = premierAccessFacilityDetailFragment.requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        build.f(C1946s.h(error, contextRequireContext, false, null, 6, null));
        build.c(false);
        build.d(false);
        String string = premierAccessFacilityDetailFragment.getString(R.string.label_premier_access_reselect_facility_for_show_and_parade);
        C1346t.e(string, "getString(...)");
        build.a(string, Y.b.SECONDARY);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G o0(Y y, String it) {
        C1346t.f(it, "it");
        P1.d.a(y).R();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G p0(B8.b bVar, PremierAccessFacilityDetailFragment premierAccessFacilityDetailFragment, Y.a build) {
        C1346t.f(build, "$this$build");
        Throwable error = bVar.getError();
        Context contextRequireContext = premierAccessFacilityDetailFragment.requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        build.f(C1946s.h(error, contextRequireContext, false, null, 6, null));
        build.c(false);
        build.d(false);
        String string = premierAccessFacilityDetailFragment.getString(R.string.label_premier_access_reselect_facility);
        C1346t.e(string, "getString(...)");
        build.a(string, Y.b.SECONDARY);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G q0(Y y, String it) {
        C1346t.f(it, "it");
        P1.d.a(y).R();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G r0(PremierAccessFacilityDetailFragment premierAccessFacilityDetailFragment, boolean z) {
        if (z) {
            P1.d.a(premierAccessFacilityDetailFragment).L(R.id.action_premierAccessFacilityDetailFragment_to_premierAccessTimeSelectFragment);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G s0(PremierAccessFacilityDetailFragment premierAccessFacilityDetailFragment, boolean z) {
        h8.d dVar = (h8.d) premierAccessFacilityDetailFragment.i0().e().e();
        if (dVar == null) {
            return G.a;
        }
        if (!z) {
            return G.a;
        }
        List listK = (List) premierAccessFacilityDetailFragment.i0().t1().e();
        if (listK == null) {
            listK = C1321q.k();
        }
        if (!listK.isEmpty()) {
            P1.d.a(premierAccessFacilityDetailFragment).L(R.id.action_premierAccessFacilityDetailFragment_to_premierAccessTicketConfirmFragment);
        } else if (dVar instanceof h8.b) {
            p066w8.d dVarB = premierAccessFacilityDetailFragment.B();
            C1802o3 c1802o3G0 = premierAccessFacilityDetailFragment.g0();
            String strA4 = dVar.L4().a4();
            List<n> listK2 = (List) premierAccessFacilityDetailFragment.i0().b().e();
            if (listK2 == null) {
                listK2 = C1321q.k();
            }
            Integer num = (Integer) premierAccessFacilityDetailFragment.i0().p1().e();
            dVarB.b(new ActionCreate[]{c1802o3G0.e0(strA4, listK2, num != null ? num.intValue() : 0)}, u.FULL_SCREEN, "TAG_DISPATCH_AVAILABLE_PERFORMANCE");
        } else {
            p066w8.d dVarB2 = premierAccessFacilityDetailFragment.B();
            C1802o3 c1802o3G1 = premierAccessFacilityDetailFragment.g0();
            String strA5 = dVar.L4().a4();
            List<n> listK3 = (List) premierAccessFacilityDetailFragment.i0().b().e();
            if (listK3 == null) {
                listK3 = C1321q.k();
            }
            dVarB2.b(new ActionCreate[]{c1802o3G1.d0(strA5, listK3)}, u.FULL_SCREEN, "TAG_DISPATCH_CONTENT_OFFER");
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G u0(PremierAccessFacilityDetailFragment premierAccessFacilityDetailFragment, boolean z) {
        if (z) {
            P1.d.a(premierAccessFacilityDetailFragment).L(R.id.action_premierAccessFacilityDetailFragment_to_premierAccessSelectDurationFragment);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G v0(final PremierAccessFacilityDetailFragment premierAccessFacilityDetailFragment, O8.c facilityInfo) {
        C1346t.f(facilityInfo, "facilityInfo");
        final h8.d dVar = facilityInfo instanceof h8.d ? (h8.d) facilityInfo : null;
        if (dVar != null) {
            final C0379u c0379uA = C0379u.INSTANCE.a(facilityInfo instanceof h8.b ? C0379u.b.PREMIER_ACCESS_SHOW : C0379u.b.PREMIER_ACCESS, dVar.c4());
            c0379uA.Y(new Ka.a() { // from class: ia.g0
                @Override // Ka.a
                public final Object invoke() {
                    return PremierAccessFacilityDetailFragment.x0(this.a, dVar);
                }
            });
            c0379uA.Z(new Ka.a() { // from class: ia.h0
                @Override // Ka.a
                public final Object invoke() {
                    return PremierAccessFacilityDetailFragment.y0(c0379uA);
                }
            });
            c0379uA.N(premierAccessFacilityDetailFragment.getChildFragmentManager(), "OlcBlurDialogFragment");
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G x0(PremierAccessFacilityDetailFragment premierAccessFacilityDetailFragment, h8.d dVar) {
        List<n> listK = (List) premierAccessFacilityDetailFragment.i0().b().e();
        if (listK == null) {
            listK = C1321q.k();
        }
        p066w8.d.c(premierAccessFacilityDetailFragment.B(), new ActionCreate[]{premierAccessFacilityDetailFragment.g0().M(listK, dVar.a())}, null, null, 6, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G y0(C0379u c0379u) {
        m mVarA;
        androidx.fragment.app.u activity = c0379u.getActivity();
        if (activity != null && (mVarA = O1.a.a(activity, R.id.nav_host_fragment)) != null) {
            mVarA.R();
        }
        return G.a;
    }

    @Override // N8.e
    public p066w8.d B() {
        p066w8.d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C1346t.w("dispatcher");
        return null;
    }

    @Override // N8.e
    public l<O8.c, String> D() {
        return this.getNextStepLabel;
    }

    @Override // N8.e
    public l<O8.c, G> G() {
        return this.onNextStepClick;
    }

    @Override // N8.e
    public boolean J(final B8.b coroutineActionError) {
        C1346t.f(coroutineActionError, "coroutineActionError");
        if (C1946s.y0(coroutineActionError.getError())) {
            Throwable error = coroutineActionError.getError();
            Context contextRequireContext = requireContext();
            C1346t.e(contextRequireContext, "requireContext(...)");
            K.S(C1946s.h(error, contextRequireContext, false, null, 6, null));
            return true;
        }
        if (C1946s.F0(coroutineActionError.getError())) {
            final Y yB = Y.INSTANCE.b(new l() { // from class: ia.i0
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return PremierAccessFacilityDetailFragment.p0(coroutineActionError, this, (Y.a) obj);
                }
            });
            yB.o(new l() { // from class: ia.j0
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return PremierAccessFacilityDetailFragment.q0(yB, (String) obj);
                }
            });
            X8.a.a.b(new ShowDialogEvent(yB, "OlcBlurDialogFragment"));
            return true;
        }
        if (C1946s.D0(coroutineActionError.getError())) {
            final Y yB2 = Y.INSTANCE.b(new l() { // from class: ia.k0
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return PremierAccessFacilityDetailFragment.j0(coroutineActionError, this, (Y.a) obj);
                }
            });
            yB2.o(new l() { // from class: ia.Z
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return PremierAccessFacilityDetailFragment.m0(yB2, (String) obj);
                }
            });
            X8.a.a.b(new ShowDialogEvent(yB2, "OlcBlurDialogFragment"));
            return true;
        }
        if (!C1946s.E0(coroutineActionError.getError())) {
            return false;
        }
        final Y yB3 = Y.INSTANCE.b(new l() { // from class: ia.a0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PremierAccessFacilityDetailFragment.n0(coroutineActionError, this, (Y.a) obj);
            }
        });
        yB3.o(new l() { // from class: ia.b0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PremierAccessFacilityDetailFragment.o0(yB3, (String) obj);
            }
        });
        yB3.N(getChildFragmentManager(), "OlcBlurDialogFragment");
        return true;
    }

    public final C1802o3 g0() {
        C1802o3 c1802o3 = this.actionCreator;
        if (c1802o3 != null) {
            return c1802o3;
        }
        C1346t.w("actionCreator");
        return null;
    }

    public final PremierAccessScreenStore i0() {
        PremierAccessScreenStore premierAccessScreenStore = this.sharedStore;
        if (premierAccessScreenStore != null) {
            return premierAccessScreenStore;
        }
        C1346t.w("sharedStore");
        return null;
    }

    @Override // N8.e
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        h8.d dVar = (h8.d) i0().e().e();
        if (dVar != null) {
            w7.d dVar2 = w7.d.a;
            Context contextRequireContext = requireContext();
            C1346t.e(contextRequireContext, "requireContext(...)");
            dVar2.l(contextRequireContext, w7.b.P1, dVar.L4().a4());
        }
        LiveData<Boolean> liveDataY = C1960z0.y(i0().n());
        androidx.lifecycle.m viewLifecycleOwner = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataY, viewLifecycleOwner, new l() { // from class: ia.Y
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PremierAccessFacilityDetailFragment.r0(this.a, ((Boolean) obj).booleanValue());
            }
        });
        LiveData<Boolean> liveDataY2 = C1960z0.y(i0().t1());
        androidx.lifecycle.m viewLifecycleOwner2 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataY2, viewLifecycleOwner2, new l() { // from class: ia.c0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PremierAccessFacilityDetailFragment.s0(this.a, ((Boolean) obj).booleanValue());
            }
        });
        LiveData<Boolean> liveDataY3 = C1960z0.y(i0().B1());
        androidx.lifecycle.m viewLifecycleOwner3 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataY3, viewLifecycleOwner3, new l() { // from class: ia.d0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PremierAccessFacilityDetailFragment.u0(this.a, ((Boolean) obj).booleanValue());
            }
        });
    }
}
