package com.disney.id.android.core.token;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.id.android.uxproxy.UXProxyConstants;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u000e\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007J \u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/disney/id/android/core/token/JWTPayloadDeserializer;", "Lcom/google/gson/JsonDeserializer;", "Lcom/disney/id/android/core/token/JWT$Payload;", "anomalies", C4Constants.LogDomain.DEFAULT, "Lcom/disney/id/android/core/token/ClaimAnomaly;", "<init>", "(Ljava/util/List;)V", "deserialize", "json", "Lcom/google/gson/JsonElement;", "typeOfT", "Ljava/lang/reflect/Type;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Lcom/google/gson/JsonDeserializationContext;", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class JWTPayloadDeserializer implements JsonDeserializer<JWT.Payload> {
    public static final int $stable = 8;

    @NotNull
    private final List<ClaimAnomaly> anomalies;

    /* JADX WARN: Illegal instructions before constructor call */
    public JWTPayloadDeserializer() {
        List list = null;
        this(list, 1, list);
    }

    public JWTPayloadDeserializer(@NotNull List<ClaimAnomaly> list) {
        Intrinsics.checkNotNullParameter(list, "anomalies");
        this.anomalies = list;
    }

    @NotNull
    /* JADX INFO: renamed from: deserialize, reason: merged with bridge method [inline-methods] */
    public JWT.Payload m21deserialize(@NotNull JsonElement json, @NotNull Type typeOfT, @NotNull JsonDeserializationContext context) {
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(typeOfT, "typeOfT");
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        if (!json.isJsonObject()) {
            this.anomalies.add(new ClaimAnomaly("payload", json.isJsonArray() ? "array" : "primitive"));
            return new JWT.Payload(null, null, null, null, null, null, null, null, null, null, null, null);
        }
        JsonObject asJsonObject = json.getAsJsonObject();
        Intrinsics.checkNotNullExpressionValue(asJsonObject, "getAsJsonObject(...)");
        ClaimReader claimReader = new ClaimReader(asJsonObject, this.anomalies);
        return new JWT.Payload(claimReader.string("sub"), ClaimReader.stringList$default(claimReader, "amr", false, 2, null), claimReader.string("iss"), claimReader.string(OneIDTrackerEvent.EVENT_PARAM_CLIENT_ID), claimReader.string("sid"), ClaimReader.stringList$default(claimReader, "aud", false, 2, null), claimReader.stringList("scp", true), ClaimReader.stringList$default(claimReader, "acr", false, 2, null), claimReader.m20long("auth_time"), claimReader.m20long(UXProxyConstants.DeviceCapabilities.PLATFORM_EXPERIENCE_KEY), claimReader.string("jti"), claimReader.m20long("iat"));
    }

    public /* synthetic */ JWTPayloadDeserializer(List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new ArrayList() : list);
    }
}
