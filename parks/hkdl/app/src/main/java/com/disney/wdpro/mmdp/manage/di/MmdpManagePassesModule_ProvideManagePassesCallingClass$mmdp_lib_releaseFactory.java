package com.disney.wdpro.mmdp.manage.di;

import dl0.e;
import dl0.i;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class MmdpManagePassesModule_ProvideManagePassesCallingClass$mmdp_lib_releaseFactory implements e<String> {
    private final MmdpManagePassesModule module;

    private MmdpManagePassesModule_ProvideManagePassesCallingClass$mmdp_lib_releaseFactory(MmdpManagePassesModule mmdpManagePassesModule) {
        this.module = mmdpManagePassesModule;
    }

    public static MmdpManagePassesModule_ProvideManagePassesCallingClass$mmdp_lib_releaseFactory create(MmdpManagePassesModule mmdpManagePassesModule) {
        return new MmdpManagePassesModule_ProvideManagePassesCallingClass$mmdp_lib_releaseFactory(mmdpManagePassesModule);
    }

    public static String provideManagePassesCallingClass$mmdp_lib_release(MmdpManagePassesModule mmdpManagePassesModule) {
        return (String) i.e(mmdpManagePassesModule.provideManagePassesCallingClass$mmdp_lib_release());
    }

    public String get() {
        return provideManagePassesCallingClass$mmdp_lib_release(this.module);
    }
}
