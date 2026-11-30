package com.disney.wdpro.popup.track;

import com.disney.wdpro.hybrid_framework.ui.analytics.EasyLoginConstants;
import com.disney.wdpro.popup.model.BaseBean;
import com.disney.wdpro.popup.model.FirstTemplateBean;
import com.disney.wdpro.popup.model.ItemBean;
import com.disney.wdpro.popup.model.SecondTemplateBean;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class Track$ViewProperties extends Track$BaseProperties {
    public static final Track$ViewProperties INSTANCE = new Track$ViewProperties();

    private Track$ViewProperties() {
    }

    @Override // com.disney.wdpro.popup.track.Track$BaseProperties
    public Map build(BaseBean bean, int i) {
        Map viewProperties;
        Map viewProperties2;
        Intrinsics.checkNotNullParameter(bean, "bean");
        Map mapBuild = super.build(bean, i);
        mapBuild.put(EasyLoginConstants.KEY_IS_SUCCESS, bean.isSuccess());
        if (Intrinsics.areEqual(bean.isSuccess(), "no")) {
            mapBuild.put(EasyLoginConstants.KEY_FAIL_REASON, bean.getFailReason());
        }
        if (bean instanceof FirstTemplateBean) {
            List items = ((FirstTemplateBean) bean).getItems();
            if (items != null && (viewProperties2 = ((ItemBean) items.get(i)).getViewProperties()) != null) {
                mapBuild.putAll(viewProperties2);
                return mapBuild;
            }
        } else if ((bean instanceof SecondTemplateBean) && (viewProperties = bean.getViewProperties()) != null) {
            mapBuild.putAll(viewProperties);
        }
        return mapBuild;
    }
}
