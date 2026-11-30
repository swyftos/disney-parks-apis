package com.disney.wdpro.opp.dine.restaurant.utils;

import android.content.Context;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.R;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\b\u001a\u00020\tJ\u0006\u0010\n\u001a\u00020\tJ\u0006\u0010\u000b\u001a\u00020\tJ\u0006\u0010\f\u001a\u00020\tJ\u0006\u0010\r\u001a\u00020\tJ\u0006\u0010\u000e\u001a\u00020\tJ\u0012\u0010\u000f\u001a\u00020\t2\b\b\u0001\u0010\u0010\u001a\u00020\u0011H\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/opp/dine/restaurant/utils/AnalyticsResourceWrapper;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "getContext", "()Landroid/content/Context;", "singleUnavailabilityFormat", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "singleAvailabilityFormat", "multipleUnavailabilityFormat", "multipleAvailabilityFormat", "simplePaymentTypeWithPercentageFormat", "multiplePaymentTypeWithPercentageFormat", "getStringResource", "stringId", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AnalyticsResourceWrapper {
    public static final int $stable = 8;

    @NotNull
    private final Context context;

    @Inject
    public AnalyticsResourceWrapper(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    private final String getStringResource(int stringId) {
        String string = this.context.getString(stringId);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }

    @NotNull
    public final String multipleAvailabilityFormat() {
        return getStringResource(R.string.opp_dine_multiple_availability_format);
    }

    @NotNull
    public final String multiplePaymentTypeWithPercentageFormat() {
        return getStringResource(R.string.opp_dine_multiple_payment_type_with_percentage);
    }

    @NotNull
    public final String multipleUnavailabilityFormat() {
        return getStringResource(R.string.opp_dine_multiple_unavailability_format);
    }

    @NotNull
    public final String simplePaymentTypeWithPercentageFormat() {
        return getStringResource(R.string.opp_dine_simple_payment_type_with_percentage);
    }

    @NotNull
    public final String singleAvailabilityFormat() {
        return getStringResource(R.string.opp_dine_single_availability_format);
    }

    @NotNull
    public final String singleUnavailabilityFormat() {
        return getStringResource(R.string.opp_dine_single_unavailability_format);
    }
}
