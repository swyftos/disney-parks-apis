package com.disney.wdpro.ap_commerce_checkout;

import android.content.Context;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.ticket_sales_booking_lib.business.checkout.ListServiceApiClient;
import com.disney.wdpro.ticket_sales_booking_lib.business.product.assemblerapi.ProductAssemblerApiClient;
import com.disney.wdpro.ticket_sales_managers.BookingApiSessionStore;
import com.disney.wdpro.ticket_sales_managers.GeneralTicketSalesCheckoutManagerImpl;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class APCommerceCheckoutManagerImpl_Factory implements e<APCommerceCheckoutManagerImpl> {
    private final j<Context> appContextProvider;
    private final j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final j<o> crashHelperProvider;
    private final j<GeneralTicketSalesCheckoutManagerImpl.Creator> creatorProvider;
    private final j<ListServiceApiClient> listServiceApiClientProvider;
    private final j<ProductAssemblerApiClient> productAssemblerApiClientProvider;
    private final j<RemoteConfiguration> remoteConfigurationProvider;
    private final j<BookingApiSessionStore> sessionStoreProvider;

    private APCommerceCheckoutManagerImpl_Factory(j<Context> jVar, j<GeneralTicketSalesCheckoutManagerImpl.Creator> jVar2, j<BookingApiSessionStore> jVar3, j<o> jVar4, j<ProductAssemblerApiClient> jVar5, j<ListServiceApiClient> jVar6, j<RemoteConfiguration> jVar7, j<com.disney.wdpro.commons.utils.a> jVar8) {
        this.appContextProvider = jVar;
        this.creatorProvider = jVar2;
        this.sessionStoreProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.productAssemblerApiClientProvider = jVar5;
        this.listServiceApiClientProvider = jVar6;
        this.remoteConfigurationProvider = jVar7;
        this.appVersionUtilsProvider = jVar8;
    }

    public static APCommerceCheckoutManagerImpl_Factory create(j<Context> jVar, j<GeneralTicketSalesCheckoutManagerImpl.Creator> jVar2, j<BookingApiSessionStore> jVar3, j<o> jVar4, j<ProductAssemblerApiClient> jVar5, j<ListServiceApiClient> jVar6, j<RemoteConfiguration> jVar7, j<com.disney.wdpro.commons.utils.a> jVar8) {
        return new APCommerceCheckoutManagerImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8);
    }

    public static APCommerceCheckoutManagerImpl newInstance(Context context, GeneralTicketSalesCheckoutManagerImpl.Creator creator, BookingApiSessionStore bookingApiSessionStore, o oVar, ProductAssemblerApiClient productAssemblerApiClient, ListServiceApiClient listServiceApiClient, RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.utils.a aVar) {
        return new APCommerceCheckoutManagerImpl(context, creator, bookingApiSessionStore, oVar, productAssemblerApiClient, listServiceApiClient, remoteConfiguration, aVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public APCommerceCheckoutManagerImpl m6get() {
        return newInstance((Context) this.appContextProvider.get(), (GeneralTicketSalesCheckoutManagerImpl.Creator) this.creatorProvider.get(), (BookingApiSessionStore) this.sessionStoreProvider.get(), (o) this.crashHelperProvider.get(), (ProductAssemblerApiClient) this.productAssemblerApiClientProvider.get(), (ListServiceApiClient) this.listServiceApiClientProvider.get(), (RemoteConfiguration) this.remoteConfigurationProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get());
    }
}
