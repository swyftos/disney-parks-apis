package com.disney.wdpro.opp.dine.analytics;

import com.disney.wdpro.fnb.commons.util.q;
import com.disney.wdpro.fnb.commons.util.y;
import com.disney.wdpro.ma.orion.ui.common.analytics.helpers.OrionGlobalCtaAnalyticsHelper;
import com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.MobileOrderRecommendArrivalWindowExpiredOfferModel;
import com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.MobileOrderRecommendArrivalWindowNewOfferModel;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import mp.a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ro.x;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J/\u0010\r\u001a\u00020\f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0014\u001a\u00020\f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0018\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/opp/dine/analytics/ArrivalWindowErrorAnalyticsManager;", "", "Lmp/a;", "arrivalWindowsErrorAnalytics", "<init>", "(Lmp/a;)V", "Lro/x;", "finderItem", "Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/presentation/components/MobileOrderRecommendArrivalWindowNewOfferModel;", "newOfferModel", "Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/presentation/components/MobileOrderRecommendArrivalWindowExpiredOfferModel;", "errorModel", "", "trackState", "(Lro/x;Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/presentation/components/MobileOrderRecommendArrivalWindowNewOfferModel;Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/presentation/components/MobileOrderRecommendArrivalWindowExpiredOfferModel;)V", "", "startEndTime", "trackSelectThisTimeAction", "(Ljava/lang/String;Lro/x;)V", "alertMessage", "trackMakeANewSelectionAction", "(Lro/x;Ljava/lang/String;)V", "trackDismissAction", "(Lro/x;)V", "trackSelectANewTimeAction", "Lmp/a;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ArrivalWindowErrorAnalyticsManager {
    public static final int $stable = a.$stable;

    @NotNull
    private final a arrivalWindowsErrorAnalytics;

    @Inject
    public ArrivalWindowErrorAnalyticsManager(@NotNull a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "arrivalWindowsErrorAnalytics");
        this.arrivalWindowsErrorAnalytics = aVar;
    }

    public static /* synthetic */ void trackState$default(ArrivalWindowErrorAnalyticsManager arrivalWindowErrorAnalyticsManager, x xVar, MobileOrderRecommendArrivalWindowNewOfferModel mobileOrderRecommendArrivalWindowNewOfferModel, MobileOrderRecommendArrivalWindowExpiredOfferModel mobileOrderRecommendArrivalWindowExpiredOfferModel, int i, Object obj) {
        if ((i & 2) != 0) {
            mobileOrderRecommendArrivalWindowNewOfferModel = null;
        }
        if ((i & 4) != 0) {
            mobileOrderRecommendArrivalWindowExpiredOfferModel = null;
        }
        arrivalWindowErrorAnalyticsManager.trackState(xVar, mobileOrderRecommendArrivalWindowNewOfferModel, mobileOrderRecommendArrivalWindowExpiredOfferModel);
    }

    public final void trackDismissAction(@Nullable x finderItem) {
        a aVar = this.arrivalWindowsErrorAnalytics;
        String name = finderItem != null ? finderItem.getName() : null;
        if (name == null) {
            name = "";
        }
        aVar.e(new a.b(name, y.e(finderItem != null ? finderItem.getId() : null)));
    }

    public final void trackMakeANewSelectionAction(@Nullable x finderItem, @Nullable String alertMessage) {
        a aVar = this.arrivalWindowsErrorAnalytics;
        String name = finderItem != null ? finderItem.getName() : null;
        if (name == null) {
            name = "";
        }
        aVar.f(new a.c(name, y.e(finderItem != null ? finderItem.getId() : null), alertMessage));
    }

    public final void trackSelectANewTimeAction(@Nullable x finderItem) {
        a aVar = this.arrivalWindowsErrorAnalytics;
        String name = finderItem != null ? finderItem.getName() : null;
        if (name == null) {
            name = "";
        }
        aVar.g(new a.d(name, y.e(finderItem != null ? finderItem.getId() : null)));
    }

    public final void trackSelectThisTimeAction(@NotNull String startEndTime, @Nullable x finderItem) {
        Intrinsics.checkNotNullParameter(startEndTime, "startEndTime");
        a aVar = this.arrivalWindowsErrorAnalytics;
        String name = finderItem != null ? finderItem.getName() : null;
        if (name == null) {
            name = "";
        }
        aVar.h(new a.e(startEndTime, name, y.e(finderItem != null ? finderItem.getId() : null)));
    }

    public final void trackState(@Nullable x finderItem, @Nullable MobileOrderRecommendArrivalWindowNewOfferModel newOfferModel, @Nullable MobileOrderRecommendArrivalWindowExpiredOfferModel errorModel) {
        String title;
        String str;
        String str2;
        a aVar = this.arrivalWindowsErrorAnalytics;
        String strB = finderItem != null ? q.b(finderItem) : null;
        String str3 = "";
        if (strB == null) {
            strB = "";
        }
        String strC = finderItem != null ? q.c(finderItem) : null;
        if (strC == null) {
            strC = "";
        }
        String name = finderItem != null ? finderItem.getName() : null;
        if (name == null) {
            name = "";
        }
        String strE = y.e(finderItem != null ? finderItem.getId() : null);
        if (newOfferModel == null || (title = newOfferModel.getTitle()) == null) {
            title = errorModel != null ? errorModel.getTitle() : null;
            if (title == null) {
                title = "";
            }
        }
        if (newOfferModel == null) {
            String subTitle = errorModel != null ? errorModel.getSubTitle() : null;
            if (subTitle != null) {
                str = title;
                str2 = subTitle;
            }
            aVar.d(new a.a(strB, strC, name, strE, str, str2));
        }
        str3 = newOfferModel.getFooterTitle() + OrionGlobalCtaAnalyticsHelper.EMPTY_SPACE + newOfferModel.getNewOffer();
        String str4 = title;
        str2 = str3;
        str = str4;
        aVar.d(new a.a(strB, strC, name, strE, str, str2));
    }
}
