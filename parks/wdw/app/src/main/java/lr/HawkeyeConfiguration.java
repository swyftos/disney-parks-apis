package lr;

import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: lr.a, reason: from toString */
/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000f\b\u0086\b\u0018\u0000 \u001b2\u00020\u0001:\u0002\u0017\u0019B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0017\u0010\fR#\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Llr/a;", "", "", "isEnabled", "", "minVersion", "", "Llr/a$b;", "mediaTypeConfiguration", "<init>", "(ZLjava/lang/String;Ljava/util/Map;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "c", "()Z", "Ljava/lang/String;", "b", "Ljava/util/Map;", "a", "()Ljava/util/Map;", "Companion", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class HawkeyeConfiguration {

    @NotNull
    public static final String ADMISSION_CONFIGURATION = "ADMISSION_CARD";

    @NotNull
    public static final String MAGIC_BAND_CONFIGURATION = "MAGICBAND";

    @NotNull
    public static final String MAGIC_BAND_PLUS_CONFIGURATION = "MAGICBAND_PLUS";

    @NotNull
    public static final String MAIN_ENTRANCE_PASS_CONFIGURATION = "MAIN_ENTRANCE_PASS";
    private final boolean isEnabled;

    @NotNull
    private final Map<String, b> mediaTypeConfiguration;

    @NotNull
    private final String minVersion;

    /* JADX INFO: renamed from: lr.a$b */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\b\nB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u0006\u0082\u0001\u0002\f\r¨\u0006\u000e"}, d2 = {"Llr/a$b;", "", "<init>", "()V", "", "c", "()Z", "isReportAsLostEnabled", "b", "isDeactivateEnabled", "a", "isActivateEnabled", "Llr/a$b$a;", "Llr/a$b$b;", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class b {

        /* JADX INFO: renamed from: lr.a$b$a, reason: collision with other inner class name and from toString */
        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0013\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u001eB[\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00022\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0004\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001a\u001a\u0004\b\u001d\u0010\u001cR\u001a\u0010\u0005\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001e\u0010\u001cR\u001a\u0010\u0006\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001f\u0010\u001cR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010 \u001a\u0004\b!\u0010\u0015R\u0017\u0010\t\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\t\u0010 \u001a\u0004\b\"\u0010\u0015R\u0017\u0010\n\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\n\u0010 \u001a\u0004\b#\u0010\u0015R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010$\u001a\u0004\b%\u0010&R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u001a\u001a\u0004\b'\u0010\u001cR\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u001a\u001a\u0004\b(\u0010\u001c¨\u0006)"}, d2 = {"Llr/a$b$a;", "Llr/a$b;", "", "isReportAsLostEnabled", "isDeactivateEnabled", "isActivateEnabled", "isFoundEnabled", "", "bandConnectionTimeoutInSeconds", "bandConnectionTimeoutInSecondsAfterUpdate", "lowBatteryLevelThreshold", "Llr/a$b$a$a;", "tokenFetchingConfig", "isReassignAllowed", "isPhotoPassPopupEnabled", "<init>", "(ZZZZIIILlr/a$b$a$a;ZZ)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "c", "()Z", "b", "a", "g", "I", "d", "getBandConnectionTimeoutInSecondsAfterUpdate", "e", "Llr/a$b$a$a;", "f", "()Llr/a$b$a$a;", "i", "h", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class MagicBandPlus extends b {
            private final int bandConnectionTimeoutInSeconds;
            private final int bandConnectionTimeoutInSecondsAfterUpdate;
            private final boolean isActivateEnabled;
            private final boolean isDeactivateEnabled;
            private final boolean isFoundEnabled;
            private final boolean isPhotoPassPopupEnabled;
            private final boolean isReassignAllowed;
            private final boolean isReportAsLostEnabled;
            private final int lowBatteryLevelThreshold;

            @NotNull
            private final TokenFetchConfig tokenFetchingConfig;

            /* JADX INFO: renamed from: lr.a$b$a$a, reason: collision with other inner class name and from toString */
            @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0015\u0010\rR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0014\u001a\u0004\b\u0016\u0010\r¨\u0006\u0017"}, d2 = {"Llr/a$b$a$a;", "", "", "isFetchingEnabled", "", "fetchIntervalInSeconds", "tokensTTLInSeconds", "<init>", "(ZII)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "c", "()Z", "I", "a", "b", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final /* data */ class TokenFetchConfig {
                private final int fetchIntervalInSeconds;
                private final boolean isFetchingEnabled;
                private final int tokensTTLInSeconds;

                public TokenFetchConfig(boolean z, int i, int i2) {
                    this.isFetchingEnabled = z;
                    this.fetchIntervalInSeconds = i;
                    this.tokensTTLInSeconds = i2;
                }

                /* JADX INFO: renamed from: a, reason: from getter */
                public final int getFetchIntervalInSeconds() {
                    return this.fetchIntervalInSeconds;
                }

                /* JADX INFO: renamed from: b, reason: from getter */
                public final int getTokensTTLInSeconds() {
                    return this.tokensTTLInSeconds;
                }

                /* JADX INFO: renamed from: c, reason: from getter */
                public final boolean getIsFetchingEnabled() {
                    return this.isFetchingEnabled;
                }

                public boolean equals(@Nullable Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof TokenFetchConfig)) {
                        return false;
                    }
                    TokenFetchConfig tokenFetchConfig = (TokenFetchConfig) other;
                    return this.isFetchingEnabled == tokenFetchConfig.isFetchingEnabled && this.fetchIntervalInSeconds == tokenFetchConfig.fetchIntervalInSeconds && this.tokensTTLInSeconds == tokenFetchConfig.tokensTTLInSeconds;
                }

                public int hashCode() {
                    return (((Boolean.hashCode(this.isFetchingEnabled) * 31) + Integer.hashCode(this.fetchIntervalInSeconds)) * 31) + Integer.hashCode(this.tokensTTLInSeconds);
                }

                @NotNull
                public String toString() {
                    return "TokenFetchConfig(isFetchingEnabled=" + this.isFetchingEnabled + ", fetchIntervalInSeconds=" + this.fetchIntervalInSeconds + ", tokensTTLInSeconds=" + this.tokensTTLInSeconds + ")";
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MagicBandPlus(boolean z, boolean z2, boolean z3, boolean z4, int i, int i2, int i3, @NotNull TokenFetchConfig tokenFetchConfig, boolean z5, boolean z6) {
                super(null);
                Intrinsics.checkNotNullParameter(tokenFetchConfig, "tokenFetchingConfig");
                this.isReportAsLostEnabled = z;
                this.isDeactivateEnabled = z2;
                this.isActivateEnabled = z3;
                this.isFoundEnabled = z4;
                this.bandConnectionTimeoutInSeconds = i;
                this.bandConnectionTimeoutInSecondsAfterUpdate = i2;
                this.lowBatteryLevelThreshold = i3;
                this.tokenFetchingConfig = tokenFetchConfig;
                this.isReassignAllowed = z5;
                this.isPhotoPassPopupEnabled = z6;
            }

            @Override // lr.HawkeyeConfiguration.b
            /* JADX INFO: renamed from: a, reason: from getter */
            public boolean getIsActivateEnabled() {
                return this.isActivateEnabled;
            }

            @Override // lr.HawkeyeConfiguration.b
            /* JADX INFO: renamed from: b, reason: from getter */
            public boolean getIsDeactivateEnabled() {
                return this.isDeactivateEnabled;
            }

            @Override // lr.HawkeyeConfiguration.b
            /* JADX INFO: renamed from: c, reason: from getter */
            public boolean getIsReportAsLostEnabled() {
                return this.isReportAsLostEnabled;
            }

            /* JADX INFO: renamed from: d, reason: from getter */
            public final int getBandConnectionTimeoutInSeconds() {
                return this.bandConnectionTimeoutInSeconds;
            }

            /* JADX INFO: renamed from: e, reason: from getter */
            public final int getLowBatteryLevelThreshold() {
                return this.lowBatteryLevelThreshold;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof MagicBandPlus)) {
                    return false;
                }
                MagicBandPlus magicBandPlus = (MagicBandPlus) other;
                return this.isReportAsLostEnabled == magicBandPlus.isReportAsLostEnabled && this.isDeactivateEnabled == magicBandPlus.isDeactivateEnabled && this.isActivateEnabled == magicBandPlus.isActivateEnabled && this.isFoundEnabled == magicBandPlus.isFoundEnabled && this.bandConnectionTimeoutInSeconds == magicBandPlus.bandConnectionTimeoutInSeconds && this.bandConnectionTimeoutInSecondsAfterUpdate == magicBandPlus.bandConnectionTimeoutInSecondsAfterUpdate && this.lowBatteryLevelThreshold == magicBandPlus.lowBatteryLevelThreshold && Intrinsics.areEqual(this.tokenFetchingConfig, magicBandPlus.tokenFetchingConfig) && this.isReassignAllowed == magicBandPlus.isReassignAllowed && this.isPhotoPassPopupEnabled == magicBandPlus.isPhotoPassPopupEnabled;
            }

            @NotNull
            /* JADX INFO: renamed from: f, reason: from getter */
            public final TokenFetchConfig getTokenFetchingConfig() {
                return this.tokenFetchingConfig;
            }

            /* JADX INFO: renamed from: g, reason: from getter */
            public boolean getIsFoundEnabled() {
                return this.isFoundEnabled;
            }

            /* JADX INFO: renamed from: h, reason: from getter */
            public final boolean getIsPhotoPassPopupEnabled() {
                return this.isPhotoPassPopupEnabled;
            }

            public int hashCode() {
                return (((((((((((((((((Boolean.hashCode(this.isReportAsLostEnabled) * 31) + Boolean.hashCode(this.isDeactivateEnabled)) * 31) + Boolean.hashCode(this.isActivateEnabled)) * 31) + Boolean.hashCode(this.isFoundEnabled)) * 31) + Integer.hashCode(this.bandConnectionTimeoutInSeconds)) * 31) + Integer.hashCode(this.bandConnectionTimeoutInSecondsAfterUpdate)) * 31) + Integer.hashCode(this.lowBatteryLevelThreshold)) * 31) + this.tokenFetchingConfig.hashCode()) * 31) + Boolean.hashCode(this.isReassignAllowed)) * 31) + Boolean.hashCode(this.isPhotoPassPopupEnabled);
            }

            /* JADX INFO: renamed from: i, reason: from getter */
            public final boolean getIsReassignAllowed() {
                return this.isReassignAllowed;
            }

            @NotNull
            public String toString() {
                return "MagicBandPlus(isReportAsLostEnabled=" + this.isReportAsLostEnabled + ", isDeactivateEnabled=" + this.isDeactivateEnabled + ", isActivateEnabled=" + this.isActivateEnabled + ", isFoundEnabled=" + this.isFoundEnabled + ", bandConnectionTimeoutInSeconds=" + this.bandConnectionTimeoutInSeconds + ", bandConnectionTimeoutInSecondsAfterUpdate=" + this.bandConnectionTimeoutInSecondsAfterUpdate + ", lowBatteryLevelThreshold=" + this.lowBatteryLevelThreshold + ", tokenFetchingConfig=" + this.tokenFetchingConfig + ", isReassignAllowed=" + this.isReassignAllowed + ", isPhotoPassPopupEnabled=" + this.isPhotoPassPopupEnabled + ")";
            }
        }

        /* JADX INFO: renamed from: lr.a$b$b, reason: collision with other inner class name and from toString */
        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0004\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0013\u001a\u0004\b\u0016\u0010\u0015R\u001a\u0010\u0005\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u0017\u0010\u0015R\u001a\u0010\u0006\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0013\u001a\u0004\b\u0006\u0010\u0015¨\u0006\u0018"}, d2 = {"Llr/a$b$b;", "Llr/a$b;", "", "isReportAsLostEnabled", "isDeactivateEnabled", "isActivateEnabled", "isFoundEnabled", "<init>", "(ZZZZ)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "c", "()Z", "b", "a", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class SimpleMedia extends b {
            private final boolean isActivateEnabled;
            private final boolean isDeactivateEnabled;
            private final boolean isFoundEnabled;
            private final boolean isReportAsLostEnabled;

            public SimpleMedia(boolean z, boolean z2, boolean z3, boolean z4) {
                super(null);
                this.isReportAsLostEnabled = z;
                this.isDeactivateEnabled = z2;
                this.isActivateEnabled = z3;
                this.isFoundEnabled = z4;
            }

            @Override // lr.HawkeyeConfiguration.b
            /* JADX INFO: renamed from: a, reason: from getter */
            public boolean getIsActivateEnabled() {
                return this.isActivateEnabled;
            }

            @Override // lr.HawkeyeConfiguration.b
            /* JADX INFO: renamed from: b, reason: from getter */
            public boolean getIsDeactivateEnabled() {
                return this.isDeactivateEnabled;
            }

            @Override // lr.HawkeyeConfiguration.b
            /* JADX INFO: renamed from: c, reason: from getter */
            public boolean getIsReportAsLostEnabled() {
                return this.isReportAsLostEnabled;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof SimpleMedia)) {
                    return false;
                }
                SimpleMedia simpleMedia = (SimpleMedia) other;
                return this.isReportAsLostEnabled == simpleMedia.isReportAsLostEnabled && this.isDeactivateEnabled == simpleMedia.isDeactivateEnabled && this.isActivateEnabled == simpleMedia.isActivateEnabled && this.isFoundEnabled == simpleMedia.isFoundEnabled;
            }

            public int hashCode() {
                return (((((Boolean.hashCode(this.isReportAsLostEnabled) * 31) + Boolean.hashCode(this.isDeactivateEnabled)) * 31) + Boolean.hashCode(this.isActivateEnabled)) * 31) + Boolean.hashCode(this.isFoundEnabled);
            }

            @NotNull
            public String toString() {
                return "SimpleMedia(isReportAsLostEnabled=" + this.isReportAsLostEnabled + ", isDeactivateEnabled=" + this.isDeactivateEnabled + ", isActivateEnabled=" + this.isActivateEnabled + ", isFoundEnabled=" + this.isFoundEnabled + ")";
            }
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public abstract boolean getIsActivateEnabled();

        /* JADX INFO: renamed from: b */
        public abstract boolean getIsDeactivateEnabled();

        /* JADX INFO: renamed from: c */
        public abstract boolean getIsReportAsLostEnabled();

        private b() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public HawkeyeConfiguration(boolean z, @NotNull String str, @NotNull Map<String, ? extends b> map) {
        Intrinsics.checkNotNullParameter(str, "minVersion");
        Intrinsics.checkNotNullParameter(map, "mediaTypeConfiguration");
        this.isEnabled = z;
        this.minVersion = str;
        this.mediaTypeConfiguration = map;
    }

    @NotNull
    public final Map<String, b> a() {
        return this.mediaTypeConfiguration;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getMinVersion() {
        return this.minVersion;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getIsEnabled() {
        return this.isEnabled;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HawkeyeConfiguration)) {
            return false;
        }
        HawkeyeConfiguration hawkeyeConfiguration = (HawkeyeConfiguration) other;
        return this.isEnabled == hawkeyeConfiguration.isEnabled && Intrinsics.areEqual(this.minVersion, hawkeyeConfiguration.minVersion) && Intrinsics.areEqual(this.mediaTypeConfiguration, hawkeyeConfiguration.mediaTypeConfiguration);
    }

    public int hashCode() {
        return (((Boolean.hashCode(this.isEnabled) * 31) + this.minVersion.hashCode()) * 31) + this.mediaTypeConfiguration.hashCode();
    }

    @NotNull
    public String toString() {
        return "HawkeyeConfiguration(isEnabled=" + this.isEnabled + ", minVersion=" + this.minVersion + ", mediaTypeConfiguration=" + this.mediaTypeConfiguration + ")";
    }
}
