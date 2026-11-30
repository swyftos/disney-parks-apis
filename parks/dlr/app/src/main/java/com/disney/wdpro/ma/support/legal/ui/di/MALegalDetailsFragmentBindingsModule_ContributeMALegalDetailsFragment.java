package com.disney.wdpro.ma.support.legal.ui.di;

import com.disney.wdpro.ma.support.legal.ui.MALegalDetailsFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes17.dex */
public abstract class MALegalDetailsFragmentBindingsModule_ContributeMALegalDetailsFragment {

    public interface MALegalDetailsFragmentSubcomponent extends b<MALegalDetailsFragment> {

        public interface Factory extends b.a<MALegalDetailsFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private MALegalDetailsFragmentBindingsModule_ContributeMALegalDetailsFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(MALegalDetailsFragmentSubcomponent.Factory factory);
}
