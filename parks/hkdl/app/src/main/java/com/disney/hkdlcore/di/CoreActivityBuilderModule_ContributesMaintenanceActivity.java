package com.disney.hkdlcore.di;

import cl0.b;
import com.disney.hkdlcore.views.maintenance.MaintenanceActivity;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public abstract class CoreActivityBuilderModule_ContributesMaintenanceActivity {

    public interface MaintenanceActivitySubcomponent extends b<MaintenanceActivity> {

        public interface Factory extends b.a<MaintenanceActivity> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private CoreActivityBuilderModule_ContributesMaintenanceActivity() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(MaintenanceActivitySubcomponent.Factory factory);
}
