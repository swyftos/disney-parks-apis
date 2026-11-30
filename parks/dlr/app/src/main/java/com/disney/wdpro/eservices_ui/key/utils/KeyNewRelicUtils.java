package com.disney.wdpro.eservices_ui.key.utils;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.eservices_ui.commons.domain.ProfileUserInfoManager;
import com.disney.wdpro.eservices_ui.commons.utils.CommonNewRelicUtils;
import com.disney.wdpro.eservices_ui.commons.utils.adapters.DisneyResortItem;
import com.disney.wdpro.profile_ui.model.AffiliationsCache;
import java.util.LinkedHashMap;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0017\u0018\u0000 %2\u00020\u0001:\u0001%B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J-\u0010\u0015\u001a\u00020\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\f2\b\u0010\u0014\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001b\u0010\u0018\u001a\u00020\u000e2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u0018\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0014X\u0094\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0005\u001a\u00020\u00048\u0014X\u0094\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001a\u0010\u0007\u001a\u00020\u00068\u0014X\u0094\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001f\u001a\u0004\b \u0010!R\u001a\u0010\t\u001a\u00020\b8\u0014X\u0094\u0004¢\u0006\f\n\u0004\b\t\u0010\"\u001a\u0004\b#\u0010$¨\u0006&"}, d2 = {"Lcom/disney/wdpro/eservices_ui/key/utils/KeyNewRelicUtils;", "", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/profile_ui/model/AffiliationsCache;", "affiliationsCache", "Lcom/disney/wdpro/eservices_ui/commons/domain/ProfileUserInfoManager;", "profileUserInfoManager", "Lcom/disney/wdpro/commons/x;", "time", "<init>", "(Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/profile_ui/model/AffiliationsCache;Lcom/disney/wdpro/eservices_ui/commons/domain/ProfileUserInfoManager;Lcom/disney/wdpro/commons/x;)V", "", "userTheme", "", "logDVCThemeEligibilityCriteria", "(Ljava/lang/String;)V", "Lcom/disney/wdpro/eservices_ui/commons/utils/adapters/DisneyResortItem;", "resortItem", "doorId", "deviceId", "logDoorUnlockSuccessful", "(Lcom/disney/wdpro/eservices_ui/commons/utils/adapters/DisneyResortItem;Ljava/lang/String;Ljava/lang/String;)V", "customErrorMessage", "logDeactivateKeysError", "Lcom/disney/wdpro/analytics/o;", "getCrashHelper", "()Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/profile_ui/model/AffiliationsCache;", "getAffiliationsCache", "()Lcom/disney/wdpro/profile_ui/model/AffiliationsCache;", "Lcom/disney/wdpro/eservices_ui/commons/domain/ProfileUserInfoManager;", "getProfileUserInfoManager", "()Lcom/disney/wdpro/eservices_ui/commons/domain/ProfileUserInfoManager;", "Lcom/disney/wdpro/commons/x;", "getTime", "()Lcom/disney/wdpro/commons/x;", "Companion", "resort-key_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class KeyNewRelicUtils {

    @NotNull
    public static final String DEFAULT_THEME_VAL = "DefaultTheme";

    @NotNull
    public static final String DK_DEACTIVATION_ERROR_EVENT_KEY = "DeactivateKeysError";

    @NotNull
    public static final String DK_DEACTIVATION_EVENT_ERROR_LOG = "[Error]: Endpoint setup not completed...";

    @NotNull
    public static final String DK_DEACTIVATION_EVENT_NAME = "DeactivateKeys";

    @NotNull
    public static final String DK_DEVICE_ID_KEY = "deviceID";

    @NotNull
    public static final String DK_DOOR_SUCCESSFUL_EVENT_NAME = "DigitalKeySuccess";

    @NotNull
    public static final String DK_EVENT_TYPE = "Mobile_Eservices";

    @NotNull
    public static final String DK_GUEST_AFFILIATIONS_KEY = "guestAffiliations";

    @NotNull
    public static final String DK_ROOM_NUMBER_KEY = "roomNumber";

    @NotNull
    public static final String DK_SELECTED_THEME_KEY = "selectedTheme";

    @NotNull
    public static final String DK_SWID_KEY = "swid";

    @NotNull
    public static final String DK_THEME_EVENT_NAME = "DigitalKeyTheme";

    @NotNull
    public static final String DVC_THEME_VAL = "DVCTheme";

    @NotNull
    private final AffiliationsCache affiliationsCache;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final ProfileUserInfoManager profileUserInfoManager;

    @NotNull
    private final x time;

    @Inject
    public KeyNewRelicUtils(@NotNull o oVar, @NotNull AffiliationsCache affiliationsCache, @NotNull ProfileUserInfoManager profileUserInfoManager, @NotNull x xVar) {
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(affiliationsCache, "affiliationsCache");
        Intrinsics.checkNotNullParameter(profileUserInfoManager, "profileUserInfoManager");
        Intrinsics.checkNotNullParameter(xVar, "time");
        this.crashHelper = oVar;
        this.affiliationsCache = affiliationsCache;
        this.profileUserInfoManager = profileUserInfoManager;
        this.time = xVar;
    }

    public static /* synthetic */ void logDeactivateKeysError$default(KeyNewRelicUtils keyNewRelicUtils, String str, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: logDeactivateKeysError");
        }
        if ((i & 1) != 0) {
            str = null;
        }
        keyNewRelicUtils.logDeactivateKeysError(str);
    }

    @NotNull
    protected AffiliationsCache getAffiliationsCache() {
        return this.affiliationsCache;
    }

    @NotNull
    protected o getCrashHelper() {
        return this.crashHelper;
    }

    @NotNull
    protected ProfileUserInfoManager getProfileUserInfoManager() {
        return this.profileUserInfoManager;
    }

    @NotNull
    protected x getTime() {
        return this.time;
    }

    public void logDVCThemeEligibilityCriteria(@NotNull String userTheme) {
        Intrinsics.checkNotNullParameter(userTheme, "userTheme");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        KeyAnalyticsUtilsKt.addAffiliationsToContext(getAffiliationsCache(), getProfileUserInfoManager(), linkedHashMap2, DK_GUEST_AFFILIATIONS_KEY);
        linkedHashMap.put(DK_SELECTED_THEME_KEY, userTheme);
        linkedHashMap.put("swid", getProfileUserInfoManager().getSwid());
        linkedHashMap.putAll(linkedHashMap2);
        getCrashHelper().recordCustomEvent("Mobile_Eservices", DK_THEME_EVENT_NAME, linkedHashMap);
    }

    public void logDeactivateKeysError(@Nullable String customErrorMessage) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("swid", CommonNewRelicUtils.INSTANCE.isAValidAttribute(getProfileUserInfoManager().getSwid()));
        if (customErrorMessage == null) {
            customErrorMessage = DK_DEACTIVATION_EVENT_ERROR_LOG;
        }
        linkedHashMap.put(DK_DEACTIVATION_ERROR_EVENT_KEY, customErrorMessage);
        getCrashHelper().recordCustomEvent("Mobile_Eservices", DK_DEACTIVATION_EVENT_NAME, linkedHashMap);
    }

    public void logDoorUnlockSuccessful(@Nullable DisneyResortItem resortItem, @Nullable String doorId, @Nullable String deviceId) {
        String facilityId;
        String reservationNumber;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        CommonNewRelicUtils.Companion companion = CommonNewRelicUtils.INSTANCE;
        linkedHashMap.put("swid", companion.isAValidAttribute(getProfileUserInfoManager().getSwid()));
        String str = CommonNewRelicUtils.NULL_STRING;
        if (resortItem == null || (facilityId = resortItem.getFacilityId()) == null) {
            facilityId = CommonNewRelicUtils.NULL_STRING;
        }
        linkedHashMap.put("facilityId", facilityId);
        if (resortItem != null && (reservationNumber = resortItem.getReservationNumber()) != null) {
            str = reservationNumber;
        }
        linkedHashMap.put("reservationId", str);
        linkedHashMap.put("roomNumber", companion.isAValidAttribute(doorId));
        linkedHashMap.put("deviceID", companion.isAValidAttribute(deviceId));
        getCrashHelper().recordCustomEvent("Mobile_Eservices", DK_DOOR_SUCCESSFUL_EVENT_NAME, linkedHashMap);
    }
}
