package com.disney.wdpro.tangram.dataparser;

import com.disney.wdpro.tangram.config.model.SegmentBean;
import com.disney.wdpro.tangram.core.service.ServiceManager;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public interface DataParser<C, B> {
    List<C> parseGroup(List<SegmentBean> list, ServiceManager serviceManager);

    C parseSingleGroup(SegmentBean segmentBean, ServiceManager serviceManager);
}
