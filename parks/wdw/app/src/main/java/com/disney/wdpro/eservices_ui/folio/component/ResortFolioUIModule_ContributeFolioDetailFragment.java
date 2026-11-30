package com.disney.wdpro.eservices_ui.folio.component;

import com.disney.wdpro.eservices_ui.folio.detail.FolioDetailFragment;
import dagger.android.b;

/* JADX INFO: loaded from: classes37.dex */
public abstract class ResortFolioUIModule_ContributeFolioDetailFragment {

    public interface FolioDetailFragmentSubcomponent extends b<FolioDetailFragment> {

        public interface Factory extends b.a<FolioDetailFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private ResortFolioUIModule_ContributeFolioDetailFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(FolioDetailFragmentSubcomponent.Factory factory);
}
