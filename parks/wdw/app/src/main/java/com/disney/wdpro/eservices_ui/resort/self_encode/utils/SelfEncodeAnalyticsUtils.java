package com.disney.wdpro.eservices_ui.resort.self_encode.utils;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.eservices_ui.commons.domain.ProfileUserInfoManager;
import com.disney.wdpro.eservices_ui.commons.utils.DateTimeUtils;
import com.disney.wdpro.eservices_ui.commons.utils.FacilityUtilsKt;
import com.disney.wdpro.eservices_ui.resort.self_encode.domain.entities.SelfEncodeEligibleResponse;
import com.disney.wdpro.eservices_ui.resort.self_encode.presentation.detail.SelfEncodeActivity;
import com.disney.wdpro.eservices_ui.resort.ui.fragments.listeners.CallDialogFragment;
import com.disney.wdpro.service.model.resort.ResortItem;
import java.time.Instant;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import uy.c;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0017\u0018\u0000 52\u00020\u0001:\u00015B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ-\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\u00102\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0012¢\u0006\u0004\b\u0011\u0010\u0012J9\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\u00102\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0014\u001a\u0004\u0018\u00010\u000eH\u0012¢\u0006\u0004\b\u0015\u0010\u0016J#\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\u00102\u0006\u0010\r\u001a\u00020\fH\u0012¢\u0006\u0004\b\u0017\u0010\u0018JC\u0010!\u001a\u00020 2\b\u0010\u0019\u001a\u0004\u0018\u00010\u000e2\b\u0010\u001a\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b!\u0010\"J!\u0010%\u001a\u00020 2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b%\u0010&J-\u0010'\u001a\u00020 2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0014\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b'\u0010(J!\u0010+\u001a\u00020 2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b+\u0010,J+\u0010/\u001a\u00020 2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010.\u001a\u00020-2\b\b\u0002\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b/\u00100R\u0014\u0010\u0003\u001a\u00020\u00028\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0003\u00101R\u0014\u0010\u0005\u001a\u00020\u00048\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0005\u00102R\u0014\u0010\u0007\u001a\u00020\u00068\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0007\u00103R\u0014\u0010\t\u001a\u00020\b8\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\t\u00104¨\u00066"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/self_encode/utils/SelfEncodeAnalyticsUtils;", "", "Lcom/disney/wdpro/eservices_ui/commons/domain/ProfileUserInfoManager;", "profileUserInfoManager", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;", "dateTimeUtils", "<init>", "(Lcom/disney/wdpro/eservices_ui/commons/domain/ProfileUserInfoManager;Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/analytics/k;Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;)V", "Lcom/disney/wdpro/service/model/resort/ResortItem;", "resortItem", "", c.CATEGORY, "", "getResortBaseInfo", "(Lcom/disney/wdpro/service/model/resort/ResortItem;Ljava/lang/String;)Ljava/util/Map;", "title", CallDialogFragment.MESSAGE_ARGS, "getAlertBaseInfo", "(Lcom/disney/wdpro/service/model/resort/ResortItem;Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;", "getResortStateBaseInfo", "(Lcom/disney/wdpro/service/model/resort/ResortItem;)Ljava/util/Map;", "facilityId", "reservationId", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/SelfEncodeEligibleResponse;", "eligibleResponse", "errorMessage", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/utils/EligibilityTrack;", "trackType", "", "logSelfEncodeEligibilityCriteria", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/SelfEncodeEligibleResponse;Ljava/lang/String;Lcom/disney/wdpro/eservices_ui/resort/self_encode/utils/EligibilityTrack;)V", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/utils/BannerAction;", "bannerAction", "trackBannerInfoAction", "(Lcom/disney/wdpro/service/model/resort/ResortItem;Lcom/disney/wdpro/eservices_ui/resort/self_encode/utils/BannerAction;)V", "trackAlertAction", "(Lcom/disney/wdpro/service/model/resort/ResortItem;Ljava/lang/String;Ljava/lang/String;)V", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/utils/SelfEncodeStates;", "encodeState", "trackState", "(Lcom/disney/wdpro/service/model/resort/ResortItem;Lcom/disney/wdpro/eservices_ui/resort/self_encode/utils/SelfEncodeStates;)V", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/utils/ButtonAction;", "buttonAction", "trackSelfEncodeButtonAction", "(Lcom/disney/wdpro/service/model/resort/ResortItem;Lcom/disney/wdpro/eservices_ui/resort/self_encode/utils/ButtonAction;Ljava/lang/String;)V", "Lcom/disney/wdpro/eservices_ui/commons/domain/ProfileUserInfoManager;", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/analytics/k;", "Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;", "Companion", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class SelfEncodeAnalyticsUtils {

    @NotNull
    private static final String ALERT_MESSAGE = "alert.message";

    @NotNull
    private static final String ALERT_TITLE = "alert.title";

    @NotNull
    public static final String BANNER_STATUS = "bannerStatus";

    @NotNull
    public static final String BASE_STATE_CONTENT = "content/myplans/detail/resort/magicband/roomentry";

    @NotNull
    private static final String BOOKING_WINDOW = "booking.window";

    @NotNull
    private static final String CONFIRMATION = "confirmation";

    @NotNull
    public static final String DEFAULT_EMPTY_VALUE = "-";

    @NotNull
    public static final String ERROR_MESSAGE = "errorMessage";

    @NotNull
    public static final String EVENT_NAME = "EncodeEligible";

    @NotNull
    public static final String FACILITY_ID = "facilityId";

    @NotNull
    private static final String FACILITY_ID_KEY = "facilityID";

    @NotNull
    public static final String IS_ELIGIBLE = "isEligible";

    @NotNull
    private static final String LINK_CATEGORY = "link.category";

    @NotNull
    public static final String LINK_CATEGORY_VALUE = "ResortDetail";

    @NotNull
    private static final String PAGE_DETAILS = "page.detailname";

    @NotNull
    public static final String RESERVATION_ID = "reservationId";

    @NotNull
    public static final String SELF_ENCODE_CATEGORY = "SelfEncode";

    @NotNull
    public static final String THEME_EVENT_TYPE = "Mobile_Eservices";

    @NotNull
    public static final String USER_ALERT_ACTION = "UserAlert";

    @NotNull
    public static final String USER_SWID_KEY = "swid";

    @NotNull
    private final k analyticsHelper;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final DateTimeUtils dateTimeUtils;

    @NotNull
    private final ProfileUserInfoManager profileUserInfoManager;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[EligibilityTrack.values().length];
            try {
                iArr[EligibilityTrack.ELIGIBILITY_CRITERIA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EligibilityTrack.SERVICE_ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EligibilityTrack.ELIGIBILITY_ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[SelfEncodeStates.values().length];
            try {
                iArr2[SelfEncodeStates.SUCCESS_SCAN.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[SelfEncodeStates.UNSUCCESSFUL_SCAN.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    @Inject
    public SelfEncodeAnalyticsUtils(@NotNull ProfileUserInfoManager profileUserInfoManager, @NotNull o oVar, @NotNull k kVar, @NotNull DateTimeUtils dateTimeUtils) {
        Intrinsics.checkNotNullParameter(profileUserInfoManager, "profileUserInfoManager");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(dateTimeUtils, "dateTimeUtils");
        this.profileUserInfoManager = profileUserInfoManager;
        this.crashHelper = oVar;
        this.analyticsHelper = kVar;
        this.dateTimeUtils = dateTimeUtils;
    }

    private Map<String, String> getAlertBaseInfo(ResortItem resortItem, String title, String message) {
        Map<String, String> mapR = this.analyticsHelper.r();
        Intrinsics.checkNotNull(mapR);
        mapR.put("link.category", SELF_ENCODE_CATEGORY);
        String facilityId = FacilityUtilsKt.getFacilityId(resortItem != null ? resortItem.getFacilityId() : null);
        if (facilityId == null) {
            facilityId = "";
        }
        mapR.put(FACILITY_ID_KEY, facilityId);
        mapR.put("page.detailname", resortItem != null ? resortItem.getName() : null);
        if (title == null) {
            title = "";
        }
        mapR.put(ALERT_TITLE, title);
        if (message == null) {
            message = "";
        }
        mapR.put(ALERT_MESSAGE, message);
        Intrinsics.checkNotNullExpressionValue(mapR, "apply(...)");
        return mapR;
    }

    private Map<String, String> getResortBaseInfo(ResortItem resortItem, String category) {
        Map<String, String> mapR = this.analyticsHelper.r();
        Intrinsics.checkNotNull(mapR);
        mapR.put("link.category", category);
        mapR.put("confirmation", resortItem != null ? resortItem.getConfirmationNumber() : null);
        String facilityId = FacilityUtilsKt.getFacilityId(resortItem != null ? resortItem.getFacilityId() : null);
        if (facilityId == null) {
            facilityId = "";
        }
        mapR.put(FACILITY_ID_KEY, facilityId);
        mapR.put("page.detailname", resortItem != null ? resortItem.getName() : null);
        Intrinsics.checkNotNullExpressionValue(mapR, "apply(...)");
        return mapR;
    }

    private Map<String, String> getResortStateBaseInfo(ResortItem resortItem) {
        Map<String, String> mapR = this.analyticsHelper.r();
        Intrinsics.checkNotNull(mapR);
        mapR.put("page.detailname", resortItem.getName());
        mapR.put("booking.window", String.valueOf(this.dateTimeUtils.getDifferenceInDays(Date.from(Instant.now()), resortItem.getStartDateTime())));
        String facilityId = FacilityUtilsKt.getFacilityId(resortItem.getFacilityId());
        if (facilityId == null) {
            facilityId = "";
        }
        mapR.put(FACILITY_ID_KEY, facilityId);
        Intrinsics.checkNotNullExpressionValue(mapR, "apply(...)");
        return mapR;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static /* synthetic */ void logSelfEncodeEligibilityCriteria$default(SelfEncodeAnalyticsUtils selfEncodeAnalyticsUtils, String str, String str2, SelfEncodeEligibleResponse selfEncodeEligibleResponse, String str3, EligibilityTrack eligibilityTrack, int i, Object obj) throws NoWhenBranchMatchedException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: logSelfEncodeEligibilityCriteria");
        }
        if ((i & 4) != 0) {
            selfEncodeEligibleResponse = null;
        }
        if ((i & 8) != 0) {
            str3 = null;
        }
        selfEncodeAnalyticsUtils.logSelfEncodeEligibilityCriteria(str, str2, selfEncodeEligibleResponse, str3, eligibilityTrack);
    }

    public static /* synthetic */ void trackSelfEncodeButtonAction$default(SelfEncodeAnalyticsUtils selfEncodeAnalyticsUtils, ResortItem resortItem, ButtonAction buttonAction, String str, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: trackSelfEncodeButtonAction");
        }
        if ((i & 4) != 0) {
            str = SELF_ENCODE_CATEGORY;
        }
        selfEncodeAnalyticsUtils.trackSelfEncodeButtonAction(resortItem, buttonAction, str);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void logSelfEncodeEligibilityCriteria(@Nullable String facilityId, @Nullable String reservationId, @Nullable SelfEncodeEligibleResponse eligibleResponse, @Nullable String errorMessage, @NotNull EligibilityTrack trackType) throws NoWhenBranchMatchedException {
        String selfEncodeBannerStatus;
        Intrinsics.checkNotNullParameter(trackType, "trackType");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("swid", this.profileUserInfoManager.getSwid());
        linkedHashMap.put("facilityId", facilityId);
        linkedHashMap.put("reservationId", reservationId);
        int i = WhenMappings.$EnumSwitchMapping$0[trackType.ordinal()];
        if (i == 1) {
            linkedHashMap.put(IS_ELIGIBLE, Boolean.valueOf(eligibleResponse != null ? eligibleResponse.getSelfEncodeEligible() : false));
            if (eligibleResponse == null || (selfEncodeBannerStatus = eligibleResponse.getSelfEncodeBannerStatus()) == null) {
                selfEncodeBannerStatus = DEFAULT_EMPTY_VALUE;
            }
            linkedHashMap.put(BANNER_STATUS, selfEncodeBannerStatus);
        } else {
            if (i != 2 && i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            linkedHashMap.put(IS_ELIGIBLE, Boolean.FALSE);
            linkedHashMap.put("errorMessage", errorMessage);
        }
        this.crashHelper.recordCustomEvent("Mobile_Eservices", EVENT_NAME, linkedHashMap);
    }

    public void trackAlertAction(@Nullable ResortItem resortItem, @Nullable String title, @Nullable String message) {
        if (resortItem != null) {
            this.analyticsHelper.b(USER_ALERT_ACTION, getAlertBaseInfo(resortItem, title, message));
        }
    }

    public void trackBannerInfoAction(@Nullable ResortItem resortItem, @NotNull BannerAction bannerAction) {
        Intrinsics.checkNotNullParameter(bannerAction, "bannerAction");
        if (resortItem != null) {
            this.analyticsHelper.b(bannerAction.getAction(), getResortBaseInfo(resortItem, "ResortDetail"));
        }
    }

    public void trackSelfEncodeButtonAction(@Nullable ResortItem resortItem, @NotNull ButtonAction buttonAction, @NotNull String category) {
        Intrinsics.checkNotNullParameter(buttonAction, "buttonAction");
        Intrinsics.checkNotNullParameter(category, c.CATEGORY);
        if (resortItem != null) {
            this.analyticsHelper.b(buttonAction.getAction(), getResortBaseInfo(resortItem, category));
        }
    }

    public void trackState(@Nullable ResortItem resortItem, @NotNull SelfEncodeStates encodeState) {
        Map<String, String> resortStateBaseInfo;
        Intrinsics.checkNotNullParameter(encodeState, "encodeState");
        if (resortItem != null) {
            int i = WhenMappings.$EnumSwitchMapping$1[encodeState.ordinal()];
            if (i == 1 || i == 2) {
                Map<String, String> mapR = this.analyticsHelper.r();
                Intrinsics.checkNotNull(mapR);
                mapR.put("page.detailname", resortItem.getName());
                mapR.put("booking.window", String.valueOf(this.dateTimeUtils.getDifferenceInDays(Date.from(Instant.now()), resortItem.getStartDateTime())));
                String facilityId = FacilityUtilsKt.getFacilityId(resortItem.getFacilityId());
                if (facilityId == null) {
                    facilityId = "";
                }
                mapR.put(FACILITY_ID_KEY, facilityId);
                mapR.put("confirmation", resortItem.getConfirmationNumber());
                resortStateBaseInfo = mapR;
            } else {
                resortStateBaseInfo = getResortStateBaseInfo(resortItem);
            }
            this.analyticsHelper.d(encodeState.getContent(), SelfEncodeActivity.SELF_ENCODE_ACTIVITY, resortStateBaseInfo);
        }
    }
}
