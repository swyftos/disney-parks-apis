package com.adobe.marketing.mobile.analytics.internal;

import ae.m;
import com.adobe.marketing.mobile.MobilePrivacyStatus;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ld.t;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0013\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0010%\n\u0002\b\u000e\u0018\u0000 92\u00020\u0001:\u0001\u0012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\b\u001a\u00020\u00072\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ%\u0010\u000b\u001a\u00020\u00072\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\tJ%\u0010\r\u001a\u00020\u00072\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0004H\u0002¢\u0006\u0004\b\r\u0010\tJ%\u0010\u000f\u001a\u00020\u00072\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\tJ%\u0010\u0011\u001a\u00020\u00072\u0014\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\tJ\u000f\u0010\u0012\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0012\u0010\u0003J3\u0010\u0014\u001a\u00020\u00072\"\u0010\u0013\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00040\u0004H\u0000¢\u0006\u0004\b\u0014\u0010\tJ\r\u0010\u0015\u001a\u00020\u0007¢\u0006\u0004\b\u0015\u0010\u0003R(\u0010\u001a\u001a\u0004\u0018\u00010\u00052\b\u0010\u0016\u001a\u0004\u0018\u00010\u00058\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b\u0012\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\"\u0010!\u001a\u00020\u001b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R$\u0010&\u001a\u00020\"2\u0006\u0010\u0016\u001a\u00020\"8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b\b\u0010#\u001a\u0004\b$\u0010%R$\u0010(\u001a\u00020\"2\u0006\u0010\u0016\u001a\u00020\"8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b\u000b\u0010#\u001a\u0004\b'\u0010%R$\u0010-\u001a\u00020)2\u0006\u0010\u0016\u001a\u00020)8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b\u000f\u0010*\u001a\u0004\b+\u0010,R$\u00102\u001a\u00020.2\u0006\u0010\u0016\u001a\u00020.8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b\r\u0010/\u001a\u0004\b0\u00101R$\u00105\u001a\u00020)2\u0006\u0010\u0016\u001a\u00020)8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b3\u0010*\u001a\u0004\b4\u0010,R$\u00108\u001a\u00020\"2\u0006\u0010\u0016\u001a\u00020\"8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b6\u0010#\u001a\u0004\b7\u0010%R\"\u0010<\u001a\u00020\"8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b+\u0010#\u001a\u0004\b9\u0010%\"\u0004\b:\u0010;R(\u0010?\u001a\u0004\u0018\u00010\u00052\b\u0010\u0016\u001a\u0004\u0018\u00010\u00058\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b=\u0010\u0017\u001a\u0004\b>\u0010\u0019R(\u0010A\u001a\u0004\u0018\u00010\u00052\b\u0010\u0016\u001a\u0004\u0018\u00010\u00058\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b\u0018\u0010\u0017\u001a\u0004\b@\u0010\u0019R(\u0010C\u001a\u0004\u0018\u00010\u00052\b\u0010\u0016\u001a\u0004\u0018\u00010\u00058\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b\u001d\u0010\u0017\u001a\u0004\bB\u0010\u0019R(\u0010F\u001a\u0004\u0018\u00010\u00052\b\u0010\u0016\u001a\u0004\u0018\u00010\u00058\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\bD\u0010\u0017\u001a\u0004\bE\u0010\u0019R(\u0010I\u001a\u0004\u0018\u00010\u00052\b\u0010\u0016\u001a\u0004\u0018\u00010\u00058\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\bG\u0010\u0017\u001a\u0004\bH\u0010\u0019R(\u0010K\u001a\u0004\u0018\u00010\u00052\b\u0010\u0016\u001a\u0004\u0018\u00010\u00058\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b0\u0010\u0017\u001a\u0004\bJ\u0010\u0019R(\u0010M\u001a\u0004\u0018\u00010\u00052\b\u0010\u0016\u001a\u0004\u0018\u00010\u00058\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b4\u0010\u0017\u001a\u0004\bL\u0010\u0019R(\u0010N\u001a\u0004\u0018\u00010\u00052\b\u0010\u0016\u001a\u0004\u0018\u00010\u00058\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b@\u0010\u0017\u001a\u0004\b6\u0010\u0019R&\u0010R\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050O8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bL\u0010P\u001a\u0004\b=\u0010QR\u0016\u0010T\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010*R$\u0010U\u001a\u00020\u001b2\u0006\u0010\u0016\u001a\u00020\u001b8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b$\u0010\u001c\u001a\u0004\bD\u0010\u001eR$\u0010V\u001a\u00020\u001b2\u0006\u0010\u0016\u001a\u00020\u001b8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b7\u0010\u001c\u001a\u0004\bG\u0010\u001eR\u001d\u0010W\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00048F¢\u0006\u0006\u001a\u0004\b3\u0010QR\u0011\u0010X\u001a\u00020\"8F¢\u0006\u0006\u001a\u0004\bS\u0010%R\u0011\u0010Z\u001a\u00020\"8F¢\u0006\u0006\u001a\u0004\bY\u0010%R\u0011\u0010\\\u001a\u00020\"8F¢\u0006\u0006\u001a\u0004\b[\u0010%¨\u0006]"}, d2 = {"Lcom/adobe/marketing/mobile/analytics/internal/g;", "", "<init>", "()V", "", "", "configuration", "", "c", "(Ljava/util/Map;)V", "identityInfo", "d", "placesInfo", "f", "lifecycleData", "e", "assuranceInfo", "b", "a", "dataMap", "B", "z", "<set-?>", "Ljava/lang/String;", "k", "()Ljava/lang/String;", "host", "", "J", "l", "()J", "A", "(J)V", "lastResetIdentitiesTimestampSec", "", "Z", "t", "()Z", "isAnalyticsForwardingEnabled", "w", "isOfflineTrackingEnabled", "", "I", "i", "()I", "batchLimit", "Lcom/adobe/marketing/mobile/MobilePrivacyStatus;", "Lcom/adobe/marketing/mobile/MobilePrivacyStatus;", "o", "()Lcom/adobe/marketing/mobile/MobilePrivacyStatus;", "privacyStatus", "g", "p", "referrerTimeout", "h", "u", "isAssuranceSessionActive", "v", "setBackdateSessionInfoEnabled$analytics_phoneRelease", "(Z)V", "isBackdateSessionInfoEnabled", "j", "getMarketingCloudOrganizationID$analytics_phoneRelease", "marketingCloudOrganizationID", "q", "rsids", "getMarketingCloudId$analytics_phoneRelease", "marketingCloudId", "m", "getLocationHint$analytics_phoneRelease", "locationHint", "n", "getAdvertisingIdentifier$analytics_phoneRelease", "advertisingIdentifier", "getBlob$analytics_phoneRelease", "blob", "r", "serializedVisitorIDsList", "applicationID", "", "Ljava/util/Map;", "()Ljava/util/Map;", "defaultData", "s", "sessionTimeout", "lifecycleMaxSessionLength", "lifecycleSessionStartTimestamp", "analyticsIdVisitorParameters", "isAnalyticsConfigured", "y", "isVisitorIDServiceEnabled", "x", "isOptIn", "analytics_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class g {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    private String host;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private long lastResetIdentitiesTimestampSec;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private boolean isAnalyticsForwardingEnabled;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private boolean isOfflineTrackingEnabled;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private int batchLimit;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private int referrerTimeout;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private boolean isAssuranceSessionActive;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private boolean isBackdateSessionInfoEnabled;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @Nullable
    private String marketingCloudOrganizationID;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @Nullable
    private String rsids;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @Nullable
    private String marketingCloudId;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @Nullable
    private String locationHint;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    @Nullable
    private String advertisingIdentifier;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    @Nullable
    private String blob;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    @Nullable
    private String serializedVisitorIDsList;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    @Nullable
    private String applicationID;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private long lifecycleMaxSessionLength;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private long lifecycleSessionStartTimestamp;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    private MobilePrivacyStatus privacyStatus = a.C0017a.a.a();

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    @NotNull
    private final Map<String, String> defaultData = new HashMap();

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private int sessionTimeout = 300000;

    private final void a() {
        this.defaultData.remove("a.loc.poi.id");
        this.defaultData.remove("a.loc.poi");
    }

    private final void b(Map<String, ? extends Object> assuranceInfo) {
        this.isAssuranceSessionActive = !m.a(ae.b.q(assuranceInfo, "sessionid", null));
    }

    private final void c(Map<String, ? extends Object> configuration) {
        this.host = ae.b.q(configuration, "analytics.server", null);
        this.rsids = ae.b.q(configuration, "analytics.rsids", null);
        this.isAnalyticsForwardingEnabled = ae.b.l(configuration, "analytics.aamForwardingEnabled", false);
        this.isOfflineTrackingEnabled = ae.b.l(configuration, "analytics.offlineEnabled", false);
        this.batchLimit = ae.b.o(configuration, "analytics.batchLimit", 0);
        int iO = ae.b.o(configuration, "analytics.launchHitDelay", 0);
        if (iO >= 0) {
            this.referrerTimeout = iO;
        }
        this.marketingCloudOrganizationID = ae.b.q(configuration, "experienceCloud.org", null);
        this.isBackdateSessionInfoEnabled = ae.b.l(configuration, "analytics.backdatePreviousSessionInfo", false);
        MobilePrivacyStatus mobilePrivacyStatusFromString = MobilePrivacyStatus.fromString(ae.b.q(configuration, "global.privacy", a.C0017a.a.a().getValue()));
        Intrinsics.checkNotNullExpressionValue(mobilePrivacyStatusFromString, "fromString(\n            …)\n            )\n        )");
        this.privacyStatus = mobilePrivacyStatusFromString;
        this.sessionTimeout = ae.b.o(configuration, "lifecycle.sessionTimeout", 300000);
    }

    private final void d(Map<String, ? extends Object> identityInfo) {
        this.marketingCloudId = ae.b.q(identityInfo, "mid", null);
        this.blob = ae.b.q(identityInfo, "blob", null);
        this.locationHint = ae.b.q(identityInfo, "locationhint", null);
        this.advertisingIdentifier = ae.b.q(identityInfo, "advertisingidentifier", null);
        if (identityInfo.containsKey("visitoridslist")) {
            try {
                this.serializedVisitorIDsList = f.INSTANCE.b(ae.b.i(Object.class, identityInfo, "visitoridslist"));
            } catch (ae.c e) {
                t.a("Analytics", "AnalyticsState", "extractIdentityInfo - The format of the serializedVisitorIDsList list is invalid: %s", e);
            }
        }
    }

    private final void e(Map<String, ? extends Object> lifecycleData) {
        this.lifecycleSessionStartTimestamp = ae.b.p(lifecycleData, "starttimestampmillis", 0L);
        this.lifecycleMaxSessionLength = ae.b.p(lifecycleData, "maxsessionlength", 0L);
        Map mapV = ae.b.v(String.class, lifecycleData, "lifecyclecontextdata", null);
        if (mapV == null || mapV.isEmpty()) {
            return;
        }
        String str = (String) mapV.get("osversion");
        if (!m.a(str)) {
            Map<String, String> map = this.defaultData;
            if (str == null) {
                str = "";
            }
            map.put("a.OSVersion", str);
        }
        String str2 = (String) mapV.get("devicename");
        if (!m.a(str2)) {
            Map<String, String> map2 = this.defaultData;
            if (str2 == null) {
                str2 = "";
            }
            map2.put("a.DeviceName", str2);
        }
        String str3 = (String) mapV.get("resolution");
        if (!m.a(str3)) {
            Map<String, String> map3 = this.defaultData;
            if (str3 == null) {
                str3 = "";
            }
            map3.put("a.Resolution", str3);
        }
        String str4 = (String) mapV.get("carriername");
        if (!m.a(str4)) {
            Map<String, String> map4 = this.defaultData;
            if (str4 == null) {
                str4 = "";
            }
            map4.put("a.CarrierName", str4);
        }
        String str5 = (String) mapV.get("runmode");
        if (!m.a(str5)) {
            Map<String, String> map5 = this.defaultData;
            if (str5 == null) {
                str5 = "";
            }
            map5.put("a.RunMode", str5);
        }
        String str6 = (String) mapV.get("appid");
        if (m.a(str6)) {
            return;
        }
        this.defaultData.put("a.AppID", str6 != null ? str6 : "");
        this.applicationID = str6;
    }

    private final void f(Map<String, ? extends Object> placesInfo) {
        Map mapV = ae.b.v(Object.class, placesInfo, "currentpoi", null);
        if (mapV == null) {
            return;
        }
        Object obj = mapV.get("regionid");
        String str = obj instanceof String ? (String) obj : null;
        if (!m.a(str)) {
            Map<String, String> map = this.defaultData;
            if (str == null) {
                str = "";
            }
            map.put("a.loc.poi.id", str);
        }
        Object obj2 = mapV.get("regionname");
        String str2 = obj2 instanceof String ? (String) obj2 : null;
        if (m.a(str2)) {
            return;
        }
        this.defaultData.put("a.loc.poi", str2 != null ? str2 : "");
    }

    public final void A(long j) {
        this.lastResetIdentitiesTimestampSec = j;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void B(@NotNull Map<String, ? extends Map<String, ? extends Object>> dataMap) {
        Intrinsics.checkNotNullParameter(dataMap, "dataMap");
        for (Map.Entry<String, ? extends Map<String, ? extends Object>> entry : dataMap.entrySet()) {
            String key = entry.getKey();
            Map<String, ? extends Object> value = entry.getValue();
            if (value != null) {
                switch (key.hashCode()) {
                    case -1763874718:
                        if (key.equals("com.adobe.module.places")) {
                            f(value);
                        }
                        break;
                    case -762198124:
                        if (key.equals("com.adobe.module.lifecycle")) {
                            e(value);
                        }
                        break;
                    case -566238380:
                        if (key.equals("com.adobe.module.identity")) {
                            d(value);
                        }
                        break;
                    case 1431260033:
                        if (key.equals("com.adobe.assurance")) {
                            b(value);
                        }
                        break;
                    case 1940533280:
                        if (key.equals("com.adobe.module.configuration")) {
                            c(value);
                        }
                        break;
                }
            } else {
                t.e("Analytics", "AnalyticsState", "update - Unable to extract data for %s, it was null.", key);
            }
        }
    }

    @NotNull
    public final Map<String, String> g() {
        HashMap map = new HashMap();
        if (!m.a(this.marketingCloudId)) {
            String str = this.marketingCloudId;
            if (str == null) {
                str = "";
            }
            map.put("mid", str);
            if (!m.a(this.blob)) {
                String str2 = this.blob;
                if (str2 == null) {
                    str2 = "";
                }
                map.put("aamb", str2);
            }
            if (!m.a(this.locationHint)) {
                String str3 = this.locationHint;
                map.put("aamlh", str3 != null ? str3 : "");
            }
        }
        return map;
    }

    @Nullable
    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getApplicationID() {
        return this.applicationID;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final int getBatchLimit() {
        return this.batchLimit;
    }

    @NotNull
    public final Map<String, String> j() {
        return this.defaultData;
    }

    @Nullable
    /* JADX INFO: renamed from: k, reason: from getter */
    public final String getHost() {
        return this.host;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final long getLastResetIdentitiesTimestampSec() {
        return this.lastResetIdentitiesTimestampSec;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final long getLifecycleMaxSessionLength() {
        return this.lifecycleMaxSessionLength;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final long getLifecycleSessionStartTimestamp() {
        return this.lifecycleSessionStartTimestamp;
    }

    @NotNull
    /* JADX INFO: renamed from: o, reason: from getter */
    public final MobilePrivacyStatus getPrivacyStatus() {
        return this.privacyStatus;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final int getReferrerTimeout() {
        return this.referrerTimeout;
    }

    @Nullable
    /* JADX INFO: renamed from: q, reason: from getter */
    public final String getRsids() {
        return this.rsids;
    }

    @Nullable
    /* JADX INFO: renamed from: r, reason: from getter */
    public final String getSerializedVisitorIDsList() {
        return this.serializedVisitorIDsList;
    }

    public final boolean s() {
        return (m.a(this.rsids) || m.a(this.host)) ? false : true;
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final boolean getIsAnalyticsForwardingEnabled() {
        return this.isAnalyticsForwardingEnabled;
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final boolean getIsAssuranceSessionActive() {
        return this.isAssuranceSessionActive;
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public final boolean getIsBackdateSessionInfoEnabled() {
        return this.isBackdateSessionInfoEnabled;
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public final boolean getIsOfflineTrackingEnabled() {
        return this.isOfflineTrackingEnabled;
    }

    public final boolean x() {
        return this.privacyStatus == MobilePrivacyStatus.OPT_IN;
    }

    public final boolean y() {
        return !m.a(this.marketingCloudOrganizationID);
    }

    public final void z() {
        a();
        this.marketingCloudId = null;
        this.locationHint = null;
        this.blob = null;
        this.serializedVisitorIDsList = null;
        this.applicationID = null;
        this.advertisingIdentifier = null;
    }
}
