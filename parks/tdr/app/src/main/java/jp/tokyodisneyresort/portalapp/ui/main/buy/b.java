package jp.tokyodisneyresort.portalapp.ui.main.buy;

import O7.o0;
import U7.J;
import U7.q1;
import android.widget.ImageView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import jp.tokyodisneyresort.portalapp.R;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;
import x7.D2;

/* JADX INFO: compiled from: RecommendGoodsCard.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/buy/b;", "", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public interface b {

    /* JADX INFO: compiled from: RecommendGoodsCard.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class a {
        public static void a(b bVar, D2 receiver, o0 recommendGoodsInfo) {
            C1346t.f(receiver, "$receiver");
            C1346t.f(recommendGoodsInfo, "recommendGoodsInfo");
            ImageView recommendGoodsImage = receiver.y;
            C1346t.e(recommendGoodsImage, "recommendGoodsImage");
            J.i(recommendGoodsImage, recommendGoodsInfo.c(), R.drawable.ic_itemnoimage, null, null, false, 28, null);
            receiver.z.setText(recommendGoodsInfo.d());
        }

        public static void b(b bVar, D2 receiver) {
            C1346t.f(receiver, "$receiver");
            ConstraintLayout container = receiver.x;
            C1346t.e(container, "container");
            q1.s(container, 85.1f);
        }

        public static void c(b bVar, D2 receiver) {
            C1346t.f(receiver, "$receiver");
            CardView card = receiver.w;
            C1346t.e(card, "card");
            q1.s(card, 85.1f);
        }
    }
}
