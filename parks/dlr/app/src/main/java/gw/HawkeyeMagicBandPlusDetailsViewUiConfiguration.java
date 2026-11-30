package gw;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: gw.e, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u001a\b\u0081\b\u0018\u00002\u00020\u0001:\u0001$Bc\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u000e\u0012\u0006\u0010\u0012\u001a\u00020\u000e¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001b\u001a\u00020\u000e2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010 \u001a\u0004\b!\u0010\u0016R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010 \u001a\u0004\b\"\u0010\u0016R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010&\u001a\u0004\b'\u0010(R\u001f\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\r\u0010)\u001a\u0004\b*\u0010+R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010,\u001a\u0004\b-\u0010.R\u0017\u0010\u0010\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u0010\u0010,\u001a\u0004\b/\u0010.R\u0017\u0010\u0011\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u0011\u0010,\u001a\u0004\b0\u0010.R\u0017\u0010\u0012\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u0012\u0010,\u001a\u0004\b\u0012\u0010.¨\u00061"}, d2 = {"Lgw/e;", "", "Lgw/e$a;", "connectionStatus", "", "guestSwid", "ownerName", "Lgw/i$a;", "analyticsPassThrough", "Lgw/h;", "magicBandModel", "Lkotlin/Function0;", "", "bannerActionListener", "", "isReportAsLostEnabled", "isActivationEnabled", "isFoundEnabled", "isDeactivationEnabled", "<init>", "(Lgw/e$a;Ljava/lang/String;Ljava/lang/String;Lgw/i$a;Lgw/h;Lkotlin/jvm/functions/Function0;ZZZZ)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Lgw/e$a;", "c", "()Lgw/e$a;", "Ljava/lang/String;", "d", "f", "Lgw/i$a;", "a", "()Lgw/i$a;", "Lgw/h;", "e", "()Lgw/h;", "Lkotlin/jvm/functions/Function0;", "b", "()Lkotlin/jvm/functions/Function0;", "Z", "i", "()Z", "g", "h", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class HawkeyeMagicBandPlusDetailsViewUiConfiguration {
    public static final int $stable = 8;

    @NotNull
    private final HawkeyeMbpSelectionDetailsData.HawkeyeMbpDetailsAnalyticsPassThrough analyticsPassThrough;

    @Nullable
    private final Function0<Unit> bannerActionListener;

    @NotNull
    private final a connectionStatus;

    @NotNull
    private final String guestSwid;
    private final boolean isActivationEnabled;
    private final boolean isDeactivationEnabled;
    private final boolean isFoundEnabled;
    private final boolean isReportAsLostEnabled;

    @NotNull
    private final HawkeyeMbpInfoWithDetails magicBandModel;

    @NotNull
    private final String ownerName;

    /* JADX INFO: renamed from: gw.e$a */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lgw/e$a;", "", "<init>", "(Ljava/lang/String;I)V", "CONNECTED", "CONNECTING", "AUTO_RECONNECTING", "NOT_CONNECTED", "REPAIR", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum a {
        CONNECTED,
        CONNECTING,
        AUTO_RECONNECTING,
        NOT_CONNECTED,
        REPAIR;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<a> getEntries() {
            return $ENTRIES;
        }
    }

    public HawkeyeMagicBandPlusDetailsViewUiConfiguration(@NotNull a aVar, @NotNull String str, @NotNull String str2, @NotNull HawkeyeMbpSelectionDetailsData.HawkeyeMbpDetailsAnalyticsPassThrough hawkeyeMbpDetailsAnalyticsPassThrough, @NotNull HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails, @Nullable Function0<Unit> function0, boolean z, boolean z2, boolean z3, boolean z4) {
        Intrinsics.checkNotNullParameter(aVar, "connectionStatus");
        Intrinsics.checkNotNullParameter(str, "guestSwid");
        Intrinsics.checkNotNullParameter(str2, "ownerName");
        Intrinsics.checkNotNullParameter(hawkeyeMbpDetailsAnalyticsPassThrough, "analyticsPassThrough");
        Intrinsics.checkNotNullParameter(hawkeyeMbpInfoWithDetails, "magicBandModel");
        this.connectionStatus = aVar;
        this.guestSwid = str;
        this.ownerName = str2;
        this.analyticsPassThrough = hawkeyeMbpDetailsAnalyticsPassThrough;
        this.magicBandModel = hawkeyeMbpInfoWithDetails;
        this.bannerActionListener = function0;
        this.isReportAsLostEnabled = z;
        this.isActivationEnabled = z2;
        this.isFoundEnabled = z3;
        this.isDeactivationEnabled = z4;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final HawkeyeMbpSelectionDetailsData.HawkeyeMbpDetailsAnalyticsPassThrough getAnalyticsPassThrough() {
        return this.analyticsPassThrough;
    }

    @Nullable
    public final Function0<Unit> b() {
        return this.bannerActionListener;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final a getConnectionStatus() {
        return this.connectionStatus;
    }

    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getGuestSwid() {
        return this.guestSwid;
    }

    @NotNull
    /* JADX INFO: renamed from: e, reason: from getter */
    public final HawkeyeMbpInfoWithDetails getMagicBandModel() {
        return this.magicBandModel;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HawkeyeMagicBandPlusDetailsViewUiConfiguration)) {
            return false;
        }
        HawkeyeMagicBandPlusDetailsViewUiConfiguration hawkeyeMagicBandPlusDetailsViewUiConfiguration = (HawkeyeMagicBandPlusDetailsViewUiConfiguration) other;
        return this.connectionStatus == hawkeyeMagicBandPlusDetailsViewUiConfiguration.connectionStatus && Intrinsics.areEqual(this.guestSwid, hawkeyeMagicBandPlusDetailsViewUiConfiguration.guestSwid) && Intrinsics.areEqual(this.ownerName, hawkeyeMagicBandPlusDetailsViewUiConfiguration.ownerName) && Intrinsics.areEqual(this.analyticsPassThrough, hawkeyeMagicBandPlusDetailsViewUiConfiguration.analyticsPassThrough) && Intrinsics.areEqual(this.magicBandModel, hawkeyeMagicBandPlusDetailsViewUiConfiguration.magicBandModel) && Intrinsics.areEqual(this.bannerActionListener, hawkeyeMagicBandPlusDetailsViewUiConfiguration.bannerActionListener) && this.isReportAsLostEnabled == hawkeyeMagicBandPlusDetailsViewUiConfiguration.isReportAsLostEnabled && this.isActivationEnabled == hawkeyeMagicBandPlusDetailsViewUiConfiguration.isActivationEnabled && this.isFoundEnabled == hawkeyeMagicBandPlusDetailsViewUiConfiguration.isFoundEnabled && this.isDeactivationEnabled == hawkeyeMagicBandPlusDetailsViewUiConfiguration.isDeactivationEnabled;
    }

    @NotNull
    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getOwnerName() {
        return this.ownerName;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final boolean getIsActivationEnabled() {
        return this.isActivationEnabled;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final boolean getIsFoundEnabled() {
        return this.isFoundEnabled;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.connectionStatus.hashCode() * 31) + this.guestSwid.hashCode()) * 31) + this.ownerName.hashCode()) * 31) + this.analyticsPassThrough.hashCode()) * 31) + this.magicBandModel.hashCode()) * 31;
        Function0<Unit> function0 = this.bannerActionListener;
        return ((((((((iHashCode + (function0 == null ? 0 : function0.hashCode())) * 31) + Boolean.hashCode(this.isReportAsLostEnabled)) * 31) + Boolean.hashCode(this.isActivationEnabled)) * 31) + Boolean.hashCode(this.isFoundEnabled)) * 31) + Boolean.hashCode(this.isDeactivationEnabled);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final boolean getIsReportAsLostEnabled() {
        return this.isReportAsLostEnabled;
    }

    @NotNull
    public String toString() {
        return "HawkeyeMagicBandPlusDetailsViewUiConfiguration(connectionStatus=" + this.connectionStatus + ", guestSwid=" + this.guestSwid + ", ownerName=" + this.ownerName + ", analyticsPassThrough=" + this.analyticsPassThrough + ", magicBandModel=" + this.magicBandModel + ", bannerActionListener=" + this.bannerActionListener + ", isReportAsLostEnabled=" + this.isReportAsLostEnabled + ", isActivationEnabled=" + this.isActivationEnabled + ", isFoundEnabled=" + this.isFoundEnabled + ", isDeactivationEnabled=" + this.isDeactivationEnabled + ")";
    }
}
