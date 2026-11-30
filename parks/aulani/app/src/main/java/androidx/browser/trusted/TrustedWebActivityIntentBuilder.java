package androidx.browser.trusted;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.browser.customtabs.CustomTabColorSchemeParams;
import androidx.browser.customtabs.CustomTabsIntent;
import androidx.browser.customtabs.CustomTabsSession;
import androidx.browser.customtabs.TrustedWebUtils;
import androidx.browser.trusted.sharing.ShareData;
import androidx.browser.trusted.sharing.ShareTarget;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
public class TrustedWebActivityIntentBuilder {
    public static final String EXTRA_ADDITIONAL_TRUSTED_ORIGINS = "android.support.customtabs.extra.ADDITIONAL_TRUSTED_ORIGINS";
    public static final String EXTRA_DISPLAY_MODE = "androidx.browser.trusted.extra.DISPLAY_MODE";
    public static final String EXTRA_FILE_HANDLING_DATA = "androidx.browser.trusted.extra.FILE_HANDLING_DATA";
    public static final String EXTRA_LAUNCH_HANDLER_CLIENT_MODE = "androidx.browser.trusted.extra.LAUNCH_HANDLER_CLIENT_MODE";
    public static final String EXTRA_ORIGINAL_LAUNCH_URL = "androidx.browser.trusted.extra.ORIGINAL_LAUNCH_URL";
    public static final String EXTRA_SCREEN_ORIENTATION = "androidx.browser.trusted.extra.SCREEN_ORIENTATION";
    public static final String EXTRA_SHARE_DATA = "androidx.browser.trusted.extra.SHARE_DATA";
    public static final String EXTRA_SHARE_TARGET = "androidx.browser.trusted.extra.SHARE_TARGET";
    public static final String EXTRA_SPLASH_SCREEN_PARAMS = "androidx.browser.trusted.EXTRA_SPLASH_SCREEN_PARAMS";
    private List<String> mAdditionalTrustedOrigins;
    private TrustedWebActivityDisplayMode mDisplayMode;
    private FileHandlingData mFileHandlingData;
    private final CustomTabsIntent.Builder mIntentBuilder;
    private int mLaunchHandlerClientMode;
    private Uri mOriginalLaunchUrl;
    private int mScreenOrientation;
    private ShareData mShareData;
    private ShareTarget mShareTarget;
    private Bundle mSplashScreenParams;
    private final Uri mUri;

    public TrustedWebActivityIntentBuilder(Uri r3) {
        this.mIntentBuilder = new CustomTabsIntent.Builder();
        this.mLaunchHandlerClientMode = 0;
        this.mDisplayMode = new TrustedWebActivityDisplayMode.DefaultMode();
        this.mScreenOrientation = 0;
        this.mUri = r3;
    }

    @Deprecated
    public TrustedWebActivityIntentBuilder setToolbarColor(int r2) {
        this.mIntentBuilder.setToolbarColor(r2);
        return this;
    }

    @Deprecated
    public TrustedWebActivityIntentBuilder setNavigationBarColor(int r2) {
        this.mIntentBuilder.setNavigationBarColor(r2);
        return this;
    }

    @Deprecated
    public TrustedWebActivityIntentBuilder setNavigationBarDividerColor(int r2) {
        this.mIntentBuilder.setNavigationBarDividerColor(r2);
        return this;
    }

    public TrustedWebActivityIntentBuilder setColorScheme(int r2) {
        this.mIntentBuilder.setColorScheme(r2);
        return this;
    }

    public TrustedWebActivityIntentBuilder setColorSchemeParams(int r2, CustomTabColorSchemeParams r3) {
        this.mIntentBuilder.setColorSchemeParams(r2, r3);
        return this;
    }

    public TrustedWebActivityIntentBuilder setDefaultColorSchemeParams(CustomTabColorSchemeParams r2) {
        this.mIntentBuilder.setDefaultColorSchemeParams(r2);
        return this;
    }

