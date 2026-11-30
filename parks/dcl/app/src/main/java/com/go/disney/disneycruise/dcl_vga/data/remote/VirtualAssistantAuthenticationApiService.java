package com.go.disney.disneycruise.dcl_vga.data.remote;

import com.go.disney.disneycruise.dcl_vga.data.remote.models.VirtualAssistantAuthenticationRequest;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.Headers;
import retrofit2.http.POST;
import retrofit2.http.Url;

/* JADX INFO: compiled from: VirtualAssistantAuthenticationApiService.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J,\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u0004H§@¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/go/disney/disneycruise/dcl_vga/data/remote/VirtualAssistantAuthenticationApiService;", "", "", "path", "Lcom/go/disney/disneycruise/dcl_vga/data/remote/models/VirtualAssistantAuthenticationRequest;", "request", "Lretrofit2/Response;", "authenticate", "(Ljava/lang/String;Lcom/go/disney/disneycruise/dcl_vga/data/remote/models/VirtualAssistantAuthenticationRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dcl-vga_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface VirtualAssistantAuthenticationApiService {
    @Headers({"user-agent: NavApp/Android"})
    @POST
    Object authenticate(@Url String str, @Body VirtualAssistantAuthenticationRequest virtualAssistantAuthenticationRequest, Continuation<? super Response<String>> continuation);
}
