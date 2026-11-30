package com.disney.id.android.scalp;

import android.content.Context;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.adobe.marketing.mobile.internal.configuration.ConfigurationDownloader;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.SWID;
import com.disney.id.android.dagger.OneIDDagger;
import com.disney.id.android.logging.Logger;
import com.disney.id.android.services.BundlerService;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.id.android.tracker.Tracker;
import com.disney.id.android.tracker.TrackerEventKey;
import com.go.disney.disneycruise.athome.vendomatic.ConfigValueConstants;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.twilio.voice.EventKeys;
import java.io.IOException;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlin.text.Typography;
import okhttp3.ResponseBody;
import org.json.JSONObject;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* JADX INFO: compiled from: SiteConfigAndL10nProvider.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 >2\u00020\u0001:\u0002>?BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0002¢\u0006\u0004\b\f\u0010\rJ%\u0010\u0015\u001a\u00020\u00122\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0000¢\u0006\u0004\b\u0013\u0010\u0014J7\u0010\u0018\u001a\u00020\u00022\b\u0010\u0016\u001a\u0004\u0018\u00010\u00022\b\u0010\u0017\u001a\u0004\u0018\u00010\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0007¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001aR\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u001aR\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001aR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001aR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001aR\u0016\u0010\b\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001aR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\"\u0010\u000b\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u001a\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010#\u001a\u00020\"8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\"\u0010*\u001a\u00020)8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\"\u00101\u001a\u0002008\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\"\u00108\u001a\u0002078\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=¨\u0006@"}, d2 = {"Lcom/disney/id/android/scalp/SiteConfigAndL10nProvider;", "", "", "clientId", AssuranceConstants.DataStoreKeys.ENVIRONMENT, ConfigValueConstants.LANGUAGE_CODE, "ageBand", "countryCode", "uiVersion", "Landroid/content/Context;", "context", EventKeys.PROTOCOL, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;Ljava/lang/String;)V", "Lcom/disney/id/android/scalp/SiteConfigAndL10nProvider$Listener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/disney/id/android/tracker/TrackerEventKey;", "transactionEventKey", "", "getConfig$OneID_release", "(Lcom/disney/id/android/scalp/SiteConfigAndL10nProvider$Listener;Lcom/disney/id/android/tracker/TrackerEventKey;)V", "getConfig", "loadLangPref", "loadAgeBand", "getSiteConfigURL", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Ljava/lang/String;", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "getProtocol", "()Ljava/lang/String;", "setProtocol", "(Ljava/lang/String;)V", "Lcom/disney/id/android/services/BundlerService;", "bundlerService", "Lcom/disney/id/android/services/BundlerService;", "getBundlerService$OneID_release", "()Lcom/disney/id/android/services/BundlerService;", "setBundlerService$OneID_release", "(Lcom/disney/id/android/services/BundlerService;)V", "Lcom/disney/id/android/tracker/Tracker;", "tracker", "Lcom/disney/id/android/tracker/Tracker;", "getTracker$OneID_release", "()Lcom/disney/id/android/tracker/Tracker;", "setTracker$OneID_release", "(Lcom/disney/id/android/tracker/Tracker;)V", "Lcom/disney/id/android/SWID;", "swid", "Lcom/disney/id/android/SWID;", "getSwid$OneID_release", "()Lcom/disney/id/android/SWID;", "setSwid$OneID_release", "(Lcom/disney/id/android/SWID;)V", "Lcom/disney/id/android/logging/Logger;", "logger", "Lcom/disney/id/android/logging/Logger;", "getLogger$OneID_release", "()Lcom/disney/id/android/logging/Logger;", "setLogger$OneID_release", "(Lcom/disney/id/android/logging/Logger;)V", "Companion", C4Constants.LogDomain.LISTENER, "OneID_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSiteConfigAndL10nProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SiteConfigAndL10nProvider.kt\ncom/disney/id/android/scalp/SiteConfigAndL10nProvider\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,182:1\n1#2:183\n*E\n"})
public final class SiteConfigAndL10nProvider {
    private static final String TAG = SiteConfigAndL10nProvider.class.getSimpleName();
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
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&¨\u0006\t"}, d2 = {"Lcom/disney/id/android/scalp/SiteConfigAndL10nProvider$Listener;", "", "onConfigLoadFailure", "", "error", "", "onConfigLoadSuccess", ConfigurationDownloader.CONFIG_CACHE_NAME, "Lorg/json/JSONObject;", "OneID_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface Listener {
        void onConfigLoadFailure(String error);

        void onConfigLoadSuccess(JSONObject config);
    }

