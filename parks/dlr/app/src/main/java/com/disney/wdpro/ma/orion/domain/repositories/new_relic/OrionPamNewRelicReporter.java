package com.disney.wdpro.ma.orion.domain.repositories.new_relic;

import com.disney.wdpro.my_plans_ui.manager.EADetailsManagerImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001:\u0001\u0013J/\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\rH&¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0014À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/new_relic/OrionPamNewRelicReporter;", "", "Lcom/disney/wdpro/ma/orion/domain/repositories/new_relic/OrionPamNewRelicReporterImpl$Companion$AttributeType;", EADetailsManagerImpl.TYPE, "", "message", "Lcom/disney/wdpro/ma/orion/domain/repositories/new_relic/OrionPamNewRelicReporter$ReportData;", "reportData", "Lkotlinx/coroutines/p0;", "scope", "", "reportEvent", "(Lcom/disney/wdpro/ma/orion/domain/repositories/new_relic/OrionPamNewRelicReporterImpl$Companion$AttributeType;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/domain/repositories/new_relic/OrionPamNewRelicReporter$ReportData;Lkotlinx/coroutines/p0;)V", "Lcom/disney/wdpro/ma/orion/domain/repositories/new_relic/OrionPamNewRelicReporterImpl$Companion$FlowEntryPoint;", "flowEntryPoint", "saveFlowEntryPoint", "(Lcom/disney/wdpro/ma/orion/domain/repositories/new_relic/OrionPamNewRelicReporterImpl$Companion$FlowEntryPoint;)V", "getFlowEntryPoint", "()Lcom/disney/wdpro/ma/orion/domain/repositories/new_relic/OrionPamNewRelicReporterImpl$Companion$FlowEntryPoint;", "ReportData", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface OrionPamNewRelicReporter {

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/new_relic/OrionPamNewRelicReporter$ReportData;", "", EADetailsManagerImpl.ORDER_ID, "", "guestId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getOrderId", "()Ljava/lang/String;", "getGuestId", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ReportData {

        @NotNull
        private final String guestId;

        @NotNull
        private final String orderId;

        public ReportData(@NotNull String str, @NotNull String str2) {
            Intrinsics.checkNotNullParameter(str, EADetailsManagerImpl.ORDER_ID);
            Intrinsics.checkNotNullParameter(str2, "guestId");
            this.orderId = str;
            this.guestId = str2;
        }

        public static /* synthetic */ ReportData copy$default(ReportData reportData, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = reportData.orderId;
            }
            if ((i & 2) != 0) {
                str2 = reportData.guestId;
            }
            return reportData.copy(str, str2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getOrderId() {
            return this.orderId;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getGuestId() {
            return this.guestId;
        }

        @NotNull
        public final ReportData copy(@NotNull String orderId, @NotNull String guestId) {
            Intrinsics.checkNotNullParameter(orderId, EADetailsManagerImpl.ORDER_ID);
            Intrinsics.checkNotNullParameter(guestId, "guestId");
            return new ReportData(orderId, guestId);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ReportData)) {
                return false;
            }
            ReportData reportData = (ReportData) other;
            return Intrinsics.areEqual(this.orderId, reportData.orderId) && Intrinsics.areEqual(this.guestId, reportData.guestId);
        }

        @NotNull
        public final String getGuestId() {
            return this.guestId;
        }

        @NotNull
        public final String getOrderId() {
            return this.orderId;
        }

        public int hashCode() {
            return (this.orderId.hashCode() * 31) + this.guestId.hashCode();
        }

        @NotNull
        public String toString() {
            return "ReportData(orderId=" + this.orderId + ", guestId=" + this.guestId + ")";
        }
    }

    @NotNull
    OrionPamNewRelicReporterImpl.Companion.FlowEntryPoint getFlowEntryPoint();

    void reportEvent(@NotNull OrionPamNewRelicReporterImpl.Companion.AttributeType type, @NotNull String message, @NotNull ReportData reportData, @NotNull p0 scope);

    void saveFlowEntryPoint(@NotNull OrionPamNewRelicReporterImpl.Companion.FlowEntryPoint flowEntryPoint);
}
