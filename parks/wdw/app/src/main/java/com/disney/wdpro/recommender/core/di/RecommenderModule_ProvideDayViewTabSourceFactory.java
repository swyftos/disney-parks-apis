package com.disney.wdpro.recommender.core.di;

import com.disney.wdpro.ma.orion.hub.OrionHubTabSource;

/* JADX INFO: loaded from: classes25.dex */
public final class RecommenderModule_ProvideDayViewTabSourceFactory implements jm0.e<OrionHubTabSource> {
    private final RecommenderModule module;

    private RecommenderModule_ProvideDayViewTabSourceFactory(RecommenderModule recommenderModule) {
        this.module = recommenderModule;
    }

    public static RecommenderModule_ProvideDayViewTabSourceFactory create(RecommenderModule recommenderModule) {
        return new RecommenderModule_ProvideDayViewTabSourceFactory(recommenderModule);
    }

    public static OrionHubTabSource provideDayViewTabSource(RecommenderModule recommenderModule) {
        return (OrionHubTabSource) jm0.i.e(recommenderModule.provideDayViewTabSource());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionHubTabSource m79get() {
        return provideDayViewTabSource(this.module);
    }
}
