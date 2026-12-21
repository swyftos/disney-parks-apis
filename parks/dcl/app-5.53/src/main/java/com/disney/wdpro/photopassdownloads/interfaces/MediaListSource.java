package com.disney.wdpro.photopassdownloads.interfaces;

import com.disney.wdpro.photopassdownloads.network.models.MediaDetail;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MediaListSource.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H¦@¢\u0006\u0002\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/photopassdownloads/interfaces/MediaListSource;", "", "getMediaDownloadInfoList", "", "Lcom/disney/wdpro/photopassdownloads/network/models/MediaDetail;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "photopass-downloads_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface MediaListSource {
    Object getMediaDownloadInfoList(Continuation<? super List<? extends MediaDetail>> continuation);
}
