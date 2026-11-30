package com.disney.wdpro.ticketcommerce.ui.util;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.a;
import androidx.core.widget.i;
import com.disney.wdpro.ticketcommerce.R;
import com.disney.wdpro.ticketcommerce.mvp.models.AgeGroup;
import com.disney.wdpro.ticketcommerce.ui.model.PricePerCountItem;
import com.disney.wdpro.ticketcommerce.ui.model.UpgradeItem;
import java.math.BigDecimal;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes28.dex */
public final class TicketCustomizationUtils {
    private static final int SIZE_TWO = 2;

    /* JADX INFO: renamed from: com.disney.wdpro.ticketcommerce.ui.util.TicketCustomizationUtils$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$disney$wdpro$ticketcommerce$mvp$models$AgeGroup;

        static {
            int[] iArr = new int[AgeGroup.values().length];
            $SwitchMap$com$disney$wdpro$ticketcommerce$mvp$models$AgeGroup = iArr;
            try {
                iArr[AgeGroup.CHILD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$disney$wdpro$ticketcommerce$mvp$models$AgeGroup[AgeGroup.ADULT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    private TicketCustomizationUtils() {
    }

    public static boolean areAgeGroupsSamePrice(UpgradeItem upgradeItem) {
        List<PricePerCountItem> pricePerCountItems = upgradeItem.getPricePerCountItems();
        if (pricePerCountItems.size() < 2) {
            return false;
        }
        BigDecimal price = pricePerCountItems.get(0).getPrice();
        Iterator<PricePerCountItem> it = pricePerCountItems.iterator();
        while (it.hasNext()) {
            if (!price.equals(it.next().getPrice())) {
                return false;
            }
        }
        return true;
    }

    public static String buildPricePerCountText(Context context, PricePerCountItem pricePerCountItem) {
        return context.getString(R.string.ticket_configure_selected_ticket_age_group, Integer.valueOf(pricePerCountItem.getCount()), AnonymousClass1.$SwitchMap$com$disney$wdpro$ticketcommerce$mvp$models$AgeGroup[pricePerCountItem.getAgeGroup().ordinal()] != 1 ? context.getString(R.string.adult_age_group_text) : context.getString(R.string.child_age_group_text), pricePerCountItem.getFormattedPrice());
    }

    public static String buildPricePerCountTextForSamePrice(Context context, PricePerCountItem pricePerCountItem) {
        return context.getString(R.string.ticket_configure_selected_ticket_age_group_same_price, pricePerCountItem.getFormattedPrice());
    }

    public static String buildPriceText(Context context, UpgradeItem upgradeItem) {
        return upgradeItem.getPrice() != null ? context.getString(R.string.ticket_sales_price_plus, upgradeItem.getFormattedPrice()) : context.getString(R.string.ticket_sales_price_zero);
    }

    public static TextView createPartyMixPriceInfoTv(Context context, String str) {
        TextView textView = new TextView(context);
        textView.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        textView.setText(str);
        i.n(textView, R.style.TWDCFont_Light_B2);
        textView.setTextColor(a.getColor(context, R.color.snowball_active_grey));
        return textView;
    }
}
