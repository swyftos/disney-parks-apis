package com.disney.wdpro.mmdp.changetheme.di;

import com.disney.wdpro.commons.adapter.c;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class MmdpChangeDesignModule_ProvideDesignCategoryDelegateAdapter$mmdp_lib_releaseFactory implements e<c<?, ?>> {
    private final MmdpChangeDesignModule module;

    private MmdpChangeDesignModule_ProvideDesignCategoryDelegateAdapter$mmdp_lib_releaseFactory(MmdpChangeDesignModule mmdpChangeDesignModule) {
        this.module = mmdpChangeDesignModule;
    }

    public static MmdpChangeDesignModule_ProvideDesignCategoryDelegateAdapter$mmdp_lib_releaseFactory create(MmdpChangeDesignModule mmdpChangeDesignModule) {
        return new MmdpChangeDesignModule_ProvideDesignCategoryDelegateAdapter$mmdp_lib_releaseFactory(mmdpChangeDesignModule);
    }

    public static c<?, ?> provideDesignCategoryDelegateAdapter$mmdp_lib_release(MmdpChangeDesignModule mmdpChangeDesignModule) {
        return (c) i.e(mmdpChangeDesignModule.provideDesignCategoryDelegateAdapter$mmdp_lib_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m27get() {
        return provideDesignCategoryDelegateAdapter$mmdp_lib_release(this.module);
    }
}
