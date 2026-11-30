package com.disney.commerce.hkdlcommercelib.di;

import cl0.b;
import com.disney.commerce.hkdlcommercelib.view.genericpopup.GenericPopUpDialogFragment;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public abstract class CommerceFragmentBuilderModule_ContributesGenericPopUpDialogFragment {

    public interface GenericPopUpDialogFragmentSubcomponent extends b<GenericPopUpDialogFragment> {

        public interface Factory extends b.a<GenericPopUpDialogFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private CommerceFragmentBuilderModule_ContributesGenericPopUpDialogFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(GenericPopUpDialogFragmentSubcomponent.Factory factory);
}
