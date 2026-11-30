package com.disney.wdpro.locationservices.location_regions.data.repositories.remote_config;

import com.disney.wdpro.locationservices.location_regions.data.repositories.common.CacheRetriever;
import com.disney.wdpro.locationservices.location_regions.data.repositories.common.model.SourceDTO;
import com.disney.wdpro.locationservices.location_regions.data.storage.common.model.SourceData;
import com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.data_access.RemoteConfigQuery;
import com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.data_access.RemoteConfigSharedPrefs;
import com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.model.ClientConfigData;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0002H\u0096@¢\u0006\u0002\u0010\nJ\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/data/repositories/remote_config/RemoteConfigCacheRetriever;", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/CacheRetriever;", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/remote_config/RemoteConfigRequestParams;", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/model/ClientConfigData;", "sharedPrefs", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/data_access/RemoteConfigSharedPrefs;", "<init>", "(Lcom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/data_access/RemoteConfigSharedPrefs;)V", "getCachedData", "input", "(Lcom/disney/wdpro/locationservices/location_regions/data/repositories/remote_config/RemoteConfigRequestParams;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "transformToSourceData", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/common/model/SourceData;", "sourceDTO", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/SourceDTO;", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RemoteConfigCacheRetriever implements CacheRetriever<RemoteConfigRequestParams, ClientConfigData> {

    @NotNull
    private final RemoteConfigSharedPrefs sharedPrefs;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SourceDTO.values().length];
            try {
                iArr[SourceDTO.DLR_PARK_APP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SourceDTO.WDW_PARK_APP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SourceDTO.HKDL_PARK_APP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[SourceDTO.ROVER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[SourceDTO.PLAY_APP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[SourceDTO.LRR.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[SourceDTO.CAST_APP.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[SourceDTO.OPSHEET.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.locationservices.location_regions.data.repositories.remote_config.RemoteConfigCacheRetriever$getCachedData$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.locationservices.location_regions.data.repositories.remote_config.RemoteConfigCacheRetriever", f = "RemoteConfigCacheRetriever.kt", i = {0}, l = {OTResponseCode.MULTI_PROFILE_SDK_NOT_INITIALIZED}, m = "getCachedData", n = {"input"}, s = {"L$0"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RemoteConfigCacheRetriever.this.getCachedData((RemoteConfigRequestParams) null, (Continuation<? super ClientConfigData>) this);
        }
    }

    public RemoteConfigCacheRetriever(@NotNull RemoteConfigSharedPrefs remoteConfigSharedPrefs) {
        Intrinsics.checkNotNullParameter(remoteConfigSharedPrefs, "sharedPrefs");
        this.sharedPrefs = remoteConfigSharedPrefs;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final SourceData transformToSourceData(SourceDTO sourceDTO) throws NoWhenBranchMatchedException {
        switch (WhenMappings.$EnumSwitchMapping$0[sourceDTO.ordinal()]) {
            case 1:
                return SourceData.DLR_PARK_APP;
            case 2:
                return SourceData.WDW_PARK_APP;
            case 3:
                return SourceData.HKDL_PARK_APP;
            case 4:
                return SourceData.ROVER;
            case 5:
                return SourceData.PLAY_APP;
            case 6:
                return SourceData.LRR;
            case 7:
                return SourceData.CAST_APP;
            case 8:
                return SourceData.OPSHEET;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.locationservices.location_regions.data.repositories.common.CacheRetriever
    @Nullable
    public Object getCachedData(@NotNull RemoteConfigRequestParams remoteConfigRequestParams, @NotNull Continuation<? super ClientConfigData> continuation) {
        AnonymousClass1 anonymousClass1;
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
            RemoteConfigSharedPrefs remoteConfigSharedPrefs = this.sharedPrefs;
            RemoteConfigQuery remoteConfigQuery = new RemoteConfigQuery(transformToSourceData(remoteConfigRequestParams.getSource()));
            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(remoteConfigRequestParams);
            anonymousClass1.label = 1;
            obj = remoteConfigSharedPrefs.read(remoteConfigQuery, (Continuation<? super ClientConfigData>) anonymousClass1);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        ClientConfigData clientConfigData = (ClientConfigData) obj;
        if (clientConfigData != null) {
            return clientConfigData;
        }
        throw new IllegalStateException("There should always be at least a default config in the system");
    }
}
