package com.disney.wdpro.mmdp.data.repositories.content.partyselection.mappers;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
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
