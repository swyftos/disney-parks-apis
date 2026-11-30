package com.disney.wdpro.commercecheckout.di;

import com.disney.wdpro.commercecheckout.ui.couchbase.CBCommerceCheckoutDAO;
import com.disney.wdpro.commercecheckout.ui.couchbase.CommerceCheckoutRepository;
import com.disney.wdpro.commercecheckout.ui.managers.CheckoutResourceManager;
import com.disney.wdpro.commercecheckout.ui.managers.CheckoutResourceManagerImpl;
import com.disney.wdpro.dash.couchbase.i;
import com.disney.wdpro.dash.couchbase.w;
import javax.inject.Named;
import javax.inject.Singleton;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public class CommerceCheckoutModule {
    @Singleton
    protected CheckoutResourceManager provideCheckoutResourceManager(CommerceCheckoutRepository commerceCheckoutRepository) {
        return new CheckoutResourceManagerImpl(commerceCheckoutRepository);
    }

    @Singleton
    protected CommerceCheckoutRepository provideCommerceCheckoutRepository(@Named("finderDB") w wVar) {
        return new CBCommerceCheckoutDAO(wVar, wVar.F(i.a.COMMERCE));
    }
}
