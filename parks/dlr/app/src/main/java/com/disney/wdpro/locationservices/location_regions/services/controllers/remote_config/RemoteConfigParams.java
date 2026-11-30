package com.disney.wdpro.locationservices.location_regions.services.controllers.remote_config;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.locationservices.location_regions.services.enums.Source;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0011B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/services/controllers/remote_config/RemoteConfigParams;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "queryParams", "Lcom/disney/wdpro/locationservices/location_regions/services/controllers/remote_config/RemoteConfigParams$QueryParams;", "<init>", "(Lcom/disney/wdpro/locationservices/location_regions/services/controllers/remote_config/RemoteConfigParams$QueryParams;)V", "getQueryParams", "()Lcom/disney/wdpro/locationservices/location_regions/services/controllers/remote_config/RemoteConfigParams$QueryParams;", "component1", "copy", "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", "hashCode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "toString", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "QueryParams", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class RemoteConfigParams {

    @NotNull
    private final QueryParams queryParams;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\bHÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003JE\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006!"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/services/controllers/remote_config/RemoteConfigParams$QueryParams;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "manufacturer", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "model", "os", "platform", "source", "Lcom/disney/wdpro/locationservices/location_regions/services/enums/Source;", "version", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/locationservices/location_regions/services/enums/Source;Ljava/lang/String;)V", "getManufacturer", "()Ljava/lang/String;", "getModel", "getOs", "getPlatform", "getSource", "()Lcom/disney/wdpro/locationservices/location_regions/services/enums/Source;", "getVersion", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", "hashCode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "toString", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class QueryParams {

        @NotNull
        private final String manufacturer;

        @NotNull
        private final String model;

        @NotNull
        private final String os;

        @NotNull
        private final String platform;

        @NotNull
        private final Source source;

        @NotNull
        private final String version;

        public QueryParams(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull Source source, @NotNull String str5) {
            Intrinsics.checkNotNullParameter(str, "manufacturer");
            Intrinsics.checkNotNullParameter(str2, "model");
            Intrinsics.checkNotNullParameter(str3, "os");
            Intrinsics.checkNotNullParameter(str4, "platform");
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(str5, "version");
            this.manufacturer = str;
            this.model = str2;
            this.os = str3;
            this.platform = str4;
            this.source = source;
            this.version = str5;
        }

        public static /* synthetic */ QueryParams copy$default(QueryParams queryParams, String str, String str2, String str3, String str4, Source source, String str5, int i, Object obj) {
            if ((i & 1) != 0) {
                str = queryParams.manufacturer;
            }
            if ((i & 2) != 0) {
                str2 = queryParams.model;
            }
            if ((i & 4) != 0) {
                str3 = queryParams.os;
            }
            if ((i & 8) != 0) {
                str4 = queryParams.platform;
            }
            if ((i & 16) != 0) {
                source = queryParams.source;
            }
            if ((i & 32) != 0) {
                str5 = queryParams.version;
            }
            Source source2 = source;
            String str6 = str5;
            return queryParams.copy(str, str2, str3, str4, source2, str6);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getManufacturer() {
            return this.manufacturer;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getModel() {
            return this.model;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getOs() {
            return this.os;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getPlatform() {
            return this.platform;
        }

        @NotNull
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final Source getSource() {
            return this.source;
        }

        @NotNull
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getVersion() {
            return this.version;
        }

        @NotNull
        public final QueryParams copy(@NotNull String manufacturer, @NotNull String model, @NotNull String os, @NotNull String platform, @NotNull Source source, @NotNull String version) {
            Intrinsics.checkNotNullParameter(manufacturer, "manufacturer");
            Intrinsics.checkNotNullParameter(model, "model");
            Intrinsics.checkNotNullParameter(os, "os");
            Intrinsics.checkNotNullParameter(platform, "platform");
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(version, "version");
            return new QueryParams(manufacturer, model, os, platform, source, version);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof QueryParams)) {
                return false;
            }
            QueryParams queryParams = (QueryParams) other;
            return Intrinsics.areEqual(this.manufacturer, queryParams.manufacturer) && Intrinsics.areEqual(this.model, queryParams.model) && Intrinsics.areEqual(this.os, queryParams.os) && Intrinsics.areEqual(this.platform, queryParams.platform) && this.source == queryParams.source && Intrinsics.areEqual(this.version, queryParams.version);
        }

        @NotNull
        public final String getManufacturer() {
            return this.manufacturer;
        }

        @NotNull
        public final String getModel() {
            return this.model;
        }

        @NotNull
        public final String getOs() {
            return this.os;
        }

        @NotNull
        public final String getPlatform() {
            return this.platform;
        }

        @NotNull
        public final Source getSource() {
            return this.source;
        }

        @NotNull
        public final String getVersion() {
            return this.version;
        }

        public int hashCode() {
            return (((((((((this.manufacturer.hashCode() * 31) + this.model.hashCode()) * 31) + this.os.hashCode()) * 31) + this.platform.hashCode()) * 31) + this.source.hashCode()) * 31) + this.version.hashCode();
        }

        @NotNull
        public String toString() {
            return "QueryParams(manufacturer=" + this.manufacturer + ", model=" + this.model + ", os=" + this.os + ", platform=" + this.platform + ", source=" + this.source + ", version=" + this.version + ")";
        }
    }

    public RemoteConfigParams(@NotNull QueryParams queryParams) {
        Intrinsics.checkNotNullParameter(queryParams, "queryParams");
        this.queryParams = queryParams;
    }

    public static /* synthetic */ RemoteConfigParams copy$default(RemoteConfigParams remoteConfigParams, QueryParams queryParams, int i, Object obj) {
        if ((i & 1) != 0) {
            queryParams = remoteConfigParams.queryParams;
        }
        return remoteConfigParams.copy(queryParams);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final QueryParams getQueryParams() {
        return this.queryParams;
    }

    @NotNull
    public final RemoteConfigParams copy(@NotNull QueryParams queryParams) {
        Intrinsics.checkNotNullParameter(queryParams, "queryParams");
        return new RemoteConfigParams(queryParams);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof RemoteConfigParams) && Intrinsics.areEqual(this.queryParams, ((RemoteConfigParams) other).queryParams);
    }

    @NotNull
    public final QueryParams getQueryParams() {
        return this.queryParams;
    }

    public int hashCode() {
        return this.queryParams.hashCode();
    }

    @NotNull
    public String toString() {
        return "RemoteConfigParams(queryParams=" + this.queryParams + ")";
    }
}
