package com.disney.wdpro.ma.detail.ui.detail.di;

import com.disney.wdpro.ma.detail.ui.detail.standard.MAParkPassDetailsActivity;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
public abstract class MADetailActivityBuilder_BindMAParkPassDetailsActivity {

    public interface MAParkPassDetailsActivitySubcomponent extends dagger.android.b<MAParkPassDetailsActivity> {

        public interface Factory extends dagger.android.b.a<MAParkPassDetailsActivity> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private MADetailActivityBuilder_BindMAParkPassDetailsActivity() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(MAParkPassDetailsActivitySubcomponent.Factory factory);
}
