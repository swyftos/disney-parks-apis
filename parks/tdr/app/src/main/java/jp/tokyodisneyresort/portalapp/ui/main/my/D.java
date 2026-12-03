package jp.tokyodisneyresort.portalapp.ui.main.my;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.utils.C1287j;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: MyRecyclerViewHolders.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fR\u001b\u0010\u0012\u001a\u00020\r8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/my/D;", "Landroidx/recyclerview/widget/RecyclerView$F;", "Landroid/view/View;", "view", "<init>", "(Landroid/view/View;)V", "Ljp/tokyodisneyresort/portalapp/ui/main/my/y$h;", "myPlanItem", "Lza/G;", "e", "(Ljp/tokyodisneyresort/portalapp/ui/main/my/y$h;)V", "g", "()V", "Ljp/tokyodisneyresort/portalapp/ui/main/my/MyPlanView;", "a", "Lza/k;", "f", "()Ljp/tokyodisneyresort/portalapp/ui/main/my/MyPlanView;", "myPlanView", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class D extends RecyclerView.F {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final p079za.k myPlanView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D(View view) {
        super(view);
        C1346t.f(view, "view");
        this.myPlanView = C1287j.f(this, R.id.my_plan_view);
    }

    public final void e(AbstractC1257y.h myPlanItem) {
        if (myPlanItem == null) {
            return;
        }
        f().setReservation(myPlanItem.getReservation());
    }

    public final MyPlanView f() {
        return (MyPlanView) this.myPlanView.getValue();
    }

    public final void g() {
        f().K();
    }
}
