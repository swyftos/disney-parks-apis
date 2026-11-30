package com.disney.wdpro.eservices_ui.olci.mvp.model;

import android.app.Activity;
import android.content.Context;
import android.location.Location;
import com.disney.wdpro.commons.monitor.l;
import com.disney.wdpro.commons.monitor.v;
import com.disney.wdpro.eservices_ui.commons.domain.ProfileUserInfoManager;
import com.disney.wdpro.eservices_ui.commons.manager.CommonsManager;
import com.disney.wdpro.eservices_ui.commons.manager.ResortManager;
import com.disney.wdpro.eservices_ui.commons.utils.CommonPreferencesUtils;
import com.disney.wdpro.eservices_ui.commons.utils.DateTimeUtils;
import com.disney.wdpro.eservices_ui.commons.utils.ResortConfigurationChecker;
import com.disney.wdpro.eservices_ui.commons.utils.ResortConfigurationHelper;
import com.disney.wdpro.eservices_ui.olci.R;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.Accommodation;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.AdditionalInfo;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.GeneralInfo;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.GuestAddress;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.PaymentSessionResponse;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.RoomCheckInDetails;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.TravelPlanSegmentDetails;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.CheckInStaticContent;
import com.disney.wdpro.eservices_ui.olci.domain.AnalyticsData;
import com.disney.wdpro.eservices_ui.olci.domain.CheckInData;
import com.disney.wdpro.eservices_ui.olci.manager.CheckInManager;
import com.disney.wdpro.eservices_ui.olci.manager.OlciStaticContentManager;
import com.disney.wdpro.eservices_ui.olci.ui.adapters.model.RequiredViewModel;
import com.disney.wdpro.eservices_ui.olci.ui.adapters.model.TimeSliderItem;
import com.disney.wdpro.eservices_ui.olci.utils.OlciAnalyticsUtils;
import com.disney.wdpro.eservices_ui.olci.utils.OlciNewRelicUtils;
import com.disney.wdpro.eservices_ui.olci.utils.ParsingUtils;
import com.disney.wdpro.eservices_ui.olci.utils.ValidationUtils;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.service.model.Address;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b$\b\u0017\u0018\u0000 `2\u00020\u0001:\u0001`B\u0089\u0001\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010#J\u0019\u0010'\u001a\u00020&2\b\u0010%\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\b'\u0010(J%\u0010,\u001a\u0004\u0018\u00010+2\b\u0010%\u001a\u0004\u0018\u00010$2\b\u0010*\u001a\u0004\u0018\u00010)H\u0016¢\u0006\u0004\b,\u0010-J\u001b\u0010.\u001a\u0004\u0018\u00010+2\b\u0010*\u001a\u0004\u0018\u00010)H\u0016¢\u0006\u0004\b.\u0010/J\u001b\u00100\u001a\u0004\u0018\u00010+2\b\u0010*\u001a\u0004\u0018\u00010)H\u0016¢\u0006\u0004\b0\u0010/J\u0019\u00102\u001a\u0002012\b\u0010*\u001a\u0004\u0018\u00010)H\u0014¢\u0006\u0004\b2\u00103J\u0019\u00102\u001a\u0002012\b\u0010%\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\b2\u00104J\u0019\u00105\u001a\u0002012\b\u0010%\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\b5\u00104J#\u00109\u001a\u0002082\b\u0010%\u001a\u0004\u0018\u00010$2\b\u00107\u001a\u0004\u0018\u000106H\u0016¢\u0006\u0004\b9\u0010:J\u0019\u0010;\u001a\u0002082\b\u0010%\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\b;\u0010<J#\u0010?\u001a\u0002082\b\u0010>\u001a\u0004\u0018\u00010=2\b\u0010%\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\b?\u0010@J#\u0010B\u001a\u0002082\b\u0010%\u001a\u0004\u0018\u00010$2\b\u0010A\u001a\u0004\u0018\u00010&H\u0016¢\u0006\u0004\bB\u0010CJ1\u0010G\u001a\u0002082\b\u0010%\u001a\u0004\u0018\u00010$2\u0006\u0010D\u001a\u0002012\u0006\u0010E\u001a\u0002012\u0006\u0010F\u001a\u000201H\u0016¢\u0006\u0004\bG\u0010HJ\u0019\u0010I\u001a\u0002082\b\u0010%\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\bI\u0010<J\u0019\u0010J\u001a\u0002082\b\u0010%\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\bJ\u0010<J\u0019\u0010K\u001a\u0002082\b\u0010%\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\bK\u0010<J\u0019\u0010L\u001a\u0002082\b\u0010%\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\bL\u0010<J\u0019\u0010M\u001a\u0002082\b\u0010%\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\bM\u0010<J\u000f\u0010N\u001a\u000208H\u0016¢\u0006\u0004\bN\u0010OJ\u0019\u0010P\u001a\u0002082\b\u0010%\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\bP\u0010<J\u000f\u0010Q\u001a\u000201H\u0016¢\u0006\u0004\bQ\u0010RJ\u000f\u0010S\u001a\u000201H\u0016¢\u0006\u0004\bS\u0010RJ\u0019\u0010T\u001a\u0002082\b\u0010%\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\bT\u0010<J\u0019\u0010U\u001a\u0002082\b\u0010%\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\bU\u0010<R\"\u0010\u0011\u001a\u00020\u00108\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010V\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR\u0014\u0010\u0013\u001a\u00020\u00128\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010[R\u0014\u0010\u0015\u001a\u00020\u00148\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\\R\u0016\u0010]\u001a\u0002018\u0012@\u0012X\u0092\u000e¢\u0006\u0006\n\u0004\b]\u0010^R\u0016\u0010_\u001a\u0002018\u0012@\u0012X\u0092\u000e¢\u0006\u0006\n\u0004\b_\u0010^¨\u0006a"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/mvp/model/RequiredModel;", "Lcom/disney/wdpro/eservices_ui/olci/mvp/model/OlciModel;", "Lcom/disney/wdpro/eservices_ui/olci/utils/ValidationUtils;", "validationUtils", "Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;", "dateTimeUtils", "Lcom/disney/wdpro/eservices_ui/olci/utils/OlciAnalyticsUtils;", "analyticsUtils", "Lcom/disney/wdpro/commons/monitor/v;", "reachabilityMonitor", "Lcom/disney/wdpro/eservices_ui/commons/manager/ResortManager;", "resortManager", "Lcom/disney/wdpro/eservices_ui/olci/manager/CheckInManager;", "checkInManager", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "profileManager", "Lcom/disney/wdpro/eservices_ui/commons/domain/ProfileUserInfoManager;", "profileUserInfoManager", "Lcom/disney/wdpro/commons/monitor/l;", "locationMonitor", "Lcom/disney/wdpro/eservices_ui/olci/utils/ParsingUtils;", "parsingUtils", "Lcom/disney/wdpro/eservices_ui/commons/utils/ResortConfigurationHelper;", "resortConfigurationHelper", "Lcom/disney/wdpro/eservices_ui/commons/utils/ResortConfigurationChecker;", "resortConfigurationChecker", "Lcom/disney/wdpro/eservices_ui/commons/manager/CommonsManager;", "commonsManager", "Lcom/disney/wdpro/eservices_ui/olci/manager/OlciStaticContentManager;", "olciStaticContentManager", "Lcom/disney/wdpro/eservices_ui/olci/utils/OlciNewRelicUtils;", "olciNewRelicUtils", "Lcom/disney/wdpro/eservices_ui/commons/utils/CommonPreferencesUtils;", "preferencesUtils", "<init>", "(Lcom/disney/wdpro/eservices_ui/olci/utils/ValidationUtils;Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;Lcom/disney/wdpro/eservices_ui/olci/utils/OlciAnalyticsUtils;Lcom/disney/wdpro/commons/monitor/v;Lcom/disney/wdpro/eservices_ui/commons/manager/ResortManager;Lcom/disney/wdpro/eservices_ui/olci/manager/CheckInManager;Lcom/disney/wdpro/profile_ui/manager/ProfileManager;Lcom/disney/wdpro/eservices_ui/commons/domain/ProfileUserInfoManager;Lcom/disney/wdpro/commons/monitor/l;Lcom/disney/wdpro/eservices_ui/olci/utils/ParsingUtils;Lcom/disney/wdpro/eservices_ui/commons/utils/ResortConfigurationHelper;Lcom/disney/wdpro/eservices_ui/commons/utils/ResortConfigurationChecker;Lcom/disney/wdpro/eservices_ui/commons/manager/CommonsManager;Lcom/disney/wdpro/eservices_ui/olci/manager/OlciStaticContentManager;Lcom/disney/wdpro/eservices_ui/olci/utils/OlciNewRelicUtils;Lcom/disney/wdpro/eservices_ui/commons/utils/CommonPreferencesUtils;)V", "Landroid/app/Activity;", "activity", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/model/RequiredViewModel;", "getRequiredViewModel", "(Landroid/app/Activity;)Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/model/RequiredViewModel;", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/RoomCheckInDetails;", "roomCheckInDetails", "", "getNotificationsTermsConditions", "(Landroid/app/Activity;Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/RoomCheckInDetails;)Ljava/lang/CharSequence;", "getNotificationsTitle", "(Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/RoomCheckInDetails;)Ljava/lang/CharSequence;", "getNotificationsDescription", "", "isDmeAccommodation", "(Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/RoomCheckInDetails;)Z", "(Landroid/app/Activity;)Z", "isPinsDataValid", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/model/TimeSliderItem;", "timeSliderItem", "", "saveArrivalTime", "(Landroid/app/Activity;Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/model/TimeSliderItem;)V", "saveAddress", "(Landroid/app/Activity;)V", "", OlciAnalyticsUtils.MOBILE_KEY, "setNotificationMobile", "(Ljava/lang/String;Landroid/app/Activity;)V", "requiredViewModel", "updateCardInViewModel", "(Landroid/app/Activity;Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/model/RequiredViewModel;)V", "addressSectionVisible", "paymentMethodSectionVisible", "magicBandsSectionVisible", "trackContinueAction", "(Landroid/app/Activity;ZZZ)V", "trackRequiredAddAddressButton", "trackEditAddress", "trackSkipFrontDeskExpanded", "trackRequiredTapOnEditCurrentCard", "trackRequiredBackButton", "trackLocation", "()V", "trackStartCheckIn", "isLocationTracked", "()Z", "isCheckInTracked", "trackRequiredScanCreditCard", "trackRequiredAddCreditCardManually", "Lcom/disney/wdpro/eservices_ui/commons/domain/ProfileUserInfoManager;", "getProfileUserInfoManager", "()Lcom/disney/wdpro/eservices_ui/commons/domain/ProfileUserInfoManager;", "setProfileUserInfoManager", "(Lcom/disney/wdpro/eservices_ui/commons/domain/ProfileUserInfoManager;)V", "Lcom/disney/wdpro/commons/monitor/l;", "Lcom/disney/wdpro/eservices_ui/olci/utils/ParsingUtils;", "locationTracked", "Z", "checkInTracked", "Companion", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRequiredModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RequiredModel.kt\ncom/disney/wdpro/eservices_ui/olci/mvp/model/RequiredModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,308:1\n1761#2,3:309\n*S KotlinDebug\n*F\n+ 1 RequiredModel.kt\ncom/disney/wdpro/eservices_ui/olci/mvp/model/RequiredModel\n*L\n113#1:309,3\n*E\n"})
public class RequiredModel extends OlciModel {
    public static final int CHECKED_IN_ERROR_CODE = 400100;

