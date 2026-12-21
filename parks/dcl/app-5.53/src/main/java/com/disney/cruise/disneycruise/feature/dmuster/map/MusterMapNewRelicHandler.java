package com.disney.cruise.disneycruise.feature.dmuster.map;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.cruise.disneycruise.db.entities.CheckInFlow;
import com.disney.cruise.disneycruise.feature.dmuster.MusterDrillStatus;
import com.disney.cruise.disneycruise.feature.dmuster.ex.MusterDrillExtensions;
import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.util.StringUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: MusterMapNewRelicHandler.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\n\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0010\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/disney/cruise/disneycruise/feature/dmuster/map/MusterMapNewRelicHandler;", "", "Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;", "appMetricsHelper", "<init>", "(Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;)V", "", "", "invalidFields", "", "sendTrackNewRelicMissingData", "(Ljava/util/List;)V", "Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$MapScreen;", "mapScreen", "Lcom/disney/cruise/disneycruise/feature/dmuster/MusterDrillStatus;", "status", "trackNewRelicMapScreen", "(Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$MapScreen;Lcom/disney/cruise/disneycruise/feature/dmuster/MusterDrillStatus;)V", "Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;", "getAppMetricsHelper", "()Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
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
                arrayList.add("musterLanding.checkInFlow.mapScreen.mapMedia");
            }
            if (mapScreen.getContent() == null) {
                arrayList.add("musterLanding.checkInFlow.mapScreen.content");
            }
            if (mapScreen.getContentAccessibility() == null) {
                arrayList.add("musterLanding.checkInFlow.mapScreen.contentAccessibility");
            }
            if (mapScreen.getButtons() != null) {
                if (mapScreen.getButtons().getStepByStepButton() != null) {
                    String label = mapScreen.getButtons().getStepByStepButton().getLabel();
                    if (label == null || StringsKt.isBlank(label)) {
                        arrayList.add("musterLanding.checkInFlow.mapScreen.buttons.stepByStepButton.label");
                    }
                    String alt = mapScreen.getButtons().getStepByStepButton().getAlt();
                    if (alt == null || StringsKt.isBlank(alt)) {
                        arrayList.add("musterLanding.checkInFlow.mapScreen.buttons.stepByStepButton.alt");
                    }
                } else {
                    arrayList.add("musterLanding.checkInFlow.mapScreen.buttons.stepByStepButton");
                }
                if (MusterDrillExtensions.isIncompleteOrCompleteNowMusterDrillStatus(status)) {
                    if (mapScreen.getButtons().getContinueButton() != null) {
                        String label2 = mapScreen.getButtons().getContinueButton().getLabel();
                        if (label2 == null || StringsKt.isBlank(label2)) {
                            arrayList.add("musterLanding.checkInFlow.mapScreen.buttons.continueButton.label");
                        }
                        String alt2 = mapScreen.getButtons().getContinueButton().getAlt();
                        if (alt2 == null || StringsKt.isBlank(alt2)) {
                            arrayList.add("musterLanding.checkInFlow.mapScreen.buttons.continueButton.alt");
                        }
                    } else {
                        arrayList.add("musterLanding.checkInFlow.mapScreen.buttons.continueButton");
                    }
                }
            } else {
                arrayList.add("musterLanding.checkInFlow.mapScreen.buttons");
            }
        } else {
            arrayList.add("musterLanding.checkInFlow.mapScreen");
        }
        sendTrackNewRelicMissingData(arrayList);
    }

    private final void sendTrackNewRelicMissingData(List<String> invalidFields) {
        if (invalidFields.isEmpty()) {
            return;
        }
        HashMap map = new HashMap();
        map.put("typeValue", StringUtils.join(invalidFields, ","));
        map.put("affectedView", MusterMapViewModel.class.getSimpleName());
        map.put("errorDescription", "missing.required.parameters");
        this.appMetricsHelper.recordCustomEvent("AssemblyDrillEvent", "FlowError", map);
    }
}
