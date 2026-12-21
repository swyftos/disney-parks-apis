package com.disney.wdpro.photopassdownloads.network;

import com.disney.wdpro.photopassdownloads.annotations.RequiresAuth;
import com.disney.wdpro.photopassdownloads.network.models.MediaDetail;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import retrofit2.http.GET;
import retrofit2.http.Url;

/* JADX INFO: compiled from: DpiMediaService.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/photopassdownloads/network/DpiMediaService;", "", "getMediaList", "", "Lcom/disney/wdpro/photopassdownloads/network/models/MediaDetail;", "url", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "photopass-downloads_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface DpiMediaService {
    @RequiresAuth
    @GET
    Object getMediaList(@Url String str, Continuation<? super List<? extends MediaDetail>> continuation);
}
