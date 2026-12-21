package com.disney.wdpro.mblecore.api;

import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VmmsManagerImpl.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/mblecore/api/VmmsManagerImpl;", "Lcom/disney/wdpro/mblecore/api/VmmsManager;", "Lcom/disney/wdpro/mblecore/api/VmmsApiClient;", "vmmsApiClient", "<init>", "(Lcom/disney/wdpro/mblecore/api/VmmsApiClient;)V", "", "swid", "Lcom/disney/wdpro/mblecore/api/VmmsManager$FetchTokenEvent;", "fetchTokenList", "(Ljava/lang/String;)Lcom/disney/wdpro/mblecore/api/VmmsManager$FetchTokenEvent;", "Lcom/disney/wdpro/mblecore/api/VmmsApiClient;", "getVmmsApiClient", "()Lcom/disney/wdpro/mblecore/api/VmmsApiClient;", "magic-ble-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class VmmsManagerImpl implements VmmsManager {
    private final VmmsApiClient vmmsApiClient;

    @Inject
    public VmmsManagerImpl(VmmsApiClient vmmsApiClient) {
        Intrinsics.checkNotNullParameter(vmmsApiClient, "vmmsApiClient");
        this.vmmsApiClient = vmmsApiClient;
    }

    @Override // com.disney.wdpro.mblecore.api.VmmsManager
    public VmmsManager.FetchTokenEvent fetchTokenList(String swid) {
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
}
