package iw;

import gw.HawkeyeMagicBandPlusDetailsViewUiConfiguration;
import gw.HawkeyeMbpInfoWithDetails;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Liw/b;", "", "<init>", "()V", "b", "a", "Liw/b$a;", "Liw/b$b;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class b {
    public static final int $stable = 0;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Liw/b$a;", "Liw/b;", "<init>", "()V", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a extends b {
        public static final int $stable = 0;

        @NotNull
        public static final a INSTANCE = new a();

        private a() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: iw.b$b, reason: collision with other inner class name and from toString */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u001eB/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010 \u001a\u0004\b!\u0010\u000eR\u0017\u0010\n\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\n\u0010 \u001a\u0004\b\"\u0010\u000e¨\u0006#"}, d2 = {"Liw/b$b;", "Liw/b;", "Llr/b;", "cmsContent", "Liw/b$b$a;", "selectedMbp", "Liw/a;", "analyticsData", "", "guestSwid", "ownerName", "<init>", "(Llr/b;Liw/b$b$a;Liw/a;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Llr/b;", "b", "()Llr/b;", "Liw/b$b$a;", "e", "()Liw/b$b$a;", "Liw/a;", "a", "()Liw/a;", "Ljava/lang/String;", "c", "d", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class VisibleRow extends b {
        public static final int $stable = 8;

        @NotNull
        private final HawkeyeAnalyticsRowData analyticsData;

        @NotNull
        private final lr.b cmsContent;

        @NotNull
        private final String guestSwid;

        @NotNull
        private final String ownerName;

        @NotNull
        private final HawkeyeSelectedMagicBandPlus selectedMbp;

        /* JADX INFO: renamed from: iw.b$b$a, reason: from toString */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Liw/b$b$a;", "", "Lgw/h;", "info", "Lgw/e$a;", "connectionStatus", "<init>", "(Lgw/h;Lgw/e$a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lgw/h;", "b", "()Lgw/h;", "Lgw/e$a;", "a", "()Lgw/e$a;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class HawkeyeSelectedMagicBandPlus {
            public static final int $stable = 8;

            @NotNull
            private final HawkeyeMagicBandPlusDetailsViewUiConfiguration.a connectionStatus;

            @NotNull
            private final HawkeyeMbpInfoWithDetails info;

            public HawkeyeSelectedMagicBandPlus(@NotNull HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails, @NotNull HawkeyeMagicBandPlusDetailsViewUiConfiguration.a aVar) {
                Intrinsics.checkNotNullParameter(hawkeyeMbpInfoWithDetails, "info");
                Intrinsics.checkNotNullParameter(aVar, "connectionStatus");
                this.info = hawkeyeMbpInfoWithDetails;
                this.connectionStatus = aVar;
            }

            @NotNull
            /* JADX INFO: renamed from: a, reason: from getter */
            public final HawkeyeMagicBandPlusDetailsViewUiConfiguration.a getConnectionStatus() {
                return this.connectionStatus;
            }

            @NotNull
            /* JADX INFO: renamed from: b, reason: from getter */
            public final HawkeyeMbpInfoWithDetails getInfo() {
                return this.info;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof HawkeyeSelectedMagicBandPlus)) {
                    return false;
                }
                HawkeyeSelectedMagicBandPlus hawkeyeSelectedMagicBandPlus = (HawkeyeSelectedMagicBandPlus) other;
                return Intrinsics.areEqual(this.info, hawkeyeSelectedMagicBandPlus.info) && this.connectionStatus == hawkeyeSelectedMagicBandPlus.connectionStatus;
            }

            public int hashCode() {
                return (this.info.hashCode() * 31) + this.connectionStatus.hashCode();
            }

            @NotNull
            public String toString() {
                return "HawkeyeSelectedMagicBandPlus(info=" + this.info + ", connectionStatus=" + this.connectionStatus + ")";
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public VisibleRow(@NotNull lr.b bVar, @NotNull HawkeyeSelectedMagicBandPlus hawkeyeSelectedMagicBandPlus, @NotNull HawkeyeAnalyticsRowData hawkeyeAnalyticsRowData, @NotNull String str, @NotNull String str2) {
            super(null);
            Intrinsics.checkNotNullParameter(bVar, "cmsContent");
            Intrinsics.checkNotNullParameter(hawkeyeSelectedMagicBandPlus, "selectedMbp");
            Intrinsics.checkNotNullParameter(hawkeyeAnalyticsRowData, "analyticsData");
            Intrinsics.checkNotNullParameter(str, "guestSwid");
            Intrinsics.checkNotNullParameter(str2, "ownerName");
            this.cmsContent = bVar;
            this.selectedMbp = hawkeyeSelectedMagicBandPlus;
            this.analyticsData = hawkeyeAnalyticsRowData;
            this.guestSwid = str;
            this.ownerName = str2;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final HawkeyeAnalyticsRowData getAnalyticsData() {
            return this.analyticsData;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final lr.b getCmsContent() {
            return this.cmsContent;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getGuestSwid() {
            return this.guestSwid;
        }

        @NotNull
        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getOwnerName() {
            return this.ownerName;
        }

        @NotNull
        /* JADX INFO: renamed from: e, reason: from getter */
        public final HawkeyeSelectedMagicBandPlus getSelectedMbp() {
            return this.selectedMbp;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof VisibleRow)) {
                return false;
            }
            VisibleRow visibleRow = (VisibleRow) other;
            return Intrinsics.areEqual(this.cmsContent, visibleRow.cmsContent) && Intrinsics.areEqual(this.selectedMbp, visibleRow.selectedMbp) && Intrinsics.areEqual(this.analyticsData, visibleRow.analyticsData) && Intrinsics.areEqual(this.guestSwid, visibleRow.guestSwid) && Intrinsics.areEqual(this.ownerName, visibleRow.ownerName);
        }

        public int hashCode() {
            return (((((((this.cmsContent.hashCode() * 31) + this.selectedMbp.hashCode()) * 31) + this.analyticsData.hashCode()) * 31) + this.guestSwid.hashCode()) * 31) + this.ownerName.hashCode();
        }

        @NotNull
        public String toString() {
            return "VisibleRow(cmsContent=" + this.cmsContent + ", selectedMbp=" + this.selectedMbp + ", analyticsData=" + this.analyticsData + ", guestSwid=" + this.guestSwid + ", ownerName=" + this.ownerName + ")";
        }
    }

    public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private b() {
    }
}
