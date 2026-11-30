package com.disney.wdpro.eservices_ui.olci.mvp.model;

import android.app.Activity;
import android.content.Context;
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
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.AccommodationProfile;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.AdditionalInfo;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.GeneralInfo;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.GuestAddress;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.PaymentSessionResponse;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.RoomCheckInDetails;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.SystemError;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.TravelPlanSegmentDetails;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.CheckInStaticContent;
import com.disney.wdpro.eservices_ui.olci.data.dto.post.CommitOLCIErrorResponse;
import com.disney.wdpro.eservices_ui.olci.data.dto.post.GuestCheckInDetails;
import com.disney.wdpro.eservices_ui.olci.data.dto.post.SettlementMethodStatus;
import com.disney.wdpro.eservices_ui.olci.domain.AnalyticsData;
import com.disney.wdpro.eservices_ui.olci.domain.CheckInData;
import com.disney.wdpro.eservices_ui.olci.manager.CheckInManager;
import com.disney.wdpro.eservices_ui.olci.manager.OlciStaticContentManager;
import com.disney.wdpro.eservices_ui.olci.ui.adapters.model.ReviewViewModel;
import com.disney.wdpro.eservices_ui.olci.ui.fragments.EditMagicBandsFragment;
import com.disney.wdpro.eservices_ui.olci.ui.fragments.ReviewFragment;
import com.disney.wdpro.eservices_ui.olci.utils.OlciAnalyticsUtils;
import com.disney.wdpro.eservices_ui.olci.utils.OlciNewRelicUtils;
import com.disney.wdpro.eservices_ui.olci.utils.ParsingUtils;
import com.disney.wdpro.eservices_ui.olci.utils.ValidationUtils;
import com.disney.wdpro.httpclient.i0;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.service.model.Address;
import com.disney.wdpro.service.model.ProfileEnvironment;
import com.disney.wdpro.sticky.StickyEventListener;
import java.text.ParseException;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Ð\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u001e\n\u0002\u0010\u0003\n\u0002\b\u000f\b\u0017\u0018\u0000 \u0081\u00012\u00020\u00012\u00020\u0002:\u0002\u0081\u0001B\u0091\u0001\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012\u0006\u0010\u001c\u001a\u00020\u001b\u0012\u0006\u0010\u001e\u001a\u00020\u001d\u0012\u0006\u0010 \u001a\u00020\u001f\u0012\u0006\u0010\"\u001a\u00020!\u0012\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b%\u0010&J\u0017\u0010*\u001a\u00020)2\u0006\u0010(\u001a\u00020'H\u0012¢\u0006\u0004\b*\u0010+J\u0019\u0010/\u001a\u00020.2\b\u0010-\u001a\u0004\u0018\u00010,H\u0012¢\u0006\u0004\b/\u00100J#\u00103\u001a\u0004\u0018\u00010)2\u0006\u0010(\u001a\u00020'2\b\u00102\u001a\u0004\u0018\u000101H\u0012¢\u0006\u0004\b3\u00104J\u001b\u00106\u001a\u0004\u0018\u00010)2\b\u00105\u001a\u0004\u0018\u00010)H\u0012¢\u0006\u0004\b6\u00107J!\u0010;\u001a\u0002092\b\u00108\u001a\u0004\u0018\u00010)2\u0006\u0010:\u001a\u000209H\u0012¢\u0006\u0004\b;\u0010<J9\u0010C\u001a\u0004\u0018\u00010)2\b\u0010>\u001a\u0004\u0018\u00010=2\b\u0010?\u001a\u0004\u0018\u00010=2\b\u0010A\u001a\u0004\u0018\u00010@2\b\u0010B\u001a\u0004\u0018\u00010@H\u0012¢\u0006\u0004\bC\u0010DJ+\u0010G\u001a\u00020)2\b\u00108\u001a\u0004\u0018\u00010)2\b\u0010E\u001a\u0004\u0018\u00010)2\u0006\u0010F\u001a\u000209H\u0012¢\u0006\u0004\bG\u0010HJ\u0019\u0010J\u001a\u00020I2\b\u0010-\u001a\u0004\u0018\u00010,H\u0016¢\u0006\u0004\bJ\u0010KJ%\u0010M\u001a\u0004\u0018\u00010L2\b\u0010-\u001a\u0004\u0018\u00010,2\b\u00102\u001a\u0004\u0018\u000101H\u0016¢\u0006\u0004\bM\u0010NJ\u001b\u0010O\u001a\u0004\u0018\u00010L2\b\u00102\u001a\u0004\u0018\u000101H\u0016¢\u0006\u0004\bO\u0010PJ\u001b\u0010Q\u001a\u0004\u0018\u00010L2\b\u00102\u001a\u0004\u0018\u000101H\u0016¢\u0006\u0004\bQ\u0010PJ\u0019\u0010R\u001a\u0002092\b\u0010-\u001a\u0004\u0018\u00010,H\u0016¢\u0006\u0004\bR\u0010SJ\u0019\u0010U\u001a\u00020T2\b\u0010-\u001a\u0004\u0018\u00010,H\u0016¢\u0006\u0004\bU\u0010VJ\u0019\u0010W\u001a\u00020T2\b\u0010-\u001a\u0004\u0018\u00010,H\u0016¢\u0006\u0004\bW\u0010VJ\u0019\u0010X\u001a\u00020T2\b\u0010-\u001a\u0004\u0018\u00010,H\u0016¢\u0006\u0004\bX\u0010VJ\u0019\u0010Y\u001a\u00020T2\b\u0010-\u001a\u0004\u0018\u00010,H\u0016¢\u0006\u0004\bY\u0010VJ\u0019\u0010Z\u001a\u00020T2\b\u0010-\u001a\u0004\u0018\u00010,H\u0016¢\u0006\u0004\bZ\u0010VJ\u0019\u0010[\u001a\u00020T2\b\u0010-\u001a\u0004\u0018\u00010,H\u0016¢\u0006\u0004\b[\u0010VJ\u0019\u0010\\\u001a\u00020T2\b\u0010-\u001a\u0004\u0018\u00010,H\u0016¢\u0006\u0004\b\\\u0010VJ\u0019\u0010]\u001a\u00020T2\b\u0010-\u001a\u0004\u0018\u00010,H\u0016¢\u0006\u0004\b]\u0010VJ\u0019\u0010^\u001a\u00020T2\b\u0010-\u001a\u0004\u0018\u00010,H\u0016¢\u0006\u0004\b^\u0010VJ\u0019\u0010_\u001a\u00020T2\b\u0010-\u001a\u0004\u0018\u00010,H\u0016¢\u0006\u0004\b_\u0010VJ\u0019\u0010`\u001a\u00020T2\b\u0010-\u001a\u0004\u0018\u00010,H\u0016¢\u0006\u0004\b`\u0010VJ\u0019\u0010a\u001a\u00020T2\b\u0010-\u001a\u0004\u0018\u00010,H\u0016¢\u0006\u0004\ba\u0010VJ\u0019\u0010b\u001a\u00020T2\b\u0010-\u001a\u0004\u0018\u00010,H\u0016¢\u0006\u0004\bb\u0010VJ\u0019\u0010c\u001a\u00020T2\b\u0010-\u001a\u0004\u0018\u00010,H\u0016¢\u0006\u0004\bc\u0010VJ\u0019\u0010d\u001a\u00020T2\b\u0010-\u001a\u0004\u0018\u00010,H\u0016¢\u0006\u0004\bd\u0010VJ\u0019\u0010e\u001a\u00020T2\b\u0010-\u001a\u0004\u0018\u00010,H\u0016¢\u0006\u0004\be\u0010VJ\u0019\u0010f\u001a\u00020T2\b\u0010-\u001a\u0004\u0018\u00010,H\u0016¢\u0006\u0004\bf\u0010VJ\u0019\u0010h\u001a\u00020T2\b\u0010g\u001a\u0004\u0018\u00010)H\u0016¢\u0006\u0004\bh\u0010iJ\u000f\u0010j\u001a\u00020)H\u0016¢\u0006\u0004\bj\u0010kJ\u0019\u0010l\u001a\u0002092\b\u0010-\u001a\u0004\u0018\u00010,H\u0016¢\u0006\u0004\bl\u0010SJ\u0019\u0010m\u001a\u00020T2\b\u0010-\u001a\u0004\u0018\u00010,H\u0016¢\u0006\u0004\bm\u0010VJ\u0019\u0010n\u001a\u00020T2\b\u0010-\u001a\u0004\u0018\u00010,H\u0016¢\u0006\u0004\bn\u0010VJ\u0019\u0010o\u001a\u00020T2\b\u0010-\u001a\u0004\u0018\u00010,H\u0016¢\u0006\u0004\bo\u0010VJ!\u0010p\u001a\u00020T2\b\u0010-\u001a\u0004\u0018\u00010,2\u0006\u0010F\u001a\u000209H\u0016¢\u0006\u0004\bp\u0010qJ\u0019\u0010r\u001a\u00020T2\b\u0010-\u001a\u0004\u0018\u00010,H\u0016¢\u0006\u0004\br\u0010VJ\u0019\u0010u\u001a\u0002092\b\u0010t\u001a\u0004\u0018\u00010sH\u0016¢\u0006\u0004\bu\u0010vJ\u001b\u0010w\u001a\u0004\u0018\u00010)2\b\u0010t\u001a\u0004\u0018\u00010sH\u0016¢\u0006\u0004\bw\u0010xJ\u0019\u0010y\u001a\u00020T2\b\u0010-\u001a\u0004\u0018\u00010,H\u0016¢\u0006\u0004\by\u0010VJ\u001b\u0010z\u001a\u0004\u0018\u00010)2\b\u0010-\u001a\u0004\u0018\u00010,H\u0016¢\u0006\u0004\bz\u0010{R\u0014\u0010\u000e\u001a\u00020\r8\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010|R\u0014\u0010\u0010\u001a\u00020\u000f8\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010}R\u0014\u0010\u0012\u001a\u00020\u00118\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010~R\u0014\u0010\u0014\u001a\u00020\u00138\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u007fR\u0019\u0010g\u001a\u0004\u0018\u00010)8\u0012@\u0012X\u0092\u000e¢\u0006\u0007\n\u0005\bg\u0010\u0080\u0001¨\u0006\u0082\u0001"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/mvp/model/ReviewModel;", "Lcom/disney/wdpro/eservices_ui/olci/mvp/model/OlciModel;", "Lcom/disney/wdpro/sticky/StickyEventListener;", "Lcom/disney/wdpro/eservices_ui/olci/utils/ValidationUtils;", "validationUtils", "Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;", "dateTimeUtils", "Lcom/disney/wdpro/eservices_ui/olci/utils/OlciAnalyticsUtils;", "analyticsUtils", "Lcom/disney/wdpro/commons/monitor/v;", "reachabilityMonitor", "Lcom/disney/wdpro/eservices_ui/commons/domain/ProfileUserInfoManager;", "profileUserInfoManager", "Lcom/disney/wdpro/service/model/ProfileEnvironment;", "environment", "Lcom/disney/wdpro/eservices_ui/olci/manager/CheckInManager;", "checkInManager", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/post/GuestCheckInDetails$Builder;", "builder", "Lcom/disney/wdpro/eservices_ui/olci/utils/ParsingUtils;", "parsingUtils", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "profileManager", "Lcom/disney/wdpro/eservices_ui/commons/manager/ResortManager;", "resortManager", "Lcom/disney/wdpro/eservices_ui/commons/utils/ResortConfigurationHelper;", "resortConfigurationHelper", "Lcom/disney/wdpro/eservices_ui/commons/utils/ResortConfigurationChecker;", "resortConfigurationChecker", "Lcom/disney/wdpro/eservices_ui/commons/manager/CommonsManager;", "commonsManager", "Lcom/disney/wdpro/eservices_ui/olci/manager/OlciStaticContentManager;", "olciStaticContentManager", "Lcom/disney/wdpro/eservices_ui/olci/utils/OlciNewRelicUtils;", "olciNewRelicUtils", "Lcom/disney/wdpro/eservices_ui/commons/utils/CommonPreferencesUtils;", "preferenceUtils", "<init>", "(Lcom/disney/wdpro/eservices_ui/olci/utils/ValidationUtils;Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;Lcom/disney/wdpro/eservices_ui/olci/utils/OlciAnalyticsUtils;Lcom/disney/wdpro/commons/monitor/v;Lcom/disney/wdpro/eservices_ui/commons/domain/ProfileUserInfoManager;Lcom/disney/wdpro/service/model/ProfileEnvironment;Lcom/disney/wdpro/eservices_ui/olci/manager/CheckInManager;Lcom/disney/wdpro/eservices_ui/olci/data/dto/post/GuestCheckInDetails$Builder;Lcom/disney/wdpro/eservices_ui/olci/utils/ParsingUtils;Lcom/disney/wdpro/profile_ui/manager/ProfileManager;Lcom/disney/wdpro/eservices_ui/commons/manager/ResortManager;Lcom/disney/wdpro/eservices_ui/commons/utils/ResortConfigurationHelper;Lcom/disney/wdpro/eservices_ui/commons/utils/ResortConfigurationChecker;Lcom/disney/wdpro/eservices_ui/commons/manager/CommonsManager;Lcom/disney/wdpro/eservices_ui/olci/manager/OlciStaticContentManager;Lcom/disney/wdpro/eservices_ui/olci/utils/OlciNewRelicUtils;Lcom/disney/wdpro/eservices_ui/commons/utils/CommonPreferencesUtils;)V", "Lcom/disney/wdpro/eservices_ui/olci/domain/CheckInData;", "checkInData", "", "getArrivalTimeLabel", "(Lcom/disney/wdpro/eservices_ui/olci/domain/CheckInData;)Ljava/lang/String;", "Landroid/app/Activity;", "activity", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/post/GuestCheckInDetails;", "getGuestCheckInDetails", "(Landroid/app/Activity;)Lcom/disney/wdpro/eservices_ui/olci/data/dto/post/GuestCheckInDetails;", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/RoomCheckInDetails;", "roomCheckInDetails", "getArrivalTimeInTwentyFourHourFormat", "(Lcom/disney/wdpro/eservices_ui/olci/domain/CheckInData;Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/RoomCheckInDetails;)Ljava/lang/String;", "arrivalTime", "getFormattedAnalyticsDate", "(Ljava/lang/String;)Ljava/lang/String;", "arrivalDate", "", "isMagicBandsOptedOut", "isAllowedMagicBandsOrderModification", "(Ljava/lang/String;Z)Z", "Lcom/disney/wdpro/service/model/Address;", "address", "profileAddress", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/GuestAddress;", "guestPrimaryAddress", "mdxAccountAddress", "getCountryCode", "(Lcom/disney/wdpro/service/model/Address;Lcom/disney/wdpro/service/model/Address;Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/GuestAddress;Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/GuestAddress;)Ljava/lang/String;", "countryCode", "magicBandsOptedOut", "getDescription", "(Ljava/lang/String;Ljava/lang/String;Z)Ljava/lang/String;", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/model/ReviewViewModel;", "getReviewViewModel", "(Landroid/app/Activity;)Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/model/ReviewViewModel;", "", "getNotificationsTermsConditions", "(Landroid/app/Activity;Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/RoomCheckInDetails;)Ljava/lang/CharSequence;", "getNotificationsTitle", "(Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/RoomCheckInDetails;)Ljava/lang/CharSequence;", "getNotificationsDescription", "hasProfileInfos", "(Landroid/app/Activity;)Z", "", "sendCheckInData", "(Landroid/app/Activity;)V", "trackState", "trackReviewDismissButton", "trackReviewBackButton", "trackEditAddress", "trackTermsAndConditions", "trackSubmit", "trackReviewTapOnEditCurrentCard", "trackReviewTapOnCurrentCard", "trackReviewScanCreditCard", "trackReviewAddCreditCardManually", "trackUseDifferentCard", "trackStateOnSuccessfulCheckIn", "trackReviewEditRoomNotification", "trackReviewEditResortArrival", "trackReviewEditRoomLocationRequest", "trackReviewViewPaymentDetails", "stickyListenerId", "setStickyListenerId", "(Ljava/lang/String;)V", "getStickyListenerId", "()Ljava/lang/String;", "isMagicBandsOptOut", "trackMagicBandsEditOrder", "trackMagicBandsEditOrderBackButton", "trackMagicBandsEditOrderDismissButton", "trackMagicBandsEditOrderContinueButton", "(Landroid/app/Activity;Z)V", "trackMagicBandsEditOrderScreen", "", "exception", "isFolioError", "(Ljava/lang/Throwable;)Z", "getFolioError", "(Ljava/lang/Throwable;)Ljava/lang/String;", "retrievePaymentSessionDetails", "getSessionToken", "(Landroid/app/Activity;)Ljava/lang/String;", "Lcom/disney/wdpro/service/model/ProfileEnvironment;", "Lcom/disney/wdpro/eservices_ui/olci/manager/CheckInManager;", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/post/GuestCheckInDetails$Builder;", "Lcom/disney/wdpro/eservices_ui/olci/utils/ParsingUtils;", "Ljava/lang/String;", "Companion", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class ReviewModel extends OlciModel implements StickyEventListener {

    @NotNull
    private static final String FOLIO_PAYMENT = "FolioPayment";

    @NotNull
    private static final String US_COUNTRY_CODE = "US";

    @NotNull
    private final GuestCheckInDetails.Builder builder;

    @NotNull
    private final CheckInManager checkInManager;

    @NotNull
    private final ProfileEnvironment environment;

    @NotNull
    private final ParsingUtils parsingUtils;

    @Nullable
    private String stickyListenerId;
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public ReviewModel(@NotNull ValidationUtils validationUtils, @NotNull DateTimeUtils dateTimeUtils, @NotNull OlciAnalyticsUtils olciAnalyticsUtils, @NotNull v vVar, @NotNull ProfileUserInfoManager profileUserInfoManager, @NotNull ProfileEnvironment profileEnvironment, @NotNull CheckInManager checkInManager, @NotNull GuestCheckInDetails.Builder builder, @NotNull ParsingUtils parsingUtils, @NotNull ProfileManager profileManager, @NotNull ResortManager resortManager, @NotNull ResortConfigurationHelper resortConfigurationHelper, @NotNull ResortConfigurationChecker resortConfigurationChecker, @NotNull CommonsManager commonsManager, @NotNull OlciStaticContentManager olciStaticContentManager, @NotNull OlciNewRelicUtils olciNewRelicUtils, @NotNull CommonPreferencesUtils commonPreferencesUtils) {
        super(validationUtils, dateTimeUtils, olciAnalyticsUtils, vVar, profileUserInfoManager, resortManager, profileManager, checkInManager, resortConfigurationHelper, resortConfigurationChecker, commonsManager, olciStaticContentManager, olciNewRelicUtils, commonPreferencesUtils);
        Intrinsics.checkNotNullParameter(validationUtils, "validationUtils");
        Intrinsics.checkNotNullParameter(dateTimeUtils, "dateTimeUtils");
        Intrinsics.checkNotNullParameter(olciAnalyticsUtils, "analyticsUtils");
        Intrinsics.checkNotNullParameter(vVar, "reachabilityMonitor");
        Intrinsics.checkNotNullParameter(profileUserInfoManager, "profileUserInfoManager");
        Intrinsics.checkNotNullParameter(profileEnvironment, "environment");
        Intrinsics.checkNotNullParameter(checkInManager, "checkInManager");
        Intrinsics.checkNotNullParameter(builder, "builder");
        Intrinsics.checkNotNullParameter(parsingUtils, "parsingUtils");
        Intrinsics.checkNotNullParameter(profileManager, "profileManager");
        Intrinsics.checkNotNullParameter(resortManager, "resortManager");
        Intrinsics.checkNotNullParameter(resortConfigurationHelper, "resortConfigurationHelper");
        Intrinsics.checkNotNullParameter(resortConfigurationChecker, "resortConfigurationChecker");
        Intrinsics.checkNotNullParameter(commonsManager, "commonsManager");
        Intrinsics.checkNotNullParameter(olciStaticContentManager, "olciStaticContentManager");
        Intrinsics.checkNotNullParameter(olciNewRelicUtils, "olciNewRelicUtils");
        Intrinsics.checkNotNullParameter(commonPreferencesUtils, "preferenceUtils");
        this.environment = profileEnvironment;
        this.checkInManager = checkInManager;
        this.builder = builder;
        this.parsingUtils = parsingUtils;
    }

    private String getArrivalTimeInTwentyFourHourFormat(CheckInData checkInData, RoomCheckInDetails roomCheckInDetails) {
        return "";
    }

    private String getArrivalTimeLabel(CheckInData checkInData) {
        return "";
    }

    private String getCountryCode(Address address, Address profileAddress, GuestAddress guestPrimaryAddress, GuestAddress mdxAccountAddress) {
        if (address != null) {
            return address.getCountry();
        }
        if (guestPrimaryAddress != null) {
            return guestPrimaryAddress.getCountry();
        }
        if (mdxAccountAddress != null) {
            return mdxAccountAddress.getCountry();
        }
        return profileAddress != null ? profileAddress.getCountry() : "";
    }

    private String getDescription(String arrivalDate, String countryCode, boolean magicBandsOptedOut) {
        return "";
    }

    private String getFormattedAnalyticsDate(String arrivalTime) {
        if (Intrinsics.areEqual("DME", arrivalTime)) {
            return arrivalTime;
        }
        try {
            return this.dateTimeUtils.convertFromServerToAmPmFormat(arrivalTime);
        } catch (ParseException unused) {
            return null;
        }
    }

    private GuestCheckInDetails getGuestCheckInDetails(Activity activity) {
        CheckInData checkInData = getCheckInData(activity);
        RoomCheckInDetails roomCheckInDetails = getRoomCheckInDetails(activity);
        GuestCheckInDetails.Builder builderWithEnvironment = this.builder.withAddress(getBillingAddress(activity)).withCard(getCard(activity)).withCheckInData(checkInData).withEnvironment(this.environment);
        Intrinsics.checkNotNull(checkInData);
        String arrivalTimeInTwentyFourHourFormat = getArrivalTimeInTwentyFourHourFormat(checkInData, roomCheckInDetails);
        if (arrivalTimeInTwentyFourHourFormat == null) {
            arrivalTimeInTwentyFourHourFormat = "";
        }
        return builderWithEnvironment.withArrivalTime(arrivalTimeInTwentyFourHourFormat).withRoomCheckInDetails(roomCheckInDetails).withSWID(this.profileUserInfoManager.getSwid()).withMagicBandsOptedOut(isMagicBandsOptOut(activity)).withServiceYourWayOptIn(isServiceYourWayOptIn(activity)).build();
    }

    private boolean isAllowedMagicBandsOrderModification(String arrivalDate, boolean isMagicBandsOptedOut) {
        return (isMagicBandsNoLongerShippable(arrivalDate) && isMagicBandsOptedOut) ? false : true;
    }

    @Nullable
    public String getFolioError(@Nullable Throwable exception) {
        SettlementMethodStatus settlementMethodStatus;
        SystemError systemError;
        i0 i0Var = exception instanceof i0 ? (i0) exception : null;
        CommitOLCIErrorResponse commitOLCIErrorResponse = i0Var != null ? (CommitOLCIErrorResponse) i0Var.getServiceError() : null;
        if (commitOLCIErrorResponse == null || (settlementMethodStatus = commitOLCIErrorResponse.getSettlementMethodStatus()) == null || (systemError = settlementMethodStatus.getSystemError()) == null) {
            return null;
        }
        return systemError.getMessage();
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
    public ReviewViewModel getReviewViewModel(@Nullable Activity activity) {
        CheckInStaticContent olciStaticContent = getOlciStaticContent(activity);
        RoomCheckInDetails roomCheckInDetails = getRoomCheckInDetails(activity);
        Address addressProfileData = getAddressProfileData(activity);
        Address addressOlciData = getAddressOlciData(activity);
        CheckInData checkInData = getCheckInData(activity);
        GuestAddress guestAddress = getGuestAddress(activity);
        GuestAddress mdxAccountAddress = getMdxAccountAddress(activity);
        String arrivalDate = getArrivalDate(roomCheckInDetails);
        String countryCode = getCountryCode(addressOlciData, addressProfileData, guestAddress, mdxAccountAddress);
        String arrivalTimeFromCheckInData = getArrivalTimeFromCheckInData(checkInData);
        Intrinsics.checkNotNull(checkInData);
        String arrivalTimeLabel = getArrivalTimeLabel(checkInData);
        boolean zIsDmeAccommodation = isDmeAccommodation(roomCheckInDetails);
        String addressFirstLine = getAddressFirstLine(addressOlciData, addressProfileData, guestAddress, mdxAccountAddress);
        String addressSecondLine = getAddressSecondLine(addressOlciData, addressProfileData, guestAddress, mdxAccountAddress);
        String addressThirdLine = getAddressThirdLine(activity, addressOlciData, addressProfileData, guestAddress, mdxAccountAddress);
        String cardNumberLastFourDigits = getCardNumberLastFourDigits(activity);
        String cardExpirationMonth = getCardExpirationMonth(activity);
        String cardExpirationYear = getCardExpirationYear(activity);
        String cardExpirationMonthAccessibility = getCardExpirationMonthAccessibility(activity);
        String cardExpirationYearAccessibility = getCardExpirationYearAccessibility(activity);
        int cardLogoDrawableId = getCardLogoDrawableId(activity);
        String cardType = getCardType(activity);
        String firstRequest = getFirstRequest(checkInData);
        String secondRequest = getSecondRequest(checkInData);
        boolean zIsRoomReadyOverLocation = isRoomReadyOverLocation(checkInData);
        String emailNotification = getEmailNotification(activity);
        String mobileNotification = getMobileNotification(activity);
        boolean zIsEditionEnabled = isEditionEnabled(activity);
        CharSequence notificationsTermsConditions = getNotificationsTermsConditions(activity, roomCheckInDetails);
        CharSequence notificationsTitle = getNotificationsTitle(roomCheckInDetails);
        CharSequence notificationsDescription = getNotificationsDescription(roomCheckInDetails);
        String description = getDescription(arrivalDate, countryCode, false);
        Boolean boolIsServiceYourWayOptIn = isServiceYourWayOptIn(activity);
        AdditionalInfo serviceYourWayAdditionalInfo = getServiceYourWayAdditionalInfo(activity);
        boolean zIsAllowedMagicBandsOrderModification = isAllowedMagicBandsOrderModification(arrivalDate, false);
        int pinsCount = getPinsCount(roomCheckInDetails);
        int pinsToSetCount = getPinsToSetCount(roomCheckInDetails);
        boolean zHasPinsEstablished = hasPinsEstablished(activity);
        boolean zHasPinsToSetForTwoYearsAndOlder = hasPinsToSetForTwoYearsAndOlder(activity);
        PaymentSessionResponse establishPaymentSessionDetails = getEstablishPaymentSessionDetails(activity);
        Boolean shouldShowDpayView = getShouldShowDpayView(activity);
        Intrinsics.checkNotNullExpressionValue(shouldShowDpayView, "getShouldShowDpayView(...)");
        ReviewViewModel reviewViewModel = new ReviewViewModel(arrivalTimeFromCheckInData, arrivalDate, arrivalTimeLabel, zIsDmeAccommodation, addressFirstLine, addressSecondLine, addressThirdLine, countryCode, cardNumberLastFourDigits, cardExpirationMonth, cardExpirationYear, cardExpirationMonthAccessibility, cardExpirationYearAccessibility, cardLogoDrawableId, cardType, firstRequest, secondRequest, zIsRoomReadyOverLocation, emailNotification, mobileNotification, zIsEditionEnabled, notificationsTermsConditions, notificationsTitle, notificationsDescription, false, description, boolIsServiceYourWayOptIn, serviceYourWayAdditionalInfo, zIsAllowedMagicBandsOrderModification, olciStaticContent, pinsCount, pinsToSetCount, zHasPinsEstablished, zHasPinsToSetForTwoYearsAndOlder, establishPaymentSessionDetails, shouldShowDpayView.booleanValue(), hasDpayCard(activity), roomCheckInDetails != null ? roomCheckInDetails.getPreferences() : null);
        if (isEligibleForServiceYourWay(activity)) {
            reviewViewModel.setGiftCardAmount(getServiceYourWayGiftCardAmount(activity));
        }
        return reviewViewModel;
    }

    @Nullable
    public String getSessionToken(@Nullable Activity activity) {
        PaymentSessionResponse establishPaymentSessionDetails = getEstablishPaymentSessionDetails(activity);
        if (establishPaymentSessionDetails != null) {
            return establishPaymentSessionDetails.getSessionToken();
        }
        return null;
    }

    @NotNull
    public String getStickyListenerId() {
        String str = this.stickyListenerId;
        return str == null ? "" : str;
    }

    public boolean hasProfileInfos(@Nullable Activity activity) {
        List<Accommodation> accommodation;
        Accommodation accommodation2;
        RoomCheckInDetails roomCheckInDetails = getRoomCheckInDetails(activity);
        List<AccommodationProfile> profilesInfos = null;
        TravelPlanSegmentDetails travelPlanSegmentDetails = roomCheckInDetails != null ? roomCheckInDetails.getTravelPlanSegmentDetails() : null;
        if (!hasAccommodation(roomCheckInDetails)) {
            return false;
        }
        if (travelPlanSegmentDetails != null && (accommodation = travelPlanSegmentDetails.getAccommodation()) != null && (accommodation2 = (Accommodation) CollectionsKt.firstOrNull(accommodation)) != null) {
            profilesInfos = accommodation2.getProfilesInfos();
        }
        List<AccommodationProfile> list = profilesInfos;
        return (list == null || list.isEmpty()) ? false : true;
    }

    public boolean isFolioError(@Nullable Throwable exception) {
        SettlementMethodStatus settlementMethodStatus;
        SystemError systemError;
        String system;
        SystemError systemError2;
        SettlementMethodStatus settlementMethodStatus2;
        if (exception != null && (exception instanceof i0)) {
            CommitOLCIErrorResponse commitOLCIErrorResponse = (CommitOLCIErrorResponse) ((i0) exception).getServiceError();
            String message = null;
            if (((commitOLCIErrorResponse == null || (settlementMethodStatus2 = commitOLCIErrorResponse.getSettlementMethodStatus()) == null) ? null : settlementMethodStatus2.getSystemError()) != null && (settlementMethodStatus = commitOLCIErrorResponse.getSettlementMethodStatus()) != null && (systemError = settlementMethodStatus.getSystemError()) != null && (system = systemError.getSystem()) != null && StringsKt.contains$default(system, FOLIO_PAYMENT, false, 2, (Object) null)) {
                SettlementMethodStatus settlementMethodStatus3 = commitOLCIErrorResponse.getSettlementMethodStatus();
                if (settlementMethodStatus3 != null && (systemError2 = settlementMethodStatus3.getSystemError()) != null) {
                    message = systemError2.getMessage();
                }
                if (message != null && message.length() != 0) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean isMagicBandsOptOut(@Nullable Activity activity) {
        return false;
    }

    public void retrievePaymentSessionDetails(@Nullable Activity activity) {
        CheckInManager checkInManager = this.checkInManager;
        String sessionToken = getSessionToken(activity);
        if (sessionToken == null) {
            sessionToken = "";
        }
        checkInManager.retrievePaymentSessionDetails(sessionToken);
        setFetchingData(true);
    }

    public void sendCheckInData(@Nullable Activity activity) {
        CheckInManager checkInManager = this.checkInManager;
        GuestCheckInDetails guestCheckInDetails = getGuestCheckInDetails(activity);
        String checkInSourceProcess = getCheckInSourceProcess(activity != null ? activity.getIntent() : null);
        Intrinsics.checkNotNullExpressionValue(checkInSourceProcess, "getCheckInSourceProcess(...)");
        Boolean shouldShowDpayView = getShouldShowDpayView(activity);
        Intrinsics.checkNotNullExpressionValue(shouldShowDpayView, "getShouldShowDpayView(...)");
        checkInManager.postCheckInData(guestCheckInDetails, checkInSourceProcess, shouldShowDpayView.booleanValue());
    }

    public void setStickyListenerId(@Nullable String stickyListenerId) {
        this.stickyListenerId = stickyListenerId;
    }

    public void trackEditAddress(@Nullable Activity activity) {
        this.analyticsUtils.trackEditAddress(getAnalyticsData(activity));
    }

    public void trackMagicBandsEditOrder(@Nullable Activity activity) {
        this.analyticsUtils.trackMagicBandsEditOrder(getAnalyticsData(activity));
    }

    public void trackMagicBandsEditOrderBackButton(@Nullable Activity activity) {
        this.analyticsUtils.trackMagicBandsEditOrderBackButton(getAnalyticsData(activity));
    }

    public void trackMagicBandsEditOrderContinueButton(@Nullable Activity activity, boolean magicBandsOptedOut) {
        this.analyticsUtils.trackMagicBandsEditOrderContinueButton(getAnalyticsData(activity), magicBandsOptedOut ? "MBOptOut" : "MBOptIn");
    }

    public void trackMagicBandsEditOrderDismissButton(@Nullable Activity activity) {
        this.analyticsUtils.trackMagicBandsEditOrderDismissButton(getAnalyticsData(activity));
    }

    public void trackMagicBandsEditOrderScreen(@Nullable Activity activity) {
        OlciAnalyticsUtils olciAnalyticsUtils = this.analyticsUtils;
        String simpleName = EditMagicBandsFragment.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        olciAnalyticsUtils.trackMagicBandsEditOrderScreen(simpleName, getAnalyticsData(activity));
    }

    public void trackReviewAddCreditCardManually(@Nullable Activity activity) {
        this.analyticsUtils.trackReviewAddCreditCardManually(getAnalyticsData(activity));
    }

    public void trackReviewBackButton(@Nullable Activity activity) {
        this.analyticsUtils.trackReviewBackButton(getAnalyticsData(activity));
    }

    public void trackReviewDismissButton(@Nullable Activity activity) {
        this.analyticsUtils.trackReviewDismissButton(getAnalyticsData(activity));
    }

    public void trackReviewEditResortArrival(@Nullable Activity activity) {
        this.analyticsUtils.trackReviewEditYourResortArrival(getAnalyticsData(activity));
    }

    public void trackReviewEditRoomLocationRequest(@Nullable Activity activity) {
        this.analyticsUtils.trackReviewEditRoomLocationRequest(getAnalyticsData(activity));
    }

    public void trackReviewEditRoomNotification(@Nullable Activity activity) {
        this.analyticsUtils.trackReviewEditRoomNotification(getAnalyticsData(activity));
    }

    public void trackReviewScanCreditCard(@Nullable Activity activity) {
        this.analyticsUtils.trackReviewScanCreditCard(getAnalyticsData(activity));
    }

    public void trackReviewTapOnCurrentCard(@Nullable Activity activity) {
        this.analyticsUtils.trackReviewTapOnCurrentCard(getAnalyticsData(activity));
    }

    public void trackReviewTapOnEditCurrentCard(@Nullable Activity activity) {
        this.analyticsUtils.trackReviewTapOnEditCurrentCard(getAnalyticsData(activity));
    }

    public void trackReviewViewPaymentDetails(@Nullable Activity activity) {
        this.analyticsUtils.trackReviewViewPaymentDetails(getAnalyticsData(activity));
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.model.OlciModel
    public void trackState(@Nullable Activity activity) {
        OlciAnalyticsUtils olciAnalyticsUtils = this.analyticsUtils;
        String simpleName = ReviewFragment.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        olciAnalyticsUtils.trackStateReviewFragment(simpleName, getAnalyticsData(activity));
    }

    public void trackStateOnSuccessfulCheckIn(@Nullable Activity activity) {
        CheckInData checkInData = getCheckInData(activity);
        RoomCheckInDetails roomCheckInDetails = getRoomCheckInDetails(activity);
        AnalyticsData analyticsData = getAnalyticsData(activity);
        if (checkInData == null || analyticsData == null || roomCheckInDetails == null) {
            return;
        }
        OlciAnalyticsUtils olciAnalyticsUtils = this.analyticsUtils;
        String simpleName = ReviewFragment.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        olciAnalyticsUtils.trackStateOnSuccessfulCheckIn(simpleName, getAnalyticsData(activity));
    }

    public void trackSubmit(@Nullable Activity activity) {
        this.analyticsUtils.trackSubmit(getAnalyticsData(activity));
    }

    public void trackTermsAndConditions(@Nullable Activity activity) {
        this.analyticsUtils.trackTermsAndConditions(getAnalyticsData(activity));
    }

    public void trackUseDifferentCard(@Nullable Activity activity) {
        this.analyticsUtils.trackReviewUseDifferentCard(getAnalyticsData(activity));
    }
}
