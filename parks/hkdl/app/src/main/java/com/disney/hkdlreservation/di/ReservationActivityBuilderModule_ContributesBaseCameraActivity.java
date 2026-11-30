package com.disney.hkdlreservation.di;

import cl0.b;
import com.disney.hkdlreservation.camera.BaseCameraActivity;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public abstract class ReservationActivityBuilderModule_ContributesBaseCameraActivity {

    public interface BaseCameraActivitySubcomponent extends b<BaseCameraActivity> {

        public interface Factory extends b.a<BaseCameraActivity> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private ReservationActivityBuilderModule_ContributesBaseCameraActivity() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(BaseCameraActivitySubcomponent.Factory factory);
}
