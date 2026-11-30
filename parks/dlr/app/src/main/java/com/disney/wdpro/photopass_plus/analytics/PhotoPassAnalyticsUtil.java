package com.disney.wdpro.photopass_plus.analytics;

import android.text.TextUtils;
import com.disney.wdpro.base_sales_ui_lib.fragments.TicketOptionListAdapter;
import com.disney.wdpro.httpclient.j0;
import com.disney.wdpro.ticket_sales_base_lib.ResponseEvent;
import com.disney.wdpro.ticket_sales_base_lib.business.Price;
import com.disney.wdpro.ticket_sales_base_lib.business.product.SelectedTicketProducts;
import com.google.common.base.p;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010%\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\f\u001a\u00020\u00052\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0007J\u0012\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0007J,\u0010\u0012\u001a\u00020\u00132\u0016\u0010\u0014\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00152\n\u0010\u0016\u001a\u0006\u0012\u0002\b\u00030\u0017H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u001a\u0010\u0018\u001a\u00020\u00058FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0019\u0010\u0003\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/photopass_plus/analytics/PhotoPassAnalyticsUtil;", "", "<init>", "()V", "ANALYTICS_DATE_FORMAT", "", "ANALYTICS_TIME_FORMAT", "DELIMITER", "ONE_DAY", "", "ANALYTICS_PHOTO_PASS_PRODUCT_PRICE_DEFAULT", "ANALYTICS_PHOTO_PASS_PRODUCT_ATS_DEFAULT", "getAnalyticsProductString", "selectedTicketProducts", "Lcom/disney/wdpro/ticket_sales_base_lib/business/product/SelectedTicketProducts;", "getAnalyticsProductsString", "ticketOptionListAdapter", "Lcom/disney/wdpro/base_sales_ui_lib/fragments/TicketOptionListAdapter;", "addEventDataToContext", "", "analyticsContext", "", "event", "Lcom/disney/wdpro/ticket_sales_base_lib/ResponseEvent;", "analyticsStoreName", "getAnalyticsStoreName$annotations", "getAnalyticsStoreName", "()Ljava/lang/String;", "photopass-plus_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PhotoPassAnalyticsUtil {

    @NotNull
    public static final String ANALYTICS_DATE_FORMAT = "yyyy/MM/dd";

    @NotNull
    private static final String ANALYTICS_PHOTO_PASS_PRODUCT_ATS_DEFAULT = "PP";

    @NotNull
    private static final String ANALYTICS_PHOTO_PASS_PRODUCT_PRICE_DEFAULT = "0.00";

    @NotNull
    public static final String ANALYTICS_TIME_FORMAT = "hh:mma";

    @NotNull
    private static final String DELIMITER = ",";

    @NotNull
    public static final PhotoPassAnalyticsUtil INSTANCE = new PhotoPassAnalyticsUtil();
    private static final int ONE_DAY = 1;

    private PhotoPassAnalyticsUtil() {
    }

    @JvmStatic
    public static final void addEventDataToContext(@NotNull Map<String, String> analyticsContext, @NotNull ResponseEvent<?> event) {
        Intrinsics.checkNotNullParameter(analyticsContext, "analyticsContext");
        Intrinsics.checkNotNullParameter(event, "event");
        j0 throwable = event.getThrowable();
        if (throwable == null || !(throwable instanceof j0)) {
            return;
        }
        analyticsContext.put(PhotoPassAnalyticsConstants.PHOTO_PASS_KEY_ERROR_STATUS_CODE, String.valueOf(throwable.getStatusCode()));
    }

    @JvmStatic
    @NotNull
    public static final String getAnalyticsProductString(@Nullable SelectedTicketProducts selectedTicketProducts) {
        Price price;
        StringBuilder sb = new StringBuilder();
        if (selectedTicketProducts != null) {
            p combinedTotal = selectedTicketProducts.getCombinedTotal();
            int numberOfAllAgesTickets = selectedTicketProducts.getNumberOfAllAgesTickets();
            if (numberOfAllAgesTickets > 0) {
                String str = (String) selectedTicketProducts.getAllAgesATSCode().h();
                BigDecimal value = (combinedTotal == null || (price = (Price) combinedTotal.c()) == null) ? null : price.getValue();
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String str2 = String.format(PhotoPassAnalyticsConstants.PHOTO_PASS_VALUE_PRODUCT_STRING, Arrays.copyOf(new Object[]{str, Integer.valueOf(numberOfAllAgesTickets), value}, 3));
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                sb.append(str2);
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @JvmStatic
    @NotNull
    public static final String getAnalyticsProductsString(@Nullable TicketOptionListAdapter ticketOptionListAdapter) {
        StringBuilder sb = new StringBuilder();
        if (ticketOptionListAdapter == null || ticketOptionListAdapter.isEmpty()) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format(PhotoPassAnalyticsConstants.PHOTO_PASS_VALUE_PRODUCT_STRING, Arrays.copyOf(new Object[]{ANALYTICS_PHOTO_PASS_PRODUCT_ATS_DEFAULT, 1, ANALYTICS_PHOTO_PASS_PRODUCT_PRICE_DEFAULT}, 3));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            sb.append(str);
        } else {
            ArrayList arrayList = new ArrayList();
            int count = ticketOptionListAdapter.getCount();
            for (int i = 0; i < count; i++) {
                arrayList.add(getAnalyticsProductString((SelectedTicketProducts) ticketOptionListAdapter.getItem(i)));
            }
            sb.append(TextUtils.join(DELIMITER, arrayList));
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @NotNull
    public static final String getAnalyticsStoreName() {
        return PhotoPassAnalyticsConstants.PHOTO_PASS_VALUE_STORE;
    }

    @JvmStatic
    public static /* synthetic */ void getAnalyticsStoreName$annotations() {
    }
}
