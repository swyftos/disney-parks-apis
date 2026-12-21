package com.segment.analytics.kotlin.android.utilities;

import android.content.Intent;
import android.net.Uri;
import com.segment.analytics.kotlin.core.Analytics;
import com.tagcommander.lib.p000serverside.schemas.TCEventPropertiesNames;
import com.urbanairship.AirshipConfigOptions;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObjectBuilder;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001a\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\r"}, d2 = {"Lcom/segment/analytics/kotlin/android/utilities/DeepLinkUtils;", "", AirshipConfigOptions.FEATURE_ANALYTICS, "Lcom/segment/analytics/kotlin/core/Analytics;", "(Lcom/segment/analytics/kotlin/core/Analytics;)V", "getAnalytics", "()Lcom/segment/analytics/kotlin/core/Analytics;", "trackDeepLinkFrom", "", TCEventPropertiesNames.TCE_REFERRER, "", "intent", "Landroid/content/Intent;", "android_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDeepLinkUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeepLinkUtils.kt\ncom/segment/analytics/kotlin/android/utilities/DeepLinkUtils\n+ 2 JsonElementBuilders.kt\nkotlinx/serialization/json/JsonElementBuildersKt\n*L\n1#1,36:1\n28#2,4:37\n*S KotlinDebug\n*F\n+ 1 DeepLinkUtils.kt\ncom/segment/analytics/kotlin/android/utilities/DeepLinkUtils\n*L\n16#1:37,4\n*E\n"})
public final class DeepLinkUtils {
    private final Analytics analytics;

    public DeepLinkUtils(@NotNull Analytics analytics) {
        Intrinsics.checkNotNullParameter(analytics, AirshipConfigOptions.FEATURE_ANALYTICS);
        this.analytics = analytics;
    }

    @NotNull
    public final Analytics getAnalytics() {
        return this.analytics;
    }

    public final void trackDeepLinkFrom(@Nullable String referrer, @Nullable Intent intent) {
        if (intent == null || intent.getData() == null) {
            return;
        }
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        if (referrer != null) {
            JsonElementBuildersKt.put(jsonObjectBuilder, TCEventPropertiesNames.TCE_REFERRER, referrer);
        }
        Uri data = intent.getData();
        if (data != null) {
            if (data.isHierarchical()) {
                for (String str : data.getQueryParameterNames()) {
                    String queryParameter = data.getQueryParameter(str);
                    if (queryParameter != null && StringsKt.trim(queryParameter).toString().length() > 0) {
                        Intrinsics.checkNotNullExpressionValue(str, "parameter");
                        JsonElementBuildersKt.put(jsonObjectBuilder, str, queryParameter);
                    }
                }
            }
            JsonElementBuildersKt.put(jsonObjectBuilder, TCEventPropertiesNames.TCE_URL, data.toString());
        }
        Analytics.track$default(this.analytics, "Deep Link Opened", jsonObjectBuilder.build(), (Function1) null, 4, (Object) null);
    }
}
