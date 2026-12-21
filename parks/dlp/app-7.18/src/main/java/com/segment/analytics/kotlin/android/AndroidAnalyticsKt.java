package com.segment.analytics.kotlin.android;

import android.content.Context;
import android.content.Intent;
import com.segment.analytics.kotlin.android.plugins.AndroidContextPlugin;
import com.segment.analytics.kotlin.android.plugins.AndroidLifecyclePlugin;
import com.segment.analytics.kotlin.android.utilities.DeepLinkUtils;
import com.segment.analytics.kotlin.core.Analytics;
import com.segment.analytics.kotlin.core.Configuration;
import com.tagcommander.lib.p000serverside.schemas.TCEventPropertiesNames;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
@Metadata(d1 = {"\u00000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0016\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005\u001a/\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\n\u001a\u001e\u0010\u000b\u001a\u00020\t*\u00020\u00012\b\u0010\f\u001a\u0004\u0018\u00010\u00032\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u001a\f\u0010\u000f\u001a\u00020\t*\u00020\u0001H\u0002¨\u0006\u0010"}, d2 = {"Analytics", "Lcom/segment/analytics/kotlin/core/Analytics;", "writeKey", "", TCEventPropertiesNames.TCE_CONTEXT, "Landroid/content/Context;", "configs", "Lkotlin/Function1;", "Lcom/segment/analytics/kotlin/core/Configuration;", "", "Lkotlin/ExtensionFunctionType;", "openUrl", TCEventPropertiesNames.TCE_REFERRER, "intent", "Landroid/content/Intent;", "startup", "android_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAndroidAnalytics.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidAnalytics.kt\ncom/segment/analytics/kotlin/android/AndroidAnalyticsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,101:1\n1#2:102\n*E\n"})
public final class AndroidAnalyticsKt {
    @NotNull
    public static final Analytics Analytics(@NotNull String str, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(str, "writeKey");
        Intrinsics.checkNotNullParameter(context, TCEventPropertiesNames.TCE_CONTEXT);
        if (StringsKt.isBlank(str)) {
            throw new IllegalArgumentException("writeKey cannot be blank ");
        }
        Analytics analytics = new Analytics(new Configuration(str, context, AndroidStorageProvider.INSTANCE, false, false, false, false, 0, 0, null, null, false, null, null, null, null, 65528, null));
        startup(analytics);
        return analytics;
    }

    @NotNull
    public static final Analytics Analytics(@NotNull String str, @NotNull Context context, @NotNull Function1<? super Configuration, Unit> function1) {
        Intrinsics.checkNotNullParameter(str, "writeKey");
        Intrinsics.checkNotNullParameter(context, TCEventPropertiesNames.TCE_CONTEXT);
        Intrinsics.checkNotNullParameter(function1, "configs");
        Analytics.INSTANCE.setLogger(new AndroidLogger());
        if (StringsKt.isBlank(str)) {
            throw new IllegalArgumentException("writeKey cannot be blank ");
        }
        Configuration configuration = new Configuration(str, context, AndroidStorageProvider.INSTANCE, false, false, false, false, 0, 0, null, null, false, null, null, null, null, 65528, null);
        function1.invoke(configuration);
        Analytics analytics = new Analytics(configuration);
        startup(analytics);
        return analytics;
    }

    private static final void startup(Analytics analytics) {
        analytics.add(new AndroidContextPlugin());
        analytics.add(new AndroidLifecyclePlugin());
    }

    public static final void openUrl(@NotNull Analytics analytics, @Nullable String str, @Nullable Intent intent) {
        Intrinsics.checkNotNullParameter(analytics, "<this>");
        new DeepLinkUtils(analytics).trackDeepLinkFrom(str, intent);
    }
}
