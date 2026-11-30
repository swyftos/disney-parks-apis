package com.disney.wdpro.flutter.park.di;

import com.disney.wdpro.flutter.park.activities.SearchScreenActivity;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public abstract class ParkFlutterLibUIModule_ContributeSearchScreenActivity {

    public interface SearchScreenActivitySubcomponent extends cl0.b<SearchScreenActivity> {

        public interface Factory extends cl0.b.a<SearchScreenActivity> {
            /* synthetic */ cl0.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private ParkFlutterLibUIModule_ContributeSearchScreenActivity() {
    }

    abstract cl0.b.a<?> bindAndroidInjectorFactory(SearchScreenActivitySubcomponent.Factory factory);
}
