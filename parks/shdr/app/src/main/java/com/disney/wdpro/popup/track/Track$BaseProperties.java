package com.disney.wdpro.popup.track;

import com.disney.wdpro.popup.model.BaseBean;
import com.disney.wdpro.popup.model.FirstTemplateBean;
import com.disney.wdpro.popup.model.FourTemplateBean;
import com.disney.wdpro.popup.model.ItemBean;
import com.disney.wdpro.popup.model.SecondTemplateBean;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public abstract class Track$BaseProperties {
    public static /* synthetic */ Map build$default(Track$BaseProperties track$BaseProperties, BaseBean baseBean, int i, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: build");
        }
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return track$BaseProperties.build(baseBean, i);
    }

    public Map build(BaseBean bean, int i) {
        Intrinsics.checkNotNullParameter(bean, "bean");
        Map mapMutableMapOf = MapsKt.mutableMapOf(TuplesKt.to("plan_name", bean.getId()), TuplesKt.to("popup_template_name", bean.getTemplate()), TuplesKt.to("plan_id", bean.getPlanId()), TuplesKt.to("channel_category", bean.getChannelCategory()));
        if (bean instanceof FirstTemplateBean) {
            List items = ((FirstTemplateBean) bean).getItems();
            if (items != null) {
                ItemBean itemBean = (ItemBean) items.get(i);
                mapMutableMapOf.put("msg_content", itemBean.getId());
                mapMutableMapOf.put("msg_image_url", itemBean.getImage());
                mapMutableMapOf.put("msg_element_number", String.valueOf(items.size()));
                mapMutableMapOf.put("msg_element_order", String.valueOf(i + 1));
                return mapMutableMapOf;
            }
        } else {
            if (bean instanceof SecondTemplateBean) {
                SecondTemplateBean secondTemplateBean = (SecondTemplateBean) bean;
                mapMutableMapOf.put("msg_content", secondTemplateBean.getImageName());
                mapMutableMapOf.put("msg_image_url", secondTemplateBean.getBgImg());
                return mapMutableMapOf;
            }
            if (bean instanceof FourTemplateBean) {
                FourTemplateBean fourTemplateBean = (FourTemplateBean) bean;
                String title = fourTemplateBean.getTitle();
                if (title != null && title.length() != 0) {
                    mapMutableMapOf.put("msg_content", fourTemplateBean.getTitle());
                    return mapMutableMapOf;
                }
                String text = fourTemplateBean.getText();
                if (text != null && text.length() != 0) {
                    mapMutableMapOf.put("msg_content", fourTemplateBean.getText());
                }
            }
        }
        return mapMutableMapOf;
    }
}
