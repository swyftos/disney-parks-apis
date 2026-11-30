package com.disney.wdpro.dine.mvvm.modify;

import android.content.Context;
import com.disney.wdpro.dine.ui.R;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\b\u001a\u00020\tJ\u0006\u0010\n\u001a\u00020\u000bJ\u0006\u0010\f\u001a\u00020\u000bJ\u0006\u0010\r\u001a\u00020\u000bJ\u0006\u0010\u000e\u001a\u00020\u000bJ\u0006\u0010\u000f\u001a\u00020\u000bJ\u000e\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\tJ\u000e\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\tJ\u0006\u0010\u0014\u001a\u00020\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/modify/ModifyReservationActivityResources;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "getContext", "()Landroid/content/Context;", "getEmptySpaceHeight", "", "getBannerServiceErrorTitle", "", "getBannerServiceErrorMessage", "getWarningSameDayRuleTitle", "getWarningPrefix", "getWarningMealPeriodRuleTitle", "getUnavailableAddOnsHeader", "numUnavailableAddOns", "getAvailableAddOnsHeader", "numAvailableAddOns", "getNotSoFastTitle", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ModifyReservationActivityResources {

    @NotNull
    private final Context context;

    @Inject
    public ModifyReservationActivityResources(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    @NotNull
    public final String getAvailableAddOnsHeader(int numAvailableAddOns) {
        String string = this.context.getString(R.string.dine_add_on_not_so_fast_available_add_ons_header, Integer.valueOf(numAvailableAddOns));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @NotNull
    public final String getBannerServiceErrorMessage() {
        String string = this.context.getString(R.string.dine_error_service_banner_message);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @NotNull
    public final String getBannerServiceErrorTitle() {
        String string = this.context.getString(R.string.dine_error_service_banner_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }

    public final int getEmptySpaceHeight() {
        return this.context.getResources().getDimensionPixelSize(R.dimen.margin_xlarge);
    }

    @NotNull
    public final String getNotSoFastTitle() {
        String string = this.context.getString(R.string.dine_add_on_not_so_fast_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @NotNull
    public final String getUnavailableAddOnsHeader(int numUnavailableAddOns) {
        String string = this.context.getString(R.string.dine_add_on_not_so_fast_unavailable_add_ons_header, Integer.valueOf(numUnavailableAddOns));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @NotNull
    public final String getWarningMealPeriodRuleTitle() {
        String string = this.context.getString(R.string.dine_add_on_not_so_fast_warning_title_meal_period);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @NotNull
    public final String getWarningPrefix() {
        String string = this.context.getString(R.string.accessibility_alert_prefix);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @NotNull
    public final String getWarningSameDayRuleTitle() {
        String string = this.context.getString(R.string.dine_add_on_not_so_fast_warning_title_same_day);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }
}
