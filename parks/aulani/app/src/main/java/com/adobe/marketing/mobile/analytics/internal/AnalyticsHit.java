package com.adobe.marketing.mobile.analytics.internal;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.services.DataEntity;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: compiled from: AnalyticsHit.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\r\u0010\r\u001a\u00020\u000eH\u0000¢\u0006\u0002\b\u000fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0011"}, d2 = {"Lcom/adobe/marketing/mobile/analytics/internal/AnalyticsHit;", "", "payload", "", "timestampSec", "", AnalyticsHit.EVENT_IDENTIFIER, "(Ljava/lang/String;JLjava/lang/String;)V", "getEventIdentifier", "()Ljava/lang/String;", "getPayload", "getTimestampSec", "()J", "toDataEntity", "Lcom/adobe/marketing/mobile/services/DataEntity;", "toDataEntity$analytics_phoneRelease", "Companion", "analytics_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class AnalyticsHit {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String EMPTY_JSON = "";
    private static final String EVENT_IDENTIFIER = "eventIdentifier";
    private static final String PAYLOAD = "payload";
    private static final String TIMESTAMP = "timestamp";
    private final String eventIdentifier;
    private final String payload;
    private final long timestampSec;

    public AnalyticsHit(String str, long j, String str2) {
        Intrinsics.checkNotNullParameter(str, "payload");
        Intrinsics.checkNotNullParameter(str2, EVENT_IDENTIFIER);
        this.payload = str;
        this.timestampSec = j;
        this.eventIdentifier = str2;
    }

    public final String getEventIdentifier() {
        return this.eventIdentifier;
    }

    public final String getPayload() {
        return this.payload;
    }

    public final long getTimestampSec() {
        return this.timestampSec;
    }

    public final DataEntity toDataEntity$analytics_phoneRelease() {
        String string;
        try {
            JSONObject jSONObject = new JSONObject(MapsKt.mapOf(new Pair[]{TuplesKt.to("payload", this.payload), TuplesKt.to("timestamp", Long.valueOf(this.timestampSec)), TuplesKt.to(EVENT_IDENTIFIER, this.eventIdentifier)}));
            if (jSONObject instanceof JSONObject) {
                string = JSONObjectInstrumentation.toString(jSONObject);
            } else {
                string = jSONObject.toString();
            }
        } catch (Exception unused) {
            string = "";
        }
        Intrinsics.checkNotNullExpressionValue(string, "try {\n            JSONOb…     EMPTY_JSON\n        }");
        return new DataEntity(string);
    }

    /* JADX INFO: compiled from: AnalyticsHit.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0015\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0000¢\u0006\u0002\b\fR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/adobe/marketing/mobile/analytics/internal/AnalyticsHit$Companion;", "", "()V", "EMPTY_JSON", "", "EVENT_IDENTIFIER", "PAYLOAD", "TIMESTAMP", "from", "Lcom/adobe/marketing/mobile/analytics/internal/AnalyticsHit;", "dataEntity", "Lcom/adobe/marketing/mobile/services/DataEntity;", "from$analytics_phoneRelease", "analytics_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final AnalyticsHit from$analytics_phoneRelease(DataEntity dataEntity) {
            JSONObject jSONObject;
            Intrinsics.checkNotNullParameter(dataEntity, "dataEntity");
            String data = dataEntity.getData();
            if (data == null) {
                data = "";
            }
            try {
                jSONObject = new JSONObject(data);
            } catch (Exception unused) {
                jSONObject = new JSONObject();
            }
            String strOptString = jSONObject.optString("payload");
            Intrinsics.checkNotNullExpressionValue(strOptString, "jsonObject.optString(PAYLOAD)");
            long jOptLong = jSONObject.optLong("timestamp");
            String strOptString2 = jSONObject.optString(AnalyticsHit.EVENT_IDENTIFIER);
            Intrinsics.checkNotNullExpressionValue(strOptString2, "jsonObject.optString(EVENT_IDENTIFIER)");
            return new AnalyticsHit(strOptString, jOptLong, strOptString2);
        }
    }
}
