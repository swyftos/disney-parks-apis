package com.disney.wdpro.dine.mvvm.restaurant;

import android.content.Context;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.dine.ui.R;
import com.disney.wdpro.dine.util.DineCrashHelper;
import java.text.SimpleDateFormat;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\u000b\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/restaurant/RestaurantDetailResourceWrapperImpl;", "Lcom/disney/wdpro/dine/mvvm/restaurant/RestaurantDetailResourceWrapper;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/commons/x;", DineCrashHelper.DINE_RESERVATION_TIME, "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/commons/x;)V", "", "startTime", "endTime", "getFormattedMealPeriodSchedule", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "getGenericError", "()Ljava/lang/String;", "Landroid/content/Context;", "Lcom/disney/wdpro/commons/x;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RestaurantDetailResourceWrapperImpl implements RestaurantDetailResourceWrapper {

    @NotNull
    private final Context context;

    @NotNull
    private final x time;

    @Inject
    public RestaurantDetailResourceWrapperImpl(@NotNull Context context, @NotNull x xVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(xVar, DineCrashHelper.DINE_RESERVATION_TIME);
        this.context = context;
        this.time = xVar;
    }

    @Override // com.disney.wdpro.dine.mvvm.restaurant.RestaurantDetailResourceWrapper
    @NotNull
    public String getFormattedMealPeriodSchedule(@NotNull String startTime, @NotNull String endTime) {
        Intrinsics.checkNotNullParameter(startTime, "startTime");
        Intrinsics.checkNotNullParameter(endTime, "endTime");
        SimpleDateFormat simpleDateFormatZ = this.time.z();
        SimpleDateFormat simpleDateFormatD = this.time.D();
        String string = this.context.getString(R.string.diner_price_range, x.g(startTime, simpleDateFormatZ, simpleDateFormatD), x.g(endTime, simpleDateFormatZ, simpleDateFormatD));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dine.mvvm.restaurant.RestaurantDetailResourceWrapper
    @NotNull
    public String getGenericError() {
        String string = this.context.getString(R.string.dine_booking_search_generic_error_message);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }
}
