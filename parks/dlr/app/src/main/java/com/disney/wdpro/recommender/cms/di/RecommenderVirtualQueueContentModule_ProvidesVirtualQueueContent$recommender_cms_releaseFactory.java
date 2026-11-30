package com.disney.wdpro.recommender.cms.di;

import com.disney.wdpro.recommender.cms.virtual_queue_content.VirtualQueueContentProvider;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class RecommenderVirtualQueueContentModule_ProvidesVirtualQueueContent$recommender_cms_releaseFactory implements e<VirtualQueueContentProvider> {
    private final RecommenderVirtualQueueContentModule module;

    private RecommenderVirtualQueueContentModule_ProvidesVirtualQueueContent$recommender_cms_releaseFactory(RecommenderVirtualQueueContentModule recommenderVirtualQueueContentModule) {
        this.module = recommenderVirtualQueueContentModule;
    }

    public static RecommenderVirtualQueueContentModule_ProvidesVirtualQueueContent$recommender_cms_releaseFactory create(RecommenderVirtualQueueContentModule recommenderVirtualQueueContentModule) {
        return new RecommenderVirtualQueueContentModule_ProvidesVirtualQueueContent$recommender_cms_releaseFactory(recommenderVirtualQueueContentModule);
    }

    public static VirtualQueueContentProvider providesVirtualQueueContent$recommender_cms_release(RecommenderVirtualQueueContentModule recommenderVirtualQueueContentModule) {
        return (VirtualQueueContentProvider) i.e(recommenderVirtualQueueContentModule.providesVirtualQueueContent$recommender_cms_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public VirtualQueueContentProvider m6get() {
        return providesVirtualQueueContent$recommender_cms_release(this.module);
    }
}
