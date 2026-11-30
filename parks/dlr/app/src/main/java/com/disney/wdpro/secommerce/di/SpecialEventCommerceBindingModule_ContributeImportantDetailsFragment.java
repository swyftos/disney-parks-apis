package com.disney.wdpro.secommerce.di;

import com.disney.wdpro.secommerce.ui.fragments.ImportantDetailsFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public abstract class SpecialEventCommerceBindingModule_ContributeImportantDetailsFragment {

    public interface ImportantDetailsFragmentSubcomponent extends b<ImportantDetailsFragment> {

        public interface Factory extends b.a<ImportantDetailsFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private SpecialEventCommerceBindingModule_ContributeImportantDetailsFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(ImportantDetailsFragmentSubcomponent.Factory factory);
}
