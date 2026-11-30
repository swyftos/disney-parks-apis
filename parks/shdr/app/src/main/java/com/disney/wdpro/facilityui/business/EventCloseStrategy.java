package com.disney.wdpro.facilityui.business;

import android.content.Context;
import android.content.res.Resources;
import com.disney.wdpro.facility.model.Schedule;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.facilityui.event.SchedulesEvent;
import com.disney.wdpro.facilityui.event.WaitTimesEvent;
import com.disney.wdpro.facilityui.model.FinderItem;
import com.disney.wdpro.facilityui.util.FinderUtils;
import com.disney.wdpro.facilityui.util.StatusCopyUtils;
import com.disney.wdpro.facilityui.util.StatusType;
import com.disney.wdpro.support.acp.ACPUtils;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\f\u001a\u00020\rH\u0014J\b\u0010\u000e\u001a\u00020\u000fH\u0014J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J&\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/facilityui/business/EventCloseStrategy;", "Lcom/disney/wdpro/facilityui/business/FacilityStatusTemplateStrategy;", "context", "Landroid/content/Context;", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/support/acp/ACPUtils;)V", "getAcpUtils", "()Lcom/disney/wdpro/support/acp/ACPUtils;", "resources", "Landroid/content/res/Resources;", "getStatusText", "", "getColorRes", "", "getTargetScheduleType", "Lcom/disney/wdpro/facility/model/Schedule$ScheduleType;", "schedules", "Lcom/disney/wdpro/facilityui/event/SchedulesEvent;", "getDetailStatus", "", "finderItem", "Lcom/disney/wdpro/facilityui/model/FinderItem;", "waitTimes", "Lcom/disney/wdpro/facilityui/event/WaitTimesEvent;", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class EventCloseStrategy extends FacilityStatusTemplateStrategy {
    private final ACPUtils acpUtils;
    private final Resources resources;

    @Inject
    public EventCloseStrategy(Context context, ACPUtils acpUtils) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(acpUtils, "acpUtils");
        this.acpUtils = acpUtils;
        Resources resources = context.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        this.resources = resources;
    }

    public final ACPUtils getAcpUtils() {
        return this.acpUtils;
    }

    @Override // com.disney.wdpro.facilityui.business.FacilityStatusTemplateStrategy
    protected int getColorRes() {
        return this.resources.getColor(R.color.finder_close_copy);
    }

    @Override // com.disney.wdpro.facilityui.business.FacilityStatusTemplateStrategy, com.disney.wdpro.facilityui.business.FacilityStatusStrategy
    public CharSequence getDetailStatus(FinderItem finderItem, WaitTimesEvent waitTimes, SchedulesEvent schedules) {
        if (finderItem != null) {
            FinderUtils finderUtils = FinderUtils.INSTANCE;
            ACPUtils aCPUtils = this.acpUtils;
            String id = finderItem.getId();
            Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
            if (finderUtils.isExitFacilityId(aCPUtils, id)) {
                return "";
            }
        }
        CharSequence detailStatus = super.getDetailStatus(finderItem, waitTimes, schedules);
        Intrinsics.checkNotNullExpressionValue(detailStatus, "getDetailStatus(...)");
        return detailStatus;
    }

    @Override // com.disney.wdpro.facilityui.business.FacilityStatusTemplateStrategy
    protected String getStatusText() {
        StatusCopyUtils statusCopyUtils = StatusCopyUtils.INSTANCE;
        String string = this.resources.getString(R.string.temporarily_closed);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return statusCopyUtils.getNoticeCopy(string, StatusType.EVENT_EVENT, this.acpUtils);
    }

    @Override // com.disney.wdpro.facilityui.business.FacilityStatusTemplateStrategy
    public Schedule.ScheduleType getTargetScheduleType(SchedulesEvent schedules) {
        Intrinsics.checkNotNullParameter(schedules, "schedules");
        return Schedule.ScheduleType.CLOSED_FOR_EVENT;
    }
}
