package com.disney.wdpro.ticket_sales_managers.di;

import com.disney.wdpro.ticket_sales_managers.fragments.MaxPassLearnMoreFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public abstract class TicketSalesManagersBindingModule_ContributeMaxPassLearnMoreFragment {

    public interface MaxPassLearnMoreFragmentSubcomponent extends b<MaxPassLearnMoreFragment> {

        public interface Factory extends b.a<MaxPassLearnMoreFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private TicketSalesManagersBindingModule_ContributeMaxPassLearnMoreFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(MaxPassLearnMoreFragmentSubcomponent.Factory factory);
}
