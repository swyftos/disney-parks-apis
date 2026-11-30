package com.adobe.marketing.mobile.analytics.internal;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.services.NamedCollection;
import java.nio.charset.StandardCharsets;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AnalyticsProperties.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0015\u001a\u00020\u0016J\u0015\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\rH\u0000¢\u0006\u0002\b\u0019R*\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u00068@@AX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\r8@@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R*\u0010\u0012\u001a\u0004\u0018\u00010\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u00068@@@X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\t\"\u0004\b\u0014\u0010\u000b¨\u0006\u001b"}, d2 = {"Lcom/adobe/marketing/mobile/analytics/internal/AnalyticsProperties;", "", "dataStore", "Lcom/adobe/marketing/mobile/services/NamedCollection;", "(Lcom/adobe/marketing/mobile/services/NamedCollection;)V", "aidValue", "", "aid", "getAid$analytics_phoneRelease", "()Ljava/lang/String;", "setAid$analytics_phoneRelease", "(Ljava/lang/String;)V", "<set-?>", "", "mostRecentHitTimeStampInSeconds", "getMostRecentHitTimeStampInSeconds$analytics_phoneRelease", "()J", "vidValue", "vid", "getVid$analytics_phoneRelease", "setVid$analytics_phoneRelease", "reset", "", "setMostRecentHitTimeStamp", "timestampInSeconds", "setMostRecentHitTimeStamp$analytics_phoneRelease", "Companion", "analytics_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class AnalyticsProperties {
    private static final String CHARSET;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private String aid;
    private final NamedCollection dataStore;
    private long mostRecentHitTimeStampInSeconds;
    private String vid;

    public AnalyticsProperties(NamedCollection namedCollection) {
        Intrinsics.checkNotNullParameter(namedCollection, "dataStore");
        this.dataStore = namedCollection;
    }

    /* JADX INFO: compiled from: AnalyticsProperties.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/adobe/marketing/mobile/analytics/internal/AnalyticsProperties$Companion;", "", "()V", "CHARSET", "", "getCHARSET", "()Ljava/lang/String;", "analytics_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final String getCHARSET() {
            return AnalyticsProperties.CHARSET;
        }
    }

    static {
        String strName = StandardCharsets.UTF_8.name();
        Intrinsics.checkNotNullExpressionValue(strName, "UTF_8.name()");
        CHARSET = strName;
    }

    public final void reset() {
        this.mostRecentHitTimeStampInSeconds = 0L;
        setVid$analytics_phoneRelease(null);
        setAid$analytics_phoneRelease(null);
        this.dataStore.remove(AnalyticsConstants.DataStoreKeys.MOST_RECENT_HIT_TIMESTAMP_SECONDS);
    }

    public final String getAid$analytics_phoneRelease() {
        return this.dataStore.getString("ADOBEMOBILE_STOREDDEFAULTS_AID", null);
    }

    public final void setAid$analytics_phoneRelease(String str) {
        String str2 = str;
        if (str2 == null || str2.length() == 0) {
            this.dataStore.remove("ADOBEMOBILE_STOREDDEFAULTS_AID");
        } else {
            this.dataStore.setString("ADOBEMOBILE_STOREDDEFAULTS_AID", str);
        }
        this.aid = str;
    }

    public final String getVid$analytics_phoneRelease() {
        return this.dataStore.getString("ADOBEMOBILE_STOREDDEFAULTS_VISITOR_IDENTIFIER", null);
    }

    public final void setVid$analytics_phoneRelease(String str) {
        String str2 = str;
        if (str2 == null || str2.length() == 0) {
            this.dataStore.remove("ADOBEMOBILE_STOREDDEFAULTS_VISITOR_IDENTIFIER");
        } else {
            this.dataStore.setString("ADOBEMOBILE_STOREDDEFAULTS_VISITOR_IDENTIFIER", str);
        }
        this.vid = str;
    }

    public final long getMostRecentHitTimeStampInSeconds$analytics_phoneRelease() {
        return this.dataStore.getLong(AnalyticsConstants.DataStoreKeys.MOST_RECENT_HIT_TIMESTAMP_SECONDS, 0L);
    }

    public final void setMostRecentHitTimeStamp$analytics_phoneRelease(long timestampInSeconds) {
        if (getMostRecentHitTimeStampInSeconds$analytics_phoneRelease() < timestampInSeconds) {
            this.dataStore.setLong(AnalyticsConstants.DataStoreKeys.MOST_RECENT_HIT_TIMESTAMP_SECONDS, timestampInSeconds);
            this.mostRecentHitTimeStampInSeconds = timestampInSeconds;
        }
    }
}
