package com.disney.cruise.disneycruise.feature.dmuster.di;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.cruise.disneycruise.feature.dmuster.workers.DownloadModelWorker;
import com.go.disney.disneycruise.factories.ListenableWorkerFactory;
import dagger.Binds;
import dagger.Module;
import kotlin.Metadata;

/* JADX INFO: compiled from: DownloadModelWorkerModule.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H'ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, d2 = {"Lcom/disney/cruise/disneycruise/feature/dmuster/di/DownloadModelWorkerModule;", "", "bindDownloadModelWorker", "Lcom/go/disney/disneycruise/factories/ListenableWorkerFactory;", "factory", "Lcom/disney/cruise/disneycruise/feature/dmuster/workers/DownloadModelWorker$Factory;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Module
public interface DownloadModelWorkerModule {
    @Binds
    ListenableWorkerFactory bindDownloadModelWorker(DownloadModelWorker.Factory factory);
}
