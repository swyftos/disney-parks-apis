package com.disney.wdpro.base_sales_ui_lib.utils;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;
import android.text.style.RelativeSizeSpan;
import com.disney.wdpro.apcommerce.util.APCommerceConstants;
import com.disney.wdpro.base_sales_ui_lib.R;
import com.disney.wdpro.ticket_sales_base_lib.business.Price;
import java.text.NumberFormat;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class DisplayPriceFormatter {
    private static final double BASELINE_FACTOR = 2.7d;
    private static final float DECIMAL_NUMBER_PROPORTION = 0.5f;
    private static final float HIDE_CHARACTER_PROPORTION = 0.1f;
    private static final int POINT_CHARACTER_START_POSITION = 1;

    public static class RaisedSpan extends MetricAffectingSpan {
        private final double baselineShiftFactor;

        public RaisedSpan(double d) {
            this.baselineShiftFactor = d;
        }

        @Override // android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) {
            textPaint.baselineShift += (int) (((double) textPaint.ascent()) / this.baselineShiftFactor);
        }

        @Override // android.text.style.MetricAffectingSpan
        public void updateMeasureState(TextPaint textPaint) {
            textPaint.baselineShift += (int) (((double) textPaint.ascent()) / this.baselineShiftFactor);
        }
    }

    private DisplayPriceFormatter() {
        throw new UnsupportedOperationException("Not instantiable class.");
    }

    public static String formatAccessibilityPrice(Price price, Context context) {
        String str;
        if (!price.getCurrency().getCurrencyCode().equals("USD")) {
            return price.getDisplayPrice();
        }
        NumberFormat numberInstance = NumberFormat.getNumberInstance();
        numberInstance.setMinimumFractionDigits(price.getCurrency().getDefaultFractionDigits());
        String[] strArrSplit = numberInstance.format(price.getValue()).split(APCommerceConstants.POINT_SPLIT);
        int i = Integer.parseInt(strArrSplit[1].trim());
        if (i == 0) {
            str = "";
        } else {
            str = strArrSplit[1] + context.getResources().getQuantityString(R.plurals.cents, i);
        }
        return context.getString(R.string.ticket_sales_cd_usd_name, strArrSplit[0], str);
    }

    public static SpannableString formatDisplayPrice(Price price) {
        return formatDisplayPrice(price, price.getDisplayPrice());
    }

    public static SpannableString formatDisplayPriceAndExtraText(Price price, String str) {
        return formatDisplayPrice(price, price.getDisplayPrice() + str);
    }

    private static SpannableString formatDisplayPrice(Price price, String str) {
        SpannableString spannableString;
        if (price.getCurrency().getCurrencyCode().equals("USD") || price.getCurrency().getCurrencyCode().equals("CNY")) {
            spannableString = new SpannableString(str);
            int iIndexOf = str.indexOf(APCommerceConstants.POINT);
            spannableString.setSpan(new RaisedSpan(BASELINE_FACTOR), iIndexOf, str.length(), 33);
            spannableString.setSpan(new RelativeSizeSpan(DECIMAL_NUMBER_PROPORTION), iIndexOf, str.length(), 33);
            spannableString.setSpan(new RelativeSizeSpan(HIDE_CHARACTER_PROPORTION), iIndexOf, iIndexOf + 1, 33);
        } else {
            spannableString = null;
        }
        return spannableString == null ? new SpannableString(str) : spannableString;
    }
}
