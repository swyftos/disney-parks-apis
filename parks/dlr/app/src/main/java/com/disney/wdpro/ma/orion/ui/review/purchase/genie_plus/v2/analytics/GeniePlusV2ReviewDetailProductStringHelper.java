package com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.analytics;

import com.disney.wdpro.ma.support.analytics.MAAnalyticsEventString;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsProductString;
import com.disney.wdpro.ma.support.time.DateTimeFormatterPatterns;
import java.time.LocalDate;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J6\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0005J\u000e\u0010\u000f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u0005J6\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0005J\u000e\u0010\u0011\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u0005¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/analytics/GeniePlusV2ReviewDetailProductStringHelper;", "", "<init>", "()V", "getCloseDialogFlowProductString", "", "numberOfUnits", "", "events", "Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsEventString;", "availDate", "Ljava/time/LocalDate;", "searchWindowDays", "productId", "price", "getCloseDialogFlowEventString", "getRemoveDialogFlowProductString", "getRemoveDialogFlowEventString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class GeniePlusV2ReviewDetailProductStringHelper {
    public static final int $stable = 0;

    @Inject
    public GeniePlusV2ReviewDetailProductStringHelper() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getCloseDialogFlowEventString$lambda$0(String str, MAAnalyticsEventString.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "$this$create");
        if (str.length() > 0) {
            builder.addEvent("event276", str);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getCloseDialogFlowProductString$lambda$0(MAAnalyticsEventString mAAnalyticsEventString, int i, String str, LocalDate localDate, MAAnalyticsProductString.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "$this$createProductString");
        if (mAAnalyticsEventString.toString().length() > 0) {
            builder.addEvents(mAAnalyticsEventString);
        }
        builder.addConversionVar("eVar104=" + i);
        builder.addConversionVar("eVar17=" + str);
        builder.addConversionVar("eVar18=" + localDate.format(DateTimeFormatterPatterns.INSTANCE.getMonthDayYearWithSlashesPattern()));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getRemoveDialogFlowEventString$lambda$0(String str, MAAnalyticsEventString.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "$this$create");
        if (str.length() > 0) {
            builder.addEvent("event276", str);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getRemoveDialogFlowProductString$lambda$0(MAAnalyticsEventString mAAnalyticsEventString, int i, String str, LocalDate localDate, MAAnalyticsProductString.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "$this$createProductString");
        if (mAAnalyticsEventString.toString().length() > 0) {
            builder.addEvents(mAAnalyticsEventString);
        }
        builder.addConversionVar("eVar104=" + i);
        builder.addConversionVar("eVar17=" + str);
        builder.addConversionVar("eVar18=" + localDate.format(DateTimeFormatterPatterns.INSTANCE.getMonthDayYearWithSlashesPattern()));
        return Unit.INSTANCE;
    }

    @NotNull
    public final MAAnalyticsEventString getCloseDialogFlowEventString(@NotNull final String price) {
        Intrinsics.checkNotNullParameter(price, "price");
        return MAAnalyticsEventString.Companion.create(new Function1() { // from class: com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.analytics.f
            public final Object invoke(Object obj) {
                return GeniePlusV2ReviewDetailProductStringHelper.getCloseDialogFlowEventString$lambda$0(price, (MAAnalyticsEventString.Builder) obj);
            }
        });
    }

    @NotNull
    public final String getCloseDialogFlowProductString(final int numberOfUnits, @NotNull final MAAnalyticsEventString events, @NotNull final LocalDate availDate, @NotNull final String searchWindowDays, @NotNull String productId, @NotNull String price) {
        Intrinsics.checkNotNullParameter(events, "events");
        Intrinsics.checkNotNullParameter(availDate, "availDate");
        Intrinsics.checkNotNullParameter(searchWindowDays, "searchWindowDays");
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(price, "price");
        return MAAnalyticsProductString.Companion.createProductString("gplus", productId, numberOfUnits, price, new Function1() { // from class: com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.analytics.g
            public final Object invoke(Object obj) {
                return GeniePlusV2ReviewDetailProductStringHelper.getCloseDialogFlowProductString$lambda$0(events, numberOfUnits, searchWindowDays, availDate, (MAAnalyticsProductString.Builder) obj);
            }
        }).toString();
    }

    @NotNull
    public final MAAnalyticsEventString getRemoveDialogFlowEventString(@NotNull final String price) {
        Intrinsics.checkNotNullParameter(price, "price");
        return MAAnalyticsEventString.Companion.create(new Function1() { // from class: com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.analytics.d
            public final Object invoke(Object obj) {
                return GeniePlusV2ReviewDetailProductStringHelper.getRemoveDialogFlowEventString$lambda$0(price, (MAAnalyticsEventString.Builder) obj);
            }
        });
    }

    @NotNull
    public final String getRemoveDialogFlowProductString(final int numberOfUnits, @NotNull final MAAnalyticsEventString events, @NotNull final LocalDate availDate, @NotNull final String searchWindowDays, @NotNull String productId, @NotNull String price) {
        Intrinsics.checkNotNullParameter(events, "events");
        Intrinsics.checkNotNullParameter(availDate, "availDate");
        Intrinsics.checkNotNullParameter(searchWindowDays, "searchWindowDays");
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(price, "price");
        return MAAnalyticsProductString.Companion.createProductString("gplus", productId, numberOfUnits, price, new Function1() { // from class: com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.analytics.e
            public final Object invoke(Object obj) {
                return GeniePlusV2ReviewDetailProductStringHelper.getRemoveDialogFlowProductString$lambda$0(events, numberOfUnits, searchWindowDays, availDate, (MAAnalyticsProductString.Builder) obj);
            }
        }).toString();
    }
}
