package com.disney.wdpro.photopasslib.ezprint.manager;

import com.disney.wdpro.photopass.services.apiclient.EZPrintsUrlApiClient;
import com.disney.wdpro.photopasscommons.ext.m;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/photopasslib/ezprint/manager/EZPrintsUrlManagerImpl;", "Lcom/disney/wdpro/photopasslib/ezprint/manager/EZPrintsUrlManager;", "Lcom/disney/wdpro/photopass/services/apiclient/EZPrintsUrlApiClient;", "apiClient", "<init>", "(Lcom/disney/wdpro/photopass/services/apiclient/EZPrintsUrlApiClient;)V", "Lcom/disney/wdpro/photopasscommons/ext/m;", "", "fetchEID", "()Lcom/disney/wdpro/photopasscommons/ext/m;", "Lcom/disney/wdpro/photopass/services/apiclient/EZPrintsUrlApiClient;", "getApiClient", "()Lcom/disney/wdpro/photopass/services/apiclient/EZPrintsUrlApiClient;", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class EZPrintsUrlManagerImpl implements EZPrintsUrlManager {
    public static final int $stable = 8;

    @NotNull
    private final EZPrintsUrlApiClient apiClient;

    @Inject
    public EZPrintsUrlManagerImpl(@NotNull EZPrintsUrlApiClient eZPrintsUrlApiClient) {
        Intrinsics.checkNotNullParameter(eZPrintsUrlApiClient, "apiClient");
        this.apiClient = eZPrintsUrlApiClient;
    }

    @Override // com.disney.wdpro.photopasslib.ezprint.manager.EZPrintsUrlManager
    @NotNull
    public m<String> fetchEID() {
        try {
            return new m.c(this.apiClient.fetchEID());
        } catch (Throwable th) {
            th.getMessage();
            return new m.a((Object) null, th, 1, (DefaultConstructorMarker) null);
        }
    }

    @NotNull
    public final EZPrintsUrlApiClient getApiClient() {
        return this.apiClient;
    }
}