    @NotNull
    public static final String GDS_SYSTEM = "GDSService";
    private static final int SECTION_NOT_VISIBLE_VALUE = 0;
    private static final int SECTION_VISIBLE_VALUE = 1;
    public static final int STATUS_CODE_BAD_REQUEST = 400;
    public static final int STATUS_CODE_FORBIDDEN = 403;
    private boolean checkInTracked;

    @NotNull
    private final l locationMonitor;
    private boolean locationTracked;

    @NotNull
    private final ParsingUtils parsingUtils;

    @NotNull
    private ProfileUserInfoManager profileUserInfoManager;
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public RequiredModel(@NotNull ValidationUtils validationUtils, @NotNull DateTimeUtils dateTimeUtils, @NotNull OlciAnalyticsUtils olciAnalyticsUtils, @NotNull v vVar, @NotNull ResortManager resortManager, @NotNull CheckInManager checkInManager, @NotNull ProfileManager profileManager, @NotNull ProfileUserInfoManager profileUserInfoManager, @NotNull l lVar, @NotNull ParsingUtils parsingUtils, @NotNull ResortConfigurationHelper resortConfigurationHelper, @NotNull ResortConfigurationChecker resortConfigurationChecker, @NotNull CommonsManager commonsManager, @NotNull OlciStaticContentManager olciStaticContentManager, @NotNull OlciNewRelicUtils olciNewRelicUtils, @NotNull CommonPreferencesUtils commonPreferencesUtils) {
        super(validationUtils, dateTimeUtils, olciAnalyticsUtils, vVar, profileUserInfoManager, resortManager, profileManager, checkInManager, resortConfigurationHelper, resortConfigurationChecker, commonsManager, olciStaticContentManager, olciNewRelicUtils, commonPreferencesUtils);
        Intrinsics.checkNotNullParameter(validationUtils, "validationUtils");
        Intrinsics.checkNotNullParameter(dateTimeUtils, "dateTimeUtils");
        Intrinsics.checkNotNullParameter(olciAnalyticsUtils, "analyticsUtils");
        Intrinsics.checkNotNullParameter(vVar, "reachabilityMonitor");
        Intrinsics.checkNotNullParameter(resortManager, "resortManager");
        Intrinsics.checkNotNullParameter(checkInManager, "checkInManager");
        Intrinsics.checkNotNullParameter(profileManager, "profileManager");
        Intrinsics.checkNotNullParameter(profileUserInfoManager, "profileUserInfoManager");
        Intrinsics.checkNotNullParameter(lVar, "locationMonitor");
        Intrinsics.checkNotNullParameter(parsingUtils, "parsingUtils");
        Intrinsics.checkNotNullParameter(resortConfigurationHelper, "resortConfigurationHelper");
        Intrinsics.checkNotNullParameter(resortConfigurationChecker, "resortConfigurationChecker");
        Intrinsics.checkNotNullParameter(commonsManager, "commonsManager");
        Intrinsics.checkNotNullParameter(olciStaticContentManager, "olciStaticContentManager");
        Intrinsics.checkNotNullParameter(olciNewRelicUtils, "olciNewRelicUtils");
        Intrinsics.checkNotNullParameter(commonPreferencesUtils, "preferencesUtils");
        this.profileUserInfoManager = profileUserInfoManager;
        this.locationMonitor = lVar;
        this.parsingUtils = parsingUtils;
    }

