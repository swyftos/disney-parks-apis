package com.disney.wdpro.flutter.park.di;

import com.disney.wdpro.flutter.park.fragments.SearchScreenFlutterFragment;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public abstract class ParkFlutterLibUIModule_ContributesSearchScreenFlutterFragment {

    public interface SearchScreenFlutterFragmentSubcomponent extends dagger.android.b<SearchScreenFlutterFragment> {

        public interface Factory extends dagger.android.b.a<SearchScreenFlutterFragment> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private ParkFlutterLibUIModule_ContributesSearchScreenFlutterFragment() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(SearchScreenFlutterFragmentSubcomponent.Factory factory);
}
