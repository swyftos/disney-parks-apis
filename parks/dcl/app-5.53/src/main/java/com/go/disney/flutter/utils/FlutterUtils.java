package com.go.disney.flutter.utils;

import android.content.Context;
import android.content.SharedPreferences;
import com.disney.wdpro.commons.ParkAppConfiguration;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.data.AtHomeGuestData;
import com.go.disney.disneycruise.athome.utils.WebConstants;
import com.go.disney.disneycruise.athome.vendomatic.AtHomeConfigPreference;
import com.go.disney.disneycruise.athome.vendomatic.ConfigValueConstants;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.cache.VoyageShipData;
import com.go.disney.disneycruise.common.ext.StringUtils;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.go.disney.disneycruise.settings.GtmConfig;
import com.go.disney.disneycruise.util.ApiHeaderProvider;
import com.go.disney.disneycruise.util.AtHomeStateEngine;
import com.go.disney.disneycruise.util.encrypt.CryptoSecurityUtils;
import com.go.disney.disneycruise.vendomatic.VendomaticGuestJourney;
import java.net.URLEncoder;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* JADX INFO: compiled from: FlutterUtils.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010$\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u0000 \\2\u00020\u0001:\u0001\\BI\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\u0014¢\u0006\u0004\b\u001a\u0010\u0016J\r\u0010\u001b\u001a\u00020\u0014¢\u0006\u0004\b\u001b\u0010\u0016J\r\u0010\u001c\u001a\u00020\u0014¢\u0006\u0004\b\u001c\u0010\u0016J\r\u0010\u001d\u001a\u00020\u0014¢\u0006\u0004\b\u001d\u0010\u0016J\r\u0010\u001e\u001a\u00020\u0014¢\u0006\u0004\b\u001e\u0010\u0016J\r\u0010\u001f\u001a\u00020\u0014¢\u0006\u0004\b\u001f\u0010\u0016J\r\u0010 \u001a\u00020\u0014¢\u0006\u0004\b \u0010\u0016J\r\u0010!\u001a\u00020\u0014¢\u0006\u0004\b!\u0010\u0016J\r\u0010#\u001a\u00020\"¢\u0006\u0004\b#\u0010$J\r\u0010%\u001a\u00020\u0014¢\u0006\u0004\b%\u0010\u0016J\r\u0010&\u001a\u00020\u0014¢\u0006\u0004\b&\u0010\u0016J\r\u0010'\u001a\u00020\u0017¢\u0006\u0004\b'\u0010\u0019J\u000f\u0010(\u001a\u0004\u0018\u00010\"¢\u0006\u0004\b(\u0010)J\u0015\u0010+\u001a\u00020\u00172\u0006\u0010*\u001a\u00020\"¢\u0006\u0004\b+\u0010,J\r\u0010-\u001a\u00020\u0014¢\u0006\u0004\b-\u0010\u0016J\u0017\u0010/\u001a\u00020\u00142\b\u0010.\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b/\u00100J\r\u00101\u001a\u00020\u0014¢\u0006\u0004\b1\u0010\u0016J\r\u00102\u001a\u00020\u0014¢\u0006\u0004\b2\u0010\u0016J\r\u00103\u001a\u00020\u0014¢\u0006\u0004\b3\u0010\u0016J\r\u00104\u001a\u00020\u0014¢\u0006\u0004\b4\u0010\u0016J\r\u00105\u001a\u00020\u0014¢\u0006\u0004\b5\u0010\u0016J\u000f\u00107\u001a\u0004\u0018\u000106¢\u0006\u0004\b7\u00108J\r\u00109\u001a\u00020\u0014¢\u0006\u0004\b9\u0010\u0016J\u000f\u0010:\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b:\u0010\u0016J\u000f\u0010;\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b;\u0010\u0016J\u000f\u0010<\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b<\u0010\u0016J\r\u0010=\u001a\u00020\u0014¢\u0006\u0004\b=\u0010\u0016J\r\u0010>\u001a\u00020\u0014¢\u0006\u0004\b>\u0010\u0016J\u0019\u0010@\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00140?¢\u0006\u0004\b@\u0010AJ\r\u0010B\u001a\u00020\"¢\u0006\u0004\bB\u0010$J\r\u0010C\u001a\u00020\u0017¢\u0006\u0004\bC\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010DR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010ER\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010FR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010GR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010HR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010IR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010JR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010KR$\u0010M\u001a\u0004\u0018\u00010L8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR$\u0010S\u001a\u0004\u0018\u00010L8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bS\u0010N\u001a\u0004\bT\u0010P\"\u0004\bU\u0010RR$\u0010V\u001a\u0004\u0018\u00010L8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bV\u0010N\u001a\u0004\bW\u0010P\"\u0004\bX\u0010RR$\u0010Y\u001a\u0004\u0018\u00010L8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bY\u0010N\u001a\u0004\bZ\u0010P\"\u0004\b[\u0010R¨\u0006]"}, d2 = {"Lcom/go/disney/flutter/utils/FlutterUtils;", "", "Lcom/go/disney/disneycruise/onboard/remote/RemoteConfig;", "remoteConfig", "Lcom/go/disney/disneycruise/settings/GtmConfig;", "gtmConfig", "Lcom/go/disney/disneycruise/cache/GuestData;", "guestData", "Lcom/go/disney/disneycruise/cache/VoyageShipData;", "voyageShipData", "Lcom/disney/wdpro/commons/ParkAppConfiguration;", "parkAppConfiguration", "Lcom/go/disney/disneycruise/util/ApiHeaderProvider;", "apiHeaderProvider", "Lcom/go/disney/disneycruise/util/encrypt/CryptoSecurityUtils;", "cryptoSecurityUtils", "Landroid/content/Context;", "context", "<init>", "(Lcom/go/disney/disneycruise/onboard/remote/RemoteConfig;Lcom/go/disney/disneycruise/settings/GtmConfig;Lcom/go/disney/disneycruise/cache/GuestData;Lcom/go/disney/disneycruise/cache/VoyageShipData;Lcom/disney/wdpro/commons/ParkAppConfiguration;Lcom/go/disney/disneycruise/util/ApiHeaderProvider;Lcom/go/disney/disneycruise/util/encrypt/CryptoSecurityUtils;Landroid/content/Context;)V", "", "getBaseUrlFlutter", "()Ljava/lang/String;", "", "initAtHomeSharePreferences", "()V", "getReservationBaseUrlFlutter", "getDashboardEndpointFlutter", "getRequestRetryDelayFlutter", "getRequestRetryAttempsFlutter", "getHttpRequestConnectionTimeoutFlutter", "getSearchLandingURL", "getSearchResultsURL", "getGenericSDUIEndpoint", "", "isContextualDashboardDateOverride", "()Z", "getContextualDashboardDateTimeOverride", "getContextualDashboardDateOverride", "initAppControlPreference", "shouldShowRemovePlanDialog", "()Ljava/lang/Boolean;", "showRemovePlanDialog", "setShowRemovePlanDialog", "(Z)V", "getAuthTokenOnboard", "data", "encodeDeeplinkUTF8", "(Ljava/lang/String;)Ljava/lang/String;", "getCorrelationId", "getConversationId", "getAppVersion", "getStateroom", "getVoyageNumber", "Lcom/go/disney/disneycruise/util/AtHomeStateEngine;", "getAtHomeStateEngine", "()Lcom/go/disney/disneycruise/util/AtHomeStateEngine;", "getAtHomeConfirmationNumber", "getUrlWithReservationIdExplore", "getUrlContentExplorePath", "getUrlDashboardPath", "getSWID", "getVendomaticConnectionMaxTime", "", "getFlutterUrls", "()Ljava/util/Map;", "isVGADeeplinkPressed", "resetVGADeeplinkPressed", "Lcom/go/disney/disneycruise/onboard/remote/RemoteConfig;", "Lcom/go/disney/disneycruise/settings/GtmConfig;", "Lcom/go/disney/disneycruise/cache/GuestData;", "Lcom/go/disney/disneycruise/cache/VoyageShipData;", "Lcom/disney/wdpro/commons/ParkAppConfiguration;", "Lcom/go/disney/disneycruise/util/ApiHeaderProvider;", "Lcom/go/disney/disneycruise/util/encrypt/CryptoSecurityUtils;", "Landroid/content/Context;", "Landroid/content/SharedPreferences;", "preferencesFlowControl", "Landroid/content/SharedPreferences;", "getPreferencesFlowControl", "()Landroid/content/SharedPreferences;", "setPreferencesFlowControl", "(Landroid/content/SharedPreferences;)V", "preferencesAtHome", "getPreferencesAtHome", "setPreferencesAtHome", "preferencesAtHomeGuestData", "getPreferencesAtHomeGuestData", "setPreferencesAtHomeGuestData", "preferencesVGA", "getPreferencesVGA", "setPreferencesVGA", "Companion", "dcl-flutter_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nFlutterUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FlutterUtils.kt\ncom/go/disney/flutter/utils/FlutterUtils\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 SharedPreferences.kt\nandroidx/core/content/SharedPreferencesKt\n*L\n1#1,290:1\n1#2:291\n41#3,12:292\n*S KotlinDebug\n*F\n+ 1 FlutterUtils.kt\ncom/go/disney/flutter/utils/FlutterUtils\n*L\n258#1:292,12\n*E\n"})
public final class FlutterUtils {
    private final ApiHeaderProvider apiHeaderProvider;
    private final Context context;
    private final CryptoSecurityUtils cryptoSecurityUtils;
    private final GtmConfig gtmConfig;
    private final GuestData guestData;
    private final ParkAppConfiguration parkAppConfiguration;
    private SharedPreferences preferencesAtHome;
    private SharedPreferences preferencesAtHomeGuestData;
    private SharedPreferences preferencesFlowControl;
    private SharedPreferences preferencesVGA;
    private final RemoteConfig remoteConfig;
    private final VoyageShipData voyageShipData;

