package com.disney.wdpro.flutter.park.di;

import com.disney.wdpro.flutter.park.activities.SearchScreenActivity;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public abstract class ParkFlutterLibUIModule_ContributeSearchScreenActivity {

    public interface SearchScreenActivitySubcomponent extends dagger.android.b<SearchScreenActivity> {

        public interface Factory extends dagger.android.b.a<SearchScreenActivity> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private ParkFlutterLibUIModule_ContributeSearchScreenActivity() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(SearchScreenActivitySubcomponent.Factory factory);
}
