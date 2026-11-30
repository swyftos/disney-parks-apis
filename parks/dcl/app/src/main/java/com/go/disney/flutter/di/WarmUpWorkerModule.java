package com.go.disney.flutter.di;

import com.go.disney.disneycruise.factories.ListenableWorkerFactory;
import com.go.disney.flutter.workers.WarmUpWorker;
import dagger.Binds;
import dagger.Module;
import kotlin.Metadata;

/* JADX INFO: compiled from: WarmUpWorkerModule.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H'¨\u0006\u0006"}, d2 = {"Lcom/go/disney/flutter/di/WarmUpWorkerModule;", "", "bindWarmUpWorker", "Lcom/go/disney/disneycruise/factories/ListenableWorkerFactory;", "factory", "Lcom/go/disney/flutter/workers/WarmUpWorker$Factory;", "dcl-flutter_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Module
public interface WarmUpWorkerModule {
    @Binds
    ListenableWorkerFactory bindWarmUpWorker(WarmUpWorker.Factory factory);
}
