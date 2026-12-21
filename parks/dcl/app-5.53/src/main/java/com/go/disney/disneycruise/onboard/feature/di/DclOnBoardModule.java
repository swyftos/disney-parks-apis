package com.go.disney.disneycruise.onboard.feature.di;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import dagger.Module;
import dagger.Provides;
import javax.inject.Named;
import kotlin.Metadata;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: DclOnBoardModule.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00062\u00020\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0007¨\u0006\u0007"}, d2 = {"Lcom/go/disney/disneycruise/onboard/feature/di/DclOnBoardModule;", "", "<init>", "()V", "provideIODispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "Companion", "dcl-onboard_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@Module
public final class DclOnBoardModule {
    public static final String IO_DISPATCHER = "IO DISPATCHER";

    @Provides
    @Named(IO_DISPATCHER)
    public final CoroutineDispatcher provideIODispatcher() {
        return Dispatchers.getIO();
    }
}
