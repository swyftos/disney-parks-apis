package com.go.disney.disneycruise.analytics;

import android.app.Application;
import android.content.Context;
import com.adobe.marketing.mobile.AdobeCallback;
import com.adobe.marketing.mobile.Analytics;
import com.adobe.marketing.mobile.Assurance;
import com.adobe.marketing.mobile.Edge;
import com.adobe.marketing.mobile.Lifecycle;
import com.adobe.marketing.mobile.Messaging;
import com.adobe.marketing.mobile.MobileCore;
import com.adobe.marketing.mobile.Places;
import com.adobe.marketing.mobile.Signal;
import com.adobe.marketing.mobile.UserProfile;
import com.adobe.marketing.mobile.edge.consent.Consent;
import com.adobe.marketing.mobile.edge.identity.Identity;
import com.disney.wdpro.commons.ParkAppConfiguration;
import com.go.disney.disneycruise.util.StringUtils;
import com.google.common.base.Strings;
import com.google.common.collect.Maps;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.jivesoftware.smackx.gcm.packet.GcmPacketExtension;

/* JADX INFO: loaded from: classes5.dex */
public class AdobeAnalyticsHelper {
    private final Map<String, String> defaultContextData;
    private final GuestFlowAnalytics guestFlowAnalytics;
    private String prevActionName;
    private String prevPageName;

    public AdobeAnalyticsHelper(Context context, ParkAppConfiguration parkAppConfiguration, GuestFlowAnalytics guestFlowAnalytics, boolean z) {
        MobileCore.setApplication((Application) context);
        this.defaultContextData = Maps.newHashMap();
        initializeAdobePlugin(getConfigurationAppId(parkAppConfiguration), z);
        this.guestFlowAnalytics = guestFlowAnalytics;
    }

    private String getConfigurationAppId(ParkAppConfiguration parkAppConfiguration) {
        if ("release".equals(parkAppConfiguration.getAppBuildInfo())) {
            return "launch-ENcbfdf28413d244b1a2f2eac0aec5817e";
        }
        return "launch-ENf8a2658594a74ef38af453b54af59880-development";
    }

    private void initializeAdobePlugin(final String str, boolean z) {
        try {
            ArrayList arrayList = new ArrayList();
            arrayList.add(Analytics.EXTENSION);
            arrayList.add(UserProfile.EXTENSION);
            arrayList.add(Messaging.EXTENSION);
            arrayList.add(Consent.EXTENSION);
            arrayList.add(Edge.EXTENSION);
            arrayList.add(Identity.EXTENSION);
            arrayList.add(com.adobe.marketing.mobile.Identity.EXTENSION);
            arrayList.add(Places.EXTENSION);
            arrayList.add(Lifecycle.EXTENSION);
            arrayList.add(Signal.EXTENSION);
            if (z) {
                arrayList.add(Assurance.EXTENSION);
            }
            MobileCore.registerExtensions(arrayList, new AdobeCallback() { // from class: com.go.disney.disneycruise.analytics.AdobeAnalyticsHelper$$ExternalSyntheticLambda0
                @Override // com.adobe.marketing.mobile.AdobeCallback
                public final void call(Object obj) {
                    MobileCore.configureWithAppID(str);
                }
            });
        } catch (Exception unused) {
        }
    }

    public AnalyticsBuilder newAnalytics() {
        return new AnalyticsBuilder(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, String> getDefaultContextData() {
        String str = this.prevPageName;
        if (str != null) {
            this.defaultContextData.put(com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants.LAST_STATE, str);
        }
        String str2 = this.prevActionName;
        if (str2 != null) {
            this.defaultContextData.put("previous.action", str2);
        }
        return Maps.newHashMap(this.defaultContextData);
    }

    public void setPushIdentifier(String str) {
        MobileCore.setPushIdentifier(str);
    }

    public void setSwidTrackingInfo(String str) {
        HashMap map = new HashMap();
        map.put("pushPlatform", GcmPacketExtension.ELEMENT);
        map.put("cusSWID", str);
        MobileCore.collectPii(map);
    }

    public void setCastawayIdTrackingInfo(String str) {
        HashMap map = new HashMap();
        map.put("pushPlatform", GcmPacketExtension.ELEMENT);
        map.put("cusCastawayId", str);
        MobileCore.collectPii(map);
    }

    public void setCastawayIdLinkageFields(String str) {
        HashMap map = new HashMap();
        map.put("pushPlatform", GcmPacketExtension.ELEMENT);
        map.put("cusCastawayId", str);
    }

    public void setSwidLinkageFields(String str) {
        HashMap map = new HashMap();
        map.put("pushPlatform", GcmPacketExtension.ELEMENT);
        map.put("cusSWID", str);
    }

    public class AnalyticsBuilder {
        private final Map<String, String> contextData = Maps.newHashMap();
        private final AdobeAnalyticsHelper helper;

        AnalyticsBuilder(AdobeAnalyticsHelper adobeAnalyticsHelper) {
            this.helper = adobeAnalyticsHelper;
        }

        public AnalyticsBuilder addContextData(String str, String str2) {
            this.contextData.put(str, str2);
            return this;
        }

        public AnalyticsBuilder addContextData(Map.Entry<String, String> entry) {
            this.contextData.put(entry.getKey(), entry.getValue());
            return this;
        }

        public AnalyticsBuilder addContextData(Map<String, String> map) {
            this.contextData.putAll(map);
            return this;
        }

        public void trackState(String str) {
            trackState(str, 0);
        }

        public void trackState(String str, int i) {
            transformSpecificContextDataKeys(i);
            this.contextData.putAll(this.helper.getDefaultContextData());
            if (Strings.isNullOrEmpty(str)) {
                return;
            }
            String strTransformString = transformString(str);
            MobileCore.trackState(strTransformString, this.contextData);
            AdobeAnalyticsHelper.this.prevPageName = strTransformString;
            AdobeAnalyticsHelper.this.guestFlowAnalytics.trackGuestFlowState(this.contextData.get(com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants.LAST_STATE), strTransformString);
        }

        public void trackAction(String str) {
            trackAction(str, 0);
        }

        public void trackAction(String str, int i) {
            transformSpecificContextDataKeys(i);
            this.contextData.putAll(this.helper.getDefaultContextData());
            if (Strings.isNullOrEmpty(str)) {
                return;
            }
            MobileCore.trackAction(str, this.contextData);
            AdobeAnalyticsHelper.this.prevActionName = str;
            AdobeAnalyticsHelper.this.guestFlowAnalytics.trackGuestFlowAction(this.contextData.get("previous.action"), str);
        }

        private void transformSpecificContextDataKeys(int i) {
            if (this.contextData.containsKey("view.type")) {
                this.contextData.put("view.type", transformString(this.contextData.get("view.type"), i));
            }
        }

        private String transformString(String str) {
            return transformString(str, 0);
        }

        private String transformString(String str, int i) {
            if (i == 1) {
                return StringUtils.transformToAValidAnalyticsStringWithSpace(str);
            }
            return StringUtils.transformToAValidAnalyticsString(str);
        }
    }
}
