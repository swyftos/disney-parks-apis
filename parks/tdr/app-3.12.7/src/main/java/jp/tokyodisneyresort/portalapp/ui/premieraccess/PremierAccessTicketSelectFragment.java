package jp.tokyodisneyresort.portalapp.ui.premieraccess;

import O8.t;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.premieraccess.PremierAccessTicketSelectFragment;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p205p8.InterfaceC4805a;
import p243s7.C4877d;
import p243s7.EnumC4875b;
import p243s7.U;
import p246sa.f;
import p283v8.ActionCreate;
import p296w8.O3;
import p337za.G;

/* JADX INFO: compiled from: PremierAccessTicketSelectFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eR(\u0010\u0017\u001a\u00020\u000f8\u0016@\u0016X\u0097.¢\u0006\u0018\n\u0004\b\u0010\u0010\u0011\u0012\u0004\b\u0016\u0010\u0003\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\"\u0010\u001f\u001a\u00020\u00188\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010'\u001a\u00020 8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R(\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00060(8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.¨\u00060"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/premieraccess/PremierAccessTicketSelectFragment;", "LO8/t;", "<init>", "()V", "Landroid/content/Context;", "context", "Lza/G;", "onAttach", "(Landroid/content/Context;)V", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lv8/d;", "n", "Lv8/d;", "R", "()Lv8/d;", "setDispatcher", "(Lv8/d;)V", "getDispatcher$annotations", "dispatcher", "Lw8/O3;", "o", "Lw8/O3;", "z0", "()Lw8/O3;", "setSharedActionCreator", "(Lw8/O3;)V", "sharedActionCreator", "Ls7/U;", "p", "Ls7/U;", "y0", "()Ls7/U;", "setGaTracker", "(Ls7/U;)V", "gaTracker", "Lkotlin/Function0;", "q", "LKa/a;", "V", "()LKa/a;", "setOnNextStepClick", "(LKa/a;)V", "onNextStepClick", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PremierAccessTicketSelectFragment extends t {

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public p283v8.d dispatcher;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public O3 sharedActionCreator;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public U gaTracker;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private Ka.a<G> onNextStepClick = new Ka.a() { // from class: ha.F1
        @Override // Ka.a
        public final Object invoke() {
            return PremierAccessTicketSelectFragment.A0(this.f34148a);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public static final G A0(PremierAccessTicketSelectFragment premierAccessTicketSelectFragment) {
        List<InterfaceC4805a> listE = premierAccessTicketSelectFragment.Y().b().e();
        if (listE != null) {
            p283v8.d.c(premierAccessTicketSelectFragment.R(), new ActionCreate[]{premierAccessTicketSelectFragment.z0().n0(listE)}, null, null, 6, null);
        }
        if (premierAccessTicketSelectFragment.getCategoryType() == jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.f44177k) {
            O1.d.a(premierAccessTicketSelectFragment).L(R$id.action_premierAccessTicketSelectFragment_to_premierAccessSelectChildSeatFragment);
        } else {
            O1.d.a(premierAccessTicketSelectFragment).L(R$id.action_premierAccessTicketSelectFragment_to_premierAccessFacilitySelectFragment);
        }
        return G.f62060a;
    }

    @Override // O8.t
    public p283v8.d R() {
        p283v8.d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C4448t.w("dispatcher");
        return null;
    }

    @Override // O8.t
    public Ka.a<G> V() {
        return this.onNextStepClick;
    }

    @Override // p008a7.b, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        C4448t.f(context, "context");
        super.onAttach(context);
        Bundle arguments = getArguments();
        Object obj = arguments != null ? arguments.get("KEY_CATEGORY_TYPE") : null;
        u0(obj instanceof jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b ? (jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b) obj : null);
        w0(f.PREMIER_ACCESS);
    }

    @Override // O8.t, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        C4448t.f(view, "view");
        super.onViewCreated(view, savedInstanceState);
        U.x1(y0(), "DisneyPremierAccess_TicketSelect", null, 2, null);
        C4877d c4877d = C4877d.f51552a;
        Context contextRequireContext = requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        c4877d.k(contextRequireContext, EnumC4875b.PREMIER_ACCESS_SELECT_TICKET);
    }

    public final U y0() {
        U u10 = this.gaTracker;
        if (u10 != null) {
            return u10;
        }
        C4448t.w("gaTracker");
        return null;
    }

    public final O3 z0() {
        O3 o10 = this.sharedActionCreator;
        if (o10 != null) {
            return o10;
        }
        C4448t.w("sharedActionCreator");
        return null;
    }
}
