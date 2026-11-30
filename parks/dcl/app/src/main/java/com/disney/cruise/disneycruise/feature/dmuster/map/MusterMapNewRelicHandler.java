package com.disney.cruise.disneycruise.feature.dmuster.map;

import com.disney.cruise.disneycruise.db.entities.CheckInFlow;
import com.disney.cruise.disneycruise.feature.dmuster.MusterDrillStatus;
import com.disney.cruise.disneycruise.feature.dmuster.ex.MusterDrillExtensions;
import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import com.go.disney.disneycruise.util.StringUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: MusterMapNewRelicHandler.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\n\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0010\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/disney/cruise/disneycruise/feature/dmuster/map/MusterMapNewRelicHandler;", "", "Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;", "appMetricsHelper", "<init>", "(Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;)V", "", "", "invalidFields", "", "sendTrackNewRelicMissingData", "(Ljava/util/List;)V", "Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$MapScreen;", "mapScreen", "Lcom/disney/cruise/disneycruise/feature/dmuster/MusterDrillStatus;", "status", "trackNewRelicMapScreen", "(Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$MapScreen;Lcom/disney/cruise/disneycruise/feature/dmuster/MusterDrillStatus;)V", "Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;", "getAppMetricsHelper", "()Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MusterMapNewRelicHandler {
    private final AppMetricsHelper appMetricsHelper;

    @Inject
    public MusterMapNewRelicHandler(AppMetricsHelper appMetricsHelper) {
        Intrinsics.checkNotNullParameter(appMetricsHelper, "appMetricsHelper");
        this.appMetricsHelper = appMetricsHelper;
    }

    public final void trackNewRelicMapScreen(CheckInFlow.MapScreen mapScreen, MusterDrillStatus status) {
        Intrinsics.checkNotNullParameter(status, "status");
        ArrayList arrayList = new ArrayList();
        if (mapScreen != null) {
            if (mapScreen.getMapMedia() == null) {
                arrayList.add(OnBoardMetricsAnalyticsConstants.MUSTER_MAP_MAP_MEDIA);
            }
            if (mapScreen.getContent() == null) {
                arrayList.add(OnBoardMetricsAnalyticsConstants.MUSTER_MAP_CONTENT);
            }
            if (mapScreen.getContentAccessibility() == null) {
                arrayList.add(OnBoardMetricsAnalyticsConstants.MUSTER_MAP_CONTENT_ACCESSIBILITY);
            }
            if (mapScreen.getButtons() != null) {
                if (mapScreen.getButtons().getStepByStepButton() != null) {
                    String label = mapScreen.getButtons().getStepByStepButton().getLabel();
                    if (label == null || StringsKt.isBlank(label)) {
                        arrayList.add(OnBoardMetricsAnalyticsConstants.MUSTER_MAP_BUTTONS_STEP_BY_STEP_LABEL);
                    }
                    String alt = mapScreen.getButtons().getStepByStepButton().getAlt();
                    if (alt == null || StringsKt.isBlank(alt)) {
                        arrayList.add(OnBoardMetricsAnalyticsConstants.MUSTER_MAP_BUTTONS_STEP_BY_STEP_ALT);
                    }
                } else {
                    arrayList.add(OnBoardMetricsAnalyticsConstants.MUSTER_MAP_BUTTONS_STEP_BY_STEP);
                }
                if (MusterDrillExtensions.isIncompleteOrCompleteNowMusterDrillStatus(status)) {
                    if (mapScreen.getButtons().getContinueButton() != null) {
                        String label2 = mapScreen.getButtons().getContinueButton().getLabel();
                        if (label2 == null || StringsKt.isBlank(label2)) {
                            arrayList.add(OnBoardMetricsAnalyticsConstants.MUSTER_MAP_BUTTONS_CONTINUE_LABEL);
                        }
                        String alt2 = mapScreen.getButtons().getContinueButton().getAlt();
                        if (alt2 == null || StringsKt.isBlank(alt2)) {
                            arrayList.add(OnBoardMetricsAnalyticsConstants.MUSTER_MAP_BUTTONS_CONTINUE_ALT);
                        }
                    } else {
                        arrayList.add(OnBoardMetricsAnalyticsConstants.MUSTER_MAP_BUTTONS_CONTINUE);
                    }
                }
            } else {
                arrayList.add(OnBoardMetricsAnalyticsConstants.MUSTER_MAP_BUTTONS);
            }
        } else {
            arrayList.add(OnBoardMetricsAnalyticsConstants.MUSTER_MAP);
        }
        sendTrackNewRelicMissingData(arrayList);
    }

    private final void sendTrackNewRelicMissingData(List<String> invalidFields) {
        if (invalidFields.isEmpty()) {
            return;
        }
        HashMap map = new HashMap();
        map.put("typeValue", StringUtils.join(invalidFields, AnalyticsConstants.ANALYTICS_DELIMITER));
        map.put(OnBoardMetricsAnalyticsConstants.AFFECTED_VIEW, MusterMapViewModel.class.getSimpleName());
        map.put("errorDescription", "missing.required.parameters");
        this.appMetricsHelper.recordCustomEvent(OnBoardMetricsAnalyticsConstants.MUSTER_ASSEMBLY_DRILL_EVENT_TYPE, "FlowError", map);
    }
}
