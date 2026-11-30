package com.disney.wdpro.facilityui.model.finderfilter;

import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.facility.model.FinderConfigurationModel;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0013\b\u0086\b\u0018\u0000 !2\u00020\u0001:\u0001\"BI\u0012\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\b\u0010\tB1\b\u0016\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\b\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0014\u001a\u00020\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R.\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR.\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0016\u001a\u0004\b\u001b\u0010\u0018\"\u0004\b\u001c\u0010\u001aR.\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0016\u001a\u0004\b\u001d\u0010\u0018\"\u0004\b\u001e\u0010\u001aR\u0016\u0010\u001f\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006#"}, d2 = {"Lcom/disney/wdpro/facilityui/model/finderfilter/FilterSelections;", "", "", "", "", "locationSelections", "facetSelections", "facetIdSelections", "<init>", "(Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;)V", "(Ljava/util/Map;Ljava/util/Map;)V", "", "e", "()J", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/Map;", "f", "()Ljava/util/Map;", "setLocationSelections", "(Ljava/util/Map;)V", "d", "setFacetSelections", "c", "setFacetIdSelections", "lastUpdatedTime", "J", "Companion", "a", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class FilterSelections {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static final int DEFAULT_TIMEOUT_HOURS = 36;
    private static final int MILLIS_IN_HOUR = 3600000;

    @NotNull
    private static final String SHARED_PREFS_KEY;

    @NotNull
    private static final Type TYPE;

    @NotNull
    private Map<String, Boolean> facetIdSelections;

    @NotNull
    private Map<String, Boolean> facetSelections;
    private long lastUpdatedTime;

    @NotNull
    private Map<String, Boolean> locationSelections;

    /* JADX INFO: renamed from: com.disney.wdpro.facilityui.model.finderfilter.FilterSelections$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bR \u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u0012\u0004\b\u000e\u0010\u0003\u001a\u0004\b\f\u0010\rR \u0010\u0010\u001a\u00020\u000f8\u0006X\u0087D¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u0012\u0004\b\u0014\u0010\u0003\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0017\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/facilityui/model/finderfilter/FilterSelections$a;", "", "<init>", "()V", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "liveConfigurations", "", "c", "(Lcom/disney/wdpro/commons/config/LiveConfigurations;)I", "Ljava/lang/reflect/Type;", "TYPE", "Ljava/lang/reflect/Type;", "b", "()Ljava/lang/reflect/Type;", "getTYPE$annotations", "", "SHARED_PREFS_KEY", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "getSHARED_PREFS_KEY$annotations", "DEFAULT_TIMEOUT_HOURS", "I", "MILLIS_IN_HOUR", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final String a() {
            return FilterSelections.SHARED_PREFS_KEY;
        }

        @NotNull
        public final Type b() {
            return FilterSelections.TYPE;
        }

        @JvmStatic
        public final int c(@NotNull LiveConfigurations liveConfigurations) {
            FinderConfigurationModel.FinderConfig config;
            Integer hoursForFilterReset;
            Intrinsics.checkNotNullParameter(liveConfigurations, "liveConfigurations");
            FinderConfigurationModel finderConfiguration = liveConfigurations.getFinderConfiguration();
            return ((finderConfiguration == null || (config = finderConfiguration.getConfig()) == null || (hoursForFilterReset = config.getHoursForFilterReset()) == null) ? FilterSelections.DEFAULT_TIMEOUT_HOURS : hoursForFilterReset.intValue()) * FilterSelections.MILLIS_IN_HOUR;
        }

        private Companion() {
        }
    }

    static {
        Type type = new TypeToken<FilterSelections>() { // from class: com.disney.wdpro.facilityui.model.finderfilter.FilterSelections$Companion$TYPE$1
        }.getType();
        Intrinsics.checkNotNull(type);
        TYPE = type;
        SHARED_PREFS_KEY = "SelectedFilters.Finder";
    }

    public FilterSelections() {
        this(null, null, null, 7, null);
    }

    @NotNull
    public static final String g() {
        return INSTANCE.a();
    }

    @NotNull
    public static final Type h() {
        return INSTANCE.b();
    }

    @JvmStatic
    public static final int i(@NotNull LiveConfigurations liveConfigurations) {
        return INSTANCE.c(liveConfigurations);
    }

    @NotNull
    public final Map<String, Boolean> c() {
        return this.facetIdSelections;
    }

    @NotNull
    public final Map<String, Boolean> d() {
        return this.facetSelections;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final long getLastUpdatedTime() {
        return this.lastUpdatedTime;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FilterSelections)) {
            return false;
        }
        FilterSelections filterSelections = (FilterSelections) other;
        return Intrinsics.areEqual(this.locationSelections, filterSelections.locationSelections) && Intrinsics.areEqual(this.facetSelections, filterSelections.facetSelections) && Intrinsics.areEqual(this.facetIdSelections, filterSelections.facetIdSelections);
    }

    @NotNull
    public final Map<String, Boolean> f() {
        return this.locationSelections;
    }

    public int hashCode() {
        return (((this.locationSelections.hashCode() * 31) + this.facetSelections.hashCode()) * 31) + this.facetIdSelections.hashCode();
    }

    @NotNull
    public String toString() {
        return "FilterSelections(locationSelections=" + this.locationSelections + ", facetSelections=" + this.facetSelections + ", facetIdSelections=" + this.facetIdSelections + ")";
    }

    public FilterSelections(@NotNull Map<String, Boolean> map, @NotNull Map<String, Boolean> map2, @NotNull Map<String, Boolean> map3) {
        Intrinsics.checkNotNullParameter(map, "locationSelections");
        Intrinsics.checkNotNullParameter(map2, "facetSelections");
        Intrinsics.checkNotNullParameter(map3, "facetIdSelections");
        this.locationSelections = map;
        this.facetSelections = map2;
        this.facetIdSelections = map3;
        this.lastUpdatedTime = System.currentTimeMillis();
    }

    public /* synthetic */ FilterSelections(Map map, Map map2, Map map3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new HashMap() : map, (i & 2) != 0 ? new HashMap() : map2, (i & 4) != 0 ? new HashMap() : map3);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FilterSelections(@NotNull Map<String, Boolean> map, @NotNull Map<String, Boolean> map2) {
        this(map, map2, new HashMap());
        Intrinsics.checkNotNullParameter(map, "locationSelections");
        Intrinsics.checkNotNullParameter(map2, "facetSelections");
    }
}
