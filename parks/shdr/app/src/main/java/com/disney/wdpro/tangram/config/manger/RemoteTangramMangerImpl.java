package com.disney.wdpro.tangram.config.manger;

import com.disney.wdpro.tangram.config.api.RemoteTangramApiClient;
import com.disney.wdpro.tangram.config.model.RemoteStructureResponse;
import java.io.IOException;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class RemoteTangramMangerImpl implements RemoteTangramManger {
    private RemoteTangramApiClient apiClient;

    @Inject
    public RemoteTangramMangerImpl(RemoteTangramApiClient remoteTangramApiClient) {
        this.apiClient = remoteTangramApiClient;
    }

    @Override // com.disney.wdpro.tangram.config.manger.RemoteTangramManger
    public RemoteTangramManger.RemoteTangramStructureEvent fetchRemoteStructure() {
        RemoteTangramManger.RemoteTangramStructureEvent remoteTangramStructureEvent = new RemoteTangramManger.RemoteTangramStructureEvent();
        try {
            RemoteStructureResponse remoteStructureResponseFetchRemoteStructure = this.apiClient.fetchRemoteStructure(null);
            if (remoteStructureResponseFetchRemoteStructure.getData() == null) {
                return remoteTangramStructureEvent;
            }
            remoteTangramStructureEvent.setResult(remoteStructureResponseFetchRemoteStructure.getData());
            return remoteTangramStructureEvent;
        } catch (IOException e) {
            remoteTangramStructureEvent.setException(e);
            return remoteTangramStructureEvent;
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.disney.wdpro.midichlorian.CacheContextModifier
    public RemoteTangramManger noCache() {
        throw new UnsupportedOperationException();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.disney.wdpro.midichlorian.CacheContextModifier
    public RemoteTangramManger preload() {
        throw new UnsupportedOperationException();
    }
}
