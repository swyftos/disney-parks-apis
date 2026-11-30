package com.disney.id.android.model;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.core.token.ClaimAnomaly;
import com.disney.id.android.core.token.ClaimAnomalyReporter;
import com.disney.id.android.core.token.ClaimReader;
import com.disney.id.android.dependencyinjection.DIDagger;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.id.android.uxproxy.UXProxyConstants;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0001\u0018\u0000 \u00102\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\"\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002¨\u0006\u0011"}, d2 = {"Lcom/disney/id/android/model/OPTokenDeserializer;", "Lcom/google/gson/JsonDeserializer;", "Lcom/disney/id/android/model/OPToken;", "<init>", "()V", "deserialize", "json", "Lcom/google/gson/JsonElement;", "typeOfT", "Ljava/lang/reflect/Type;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Lcom/google/gson/JsonDeserializationContext;", "readProfile", "Lcom/disney/id/android/model/OPTokenProfile;", "claims", "Lcom/disney/id/android/core/token/ClaimReader;", "Companion", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nOPTokenDeserializer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OPTokenDeserializer.kt\ncom/disney/id/android/model/OPTokenDeserializer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,74:1\n1#2:75\n*E\n"})
public final class OPTokenDeserializer implements JsonDeserializer<OPToken> {
    public static final int $stable = 0;

    @NotNull
    private static final Companion Companion = new Companion(null);

    @Deprecated
    @NotNull
    public static final String SOURCE = "optoken";

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/disney/id/android/model/OPTokenDeserializer$Companion;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "SOURCE", C4Constants.LogDomain.DEFAULT, "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    private final OPTokenProfile readProfile(ClaimReader claims) {
        return new OPTokenProfile(claims.string("sub"), ClaimReader.stringList$default(claims, "aud", false, 2, null), claims.string("iss"), claims.m20long(UXProxyConstants.DeviceCapabilities.PLATFORM_EXPERIENCE_KEY), claims.m20long("iat"), claims.string("sid"));
    }

    @Nullable
    /* JADX INFO: renamed from: deserialize, reason: merged with bridge method [inline-methods] */
    public OPToken m109deserialize(@NotNull JsonElement json, @NotNull Type typeOfT, @NotNull JsonDeserializationContext context) {
        OPTokenProfile oPTokenProfile;
        OPTokenProfile profile;
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(typeOfT, "typeOfT");
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        ClaimAnomalyReporter claimAnomalyReporter = DIDagger.INSTANCE.getComponent$IdentitySDK_release().claimAnomalyReporter();
        if (!json.isJsonObject()) {
            ClaimAnomalyReporter.report$default(claimAnomalyReporter, SOURCE, CollectionsKt.listOf(new ClaimAnomaly("token", "notObject")), null, 4, null);
            return null;
        }
        JsonObject asJsonObject = json.getAsJsonObject();
        Intrinsics.checkNotNull(asJsonObject);
        ClaimReader claimReader = new ClaimReader(asJsonObject, null, 2, null);
        JsonElement jsonElement = asJsonObject.get("profile");
        if (jsonElement == null || jsonElement.isJsonNull()) {
            jsonElement = null;
        }
        if (jsonElement != null) {
            if (jsonElement.isJsonObject()) {
                JsonObject asJsonObject2 = jsonElement.getAsJsonObject();
                Intrinsics.checkNotNullExpressionValue(asJsonObject2, "getAsJsonObject(...)");
                profile = readProfile(new ClaimReader(asJsonObject2, claimReader.getAnomalies()));
            } else {
                claimReader.getAnomalies().add(new ClaimAnomaly("profile", "notObject"));
                profile = null;
            }
            oPTokenProfile = profile;
        } else {
            oPTokenProfile = null;
        }
        String strString = claimReader.string(com.disney.id.android.Token.ACCESS_TOKEN);
        OPToken oPToken = strString != null ? new OPToken(strString, claimReader.m19int("expires_in"), claimReader.string("refresh_token"), claimReader.m19int("refresh_expires_in"), claimReader.string("id_token"), claimReader.string("token_type"), claimReader.string("issued_token_type"), claimReader.string("scope"), oPTokenProfile) : null;
        ClaimAnomalyReporter.report$default(claimAnomalyReporter, SOURCE, claimReader.getAnomalies(), null, 4, null);
        return oPToken;
    }
}