    public SiteConfigAndL10nProvider(String clientId, String environment, String languageCode, String str, String str2, String str3, Context context, String protocol) {
        Intrinsics.checkNotNullParameter(clientId, "clientId");
        Intrinsics.checkNotNullParameter(environment, "environment");
        Intrinsics.checkNotNullParameter(languageCode, "languageCode");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(protocol, "protocol");
        this.clientId = clientId;
        this.environment = environment;
        this.languageCode = languageCode;
        this.ageBand = str;
        this.countryCode = str2;
        this.uiVersion = str3;
        this.context = context;
        this.protocol = protocol;
        OneIDDagger.getComponent().inject(this);
    }

    public /* synthetic */ SiteConfigAndL10nProvider(String str, String str2, String str3, String str4, String str5, String str6, Context context, String str7, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, str6, context, (i & 128) != 0 ? "https://" : str7);
    }

    public final BundlerService getBundlerService$OneID_release() {
        BundlerService bundlerService = this.bundlerService;
        if (bundlerService != null) {
            return bundlerService;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bundlerService");
        return null;
    }

    public final Tracker getTracker$OneID_release() {
        Tracker tracker = this.tracker;
        if (tracker != null) {
            return tracker;
        }
        Intrinsics.throwUninitializedPropertyAccessException("tracker");
        return null;
    }

    public final Logger getLogger$OneID_release() {
        Logger logger = this.logger;
        if (logger != null) {
            return logger;
        }
        Intrinsics.throwUninitializedPropertyAccessException("logger");
        return null;
    }

    public final void getConfig$OneID_release(final Listener listener, final TrackerEventKey transactionEventKey) {
        String siteConfigURL = getSiteConfigURL(this.languageCode, this.ageBand, this.countryCode, this.uiVersion);
        OneIDTrackerEvent event = getTracker$OneID_release().getEvent(transactionEventKey);
        getBundlerService$OneID_release().getSiteConfig(siteConfigURL, event != null ? event.getTransactionId$OneID_release() : null).enqueue(new Callback<ResponseBody>() { // from class: com.disney.id.android.scalp.SiteConfigAndL10nProvider$getConfig$1
            @Override // retrofit2.Callback
            public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                OneIDTrackerEvent event2;
                OneIDTrackerEvent event3;
                Intrinsics.checkNotNullParameter(call, "call");
                Intrinsics.checkNotNullParameter(response, "response");
                TrackerEventKey trackerEventKey = transactionEventKey;
                if (trackerEventKey != null && (event3 = this.getTracker$OneID_release().getEvent(trackerEventKey)) != null) {
                    OneIDTrackerEvent.appendCodes$OneID_release$default(event3, null, null, "httpstatus(" + response.code() + ")", 3, null);
                }
                ResponseBody responseBodyBody = response.body();
                if (responseBodyBody != null) {
                    SiteConfigAndL10nProvider.Listener listener2 = listener;
                    if (listener2 != null) {
                        listener2.onConfigLoadSuccess(new JSONObject(responseBodyBody.string()));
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

            @Override // retrofit2.Callback
            public void onFailure(Call<ResponseBody> call, Throwable t) {
                OneIDTrackerEvent event2;
                Intrinsics.checkNotNullParameter(call, "call");
                Intrinsics.checkNotNullParameter(t, "t");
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
                    if (localizedMessage != null) {
                        t = localizedMessage;
                    }
                    listener2.onConfigLoadFailure(String.valueOf(t));
                }
            }
        });
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:21:0x0062  */
    /* JADX WARN: Code duplicated, block: B:22:0x0068  */
    public final String getSiteConfigURL(String loadLangPref, String loadAgeBand, String countryCode, String uiVersion) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.protocol);
        String str = this.environment;
        Locale ROOT = Locale.ROOT;
        String lowerCase = str.toLowerCase(ROOT);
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
            String str2 = this.environment;
            Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
            String upperCase = str2.toUpperCase(ROOT);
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
            map.put("uiVersion", uiVersion);
        }
        map.put("version", "v4");
        if (!map.isEmpty()) {
            sb.append('?');
            for (Map.Entry entry : map.entrySet()) {
                String str3 = (String) entry.getKey();
                String str4 = (String) entry.getValue();
                sb.append(str3);
                sb.append('=');
                sb.append(str4);
                sb.append(Typography.amp);
            }
            sb.deleteCharAt(sb.length() - 1);
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
