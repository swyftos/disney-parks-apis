package com.disney.wdpro.popup.track;

import com.disney.wdpro.popup.model.BaseBean;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class Track$CloseProperties extends Track$BaseProperties {
    public static final Track$CloseProperties INSTANCE = new Track$CloseProperties();

    private Track$CloseProperties() {
    }

    @Override // com.disney.wdpro.popup.track.Track$BaseProperties
    public Map build(BaseBean bean, int i) {
        Intrinsics.checkNotNullParameter(bean, "bean");
        Map mapBuild = super.build(bean, i);
        Map closeProperties = bean.getCloseProperties();
        if (closeProperties != null) {
            mapBuild.putAll(closeProperties);
        }
        return mapBuild;
    }
}
