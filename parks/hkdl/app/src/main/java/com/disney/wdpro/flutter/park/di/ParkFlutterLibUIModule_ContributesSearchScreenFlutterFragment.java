package com.disney.wdpro.flutter.park.di;

import com.disney.wdpro.flutter.park.fragments.SearchScreenFlutterFragment;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public abstract class ParkFlutterLibUIModule_ContributesSearchScreenFlutterFragment {

    public interface SearchScreenFlutterFragmentSubcomponent extends cl0.b<SearchScreenFlutterFragment> {

        public interface Factory extends cl0.b.a<SearchScreenFlutterFragment> {
            /* synthetic */ cl0.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private ParkFlutterLibUIModule_ContributesSearchScreenFlutterFragment() {
    }

    abstract cl0.b.a<?> bindAndroidInjectorFactory(SearchScreenFlutterFragmentSubcomponent.Factory factory);
}
