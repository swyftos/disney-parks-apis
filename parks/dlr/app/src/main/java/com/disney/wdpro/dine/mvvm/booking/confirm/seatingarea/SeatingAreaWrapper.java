package com.disney.wdpro.dine.mvvm.booking.confirm.seatingarea;

import java.text.SimpleDateFormat;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\b\u0010\u0006\u001a\u00020\u0003H&J\b\u0010\u0007\u001a\u00020\u0003H&J\b\u0010\b\u001a\u00020\u0003H&J\b\u0010\t\u001a\u00020\u0003H&J\b\u0010\n\u001a\u00020\u0003H&J\b\u0010\u000b\u001a\u00020\fH&J\b\u0010\r\u001a\u00020\u0003H&J\b\u0010\u000e\u001a\u00020\u0003H&J\b\u0010\u000f\u001a\u00020\u0003H&J\b\u0010\u0010\u001a\u00020\u0003H&¨\u0006\u0011À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/seatingarea/SeatingAreaWrapper;", "", "getCategoryAges10AndOlderText", "", "getCategoryAges3To9Text", "getGuestPricingSuffix", "getPricePerGuestSuffix", "categoryButtonSelectableText", "categoryButtonUnavailableText", "getBannerServiceErrorTitle", "getBannerServiceErrorMessage", "getTimeFormatter", "Ljava/text/SimpleDateFormat;", "getCategoryAreaDescription", "getDisclaimerFooter", "getFreezingOfferErrorBannerTitle", "getFreezingOfferErrorBannerMessage", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface SeatingAreaWrapper {
    @NotNull
    String categoryButtonSelectableText();

    @NotNull
    String categoryButtonUnavailableText();

    @NotNull
    String getBannerServiceErrorMessage();

    @NotNull
    String getBannerServiceErrorTitle();

    @NotNull
    String getCategoryAges10AndOlderText();

    @NotNull
    String getCategoryAges3To9Text();

    @NotNull
    String getCategoryAreaDescription();

    @NotNull
    String getDisclaimerFooter();

    @NotNull
    String getFreezingOfferErrorBannerMessage();

    @NotNull
    String getFreezingOfferErrorBannerTitle();

    @NotNull
    String getGuestPricingSuffix();

    @NotNull
    String getPricePerGuestSuffix();

    @NotNull
    SimpleDateFormat getTimeFormatter();
}
