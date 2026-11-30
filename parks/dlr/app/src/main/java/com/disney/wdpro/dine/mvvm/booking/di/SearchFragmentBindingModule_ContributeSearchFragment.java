package com.disney.wdpro.dine.mvvm.booking.di;

import com.disney.wdpro.dine.mvvm.booking.search.SearchFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public abstract class SearchFragmentBindingModule_ContributeSearchFragment {

    public interface SearchFragmentSubcomponent extends b<SearchFragment> {

        public interface Factory extends b.a<SearchFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private SearchFragmentBindingModule_ContributeSearchFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(SearchFragmentSubcomponent.Factory factory);
}
