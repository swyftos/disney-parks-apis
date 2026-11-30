package com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.analytics;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.payments.ui.one_click.analytics.OrionOneClickAnalyticsPassThrough;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalytics;
import com.disney.wdpro.ma.orion.ui.common.models.OrionGuestModel;
import com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.analytics.maps.OrionGeniePlusPurchaseReviewChangePartyContextMap;
import com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.analytics.maps.OrionGeniePlusPurchaseReviewContinueContextMap;
import com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.analytics.maps.OrionGeniePlusPurchaseReviewScreenLoadContextMap;
import com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.analytics.maps.OrionGeniePlusPurchaseReviewSeeImportantDetailsContextMap;
import com.disney.wdpro.ma.support.analytics.MACallingClass;
import com.disney.wdpro.ma.support.core.extensions.TimeExtensionsKt;
import com.disney.wdpro.ma.support.time.DateTimeFormatterPatterns;
import com.disney.wdpro.opp.dine.data.services.util.MooPath;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u0001B#\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJC\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0002¢\u0006\u0004\b\u0015\u0010\u0016J#\u0010\u0018\u001a\u00020\u00172\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0012\u001a\u00020\u0002¢\u0006\u0004\b\u0018\u0010\u0019J#\u0010\u001a\u001a\u00020\u00172\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0012\u001a\u00020\u0002¢\u0006\u0004\b\u001a\u0010\u0019J#\u0010\u001c\u001a\u00020\u00172\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u001b\u001a\u00020\u0002¢\u0006\u0004\b\u001c\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001dR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/analytics/OrionGeniePlusPurchaseReviewAnalyticsHelper;", "Lcom/disney/wdpro/ma/orion/ui/common/analytics/OrionCommonAnalytics;", "", "callingClass", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Lcom/disney/wdpro/commons/x;", "time", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/analytics/k;Lcom/disney/wdpro/commons/x;)V", "", "isOnboarded", "", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel;", MooPath.PATH_GUESTS, "", "eligiblePartySize", "ineligiblePartySize", "pricePerUnit", "ineligibleReason", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/analytics/OrionOneClickAnalyticsPassThrough;", "trackStateGeniePlusPurchaseReviewScreenLoad", "(ZLjava/util/Set;IILjava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/ma/orion/payments/ui/one_click/analytics/OrionOneClickAnalyticsPassThrough;", "", "trackActionGeniePlusPurchaseReviewChangeParty", "(Ljava/util/Set;Ljava/lang/String;)V", "trackActionGeniePlusPurchaseReviewSeeImportantDetails", "pricePer", "trackActionGeniePlusPurchaseReviewContinue", "Ljava/lang/String;", "Lcom/disney/wdpro/commons/x;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionGeniePlusPurchaseReviewAnalyticsHelper extends OrionCommonAnalytics {
    public static final int $stable = 8;

    @NotNull
    private final String callingClass;

    @NotNull
    private final x time;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public OrionGeniePlusPurchaseReviewAnalyticsHelper(@MACallingClass @NotNull String str, @NotNull k kVar, @NotNull x xVar) {
        super(kVar);
        Intrinsics.checkNotNullParameter(str, "callingClass");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(xVar, "time");
        this.callingClass = str;
        this.time = xVar;
    }

    public final void trackActionGeniePlusPurchaseReviewChangeParty(@NotNull Set<OrionGuestModel> guests, @NotNull String pricePerUnit) {
        Intrinsics.checkNotNullParameter(guests, MooPath.PATH_GUESTS);
        Intrinsics.checkNotNullParameter(pricePerUnit, "pricePerUnit");
        int size = guests.size();
        getAnalyticsHelper().b(OrionGeniePlusPurchaseReviewAnalyticsConstants.ACTION_GP_PURCHASE_CHANGE_PARTY, new OrionGeniePlusPurchaseReviewChangePartyContextMap(TimeExtensionsKt.toLocalDate(this.time), TimeExtensionsKt.toLocalDate(this.time), OrionGeniePlusPurchaseReviewAnalyticsHelperKt.isPrimary(guests), size, pricePerUnit).build());
    }

    public final void trackActionGeniePlusPurchaseReviewContinue(@NotNull Set<OrionGuestModel> guests, @NotNull String pricePer) {
        Intrinsics.checkNotNullParameter(guests, MooPath.PATH_GUESTS);
        Intrinsics.checkNotNullParameter(pricePer, "pricePer");
        String str = TimeExtensionsKt.toLocalDate(this.time).format(DateTimeFormatterPatterns.INSTANCE.getMonthDayYearWithSlashesPattern());
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        getAnalyticsHelper().b(OrionGeniePlusPurchaseReviewAnalyticsConstants.ACTION_GP_PURCHASE_REVIEW_CONTINUE, new OrionGeniePlusPurchaseReviewContinueContextMap(guests, str, pricePer).build());
    }

    public final void trackActionGeniePlusPurchaseReviewSeeImportantDetails(@NotNull Set<OrionGuestModel> guests, @NotNull String pricePerUnit) {
        Intrinsics.checkNotNullParameter(guests, MooPath.PATH_GUESTS);
        Intrinsics.checkNotNullParameter(pricePerUnit, "pricePerUnit");
        int size = guests.size();
        getAnalyticsHelper().b(OrionGeniePlusPurchaseReviewAnalyticsConstants.ACTION_GP_PURCHASE_IMPORTANT_DETAILS, new OrionGeniePlusPurchaseReviewSeeImportantDetailsContextMap(TimeExtensionsKt.toLocalDate(this.time), TimeExtensionsKt.toLocalDate(this.time), OrionGeniePlusPurchaseReviewAnalyticsHelperKt.isPrimary(guests), size, pricePerUnit).build());
    }

    @NotNull
    public final OrionOneClickAnalyticsPassThrough trackStateGeniePlusPurchaseReviewScreenLoad(boolean isOnboarded, @NotNull Set<OrionGuestModel> guests, int eligiblePartySize, int ineligiblePartySize, @NotNull String pricePerUnit, @NotNull String ineligibleReason) {
        Intrinsics.checkNotNullParameter(guests, MooPath.PATH_GUESTS);
        Intrinsics.checkNotNullParameter(pricePerUnit, "pricePerUnit");
        Intrinsics.checkNotNullParameter(ineligibleReason, "ineligibleReason");
        String analyticsOnboardingStatus = getAnalyticsOnboardingStatus(isOnboarded);
        int size = guests.size();
        OrionGeniePlusPurchaseReviewScreenLoadContextMap.AnalyticsContext analyticsContextBuild = new OrionGeniePlusPurchaseReviewScreenLoadContextMap(analyticsOnboardingStatus, TimeExtensionsKt.toLocalDate(this.time), TimeExtensionsKt.toLocalDate(this.time), pricePerUnit, OrionGeniePlusPurchaseReviewAnalyticsHelperKt.isPrimary(guests), size, eligiblePartySize, ineligiblePartySize, ineligibleReason).build();
        getAnalyticsHelper().d(OrionGeniePlusPurchaseReviewAnalyticsConstants.VALUE_GP_PURCHASE_REVIEW_PAGE_NAME, this.callingClass, analyticsContextBuild.getContextMap());
        return analyticsContextBuild.getAnalyticsPassThrough();
    }
}
