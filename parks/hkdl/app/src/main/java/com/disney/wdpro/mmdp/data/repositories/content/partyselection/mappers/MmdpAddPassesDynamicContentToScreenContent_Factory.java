package com.disney.wdpro.mmdp.data.repositories.content.partyselection.mappers;

import dl0.e;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class MmdpAddPassesDynamicContentToScreenContent_Factory implements e<MmdpAddPassesDynamicContentToScreenContent> {

    private static final class InstanceHolder {
        static final MmdpAddPassesDynamicContentToScreenContent_Factory INSTANCE = new MmdpAddPassesDynamicContentToScreenContent_Factory();

        private InstanceHolder() {
        }
    }

    public static MmdpAddPassesDynamicContentToScreenContent_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static MmdpAddPassesDynamicContentToScreenContent newInstance() {
        return new MmdpAddPassesDynamicContentToScreenContent();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MmdpAddPassesDynamicContentToScreenContent m96get() {
        return newInstance();
    }
}
