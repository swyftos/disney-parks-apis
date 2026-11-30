package com.disney.wdpro.eservices_ui.resort.component;

import com.disney.wdpro.eservices_ui.resort.player.DTRFullScreenPlayerActivity;
import dagger.android.b;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ResortUIDetailModule_ContributeDTRFullScreenPlayerActivity {

    public interface DTRFullScreenPlayerActivitySubcomponent extends b<DTRFullScreenPlayerActivity> {

        public interface Factory extends b.a<DTRFullScreenPlayerActivity> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private ResortUIDetailModule_ContributeDTRFullScreenPlayerActivity() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(DTRFullScreenPlayerActivitySubcomponent.Factory factory);
}
