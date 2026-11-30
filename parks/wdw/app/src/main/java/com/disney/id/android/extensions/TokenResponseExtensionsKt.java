package com.disney.id.android.extensions;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.core.logging.LogCategory;
import com.disney.id.android.core.logging.Stumper;
import com.disney.id.android.core.token.TokenResponse;
import com.disney.id.android.core.utilities.GsonUtils;
import com.disney.id.android.error.TelemetryErrorCategory;
import com.disney.id.android.error.TelemetryErrorCode;
import com.disney.id.android.telemetry.Telemetry;
import com.disney.id.android.telemetry.TelemetryEventKey;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a0\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\u0001H\u0000¨\u0006\n"}, d2 = {"getSessionData", C4Constants.LogDomain.DEFAULT, "Lcom/disney/id/android/core/token/TokenResponse;", "stumper", "Lcom/disney/id/android/core/logging/Stumper;", "telemetry", "Lcom/disney/id/android/telemetry/Telemetry;", "telemetryEventKey", "Lcom/disney/id/android/telemetry/TelemetryEventKey;", "tag", "IdentitySDK_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Instrumented
@SourceDebugExtension({"SMAP\nTokenResponseExtensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TokenResponseExtensions.kt\ncom/disney/id/android/extensions/TokenResponseExtensionsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,45:1\n1#2:46\n*E\n"})
public final class TokenResponseExtensionsKt {
    @Nullable
    public static final String getSessionData(@NotNull TokenResponse tokenResponse, @NotNull Stumper stumper, @NotNull Telemetry telemetry, @Nullable TelemetryEventKey telemetryEventKey, @NotNull String str) {
        Intrinsics.checkNotNullParameter(tokenResponse, "<this>");
        Intrinsics.checkNotNullParameter(stumper, "stumper");
        Intrinsics.checkNotNullParameter(telemetry, "telemetry");
        Intrinsics.checkNotNullParameter(str, "tag");
        try {
            JsonObject session = tokenResponse.getSession();
            if (session == null) {
                return null;
            }
            Gson gsonCreateStandardGson$default = GsonUtils.Companion.createStandardGson$default(GsonUtils.INSTANCE, false, false, false, 7, null);
            return gsonCreateStandardGson$default == null ? gsonCreateStandardGson$default.toJson(session) : GsonInstrumentation.toJson(gsonCreateStandardGson$default, session);
        } catch (Exception e) {
            Stumper.e$default(stumper, str, "Failed to parse session data: " + e.getMessage(), LogCategory.TOKEN, null, 8, null);
            if (telemetryEventKey != null) {
                Telemetry.appendCodes$default(telemetry, telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_INVALID_VALUE, "error(" + e.getMessage() + ")", null, null, 48, null);
            }
            return null;
        }
    }
}
