package com.disney.id.android;

import android.content.Context;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.id.android.lightbox.LightboxActivity;
import com.disney.id.android.tracker.TrackerEventKey;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import java.util.HashMap;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function2;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: SCALPController.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b`\u0018\u00002\u00020\u0001:\u0002>?J\b\u0010\u0017\u001a\u00020\u0018H&J(\u0010\u0019\u001a\"\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001aj\u0010\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001c\u0018\u0001`\u001dH&J\b\u0010\u001e\u001a\u00020\u0003H&J\b\u0010\u001f\u001a\u00020\u0003H&J\n\u0010 \u001a\u0004\u0018\u00010\u001cH&J\n\u0010!\u001a\u0004\u0018\u00010\"H&J\n\u0010#\u001a\u0004\u0018\u00010\u0003H&J\n\u0010$\u001a\u0004\u0018\u00010\u0003H&J\n\u0010%\u001a\u0004\u0018\u00010\"H&J\n\u0010&\u001a\u0004\u0018\u00010\"H&J\u0010\u0010'\u001a\u00020\u00032\u0006\u0010(\u001a\u00020\u0003H&J\u0012\u0010)\u001a\u0004\u0018\u00010\"2\u0006\u0010*\u001a\u00020\u0003H&J\n\u0010+\u001a\u0004\u0018\u00010\u001cH&J\n\u0010,\u001a\u0004\u0018\u00010\u001cH&J \u0010-\u001a\u0004\u0018\u00010\u00032\b\u0010.\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0003H&J\u001a\u0010/\u001a\u00020\u00182\b\u0010.\u001a\u0004\u0018\u00010\u00032\u0006\u00100\u001a\u00020\u0003H&J\b\u00101\u001a\u00020\u0018H&J\b\u00102\u001a\u00020\u0018H&J\u0010\u00103\u001a\u00020\u00182\u0006\u00104\u001a\u000205H'J,\u00106\u001a\u00020\u000f2\b\u00107\u001a\u0004\u0018\u00010\u00032\u0006\u00108\u001a\u0002092\b\u0010.\u001a\u0004\u0018\u00010\u00032\u0006\u0010:\u001a\u00020;H&J\u001a\u0010<\u001a\u00020\u000f2\u0006\u0010=\u001a\u00020\u00032\b\u0010.\u001a\u0004\u0018\u00010\u0003H&R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u0004\u0018\u00010\tX¦\u000e¢\u0006\f\u001a\u0004\b\b\u0010\n\"\u0004\b\u000b\u0010\fR0\u0010\r\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eX¦\u000e¢\u0006\f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\u0004\u0018\u00010\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0015\u0010\u0005\"\u0004\b\u0016\u0010\u0007¨\u0006@"}, d2 = {"Lcom/disney/id/android/SCALPController;", "", "assertedCountry", "", "getAssertedCountry", "()Ljava/lang/String;", "setAssertedCountry", "(Ljava/lang/String;)V", "isLoaded", "Lcom/disney/id/android/SCALPController$SiteConfigDownloadStatus;", "()Lcom/disney/id/android/SCALPController$SiteConfigDownloadStatus;", "setLoaded", "(Lcom/disney/id/android/SCALPController$SiteConfigDownloadStatus;)V", "onLoadedChanged", "Lkotlin/Function2;", "", "getOnLoadedChanged", "()Lkotlin/jvm/functions/Function2;", "setOnLoadedChanged", "(Lkotlin/jvm/functions/Function2;)V", LightboxActivity.UI_VERSION_EXTRA, "getUiVersion", "setUiVersion", "canAutogenerateUsername", "", "getAgeBands", "Ljava/util/HashMap;", "Lcom/disney/id/android/AgeBand;", "Lorg/json/JSONObject;", "Lkotlin/collections/HashMap;", "getBundleVersion", "getBundlerURL", "getCompliance", "getCountries", "Lorg/json/JSONArray;", "getCountryCode", "getDetectedCountry", "getLegalDisclosures", "getMarketingEntities", "getMessage", "textId", "getNewslettersForCampaignId", "campaignId", "getRegisterFields", "getSiteConfig", "hasCachedMobileConfig", "ageBand", "hasPromotionId", "promotionID", "isBiometricEnabled", "isExpiredNotificationEnabled", "isHeadlessAllowed", "eventKey", "Lcom/disney/id/android/tracker/TrackerEventKey;", "load", "conversationId", "context", "Landroid/content/Context;", "listener", "Lcom/disney/id/android/SCALPController$LoadListener;", "loadFromCache", "version", "LoadListener", "SiteConfigDownloadStatus", "OneID_release"}, k = 1, mv = {1, OTResponseCode.MULTI_PROFILE_DATA_PARSED_WITH_EXISTING_DATA, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public interface SCALPController {

    /* JADX INFO: compiled from: SCALPController.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&J\u0018\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005H&¨\u0006\u000b"}, d2 = {"Lcom/disney/id/android/SCALPController$LoadListener;", "", "configLoadComplete", "", "bundleVersion", "", "bundlerURL", "configLoadError", "transactionEventKey", "Lcom/disney/id/android/tracker/TrackerEventKey;", "error", "OneID_release"}, k = 1, mv = {1, OTResponseCode.MULTI_PROFILE_DATA_PARSED_WITH_EXISTING_DATA, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public interface LoadListener {
        void configLoadComplete(String bundleVersion, String bundlerURL);

        void configLoadError(TrackerEventKey transactionEventKey, String error);
    }

    /* JADX INFO: compiled from: SCALPController.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/id/android/SCALPController$SiteConfigDownloadStatus;", "", "(Ljava/lang/String;I)V", "Downloaded", "FailedToDownload", "OneID_release"}, k = 1, mv = {1, OTResponseCode.MULTI_PROFILE_DATA_PARSED_WITH_EXISTING_DATA, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public enum SiteConfigDownloadStatus {
        Downloaded,
        FailedToDownload;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<SiteConfigDownloadStatus> getEntries() {
            return $ENTRIES;
        }
    }

    boolean canAutogenerateUsername();

    HashMap<AgeBand, JSONObject> getAgeBands();

    String getAssertedCountry();

    String getBundleVersion();

    String getBundlerURL();

    JSONObject getCompliance();

    JSONArray getCountries();

    String getCountryCode();

    String getDetectedCountry();

    JSONArray getLegalDisclosures();

    JSONArray getMarketingEntities();

    String getMessage(String textId);

    JSONArray getNewslettersForCampaignId(String campaignId);

    Function2<SiteConfigDownloadStatus, SiteConfigDownloadStatus, Unit> getOnLoadedChanged();

    JSONObject getRegisterFields();

    JSONObject getSiteConfig();

    String getUiVersion();

    String hasCachedMobileConfig(String ageBand, String uiVersion);

    boolean hasPromotionId(String ageBand, String promotionID);

    boolean isBiometricEnabled();

    boolean isExpiredNotificationEnabled();

    @Deprecated(level = DeprecationLevel.WARNING, message = "No longer supported as of 4.10")
    boolean isHeadlessAllowed(TrackerEventKey eventKey);

    SiteConfigDownloadStatus isLoaded();

    void load(String conversationId, Context context, String ageBand, LoadListener listener);

    void loadFromCache(String version, String ageBand);

    void setAssertedCountry(String str);

    void setLoaded(SiteConfigDownloadStatus siteConfigDownloadStatus);

    void setOnLoadedChanged(Function2<? super SiteConfigDownloadStatus, ? super SiteConfigDownloadStatus, Unit> function2);

    void setUiVersion(String str);

    /* JADX INFO: compiled from: SCALPController.kt */
    @Metadata(k = 3, mv = {1, OTResponseCode.MULTI_PROFILE_DATA_PARSED_WITH_EXISTING_DATA, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final class DefaultImpls {
        public static /* synthetic */ String hasCachedMobileConfig$default(SCALPController sCALPController, String str, String str2, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: hasCachedMobileConfig");
            }
            if ((i & 2) != 0) {
                str2 = null;
            }
            return sCALPController.hasCachedMobileConfig(str, str2);
        }
    }
}
