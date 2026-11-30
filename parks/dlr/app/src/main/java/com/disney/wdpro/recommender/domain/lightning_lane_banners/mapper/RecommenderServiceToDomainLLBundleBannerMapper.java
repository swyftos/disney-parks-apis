package com.disney.wdpro.recommender.domain.lightning_lane_banners.mapper;

import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.recommender.core.RecommenderConstants;
import com.disney.wdpro.recommender.domain.lightning_lane_banners.RecommenderGetFacilityParkIDFromProductContentIdUseCase;
import com.disney.wdpro.recommender.domain.lightning_lane_banners.RecommenderLLBannerDisplayData;
import com.disney.wdpro.recommender.services.model.ItineraryLightningLaneBannerDisplayResponse;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0016\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\n\u001a\u00020\u0002H\u0016J\u0018\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u00032\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/recommender/domain/lightning_lane_banners/mapper/RecommenderServiceToDomainLLBundleBannerMapper;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/recommender/services/model/ItineraryLightningLaneBannerDisplayResponse;", "", "Lcom/disney/wdpro/recommender/domain/lightning_lane_banners/RecommenderLLBannerDisplayData;", "getFacilityParkIDFromProductContentIdUseCase", "Lcom/disney/wdpro/recommender/domain/lightning_lane_banners/RecommenderGetFacilityParkIDFromProductContentIdUseCase;", "<init>", "(Lcom/disney/wdpro/recommender/domain/lightning_lane_banners/RecommenderGetFacilityParkIDFromProductContentIdUseCase;)V", "map", "input", "getFacilityIdList", "", "facilityId", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRecommenderServiceToDomainLLBundleBannerMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecommenderServiceToDomainLLBundleBannerMapper.kt\ncom/disney/wdpro/recommender/domain/lightning_lane_banners/mapper/RecommenderServiceToDomainLLBundleBannerMapper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,88:1\n1617#2,9:89\n1869#2:98\n1563#2:99\n1634#2,3:100\n1563#2:103\n1634#2,3:104\n1870#2:108\n1626#2:109\n1#3:107\n1#3:110\n*S KotlinDebug\n*F\n+ 1 RecommenderServiceToDomainLLBundleBannerMapper.kt\ncom/disney/wdpro/recommender/domain/lightning_lane_banners/mapper/RecommenderServiceToDomainLLBundleBannerMapper\n*L\n26#1:89,9\n26#1:98\n28#1:99\n28#1:100,3\n43#1:103\n43#1:104,3\n26#1:108\n26#1:109\n26#1:107\n*E\n"})
public final class RecommenderServiceToDomainLLBundleBannerMapper implements ModelMapper<ItineraryLightningLaneBannerDisplayResponse, List<? extends RecommenderLLBannerDisplayData>> {
    public static final int $stable = 0;

    @NotNull
    private final RecommenderGetFacilityParkIDFromProductContentIdUseCase getFacilityParkIDFromProductContentIdUseCase;

    @Inject
    public RecommenderServiceToDomainLLBundleBannerMapper(@NotNull RecommenderGetFacilityParkIDFromProductContentIdUseCase recommenderGetFacilityParkIDFromProductContentIdUseCase) {
        Intrinsics.checkNotNullParameter(recommenderGetFacilityParkIDFromProductContentIdUseCase, "getFacilityParkIDFromProductContentIdUseCase");
        this.getFacilityParkIDFromProductContentIdUseCase = recommenderGetFacilityParkIDFromProductContentIdUseCase;
    }

    private final List<String> getFacilityIdList(String facilityId) {
        if (facilityId != null) {
            List<String> listListOf = CollectionsKt.listOf(new String[]{facilityId + ";entityType=Attraction", facilityId + ";entityType=Entertainment"});
            if (listListOf != null) {
                return listListOf;
            }
        }
        return CollectionsKt.emptyList();
    }

