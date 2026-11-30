package com.disney.wdpro.photopasslib.di;

import android.app.Activity;
import java.util.Set;
import jm0.e;
import jm0.i;

/* JADX INFO: loaded from: classes23.dex */
public final class PhotoPassEdgeToEdgeModule_ProvideEdgeToEdgeExcludedActivitiesFactory implements e<Set<Class<? extends Activity>>> {

    private static final class InstanceHolder {
        static final PhotoPassEdgeToEdgeModule_ProvideEdgeToEdgeExcludedActivitiesFactory INSTANCE = new PhotoPassEdgeToEdgeModule_ProvideEdgeToEdgeExcludedActivitiesFactory();

        private InstanceHolder() {
        }
    }

    public static PhotoPassEdgeToEdgeModule_ProvideEdgeToEdgeExcludedActivitiesFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static Set<Class<? extends Activity>> provideEdgeToEdgeExcludedActivities() {
        return (Set) i.e(PhotoPassEdgeToEdgeModule.provideEdgeToEdgeExcludedActivities());
    }

    public Set<Class<? extends Activity>> get() {
        return provideEdgeToEdgeExcludedActivities();
    }
}
