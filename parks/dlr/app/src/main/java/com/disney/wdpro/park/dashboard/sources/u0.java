package com.disney.wdpro.park.dashboard.sources;

import android.content.Context;
import android.graphics.Bitmap;
import com.disney.wdpro.dinecheckin.service.manager.reservation.DiningReservationManager;
import com.disney.wdpro.dinecheckin.service.manager.reservation.DiningReservationWalkUpCard;
import com.disney.wdpro.facility.model.DynamicAnalytics;
import com.disney.wdpro.park.a7;
import com.disney.wdpro.support.dashboard.Action;
import com.disney.wdpro.support.dashboard.CTA;
import com.disney.wdpro.support.dashboard.CardItem;
import com.disney.wdpro.support.dashboard.CardSource;
import com.disney.wdpro.support.dashboard.CardsWriter;
import com.disney.wdpro.support.dashboard.Constraints;
import com.disney.wdpro.support.dashboard.ImageDefinition;
import com.disney.wdpro.support.dashboard.ImageType;
import com.disney.wdpro.support.dashboard.ShowcaseSmallCardItem;
import com.disney.wdpro.support.dashboard.Text;
import com.disney.wdpro.support.dashboard.TextStyle;
import com.disney.wdpro.support.flex.ColorUI;
import java.util.Map;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0016R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0017R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/park/dashboard/sources/u0;", "Lcom/disney/wdpro/support/dashboard/CardSource;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/dinecheckin/service/manager/reservation/DiningReservationManager;", "diningReservationManager", "Lcom/disney/wdpro/park/analytics/f;", "analyticsUtil", "Lcom/disney/wdpro/park/util/o;", "parkLibLocalizationUtils", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/dinecheckin/service/manager/reservation/DiningReservationManager;Lcom/disney/wdpro/park/analytics/f;Lcom/disney/wdpro/park/util/o;)V", "Lcom/disney/wdpro/support/dashboard/CardsWriter;", "writer", "Lcom/disney/wdpro/support/dashboard/Constraints;", "newConstraints", "", "onRefreshRequested", "(Lcom/disney/wdpro/support/dashboard/CardsWriter;Lcom/disney/wdpro/support/dashboard/Constraints;)V", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Lcom/disney/wdpro/dinecheckin/service/manager/reservation/DiningReservationManager;", "Lcom/disney/wdpro/park/analytics/f;", "Lcom/disney/wdpro/park/util/o;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class u0 implements CardSource {
    public static final int $stable = 8;

    @NotNull
    private final com.disney.wdpro.park.analytics.f analyticsUtil;

    @NotNull
    private final Context context;

    @NotNull
    private final DiningReservationManager diningReservationManager;

    @NotNull
    private final com.disney.wdpro.dash.couchbase.o parkLibLocalizationUtils;

    @Inject
    public u0(@NotNull Context context, @NotNull DiningReservationManager diningReservationManager, @NotNull com.disney.wdpro.park.analytics.f fVar, @NotNull com.disney.wdpro.dash.couchbase.o oVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(diningReservationManager, "diningReservationManager");
        Intrinsics.checkNotNullParameter(fVar, "analyticsUtil");
        Intrinsics.checkNotNullParameter(oVar, "parkLibLocalizationUtils");
        this.context = context;
        this.diningReservationManager = diningReservationManager;
        this.analyticsUtil = fVar;
        this.parkLibLocalizationUtils = oVar;
    }

    @NotNull
    public /* bridge */ String getMinAppVersion(@NotNull Constraints constraints) {
        return super.getMinAppVersion(constraints);
    }

    public void onRefreshRequested(@NotNull CardsWriter writer, @NotNull Constraints newConstraints) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(newConstraints, "newConstraints");
        if (!newConstraints.getAuthenticated()) {
            writer.delete(CardItem.Module.WALK_UP);
            return;
        }
        DiningReservationWalkUpCard diningReservationWalkUpCardFetchWalkUpReservation = this.diningReservationManager.fetchWalkUpReservation();
        if (diningReservationWalkUpCardFetchWalkUpReservation == null) {
            writer.delete(CardItem.Module.WALK_UP);
            return;
        }
        CardItem.Module module = CardItem.Module.WALK_UP;
        Text text = new Text(this.parkLibLocalizationUtils.a(a7.cb_dashboardConfig_accessibilityModuleName), (String) null, (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 62, (DefaultConstructorMarker) null);
        Text text2 = new Text(diningReservationWalkUpCardFetchWalkUpReservation.getLocationName(), (String) null, (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 62, (DefaultConstructorMarker) null);
        Text text3 = new Text(diningReservationWalkUpCardFetchWalkUpReservation.getWaitTime(), (String) null, (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 62, (DefaultConstructorMarker) null);
        Text text4 = new Text(diningReservationWalkUpCardFetchWalkUpReservation.getTimeAdded(), (String) null, (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 62, (DefaultConstructorMarker) null);
        writer.upsert(new ShowcaseSmallCardItem(module, (String) null, (String) null, text, 0L, new CTA(new Text(diningReservationWalkUpCardFetchWalkUpReservation.getCtaDisplayText(), (String) null, (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 62, (DefaultConstructorMarker) null), new Action.DeepLink(diningReservationWalkUpCardFetchWalkUpReservation.getCancelDeepLink(), (String) null, (Boolean) null, 6, (DefaultConstructorMarker) null), com.disney.wdpro.park.analytics.f.i(this.analyticsUtil, diningReservationWalkUpCardFetchWalkUpReservation.getCtaDisplayText(), diningReservationWalkUpCardFetchWalkUpReservation.getLocationName(), "dashboard/cancelWalkUp.json", module, com.disney.wdpro.park.analytics.a.PRIMARY_BUTTON_ID, null, null, null, 224, null), (String) null, (String) null, false, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (DynamicAnalytics) null, (Set) null, 131064, (DefaultConstructorMarker) null), (CTA) null, (CTA) null, new ImageDefinition("dashboard/cancelWalkUp.json", ImageType.ANIMATION, (String) null, (Integer) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, 0, (Bitmap) null, (String) null, 4092, (DefaultConstructorMarker) null), text2, text3, text4, (Integer) null, (Map) null, 12502, (DefaultConstructorMarker) null));
    }

    public /* bridge */ void onStopRefresh() {
        super.onStopRefresh();
    }
}
