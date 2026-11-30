package com.adobe.marketing.mobile;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.assaabloy.mobilekeys.api.EndpointInfo;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
class LegacyMessageFullScreen extends LegacyMessage {
    protected static final String JSON_CONFIG_HTML = "html";
    protected static final String MESSAGE_SCHEME = "adbinapp";
    protected static final String MESSAGE_SCHEME_PATH_CANCEL = "cancel";
    protected static final String MESSAGE_SCHEME_PATH_CONFIRM = "confirm";
    protected String html;
    protected Activity messageFullScreenActivity;
    protected String replacedHtml;
    protected ViewGroup rootViewGroup;
    protected boolean shouldSendAnalyticsHitsOnInteractions = true;
    protected WebView webView;

    LegacyMessageFullScreen() {
    }

    @Override // com.adobe.marketing.mobile.LegacyMessage
    protected boolean initWithPayloadObject(JSONObject jSONObject) {
        if (jSONObject == null || jSONObject.length() <= 0 || !super.initWithPayloadObject(jSONObject)) {
            return false;
        }
        try {
            JSONObject jSONObject2 = jSONObject.getJSONObject(AssuranceConstants.AssuranceEventKeys.PAYLOAD);
            if (jSONObject2.length() <= 0) {
                LegacyStaticMethods.logDebugFormat("Messages - Unable to create fullscreen message \"%s\", payload is empty", this.messageId);
                return false;
            }
            try {
                String string = jSONObject2.getString(JSON_CONFIG_HTML);
                this.html = string;
                if (string.length() <= 0) {
                    LegacyStaticMethods.logDebugFormat("Messages - Unable to create fullscreen message \"%s\", html is empty", this.messageId);
                    return false;
                }
                try {
                    JSONArray jSONArray = jSONObject2.getJSONArray("assets");
                    if (jSONArray == null || jSONArray.length() <= 0) {
                        return true;
                    }
                    this.assets = new ArrayList<>();
                    int length = jSONArray.length();
                    for (int i = 0; i < length; i++) {
                        JSONArray jSONArray2 = jSONArray.getJSONArray(i);
                        if (jSONArray2 != null && jSONArray2.length() > 0) {
                            ArrayList<String> arrayList = new ArrayList<>();
                            int length2 = jSONArray2.length();
                            for (int i2 = 0; i2 < length2; i2++) {
                                arrayList.add(jSONArray2.getString(i2));
                            }
                            this.assets.add(arrayList);
                        }
                    }
                    return true;
                } catch (JSONException unused) {
                    LegacyStaticMethods.logDebugFormat("Messages - No assets found for fullscreen message \"%s\"", this.messageId);
                    return true;
                }
            } catch (JSONException unused2) {
                LegacyStaticMethods.logDebugFormat("Messages - Unable to create fullscreen message \"%s\", html is required", this.messageId);
                return false;
            }
        } catch (JSONException unused3) {
            LegacyStaticMethods.logDebugFormat("Messages - Unable to create fullscreen message \"%s\", payload is required", this.messageId);
            return false;
        }
    }

    protected void showInRootViewGroup() {
        int currentOrientation = LegacyStaticMethods.getCurrentOrientation();
        if (this.isVisible && this.orientationWhenShown == currentOrientation) {
            return;
        }
        this.orientationWhenShown = currentOrientation;
        new Handler(Looper.getMainLooper()).post(getNewMessageFullScreenRunner(this));
    }

    protected void setShouldSendAnalyticsHitsOnInteractions(boolean z) {
        this.shouldSendAnalyticsHitsOnInteractions = z;
    }

