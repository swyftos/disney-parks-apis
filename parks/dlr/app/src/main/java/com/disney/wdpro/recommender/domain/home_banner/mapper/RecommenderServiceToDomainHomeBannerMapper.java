package com.disney.wdpro.recommender.domain.home_banner.mapper;

import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.recommender.domain.home_banner.LegacyHomeBannerDisplayData;
import com.disney.wdpro.recommender.domain.home_banner.MultiPassHomeBannerData;
import com.disney.wdpro.recommender.domain.home_banner.RecommenderMultiPassHomeBannerDisplayData;
import com.disney.wdpro.recommender.services.model.GetMultiPassHomeBannerResponse;
import com.disney.wdpro.recommender.services.model.LegacyPassHomeBannerResponse;
import com.disney.wdpro.recommender.services.model.MultiPassHomeBannerResponse;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/recommender/domain/home_banner/mapper/RecommenderServiceToDomainHomeBannerMapper;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/recommender/services/model/GetMultiPassHomeBannerResponse;", "Lcom/disney/wdpro/recommender/domain/home_banner/RecommenderMultiPassHomeBannerDisplayData;", "<init>", "()V", "map", "input", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRecommenderServiceToDomainHomeBannerMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecommenderServiceToDomainHomeBannerMapper.kt\ncom/disney/wdpro/recommender/domain/home_banner/mapper/RecommenderServiceToDomainHomeBannerMapper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 EnumUtil.kt\ncom/disney/wdpro/support/util/EnumUtilKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,32:1\n1#2:33\n4#3:34\n5#3:36\n6#3:38\n4#3:39\n5#3:41\n6#3:43\n4#3:44\n5#3:46\n6#3:48\n4#3:49\n5#3:51\n6#3:53\n1400#4:35\n1401#4:37\n1400#4:40\n1401#4:42\n1400#4:45\n1401#4:47\n1400#4:50\n1401#4:52\n*S KotlinDebug\n*F\n+ 1 RecommenderServiceToDomainHomeBannerMapper.kt\ncom/disney/wdpro/recommender/domain/home_banner/mapper/RecommenderServiceToDomainHomeBannerMapper\n*L\n19#1:34\n19#1:36\n19#1:38\n20#1:39\n20#1:41\n20#1:43\n21#1:44\n21#1:46\n21#1:48\n27#1:49\n27#1:51\n27#1:53\n19#1:35\n19#1:37\n20#1:40\n20#1:42\n21#1:45\n21#1:47\n27#1:50\n27#1:52\n*E\n"})
public final class RecommenderServiceToDomainHomeBannerMapper implements ModelMapper<GetMultiPassHomeBannerResponse, RecommenderMultiPassHomeBannerDisplayData> {
    public static final int $stable = 0;

    @Inject
    public RecommenderServiceToDomainHomeBannerMapper() {
    }

