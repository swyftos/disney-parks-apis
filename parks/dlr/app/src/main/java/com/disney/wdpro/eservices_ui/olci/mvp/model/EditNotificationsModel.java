package com.disney.wdpro.eservices_ui.olci.mvp.model;

import android.app.Activity;
import android.content.Context;
import com.disney.wdpro.eservices_ui.commons.utils.DateTimeUtils;
import com.disney.wdpro.eservices_ui.olci.R;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.GeneralInfo;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.RoomCheckInDetails;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.CheckInStaticContent;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.CommonContent;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.ResortCommunicationSection;
import com.disney.wdpro.eservices_ui.olci.domain.CheckInData;
import com.disney.wdpro.eservices_ui.olci.ui.adapters.model.EditNotificationsViewModel;
import com.disney.wdpro.eservices_ui.olci.utils.NotificationAnalyticsUtils;
import com.disney.wdpro.eservices_ui.olci.utils.OlciAnalyticsUtils;
import com.disney.wdpro.eservices_ui.olci.utils.ParsingUtils;
import com.disney.wdpro.eservices_ui.olci.utils.ValidationUtils;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\r\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J&\u0010\u0012\u001a\u00020\u00132\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016J\u0012\u0010\u0017\u001a\u00020\u00152\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\u0012\u0010\u0018\u001a\u00020\u00152\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\u0012\u0010\u0019\u001a\u00020\u00152\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\u0012\u0010\u001a\u001a\u00020\u00132\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\u0012\u0010\u001b\u001a\u00020\u00132\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\u0012\u0010\u001c\u001a\u00020\u00132\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\u0012\u0010\u001d\u001a\u00020\u00132\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J&\u0010\u001e\u001a\u00020\u00132\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\u0010\u001f\u001a\u0004\u0018\u00010\u00152\b\u0010 \u001a\u0004\u0018\u00010\u0015H\u0016J\u0014\u0010!\u001a\u0004\u0018\u00010\"2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\u0014\u0010#\u001a\u0004\u0018\u00010\"2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\u0014\u0010$\u001a\u0004\u0018\u00010\"2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016R\u000e\u0010\b\u001a\u00020\tX\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0092\u0004¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/mvp/model/EditNotificationsModel;", "Lcom/disney/wdpro/eservices_ui/olci/mvp/model/OlciModel;", "validationUtils", "Lcom/disney/wdpro/eservices_ui/olci/utils/ValidationUtils;", "dateTimeUtils", "Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;", "analyticsUtils", "Lcom/disney/wdpro/eservices_ui/olci/utils/OlciAnalyticsUtils;", "notificationUtils", "Lcom/disney/wdpro/eservices_ui/olci/utils/NotificationAnalyticsUtils;", "parsingUtils", "Lcom/disney/wdpro/eservices_ui/olci/utils/ParsingUtils;", "<init>", "(Lcom/disney/wdpro/eservices_ui/olci/utils/ValidationUtils;Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;Lcom/disney/wdpro/eservices_ui/olci/utils/OlciAnalyticsUtils;Lcom/disney/wdpro/eservices_ui/olci/utils/NotificationAnalyticsUtils;Lcom/disney/wdpro/eservices_ui/olci/utils/ParsingUtils;)V", "getViewModel", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/model/EditNotificationsViewModel;", "activity", "Landroid/app/Activity;", "saveNotificationsToCheckInData", "", "emailNotification", "", "mobileNotification", "getEmptyError", "getInvalidEmailError", "getInvalidMobilePhoneError", "trackStateEditNotificationsScreen", "trackEditNotificationsBackButton", "trackEditNotificationsDismissButton", "trackViewNotificationDetailsNorgie", "trackEditNotificationsContinueButton", "newEmailNotification", "newMobileNotification", "getNotificationsTermsAndConditions", "", "getNotificationsTitle", "getNotificationsDescription", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class EditNotificationsModel extends OlciModel {
    public static final int $stable = 8;

    @NotNull
    private final NotificationAnalyticsUtils notificationUtils;

    @NotNull
    private final ParsingUtils parsingUtils;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public EditNotificationsModel(@NotNull ValidationUtils validationUtils, @NotNull DateTimeUtils dateTimeUtils, @NotNull OlciAnalyticsUtils olciAnalyticsUtils, @NotNull NotificationAnalyticsUtils notificationAnalyticsUtils, @NotNull ParsingUtils parsingUtils) {
        super(validationUtils, dateTimeUtils, olciAnalyticsUtils);
        Intrinsics.checkNotNullParameter(validationUtils, "validationUtils");
        Intrinsics.checkNotNullParameter(dateTimeUtils, "dateTimeUtils");
        Intrinsics.checkNotNullParameter(olciAnalyticsUtils, "analyticsUtils");
        Intrinsics.checkNotNullParameter(notificationAnalyticsUtils, "notificationUtils");
        Intrinsics.checkNotNullParameter(parsingUtils, "parsingUtils");
        this.notificationUtils = notificationAnalyticsUtils;
        this.parsingUtils = parsingUtils;
    }

    @NotNull
    public String getEmptyError(@Nullable Activity activity) {
        ResortCommunicationSection resortCommunicationSection;
        String emptyError;
        CheckInStaticContent olciStaticContent = getOlciStaticContent(activity);
        return (olciStaticContent == null || (resortCommunicationSection = olciStaticContent.getResortCommunicationSection()) == null || (emptyError = resortCommunicationSection.getEmptyError()) == null) ? "" : emptyError;
    }

    @NotNull
    public String getInvalidEmailError(@Nullable Activity activity) {
        ResortCommunicationSection resortCommunicationSection;
        String invalidEmail;
        CheckInStaticContent olciStaticContent = getOlciStaticContent(activity);
        return (olciStaticContent == null || (resortCommunicationSection = olciStaticContent.getResortCommunicationSection()) == null || (invalidEmail = resortCommunicationSection.getInvalidEmail()) == null) ? "" : invalidEmail;
    }

    @NotNull
    public String getInvalidMobilePhoneError(@Nullable Activity activity) {
        ResortCommunicationSection resortCommunicationSection;
        String invalidPhone;
        CheckInStaticContent olciStaticContent = getOlciStaticContent(activity);
        return (olciStaticContent == null || (resortCommunicationSection = olciStaticContent.getResortCommunicationSection()) == null || (invalidPhone = resortCommunicationSection.getInvalidPhone()) == null) ? "" : invalidPhone;
    }

    @Nullable
    public CharSequence getNotificationsDescription(@Nullable Activity activity) {
        GeneralInfo generalInfo;
        RoomCheckInDetails roomCheckInDetails = getRoomCheckInDetails(activity);
        if (roomCheckInDetails == null || (generalInfo = roomCheckInDetails.getGeneralInfo()) == null) {
            return null;
        }
        return ParsingUtils.getParsedString$default(this.parsingUtils, generalInfo.getNotificationsTermsConditionsDescription(), 0, 2, null);
    }

    @Nullable
    public CharSequence getNotificationsTermsAndConditions(@Nullable Activity activity) {
        GeneralInfo generalInfo;
        Context baseContext;
        RoomCheckInDetails roomCheckInDetails = getRoomCheckInDetails(activity);
        if (roomCheckInDetails == null || (generalInfo = roomCheckInDetails.getGeneralInfo()) == null) {
            return null;
        }
        return this.parsingUtils.getParsedString(generalInfo.getNotificationsTermsConditions(), (activity == null || (baseContext = activity.getBaseContext()) == null) ? 0 : androidx.core.content.a.getColor(baseContext, R.color.snowball_active_blue));
    }

    @Nullable
    public CharSequence getNotificationsTitle(@Nullable Activity activity) {
        GeneralInfo generalInfo;
        RoomCheckInDetails roomCheckInDetails = getRoomCheckInDetails(activity);
        if (roomCheckInDetails == null || (generalInfo = roomCheckInDetails.getGeneralInfo()) == null) {
            return null;
        }
        return ParsingUtils.getParsedString$default(this.parsingUtils, generalInfo.getNotificationsTermsConditionsTitle(), 0, 2, null);
    }

    @NotNull
    public EditNotificationsViewModel getViewModel(@Nullable Activity activity) {
        ResortCommunicationSection resortCommunicationSection;
        CommonContent commonContent;
        CheckInStaticContent olciStaticContent = getOlciStaticContent(activity);
        String emailNotification = getEmailNotification(activity);
        String mobileNotification = getMobileNotification(activity);
        CharSequence notificationsTermsAndConditions = getNotificationsTermsAndConditions(activity);
        CharSequence notificationsTitle = getNotificationsTitle(activity);
        CharSequence notificationsDescription = getNotificationsDescription(activity);
        if (olciStaticContent == null || (resortCommunicationSection = olciStaticContent.getResortCommunicationSection()) == null) {
            resortCommunicationSection = new ResortCommunicationSection(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 131071, null);
        }
        return new EditNotificationsViewModel(emailNotification, mobileNotification, notificationsTermsAndConditions, notificationsTitle, notificationsDescription, resortCommunicationSection, (olciStaticContent == null || (commonContent = olciStaticContent.getCommonContent()) == null) ? new CommonContent(null, null, null, null, 15, null) : commonContent);
    }

    public void saveNotificationsToCheckInData(@Nullable Activity activity, @Nullable String emailNotification, @Nullable String mobileNotification) {
        CheckInData checkInData = getCheckInData(activity);
        checkInData.setEmailNotification(emailNotification);
        checkInData.setMobileNotification(mobileNotification);
    }

    public void trackEditNotificationsBackButton(@Nullable Activity activity) {
        this.analyticsUtils.trackEditNotificationsBackButton(getAnalyticsData(activity));
    }

    public void trackEditNotificationsContinueButton(@Nullable Activity activity, @Nullable String newEmailNotification, @Nullable String newMobileNotification) {
        String actionToSend = this.notificationUtils.getActionToSend(getEmailNotification(activity), newEmailNotification, getMobileNotification(activity), newMobileNotification);
        if (actionToSend == null || actionToSend.length() == 0) {
            return;
        }
        this.analyticsUtils.trackEditNotificationsContinueButton(this.notificationUtils.getNotificationValueOptin(newEmailNotification), this.notificationUtils.getNotificationValueOptin(newMobileNotification), actionToSend, getAnalyticsData(activity));
    }

    public void trackEditNotificationsDismissButton(@Nullable Activity activity) {
        this.analyticsUtils.trackEditNotificationsDismissButton(getAnalyticsData(activity));
    }

    public void trackStateEditNotificationsScreen(@Nullable Activity activity) {
        this.analyticsUtils.trackStateEditNotificationsScreen(getAnalyticsData(activity));
    }

    public void trackViewNotificationDetailsNorgie(@Nullable Activity activity) {
        this.analyticsUtils.trackViewNotificationDetailsNorgie(getAnalyticsData(activity));
    }
}