    @Override // com.adobe.marketing.mobile.LegacyMessage
    protected void show() {
        String string;
        try {
            Activity currentActivity = LegacyStaticMethods.getCurrentActivity();
            super.show();
            if (this.shouldSendAnalyticsHitsOnInteractions) {
                messageTriggered();
            }
            LegacyMessages.setCurrentMessageFullscreen(this);
            HashMap map = new HashMap();
            if (this.assets != null && this.assets.size() > 0) {
                for (ArrayList<String> arrayList : this.assets) {
                    int size = arrayList.size();
                    if (size > 0) {
                        String str = arrayList.get(0);
                        Iterator<String> it = arrayList.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                string = null;
                                break;
                            }
                            File fileForCachedURL = LegacyRemoteDownload.getFileForCachedURL(it.next(), "messageImages");
                            if (fileForCachedURL != null) {
                                string = fileForCachedURL.toURI().toString();
                                break;
                            }
                        }
                        if (string == null) {
                            String str2 = arrayList.get(size - 1);
                            if (!LegacyRemoteDownload.stringIsUrl(str2)) {
                                string = str2;
                            }
                        }
                        if (string != null) {
                            map.put(str, string);
                        }
                    }
                }
            }
            this.replacedHtml = LegacyStaticMethods.expandTokens(this.html, map);
            try {
                Intent intent = new Intent(currentActivity.getApplicationContext(), (Class<?>) MessageFullScreenActivity.class);
                intent.addFlags(ArrayPool.STANDARD_BUFFER_SIZE_BYTES);
                currentActivity.startActivity(intent);
                currentActivity.overridePendingTransition(0, 0);
            } catch (ActivityNotFoundException e) {
                LegacyStaticMethods.logWarningFormat("Messages - Must declare MessageFullScreenActivity in AndroidManifest.xml in order to show full screen messages (%s)", e.getMessage());
            }
        } catch (LegacyStaticMethods.NullActivityException e2) {
            LegacyStaticMethods.logErrorFormat(e2.getMessage(), new Object[0]);
        }
    }

    protected MessageFullScreenWebViewClient getMessageFullScreenWebViewClient() {
        return new MessageFullScreenWebViewClient(this);
    }

    protected MessageFullScreenRunner getNewMessageFullScreenRunner(LegacyMessageFullScreen legacyMessageFullScreen) {
        return new MessageFullScreenRunner(legacyMessageFullScreen);
    }

    protected static class MessageFullScreenRunner implements Runnable {
        private LegacyMessageFullScreen message;

        protected MessageFullScreenRunner(LegacyMessageFullScreen legacyMessageFullScreen) {
            this.message = legacyMessageFullScreen;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.message.webView = createWebView();
                this.message.webView.loadDataWithBaseURL("file:///android_asset/", this.message.replacedHtml, "text/html", Key.STRING_CHARSET_NAME, null);
                if (this.message.rootViewGroup == null) {
                    LegacyStaticMethods.logErrorFormat("Messages - unable to get root view group from os", new Object[0]);
                    LegacyMessageFullScreen.killMessageActivity(this.message);
                    return;
                }
                int measuredWidth = this.message.rootViewGroup.getMeasuredWidth();
                int measuredHeight = this.message.rootViewGroup.getMeasuredHeight();
                if (measuredWidth != 0 && measuredHeight != 0) {
                    if (this.message.isVisible) {
                        this.message.rootViewGroup.addView(this.message.webView, measuredWidth, measuredHeight);
                    } else {
                        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, measuredHeight, 0.0f);
                        translateAnimation.setDuration(300L);
                        this.message.webView.setAnimation(translateAnimation);
                        this.message.rootViewGroup.addView(this.message.webView, measuredWidth, measuredHeight);
                    }
                    this.message.isVisible = true;
                    return;
                }
                LegacyStaticMethods.logErrorFormat("Messages - root view hasn't been measured, cannot show message", new Object[0]);
                LegacyMessageFullScreen.killMessageActivity(this.message);
            } catch (Exception e) {
                LegacyStaticMethods.logDebugFormat("Messages - Failed to show full screen message (%s)", e.getMessage());
            }
        }

        protected WebView createWebView() {
            WebView webView = new WebView(this.message.messageFullScreenActivity);
            webView.setVerticalScrollBarEnabled(false);
            webView.setHorizontalScrollBarEnabled(false);
            webView.setBackgroundColor(0);
            webView.setWebViewClient(this.message.getMessageFullScreenWebViewClient());
            WebSettings settings = webView.getSettings();
            settings.setJavaScriptEnabled(true);
            settings.setAllowFileAccess(true);
            settings.setDefaultTextEncodingName(Key.STRING_CHARSET_NAME);
            return webView;
        }
    }

    protected static class MessageFullScreenWebViewClient extends WebViewClient {
        protected LegacyMessageFullScreen message;

        protected MessageFullScreenWebViewClient(LegacyMessageFullScreen legacyMessageFullScreen) {
            this.message = legacyMessageFullScreen;
        }

        protected void dismissMessage(WebView webView) {
            if (this.message.rootViewGroup == null) {
                LegacyStaticMethods.logErrorFormat("Messages - unable to get root view group from os", new Object[0]);
                return;
            }
            TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, 0.0f, this.message.rootViewGroup.getMeasuredHeight());
            translateAnimation.setDuration(300L);
            translateAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.adobe.marketing.mobile.LegacyMessageFullScreen.MessageFullScreenWebViewClient.1
                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationRepeat(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationStart(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationEnd(Animation animation) {
                    LegacyMessageFullScreen.killMessageActivity(MessageFullScreenWebViewClient.this.message);
                }
            });
            webView.setAnimation(translateAnimation);
            this.message.rootViewGroup.removeView(webView);
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            if (!str.startsWith(LegacyMessageFullScreen.MESSAGE_SCHEME)) {
                return true;
            }
            if (str.contains(LegacyMessageFullScreen.MESSAGE_SCHEME_PATH_CANCEL)) {
                if (this.message.shouldSendAnalyticsHitsOnInteractions) {
                    this.message.viewed();
                }
                dismissMessage(webView);
            } else if (str.contains(LegacyMessageFullScreen.MESSAGE_SCHEME_PATH_CONFIRM)) {
                if (this.message.shouldSendAnalyticsHitsOnInteractions) {
                    this.message.clickedThrough();
                }
                dismissMessage(webView);
                int iIndexOf = str.indexOf("url=");
                if (iIndexOf < 0) {
                    return true;
                }
                String strSubstring = str.substring(iIndexOf + 4);
                LegacyMessageFullScreen legacyMessageFullScreen = this.message;
                HashMap<String, String> mapBuildExpansionsForTokens = legacyMessageFullScreen.buildExpansionsForTokens(legacyMessageFullScreen.findTokensForExpansion(strSubstring), true);
                mapBuildExpansionsForTokens.put("{userId}", EndpointInfo.UNPERSONALIZED_ENDPOINT_ID);
                mapBuildExpansionsForTokens.put("{trackingId}", EndpointInfo.UNPERSONALIZED_ENDPOINT_ID);
                mapBuildExpansionsForTokens.put("{messageId}", this.message.messageId);
                mapBuildExpansionsForTokens.put("{lifetimeValue}", MobileServicesState.getSharedInstance().getLifetimeValue());
                if (LegacyMobileConfig.getInstance().getPrivacyStatus() == MobilePrivacyStatus.OPT_IN) {
                    mapBuildExpansionsForTokens.put("{userId}", MobileServicesState.getSharedInstance().getVisitorID() == null ? "" : MobileServicesState.getSharedInstance().getVisitorID());
                    mapBuildExpansionsForTokens.put("{trackingId}", MobileServicesState.getSharedInstance().getTrackingIdentifier() != null ? MobileServicesState.getSharedInstance().getTrackingIdentifier() : "");
                }
                String strExpandTokens = LegacyStaticMethods.expandTokens(strSubstring, mapBuildExpansionsForTokens);
                if (strExpandTokens != null && !strExpandTokens.isEmpty()) {
                    try {
                        Intent intent = new Intent("android.intent.action.VIEW");
                        intent.setData(Uri.parse(strExpandTokens));
                        this.message.messageFullScreenActivity.startActivity(intent);
                    } catch (Exception e) {
                        LegacyStaticMethods.logDebugFormat("Messages - unable to launch intent from full screen message (%s)", e.getMessage());
                    }
                }
            }
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void killMessageActivity(LegacyMessageFullScreen legacyMessageFullScreen) {
        legacyMessageFullScreen.messageFullScreenActivity.finish();
        legacyMessageFullScreen.messageFullScreenActivity.overridePendingTransition(0, 0);
        legacyMessageFullScreen.isVisible = false;
    }
}
