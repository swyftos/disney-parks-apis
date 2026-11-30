package com.disney.wdpro.eservices_ui.olci.mvp.model;

import android.app.Activity;
import com.disney.wdpro.eservices_ui.commons.utils.DateTimeUtils;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.RoomCheckInDetails;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.CheckInStaticContent;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.CommonContent;
import com.disney.wdpro.eservices_ui.olci.domain.CheckInData;
import com.disney.wdpro.eservices_ui.olci.ui.adapters.model.EditArrivalViewModel;
import com.disney.wdpro.eservices_ui.olci.ui.fragments.EditArrivalFragment;
import com.disney.wdpro.eservices_ui.olci.utils.OlciAnalyticsUtils;
import com.disney.wdpro.eservices_ui.olci.utils.ValidationUtils;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\b\u0017\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\"\u0010\n\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0012J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u0011H\u0012J&\u0010\u0016\u001a\u00020\u00172\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00152\b\u0010\u0019\u001a\u0004\u0018\u00010\u0015H\u0016J\u001a\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u00152\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\u0012\u0010\u001c\u001a\u00020\u00172\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\u0012\u0010\u001d\u001a\u00020\u00172\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\u0012\u0010\u001e\u001a\u00020\u00172\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/mvp/model/EditArrivalModel;", "Lcom/disney/wdpro/eservices_ui/olci/mvp/model/OlciModel;", "validationUtils", "Lcom/disney/wdpro/eservices_ui/olci/utils/ValidationUtils;", "dateTimeUtils", "Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;", "analyticsUtils", "Lcom/disney/wdpro/eservices_ui/olci/utils/OlciAnalyticsUtils;", "<init>", "(Lcom/disney/wdpro/eservices_ui/olci/utils/ValidationUtils;Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;Lcom/disney/wdpro/eservices_ui/olci/utils/OlciAnalyticsUtils;)V", "getEditArrivalViewModel", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/model/EditArrivalViewModel;", "activity", "Landroid/app/Activity;", "roomCheckInDetails", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/RoomCheckInDetails;", "checkInData", "Lcom/disney/wdpro/eservices_ui/olci/domain/CheckInData;", "commonContent", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/CommonContent;", "getArrivalTimeLabel", "", "saveArrivalTime", "", "time", "timeLabel", "trackEditArrivalContinueButton", "arrivalTimeLabel", "trackEditArrivalBackButton", "trackStateEditArrivalScreen", "trackEditArrivalDismissButton", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class EditArrivalModel extends OlciModel {
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public EditArrivalModel(@NotNull ValidationUtils validationUtils, @NotNull DateTimeUtils dateTimeUtils, @NotNull OlciAnalyticsUtils olciAnalyticsUtils) {
        super(validationUtils, dateTimeUtils, olciAnalyticsUtils);
        Intrinsics.checkNotNullParameter(validationUtils, "validationUtils");
        Intrinsics.checkNotNullParameter(dateTimeUtils, "dateTimeUtils");
        Intrinsics.checkNotNullParameter(olciAnalyticsUtils, "analyticsUtils");
    }

    private String getArrivalTimeLabel(CheckInData checkInData) {
        return "";
    }

    @NotNull
    public EditArrivalViewModel getEditArrivalViewModel(@Nullable Activity activity) {
        CommonContent commonContent;
        RoomCheckInDetails roomCheckInDetails = getRoomCheckInDetails(activity);
        CheckInData checkInData = getCheckInData(activity);
        CheckInStaticContent olciStaticContent = getOlciStaticContent(activity);
        if (olciStaticContent == null || (commonContent = olciStaticContent.getCommonContent()) == null) {
            commonContent = new CommonContent(null, null, null, null, 15, null);
        }
        Intrinsics.checkNotNull(checkInData);
        return getEditArrivalViewModel(roomCheckInDetails, checkInData, commonContent);
    }

    public void saveArrivalTime(@Nullable Activity activity, @Nullable String time, @Nullable String timeLabel) {
        getCheckInData(activity);
    }

    public void trackEditArrivalBackButton(@Nullable Activity activity) {
        this.analyticsUtils.trackEditArrivalBackButton(getAnalyticsData(activity));
    }

    public void trackEditArrivalContinueButton(@NotNull String arrivalTimeLabel, @Nullable Activity activity) {
        Intrinsics.checkNotNullParameter(arrivalTimeLabel, "arrivalTimeLabel");
        this.analyticsUtils.trackEditArrivalContinueButton(arrivalTimeLabel, getAnalyticsData(activity));
    }

    public void trackEditArrivalDismissButton(@Nullable Activity activity) {
        this.analyticsUtils.trackEditArrivalDismissButton(getAnalyticsData(activity));
    }

    public void trackStateEditArrivalScreen(@Nullable Activity activity) {
        OlciAnalyticsUtils olciAnalyticsUtils = this.analyticsUtils;
        String simpleName = EditArrivalFragment.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        olciAnalyticsUtils.trackStateEditArrivalScreen(simpleName, getAnalyticsData(activity));
    }

    private EditArrivalViewModel getEditArrivalViewModel(RoomCheckInDetails roomCheckInDetails, CheckInData checkInData, CommonContent commonContent) {
        return new EditArrivalViewModel(getArrivalDate(roomCheckInDetails), getArrivalTimeFromCheckInData(checkInData), getArrivalTimeLabel(checkInData), getDefaultArrivalTime(roomCheckInDetails), getDefaultArrivalTimeLabel(roomCheckInDetails), commonContent);
    }
}
