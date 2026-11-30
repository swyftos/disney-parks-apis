package com.disney.wdpro.recommender.core.di;

import android.content.Context;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.ui.utils.LinkedGuestUtils;
import com.disney.wdpro.service.business.DestinationCode;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class RecommenderModule_ProvideLinkedGuestUtils$recommender_lib_releaseFactory implements tk0.e<LinkedGuestUtils> {
    private final tk0.j<Context> contextProvider;
    private final tk0.j<DestinationCode> destinationCodeProvider;
    private final RecommenderModule module;
    private final tk0.j<RecommenderThemer> themerProvider;

    private RecommenderModule_ProvideLinkedGuestUtils$recommender_lib_releaseFactory(RecommenderModule recommenderModule, tk0.j<Context> jVar, tk0.j<DestinationCode> jVar2, tk0.j<RecommenderThemer> jVar3) {
        this.module = recommenderModule;
        this.contextProvider = jVar;
        this.destinationCodeProvider = jVar2;
        this.themerProvider = jVar3;
    }

    public static RecommenderModule_ProvideLinkedGuestUtils$recommender_lib_releaseFactory create(RecommenderModule recommenderModule, tk0.j<Context> jVar, tk0.j<DestinationCode> jVar2, tk0.j<RecommenderThemer> jVar3) {
        return new RecommenderModule_ProvideLinkedGuestUtils$recommender_lib_releaseFactory(recommenderModule, jVar, jVar2, jVar3);
    }

    public static LinkedGuestUtils provideLinkedGuestUtils$recommender_lib_release(RecommenderModule recommenderModule, Context context, DestinationCode destinationCode, RecommenderThemer recommenderThemer) {
        return (LinkedGuestUtils) tk0.i.e(recommenderModule.provideLinkedGuestUtils$recommender_lib_release(context, destinationCode, recommenderThemer));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LinkedGuestUtils m84get() {
        return provideLinkedGuestUtils$recommender_lib_release(this.module, (Context) this.contextProvider.get(), (DestinationCode) this.destinationCodeProvider.get(), (RecommenderThemer) this.themerProvider.get());
    }
}
