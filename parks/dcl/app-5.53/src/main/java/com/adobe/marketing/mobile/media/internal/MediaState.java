package com.adobe.marketing.mobile.media.internal;

import com.adobe.marketing.mobile.MobilePrivacyStatus;
import com.adobe.marketing.mobile.VisitorID;
import com.adobe.marketing.mobile.analytics.internal.AnalyticsConstants;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.util.DataReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
class MediaState {
    private static final String LOG_TAG = "MediaState";
    private String aid;
    private String analyticsRsid;
    private String analyticsTrackingServer;
    private String assuranceIntegrationId;
    private String blob;
    private Integer locHint;
    private String mcOrgId;
    private String mcid;
    private String mediaAppVersion;
    private String mediaCollectionServer;
    private String mediaOvp;
    private String mediaTrackingServer;
    private String vid;
    private MobilePrivacyStatus privacyStatus = MobilePrivacyStatus.UNKNOWN;
    private final boolean ssl = true;
    private boolean mediaDebugLogging = false;
    private String mediaChannel = AnalyticsConstants.ANALYTICS_REQUEST_PRIVACY_MODE_UNKNOWN;
    private String mediaPlayerName = AnalyticsConstants.ANALYTICS_REQUEST_PRIVACY_MODE_UNKNOWN;
    private List<VisitorID> visitorCustomerIDs = new ArrayList();
    private final Object mutex = new Object();

    MediaState() {
    }

