package com.disney.wdpro.ticketcommerce.di;

import com.disney.wdpro.ticketcommerce.ui.fragments.ChangeParkFragment;
import dagger.android.b;

/* JADX INFO: loaded from: classes28.dex */
public abstract class TicketCommerceBindingModule_ContributeChangeParkFragment {

    public interface ChangeParkFragmentSubcomponent extends b<ChangeParkFragment> {

        public interface Factory extends b.a<ChangeParkFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private TicketCommerceBindingModule_ContributeChangeParkFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(ChangeParkFragmentSubcomponent.Factory factory);
}
