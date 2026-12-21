package com.go.disney.disneycruise.athome.remote;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.data.model.Resource;
import java.io.InputStream;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FolioGjeRemoteSource.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J&\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0086@¢\u0006\u0002\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000f"}, d2 = {"Lcom/go/disney/disneycruise/athome/remote/FolioGjeRemoteSource;", "", "atHomeApiClient", "Lcom/go/disney/disneycruise/athome/remote/AtHomeApiClient;", "<init>", "(Lcom/go/disney/disneycruise/athome/remote/AtHomeApiClient;)V", "getAtHomeApiClient", "()Lcom/go/disney/disneycruise/athome/remote/AtHomeApiClient;", "downloadFolioGjePdf", "Lcom/go/disney/disneycruise/data/model/Resource;", "Ljava/io/InputStream;", "endpoint", "", "confirmationNumber", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class FolioGjeRemoteSource {
    public static final int $stable = 8;
    private final AtHomeApiClient atHomeApiClient;

    @Inject
    public FolioGjeRemoteSource(AtHomeApiClient atHomeApiClient) {
        Intrinsics.checkNotNullParameter(atHomeApiClient, "atHomeApiClient");
        this.atHomeApiClient = atHomeApiClient;
    }

    public final AtHomeApiClient getAtHomeApiClient() {
        return this.atHomeApiClient;
    }

    public final Object downloadFolioGjePdf(String str, String str2, Continuation<? super Resource<? extends InputStream>> continuation) {
        return this.atHomeApiClient.downloadFolioGjePdf(str, str2, continuation);
    }
}
