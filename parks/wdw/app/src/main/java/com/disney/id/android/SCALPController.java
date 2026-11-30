package com.disney.id.android;

import android.content.Context;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.bridge.IdentityBridge;
import com.disney.id.android.lightbox.LightboxActivity;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.id.android.tracker.TrackerEventKey;
import java.util.HashMap;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b`\u0018\u00002\u00020\u0001:\u0002>?J\b\u0010\u0017\u001a\u00020\u0018H&J(\u0010\u0019\u001a\"\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001aj\u0010\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001c\u0018\u0001`\u001dH&J\b\u0010\u001e\u001a\u00020\u0003H&J\b\u0010\u001f\u001a\u00020\u0003H&J\n\u0010 \u001a\u0004\u0018\u00010\u001cH&J\n\u0010!\u001a\u0004\u0018\u00010\"H&J\n\u0010#\u001a\u0004\u0018\u00010\u0003H&J\n\u0010$\u001a\u0004\u0018\u00010\u0003H&J\n\u0010%\u001a\u0004\u0018\u00010\"H&J\n\u0010&\u001a\u0004\u0018\u00010\"H&J\u0010\u0010'\u001a\u00020\u00032\u0006\u0010(\u001a\u00020\u0003H&J\u0012\u0010)\u001a\u0004\u0018\u00010\"2\u0006\u0010*\u001a\u00020\u0003H&J\n\u0010+\u001a\u0004\u0018\u00010\u001cH&J\n\u0010,\u001a\u0004\u0018\u00010\u001cH&J \u0010-\u001a\u0004\u0018\u00010\u00032\b\u0010.\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0003H&J\u001a\u0010/\u001a\u00020\u00182\b\u0010.\u001a\u0004\u0018\u00010\u00032\u0006\u00100\u001a\u00020\u0003H&J\b\u00101\u001a\u00020\u0018H&J\b\u00102\u001a\u00020\u0018H&J\u0010\u00103\u001a\u00020\u00182\u0006\u00104\u001a\u000205H'J,\u00106\u001a\u00020\u000f2\b\u00107\u001a\u0004\u0018\u00010\u00032\u0006\u00108\u001a\u0002092\b\u0010.\u001a\u0004\u0018\u00010\u00032\u0006\u0010:\u001a\u00020;H&J\u001a\u0010<\u001a\u00020\u000f2\u0006\u0010=\u001a\u00020\u00032\b\u0010.\u001a\u0004\u0018\u00010\u0003H&R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u0004\u0018\u00010\tX¦\u000e¢\u0006\f\u001a\u0004\b\b\u0010\n\"\u0004\b\u000b\u0010\fR0\u0010\r\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eX¦\u000e¢\u0006\f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\u0004\u0018\u00010\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0015\u0010\u0005\"\u0004\b\u0016\u0010\u0007¨\u0006@"}, d2 = {"Lcom/disney/id/android/SCALPController;", C4Constants.LogDomain.DEFAULT, "assertedCountry", C4Constants.LogDomain.DEFAULT, "getAssertedCountry", "()Ljava/lang/String;", "setAssertedCountry", "(Ljava/lang/String;)V", "isLoaded", "Lcom/disney/id/android/SCALPController$SiteConfigDownloadStatus;", "()Lcom/disney/id/android/SCALPController$SiteConfigDownloadStatus;", "setLoaded", "(Lcom/disney/id/android/SCALPController$SiteConfigDownloadStatus;)V", "onLoadedChanged", "Lkotlin/Function2;", C4Constants.LogDomain.DEFAULT, "getOnLoadedChanged", "()Lkotlin/jvm/functions/Function2;", "setOnLoadedChanged", "(Lkotlin/jvm/functions/Function2;)V", LightboxActivity.UI_VERSION_EXTRA, "getUiVersion", "setUiVersion", "canAutogenerateUsername", C4Constants.LogDomain.DEFAULT, "getAgeBands", "Ljava/util/HashMap;", "Lcom/disney/id/android/AgeBand;", "Lorg/json/JSONObject;", "Lkotlin/collections/HashMap;", "getBundleVersion", "getBundlerURL", "getCompliance", "getCountries", "Lorg/json/JSONArray;", "getCountryCode", "getDetectedCountry", "getLegalDisclosures", "getMarketingEntities", "getMessage", "textId", "getNewslettersForCampaignId", "campaignId", "getRegisterFields", "getSiteConfig", "hasCachedMobileConfig", "ageBand", "hasPromotionId", "promotionID", "isBiometricEnabled", "isExpiredNotificationEnabled", "isHeadlessAllowed", "eventKey", "Lcom/disney/id/android/tracker/TrackerEventKey;", "load", IdentityBridge.CONVERSATION_ID, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Landroid/content/Context;", "listener", "Lcom/disney/id/android/SCALPController$LoadListener;", "loadFromCache", "version", "LoadListener", "SiteConfigDownloadStatus", "OneID_release"}, k = 1, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface SCALPController {

    @Metadata(k = 3, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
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

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&J\u0018\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005H&¨\u0006\u000b"}, d2 = {"Lcom/disney/id/android/SCALPController$LoadListener;", C4Constants.LogDomain.DEFAULT, "configLoadComplete", C4Constants.LogDomain.DEFAULT, "bundleVersion", C4Constants.LogDomain.DEFAULT, "bundlerURL", "configLoadError", "transactionEventKey", "Lcom/disney/id/android/tracker/TrackerEventKey;", "error", "OneID_release"}, k = 1, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public interface LoadListener {
        void configLoadComplete(@NotNull String bundleVersion, @NotNull String bundlerURL);

        void configLoadError(@NotNull TrackerEventKey transactionEventKey, @NotNull String error);
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/id/android/SCALPController$SiteConfigDownloadStatus;", C4Constants.LogDomain.DEFAULT, "(Ljava/lang/String;I)V", "Downloaded", "FailedToDownload", "OneID_release"}, k = 1, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public enum SiteConfigDownloadStatus {
        Downloaded,
        FailedToDownload;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<SiteConfigDownloadStatus> getEntries() {
            return $ENTRIES;
        }
    }

    boolean canAutogenerateUsername();

    @Nullable
    HashMap<AgeBand, JSONObject> getAgeBands();

    @Nullable
    String getAssertedCountry();

    @NotNull
    String getBundleVersion();

    @NotNull
    String getBundlerURL();

    @Nullable
    JSONObject getCompliance();

    @Nullable
    JSONArray getCountries();

    @Nullable
    String getCountryCode();

    @Nullable
    String getDetectedCountry();

    @Nullable
    JSONArray getLegalDisclosures();

    @Nullable
    JSONArray getMarketingEntities();

    @NotNull
    String getMessage(@NotNull String textId);

    @Nullable
    JSONArray getNewslettersForCampaignId(@NotNull String campaignId);

    @Nullable
    Function2<SiteConfigDownloadStatus, SiteConfigDownloadStatus, Unit> getOnLoadedChanged();

    @Nullable
    JSONObject getRegisterFields();

    @Nullable
    JSONObject getSiteConfig();

    @Nullable
    String getUiVersion();

    @Nullable
    String hasCachedMobileConfig(@Nullable String ageBand, @Nullable String uiVersion);

    boolean hasPromotionId(@Nullable String ageBand, @NotNull String promotionID);

    boolean isBiometricEnabled();

    boolean isExpiredNotificationEnabled();

    @Deprecated(level = DeprecationLevel.WARNING, message = "No longer supported as of 4.10")
    boolean isHeadlessAllowed(@NotNull TrackerEventKey eventKey);

    @Nullable
    SiteConfigDownloadStatus isLoaded();

    void load(@Nullable String conversationId, @NotNull Context context, @Nullable String ageBand, @NotNull LoadListener listener);

    void loadFromCache(@NotNull String version, @Nullable String ageBand);

    void setAssertedCountry(@Nullable String str);

    void setLoaded(@Nullable SiteConfigDownloadStatus siteConfigDownloadStatus);

    void setOnLoadedChanged(@Nullable Function2<? super SiteConfigDownloadStatus, ? super SiteConfigDownloadStatus, Unit> function2);

    void setUiVersion(@Nullable String str);
}
