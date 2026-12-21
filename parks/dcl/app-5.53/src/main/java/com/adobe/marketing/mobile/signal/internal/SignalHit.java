package com.adobe.marketing.mobile.signal.internal;

import com.adobe.marketing.mobile.notificationbuilder.PushTemplateConstants;
import com.adobe.marketing.mobile.services.DataEntity;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: compiled from: SignalHit.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0015\u0010\u0006\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0007H\u0000¢\u0006\u0002\b\u000eJ\r\u0010\u000f\u001a\u00020\u0010H\u0000¢\u0006\u0002\b\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\n¨\u0006\u0013"}, d2 = {"Lcom/adobe/marketing/mobile/signal/internal/SignalHit;", SignalHit.EMPTY_JSON, "url", SignalHit.EMPTY_JSON, "body", SignalHit.CONTENT_TYPE, "timeout", SignalHit.EMPTY_JSON, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "getBody", "()Ljava/lang/String;", "getContentType", "getUrl", PushTemplateConstants.DefaultValues.DEFAULT_MANUAL_CAROUSEL_MODE, "timeout$signal_phoneRelease", "toDataEntity", "Lcom/adobe/marketing/mobile/services/DataEntity;", "toDataEntity$signal_phoneRelease", "Companion", "signal_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
@Instrumented
public final class SignalHit {
    private static final String BODY = "body";
    private static final String CONTENT_TYPE = "contentType";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String EMPTY_JSON = "";
    private static final String TIME_OUT = "timeout";
    private static final String URL = "url";
    private final String body;
    private final String contentType;
    private final int timeout;
    private final String url;

    public SignalHit(String str, String str2, String str3, int i) {
        Intrinsics.checkNotNullParameter(str, "url");
        Intrinsics.checkNotNullParameter(str2, "body");
        Intrinsics.checkNotNullParameter(str3, CONTENT_TYPE);
        this.url = str;
        this.body = str2;
        this.contentType = str3;
        this.timeout = i;
    }

    public final String getUrl() {
        return this.url;
    }

    public final String getBody() {
        return this.body;
    }

    public final String getContentType() {
        return this.contentType;
    }

    public final DataEntity toDataEntity$signal_phoneRelease() {
        String string;
        try {
            string = JSONObjectInstrumentation.toString(new JSONObject(MapsKt.mapOf(new Pair[]{TuplesKt.to("url", this.url), TuplesKt.to("body", this.body), TuplesKt.to(CONTENT_TYPE, this.contentType), TuplesKt.to("timeout", Integer.valueOf(this.timeout))})));
        } catch (Exception unused) {
            string = EMPTY_JSON;
        }
        Intrinsics.checkNotNullExpressionValue(string, "try {\n            JSONOb…     EMPTY_JSON\n        }");
        return new DataEntity(string);
    }

    /* JADX INFO: compiled from: SignalHit.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0015\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0000¢\u0006\u0002\b\rR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/adobe/marketing/mobile/signal/internal/SignalHit$Companion;", SignalHit.EMPTY_JSON, "()V", "BODY", SignalHit.EMPTY_JSON, "CONTENT_TYPE", "EMPTY_JSON", "TIME_OUT", "URL", "from", "Lcom/adobe/marketing/mobile/signal/internal/SignalHit;", "dataEntity", "Lcom/adobe/marketing/mobile/services/DataEntity;", "from$signal_phoneRelease", "signal_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final SignalHit from$signal_phoneRelease(DataEntity dataEntity) {
            JSONObject jSONObject;
            Intrinsics.checkNotNullParameter(dataEntity, "dataEntity");
            String data = dataEntity.getData();
            if (data == null) {
                data = SignalHit.EMPTY_JSON;
            }
            try {
                jSONObject = new JSONObject(data);
            } catch (Exception unused) {
                jSONObject = new JSONObject();
            }
            String strOptString = jSONObject.optString("url");
            Intrinsics.checkNotNullExpressionValue(strOptString, "jsonObject.optString(URL)");
            String strOptString2 = jSONObject.optString("body");
            Intrinsics.checkNotNullExpressionValue(strOptString2, "jsonObject.optString(BODY)");
            String strOptString3 = jSONObject.optString(SignalHit.CONTENT_TYPE);
            Intrinsics.checkNotNullExpressionValue(strOptString3, "jsonObject.optString(CONTENT_TYPE)");
            return new SignalHit(strOptString, strOptString2, strOptString3, jSONObject.optInt("timeout", 0));
        }
    }

    public final /* synthetic */ int timeout$signal_phoneRelease(int i) {
        int i2 = this.timeout;
        return i2 > 0 ? i2 : i;
    }
}