    @NotNull
    public List<RecommenderLLBannerDisplayData> map(@NotNull ItineraryLightningLaneBannerDisplayResponse input) {
        String bannerNotPurchasedDisplayState;
        String eligibilityDateTime;
        RecommenderLLBannerDisplayData recommenderLLBannerDisplayData;
        List listEmptyList;
        RecommenderLLBannerDisplayData.ModifiableProduct modifiableProduct;
        List listEmptyList2;
        ItineraryLightningLaneBannerDisplayResponse.RedeemableExperience redeemableExperience;
        Intrinsics.checkNotNullParameter(input, "input");
        List<ItineraryLightningLaneBannerDisplayResponse.LightningLanePurchasedBannerDisplay> purchasedBanners = input.getPurchasedBanners();
        List list = purchasedBanners;
        LocalDateTime localDateTime = null;
        if (list == null || list.isEmpty()) {
            ItineraryLightningLaneBannerDisplayResponse.LightningLaneNotPurchasedBannerDisplay notPurchasedBanner = input.getNotPurchasedBanner();
            if (notPurchasedBanner != null && (bannerNotPurchasedDisplayState = notPurchasedBanner.getBannerNotPurchasedDisplayState()) != null) {
                DateTimeFormatter dateTimeFormatterOfPattern = DateTimeFormatter.ofPattern(RecommenderConstants.DATE_TIME_SERVER_WITHOUT_TIMEZONE_FORMAT);
                ItineraryLightningLaneBannerDisplayResponse.LightningLaneBannerReminder bannerReminder = notPurchasedBanner.getBannerReminder();
                if (bannerReminder != null && (eligibilityDateTime = bannerReminder.getEligibilityDateTime()) != null) {
                    localDateTime = LocalDateTime.parse(eligibilityDateTime, dateTimeFormatterOfPattern);
                }
                List<RecommenderLLBannerDisplayData> listListOf = CollectionsKt.listOf(new RecommenderLLBannerDisplayData(bannerNotPurchasedDisplayState, null, localDateTime, null, null, 26, null));
                if (listListOf != null) {
                    return listListOf;
                }
            }
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (ItineraryLightningLaneBannerDisplayResponse.LightningLanePurchasedBannerDisplay lightningLanePurchasedBannerDisplay : purchasedBanners) {
            String bannerPurchasedDisplayState = lightningLanePurchasedBannerDisplay.getBannerPurchasedDisplayState();
            if (bannerPurchasedDisplayState != null) {
                List multiPassDetails = lightningLanePurchasedBannerDisplay.getMultiPassDetails();
                if (multiPassDetails != null) {
                    List<ItineraryLightningLaneBannerDisplayResponse.LightningLaneBundleDisplay> list2 = multiPassDetails;
                    listEmptyList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                    for (ItineraryLightningLaneBannerDisplayResponse.LightningLaneBundleDisplay lightningLaneBundleDisplay : list2) {
                        List nextRedeemableExperiences = lightningLaneBundleDisplay.getNextRedeemableExperiences();
                        listEmptyList.add(new RecommenderLLBannerDisplayData.LightningLaneBundleDisplay(lightningLaneBundleDisplay.getBundleStackDisplayState(), this.getFacilityParkIDFromProductContentIdUseCase.invoke(lightningLanePurchasedBannerDisplay.getProductContentId()), lightningLaneBundleDisplay.getGuestIds(), getFacilityIdList((nextRedeemableExperiences == null || (redeemableExperience = (ItineraryLightningLaneBannerDisplayResponse.RedeemableExperience) CollectionsKt.firstOrNull(nextRedeemableExperiences)) == null) ? null : redeemableExperience.getFacilityId())));
                    }
                } else {
                    listEmptyList = CollectionsKt.emptyList();
                }
                List list3 = listEmptyList;
                ItineraryLightningLaneBannerDisplayResponse.LightningLanePurchasedBannerModifiableProduct modifiableProduct2 = lightningLanePurchasedBannerDisplay.getModifiableProduct();
                if (modifiableProduct2 != null) {
                    String productId = modifiableProduct2.getProductId();
                    if (productId == null) {
                        productId = "";
                    }
                    String productContentId = modifiableProduct2.getProductContentId();
                    if (productContentId == null) {
                        productContentId = "";
                    }
                    List parkIds = modifiableProduct2.getParkIds();
                    if (parkIds == null) {
                        parkIds = CollectionsKt.emptyList();
                    }
                    List orders = modifiableProduct2.getOrders();
                    if (orders != null) {
                        List<ItineraryLightningLaneBannerDisplayResponse.OrderItemDetails> list4 = orders;
                        listEmptyList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list4, 10));
                        for (ItineraryLightningLaneBannerDisplayResponse.OrderItemDetails orderItemDetails : list4) {
                            String orderId = orderItemDetails.getOrderId();
                            String str = orderId == null ? "" : orderId;
                            String orderItemId = orderItemDetails.getOrderItemId();
                            String str2 = orderItemId == null ? "" : orderItemId;
                            String productId2 = orderItemDetails.getProductId();
                            String str3 = productId2 == null ? "" : productId2;
                            List parkIds2 = orderItemDetails.getParkIds();
                            if (parkIds2 == null) {
                                parkIds2 = CollectionsKt.emptyList();
                            }
                            List list5 = parkIds2;
                            List eligibleGuestIds = orderItemDetails.getEligibleGuestIds();
                            if (eligibleGuestIds == null) {
                                eligibleGuestIds = CollectionsKt.emptyList();
                            }
                            List list6 = eligibleGuestIds;
                            List modifiableGuestIds = orderItemDetails.getModifiableGuestIds();
                            if (modifiableGuestIds == null) {
                                modifiableGuestIds = CollectionsKt.emptyList();
                            }
                            listEmptyList2.add(new RecommenderLLBannerDisplayData.OrderItemDetails(str, str3, str2, list5, list6, modifiableGuestIds, Intrinsics.areEqual(orderItemDetails.getModifiable(), Boolean.TRUE)));
                        }
                    } else {
                        listEmptyList2 = CollectionsKt.emptyList();
                    }
                    modifiableProduct = new RecommenderLLBannerDisplayData.ModifiableProduct(productId, productContentId, parkIds, listEmptyList2);
                } else {
                    modifiableProduct = null;
                }
                recommenderLLBannerDisplayData = new RecommenderLLBannerDisplayData(bannerPurchasedDisplayState, lightningLanePurchasedBannerDisplay.getProductContentId(), null, list3, modifiableProduct, 4, null);
            } else {
                recommenderLLBannerDisplayData = null;
            }
            if (recommenderLLBannerDisplayData != null) {
                arrayList.add(recommenderLLBannerDisplayData);
            }
        }
        return arrayList;
    }
}
