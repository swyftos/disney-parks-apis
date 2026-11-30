package com.disney.wdpro.recommender.core.di;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.recommender.core.manager.RecommenderManager;
import com.disney.wdpro.recommender.core.manager.RecommenderManagerImpl;
import com.disney.wdpro.recommender.domain.genie_day.reminder.service.RemoveReminderService;
import com.disney.wdpro.recommender.domain.genie_day.reminder.service.RemoveReminderServiceImpl;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¢\u0006\u0002\b\bJ\u001d\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0001¢\u0006\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/recommender/core/di/RecommenderManagerModule;", "", "<init>", "()V", "provideRemoveReminderManager", "Lcom/disney/wdpro/recommender/domain/genie_day/reminder/service/RemoveReminderService;", "removeReminderServiceImpl", "Lcom/disney/wdpro/recommender/domain/genie_day/reminder/service/RemoveReminderServiceImpl;", "provideRemoveReminderManager$recommender_lib_release", "provideRecommenderManager", "Lcom/disney/wdpro/recommender/core/manager/RecommenderManager;", "proxyFactory", "Lcom/disney/wdpro/midichlorian/ProxyFactory;", "recommenderManager", "Lcom/disney/wdpro/recommender/core/manager/RecommenderManagerImpl;", "provideRecommenderManager$recommender_lib_release", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RecommenderManagerModule {
    public static final int $stable = 0;

    @Singleton
    @NotNull
    public final RecommenderManager provideRecommenderManager$recommender_lib_release(@NotNull ProxyFactory proxyFactory, @NotNull RecommenderManagerImpl recommenderManager) {
        Intrinsics.checkNotNullParameter(proxyFactory, "proxyFactory");
        Intrinsics.checkNotNullParameter(recommenderManager, "recommenderManager");
        Object objCreateProxy = proxyFactory.createProxy(recommenderManager);
        Intrinsics.checkNotNullExpressionValue(objCreateProxy, "createProxy(...)");
        return (RecommenderManager) objCreateProxy;
    }

    @Singleton
    @NotNull
    public final RemoveReminderService provideRemoveReminderManager$recommender_lib_release(@NotNull RemoveReminderServiceImpl removeReminderServiceImpl) {
        Intrinsics.checkNotNullParameter(removeReminderServiceImpl, "removeReminderServiceImpl");
        return removeReminderServiceImpl;
    }
}
