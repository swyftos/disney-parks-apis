package com.disney.wdpro.recommender.domain.premier_pass_banner.mapper;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.recommender.core.RecommenderConstants;
import com.disney.wdpro.recommender.domain.premier_pass_banner.RecommenderPremierPassBannerDisplayData;
import com.disney.wdpro.recommender.services.model.PremierPassBannerResponse;
import com.disney.wdpro.recommender.services.model.StringUtils;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u00002\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\f\u0010\rJ#\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u00022\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/recommender/domain/premier_pass_banner/mapper/RecommenderServiceToDomainLLPremierPassBannerMapper;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "", "Lcom/disney/wdpro/recommender/services/model/PremierPassBannerResponse;", "Lcom/disney/wdpro/recommender/domain/premier_pass_banner/RecommenderPremierPassBannerDisplayData;", "Lcom/disney/wdpro/commons/x;", "time", "<init>", "(Lcom/disney/wdpro/commons/x;)V", "", "startDateTime", "", "isDayOf", "(Ljava/lang/String;)Z", "input", "map", "(Ljava/util/List;)Ljava/util/List;", "Lcom/disney/wdpro/commons/x;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRecommenderServiceToDomainLLPremierPassBannerMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecommenderServiceToDomainLLPremierPassBannerMapper.kt\ncom/disney/wdpro/recommender/domain/premier_pass_banner/mapper/RecommenderServiceToDomainLLPremierPassBannerMapper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,113:1\n1563#2:114\n1634#2,2:115\n1563#2:117\n1634#2,2:118\n1563#2:120\n1634#2,3:121\n1563#2:124\n1634#2,3:125\n1636#2:128\n1563#2:129\n1634#2,3:130\n1636#2:133\n1#3:134\n*S KotlinDebug\n*F\n+ 1 RecommenderServiceToDomainLLPremierPassBannerMapper.kt\ncom/disney/wdpro/recommender/domain/premier_pass_banner/mapper/RecommenderServiceToDomainLLPremierPassBannerMapper\n*L\n25#1:114\n25#1:115,2\n34#1:117\n34#1:118,2\n37#1:120\n37#1:121,3\n46#1:124\n46#1:125,3\n34#1:128\n74#1:129\n74#1:130,3\n25#1:133\n*E\n"})
public final class RecommenderServiceToDomainLLPremierPassBannerMapper implements ModelMapper<List<? extends PremierPassBannerResponse>, List<? extends RecommenderPremierPassBannerDisplayData>> {
    public static final int $stable = 8;

    @NotNull
    private final x time;

    @Inject
    public RecommenderServiceToDomainLLPremierPassBannerMapper(@NotNull x xVar) {
        Intrinsics.checkNotNullParameter(xVar, "time");
        this.time = xVar;
    }

    private final boolean isDayOf(String startDateTime) {
        Date date;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(RecommenderConstants.DATE_TIME_SERVER_WITHOUT_TIMEZONE_FORMAT, this.time.r());
        simpleDateFormat.setTimeZone(this.time.F());
        if (startDateTime == null || (date = simpleDateFormat.parse(startDateTime)) == null) {
            date = new Date();
        }
        return this.time.L(date.getTime());
    }

