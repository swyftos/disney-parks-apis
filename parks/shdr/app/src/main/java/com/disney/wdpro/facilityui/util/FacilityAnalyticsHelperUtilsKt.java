package com.disney.wdpro.facilityui.util;

import com.disney.wdpro.commons.utils.CollectionsUtils;
import com.disney.wdpro.facilityui.model.Description;
import com.disney.wdpro.facilityui.model.DescriptionDetail;
import com.disney.wdpro.facilityui.model.Premium;
import com.disney.wdpro.facilityui.model.ProcessedData;
import com.disney.wdpro.park.fragments.MyFavoriteFragment;
import com.disney.wdpro.profile_ui.utils.Constants;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0014\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u001a\u000e\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0001\u001a\u0010\u0010\u0007\u001a\u00020\u00012\b\u0010\b\u001a\u0004\u0018\u00010\u0001¨\u0006\t"}, d2 = {"getAnalyticsPromotionListInfo", "", "processedDataList", "", "Lcom/disney/wdpro/facilityui/model/ProcessedData;", "splitFacilityId", "facilityId", "formatEntityType", MyFavoriteFragment.MY_FAVORITE_FRAGMENT_ENTITY_TYPE, "facility-ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class FacilityAnalyticsHelperUtilsKt {
    public static final String formatEntityType(String str) {
        if (str == null || str.length() == 0) {
            return "";
        }
        return Regex.find$default(new Regex("^[A-Z][a-z]"), str, 0, 2, null) != null ? str : CollectionsKt.joinToString$default(StringsKt.split$default((CharSequence) str, new String[]{" "}, false, 0, 6, (Object) null), " ", null, null, 0, null, new Function1() { // from class: com.disney.wdpro.facilityui.util.FacilityAnalyticsHelperUtilsKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FacilityAnalyticsHelperUtilsKt.formatEntityType$lambda$1((String) obj);
            }
        }, 30, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence formatEntityType$lambda$1(String word) {
        Intrinsics.checkNotNullParameter(word, "word");
        String lowerCase = word.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (lowerCase.length() <= 0) {
            return lowerCase;
        }
        StringBuilder sb = new StringBuilder();
        char cCharAt = lowerCase.charAt(0);
        sb.append((Object) (Character.isLowerCase(cCharAt) ? CharsKt.titlecase(cCharAt) : String.valueOf(cCharAt)));
        String strSubstring = lowerCase.substring(1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        sb.append(strSubstring);
        return sb.toString();
    }

    public static final String getAnalyticsPromotionListInfo(List<? extends ProcessedData> processedDataList) {
        String string;
        String str;
        Intrinsics.checkNotNullParameter(processedDataList, "processedDataList");
        StringBuilder sb = new StringBuilder();
        int i = 1;
        for (ProcessedData processedData : processedDataList) {
            if (processedData.getData() != null) {
                Object data = processedData.getData();
                Intrinsics.checkNotNull(data, "null cannot be cast to non-null type kotlin.collections.List<com.disney.wdpro.facilityui.model.Premium>");
                List list = (List) data;
                if (!CollectionsUtils.isNullOrEmpty(list)) {
                    Premium premium = (Premium) list.get(0);
                    if ((premium != null ? premium.getDescription() : null) != null) {
                        Description description = premium.getDescription();
                        Intrinsics.checkNotNull(description);
                        if (description.getTitle() != null) {
                            Description description2 = premium.getDescription();
                            Intrinsics.checkNotNull(description2);
                            DescriptionDetail title = description2.getTitle();
                            Intrinsics.checkNotNull(title);
                            if (title.getText() != null) {
                                sb.append(i);
                                sb.append(":");
                                Description description3 = premium.getDescription();
                                Intrinsics.checkNotNull(description3);
                                DescriptionDetail title2 = description3.getTitle();
                                Intrinsics.checkNotNull(title2);
                                sb.append(title2.getText());
                                sb.append(",");
                                i++;
                            }
                        }
                    }
                }
            }
        }
        if (sb.length() > 0) {
            string = sb.substring(0, sb.length() - 1);
            str = "substring(...)";
        } else {
            string = sb.toString();
            str = "toString(...)";
        }
        Intrinsics.checkNotNullExpressionValue(string, str);
        return string;
    }

    public static final String splitFacilityId(String facilityId) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        if (!StringsKt.contains$default((CharSequence) facilityId, (CharSequence) Constants.SEMICOLON_STRING, false, 2, (Object) null)) {
            return facilityId;
        }
        String strSubstring = facilityId.substring(0, StringsKt.indexOf$default((CharSequence) facilityId, Constants.SEMICOLON_STRING, 0, false, 6, (Object) null));
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }
}
