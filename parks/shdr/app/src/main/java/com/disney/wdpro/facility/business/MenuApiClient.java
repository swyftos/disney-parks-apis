package com.disney.wdpro.facility.business;

import com.disney.wdpro.facility.model.Menus;
import java.io.IOException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public interface MenuApiClient {

    public enum MealType {
        BREAKFAST("breakfast"),
        BRUNCH("brunch"),
        DINNER("dinner"),
        LOUNGE("lounge"),
        LUNCH("lunch"),
        SNACK("snack"),
        SPECIAL("special"),
        POOL_BAR("Pool Bar"),
        LATE_NIGHT_DINING("late night dining");

        final String parameterType;

        MealType(String str) {
            this.parameterType = str;
        }

        public static MealType fromName(String str) {
            if (str == null) {
                return null;
            }
            for (MealType mealType : values()) {
                if (mealType.parameterType.toLowerCase().equals(str.toLowerCase())) {
                    return mealType;
                }
            }
            return null;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.parameterType;
        }
    }

    Menus fetchMenusForFacility(String str, String str2, MealType mealType) throws IOException;
}
