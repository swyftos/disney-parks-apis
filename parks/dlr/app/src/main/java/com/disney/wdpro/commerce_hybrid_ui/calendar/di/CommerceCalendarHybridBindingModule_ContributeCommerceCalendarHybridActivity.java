package com.disney.wdpro.commerce_hybrid_ui.calendar.di;

import com.disney.wdpro.commerce_hybrid_ui.calendar.activities.CommerceCalendarHybridActivity;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
public abstract class CommerceCalendarHybridBindingModule_ContributeCommerceCalendarHybridActivity {

    public interface CommerceCalendarHybridActivitySubcomponent extends b<CommerceCalendarHybridActivity> {

        public interface Factory extends b.a<CommerceCalendarHybridActivity> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private CommerceCalendarHybridBindingModule_ContributeCommerceCalendarHybridActivity() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(CommerceCalendarHybridActivitySubcomponent.Factory factory);
}