    public TrustedWebActivityIntentBuilder setAdditionalTrustedOrigins(List<String> r1) {
        this.mAdditionalTrustedOrigins = r1;
        return this;
    }

    public TrustedWebActivityIntentBuilder setSplashScreenParams(Bundle r1) {
        this.mSplashScreenParams = r1;
        return this;
    }

    public TrustedWebActivityIntentBuilder setShareParams(ShareTarget r1, ShareData r2) {
        this.mShareTarget = r1;
        this.mShareData = r2;
        return this;
    }

    public TrustedWebActivityIntentBuilder setFileHandlingData(FileHandlingData r1) {
        this.mFileHandlingData = r1;
        return this;
    }

    public TrustedWebActivityIntentBuilder setDisplayMode(TrustedWebActivityDisplayMode r1) {
        this.mDisplayMode = r1;
        return this;
    }

    public TrustedWebActivityIntentBuilder setScreenOrientation(int r1) {
        this.mScreenOrientation = r1;
        return this;
    }

    public TrustedWebActivityIntentBuilder setOriginalLaunchUrl(Uri r1) {
        this.mOriginalLaunchUrl = r1;
        return this;
    }

    public TrustedWebActivityIntentBuilder setLaunchHandlerClientMode(int r1) {
        this.mLaunchHandlerClientMode = r1;
        return this;
    }

    public TrustedWebActivityIntent build(CustomTabsSession r5) {
        if (r5 == null) goto L27;
        this.mIntentBuilder.setSession(r5);
        Intent r6 = this.mIntentBuilder.build().intent;
        r6.setData(this.mUri);
        r6.putExtra(TrustedWebUtils.EXTRA_LAUNCH_AS_TRUSTED_WEB_ACTIVITY, true);
        if (this.mAdditionalTrustedOrigins == null) goto L6;
        r6.putExtra(EXTRA_ADDITIONAL_TRUSTED_ORIGINS, new ArrayList(this.mAdditionalTrustedOrigins));
    L6:
        Bundle r0 = this.mSplashScreenParams;
        if (r0 == null) goto L9;
        r6.putExtra(EXTRA_SPLASH_SCREEN_PARAMS, r0);
    L9:
        List<Uri> r1 = Collections.emptyList();
        ShareTarget r2 = this.mShareTarget;
        if (r2 != null) goto L12;
    L16:
        List<Uri> r3 = Collections.emptyList();
        FileHandlingData r4 = this.mFileHandlingData;
        if (r4 == null) goto L21;
        r6.putExtra(EXTRA_FILE_HANDLING_DATA, r4.toBundle());
        if (this.mFileHandlingData.uris == null) goto L21;
        r3 = this.mFileHandlingData.uris;
    L21:
        r6.putExtra(EXTRA_DISPLAY_MODE, this.mDisplayMode.toBundle());
        r6.putExtra(EXTRA_SCREEN_ORIENTATION, this.mScreenOrientation);
        Uri r7 = this.mOriginalLaunchUrl;
        if (r7 == null) goto L24;
        r6.putExtra(EXTRA_ORIGINAL_LAUNCH_URL, r7);
    L24:
        r6.putExtra(EXTRA_LAUNCH_HANDLER_CLIENT_MODE, this.mLaunchHandlerClientMode);
        return new TrustedWebActivityIntent(r6, r1, r3);
    L12:
        if (this.mShareData == null) goto L16;
        r6.putExtra(EXTRA_SHARE_TARGET, r2.toBundle());
        r6.putExtra(EXTRA_SHARE_DATA, this.mShareData.toBundle());
        if (this.mShareData.uris == null) goto L16;
        r1 = this.mShareData.uris;
        goto L16
    L27:
        throw new NullPointerException("CustomTabsSession is required for launching a TWA");
    }

    public CustomTabsIntent buildCustomTabsIntent() {
        return this.mIntentBuilder.build();
    }

    public Uri getUri() {
        return this.mUri;
    }

    public TrustedWebActivityDisplayMode getDisplayMode() {
        return this.mDisplayMode;
    }
}
