package jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring;

import Ka.l;
import N8.e;
import O8.c;
import U7.C1940p;
import U7.C1960z0;
import U7.r;
import U7.s;
import U7.v;
import U7.x;
import U7.y;
import android.content.Context;
import android.os.Bundle;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore;
import jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.StandbyPassFacilityDetailFragment;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p011e9.e0;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;
import p066w8.ActionCreate;
import p066w8.u;
import p070x8.C1847v3;
import p079za.G;
import w7.U;

/* JADX INFO: compiled from: StandbyPassFacilityDetailFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\"\u0010\u0016\u001a\u00020\u000f8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\"\u0010\u001e\u001a\u00020\u00178\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010&\u001a\u00020\u001f8\u0016@\u0016X\u0097.¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\"\u0010.\u001a\u00020'8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R.\u00107\u001a\u000e\u0012\u0004\u0012\u000200\u0012\u0004\u0012\u00020\f0/8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R.\u0010<\u001a\u000e\u0012\u0004\u0012\u000200\u0012\u0004\u0012\u0002080/8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b9\u00102\u001a\u0004\b:\u00104\"\u0004\b;\u00106R\u0014\u0010@\u001a\u00020=8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b>\u0010?R\u0014\u0010A\u001a\u00020=8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b \u0010?R\u0014\u0010C\u001a\u00020=8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bB\u0010?¨\u0006D"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/StandbyPassFacilityDetailFragment;", "LN8/e;", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/d;", "<init>", "()V", "LB8/b;", "coroutineActionError", "", "J", "(LB8/b;)Z", "Landroid/os/Bundle;", "savedInstanceState", "Lza/G;", "onActivityCreated", "(Landroid/os/Bundle;)V", "Lx8/v3;", "f", "Lx8/v3;", "X", "()Lx8/v3;", "setActionCreator", "(Lx8/v3;)V", "actionCreator", "Ljp/tokyodisneyresort/portalapp/flux/stores/RefactoredFastPassScreenStore;", "g", "Ljp/tokyodisneyresort/portalapp/flux/stores/RefactoredFastPassScreenStore;", "a0", "()Ljp/tokyodisneyresort/portalapp/flux/stores/RefactoredFastPassScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/RefactoredFastPassScreenStore;)V", "sharedStore", "Lw8/d;", "h", "Lw8/d;", "B", "()Lw8/d;", "setDispatcher", "(Lw8/d;)V", "dispatcher", "Lw7/U;", "i", "Lw7/U;", "Y", "()Lw7/U;", "setGaTracker", "(Lw7/U;)V", "gaTracker", "Lkotlin/Function1;", "LO8/c;", "j", "LKa/l;", "G", "()LKa/l;", "setOnNextStepClick", "(LKa/l;)V", "onNextStepClick", "", "k", "D", "setGetNextStepLabel", "getNextStepLabel", "Lw7/b;", "q", "()Lw7/b;", "attractionScreenName", "shopScreenName", "m", "restaurantScreenName", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class StandbyPassFacilityDetailFragment extends e implements d {

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @o7.a
    public C1847v3 actionCreator;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @o7.a
    public RefactoredFastPassScreenStore sharedStore;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @o7.a
    public p066w8.d dispatcher;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @o7.a
    public U gaTracker;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private l<? super O8.c, G> onNextStepClick = new l() { // from class: e9.Q
        @Override // Ka.l
        public final Object invoke(Object obj) {
            return StandbyPassFacilityDetailFragment.c0(this.a, (c) obj);
        }
    };

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private l<? super O8.c, String> getNextStepLabel = new l() { // from class: e9.S
        @Override // Ka.l
        public final Object invoke(Object obj) {
            return StandbyPassFacilityDetailFragment.Z(this.a, (c) obj);
        }
    };

    /* JADX INFO: compiled from: StandbyPassFacilityDetailFragment.kt */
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
                iArr[b.i.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[b.j.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String Z(StandbyPassFacilityDetailFragment standbyPassFacilityDetailFragment, O8.c cVar) {
        C1346t.f(cVar, "<unused var>");
        return standbyPassFacilityDetailFragment.getString(R.string.label_next_step);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G b0(StandbyPassFacilityDetailFragment standbyPassFacilityDetailFragment, boolean z) {
        List<String> listK;
        if (!z) {
            return G.a;
        }
        List listK2 = (List) standbyPassFacilityDetailFragment.a0().K0().e();
        if (listK2 == null) {
            listK2 = C1321q.k();
        }
        if (listK2.isEmpty()) {
            String str = (String) standbyPassFacilityDetailFragment.a0().d().e();
            if (str == null) {
                str = "";
            }
            String str2 = str;
            s sVar = (O8.c) standbyPassFacilityDetailFragment.H().e().e();
            List list = (List) standbyPassFacilityDetailFragment.a0().b().e();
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
            s sVar2 = sVar instanceof s ? sVar : null;
            if (sVar2 != null) {
                p066w8.d dVarB = standbyPassFacilityDetailFragment.B();
                C1847v3 c1847v3X = standbyPassFacilityDetailFragment.X();
                String strG = sVar2.g();
                Date dateH = sVar2.h();
                Context contextRequireContext = standbyPassFacilityDetailFragment.requireContext();
                C1346t.e(contextRequireContext, "requireContext(...)");
                dVarB.b(new ActionCreate[]{c1847v3X.Q(strG, str2, C1940p.g(dateH, contextRequireContext), list2, sVar2.f().a4())}, u.FULL_SCREEN, "TAG_DISPATCH_CONTENT_OFFER");
            }
        } else {
            b bVar = (b) standbyPassFacilityDetailFragment.a0().c().e();
            int i = bVar == null ? -1 : a.a[bVar.ordinal()];
            if (i == 1) {
                p066w8.d.c(standbyPassFacilityDetailFragment.B(), new ActionCreate[]{standbyPassFacilityDetailFragment.X().X(e0.STANDBY_PASS_ATTRACTION_REQUEST)}, null, null, 6, null);
            } else if (i == 2 || i == 3) {
                p066w8.d.c(standbyPassFacilityDetailFragment.B(), new ActionCreate[]{standbyPassFacilityDetailFragment.X().X(e0.STAND_BY_PASS_REQUEST)}, null, null, 6, null);
            }
            P1.d.a(standbyPassFacilityDetailFragment).L(R.id.action_standbyPassFacilityDetailFragment_to_standbyPassTicketConfirmFragment);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G c0(StandbyPassFacilityDetailFragment standbyPassFacilityDetailFragment, O8.c it) {
        P7.a aVarL4;
        C1346t.f(it, "it");
        if (it instanceof s) {
            List<r> listK = (List) standbyPassFacilityDetailFragment.a0().b().e();
            if (listK == null) {
                listK = C1321q.k();
            }
            List<String> listK2 = (List) standbyPassFacilityDetailFragment.a0().J0().e();
            if (listK2 == null) {
                listK2 = C1321q.k();
            }
            p066w8.d.c(standbyPassFacilityDetailFragment.B(), new ActionCreate[]{standbyPassFacilityDetailFragment.X().L(listK, listK2)}, null, null, 6, null);
        } else if ((it instanceof y) || (it instanceof x)) {
            v vVar = (v) standbyPassFacilityDetailFragment.a0().e().e();
            String strA4 = (vVar == null || (aVarL4 = vVar.L4()) == null) ? null : aVarL4.a4();
            List listK3 = (List) standbyPassFacilityDetailFragment.a0().b().e();
            if (listK3 == null) {
                listK3 = C1321q.k();
            }
            b bVar = (b) standbyPassFacilityDetailFragment.a0().c().e();
            if (strA4 != null && !listK3.isEmpty() && bVar != null) {
                p066w8.d.c(standbyPassFacilityDetailFragment.B(), new ActionCreate[]{standbyPassFacilityDetailFragment.X().T(strA4, listK3.size(), null, b.INSTANCE.a(bVar))}, null, null, 6, null);
                P1.d.a(standbyPassFacilityDetailFragment).L(R.id.action_standbyPassFacilityDetailFragment_to_refactoredStandbyPassTimeSelectFragment);
            }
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
    public boolean J(B8.b coroutineActionError) {
        C1346t.f(coroutineActionError, "coroutineActionError");
        return false;
    }

    public void V(Context context, b bVar) {
        d.a.a(this, context, bVar);
    }

    public final C1847v3 X() {
        C1847v3 c1847v3 = this.actionCreator;
        if (c1847v3 != null) {
            return c1847v3;
        }
        C1346t.w("actionCreator");
        return null;
    }

    public final U Y() {
        U u = this.gaTracker;
        if (u != null) {
            return u;
        }
        C1346t.w("gaTracker");
        return null;
    }

    public final RefactoredFastPassScreenStore a0() {
        RefactoredFastPassScreenStore refactoredFastPassScreenStore = this.sharedStore;
        if (refactoredFastPassScreenStore != null) {
            return refactoredFastPassScreenStore;
        }
        C1346t.w("sharedStore");
        return null;
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.d
    public w7.b h() {
        return w7.b.J;
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.d
    public w7.b m() {
        return w7.b.D;
    }

    @Override // N8.e
    public void onActivityCreated(Bundle savedInstanceState) {
        String strG4;
        super.onActivityCreated(savedInstanceState);
        LiveData<Boolean> liveDataY = C1960z0.y(a0().K0());
        m viewLifecycleOwner = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataY, viewLifecycleOwner, new l() { // from class: e9.T
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return StandbyPassFacilityDetailFragment.b0(this.a, ((Boolean) obj).booleanValue());
            }
        });
        U uY = Y();
        O8.c cVar = (O8.c) H().e().e();
        if (cVar == null || (strG4 = cVar.G4()) == null) {
            strG4 = "";
        }
        uY.Y("Facility_Detail_Attraction_", strG4);
        Context contextRequireContext = requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        V(contextRequireContext, (b) a0().c().e());
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.d
    public w7.b q() {
        return w7.b.x;
    }
}
