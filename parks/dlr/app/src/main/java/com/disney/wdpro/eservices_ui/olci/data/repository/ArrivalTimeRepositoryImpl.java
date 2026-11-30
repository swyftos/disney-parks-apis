package com.disney.wdpro.eservices_ui.olci.data.repository;

import com.disney.wdpro.eservices_ui.commons.utils.DateTimeUtils;
import com.disney.wdpro.eservices_ui.olci.data.datasource.local.checkin.CheckInLocalDataSource;
import com.disney.wdpro.eservices_ui.olci.data.datasource.local.content.CheckInStaticCopiesLocalDataSource;
import com.disney.wdpro.eservices_ui.olci.data.datasource.local.content.StaticContentLocalDataSource;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.GeneralInfo;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.RoomCheckInDetails;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.ArrivalTimeCopies;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.ArrivalTimeDetailCopies;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.ArrivalTimeRange;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.CheckInAllCopies;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.CheckInStaticContent;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.CheckInStaticContentResKt;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.CheckInStaticCopies;
import com.disney.wdpro.eservices_ui.olci.domain.repository.ArrivalTimeRepository;
import com.disney.wdpro.eservices_ui.olci.ui.screens.model.ArrivalTimeData;
import com.disney.wdpro.service.model.resort.ResortItem;
import java.util.Date;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB)\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u0004\u0018\u00010\rH\u0096@¢\u0006\u0002\u0010\u000eJ\n\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0010H\u0016J\n\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0002J\n\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0002J\u0018\u0010\u0017\u001a\u00020\u00182\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u001aH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/repository/ArrivalTimeRepositoryImpl;", "Lcom/disney/wdpro/eservices_ui/olci/domain/repository/ArrivalTimeRepository;", "checkInLocalDataSource", "Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/checkin/CheckInLocalDataSource;", "staticCopiesRepository", "Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/content/CheckInStaticCopiesLocalDataSource;", "staticContentLocalDataSource", "Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/content/StaticContentLocalDataSource;", "dateTimeUtils", "Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;", "<init>", "(Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/checkin/CheckInLocalDataSource;Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/content/CheckInStaticCopiesLocalDataSource;Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/content/StaticContentLocalDataSource;Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;)V", "fetchArrivalTimeData", "Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/ArrivalTimeData;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getSelectedTimeSlot", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ArrivalTimeRange;", "saveSelectedTimeSlot", "", "timeSlot", "getArrivalTimeFormatted", "", "getStandardCheckInTime", "isDvcArrivalTimeRange", "", "arrivalTimeRange", "", "Companion", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ArrivalTimeRepositoryImpl implements ArrivalTimeRepository {

    @NotNull
    private static final String DVC_ARRIVAL_TIME_KEY = "15:59:00";

    @NotNull
    private static final String DVC_CHECK_IN_TIME = "4:00 PM";

    @NotNull
    private static final String NON_DVC_ARRIVAL_TIME_KEY = "14:59:00";

    @NotNull
    private static final String NON_DVC_CHECK_IN_TIME = "3:00 PM";

    @NotNull
    private final CheckInLocalDataSource checkInLocalDataSource;

    @NotNull
    private final DateTimeUtils dateTimeUtils;

    @NotNull
    private final StaticContentLocalDataSource staticContentLocalDataSource;

    @NotNull
    private final CheckInStaticCopiesLocalDataSource staticCopiesRepository;
    public static final int $stable = 8;

    @Inject
    public ArrivalTimeRepositoryImpl(@NotNull CheckInLocalDataSource checkInLocalDataSource, @NotNull CheckInStaticCopiesLocalDataSource checkInStaticCopiesLocalDataSource, @NotNull StaticContentLocalDataSource staticContentLocalDataSource, @NotNull DateTimeUtils dateTimeUtils) {
        Intrinsics.checkNotNullParameter(checkInLocalDataSource, "checkInLocalDataSource");
        Intrinsics.checkNotNullParameter(checkInStaticCopiesLocalDataSource, "staticCopiesRepository");
        Intrinsics.checkNotNullParameter(staticContentLocalDataSource, "staticContentLocalDataSource");
        Intrinsics.checkNotNullParameter(dateTimeUtils, "dateTimeUtils");
        this.checkInLocalDataSource = checkInLocalDataSource;
        this.staticCopiesRepository = checkInStaticCopiesLocalDataSource;
        this.staticContentLocalDataSource = staticContentLocalDataSource;
        this.dateTimeUtils = dateTimeUtils;
    }

    private final String getArrivalTimeFormatted() {
        ResortItem resortItem = this.checkInLocalDataSource.getResortItem();
        if (resortItem == null) {
            return null;
        }
        DateTimeUtils dateTimeUtils = this.dateTimeUtils;
        Date startDateTime = resortItem.getStartDateTime();
        Intrinsics.checkNotNullExpressionValue(startDateTime, "getStartDateTime(...)");
        return dateTimeUtils.getFormattedDate(startDateTime);
    }

    private final String getStandardCheckInTime() {
        GeneralInfo generalInfo;
        RoomCheckInDetails roomCheckInDetails = this.checkInLocalDataSource.getRoomCheckInDetails();
        return this.dateTimeUtils.convertFromServerTimeToAmPmFormat((roomCheckInDetails == null || (generalInfo = roomCheckInDetails.getGeneralInfo()) == null) ? null : generalInfo.getStandardCheckInTime());
    }

    private final boolean isDvcArrivalTimeRange(List<ArrivalTimeRange> arrivalTimeRange) {
        ArrivalTimeRange arrivalTimeRange2;
        return Intrinsics.areEqual((arrivalTimeRange == null || (arrivalTimeRange2 = (ArrivalTimeRange) CollectionsKt.firstOrNull(arrivalTimeRange)) == null) ? null : arrivalTimeRange2.getKey(), DVC_ARRIVAL_TIME_KEY);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0037  */
    @Override // com.disney.wdpro.eservices_ui.olci.domain.repository.ArrivalTimeRepository
    @Nullable
    public Object fetchArrivalTimeData(@NotNull Continuation<? super ArrivalTimeData> continuation) {
        List<ArrivalTimeRange> nonDvcArrivalTimeRange;
        String strReplace$default;
        CheckInAllCopies strings;
        ArrivalTimeCopies arrivalTime;
        CheckInStaticCopies checkInStaticCopies = this.staticCopiesRepository.getCheckInStaticCopies();
        ArrivalTimeDetailCopies arrivalTimeDetailCopiesCopy$default = null;
        ArrivalTimeDetailCopies detailView = (checkInStaticCopies == null || (strings = checkInStaticCopies.getStrings()) == null || (arrivalTime = strings.getArrivalTime()) == null) ? null : arrivalTime.getDetailView();
        CheckInStaticContent checkInStaticContent = this.staticContentLocalDataSource.getCheckInStaticContent();
        boolean zIsDvcArrivalTimeRange = isDvcArrivalTimeRange(checkInStaticContent != null ? checkInStaticContent.getArrivalTimeRange() : null);
        if (zIsDvcArrivalTimeRange) {
            if (detailView != null) {
                nonDvcArrivalTimeRange = detailView.getDvcArrivalTimeRange();
            } else {
                nonDvcArrivalTimeRange = null;
            }
        } else if (detailView != null) {
            nonDvcArrivalTimeRange = detailView.getNonDvcArrivalTimeRange();
        } else {
            nonDvcArrivalTimeRange = null;
        }
        if (nonDvcArrivalTimeRange == null) {
            nonDvcArrivalTimeRange = CollectionsKt.emptyList();
        }
        List<ArrivalTimeRange> list = nonDvcArrivalTimeRange;
        String str = zIsDvcArrivalTimeRange ? DVC_CHECK_IN_TIME : NON_DVC_CHECK_IN_TIME;
        if (detailView != null) {
            String headerText = detailView.getHeaderText();
            if (headerText != null) {
                String arrivalTimeFormatted = getArrivalTimeFormatted();
                if (arrivalTimeFormatted == null) {
                    arrivalTimeFormatted = "";
                }
                strReplace$default = StringsKt.replace$default(headerText, CheckInStaticContentResKt.ARRIVAL_DATE_PARAM, arrivalTimeFormatted, false, 4, (Object) null);
            } else {
                strReplace$default = null;
            }
            String footerText = detailView.getFooterText();
            arrivalTimeDetailCopiesCopy$default = ArrivalTimeDetailCopies.copy$default(detailView, null, null, strReplace$default, footerText != null ? StringsKt.replace$default(footerText, CheckInStaticContentResKt.STANDARD_RESORT_ARRIVAL_TIME_PARAM, str, false, 4, (Object) null) : null, null, null, null, 115, null);
        }
        return new ArrivalTimeData(list, arrivalTimeDetailCopiesCopy$default);
    }

    @Override // com.disney.wdpro.eservices_ui.olci.domain.repository.ArrivalTimeRepository
    @Nullable
    public ArrivalTimeRange getSelectedTimeSlot() {
        String selectedArrivalTimeKey = this.checkInLocalDataSource.getSelectedArrivalTimeKey();
        String selectedArrivalTimeValue = this.checkInLocalDataSource.getSelectedArrivalTimeValue();
        if (selectedArrivalTimeKey == null || selectedArrivalTimeValue == null) {
            return null;
        }
        return new ArrivalTimeRange(selectedArrivalTimeKey, selectedArrivalTimeValue);
    }

    @Override // com.disney.wdpro.eservices_ui.olci.domain.repository.ArrivalTimeRepository
    public void saveSelectedTimeSlot(@NotNull ArrivalTimeRange timeSlot) {
        Intrinsics.checkNotNullParameter(timeSlot, "timeSlot");
        CheckInLocalDataSource checkInLocalDataSource = this.checkInLocalDataSource;
        String key = timeSlot.getKey();
        if (key == null) {
            key = "";
        }
        String value = timeSlot.getValue();
        checkInLocalDataSource.saveArrivalTime(key, value != null ? value : "");
    }
}
