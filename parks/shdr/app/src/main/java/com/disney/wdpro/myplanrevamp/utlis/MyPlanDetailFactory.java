package com.disney.wdpro.myplanrevamp.utlis;

import com.disney.wdpro.myplanrevamp.R;
import com.disney.wdpro.myplanrevamp.page_param.DetailBgHeightType;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007J\u0012\u0010\b\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/utlis/MyPlanDetailFactory;", "", "<init>", "()V", "getDetailBgHeightResId", "", "detailBgType", "Lcom/disney/wdpro/myplanrevamp/page_param/DetailBgHeightType;", "getCardMarginTopHeightResId", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MyPlanDetailFactory {
    public static final MyPlanDetailFactory INSTANCE = new MyPlanDetailFactory();

    private MyPlanDetailFactory() {
    }

    public static /* synthetic */ int getCardMarginTopHeightResId$default(MyPlanDetailFactory myPlanDetailFactory, DetailBgHeightType detailBgHeightType, int i, Object obj) {
        if ((i & 1) != 0) {
            detailBgHeightType = DetailBgHeightType.REDEMPTION;
        }
        return myPlanDetailFactory.getCardMarginTopHeightResId(detailBgHeightType);
    }

    public static /* synthetic */ int getDetailBgHeightResId$default(MyPlanDetailFactory myPlanDetailFactory, DetailBgHeightType detailBgHeightType, int i, Object obj) {
        if ((i & 1) != 0) {
            detailBgHeightType = DetailBgHeightType.REDEMPTION;
        }
        return myPlanDetailFactory.getDetailBgHeightResId(detailBgHeightType);
    }

    public final int getCardMarginTopHeightResId(DetailBgHeightType detailBgType) {
        return ((Number) MapsKt.mapOf(TuplesKt.to(DetailBgHeightType.NO_QR_CODE, Integer.valueOf(R.dimen.myplan_detail_card_bg_x_margin_height)), TuplesKt.to(DetailBgHeightType.STATIC_QR_CODE, Integer.valueOf(R.dimen.myplan_detail_card_bg_xx_margin_height)), TuplesKt.to(DetailBgHeightType.DYNAMIC_QR_CODE, Integer.valueOf(R.dimen.myplan_detail_card_bg_xxx_margin_height)), TuplesKt.to(DetailBgHeightType.REDEMPTION, Integer.valueOf(R.dimen.myplan_detail_card_bg_xxxx_margin_height))).getOrDefault(detailBgType, Integer.valueOf(R.dimen.myplan_detail_card_bg_xxxx_margin_height))).intValue();
    }

    public final int getDetailBgHeightResId(DetailBgHeightType detailBgType) {
        return ((Number) MapsKt.mapOf(TuplesKt.to(DetailBgHeightType.NO_QR_CODE, Integer.valueOf(R.dimen.myplan_detail_card_bg_x_height)), TuplesKt.to(DetailBgHeightType.STATIC_QR_CODE, Integer.valueOf(R.dimen.myplan_detail_card_bg_xx_height)), TuplesKt.to(DetailBgHeightType.DYNAMIC_QR_CODE, Integer.valueOf(R.dimen.myplan_detail_card_bg_xxx_height)), TuplesKt.to(DetailBgHeightType.REDEMPTION, Integer.valueOf(R.dimen.myplan_detail_card_bg_xxxx_height))).getOrDefault(detailBgType, Integer.valueOf(R.dimen.myplan_detail_card_bg_xxxx_height))).intValue();
    }
}
