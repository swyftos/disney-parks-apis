package com.disney.wdpro.opp.dine.data.services.order.model;

import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0014\b\u0007\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0018\u0010\f\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0007R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0007R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0007R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0007R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0007¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/opp/dine/data/services/order/model/VnSpecialEventHour;", "Ljava/io/Serializable;", "<init>", "()V", ServicesConstants.URL_PARAM_MENU_START_TIME, "", "getStartTime", "()Ljava/lang/String;", ServicesConstants.URL_PARAM_MENU_END_TIME, "getEndTime", "eventName", "getEventName", "eventUrl", "getEventUrl", "copyHeader", "getCopyHeader", "copySummary", "getCopySummary", "cta", "getCta", "ctaUrl", "getCtaUrl", "externalEventType", "getExternalEventType", "Companion", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class VnSpecialEventHour implements Serializable {
    public static final int $stable = 0;
    private static final long serialVersionUID = 1;

    @SerializedName("copy_header")
    @Nullable
    private final String copyHeader;

    @SerializedName("copy_summary")
    @Nullable
    private final String copySummary;

    @SerializedName("cta")
    @Nullable
    private final String cta;

    @SerializedName("cta_url")
    @Nullable
    private final String ctaUrl;

    @SerializedName("end_time")
    @Nullable
    private final String endTime;

    @SerializedName("event_name")
    @Nullable
    private final String eventName;

    @SerializedName("event_url")
    @Nullable
    private final String eventUrl;

    @SerializedName("external_event_type")
    @Nullable
    private final String externalEventType;

    @SerializedName("start_time")
    @Nullable
    private final String startTime;

    @Nullable
    public final String getCopyHeader() {
        return this.copyHeader;
    }

    @Nullable
    public final String getCopySummary() {
        return this.copySummary;
    }

    @Nullable
    public final String getCta() {
        return this.cta;
    }

    @Nullable
    public final String getCtaUrl() {
        return this.ctaUrl;
    }

    @Nullable
    public final String getEndTime() {
        return this.endTime;
    }

    @Nullable
    public final String getEventName() {
        return this.eventName;
    }

    @Nullable
    public final String getEventUrl() {
        return this.eventUrl;
    }

    @Nullable
    public final String getExternalEventType() {
        return this.externalEventType;
    }

    @Nullable
    public final String getStartTime() {
        return this.startTime;
    }
}
