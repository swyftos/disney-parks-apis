package com.disney.wdpro.tangram.dataparser.concrete;

import android.content.Context;
import com.disney.wdpro.tangram.MVHelper;
import com.disney.wdpro.tangram.core.adapter.GroupBasicAdapter;
import com.disney.wdpro.tangram.core.service.ServiceManager;
import com.disney.wdpro.tangram.dataparser.IAdapterBuilder;
import com.disney.wdpro.tangram.structure.BaseCell;
import com.disney.wdpro.tangram.vlayout.VirtualLayoutManager;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class PojoAdapterBuilder implements IAdapterBuilder<Card, BaseCell> {
    static final /* synthetic */ boolean $assertionsDisabled = false;

    @Override // com.disney.wdpro.tangram.dataparser.IAdapterBuilder
    public GroupBasicAdapter<Card, BaseCell> newAdapter(Context context, VirtualLayoutManager virtualLayoutManager, ServiceManager serviceManager) {
        return new PojoGroupBasicAdapter(context, virtualLayoutManager, (BaseCellBinderResolver) serviceManager.getService(BaseCellBinderResolver.class), (BaseCardBinderResolver) serviceManager.getService(BaseCardBinderResolver.class), (MVHelper) serviceManager.getService(MVHelper.class));
    }
}