    @Nullable
    public CharSequence getNotificationsDescription(@Nullable RoomCheckInDetails roomCheckInDetails) {
        GeneralInfo generalInfo;
        if (roomCheckInDetails == null || (generalInfo = roomCheckInDetails.getGeneralInfo()) == null) {
            return null;
        }
        return ParsingUtils.getParsedString$default(this.parsingUtils, generalInfo.getNotificationsTermsConditionsDescription(), 0, 2, null);
    }

    @Nullable
    public CharSequence getNotificationsTermsConditions(@Nullable Activity activity, @Nullable RoomCheckInDetails roomCheckInDetails) {
        GeneralInfo generalInfo;
        Context baseContext;
        if (roomCheckInDetails == null || (generalInfo = roomCheckInDetails.getGeneralInfo()) == null) {
            return null;
        }
        return this.parsingUtils.getParsedString(generalInfo.getNotificationsTermsConditions(), (activity == null || (baseContext = activity.getBaseContext()) == null) ? 0 : androidx.core.content.a.getColor(baseContext, R.color.snowball_active_blue));
    }

    @Nullable
    public CharSequence getNotificationsTitle(@Nullable RoomCheckInDetails roomCheckInDetails) {
        GeneralInfo generalInfo;
        if (roomCheckInDetails == null || (generalInfo = roomCheckInDetails.getGeneralInfo()) == null) {
            return null;
        }
        return ParsingUtils.getParsedString$default(this.parsingUtils, generalInfo.getNotificationsTermsConditionsTitle(), 0, 2, null);
    }

