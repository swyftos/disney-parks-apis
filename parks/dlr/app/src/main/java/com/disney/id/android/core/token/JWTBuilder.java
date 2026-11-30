package com.disney.id.android.core.token;

import android.util.Base64;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.core.logging.Stumper;
import com.disney.id.android.dependencyinjection.DIDagger;
import com.disney.id.android.error.TelemetryErrorCategory;
import com.disney.id.android.error.TelemetryErrorCode;
import com.disney.id.android.telemetry.Telemetry;
import com.disney.id.android.telemetry.TelemetryEventKey;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.wdpro.apcommerce.util.APCommerceConstants;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0001\u0018\u0000 '2\u00020\u0001:\u0001'B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\u00192\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0000¢\u0006\u0002\b\u001cJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001e\u001a\u00020\u0019H\u0002J\u001c\u0010\u001f\u001a\u0004\u0018\u00010 2\u0006\u0010!\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0002J\u0010\u0010\"\u001a\u00020\u00192\u0006\u0010#\u001a\u00020\u0019H\u0002J\u001a\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0002R\u001e\u0010\u0004\u001a\u00020\u00058\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\n\u001a\u00020\u000b8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0010\u001a\u00020\u00118\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006("}, d2 = {"Lcom/disney/id/android/core/token/JWTBuilder;", "", "<init>", "()V", "stumper", "Lcom/disney/id/android/core/logging/Stumper;", "getStumper$IdentitySDK_release", "()Lcom/disney/id/android/core/logging/Stumper;", "setStumper$IdentitySDK_release", "(Lcom/disney/id/android/core/logging/Stumper;)V", "telemetry", "Lcom/disney/id/android/telemetry/Telemetry;", "getTelemetry$IdentitySDK_release", "()Lcom/disney/id/android/telemetry/Telemetry;", "setTelemetry$IdentitySDK_release", "(Lcom/disney/id/android/telemetry/Telemetry;)V", "claimAnomalyReporter", "Lcom/disney/id/android/core/token/ClaimAnomalyReporter;", "getClaimAnomalyReporter$IdentitySDK_release", "()Lcom/disney/id/android/core/token/ClaimAnomalyReporter;", "setClaimAnomalyReporter$IdentitySDK_release", "(Lcom/disney/id/android/core/token/ClaimAnomalyReporter;)V", "jwtFromString", "Lcom/disney/id/android/core/token/JWT;", "encodedJWTString", "", "telemetryEventKey", "Lcom/disney/id/android/telemetry/TelemetryEventKey;", "jwtFromString$IdentitySDK_release", "issuerFromHeader", "headerSegment", "decodePayload", "Lcom/disney/id/android/core/token/JWT$Payload;", "encodedPayload", "base64Decode", OneIDTrackerEvent.EVENT_PARAM_REPORTING_SOURCE, "reportSerializationFailed", "", "logMessage", "Companion", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Instrumented
@SourceDebugExtension({"SMAP\nJWTBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JWTBuilder.kt\ncom/disney/id/android/core/token/JWTBuilder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,130:1\n1#2:131\n*E\n"})
public final class JWTBuilder {

    @NotNull
    private static final String TAG = "JWTBuilder";
    public ClaimAnomalyReporter claimAnomalyReporter;
    public Stumper stumper;
    public Telemetry telemetry;
    public static final int $stable = 8;

    public JWTBuilder() {
        DIDagger.INSTANCE.getComponent$IdentitySDK_release().inject(this);
    }

    private final String base64Decode(String source) {
        byte[] bArrDecode = Base64.decode(source, 11);
        Intrinsics.checkNotNull(bArrDecode);
        return new String(bArrDecode, Charsets.UTF_8);
    }

    private final JWT.Payload decodePayload(String encodedPayload, TelemetryEventKey telemetryEventKey) {
        if (encodedPayload.length() == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        try {
            Gson gsonCreate = new GsonBuilder().registerTypeAdapter(JWT.Payload.class, new JWTPayloadDeserializer(arrayList)).create();
            String strBase64Decode = base64Decode(encodedPayload);
            JWT.Payload payload = (JWT.Payload) (gsonCreate == null ? gsonCreate.fromJson(strBase64Decode, JWT.Payload.class) : GsonInstrumentation.fromJson(gsonCreate, strBase64Decode, JWT.Payload.class));
            getClaimAnomalyReporter$IdentitySDK_release().report("jwt", arrayList, telemetryEventKey);
            return payload;
        } catch (Exception e) {
            reportSerializationFailed("Invalid JWT. Unable to serialize payload from raw JWT: " + e.getLocalizedMessage(), telemetryEventKey);
            return null;
        }
    }

    private final String issuerFromHeader(String headerSegment) {
        JsonObject asJsonObject;
        JsonElement jsonElement;
        if (headerSegment.length() == 0) {
            return null;
        }
        try {
            JsonElement string = JsonParser.parseString(base64Decode(headerSegment));
            if (!string.isJsonObject()) {
                string = null;
            }
            if (string != null && (asJsonObject = string.getAsJsonObject()) != null && (jsonElement = asJsonObject.get("iss")) != null) {
                if (jsonElement.isJsonNull()) {
                    jsonElement = null;
                }
                if (jsonElement != null) {
                    return jsonElement.getAsString();
                }
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public static /* synthetic */ JWT jwtFromString$IdentitySDK_release$default(JWTBuilder jWTBuilder, String str, TelemetryEventKey telemetryEventKey, int i, Object obj) {
        if ((i & 2) != 0) {
            telemetryEventKey = null;
        }
        return jWTBuilder.jwtFromString$IdentitySDK_release(str, telemetryEventKey);
    }

    private final void reportSerializationFailed(String logMessage, TelemetryEventKey telemetryEventKey) {
        if (telemetryEventKey != null) {
            Telemetry.appendCodes$default(getTelemetry$IdentitySDK_release(), telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_INVALID_JSON, "error(jwtSerializationFailure)", null, null, 48, null);
        }
        Stumper.e$default(getStumper$IdentitySDK_release(), TAG, logMessage, null, null, 12, null);
    }

    @NotNull
    public final ClaimAnomalyReporter getClaimAnomalyReporter$IdentitySDK_release() {
        ClaimAnomalyReporter claimAnomalyReporter = this.claimAnomalyReporter;
        if (claimAnomalyReporter != null) {
            return claimAnomalyReporter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("claimAnomalyReporter");
        return null;
    }

    @NotNull
    public final Stumper getStumper$IdentitySDK_release() {
        Stumper stumper = this.stumper;
        if (stumper != null) {
            return stumper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("stumper");
        return null;
    }

    @NotNull
    public final Telemetry getTelemetry$IdentitySDK_release() {
        Telemetry telemetry = this.telemetry;
        if (telemetry != null) {
            return telemetry;
        }
        Intrinsics.throwUninitializedPropertyAccessException("telemetry");
        return null;
    }

    @Nullable
    public final JWT jwtFromString$IdentitySDK_release(@NotNull String encodedJWTString, @Nullable TelemetryEventKey telemetryEventKey) {
        Intrinsics.checkNotNullParameter(encodedJWTString, "encodedJWTString");
        List listSplit$default = StringsKt.split$default(encodedJWTString, new String[]{APCommerceConstants.POINT}, false, 0, 6, (Object) null);
        if (listSplit$default.size() >= 2) {
            JWT.Payload payloadDecodePayload = decodePayload((String) listSplit$default.get(1), telemetryEventKey);
            return new JWT(payloadDecodePayload, (payloadDecodePayload != null ? payloadDecodePayload.getIss() : null) == null ? issuerFromHeader((String) listSplit$default.get(0)) : null);
        }
        reportSerializationFailed("Invalid JWT. Expected at least 2 segments but found " + listSplit$default.size() + APCommerceConstants.POINT, telemetryEventKey);
        return null;
    }

    public final void setClaimAnomalyReporter$IdentitySDK_release(@NotNull ClaimAnomalyReporter claimAnomalyReporter) {
        Intrinsics.checkNotNullParameter(claimAnomalyReporter, "<set-?>");
        this.claimAnomalyReporter = claimAnomalyReporter;
    }

    public final void setStumper$IdentitySDK_release(@NotNull Stumper stumper) {
        Intrinsics.checkNotNullParameter(stumper, "<set-?>");
        this.stumper = stumper;
    }

    public final void setTelemetry$IdentitySDK_release(@NotNull Telemetry telemetry) {
        Intrinsics.checkNotNullParameter(telemetry, "<set-?>");
        this.telemetry = telemetry;
    }
}
