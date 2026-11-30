package com.disney.wdpro.mmdp.api;

import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.dynamic_data.cms.MmdpCMSDynamicDataKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0002\b\tJ\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H'ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\nÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/mmdp/api/DigitalPass;", "", "initialize", "", "getEnrollmentStatus", "Lcom/disney/wdpro/mmdp/api/DigitalPass$EnrollmentStatus;", "request", "Lcom/disney/wdpro/mmdp/api/DigitalPass$EnrollmentStatusRequest;", "EnrollmentStatusRequest", "EnrollmentStatus", "mmdp-api_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public interface DigitalPass {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/mmdp/api/DigitalPass$EnrollmentStatus;", "", "<init>", "(Ljava/lang/String;I)V", "COMPLETED", "INCOMPLETE", "DISABLED", "mmdp-api_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public enum EnrollmentStatus {
        COMPLETED,
        INCOMPLETE,
        DISABLED;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<EnrollmentStatus> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u0006\u001a\u00020\u0003HÂ\u0003J\u0013\u0010\u0007\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\b\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\n\u001a\u00020\u000bHÖ\u0001J\t\u0010\f\u001a\u00020\rHÖ\u0001R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/mmdp/api/DigitalPass$EnrollmentStatusRequest;", "", "isOnProperty", "", "<init>", "(Z)V", "component1", MmdpCMSDynamicDataKt.COPY_FIELD_NAME, "equals", "other", "hashCode", "", "toString", "", "mmdp-api_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class EnrollmentStatusRequest {
        private final boolean isOnProperty;

        public EnrollmentStatusRequest(boolean z) {
            this.isOnProperty = z;
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        private final boolean getIsOnProperty() {
            return this.isOnProperty;
        }

        public static /* synthetic */ EnrollmentStatusRequest copy$default(EnrollmentStatusRequest enrollmentStatusRequest, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                z = enrollmentStatusRequest.isOnProperty;
            }
            return enrollmentStatusRequest.copy(z);
        }

        @NotNull
        public final EnrollmentStatusRequest copy(boolean isOnProperty) {
            return new EnrollmentStatusRequest(isOnProperty);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof EnrollmentStatusRequest) && this.isOnProperty == ((EnrollmentStatusRequest) other).isOnProperty;
        }

        public int hashCode() {
            return Boolean.hashCode(this.isOnProperty);
        }

        @NotNull
        public String toString() {
            return "EnrollmentStatusRequest(isOnProperty=" + this.isOnProperty + ")";
        }
    }

    @NotNull
    EnrollmentStatus getEnrollmentStatus(@NotNull EnrollmentStatusRequest request);

    void initialize();
}