    @NotNull
    public ProfileUserInfoManager getProfileUserInfoManager() {
        return this.profileUserInfoManager;
    }

    @NotNull
    public RequiredViewModel getRequiredViewModel(@Nullable Activity activity) {
        RequiredModel requiredModel = this;
        RoomCheckInDetails roomCheckInDetails = getRoomCheckInDetails(activity);
        CheckInData checkInData = getCheckInData(activity);
        CheckInStaticContent olciStaticContent = getOlciStaticContent(activity);
        String arrivalDate = requiredModel.getArrivalDate(roomCheckInDetails);
        String arrivalTimeFromCheckInData = requiredModel.getArrivalTimeFromCheckInData(checkInData);
        String defaultArrivalTime = requiredModel.getDefaultArrivalTime(roomCheckInDetails);
        String defaultArrivalTimeLabel = requiredModel.getDefaultArrivalTimeLabel(roomCheckInDetails);
        boolean zHasPreselectedArrivalTime = hasPreselectedArrivalTime(activity);
        int pinsCount = requiredModel.getPinsCount(roomCheckInDetails);
        int pinsToSetCount = requiredModel.getPinsToSetCount(roomCheckInDetails);
        boolean zHasPinsEstablished = hasPinsEstablished(activity);
        String emailNotification = getEmailNotification(activity);
        String mobileNotification = getMobileNotification(activity);
        boolean zIsEditionEnabled = isEditionEnabled(activity);
        CharSequence notificationsTermsConditions = requiredModel.getNotificationsTermsConditions(activity, roomCheckInDetails);
        CharSequence notificationsTitle = requiredModel.getNotificationsTitle(roomCheckInDetails);
        CharSequence notificationsDescription = requiredModel.getNotificationsDescription(roomCheckInDetails);
        Boolean boolIsServiceYourWayOptIn = isServiceYourWayOptIn(activity);
        AdditionalInfo serviceYourWayAdditionalInfo = getServiceYourWayAdditionalInfo(activity);
        boolean zHasPinsToSetForTwoYearsAndOlder = hasPinsToSetForTwoYearsAndOlder(activity);
        PaymentSessionResponse establishPaymentSessionDetails = getEstablishPaymentSessionDetails(activity);
        Boolean shouldShowDpayView = getShouldShowDpayView(activity);
        Intrinsics.checkNotNullExpressionValue(shouldShowDpayView, "getShouldShowDpayView(...)");
        RequiredViewModel requiredViewModel = new RequiredViewModel(arrivalDate, arrivalTimeFromCheckInData, null, defaultArrivalTime, defaultArrivalTimeLabel, zHasPreselectedArrivalTime, pinsCount, pinsToSetCount, zHasPinsEstablished, emailNotification, mobileNotification, zIsEditionEnabled, notificationsTermsConditions, notificationsTitle, notificationsDescription, false, boolIsServiceYourWayOptIn, serviceYourWayAdditionalInfo, olciStaticContent, zHasPinsToSetForTwoYearsAndOlder, establishPaymentSessionDetails, shouldShowDpayView.booleanValue(), hasDpayCard(activity), roomCheckInDetails != null ? roomCheckInDetails.getPreferences() : null);
        Address addressOlciData = getAddressOlciData(activity);
        Address addressProfileData = getAddressProfileData(activity);
        GuestAddress guestAddress = getGuestAddress(activity);
        GuestAddress mdxAccountAddress = getMdxAccountAddress(activity);
        List listListOf = CollectionsKt.listOf(new Object[]{addressOlciData, addressProfileData, guestAddress, mdxAccountAddress});
        if (!(listListOf instanceof Collection) || !listListOf.isEmpty()) {
            Iterator it = listListOf.iterator();
            while (it.hasNext()) {
                if (it.next() != null) {
                    requiredViewModel.setFirstLineAddress(requiredModel.getAddressFirstLine(addressOlciData, addressProfileData, guestAddress, mdxAccountAddress));
                    requiredViewModel.setSecondLineAddress(requiredModel.getAddressSecondLine(addressOlciData, addressProfileData, guestAddress, mdxAccountAddress));
                    requiredViewModel.setThirdLineAddress(requiredModel.getAddressThirdLine(activity, addressOlciData, addressProfileData, guestAddress, mdxAccountAddress));
                    break;
                }
                requiredModel = this;
            }
        }
        if (isEligibleForServiceYourWay(activity)) {
            requiredViewModel.setGiftCardAmount(getServiceYourWayGiftCardAmount(activity));
        }
        return requiredViewModel;
    }

