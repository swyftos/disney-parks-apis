package com.disney.wdpro.sag.util;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import com.disney.wdpro.fnb.commons.util.h;
import com.disney.wdpro.sag.data.service.metadata.util.ServicesConstants;
import com.disney.wdpro.service.model.ProfileEnvironment;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.LongRange;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000P\n\u0000\n\u0002\u0010\u000e\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\f\u0010\u0003\u001a\u00020\u0001*\u0004\u0018\u00010\u0004\u001a \u0010\u0005\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\n\u001a-\u0010\u000b\u001a\u00020\f*\u00020\r2!\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\f0\u000f\u001a\n\u0010\u0013\u001a\u00020\u0014*\u00020\u0015\u001a\f\u0010\u0016\u001a\u00020\u0014*\u0004\u0018\u00010\u0017\u001a\n\u0010\u0018\u001a\u00020\u0001*\u00020\u0019¨\u0006\u001a"}, d2 = {"formatMonthDayYearDate", "", "", "toStringOrEmpty", "", "convertToLongRange", "Lkotlin/ranges/ClosedFloatingPointRange;", "", "valueToConvert", "targetRange", "Lkotlin/ranges/LongRange;", "onAccessibilityDelegateFocusedEvent", "", "Landroid/view/View;", "onAccessibilityViewFocused", "Lkotlin/Function1;", "Lkotlin/ParameterName;", ServicesConstants.NAME, "view", "isPreciseLocationEnabled", "", "", "isLocationPermissionTotallyDisabled", "Landroid/content/Context;", "getSiteOrEmpty", "Lcom/disney/wdpro/service/model/ProfileEnvironment;", "scan-and-go-lib_release"}, k = ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class ScanAndGoUtilsKt {
    public static final long convertToLongRange(@NotNull ClosedFloatingPointRange<Float> closedFloatingPointRange, float f, @NotNull LongRange longRange) {
        Intrinsics.checkNotNullParameter(closedFloatingPointRange, "<this>");
        Intrinsics.checkNotNullParameter(longRange, "targetRange");
        return (long) (((f / (((Number) closedFloatingPointRange.getEndInclusive()).floatValue() - ((Number) closedFloatingPointRange.getStart()).floatValue())) * (longRange.getLast() - longRange.getFirst())) + longRange.getFirst());
    }

    @NotNull
    public static final String formatMonthDayYearDate(long j) {
        String str = new SimpleDateFormat(ScanAndGoConstantsKt.MONTH_DAY_YEAR_DATE_PATTERN, Locale.US).format(new Date(j));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    @NotNull
    public static final String getSiteOrEmpty(@NotNull ProfileEnvironment profileEnvironment) {
        Intrinsics.checkNotNullParameter(profileEnvironment, "<this>");
        String site = profileEnvironment.getSite();
        return site == null ? "" : site;
    }

    public static final boolean isLocationPermissionTotallyDisabled(@Nullable Context context) {
        return (h.c(context, "android.permission.ACCESS_FINE_LOCATION") || h.c(context, "android.permission.ACCESS_COARSE_LOCATION")) ? false : true;
    }

    public static final boolean isPreciseLocationEnabled(@NotNull int[] iArr) {
        Intrinsics.checkNotNullParameter(iArr, "<this>");
        return !ArraysKt.contains(iArr, -1);
    }

    public static final void onAccessibilityDelegateFocusedEvent(@NotNull View view, @NotNull final Function1<? super View, Unit> function1) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(function1, "onAccessibilityViewFocused");
        view.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.disney.wdpro.sag.util.ScanAndGoUtilsKt.onAccessibilityDelegateFocusedEvent.1
            @Override // android.view.View.AccessibilityDelegate
            public boolean onRequestSendAccessibilityEvent(ViewGroup host, View child, AccessibilityEvent event) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(child, "child");
                Intrinsics.checkNotNullParameter(event, "event");
                if (event.getEventType() == 32768) {
                    function1.invoke(child);
                }
                return super.onRequestSendAccessibilityEvent(host, child, event);
            }
        });
    }

    @NotNull
    public static final String toStringOrEmpty(@Nullable Object obj) {
        String string;
        return (obj == null || (string = obj.toString()) == null) ? "" : string;
    }
}
