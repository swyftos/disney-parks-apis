package com.disney.wdpro.ticketcommerce.mvp.interactors;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridConfiguration;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.models.TicketOrder;
import com.disney.wdpro.commercecheckout.ui.mvp.model.GeneralDynamicDescription;
import com.disney.wdpro.commercecheckout.ui.mvp.model.ImportantDetails;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.ticketcommerce.TicketCommerceConfiguration;
import com.disney.wdpro.ticketcommerce.mvp.models.DayInformation;
import com.disney.wdpro.ticketcommerce.mvp.models.ImportantDetailsData;
import com.disney.wdpro.ticketcommerce.mvp.models.ProductInformation;
import com.disney.wdpro.ticketcommerce.mvp.models.SellableProduct;
import com.disney.wdpro.ticketcommerce.mvp.models.TicketSalesContentData;
import com.disney.wdpro.ticketcommerce.ui.model.ConfigureTicketSelection;
import com.disney.wdpro.ticketsandpasses.service.api.lexvas.LexvasApiClient;
import com.disney.wdpro.ticketsandpasses.service.api.scriptlet.TicketSalesScriptletApiClient;
import com.google.common.collect.q1;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.inject.Inject;
import jm0.i;

/* JADX INFO: loaded from: classes28.dex */
public class ConfigureTicketsInteractorImpl extends CheckoutBodyInteractorImpl implements ConfigureTicketsInteractor {
    private static final int PARTY_MIXER_MAX_VALUE = 20;
    private ConfigureTicketSelection configureTicketSelection;
    private SellableProduct sellableProduct;

    @Inject
    public ConfigureTicketsInteractorImpl(LexvasApiClient lexvasApiClient, TicketSalesScriptletApiClient ticketSalesScriptletApiClient, TicketCommerceConfiguration ticketCommerceConfiguration, AuthenticationManager authenticationManager, ProfileManager profileManager, ImportantDetailsInteractor importantDetailsInteractor, DescriptionInteractor descriptionInteractor, x xVar, o oVar, RemoteConfiguration remoteConfiguration, CommerceHybridConfiguration commerceHybridConfiguration) {
        super(ticketCommerceConfiguration, authenticationManager, profileManager, xVar, lexvasApiClient, ticketSalesScriptletApiClient, importantDetailsInteractor, descriptionInteractor, oVar, remoteConfiguration, commerceHybridConfiguration);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ConfigureTicketsInteractor
    public GeneralDynamicDescription buildNumberOfDaysDescription(TicketSalesContentData ticketSalesContentData) {
        return this.descriptionInteractor.buildNumberOfDaysDescription(ticketSalesContentData, this.sellableProduct);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ConfigureTicketsInteractor
    public TicketOrder createTicketOrderForUnifiedCheckout() {
        return buildUnifiedCheckoutBody(this.configureTicketSelection);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ConfigureTicketsInteractor
    public ConfigureTicketSelection getConfigureTicketSelection() {
        return this.configureTicketSelection;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ConfigureTicketsInteractor
    public List<DayInformation> getDayInformationList() {
        i.b(this.sellableProduct);
        i.b(this.sellableProduct.getProductInformationList());
        return !this.sellableProduct.getProductInformationList().isEmpty() ? this.sellableProduct.getProductInformationList().get(0).getDayInformationList() : Collections.EMPTY_LIST;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ConfigureTicketsInteractor
    public List<ImportantDetails> getImportantDetails(ImportantDetailsData importantDetailsData) {
        List<String> listI = q1.i();
        for (DayInformation dayInformation : this.sellableProduct.getProductInformationList().get(0).getDayInformationList()) {
            if (dayInformation.getDayNumber() == importantDetailsData.getNumberOfDays()) {
                listI = dayInformation.getPolicyIds();
                break;
            }
        }
        return this.importantDetailsInteractor.getImportantDetails(listI, importantDetailsData);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ConfigureTicketsInteractor
    public BigDecimal getItemsPrice(BigDecimal bigDecimal, BigDecimal bigDecimal2) {
        return bigDecimal.multiply(bigDecimal2);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ConfigureTicketsInteractor
    public List<String> getLowestPriceMonths(int i) {
        ArrayList arrayListI = q1.i();
        for (DayInformation dayInformation : this.sellableProduct.getProductInformationList().get(0).getDayInformationList()) {
            if (dayInformation.getDayNumber() == i) {
                return dayInformation.getLowestPriceMonths();
            }
        }
        return arrayListI;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ConfigureTicketsInteractor
    public int getPartyMixerMaxValue() {
        return 20;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ConfigureTicketsInteractor
    public SellableProduct getSellableProduct() {
        i.b(this.sellableProduct);
        return this.sellableProduct;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ConfigureTicketsInteractor
    public List<ProductInformation> getSellableProductInformationList() {
        return this.sellableProduct.getProductInformationList();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ConfigureTicketsInteractor
    public String getSellableProductTypeBackDescription() {
        return this.sellableProduct.getProductBackDescription();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ConfigureTicketsInteractor
    public String getSellableProductTypeId() {
        return this.sellableProduct.getProductTypeId();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ConfigureTicketsInteractor
    public String getSellableProductTypeName() {
        return this.sellableProduct.getProductTypeName();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ConfigureTicketsInteractor
    public void setConfigureTicketSelection(ConfigureTicketSelection configureTicketSelection) {
        this.configureTicketSelection = configureTicketSelection;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ConfigureTicketsInteractor
    public void setSellableProduct(SellableProduct sellableProduct) {
        i.b(sellableProduct);
        this.sellableProduct = sellableProduct;
    }
}