    /* JADX INFO: renamed from: isCheckInTracked, reason: from getter */
    public boolean getCheckInTracked() {
        return this.checkInTracked;
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.model.OlciModel
    protected boolean isDmeAccommodation(@Nullable RoomCheckInDetails roomCheckInDetails) {
        List<Accommodation> listEmptyList;
        TravelPlanSegmentDetails travelPlanSegmentDetails;
        if (!hasAccommodation(roomCheckInDetails)) {
            return false;
        }
        if (roomCheckInDetails == null || (travelPlanSegmentDetails = roomCheckInDetails.getTravelPlanSegmentDetails()) == null || (listEmptyList = travelPlanSegmentDetails.getAccommodation()) == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        Iterator<Accommodation> it = listEmptyList.iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(it.next().getIsDmeAccommodation(), Boolean.TRUE)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: isLocationTracked, reason: from getter */
    public boolean getLocationTracked() {
        return this.locationTracked;
    }

    public boolean isPinsDataValid(@Nullable Activity activity) {
        return !hasPinsToSetForTwoYearsAndOlder(activity) || hasPinsEstablished(activity);
    }

    public void saveAddress(@Nullable Activity activity) {
        getCheckInData(activity);
    }

    public void saveArrivalTime(@Nullable Activity activity, @Nullable TimeSliderItem timeSliderItem) {
        getCheckInData(activity);
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.model.OlciModel
    public void setNotificationMobile(@Nullable String mobile, @Nullable Activity activity) {
        getCheckInData(activity).setMobileNotification(mobile);
    }

    public void setProfileUserInfoManager(@NotNull ProfileUserInfoManager profileUserInfoManager) {
        Intrinsics.checkNotNullParameter(profileUserInfoManager, "<set-?>");
        this.profileUserInfoManager = profileUserInfoManager;
    }

    public void trackContinueAction(@Nullable Activity activity, boolean addressSectionVisible, boolean paymentMethodSectionVisible, boolean magicBandsSectionVisible) {
        String str;
        if (magicBandsSectionVisible) {
            str = isMagicBandsOptedOut(activity) ? "MBOptOut" : "MBOptIn";
        } else {
            str = null;
        }
        this.analyticsUtils.trackRequiredContinueButton(getCheckInData(activity), getAnalyticsData(activity), addressSectionVisible ? 1 : 0, paymentMethodSectionVisible ? 1 : 0, str);
    }

    public void trackEditAddress(@Nullable Activity activity) {
        this.analyticsUtils.trackRequiredEditAddressButton(getAnalyticsData(activity));
    }

    public void trackLocation() {
        Location locationC = this.locationMonitor.c(false);
        if (locationC == null || getProfileUserInfoManager().getSwid() == null) {
            return;
        }
        OlciAnalyticsUtils olciAnalyticsUtils = this.analyticsUtils;
        String swid = getProfileUserInfoManager().getSwid();
        Intrinsics.checkNotNull(swid);
        olciAnalyticsUtils.trackLocation(locationC, swid);
        this.locationTracked = true;
    }

    public void trackRequiredAddAddressButton(@Nullable Activity activity) {
        this.analyticsUtils.trackRequiredAddAddressButton(getAnalyticsData(activity));
    }

    public void trackRequiredAddCreditCardManually(@Nullable Activity activity) {
        this.analyticsUtils.trackRequiredAddCreditCardManually(getAnalyticsData(activity));
    }

    public void trackRequiredBackButton(@Nullable Activity activity) {
        this.analyticsUtils.trackRequiredBackButton(getAnalyticsData(activity));
    }

    public void trackRequiredScanCreditCard(@Nullable Activity activity) {
        this.analyticsUtils.trackRequiredScanCreditCard(getAnalyticsData(activity));
    }

    public void trackRequiredTapOnEditCurrentCard(@Nullable Activity activity) {
        this.analyticsUtils.trackRequiredTapOnEditCurrentCard(getAnalyticsData(activity));
    }

    public void trackSkipFrontDeskExpanded(@Nullable Activity activity) {
        this.analyticsUtils.trackLearnToSkipFrontDeskNorgi(getAnalyticsData(activity));
    }

    public void trackStartCheckIn(@Nullable Activity activity) {
        AnalyticsData analyticsData = getAnalyticsData(activity);
        if (analyticsData != null) {
            this.analyticsUtils.trackStartCheckIn(analyticsData);
            this.checkInTracked = true;
        }
    }

    public void updateCardInViewModel(@Nullable Activity activity, @Nullable RequiredViewModel requiredViewModel) {
        if (requiredViewModel != null) {
            requiredViewModel.setCardNumberLastFourDigits(getCardNumberLastFourDigits(activity));
        }
        if (requiredViewModel != null) {
            requiredViewModel.setCardExpirationMonth(getCardExpirationMonth(activity));
        }
        if (requiredViewModel != null) {
            requiredViewModel.setCardExpirationYear(getCardExpirationYear(activity));
        }
        if (requiredViewModel != null) {
            requiredViewModel.setCardExpirationMonthAccessibility(getCardExpirationMonthAccessibility(activity));
        }
        if (requiredViewModel != null) {
            requiredViewModel.setCardExpirationYearAccessibility(getCardExpirationYearAccessibility(activity));
        }
        if (requiredViewModel != null) {
            requiredViewModel.setCardLogoDrawableId(getCardLogoDrawableId(activity));
        }
        if (requiredViewModel != null) {
            requiredViewModel.setCardType(getCardType(activity));
        }
    }

    public boolean isDmeAccommodation(@Nullable Activity activity) {
        return isDmeAccommodation(getRoomCheckInDetails(activity));
    }
}
