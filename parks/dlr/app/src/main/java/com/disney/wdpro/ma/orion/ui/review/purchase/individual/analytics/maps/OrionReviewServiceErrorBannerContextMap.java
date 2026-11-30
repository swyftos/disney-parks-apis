package com.disney.wdpro.ma.orion.ui.review.purchase.individual.analytics.maps;

import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalyticsConstants;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFacilityInfo;
import com.disney.wdpro.ma.orion.ui.review.purchase.individual.analytics.maps.OrionReviewServiceErrorBannerContextMap;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsProductString;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010$\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0016J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003JE\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u00072\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000e¨\u0006#"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/analytics/maps/OrionReviewServiceErrorBannerContextMap;", "", "productId", "", "orionFacilityInfo", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "isOnboarded", "", "attractionName", "alertTitle", "alertMessage", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getProductId", "()Ljava/lang/String;", "getOrionFacilityInfo", "()Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "()Z", "getAttractionName", "getAlertTitle", "getAlertMessage", "build", "", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionReviewServiceErrorBannerContextMap {
    public static final int $stable = 0;

    @NotNull
    private final String alertMessage;

    @NotNull
    private final String alertTitle;

    @NotNull
    private final String attractionName;
    private final boolean isOnboarded;

    @NotNull
    private final OrionFacilityInfo orionFacilityInfo;

    @NotNull
    private final String productId;

    public OrionReviewServiceErrorBannerContextMap(@NotNull String str, @NotNull OrionFacilityInfo orionFacilityInfo, boolean z, @NotNull String str2, @NotNull String str3, @NotNull String str4) {
        Intrinsics.checkNotNullParameter(str, "productId");
        Intrinsics.checkNotNullParameter(orionFacilityInfo, "orionFacilityInfo");
        Intrinsics.checkNotNullParameter(str2, "attractionName");
        Intrinsics.checkNotNullParameter(str3, "alertTitle");
        Intrinsics.checkNotNullParameter(str4, "alertMessage");
        this.productId = str;
        this.orionFacilityInfo = orionFacilityInfo;
        this.isOnboarded = z;
        this.attractionName = str2;
        this.alertTitle = str3;
        this.alertMessage = str4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit build$lambda$0(OrionReviewServiceErrorBannerContextMap orionReviewServiceErrorBannerContextMap, MAAnalyticsProductString.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "$this$createProductString");
        builder.addConversionVar("eVar36=:" + orionReviewServiceErrorBannerContextMap.orionFacilityInfo.getType());
        return Unit.INSTANCE;
    }

    public static /* synthetic */ OrionReviewServiceErrorBannerContextMap copy$default(OrionReviewServiceErrorBannerContextMap orionReviewServiceErrorBannerContextMap, String str, OrionFacilityInfo orionFacilityInfo, boolean z, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = orionReviewServiceErrorBannerContextMap.productId;
        }
        if ((i & 2) != 0) {
            orionFacilityInfo = orionReviewServiceErrorBannerContextMap.orionFacilityInfo;
        }
        if ((i & 4) != 0) {
            z = orionReviewServiceErrorBannerContextMap.isOnboarded;
        }
        if ((i & 8) != 0) {
            str2 = orionReviewServiceErrorBannerContextMap.attractionName;
        }
        if ((i & 16) != 0) {
            str3 = orionReviewServiceErrorBannerContextMap.alertTitle;
        }
        if ((i & 32) != 0) {
            str4 = orionReviewServiceErrorBannerContextMap.alertMessage;
        }
        String str5 = str3;
        String str6 = str4;
        return orionReviewServiceErrorBannerContextMap.copy(str, orionFacilityInfo, z, str2, str5, str6);
    }

    @NotNull
    public final Map<String, String> build() {
        return MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("link.category", OrionCommonAnalyticsConstants.VALUE_ORION_LINK_CATEGORY), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_PAGE_DETAIL_NAME, this.attractionName), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_ONE_SOURCE_ID, this.orionFacilityInfo.getId()), TuplesKt.to("alert.title", this.alertTitle), TuplesKt.to("alert.message", this.alertMessage), TuplesKt.to("&&products", MAAnalyticsProductString.Companion.createProductString$default(MAAnalyticsProductString.Companion, "EA", this.productId, 0, (String) null, new Function1() { // from class: c20.j
            public final Object invoke(Object obj) {
                return OrionReviewServiceErrorBannerContextMap.build$lambda$0(this.a, (MAAnalyticsProductString.Builder) obj);
            }
        }, 8, (Object) null).toString()), TuplesKt.to("flow.name", "Genie_Expedited_Access")});
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final OrionFacilityInfo getOrionFacilityInfo() {
        return this.orionFacilityInfo;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsOnboarded() {
        return this.isOnboarded;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAttractionName() {
        return this.attractionName;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getAlertTitle() {
        return this.alertTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getAlertMessage() {
        return this.alertMessage;
    }

    @NotNull
    public final OrionReviewServiceErrorBannerContextMap copy(@NotNull String productId, @NotNull OrionFacilityInfo orionFacilityInfo, boolean isOnboarded, @NotNull String attractionName, @NotNull String alertTitle, @NotNull String alertMessage) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(orionFacilityInfo, "orionFacilityInfo");
        Intrinsics.checkNotNullParameter(attractionName, "attractionName");
        Intrinsics.checkNotNullParameter(alertTitle, "alertTitle");
        Intrinsics.checkNotNullParameter(alertMessage, "alertMessage");
        return new OrionReviewServiceErrorBannerContextMap(productId, orionFacilityInfo, isOnboarded, attractionName, alertTitle, alertMessage);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionReviewServiceErrorBannerContextMap)) {
            return false;
        }
        OrionReviewServiceErrorBannerContextMap orionReviewServiceErrorBannerContextMap = (OrionReviewServiceErrorBannerContextMap) other;
        return Intrinsics.areEqual(this.productId, orionReviewServiceErrorBannerContextMap.productId) && Intrinsics.areEqual(this.orionFacilityInfo, orionReviewServiceErrorBannerContextMap.orionFacilityInfo) && this.isOnboarded == orionReviewServiceErrorBannerContextMap.isOnboarded && Intrinsics.areEqual(this.attractionName, orionReviewServiceErrorBannerContextMap.attractionName) && Intrinsics.areEqual(this.alertTitle, orionReviewServiceErrorBannerContextMap.alertTitle) && Intrinsics.areEqual(this.alertMessage, orionReviewServiceErrorBannerContextMap.alertMessage);
    }

    @NotNull
    public final String getAlertMessage() {
        return this.alertMessage;
    }

    @NotNull
    public final String getAlertTitle() {
        return this.alertTitle;
    }

    @NotNull
    public final String getAttractionName() {
        return this.attractionName;
    }

    @NotNull
    public final OrionFacilityInfo getOrionFacilityInfo() {
        return this.orionFacilityInfo;
    }

    @NotNull
    public final String getProductId() {
        return this.productId;
    }

    public int hashCode() {
        return (((((((((this.productId.hashCode() * 31) + this.orionFacilityInfo.hashCode()) * 31) + Boolean.hashCode(this.isOnboarded)) * 31) + this.attractionName.hashCode()) * 31) + this.alertTitle.hashCode()) * 31) + this.alertMessage.hashCode();
    }

    public final boolean isOnboarded() {
        return this.isOnboarded;
    }

    @NotNull
    public String toString() {
        return "OrionReviewServiceErrorBannerContextMap(productId=" + this.productId + ", orionFacilityInfo=" + this.orionFacilityInfo + ", isOnboarded=" + this.isOnboarded + ", attractionName=" + this.attractionName + ", alertTitle=" + this.alertTitle + ", alertMessage=" + this.alertMessage + ")";
    }
}
