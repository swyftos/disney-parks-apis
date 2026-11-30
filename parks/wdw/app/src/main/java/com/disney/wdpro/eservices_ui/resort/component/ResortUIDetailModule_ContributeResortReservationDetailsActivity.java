package com.disney.wdpro.eservices_ui.resort.component;

import com.disney.wdpro.eservices_ui.resort.ui.activities.ResortReservationDetailsActivity;
import dagger.android.b;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ResortUIDetailModule_ContributeResortReservationDetailsActivity {

    public interface ResortReservationDetailsActivitySubcomponent extends b<ResortReservationDetailsActivity> {

        public interface Factory extends b.a<ResortReservationDetailsActivity> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private ResortUIDetailModule_ContributeResortReservationDetailsActivity() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(ResortReservationDetailsActivitySubcomponent.Factory factory);
}
