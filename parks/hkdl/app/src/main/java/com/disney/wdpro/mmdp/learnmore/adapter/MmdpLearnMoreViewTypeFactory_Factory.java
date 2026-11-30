package com.disney.wdpro.mmdp.learnmore.adapter;

import com.disney.wdpro.mmdp.common.model.Size;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class MmdpLearnMoreViewTypeFactory_Factory implements e<MmdpLearnMoreViewTypeFactory> {
    private final j<Integer> featureListTextColorProvider;
    private final j<Size> spacerSizeProvider;

    private MmdpLearnMoreViewTypeFactory_Factory(j<Integer> jVar, j<Size> jVar2) {
        this.featureListTextColorProvider = jVar;
        this.spacerSizeProvider = jVar2;
    }

    public static MmdpLearnMoreViewTypeFactory_Factory create(j<Integer> jVar, j<Size> jVar2) {
        return new MmdpLearnMoreViewTypeFactory_Factory(jVar, jVar2);
    }

    public static MmdpLearnMoreViewTypeFactory newInstance(int i, Size size) {
        return new MmdpLearnMoreViewTypeFactory(i, size);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MmdpLearnMoreViewTypeFactory m207get() {
        return newInstance(((Integer) this.featureListTextColorProvider.get()).intValue(), (Size) this.spacerSizeProvider.get());
    }
}
