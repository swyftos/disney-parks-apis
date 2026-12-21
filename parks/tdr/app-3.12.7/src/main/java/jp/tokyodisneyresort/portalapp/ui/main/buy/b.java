package jp.tokyodisneyresort.portalapp.ui.main.buy;

import L7.RecommendGoodsInfo;
import android.widget.ImageView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import jp.tokyodisneyresort.portalapp.R$drawable;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p256t7.B2;
import p311xa.K;
import p311xa.s1;

/* JADX INFO: compiled from: RecommendGoodsCard.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/buy/b;", "", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface b {

    /* JADX INFO: compiled from: RecommendGoodsCard.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        public static void a(b bVar, B2 receiver, RecommendGoodsInfo recommendGoodsInfo) {
            C4448t.f(receiver, "$receiver");
            C4448t.f(recommendGoodsInfo, "recommendGoodsInfo");
            ImageView recommendGoodsImage = receiver.f51942y;
            C4448t.e(recommendGoodsImage, "recommendGoodsImage");
            K.i(recommendGoodsImage, recommendGoodsInfo.getImageUrl(), R$drawable.ic_itemnoimage, null, null, false, 28, null);
            receiver.f51943z.setText(recommendGoodsInfo.getName());
        }

        public static void b(b bVar, B2 receiver) {
            C4448t.f(receiver, "$receiver");
            ConstraintLayout container = receiver.f51941x;
            C4448t.e(container, "container");
            s1.s(container, 85.1f);
        }

        public static void c(b bVar, B2 receiver) {
            C4448t.f(receiver, "$receiver");
            CardView card = receiver.f51940w;
            C4448t.e(card, "card");
            s1.s(card, 85.1f);
        }
    }
}