    /* JADX INFO: compiled from: FlutterUtils.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AtHomeStateEngine.values().length];
            try {
                iArr[AtHomeStateEngine.NO_RESERVATION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AtHomeStateEngine.PAST_RESERVATION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public FlutterUtils(RemoteConfig remoteConfig, GtmConfig gtmConfig, GuestData guestData, VoyageShipData voyageShipData, ParkAppConfiguration parkAppConfiguration, ApiHeaderProvider apiHeaderProvider, CryptoSecurityUtils cryptoSecurityUtils, Context context) {
        Intrinsics.checkNotNullParameter(remoteConfig, "remoteConfig");
        Intrinsics.checkNotNullParameter(gtmConfig, "gtmConfig");
        Intrinsics.checkNotNullParameter(guestData, "guestData");
        Intrinsics.checkNotNullParameter(voyageShipData, "voyageShipData");
        Intrinsics.checkNotNullParameter(parkAppConfiguration, "parkAppConfiguration");
        Intrinsics.checkNotNullParameter(apiHeaderProvider, "apiHeaderProvider");
        Intrinsics.checkNotNullParameter(cryptoSecurityUtils, "cryptoSecurityUtils");
        Intrinsics.checkNotNullParameter(context, "context");
        this.remoteConfig = remoteConfig;
        this.gtmConfig = gtmConfig;
        this.guestData = guestData;
        this.voyageShipData = voyageShipData;
        this.parkAppConfiguration = parkAppConfiguration;
        this.apiHeaderProvider = apiHeaderProvider;
        this.cryptoSecurityUtils = cryptoSecurityUtils;
        this.context = context;
    }

    public final String getBaseUrlFlutter() {
        String assemblyServiceBaseUrl = this.remoteConfig.getAssemblyServiceBaseUrl();
        Intrinsics.checkNotNullExpressionValue(assemblyServiceBaseUrl, "getAssemblyServiceBaseUrl(...)");
        return assemblyServiceBaseUrl;
    }

    public final void initAtHomeSharePreferences() {
        if (this.preferencesAtHome == null) {
            this.preferencesAtHome = this.context.getSharedPreferences(AtHomeConfigPreference.PREFS_KEY_ATHOME_CONFIG, 0);
        }
        if (this.preferencesAtHomeGuestData == null) {
            this.preferencesAtHomeGuestData = this.cryptoSecurityUtils.getEncryptedSharedPreferences(this.context, AtHomeGuestData.AT_HOME_GUEST_DATA_PREFS);
        }
    }

    public final String getReservationBaseUrlFlutter() {
        String string;
        if (this.preferencesAtHome == null) {
            initAtHomeSharePreferences();
        }
        SharedPreferences sharedPreferences = this.preferencesAtHome;
        return (sharedPreferences == null || (string = sharedPreferences.getString(ConfigValueConstants.BASE_DCLM_RES_SVC_V2_URL, "")) == null) ? "" : string;
    }

    public final String getDashboardEndpointFlutter() {
        String assemblyDashboardEndpoint = this.remoteConfig.getAssemblyDashboardEndpoint();
        Intrinsics.checkNotNullExpressionValue(assemblyDashboardEndpoint, "getAssemblyDashboardEndpoint(...)");
        return assemblyDashboardEndpoint;
    }

    public final String getRequestRetryDelayFlutter() {
        return String.valueOf(this.remoteConfig.getHttpRequestRetryDelay());
    }

    public final String getRequestRetryAttempsFlutter() {
        return String.valueOf(this.remoteConfig.getHttpRequestRetryAttempts());
    }

    public final String getHttpRequestConnectionTimeoutFlutter() {
        return String.valueOf(this.remoteConfig.getHttpRequestConnectionTimeout());
    }

    public final String getSearchLandingURL() {
        String searchLandingUrl = this.remoteConfig.getSearchLandingUrl();
        Intrinsics.checkNotNullExpressionValue(searchLandingUrl, "getSearchLandingUrl(...)");
        return searchLandingUrl;
    }

    public final String getSearchResultsURL() {
        String searchResultsUrl = this.remoteConfig.getSearchResultsUrl();
        Intrinsics.checkNotNullExpressionValue(searchResultsUrl, "getSearchResultsUrl(...)");
        return searchResultsUrl;
    }

    public final String getGenericSDUIEndpoint() {
        String genericSDUIEndpoint = this.remoteConfig.getGenericSDUIEndpoint();
        Intrinsics.checkNotNullExpressionValue(genericSDUIEndpoint, "getGenericSDUIEndpoint(...)");
        return genericSDUIEndpoint;
    }

    public final boolean isContextualDashboardDateOverride() {
        return this.gtmConfig.isSystemDateOverride();
    }

    public final String getContextualDashboardDateTimeOverride() {
        String str = LocalDateTime.parse(this.gtmConfig.getOverriddenSystemDate()).format(DateTimeFormatter.ofPattern("HH:mm"));
        Intrinsics.checkNotNull(str);
        return str;
    }

    public final String getContextualDashboardDateOverride() {
        String overriddenSystemDate = this.gtmConfig.getOverriddenSystemDate();
        Intrinsics.checkNotNullExpressionValue(overriddenSystemDate, "getOverriddenSystemDate(...)");
        return overriddenSystemDate;
    }

    public final void initAppControlPreference() {
        this.preferencesFlowControl = this.context.getSharedPreferences("appFlowControl", 0);
    }

    public final Boolean shouldShowRemovePlanDialog() {
        SharedPreferences sharedPreferences = this.preferencesFlowControl;
        if (sharedPreferences != null) {
            return Boolean.valueOf(sharedPreferences.getBoolean("unfavoriteAlertShown", true));
        }
        return null;
    }

    public final void setShowRemovePlanDialog(boolean showRemovePlanDialog) {
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorPutBoolean;
        SharedPreferences sharedPreferences = this.preferencesFlowControl;
        if (sharedPreferences == null || (editorEdit = sharedPreferences.edit()) == null || (editorPutBoolean = editorEdit.putBoolean("unfavoriteAlertShown", showRemovePlanDialog)) == null) {
            return;
        }
        editorPutBoolean.apply();
    }

    public final String getAuthTokenOnboard() {
        String token = this.guestData.getToken();
        Intrinsics.checkNotNullExpressionValue(token, "getToken(...)");
        return token;
    }

    public final String encodeDeeplinkUTF8(String data) {
        try {
            String strEncode = URLEncoder.encode(data, "utf-8");
            Intrinsics.checkNotNull(strEncode);
            return strEncode;
        } catch (Exception unused) {
            return "";
        }
    }

    public final String getCorrelationId() {
        String correlationId = this.apiHeaderProvider.getCorrelationId();
        Intrinsics.checkNotNullExpressionValue(correlationId, "getCorrelationId(...)");
        return correlationId;
    }

    public final String getConversationId() {
        String conversationId = this.apiHeaderProvider.getConversationId();
        Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
        return conversationId;
    }

    public final String getAppVersion() {
        String appVersionName = this.parkAppConfiguration.getAppVersionName();
        Intrinsics.checkNotNullExpressionValue(appVersionName, "getAppVersionName(...)");
        return appVersionName;
    }

    public final String getStateroom() {
        return String.valueOf(this.guestData.getStateroom());
    }

    public final String getVoyageNumber() {
        String voyageNumber = this.voyageShipData.getVoyageNumber();
        Intrinsics.checkNotNullExpressionValue(voyageNumber, "getVoyageNumber(...)");
        return voyageNumber;
    }

    public final AtHomeStateEngine getAtHomeStateEngine() {
        String string;
        if (this.preferencesAtHomeGuestData == null) {
            initAtHomeSharePreferences();
        }
        SharedPreferences sharedPreferences = this.preferencesAtHomeGuestData;
        String str = "";
        if (sharedPreferences != null && (string = sharedPreferences.getString("atHomeStateEngine", "")) != null) {
            str = string;
        }
        for (AtHomeStateEngine atHomeStateEngine : AtHomeStateEngine.values()) {
            if (Intrinsics.areEqual(atHomeStateEngine.getState(), str)) {
                return atHomeStateEngine;
            }
        }
        return null;
    }

    public final String getAtHomeConfirmationNumber() {
        String string;
        if (this.preferencesAtHomeGuestData == null) {
            initAtHomeSharePreferences();
        }
        SharedPreferences sharedPreferences = this.preferencesAtHomeGuestData;
        return (sharedPreferences == null || (string = sharedPreferences.getString("atHomeConfirmationNumber", "")) == null) ? "" : string;
    }

    public final String getUrlWithReservationIdExplore() {
        Map<String, String> flutterUrls = getFlutterUrls();
        AtHomeStateEngine atHomeStateEngine = getAtHomeStateEngine();
        int i = atHomeStateEngine == null ? -1 : WhenMappings.$EnumSwitchMapping$0[atHomeStateEngine.ordinal()];
        if (i == 1) {
            return flutterUrls.get("noReservationExplore");
        }
        if (i == 2) {
            return flutterUrls.get("postCruiseExplore");
        }
        String str = flutterUrls.get("upcomingReservationExplore");
        if (str == null) {
            return null;
        }
        String atHomeShipName = this.voyageShipData.getAtHomeShipName();
        Intrinsics.checkNotNullExpressionValue(atHomeShipName, "getAtHomeShipName(...)");
        String strRemoveSpaces = StringUtils.removeSpaces(StringsKt.replace$default(atHomeShipName, ConfigValueConstants.AFFILIATE_ID_DEFAULT, "", false, 4, (Object) null));
        Locale locale = Locale.US;
        Intrinsics.checkNotNullExpressionValue(locale, "US");
        String lowerCase = strRemoveSpaces.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return StringsKt.replace$default(str, "{shipName}", lowerCase, false, 4, (Object) null);
    }

    public final String getUrlContentExplorePath() {
        Map<String, String> flutterUrls = getFlutterUrls();
        AtHomeStateEngine atHomeStateEngine = getAtHomeStateEngine();
        int i = atHomeStateEngine == null ? -1 : WhenMappings.$EnumSwitchMapping$0[atHomeStateEngine.ordinal()];
        if (i == 1) {
            return flutterUrls.get("noReservationExploreContent");
        }
        if (i == 2) {
            return flutterUrls.get("postCruiseExploreContent");
        }
        String str = flutterUrls.get("upcomingReservationExploreContent");
        if (str != null) {
            return StringsKt.replace$default(str, "{reservationId}", getAtHomeConfirmationNumber(), false, 4, (Object) null);
        }
        return null;
    }

    public final String getUrlDashboardPath() {
        Map<String, String> flutterUrls = getFlutterUrls();
        AtHomeStateEngine atHomeStateEngine = getAtHomeStateEngine();
        int i = atHomeStateEngine == null ? -1 : WhenMappings.$EnumSwitchMapping$0[atHomeStateEngine.ordinal()];
        if (i == 1) {
            return flutterUrls.get("noReservationDashboard");
        }
        if (i == 2) {
            String str = flutterUrls.get("postCruiseDashboard");
            if (str == null) {
                return null;
            }
            String voyageNumber = this.voyageShipData.getVoyageNumber();
            Intrinsics.checkNotNullExpressionValue(voyageNumber, "getVoyageNumber(...)");
            return StringsKt.replace$default(str, WebConstants.CONFIRMATION_NUMBER_PATH_PLACEHOLDER, voyageNumber, false, 4, (Object) null);
        }
        return "";
    }

    public final String getSWID() {
        String string;
        SharedPreferences sharedPreferences = this.preferencesAtHome;
        return (sharedPreferences == null || (string = sharedPreferences.getString("swidId", "")) == null) ? "" : string;
    }

    public final String getVendomaticConnectionMaxTime() {
        if (getAtHomeStateEngine() == AtHomeStateEngine.PAST_RESERVATION) {
            return VendomaticGuestJourney.INSTANCE.getVendomaticGjeConnectionTimeoutFlutter();
        }
        return "";
    }

    public final Map<String, String> getFlutterUrls() {
        String string;
        if (this.preferencesAtHomeGuestData == null) {
            initAtHomeSharePreferences();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        SharedPreferences sharedPreferences = this.preferencesAtHome;
        String str = "";
        if (sharedPreferences != null && (string = sharedPreferences.getString(ConfigValueConstants.FEATURE_GUEST_JOURNEY_FLUTTER_LINKS, "")) != null) {
            str = string;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                linkedHashMap.put(next, jSONObject.getString(next));
            }
            return linkedHashMap;
        } catch (Exception e) {
            e.printStackTrace();
            return linkedHashMap;
        }
    }

    public final boolean isVGADeeplinkPressed() {
        if (this.preferencesVGA == null) {
            this.preferencesVGA = this.context.getSharedPreferences("VirtualAssistantPreferences", 0);
        }
        SharedPreferences sharedPreferences = this.preferencesVGA;
        if (sharedPreferences != null) {
            return sharedPreferences.getBoolean("isVGADeeplinkPressed", false);
        }
        return false;
    }

    public final void resetVGADeeplinkPressed() {
        if (this.preferencesVGA == null) {
            this.preferencesVGA = this.context.getSharedPreferences("VirtualAssistantPreferences", 0);
        }
        SharedPreferences sharedPreferences = this.preferencesVGA;
        if (sharedPreferences != null) {
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.putBoolean("isVGADeeplinkPressed", false);
            editorEdit.apply();
        }
    }
}
