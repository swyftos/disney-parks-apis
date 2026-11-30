package com.disney.wdpro.ma.orion.ui.party.common.analytics;

import com.disney.wdpro.ma.support.analytics.MAAnalyticsEventString;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsProductString;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J0\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00072\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/common/analytics/OrionPartyAnalyticsProductStringFactory;", "", "eVarBuilder", "Lcom/disney/wdpro/ma/orion/ui/party/common/analytics/OrionPartyEVarBuilder;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/party/common/analytics/OrionPartyEVarBuilder;)V", "create", "", "numOfSelectedGuests", "", "productCode", "events", "Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsEventString;", "productCategory", "eVar36Data", "Lcom/disney/wdpro/ma/orion/ui/party/common/analytics/OrionPartyEVarBuilder$OrionFlowEVar36Data;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionPartyAnalyticsProductStringFactory {
    public static final int $stable = 8;

    @NotNull
    private final OrionPartyEVarBuilder eVarBuilder;

    public OrionPartyAnalyticsProductStringFactory(@NotNull OrionPartyEVarBuilder orionPartyEVarBuilder) {
        Intrinsics.checkNotNullParameter(orionPartyEVarBuilder, "eVarBuilder");
        this.eVarBuilder = orionPartyEVarBuilder;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit create$lambda$0(MAAnalyticsEventString mAAnalyticsEventString, OrionPartyEVarBuilder.OrionFlowEVar36Data orionFlowEVar36Data, int i, OrionPartyAnalyticsProductStringFactory orionPartyAnalyticsProductStringFactory, MAAnalyticsProductString.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "$this$createProductString");
        if (mAAnalyticsEventString.toString().length() > 0) {
            builder.addEvents(mAAnalyticsEventString);
        }
        if (orionFlowEVar36Data != null) {
            builder.addConversionVar(orionPartyAnalyticsProductStringFactory.eVarBuilder.buildEVar36(orionFlowEVar36Data));
        }
        if (i > 0) {
            builder.addConversionVar(orionPartyAnalyticsProductStringFactory.eVarBuilder.buildEVar104(i));
        }
        return Unit.INSTANCE;
    }

    @NotNull
    public final String create(final int numOfSelectedGuests, @NotNull String productCode, @NotNull final MAAnalyticsEventString events, @NotNull String productCategory, @Nullable final OrionPartyEVarBuilder.OrionFlowEVar36Data eVar36Data) {
        Intrinsics.checkNotNullParameter(productCode, "productCode");
        Intrinsics.checkNotNullParameter(events, "events");
        Intrinsics.checkNotNullParameter(productCategory, "productCategory");
        return MAAnalyticsProductString.Companion.createProductString$default(MAAnalyticsProductString.Companion, productCategory, productCode, numOfSelectedGuests, (String) null, new Function1() { // from class: com.disney.wdpro.ma.orion.ui.party.common.analytics.a
            public final Object invoke(Object obj) {
                return OrionPartyAnalyticsProductStringFactory.create$lambda$0(events, eVar36Data, numOfSelectedGuests, this, (MAAnalyticsProductString.Builder) obj);
            }
        }, 8, (Object) null).toString();
    }
}
