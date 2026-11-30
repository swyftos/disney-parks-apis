package com.disney.wdpro.tangram.dataparser;

import android.content.Context;
import com.disney.wdpro.tangram.core.adapter.GroupBasicAdapter;
import com.disney.wdpro.tangram.core.service.ServiceManager;
import com.disney.wdpro.tangram.vlayout.VirtualLayoutManager;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public interface IAdapterBuilder<C, B> {
    GroupBasicAdapter<C, B> newAdapter(Context context, VirtualLayoutManager virtualLayoutManager, ServiceManager serviceManager);
}
