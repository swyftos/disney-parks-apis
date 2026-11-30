package com.disney.wdpro.facialpass.Utils;

import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.facialpass.FacialPassConstants;
import com.disney.wdpro.facialpass.service.models.AnnualPass;
import com.disney.wdpro.facialpass.service.models.PassActivateResult;
import com.disney.wdpro.facialpass.service.models.tms.AnnualPassInfo;
import com.disney.wdpro.facialpass.service.models.tms.AnnualPassOptInInfo;
import com.google.common.collect.Maps;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class FacialAnalyticsUtils {
    public static final String ACTION_ACTIVATE_AGAIN = "ActivateAgain";
    public static final String ACTION_ACTIVATE_NEXT_PASS = "ActivateNextPass";
    public static final String ACTION_BACK = "Back";
    public static final String ACTION_DISMISS = "Dismiss";
    public static final String ACTION_GO_TO_MY_TICKETS = "GoToMyTickets";
    public static final String ACTION_MY_TICKETS = "MyTickets";
    public static final String ACTION_NO_GO_BACK = "NoGoBack";
    public static final String ACTION_PARTY_CONTINUE = "PartyContinue";
    public static final String ACTION_RETAKE_PHOTO = "RetakePhoto";
    public static final String ACTION_SWITCH_CAMERA = "SwitchCamera";
    public static final String ACTION_YES_CANCEL = "YesCancel";
    public static final String ACTIVATED = "Activated:";
    public static final String ANALYTICS_FAILURE_AND_REACTIVATE = "tools/ticketsandpasses/apactivation/failureandreactivate";
    public static final String ANALYTICS_ID_TYPE_GOVID = "GovID";
    public static final String ANALYTICS_ID_TYPE_Travel_Permit = "TravelPermit";
    public static final String ANALYTICS_OPT_IN_PHOTO_GUIDE_LINE = "tools/ticketsandpasses/facialoptin/photoguidelines";
    public static final String ANALYTICS_OPT_IN_TAKE_PROFILE_PHOTO = "tools/ticketsandpasses/facialoptin/takeprofilephoto";
    public static final String ANALYTICS_OPT_IN_UPLOAD_PHOTO = "tools/ticketsandpasses/facialoptin/uploadphoto";
    public static final String ANALYTICS_OPT_OUT_PHOTO_GUIDE_LINE = "tools/ticketsandpasses/facialoptout/photoguidelines";
    public static final String ANALYTICS_OPT_OUT_TAKE_PROFILE_PHOTO = "tools/ticketsandpasses/facialoptout/takeprofilephoto";
    public static final String ANALYTICS_OPT_OUT_UPLOAD_PHOTO = "tools/ticketsandpasses/facialoptout/uploadphoto";
    public static final String ANALYTICS_PRICE = "0.00";
    public static final String ANALYTICS_PRODUCTS = "&&products";
    public static final String ANALYTICS_PRODUCT_STRING_FORMAT = "%1$s;%2$s;%3$s;%4$s";
    public static final String ANALYTICS_PRODUCT_TYPE = "Annual Pass";
    public static final String ANALYTICS_SEARCH_PARTY_SIZE = "search.partysize";
    public static final String ANALYTICS_STATE_HELP = "tools/ticketsandpasses/apactivation/help";
    public static final String ANALYTICS_STATE_ID_INFO = "tools/ticketsandpasses/apactivation/idinfo";
    public static final String ANALYTICS_STATE_PERMISSIONS_LEARN_MORE = "tools/ticketsandpasses/apactivation/frpermission";
    public static final String ANALYTICS_STATE_PHOTO_GUIDE_LINES = "tools/ticketsandpasses/apactivation/photoguidelines";
    public static final String ANALYTICS_STATE_SCAN_GOV_ID = "tools/ticketsandpasses/apactivation/scangovid";
    public static final String ANALYTICS_STATE_SCAN_PASSPORT = "tools/ticketsandpasses/apactivation/scanpassport";
    public static final String ANALYTICS_STATE_SUCCESS = "tools/ticketsandpasses/apactivation/success";
    public static final String ANALYTICS_STATE_SUCCESS_AND_NEXT = "tools/ticketsandpasses/apactivation/successandnext";
    public static final String ANALYTICS_STATE_TAKE_PROFILE_PHOTO = "tools/ticketsandpasses/apactivation/takeprofilephoto";
    public static final String ANALYTICS_STATE_UOLOAD_PHOTO = "tools/ticketsandpasses/apactivation/uploadphoto";
    public static final String ANALYTICS_TOTAL_PARTY_SIZE = "total.partysize";
    public static final String AP_STATUS = "ap.status";
    public static final String ID_TYPE = "id.type";
    public static final String LINK_CATEGORY = "link.category";
    public static final String UNACTIVATED = "Unactivated:";
    public static final String VISUAL_ID = "visualid";
    public static final String APACTIVATION = "APActivation";
    public static final Map.Entry<String, String> LINK_CATEGORY_APACTIVATION = Maps.immutableEntry("link.category", APACTIVATION);
    public static final String APACTIVATION_SUCCESS = "APActivationSuccess";
    public static final Map.Entry<String, String> LINK_CATEGORY_APACTIVATION_SUCCESS = Maps.immutableEntry("link.category", APACTIVATION_SUCCESS);
    public static final String APACTIVATION_FAILURE = "APActivationFailure";
    public static final Map.Entry<String, String> LINK_CATEGORY_APACTIVATION_FAILURE = Maps.immutableEntry("link.category", APACTIVATION_FAILURE);
    public static final String FR_OPT_IN = "FROptIn";
    public static final Map.Entry<String, String> LINK_CATEGORY_APACTIVATION_FROPTIN = Maps.immutableEntry("link.category", FR_OPT_IN);
    public static final String FR_OPT_IN_FAILURE = "FROptInFailure";
    public static final Map.Entry<String, String> LINK_CATEGORY_APACTIVATION_FAILURE_FROPTIN = Maps.immutableEntry("link.category", FR_OPT_IN_FAILURE);
    public static final String FR_OPT_OUT = "FROptOut";
    public static final Map.Entry<String, String> LINK_CATEGORY_APACTIVATION_FROPTOUT = Maps.immutableEntry("link.category", FR_OPT_OUT);
    public static final String FR_OPT_OUT_FAILURE = "FROptOutFailure";
    public static final Map.Entry<String, String> LINK_CATEGORY_APACTIVATION_FAILURE_FROPTOUT = Maps.immutableEntry("link.category", FR_OPT_OUT_FAILURE);

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> String getAnalyticsProductString(T t) {
        StringBuilder sb = new StringBuilder();
        if (t instanceof AnnualPass) {
            sb.append(getAnalyticsProductString(((AnnualPass) t).getSku(), 1));
        } else if (t instanceof AnnualPassInfo) {
            sb.append(getAnalyticsProductString(((AnnualPassInfo) t).getSku(), 1));
        } else if (t instanceof PassActivateResult) {
            sb.append(getAnalyticsProductString(((PassActivateResult) t).getAnnualPass().getSku(), 1));
        } else if (t instanceof AnnualPassOptInInfo) {
            sb.append(getAnalyticsProductString(((AnnualPassOptInInfo) t).getSku(), 1));
        }
        return sb.toString();
    }

    public static String getAnalyticsProductString(String str, int i) {
        return String.format(ANALYTICS_PRODUCT_STRING_FORMAT, ANALYTICS_PRODUCT_TYPE, str, Integer.valueOf(i), ANALYTICS_PRICE);
    }

    public static <T> String getAnalyticsProductsString(List<T> list) {
        StringBuilder sb = new StringBuilder();
        HashMap map = new HashMap();
        for (T t : list) {
            String sku = t instanceof AnnualPass ? ((AnnualPass) t).getSku() : ((AnnualPassInfo) t).getSku();
            if (map.containsKey(sku)) {
                map.put(sku, Integer.valueOf(((Integer) map.remove(sku)).intValue() + 1));
            } else {
                map.put(sku, 1);
            }
        }
        for (String str : map.keySet()) {
            if (sb.length() > 0) {
                sb.append(",");
            }
            sb.append(getAnalyticsProductString(str, ((Integer) map.get(str)).intValue()));
        }
        return sb.toString();
    }

    public static String getApStatusString(int i, int i2) {
        StringBuilder sb = new StringBuilder();
        sb.append(ACTIVATED + i2);
        sb.append(",");
        sb.append(UNACTIVATED + (i - i2));
        return sb.toString();
    }

    public static Map.Entry<String, String> getLinkCategory(boolean z, boolean z2) {
        if (z) {
            return LINK_CATEGORY_APACTIVATION_FROPTOUT;
        }
        return z2 ? LINK_CATEGORY_APACTIVATION_FROPTIN : LINK_CATEGORY_APACTIVATION;
    }

    private static String getTrackIdType(String str) {
        return FacialPassConstants.RegisterType.isMatch(str, FacialPassConstants.RegisterType.ID_CARD) ? ANALYTICS_ID_TYPE_GOVID : str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> void trackState(AnalyticsHelper analyticsHelper, T t, int i, int i2, String str, String str2, String str3) {
        Map defaultContext = analyticsHelper.getDefaultContext();
        defaultContext.put("&&products", getAnalyticsProductString(t));
        if (t instanceof AnnualPass) {
            defaultContext.put("visualid", ((AnnualPass) t).getVisualId());
            defaultContext.put(ID_TYPE, getTrackIdType(str));
        } else if (t instanceof PassActivateResult) {
            PassActivateResult passActivateResult = (PassActivateResult) t;
            defaultContext.put("visualid", passActivateResult.getAnnualPass().getVisualId());
            defaultContext.put(ID_TYPE, passActivateResult.isTravelPermit() ? ANALYTICS_ID_TYPE_Travel_Permit : passActivateResult.getRegisteredIdType(true));
        }
        defaultContext.put(ANALYTICS_SEARCH_PARTY_SIZE, String.valueOf(i));
        defaultContext.put(AP_STATUS, getApStatusString(i, i2));
        analyticsHelper.trackStateWithSTEM(str2, str3, defaultContext);
    }
}
