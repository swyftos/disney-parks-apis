package com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.default_remote_config;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.locationservices.location_regions.commons.DeviceInfo;
import com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.default_remote_config.default_config_holders.DLRParkAppDefaultRemoteConfigHolder;
import com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.default_remote_config.default_config_holders.GenericDefaultRemoteConfigHolder;
import com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.default_remote_config.default_config_holders.HKDLParkAppDefaultRemoteConfigHolder;
import com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.default_remote_config.default_config_holders.PlayAppDefaultRemoteConfigHolder;
import com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.default_remote_config.default_config_holders.WDWParkAppDefaultRemoteConfigHolder;
import com.disney.wdpro.locationservices.location_regions.services.enums.Source;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/default_remote_config/DefaultRemoteConfigHolderProviderImpl;", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/default_remote_config/DefaultRemoteConfigHolderProvider;", "deviceInfo", "Lcom/disney/wdpro/locationservices/location_regions/commons/DeviceInfo;", "<init>", "(Lcom/disney/wdpro/locationservices/location_regions/commons/DeviceInfo;)V", "getHolder", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/default_remote_config/DefaultRemoteConfigHolder;", "source", "Lcom/disney/wdpro/locationservices/location_regions/services/enums/Source;", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class DefaultRemoteConfigHolderProviderImpl implements DefaultRemoteConfigHolderProvider {
    private final DeviceInfo deviceInfo;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Source.values().length];
            try {
                iArr[Source.WDW_PARK_APP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Source.DLR_PARK_APP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Source.PLAY_APP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Source.HKDL_PARK_APP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public DefaultRemoteConfigHolderProviderImpl(DeviceInfo deviceInfo) {
        Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
        this.deviceInfo = deviceInfo;
    }

    @Override // com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.default_remote_config.DefaultRemoteConfigHolderProvider
    public DefaultRemoteConfigHolder getHolder(Source source) {
        Intrinsics.checkNotNullParameter(source, "source");
        int i = WhenMappings.$EnumSwitchMapping$0[source.ordinal()];
        if (i == 1) {
            return new WDWParkAppDefaultRemoteConfigHolder(this.deviceInfo);
        }
        if (i == 2) {
            return new DLRParkAppDefaultRemoteConfigHolder(this.deviceInfo);
        }
        if (i != 3) {
            return i != 4 ? new GenericDefaultRemoteConfigHolder(source, this.deviceInfo) : new HKDLParkAppDefaultRemoteConfigHolder(this.deviceInfo);
        }
        return new PlayAppDefaultRemoteConfigHolder(this.deviceInfo);
    }
}
