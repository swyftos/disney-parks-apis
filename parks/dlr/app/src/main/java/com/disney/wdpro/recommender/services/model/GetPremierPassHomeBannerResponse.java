package com.disney.wdpro.recommender.services.model;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001:\u0002\u001c\u001dBC\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\nJ\u0011\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0004HÆ\u0003JE\u0010\u0015\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0004HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000f¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/recommender/services/model/GetPremierPassHomeBannerResponse;", "", "datesWithPremierPass", "", "", "closestPremierPasses", "Lcom/disney/wdpro/recommender/services/model/GetPremierPassHomeBannerResponse$ClosestPremierPass;", "dateType", "momentType", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "getDatesWithPremierPass", "()Ljava/util/List;", "getClosestPremierPasses", "getDateType", "()Ljava/lang/String;", "getMomentType", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "ClosestPremierPass", "Metadata", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class GetPremierPassHomeBannerResponse {

    @Nullable
    private final List<ClosestPremierPass> closestPremierPasses;

    @Nullable
    private final String dateType;

    @Nullable
    private final List<String> datesWithPremierPass;

    @Nullable
    private final String momentType;

    @kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/recommender/services/model/GetPremierPassHomeBannerResponse$ClosestPremierPass;", "", "productContentId", "", "productId", "redemptionStatus", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getProductContentId", "()Ljava/lang/String;", "getProductId", "getRedemptionStatus", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final /* data */ class ClosestPremierPass {

        @Nullable
        private final String productContentId;

        @Nullable
        private final String productId;

        @Nullable
        private final String redemptionStatus;

        public ClosestPremierPass() {
            this(null, null, null, 7, null);
        }

        public static /* synthetic */ ClosestPremierPass copy$default(ClosestPremierPass closestPremierPass, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = closestPremierPass.productContentId;
            }
            if ((i & 2) != 0) {
                str2 = closestPremierPass.productId;
            }
            if ((i & 4) != 0) {
                str3 = closestPremierPass.redemptionStatus;
            }
            return closestPremierPass.copy(str, str2, str3);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getProductContentId() {
            return this.productContentId;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getProductId() {
            return this.productId;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getRedemptionStatus() {
            return this.redemptionStatus;
        }

        @NotNull
        public final ClosestPremierPass copy(@Nullable String productContentId, @Nullable String productId, @Nullable String redemptionStatus) {
            return new ClosestPremierPass(productContentId, productId, redemptionStatus);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ClosestPremierPass)) {
                return false;
            }
            ClosestPremierPass closestPremierPass = (ClosestPremierPass) other;
            return Intrinsics.areEqual(this.productContentId, closestPremierPass.productContentId) && Intrinsics.areEqual(this.productId, closestPremierPass.productId) && Intrinsics.areEqual(this.redemptionStatus, closestPremierPass.redemptionStatus);
        }

        @Nullable
        public final String getProductContentId() {
            return this.productContentId;
        }

        @Nullable
        public final String getProductId() {
            return this.productId;
        }

        @Nullable
        public final String getRedemptionStatus() {
            return this.redemptionStatus;
        }

        public int hashCode() {
            String str = this.productContentId;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.productId;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.redemptionStatus;
            return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ClosestPremierPass(productContentId=" + this.productContentId + ", productId=" + this.productId + ", redemptionStatus=" + this.redemptionStatus + ")";
        }

        public ClosestPremierPass(@Nullable String str, @Nullable String str2, @Nullable String str3) {
            this.productContentId = str;
            this.productId = str2;
            this.redemptionStatus = str3;
        }

        public /* synthetic */ ClosestPremierPass(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3);
        }
    }

    @kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/recommender/services/model/GetPremierPassHomeBannerResponse$Metadata;", "", "additionalProp1", "", "additionalProp2", "additionalProp3", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAdditionalProp1", "()Ljava/lang/String;", "getAdditionalProp2", "getAdditionalProp3", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final /* data */ class Metadata {

        @Nullable
        private final String additionalProp1;

        @Nullable
        private final String additionalProp2;

        @Nullable
        private final String additionalProp3;

        public Metadata() {
            this(null, null, null, 7, null);
        }

        public static /* synthetic */ Metadata copy$default(Metadata metadata, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = metadata.additionalProp1;
            }
            if ((i & 2) != 0) {
                str2 = metadata.additionalProp2;
            }
            if ((i & 4) != 0) {
                str3 = metadata.additionalProp3;
            }
            return metadata.copy(str, str2, str3);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getAdditionalProp1() {
            return this.additionalProp1;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getAdditionalProp2() {
            return this.additionalProp2;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getAdditionalProp3() {
            return this.additionalProp3;
        }

        @NotNull
        public final Metadata copy(@Nullable String additionalProp1, @Nullable String additionalProp2, @Nullable String additionalProp3) {
            return new Metadata(additionalProp1, additionalProp2, additionalProp3);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Metadata)) {
                return false;
            }
            Metadata metadata = (Metadata) other;
            return Intrinsics.areEqual(this.additionalProp1, metadata.additionalProp1) && Intrinsics.areEqual(this.additionalProp2, metadata.additionalProp2) && Intrinsics.areEqual(this.additionalProp3, metadata.additionalProp3);
        }

        @Nullable
        public final String getAdditionalProp1() {
            return this.additionalProp1;
        }

        @Nullable
        public final String getAdditionalProp2() {
            return this.additionalProp2;
        }

        @Nullable
        public final String getAdditionalProp3() {
            return this.additionalProp3;
        }

        public int hashCode() {
            String str = this.additionalProp1;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.additionalProp2;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.additionalProp3;
            return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Metadata(additionalProp1=" + this.additionalProp1 + ", additionalProp2=" + this.additionalProp2 + ", additionalProp3=" + this.additionalProp3 + ")";
        }

        public Metadata(@Nullable String str, @Nullable String str2, @Nullable String str3) {
            this.additionalProp1 = str;
            this.additionalProp2 = str2;
            this.additionalProp3 = str3;
        }

        public /* synthetic */ Metadata(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3);
        }
    }

    public GetPremierPassHomeBannerResponse() {
        this(null, null, null, null, 15, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GetPremierPassHomeBannerResponse copy$default(GetPremierPassHomeBannerResponse getPremierPassHomeBannerResponse, List list, List list2, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = getPremierPassHomeBannerResponse.datesWithPremierPass;
        }
        if ((i & 2) != 0) {
            list2 = getPremierPassHomeBannerResponse.closestPremierPasses;
        }
        if ((i & 4) != 0) {
            str = getPremierPassHomeBannerResponse.dateType;
        }
        if ((i & 8) != 0) {
            str2 = getPremierPassHomeBannerResponse.momentType;
        }
        return getPremierPassHomeBannerResponse.copy(list, list2, str, str2);
    }

    @Nullable
    public final List<String> component1() {
        return this.datesWithPremierPass;
    }

    @Nullable
    public final List<ClosestPremierPass> component2() {
        return this.closestPremierPasses;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDateType() {
        return this.dateType;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getMomentType() {
        return this.momentType;
    }

    @NotNull
    public final GetPremierPassHomeBannerResponse copy(@Nullable List<String> datesWithPremierPass, @Nullable List<ClosestPremierPass> closestPremierPasses, @Nullable String dateType, @Nullable String momentType) {
        return new GetPremierPassHomeBannerResponse(datesWithPremierPass, closestPremierPasses, dateType, momentType);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GetPremierPassHomeBannerResponse)) {
            return false;
        }
        GetPremierPassHomeBannerResponse getPremierPassHomeBannerResponse = (GetPremierPassHomeBannerResponse) other;
        return Intrinsics.areEqual(this.datesWithPremierPass, getPremierPassHomeBannerResponse.datesWithPremierPass) && Intrinsics.areEqual(this.closestPremierPasses, getPremierPassHomeBannerResponse.closestPremierPasses) && Intrinsics.areEqual(this.dateType, getPremierPassHomeBannerResponse.dateType) && Intrinsics.areEqual(this.momentType, getPremierPassHomeBannerResponse.momentType);
    }

    @Nullable
    public final List<ClosestPremierPass> getClosestPremierPasses() {
        return this.closestPremierPasses;
    }

    @Nullable
    public final String getDateType() {
        return this.dateType;
    }

    @Nullable
    public final List<String> getDatesWithPremierPass() {
        return this.datesWithPremierPass;
    }

    @Nullable
    public final String getMomentType() {
        return this.momentType;
    }

    public int hashCode() {
        List<String> list = this.datesWithPremierPass;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<ClosestPremierPass> list2 = this.closestPremierPasses;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str = this.dateType;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.momentType;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "GetPremierPassHomeBannerResponse(datesWithPremierPass=" + this.datesWithPremierPass + ", closestPremierPasses=" + this.closestPremierPasses + ", dateType=" + this.dateType + ", momentType=" + this.momentType + ")";
    }

    public GetPremierPassHomeBannerResponse(@Nullable List<String> list, @Nullable List<ClosestPremierPass> list2, @Nullable String str, @Nullable String str2) {
        this.datesWithPremierPass = list;
        this.closestPremierPasses = list2;
        this.dateType = str;
        this.momentType = str2;
    }

    public /* synthetic */ GetPremierPassHomeBannerResponse(List list, List list2, String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : list, (i & 2) != 0 ? null : list2, (i & 4) != 0 ? null : str, (i & 8) != 0 ? null : str2);
    }
}
