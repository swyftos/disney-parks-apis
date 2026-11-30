package com.braintreepayments.browserswitch;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.r;
import org.json.JSONObject;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class BrowserSwitchClient {
    private final ActivityFinder activityFinder;
    private final BrowserSwitchConfig config;
    private final BrowserSwitchPersistentStore persistentStore;
    private final String returnUrlScheme;

    private BrowserSwitchClient(BrowserSwitchConfig browserSwitchConfig, ActivityFinder activityFinder, BrowserSwitchPersistentStore browserSwitchPersistentStore, String str) {
        this.config = browserSwitchConfig;
        this.activityFinder = activityFinder;
        this.persistentStore = browserSwitchPersistentStore;
        this.returnUrlScheme = str;
    }

    private String assertCanPerformBrowserSwitch(int i, Context context, Intent intent) {
        if (!isValidRequestCode(i)) {
            return "Request code cannot be Integer.MIN_VALUE";
        }
        if (!isConfiguredForBrowserSwitch(context)) {
            return "The return url scheme was not set up, incorrectly set up, or more than one Activity on this device defines the same url scheme in it's Android Manifest. See https://github.com/braintree/browser-switch-android for more information on setting up a return url scheme.";
        }
        if (deviceHasBrowser(context)) {
            return null;
        }
        StringBuilder sb = new StringBuilder("No installed activities can open this URL");
        Uri data = intent.getData();
        if (data != null) {
            sb.append(String.format(": %s", data.toString()));
        }
        return sb.toString();
    }

    private boolean deviceHasBrowser(Context context) {
        return this.activityFinder.deviceHasBrowser(context);
    }

    private boolean isConfiguredForBrowserSwitch(Context context) {
        return this.activityFinder.canResolveActivityForIntent(context, this.config.createIntentForBrowserSwitchActivityQuery(this.returnUrlScheme));
    }

    private boolean isValidRequestCode(int i) {
        return i != Integer.MIN_VALUE;
    }

    public static BrowserSwitchClient newInstance(String str) {
        return new BrowserSwitchClient(BrowserSwitchConfig.newInstance(), ActivityFinder.newInstance(), BrowserSwitchPersistentStore.getInstance(), str);
    }

    void captureResult(Intent intent, Context context) {
        if (intent == null) {
            return;
        }
        Uri data = intent.getData();
        BrowserSwitchRequest activeRequest = this.persistentStore.getActiveRequest(context);
        if (activeRequest == null || data == null) {
            return;
        }
        activeRequest.setUri(data);
        activeRequest.setState("SUCCESS");
        this.persistentStore.putActiveRequest(activeRequest, context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void deliverResult(Fragment fragment) {
        if (!(fragment instanceof BrowserSwitchListener)) {
            throw new IllegalArgumentException("Fragment must implement BrowserSwitchListener.");
        }
        deliverResult(fragment, (BrowserSwitchListener) fragment);
    }

    public void start(int i, Uri uri, Fragment fragment) {
        start(new BrowserSwitchOptions().requestCode(i).url(uri), fragment);
    }

    static BrowserSwitchClient newInstance(BrowserSwitchConfig browserSwitchConfig, ActivityFinder activityFinder, BrowserSwitchPersistentStore browserSwitchPersistentStore, String str) {
        return new BrowserSwitchClient(browserSwitchConfig, activityFinder, browserSwitchPersistentStore, str);
    }

    public void deliverResult(Fragment fragment, BrowserSwitchListener browserSwitchListener) {
        r activity = fragment.getActivity();
        if (activity != null) {
            deliverResult(activity, browserSwitchListener);
            return;
        }
        throw new IllegalStateException("Fragment must be attached to an activity.");
    }

    public void start(int i, Uri uri, Fragment fragment, BrowserSwitchListener browserSwitchListener) {
        start(new BrowserSwitchOptions().requestCode(i).url(uri), fragment, browserSwitchListener);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void deliverResult(r rVar) {
        if (rVar instanceof BrowserSwitchListener) {
            deliverResult(rVar, (BrowserSwitchListener) rVar);
            return;
        }
        throw new IllegalArgumentException("Activity must implement BrowserSwitchListener.");
    }

    public void start(int i, Uri uri, r rVar) {
        start(new BrowserSwitchOptions().requestCode(i).url(uri), rVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void deliverResult(r rVar, BrowserSwitchListener browserSwitchListener) {
        BrowserSwitchResult browserSwitchResult;
        Context applicationContext = rVar.getApplicationContext();
        BrowserSwitchRequest activeRequest = this.persistentStore.getActiveRequest(applicationContext);
        if (activeRequest != null) {
            this.persistentStore.clearActiveRequest(applicationContext);
            int requestCode = activeRequest.getRequestCode();
            JSONObject metadata = activeRequest.getMetadata();
            Uri uri = null;
            if (activeRequest.getState().equalsIgnoreCase("SUCCESS")) {
                Uri uri2 = activeRequest.getUri();
                browserSwitchResult = new BrowserSwitchResult(1, null, metadata);
                uri = uri2;
            } else {
                browserSwitchResult = new BrowserSwitchResult(2, null, metadata);
            }
            browserSwitchListener.onBrowserSwitchResult(requestCode, browserSwitchResult, uri);
        }
    }

    public void start(int i, Uri uri, r rVar, BrowserSwitchListener browserSwitchListener) {
        start(new BrowserSwitchOptions().requestCode(i).url(uri), rVar, browserSwitchListener);
    }

    public void start(int i, Intent intent, Fragment fragment) {
        start(new BrowserSwitchOptions().intent(intent).requestCode(i), fragment);
    }

    public void start(int i, Intent intent, Fragment fragment, BrowserSwitchListener browserSwitchListener) {
        start(new BrowserSwitchOptions().intent(intent).requestCode(i), fragment, browserSwitchListener);
    }

    public void start(int i, Intent intent, r rVar) {
        start(new BrowserSwitchOptions().intent(intent).requestCode(i), rVar);
    }

    public void start(int i, Intent intent, r rVar, BrowserSwitchListener browserSwitchListener) {
        start(new BrowserSwitchOptions().intent(intent).requestCode(i), rVar, browserSwitchListener);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void start(BrowserSwitchOptions browserSwitchOptions, Fragment fragment) {
        if (fragment instanceof BrowserSwitchListener) {
            start(browserSwitchOptions, fragment, (BrowserSwitchListener) fragment);
            return;
        }
        throw new IllegalArgumentException("Fragment must implement BrowserSwitchListener.");
    }

    public void start(BrowserSwitchOptions browserSwitchOptions, Fragment fragment, BrowserSwitchListener browserSwitchListener) {
        r activity = fragment.getActivity();
        if (activity != null) {
            start(browserSwitchOptions, activity, browserSwitchListener);
            return;
        }
        throw new IllegalStateException("Fragment must be attached to an activity.");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void start(BrowserSwitchOptions browserSwitchOptions, r rVar) {
        if (rVar instanceof BrowserSwitchListener) {
            start(browserSwitchOptions, rVar, (BrowserSwitchListener) rVar);
            return;
        }
        throw new IllegalArgumentException("Activity must implement BrowserSwitchListener.");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void start(BrowserSwitchOptions browserSwitchOptions, r rVar, BrowserSwitchListener browserSwitchListener) {
        Intent intentCreateIntentToLaunchUriInBrowser;
        Context applicationContext = rVar.getApplicationContext();
        if (browserSwitchOptions.getIntent() != null) {
            intentCreateIntentToLaunchUriInBrowser = browserSwitchOptions.getIntent();
        } else {
            intentCreateIntentToLaunchUriInBrowser = this.config.createIntentToLaunchUriInBrowser(applicationContext, browserSwitchOptions.getUrl());
        }
        int requestCode = browserSwitchOptions.getRequestCode();
        String strAssertCanPerformBrowserSwitch = assertCanPerformBrowserSwitch(requestCode, applicationContext, intentCreateIntentToLaunchUriInBrowser);
        if (strAssertCanPerformBrowserSwitch == null) {
            this.persistentStore.putActiveRequest(new BrowserSwitchRequest(requestCode, intentCreateIntentToLaunchUriInBrowser.getData(), "PENDING", browserSwitchOptions.getMetadata()), applicationContext);
            applicationContext.startActivity(intentCreateIntentToLaunchUriInBrowser);
            return;
        }
        browserSwitchListener.onBrowserSwitchResult(requestCode, new BrowserSwitchResult(3, strAssertCanPerformBrowserSwitch), null);
    }
}
