package com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.default_remote_config.default_config_generator;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.locationservices.location_regions.data.storage.common.DataMapper;
import com.disney.wdpro.locationservices.location_regions.data.storage.common.model.SourceData;
import com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.default_remote_config.DefaultRemoteConfigGenerator;
import com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.default_remote_config.DefaultRemoteConfigHolderProvider;
import com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.model.ClientConfigData;
import com.disney.wdpro.locationservices.location_regions.services.enums.Source;
import com.disney.wdpro.locationservices.location_regions.services.models.remote_config.ClientConfig;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B%\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0002H\u0016J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0002H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00030\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/default_remote_config/default_config_generator/DefaultRemoteConfigGeneratorData;", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/default_remote_config/DefaultRemoteConfigGenerator;", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/common/model/SourceData;", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/model/ClientConfigData;", "holderProvider", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/default_remote_config/DefaultRemoteConfigHolderProvider;", "mapper", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/common/DataMapper;", "Lcom/disney/wdpro/locationservices/location_regions/services/models/remote_config/ClientConfig;", "<init>", "(Lcom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/default_remote_config/DefaultRemoteConfigHolderProvider;Lcom/disney/wdpro/locationservices/location_regions/data/storage/common/DataMapper;)V", "getDefaultRemoteConfigFor", "source", "getSourceFromData", "Lcom/disney/wdpro/locationservices/location_regions/services/enums/Source;", "sourceData", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class DefaultRemoteConfigGeneratorData implements DefaultRemoteConfigGenerator<SourceData, ClientConfigData> {
    private final DefaultRemoteConfigHolderProvider holderProvider;
    private final DataMapper<ClientConfig, ClientConfigData> mapper;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SourceData.values().length];
            try {
                iArr[SourceData.ROVER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SourceData.WDW_PARK_APP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SourceData.CAST_APP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[SourceData.PLAY_APP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[SourceData.DLR_PARK_APP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[SourceData.HKDL_PARK_APP.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[SourceData.LRR.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[SourceData.OPSHEET.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public DefaultRemoteConfigGeneratorData(DefaultRemoteConfigHolderProvider defaultRemoteConfigHolderProvider, DataMapper<ClientConfig, ClientConfigData> dataMapper) {
        Intrinsics.checkNotNullParameter(defaultRemoteConfigHolderProvider, "holderProvider");
        Intrinsics.checkNotNullParameter(dataMapper, "mapper");
        this.holderProvider = defaultRemoteConfigHolderProvider;
        this.mapper = dataMapper;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final Source getSourceFromData(SourceData sourceData) throws NoWhenBranchMatchedException {
        switch (WhenMappings.$EnumSwitchMapping$0[sourceData.ordinal()]) {
            case 1:
                return Source.ROVER;
            case 2:
                return Source.WDW_PARK_APP;
            case 3:
                return Source.CAST_APP;
            case 4:
                return Source.PLAY_APP;
            case 5:
                return Source.DLR_PARK_APP;
            case 6:
                return Source.HKDL_PARK_APP;
            case 7:
                return Source.LRR;
            case 8:
                return Source.OPSHEET;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @Override // com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.default_remote_config.DefaultRemoteConfigGenerator
    public ClientConfigData getDefaultRemoteConfigFor(SourceData source) {
        Intrinsics.checkNotNullParameter(source, "source");
        return this.mapper.mapToData(this.holderProvider.getHolder(getSourceFromData(source)).getDefaultRemoteConfig());
    }
}
