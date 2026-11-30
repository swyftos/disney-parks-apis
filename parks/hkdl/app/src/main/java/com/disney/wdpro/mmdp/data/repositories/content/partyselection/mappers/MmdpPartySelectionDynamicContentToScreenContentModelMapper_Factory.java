package com.disney.wdpro.mmdp.data.repositories.content.partyselection.mappers;

import dl0.e;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class MmdpPartySelectionDynamicContentToScreenContentModelMapper_Factory implements e<MmdpPartySelectionDynamicContentToScreenContentModelMapper> {

    private static final class InstanceHolder {
        static final MmdpPartySelectionDynamicContentToScreenContentModelMapper_Factory INSTANCE = new MmdpPartySelectionDynamicContentToScreenContentModelMapper_Factory();

        private InstanceHolder() {
        }
    }

    public static MmdpPartySelectionDynamicContentToScreenContentModelMapper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static MmdpPartySelectionDynamicContentToScreenContentModelMapper newInstance() {
        return new MmdpPartySelectionDynamicContentToScreenContentModelMapper();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MmdpPartySelectionDynamicContentToScreenContentModelMapper m97get() {
        return newInstance();
    }
}
