package com.disney.wdpro.secommerce.analytics.manager;

import android.text.TextUtils;
import com.disney.wdpro.analytics.i;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.utils.d;
import com.disney.wdpro.secommerce.SpecialEventCommerceConstants;
import com.disney.wdpro.secommerce.analytics.AnalyticsContextData;
import com.disney.wdpro.secommerce.analytics.TrackActions;
import com.disney.wdpro.secommerce.analytics.TrackStates;
import com.disney.wdpro.secommerce.mvp.models.AgeGroup;
import com.disney.wdpro.secommerce.ui.model.BrickItem;
import com.disney.wdpro.secommerce.ui.model.PricePerAgeGroup;
import java.math.BigDecimal;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class SpecialEventsListAnalyticsManager extends SpecialEventsBaseAnalyticsManager {
    private static final String TAG = "SpecialEventsListAnalyticsManager";

    public SpecialEventsListAnalyticsManager(k kVar) {
        super(kVar, TrackStates.SPECIAL_EVENTS_LIST_STEM, TAG);
    }

    protected String buildProductString(String str, List<BrickItem> list) {
        List<PricePerAgeGroup> list2;
        StringBuilder sb = new StringBuilder();
        if (list != null) {
            for (BrickItem brickItem : list) {
                BigDecimal price = BigDecimal.ZERO;
                if (!d.b(brickItem.getLowestPricesByAffiliationMap()) && (list2 = brickItem.getLowestPricesByAffiliationMap().get(str)) != null) {
                    for (PricePerAgeGroup pricePerAgeGroup : list2) {
                        if (pricePerAgeGroup.getAgeGroup().equalsIgnoreCase(AgeGroup.ADULT.getName())) {
                            price = pricePerAgeGroup.getPrice();
                            break;
                        }
                    }
                }
                if (sb.length() != 0) {
                    sb.append(",");
                }
                sb.append(SpecialEventCommerceConstants.PRODUCT_STRING_JOINER_TIX);
                sb.append(brickItem.getEventName());
                sb.append(SpecialEventCommerceConstants.PRODUCT_STRING_JOINER_SEMI_COLON);
                sb.append(price);
            }
        }
        return sb.toString();
    }

    public void trackActionChooseEvent(String str) {
        this.analyticsHelper.b(String.format(TrackActions.CHOOSE_EVENT_ACTION, str), new i(false).d(AnalyticsContextData.LINK_CATEGORY_SPECIAL_EVENTS_LIST).d(AnalyticsContextData.getDetailPageName(str)).f());
    }

    public void trackStateLanding(List<String> list, boolean z) {
        i iVarD = new i(false).d(AnalyticsContextData.getAffiliations(TextUtils.join(",", list))).d(AnalyticsContextData.getProductString(buildProductStringBasic()));
        if (z) {
            iVarD.b(AnalyticsContextData.ANALYTICS_CHAT_OPTION, 1);
        }
        this.analyticsHelper.d(getPageStem(), getCallingPageName(), iVarD.f());
    }
}
