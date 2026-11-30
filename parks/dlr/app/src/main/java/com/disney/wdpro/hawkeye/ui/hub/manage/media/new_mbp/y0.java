package com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp;

import com.disney.wdpro.ma.support.banner.MABannerConfig;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ow.HawkeyeMagicBandPlusBatteryInformation;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/y0;", "", "<init>", "()V", "d", "e", "a", "b", "c", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/y0$a;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/y0$b;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/y0$c;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/y0$d;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/y0$e;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class y0 {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.y0$a, reason: from toString */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/y0$a;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/y0;", "Lcom/disney/wdpro/ma/support/banner/MABannerConfig;", "bannerConfig", "<init>", "(Lcom/disney/wdpro/ma/support/banner/MABannerConfig;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/banner/MABannerConfig;", "a", "()Lcom/disney/wdpro/ma/support/banner/MABannerConfig;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class DetailsBannerError extends y0 {
        public static final int $stable = 8;

        @NotNull
        private final MABannerConfig bannerConfig;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DetailsBannerError(@NotNull MABannerConfig mABannerConfig) {
            super(null);
            Intrinsics.checkNotNullParameter(mABannerConfig, "bannerConfig");
            this.bannerConfig = mABannerConfig;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final MABannerConfig getBannerConfig() {
            return this.bannerConfig;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof DetailsBannerError) && Intrinsics.areEqual(this.bannerConfig, ((DetailsBannerError) other).bannerConfig);
        }

        public int hashCode() {
            return this.bannerConfig.hashCode();
        }

        @NotNull
        public String toString() {
            return "DetailsBannerError(bannerConfig=" + this.bannerConfig + ")";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/y0$b;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/y0;", "<init>", "()V", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends y0 {
        public static final int $stable = 0;

        @NotNull
        public static final b INSTANCE = new b();

        private b() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/y0$c;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/y0;", "<init>", "()V", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c extends y0 {
        public static final int $stable = 0;

        @NotNull
        public static final c INSTANCE = new c();

        private c() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.y0$d, reason: from toString */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0018\u0010\u0017R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0015\u001a\u0004\b\u001c\u0010\u0017¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/y0$d;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/y0;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "magicBandPlusName", "magicBandVid", "Low/b;", "batteryLevelInfo", "loaderText", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Low/b;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "c", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getMagicBandVid", "Low/b;", "a", "()Low/b;", "b", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class LoadingDetails extends y0 {
        public static final int $stable = 8;

        @Nullable
        private final HawkeyeMagicBandPlusBatteryInformation batteryLevelInfo;

        @NotNull
        private final TextWithAccessibility loaderText;

        @NotNull
        private final TextWithAccessibility magicBandPlusName;

        @NotNull
        private final TextWithAccessibility magicBandVid;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LoadingDetails(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @Nullable HawkeyeMagicBandPlusBatteryInformation hawkeyeMagicBandPlusBatteryInformation, @NotNull TextWithAccessibility textWithAccessibility3) {
            super(null);
            Intrinsics.checkNotNullParameter(textWithAccessibility, "magicBandPlusName");
            Intrinsics.checkNotNullParameter(textWithAccessibility2, "magicBandVid");
            Intrinsics.checkNotNullParameter(textWithAccessibility3, "loaderText");
            this.magicBandPlusName = textWithAccessibility;
            this.magicBandVid = textWithAccessibility2;
            this.batteryLevelInfo = hawkeyeMagicBandPlusBatteryInformation;
            this.loaderText = textWithAccessibility3;
        }

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final HawkeyeMagicBandPlusBatteryInformation getBatteryLevelInfo() {
            return this.batteryLevelInfo;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final TextWithAccessibility getLoaderText() {
            return this.loaderText;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final TextWithAccessibility getMagicBandPlusName() {
            return this.magicBandPlusName;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LoadingDetails)) {
                return false;
            }
            LoadingDetails loadingDetails = (LoadingDetails) other;
            return Intrinsics.areEqual(this.magicBandPlusName, loadingDetails.magicBandPlusName) && Intrinsics.areEqual(this.magicBandVid, loadingDetails.magicBandVid) && Intrinsics.areEqual(this.batteryLevelInfo, loadingDetails.batteryLevelInfo) && Intrinsics.areEqual(this.loaderText, loadingDetails.loaderText);
        }

        public int hashCode() {
            int iHashCode = ((this.magicBandPlusName.hashCode() * 31) + this.magicBandVid.hashCode()) * 31;
            HawkeyeMagicBandPlusBatteryInformation hawkeyeMagicBandPlusBatteryInformation = this.batteryLevelInfo;
            return ((iHashCode + (hawkeyeMagicBandPlusBatteryInformation == null ? 0 : hawkeyeMagicBandPlusBatteryInformation.hashCode())) * 31) + this.loaderText.hashCode();
        }

        @NotNull
        public String toString() {
            return "LoadingDetails(magicBandPlusName=" + this.magicBandPlusName + ", magicBandVid=" + this.magicBandVid + ", batteryLevelInfo=" + this.batteryLevelInfo + ", loaderText=" + this.loaderText + ")";
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.y0$e, reason: from toString */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/y0$e;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/y0;", "Low/c;", "detailsModel", "<init>", "(Low/c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Low/c;", "a", "()Low/c;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class MagicBandPlusDetailsFetched extends y0 {
        public static final int $stable = 0;

        @Nullable
        private final ow.c detailsModel;

        public MagicBandPlusDetailsFetched(@Nullable ow.c cVar) {
            super(null);
            this.detailsModel = cVar;
        }

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final ow.c getDetailsModel() {
            return this.detailsModel;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof MagicBandPlusDetailsFetched) && Intrinsics.areEqual(this.detailsModel, ((MagicBandPlusDetailsFetched) other).detailsModel);
        }

        public int hashCode() {
            ow.c cVar = this.detailsModel;
            if (cVar == null) {
                return 0;
            }
            return cVar.hashCode();
        }

        @NotNull
        public String toString() {
            return "MagicBandPlusDetailsFetched(detailsModel=" + this.detailsModel + ")";
        }
    }

    public /* synthetic */ y0(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private y0() {
    }
}