    @NotNull
    public List<RecommenderPremierPassBannerDisplayData> map(@NotNull List<PremierPassBannerResponse> input) {
        Iterator it;
        PremierPassBannerResponse premierPassBannerResponse;
        List listEmptyList;
        RecommenderPremierPassBannerDisplayData.RecommenderPremierPassBannerModifiableProduct recommenderPremierPassBannerModifiableProduct;
        PremierPassBannerResponse.Park park;
        String id;
        String productId;
        String productContentId;
        List listEmptyList2;
        Iterator it2;
        List listEmptyList3;
        PremierPassBannerResponse premierPassBannerResponse2;
        Iterator it3;
        List listEmptyList4;
        RecommenderPremierPassBannerDisplayData.RecommenderPremierPassBannerOrderDetails recommenderPremierPassBannerOrderDetails;
        Intrinsics.checkNotNullParameter(input, "input");
        List<PremierPassBannerResponse> list = input;
        int i = 10;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it4 = list.iterator();
        while (it4.hasNext()) {
            PremierPassBannerResponse premierPassBannerResponse3 = (PremierPassBannerResponse) it4.next();
            String id2 = premierPassBannerResponse3.getId();
            String str = id2 == null ? "" : id2;
            String status = premierPassBannerResponse3.getStatus();
            if (status == null) {
                status = "";
            }
            RecommenderPremierPassBannerDisplayData.PremierPassStatus premierPassStatusValueOf = RecommenderPremierPassBannerDisplayData.PremierPassStatus.valueOf(status);
            String startDateTime = premierPassBannerResponse3.getStartDateTime();
            List partyGuestIds = premierPassBannerResponse3.getPartyGuestIds();
            if (partyGuestIds == null) {
                partyGuestIds = CollectionsKt.emptyList();
            }
            List list2 = partyGuestIds;
            List parks = premierPassBannerResponse3.getParks();
            if (parks != null) {
                List list3 = parks;
                listEmptyList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, i));
                Iterator it5 = list3.iterator();
                while (it5.hasNext()) {
                    PremierPassBannerResponse.Park park2 = (PremierPassBannerResponse.Park) it5.next();
                    String id3 = park2.getId();
                    if (id3 == null) {
                        id3 = "";
                    }
                    List experiences = park2.getExperiences();
                    if (experiences != null) {
                        List<PremierPassBannerResponse.Experience> list4 = experiences;
                        listEmptyList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list4, i));
                        for (PremierPassBannerResponse.Experience experience : list4) {
                            String id4 = experience.getId();
                            String str2 = id4 == null ? "" : id4;
                            String state = experience.getState();
                            if (state == null) {
                                state = "";
                            }
                            listEmptyList3.add(new RecommenderPremierPassBannerDisplayData.RecommenderPremierPassBannerExperience(str2, state));
                            it4 = it4;
                        }
                        it2 = it4;
                    } else {
                        it2 = it4;
                        listEmptyList3 = CollectionsKt.emptyList();
                    }
                    List entitlements = park2.getEntitlements();
                    if (entitlements != null) {
                        List list5 = entitlements;
                        listEmptyList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list5, 10));
                        Iterator it6 = list5.iterator();
                        while (it6.hasNext()) {
                            PremierPassBannerResponse.Entitlement entitlement = (PremierPassBannerResponse.Entitlement) it6.next();
                            PremierPassBannerResponse.OrderDetails orderDetails = entitlement.getOrderDetails();
                            if (orderDetails != null) {
                                String orderId = orderDetails.getOrderId();
                                String str3 = orderId == null ? "" : orderId;
                                String orderItemId = orderDetails.getOrderItemId();
                                recommenderPremierPassBannerOrderDetails = new RecommenderPremierPassBannerDisplayData.RecommenderPremierPassBannerOrderDetails(str3, orderItemId == null ? "" : orderItemId, Boolean.valueOf(Intrinsics.areEqual(orderDetails.getCanModify(), Boolean.TRUE)));
                            } else {
                                recommenderPremierPassBannerOrderDetails = null;
                            }
                            String id5 = entitlement.getId();
                            if (id5 == null) {
                                id5 = "";
                            }
                            String ownerGuestId = entitlement.getOwnerGuestId();
                            if (ownerGuestId == null) {
                                ownerGuestId = "";
                            }
                            listEmptyList4.add(new RecommenderPremierPassBannerDisplayData.RecommenderPremierPassBannerEntitlement(id5, ownerGuestId, Intrinsics.areEqual(entitlement.isRedeemed(), Boolean.TRUE), recommenderPremierPassBannerOrderDetails));
                            it5 = it5;
                            it6 = it6;
                            premierPassBannerResponse3 = premierPassBannerResponse3;
                        }
                        premierPassBannerResponse2 = premierPassBannerResponse3;
                        it3 = it5;
                    } else {
                        premierPassBannerResponse2 = premierPassBannerResponse3;
                        it3 = it5;
                        listEmptyList4 = CollectionsKt.emptyList();
                    }
                    listEmptyList.add(new RecommenderPremierPassBannerDisplayData.RecommenderPremierPassBannerPark(StringUtils.ensureFacilityIdFormatThemePark(id3), listEmptyList4, listEmptyList3));
                    it5 = it3;
                    it4 = it2;
                    premierPassBannerResponse3 = premierPassBannerResponse2;
                    i = 10;
                }
                it = it4;
                premierPassBannerResponse = premierPassBannerResponse3;
            } else {
                it = it4;
                premierPassBannerResponse = premierPassBannerResponse3;
                listEmptyList = CollectionsKt.emptyList();
            }
            List list6 = listEmptyList;
            PremierPassBannerResponse.ModifiableProduct modifiableProduct = premierPassBannerResponse.getModifiableProduct();
            if (modifiableProduct != null) {
                String productId2 = modifiableProduct.getProductId();
                if (productId2 == null) {
                    productId2 = "";
                }
                String productContentId2 = modifiableProduct.getProductContentId();
                if (productContentId2 == null) {
                    productContentId2 = "";
                }
                List parkId = modifiableProduct.getParkId();
                if (parkId == null) {
                    parkId = CollectionsKt.emptyList();
                }
                List modifiableOrders = modifiableProduct.getModifiableOrders();
                if (modifiableOrders != null) {
                    List<PremierPassBannerResponse.ModifiableOrder> list7 = modifiableOrders;
                    listEmptyList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list7, 10));
                    for (PremierPassBannerResponse.ModifiableOrder modifiableOrder : list7) {
                        String orderId2 = modifiableOrder.getOrderId();
                        if (orderId2 == null) {
                            orderId2 = "";
                        }
                        String orderItemId2 = modifiableOrder.getOrderItemId();
                        String str4 = orderItemId2 == null ? "" : orderItemId2;
                        List modifiableGuestIds = modifiableOrder.getModifiableGuestIds();
                        if (modifiableGuestIds == null) {
                            modifiableGuestIds = CollectionsKt.emptyList();
                        }
                        listEmptyList2.add(new RecommenderPremierPassBannerDisplayData.RecommenderPremierPassBannerModifiableOrder(orderId2, str4, modifiableGuestIds));
                    }
                } else {
                    listEmptyList2 = CollectionsKt.emptyList();
                }
                recommenderPremierPassBannerModifiableProduct = new RecommenderPremierPassBannerDisplayData.RecommenderPremierPassBannerModifiableProduct(productId2, productContentId2, parkId, listEmptyList2);
            } else {
                recommenderPremierPassBannerModifiableProduct = null;
            }
            boolean zIsDayOf = isDayOf(premierPassBannerResponse.getStartDateTime());
            PremierPassBannerResponse.PremierPassProductInformation product = premierPassBannerResponse.getProduct();
            String str5 = (product == null || (productContentId = product.getProductContentId()) == null) ? "" : productContentId;
            String str6 = (product == null || (productId = product.getProductId()) == null) ? "" : productId;
            List parks2 = premierPassBannerResponse.getParks();
            arrayList.add(new RecommenderPremierPassBannerDisplayData(str, premierPassStatusValueOf, str6, str5, startDateTime, list2, list6, recommenderPremierPassBannerModifiableProduct, zIsDayOf, (parks2 == null || (park = (PremierPassBannerResponse.Park) CollectionsKt.firstOrNull(parks2)) == null || (id = park.getId()) == null) ? "" : id));
            i = 10;
            it4 = it;
        }
        return arrayList;
    }
}
