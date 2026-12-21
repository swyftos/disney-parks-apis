package com.go.disney.disneycruise.chat.data.repository;

import com.go.disney.disneycruise.chat.data.repository.Sources.WorkgroupQueueLocalDataSource;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class WorkgroupQueueRepositoryImpl_Factory implements Factory<WorkgroupQueueRepositoryImpl> {
    private final Provider<WorkgroupQueueLocalDataSource> localDataSourceProvider;

    private WorkgroupQueueRepositoryImpl_Factory(Provider<WorkgroupQueueLocalDataSource> localDataSourceProvider) {
        this.localDataSourceProvider = localDataSourceProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public WorkgroupQueueRepositoryImpl m673get() {
        return newInstance((WorkgroupQueueLocalDataSource) this.localDataSourceProvider.get());
    }

    public static WorkgroupQueueRepositoryImpl_Factory create(Provider<WorkgroupQueueLocalDataSource> localDataSourceProvider) {
        return new WorkgroupQueueRepositoryImpl_Factory(localDataSourceProvider);
    }

    public static WorkgroupQueueRepositoryImpl newInstance(WorkgroupQueueLocalDataSource localDataSource) {
        return new WorkgroupQueueRepositoryImpl(localDataSource);
    }
}
