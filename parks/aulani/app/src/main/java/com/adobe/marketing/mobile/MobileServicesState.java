package com.adobe.marketing.mobile;

import java.util.Map;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
class MobileServicesState {
    private static MobileServicesState _instance;
    private static final Object _instanceMutex = new Object();
    private String advertisingIdentifier;
    private String marketingCloudID;
    private String pushIdentifier;
    private String trackingIdentifier;
    private String visitorID;

    MobileServicesState() {
    }

    protected static MobileServicesState getSharedInstance() {
        MobileServicesState mobileServicesState;
        synchronized (_instanceMutex) {
            if (_instance == null) {
                _instance = new MobileServicesState();
            }
            mobileServicesState = _instance;
        }
        return mobileServicesState;
    }

    protected void updateIdentitySharedState(Map<String, Object> map) {
        if (map == null) {
            return;
        }
        this.marketingCloudID = map.get("mid") == null ? null : map.get("mid").toString();
        this.pushIdentifier = map.get("pushidentifier") == null ? null : map.get("pushidentifier").toString();
        this.advertisingIdentifier = map.get("advertisingidentifier") != null ? map.get("advertisingidentifier").toString() : null;
    }

    protected void updateAnalyticsSharedState(Map<String, Object> map) {
        if (map == null) {
            return;
        }
        this.trackingIdentifier = map.get("aid") == null ? null : map.get("aid").toString();
        this.visitorID = map.get("vid") != null ? map.get("vid").toString() : null;
    }

    protected String getMarketingCloudID() {
        return this.marketingCloudID;
    }

    protected String getPushIdentifier() {
        return this.pushIdentifier;
    }

    protected String getAdvertisingIdentifier() {
        return this.advertisingIdentifier;
    }

    protected String getVisitorID() {
        return this.visitorID;
    }

    protected String getTrackingIdentifier() {
        return this.trackingIdentifier;
    }

    protected String getLifetimeValue() {
        return "";
    }
}
