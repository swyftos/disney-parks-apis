package com.disney.wdpro.sag.data.datasource.database;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0002\f\rB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoInfo;", "", "<init>", "()V", "config", "Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoInfo$Config;", "getConfig", "()Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoInfo$Config;", "findMerchandiseConfig", "Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoInfo$FindMerchandiseConfig;", "getFindMerchandiseConfig", "()Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoInfo$FindMerchandiseConfig;", "Config", "FindMerchandiseConfig", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class ScanAndGoInfo {
    public static final int $stable = 8;

    @Nullable
    private final Config config;

    @Nullable
    private final FindMerchandiseConfig findMerchandiseConfig;

    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001:\u0005%&'()B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0007R\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0016¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u001a¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\u001d\u001a\u0004\u0018\u00010\u001e¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0013\u0010!\u001a\u0004\u0018\u00010\"¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$¨\u0006*"}, d2 = {"Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoInfo$Config;", "", "<init>", "()V", "minAppVersion", "", "getMinAppVersion", "()Ljava/lang/String;", "supportedBarcodeFormats", "", "getSupportedBarcodeFormats", "()Ljava/util/List;", "minAppVersionGeolocationEnabled", "getMinAppVersionGeolocationEnabled", "minAppVersionQRGeolocationEnabled", "getMinAppVersionQRGeolocationEnabled", "geolocationRadiusInMeters", "", "getGeolocationRadiusInMeters", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "storesList", "Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoInfo$Config$LocationsNearMeConfig;", "getStoresList", "()Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoInfo$Config$LocationsNearMeConfig;", "threatMetrix", "Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoInfo$Config$ThreatMetrixConfig;", "getThreatMetrix", "()Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoInfo$Config$ThreatMetrixConfig;", "newRelicLogging", "Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoInfo$Config$NewRelicLoggingConfig;", "getNewRelicLogging", "()Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoInfo$Config$NewRelicLoggingConfig;", "storeListUplift", "Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoInfo$Config$StoreListUplift;", "getStoreListUplift", "()Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoInfo$Config$StoreListUplift;", "LocationsNearMeConfig", "StoreListConfig", "ThreatMetrixConfig", "NewRelicLoggingConfig", "StoreListUplift", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class Config {
        public static final int $stable = 8;

        @Nullable
        private final Integer geolocationRadiusInMeters;

        @Nullable
        private final String minAppVersion;

        @Nullable
        private final String minAppVersionGeolocationEnabled;

        @Nullable
        private final String minAppVersionQRGeolocationEnabled;

        @Nullable
        private final NewRelicLoggingConfig newRelicLogging;

        @Nullable
        private final StoreListUplift storeListUplift;

        @Nullable
        private final LocationsNearMeConfig storesList;

        @Nullable
        private final List<String> supportedBarcodeFormats;

        @Nullable
        private final ThreatMetrixConfig threatMetrix;

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoInfo$Config$LocationsNearMeConfig;", "", "<init>", "()V", "locationsNearMe", "Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoInfo$Config$StoreListConfig;", "getLocationsNearMe", "()Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoInfo$Config$StoreListConfig;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class LocationsNearMeConfig {
            public static final int $stable = 0;

            @Nullable
            private final StoreListConfig locationsNearMe;

            @Nullable
            public final StoreListConfig getLocationsNearMe() {
                return this.locationsNearMe;
            }
        }

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoInfo$Config$NewRelicLoggingConfig;", "", "<init>", "()V", "blockList", "", "", "getBlockList", "()Ljava/util/List;", "maxAppVersionLegacyEnabled", "getMaxAppVersionLegacyEnabled", "()Ljava/lang/String;", "minAppVersionEnabled", "getMinAppVersionEnabled", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class NewRelicLoggingConfig {
            public static final int $stable = 8;

            @Nullable
            private final List<String> blockList;

            @Nullable
            private final String maxAppVersionLegacyEnabled;

            @Nullable
            private final String minAppVersionEnabled;

            @Nullable
            public final List<String> getBlockList() {
                return this.blockList;
            }

            @Nullable
            public final String getMaxAppVersionLegacyEnabled() {
                return this.maxAppVersionLegacyEnabled;
            }

            @Nullable
            public final String getMinAppVersionEnabled() {
                return this.minAppVersionEnabled;
            }
        }

        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007R\u0015\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\n\u0010\u0007R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoInfo$Config$StoreListConfig;", "", "<init>", "()V", "maxDistance", "", "getMaxDistance", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "maxLocations", "getMaxLocations", "minAppVersion", "", "getMinAppVersion", "()Ljava/lang/String;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class StoreListConfig {
            public static final int $stable = 0;

            @Nullable
            private final Integer maxDistance;

            @Nullable
            private final Integer maxLocations;

            @Nullable
            private final String minAppVersion;

            @Nullable
            public final Integer getMaxDistance() {
                return this.maxDistance;
            }

            @Nullable
            public final Integer getMaxLocations() {
                return this.maxLocations;
            }

            @Nullable
            public final String getMinAppVersion() {
                return this.minAppVersion;
            }
        }

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoInfo$Config$StoreListUplift;", "", "<init>", "()V", "minAppVersion", "", "getMinAppVersion", "()Ljava/lang/String;", "learnMoreDeeplink", "getLearnMoreDeeplink", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class StoreListUplift {
            public static final int $stable = 0;

            @Nullable
            private final String learnMoreDeeplink;

            @Nullable
            private final String minAppVersion;

            @Nullable
            public final String getLearnMoreDeeplink() {
                return this.learnMoreDeeplink;
            }

            @Nullable
            public final String getMinAppVersion() {
                return this.minAppVersion;
            }
        }

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoInfo$Config$ThreatMetrixConfig;", "", "<init>", "()V", "minAppVersion", "", "getMinAppVersion", "()Ljava/lang/String;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class ThreatMetrixConfig {
            public static final int $stable = 0;

            @Nullable
            private final String minAppVersion;

            @Nullable
            public final String getMinAppVersion() {
                return this.minAppVersion;
            }
        }

        @Nullable
        public final Integer getGeolocationRadiusInMeters() {
            return this.geolocationRadiusInMeters;
        }

        @Nullable
        public final String getMinAppVersion() {
            return this.minAppVersion;
        }

        @Nullable
        public final String getMinAppVersionGeolocationEnabled() {
            return this.minAppVersionGeolocationEnabled;
        }

        @Nullable
        public final String getMinAppVersionQRGeolocationEnabled() {
            return this.minAppVersionQRGeolocationEnabled;
        }

        @Nullable
        public final NewRelicLoggingConfig getNewRelicLogging() {
            return this.newRelicLogging;
        }

        @Nullable
        public final StoreListUplift getStoreListUplift() {
            return this.storeListUplift;
        }

        @Nullable
        public final LocationsNearMeConfig getStoresList() {
            return this.storesList;
        }

        @Nullable
        public final List<String> getSupportedBarcodeFormats() {
            return this.supportedBarcodeFormats;
        }

        @Nullable
        public final ThreatMetrixConfig getThreatMetrix() {
            return this.threatMetrix;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoInfo$FindMerchandiseConfig;", "", "<init>", "()V", "startUrl", "Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoInfo$FindMerchandiseConfig$UrlValue;", "getStartUrl", "()Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoInfo$FindMerchandiseConfig$UrlValue;", "UrlValue", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class FindMerchandiseConfig {
        public static final int $stable = 0;

        @Nullable
        private final UrlValue startUrl;

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoInfo$FindMerchandiseConfig$UrlValue;", "", "<init>", "()V", "latest", "", "getLatest", "()Ljava/lang/String;", "stage", "getStage", "prod", "getProd", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class UrlValue {
            public static final int $stable = 0;

            @Nullable
            private final String latest;

            @Nullable
            private final String prod;

            @Nullable
            private final String stage;

            @Nullable
            public final String getLatest() {
                return this.latest;
            }

            @Nullable
            public final String getProd() {
                return this.prod;
            }

            @Nullable
            public final String getStage() {
                return this.stage;
            }
        }

        @Nullable
        public final UrlValue getStartUrl() {
            return this.startUrl;
        }
    }

    @Nullable
    public final Config getConfig() {
        return this.config;
    }

    @Nullable
    public final FindMerchandiseConfig getFindMerchandiseConfig() {
        return this.findMerchandiseConfig;
    }
}
