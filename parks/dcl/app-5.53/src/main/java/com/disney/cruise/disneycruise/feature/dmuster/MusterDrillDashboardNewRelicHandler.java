package com.disney.cruise.disneycruise.feature.dmuster;

import android.net.Uri;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.cruise.disneycruise.viewmodels.DashboardViewModel;
import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.common.adapter.MusterDrillCardRM;
import com.go.disney.disneycruise.common.adapter.MusterStationDescriptionCardRM;
import com.go.disney.disneycruise.common.adapter.RoundedButtonRM;
import com.go.disney.disneycruise.common.model.ActionEvent;
import com.go.disney.disneycruise.common.model.MusterDrillCardModel;
import com.go.disney.disneycruise.common.model.RoundedButtonModel;
import com.go.disney.disneycruise.common.model.RoundedButtonViewState;
import com.go.disney.disneycruise.navigation.OnBoardDclRouter;
import com.go.disney.disneycruise.util.StringUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: MusterDrillDashboardNewRelicHandler.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\t\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0014\u001a\u00020\u00132\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00132\b\u0010\t\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/disney/cruise/disneycruise/feature/dmuster/MusterDrillDashboardNewRelicHandler;", "", "Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;", "appMetricsHelper", "Lcom/go/disney/disneycruise/navigation/OnBoardDclRouter;", "onBoardDclRouter", "<init>", "(Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;Lcom/go/disney/disneycruise/navigation/OnBoardDclRouter;)V", "Lcom/go/disney/disneycruise/common/adapter/MusterDrillCardRM;", "recyclerModel", "", "", "parseMusterDrillCard", "(Lcom/go/disney/disneycruise/common/adapter/MusterDrillCardRM;)Ljava/util/List;", "Lcom/go/disney/disneycruise/common/adapter/MusterStationDescriptionCardRM;", "parseMusterStationDescriptionCard", "(Lcom/go/disney/disneycruise/common/adapter/MusterStationDescriptionCardRM;)Ljava/util/List;", "", "invalidFields", "", "sendTrackNewRelicMissingData", "(Ljava/util/List;)V", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "trackMusterDrill", "(Lcom/disney/wdpro/commons/adapter/RecyclerViewType;)V", "Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;", "getAppMetricsHelper", "()Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;", "Lcom/go/disney/disneycruise/navigation/OnBoardDclRouter;", "getOnBoardDclRouter", "()Lcom/go/disney/disneycruise/navigation/OnBoardDclRouter;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class MusterDrillDashboardNewRelicHandler {
    private final AppMetricsHelper appMetricsHelper;
    private final OnBoardDclRouter onBoardDclRouter;

    public MusterDrillDashboardNewRelicHandler(AppMetricsHelper appMetricsHelper, OnBoardDclRouter onBoardDclRouter) {
        Intrinsics.checkNotNullParameter(appMetricsHelper, "appMetricsHelper");
        Intrinsics.checkNotNullParameter(onBoardDclRouter, "onBoardDclRouter");
        this.appMetricsHelper = appMetricsHelper;
        this.onBoardDclRouter = onBoardDclRouter;
    }

    public final void trackMusterDrill(RecyclerViewType recyclerModel) {
        List<String> listMutableListOf;
        if (recyclerModel instanceof MusterDrillCardRM) {
            listMutableListOf = parseMusterDrillCard((MusterDrillCardRM) recyclerModel);
        } else if (recyclerModel instanceof MusterStationDescriptionCardRM) {
            listMutableListOf = parseMusterStationDescriptionCard((MusterStationDescriptionCardRM) recyclerModel);
        } else {
            listMutableListOf = CollectionsKt.mutableListOf(new String[]{"musterDrill.assemblyStationCode"});
        }
        sendTrackNewRelicMissingData(listMutableListOf);
    }

    private final List<String> parseMusterDrillCard(MusterDrillCardRM recyclerModel) {
        String deepLink;
        ArrayList arrayList = new ArrayList();
        MusterDrillCardModel musterDrillCardViewState = recyclerModel.getMusterDrillCardViewState();
        if (musterDrillCardViewState instanceof MusterDrillCardModel) {
            MusterDrillCardModel musterDrillCardModel = musterDrillCardViewState;
            String statusText = musterDrillCardModel.getStatusText();
            if (statusText == null || StringsKt.isBlank(statusText)) {
                arrayList.add("musterDrill.statusText");
            }
            String assemblyStationCode = musterDrillCardModel.getAssemblyStationCode();
            if (assemblyStationCode == null || StringsKt.isBlank(assemblyStationCode)) {
                arrayList.add("musterDrill.assemblyStationCode");
            }
            String statusIcon = musterDrillCardModel.getStatusIcon();
            if (statusIcon == null || StringsKt.isBlank(statusIcon)) {
                arrayList.add("musterDrill.statusIcon");
            }
            String statusIconColor = musterDrillCardModel.getStatusIconColor();
            if (statusIconColor == null || StringsKt.isBlank(statusIconColor)) {
                arrayList.add("musterDrill.statusIconColor");
            }
            if (musterDrillCardModel.getAction() != null) {
                ActionEvent action = musterDrillCardModel.getAction();
                if ((action != null ? action.getActionType() : null) == null) {
                    arrayList.add("musterDrill.action.type");
                }
                OnBoardDclRouter onBoardDclRouter = this.onBoardDclRouter;
                ActionEvent action2 = musterDrillCardModel.getAction();
                if (action2 == null || (deepLink = action2.getDeepLink()) == null) {
                    deepLink = "";
                }
                Uri uri = Uri.parse(deepLink);
                Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                if (onBoardDclRouter.getNavigationEntry(uri) == null) {
                    arrayList.add("musterDrill.action.value");
                }
            }
            RoundedButtonRM roundedButton = musterDrillCardModel.getRoundedButton();
            if ((roundedButton != null ? roundedButton.getRoundedButtonViewState() : null) instanceof RoundedButtonModel) {
                RoundedButtonRM roundedButton2 = musterDrillCardModel.getRoundedButton();
                RoundedButtonViewState roundedButtonViewState = roundedButton2 != null ? roundedButton2.getRoundedButtonViewState() : null;
                Intrinsics.checkNotNull(roundedButtonViewState, "null cannot be cast to non-null type com.go.disney.disneycruise.common.model.RoundedButtonModel");
                RoundedButtonModel roundedButtonModel = (RoundedButtonModel) roundedButtonViewState;
                if (roundedButtonModel.getActionData() instanceof ActionEvent) {
                    Object actionData = roundedButtonModel.getActionData();
                    Intrinsics.checkNotNull(actionData, "null cannot be cast to non-null type com.go.disney.disneycruise.common.model.ActionEvent");
                    ActionEvent actionEvent = (ActionEvent) actionData;
                    if (actionEvent.getActionType() == null) {
                        arrayList.add("musterDrill.mainCta.action.type");
                    }
                    OnBoardDclRouter onBoardDclRouter2 = this.onBoardDclRouter;
                    Uri uri2 = Uri.parse(actionEvent.getDeepLink());
                    Intrinsics.checkNotNullExpressionValue(uri2, "parse(...)");
                    if (onBoardDclRouter2.getNavigationEntry(uri2) == null) {
                        arrayList.add("musterDrill.mainCta.action.value");
                        return arrayList;
                    }
                } else {
                    arrayList.add("musterDrill.mainCta.action");
                    return arrayList;
                }
            } else {
                arrayList.add("musterDrill.mainCta");
            }
        }
        return arrayList;
    }

    private final List<String> parseMusterStationDescriptionCard(MusterStationDescriptionCardRM recyclerModel) {
        String deepLink;
        ArrayList arrayList = new ArrayList();
        if (StringsKt.isBlank(recyclerModel.getStationCode())) {
            arrayList.add("musterDrill.assemblyStationCode");
        }
        if (recyclerModel.getAction() != null) {
            ActionEvent action = recyclerModel.getAction();
            if ((action != null ? action.getActionType() : null) == null) {
                arrayList.add("musterDrill.action.type");
            }
            OnBoardDclRouter onBoardDclRouter = this.onBoardDclRouter;
            ActionEvent action2 = recyclerModel.getAction();
            if (action2 == null || (deepLink = action2.getDeepLink()) == null) {
                deepLink = "";
            }
            Uri uri = Uri.parse(deepLink);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            if (onBoardDclRouter.getNavigationEntry(uri) == null) {
                arrayList.add("musterDrill.action.value");
            }
        }
        return arrayList;
    }

    private final void sendTrackNewRelicMissingData(List<String> invalidFields) {
        if (invalidFields.isEmpty()) {
            return;
        }
        HashMap map = new HashMap();
        map.put("typeValue", StringUtils.join(invalidFields, ","));
        map.put("affectedView", DashboardViewModel.class.getSimpleName());
        map.put("errorDescription", "missing.required.parameters");
        this.appMetricsHelper.recordCustomEvent("AssemblyDrillEvent", "EntryPointError", map);
    }
}
