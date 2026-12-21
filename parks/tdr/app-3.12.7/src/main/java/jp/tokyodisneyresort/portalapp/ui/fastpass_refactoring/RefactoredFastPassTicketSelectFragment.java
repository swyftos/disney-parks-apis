package jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring;

import O8.t;
import android.content.Context;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.RefactoredFastPassTicketSelectFragment;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p205p8.InterfaceC4805a;
import p230r7.g;
import p243s7.C4877d;
import p243s7.EnumC4875b;
import p337za.G;

/* JADX INFO: compiled from: RefactoredFastPassTicketSelectFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000b\u0010\fR\"\u0010\u0014\u001a\u00020\r8\u0016@\u0016X\u0097.¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R(\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00060\u00158\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/RefactoredFastPassTicketSelectFragment;", "LO8/t;", "<init>", "()V", "Landroid/content/Context;", "context", "Lza/G;", "onAttach", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "onActivityCreated", "(Landroid/os/Bundle;)V", "Lv8/d;", "n", "Lv8/d;", "R", "()Lv8/d;", "setDispatcher", "(Lv8/d;)V", "dispatcher", "Lkotlin/Function0;", "o", "LKa/a;", "V", "()LKa/a;", "setOnNextStepClick", "(LKa/a;)V", "onNextStepClick", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RefactoredFastPassTicketSelectFragment extends t {

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public p283v8.d dispatcher;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private Ka.a<G> onNextStepClick = new Ka.a() { // from class: d9.O
        @Override // Ka.a
        public final Object invoke() {
            return RefactoredFastPassTicketSelectFragment.y0(this.f32877a);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public static final G y0(RefactoredFastPassTicketSelectFragment refactoredFastPassTicketSelectFragment) {
        List<String> listK;
        List<InterfaceC4805a> listE = refactoredFastPassTicketSelectFragment.Y().b().e();
        g gVar = g.f51057a;
        if (listE != null) {
            listK = new ArrayList<>(C4423q.v(listE, 10));
            Iterator<T> it = listE.iterator();
            while (it.hasNext()) {
                listK.add(((InterfaceC4805a) it.next()).getTicket().Fn());
            }
        } else {
            listK = C4423q.k();
        }
        gVar.H0(listK);
        O1.d.a(refactoredFastPassTicketSelectFragment).L(R$id.action_refactoredFastPassTicketSelectFragment_to_refactoredFastPassAttractionSelectFragment);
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

    @Override // O8.t, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        EnumC4875b enumC4875b = getCategoryType() == b.f44173g ? EnumC4875b.STANDBY_PASS_ATTRACTION_SELECT_TICKET : EnumC4875b.STANDBY_PASS_SELECT_TICKET;
        C4877d c4877d = C4877d.f51552a;
        Context contextRequireContext = requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        c4877d.k(contextRequireContext, enumC4875b);
    }

    @Override // p008a7.b, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        C4448t.f(context, "context");
        super.onAttach(context);
        Bundle arguments = getArguments();
        Object obj = arguments != null ? arguments.get("key_category_type") : null;
        u0(obj instanceof b ? (b) obj : null);
    }
}
