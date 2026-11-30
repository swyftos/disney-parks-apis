package com.disney.wdpro.mmdp.data.dynamic_data.di;

import com.disney.wdpro.mmdp.data.dynamic_data.MmdpDynamicDataChangeNotifier;
import com.disney.wdpro.mmdp.data.dynamic_data.config.MmdpConfigDocument;
import dl0.e;
import dl0.i;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class MmdpDynamicDataNotifiersModule_ProvideConfigDynamicDataChangeNotifier$mmdp_data_releaseFactory implements e<MmdpDynamicDataChangeNotifier<MmdpConfigDocument>> {
    private final MmdpDynamicDataNotifiersModule module;

    private MmdpDynamicDataNotifiersModule_ProvideConfigDynamicDataChangeNotifier$mmdp_data_releaseFactory(MmdpDynamicDataNotifiersModule mmdpDynamicDataNotifiersModule) {
        this.module = mmdpDynamicDataNotifiersModule;
    }

    public static MmdpDynamicDataNotifiersModule_ProvideConfigDynamicDataChangeNotifier$mmdp_data_releaseFactory create(MmdpDynamicDataNotifiersModule mmdpDynamicDataNotifiersModule) {
        return new MmdpDynamicDataNotifiersModule_ProvideConfigDynamicDataChangeNotifier$mmdp_data_releaseFactory(mmdpDynamicDataNotifiersModule);
    }

    public static MmdpDynamicDataChangeNotifier<MmdpConfigDocument> provideConfigDynamicDataChangeNotifier$mmdp_data_release(MmdpDynamicDataNotifiersModule mmdpDynamicDataNotifiersModule) {
        return (MmdpDynamicDataChangeNotifier) i.e(mmdpDynamicDataNotifiersModule.provideConfigDynamicDataChangeNotifier$mmdp_data_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MmdpDynamicDataChangeNotifier<MmdpConfigDocument> m80get() {
        return provideConfigDynamicDataChangeNotifier$mmdp_data_release(this.module);
    }
}
