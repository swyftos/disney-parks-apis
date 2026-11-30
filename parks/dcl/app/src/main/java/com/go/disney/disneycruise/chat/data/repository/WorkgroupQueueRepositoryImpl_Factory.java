package com.go.disney.disneycruise.chat.data.repository;

import com.go.disney.disneycruise.chat.data.repository.Sources.WorkgroupQueueLocalDataSource;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class WorkgroupQueueRepositoryImpl_Factory implements Factory<WorkgroupQueueRepositoryImpl> {
    private final Provider<WorkgroupQueueLocalDataSource> localDataSourceProvider;

    private WorkgroupQueueRepositoryImpl_Factory(Provider<WorkgroupQueueLocalDataSource> localDataSourceProvider) {
        this.localDataSourceProvider = localDataSourceProvider;
    }

    @Override // javax.inject.Provider
    public WorkgroupQueueRepositoryImpl get() {
        return newInstance(this.localDataSourceProvider.get());
    }

    public static WorkgroupQueueRepositoryImpl_Factory create(Provider<WorkgroupQueueLocalDataSource> localDataSourceProvider) {
        return new WorkgroupQueueRepositoryImpl_Factory(localDataSourceProvider);
    }

    public static WorkgroupQueueRepositoryImpl newInstance(WorkgroupQueueLocalDataSource localDataSource) {
        return new WorkgroupQueueRepositoryImpl(localDataSource);
    }
}
