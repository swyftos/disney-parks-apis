package com.disney.cruise.disneycruise.feature.magicband.di;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.cruise.disneycruise.feature.magicband.repositories.MagicBandGuideRepository;
import com.go.disney.disneycruise.onboard.data.magicband.MagicBandGuideApiRepository;
import com.go.disney.disneycruise.util.ResourceProvider;
import dagger.Module;
import dagger.Provides;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: MagicBandGuideModule.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\b\u001a\u00020\u0003H\u0007J\b\u0010\t\u001a\u00020\u0005H\u0007J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0003H\u0007J\b\u0010\r\u001a\u00020\u000eH\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/disney/cruise/disneycruise/feature/magicband/di/MagicBandGuideModule;", "", "magicBandGuideApiRepository", "Lcom/go/disney/disneycruise/onboard/data/magicband/MagicBandGuideApiRepository;", "resourceProvider", "Lcom/go/disney/disneycruise/util/ResourceProvider;", "<init>", "(Lcom/go/disney/disneycruise/onboard/data/magicband/MagicBandGuideApiRepository;Lcom/go/disney/disneycruise/util/ResourceProvider;)V", "provideMagicBandGuideManager", "provideResourceProvider", "provideMagicBandGuideRepository", "Lcom/disney/cruise/disneycruise/feature/magicband/repositories/MagicBandGuideRepository;", "magicBandGuideManager", "provideIoDispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "Companion", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Module
public final class MagicBandGuideModule {
    private final MagicBandGuideApiRepository magicBandGuideApiRepository;
    private final ResourceProvider resourceProvider;

    public MagicBandGuideModule(MagicBandGuideApiRepository magicBandGuideApiRepository, ResourceProvider resourceProvider) {
        Intrinsics.checkNotNullParameter(magicBandGuideApiRepository, "magicBandGuideApiRepository");
        Intrinsics.checkNotNullParameter(resourceProvider, "resourceProvider");
        this.magicBandGuideApiRepository = magicBandGuideApiRepository;
        this.resourceProvider = resourceProvider;
    }

    @Provides
    /* JADX INFO: renamed from: provideMagicBandGuideManager, reason: from getter */
    public final MagicBandGuideApiRepository getMagicBandGuideApiRepository() {
        return this.magicBandGuideApiRepository;
    }

    @Provides
    /* JADX INFO: renamed from: provideResourceProvider, reason: from getter */
    public final ResourceProvider getResourceProvider() {
        return this.resourceProvider;
    }

    @Provides
    public final MagicBandGuideRepository provideMagicBandGuideRepository(MagicBandGuideApiRepository magicBandGuideManager) {
        Intrinsics.checkNotNullParameter(magicBandGuideManager, "magicBandGuideManager");
        return new MagicBandGuideRepository(magicBandGuideManager);
    }

    @Provides
    @Named("IoDispatcher")
    public final CoroutineDispatcher provideIoDispatcher() {
        return Dispatchers.getIO();
    }
}
