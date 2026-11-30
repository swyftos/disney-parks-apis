package com.disney.wdpro.mmdp.changetheme.di;

import com.disney.wdpro.ma.coroutines.MADispatchers;
import dl0.e;
import dl0.i;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class MmdpChangeDesignModule_ProvideMADispatchers$mmdp_lib_releaseFactory implements e<MADispatchers> {
    private final MmdpChangeDesignModule module;

    private MmdpChangeDesignModule_ProvideMADispatchers$mmdp_lib_releaseFactory(MmdpChangeDesignModule mmdpChangeDesignModule) {
        this.module = mmdpChangeDesignModule;
    }

    public static MmdpChangeDesignModule_ProvideMADispatchers$mmdp_lib_releaseFactory create(MmdpChangeDesignModule mmdpChangeDesignModule) {
        return new MmdpChangeDesignModule_ProvideMADispatchers$mmdp_lib_releaseFactory(mmdpChangeDesignModule);
    }

    public static MADispatchers provideMADispatchers$mmdp_lib_release(MmdpChangeDesignModule mmdpChangeDesignModule) {
        return (MADispatchers) i.e(mmdpChangeDesignModule.provideMADispatchers$mmdp_lib_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MADispatchers m31get() {
        return provideMADispatchers$mmdp_lib_release(this.module);
    }
}
