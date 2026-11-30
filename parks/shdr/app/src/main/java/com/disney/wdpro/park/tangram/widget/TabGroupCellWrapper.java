package com.disney.wdpro.park.tangram.widget;

import android.content.Context;
import com.disney.wdpro.commons.Time;
import com.disney.wdpro.facility.dao.ScheduleDAO;
import com.disney.wdpro.facility.model.Schedule;
import com.disney.wdpro.facilityui.model.ParkHourEntry;
import com.disney.wdpro.facilityui.util.StatusCopyUtils;
import com.disney.wdpro.park.ParkLibComponent;
import com.disney.wdpro.park.ParkLibComponentProvider;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.util.SHDRTime;
import com.disney.wdpro.tangram.config.model.SegmentBean;
import com.disney.wdpro.tangram_ui.tabGroup.BaseTabGroupCellWrapper;
import com.disney.wdpro.tangram_ui.tabGroup.TabGroupCalendarView;
import com.disney.wdpro.tangram_ui.tabGroup.TabGroupCellWrapperView;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u0000 (2\u00020\u0001:\u0001(B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0016J\u0010\u0010!\u001a\u00020\u001c2\u0006\u0010\"\u001a\u00020#H\u0016J\u001a\u0010$\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010\u00052\b\u0010&\u001a\u0004\u0018\u00010'H\u0002R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082.¢\u0006\u0002\n\u0000R\u001e\u0010\u0007\u001a\u00020\b8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001e\u0010\r\u001a\u00020\u000e8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001e\u0010\u0013\u001a\u00020\u00148\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082.¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lcom/disney/wdpro/park/tangram/widget/TabGroupCellWrapper;", "Lcom/disney/wdpro/tangram_ui/tabGroup/BaseTabGroupCellWrapper;", "<init>", "()V", "themeParks", "", "Lcom/disney/wdpro/facilityui/model/ParkHourEntry;", "time", "Lcom/disney/wdpro/support/util/SHDRTime;", "getTime", "()Lcom/disney/wdpro/support/util/SHDRTime;", "setTime", "(Lcom/disney/wdpro/support/util/SHDRTime;)V", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "getAcpUtils", "()Lcom/disney/wdpro/support/acp/ACPUtils;", "setAcpUtils", "(Lcom/disney/wdpro/support/acp/ACPUtils;)V", "scheduleDAO", "Lcom/disney/wdpro/facility/dao/ScheduleDAO;", "getScheduleDAO", "()Lcom/disney/wdpro/facility/dao/ScheduleDAO;", "setScheduleDAO", "(Lcom/disney/wdpro/facility/dao/ScheduleDAO;)V", "wrapperContext", "Landroid/content/Context;", "initWrapperView", "", "wrapperView", "Lcom/disney/wdpro/tangram_ui/tabGroup/TabGroupCellWrapperView;", "cardData", "Lcom/disney/wdpro/tangram/config/model/SegmentBean;", "initParkHour", "view", "Lcom/disney/wdpro/tangram_ui/tabGroup/TabGroupCalendarView;", "getScheduleByFacilityId", "Lcom/disney/wdpro/facility/model/Schedule;", "facilityId", "", "Companion", "park-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TabGroupCellWrapper extends BaseTabGroupCellWrapper {
    private static final String TAG_24_HOUR_FORMAT_KEY = "HH:mm";

    @Inject
    public ACPUtils acpUtils;

    @Inject
    public ScheduleDAO scheduleDAO;
    private List<? extends ParkHourEntry> themeParks;

    @Inject
    public SHDRTime time;
    private Context wrapperContext;

    private final List<Schedule> getScheduleByFacilityId(String facilityId) {
        return getScheduleDAO().findByFacilityIdAndDate(facilityId, getTime().getServiceDateFormatter().format(Time.getNow()));
    }

    public final ACPUtils getAcpUtils() {
        ACPUtils aCPUtils = this.acpUtils;
        if (aCPUtils != null) {
            return aCPUtils;
        }
        Intrinsics.throwUninitializedPropertyAccessException("acpUtils");
        return null;
    }

    public final ScheduleDAO getScheduleDAO() {
        ScheduleDAO scheduleDAO = this.scheduleDAO;
        if (scheduleDAO != null) {
            return scheduleDAO;
        }
        Intrinsics.throwUninitializedPropertyAccessException("scheduleDAO");
        return null;
    }

    public final SHDRTime getTime() {
        SHDRTime sHDRTime = this.time;
        if (sHDRTime != null) {
            return sHDRTime;
        }
        Intrinsics.throwUninitializedPropertyAccessException("time");
        return null;
    }

    @Override // com.disney.wdpro.tangram_ui.tabGroup.BaseTabGroupCellWrapper
    public void initParkHour(TabGroupCalendarView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        List<? extends ParkHourEntry> list = this.themeParks;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("themeParks");
            list = null;
        }
        List<Schedule> scheduleByFacilityId = getScheduleByFacilityId(list.get(0).getFacilityId());
        if (scheduleByFacilityId != null && scheduleByFacilityId.isEmpty()) {
            StatusCopyUtils statusCopyUtils = StatusCopyUtils.INSTANCE;
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            view.setParkHourData(null, null, false, statusCopyUtils.getCloseCopy(context, null, getAcpUtils()));
            return;
        }
        Schedule schedule = scheduleByFacilityId != null ? scheduleByFacilityId.get(0) : null;
        SimpleDateFormat simpleDateFormatCreateFormatter = getTime().createFormatter("HH:mm");
        String str = schedule != null ? simpleDateFormatCreateFormatter.format(new Date(schedule.getStartDate())) : null;
        String str2 = schedule != null ? simpleDateFormatCreateFormatter.format(new Date(schedule.getEndDate())) : null;
        StatusCopyUtils statusCopyUtils2 = StatusCopyUtils.INSTANCE;
        boolean zIsScheduleOpen = statusCopyUtils2.isScheduleOpen(schedule != null ? schedule.getType() : null);
        Context context2 = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        view.setParkHourData(str, str2, zIsScheduleOpen, statusCopyUtils2.getCloseCopy(context2, schedule != null ? schedule.getType() : null, getAcpUtils()));
    }

    @Override // com.disney.wdpro.tangram_ui.tabGroup.BaseTabGroupCellWrapper, com.disney.wdpro.tangram.structure.cell.BaseCompositeCell
    public void initWrapperView(TabGroupCellWrapperView wrapperView, SegmentBean cardData) {
        Intrinsics.checkNotNullParameter(wrapperView, "wrapperView");
        Intrinsics.checkNotNullParameter(cardData, "cardData");
        Context context = wrapperView.getContext();
        this.wrapperContext = context;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("wrapperContext");
            context = null;
        }
        Object applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.park.ParkLibComponentProvider");
        ParkLibComponent parkLibComponent = ((ParkLibComponentProvider) applicationContext).getParkLibComponent();
        parkLibComponent.inject(this);
        this.themeParks = parkLibComponent.getParkHourEntryList();
        super.initWrapperView(wrapperView, cardData);
    }

    public final void setAcpUtils(ACPUtils aCPUtils) {
        Intrinsics.checkNotNullParameter(aCPUtils, "<set-?>");
        this.acpUtils = aCPUtils;
    }

    public final void setScheduleDAO(ScheduleDAO scheduleDAO) {
        Intrinsics.checkNotNullParameter(scheduleDAO, "<set-?>");
        this.scheduleDAO = scheduleDAO;
    }

    public final void setTime(SHDRTime sHDRTime) {
        Intrinsics.checkNotNullParameter(sHDRTime, "<set-?>");
        this.time = sHDRTime;
    }
}
