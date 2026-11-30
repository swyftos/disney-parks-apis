package com.disney.wdpro.dinecheckin.walkup.di;

import com.disney.wdpro.dinecheckin.walkup.WalkUpListActivity;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public abstract class WalkUpListActivityBindingModule_ContributesWalkUpListActivity {

    public interface WalkUpListActivitySubcomponent extends b<WalkUpListActivity> {

        public interface Factory extends b.a<WalkUpListActivity> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private WalkUpListActivityBindingModule_ContributesWalkUpListActivity() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(WalkUpListActivitySubcomponent.Factory factory);
}
