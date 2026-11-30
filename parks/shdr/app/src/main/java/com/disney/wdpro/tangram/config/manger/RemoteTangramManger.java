package com.disney.wdpro.tangram.config.manger;

import com.disney.wdpro.commons.ResponseEvent;
import com.disney.wdpro.midichlorian.CacheContextModifier;
import com.disney.wdpro.midichlorian.annotations.UIEvent;
import com.disney.wdpro.tangram.config.model.RemoteStructureBean;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public interface RemoteTangramManger extends CacheContextModifier<RemoteTangramManger> {

    public static class RemoteTangramStructureEvent extends ResponseEvent<RemoteStructureBean> {
    }

    @UIEvent
    RemoteTangramStructureEvent fetchRemoteStructure();
}
