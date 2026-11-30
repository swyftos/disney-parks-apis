package com.adobe.marketing.mobile.analytics.internal;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u0000 \n2\u00020\u0001:\u0001\fB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\f\u0010\u000f¨\u0006\u0013"}, d2 = {"Lcom/adobe/marketing/mobile/analytics/internal/c;", "", "", "payload", "", "timestampSec", "eventIdentifier", "<init>", "(Ljava/lang/String;JLjava/lang/String;)V", "Lld/d;", "d", "()Lld/d;", "a", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "J", "c", "()J", "analytics_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
@Instrumented
public final class c {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final String payload;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final long timestampSec;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final String eventIdentifier;

    /* JADX INFO: renamed from: com.adobe.marketing.mobile.analytics.internal.c$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\u000bR\u0014\u0010\r\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000b¨\u0006\u000f"}, d2 = {"Lcom/adobe/marketing/mobile/analytics/internal/c$a;", "", "<init>", "()V", "Lld/d;", "dataEntity", "Lcom/adobe/marketing/mobile/analytics/internal/c;", "a", "(Lld/d;)Lcom/adobe/marketing/mobile/analytics/internal/c;", "", "EMPTY_JSON", "Ljava/lang/String;", "EVENT_IDENTIFIER", "PAYLOAD", "TIMESTAMP", "analytics_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final c a(@NotNull ld.d dataEntity) {
            JSONObject jSONObject;
            Intrinsics.checkNotNullParameter(dataEntity, "dataEntity");
            String strA = dataEntity.a();
            if (strA == null) {
                strA = "";
            }
            try {
                jSONObject = new JSONObject(strA);
            } catch (Exception unused) {
                jSONObject = new JSONObject();
            }
            String strOptString = jSONObject.optString("payload");
            Intrinsics.checkNotNullExpressionValue(strOptString, "jsonObject.optString(PAYLOAD)");
            long jOptLong = jSONObject.optLong("timestamp");
            String strOptString2 = jSONObject.optString("eventIdentifier");
            Intrinsics.checkNotNullExpressionValue(strOptString2, "jsonObject.optString(EVENT_IDENTIFIER)");
            return new c(strOptString, jOptLong, strOptString2);
        }

        private Companion() {
        }
    }

    public c(@NotNull String str, long j, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(str, "payload");
        Intrinsics.checkNotNullParameter(str2, "eventIdentifier");
        this.payload = str;
        this.timestampSec = j;
        this.eventIdentifier = str2;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getEventIdentifier() {
        return this.eventIdentifier;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getPayload() {
        return this.payload;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final long getTimestampSec() {
        return this.timestampSec;
    }

    @NotNull
    public final ld.d d() {
        String string;
        try {
            string = JSONObjectInstrumentation.toString(new JSONObject(MapsKt.mapOf(new Pair[]{TuplesKt.to("payload", this.payload), TuplesKt.to("timestamp", Long.valueOf(this.timestampSec)), TuplesKt.to("eventIdentifier", this.eventIdentifier)})));
        } catch (Exception unused) {
            string = "";
        }
        Intrinsics.checkNotNullExpressionValue(string, "try {\n            JSONOb…     EMPTY_JSON\n        }");
        return new ld.d(string);
    }
}
