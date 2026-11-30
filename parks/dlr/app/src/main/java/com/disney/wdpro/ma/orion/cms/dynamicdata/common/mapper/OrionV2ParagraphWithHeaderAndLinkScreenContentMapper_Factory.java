package com.disney.wdpro.ma.orion.cms.dynamicdata.common.mapper;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionV2ParagraphWithHeaderAndLinkScreenContentMapper_Factory implements e<OrionV2ParagraphWithHeaderAndLinkScreenContentMapper> {

    private static final class InstanceHolder {
        static final OrionV2ParagraphWithHeaderAndLinkScreenContentMapper_Factory INSTANCE = new OrionV2ParagraphWithHeaderAndLinkScreenContentMapper_Factory();

        private InstanceHolder() {
        }
    }

    public static OrionV2ParagraphWithHeaderAndLinkScreenContentMapper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static OrionV2ParagraphWithHeaderAndLinkScreenContentMapper newInstance() {
        return new OrionV2ParagraphWithHeaderAndLinkScreenContentMapper();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionV2ParagraphWithHeaderAndLinkScreenContentMapper m28get() {
        return newInstance();
    }
}
