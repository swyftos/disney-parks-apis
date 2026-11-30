package com.disney.wdpro.locationservices.location_regions.data.repositories.remote_config;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.locationservices.location_regions.data.repositories.common.BaseRepository;
import com.disney.wdpro.locationservices.location_regions.data.repositories.common.CacheRetriever;
import com.disney.wdpro.locationservices.location_regions.data.repositories.remote_config.mapper.RemoteConfigDTOMapper;
import com.disney.wdpro.locationservices.location_regions.data.repositories.remote_config.mapper.SourceMapper;
import com.disney.wdpro.locationservices.location_regions.data.repositories.remote_config.model.ClientConfigDTO;
import com.disney.wdpro.locationservices.location_regions.data.storage.common.DataAccess;
import com.disney.wdpro.locationservices.location_regions.data.storage.common.model.BaseDataModel;
import com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.RemoteConfigDataMapper;
import com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.data_access.RemoteConfigSharedPrefs;
import com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.model.ClientConfigData;
import com.disney.wdpro.locationservices.location_regions.services.client.LocationRegionsApiClient;
import com.disney.wdpro.locationservices.location_regions.services.models.remote_config.ClientConfig;
import java.util.Date;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002B1\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u0016\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0003H\u0096@¢\u0006\u0002\u0010\u0014J\u001c\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\u00162\u0006\u0010\u0013\u001a\u00020\u0003H\u0096@¢\u0006\u0002\u0010\u0014J\u0016\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0003H\u0096A¢\u0006\u0002\u0010\u0014J\u0011\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0096\u0001R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/data/repositories/remote_config/RemoteConfigRepositoryImpl;", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/remote_config/RemoteConfigRepository;", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/CacheRetriever;", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/remote_config/RemoteConfigRequestParams;", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/model/ClientConfigData;", "apiClient", "Lcom/disney/wdpro/locationservices/location_regions/services/client/LocationRegionsApiClient;", "clientConfigDTOMapper", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/remote_config/mapper/RemoteConfigDTOMapper;", "sharedPrefs", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/data_access/RemoteConfigSharedPrefs;", "mapper", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/RemoteConfigDataMapper;", "sourceMapper", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/remote_config/mapper/SourceMapper;", "<init>", "(Lcom/disney/wdpro/locationservices/location_regions/services/client/LocationRegionsApiClient;Lcom/disney/wdpro/locationservices/location_regions/data/repositories/remote_config/mapper/RemoteConfigDTOMapper;Lcom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/data_access/RemoteConfigSharedPrefs;Lcom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/RemoteConfigDataMapper;Lcom/disney/wdpro/locationservices/location_regions/data/repositories/remote_config/mapper/SourceMapper;)V", "getRemoteConfigCache", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/remote_config/model/ClientConfigDTO;", "input", "(Lcom/disney/wdpro/locationservices/location_regions/data/repositories/remote_config/RemoteConfigRequestParams;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "request", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/BaseRepository$FetchOperation;", "getCachedData", "isCacheExpired", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "baseDataModel", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/common/model/BaseDataModel;", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RemoteConfigRepositoryImpl implements RemoteConfigRepository, CacheRetriever<RemoteConfigRequestParams, ClientConfigData> {
    private final /* synthetic */ RemoteConfigCacheRetriever $$delegate_0;

    @NotNull
    private final LocationRegionsApiClient apiClient;

    @NotNull
    private final RemoteConfigDTOMapper clientConfigDTOMapper;

    @NotNull
    private final RemoteConfigDataMapper mapper;

    @NotNull
    private final RemoteConfigSharedPrefs sharedPrefs;

    @NotNull
    private final SourceMapper sourceMapper;

    /* JADX INFO: renamed from: com.disney.wdpro.locationservices.location_regions.data.repositories.remote_config.RemoteConfigRepositoryImpl$getRemoteConfigCache$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.locationservices.location_regions.data.repositories.remote_config.RemoteConfigRepositoryImpl", f = "RemoteConfigRepositoryImpl.kt", i = {0}, l = {24}, m = "getRemoteConfigCache", n = {"input"}, s = {"L$0"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RemoteConfigRepositoryImpl.this.getRemoteConfigCache(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.locationservices.location_regions.data.repositories.remote_config.RemoteConfigRepositoryImpl$request$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/remote_config/model/ClientConfigDTO;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/locationservices/location_regions/data/repositories/remote_config/model/ClientConfigDTO;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.locationservices.location_regions.data.repositories.remote_config.RemoteConfigRepositoryImpl$request$2", f = "RemoteConfigRepositoryImpl.kt", i = {}, l = {29}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super ClientConfigDTO>, Object> {
        final /* synthetic */ RemoteConfigRequestParams $input;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(RemoteConfigRequestParams remoteConfigRequestParams, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$input = remoteConfigRequestParams;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RemoteConfigRepositoryImpl.this.new AnonymousClass2(this.$input, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            ClientConfig remoteConfig;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                RemoteConfigRepositoryImpl remoteConfigRepositoryImpl = RemoteConfigRepositoryImpl.this;
                RemoteConfigRequestParams remoteConfigRequestParams = this.$input;
                this.label = 1;
                obj = remoteConfigRepositoryImpl.getCachedData(remoteConfigRequestParams, (Continuation<? super ClientConfigData>) this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            ClientConfigData clientConfigDataMapToData2 = (ClientConfigData) obj;
            Date expiryDateTime = clientConfigDataMapToData2.getExpiryDateTime();
            if (expiryDateTime != null) {
                Boxing.boxLong(expiryDateTime.getTime());
            }
            if (RemoteConfigRepositoryImpl.this.isCacheExpired(clientConfigDataMapToData2) && (remoteConfig = RemoteConfigRepositoryImpl.this.apiClient.remoteConfigurationResource().getRemoteConfig(this.$input.getManufacturer(), this.$input.getModel(), this.$input.getOs(), this.$input.getPlatform(), RemoteConfigRepositoryImpl.this.sourceMapper.map(this.$input.getSource()), this.$input.getVersion())) != null) {
                clientConfigDataMapToData2 = RemoteConfigRepositoryImpl.this.mapper.mapToData(remoteConfig);
                DataAccess.update$default(RemoteConfigRepositoryImpl.this.sharedPrefs, clientConfigDataMapToData2, null, 2, null);
            }
            return RemoteConfigRepositoryImpl.this.clientConfigDTOMapper.map(clientConfigDataMapToData2);
        }

        public final Object invoke(p0 p0Var, Continuation<? super ClientConfigDTO> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public RemoteConfigRepositoryImpl(@NotNull LocationRegionsApiClient locationRegionsApiClient, @NotNull RemoteConfigDTOMapper remoteConfigDTOMapper, @NotNull RemoteConfigSharedPrefs remoteConfigSharedPrefs, @NotNull RemoteConfigDataMapper remoteConfigDataMapper, @NotNull SourceMapper sourceMapper) {
        Intrinsics.checkNotNullParameter(locationRegionsApiClient, "apiClient");
        Intrinsics.checkNotNullParameter(remoteConfigDTOMapper, "clientConfigDTOMapper");
        Intrinsics.checkNotNullParameter(remoteConfigSharedPrefs, "sharedPrefs");
        Intrinsics.checkNotNullParameter(remoteConfigDataMapper, "mapper");
        Intrinsics.checkNotNullParameter(sourceMapper, "sourceMapper");
        this.$$delegate_0 = new RemoteConfigCacheRetriever(remoteConfigSharedPrefs);
        this.apiClient = locationRegionsApiClient;
        this.clientConfigDTOMapper = remoteConfigDTOMapper;
        this.sharedPrefs = remoteConfigSharedPrefs;
        this.mapper = remoteConfigDataMapper;
        this.sourceMapper = sourceMapper;
    }

    @Override // com.disney.wdpro.locationservices.location_regions.data.repositories.common.CacheRetriever
    @Nullable
    public Object getCachedData(@NotNull RemoteConfigRequestParams remoteConfigRequestParams, @NotNull Continuation<? super ClientConfigData> continuation) {
        return this.$$delegate_0.getCachedData(remoteConfigRequestParams, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.locationservices.location_regions.data.repositories.remote_config.RemoteConfigRepository
    @Nullable
    public Object getRemoteConfigCache(@NotNull RemoteConfigRequestParams remoteConfigRequestParams, @NotNull Continuation<? super ClientConfigDTO> continuation) {
        AnonymousClass1 anonymousClass1;
        RemoteConfigDTOMapper remoteConfigDTOMapper;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            RemoteConfigDTOMapper remoteConfigDTOMapper2 = this.clientConfigDTOMapper;
            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(remoteConfigRequestParams);
            anonymousClass1.L$1 = remoteConfigDTOMapper2;
            anonymousClass1.label = 1;
            Object cachedData = getCachedData(remoteConfigRequestParams, (Continuation<? super ClientConfigData>) anonymousClass1);
            if (cachedData == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj = cachedData;
            remoteConfigDTOMapper = remoteConfigDTOMapper2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            remoteConfigDTOMapper = (RemoteConfigDTOMapper) anonymousClass1.L$1;
            ResultKt.throwOnFailure(obj);
        }
        return remoteConfigDTOMapper.map((ClientConfigData) obj);
    }

    @Override // com.disney.wdpro.locationservices.location_regions.data.repositories.common.CacheRetriever
    public boolean isCacheExpired(@NotNull BaseDataModel baseDataModel) {
        Intrinsics.checkNotNullParameter(baseDataModel, "baseDataModel");
        return this.$$delegate_0.isCacheExpired(baseDataModel);
    }

    @Override // com.disney.wdpro.locationservices.location_regions.data.repositories.common.BaseRepository
    @Nullable
    public Object request(@NotNull RemoteConfigRequestParams remoteConfigRequestParams, @NotNull Continuation<? super BaseRepository.FetchOperation<ClientConfigDTO>> continuation) {
        return new BaseRepository.FetchOperation(null, new AnonymousClass2(remoteConfigRequestParams, null), 1, null);
    }
}
