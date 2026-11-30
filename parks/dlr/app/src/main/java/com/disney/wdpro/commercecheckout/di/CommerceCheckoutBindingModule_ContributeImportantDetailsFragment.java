package com.disney.wdpro.commercecheckout.di;

import com.disney.wdpro.commercecheckout.ui.fragments.ImportantDetailsFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public abstract class CommerceCheckoutBindingModule_ContributeImportantDetailsFragment {

    public interface ImportantDetailsFragmentSubcomponent extends b<ImportantDetailsFragment> {

        public interface Factory extends b.a<ImportantDetailsFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private CommerceCheckoutBindingModule_ContributeImportantDetailsFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(ImportantDetailsFragmentSubcomponent.Factory factory);
}
