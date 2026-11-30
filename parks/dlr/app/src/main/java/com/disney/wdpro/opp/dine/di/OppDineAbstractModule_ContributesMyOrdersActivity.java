package com.disney.wdpro.opp.dine.di;

import com.disney.wdpro.opp.dine.common.MyOrdersActivity;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public abstract class OppDineAbstractModule_ContributesMyOrdersActivity {

    public interface MyOrdersActivitySubcomponent extends dagger.android.b<MyOrdersActivity> {

        public interface Factory extends dagger.android.b.a<MyOrdersActivity> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private OppDineAbstractModule_ContributesMyOrdersActivity() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(MyOrdersActivitySubcomponent.Factory factory);
}
