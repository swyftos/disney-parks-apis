package com.disney.wdpro.secommerce.di;

import com.disney.wdpro.secommerce.ui.activities.SpecialEventTicketsActivity;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public abstract class SpecialEventCommerceBindingModule_ContributeSpecialEventTicketsActivity {

    public interface SpecialEventTicketsActivitySubcomponent extends b<SpecialEventTicketsActivity> {

        public interface Factory extends b.a<SpecialEventTicketsActivity> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private SpecialEventCommerceBindingModule_ContributeSpecialEventTicketsActivity() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(SpecialEventTicketsActivitySubcomponent.Factory factory);
}
