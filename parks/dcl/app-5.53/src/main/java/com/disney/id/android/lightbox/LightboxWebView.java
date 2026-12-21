package com.disney.id.android.lightbox;

import android.content.Context;
import com.braze.Constants;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.Guest;
import com.disney.id.android.LightboxData;
import com.disney.id.android.OptionalConfigs;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.id.android.tracker.TrackerEventKey;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.json.JSONObject;

/* JADX INFO: compiled from: LightboxWebView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\b`\u0018\u00002\u00020\u0001:\u0003,-.J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J+\u0010\r\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011H&¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0004H&¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0004H&¢\u0006\u0004\b\u0017\u0010\u0016R\u001e\u0010\u001d\u001a\u0004\u0018\u00010\u00188&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001e\u0010#\u001a\u0004\u0018\u00010\u001e8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001c\u0010(\u001a\u00020\u000b8&@&X¦\u000e¢\u0006\f\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001c\u0010+\u001a\u00020\u000b8&@&X¦\u000e¢\u0006\f\u001a\u0004\b)\u0010%\"\u0004\b*\u0010'¨\u0006/"}, d2 = {"Lcom/disney/id/android/lightbox/LightboxWebView;", "", "", "version", "", "bundleVersion", "(Ljava/lang/String;)V", "Landroid/content/Context;", "appContext", "Lcom/disney/id/android/tracker/TrackerEventKey;", "conversationEventKey", "", "forceLoadBundle", "loadBundle", "(Landroid/content/Context;Lcom/disney/id/android/tracker/TrackerEventKey;Z)Z", "Lcom/disney/id/android/lightbox/LightboxWebView$LightboxPage;", "page", "Lcom/disney/id/android/tracker/OneIDTrackerEvent;", "event", "showPage", "(Lcom/disney/id/android/lightbox/LightboxWebView$LightboxPage;Lcom/disney/id/android/tracker/OneIDTrackerEvent;)V", "complete", "()V", "setStarterPage", "Lcom/disney/id/android/lightbox/LightboxWebView$WebViewHolder;", "getHolder", "()Lcom/disney/id/android/lightbox/LightboxWebView$WebViewHolder;", "setHolder", "(Lcom/disney/id/android/lightbox/LightboxWebView$WebViewHolder;)V", "holder", "Lcom/disney/id/android/lightbox/LightboxWebView$WebViewOwner;", "getOwner", "()Lcom/disney/id/android/lightbox/LightboxWebView$WebViewOwner;", "setOwner", "(Lcom/disney/id/android/lightbox/LightboxWebView$WebViewOwner;)V", "owner", "getBundleLoaded", "()Z", "setBundleLoaded", "(Z)V", "bundleLoaded", "getLightboxReady", "setLightboxReady", "lightboxReady", "LightboxPage", "WebViewHolder", "WebViewOwner", "OneID_release"}, k = 1, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface LightboxWebView {

    /* JADX INFO: compiled from: LightboxWebView.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH&J\b\u0010\f\u001a\u00020\u0003H&¨\u0006\r"}, d2 = {"Lcom/disney/id/android/lightbox/LightboxWebView$WebViewHolder;", "", "complete", "", "hideLoader", "openUrl", Constants.BRAZE_WEBVIEW_URL_EXTRA, "", "setCloseBehavior", "showBack", "", "preventBack", "showLoader", "OneID_release"}, k = 1, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public interface WebViewHolder {
        void complete();

        void hideLoader();

        void openUrl(String url);

        void setCloseBehavior(boolean showBack, boolean preventBack);

        void showLoader();
    }

    /* JADX INFO: compiled from: LightboxWebView.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0003H&¨\u0006\u0007"}, d2 = {"Lcom/disney/id/android/lightbox/LightboxWebView$WebViewOwner;", "", "lightboxComplete", "", "lightboxData", "Lcom/disney/id/android/LightboxData;", "logout", "OneID_release"}, k = 1, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public interface WebViewOwner {
        void lightboxComplete(LightboxData lightboxData);

        void logout();
    }

    void bundleVersion(String version);

    void complete();

    boolean getBundleLoaded();

    WebViewHolder getHolder();

    boolean getLightboxReady();

    WebViewOwner getOwner();

    boolean loadBundle(Context appContext, TrackerEventKey conversationEventKey, boolean forceLoadBundle);

    void setHolder(WebViewHolder webViewHolder);

    void setLightboxReady(boolean z);

    void setOwner(WebViewOwner webViewOwner);

    void setStarterPage();

    void showPage(LightboxPage page, OneIDTrackerEvent event);

    /* JADX INFO: compiled from: LightboxWebView.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0013\u001a\u00020\u0014R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001e¨\u0006\u001f"}, d2 = {"Lcom/disney/id/android/lightbox/LightboxWebView$LightboxPage;", "", "pageName", "", "(Ljava/lang/String;ILjava/lang/String;)V", "inputData", "Lorg/json/JSONObject;", "getInputData", "()Lorg/json/JSONObject;", "setInputData", "(Lorg/json/JSONObject;)V", "optionalConfigs", "Lcom/disney/id/android/OptionalConfigs;", "getOptionalConfigs", "()Lcom/disney/id/android/OptionalConfigs;", "setOptionalConfigs", "(Lcom/disney/id/android/OptionalConfigs;)V", "getPageName", "()Ljava/lang/String;", "shouldTrackTimeout", "", "EMAIL_VERIFICATION", "EXPIRED_SESSION", "IDENTITYFLOW", "LOGIN", "NEWSLETTERS", "PPU", "READY", "REAUTH", "REGISTER", "UPDATE_PROFILE", "OneID_release"}, k = 1, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public enum LightboxPage {
        EMAIL_VERIFICATION("emailVerification"),
        EXPIRED_SESSION("expiredSession"),
        IDENTITYFLOW("identityFlow"),
        LOGIN("login"),
        NEWSLETTERS("newsletters"),
        PPU("ppu"),
        READY("ready"),
        REAUTH("reauth"),
        REGISTER("registration"),
        UPDATE_PROFILE(Guest.PROFILE);

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private JSONObject inputData;
        private OptionalConfigs optionalConfigs;
        private final String pageName;

        LightboxPage(String str) {
            this.pageName = str;
        }

        public final String getPageName() {
            return this.pageName;
        }

        public final OptionalConfigs getOptionalConfigs() {
            return this.optionalConfigs;
        }

        public final void setOptionalConfigs(OptionalConfigs optionalConfigs) {
            this.optionalConfigs = optionalConfigs;
        }

        public final JSONObject getInputData() {
            return this.inputData;
        }

        public final void setInputData(JSONObject jSONObject) {
            this.inputData = jSONObject;
        }

        public final boolean shouldTrackTimeout() {
            return this != READY;
        }
    }

    /* JADX INFO: compiled from: LightboxWebView.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class DefaultImpls {
        public static /* synthetic */ boolean loadBundle$default(LightboxWebView lightboxWebView, Context context, TrackerEventKey trackerEventKey, boolean z, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: loadBundle");
            }
            if ((i & 4) != 0) {
                z = false;
            }
            return lightboxWebView.loadBundle(context, trackerEventKey, z);
        }

        public static /* synthetic */ void showPage$default(LightboxWebView lightboxWebView, LightboxPage lightboxPage, OneIDTrackerEvent oneIDTrackerEvent, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showPage");
            }
            if ((i & 2) != 0) {
                oneIDTrackerEvent = null;
            }
            lightboxWebView.showPage(lightboxPage, oneIDTrackerEvent);
        }
    }
}
