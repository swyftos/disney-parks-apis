package gw;

import com.disney.wdpro.ma.support.banner.MABannerConfig;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u0001:\u0003\t\f\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0014\u0010\r\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\u0006\u0082\u0001\u0003\u000e\u000f\u0010¨\u0006\u0011"}, d2 = {"Lgw/d;", "", "<init>", "()V", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "c", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "vid", "Lgw/a;", "a", "()Lgw/a;", "batteryInfo", "b", "productName", "Lgw/d$a;", "Lgw/d$b;", "Lgw/d$c;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class d {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: gw.d$a, reason: from toString */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0087\b\u0018\u00002\u00020\u0001Bm\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\b\u0012\u0006\u0010\f\u001a\u00020\b\u0012\u0006\u0010\r\u001a\u00020\b\u0012\u0006\u0010\u000e\u001a\u00020\b\u0012\u0006\u0010\u000f\u001a\u00020\b\u0012\u0006\u0010\u0010\u001a\u00020\b¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010!\u001a\u0004\b\"\u0010#R\u001a\u0010\u0006\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001e\u001a\u0004\b$\u0010 R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001e\u001a\u0004\b%\u0010 R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010&\u001a\u0004\b'\u0010(R\u0017\u0010\n\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\n\u0010&\u001a\u0004\b)\u0010(R\u0017\u0010\u000b\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u000b\u0010&\u001a\u0004\b*\u0010(R\u0017\u0010\f\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\f\u0010&\u001a\u0004\b+\u0010(R\u0017\u0010\r\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\r\u0010&\u001a\u0004\b,\u0010(R\u0017\u0010\u000e\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u000e\u0010&\u001a\u0004\b-\u0010(R\u0017\u0010\u000f\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u000f\u0010&\u001a\u0004\b.\u0010(R\u0017\u0010\u0010\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0010\u0010&\u001a\u0004\b/\u0010(¨\u00060"}, d2 = {"Lgw/d$a;", "Lgw/d;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "vid", "Lgw/a;", "batteryInfo", "productName", "connectionLoader", "Liw/b;", "linkedStatusState", "themeChange", com.disney.wdpro.commons.settings.f.PREFS_NAME, "softwareState", "pairingState", "reportAsLostState", "unlinkBand", "assignAdmission", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lgw/a;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Liw/b;Liw/b;Liw/b;Liw/b;Liw/b;Liw/b;Liw/b;Liw/b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "c", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "Lgw/a;", "a", "()Lgw/a;", "b", "e", "Liw/b;", "f", "()Liw/b;", "k", "i", "j", "g", "h", "l", "d", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class MagicBandPlusDetailsActive extends d {
        public static final int $stable = 8;

        @NotNull
        private final iw.b assignAdmission;

        @Nullable
        private final HawkeyeMagicBandPlusBatteryInformation batteryInfo;

        @Nullable
        private final TextWithAccessibility connectionLoader;

        @NotNull
        private final iw.b linkedStatusState;

        @NotNull
        private final iw.b pairingState;

        @NotNull
        private final TextWithAccessibility productName;

        @NotNull
        private final iw.b reportAsLostState;

        @NotNull
        private final iw.b settings;

        @NotNull
        private final iw.b softwareState;

        @NotNull
        private final iw.b themeChange;

        @NotNull
        private final iw.b unlinkBand;

        @NotNull
        private final TextWithAccessibility vid;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MagicBandPlusDetailsActive(@NotNull TextWithAccessibility textWithAccessibility, @Nullable HawkeyeMagicBandPlusBatteryInformation hawkeyeMagicBandPlusBatteryInformation, @NotNull TextWithAccessibility textWithAccessibility2, @Nullable TextWithAccessibility textWithAccessibility3, @NotNull iw.b bVar, @NotNull iw.b bVar2, @NotNull iw.b bVar3, @NotNull iw.b bVar4, @NotNull iw.b bVar5, @NotNull iw.b bVar6, @NotNull iw.b bVar7, @NotNull iw.b bVar8) {
            super(null);
            Intrinsics.checkNotNullParameter(textWithAccessibility, "vid");
            Intrinsics.checkNotNullParameter(textWithAccessibility2, "productName");
            Intrinsics.checkNotNullParameter(bVar, "linkedStatusState");
            Intrinsics.checkNotNullParameter(bVar2, "themeChange");
            Intrinsics.checkNotNullParameter(bVar3, com.disney.wdpro.commons.settings.f.PREFS_NAME);
            Intrinsics.checkNotNullParameter(bVar4, "softwareState");
            Intrinsics.checkNotNullParameter(bVar5, "pairingState");
            Intrinsics.checkNotNullParameter(bVar6, "reportAsLostState");
            Intrinsics.checkNotNullParameter(bVar7, "unlinkBand");
            Intrinsics.checkNotNullParameter(bVar8, "assignAdmission");
            this.vid = textWithAccessibility;
            this.batteryInfo = hawkeyeMagicBandPlusBatteryInformation;
            this.productName = textWithAccessibility2;
            this.connectionLoader = textWithAccessibility3;
            this.linkedStatusState = bVar;
            this.themeChange = bVar2;
            this.settings = bVar3;
            this.softwareState = bVar4;
            this.pairingState = bVar5;
            this.reportAsLostState = bVar6;
            this.unlinkBand = bVar7;
            this.assignAdmission = bVar8;
        }

        @Override // gw.d
        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public HawkeyeMagicBandPlusBatteryInformation getBatteryInfo() {
            return this.batteryInfo;
        }

        @Override // gw.d
        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public TextWithAccessibility getProductName() {
            return this.productName;
        }

        @Override // gw.d
        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public TextWithAccessibility getVid() {
            return this.vid;
        }

        @NotNull
        /* JADX INFO: renamed from: d, reason: from getter */
        public final iw.b getAssignAdmission() {
            return this.assignAdmission;
        }

        @Nullable
        /* JADX INFO: renamed from: e, reason: from getter */
        public final TextWithAccessibility getConnectionLoader() {
            return this.connectionLoader;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MagicBandPlusDetailsActive)) {
                return false;
            }
            MagicBandPlusDetailsActive magicBandPlusDetailsActive = (MagicBandPlusDetailsActive) other;
            return Intrinsics.areEqual(this.vid, magicBandPlusDetailsActive.vid) && Intrinsics.areEqual(this.batteryInfo, magicBandPlusDetailsActive.batteryInfo) && Intrinsics.areEqual(this.productName, magicBandPlusDetailsActive.productName) && Intrinsics.areEqual(this.connectionLoader, magicBandPlusDetailsActive.connectionLoader) && Intrinsics.areEqual(this.linkedStatusState, magicBandPlusDetailsActive.linkedStatusState) && Intrinsics.areEqual(this.themeChange, magicBandPlusDetailsActive.themeChange) && Intrinsics.areEqual(this.settings, magicBandPlusDetailsActive.settings) && Intrinsics.areEqual(this.softwareState, magicBandPlusDetailsActive.softwareState) && Intrinsics.areEqual(this.pairingState, magicBandPlusDetailsActive.pairingState) && Intrinsics.areEqual(this.reportAsLostState, magicBandPlusDetailsActive.reportAsLostState) && Intrinsics.areEqual(this.unlinkBand, magicBandPlusDetailsActive.unlinkBand) && Intrinsics.areEqual(this.assignAdmission, magicBandPlusDetailsActive.assignAdmission);
        }

        @NotNull
        /* JADX INFO: renamed from: f, reason: from getter */
        public final iw.b getLinkedStatusState() {
            return this.linkedStatusState;
        }

        @NotNull
        /* JADX INFO: renamed from: g, reason: from getter */
        public final iw.b getPairingState() {
            return this.pairingState;
        }

        @NotNull
        /* JADX INFO: renamed from: h, reason: from getter */
        public final iw.b getReportAsLostState() {
            return this.reportAsLostState;
        }

        public int hashCode() {
            int iHashCode = this.vid.hashCode() * 31;
            HawkeyeMagicBandPlusBatteryInformation hawkeyeMagicBandPlusBatteryInformation = this.batteryInfo;
            int iHashCode2 = (((iHashCode + (hawkeyeMagicBandPlusBatteryInformation == null ? 0 : hawkeyeMagicBandPlusBatteryInformation.hashCode())) * 31) + this.productName.hashCode()) * 31;
            TextWithAccessibility textWithAccessibility = this.connectionLoader;
            return ((((((((((((((((iHashCode2 + (textWithAccessibility != null ? textWithAccessibility.hashCode() : 0)) * 31) + this.linkedStatusState.hashCode()) * 31) + this.themeChange.hashCode()) * 31) + this.settings.hashCode()) * 31) + this.softwareState.hashCode()) * 31) + this.pairingState.hashCode()) * 31) + this.reportAsLostState.hashCode()) * 31) + this.unlinkBand.hashCode()) * 31) + this.assignAdmission.hashCode();
        }

        @NotNull
        /* JADX INFO: renamed from: i, reason: from getter */
        public final iw.b getSettings() {
            return this.settings;
        }

        @NotNull
        /* JADX INFO: renamed from: j, reason: from getter */
        public final iw.b getSoftwareState() {
            return this.softwareState;
        }

        @NotNull
        /* JADX INFO: renamed from: k, reason: from getter */
        public final iw.b getThemeChange() {
            return this.themeChange;
        }

        @NotNull
        /* JADX INFO: renamed from: l, reason: from getter */
        public final iw.b getUnlinkBand() {
            return this.unlinkBand;
        }

        @NotNull
        public String toString() {
            return "MagicBandPlusDetailsActive(vid=" + this.vid + ", batteryInfo=" + this.batteryInfo + ", productName=" + this.productName + ", connectionLoader=" + this.connectionLoader + ", linkedStatusState=" + this.linkedStatusState + ", themeChange=" + this.themeChange + ", settings=" + this.settings + ", softwareState=" + this.softwareState + ", pairingState=" + this.pairingState + ", reportAsLostState=" + this.reportAsLostState + ", unlinkBand=" + this.unlinkBand + ", assignAdmission=" + this.assignAdmission + ")";
        }
    }

    /* JADX INFO: renamed from: gw.d$b, reason: from toString */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0006\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u001e\u0010\u001aR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u001f\u001a\u0004\b\b\u0010 R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\u000b\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u000b\u0010!\u001a\u0004\b$\u0010#¨\u0006%"}, d2 = {"Lgw/d$b;", "Lgw/d;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "vid", "Lgw/a;", "batteryInfo", "productName", "", "isBandImageSemiTransparent", "Liw/b;", "activateBand", "reportAsLost", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lgw/a;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;ZLiw/b;Liw/b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "c", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "Lgw/a;", "a", "()Lgw/a;", "b", "Z", "()Z", "Liw/b;", "d", "()Liw/b;", "getReportAsLost", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class MagicBandPlusDetailsInactive extends d {
        public static final int $stable = 8;

        @NotNull
        private final iw.b activateBand;

        @Nullable
        private final HawkeyeMagicBandPlusBatteryInformation batteryInfo;
        private final boolean isBandImageSemiTransparent;

        @NotNull
        private final TextWithAccessibility productName;

        @NotNull
        private final iw.b reportAsLost;

        @NotNull
        private final TextWithAccessibility vid;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MagicBandPlusDetailsInactive(@NotNull TextWithAccessibility textWithAccessibility, @Nullable HawkeyeMagicBandPlusBatteryInformation hawkeyeMagicBandPlusBatteryInformation, @NotNull TextWithAccessibility textWithAccessibility2, boolean z, @NotNull iw.b bVar, @NotNull iw.b bVar2) {
            super(null);
            Intrinsics.checkNotNullParameter(textWithAccessibility, "vid");
            Intrinsics.checkNotNullParameter(textWithAccessibility2, "productName");
            Intrinsics.checkNotNullParameter(bVar, "activateBand");
            Intrinsics.checkNotNullParameter(bVar2, "reportAsLost");
            this.vid = textWithAccessibility;
            this.batteryInfo = hawkeyeMagicBandPlusBatteryInformation;
            this.productName = textWithAccessibility2;
            this.isBandImageSemiTransparent = z;
            this.activateBand = bVar;
            this.reportAsLost = bVar2;
        }

        @Override // gw.d
        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public HawkeyeMagicBandPlusBatteryInformation getBatteryInfo() {
            return this.batteryInfo;
        }

        @Override // gw.d
        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public TextWithAccessibility getProductName() {
            return this.productName;
        }

        @Override // gw.d
        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public TextWithAccessibility getVid() {
            return this.vid;
        }

        @NotNull
        /* JADX INFO: renamed from: d, reason: from getter */
        public final iw.b getActivateBand() {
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
            return Intrinsics.areEqual(this.vid, magicBandPlusDetailsInactive.vid) && Intrinsics.areEqual(this.batteryInfo, magicBandPlusDetailsInactive.batteryInfo) && Intrinsics.areEqual(this.productName, magicBandPlusDetailsInactive.productName) && this.isBandImageSemiTransparent == magicBandPlusDetailsInactive.isBandImageSemiTransparent && Intrinsics.areEqual(this.activateBand, magicBandPlusDetailsInactive.activateBand) && Intrinsics.areEqual(this.reportAsLost, magicBandPlusDetailsInactive.reportAsLost);
        }

        public int hashCode() {
            int iHashCode = this.vid.hashCode() * 31;
            HawkeyeMagicBandPlusBatteryInformation hawkeyeMagicBandPlusBatteryInformation = this.batteryInfo;
            return ((((((((iHashCode + (hawkeyeMagicBandPlusBatteryInformation == null ? 0 : hawkeyeMagicBandPlusBatteryInformation.hashCode())) * 31) + this.productName.hashCode()) * 31) + Boolean.hashCode(this.isBandImageSemiTransparent)) * 31) + this.activateBand.hashCode()) * 31) + this.reportAsLost.hashCode();
        }

        @NotNull
        public String toString() {
            return "MagicBandPlusDetailsInactive(vid=" + this.vid + ", batteryInfo=" + this.batteryInfo + ", productName=" + this.productName + ", isBandImageSemiTransparent=" + this.isBandImageSemiTransparent + ", activateBand=" + this.activateBand + ", reportAsLost=" + this.reportAsLost + ")";
        }
    }

    /* JADX INFO: renamed from: gw.d$c, reason: from toString */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0006\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u001e\u0010\u001aR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\"\u001a\u0004\b#\u0010$¨\u0006%"}, d2 = {"Lgw/d$c;", "Lgw/d;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "vid", "Lgw/a;", "batteryInfo", "productName", "Lwq/e;", "errorTextWithIcon", "Lcom/disney/wdpro/ma/support/banner/MABannerConfig;", "bannerConfig", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lgw/a;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lwq/e;Lcom/disney/wdpro/ma/support/banner/MABannerConfig;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "c", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "Lgw/a;", "a", "()Lgw/a;", "b", "Lwq/e;", "getErrorTextWithIcon", "()Lwq/e;", "Lcom/disney/wdpro/ma/support/banner/MABannerConfig;", "d", "()Lcom/disney/wdpro/ma/support/banner/MABannerConfig;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class MagicBandPlusDetailsRetrievalError extends d {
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

        @Override // gw.d
        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public HawkeyeMagicBandPlusBatteryInformation getBatteryInfo() {
            return this.batteryInfo;
        }

        @Override // gw.d
        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public TextWithAccessibility getProductName() {
            return this.productName;
        }

        @Override // gw.d
        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public TextWithAccessibility getVid() {
            return this.vid;
        }

        @NotNull
        /* JADX INFO: renamed from: d, reason: from getter */
        public final MABannerConfig getBannerConfig() {
            return this.bannerConfig;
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

    public /* synthetic */ d(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public abstract HawkeyeMagicBandPlusBatteryInformation getBatteryInfo();

    @NotNull
    /* JADX INFO: renamed from: b */
    public abstract TextWithAccessibility getProductName();

    @NotNull
    /* JADX INFO: renamed from: c */
    public abstract TextWithAccessibility getVid();

    private d() {
    }
}
