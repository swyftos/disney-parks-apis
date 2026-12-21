package com.allegion.analytics.tracker;

import android.util.Pair;
import com.amplitude.android.migration.DatabaseConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SpreadBuilder;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b \u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0005¢\u0006\u0002\u0010\u0002JQ\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u000622\u0010\b\u001a\u001a\u0012\u0016\b\u0001\u0012\u0012\u0012\u0004\u0012\u00020\u000b\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\n0\t\"\u0012\u0012\u0004\u0012\u00020\u000b\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\nH&¢\u0006\u0002\u0010\fJQ\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u000b22\u0010\b\u001a\u001a\u0012\u0016\b\u0001\u0012\u0012\u0012\u0004\u0012\u00020\u000b\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\n0\t\"\u0012\u0012\u0004\u0012\u00020\u000b\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\nH&¢\u0006\u0002\u0010\rJO\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u000622\u0010\b\u001a\u001a\u0012\u0016\b\u0001\u0012\u0012\u0012\u0004\u0012\u00020\u000b\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\n0\t\"\u0012\u0012\u0004\u0012\u00020\u000b\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\n¢\u0006\u0002\u0010\fJO\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u000b22\u0010\b\u001a\u001a\u0012\u0016\b\u0001\u0012\u0012\u0012\u0004\u0012\u00020\u000b\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\n0\t\"\u0012\u0012\u0004\u0012\u00020\u000b\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\n¢\u0006\u0002\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000bH&JO\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u000622\u0010\b\u001a\u001a\u0012\u0016\b\u0001\u0012\u0012\u0012\u0004\u0012\u00020\u000b\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\n0\t\"\u0012\u0012\u0004\u0012\u00020\u000b\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\n¢\u0006\u0002\u0010\fJO\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u000b22\u0010\b\u001a\u001a\u0012\u0016\b\u0001\u0012\u0012\u0012\u0004\u0012\u00020\u000b\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\n0\t\"\u0012\u0012\u0004\u0012\u00020\u000b\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\n¢\u0006\u0002\u0010\r¨\u0006\u0012"}, d2 = {"Lcom/allegion/analytics/tracker/AlBaseAnalyticsEventTracker;", "", "()V", DatabaseConstants.EVENT_FIELD, "", "category", "", "action", "args", "", "Landroid/util/Pair;", "", "(II[Landroid/util/Pair;)V", "(Ljava/lang/String;Ljava/lang/String;[Landroid/util/Pair;)V", "failureEvent", "screenName", "successEvent", "Companion", "Analytics_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public abstract class AlBaseAnalyticsEventTracker {

    @NotNull
    public static final String EVENT_CATEGORY_SCREEN = "Screen";

    @NotNull
    public static final String EVENT_PROPERTY_DELIMITER = " ";

    @NotNull
    public static final String EVENT_PROPERTY_SUCCESSFUL = "Successful";

    @NotNull
    public static final String EVENT_PROPERTY_SUCCESSFUL_FALSE = "False";

    @NotNull
    public static final String EVENT_PROPERTY_SUCCESSFUL_TRUE = "True";

    public abstract void event(int category, int action, @NotNull Pair<String, ? extends Object>... args);

    public abstract void event(@NotNull String category, @NotNull String action, @NotNull Pair<String, ? extends Object>... args);

    public abstract void screenName(@NotNull String screenName);

    public final void successEvent(int category, int action, @NotNull Pair<String, ? extends Object>... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        SpreadBuilder spreadBuilder = new SpreadBuilder(2);
        spreadBuilder.add(new Pair("Successful", "True"));
        spreadBuilder.addSpread(args);
        event(category, action, (Pair<String, ? extends Object>[]) spreadBuilder.toArray(new Pair[spreadBuilder.size()]));
    }

    public final void successEvent(@NotNull String category, @NotNull String action, @NotNull Pair<String, ? extends Object>... args) {
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(args, "args");
        SpreadBuilder spreadBuilder = new SpreadBuilder(2);
        spreadBuilder.add(new Pair("Successful", "True"));
        spreadBuilder.addSpread(args);
        event(category, action, (Pair<String, ? extends Object>[]) spreadBuilder.toArray(new Pair[spreadBuilder.size()]));
    }

    public final void failureEvent(int category, int action, @NotNull Pair<String, ? extends Object>... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        SpreadBuilder spreadBuilder = new SpreadBuilder(2);
        spreadBuilder.add(new Pair("Successful", "False"));
        spreadBuilder.addSpread(args);
        event(category, action, (Pair<String, ? extends Object>[]) spreadBuilder.toArray(new Pair[spreadBuilder.size()]));
    }

    public final void failureEvent(@NotNull String category, @NotNull String action, @NotNull Pair<String, ? extends Object>... args) {
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(args, "args");
        SpreadBuilder spreadBuilder = new SpreadBuilder(2);
        spreadBuilder.add(new Pair("Successful", "False"));
        spreadBuilder.addSpread(args);
        event(category, action, (Pair<String, ? extends Object>[]) spreadBuilder.toArray(new Pair[spreadBuilder.size()]));
    }
}
