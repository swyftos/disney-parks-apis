package com.disney.wdpro.opp.dine.review.util;

import android.content.Context;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.campaign.model.OppOrderCampaign;
import com.disney.wdpro.opp.dine.data.services.order.model.OppOrder;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.util.OppOrderUtils;
import java.util.Arrays;
import java.util.Locale;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/opp/dine/review/util/OppOrderNotificationBuilderImpl;", "Lcom/disney/wdpro/opp/dine/review/util/OppOrderNotificationBuilder;", "Lcom/disney/wdpro/commons/x;", "time", "Landroid/content/Context;", "context", "<init>", "(Lcom/disney/wdpro/commons/x;Landroid/content/Context;)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "facilityName", "getNotificationBodyValue", "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;", "oppOrder", "Lcom/disney/wdpro/opp/dine/review/util/OppArrivalWindowTimeInfo;", "arrivalWindowTimeInfo", "Lcom/disney/wdpro/opp/dine/campaign/model/OppOrderCampaign;", "buildImHereCampaign", "(Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;Lcom/disney/wdpro/opp/dine/review/util/OppArrivalWindowTimeInfo;)Lcom/disney/wdpro/opp/dine/campaign/model/OppOrderCampaign;", "Lcom/disney/wdpro/commons/x;", "notificationHeaderValue", "Ljava/lang/String;", "notificationBodyFormatValue", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OppOrderNotificationBuilderImpl implements OppOrderNotificationBuilder {
    public static final int $stable = 8;

    @NotNull
    private final String notificationBodyFormatValue;

    @NotNull
    private final String notificationHeaderValue;

    @NotNull
    private final x time;

    @Inject
    public OppOrderNotificationBuilderImpl(@NotNull x xVar, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(context, "context");
        this.time = xVar;
        String string = context.getResources().getString(R.string.opp_dine_rnp_notification_imhere_header);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.notificationHeaderValue = string;
        String string2 = context.getResources().getString(R.string.opp_dine_rnp_notification_imhere_body);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        this.notificationBodyFormatValue = string2;
    }

    private final String getNotificationBodyValue(String facilityName) {
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(Locale.getDefault(), this.notificationBodyFormatValue, Arrays.copyOf(new Object[]{facilityName}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    @Override // com.disney.wdpro.opp.dine.review.util.OppOrderNotificationBuilder
    @NotNull
    public OppOrderCampaign buildImHereCampaign(@NotNull OppOrder oppOrder, @Nullable OppArrivalWindowTimeInfo arrivalWindowTimeInfo) {
        Intrinsics.checkNotNullParameter(oppOrder, "oppOrder");
        OppOrderCampaign.Builder header = new OppOrderCampaign.Builder().setId(oppOrder.getId()).setFacilityId(oppOrder.getFacilityId()).setHeader(this.notificationHeaderValue);
        String standName = oppOrder.getStandName();
        Intrinsics.checkNotNullExpressionValue(standName, "getStandName(...)");
        OppOrderCampaign.Builder mealPeriodEndTime = header.setBody(getNotificationBodyValue(standName)).setCreationDate(oppOrder.getDateCreated()).setMealPeriodEndTime(OppOrderUtils.getMealPeriodEndDate(oppOrder, this.time));
        if (arrivalWindowTimeInfo != null) {
            oppOrder.getId();
            mealPeriodEndTime.setArrivalTimeWindowRangeTime(arrivalWindowTimeInfo);
        }
        OppOrderCampaign oppOrderCampaignBuild = mealPeriodEndTime.build();
        Intrinsics.checkNotNullExpressionValue(oppOrderCampaignBuild, "build(...)");
        return oppOrderCampaignBuild;
    }
}
