package com.disney.wdpro.general_ticket_sales_ui.product.manager;

import com.disney.wdpro.base_sales_ui_lib.utils.EnumUtils;
import com.disney.wdpro.general_ticket_sales_ui.R;
import com.disney.wdpro.ticket_sales_base_lib.business.checkout.VisitDayName;
import com.google.common.base.p;
import com.google.common.base.s;
import com.google.common.collect.q1;
import java.util.EnumMap;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public class OrderConfirmationCalendarResourceBundle {
    private static final EnumMap<VisitDayName, ResourceBundle> VISIT_DAY_TO_RESOURCE_ID_MAP = createResourceMap();
    private final String nameText;
    private final ResourceBundle resourceBundle;

    private static final class ResourceBundle {
        final int calendarDrawableId;
        final int fontStyleId;
        final int legendDrawableId;

        ResourceBundle(int i, int i2, int i3) {
            this.legendDrawableId = i;
            this.calendarDrawableId = i2;
            this.fontStyleId = i3;
        }
    }

    public OrderConfirmationCalendarResourceBundle(VisitDayName visitDayName, String str) {
        s.t(str, "nameText == null");
        this.resourceBundle = VISIT_DAY_TO_RESOURCE_ID_MAP.get(visitDayName);
        this.nameText = str;
    }

    private static EnumMap<VisitDayName, ResourceBundle> createResourceMap() {
        EnumMap enumMapS = q1.s(VisitDayName.class);
        enumMapS.put(VisitDayName.BLOCKED_OUT, new ResourceBundle(R.drawable.ts_blocked_out_legend, R.drawable.ts_blocked_out_day_non_selected_params, R.style.TWDCFont_Light_B2_W));
        enumMapS.put(VisitDayName.GOOD_TO_GO, new ResourceBundle(R.drawable.ts_good_to_go_legend, R.drawable.ts_good_to_go_day_non_selected_params, R.style.TWDCFont_Light_B2_W));
        return EnumUtils.checkMapMatchToEnum(VisitDayName.class, enumMapS);
    }

    public int getCalendarDrawableId() {
        return this.resourceBundle.calendarDrawableId;
    }

    public int getFontStyle() {
        return this.resourceBundle.fontStyleId;
    }

    public int getLegendDrawableId() {
        return this.resourceBundle.legendDrawableId;
    }

    public p<String> getNameText() {
        return p.b(this.nameText);
    }
}
