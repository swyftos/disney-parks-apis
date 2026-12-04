package L8;

import U7.q1;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager.widget.ViewPager;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.utils.J0;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: PassInfo.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"LL8/d0;", "", "Landroid/view/View;", "cardView", "", "checkViewRatio", "(Landroid/view/View;)Z", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public interface d0 {

    /* JADX INFO: compiled from: PassInfo.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class a {
        private static boolean a(d0 d0Var, View view) {
            return ((float) view.getWidth()) / ((float) view.getHeight()) < 0.686f;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static void b(d0 d0Var, I8.q0 receiver, ViewPager viewPager) {
            C1346t.f(receiver, "$receiver");
            C1346t.f(viewPager, "viewPager");
            p079za.q<Integer, Integer> qVarA = J0.a(receiver);
            viewPager.setLayoutParams(new ConstraintLayout.b(qVarA.a().intValue(), qVarA.b().intValue()));
        }

        public static void c(d0 d0Var, View cardView, ViewPager viewPager) {
            C1346t.f(cardView, "cardView");
            C1346t.f(viewPager, "viewPager");
            if (a(d0Var, cardView)) {
                float width = (cardView.getWidth() * 500.0f) / 343.0f;
                ConstraintLayout.b layoutParams = viewPager.getLayoutParams();
                C1346t.d(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                ConstraintLayout.b bVar = layoutParams;
                bVar.U = (int) width;
                viewPager.setLayoutParams(bVar);
            }
        }

        public static void d(d0 d0Var, I8.q0 receiver, ConstraintLayout topLayout) {
            C1346t.f(receiver, "$receiver");
            C1346t.f(topLayout, "topLayout");
            q1.f(topLayout, 0, receiver.getResources().getDimensionPixelSize(R.dimen.common_tool_bar_height), 0, 0, 13, null);
        }
    }
}
