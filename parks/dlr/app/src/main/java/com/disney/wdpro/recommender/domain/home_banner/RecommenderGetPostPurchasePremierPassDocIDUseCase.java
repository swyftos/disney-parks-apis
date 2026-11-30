package com.disney.wdpro.recommender.domain.home_banner;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.support.core.configuration.MAParkAppConfiguration;
import com.disney.wdpro.recommender.services.model.DateTimeUtils;
import com.disney.wdpro.recommender.services.utils.IDateTimeUtils;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001c\u0010\u0011\u001a\u0004\u0018\u00010\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0086\u0002¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0014R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/recommender/domain/home_banner/RecommenderGetPostPurchasePremierPassDocIDUseCase;", "", "Lcom/disney/wdpro/recommender/core/utils/DateTimeUtils;", "dateTimeUtils", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/ma/support/core/configuration/MAParkAppConfiguration;", "parkAppConfiguration", "<init>", "(Lcom/disney/wdpro/recommender/core/utils/DateTimeUtils;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/ma/support/core/configuration/MAParkAppConfiguration;)V", "", "date", "", "isToday", "(Ljava/lang/String;)Z", "Lcom/disney/wdpro/recommender/domain/home_banner/RecommenderPremierPassHomeBannerDisplayData;", "premierPassHomeBannerResponse", "invoke", "(Lcom/disney/wdpro/recommender/domain/home_banner/RecommenderPremierPassHomeBannerDisplayData;)Ljava/lang/String;", "Lcom/disney/wdpro/recommender/core/utils/DateTimeUtils;", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/ma/support/core/configuration/MAParkAppConfiguration;", "Companion", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RecommenderGetPostPurchasePremierPassDocIDUseCase {

    @NotNull
    private static final String PREMIER_DAY_OFF_ALL_REDEEMED = "premier-preferences_premier-all-redeemed";

    @NotNull
    private static final String PREMIER_DAY_OF_MULTIPLE_PRODUCTS = "premier-preferences_premier-day-of-multiple-product";

    @NotNull
    private static final String PREMIER_DAY_OF_ONE_PRODUCT = "premier-preferences_premier-day-of-one-product";

    @NotNull
    private static final String PREMIER_DAY_OF_PLUS_FUTURE_PRODUCTS = "premier-preferences_premier-day-of-multiple-day";

    @NotNull
    private static final String PREMIER_DAY_OF_TWO_PRODUCTS = "premier-preferences_premier-day-of-two-product";

    @NotNull
    private static final String PREMIER_MULTIPLE_DAYS_ONE_PRODUCT = "premier-preferences_premier-multiple-day-one-product";

    @NotNull
    private static final String PREMIER_ONE_DAY_ONE_PRODUCTS = "premier-preferences_premier-one-day-one-product";

    @NotNull
    private static final String PREMIER_ONE_DAY_TWO_PRODUCTS = "premier-preferences_premier-one-day-two-product";

    @NotNull
    private final DateTimeUtils dateTimeUtils;

    @NotNull
    private final MAParkAppConfiguration parkAppConfiguration;

    @NotNull
    private final x time;
    public static final int $stable = 8;

    @Inject
    public RecommenderGetPostPurchasePremierPassDocIDUseCase(@NotNull DateTimeUtils dateTimeUtils, @NotNull x xVar, @NotNull MAParkAppConfiguration mAParkAppConfiguration) {
        Intrinsics.checkNotNullParameter(dateTimeUtils, "dateTimeUtils");
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(mAParkAppConfiguration, "parkAppConfiguration");
        this.dateTimeUtils = dateTimeUtils;
        this.time = xVar;
        this.parkAppConfiguration = mAParkAppConfiguration;
    }

    private final boolean isToday(String date) {
        return this.time.L(IDateTimeUtils.parseServerDate$default(this.dateTimeUtils, date, (String) null, 2, (Object) null).getTime());
    }

    @Nullable
    public final String invoke(@Nullable RecommenderPremierPassHomeBannerDisplayData premierPassHomeBannerResponse) {
        if (premierPassHomeBannerResponse == null) {
            return null;
        }
        int size = premierPassHomeBannerResponse.getClosestPremierPasses().size();
        int size2 = premierPassHomeBannerResponse.getDatesWithPremierPass().size();
        RecommenderPremierPassHomeBannerDisplayData.DateType dateType = premierPassHomeBannerResponse.getDateType();
        RecommenderPremierPassHomeBannerDisplayData.MomentType momentType = premierPassHomeBannerResponse.getMomentType();
        RecommenderPremierPassHomeBannerDisplayData.RecommenderClosestPremierPass recommenderClosestPremierPass = (RecommenderPremierPassHomeBannerDisplayData.RecommenderClosestPremierPass) CollectionsKt.firstOrNull(premierPassHomeBannerResponse.getClosestPremierPasses());
        RecommenderPremierPassHomeBannerDisplayData.RedemptionStatus redemptionStatus = recommenderClosestPremierPass != null ? recommenderClosestPremierPass.getRedemptionStatus() : null;
        Pair pair = new Pair(Boolean.valueOf(momentType == RecommenderPremierPassHomeBannerDisplayData.MomentType.DAY_OF), Boolean.valueOf(momentType == RecommenderPremierPassHomeBannerDisplayData.MomentType.PRE_ARRIVAL || dateType == RecommenderPremierPassHomeBannerDisplayData.DateType.MULTI_DAY));
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(pair, new Pair(bool, bool))) {
            if (this.parkAppConfiguration.isDLR()) {
                return PREMIER_DAY_OF_PLUS_FUTURE_PRODUCTS;
            }
            return size == 1 ? PREMIER_DAY_OF_TWO_PRODUCTS : PREMIER_DAY_OF_MULTIPLE_PRODUCTS;
        }
        Boolean bool2 = Boolean.FALSE;
        if (Intrinsics.areEqual(pair, new Pair(bool, bool2))) {
            if (this.parkAppConfiguration.isDLR() && redemptionStatus == RecommenderPremierPassHomeBannerDisplayData.RedemptionStatus.COMPLETELY_REDEEMED) {
                return PREMIER_DAY_OFF_ALL_REDEEMED;
            }
            return size == 1 ? PREMIER_DAY_OF_ONE_PRODUCT : PREMIER_DAY_OF_MULTIPLE_PRODUCTS;
        }
        if (Intrinsics.areEqual(pair, new Pair(bool2, bool2)) || !Intrinsics.areEqual(pair, new Pair(bool2, bool))) {
            return null;
        }
        if (size == 1) {
            return size2 > 1 ? PREMIER_MULTIPLE_DAYS_ONE_PRODUCT : PREMIER_ONE_DAY_ONE_PRODUCTS;
        }
        if (size != 2) {
            return null;
        }
        return PREMIER_ONE_DAY_TWO_PRODUCTS;
    }
}
