package com.segment.analytics.kotlin.core;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u001a'\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0017\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0002\b\b\u001a\b\u0010\t\u001a\u00020\nH\u0000¨\u0006\u000b"}, d2 = {"Analytics", "Lcom/segment/analytics/kotlin/core/Analytics;", "writeKey", "", "configs", "Lkotlin/Function1;", "Lcom/segment/analytics/kotlin/core/Configuration;", "", "Lkotlin/ExtensionFunctionType;", "isAndroid", "", "core"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class AnalyticsKt {
    public static final boolean isAndroid() {
        return true;
    }

    @NotNull
    public static final Analytics Analytics(@NotNull String str, @NotNull Function1<? super Configuration, Unit> function1) {
        Intrinsics.checkNotNullParameter(str, "writeKey");
        Intrinsics.checkNotNullParameter(function1, "configs");
        if (isAndroid()) {
            throw new IllegalStateException("Using JVM Analytics initializer in Android platform. Context is required in constructor!");
        }
        Configuration configuration = new Configuration(str, null, null, false, false, false, false, 0, 0, null, null, false, null, null, null, null, 65534, null);
        function1.invoke(configuration);
        return new Analytics(configuration);
    }
}
