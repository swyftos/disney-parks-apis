package com.disney.wdpro.bookingservices.utils;

import com.disney.wdpro.commerce_hybrid_ui.dine.activities.DineHybridActivity;
import com.disney.wdpro.commons.x;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/bookingservices/utils/ServiceDateFormatter;", "", "Lcom/disney/wdpro/commons/x;", "serviceTime", "<init>", "(Lcom/disney/wdpro/commons/x;)V", "Ljava/util/Calendar;", DineHybridActivity.BUNDLE_DATE, "", "getZuluDateStringForServiceRequest", "(Ljava/util/Calendar;)Ljava/lang/String;", "Lcom/disney/wdpro/commons/x;", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ServiceDateFormatter {

    @NotNull
    private final x serviceTime;

    @Inject
    public ServiceDateFormatter(@NotNull x xVar) {
        Intrinsics.checkNotNullParameter(xVar, "serviceTime");
        this.serviceTime = xVar;
    }

    @NotNull
    public final String getZuluDateStringForServiceRequest(@NotNull Calendar date) {
        Intrinsics.checkNotNullParameter(date, DineHybridActivity.BUNDLE_DATE);
        SimpleDateFormat simpleDateFormatG = this.serviceTime.G();
        simpleDateFormatG.setTimeZone(date.getTimeZone());
        String str = simpleDateFormatG.format(date.getTime());
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }
}
