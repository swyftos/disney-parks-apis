package com.disney.wdpro.eservices_ui.resort.utils;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.eservices_ui.commons.domain.ProfileUserInfoManager;
import com.disney.wdpro.service.model.resort.ResortItem;
import java.util.LinkedHashMap;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0017\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J+\u0010\u000e\u001a\u00020\r2\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/utils/CountdownAnalyticsUtils;", "", "Lcom/disney/wdpro/eservices_ui/commons/domain/ProfileUserInfoManager;", "profileUserInfoManager", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Lcom/disney/wdpro/eservices_ui/commons/domain/ProfileUserInfoManager;Lcom/disney/wdpro/analytics/o;)V", "Lcom/disney/wdpro/service/model/resort/ResortItem;", "resortItem", "", "eventName", "eventMsg", "", "trackCountdownError", "(Lcom/disney/wdpro/service/model/resort/ResortItem;Ljava/lang/String;Ljava/lang/Object;)V", "Lcom/disney/wdpro/eservices_ui/commons/domain/ProfileUserInfoManager;", "Lcom/disney/wdpro/analytics/o;", "Companion", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class CountdownAnalyticsUtils {

    @NotNull
    public static final String ERROR_MSG_KEY = "errorMessage";

    @NotNull
    public static final String ERROR_TYPE_KEY = "errorType";

    @NotNull
    public static final String INVALID_STATE_EVENT = "InvalidState";

    @NotNull
    public static final String INVALID_STATE_TYPE = "INVALID_STATE";

    @NotNull
    public static final String NETWORK_IMAGE_ERROR_EVENT = "NetworkImageError";

    @NotNull
    public static final String NETWORK_IMAGE_TYPE = "NETWORK_IMAGE";

    @NotNull
    public static final String PARSED_ERROR_EVENT = "InvalidParse";

    @NotNull
    public static final String PARSED_STATE_TYPE = "PARSED_DATA";

    @NotNull
    public static final String RESERVATION_ID_KEY = "reservationId";

    @NotNull
    public static final String START_DATE_KEY = "startDate";

    @NotNull
    public static final String THEME_EVENT_NAME = "CountdownClockError";

    @NotNull
    public static final String THEME_EVENT_TYPE = "Mobile_Eservices";

    @NotNull
    public static final String USER_SWID_KEY = "swid";

    @NotNull
    private final o crashHelper;

    @NotNull
    private final ProfileUserInfoManager profileUserInfoManager;

    @Inject
    public CountdownAnalyticsUtils(@NotNull ProfileUserInfoManager profileUserInfoManager, @NotNull o oVar) {
        Intrinsics.checkNotNullParameter(profileUserInfoManager, "profileUserInfoManager");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.profileUserInfoManager = profileUserInfoManager;
        this.crashHelper = oVar;
    }

    public void trackCountdownError(@Nullable ResortItem resortItem, @NotNull String eventName, @Nullable Object eventMsg) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("swid", this.profileUserInfoManager.getSwid());
        linkedHashMap.put("reservationId", resortItem != null ? resortItem.getId() : null);
        linkedHashMap.put("errorMessage", String.valueOf(eventMsg));
        linkedHashMap.put(START_DATE_KEY, resortItem != null ? resortItem.getStartDateTime() : null);
        int iHashCode = eventName.hashCode();
        if (iHashCode != 677130012) {
            if (iHashCode != 680450298) {
                if (iHashCode == 2058939931 && eventName.equals(NETWORK_IMAGE_ERROR_EVENT)) {
                    linkedHashMap.put("errorType", NETWORK_IMAGE_TYPE);
                }
            } else if (eventName.equals(INVALID_STATE_EVENT)) {
                linkedHashMap.put("errorType", INVALID_STATE_TYPE);
            }
        } else if (eventName.equals(PARSED_ERROR_EVENT)) {
            linkedHashMap.put("errorType", PARSED_STATE_TYPE);
        }
        this.crashHelper.recordCustomEvent("Mobile_Eservices", THEME_EVENT_NAME, linkedHashMap);
    }
}
