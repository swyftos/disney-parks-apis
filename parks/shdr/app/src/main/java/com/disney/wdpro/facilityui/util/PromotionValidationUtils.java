package com.disney.wdpro.facilityui.util;

import android.text.TextUtils;
import com.disney.wdpro.facilityui.model.OldPromotion;
import com.disney.wdpro.facilityui.model.Premium;
import com.disney.wdpro.facilityui.model.Promotion;
import com.disney.wdpro.support.exception.ExceptionHandler;
import java.util.List;
import java.util.function.Predicate;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class PromotionValidationUtils {
    /* JADX INFO: renamed from: $r8$lambda$a71HJonrSmdRYgoNG1ep-Eh2fnk, reason: not valid java name */
    public static /* synthetic */ boolean m2182$r8$lambda$a71HJonrSmdRYgoNG1epEh2fnk(Premium premium) {
        try {
            if (TextUtils.isEmpty(premium.getPrice()) || Float.valueOf(premium.getPrice()).floatValue() <= 0.0f) {
                return !TextUtils.isEmpty(premium.getMinPrice()) && Float.valueOf(premium.getMinPrice()).floatValue() > 0.0f;
            }
            return true;
        } catch (Exception e) {
            ExceptionHandler.normal(e).handleException();
            return false;
        }
    }

    private static int getValidListSize(List<Premium> list) {
        if (list == null) {
            return 0;
        }
        return (int) list.stream().filter(new Predicate() { // from class: com.disney.wdpro.facilityui.util.PromotionValidationUtils$$ExternalSyntheticLambda0
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return PromotionValidationUtils.m2182$r8$lambda$a71HJonrSmdRYgoNG1epEh2fnk((Premium) obj);
            }
        }).count();
    }

    public static boolean isValid(OldPromotion oldPromotion) {
        if (oldPromotion != null) {
            return getValidListSize(oldPromotion.getFastPassList()) > 0 || getValidListSize(oldPromotion.getThemeParkList()) > 0;
        }
        return false;
    }

    public static boolean isValid(Promotion promotion) {
        if (promotion == null || promotion.getDisneyPremierAccess() == null) {
            return false;
        }
        return getValidListSize(promotion.getDisneyPremierAccess().getFastPassList()) > 0 || getValidListSize(promotion.getDisneyPremierAccess().getThemeParkList()) > 0;
    }
}
