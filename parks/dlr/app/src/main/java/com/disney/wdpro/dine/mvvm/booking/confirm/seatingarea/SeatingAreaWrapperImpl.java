package com.disney.wdpro.dine.mvvm.booking.confirm.seatingarea;

import android.content.Context;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.dine.ui.R;
import com.disney.wdpro.dine.util.DineCrashHelper;
import com.disney.wdpro.dine.util.TimeFormatUtility;
import java.text.SimpleDateFormat;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\nJ\u000f\u0010\r\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\nJ\u000f\u0010\u000e\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\nJ\u000f\u0010\u000f\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\nJ\u000f\u0010\u0010\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0010\u0010\nJ\u000f\u0010\u0011\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\nJ\u000f\u0010\u0012\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0012\u0010\nJ\u000f\u0010\u0013\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0013\u0010\nJ\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0017\u0010\nJ\u000f\u0010\u0018\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0018\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/seatingarea/SeatingAreaWrapperImpl;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/seatingarea/SeatingAreaWrapper;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/commons/x;", DineCrashHelper.DINE_RESERVATION_TIME, "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/commons/x;)V", "", "getCategoryAreaDescription", "()Ljava/lang/String;", "getDisclaimerFooter", "getCategoryAges10AndOlderText", "getCategoryAges3To9Text", "getGuestPricingSuffix", "getPricePerGuestSuffix", "categoryButtonSelectableText", "categoryButtonUnavailableText", "getBannerServiceErrorTitle", "getBannerServiceErrorMessage", "Ljava/text/SimpleDateFormat;", "getTimeFormatter", "()Ljava/text/SimpleDateFormat;", "getFreezingOfferErrorBannerTitle", "getFreezingOfferErrorBannerMessage", "Landroid/content/Context;", "Lcom/disney/wdpro/commons/x;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SeatingAreaWrapperImpl implements SeatingAreaWrapper {

    @NotNull
    private final Context context;

    @NotNull
    private final x time;

    @Inject
    public SeatingAreaWrapperImpl(@NotNull Context context, @NotNull x xVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(xVar, DineCrashHelper.DINE_RESERVATION_TIME);
        this.context = context;
        this.time = xVar;
    }

    @Override // com.disney.wdpro.dine.mvvm.booking.confirm.seatingarea.SeatingAreaWrapper
    @NotNull
    public String categoryButtonSelectableText() {
        String string = this.context.getString(R.string.dine_seating_area_category_button_selectable_label);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dine.mvvm.booking.confirm.seatingarea.SeatingAreaWrapper
    @NotNull
    public String categoryButtonUnavailableText() {
        String string = this.context.getString(R.string.dine_seating_area_category_button_unavailable_label);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dine.mvvm.booking.confirm.seatingarea.SeatingAreaWrapper
    @NotNull
    public String getBannerServiceErrorMessage() {
        String string = this.context.getString(R.string.dine_error_service_banner_message);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dine.mvvm.booking.confirm.seatingarea.SeatingAreaWrapper
    @NotNull
    public String getBannerServiceErrorTitle() {
        String string = this.context.getString(R.string.dine_error_service_banner_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dine.mvvm.booking.confirm.seatingarea.SeatingAreaWrapper
    @NotNull
    public String getCategoryAges10AndOlderText() {
        String string = this.context.getString(R.string.dine_seating_area_category_range_adult);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dine.mvvm.booking.confirm.seatingarea.SeatingAreaWrapper
    @NotNull
    public String getCategoryAges3To9Text() {
        String string = this.context.getString(R.string.dine_seating_area_category_range_child);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dine.mvvm.booking.confirm.seatingarea.SeatingAreaWrapper
    @NotNull
    public String getCategoryAreaDescription() {
        String string = this.context.getString(R.string.dine_seating_area_category_description);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dine.mvvm.booking.confirm.seatingarea.SeatingAreaWrapper
    @NotNull
    public String getDisclaimerFooter() {
        String string = this.context.getString(R.string.dine_seating_area_category_disclaimer_footer);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dine.mvvm.booking.confirm.seatingarea.SeatingAreaWrapper
    @NotNull
    public String getFreezingOfferErrorBannerMessage() {
        String string = this.context.getString(R.string.dine_error_freezing_offer_banner_message);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dine.mvvm.booking.confirm.seatingarea.SeatingAreaWrapper
    @NotNull
    public String getFreezingOfferErrorBannerTitle() {
        String string = this.context.getString(R.string.dine_error_freezing_offer_banner_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dine.mvvm.booking.confirm.seatingarea.SeatingAreaWrapper
    @NotNull
    public String getGuestPricingSuffix() {
        String string = this.context.getString(R.string.dine_seating_area_price_per_guest);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dine.mvvm.booking.confirm.seatingarea.SeatingAreaWrapper
    @NotNull
    public String getPricePerGuestSuffix() {
        String string = this.context.getString(R.string.dine_seating_area_price_per_guest_accessibility);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dine.mvvm.booking.confirm.seatingarea.SeatingAreaWrapper
    @NotNull
    public SimpleDateFormat getTimeFormatter() {
        SimpleDateFormat shortTimeFormatterBasedOnSystemSettings = TimeFormatUtility.getShortTimeFormatterBasedOnSystemSettings(this.context, this.time);
        Intrinsics.checkNotNullExpressionValue(shortTimeFormatterBasedOnSystemSettings, "getShortTimeFormatterBasedOnSystemSettings(...)");
        return shortTimeFormatterBasedOnSystemSettings;
    }
}
