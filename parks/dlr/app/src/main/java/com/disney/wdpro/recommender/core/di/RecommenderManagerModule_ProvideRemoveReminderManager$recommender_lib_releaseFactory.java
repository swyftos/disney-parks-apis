package com.disney.wdpro.recommender.core.di;

import com.disney.wdpro.recommender.domain.genie_day.reminder.service.RemoveReminderService;
import com.disney.wdpro.recommender.domain.genie_day.reminder.service.RemoveReminderServiceImpl;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class RecommenderManagerModule_ProvideRemoveReminderManager$recommender_lib_releaseFactory implements tk0.e<RemoveReminderService> {
    private final RecommenderManagerModule module;
    private final tk0.j<RemoveReminderServiceImpl> removeReminderServiceImplProvider;

    private RecommenderManagerModule_ProvideRemoveReminderManager$recommender_lib_releaseFactory(RecommenderManagerModule recommenderManagerModule, tk0.j<RemoveReminderServiceImpl> jVar) {
        this.module = recommenderManagerModule;
        this.removeReminderServiceImplProvider = jVar;
    }

    public static RecommenderManagerModule_ProvideRemoveReminderManager$recommender_lib_releaseFactory create(RecommenderManagerModule recommenderManagerModule, tk0.j<RemoveReminderServiceImpl> jVar) {
        return new RecommenderManagerModule_ProvideRemoveReminderManager$recommender_lib_releaseFactory(recommenderManagerModule, jVar);
    }

    public static RemoveReminderService provideRemoveReminderManager$recommender_lib_release(RecommenderManagerModule recommenderManagerModule, RemoveReminderServiceImpl removeReminderServiceImpl) {
        return (RemoveReminderService) tk0.i.e(recommenderManagerModule.provideRemoveReminderManager$recommender_lib_release(removeReminderServiceImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RemoveReminderService m77get() {
        return provideRemoveReminderManager$recommender_lib_release(this.module, (RemoveReminderServiceImpl) this.removeReminderServiceImplProvider.get());
    }
}
