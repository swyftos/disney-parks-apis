package jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring;

import P8.t;
import android.content.Context;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.RefactoredFastPassTicketSelectFragment;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;
import p079za.G;
import v7.f;

/* JADX INFO: compiled from: RefactoredFastPassTicketSelectFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000b\u0010\fR\"\u0010\u0014\u001a\u00020\r8\u0016@\u0016X\u0097.¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R(\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00060\u00158\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/RefactoredFastPassTicketSelectFragment;", "LP8/t;", "<init>", "()V", "Landroid/content/Context;", "context", "Lza/G;", "onAttach", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "onActivityCreated", "(Landroid/os/Bundle;)V", "Lw8/d;", "n", "Lw8/d;", "S", "()Lw8/d;", "setDispatcher", "(Lw8/d;)V", "dispatcher", "Lkotlin/Function0;", "o", "LKa/a;", "X", "()LKa/a;", "setOnNextStepClick", "(LKa/a;)V", "onNextStepClick", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class RefactoredFastPassTicketSelectFragment extends t {

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    @o7.a
    public p066w8.d dispatcher;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private Ka.a<G> onNextStepClick = new Ka.a() { // from class: e9.O
        @Override // Ka.a
        public final Object invoke() {
            return RefactoredFastPassTicketSelectFragment.y0(this.a);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public static final G y0(RefactoredFastPassTicketSelectFragment refactoredFastPassTicketSelectFragment) {
        List listK;
        List list = (List) refactoredFastPassTicketSelectFragment.Z().b().e();
        f fVar = f.a;
        if (list != null) {
            listK = new ArrayList(C1321q.v(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                listK.add(((p8.a) it.next()).g().Zm());
            }
        } else {
            listK = C1321q.k();
        }
        fVar.H0(listK);
        P1.d.a(refactoredFastPassTicketSelectFragment).L(R.id.action_refactoredFastPassTicketSelectFragment_to_refactoredFastPassAttractionSelectFragment);
        return G.a;
    }

    @Override // P8.t
    public p066w8.d S() {
        p066w8.d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C1346t.w("dispatcher");
        return null;
    }

    @Override // P8.t
    public Ka.a<G> X() {
        return this.onNextStepClick;
    }

    @Override // P8.t
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        w7.b bVar = getCategoryType() == b.g ? w7.b.j2 : w7.b.I1;
        w7.d dVar = w7.d.a;
        Context contextRequireContext = requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        dVar.k(contextRequireContext, bVar);
    }

    public void onAttach(Context context) {
        C1346t.f(context, "context");
        super.onAttach(context);
        Bundle arguments = getArguments();
        Object obj = arguments != null ? arguments.get("key_category_type") : null;
        u0(obj instanceof b ? (b) obj : null);
    }
}
