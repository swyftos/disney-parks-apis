package com.disney.wdpro.ma.detail.ui.detail.di;

import com.disney.wdpro.ma.detail.ui.detail.nonstandard.MANonStandardPassDetailsActivity;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
public abstract class MADetailActivityBuilder_BindMANonStandardPassDetailsActivity {

    public interface MANonStandardPassDetailsActivitySubcomponent extends dagger.android.b<MANonStandardPassDetailsActivity> {

        public interface Factory extends dagger.android.b.a<MANonStandardPassDetailsActivity> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private MADetailActivityBuilder_BindMANonStandardPassDetailsActivity() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(MANonStandardPassDetailsActivitySubcomponent.Factory factory);
}
