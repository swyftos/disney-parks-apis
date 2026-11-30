package com.disney.wdpro.sag.di;

import com.disney.wdpro.sag.find_merchandise.FindMerchandiseActivity;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public abstract class ScanAndGoAbstractModule_ContributesFindMerchandiseActivity {

    public interface FindMerchandiseActivitySubcomponent extends dagger.android.b<FindMerchandiseActivity> {

        public interface Factory extends dagger.android.b.a<FindMerchandiseActivity> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private ScanAndGoAbstractModule_ContributesFindMerchandiseActivity() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(FindMerchandiseActivitySubcomponent.Factory factory);
}
