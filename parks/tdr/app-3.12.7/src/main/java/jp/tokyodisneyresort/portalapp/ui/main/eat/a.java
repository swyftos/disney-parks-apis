package jp.tokyodisneyresort.portalapp.ui.main.eat;

import android.widget.ImageView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import jp.tokyodisneyresort.portalapp.R$drawable;
import jp.tokyodisneyresort.portalapp.domain.data.RecommendFoodsInfo;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p256t7.AbstractC5104x2;
import p311xa.K;
import p311xa.s1;

/* JADX INFO: compiled from: RecommendFoodsCard.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/eat/a;", "", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface a {

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.main.eat.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: RecommendFoodsCard.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class C0393a {
        public static void a(a aVar, AbstractC5104x2 receiver, RecommendFoodsInfo recommendFoodsInfo) {
            C4448t.f(receiver, "$receiver");
            C4448t.f(recommendFoodsInfo, "recommendFoodsInfo");
            ImageView recommendFoodsImage = receiver.f54310y;
            C4448t.e(recommendFoodsImage, "recommendFoodsImage");
            K.i(recommendFoodsImage, recommendFoodsInfo.Jn(), R$drawable.ic_item_eating_noimage_4_3, null, null, false, 28, null);
        }

        public static void b(a aVar, AbstractC5104x2 receiver) {
            C4448t.f(receiver, "$receiver");
            ConstraintLayout container = receiver.f54309x;
            C4448t.e(container, "container");
            s1.s(container, 64.0f);
        }

        public static void c(a aVar, AbstractC5104x2 receiver) {
            C4448t.f(receiver, "$receiver");
            CardView card = receiver.f54308w;
            C4448t.e(card, "card");
            s1.s(card, 64.0f);
        }
    }
}