    public void notifyMobileStateChanges(String str, Map<String, Object> map) {
        synchronized (this.mutex) {
            try {
                if (map == null) {
                    return;
                }
                if (str.equals("com.adobe.module.configuration")) {
                    String strOptString = DataReader.optString(map, "global.privacy", (String) null);
                    if (isValidString(strOptString)) {
                        this.privacyStatus = MobilePrivacyStatus.fromString(strOptString);
                    }
                    String strOptString2 = DataReader.optString(map, "experienceCloud.org", (String) null);
                    if (isValidString(strOptString2)) {
                        this.mcOrgId = strOptString2;
                    }
                    String strOptString3 = DataReader.optString(map, AnalyticsConstants.EventDataKeys.Configuration.ANALYTICS_CONFIG_REPORT_SUITES, (String) null);
                    if (isValidString(strOptString3)) {
                        this.analyticsRsid = strOptString3;
                    }
                    String strOptString4 = DataReader.optString(map, AnalyticsConstants.EventDataKeys.Configuration.ANALYTICS_CONFIG_SERVER, (String) null);
                    if (isValidString(strOptString4)) {
                        this.analyticsTrackingServer = strOptString4;
                    }
                    String strOptString5 = DataReader.optString(map, "media.trackingServer", (String) null);
                    if (isValidString(strOptString5)) {
                        this.mediaTrackingServer = strOptString5;
                    }
                    String strOptString6 = DataReader.optString(map, "media.collectionServer", (String) null);
                    if (isValidString(strOptString6)) {
                        this.mediaCollectionServer = strOptString6;
                    }
                    if (!isValidString(this.mediaCollectionServer)) {
                        Log.warning("Media", LOG_TAG, "Configuration for media extension received without Collection API server. Configure the media extension in your launch property to provide a Collection API server. Refer to documentation for more information.", new Object[0]);
                    }
                    String strOptString7 = DataReader.optString(map, "media.channel", (String) null);
                    if (isValidString(strOptString7)) {
                        this.mediaChannel = strOptString7;
                    }
                    String strOptString8 = DataReader.optString(map, "media.ovp", (String) null);
                    if (isValidString(strOptString8)) {
                        this.mediaOvp = strOptString8;
                    }
                    String strOptString9 = DataReader.optString(map, "media.playerName", (String) null);
                    if (isValidString(strOptString9)) {
                        this.mediaPlayerName = strOptString9;
                    }
                    String strOptString10 = DataReader.optString(map, "media.appVersion", (String) null);
                    if (isValidString(strOptString10)) {
                        this.mediaAppVersion = strOptString10;
                    }
                    this.mediaDebugLogging = DataReader.optBoolean(map, "media.debugLogging", false);
                } else if (str.equals("com.adobe.module.identity")) {
                    String strOptString11 = DataReader.optString(map, "mid", (String) null);
                    if (isValidString(strOptString11)) {
                        this.mcid = strOptString11;
                    }
                    String strOptString12 = DataReader.optString(map, AnalyticsConstants.EventDataKeys.Identity.VISITOR_ID_LOCATION_HINT, (String) null);
                    if (isValidString(strOptString12)) {
                        try {
                            this.locHint = Integer.valueOf(Integer.parseInt(strOptString12));
                        } catch (NumberFormatException unused) {
                            Log.trace("Media", LOG_TAG, "notifyMobileStateChanges - Invalid value:(%s) passed, not updating locHint", strOptString12);
                        }
                    }
                    String strOptString13 = DataReader.optString(map, "blob", (String) null);
                    if (isValidString(strOptString13)) {
                        this.blob = strOptString13;
                    }
                    List listOptTypedListOfMap = DataReader.optTypedListOfMap(Object.class, map, "visitoridslist", (List) null);
                    if (listOptTypedListOfMap != null) {
                        this.visitorCustomerIDs = convertToVisitorIds(listOptTypedListOfMap);
                    }
                } else if (str.equals("com.adobe.module.analytics")) {
                    String strOptString14 = DataReader.optString(map, "aid", (String) null);
                    if (isValidString(strOptString14)) {
                        this.aid = strOptString14;
                    }
                    String strOptString15 = DataReader.optString(map, "vid", (String) null);
                    if (isValidString(strOptString15)) {
                        this.vid = strOptString15;
                    }
                } else if (str.equals("com.adobe.assurance")) {
                    String strOptString16 = DataReader.optString(map, AssuranceConstants.SharedStateKeys.ASSURANCE_STATE_INTEGRATION_ID, (String) null);
                    if (isValidString(strOptString16)) {
                        this.assuranceIntegrationId = strOptString16;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private boolean isValidString(String str) {
        return (str == null || str.trim().isEmpty()) ? false : true;
    }

    public MobilePrivacyStatus getPrivacyStatus() {
        MobilePrivacyStatus mobilePrivacyStatus;
        synchronized (this.mutex) {
            mobilePrivacyStatus = this.privacyStatus;
        }
        return mobilePrivacyStatus;
    }

    public boolean isSsl() {
        boolean z;
        synchronized (this.mutex) {
            z = this.ssl;
        }
        return z;
    }

    public String getMcOrgId() {
        String str;
        synchronized (this.mutex) {
            str = this.mcOrgId;
        }
        return str;
    }

    public String getMediaTrackingServer() {
        String str;
        synchronized (this.mutex) {
            str = this.mediaTrackingServer;
        }
        return str;
    }

    public String getMediaCollectionServer() {
        String str;
        synchronized (this.mutex) {
            str = this.mediaCollectionServer;
        }
        return str;
    }

    public String getMediaChannel() {
        String str;
        synchronized (this.mutex) {
            str = this.mediaChannel;
        }
        return str;
    }

    public String getMediaOVP() {
        String str;
        synchronized (this.mutex) {
            str = this.mediaOvp;
        }
        return str;
    }

    public String getMediaPlayerName() {
        String str;
        synchronized (this.mutex) {
            str = this.mediaPlayerName;
        }
        return str;
    }

    public String getMediaAppVersion() {
        String str;
        synchronized (this.mutex) {
            str = this.mediaAppVersion;
        }
        return str;
    }

    public boolean isMediaDebugLoggingEnabled() {
        boolean z;
        synchronized (this.mutex) {
            z = this.mediaDebugLogging;
        }
        return z;
    }

    public String getAnalyticsRsid() {
        String str;
        synchronized (this.mutex) {
            str = this.analyticsRsid;
        }
        return str;
    }

    public String getAnalyticsTrackingServer() {
        String str;
        synchronized (this.mutex) {
            str = this.analyticsTrackingServer;
        }
        return str;
    }

    public String getAid() {
        String str;
        synchronized (this.mutex) {
            str = this.aid;
        }
        return str;
    }

    public String getVid() {
        String str;
        synchronized (this.mutex) {
            str = this.vid;
        }
        return str;
    }

    public String getMcid() {
        String str;
        synchronized (this.mutex) {
            str = this.mcid;
        }
        return str;
    }

    public Integer getLocHint() {
        Integer num;
        synchronized (this.mutex) {
            num = this.locHint;
        }
        return num;
    }

    public String getBlob() {
        String str;
        synchronized (this.mutex) {
            str = this.blob;
        }
        return str;
    }

    public List<VisitorID> getVisitorCustomerIDs() {
        List<VisitorID> list;
        synchronized (this.mutex) {
            list = this.visitorCustomerIDs;
        }
        return list;
    }

    public String getAssuranceIntegrationId() {
        String str;
        synchronized (this.mutex) {
            str = this.assuranceIntegrationId;
        }
        return str;
    }

    public static List<VisitorID> convertToVisitorIds(List<Map<String, Object>> list) {
        ArrayList arrayList = new ArrayList();
        for (Map<String, Object> map : list) {
            if (map != null) {
                arrayList.add(new VisitorID(String.valueOf(map.get("ID_ORIGIN")), String.valueOf(map.get(AnalyticsConstants.EventDataKeys.Identity.VisitorID.ID_TYPE)), String.valueOf(map.get(AnalyticsConstants.EventDataKeys.Identity.VisitorID.ID)), VisitorID.AuthenticationState.fromInteger(Integer.parseInt(String.valueOf(map.get(AnalyticsConstants.EventDataKeys.Identity.VisitorID.STATE))))));
            }
        }
        return arrayList;
    }
}
