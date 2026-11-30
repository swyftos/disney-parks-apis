package com.disney.wdpro.ma.orion.ui.party.common.analytics;

import com.disney.wdpro.ma.orion.ui.common.models.OrionFacilityInfo;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0002\t\nJ\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/common/analytics/OrionPartyEVarBuilder;", "", "buildEVar36", "", "data", "Lcom/disney/wdpro/ma/orion/ui/party/common/analytics/OrionPartyEVarBuilder$OrionFlowEVar36Data;", "buildEVar104", "partySize", "", "OrionFlowEVar36Data", "OrionEVars", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface OrionPartyEVarBuilder {

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/common/analytics/OrionPartyEVarBuilder$OrionEVars;", "", "rawValue", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getRawValue", "()Ljava/lang/String;", "E_VAR_36", "E_VAR_104", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum OrionEVars {
        E_VAR_36("eVar36="),
        E_VAR_104("eVar104=");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        private final String rawValue;

        OrionEVars(String str) {
            this.rawValue = str;
        }

        @NotNull
        public static EnumEntries<OrionEVars> getEntries() {
            return $ENTRIES;
        }

        @NotNull
        public final String getRawValue() {
            return this.rawValue;
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/common/analytics/OrionPartyEVarBuilder$OrionFlowEVar36Data;", "", "<init>", "()V", "GeniePurchaseEVar36Data", "FlexEVar36Data", "IndividualEVar36Data", "Lcom/disney/wdpro/ma/orion/ui/party/common/analytics/OrionPartyEVarBuilder$OrionFlowEVar36Data$FlexEVar36Data;", "Lcom/disney/wdpro/ma/orion/ui/party/common/analytics/OrionPartyEVarBuilder$OrionFlowEVar36Data$GeniePurchaseEVar36Data;", "Lcom/disney/wdpro/ma/orion/ui/party/common/analytics/OrionPartyEVarBuilder$OrionFlowEVar36Data$IndividualEVar36Data;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class OrionFlowEVar36Data {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/common/analytics/OrionPartyEVarBuilder$OrionFlowEVar36Data$FlexEVar36Data;", "Lcom/disney/wdpro/ma/orion/ui/party/common/analytics/OrionPartyEVarBuilder$OrionFlowEVar36Data;", "facilityInfo", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;)V", "getFacilityInfo", "()Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class FlexEVar36Data extends OrionFlowEVar36Data {
            public static final int $stable = 0;

            @NotNull
            private final OrionFacilityInfo facilityInfo;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public FlexEVar36Data(@NotNull OrionFacilityInfo orionFacilityInfo) {
                super(null);
                Intrinsics.checkNotNullParameter(orionFacilityInfo, "facilityInfo");
                this.facilityInfo = orionFacilityInfo;
            }

            public static /* synthetic */ FlexEVar36Data copy$default(FlexEVar36Data flexEVar36Data, OrionFacilityInfo orionFacilityInfo, int i, Object obj) {
                if ((i & 1) != 0) {
                    orionFacilityInfo = flexEVar36Data.facilityInfo;
                }
                return flexEVar36Data.copy(orionFacilityInfo);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final OrionFacilityInfo getFacilityInfo() {
                return this.facilityInfo;
            }

            @NotNull
            public final FlexEVar36Data copy(@NotNull OrionFacilityInfo facilityInfo) {
                Intrinsics.checkNotNullParameter(facilityInfo, "facilityInfo");
                return new FlexEVar36Data(facilityInfo);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof FlexEVar36Data) && Intrinsics.areEqual(this.facilityInfo, ((FlexEVar36Data) other).facilityInfo);
            }

            @NotNull
            public final OrionFacilityInfo getFacilityInfo() {
                return this.facilityInfo;
            }

            public int hashCode() {
                return this.facilityInfo.hashCode();
            }

            @NotNull
            public String toString() {
                return "FlexEVar36Data(facilityInfo=" + this.facilityInfo + ")";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/common/analytics/OrionPartyEVarBuilder$OrionFlowEVar36Data$GeniePurchaseEVar36Data;", "Lcom/disney/wdpro/ma/orion/ui/party/common/analytics/OrionPartyEVarBuilder$OrionFlowEVar36Data;", "<init>", "()V", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class GeniePurchaseEVar36Data extends OrionFlowEVar36Data {
            public static final int $stable = 0;

            @NotNull
            public static final GeniePurchaseEVar36Data INSTANCE = new GeniePurchaseEVar36Data();

            private GeniePurchaseEVar36Data() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/common/analytics/OrionPartyEVarBuilder$OrionFlowEVar36Data$IndividualEVar36Data;", "Lcom/disney/wdpro/ma/orion/ui/party/common/analytics/OrionPartyEVarBuilder$OrionFlowEVar36Data;", "facilityInfo", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;)V", "getFacilityInfo", "()Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class IndividualEVar36Data extends OrionFlowEVar36Data {
            public static final int $stable = 0;

            @NotNull
            private final OrionFacilityInfo facilityInfo;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public IndividualEVar36Data(@NotNull OrionFacilityInfo orionFacilityInfo) {
                super(null);
                Intrinsics.checkNotNullParameter(orionFacilityInfo, "facilityInfo");
                this.facilityInfo = orionFacilityInfo;
            }

            public static /* synthetic */ IndividualEVar36Data copy$default(IndividualEVar36Data individualEVar36Data, OrionFacilityInfo orionFacilityInfo, int i, Object obj) {
                if ((i & 1) != 0) {
                    orionFacilityInfo = individualEVar36Data.facilityInfo;
                }
                return individualEVar36Data.copy(orionFacilityInfo);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final OrionFacilityInfo getFacilityInfo() {
                return this.facilityInfo;
            }

            @NotNull
            public final IndividualEVar36Data copy(@NotNull OrionFacilityInfo facilityInfo) {
                Intrinsics.checkNotNullParameter(facilityInfo, "facilityInfo");
                return new IndividualEVar36Data(facilityInfo);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof IndividualEVar36Data) && Intrinsics.areEqual(this.facilityInfo, ((IndividualEVar36Data) other).facilityInfo);
            }

            @NotNull
            public final OrionFacilityInfo getFacilityInfo() {
                return this.facilityInfo;
            }

            public int hashCode() {
                return this.facilityInfo.hashCode();
            }

            @NotNull
            public String toString() {
                return "IndividualEVar36Data(facilityInfo=" + this.facilityInfo + ")";
            }
        }

        public /* synthetic */ OrionFlowEVar36Data(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private OrionFlowEVar36Data() {
        }
    }

    @NotNull
    String buildEVar104(int partySize);

    @NotNull
    String buildEVar36(@NotNull OrionFlowEVar36Data data);
}
