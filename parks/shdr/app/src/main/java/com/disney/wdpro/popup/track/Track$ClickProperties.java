package com.disney.wdpro.popup.track;

import com.disney.wdpro.popup.model.BaseBean;
import com.disney.wdpro.popup.model.FirstTemplateBean;
import com.disney.wdpro.popup.model.FourTemplateBean;
import com.disney.wdpro.popup.model.ItemBean;
import com.disney.wdpro.popup.model.SecondTemplateBean;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class Track$ClickProperties extends Track$BaseProperties {
    public static final Track$ClickProperties INSTANCE = new Track$ClickProperties();

    private Track$ClickProperties() {
    }

    @Override // com.disney.wdpro.popup.track.Track$BaseProperties
    public Map build(BaseBean bean, int i) {
        Map thirdButtonClickProperties;
        Intrinsics.checkNotNullParameter(bean, "bean");
        Map mapBuild = super.build(bean, i);
        if (bean instanceof FirstTemplateBean) {
            List items = ((FirstTemplateBean) bean).getItems();
            if (items != null) {
                ItemBean itemBean = (ItemBean) items.get(i);
                Map clickProperties = itemBean.getClickProperties();
                if (clickProperties != null) {
                    mapBuild.putAll(clickProperties);
                }
                mapBuild.put("msg_element_type", itemBean.getType());
                mapBuild.put("msg_element_content", itemBean.getId());
                mapBuild.put("msg_element_action", itemBean.getAction());
                return mapBuild;
            }
        } else {
            if (bean instanceof SecondTemplateBean) {
                SecondTemplateBean secondTemplateBean = (SecondTemplateBean) bean;
                Map clickProperties2 = secondTemplateBean.getClickProperties();
                if (clickProperties2 != null) {
                    mapBuild.putAll(clickProperties2);
                }
                mapBuild.put("msg_element_type", secondTemplateBean.getType());
                mapBuild.put("msg_element_content", secondTemplateBean.getImageName());
                mapBuild.put("msg_element_action", secondTemplateBean.getAction());
                return mapBuild;
            }
            if (bean instanceof FourTemplateBean) {
                if (i == 0) {
                    Map firstButtonClickProperties = ((FourTemplateBean) bean).getFirstButtonClickProperties();
                    if (firstButtonClickProperties != null) {
                        mapBuild.putAll(firstButtonClickProperties);
                    }
                } else if (i == 1) {
                    Map secondButtonClickProperties = ((FourTemplateBean) bean).getSecondButtonClickProperties();
                    if (secondButtonClickProperties != null) {
                        mapBuild.putAll(secondButtonClickProperties);
                    }
                } else if (i == 2 && (thirdButtonClickProperties = ((FourTemplateBean) bean).getThirdButtonClickProperties()) != null) {
                    mapBuild.putAll(thirdButtonClickProperties);
                }
                FourTemplateBean fourTemplateBean = (FourTemplateBean) bean;
                mapBuild.put("msg_element_type", fourTemplateBean.getType());
                mapBuild.put("msg_element_action", fourTemplateBean.getAction());
                String firstButtonTitle = fourTemplateBean.getFirstButtonTitle();
                int i2 = (firstButtonTitle == null || firstButtonTitle.length() == 0) ? 0 : 1;
                String secondButtonTitle = fourTemplateBean.getSecondButtonTitle();
                if (secondButtonTitle != null && secondButtonTitle.length() != 0) {
                    i2++;
                }
                String thirdButtonTitle = fourTemplateBean.getThirdButtonTitle();
                if (thirdButtonTitle != null && thirdButtonTitle.length() != 0) {
                    i2++;
                }
                mapBuild.put("msg_element_number", String.valueOf(i2));
            }
        }
        return mapBuild;
    }
}
