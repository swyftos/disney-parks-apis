package com.go.disney.disneycruise.dcl_vga.data.repository;

import com.disney.wdpro.commons.ParkAppConfiguration;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.cache.VoyageShipData;
import com.go.disney.disneycruise.dcl_vga.data.local.VirtualAssistantPreferences;
import com.go.disney.disneycruise.dcl_vga.data.mappers.VirtualAssistantAuthenticationRequestMapper;
import com.go.disney.disneycruise.dcl_vga.data.remote.VirtualAssistantAuthenticationApiClient;
import com.go.disney.disneycruise.dcl_vga.data.remote.models.VirtualAssistantAuthenticationRequest;
import com.go.disney.disneycruise.dcl_vga.data.remote.models.VirtualAssistantAuthenticationResponse;
import com.go.disney.disneycruise.dcl_vga.domain.VirtualAssistantRepository;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Response;

/* JADX INFO: compiled from: VirtualAssistantRepositoryImpl.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001BA\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0096@¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0019\u0010\u0018J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0011\u0010\u001d\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u001d\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010 R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010!R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\"R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010#R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010$¨\u0006%"}, d2 = {"Lcom/go/disney/disneycruise/dcl_vga/data/repository/VirtualAssistantRepositoryImpl;", "Lcom/go/disney/disneycruise/dcl_vga/domain/VirtualAssistantRepository;", "Lcom/go/disney/disneycruise/dcl_vga/data/remote/VirtualAssistantAuthenticationApiClient;", "authenticationApiClient", "Lcom/go/disney/disneycruise/dcl_vga/data/local/VirtualAssistantPreferences;", "virtualAssistantPreferences", "Lcom/go/disney/disneycruise/cache/VoyageShipData;", "voyageShipData", "Lcom/go/disney/disneycruise/cache/GuestData;", "guestData", "Lcom/disney/wdpro/commons/ParkAppConfiguration;", "appConfiguration", "Lcom/go/disney/disneycruise/dcl_vga/data/mappers/VirtualAssistantAuthenticationRequestMapper;", "requestMapper", "Lcom/go/disney/disneycruise/onboard/remote/RemoteConfig;", "remoteConfig", "<init>", "(Lcom/go/disney/disneycruise/dcl_vga/data/remote/VirtualAssistantAuthenticationApiClient;Lcom/go/disney/disneycruise/dcl_vga/data/local/VirtualAssistantPreferences;Lcom/go/disney/disneycruise/cache/VoyageShipData;Lcom/go/disney/disneycruise/cache/GuestData;Lcom/disney/wdpro/commons/ParkAppConfiguration;Lcom/go/disney/disneycruise/dcl_vga/data/mappers/VirtualAssistantAuthenticationRequestMapper;Lcom/go/disney/disneycruise/onboard/remote/RemoteConfig;)V", "", "shipName", "Lcom/go/disney/disneycruise/dcl_vga/data/remote/models/VirtualAssistantAuthenticationResponse;", "authenticate", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCastawayId", "()Ljava/lang/String;", "getShipName", "", "setIsDeeplinkPressed", "()V", "getOverrideShipName", "Lcom/go/disney/disneycruise/dcl_vga/data/remote/VirtualAssistantAuthenticationApiClient;", "Lcom/go/disney/disneycruise/dcl_vga/data/local/VirtualAssistantPreferences;", "Lcom/go/disney/disneycruise/cache/VoyageShipData;", "Lcom/go/disney/disneycruise/cache/GuestData;", "Lcom/disney/wdpro/commons/ParkAppConfiguration;", "Lcom/go/disney/disneycruise/dcl_vga/data/mappers/VirtualAssistantAuthenticationRequestMapper;", "Lcom/go/disney/disneycruise/onboard/remote/RemoteConfig;", "dcl-vga_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class VirtualAssistantRepositoryImpl implements VirtualAssistantRepository {
    private final ParkAppConfiguration appConfiguration;
    private final VirtualAssistantAuthenticationApiClient authenticationApiClient;
    private final GuestData guestData;
    private final RemoteConfig remoteConfig;
    private final VirtualAssistantAuthenticationRequestMapper requestMapper;
    private final VirtualAssistantPreferences virtualAssistantPreferences;
    private final VoyageShipData voyageShipData;

    /* JADX INFO: renamed from: com.go.disney.disneycruise.dcl_vga.data.repository.VirtualAssistantRepositoryImpl$authenticate$1, reason: invalid class name */
    /* JADX INFO: compiled from: VirtualAssistantRepositoryImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.dcl_vga.data.repository.VirtualAssistantRepositoryImpl", f = "VirtualAssistantRepositoryImpl.kt", i = {0, 0}, l = {DelegateType.NO_RESERVATION}, m = "authenticate", n = {"this", "request"}, s = {"L$0", "L$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VirtualAssistantRepositoryImpl.this.authenticate(null, this);
        }
    }

    @Inject
    public VirtualAssistantRepositoryImpl(VirtualAssistantAuthenticationApiClient virtualAssistantAuthenticationApiClient, VirtualAssistantPreferences virtualAssistantPreferences, VoyageShipData voyageShipData, GuestData guestData, ParkAppConfiguration parkAppConfiguration, VirtualAssistantAuthenticationRequestMapper virtualAssistantAuthenticationRequestMapper, RemoteConfig remoteConfig) {
        Intrinsics.checkNotNullParameter(virtualAssistantAuthenticationApiClient, "authenticationApiClient");
        Intrinsics.checkNotNullParameter(virtualAssistantPreferences, "virtualAssistantPreferences");
        Intrinsics.checkNotNullParameter(voyageShipData, "voyageShipData");
        Intrinsics.checkNotNullParameter(guestData, "guestData");
        Intrinsics.checkNotNullParameter(parkAppConfiguration, "appConfiguration");
        Intrinsics.checkNotNullParameter(virtualAssistantAuthenticationRequestMapper, "requestMapper");
        Intrinsics.checkNotNullParameter(remoteConfig, "remoteConfig");
        this.authenticationApiClient = virtualAssistantAuthenticationApiClient;
        this.virtualAssistantPreferences = virtualAssistantPreferences;
        this.voyageShipData = voyageShipData;
        this.guestData = guestData;
        this.appConfiguration = parkAppConfiguration;
        this.requestMapper = virtualAssistantAuthenticationRequestMapper;
        this.remoteConfig = remoteConfig;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.go.disney.disneycruise.dcl_vga.domain.VirtualAssistantRepository
    public Object authenticate(String str, Continuation<? super VirtualAssistantAuthenticationResponse> continuation) {
        AnonymousClass1 anonymousClass1;
        VirtualAssistantAuthenticationRequest request;
        Object objAuthenticate;
        Exception exc;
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
            VirtualAssistantAuthenticationRequestMapper virtualAssistantAuthenticationRequestMapper = this.requestMapper;
            String castawayId = this.guestData.getCastawayId();
            Intrinsics.checkNotNullExpressionValue(castawayId, "getCastawayId(...)");
            String overrideShipName = getOverrideShipName();
            if (overrideShipName == null) {
                overrideShipName = this.voyageShipData.getShipName();
            }
            Intrinsics.checkNotNull(overrideShipName);
            String appVersionName = this.appConfiguration.getAppVersionName();
            Intrinsics.checkNotNullExpressionValue(appVersionName, "getAppVersionName(...)");
            request = virtualAssistantAuthenticationRequestMapper.toRequest(castawayId, overrideShipName, appVersionName, this.remoteConfig.isCCAIUseGenAIEnabled());
            try {
                VirtualAssistantAuthenticationApiClient virtualAssistantAuthenticationApiClient = this.authenticationApiClient;
                anonymousClass1.L$0 = this;
                anonymousClass1.L$1 = request;
                anonymousClass1.label = 1;
                objAuthenticate = virtualAssistantAuthenticationApiClient.authenticate(request, anonymousClass1);
                if (objAuthenticate == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } catch (Exception e) {
                exc = e;
                exc.printStackTrace();
                return new VirtualAssistantAuthenticationResponse(false, null, null, this.requestMapper.toMap(request), null, 22, null);
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            VirtualAssistantAuthenticationRequest virtualAssistantAuthenticationRequest = (VirtualAssistantAuthenticationRequest) anonymousClass1.L$1;
            VirtualAssistantRepositoryImpl virtualAssistantRepositoryImpl = (VirtualAssistantRepositoryImpl) anonymousClass1.L$0;
            try {
                ResultKt.throwOnFailure(obj);
                request = virtualAssistantAuthenticationRequest;
                this = virtualAssistantRepositoryImpl;
                objAuthenticate = obj;
            } catch (Exception e2) {
                request = virtualAssistantAuthenticationRequest;
                this = virtualAssistantRepositoryImpl;
                exc = e2;
                exc.printStackTrace();
                return new VirtualAssistantAuthenticationResponse(false, null, null, this.requestMapper.toMap(request), null, 22, null);
            }
        }
        Response response = (Response) objAuthenticate;
        return new VirtualAssistantAuthenticationResponse(response.isSuccessful(), String.valueOf(response.body()), String.valueOf(response.code()), this.requestMapper.toMap(request), String.valueOf(response.raw().receivedResponseAtMillis() - response.raw().sentRequestAtMillis()));
    }

    @Override // com.go.disney.disneycruise.dcl_vga.domain.VirtualAssistantRepository
    public String getCastawayId() {
        String castawayId = this.guestData.getCastawayId();
        Intrinsics.checkNotNullExpressionValue(castawayId, "getCastawayId(...)");
        return castawayId;
    }

    @Override // com.go.disney.disneycruise.dcl_vga.domain.VirtualAssistantRepository
    public String getShipName() {
        String shipName = this.voyageShipData.getShipName();
        Intrinsics.checkNotNullExpressionValue(shipName, "getShipName(...)");
        return shipName;
    }

    @Override // com.go.disney.disneycruise.dcl_vga.domain.VirtualAssistantRepository
    public void setIsDeeplinkPressed() {
        this.virtualAssistantPreferences.setIsDeeplinkPressed();
    }

    @Override // com.go.disney.disneycruise.dcl_vga.domain.VirtualAssistantRepository
    public String getOverrideShipName() {
        return this.virtualAssistantPreferences.getOverrideShipName();
    }
}
