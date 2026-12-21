package com.allegion.analytics.tracker;

import android.util.Pair;
import androidx.annotation.StringRes;
import com.allegion.analytics.config.AlAnalyticsInstanceProvider;
import com.allegion.analytics.config.AlSegmentAnalyticsConfig;
import com.allegion.analytics.config.IAlAnalyticsConfig;
import com.amplitude.android.migration.DatabaseConstants;
import com.segment.analytics.kotlin.core.Analytics;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.TestOnly;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0000\u0018\u0000 \u00172\u00020\u00012\u00020\u0002:\u0001\u0017B\u000f\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005JU\u0010\b\u001a\u00020\t2\b\b\u0001\u0010\n\u001a\u00020\u000b2\b\b\u0001\u0010\f\u001a\u00020\u000b22\u0010\r\u001a\u001a\u0012\u0016\b\u0001\u0012\u0012\u0012\u0004\u0012\u00020\u0010\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00110\u000f0\u000e\"\u0012\u0012\u0004\u0012\u00020\u0010\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00110\u000fH\u0016¢\u0006\u0002\u0010\u0012JQ\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u001022\u0010\r\u001a\u001a\u0012\u0016\b\u0001\u0012\u0012\u0012\u0004\u0012\u00020\u0010\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00110\u000f0\u000e\"\u0012\u0012\u0004\u0012\u00020\u0010\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00110\u000fH\u0016¢\u0006\u0002\u0010\u0013J\u0015\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¢\u0006\u0002\b\u0015J\u0010\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u0010H\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/allegion/analytics/tracker/AlSegmentEventTracker;", "Lcom/allegion/analytics/tracker/IAlEventTracker;", "Lcom/allegion/analytics/tracker/AlBaseAnalyticsEventTracker;", "config", "Lcom/allegion/analytics/config/AlSegmentAnalyticsConfig;", "(Lcom/allegion/analytics/config/AlSegmentAnalyticsConfig;)V", "analytics", "Lcom/segment/analytics/kotlin/core/Analytics;", DatabaseConstants.EVENT_FIELD, "", "category", "", "action", "args", "", "Landroid/util/Pair;", "", "", "(II[Landroid/util/Pair;)V", "(Ljava/lang/String;Ljava/lang/String;[Landroid/util/Pair;)V", "injectMockAnalytics", "injectMockAnalytics$Analytics_release", "screenName", "Companion", "Analytics_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAlSegmentEventTracker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlSegmentEventTracker.kt\ncom/allegion/analytics/tracker/AlSegmentEventTracker\n+ 2 JsonElementBuilders.kt\nkotlinx/serialization/json/JsonElementBuildersKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,60:1\n28#2,3:61\n31#2:66\n13309#3,2:64\n*S KotlinDebug\n*F\n+ 1 AlSegmentEventTracker.kt\ncom/allegion/analytics/tracker/AlSegmentEventTracker\n*L\n45#1:61,3\n45#1:66\n46#1:64,2\n*E\n"})
public final class AlSegmentEventTracker extends AlBaseAnalyticsEventTracker implements IAlEventTracker {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private Analytics analytics;

    @NotNull
    private final AlSegmentAnalyticsConfig config;

    public /* synthetic */ AlSegmentEventTracker(AlSegmentAnalyticsConfig alSegmentAnalyticsConfig, DefaultConstructorMarker defaultConstructorMarker) {
        this(alSegmentAnalyticsConfig);
    }

    private AlSegmentEventTracker(AlSegmentAnalyticsConfig alSegmentAnalyticsConfig) {
        this.config = alSegmentAnalyticsConfig;
        this.analytics = AlAnalyticsInstanceProvider.INSTANCE.initializeSegmentAnalytics(alSegmentAnalyticsConfig);
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/allegion/analytics/tracker/AlSegmentEventTracker$Companion;", "", "()V", "instance", "Lcom/allegion/analytics/tracker/AlSegmentEventTracker;", "config", "Lcom/allegion/analytics/config/IAlAnalyticsConfig;", "Analytics_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @NotNull
        public final AlSegmentEventTracker instance(@NotNull IAlAnalyticsConfig config) {
            Intrinsics.checkNotNullParameter(config, "config");
            return new AlSegmentEventTracker((AlSegmentAnalyticsConfig) config, null);
        }
    }

    @Override // com.allegion.analytics.tracker.AlBaseAnalyticsEventTracker, com.allegion.analytics.tracker.IAlEventTracker
    public void event(@NotNull String category, @NotNull String action, @NotNull Pair<String, ? extends Object>... args) {
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(args, "args");
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        for (Pair<String, ? extends Object> pair : args) {
            Object obj = pair.first;
            Intrinsics.checkNotNullExpressionValue(obj, "first");
            JsonElementBuildersKt.put(jsonObjectBuilder, (String) obj, String.valueOf(pair.second));
        }
        Analytics.track$default(this.analytics, category + " " + action, jsonObjectBuilder.build(), (Function1) null, 4, (Object) null);
    }

    @Override // com.allegion.analytics.tracker.AlBaseAnalyticsEventTracker, com.allegion.analytics.tracker.IAlEventTracker
    public void event(@StringRes int category, @StringRes int action, @NotNull Pair<String, ? extends Object>... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        String string = this.config.getApplication().getApplicationContext().getString(category);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = this.config.getApplication().getApplicationContext().getString(action);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        event(string, string2, (Pair<String, ? extends Object>[]) Arrays.copyOf(args, args.length));
    }

    @Override // com.allegion.analytics.tracker.AlBaseAnalyticsEventTracker, com.allegion.analytics.tracker.IAlEventTracker
    public void screenName(@NotNull String screenName) {
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Analytics.screen$default(this.analytics, "Screen " + screenName, (JsonObject) null, (String) null, (Function1) null, 14, (Object) null);
    }

    @TestOnly
    public final void injectMockAnalytics$Analytics_release(@NotNull Analytics analytics) {
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        this.analytics = analytics;
    }
}
