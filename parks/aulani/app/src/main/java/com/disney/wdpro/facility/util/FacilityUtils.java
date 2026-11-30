package com.disney.wdpro.facility.util;

import com.disney.wdpro.facility.model.FacilityDiscount;
import com.google.common.base.Splitter;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class FacilityUtils {
    private static final Pattern entityTypePattern = Pattern.compile(";entityType=([^;:]+)?");

    private FacilityUtils() {
    }

    public static String getTypeFromId(String str) {
        Matcher matcher = entityTypePattern.matcher(str);
        if (matcher.find()) {
            return matcher.group(1).toLowerCase();
        }
        return "";
    }

    public static FacilityDiscount.FacilityDiscountPercentage getFacilityDiscountPercentage(String str) {
        String str2;
        String str3;
        List listSplitToList = Splitter.on('-').trimResults().omitEmptyStrings().splitToList(str);
        if (listSplitToList.size() != 2) {
            str2 = "";
            str3 = "";
        } else {
            str2 = (String) listSplitToList.get(0);
            str3 = (String) listSplitToList.get(1);
        }
        return new FacilityDiscount.FacilityDiscountPercentage(str2, str3);
    }
}
