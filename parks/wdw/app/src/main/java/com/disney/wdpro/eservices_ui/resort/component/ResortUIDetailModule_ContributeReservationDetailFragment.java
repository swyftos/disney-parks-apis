package com.disney.wdpro.eservices_ui.resort.component;

import com.disney.wdpro.eservices_ui.resort.detail.ResortReservationDetailFragment;
import dagger.android.b;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ResortUIDetailModule_ContributeReservationDetailFragment {

    public interface ResortReservationDetailFragmentSubcomponent extends b<ResortReservationDetailFragment> {

        public interface Factory extends b.a<ResortReservationDetailFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private ResortUIDetailModule_ContributeReservationDetailFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(ResortReservationDetailFragmentSubcomponent.Factory factory);
}
