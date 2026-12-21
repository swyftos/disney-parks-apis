package jp.tokyodisneyresort.portalapp.ui.premieraccess;

import K8.Z;
import Ka.l;
import M7.e;
import P8.ContentTimeAvailableEntry;
import P8.s;
import X8.ShowDialogEvent;
import android.R;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import androidx.p013lifecycle.InterfaceC2340m;
import androidx.p013lifecycle.LiveData;
import java.util.Date;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.flux.stores.PremierAccessScreenStore;
import jp.tokyodisneyresort.portalapp.ui.premieraccess.PremierAccessTimeSelectFragment;
import jp.tokyodisneyresort.portalapp.utils.M;
import kotlin.m;
import p088g8.PremierAccessTicket;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p243s7.C4877d;
import p243s7.EnumC4875b;
import p243s7.U;
import p283v8.ActionCreate;
import p296w8.O3;
import p311xa.A0;
import p311xa.C5742s;
import p311xa.H;
import p337za.G;

/* JADX INFO: compiled from: PremierAccessTimeSelectFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ!\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0010\u001a\u00020\u00072\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\"\u0010#\u001a\u00020\u001c8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\"\u0010+\u001a\u00020$8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R(\u00104\u001a\u00020,8\u0016@\u0016X\u0097.¢\u0006\u0018\n\u0004\b-\u0010.\u0012\u0004\b3\u0010\u0004\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\"\u0010<\u001a\u0002058\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R \u0010B\u001a\b\u0012\u0004\u0012\u00020\u00070=8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010AR \u0010E\u001a\b\u0012\u0004\u0012\u00020\u00070=8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bC\u0010?\u001a\u0004\bD\u0010A¨\u0006F"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/premieraccess/PremierAccessTimeSelectFragment;", "LP8/s;", "Ljp/tokyodisneyresort/portalapp/ui/premieraccess/a;", "<init>", "()V", "", "errorTag", "Lza/G;", "A0", "(Ljava/lang/String;)V", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onActivityCreated", "(Landroid/os/Bundle;)V", "Ljava/util/Date;", "targetDate", "Lv8/b;", "L", "(Ljava/util/Date;)Lv8/b;", "LA8/b;", "actionError", "", "Z", "(LA8/b;)Z", "Ljp/tokyodisneyresort/portalapp/flux/stores/PremierAccessScreenStore;", "k", "Ljp/tokyodisneyresort/portalapp/flux/stores/PremierAccessScreenStore;", "y0", "()Ljp/tokyodisneyresort/portalapp/flux/stores/PremierAccessScreenStore;", "setActivityStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/PremierAccessScreenStore;)V", "activityStore", "Lw8/O3;", "l", "Lw8/O3;", "x0", "()Lw8/O3;", "setActivityCreator", "(Lw8/O3;)V", "activityCreator", "Lv8/d;", "m", "Lv8/d;", "Q", "()Lv8/d;", "setDispatcher", "(Lv8/d;)V", "getDispatcher$annotations", "dispatcher", "Ls7/U;", "n", "Ls7/U;", "z0", "()Ls7/U;", "setGaTracker", "(Ls7/U;)V", "gaTracker", "Lkotlin/Function0;", "o", "LKa/a;", "T", "()LKa/a;", "onNextStepClick", "p", "R", "onBack", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PremierAccessTimeSelectFragment extends s implements jp.tokyodisneyresort.portalapp.ui.premieraccess.a {

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public PremierAccessScreenStore activityStore;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public O3 activityCreator;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public p283v8.d dispatcher;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public U gaTracker;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final Ka.a<G> onNextStepClick = new Ka.a() { // from class: ha.I1
        @Override // Ka.a
        public final Object invoke() {
            return PremierAccessTimeSelectFragment.G0(this.f34155a);
        }
    };

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final Ka.a<G> onBack = new Ka.a() { // from class: ha.J1
        @Override // Ka.a
        public final Object invoke() {
            return PremierAccessTimeSelectFragment.F0(this.f34157a);
        }
    };

    /* JADX INFO: compiled from: Handler.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lza/G;", "run", "()V", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    public static final class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            List<e> listE = PremierAccessTimeSelectFragment.this.y0().u1().e();
            O1.d.a(PremierAccessTimeSelectFragment.this).L((listE == null || listE.isEmpty()) ? R$id.action_premierAccessTimeSelectFragment_to_premierAccessConfirmFragment : R$id.action_premierAccessTimeSelectFragment_to_premierAccessConflictFragment);
        }
    }

    private final void A0(String errorTag) {
        ContentTimeAvailableEntry contentTimeAvailableEntryE = W().H().e();
        if (!C4448t.a(errorTag, "tag_dispatch_request_content_time_and_offer_for_time_entry") || contentTimeAvailableEntryE == null) {
            return;
        }
        contentTimeAvailableEntryE.c(false);
        Y().F(contentTimeAvailableEntryE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G B0(A8.b bVar, PremierAccessTimeSelectFragment premierAccessTimeSelectFragment, Z.a build) {
        C4448t.f(build, "$this$build");
        Throwable error = bVar.getError();
        Context contextRequireContext = premierAccessTimeSelectFragment.requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        build.f(C5742s.h(error, contextRequireContext, false, null, 6, null));
        String string = premierAccessTimeSelectFragment.getString(R$string.label_premier_access_reselect_begin);
        C4448t.e(string, "getString(...)");
        build.a(string, Z.b.SECONDARY);
        build.e(false);
        build.d(false);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G C0(Z z10, String it) {
        C4448t.f(it, "it");
        O1.d.a(z10).L(R$id.action_premierAccessTimeSelectFragment_to_premierAccessTicketSelectFragment);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G D0(PremierAccessTimeSelectFragment premierAccessTimeSelectFragment, boolean z10) {
        if (!z10) {
            return G.f62060a;
        }
        new Handler(Looper.getMainLooper()).postDelayed(premierAccessTimeSelectFragment.new a(), premierAccessTimeSelectFragment.getResources().getInteger(R.integer.config_longAnimTime));
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G F0(PremierAccessTimeSelectFragment premierAccessTimeSelectFragment) {
        premierAccessTimeSelectFragment.E0(O1.d.a(premierAccessTimeSelectFragment), premierAccessTimeSelectFragment.x0(), premierAccessTimeSelectFragment.y0(), premierAccessTimeSelectFragment.Q(), R$id.premierAccessTimeSelectFragment);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G G0(PremierAccessTimeSelectFragment premierAccessTimeSelectFragment) {
        O1.d.a(premierAccessTimeSelectFragment).L(R$id.action_premierAccessTimeSelectFragment_to_premierAccessPurchaseAgreementFragment);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G H0(PremierAccessTimeSelectFragment premierAccessTimeSelectFragment) {
        premierAccessTimeSelectFragment.R().invoke();
        return G.f62060a;
    }

    public void E0(m mVar, O3 o10, PremierAccessScreenStore premierAccessScreenStore, p283v8.d dVar, int i10) {
        jp.tokyodisneyresort.portalapp.ui.premieraccess.a.C0422a.a(this, mVar, o10, premierAccessScreenStore, dVar, i10);
    }

    @Override // P8.s
    public ActionCreate L(Date targetDate) {
        M7.a facility;
        p088g8.d dVarE = y0().e().e();
        String strA4 = (dVarE == null || (facility = dVarE.getFacility()) == null) ? null : facility.a4();
        List<PremierAccessTicket> listE = y0().t1().e();
        List<PremierAccessTicket> listE2 = (listE == null || listE.isEmpty()) ? y0().b().e() : y0().x1().e();
        String strE = y0().d().e();
        if (strA4 == null || listE2 == null || targetDate == null) {
            return null;
        }
        return x0().i0(strA4, listE2, targetDate, strE);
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
        if (C5742s.x0(actionError.getError())) {
            Throwable error = actionError.getError();
            Context contextRequireContext = requireContext();
            C4448t.e(contextRequireContext, "requireContext(...)");
            M.S(C5742s.h(error, contextRequireContext, false, null, 6, null));
            return true;
        }
        if (!C5742s.E0(actionError.getError())) {
            if (!C5742s.C0(actionError.getError())) {
                return false;
            }
            final Z zB = Z.INSTANCE.b(new l() { // from class: ha.L1
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return PremierAccessTimeSelectFragment.B0(actionError, this, (Z.a) obj);
                }
            });
            zB.p(new l() { // from class: ha.M1
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return PremierAccessTimeSelectFragment.C0(zB, (String) obj);
                }
            });
            W8.a.f12775a.b(new ShowDialogEvent(zB, "OlcBlurDialogFragment"));
            return true;
        }
        A0(actionError.getErrorTag());
        Throwable error2 = actionError.getError();
        Context contextRequireContext2 = requireContext();
        C4448t.e(contextRequireContext2, "requireContext(...)");
        String strH = C5742s.h(error2, contextRequireContext2, false, null, 6, null);
        String string = getString(R$string.label_premier_access_reselect_time);
        C4448t.e(string, "getString(...)");
        s.I(this, strH, string, Z.b.SECONDARY, null, 8, null);
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        LiveData<Boolean> liveDataY = A0.y(y0().u1());
        InterfaceC2340m viewLifecycleOwner = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        A0.z(liveDataY, viewLifecycleOwner, new l() { // from class: ha.K1
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PremierAccessTimeSelectFragment.D0(this.f34160a, ((Boolean) obj).booleanValue());
            }
        });
    }

    @Override // P8.s, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        C4448t.f(view, "view");
        super.onViewCreated(view, savedInstanceState);
        H.a(this, new Ka.a() { // from class: ha.H1
            @Override // Ka.a
            public final Object invoke() {
                return PremierAccessTimeSelectFragment.H0(this.f34153a);
            }
        });
        O().f52160x.setTitle(getString(R$string.label_premier_access_time_title));
        U.x1(z0(), "DisneyPremierAccess_TimeSelect", null, 2, null);
        C4877d c4877d = C4877d.f51552a;
        Context contextRequireContext = requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        c4877d.k(contextRequireContext, EnumC4875b.PREMIER_ACCESS_SELECT_TIME);
    }

    public final O3 x0() {
        O3 o10 = this.activityCreator;
        if (o10 != null) {
            return o10;
        }
        C4448t.w("activityCreator");
        return null;
    }

    public final PremierAccessScreenStore y0() {
        PremierAccessScreenStore premierAccessScreenStore = this.activityStore;
        if (premierAccessScreenStore != null) {
            return premierAccessScreenStore;
        }
        C4448t.w("activityStore");
        return null;
    }

    public final U z0() {
        U u10 = this.gaTracker;
        if (u10 != null) {
            return u10;
        }
        C4448t.w("gaTracker");
        return null;
    }
}
