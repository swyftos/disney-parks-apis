package xq;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: xq.d, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u0000 \u00182\u00020\u0001:\u0004\u000e\u0019\u0016\u0012J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\f\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0004R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u001a"}, d2 = {"Lxq/d;", StringUtils.EMPTY, StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "isFeatureEnabled", "Ljava/lang/Boolean;", "c", "()Ljava/lang/Boolean;", "minEnabledAppVersion", "Ljava/lang/String;", "a", "Lxq/d$c;", "productTypes", "Lxq/d$c;", "b", "()Lxq/d$c;", "Companion", "d", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class HawkeyeRawConfigurationDocument {

    @NotNull
    public static final String ADMISSION_CARD_KEY = "ADMISSION_CARD";

    @NotNull
    public static final String MAGIC_BAND_KEY = "MAGICBAND";

    @NotNull
    public static final String MAGIC_BAND_PLUS_KEY = "MAGICBAND_PLUS";

    @NotNull
    public static final String MAIN_ENTRANCE_PASS_KEY = "MAIN_ENTRANCE_PASS";

    @Nullable
    private final Boolean isFeatureEnabled;

    @Nullable
    private final String minEnabledAppVersion;

    @Nullable
    private final ProductTypeConfig productTypes;

    /* JADX INFO: renamed from: xq.d$b */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0001\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0015\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0012\u001a\u0004\b\u0016\u0010\u0014¨\u0006\u0018"}, d2 = {"Lxq/d$b;", "Lxq/d$d;", StringUtils.EMPTY, "bandConnectionTimeoutInSeconds", "I", "b", "()I", "bandConnectionTimeoutInSecondsAfterUpdate", "c", "lowBatteryLevelThreshold", "d", "Lxq/d$b$a;", "tokenFetchingConfig", "Lxq/d$b$a;", "e", "()Lxq/d$b$a;", StringUtils.EMPTY, "isReassignAllowed", "Z", "g", "()Z", "isPhotoPassPopupEnabled", "f", "a", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends C0132d {
        private final int bandConnectionTimeoutInSeconds;
        private final int bandConnectionTimeoutInSecondsAfterUpdate;
        private final boolean isPhotoPassPopupEnabled;
        private final boolean isReassignAllowed;
        private final int lowBatteryLevelThreshold;

        @Nullable
        private final RawTokenFetchConfig tokenFetchingConfig;

        /* JADX INFO: renamed from: xq.d$b$a, reason: from toString */
        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\f\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0010\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0007R\u0017\u0010\u0013\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0011\u001a\u0004\b\u0014\u0010\u0007¨\u0006\u0015"}, d2 = {"Lxq/d$b$a;", StringUtils.EMPTY, StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "enabled", "Z", "a", "()Z", "fetchIntervalInSeconds", "I", "b", "tokensTTLInSeconds", "c", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class RawTokenFetchConfig {
            private final boolean enabled;
            private final int fetchIntervalInSeconds;
            private final int tokensTTLInSeconds;

            /* JADX INFO: renamed from: a, reason: from getter */
            public final boolean getEnabled() {
                return this.enabled;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final int getFetchIntervalInSeconds() {
                return this.fetchIntervalInSeconds;
            }

            /* JADX INFO: renamed from: c, reason: from getter */
            public final int getTokensTTLInSeconds() {
                return this.tokensTTLInSeconds;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof RawTokenFetchConfig)) {
                    return false;
                }
                RawTokenFetchConfig rawTokenFetchConfig = (RawTokenFetchConfig) other;
                return this.enabled == rawTokenFetchConfig.enabled && this.fetchIntervalInSeconds == rawTokenFetchConfig.fetchIntervalInSeconds && this.tokensTTLInSeconds == rawTokenFetchConfig.tokensTTLInSeconds;
            }

            public int hashCode() {
                return (((Boolean.hashCode(this.enabled) * 31) + Integer.hashCode(this.fetchIntervalInSeconds)) * 31) + Integer.hashCode(this.tokensTTLInSeconds);
            }

            @NotNull
            public String toString() {
                return "RawTokenFetchConfig(enabled=" + this.enabled + ", fetchIntervalInSeconds=" + this.fetchIntervalInSeconds + ", tokensTTLInSeconds=" + this.tokensTTLInSeconds + ")";
            }
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final int getBandConnectionTimeoutInSeconds() {
            return this.bandConnectionTimeoutInSeconds;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final int getBandConnectionTimeoutInSecondsAfterUpdate() {
            return this.bandConnectionTimeoutInSecondsAfterUpdate;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final int getLowBatteryLevelThreshold() {
            return this.lowBatteryLevelThreshold;
        }

        @Nullable
        /* JADX INFO: renamed from: e, reason: from getter */
        public final RawTokenFetchConfig getTokenFetchingConfig() {
            return this.tokenFetchingConfig;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final boolean getIsPhotoPassPopupEnabled() {
            return this.isPhotoPassPopupEnabled;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final boolean getIsReassignAllowed() {
            return this.isReassignAllowed;
        }
    }

    /* JADX INFO: renamed from: xq.d$c, reason: from toString */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0012\u0010\u0010R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u000e\u001a\u0004\b\u0014\u0010\u0010R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lxq/d$c;", StringUtils.EMPTY, StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Lxq/d$d;", "admissionCards", "Lxq/d$d;", "a", "()Lxq/d$d;", "magicBand", "b", "mainEntrancePass", "d", "Lxq/d$b;", "magicBandPlus", "Lxq/d$b;", "c", "()Lxq/d$b;", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ProductTypeConfig {

        @SerializedName("ADMISSION_CARD")
        @Nullable
        private final C0132d admissionCards;

        @SerializedName("MAGICBAND")
        @Nullable
        private final C0132d magicBand;

        @SerializedName("MAGICBAND_PLUS")
        @Nullable
        private final b magicBandPlus;

        @SerializedName("MAIN_ENTRANCE_PASS")
        @Nullable
        private final C0132d mainEntrancePass;

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final C0132d getAdmissionCards() {
            return this.admissionCards;
        }

        @Nullable
        /* JADX INFO: renamed from: b, reason: from getter */
        public final C0132d getMagicBand() {
            return this.magicBand;
        }

        @Nullable
        /* JADX INFO: renamed from: c, reason: from getter */
        public final b getMagicBandPlus() {
            return this.magicBandPlus;
        }

        @Nullable
        /* JADX INFO: renamed from: d, reason: from getter */
        public final C0132d getMainEntrancePass() {
            return this.mainEntrancePass;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ProductTypeConfig)) {
                return false;
            }
            ProductTypeConfig productTypeConfig = (ProductTypeConfig) other;
            return Intrinsics.areEqual(this.admissionCards, productTypeConfig.admissionCards) && Intrinsics.areEqual(this.magicBand, productTypeConfig.magicBand) && Intrinsics.areEqual(this.mainEntrancePass, productTypeConfig.mainEntrancePass) && Intrinsics.areEqual(this.magicBandPlus, productTypeConfig.magicBandPlus);
        }

        public int hashCode() {
            C0132d c0132d = this.admissionCards;
            int iHashCode = (c0132d == null ? 0 : c0132d.hashCode()) * 31;
            C0132d c0132d2 = this.magicBand;
            int iHashCode2 = (iHashCode + (c0132d2 == null ? 0 : c0132d2.hashCode())) * 31;
            C0132d c0132d3 = this.mainEntrancePass;
            int iHashCode3 = (iHashCode2 + (c0132d3 == null ? 0 : c0132d3.hashCode())) * 31;
            b bVar = this.magicBandPlus;
            return iHashCode3 + (bVar != null ? bVar.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ProductTypeConfig(admissionCards=" + this.admissionCards + ", magicBand=" + this.magicBand + ", mainEntrancePass=" + this.mainEntrancePass + ", magicBandPlus=" + this.magicBandPlus + ")";
        }
    }

    /* JADX INFO: renamed from: xq.d$d, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005R\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lxq/d$d;", StringUtils.EMPTY, StringUtils.EMPTY, "isReportLostEnabled", "Z", "()Z", StringUtils.EMPTY, StringUtils.EMPTY, "allowedActions", "Ljava/util/List;", "a", "()Ljava/util/List;", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static class C0132d {

        @Nullable
        private final List<String> allowedActions;
        private final boolean isReportLostEnabled;

        @Nullable
        public final List<String> a() {
            return this.allowedActions;
        }
    }

    @Nullable
    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getMinEnabledAppVersion() {
        return this.minEnabledAppVersion;
    }

    @Nullable
    /* JADX INFO: renamed from: b, reason: from getter */
    public final ProductTypeConfig getProductTypes() {
        return this.productTypes;
    }

    @Nullable
    /* JADX INFO: renamed from: c, reason: from getter */
    public final Boolean getIsFeatureEnabled() {
        return this.isFeatureEnabled;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HawkeyeRawConfigurationDocument)) {
            return false;
        }
        HawkeyeRawConfigurationDocument hawkeyeRawConfigurationDocument = (HawkeyeRawConfigurationDocument) other;
        return Intrinsics.areEqual(this.isFeatureEnabled, hawkeyeRawConfigurationDocument.isFeatureEnabled) && Intrinsics.areEqual(this.minEnabledAppVersion, hawkeyeRawConfigurationDocument.minEnabledAppVersion) && Intrinsics.areEqual(this.productTypes, hawkeyeRawConfigurationDocument.productTypes);
    }

    public int hashCode() {
        Boolean bool = this.isFeatureEnabled;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        String str = this.minEnabledAppVersion;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        ProductTypeConfig productTypeConfig = this.productTypes;
        return iHashCode2 + (productTypeConfig != null ? productTypeConfig.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "HawkeyeRawConfigurationDocument(isFeatureEnabled=" + this.isFeatureEnabled + ", minEnabledAppVersion=" + this.minEnabledAppVersion + ", productTypes=" + this.productTypes + ")";
    }
}
