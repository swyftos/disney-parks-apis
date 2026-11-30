package com.disney.wdpro.park.dashboard.sources;

import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\t\n\u0007B\u0013\b\u0004\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b\u0082\u0001\u0003\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/park/dashboard/sources/u;", "", "Lcom/disney/wdpro/park/dashboard/sources/c0;", "detailsData", "<init>", "(Lcom/disney/wdpro/park/dashboard/sources/c0;)V", "Lcom/disney/wdpro/park/dashboard/sources/c0;", "a", "()Lcom/disney/wdpro/park/dashboard/sources/c0;", "b", "c", "Lcom/disney/wdpro/park/dashboard/sources/u$a;", "Lcom/disney/wdpro/park/dashboard/sources/u$b;", "Lcom/disney/wdpro/park/dashboard/sources/u$c;", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public abstract class u {
    private final ThemeableHeaderDetails detailsData;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/park/dashboard/sources/u$a;", "Lcom/disney/wdpro/park/dashboard/sources/u;", "<init>", "()V", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class a extends u {
        public static final a INSTANCE = new a();
        public static final int $stable = 8;

        /* JADX WARN: Illegal instructions before constructor call */
        private a() {
            ThemeableHeaderDetails themeableHeaderDetails = null;
            super(themeableHeaderDetails, themeableHeaderDetails);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.park.dashboard.sources.u$b, reason: from toString */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/park/dashboard/sources/u$b;", "Lcom/disney/wdpro/park/dashboard/sources/u;", "", "shouldShowMap", "<init>", "(Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "b", "()Z", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class LegacyHeader extends u {
        private final boolean shouldShowMap;

        /* JADX WARN: Illegal instructions before constructor call */
        public LegacyHeader(boolean z) {
            ThemeableHeaderDetails themeableHeaderDetails = null;
            super(themeableHeaderDetails, themeableHeaderDetails);
            this.shouldShowMap = z;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getShouldShowMap() {
            return this.shouldShowMap;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof LegacyHeader) && this.shouldShowMap == ((LegacyHeader) other).shouldShowMap;
        }

        public int hashCode() {
            return Boolean.hashCode(this.shouldShowMap);
        }

        public String toString() {
            return "LegacyHeader(shouldShowMap=" + this.shouldShowMap + ")";
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.park.dashboard.sources.u$c, reason: from toString */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/park/dashboard/sources/u$c;", "Lcom/disney/wdpro/park/dashboard/sources/u;", "Lcom/disney/wdpro/park/dashboard/sources/c0;", "value", "<init>", "(Lcom/disney/wdpro/park/dashboard/sources/c0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/park/dashboard/sources/c0;", "getValue", "()Lcom/disney/wdpro/park/dashboard/sources/c0;", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ThemeableHeader extends u {
        private final ThemeableHeaderDetails value;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ThemeableHeader(ThemeableHeaderDetails themeableHeaderDetails) {
            super(themeableHeaderDetails, null);
            Intrinsics.checkNotNullParameter(themeableHeaderDetails, "value");
            this.value = themeableHeaderDetails;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ThemeableHeader) && Intrinsics.areEqual(this.value, ((ThemeableHeader) other).value);
        }

        public int hashCode() {
            return this.value.hashCode();
        }

        public String toString() {
            return "ThemeableHeader(value=" + this.value + ")";
        }
    }

    public /* synthetic */ u(ThemeableHeaderDetails themeableHeaderDetails, DefaultConstructorMarker defaultConstructorMarker) {
        this(themeableHeaderDetails);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final ThemeableHeaderDetails getDetailsData() {
        return this.detailsData;
    }

    private u(ThemeableHeaderDetails themeableHeaderDetails) {
        this.detailsData = themeableHeaderDetails;
    }
}
