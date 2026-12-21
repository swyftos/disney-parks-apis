package K8;

import android.view.View;
import android.view.ViewGroup;
import jp.tokyodisneyresort.portalapp.R$drawable;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: FacilityDetailDividers.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a+\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroid/view/View;", "overviewLayout", "Landroid/view/ViewGroup;", "explanationItems", "", "note", "Lza/G;", "a", "(Landroid/view/View;Landroid/view/ViewGroup;Ljava/lang/String;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class F {
    public static final void a(View overviewLayout, ViewGroup viewGroup, String str) {
        View view;
        Ta.j<View> jVarA;
        C4448t.f(overviewLayout, "overviewLayout");
        if (viewGroup == null || (jVarA = p159m0.W.a(viewGroup)) == null) {
            view = null;
        } else {
            View view2 = null;
            for (View view3 : jVarA) {
                if (view3.getVisibility() == 0) {
                    view2 = view3;
                }
            }
            view = view2;
        }
        boolean z10 = str == null || str.length() == 0;
        overviewLayout.setBackgroundResource((view == null && z10) ? 0 : R$drawable.divider_line);
        if (!z10 || view == null) {
            return;
        }
        view.setBackground(null);
    }

    public static /* synthetic */ void b(View view, ViewGroup viewGroup, String str, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            viewGroup = null;
        }
        a(view, viewGroup, str);
    }
}
