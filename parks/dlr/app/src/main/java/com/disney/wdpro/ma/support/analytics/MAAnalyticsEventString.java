package com.disney.wdpro.ma.support.analytics;

import com.disney.wdpro.ma.support.analytics.slist.MAAnalyticsSList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes10.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00122\u00020\u0001:\u0002\u0011\u0012B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\t\u001a\u00020\u0004H\u0016J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsEventString;", MAAnalyticsSList.EMPTY, "events", MAAnalyticsSList.EMPTY, MAAnalyticsSList.EMPTY, "<init>", "(Ljava/util/Map;)V", "getEvents", "()Ljava/util/Map;", "toString", "component1", "copy", "equals", MAAnalyticsSList.EMPTY, "other", "hashCode", MAAnalyticsSList.EMPTY, "Builder", "Companion", "ma-analytics_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MAAnalyticsEventString {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String EVENT_SEPARATOR = ",";

    @NotNull
    private final Map<String, String> events;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0007\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006J\r\u0010\n\u001a\u00020\u000bH\u0000¢\u0006\u0002\b\fR\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsEventString$Builder;", MAAnalyticsSList.EMPTY, "<init>", "()V", "events", MAAnalyticsSList.EMPTY, MAAnalyticsSList.EMPTY, "addEvent", "key", "value", "build", "Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsEventString;", "build$ma_analytics_release", "ma-analytics_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {

        @NotNull
        private Map<String, String> events = new LinkedHashMap();

        @NotNull
        public final Builder addEvent(@NotNull String key, @NotNull String value) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(value, "value");
            this.events.put(key, value);
            return this;
        }

        @NotNull
        public final MAAnalyticsEventString build$ma_analytics_release() {
            return new MAAnalyticsEventString(this.events);
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\u0006\u001a\u00020\u00072\u001b\b\u0002\u0010\b\u001a\u0015\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t¢\u0006\u0002\b\fH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsEventString$Companion;", MAAnalyticsSList.EMPTY, "<init>", "()V", "EVENT_SEPARATOR", MAAnalyticsSList.EMPTY, "create", "Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsEventString;", "action", "Lkotlin/Function1;", "Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsEventString$Builder;", MAAnalyticsSList.EMPTY, "Lkotlin/ExtensionFunctionType;", "ma-analytics_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ MAAnalyticsEventString create$default(Companion companion, Function1 function1, int i, Object obj) {
            if ((i & 1) != 0) {
                function1 = null;
            }
            return companion.create(function1);
        }

        @JvmStatic
        @NotNull
        public final MAAnalyticsEventString create(@Nullable Function1<? super Builder, Unit> action) {
            Builder builder = new Builder();
            if (action != null) {
                action.invoke(builder);
            }
            return builder.build$ma_analytics_release();
        }

        private Companion() {
        }
    }

    public MAAnalyticsEventString(@NotNull Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "events");
        this.events = map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MAAnalyticsEventString copy$default(MAAnalyticsEventString mAAnalyticsEventString, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            map = mAAnalyticsEventString.events;
        }
        return mAAnalyticsEventString.copy(map);
    }

    @JvmStatic
    @NotNull
    public static final MAAnalyticsEventString create(@Nullable Function1<? super Builder, Unit> function1) {
        return INSTANCE.create(function1);
    }

    @NotNull
    public final Map<String, String> component1() {
        return this.events;
    }

    @NotNull
    public final MAAnalyticsEventString copy(@NotNull Map<String, String> events) {
        Intrinsics.checkNotNullParameter(events, "events");
        return new MAAnalyticsEventString(events);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof MAAnalyticsEventString) && Intrinsics.areEqual(this.events, ((MAAnalyticsEventString) other).events);
    }

    @NotNull
    public final Map<String, String> getEvents() {
        return this.events;
    }

    public int hashCode() {
        return this.events.hashCode();
    }

    @NotNull
    public String toString() {
        return CollectionsKt.joinToString$default(this.events.keySet(), EVENT_SEPARATOR, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
    }
}
