package com.disney.wdpro.opp.dine.di;

import com.disney.wdpro.opp.dine.mvvm.home.presentation.list.mapwidget.MobileOrderHomeMapWidgetFragment;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public abstract class OppDineAbstractModule_ContributesMobileOrderHomeMapWidgetFragment {

    public interface MobileOrderHomeMapWidgetFragmentSubcomponent extends dagger.android.b<MobileOrderHomeMapWidgetFragment> {

        public interface Factory extends dagger.android.b.a<MobileOrderHomeMapWidgetFragment> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private OppDineAbstractModule_ContributesMobileOrderHomeMapWidgetFragment() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(MobileOrderHomeMapWidgetFragmentSubcomponent.Factory factory);
}
