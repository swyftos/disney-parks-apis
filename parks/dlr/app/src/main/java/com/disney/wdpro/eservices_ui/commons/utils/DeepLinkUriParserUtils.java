package com.disney.wdpro.eservices_ui.commons.utils;

import android.content.Context;
import android.net.Uri;
import com.disney.wdpro.eservices_ui.commons.R;
import com.disney.wdpro.eservices_ui.commons.business.RoomDetailsApiClientImpl;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010 \u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u0005H\u0007JB\u0010\"\u001a\u0004\u0018\u00010\u00052\u0006\u0010#\u001a\u00020\u00052\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u0005H\u0007J\u0018\u0010(\u001a\u00020\u00052\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020\u0005H\u0007J\u0014\u0010,\u001a\u0004\u0018\u00010\u00052\b\u0010-\u001a\u0004\u0018\u00010.H\u0007J\u0014\u0010/\u001a\u0004\u0018\u00010\u00052\b\u0010-\u001a\u0004\u0018\u00010.H\u0007J\u0014\u00100\u001a\u0004\u0018\u00010\u00052\b\u0010-\u001a\u0004\u0018\u00010.H\u0007J\u0014\u00101\u001a\u0004\u0018\u00010\u00052\b\u0010-\u001a\u0004\u0018\u00010.H\u0007J\u0014\u00102\u001a\u0004\u0018\u00010\u00052\b\u0010-\u001a\u0004\u0018\u00010.H\u0007J\u0014\u00103\u001a\u0004\u0018\u00010\u00052\b\u0010-\u001a\u0004\u0018\u00010.H\u0007J\u001c\u00104\u001a\u0004\u0018\u00010\u00052\b\u0010-\u001a\u0004\u0018\u00010.2\u0006\u00105\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u00066"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/utils/DeepLinkUriParserUtils;", "", "<init>", "()V", "QUESTION_MARK", "", "EQUAL", "SLASH", "STRING_PARAMETER", "STRING_PATH", "STRING_PATH_PREFIX", "DEEP_LINK_HOST", "DEEP_LINK_OPEN_VIDEO_PREFIX", "EMPTY_STRING", "RESERVATION_PARAM", "COMPLETION_DEEPLINK_PARAM", "TRAVEL_PLAN_SEGMENT_ID_PARAM", "EDIT_PARAM", "PDF_PARAM", "LEARN_MORE_PARAM", "VIDEO_URL_PARAM", "CHECK_IN_DEEPLINK", "UPDATE_CHECK_IN_DEEPLINK", "LEARN_MORE_DEEPLINK", "UPDATE_CHECK_IN_DEEP_LINK_PATH", "RESORT_CARD_DEEP_LINK_FORMAT", "FACILITY_ID_PLACEHOLDER", "CHECK_IN_FLAG", "UPDATE_CHECK_IN_FLAG", "DIGITAL_KEY_FLAG", "OPEN_PDF_FLAG", "LEARN_MORE_FLAG", "addPrefixForVideoURLDeeplink", "videoURL", "getDeepLinkUri", "deepLinkFlag", RoomDetailsApiClientImpl.QUERY_PARAM_RESERVATION_NUMBER, "facilityId", "finderItem", "dkLearnMoreFacilityId", "getDeepLinkUriWithScheme", "context", "Landroid/content/Context;", "deepLinkPath", "getScreenFromUri", "uri", "Landroid/net/Uri;", "getReservationNumberFromUri", "getCompletionDeepLinkFromUri", "getPdfUrlFromUri", "getLearnMoreLFacilityId", "getVideoURL", "extractQueryParameter", "queryParam", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DeepLinkUriParserUtils {

    @NotNull
    private static final String CHECK_IN_DEEPLINK = "Resort_eServices/olci";

    @NotNull
    public static final String CHECK_IN_FLAG = "olci";

    @NotNull
    public static final String COMPLETION_DEEPLINK_PARAM = "completionDeepLink";

    @NotNull
    private static final String DEEP_LINK_HOST = "Resort_eServices/";

    @NotNull
    private static final String DEEP_LINK_OPEN_VIDEO_PREFIX = "open_video?";

    @NotNull
    public static final String DIGITAL_KEY_FLAG = "digital_key";

    @NotNull
    public static final String EDIT_PARAM = "edit";

    @NotNull
    private static final String EMPTY_STRING = "";

    @NotNull
    private static final String EQUAL = "=";

    @NotNull
    private static final String FACILITY_ID_PLACEHOLDER = "{facilityId}";

    @NotNull
    public static final DeepLinkUriParserUtils INSTANCE = new DeepLinkUriParserUtils();

    @NotNull
    private static final String LEARN_MORE_DEEPLINK = "Resort_eServices/learn_more";

    @NotNull
    public static final String LEARN_MORE_FLAG = "learn_more";

    @NotNull
    private static final String LEARN_MORE_PARAM = "facilityId";

    @NotNull
    public static final String OPEN_PDF_FLAG = "open_pdf";

    @NotNull
    private static final String PDF_PARAM = "value";

    @NotNull
    private static final String QUESTION_MARK = "?";

    @NotNull
    public static final String RESERVATION_PARAM = "tpsId";

    @NotNull
    public static final String RESORT_CARD_DEEP_LINK_FORMAT = "Resort_eServices/%s?tpsId=%s";

    @NotNull
    private static final String SLASH = "/";

    @NotNull
    private static final String STRING_PARAMETER = "=%s";

    @NotNull
    private static final String STRING_PATH = "%s";

    @NotNull
    private static final String STRING_PATH_PREFIX = "://";

    @NotNull
    private static final String TRAVEL_PLAN_SEGMENT_ID_PARAM = "TravelPlanSegmentId";

    @NotNull
    private static final String UPDATE_CHECK_IN_DEEPLINK = "Resort_eServices/update_olci";

    @NotNull
    public static final String UPDATE_CHECK_IN_DEEP_LINK_PATH = "update_olci";

    @NotNull
    public static final String UPDATE_CHECK_IN_FLAG = "olci/update";

    @NotNull
    private static final String VIDEO_URL_PARAM = "videoUrl";

    private DeepLinkUriParserUtils() {
    }

    @JvmStatic
    @NotNull
    public static final String addPrefixForVideoURLDeeplink(@NotNull String videoURL) {
        Intrinsics.checkNotNullParameter(videoURL, "videoURL");
        return "Resort_eServices/open_video?videoUrl=" + videoURL;
    }

    private final String extractQueryParameter(Uri uri, String queryParam) {
        if (uri != null) {
            return uri.getQueryParameter(queryParam);
        }
        return null;
    }

    @JvmStatic
    @Nullable
    public static final String getCompletionDeepLinkFromUri(@Nullable Uri uri) {
        return INSTANCE.extractQueryParameter(uri, COMPLETION_DEEPLINK_PARAM);
    }

    @JvmStatic
    @JvmOverloads
    @Nullable
    public static final String getDeepLinkUri(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "deepLinkFlag");
        return getDeepLinkUri$default(str, null, null, null, null, 30, null);
    }

    public static /* synthetic */ String getDeepLinkUri$default(String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            str3 = null;
        }
        if ((i & 8) != 0) {
            str4 = null;
        }
        if ((i & 16) != 0) {
            str5 = null;
        }
        return getDeepLinkUri(str, str2, str3, str4, str5);
    }

    @JvmStatic
    @NotNull
    public static final String getDeepLinkUriWithScheme(@NotNull Context context, @NotNull String deepLinkPath) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(deepLinkPath, "deepLinkPath");
        return context.getString(R.string.deeplink_schema) + STRING_PATH_PREFIX + deepLinkPath;
    }

    @JvmStatic
    @Nullable
    public static final String getLearnMoreLFacilityId(@Nullable Uri uri) {
        return INSTANCE.extractQueryParameter(uri, "facilityId");
    }

    @JvmStatic
    @Nullable
    public static final String getPdfUrlFromUri(@Nullable Uri uri) {
        return INSTANCE.extractQueryParameter(uri, PDF_PARAM);
    }

    @JvmStatic
    @Nullable
    public static final String getReservationNumberFromUri(@Nullable Uri uri) {
        String strExtractQueryParameter;
        DeepLinkUriParserUtils deepLinkUriParserUtils = INSTANCE;
        return (deepLinkUriParserUtils.extractQueryParameter(uri, RESERVATION_PARAM) == null || (strExtractQueryParameter = deepLinkUriParserUtils.extractQueryParameter(uri, RESERVATION_PARAM)) == null) ? deepLinkUriParserUtils.extractQueryParameter(uri, "TravelPlanSegmentId") : strExtractQueryParameter;
    }

    @JvmStatic
    @Nullable
    public static final String getScreenFromUri(@Nullable Uri uri) {
        return INSTANCE.extractQueryParameter(uri, EDIT_PARAM);
    }

    @JvmStatic
    @Nullable
    public static final String getVideoURL(@Nullable Uri uri) {
        return INSTANCE.extractQueryParameter(uri, "videoUrl");
    }

    @JvmStatic
    @JvmOverloads
    @Nullable
    public static final String getDeepLinkUri(@NotNull String str, @Nullable String str2) {
        Intrinsics.checkNotNullParameter(str, "deepLinkFlag");
        return getDeepLinkUri$default(str, str2, null, null, null, 28, null);
    }

    @JvmStatic
    @JvmOverloads
    @Nullable
    public static final String getDeepLinkUri(@NotNull String str, @Nullable String str2, @Nullable String str3) {
        Intrinsics.checkNotNullParameter(str, "deepLinkFlag");
        return getDeepLinkUri$default(str, str2, str3, null, null, 24, null);
    }

    @JvmStatic
    @JvmOverloads
    @Nullable
    public static final String getDeepLinkUri(@NotNull String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
        Intrinsics.checkNotNullParameter(str, "deepLinkFlag");
        return getDeepLinkUri$default(str, str2, str3, str4, null, 16, null);
    }

    @JvmStatic
    @JvmOverloads
    @Nullable
    public static final String getDeepLinkUri(@NotNull String deepLinkFlag, @Nullable String reservationNumber, @Nullable String facilityId, @Nullable String finderItem, @Nullable String dkLearnMoreFacilityId) {
        Intrinsics.checkNotNullParameter(deepLinkFlag, "deepLinkFlag");
        String str = "";
        if (StringsKt.equals(deepLinkFlag, CHECK_IN_FLAG, true)) {
            if (reservationNumber != null && !StringsKt.isBlank(reservationNumber)) {
                str = reservationNumber;
            }
            return "Resort_eServices/olci?tpsId=" + str;
        }
        if (StringsKt.equals(deepLinkFlag, UPDATE_CHECK_IN_FLAG, true)) {
            if (reservationNumber != null && !StringsKt.isBlank(reservationNumber)) {
                str = reservationNumber;
            }
            return "Resort_eServices/update_olci?tpsId=" + str;
        }
        if (StringsKt.equals(deepLinkFlag, DIGITAL_KEY_FLAG, true)) {
            if (dkLearnMoreFacilityId == null) {
                return null;
            }
            return "Resort_eServices/learn_more?facilityId=" + dkLearnMoreFacilityId;
        }
        if (StringsKt.contains(deepLinkFlag, OPEN_PDF_FLAG, true)) {
            if (facilityId == null) {
                return null;
            }
            return DEEP_LINK_HOST + StringsKt.replace$default(StringsKt.replace$default(deepLinkFlag, "open_pdf/", "open_pdf?value=", false, 4, (Object) null), FACILITY_ID_PLACEHOLDER, facilityId, false, 4, (Object) null);
        }
        if (!StringsKt.contains(deepLinkFlag, LEARN_MORE_FLAG, true)) {
            return deepLinkFlag;
        }
        if (finderItem == null) {
            return null;
        }
        return "Resort_eServices/learn_more?facilityId=" + finderItem;
    }
}
