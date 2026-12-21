package com.disney.cruise.disneycruise.feature.dmuster.scansign;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.cruise.disneycruise.db.entities.CheckInFlow;
import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.util.StringUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ScanSignNewRelicHandler.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\f\u001a\u00020\u000b2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u000f\u001a\u00020\u000b2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u000b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/disney/cruise/disneycruise/feature/dmuster/scansign/ScanSignNewRelicHandler;", "", "Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;", "appMetricsHelper", "<init>", "(Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;)V", "", "", "invalidFields", "Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$CheckInScreen$Feedback$State;", "errorDrillClosed", "", "trackMissingValuesErrorDrillClosed", "(Ljava/util/List;Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$CheckInScreen$Feedback$State;)V", "", "sendTrackNewRelicMissingData", "(Ljava/util/List;)V", "Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$ScanSign;", "scanSignScreen", "trackScanSignScreenMissingData", "(Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$ScanSign;)V", "Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;", "getAppMetricsHelper", "()Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nScanSignNewRelicHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScanSignNewRelicHandler.kt\ncom/disney/cruise/disneycruise/feature/dmuster/scansign/ScanSignNewRelicHandler\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,152:1\n1#2:153\n*E\n"})
public final class ScanSignNewRelicHandler {
    private final AppMetricsHelper appMetricsHelper;

    @Inject
    public ScanSignNewRelicHandler(AppMetricsHelper appMetricsHelper) {
        Intrinsics.checkNotNullParameter(appMetricsHelper, "appMetricsHelper");
        this.appMetricsHelper = appMetricsHelper;
    }

    public final void trackScanSignScreenMissingData(CheckInFlow.ScanSign scanSignScreen) {
        ArrayList arrayList = new ArrayList();
        if (scanSignScreen != null) {
            if (scanSignScreen.getContent() == null) {
                arrayList.add("musterLanding.checkInFlow.scanSignScreen.content");
            }
            if (scanSignScreen.getContentAccessibility() == null) {
                arrayList.add("musterLanding.checkInFlow.scanSignScreen.content.contentAccessibility");
            }
            if (scanSignScreen.getFeedback() != null) {
                if (scanSignScreen.getFeedback().getSuccess() == null) {
                    arrayList.add("musterLanding.checkInFlow.scanSignScreen.feedback.success");
                } else {
                    String title = scanSignScreen.getFeedback().getSuccess().getTitle();
                    if (title == null || StringsKt.isBlank(title)) {
                        arrayList.add("musterLanding.checkInFlow.scanSignScreen.feedback.success.title");
                    }
                    String icon = scanSignScreen.getFeedback().getSuccess().getIcon();
                    if (icon == null || StringsKt.isBlank(icon)) {
                        arrayList.add("musterLanding.checkInFlow.scanSignScreen.feedback.success.icon");
                    }
                    String alt = scanSignScreen.getFeedback().getSuccess().getAlt();
                    if (alt == null || StringsKt.isBlank(alt)) {
                        arrayList.add("musterLanding.checkInFlow.scanSignScreen.feedback.success.alt");
                    }
                }
                if (scanSignScreen.getFeedback().getProcessing() == null) {
                    arrayList.add("musterLanding.checkInFlow.scanSignScreen.feedback.processing");
                } else {
                    String title2 = scanSignScreen.getFeedback().getProcessing().getTitle();
                    if (title2 == null || StringsKt.isBlank(title2)) {
                        arrayList.add("musterLanding.checkInFlow.scanSignScreen.feedback.processing.title");
                    }
                    String alt2 = scanSignScreen.getFeedback().getProcessing().getAlt();
                    if (alt2 == null || StringsKt.isBlank(alt2)) {
                        arrayList.add("musterLanding.checkInFlow.scanSignScreen.feedback.processing.alt");
                    }
                }
                trackMissingValuesErrorDrillClosed(arrayList, scanSignScreen.getFeedback().getErrorDrillClosed());
            } else {
                arrayList.add("musterLanding.checkInFlow.scanSignScreen.feedback");
            }
        } else {
            arrayList.add("musterLanding.checkInFlow.scanSignScreen");
        }
        sendTrackNewRelicMissingData(arrayList);
    }

    private final void trackMissingValuesErrorDrillClosed(List<String> invalidFields, CheckInFlow.CheckInScreen.Feedback.State errorDrillClosed) {
        if (errorDrillClosed == null) {
            invalidFields.add("musterLanding.checkInFlow.scanSignScreen.feedback.errorDrillClosed");
            return;
        }
        String title = errorDrillClosed.getTitle();
        if (title == null || title.length() == 0) {
            invalidFields.add("musterLanding.checkInFlow.scanSignScreen.feedback.errorDrillClosed.title");
        }
        String subtitle = errorDrillClosed.getSubtitle();
        if (subtitle == null || StringsKt.isBlank(subtitle)) {
            invalidFields.add("musterLanding.checkInFlow.scanSignScreen.feedback.errorDrillClosed.subtitle");
        }
    }

    private final void sendTrackNewRelicMissingData(List<String> invalidFields) {
        if (invalidFields.isEmpty()) {
            return;
        }
        HashMap map = new HashMap();
        map.put("typeValue", StringUtils.join(invalidFields, ","));
        map.put("affectedView", ScanSignViewModel.class.getSimpleName());
        map.put("errorDescription", "missing.required.parameters");
        this.appMetricsHelper.recordCustomEvent("AssemblyDrillEvent", "FlowError", map);
    }
}