    @NotNull
    public RecommenderMultiPassHomeBannerDisplayData map(@NotNull GetMultiPassHomeBannerResponse input) {
        MultiPassHomeBannerData.MultiPassHomeBannerBookingState multiPassHomeBannerBookingState;
        MultiPassHomeBannerData.MultiPassHomeBannerDateType multiPassHomeBannerDateType;
        MultiPassHomeBannerData.MultiPassHomeBannerRoute multiPassHomeBannerRoute;
        List listEmptyList;
        String state;
        String routeTo;
        Enum r6;
        String dateType;
        Enum r7;
        String bookingState;
        Enum r8;
        Intrinsics.checkNotNullParameter(input, "input");
        MultiPassHomeBannerResponse multiPassBanner = input.getMultiPassBanner();
        LegacyHomeBannerDisplayData.LegacyHomeBannerBookingState legacyHomeBannerBookingState = null;
        enum = null;
        Enum r2 = null;
        legacyHomeBannerBookingState = null;
        if (multiPassBanner == null || (bookingState = multiPassBanner.getBookingState()) == null) {
            multiPassHomeBannerBookingState = null;
        } else {
            Enum[] enumArr = (Enum[]) MultiPassHomeBannerData.MultiPassHomeBannerBookingState.class.getEnumConstants();
            if (enumArr == null) {
                r8 = null;
                break;
            }
            int length = enumArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    r8 = null;
                    break;
                }
                r8 = enumArr[i];
                if (StringsKt.equals(r8.name(), bookingState, true)) {
                    break;
                }
                i++;
            }
            multiPassHomeBannerBookingState = (MultiPassHomeBannerData.MultiPassHomeBannerBookingState) r8;
        }
        MultiPassHomeBannerResponse multiPassBanner2 = input.getMultiPassBanner();
        if (multiPassBanner2 == null || (dateType = multiPassBanner2.getDateType()) == null) {
            multiPassHomeBannerDateType = null;
        } else {
            Enum[] enumArr2 = (Enum[]) MultiPassHomeBannerData.MultiPassHomeBannerDateType.class.getEnumConstants();
            if (enumArr2 == null) {
                r7 = null;
                break;
            }
            int length2 = enumArr2.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length2) {
                    r7 = null;
                    break;
                }
                r7 = enumArr2[i2];
                if (StringsKt.equals(r7.name(), dateType, true)) {
                    break;
                }
                i2++;
            }
            multiPassHomeBannerDateType = (MultiPassHomeBannerData.MultiPassHomeBannerDateType) r7;
        }
        MultiPassHomeBannerResponse multiPassBanner3 = input.getMultiPassBanner();
        if (multiPassBanner3 == null || (routeTo = multiPassBanner3.getRouteTo()) == null) {
            multiPassHomeBannerRoute = null;
        } else {
            Enum[] enumArr3 = (Enum[]) MultiPassHomeBannerData.MultiPassHomeBannerRoute.class.getEnumConstants();
            if (enumArr3 == null) {
                r6 = null;
                break;
            }
            int length3 = enumArr3.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length3) {
                    r6 = null;
                    break;
                }
                r6 = enumArr3[i3];
                if (StringsKt.equals(r6.name(), routeTo, true)) {
                    break;
                }
                i3++;
            }
            multiPassHomeBannerRoute = (MultiPassHomeBannerData.MultiPassHomeBannerRoute) r6;
        }
        MultiPassHomeBannerResponse multiPassBanner4 = input.getMultiPassBanner();
        String productContentId = multiPassBanner4 != null ? multiPassBanner4.getProductContentId() : null;
        MultiPassHomeBannerResponse multiPassBanner5 = input.getMultiPassBanner();
        if (multiPassBanner5 == null || (listEmptyList = multiPassBanner5.getDates()) == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        MultiPassHomeBannerData multiPassHomeBannerData = new MultiPassHomeBannerData(multiPassHomeBannerBookingState, multiPassHomeBannerDateType, multiPassHomeBannerRoute, productContentId, listEmptyList);
        LegacyPassHomeBannerResponse legacyBanner = input.getLegacyBanner();
        String productContentId2 = legacyBanner != null ? legacyBanner.getProductContentId() : null;
        LegacyPassHomeBannerResponse legacyBanner2 = input.getLegacyBanner();
        if (legacyBanner2 != null && (state = legacyBanner2.getState()) != null) {
            Enum[] enumArr4 = (Enum[]) LegacyHomeBannerDisplayData.LegacyHomeBannerBookingState.class.getEnumConstants();
            if (enumArr4 != null) {
                for (Enum r5 : enumArr4) {
                    if (StringsKt.equals(r5.name(), state, true)) {
                        r2 = r5;
                        break;
                    }
                }
            }
            legacyHomeBannerBookingState = (LegacyHomeBannerDisplayData.LegacyHomeBannerBookingState) r2;
        }
        return new RecommenderMultiPassHomeBannerDisplayData(multiPassHomeBannerData, new LegacyHomeBannerDisplayData(productContentId2, legacyHomeBannerBookingState));
    }
}
