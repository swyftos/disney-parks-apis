package com.disney.wdpro.ticketcommerce.mvp.utils;

import com.disney.wdpro.ticketcommerce.analytics.AnalyticsContextData;
import com.disney.wdpro.ticketcommerce.mvp.models.KProductCard;
import com.disney.wdpro.ticketcommerce.mvp.models.KProductListingResponse;
import com.disney.wdpro.ticketcommerce.mvp.models.KThemeParkData;
import com.disney.wdpro.ticketcommerce.mvp.models.KTicketModel;
import com.disney.wdpro.ticketcommerce.mvp.models.MobilePolicy;
import com.disney.wdpro.ticketcommerce.util.MobilePolicyUtil;
import com.disney.wdpro.ticketsandpasses.TicketsAndPassesConstants;
import com.disney.wdpro.ticketsandpasses.service.model.evas.Feature;
import com.disney.wdpro.ticketsandpasses.service.model.lexvas.sales.products.KListOfSellableTicketsResponse;
import com.disney.wdpro.ticketsandpasses.service.model.lexvas.sales.products.MobileDescription;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ticketcommerce/mvp/utils/KModelFactory;", "", "<init>", "()V", "buildProductListingResponse", "Lcom/disney/wdpro/ticketcommerce/mvp/models/KProductListingResponse;", "rawResponse", "Lcom/disney/wdpro/ticketsandpasses/service/model/lexvas/sales/products/KListOfSellableTicketsResponse;", TicketsAndPassesConstants.KEY_AFFILIATION, "", "ticket-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nKModelFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KModelFactory.kt\ncom/disney/wdpro/ticketcommerce/mvp/utils/KModelFactory\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,52:1\n1617#2,9:53\n1869#2:62\n1870#2:64\n1626#2:65\n1#3:63\n*S KotlinDebug\n*F\n+ 1 KModelFactory.kt\ncom/disney/wdpro/ticketcommerce/mvp/utils/KModelFactory\n*L\n33#1:53,9\n33#1:62\n33#1:64\n33#1:65\n33#1:63\n*E\n"})
public final class KModelFactory {
    @Inject
    public KModelFactory() {
    }

    @NotNull
    public final KProductListingResponse buildProductListingResponse(@NotNull KListOfSellableTicketsResponse rawResponse, @Nullable String affiliation) throws Exception {
        Set setEntrySet;
        Intrinsics.checkNotNullParameter(rawResponse, "rawResponse");
        KTicketModel kTicketModelBuildTicketsModel = new KProductListingFactory().buildTicketsModel(rawResponse);
        Map<String, ? extends Map<String, ? extends List<? extends MobileDescription>>> mobileDescriptions = rawResponse.getMobileDescriptions();
        ArrayList arrayList = null;
        Map<String, KProductCard> productsCardList = kTicketModelBuildTicketsModel != null ? kTicketModelBuildTicketsModel.getProductsCardList() : null;
        boolean contentMissing = kTicketModelBuildTicketsModel != null ? kTicketModelBuildTicketsModel.getContentMissing() : false;
        Map<String, MobilePolicy> mapBuildMobilePolicies = MobilePolicyUtil.buildMobilePolicies(rawResponse.getMobilePolicies());
        List<KThemeParkData> listBuildThemeParkData = KThemeParkData.INSTANCE.buildThemeParkData(rawResponse.getThemeParks());
        Map<String, ? extends Feature> features = rawResponse.getFeatures();
        Map products = rawResponse.getProducts();
        if (products != null && (setEntrySet = products.entrySet()) != null) {
            arrayList = new ArrayList();
            Iterator it = setEntrySet.iterator();
            while (it.hasNext()) {
                String analyticsTicketTypeLabelForProductAddOn = AnalyticsContextData.getAnalyticsTicketTypeLabelForProductAddOn((String) ((Map.Entry) it.next()).getKey());
                if (analyticsTicketTypeLabelForProductAddOn != null) {
                    arrayList.add(analyticsTicketTypeLabelForProductAddOn);
                }
            }
        }
        return KProductListingResponse.INSTANCE.newBuilder().withTicketDays(rawResponse.getTicketDays()).withTicketCards(productsCardList).withContentMissing(contentMissing).withMobileDescriptions(mobileDescriptions).withMobilePolicyMap(mapBuildMobilePolicies).withThemeParkData(listBuildThemeParkData).withFeatures(features).withAffiliation(affiliation).withMobileContent(rawResponse.getMobileContent()).withCanUseDates(rawResponse.getCanUseStartDateTime(), rawResponse.getCanUseEndDateTime()).withProductList(arrayList).build();
    }
}
