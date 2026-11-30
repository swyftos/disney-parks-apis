package com.disney.cruise.disneycruise.di.mble;

import com.disney.cruise.disneycruise.network.mble.MBleRemoteResource;
import com.disney.cruise.disneycruise.repositories.mble.MBleNASRepository;
import com.disney.cruise.disneycruise.repositories.mble.MBleNASRepositoryImpl;
import com.go.disney.disneycruise.util.CoroutineDispatcherProvider;
import dagger.Module;
import dagger.Provides;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MBleNASRepositoryModule.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\b\u001a\u00020\tH\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/cruise/disneycruise/di/mble/MBleNASRepositoryModule;", "", "remoteResource", "Lcom/disney/cruise/disneycruise/network/mble/MBleRemoteResource;", "dispatcherProvider", "Lcom/go/disney/disneycruise/util/CoroutineDispatcherProvider;", "<init>", "(Lcom/disney/cruise/disneycruise/network/mble/MBleRemoteResource;Lcom/go/disney/disneycruise/util/CoroutineDispatcherProvider;)V", "mBleAssemblyServiceRepository", "Lcom/disney/cruise/disneycruise/repositories/mble/MBleNASRepository;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Module
public final class MBleNASRepositoryModule {
    private final CoroutineDispatcherProvider dispatcherProvider;
    private final MBleRemoteResource remoteResource;

    @Inject
    public MBleNASRepositoryModule(MBleRemoteResource remoteResource, CoroutineDispatcherProvider dispatcherProvider) {
        Intrinsics.checkNotNullParameter(remoteResource, "remoteResource");
        Intrinsics.checkNotNullParameter(dispatcherProvider, "dispatcherProvider");
        this.remoteResource = remoteResource;
        this.dispatcherProvider = dispatcherProvider;
    }

    @Provides
    public final MBleNASRepository mBleAssemblyServiceRepository() {
        return new MBleNASRepositoryImpl(this.remoteResource, this.dispatcherProvider);
    }
}
