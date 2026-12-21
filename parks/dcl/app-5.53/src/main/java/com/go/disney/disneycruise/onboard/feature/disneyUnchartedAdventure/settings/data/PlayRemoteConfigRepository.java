package com.go.disney.disneycruise.onboard.feature.disneyUnchartedAdventure.settings.data;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.data.model.Resource;
import com.go.disney.disneycruise.onboard.feature.disneyUnchartedAdventure.settings.data.model.PlayRemoteConfigDto;
import com.go.disney.disneycruise.onboard.feature.disneyUnchartedAdventure.settings.data.remote.PlayRemoteConfigApiClient;
import com.go.disney.disneycruise.util.CoroutineDispatcherProvider;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import retrofit2.Response;

/* JADX INFO: compiled from: PlayRemoteConfigRepository.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0086@¢\u0006\u0002\u0010\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/go/disney/disneycruise/onboard/feature/disneyUnchartedAdventure/settings/data/PlayRemoteConfigRepository;", "", "playRemoteConfigApiClient", "Lcom/go/disney/disneycruise/onboard/feature/disneyUnchartedAdventure/settings/data/remote/PlayRemoteConfigApiClient;", "dispatcherProvider", "Lcom/go/disney/disneycruise/util/CoroutineDispatcherProvider;", "<init>", "(Lcom/go/disney/disneycruise/onboard/feature/disneyUnchartedAdventure/settings/data/remote/PlayRemoteConfigApiClient;Lcom/go/disney/disneycruise/util/CoroutineDispatcherProvider;)V", "getPlayAssemblyConfigurations", "Lcom/go/disney/disneycruise/data/model/Resource;", "Lcom/go/disney/disneycruise/onboard/feature/disneyUnchartedAdventure/settings/data/model/PlayRemoteConfigDto;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class PlayRemoteConfigRepository {
    private final CoroutineDispatcherProvider dispatcherProvider;
    private final PlayRemoteConfigApiClient playRemoteConfigApiClient;

    @Inject
    public PlayRemoteConfigRepository(PlayRemoteConfigApiClient playRemoteConfigApiClient, CoroutineDispatcherProvider coroutineDispatcherProvider) {
        Intrinsics.checkNotNullParameter(playRemoteConfigApiClient, "playRemoteConfigApiClient");
        Intrinsics.checkNotNullParameter(coroutineDispatcherProvider, "dispatcherProvider");
        this.playRemoteConfigApiClient = playRemoteConfigApiClient;
        this.dispatcherProvider = coroutineDispatcherProvider;
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.onboard.feature.disneyUnchartedAdventure.settings.data.PlayRemoteConfigRepository$getPlayAssemblyConfigurations$2, reason: invalid class name */
    /* JADX INFO: compiled from: PlayRemoteConfigRepository.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lcom/go/disney/disneycruise/data/model/Resource;", "Lcom/go/disney/disneycruise/onboard/feature/disneyUnchartedAdventure/settings/data/model/PlayRemoteConfigDto;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.onboard.feature.disneyUnchartedAdventure.settings.data.PlayRemoteConfigRepository$getPlayAssemblyConfigurations$2", f = "PlayRemoteConfigRepository.kt", i = {}, l = {24}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Resource<? extends PlayRemoteConfigDto>>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PlayRemoteConfigRepository.this.new AnonymousClass2(continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Resource<PlayRemoteConfigDto>> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    PlayRemoteConfigApiClient playRemoteConfigApiClient = PlayRemoteConfigRepository.this.playRemoteConfigApiClient;
                    this.label = 1;
                    obj = playRemoteConfigApiClient.getPlayAssemblyConfigurations(this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                Response response = (Response) obj;
                if (response.isSuccessful()) {
                    PlayRemoteConfigDto playRemoteConfigDto = (PlayRemoteConfigDto) response.body();
                    if (playRemoteConfigDto != null) {
                        return new Resource.Success(playRemoteConfigDto);
                    }
                    return new Resource.Error(response.message());
                }
                return new Resource.Error(response.message());
            } catch (Exception e) {
                return new Resource.Error(e.getMessage());
            }
        }
    }

    public final Object getPlayAssemblyConfigurations(Continuation<? super Resource<PlayRemoteConfigDto>> continuation) {
        return BuildersKt.withContext(this.dispatcherProvider.getIo(), new AnonymousClass2(null), continuation);
    }
}
