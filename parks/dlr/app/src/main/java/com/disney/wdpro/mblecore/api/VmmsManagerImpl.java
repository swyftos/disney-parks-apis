package com.disney.wdpro.mblecore.api;

import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/mblecore/api/VmmsManagerImpl;", "Lcom/disney/wdpro/mblecore/api/VmmsManager;", "vmmsApiClient", "Lcom/disney/wdpro/mblecore/api/VmmsApiClient;", "<init>", "(Lcom/disney/wdpro/mblecore/api/VmmsApiClient;)V", "getVmmsApiClient", "()Lcom/disney/wdpro/mblecore/api/VmmsApiClient;", "fetchTokenList", "Lcom/disney/wdpro/mblecore/api/VmmsManager$FetchTokenEvent;", "swid", "", "magic-ble-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class VmmsManagerImpl implements VmmsManager {

    @NotNull
    private final VmmsApiClient vmmsApiClient;

    @Inject
    public VmmsManagerImpl(@NotNull VmmsApiClient vmmsApiClient) {
        Intrinsics.checkNotNullParameter(vmmsApiClient, "vmmsApiClient");
        this.vmmsApiClient = vmmsApiClient;
    }

    @Override // com.disney.wdpro.mblecore.api.VmmsManager
    @NotNull
    public VmmsManager.FetchTokenEvent fetchTokenList(@NotNull String swid) {
        Intrinsics.checkNotNullParameter(swid, "swid");
        VmmsManager.FetchTokenEvent fetchTokenEvent = new VmmsManager.FetchTokenEvent();
        try {
            fetchTokenEvent.setResult(new VmmsTokenApiInvoker().fetchTokens(this.vmmsApiClient, swid));
            return fetchTokenEvent;
        } catch (Exception e) {
            fetchTokenEvent.setException(e);
            return fetchTokenEvent;
        }
    }

    @NotNull
    public final VmmsApiClient getVmmsApiClient() {
        return this.vmmsApiClient;
    }
}
