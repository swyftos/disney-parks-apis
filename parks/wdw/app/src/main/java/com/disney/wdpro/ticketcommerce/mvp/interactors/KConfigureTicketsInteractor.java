package com.disney.wdpro.ticketcommerce.mvp.interactors;

import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.models.TicketOrder;
import com.disney.wdpro.commercecheckout.ui.mvp.model.GeneralDynamicDescription;
import com.disney.wdpro.commercecheckout.ui.mvp.model.ImportantDetails;
import com.disney.wdpro.commons.t;
import com.disney.wdpro.midichlorian.annotations.UIEvent;
import com.disney.wdpro.ticketcommerce.mvp.models.DayInformation;
import com.disney.wdpro.ticketcommerce.mvp.models.ImportantDetailsData;
import com.disney.wdpro.ticketcommerce.mvp.models.KProductListingResponse;
import com.disney.wdpro.ticketcommerce.mvp.models.ProductInformation;
import com.disney.wdpro.ticketcommerce.mvp.models.SellableProduct;
import com.disney.wdpro.ticketcommerce.mvp.models.TicketSalesContentData;
import com.disney.wdpro.ticketcommerce.ui.managers.CouchbaseResourceManager;
import com.disney.wdpro.ticketcommerce.ui.model.ConfigureTicketSelection;
import com.disney.wdpro.ticketcommerce.ui.model.PartyMixItem;
import com.disney.wdpro.ticketcommerce.ui.viewitems.ParkItem;
import com.disney.wdpro.ticketsandpasses.TicketsAndPassesConstants;
import com.disney.wdpro.ticketsandpasses.service.model.lexvas.sales.products.SectionContent;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000¶\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0002HIJ\u001e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH&J\u0018\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\fH&J\u0012\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0004H&J\n\u0010\u0010\u001a\u0004\u0018\u00010\u0004H&J#\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0012H&¢\u0006\u0002\u0010\u0016J\u000e\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u0003H&J\b\u0010\u0019\u001a\u00020\u0014H&J\u0018\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001bH&J\u000e\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001f0\u0003H&J\u001a\u0010 \u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0018\u00010\u00032\u0006\u0010\u0013\u001a\u00020\u0014H&J\u0016\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0\u00032\u0006\u0010#\u001a\u00020$H&J\b\u0010%\u001a\u00020&H&J\"\u0010'\u001a\u0004\u0018\u00010(2\u0006\u0010)\u001a\u00020\u00122\u0006\u0010*\u001a\u00020\u00122\u0006\u0010+\u001a\u00020\u0012H&J\u0010\u0010,\u001a\u00020&2\u0006\u0010\u0013\u001a\u00020\u0014H&J0\u0010-\u001a\u0012\u0012\u0004\u0012\u00020/0.j\b\u0012\u0004\u0012\u00020/`02\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\bH&J4\u00101\u001a\b\u0012\u0004\u0012\u00020/0\u00032\f\u00102\u001a\b\u0012\u0004\u0012\u00020/0\u00032\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\bH&J\n\u00103\u001a\u0004\u0018\u00010\u0012H&J\u0016\u00104\u001a\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u000206\u0018\u000105H&J\n\u00107\u001a\u0004\u0018\u00010\u0012H&J\n\u00108\u001a\u0004\u0018\u00010\u0012H&J\u0010\u00109\u001a\u00020\u000e2\u0006\u0010:\u001a\u00020;H&J\b\u0010<\u001a\u00020;H&J\n\u0010=\u001a\u0004\u0018\u00010>H&J\u0014\u0010?\u001a\u0004\u0018\u00010@2\b\u0010A\u001a\u0004\u0018\u00010\u0012H'J\u001e\u0010B\u001a\u0004\u0018\u00010C2\b\u0010D\u001a\u0004\u0018\u00010\u00122\b\u0010E\u001a\u0004\u0018\u00010\u0012H'J\n\u0010F\u001a\u0004\u0018\u00010GH&¨\u0006JÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ticketcommerce/mvp/interactors/KConfigureTicketsInteractor;", "", "getSellableProductsFromResponse", "", "Lcom/disney/wdpro/ticketcommerce/mvp/models/SellableProduct;", "ticketSalesResponse", "Lcom/disney/wdpro/ticketcommerce/mvp/models/KProductListingResponse;", "couchbaseResourceManager", "Lcom/disney/wdpro/ticketcommerce/ui/managers/CouchbaseResourceManager;", "getParksFromResponse", "Lcom/disney/wdpro/ticketcommerce/ui/viewitems/ParkItem;", "currentCalendar", "Ljava/util/Calendar;", "setSellableProduct", "", "sellableProduct", "getSellableProduct", "getProductInstanceId", "", "numberOfDays", "", "facilityId", "(Ljava/lang/Integer;Ljava/lang/String;)Ljava/lang/String;", "getSellableProductInformationList", "Lcom/disney/wdpro/ticketcommerce/mvp/models/ProductInformation;", "getPartyMixerMaxValue", "getItemsPrice", "Ljava/math/BigDecimal;", "price", "value", "getDayInformationList", "Lcom/disney/wdpro/ticketcommerce/mvp/models/DayInformation;", "getLowestPriceMonths", "getImportantDetails", "Lcom/disney/wdpro/commercecheckout/ui/mvp/model/ImportantDetails;", "importantDetailsData", "Lcom/disney/wdpro/ticketcommerce/mvp/models/ImportantDetailsData;", "isResidentOffersEnabled", "", "buildTicketTypeDescription", "Lcom/disney/wdpro/commercecheckout/ui/mvp/model/GeneralDynamicDescription;", "ticketDescription", "linkTitle", "linkDescription", "getIsVariablePricing", "createNonVariablePricedPartyMix", "Ljava/util/ArrayList;", "Lcom/disney/wdpro/ticketcommerce/ui/model/PartyMixItem;", "Lkotlin/collections/ArrayList;", "updateNonVariablePricedPartyMix", "partyMixItems", "get1DayParkDescription", "getMobileContent", "", "Lcom/disney/wdpro/ticketsandpasses/service/model/lexvas/sales/products/SectionContent;", "getCanUseStartDate", "getCanUseEndDate", "setConfigureTicketSelection", "configureTicketSelection", "Lcom/disney/wdpro/ticketcommerce/ui/model/ConfigureTicketSelection;", "getConfigureTicketSelection", "createTicketOrderForUnifiedCheckout", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/models/TicketOrder;", "fetchHeroImage", "Lcom/disney/wdpro/ticketcommerce/mvp/interactors/KConfigureTicketsInteractor$KTicketSalesHeroImageEvent;", "resolution", "fetchData", "Lcom/disney/wdpro/ticketcommerce/mvp/interactors/KConfigureTicketsInteractor$KTicketSalesResponseEvent;", TicketsAndPassesConstants.KEY_AFFILIATION, "productTypeId", "getTicketSalesContentData", "Lcom/disney/wdpro/ticketcommerce/mvp/models/TicketSalesContentData;", "KTicketSalesHeroImageEvent", "KTicketSalesResponseEvent", "ticket-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface KConfigureTicketsInteractor {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/ticketcommerce/mvp/interactors/KConfigureTicketsInteractor$KTicketSalesHeroImageEvent;", "Lcom/disney/wdpro/commons/t;", "", "<init>", "()V", "ticket-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class KTicketSalesHeroImageEvent extends t<String> {
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004R$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/ticketcommerce/mvp/interactors/KConfigureTicketsInteractor$KTicketSalesResponseEvent;", "Lcom/disney/wdpro/commons/t;", "Lcom/disney/wdpro/ticketcommerce/mvp/models/KProductListingResponse;", "<init>", "()V", "", TicketsAndPassesConstants.KEY_PRODUCT_ID, "Ljava/lang/String;", "getProductId", "()Ljava/lang/String;", "setProductId", "(Ljava/lang/String;)V", "ticket-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class KTicketSalesResponseEvent extends t<KProductListingResponse> {

        @Nullable
        private String productId;

        @Nullable
        public final String getProductId() {
            return this.productId;
        }

        public final void setProductId(@Nullable String str) {
            this.productId = str;
        }
    }

    static /* synthetic */ String getProductInstanceId$default(KConfigureTicketsInteractor kConfigureTicketsInteractor, Integer num, String str, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getProductInstanceId");
        }
        if ((i & 2) != 0) {
            str = null;
        }
        return kConfigureTicketsInteractor.getProductInstanceId(num, str);
    }

    @Nullable
    GeneralDynamicDescription buildTicketTypeDescription(@NotNull String ticketDescription, @NotNull String linkTitle, @NotNull String linkDescription);

    @NotNull
    ArrayList<PartyMixItem> createNonVariablePricedPartyMix(int numberOfDays, @NotNull SellableProduct sellableProduct, @NotNull CouchbaseResourceManager couchbaseResourceManager);

    @Nullable
    TicketOrder createTicketOrderForUnifiedCheckout();

    @UIEvent
    @Nullable
    KTicketSalesResponseEvent fetchData(@Nullable String affiliation, @Nullable String productTypeId);

    @UIEvent
    @Nullable
    KTicketSalesHeroImageEvent fetchHeroImage(@Nullable String resolution);

    @Nullable
    String get1DayParkDescription();

    @Nullable
    String getCanUseEndDate();

    @Nullable
    String getCanUseStartDate();

    @NotNull
    ConfigureTicketSelection getConfigureTicketSelection();

    @NotNull
    List<DayInformation> getDayInformationList();

    @NotNull
    List<ImportantDetails> getImportantDetails(@NotNull ImportantDetailsData importantDetailsData);

    boolean getIsVariablePricing(int numberOfDays);

    @NotNull
    BigDecimal getItemsPrice(@NotNull BigDecimal price, @NotNull BigDecimal value);

    @Nullable
    List<String> getLowestPriceMonths(int numberOfDays);

    @Nullable
    Map<String, SectionContent> getMobileContent();

    @NotNull
    List<ParkItem> getParksFromResponse(@Nullable Calendar currentCalendar);

    int getPartyMixerMaxValue();

    @NotNull
    String getProductInstanceId(@Nullable Integer numberOfDays, @Nullable String facilityId);

    @Nullable
    SellableProduct getSellableProduct();

    @NotNull
    List<ProductInformation> getSellableProductInformationList();

    @NotNull
    List<SellableProduct> getSellableProductsFromResponse(@NotNull KProductListingResponse ticketSalesResponse, @NotNull CouchbaseResourceManager couchbaseResourceManager);

    @Nullable
    TicketSalesContentData getTicketSalesContentData();

    boolean isResidentOffersEnabled();

    void setConfigureTicketSelection(@NotNull ConfigureTicketSelection configureTicketSelection);

    void setSellableProduct(@Nullable SellableProduct sellableProduct);

    @NotNull
    List<PartyMixItem> updateNonVariablePricedPartyMix(@NotNull List<? extends PartyMixItem> partyMixItems, int numberOfDays, @NotNull SellableProduct sellableProduct, @NotNull CouchbaseResourceManager couchbaseResourceManager);
}
