package com.disney.wdpro.tangram.config.repository;

import android.app.Application;
import com.disney.wdpro.tangram.config.api.RemoteTangramApiClient;
import com.disney.wdpro.tangram.config.model.RemoteStructureResponse;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u0016H @¢\u0006\u0004\b\u0017\u0010\u0018J\u001e\u0010\u0019\u001a\u00020\u001a2\u0014\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u001cH\u0016J,\u0010\u001d\u001a\u00020\u001a2\u0014\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u001c2\u0006\u0010\u001e\u001a\u00020\u001fH\u0096@¢\u0006\u0002\u0010 R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\n\u001a\u00020\u00018\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006!"}, d2 = {"Lcom/disney/wdpro/tangram/config/repository/BaseRepository;", "Lcom/disney/wdpro/tangram/config/api/RemoteTangramApiClient;", "<init>", "()V", "application", "Landroid/app/Application;", "getApplication", "()Landroid/app/Application;", "setApplication", "(Landroid/app/Application;)V", "apiClient", "getApiClient", "()Lcom/disney/wdpro/tangram/config/api/RemoteTangramApiClient;", "setApiClient", "(Lcom/disney/wdpro/tangram/config/api/RemoteTangramApiClient;)V", "preload", "", "byteArray", "", "rawKey", "", "versionCode", "", "preload$tangram_release", "([BLjava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchRemoteStructure", "Lcom/disney/wdpro/tangram/config/model/RemoteStructureResponse;", "queryParams", "", "fetchRemoteStructureSync", "dispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "(Ljava/util/Map;Lkotlinx/coroutines/CoroutineDispatcher;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "tangram_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class BaseRepository implements RemoteTangramApiClient {

    @Inject
    public RemoteTangramApiClient apiClient;

    @Inject
    public Application application;

    static /* synthetic */ Object fetchRemoteStructureSync$suspendImpl(BaseRepository baseRepository, Map<String, String> map, CoroutineDispatcher coroutineDispatcher, Continuation continuation) {
        return baseRepository.getApiClient().fetchRemoteStructureSync(map, coroutineDispatcher, continuation);
    }

    public static /* synthetic */ Object preload$tangram_release$default(BaseRepository baseRepository, byte[] bArr, String str, int i, Continuation continuation, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: preload");
        }
        if ((i2 & 4) != 0) {
            i = 0;
        }
        return baseRepository.preload$tangram_release(bArr, str, i, continuation);
    }

    @Override // com.disney.wdpro.tangram.config.api.RemoteTangramApiClient
    public RemoteStructureResponse fetchRemoteStructure(Map<String, String> queryParams) {
        return getApiClient().fetchRemoteStructure(queryParams);
    }

    @Override // com.disney.wdpro.tangram.config.api.RemoteTangramApiClient
    public Object fetchRemoteStructureSync(Map<String, String> map, CoroutineDispatcher coroutineDispatcher, Continuation continuation) {
        return fetchRemoteStructureSync$suspendImpl(this, map, coroutineDispatcher, continuation);
    }

    public final RemoteTangramApiClient getApiClient() {
        RemoteTangramApiClient remoteTangramApiClient = this.apiClient;
        if (remoteTangramApiClient != null) {
            return remoteTangramApiClient;
        }
        Intrinsics.throwUninitializedPropertyAccessException("apiClient");
        return null;
    }

    public final Application getApplication() {
        Application application = this.application;
        if (application != null) {
            return application;
        }
        Intrinsics.throwUninitializedPropertyAccessException("application");
        return null;
    }

    public abstract Object preload$tangram_release(byte[] bArr, String str, int i, Continuation continuation);

    public final void setApiClient(RemoteTangramApiClient remoteTangramApiClient) {
        Intrinsics.checkNotNullParameter(remoteTangramApiClient, "<set-?>");
        this.apiClient = remoteTangramApiClient;
    }

    public final void setApplication(Application application) {
        Intrinsics.checkNotNullParameter(application, "<set-?>");
        this.application = application;
    }
}
