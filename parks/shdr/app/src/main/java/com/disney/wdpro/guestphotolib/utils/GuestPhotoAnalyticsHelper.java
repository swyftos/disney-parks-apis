package com.disney.wdpro.guestphotolib.utils;

import android.content.res.Resources;
import android.text.TextUtils;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.guestphotolib.GuestPhotoLauncher;
import com.disney.wdpro.guestphotolib.R;
import com.disney.wdpro.guestphotolib.model.GuestPhotoMemberModel;
import com.google.common.collect.Maps;
import java.util.EnumMap;
import java.util.Map;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class GuestPhotoAnalyticsHelper {
    private AnalyticsHelper analyticsHelper;
    private Map<GuestPhotoLauncher.PhotoEntryType, String> viewPhotoAnalyticsStateTypeMap = createViewPhotoAnalyticsStateTypeMap();
    private Map<GuestPhotoLauncher.PhotoEntryType, String> editNameAnalyticsStateTypeMap = createEditNameAnalyticsStateTypeMap();
    private Map<GuestPhotoLauncher.PhotoEntryType, String> analyticsCategoryTypeMap = createAnalyticsCategoryTypeMap();

    @Inject
    public GuestPhotoAnalyticsHelper(AnalyticsHelper analyticsHelper) {
        this.analyticsHelper = analyticsHelper;
    }

    private Map<GuestPhotoLauncher.PhotoEntryType, String> createAnalyticsCategoryTypeMap() {
        EnumMap enumMapNewEnumMap = Maps.newEnumMap(GuestPhotoLauncher.PhotoEntryType.class);
        enumMapNewEnumMap.put(GuestPhotoLauncher.PhotoEntryType.MY_PLAN, GuestPhotoAnalyticsConstants.MY_PLANS_LINK_CATEGORY);
        enumMapNewEnumMap.put(GuestPhotoLauncher.PhotoEntryType.TICKET_AND_PASSES, GuestPhotoAnalyticsConstants.TICKET_AND_PASSES_LINK_CATEGORY);
        enumMapNewEnumMap.put(GuestPhotoLauncher.PhotoEntryType.FP, "FastPass");
        enumMapNewEnumMap.put(GuestPhotoLauncher.PhotoEntryType.DPA, GuestPhotoAnalyticsConstants.FASTPASS_FP_PREMIUM_LINK_CATEGORY);
        enumMapNewEnumMap.put(GuestPhotoLauncher.PhotoEntryType.HARMONY, GuestPhotoAnalyticsConstants.HARMONY_LINK_CATEGORY);
        return enumMapNewEnumMap;
    }

    private Map<GuestPhotoLauncher.PhotoEntryType, String> createEditNameAnalyticsStateTypeMap() {
        EnumMap enumMapNewEnumMap = Maps.newEnumMap(GuestPhotoLauncher.PhotoEntryType.class);
        enumMapNewEnumMap.put(GuestPhotoLauncher.PhotoEntryType.MY_PLAN, "tools/ticketsandpasses/nameticket");
        enumMapNewEnumMap.put(GuestPhotoLauncher.PhotoEntryType.TICKET_AND_PASSES, "tools/ticketsandpasses/nameticket");
        enumMapNewEnumMap.put(GuestPhotoLauncher.PhotoEntryType.FP, GuestPhotoAnalyticsConstants.EDIT_FP_NAME_TICKET_STATE);
        enumMapNewEnumMap.put(GuestPhotoLauncher.PhotoEntryType.DPA, GuestPhotoAnalyticsConstants.EDIT_DPA_NAME_TICKET_STATE);
        enumMapNewEnumMap.put(GuestPhotoLauncher.PhotoEntryType.HARMONY, GuestPhotoAnalyticsConstants.EDIT_HARMONY_STATE);
        return enumMapNewEnumMap;
    }

    private Map<GuestPhotoLauncher.PhotoEntryType, String> createViewPhotoAnalyticsStateTypeMap() {
        EnumMap enumMapNewEnumMap = Maps.newEnumMap(GuestPhotoLauncher.PhotoEntryType.class);
        enumMapNewEnumMap.put(GuestPhotoLauncher.PhotoEntryType.MY_PLAN, "tools/fastpass/viewphoto");
        enumMapNewEnumMap.put(GuestPhotoLauncher.PhotoEntryType.TICKET_AND_PASSES, GuestPhotoAnalyticsConstants.VIEW_PHOTO_TICKETS_AND_PASSES_STATE);
        enumMapNewEnumMap.put(GuestPhotoLauncher.PhotoEntryType.FP, "tools/fastpass/viewphoto");
        enumMapNewEnumMap.put(GuestPhotoLauncher.PhotoEntryType.DPA, GuestPhotoAnalyticsConstants.VIEW_PHOTO_FP_PREMIUM_STATE);
        enumMapNewEnumMap.put(GuestPhotoLauncher.PhotoEntryType.HARMONY, GuestPhotoAnalyticsConstants.VIEW_PHOTO_HARMONY_STATE);
        return enumMapNewEnumMap;
    }

    public static String getAnalyticsNameValue(String str, String str2) {
        return (TextUtils.isEmpty(str) || str.trim().contains(str2)) ? "0" : "1";
    }

    private String getDefaultIDEnding(Resources resources) {
        return resources.getString(R.string.guest_photo_id_ending_in);
    }

    private String upperCaseFirstChar(String str) {
        char[] charArray = str.toCharArray();
        char c = charArray[0];
        if (c >= 'a' && c <= 'z') {
            charArray[0] = (char) (c - ' ');
        }
        return new String(charArray);
    }

    public String getAnalyticsCategoryByType(GuestPhotoLauncher.PhotoEntryType photoEntryType) {
        return this.analyticsCategoryTypeMap.get(photoEntryType);
    }

    public String getEditNameAnalyticsStateByType(GuestPhotoLauncher.PhotoEntryType photoEntryType) {
        return this.editNameAnalyticsStateTypeMap.get(photoEntryType);
    }

    public String getViewPhotoAnalyticsStateTypeMap(GuestPhotoLauncher.PhotoEntryType photoEntryType) {
        return this.viewPhotoAnalyticsStateTypeMap.get(photoEntryType);
    }

    public void sendAnalyticsData(GuestPhotoMemberModel guestPhotoMemberModel, String str, String str2, Resources resources) {
        Map defaultContext = this.analyticsHelper.getDefaultContext();
        if (!TextUtils.isEmpty(guestPhotoMemberModel.getAnalyticsProductString())) {
            defaultContext.put("&&products", guestPhotoMemberModel.getAnalyticsProductString());
        }
        defaultContext.put("visualid", guestPhotoMemberModel.getId());
        defaultContext.put(GuestPhotoAnalyticsConstants.TICKETS_TYPE, guestPhotoMemberModel.getTicketType().getFirstUpperTicketType());
        defaultContext.put("name", getAnalyticsNameValue(guestPhotoMemberModel.getFullName(), getDefaultIDEnding(resources)));
        defaultContext.put("link.category", str);
        this.analyticsHelper.trackStateWithSTEM(str2, getClass().toString(), defaultContext);
    }

    public void trackEditNamePageView() {
        this.analyticsHelper.trackEvent("page_view", Maps.immutableEntry("screen_type", "myplan"), Maps.immutableEntry("page_name", GuestPhotoAnalyticsConstants.VALUE_EDIT_NICKNAME));
    }

    public void trackState(String str, String str2, String str3, String str4, String str5, String str6, Resources resources, boolean z) {
        Map defaultContext = this.analyticsHelper.getDefaultContext();
        if (!TextUtils.isEmpty(str)) {
            defaultContext.put("&&products", str);
        }
        defaultContext.put("visualid", str4);
        defaultContext.put("link.category", str2);
        defaultContext.put(GuestPhotoAnalyticsConstants.TICKETS_TYPE, upperCaseFirstChar(str5));
        defaultContext.put("name", getAnalyticsNameValue(str6, getDefaultIDEnding(resources)));
        if (!z) {
            defaultContext.put("alert.message", resources.getString(R.string.guest_photo_error_banner_conflicts_message));
            defaultContext.put(GuestPhotoAnalyticsConstants.ALERT_TITLE, resources.getString(R.string.guest_photo_error_banner_conflicts_header));
        }
        this.analyticsHelper.trackStateWithSTEM(str3, getClass().getSimpleName(), defaultContext);
    }
}
