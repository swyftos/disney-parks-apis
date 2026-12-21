package com.go.disney.disneycruise.dcl_vga.data.remote;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.dcl_vga.data.remote.models.VirtualAssistantAuthenticationRequest;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Response;

/* JADX INFO: compiled from: VirtualAssistantAuthenticationApiClient.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001e\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t2\u0006\u0010\u000b\u001a\u00020\fH\u0086@¢\u0006\u0002\u0010\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/go/disney/disneycruise/dcl_vga/data/remote/VirtualAssistantAuthenticationApiClient;", "", "service", "Lcom/go/disney/disneycruise/dcl_vga/data/remote/VirtualAssistantAuthenticationApiService;", "remoteConfig", "Lcom/go/disney/disneycruise/onboard/remote/RemoteConfig;", "<init>", "(Lcom/go/disney/disneycruise/dcl_vga/data/remote/VirtualAssistantAuthenticationApiService;Lcom/go/disney/disneycruise/onboard/remote/RemoteConfig;)V", "authenticate", "Lretrofit2/Response;", "", "request", "Lcom/go/disney/disneycruise/dcl_vga/data/remote/models/VirtualAssistantAuthenticationRequest;", "(Lcom/go/disney/disneycruise/dcl_vga/data/remote/models/VirtualAssistantAuthenticationRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dcl-vga_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class VirtualAssistantAuthenticationApiClient {
    private final RemoteConfig remoteConfig;
    private final VirtualAssistantAuthenticationApiService service;

    @Inject
    public VirtualAssistantAuthenticationApiClient(VirtualAssistantAuthenticationApiService virtualAssistantAuthenticationApiService, RemoteConfig remoteConfig) {
        Intrinsics.checkNotNullParameter(virtualAssistantAuthenticationApiService, "service");
        Intrinsics.checkNotNullParameter(remoteConfig, "remoteConfig");
        this.service = virtualAssistantAuthenticationApiService;
        this.remoteConfig = remoteConfig;
    }

    public final Object authenticate(VirtualAssistantAuthenticationRequest virtualAssistantAuthenticationRequest, Continuation<? super Response<String>> continuation) {
        String urlCcaiToken = this.remoteConfig.getUrlCcaiToken();
        VirtualAssistantAuthenticationApiService virtualAssistantAuthenticationApiService = this.service;
        Intrinsics.checkNotNull(urlCcaiToken);
        return virtualAssistantAuthenticationApiService.authenticate(urlCcaiToken, virtualAssistantAuthenticationRequest, continuation);
    }
}
