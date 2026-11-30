package com.disney.cruise.disneycruise.feature.dmuster;

import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import com.go.disney.disneycruise.util.StringUtils;
import java.util.HashMap;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jivesoftware.smackx.jingle_filetransfer.element.Checksum;

/* JADX INFO: compiled from: DownloadModelNewRelicHandler.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\n\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\n\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u001b\u0010\r\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\f¢\u0006\u0004\b\r\u0010\u000bJ\u0015\u0010\u000f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0007¢\u0006\u0004\b\u0012\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/disney/cruise/disneycruise/feature/dmuster/DownloadModelNewRelicHandler;", "", "Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;", "appMetricsHelper", "<init>", "(Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;)V", "", "", "invalidFields", "", "trackAssemblyServiceFails", "(Ljava/util/List;)V", "", "trackMissingField", Checksum.ELEMENT, "trackInvalidChecksum", "(Ljava/lang/String;)V", "url", "trackDownloadModelFailed", "Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;", "getAppMetricsHelper", "()Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DownloadModelNewRelicHandler {
    private final AppMetricsHelper appMetricsHelper;

    @Inject
    public DownloadModelNewRelicHandler(AppMetricsHelper appMetricsHelper) {
        Intrinsics.checkNotNullParameter(appMetricsHelper, "appMetricsHelper");
        this.appMetricsHelper = appMetricsHelper;
    }

    public final void trackAssemblyServiceFails(List<String> invalidFields) {
        Intrinsics.checkNotNullParameter(invalidFields, "invalidFields");
        HashMap map = new HashMap();
        map.put("typeValue", StringUtils.join(invalidFields, AnalyticsConstants.ANALYTICS_DELIMITER));
        this.appMetricsHelper.recordCustomEvent(OnBoardMetricsAnalyticsConstants.MUSTER_ASSEMBLY_DRILL_EVENT_TYPE, OnBoardMetricsAnalyticsConstants.ASSEMBLY_API_ERROR_EVENT_NAME, map);
    }

    public final void trackMissingField(List<String> invalidFields) {
        Intrinsics.checkNotNullParameter(invalidFields, "invalidFields");
        if (invalidFields.isEmpty()) {
            return;
        }
        HashMap map = new HashMap();
        map.put("typeValue", StringUtils.join(invalidFields, AnalyticsConstants.ANALYTICS_DELIMITER));
        map.put(OnBoardMetricsAnalyticsConstants.AFFECTED_VIEW, "N/A");
        map.put("errorDescription", "missing.required.parameters");
        this.appMetricsHelper.recordCustomEvent(OnBoardMetricsAnalyticsConstants.MUSTER_ASSEMBLY_DRILL_EVENT_TYPE, OnBoardMetricsAnalyticsConstants.ASSEMBLY_API_MISSING_PARAMETERS_EVENT_NAME, map);
    }

    public final void trackInvalidChecksum(String checksum) {
        Intrinsics.checkNotNullParameter(checksum, "checksum");
        HashMap map = new HashMap();
        map.put("typeValue", checksum);
        this.appMetricsHelper.recordCustomEvent(OnBoardMetricsAnalyticsConstants.MUSTER_ASSEMBLY_DRILL_EVENT_TYPE, OnBoardMetricsAnalyticsConstants.ASSEMBLY_INVALID_CHECKSUM, map);
    }

    public final void trackDownloadModelFailed(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        HashMap map = new HashMap();
        map.put("typeValue", url);
        this.appMetricsHelper.recordCustomEvent(OnBoardMetricsAnalyticsConstants.MUSTER_ASSEMBLY_DRILL_EVENT_TYPE, OnBoardMetricsAnalyticsConstants.DOWNLOAD_MODEL_ERROR_EVENT_NAME, map);
    }
}
