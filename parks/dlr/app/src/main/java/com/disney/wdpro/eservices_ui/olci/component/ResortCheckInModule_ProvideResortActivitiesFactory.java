package com.disney.wdpro.eservices_ui.olci.component;

import android.app.Activity;
import java.util.Set;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class ResortCheckInModule_ProvideResortActivitiesFactory implements e<Set<Class<? extends Activity>>> {
    private final ResortCheckInModule module;

    private ResortCheckInModule_ProvideResortActivitiesFactory(ResortCheckInModule resortCheckInModule) {
        this.module = resortCheckInModule;
    }

    public static ResortCheckInModule_ProvideResortActivitiesFactory create(ResortCheckInModule resortCheckInModule) {
        return new ResortCheckInModule_ProvideResortActivitiesFactory(resortCheckInModule);
    }

    public static Set<Class<? extends Activity>> provideResortActivities(ResortCheckInModule resortCheckInModule) {
        return (Set) i.e(resortCheckInModule.provideResortActivities());
    }

    public Set<Class<? extends Activity>> get() {
        return provideResortActivities(this.module);
    }
}
