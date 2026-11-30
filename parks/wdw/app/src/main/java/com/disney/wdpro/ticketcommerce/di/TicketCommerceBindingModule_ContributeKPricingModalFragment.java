package com.disney.wdpro.ticketcommerce.di;

import com.disney.wdpro.ticketcommerce.ui.fragments.KPricingModalFragment;
import dagger.android.b;

/* JADX INFO: loaded from: classes28.dex */
public abstract class TicketCommerceBindingModule_ContributeKPricingModalFragment {

    public interface KPricingModalFragmentSubcomponent extends b<KPricingModalFragment> {

        public interface Factory extends b.a<KPricingModalFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private TicketCommerceBindingModule_ContributeKPricingModalFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(KPricingModalFragmentSubcomponent.Factory factory);
}
