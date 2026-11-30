package com.disney.wdpro.eservices_ui.commons.domain;

import com.disney.wdpro.eservices_ui.commons.utils.DeepLinkUriParserUtils;
import com.disney.wdpro.eservices_ui.key.jobs.ActivationService;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/domain/PushReservationInfo;", "Ljava/io/Serializable;", "<init>", "()V", "swid", "", "getSwid", "()Ljava/lang/String;", "travelPlanSegmentId", "getTravelPlanSegmentId", DeepLinkUriParserUtils.RESERVATION_PARAM, "getTpsId", DeepLinkUriParserUtils.EDIT_PARAM, "getEdit", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PushReservationInfo implements Serializable {

    @Nullable
    private final String edit;

    @Nullable
    private final String swid;

    @Nullable
    private final String tpsId;

    @SerializedName(ActivationService.TRAVEL_PLAN_SEGMENT_ID)
    @Nullable
    private final String travelPlanSegmentId;

    @Nullable
    public final String getEdit() {
        return this.edit;
    }

    @Nullable
    public final String getSwid() {
        return this.swid;
    }

    @Nullable
    public final String getTpsId() {
        return this.tpsId;
    }

    @Nullable
    public final String getTravelPlanSegmentId() {
        return this.travelPlanSegmentId;
    }
}
