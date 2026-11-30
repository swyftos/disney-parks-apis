package com.disney.wdpro.ma.orion.ui.pricing_segments.analytics.product_string_providers;

import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalyticsConstants;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsEventString;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsProductString;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tJ\u000e\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pricing_segments/analytics/product_string_providers/OrionPricingSegmentsScreenProductStringProvider;", "", "<init>", "()V", "getProductString", "", "partySize", "", "events", "Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsEventString;", "getEventsString", "isPrimaryIncluded", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionPricingSegmentsScreenProductStringProvider {
    public static final int $stable = 0;

    @Inject
    public OrionPricingSegmentsScreenProductStringProvider() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getEventsString$lambda$0(boolean z, MAAnalyticsEventString.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "$this$create");
        if (z) {
            builder.addEvent(OrionCommonAnalyticsConstants.EVENT_140_ACCOUNT_HOLDER_INCLUDED, "1");
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getProductString$lambda$0(MAAnalyticsEventString mAAnalyticsEventString, int i, MAAnalyticsProductString.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "$this$createProductString");
        if (mAAnalyticsEventString != null && mAAnalyticsEventString.toString().length() > 0) {
            builder.addEvents(mAAnalyticsEventString);
        }
        builder.addConversionVar("eVar104=" + i);
        return Unit.INSTANCE;
    }

    @NotNull
    public final MAAnalyticsEventString getEventsString(final boolean isPrimaryIncluded) {
        return MAAnalyticsEventString.Companion.create(new Function1() { // from class: com.disney.wdpro.ma.orion.ui.pricing_segments.analytics.product_string_providers.b
            public final Object invoke(Object obj) {
                return OrionPricingSegmentsScreenProductStringProvider.getEventsString$lambda$0(isPrimaryIncluded, (MAAnalyticsEventString.Builder) obj);
            }
        });
    }

    @NotNull
    public final String getProductString(final int partySize, @Nullable final MAAnalyticsEventString events) {
        return MAAnalyticsProductString.Companion.createProductString$default(MAAnalyticsProductString.Companion, "gplus", OrionCommonAnalyticsConstants.VALUE_ENTITLEMENT_PURCHASE_PRODUCT_CODE, partySize, (String) null, new Function1() { // from class: com.disney.wdpro.ma.orion.ui.pricing_segments.analytics.product_string_providers.a
            public final Object invoke(Object obj) {
                return OrionPricingSegmentsScreenProductStringProvider.getProductString$lambda$0(events, partySize, (MAAnalyticsProductString.Builder) obj);
            }
        }, 8, (Object) null).toString();
    }
}
