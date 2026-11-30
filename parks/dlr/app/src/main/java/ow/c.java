package ow;

import com.disney.wdpro.ma.support.banner.MABannerConfig;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u0001:\u0003\u0005\t\fB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\n\u0082\u0001\u0003\r\u000e\u000f¨\u0006\u0010"}, d2 = {"Low/c;", "", "<init>", "()V", "Low/b;", "a", "()Low/b;", "batteryInfo", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "b", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "productName", "c", "Low/c$a;", "Low/c$b;", "Low/c$c;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class c {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: ow.c$a, reason: from toString */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001BU\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\b\u0012\u0006\u0010\f\u001a\u00020\b\u0012\u0006\u0010\r\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001a\u0010\u0006\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b!\u0010\u001dR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001b\u001a\u0004\b\"\u0010\u001dR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010\n\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\n\u0010#\u001a\u0004\b&\u0010%R\u0017\u0010\u000b\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u000b\u0010#\u001a\u0004\b'\u0010%R\u0017\u0010\f\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\f\u0010#\u001a\u0004\b(\u0010%R\u0017\u0010\r\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\r\u0010#\u001a\u0004\b)\u0010%¨\u0006*"}, d2 = {"Low/c$a;", "Low/c;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "vid", "Low/b;", "batteryInfo", "productName", "connectionLoader", "Lqw/c;", "themeChange", com.disney.wdpro.commons.settings.f.PREFS_NAME, "softwareState", "pairingState", "reportLostBand", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Low/b;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lqw/c;Lqw/c;Lqw/c;Lqw/c;Lqw/c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getVid", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "Low/b;", "a", "()Low/b;", "b", "c", "Lqw/c;", "h", "()Lqw/c;", "f", "g", "d", "e", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class MagicBandPlusDetailsActive extends c {
        public static final int $stable = 8;

        @Nullable
        private final HawkeyeMagicBandPlusBatteryInformation batteryInfo;

        @Nullable
        private final TextWithAccessibility connectionLoader;

        @NotNull
        private final qw.c pairingState;

        @NotNull
        private final TextWithAccessibility productName;

        @NotNull
        private final qw.c reportLostBand;

        @NotNull
        private final qw.c settings;

        @NotNull
        private final qw.c softwareState;

        @NotNull
        private final qw.c themeChange;

        @NotNull
        private final TextWithAccessibility vid;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MagicBandPlusDetailsActive(@NotNull TextWithAccessibility textWithAccessibility, @Nullable HawkeyeMagicBandPlusBatteryInformation hawkeyeMagicBandPlusBatteryInformation, @NotNull TextWithAccessibility textWithAccessibility2, @Nullable TextWithAccessibility textWithAccessibility3, @NotNull qw.c cVar, @NotNull qw.c cVar2, @NotNull qw.c cVar3, @NotNull qw.c cVar4, @NotNull qw.c cVar5) {
            super(null);
            Intrinsics.checkNotNullParameter(textWithAccessibility, "vid");
            Intrinsics.checkNotNullParameter(textWithAccessibility2, "productName");
            Intrinsics.checkNotNullParameter(cVar, "themeChange");
            Intrinsics.checkNotNullParameter(cVar2, com.disney.wdpro.commons.settings.f.PREFS_NAME);
            Intrinsics.checkNotNullParameter(cVar3, "softwareState");
            Intrinsics.checkNotNullParameter(cVar4, "pairingState");
            Intrinsics.checkNotNullParameter(cVar5, "reportLostBand");
            this.vid = textWithAccessibility;
            this.batteryInfo = hawkeyeMagicBandPlusBatteryInformation;
            this.productName = textWithAccessibility2;
            this.connectionLoader = textWithAccessibility3;
            this.themeChange = cVar;
            this.settings = cVar2;
            this.softwareState = cVar3;
            this.pairingState = cVar4;
            this.reportLostBand = cVar5;
        }

        @Override // ow.c
        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public HawkeyeMagicBandPlusBatteryInformation getBatteryInfo() {
            return this.batteryInfo;
        }

        @Override // ow.c
        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public TextWithAccessibility getProductName() {
            return this.productName;
        }

        @Nullable
        /* JADX INFO: renamed from: c, reason: from getter */
        public final TextWithAccessibility getConnectionLoader() {
            return this.connectionLoader;
        }

        @NotNull
        /* JADX INFO: renamed from: d, reason: from getter */
        public final qw.c getPairingState() {
            return this.pairingState;
        }

        @NotNull
        /* JADX INFO: renamed from: e, reason: from getter */
        public final qw.c getReportLostBand() {
            return this.reportLostBand;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MagicBandPlusDetailsActive)) {
                return false;
            }
            MagicBandPlusDetailsActive magicBandPlusDetailsActive = (MagicBandPlusDetailsActive) other;
            return Intrinsics.areEqual(this.vid, magicBandPlusDetailsActive.vid) && Intrinsics.areEqual(this.batteryInfo, magicBandPlusDetailsActive.batteryInfo) && Intrinsics.areEqual(this.productName, magicBandPlusDetailsActive.productName) && Intrinsics.areEqual(this.connectionLoader, magicBandPlusDetailsActive.connectionLoader) && Intrinsics.areEqual(this.themeChange, magicBandPlusDetailsActive.themeChange) && Intrinsics.areEqual(this.settings, magicBandPlusDetailsActive.settings) && Intrinsics.areEqual(this.softwareState, magicBandPlusDetailsActive.softwareState) && Intrinsics.areEqual(this.pairingState, magicBandPlusDetailsActive.pairingState) && Intrinsics.areEqual(this.reportLostBand, magicBandPlusDetailsActive.reportLostBand);
        }

        @NotNull
        /* JADX INFO: renamed from: f, reason: from getter */
        public final qw.c getSettings() {
            return this.settings;
        }

        @NotNull
        /* JADX INFO: renamed from: g, reason: from getter */
        public final qw.c getSoftwareState() {
            return this.softwareState;
        }

        @NotNull
        /* JADX INFO: renamed from: h, reason: from getter */
        public final qw.c getThemeChange() {
            return this.themeChange;
        }

        public int hashCode() {
            int iHashCode = this.vid.hashCode() * 31;
            HawkeyeMagicBandPlusBatteryInformation hawkeyeMagicBandPlusBatteryInformation = this.batteryInfo;
            int iHashCode2 = (((iHashCode + (hawkeyeMagicBandPlusBatteryInformation == null ? 0 : hawkeyeMagicBandPlusBatteryInformation.hashCode())) * 31) + this.productName.hashCode()) * 31;
            TextWithAccessibility textWithAccessibility = this.connectionLoader;
            return ((((((((((iHashCode2 + (textWithAccessibility != null ? textWithAccessibility.hashCode() : 0)) * 31) + this.themeChange.hashCode()) * 31) + this.settings.hashCode()) * 31) + this.softwareState.hashCode()) * 31) + this.pairingState.hashCode()) * 31) + this.reportLostBand.hashCode();
        }

        @NotNull
        public String toString() {
            return "MagicBandPlusDetailsActive(vid=" + this.vid + ", batteryInfo=" + this.batteryInfo + ", productName=" + this.productName + ", connectionLoader=" + this.connectionLoader + ", themeChange=" + this.themeChange + ", settings=" + this.settings + ", softwareState=" + this.softwareState + ", pairingState=" + this.pairingState + ", reportLostBand=" + this.reportLostBand + ")";
        }
    }

    /* JADX INFO: renamed from: ow.c$b, reason: from toString */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00072\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0006\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0017\u001a\u0004\b\u001d\u0010\u0019R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u001e\u001a\u0004\b\b\u0010\u001fR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010 \u001a\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Low/c$b;", "Low/c;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "vid", "Low/b;", "batteryInfo", "productName", "", "isBandImageSemiTransparent", "Lqw/c;", "activateBand", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Low/b;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;ZLqw/c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getVid", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "Low/b;", "a", "()Low/b;", "b", "Z", "()Z", "Lqw/c;", "c", "()Lqw/c;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class MagicBandPlusDetailsInactive extends c {
        public static final int $stable = 8;

        @NotNull
        private final qw.c activateBand;

        @Nullable
        private final HawkeyeMagicBandPlusBatteryInformation batteryInfo;
        private final boolean isBandImageSemiTransparent;

        @NotNull
        private final TextWithAccessibility productName;

        @NotNull
        private final TextWithAccessibility vid;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MagicBandPlusDetailsInactive(@NotNull TextWithAccessibility textWithAccessibility, @Nullable HawkeyeMagicBandPlusBatteryInformation hawkeyeMagicBandPlusBatteryInformation, @NotNull TextWithAccessibility textWithAccessibility2, boolean z, @NotNull qw.c cVar) {
            super(null);
            Intrinsics.checkNotNullParameter(textWithAccessibility, "vid");
            Intrinsics.checkNotNullParameter(textWithAccessibility2, "productName");
            Intrinsics.checkNotNullParameter(cVar, "activateBand");
            this.vid = textWithAccessibility;
            this.batteryInfo = hawkeyeMagicBandPlusBatteryInformation;
            this.productName = textWithAccessibility2;
            this.isBandImageSemiTransparent = z;
            this.activateBand = cVar;
        }

        @Override // ow.c
        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public HawkeyeMagicBandPlusBatteryInformation getBatteryInfo() {
            return this.batteryInfo;
        }

        @Override // ow.c
        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public TextWithAccessibility getProductName() {
            return this.productName;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final qw.c getActivateBand() {
            return this.activateBand;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MagicBandPlusDetailsInactive)) {
                return false;
            }
            MagicBandPlusDetailsInactive magicBandPlusDetailsInactive = (MagicBandPlusDetailsInactive) other;
            return Intrinsics.areEqual(this.vid, magicBandPlusDetailsInactive.vid) && Intrinsics.areEqual(this.batteryInfo, magicBandPlusDetailsInactive.batteryInfo) && Intrinsics.areEqual(this.productName, magicBandPlusDetailsInactive.productName) && this.isBandImageSemiTransparent == magicBandPlusDetailsInactive.isBandImageSemiTransparent && Intrinsics.areEqual(this.activateBand, magicBandPlusDetailsInactive.activateBand);
        }

        public int hashCode() {
            int iHashCode = this.vid.hashCode() * 31;
            HawkeyeMagicBandPlusBatteryInformation hawkeyeMagicBandPlusBatteryInformation = this.batteryInfo;
            return ((((((iHashCode + (hawkeyeMagicBandPlusBatteryInformation == null ? 0 : hawkeyeMagicBandPlusBatteryInformation.hashCode())) * 31) + this.productName.hashCode()) * 31) + Boolean.hashCode(this.isBandImageSemiTransparent)) * 31) + this.activateBand.hashCode();
        }

        @NotNull
        public String toString() {
            return "MagicBandPlusDetailsInactive(vid=" + this.vid + ", batteryInfo=" + this.batteryInfo + ", productName=" + this.productName + ", isBandImageSemiTransparent=" + this.isBandImageSemiTransparent + ", activateBand=" + this.activateBand + ")";
        }
    }

    /* JADX INFO: renamed from: ow.c$c, reason: collision with other inner class name and from toString */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0006\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u001e\u0010\u001aR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\"\u001a\u0004\b#\u0010$¨\u0006%"}, d2 = {"Low/c$c;", "Low/c;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "vid", "Low/b;", "batteryInfo", "productName", "Lwq/e;", "errorTextWithIcon", "Lcom/disney/wdpro/ma/support/banner/MABannerConfig;", "bannerConfig", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Low/b;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lwq/e;Lcom/disney/wdpro/ma/support/banner/MABannerConfig;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getVid", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "Low/b;", "a", "()Low/b;", "b", "Lwq/e;", "d", "()Lwq/e;", "Lcom/disney/wdpro/ma/support/banner/MABannerConfig;", "c", "()Lcom/disney/wdpro/ma/support/banner/MABannerConfig;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class MagicBandPlusDetailsRetrievalError extends c {
        public static final int $stable = 8;

        @NotNull
        private final MABannerConfig bannerConfig;

        @Nullable
        private final HawkeyeMagicBandPlusBatteryInformation batteryInfo;

        @NotNull
        private final wq.e errorTextWithIcon;

        @NotNull
        private final TextWithAccessibility productName;

        @NotNull
        private final TextWithAccessibility vid;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MagicBandPlusDetailsRetrievalError(@NotNull TextWithAccessibility textWithAccessibility, @Nullable HawkeyeMagicBandPlusBatteryInformation hawkeyeMagicBandPlusBatteryInformation, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull wq.e eVar, @NotNull MABannerConfig mABannerConfig) {
            super(null);
            Intrinsics.checkNotNullParameter(textWithAccessibility, "vid");
            Intrinsics.checkNotNullParameter(textWithAccessibility2, "productName");
            Intrinsics.checkNotNullParameter(eVar, "errorTextWithIcon");
            Intrinsics.checkNotNullParameter(mABannerConfig, "bannerConfig");
            this.vid = textWithAccessibility;
            this.batteryInfo = hawkeyeMagicBandPlusBatteryInformation;
            this.productName = textWithAccessibility2;
            this.errorTextWithIcon = eVar;
            this.bannerConfig = mABannerConfig;
        }

        @Override // ow.c
        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public HawkeyeMagicBandPlusBatteryInformation getBatteryInfo() {
            return this.batteryInfo;
        }

        @Override // ow.c
        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public TextWithAccessibility getProductName() {
            return this.productName;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final MABannerConfig getBannerConfig() {
            return this.bannerConfig;
        }

        @NotNull
        /* JADX INFO: renamed from: d, reason: from getter */
        public final wq.e getErrorTextWithIcon() {
            return this.errorTextWithIcon;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MagicBandPlusDetailsRetrievalError)) {
                return false;
            }
            MagicBandPlusDetailsRetrievalError magicBandPlusDetailsRetrievalError = (MagicBandPlusDetailsRetrievalError) other;
            return Intrinsics.areEqual(this.vid, magicBandPlusDetailsRetrievalError.vid) && Intrinsics.areEqual(this.batteryInfo, magicBandPlusDetailsRetrievalError.batteryInfo) && Intrinsics.areEqual(this.productName, magicBandPlusDetailsRetrievalError.productName) && Intrinsics.areEqual(this.errorTextWithIcon, magicBandPlusDetailsRetrievalError.errorTextWithIcon) && Intrinsics.areEqual(this.bannerConfig, magicBandPlusDetailsRetrievalError.bannerConfig);
        }

        public int hashCode() {
            int iHashCode = this.vid.hashCode() * 31;
            HawkeyeMagicBandPlusBatteryInformation hawkeyeMagicBandPlusBatteryInformation = this.batteryInfo;
            return ((((((iHashCode + (hawkeyeMagicBandPlusBatteryInformation == null ? 0 : hawkeyeMagicBandPlusBatteryInformation.hashCode())) * 31) + this.productName.hashCode()) * 31) + this.errorTextWithIcon.hashCode()) * 31) + this.bannerConfig.hashCode();
        }

        @NotNull
        public String toString() {
            return "MagicBandPlusDetailsRetrievalError(vid=" + this.vid + ", batteryInfo=" + this.batteryInfo + ", productName=" + this.productName + ", errorTextWithIcon=" + this.errorTextWithIcon + ", bannerConfig=" + this.bannerConfig + ")";
        }
    }

    public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public abstract HawkeyeMagicBandPlusBatteryInformation getBatteryInfo();

    @NotNull
    /* JADX INFO: renamed from: b */
    public abstract TextWithAccessibility getProductName();

    private c() {
    }
}
