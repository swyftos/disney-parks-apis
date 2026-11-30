package com.disney.wdpro.mmdp.common.lottie.cache_warmer.task;

import com.disney.wdpro.ma.support.core.AppCoroutineScope;
import com.disney.wdpro.mmdp.data.repositories.content.partyselection.MmdpPartySelectionContentRepository;
import dl0.e;
import dl0.j;
import kotlinx.coroutines.l0;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class MmdpEasterEggLottieAssetWarmerTask_Factory implements e<MmdpEasterEggLottieAssetWarmerTask> {
    private final j<AppCoroutineScope> appCoroutineScopeProvider;
    private final j<l0> dispatcherProvider;
    private final j<MmdpPartySelectionContentRepository> partySelectionContentRepositoryProvider;

    private MmdpEasterEggLottieAssetWarmerTask_Factory(j<MmdpPartySelectionContentRepository> jVar, j<l0> jVar2, j<AppCoroutineScope> jVar3) {
        this.partySelectionContentRepositoryProvider = jVar;
        this.dispatcherProvider = jVar2;
        this.appCoroutineScopeProvider = jVar3;
    }

    public static MmdpEasterEggLottieAssetWarmerTask_Factory create(j<MmdpPartySelectionContentRepository> jVar, j<l0> jVar2, j<AppCoroutineScope> jVar3) {
        return new MmdpEasterEggLottieAssetWarmerTask_Factory(jVar, jVar2, jVar3);
    }

    public static MmdpEasterEggLottieAssetWarmerTask newInstance(MmdpPartySelectionContentRepository mmdpPartySelectionContentRepository, l0 l0Var, AppCoroutineScope appCoroutineScope) {
        return new MmdpEasterEggLottieAssetWarmerTask(mmdpPartySelectionContentRepository, l0Var, appCoroutineScope);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MmdpEasterEggLottieAssetWarmerTask m59get() {
        return newInstance((MmdpPartySelectionContentRepository) this.partySelectionContentRepositoryProvider.get(), (l0) this.dispatcherProvider.get(), (AppCoroutineScope) this.appCoroutineScopeProvider.get());
    }
}
