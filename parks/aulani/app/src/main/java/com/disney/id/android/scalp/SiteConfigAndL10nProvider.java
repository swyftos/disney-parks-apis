package com.disney.id.android.scalp;

import android.content.Context;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.analytics.internal.AnalyticsConstants;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.adobe.marketing.mobile.internal.configuration.ConfigurationDownloader;
import com.disney.id.android.OneIDSCALPController;
import com.disney.id.android.SWID;
import com.disney.id.android.dagger.OneIDDagger;
import com.disney.id.android.lightbox.LightboxActivity;
import com.disney.id.android.logging.Logger;
import com.disney.id.android.services.BundlerService;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.id.android.tracker.Tracker;
import com.disney.id.android.tracker.TrackerEventKey;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import com.pichillilorenzo.flutter_inappwebview_android.credential_database.URLProtectionSpaceContract;
import java.io.IOException;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.ResponseBody;
import org.json.JSONObject;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* JADX INFO: compiled from: SiteConfigAndL10nProvider.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 52\u00020\u0001:\u000256BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003¢\u0006\u0002\u0010\fJ#\u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010.2\n\b\u0002\u0010/\u001a\u0004\u0018\u000100H\u0000¢\u0006\u0002\b1J0\u00102\u001a\u00020\u00032\b\u00103\u001a\u0004\u0018\u00010\u00032\b\u00104\u001a\u0004\u0018\u00010\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u0003H\u0007R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\r\u001a\u00020\u000e8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0015\u001a\u00020\u00168\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\u000b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001e\u0010\u001f\u001a\u00020 8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001e\u0010%\u001a\u00020&8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u0010\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00067"}, d2 = {"Lcom/disney/id/android/scalp/SiteConfigAndL10nProvider;", "", "clientId", "", AssuranceConstants.DataStoreKeys.ENVIRONMENT, "languageCode", "ageBand", "countryCode", LightboxActivity.UI_VERSION_EXTRA, "context", "Landroid/content/Context;", URLProtectionSpaceContract.FeedEntry.COLUMN_NAME_PROTOCOL, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;Ljava/lang/String;)V", "bundlerService", "Lcom/disney/id/android/services/BundlerService;", "getBundlerService$OneID_release", "()Lcom/disney/id/android/services/BundlerService;", "setBundlerService$OneID_release", "(Lcom/disney/id/android/services/BundlerService;)V", "getContext", "()Landroid/content/Context;", "logger", "Lcom/disney/id/android/logging/Logger;", "getLogger$OneID_release", "()Lcom/disney/id/android/logging/Logger;", "setLogger$OneID_release", "(Lcom/disney/id/android/logging/Logger;)V", "getProtocol", "()Ljava/lang/String;", "setProtocol", "(Ljava/lang/String;)V", "swid", "Lcom/disney/id/android/SWID;", "getSwid$OneID_release", "()Lcom/disney/id/android/SWID;", "setSwid$OneID_release", "(Lcom/disney/id/android/SWID;)V", "tracker", "Lcom/disney/id/android/tracker/Tracker;", "getTracker$OneID_release", "()Lcom/disney/id/android/tracker/Tracker;", "setTracker$OneID_release", "(Lcom/disney/id/android/tracker/Tracker;)V", "getConfig", "", "listener", "Lcom/disney/id/android/scalp/SiteConfigAndL10nProvider$Listener;", "transactionEventKey", "Lcom/disney/id/android/tracker/TrackerEventKey;", "getConfig$OneID_release", "getSiteConfigURL", "loadLangPref", "loadAgeBand", "Companion", "Listener", "OneID_release"}, k = 1, mv = {1, OTResponseCode.MULTI_PROFILE_DATA_PARSED_WITH_EXISTING_DATA, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class SiteConfigAndL10nProvider {
    private static final String TAG = "SiteConfigAndL10nProvider";
    private final String ageBand;

    @Inject
    public BundlerService bundlerService;
    private final String clientId;
    private final Context context;
    private final String countryCode;
    private final String environment;
    private final String languageCode;

    @Inject
    public Logger logger;
    private String protocol;

    @Inject
    public SWID swid;

    @Inject
    public Tracker tracker;
    private final String uiVersion;

    /* JADX INFO: compiled from: SiteConfigAndL10nProvider.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&¨\u0006\t"}, d2 = {"Lcom/disney/id/android/scalp/SiteConfigAndL10nProvider$Listener;", "", "onConfigLoadFailure", "", "error", "", "onConfigLoadSuccess", ConfigurationDownloader.CONFIG_CACHE_NAME, "Lorg/json/JSONObject;", "OneID_release"}, k = 1, mv = {1, OTResponseCode.MULTI_PROFILE_DATA_PARSED_WITH_EXISTING_DATA, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public interface Listener {
        void onConfigLoadFailure(String error);

        void onConfigLoadSuccess(JSONObject config);
    }

    public SiteConfigAndL10nProvider(String str, String str2, String str3, String str4, String str5, String str6, Context context, String str7) {
        Intrinsics.checkNotNullParameter(str, "clientId");
        Intrinsics.checkNotNullParameter(str2, AssuranceConstants.DataStoreKeys.ENVIRONMENT);
        Intrinsics.checkNotNullParameter(str3, "languageCode");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str7, URLProtectionSpaceContract.FeedEntry.COLUMN_NAME_PROTOCOL);
        this.clientId = str;
        this.environment = str2;
        this.languageCode = str3;
        this.ageBand = str4;
        this.countryCode = str5;
        this.uiVersion = str6;
        this.context = context;
        this.protocol = str7;
        OneIDDagger.getComponent().inject(this);
    }

    public final Context getContext() {
        return this.context;
    }

    public /* synthetic */ SiteConfigAndL10nProvider(String str, String str2, String str3, String str4, String str5, String str6, Context context, String str7, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, str6, context, (i & 128) != 0 ? "https://" : str7);
    }

    public final String getProtocol() {
        return this.protocol;
    }

    public final void setProtocol(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.protocol = str;
    }

    public final BundlerService getBundlerService$OneID_release() {
        BundlerService bundlerService = this.bundlerService;
        if (bundlerService != null) {
            return bundlerService;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bundlerService");
        return null;
    }

    public final void setBundlerService$OneID_release(BundlerService bundlerService) {
        Intrinsics.checkNotNullParameter(bundlerService, "<set-?>");
        this.bundlerService = bundlerService;
    }

    public final Tracker getTracker$OneID_release() {
        Tracker tracker = this.tracker;
        if (tracker != null) {
            return tracker;
        }
        Intrinsics.throwUninitializedPropertyAccessException("tracker");
        return null;
    }

    public final void setTracker$OneID_release(Tracker tracker) {
        Intrinsics.checkNotNullParameter(tracker, "<set-?>");
        this.tracker = tracker;
    }

    public final SWID getSwid$OneID_release() {
        SWID swid = this.swid;
        if (swid != null) {
            return swid;
        }
        Intrinsics.throwUninitializedPropertyAccessException("swid");
        return null;
    }

    public final void setSwid$OneID_release(SWID swid) {
        Intrinsics.checkNotNullParameter(swid, "<set-?>");
        this.swid = swid;
    }

    public final Logger getLogger$OneID_release() {
        Logger logger = this.logger;
        if (logger != null) {
            return logger;
        }
        Intrinsics.throwUninitializedPropertyAccessException("logger");
        return null;
    }

    public final void setLogger$OneID_release(Logger logger) {
        Intrinsics.checkNotNullParameter(logger, "<set-?>");
        this.logger = logger;
    }

    public static /* synthetic */ void getConfig$OneID_release$default(SiteConfigAndL10nProvider siteConfigAndL10nProvider, Listener listener, TrackerEventKey trackerEventKey, int i, Object obj) {
        if ((i & 2) != 0) {
            trackerEventKey = null;
        }
        siteConfigAndL10nProvider.getConfig$OneID_release(listener, trackerEventKey);
    }

    public final void getConfig$OneID_release(final Listener listener, final TrackerEventKey transactionEventKey) {
        String siteConfigURL = getSiteConfigURL(this.languageCode, this.ageBand, this.countryCode, this.uiVersion);
        OneIDTrackerEvent event = getTracker$OneID_release().getEvent(transactionEventKey);
        getBundlerService$OneID_release().getSiteConfig(siteConfigURL, event != null ? event.getTransactionId$OneID_release() : null).enqueue(new Callback<ResponseBody>() { // from class: com.disney.id.android.scalp.SiteConfigAndL10nProvider$getConfig$1
            public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                OneIDTrackerEvent event2;
                OneIDTrackerEvent event3;
                Intrinsics.checkNotNullParameter(call, "call");
                Intrinsics.checkNotNullParameter(response, "response");
                TrackerEventKey trackerEventKey = transactionEventKey;
                if (trackerEventKey != null && (event3 = this.getTracker$OneID_release().getEvent(trackerEventKey)) != null) {
                    OneIDTrackerEvent.appendCodes$OneID_release$default(event3, null, null, "httpstatus(" + response.code() + ")", 3, null);
                }
                ResponseBody responseBody = (ResponseBody) response.body();
                if (responseBody != null) {
                    SiteConfigAndL10nProvider.Listener listener2 = listener;
                    if (listener2 != null) {
                        listener2.onConfigLoadSuccess(new JSONObject(responseBody.string()));
                        return;
                    }
                    return;
                }
                if (transactionEventKey != null && (event2 = this.getTracker$OneID_release().getEvent(transactionEventKey)) != null) {
                    event2.appendCodes$OneID_release(null, null, "Site Config Returning Null");
                }
                SiteConfigAndL10nProvider.Listener listener3 = listener;
                if (listener3 != null) {
                    listener3.onConfigLoadFailure("Site Config Returning Null");
                }
            }

            public void onFailure(Call<ResponseBody> call, Throwable t) {
                OneIDTrackerEvent event2;
                Intrinsics.checkNotNullParameter(call, "call");
                Intrinsics.checkNotNullParameter(t, AnalyticsConstants.ANALYTICS_REQUEST_FORMATTED_TIMESTAMP_KEY);
                if (transactionEventKey != null && (event2 = this.getTracker$OneID_release().getEvent(transactionEventKey)) != null) {
                    event2.appendCodes$OneID_release(null, null, "throwable(" + t.getMessage() + ")");
                }
                Logger logger$OneID_release = this.getLogger$OneID_release();
                String str = SiteConfigAndL10nProvider.TAG;
                Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$cp(...)");
                Logger.DefaultImpls.e$default(logger$OneID_release, str, "This is throwable message: " + t.getLocalizedMessage(), null, 4, null);
                if (t instanceof IOException) {
                    Logger logger$OneID_release2 = this.getLogger$OneID_release();
                    String str2 = SiteConfigAndL10nProvider.TAG;
                    Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$cp(...)");
                    Logger.DefaultImpls.e$default(logger$OneID_release2, str2, "A connection error occurred", null, 4, null);
                } else {
                    Logger logger$OneID_release3 = this.getLogger$OneID_release();
                    String str3 = SiteConfigAndL10nProvider.TAG;
                    Intrinsics.checkNotNullExpressionValue(str3, "access$getTAG$cp(...)");
                    Logger.DefaultImpls.e$default(logger$OneID_release3, str3, "Call Failed", null, 4, null);
                }
                SiteConfigAndL10nProvider.Listener listener2 = listener;
                if (listener2 != null) {
                    String localizedMessage = t.getLocalizedMessage();
                    listener2.onConfigLoadFailure(String.valueOf(localizedMessage == null ? t : localizedMessage));
                }
            }
        });
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:22:0x0063  */
    /* JADX WARN: Code duplicated, block: B:23:0x006a  */
    public final String getSiteConfigURL(String loadLangPref, String loadAgeBand, String countryCode, String uiVersion) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.protocol);
        String lowerCase = this.environment.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        switch (lowerCase) {
            case "qa":
            case "dev":
                sb.append("uiv4-qa");
                break;
            case "stg":
                sb.append("stg.cdn");
                break;
            case "val":
                sb.append("uiv4-val");
                break;
            case "edna":
                sb.append("edna.cdn");
                break;
            default:
                sb.append("cdn");
                break;
        }
        sb.append(".registerdisney.go.com/v4/config/mobile/");
        sb.append(this.clientId);
        sb.append('-');
        if (StringsKt.equals(this.environment, "stg", true)) {
            sb.append("STAGE");
        } else if (StringsKt.equals(this.environment, "edna", true)) {
            sb.append("QA");
        } else {
            String str = this.environment;
            Locale locale = Locale.ROOT;
            Intrinsics.checkNotNullExpressionValue(locale, "ROOT");
            String upperCase = str.toUpperCase(locale);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            sb.append(upperCase);
        }
        sb.append('/');
        sb.append(loadLangPref);
        HashMap map = new HashMap();
        if (loadAgeBand != null) {
            map.put("ageBand", loadAgeBand);
        }
        if (countryCode != null) {
            map.put("countryCode", countryCode);
        }
        if (uiVersion != null && !Intrinsics.areEqual(uiVersion, "default")) {
            map.put(LightboxActivity.UI_VERSION_EXTRA, uiVersion);
        }
        map.put("version", OneIDSCALPController.USE_VERSION_4);
        if (!map.isEmpty()) {
            sb.append('?');
            for (Map.Entry entry : map.entrySet()) {
                String str2 = (String) entry.getKey();
                sb.append(str2).append('=').append((String) entry.getValue()).append('&');
            }
            sb.deleteCharAt(sb.length() - 1);
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
