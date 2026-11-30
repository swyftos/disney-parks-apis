package com.disney.wdpro.mmdp.data.dynamic_data.di;

import com.disney.wdpro.mmdp.data.dynamic_data.MmdpDynamicDataChangeListener;
import com.disney.wdpro.mmdp.data.dynamic_data.MmdpDynamicDataChangeNotifier;
import com.disney.wdpro.mmdp.data.dynamic_data.cms.MmdpCMSDocument;
import java.util.Set;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class MmdpDynamicDataNotifiersModule_ProvideCMSDynamicDataChangeNotifier$mmdp_data_releaseFactory implements e<MmdpDynamicDataChangeNotifier<MmdpCMSDocument>> {
    private final j<Set<MmdpDynamicDataChangeListener<MmdpCMSDocument>>> changeListenersProvider;
    private final MmdpDynamicDataNotifiersModule module;

    private MmdpDynamicDataNotifiersModule_ProvideCMSDynamicDataChangeNotifier$mmdp_data_releaseFactory(MmdpDynamicDataNotifiersModule mmdpDynamicDataNotifiersModule, j<Set<MmdpDynamicDataChangeListener<MmdpCMSDocument>>> jVar) {
        this.module = mmdpDynamicDataNotifiersModule;
        this.changeListenersProvider = jVar;
    }

    public static MmdpDynamicDataNotifiersModule_ProvideCMSDynamicDataChangeNotifier$mmdp_data_releaseFactory create(MmdpDynamicDataNotifiersModule mmdpDynamicDataNotifiersModule, j<Set<MmdpDynamicDataChangeListener<MmdpCMSDocument>>> jVar) {
        return new MmdpDynamicDataNotifiersModule_ProvideCMSDynamicDataChangeNotifier$mmdp_data_releaseFactory(mmdpDynamicDataNotifiersModule, jVar);
    }

    public static MmdpDynamicDataChangeNotifier<MmdpCMSDocument> provideCMSDynamicDataChangeNotifier$mmdp_data_release(MmdpDynamicDataNotifiersModule mmdpDynamicDataNotifiersModule, Set<MmdpDynamicDataChangeListener<MmdpCMSDocument>> set) {
        return (MmdpDynamicDataChangeNotifier) i.e(mmdpDynamicDataNotifiersModule.provideCMSDynamicDataChangeNotifier$mmdp_data_release(set));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MmdpDynamicDataChangeNotifier<MmdpCMSDocument> m79get() {
        return provideCMSDynamicDataChangeNotifier$mmdp_data_release(this.module, (Set) this.changeListenersProvider.get());
    }
}
