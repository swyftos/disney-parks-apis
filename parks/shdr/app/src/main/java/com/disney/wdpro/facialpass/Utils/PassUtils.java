package com.disney.wdpro.facialpass.Utils;

import android.content.Context;
import android.text.TextUtils;
import com.disney.wdpro.facialpass.FacialPassConstants;
import com.disney.wdpro.facialpass.R;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class PassUtils {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static FacialPassConstants.AgeGroupMatchResult getAgeGroupMatchResult(String str, String str2) {
        FacialPassConstants.AgeGroupMatchResult ageGroupMatchResult = FacialPassConstants.AgeGroupMatchResult.SUCCESS;
        if (!FacialPassConstants.AgeGroup.DISABLED.equalsIgnoreCase(str)) {
            if (TextUtils.isEmpty(str)) {
                str = "standard";
            }
            if (TextUtils.isEmpty(str2)) {
                str2 = FacialPassConstants.AgeGroup.ADULT;
            }
            if (!FacialPassConstants.AgeGroup.KID.equalsIgnoreCase(str2)) {
                if (!str.equalsIgnoreCase(str2)) {
                    switch (str) {
                        case "senior":
                        case "child":
                            return FacialPassConstants.AgeGroupMatchResult.REMIND_BLOCK;
                        case "adult":
                            return FacialPassConstants.AgeGroupMatchResult.REMIND_NOT_BLOCK;
                        case "discount":
                            if (FacialPassConstants.AgeGroup.ADULT.equalsIgnoreCase(str2)) {
                                return FacialPassConstants.AgeGroupMatchResult.REMIND_BLOCK;
                            }
                            break;
                        case "standard":
                            if (!FacialPassConstants.AgeGroup.ADULT.equalsIgnoreCase(str2)) {
                                return FacialPassConstants.AgeGroupMatchResult.REMIND_NOT_BLOCK;
                            }
                            break;
                    }
                }
            } else {
                return FacialPassConstants.AgeGroupMatchResult.REMIND_NOT_BLOCK;
            }
        }
        return ageGroupMatchResult;
    }

    public static String getSpecialAgeGroupName(String str, Context context, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        str.getClass();
        if (str.equals(FacialPassConstants.AgeGroup.ADULT) || str.equals("standard")) {
            return z ? context.getString(R.string.real_name_pass_age_group_standard) : context.getString(R.string.pass_age_group_standard);
        }
        return context.getString(R.string.pass_age_group_selected);
    }
}
