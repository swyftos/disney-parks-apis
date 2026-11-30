package com.disney.wdpro.recommender.domain.home_banner.premier;

import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.recommender.domain.home_banner.RecommenderPremierPassHomeBannerDisplayData;
import com.disney.wdpro.recommender.services.model.GetPremierPassHomeBannerResponse;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/recommender/domain/home_banner/premier/RecommenderPremierPassHomeBannerServiceToDomainMapper;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/recommender/services/model/GetPremierPassHomeBannerResponse;", "Lcom/disney/wdpro/recommender/domain/home_banner/RecommenderPremierPassHomeBannerDisplayData;", "<init>", "()V", "map", "input", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRecommenderPremierPassHomeBannerServiceToDomainMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecommenderPremierPassHomeBannerServiceToDomainMapper.kt\ncom/disney/wdpro/recommender/domain/home_banner/premier/RecommenderPremierPassHomeBannerServiceToDomainMapper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,31:1\n1563#2:32\n1634#2,2:33\n1636#2:36\n1#3:35\n*S KotlinDebug\n*F\n+ 1 RecommenderPremierPassHomeBannerServiceToDomainMapper.kt\ncom/disney/wdpro/recommender/domain/home_banner/premier/RecommenderPremierPassHomeBannerServiceToDomainMapper\n*L\n19#1:32\n19#1:33,2\n19#1:36\n*E\n"})
public final class RecommenderPremierPassHomeBannerServiceToDomainMapper implements ModelMapper<GetPremierPassHomeBannerResponse, RecommenderPremierPassHomeBannerDisplayData> {
    public static final int $stable = 0;

    @Inject
    public RecommenderPremierPassHomeBannerServiceToDomainMapper() {
    }

    @NotNull
    public RecommenderPremierPassHomeBannerDisplayData map(@NotNull GetPremierPassHomeBannerResponse input) {
        List listEmptyList;
        RecommenderPremierPassHomeBannerDisplayData.DateType dateTypeValueOf;
        RecommenderPremierPassHomeBannerDisplayData.MomentType momentTypeValueOf;
        RecommenderPremierPassHomeBannerDisplayData.ProductContentId productContentIdValueOf;
        RecommenderPremierPassHomeBannerDisplayData.RedemptionStatus redemptionStatusValueOf;
        Intrinsics.checkNotNullParameter(input, "input");
        List datesWithPremierPass = input.getDatesWithPremierPass();
        if (datesWithPremierPass == null) {
            datesWithPremierPass = CollectionsKt.emptyList();
        }
        List closestPremierPasses = input.getClosestPremierPasses();
        if (closestPremierPasses != null) {
            List<GetPremierPassHomeBannerResponse.ClosestPremierPass> list = closestPremierPasses;
            listEmptyList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (GetPremierPassHomeBannerResponse.ClosestPremierPass closestPremierPass : list) {
                String productContentId = closestPremierPass.getProductContentId();
                if (productContentId == null || (productContentIdValueOf = RecommenderPremierPassHomeBannerDisplayData.ProductContentId.valueOf(productContentId)) == null) {
                    productContentIdValueOf = RecommenderPremierPassHomeBannerDisplayData.ProductContentId.UNKNOWN;
                }
                String productId = closestPremierPass.getProductId();
                if (productId == null) {
                    productId = "";
                }
                String redemptionStatus = closestPremierPass.getRedemptionStatus();
                if (redemptionStatus == null || (redemptionStatusValueOf = RecommenderPremierPassHomeBannerDisplayData.RedemptionStatus.valueOf(redemptionStatus)) == null) {
                    redemptionStatusValueOf = RecommenderPremierPassHomeBannerDisplayData.RedemptionStatus.UNKNOWN;
                }
                listEmptyList.add(new RecommenderPremierPassHomeBannerDisplayData.RecommenderClosestPremierPass(productContentIdValueOf, productId, redemptionStatusValueOf));
            }
        } else {
            listEmptyList = CollectionsKt.emptyList();
        }
        String dateType = input.getDateType();
        if (dateType == null || (dateTypeValueOf = RecommenderPremierPassHomeBannerDisplayData.DateType.valueOf(dateType)) == null) {
            dateTypeValueOf = RecommenderPremierPassHomeBannerDisplayData.DateType.UNKNOWN;
        }
        String momentType = input.getMomentType();
        if (momentType == null || (momentTypeValueOf = RecommenderPremierPassHomeBannerDisplayData.MomentType.valueOf(momentType)) == null) {
            momentTypeValueOf = RecommenderPremierPassHomeBannerDisplayData.MomentType.UNKNOWN;
        }
        return new RecommenderPremierPassHomeBannerDisplayData(datesWithPremierPass, listEmptyList, dateTypeValueOf, momentTypeValueOf);
    }
}
