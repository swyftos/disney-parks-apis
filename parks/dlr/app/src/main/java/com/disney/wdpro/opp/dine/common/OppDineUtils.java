package com.disney.wdpro.opp.dine.common;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.TextAppearanceSpan;
import com.disney.wdpro.aligator.c;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.data.services.order.model.Facility;
import com.disney.wdpro.opp.dine.data.services.order.model.FacilityMenu;
import com.disney.wdpro.opp.dine.data.services.order.wrapper.VNErrorWrapper;
import com.disney.wdpro.opp.dine.mvvm.product.model.ProductPriceModel;
import com.disney.wdpro.support.accessibility.d;
import com.google.common.base.y;
import java.io.IOException;
import java.io.InputStream;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
public class OppDineUtils {
    private static final String PRICE_DECIMAL_FORMAT_PATTERN = "$#,###0.00;-$#,##0.00";

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static OppErrorBannerData getErrorTitleAndMessageForCartOperation(VNErrorWrapper vNErrorWrapper, Resources resources, FacilityMenu facilityMenu) {
        String string;
        if (vNErrorWrapper == null || resources == null || facilityMenu == null) {
            return new OppErrorBannerData();
        }
        int errorCode = vNErrorWrapper.getErrorCode();
        String string2 = OppStringUtils.EMPTY_STRING;
        switch (errorCode) {
            case 201:
                string2 = resources.getString(R.string.opp_dine_err_banner_something_wrong_title_text);
                string = resources.getString(R.string.opp_dine_err_banner_order_disabled_msg);
                break;
            case 202:
            case 204:
                string2 = resources.getString(R.string.opp_dine_err_banner_item_not_added_title_text);
                string = vNErrorWrapper.getErrorMessage();
                break;
            case 203:
                string2 = resources.getString(R.string.opp_dine_err_banner_item_not_added_title_text);
                string = resources.getString(R.string.opp_dine_err_banner_cart_alcohol_limit_reach_msg);
                break;
            case 205:
            case 207:
                string = vNErrorWrapper.getErrorMessage();
                break;
            case 206:
                string2 = resources.getString(R.string.opp_dine_err_banner_item_not_added_title_text);
                string = resources.getString(R.string.opp_dine_err_banner_cart_max_amt_reach_msg, Float.valueOf(facilityMenu.getMaxTotalPrice() / 100.0f));
                break;
            default:
                string = OppStringUtils.EMPTY_STRING;
                break;
        }
        return new OppErrorBannerData(string2, string);
    }

    public static String getFormattedPrice(int i) {
        ProductPriceModel priceInDollarsAndCentsFormat = getPriceInDollarsAndCentsFormat(i);
        return String.format(Locale.getDefault(), "%1$d.%2$02d", Integer.valueOf(priceInDollarsAndCentsFormat.getDollars()), Integer.valueOf(priceInDollarsAndCentsFormat.getCents()));
    }

    public static String getHeaderContentDescription(Context context, String str) {
        return str == null ? OppStringUtils.EMPTY_STRING : new d(context).f(str).toString();
    }

    public static SpannableStringBuilder getHeaderStringBuilder(Context context, int i, TextAppearanceSpan textAppearanceSpan, String str) {
        SpannableString spannableString = new SpannableString(context.getString(R.string.opp_dine_cart_fragment_header_my_cart_size_text, Integer.valueOf(i)));
        spannableString.setSpan(textAppearanceSpan, 0, spannableString.length(), 33);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.append((CharSequence) spannableString);
        return spannableStringBuilder;
    }

    public static Date getMealPeriodEndTime(Facility facility, OppTimeFormatter oppTimeFormatter) {
        if (facility != null && facility.getFacilityMenu() != null) {
            String endTime = facility.getFacilityMenu().getEndTime();
            if (y.b(endTime)) {
                return null;
            }
            try {
                return oppTimeFormatter.getShortTwentyFourHoursTimeFormatterForDestination().parse(endTime);
            } catch (ParseException unused) {
            }
        }
        return null;
    }

    public static String getMealPeriodName(Facility facility) {
        return (facility == null || facility.getFacilityMenu() == null) ? OppStringUtils.EMPTY_STRING : facility.getFacilityMenu().getMealPeriodName();
    }

    public static CharSequence getMyOrdersHeaderContentDescription(Context context, int i) {
        return new d(context).a(R.string.opp_dine_cart_fragment_header_my_cart_text).m(String.valueOf(i)).f(context.getResources().getQuantityString(R.plurals.opp_dine_accessibility_item_suffix, i)).p();
    }

    public static String getPriceInDecimalFormat(int i) {
        return new DecimalFormat(PRICE_DECIMAL_FORMAT_PATTERN).format(((double) i) / 100.0d);
    }

    public static ProductPriceModel getPriceInDollarsAndCentsFormat(int i) {
        return new ProductPriceModel(i / 100, i % 100);
    }

    public static String getPriceOrDetailForCartModifier(Context context, int i) {
        if (i == 0) {
            return null;
        }
        ProductPriceModel priceInDollarsAndCentsFormat = getPriceInDollarsAndCentsFormat(i);
        return priceInDollarsAndCentsFormat.isNegativePrice() ? context.getString(R.string.opp_dine_common_price_format_negative, Integer.valueOf(priceInDollarsAndCentsFormat.getDollarsAbs()), Integer.valueOf(priceInDollarsAndCentsFormat.getCentsAbs())) : context.getString(R.string.opp_dine_common_price_format, Integer.valueOf(priceInDollarsAndCentsFormat.getDollars()), Integer.valueOf(priceInDollarsAndCentsFormat.getCents()));
    }

    public static String getStringFromInputStream(InputStream inputStream) {
        try {
            byte[] bArr = new byte[inputStream.available()];
            inputStream.read(bArr);
            inputStream.close();
            return new String(bArr, "UTF-8");
        } catch (IOException unused) {
            return null;
        }
    }

    public static boolean isUpcomingOrderState(int i) {
        return i == 1 || i == 2 || i == 3;
    }

    public static void launchBrowserForUrl(Context context, c cVar, String str) {
        if (context == null || cVar == null || y.b(str)) {
            return;
        }
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
        if (context.getPackageManager().resolveActivity(intent, 0) != null) {
            cVar.w(intent).navigate();
        }
    }

    public static int safeCastToInt(long j) {
        int i = (int) j;
        if (i == j) {
            return i;
        }
        return 0;
    }

    public static OppTime split24HourFormatTime(String str) {
        if (y.b(str)) {
            return null;
        }
        String[] strArrSplit = str.split(":");
        if (strArrSplit.length < 2) {
            return null;
        }
        try {
            return new OppTime(Integer.valueOf(strArrSplit[0]).intValue(), Integer.valueOf(strArrSplit[1]).intValue());
        } catch (NumberFormatException unused) {
            return null;
        }
    }
}
