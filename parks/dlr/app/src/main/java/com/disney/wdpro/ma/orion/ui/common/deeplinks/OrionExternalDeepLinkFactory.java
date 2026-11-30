package com.disney.wdpro.ma.orion.ui.common.deeplinks;

import com.disney.wdpro.aligator.DeepLinkNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFacilityInfo;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import com.disney.wdpro.support.anim.d;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0011\u0012B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\n\u001a\u0004\u0018\u00010\u00022\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ%\u0010\u000f\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u000e2\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionExternalDeepLinkFactory;", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/MAExternalDeepLinkFactory;", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionExternalDeepLinkFactory$OrionDeepLinkKey;", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionExternalDeepLinkFactory$OrionDeepLinkConfig;", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Lcom/disney/wdpro/analytics/o;)V", "", "key", "resolveKeyString", "(Ljava/lang/String;)Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionExternalDeepLinkFactory$OrionDeepLinkKey;", "config", "uri", "Lcom/disney/wdpro/aligator/NavigationEntry;", "createNavigationEntry", "(Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionExternalDeepLinkFactory$OrionDeepLinkConfig;Ljava/lang/String;)Lcom/disney/wdpro/aligator/NavigationEntry;", "OrionDeepLinkKey", "OrionDeepLinkConfig", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionExternalDeepLinkFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionExternalDeepLinkFactory.kt\ncom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionExternalDeepLinkFactory\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,273:1\n1#2:274\n*E\n"})
public final class OrionExternalDeepLinkFactory extends MAExternalDeepLinkFactory<OrionDeepLinkKey, OrionDeepLinkConfig> {
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u0001:\u000e\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015B\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0001\u000e\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"#¨\u0006$"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionExternalDeepLinkFactory$OrionDeepLinkConfig;", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/MAExternalDeepLinkFactory$MADeepLinkConfig;", "deepLinkKey", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionExternalDeepLinkFactory$OrionDeepLinkKey;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionExternalDeepLinkFactory$OrionDeepLinkKey;)V", "getDeepLinkKey", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/MAExternalDeepLinkFactory$MADeepLinkKey;", "Onboarding", "OnboardingPreferences", "FinderDetails", "FinderDetailsWithEntitlement", "OppDetails", "GetDirections", "LeaveVQ", "DetailsVQ", "RedeemVQ", "AddGuest", "DiningReservation", "DiningWalkUp", "DiningMobileOrder", "DeepLinkUrlConfig", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionExternalDeepLinkFactory$OrionDeepLinkConfig$AddGuest;", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionExternalDeepLinkFactory$OrionDeepLinkConfig$DeepLinkUrlConfig;", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionExternalDeepLinkFactory$OrionDeepLinkConfig$DetailsVQ;", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionExternalDeepLinkFactory$OrionDeepLinkConfig$DiningMobileOrder;", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionExternalDeepLinkFactory$OrionDeepLinkConfig$DiningReservation;", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionExternalDeepLinkFactory$OrionDeepLinkConfig$DiningWalkUp;", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionExternalDeepLinkFactory$OrionDeepLinkConfig$FinderDetails;", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionExternalDeepLinkFactory$OrionDeepLinkConfig$FinderDetailsWithEntitlement;", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionExternalDeepLinkFactory$OrionDeepLinkConfig$GetDirections;", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionExternalDeepLinkFactory$OrionDeepLinkConfig$LeaveVQ;", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionExternalDeepLinkFactory$OrionDeepLinkConfig$Onboarding;", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionExternalDeepLinkFactory$OrionDeepLinkConfig$OnboardingPreferences;", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionExternalDeepLinkFactory$OrionDeepLinkConfig$OppDetails;", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionExternalDeepLinkFactory$OrionDeepLinkConfig$RedeemVQ;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class OrionDeepLinkConfig implements MAExternalDeepLinkFactory.MADeepLinkConfig {
        public static final int $stable = 0;

        @NotNull
        private final OrionDeepLinkKey deepLinkKey;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionExternalDeepLinkFactory$OrionDeepLinkConfig$AddGuest;", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionExternalDeepLinkFactory$OrionDeepLinkConfig;", "<init>", "()V", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class AddGuest extends OrionDeepLinkConfig {
            public static final int $stable = 0;

            @NotNull
            public static final AddGuest INSTANCE = new AddGuest();

            private AddGuest() {
                super(OrionDeepLinkKey.ADD_GUEST, null);
            }
        }

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionExternalDeepLinkFactory$OrionDeepLinkConfig$DeepLinkUrlConfig;", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionExternalDeepLinkFactory$OrionDeepLinkConfig;", "deepLinkKey", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionExternalDeepLinkFactory$OrionDeepLinkKey;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionExternalDeepLinkFactory$OrionDeepLinkKey;)V", "getDeepLinkKey", "()Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionExternalDeepLinkFactory$OrionDeepLinkKey;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class DeepLinkUrlConfig extends OrionDeepLinkConfig {
            public static final int $stable = 0;

            @NotNull
            private final OrionDeepLinkKey deepLinkKey;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public DeepLinkUrlConfig(@NotNull OrionDeepLinkKey orionDeepLinkKey) {
                super(orionDeepLinkKey, null);
                Intrinsics.checkNotNullParameter(orionDeepLinkKey, "deepLinkKey");
                this.deepLinkKey = orionDeepLinkKey;
            }

            public static /* synthetic */ DeepLinkUrlConfig copy$default(DeepLinkUrlConfig deepLinkUrlConfig, OrionDeepLinkKey orionDeepLinkKey, int i, Object obj) {
                if ((i & 1) != 0) {
                    orionDeepLinkKey = deepLinkUrlConfig.deepLinkKey;
                }
                return deepLinkUrlConfig.copy(orionDeepLinkKey);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final OrionDeepLinkKey getDeepLinkKey() {
                return this.deepLinkKey;
            }

            @NotNull
            public final DeepLinkUrlConfig copy(@NotNull OrionDeepLinkKey deepLinkKey) {
                Intrinsics.checkNotNullParameter(deepLinkKey, "deepLinkKey");
                return new DeepLinkUrlConfig(deepLinkKey);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof DeepLinkUrlConfig) && this.deepLinkKey == ((DeepLinkUrlConfig) other).deepLinkKey;
            }

            @Override // com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionExternalDeepLinkFactory.OrionDeepLinkConfig, com.disney.wdpro.ma.orion.ui.common.deeplinks.MAExternalDeepLinkFactory.MADeepLinkConfig
            @NotNull
            public final OrionDeepLinkKey getDeepLinkKey() {
                return this.deepLinkKey;
            }

            public int hashCode() {
                return this.deepLinkKey.hashCode();
            }

            @NotNull
            public String toString() {
                return "DeepLinkUrlConfig(deepLinkKey=" + this.deepLinkKey + ")";
            }
        }

        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionExternalDeepLinkFactory$OrionDeepLinkConfig$DetailsVQ;", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionExternalDeepLinkFactory$OrionDeepLinkConfig;", "positionIdHash", "", "<init>", "(Ljava/lang/String;)V", "getPositionIdHash", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class DetailsVQ extends OrionDeepLinkConfig {
            public static final int $stable = 0;

            @NotNull
            private final String positionIdHash;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public DetailsVQ(@NotNull String str) {
                super(OrionDeepLinkKey.DETAILS_VQ, null);
                Intrinsics.checkNotNullParameter(str, "positionIdHash");
                this.positionIdHash = str;
            }

            public static /* synthetic */ DetailsVQ copy$default(DetailsVQ detailsVQ, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = detailsVQ.positionIdHash;
                }
                return detailsVQ.copy(str);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getPositionIdHash() {
                return this.positionIdHash;
            }

            @NotNull
            public final DetailsVQ copy(@NotNull String positionIdHash) {
                Intrinsics.checkNotNullParameter(positionIdHash, "positionIdHash");
                return new DetailsVQ(positionIdHash);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof DetailsVQ) && Intrinsics.areEqual(this.positionIdHash, ((DetailsVQ) other).positionIdHash);
            }

            @NotNull
            public final String getPositionIdHash() {
                return this.positionIdHash;
            }

            public int hashCode() {
                return this.positionIdHash.hashCode();
            }

            @NotNull
            public String toString() {
                return "DetailsVQ(positionIdHash=" + this.positionIdHash + ")";
            }
        }

        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J)\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionExternalDeepLinkFactory$OrionDeepLinkConfig$DiningMobileOrder;", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionExternalDeepLinkFactory$OrionDeepLinkConfig;", "facilityInfo", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "windowId", "", OrionDeepLinkConstants.COMPLETION_DEEP_LINK_KEY, "<init>", "(Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Ljava/lang/String;Ljava/lang/String;)V", "getFacilityInfo", "()Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "getWindowId", "()Ljava/lang/String;", "getCompletionDeepLink", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class DiningMobileOrder extends OrionDeepLinkConfig {
            public static final int $stable = 0;

            @NotNull
            private final String completionDeepLink;

            @NotNull
            private final OrionFacilityInfo facilityInfo;

            @Nullable
            private final String windowId;

            public /* synthetic */ DiningMobileOrder(OrionFacilityInfo orionFacilityInfo, String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(orionFacilityInfo, (i & 2) != 0 ? null : str, str2);
            }

            public static /* synthetic */ DiningMobileOrder copy$default(DiningMobileOrder diningMobileOrder, OrionFacilityInfo orionFacilityInfo, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    orionFacilityInfo = diningMobileOrder.facilityInfo;
                }
                if ((i & 2) != 0) {
                    str = diningMobileOrder.windowId;
                }
                if ((i & 4) != 0) {
                    str2 = diningMobileOrder.completionDeepLink;
                }
                return diningMobileOrder.copy(orionFacilityInfo, str, str2);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final OrionFacilityInfo getFacilityInfo() {
                return this.facilityInfo;
            }

            @Nullable
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getWindowId() {
                return this.windowId;
            }

            @NotNull
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getCompletionDeepLink() {
                return this.completionDeepLink;
            }

            @NotNull
            public final DiningMobileOrder copy(@NotNull OrionFacilityInfo facilityInfo, @Nullable String windowId, @NotNull String completionDeepLink) {
                Intrinsics.checkNotNullParameter(facilityInfo, "facilityInfo");
                Intrinsics.checkNotNullParameter(completionDeepLink, OrionDeepLinkConstants.COMPLETION_DEEP_LINK_KEY);
                return new DiningMobileOrder(facilityInfo, windowId, completionDeepLink);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof DiningMobileOrder)) {
                    return false;
                }
                DiningMobileOrder diningMobileOrder = (DiningMobileOrder) other;
                return Intrinsics.areEqual(this.facilityInfo, diningMobileOrder.facilityInfo) && Intrinsics.areEqual(this.windowId, diningMobileOrder.windowId) && Intrinsics.areEqual(this.completionDeepLink, diningMobileOrder.completionDeepLink);
            }

            @NotNull
            public final String getCompletionDeepLink() {
                return this.completionDeepLink;
            }

            @NotNull
            public final OrionFacilityInfo getFacilityInfo() {
                return this.facilityInfo;
            }

            @Nullable
            public final String getWindowId() {
                return this.windowId;
            }

            public int hashCode() {
                int iHashCode = this.facilityInfo.hashCode() * 31;
                String str = this.windowId;
                return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.completionDeepLink.hashCode();
            }

            @NotNull
            public String toString() {
                return "DiningMobileOrder(facilityInfo=" + this.facilityInfo + ", windowId=" + this.windowId + ", completionDeepLink=" + this.completionDeepLink + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public DiningMobileOrder(@NotNull OrionFacilityInfo orionFacilityInfo, @Nullable String str, @NotNull String str2) {
                super(OrionDeepLinkKey.DINING_MOBILE_ORDER, null);
                Intrinsics.checkNotNullParameter(orionFacilityInfo, "facilityInfo");
                Intrinsics.checkNotNullParameter(str2, OrionDeepLinkConstants.COMPLETION_DEEP_LINK_KEY);
                this.facilityInfo = orionFacilityInfo;
                this.windowId = str;
                this.completionDeepLink = str2;
            }
        }

        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u000fJ.\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionExternalDeepLinkFactory$OrionDeepLinkConfig$DiningReservation;", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionExternalDeepLinkFactory$OrionDeepLinkConfig;", "facilityInfo", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", OrionDeepLinkConstants.COMPLETION_DEEP_LINK_KEY, "", "partySize", "", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Ljava/lang/String;Ljava/lang/Integer;)V", "getFacilityInfo", "()Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "getCompletionDeepLink", "()Ljava/lang/String;", "getPartySize", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "copy", "(Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Ljava/lang/String;Ljava/lang/Integer;)Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionExternalDeepLinkFactory$OrionDeepLinkConfig$DiningReservation;", "equals", "", "other", "", "hashCode", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class DiningReservation extends OrionDeepLinkConfig {
            public static final int $stable = 0;

            @NotNull
            private final String completionDeepLink;

            @NotNull
            private final OrionFacilityInfo facilityInfo;

            @Nullable
            private final Integer partySize;

            public /* synthetic */ DiningReservation(OrionFacilityInfo orionFacilityInfo, String str, Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(orionFacilityInfo, str, (i & 4) != 0 ? null : num);
            }

            public static /* synthetic */ DiningReservation copy$default(DiningReservation diningReservation, OrionFacilityInfo orionFacilityInfo, String str, Integer num, int i, Object obj) {
                if ((i & 1) != 0) {
                    orionFacilityInfo = diningReservation.facilityInfo;
                }
                if ((i & 2) != 0) {
                    str = diningReservation.completionDeepLink;
                }
                if ((i & 4) != 0) {
                    num = diningReservation.partySize;
                }
                return diningReservation.copy(orionFacilityInfo, str, num);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final OrionFacilityInfo getFacilityInfo() {
                return this.facilityInfo;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getCompletionDeepLink() {
                return this.completionDeepLink;
            }

            @Nullable
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final Integer getPartySize() {
                return this.partySize;
            }

            @NotNull
            public final DiningReservation copy(@NotNull OrionFacilityInfo facilityInfo, @NotNull String completionDeepLink, @Nullable Integer partySize) {
                Intrinsics.checkNotNullParameter(facilityInfo, "facilityInfo");
                Intrinsics.checkNotNullParameter(completionDeepLink, OrionDeepLinkConstants.COMPLETION_DEEP_LINK_KEY);
                return new DiningReservation(facilityInfo, completionDeepLink, partySize);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof DiningReservation)) {
                    return false;
                }
                DiningReservation diningReservation = (DiningReservation) other;
                return Intrinsics.areEqual(this.facilityInfo, diningReservation.facilityInfo) && Intrinsics.areEqual(this.completionDeepLink, diningReservation.completionDeepLink) && Intrinsics.areEqual(this.partySize, diningReservation.partySize);
            }

            @NotNull
            public final String getCompletionDeepLink() {
                return this.completionDeepLink;
            }

            @NotNull
            public final OrionFacilityInfo getFacilityInfo() {
                return this.facilityInfo;
            }

            @Nullable
            public final Integer getPartySize() {
                return this.partySize;
            }

            public int hashCode() {
                int iHashCode = ((this.facilityInfo.hashCode() * 31) + this.completionDeepLink.hashCode()) * 31;
                Integer num = this.partySize;
                return iHashCode + (num == null ? 0 : num.hashCode());
            }

            @NotNull
            public String toString() {
                return "DiningReservation(facilityInfo=" + this.facilityInfo + ", completionDeepLink=" + this.completionDeepLink + ", partySize=" + this.partySize + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public DiningReservation(@NotNull OrionFacilityInfo orionFacilityInfo, @NotNull String str, @Nullable Integer num) {
                super(OrionDeepLinkKey.DINING_RESERVATION, null);
                Intrinsics.checkNotNullParameter(orionFacilityInfo, "facilityInfo");
                Intrinsics.checkNotNullParameter(str, OrionDeepLinkConstants.COMPLETION_DEEP_LINK_KEY);
                this.facilityInfo = orionFacilityInfo;
                this.completionDeepLink = str;
                this.partySize = num;
            }
        }

        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionExternalDeepLinkFactory$OrionDeepLinkConfig$DiningWalkUp;", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionExternalDeepLinkFactory$OrionDeepLinkConfig;", "facilityInfo", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", OrionDeepLinkConstants.COMPLETION_DEEP_LINK_KEY, "", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Ljava/lang/String;)V", "getFacilityInfo", "()Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "getCompletionDeepLink", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class DiningWalkUp extends OrionDeepLinkConfig {
            public static final int $stable = 0;

            @NotNull
            private final String completionDeepLink;

            @NotNull
            private final OrionFacilityInfo facilityInfo;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public DiningWalkUp(@NotNull OrionFacilityInfo orionFacilityInfo, @NotNull String str) {
                super(OrionDeepLinkKey.DINING_WALK_UP, null);
                Intrinsics.checkNotNullParameter(orionFacilityInfo, "facilityInfo");
                Intrinsics.checkNotNullParameter(str, OrionDeepLinkConstants.COMPLETION_DEEP_LINK_KEY);
                this.facilityInfo = orionFacilityInfo;
                this.completionDeepLink = str;
            }

            public static /* synthetic */ DiningWalkUp copy$default(DiningWalkUp diningWalkUp, OrionFacilityInfo orionFacilityInfo, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    orionFacilityInfo = diningWalkUp.facilityInfo;
                }
                if ((i & 2) != 0) {
                    str = diningWalkUp.completionDeepLink;
                }
                return diningWalkUp.copy(orionFacilityInfo, str);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final OrionFacilityInfo getFacilityInfo() {
                return this.facilityInfo;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getCompletionDeepLink() {
                return this.completionDeepLink;
            }

            @NotNull
            public final DiningWalkUp copy(@NotNull OrionFacilityInfo facilityInfo, @NotNull String completionDeepLink) {
                Intrinsics.checkNotNullParameter(facilityInfo, "facilityInfo");
                Intrinsics.checkNotNullParameter(completionDeepLink, OrionDeepLinkConstants.COMPLETION_DEEP_LINK_KEY);
                return new DiningWalkUp(facilityInfo, completionDeepLink);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof DiningWalkUp)) {
                    return false;
                }
                DiningWalkUp diningWalkUp = (DiningWalkUp) other;
                return Intrinsics.areEqual(this.facilityInfo, diningWalkUp.facilityInfo) && Intrinsics.areEqual(this.completionDeepLink, diningWalkUp.completionDeepLink);
            }

            @NotNull
            public final String getCompletionDeepLink() {
                return this.completionDeepLink;
            }

            @NotNull
            public final OrionFacilityInfo getFacilityInfo() {
                return this.facilityInfo;
            }

            public int hashCode() {
                return (this.facilityInfo.hashCode() * 31) + this.completionDeepLink.hashCode();
            }

            @NotNull
            public String toString() {
                return "DiningWalkUp(facilityInfo=" + this.facilityInfo + ", completionDeepLink=" + this.completionDeepLink + ")";
            }
        }

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionExternalDeepLinkFactory$OrionDeepLinkConfig$FinderDetails;", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionExternalDeepLinkFactory$OrionDeepLinkConfig;", "facilityInfo", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;)V", "getFacilityInfo", "()Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class FinderDetails extends OrionDeepLinkConfig {
            public static final int $stable = 0;

            @NotNull
            private final OrionFacilityInfo facilityInfo;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public FinderDetails(@NotNull OrionFacilityInfo orionFacilityInfo) {
                super(OrionDeepLinkKey.FINDER_DETAILS, null);
                Intrinsics.checkNotNullParameter(orionFacilityInfo, "facilityInfo");
                this.facilityInfo = orionFacilityInfo;
            }

            public static /* synthetic */ FinderDetails copy$default(FinderDetails finderDetails, OrionFacilityInfo orionFacilityInfo, int i, Object obj) {
                if ((i & 1) != 0) {
                    orionFacilityInfo = finderDetails.facilityInfo;
                }
                return finderDetails.copy(orionFacilityInfo);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final OrionFacilityInfo getFacilityInfo() {
                return this.facilityInfo;
            }

            @NotNull
            public final FinderDetails copy(@NotNull OrionFacilityInfo facilityInfo) {
                Intrinsics.checkNotNullParameter(facilityInfo, "facilityInfo");
                return new FinderDetails(facilityInfo);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof FinderDetails) && Intrinsics.areEqual(this.facilityInfo, ((FinderDetails) other).facilityInfo);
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
                return "FinderDetails(facilityInfo=" + this.facilityInfo + ")";
            }
        }

        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionExternalDeepLinkFactory$OrionDeepLinkConfig$FinderDetailsWithEntitlement;", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionExternalDeepLinkFactory$OrionDeepLinkConfig;", "facilityInfo", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "context", "", "entitlementId", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Ljava/lang/String;Ljava/lang/String;)V", "getFacilityInfo", "()Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "getContext", "()Ljava/lang/String;", "getEntitlementId", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class FinderDetailsWithEntitlement extends OrionDeepLinkConfig {
            public static final int $stable = 0;

            @NotNull
            private final String context;

            @NotNull
            private final String entitlementId;

            @NotNull
            private final OrionFacilityInfo facilityInfo;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public FinderDetailsWithEntitlement(@NotNull OrionFacilityInfo orionFacilityInfo, @NotNull String str, @NotNull String str2) {
                super(OrionDeepLinkKey.FINDER_DETAILS_WITH_ENTITLEMENT, null);
                Intrinsics.checkNotNullParameter(orionFacilityInfo, "facilityInfo");
                Intrinsics.checkNotNullParameter(str, "context");
                Intrinsics.checkNotNullParameter(str2, "entitlementId");
                this.facilityInfo = orionFacilityInfo;
                this.context = str;
                this.entitlementId = str2;
            }

            public static /* synthetic */ FinderDetailsWithEntitlement copy$default(FinderDetailsWithEntitlement finderDetailsWithEntitlement, OrionFacilityInfo orionFacilityInfo, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    orionFacilityInfo = finderDetailsWithEntitlement.facilityInfo;
                }
                if ((i & 2) != 0) {
                    str = finderDetailsWithEntitlement.context;
                }
                if ((i & 4) != 0) {
                    str2 = finderDetailsWithEntitlement.entitlementId;
                }
                return finderDetailsWithEntitlement.copy(orionFacilityInfo, str, str2);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final OrionFacilityInfo getFacilityInfo() {
                return this.facilityInfo;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getContext() {
                return this.context;
            }

            @NotNull
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getEntitlementId() {
                return this.entitlementId;
            }

            @NotNull
            public final FinderDetailsWithEntitlement copy(@NotNull OrionFacilityInfo facilityInfo, @NotNull String context, @NotNull String entitlementId) {
                Intrinsics.checkNotNullParameter(facilityInfo, "facilityInfo");
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(entitlementId, "entitlementId");
                return new FinderDetailsWithEntitlement(facilityInfo, context, entitlementId);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof FinderDetailsWithEntitlement)) {
                    return false;
                }
                FinderDetailsWithEntitlement finderDetailsWithEntitlement = (FinderDetailsWithEntitlement) other;
                return Intrinsics.areEqual(this.facilityInfo, finderDetailsWithEntitlement.facilityInfo) && Intrinsics.areEqual(this.context, finderDetailsWithEntitlement.context) && Intrinsics.areEqual(this.entitlementId, finderDetailsWithEntitlement.entitlementId);
            }

            @NotNull
            public final String getContext() {
                return this.context;
            }

            @NotNull
            public final String getEntitlementId() {
                return this.entitlementId;
            }

            @NotNull
            public final OrionFacilityInfo getFacilityInfo() {
                return this.facilityInfo;
            }

            public int hashCode() {
                return (((this.facilityInfo.hashCode() * 31) + this.context.hashCode()) * 31) + this.entitlementId.hashCode();
            }

            @NotNull
            public String toString() {
                return "FinderDetailsWithEntitlement(facilityInfo=" + this.facilityInfo + ", context=" + this.context + ", entitlementId=" + this.entitlementId + ")";
            }
        }

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionExternalDeepLinkFactory$OrionDeepLinkConfig$GetDirections;", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionExternalDeepLinkFactory$OrionDeepLinkConfig;", "facilityInfo", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;)V", "getFacilityInfo", "()Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class GetDirections extends OrionDeepLinkConfig {
            public static final int $stable = 0;

            @NotNull
            private final OrionFacilityInfo facilityInfo;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public GetDirections(@NotNull OrionFacilityInfo orionFacilityInfo) {
                super(OrionDeepLinkKey.GET_DIRECTIONS, null);
                Intrinsics.checkNotNullParameter(orionFacilityInfo, "facilityInfo");
                this.facilityInfo = orionFacilityInfo;
            }

            public static /* synthetic */ GetDirections copy$default(GetDirections getDirections, OrionFacilityInfo orionFacilityInfo, int i, Object obj) {
                if ((i & 1) != 0) {
                    orionFacilityInfo = getDirections.facilityInfo;
                }
                return getDirections.copy(orionFacilityInfo);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final OrionFacilityInfo getFacilityInfo() {
                return this.facilityInfo;
            }

            @NotNull
            public final GetDirections copy(@NotNull OrionFacilityInfo facilityInfo) {
                Intrinsics.checkNotNullParameter(facilityInfo, "facilityInfo");
                return new GetDirections(facilityInfo);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof GetDirections) && Intrinsics.areEqual(this.facilityInfo, ((GetDirections) other).facilityInfo);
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
                return "GetDirections(facilityInfo=" + this.facilityInfo + ")";
            }
        }

        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionExternalDeepLinkFactory$OrionDeepLinkConfig$LeaveVQ;", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionExternalDeepLinkFactory$OrionDeepLinkConfig;", "positionIdHash", "", OrionDeepLinkConstants.COMPLETION_DEEP_LINK_KEY, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getPositionIdHash", "()Ljava/lang/String;", "getCompletionDeepLink", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class LeaveVQ extends OrionDeepLinkConfig {
            public static final int $stable = 0;

            @NotNull
            private final String completionDeepLink;

            @NotNull
            private final String positionIdHash;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public LeaveVQ(@NotNull String str, @NotNull String str2) {
                super(OrionDeepLinkKey.LEAVE_VQ, null);
                Intrinsics.checkNotNullParameter(str, "positionIdHash");
                Intrinsics.checkNotNullParameter(str2, OrionDeepLinkConstants.COMPLETION_DEEP_LINK_KEY);
                this.positionIdHash = str;
                this.completionDeepLink = str2;
            }

            public static /* synthetic */ LeaveVQ copy$default(LeaveVQ leaveVQ, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = leaveVQ.positionIdHash;
                }
                if ((i & 2) != 0) {
                    str2 = leaveVQ.completionDeepLink;
                }
                return leaveVQ.copy(str, str2);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getPositionIdHash() {
                return this.positionIdHash;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getCompletionDeepLink() {
                return this.completionDeepLink;
            }

            @NotNull
            public final LeaveVQ copy(@NotNull String positionIdHash, @NotNull String completionDeepLink) {
                Intrinsics.checkNotNullParameter(positionIdHash, "positionIdHash");
                Intrinsics.checkNotNullParameter(completionDeepLink, OrionDeepLinkConstants.COMPLETION_DEEP_LINK_KEY);
                return new LeaveVQ(positionIdHash, completionDeepLink);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof LeaveVQ)) {
                    return false;
                }
                LeaveVQ leaveVQ = (LeaveVQ) other;
                return Intrinsics.areEqual(this.positionIdHash, leaveVQ.positionIdHash) && Intrinsics.areEqual(this.completionDeepLink, leaveVQ.completionDeepLink);
            }

            @NotNull
            public final String getCompletionDeepLink() {
                return this.completionDeepLink;
            }

            @NotNull
            public final String getPositionIdHash() {
                return this.positionIdHash;
            }

            public int hashCode() {
                return (this.positionIdHash.hashCode() * 31) + this.completionDeepLink.hashCode();
            }

            @NotNull
            public String toString() {
                return "LeaveVQ(positionIdHash=" + this.positionIdHash + ", completionDeepLink=" + this.completionDeepLink + ")";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionExternalDeepLinkFactory$OrionDeepLinkConfig$Onboarding;", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionExternalDeepLinkFactory$OrionDeepLinkConfig;", "<init>", "()V", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Onboarding extends OrionDeepLinkConfig {
            public static final int $stable = 0;

            @NotNull
            public static final Onboarding INSTANCE = new Onboarding();

            private Onboarding() {
                super(OrionDeepLinkKey.ONBOARDING, null);
            }
        }

        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionExternalDeepLinkFactory$OrionDeepLinkConfig$OnboardingPreferences;", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionExternalDeepLinkFactory$OrionDeepLinkConfig;", "parkDbId", "", "<init>", "(Ljava/lang/String;)V", "getParkDbId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class OnboardingPreferences extends OrionDeepLinkConfig {
            public static final int $stable = 0;

            @NotNull
            private final String parkDbId;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public OnboardingPreferences(@NotNull String str) {
                super(OrionDeepLinkKey.ONBOARDING_PREFERENCES, null);
                Intrinsics.checkNotNullParameter(str, "parkDbId");
                this.parkDbId = str;
            }

            public static /* synthetic */ OnboardingPreferences copy$default(OnboardingPreferences onboardingPreferences, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = onboardingPreferences.parkDbId;
                }
                return onboardingPreferences.copy(str);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getParkDbId() {
                return this.parkDbId;
            }

            @NotNull
            public final OnboardingPreferences copy(@NotNull String parkDbId) {
                Intrinsics.checkNotNullParameter(parkDbId, "parkDbId");
                return new OnboardingPreferences(parkDbId);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof OnboardingPreferences) && Intrinsics.areEqual(this.parkDbId, ((OnboardingPreferences) other).parkDbId);
            }

            @NotNull
            public final String getParkDbId() {
                return this.parkDbId;
            }

            public int hashCode() {
                return this.parkDbId.hashCode();
            }

            @NotNull
            public String toString() {
                return "OnboardingPreferences(parkDbId=" + this.parkDbId + ")";
            }
        }

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionExternalDeepLinkFactory$OrionDeepLinkConfig$OppDetails;", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionExternalDeepLinkFactory$OrionDeepLinkConfig;", "facilityInfo", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;)V", "getFacilityInfo", "()Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class OppDetails extends OrionDeepLinkConfig {
            public static final int $stable = 0;

            @NotNull
            private final OrionFacilityInfo facilityInfo;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public OppDetails(@NotNull OrionFacilityInfo orionFacilityInfo) {
                super(OrionDeepLinkKey.OPP_DETAILS, null);
                Intrinsics.checkNotNullParameter(orionFacilityInfo, "facilityInfo");
                this.facilityInfo = orionFacilityInfo;
            }

            public static /* synthetic */ OppDetails copy$default(OppDetails oppDetails, OrionFacilityInfo orionFacilityInfo, int i, Object obj) {
                if ((i & 1) != 0) {
                    orionFacilityInfo = oppDetails.facilityInfo;
                }
                return oppDetails.copy(orionFacilityInfo);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final OrionFacilityInfo getFacilityInfo() {
                return this.facilityInfo;
            }

            @NotNull
            public final OppDetails copy(@NotNull OrionFacilityInfo facilityInfo) {
                Intrinsics.checkNotNullParameter(facilityInfo, "facilityInfo");
                return new OppDetails(facilityInfo);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof OppDetails) && Intrinsics.areEqual(this.facilityInfo, ((OppDetails) other).facilityInfo);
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
                return "OppDetails(facilityInfo=" + this.facilityInfo + ")";
            }
        }

        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionExternalDeepLinkFactory$OrionDeepLinkConfig$RedeemVQ;", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionExternalDeepLinkFactory$OrionDeepLinkConfig;", "positionIdHash", "", "<init>", "(Ljava/lang/String;)V", "getPositionIdHash", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class RedeemVQ extends OrionDeepLinkConfig {
            public static final int $stable = 0;

            @NotNull
            private final String positionIdHash;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public RedeemVQ(@NotNull String str) {
                super(OrionDeepLinkKey.REDEEM_VQ, null);
                Intrinsics.checkNotNullParameter(str, "positionIdHash");
                this.positionIdHash = str;
            }

            public static /* synthetic */ RedeemVQ copy$default(RedeemVQ redeemVQ, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = redeemVQ.positionIdHash;
                }
                return redeemVQ.copy(str);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getPositionIdHash() {
                return this.positionIdHash;
            }

            @NotNull
            public final RedeemVQ copy(@NotNull String positionIdHash) {
                Intrinsics.checkNotNullParameter(positionIdHash, "positionIdHash");
                return new RedeemVQ(positionIdHash);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof RedeemVQ) && Intrinsics.areEqual(this.positionIdHash, ((RedeemVQ) other).positionIdHash);
            }

            @NotNull
            public final String getPositionIdHash() {
                return this.positionIdHash;
            }

            public int hashCode() {
                return this.positionIdHash.hashCode();
            }

            @NotNull
            public String toString() {
                return "RedeemVQ(positionIdHash=" + this.positionIdHash + ")";
            }
        }

        public /* synthetic */ OrionDeepLinkConfig(OrionDeepLinkKey orionDeepLinkKey, DefaultConstructorMarker defaultConstructorMarker) {
            this(orionDeepLinkKey);
        }

        @Override // com.disney.wdpro.ma.orion.ui.common.deeplinks.MAExternalDeepLinkFactory.MADeepLinkConfig
        @NotNull
        public MAExternalDeepLinkFactory.MADeepLinkKey getDeepLinkKey() {
            return this.deepLinkKey;
        }

        private OrionDeepLinkConfig(OrionDeepLinkKey orionDeepLinkKey) {
            this.deepLinkKey = orionDeepLinkKey;
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0014\b\u0080\u0081\u0002\u0018\u0000 \u00172\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002:\u0001\u0017B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0016\u001a\u00020\u0004H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionExternalDeepLinkFactory$OrionDeepLinkKey;", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/MAExternalDeepLinkFactory$MADeepLinkKey;", "", "key", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "ONBOARDING", "ONBOARDING_PREFERENCES", "FINDER_DETAILS", "FINDER_DETAILS_WITH_ENTITLEMENT", "OPP_DETAILS", "GET_DIRECTIONS", "LEAVE_VQ", "DETAILS_VQ", "REDEEM_VQ", "ADD_GUEST", "DINING_RESERVATION", "DINING_WALK_UP", "DINING_MOBILE_ORDER", "PHOTO_PASS_TERMS_AND_CONDITIONS", "NONE", "getKey", "Companion", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum OrionDeepLinkKey implements MAExternalDeepLinkFactory.MADeepLinkKey {
        ONBOARDING("onboarding"),
        ONBOARDING_PREFERENCES("onboardingPreferences"),
        FINDER_DETAILS("detailScreen"),
        FINDER_DETAILS_WITH_ENTITLEMENT("detailScreenWithEntitlement"),
        OPP_DETAILS("oppDetailScreen"),
        GET_DIRECTIONS("map"),
        LEAVE_VQ("leaveVQ"),
        DETAILS_VQ("detailsVQ"),
        REDEEM_VQ("redeemVQ"),
        ADD_GUEST("addGuest"),
        DINING_RESERVATION("diningReservation"),
        DINING_WALK_UP("diningWalkUp"),
        DINING_MOBILE_ORDER("diningMobileOrder"),
        PHOTO_PASS_TERMS_AND_CONDITIONS("photoPassTermsAndConditions"),
        NONE("");


        @NotNull
        private final String key;
        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionExternalDeepLinkFactory$OrionDeepLinkKey$Companion;", "", "<init>", "()V", "fromKey", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionExternalDeepLinkFactory$OrionDeepLinkKey;", "key", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nOrionExternalDeepLinkFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionExternalDeepLinkFactory.kt\ncom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionExternalDeepLinkFactory$OrionDeepLinkKey$Companion\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,273:1\n1400#2,2:274\n*S KotlinDebug\n*F\n+ 1 OrionExternalDeepLinkFactory.kt\ncom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionExternalDeepLinkFactory$OrionDeepLinkKey$Companion\n*L\n138#1:274,2\n*E\n"})
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @Nullable
            public final OrionDeepLinkKey fromKey(@NotNull String key) {
                Intrinsics.checkNotNullParameter(key, "key");
                for (OrionDeepLinkKey orionDeepLinkKey : OrionDeepLinkKey.values()) {
                    if (StringsKt.equals(key, orionDeepLinkKey.key, false)) {
                        return orionDeepLinkKey;
                    }
                }
                return null;
            }

            private Companion() {
            }
        }

        OrionDeepLinkKey(String str) {
            this.key = str;
        }

        @NotNull
        public static EnumEntries<OrionDeepLinkKey> getEntries() {
            return $ENTRIES;
        }

        @Override // com.disney.wdpro.ma.orion.ui.common.deeplinks.MAExternalDeepLinkFactory.MADeepLinkKey
        @NotNull
        public String getKey() {
            return this.key;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OrionExternalDeepLinkFactory(@NotNull o oVar) {
        super(oVar, null, 2, null);
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.ma.orion.ui.common.deeplinks.MAExternalDeepLinkFactory
    @Nullable
    public NavigationEntry<?> createNavigationEntry(@NotNull OrionDeepLinkConfig config, @NotNull String uri) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(uri, "uri");
        if (Intrinsics.areEqual(config, OrionDeepLinkConfig.Onboarding.INSTANCE)) {
            return new DeepLinkNavigationEntry.b(uri).k();
        }
        if (config instanceof OrionDeepLinkConfig.OnboardingPreferences) {
            return new DeepLinkNavigationEntry.b(StringsKt.replace$default(uri, "{parkId}", ((OrionDeepLinkConfig.OnboardingPreferences) config).getParkDbId(), false, 4, (Object) null)).k();
        }
        if (config instanceof OrionDeepLinkConfig.FinderDetails) {
            return new DeepLinkNavigationEntry.b(StringsKt.replace$default(uri, "{facilityId}", ((OrionDeepLinkConfig.FinderDetails) config).getFacilityInfo().getDbId(), false, 4, (Object) null)).k();
        }
        if (config instanceof OrionDeepLinkConfig.FinderDetailsWithEntitlement) {
            OrionDeepLinkConfig.FinderDetailsWithEntitlement finderDetailsWithEntitlement = (OrionDeepLinkConfig.FinderDetailsWithEntitlement) config;
            return new DeepLinkNavigationEntry.b(OrionDeepLinkCommonUtilsKt.replace(uri, TuplesKt.to("{facilityId}", finderDetailsWithEntitlement.getFacilityInfo().getDbId()), TuplesKt.to("{context}", finderDetailsWithEntitlement.getContext()), TuplesKt.to("{entitlementId}", finderDetailsWithEntitlement.getEntitlementId()))).k();
        }
        if (config instanceof OrionDeepLinkConfig.OppDetails) {
            return new DeepLinkNavigationEntry.b(StringsKt.replace$default(uri, "{facilityId}", ((OrionDeepLinkConfig.OppDetails) config).getFacilityInfo().getDbId(), false, 4, (Object) null)).k();
        }
        if (config instanceof OrionDeepLinkConfig.GetDirections) {
            return new DeepLinkNavigationEntry.b(StringsKt.replace$default(uri, "{facilityId}", ((OrionDeepLinkConfig.GetDirections) config).getFacilityInfo().getDbId(), false, 4, (Object) null)).k();
        }
        if (config instanceof OrionDeepLinkConfig.LeaveVQ) {
            OrionDeepLinkConfig.LeaveVQ leaveVQ = (OrionDeepLinkConfig.LeaveVQ) config;
            return new DeepLinkNavigationEntry.b(OrionDeepLinkCommonUtilsKt.replace(uri, TuplesKt.to("{positionIdHash}", leaveVQ.getPositionIdHash()), TuplesKt.to("{completionDeepLink}", leaveVQ.getCompletionDeepLink()))).k();
        }
        if (config instanceof OrionDeepLinkConfig.DetailsVQ) {
            return new DeepLinkNavigationEntry.b(OrionDeepLinkCommonUtilsKt.replace(uri, TuplesKt.to("{positionIdHash}", ((OrionDeepLinkConfig.DetailsVQ) config).getPositionIdHash()))).k();
        }
        if (config instanceof OrionDeepLinkConfig.RedeemVQ) {
            return new DeepLinkNavigationEntry.b(OrionDeepLinkCommonUtilsKt.replace(uri, TuplesKt.to("{positionIdHash}", ((OrionDeepLinkConfig.RedeemVQ) config).getPositionIdHash()))).k();
        }
        if (config instanceof OrionDeepLinkConfig.AddGuest) {
            return new DeepLinkNavigationEntry.b(uri).withLoginCheck().withAnimations(new d()).k();
        }
        if (config instanceof OrionDeepLinkConfig.DiningMobileOrder) {
            OrionDeepLinkConfig.DiningMobileOrder diningMobileOrder = (OrionDeepLinkConfig.DiningMobileOrder) config;
            DeepLinkNavigationEntry.b bVar = new DeepLinkNavigationEntry.b(OrionDeepLinkCommonUtilsKt.replace(uri, TuplesKt.to("{facilityId}", diningMobileOrder.getFacilityInfo().getDbId()), TuplesKt.to("{completionDeepLink}", diningMobileOrder.getCompletionDeepLink())));
            String windowId = diningMobileOrder.getWindowId();
            if (windowId != null) {
                if (windowId.length() <= 0) {
                    windowId = null;
                }
                if (windowId != null) {
                    bVar = bVar.i(ServicesConstants.OFFER_ID, windowId);
                    Intrinsics.checkNotNullExpressionValue(bVar, "appendQueryParameter(...)");
                }
            }
            return bVar.k();
        }
        if (!(config instanceof OrionDeepLinkConfig.DiningReservation)) {
            if (config instanceof OrionDeepLinkConfig.DiningWalkUp) {
                OrionDeepLinkConfig.DiningWalkUp diningWalkUp = (OrionDeepLinkConfig.DiningWalkUp) config;
                return new DeepLinkNavigationEntry.b(OrionDeepLinkCommonUtilsKt.replace(uri, TuplesKt.to("{facilityId}", diningWalkUp.getFacilityInfo().getDbId()), TuplesKt.to("{completionDeepLink}", diningWalkUp.getCompletionDeepLink()))).k();
            }
            if (config instanceof OrionDeepLinkConfig.DeepLinkUrlConfig) {
                return new DeepLinkNavigationEntry.b(uri).k();
            }
            throw new NoWhenBranchMatchedException();
        }
        OrionDeepLinkConfig.DiningReservation diningReservation = (OrionDeepLinkConfig.DiningReservation) config;
        DeepLinkNavigationEntry.b bVar2 = new DeepLinkNavigationEntry.b(OrionDeepLinkCommonUtilsKt.replace(uri, TuplesKt.to("{facilityId}", diningReservation.getFacilityInfo().getDbId()), TuplesKt.to("{completionDeepLink}", diningReservation.getCompletionDeepLink())));
        if (diningReservation.getPartySize() != null && diningReservation.getPartySize().intValue() > 0) {
            bVar2 = bVar2.i("partySize", String.valueOf(diningReservation.getPartySize().intValue()));
            Intrinsics.checkNotNullExpressionValue(bVar2, "appendQueryParameter(...)");
        }
        return bVar2.k();
    }

    @Override // com.disney.wdpro.ma.orion.ui.common.deeplinks.MAExternalDeepLinkFactory
    @Nullable
    public OrionDeepLinkKey resolveKeyString(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return OrionDeepLinkKey.INSTANCE.fromKey(key);
    }
}
