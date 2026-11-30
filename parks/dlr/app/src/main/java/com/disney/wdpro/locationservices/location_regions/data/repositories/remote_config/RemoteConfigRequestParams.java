package com.disney.wdpro.locationservices.location_regions.data.repositories.remote_config;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.locationservices.location_regions.data.repositories.common.model.SourceDTO;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\bHÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003JE\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006!"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/data/repositories/remote_config/RemoteConfigRequestParams;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "manufacturer", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "model", "os", "platform", "source", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/SourceDTO;", "version", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/SourceDTO;Ljava/lang/String;)V", "getManufacturer", "()Ljava/lang/String;", "getModel", "getOs", "getPlatform", "getSource", "()Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/SourceDTO;", "getVersion", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", "hashCode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "toString", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class RemoteConfigRequestParams {

    @NotNull
    private final String manufacturer;

    @NotNull
    private final String model;

    @NotNull
    private final String os;

    @NotNull
    private final String platform;

    @NotNull
    private final SourceDTO source;

    @NotNull
    private final String version;

    public RemoteConfigRequestParams(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull SourceDTO sourceDTO, @NotNull String str5) {
        Intrinsics.checkNotNullParameter(str, "manufacturer");
        Intrinsics.checkNotNullParameter(str2, "model");
        Intrinsics.checkNotNullParameter(str3, "os");
        Intrinsics.checkNotNullParameter(str4, "platform");
        Intrinsics.checkNotNullParameter(sourceDTO, "source");
        Intrinsics.checkNotNullParameter(str5, "version");
        this.manufacturer = str;
        this.model = str2;
        this.os = str3;
        this.platform = str4;
        this.source = sourceDTO;
        this.version = str5;
    }

    public static /* synthetic */ RemoteConfigRequestParams copy$default(RemoteConfigRequestParams remoteConfigRequestParams, String str, String str2, String str3, String str4, SourceDTO sourceDTO, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = remoteConfigRequestParams.manufacturer;
        }
        if ((i & 2) != 0) {
            str2 = remoteConfigRequestParams.model;
        }
        if ((i & 4) != 0) {
            str3 = remoteConfigRequestParams.os;
        }
        if ((i & 8) != 0) {
            str4 = remoteConfigRequestParams.platform;
        }
        if ((i & 16) != 0) {
            sourceDTO = remoteConfigRequestParams.source;
        }
        if ((i & 32) != 0) {
            str5 = remoteConfigRequestParams.version;
        }
        SourceDTO sourceDTO2 = sourceDTO;
        String str6 = str5;
        return remoteConfigRequestParams.copy(str, str2, str3, str4, sourceDTO2, str6);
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
    public final SourceDTO getSource() {
        return this.source;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getVersion() {
        return this.version;
    }

    @NotNull
    public final RemoteConfigRequestParams copy(@NotNull String manufacturer, @NotNull String model, @NotNull String os, @NotNull String platform, @NotNull SourceDTO source, @NotNull String version) {
        Intrinsics.checkNotNullParameter(manufacturer, "manufacturer");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(os, "os");
        Intrinsics.checkNotNullParameter(platform, "platform");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(version, "version");
        return new RemoteConfigRequestParams(manufacturer, model, os, platform, source, version);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RemoteConfigRequestParams)) {
            return false;
        }
        RemoteConfigRequestParams remoteConfigRequestParams = (RemoteConfigRequestParams) other;
        return Intrinsics.areEqual(this.manufacturer, remoteConfigRequestParams.manufacturer) && Intrinsics.areEqual(this.model, remoteConfigRequestParams.model) && Intrinsics.areEqual(this.os, remoteConfigRequestParams.os) && Intrinsics.areEqual(this.platform, remoteConfigRequestParams.platform) && this.source == remoteConfigRequestParams.source && Intrinsics.areEqual(this.version, remoteConfigRequestParams.version);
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
    public final SourceDTO getSource() {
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
        return "RemoteConfigRequestParams(manufacturer=" + this.manufacturer + ", model=" + this.model + ", os=" + this.os + ", platform=" + this.platform + ", source=" + this.source + ", version=" + this.version + ")";
    }
}
