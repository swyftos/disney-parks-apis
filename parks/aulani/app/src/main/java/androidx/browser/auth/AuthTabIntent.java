package androidx.browser.auth;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.util.SparseArray;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultCaller;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContract;
import androidx.browser.customtabs.CustomTabsIntent;
import androidx.core.content.IntentCompat;
import androidx.core.os.BundleCompat;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
public class AuthTabIntent {
    public static final String EXTRA_HTTPS_REDIRECT_HOST = "androidx.browser.auth.extra.HTTPS_REDIRECT_HOST";
    public static final String EXTRA_HTTPS_REDIRECT_PATH = "androidx.browser.auth.extra.HTTPS_REDIRECT_PATH";
    public static final String EXTRA_LAUNCH_AUTH_TAB = "androidx.browser.auth.extra.LAUNCH_AUTH_TAB";
    public static final String EXTRA_REDIRECT_SCHEME = "androidx.browser.auth.extra.REDIRECT_SCHEME";
    public static final int RESULT_CANCELED = 0;
    public static final int RESULT_OK = -1;
    public static final int RESULT_UNKNOWN_CODE = -2;
    public static final int RESULT_VERIFICATION_FAILED = 2;
    public static final int RESULT_VERIFICATION_TIMED_OUT = 3;
    public final Intent intent;
    private final AuthTabSession.PendingSession mPendingSession;
    private final AuthTabSession mSession;

    /* JADX INFO: renamed from: androidx.browser.auth.AuthTabIntent$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static final class AuthResult {
        public final int resultCode;
        public final Uri resultUri;

        AuthResult(int r1, Uri r2) {
            this.resultCode = r1;
            this.resultUri = r2;
        }
    }

    static class AuthenticateUserResultContract extends ActivityResultContract<Intent, AuthResult> {
        /* JADX INFO: renamed from: createIntent, reason: avoid collision after fix types in other method */
        public Intent createIntent2(Context r1, Intent r2) {
            return r2;
        }

        AuthenticateUserResultContract() {
        }

        @Override // androidx.activity.result.contract.ActivityResultContract
        public /* bridge */ /* synthetic */ Intent createIntent(Context r1, Intent r2) {
            return createIntent2(r1, r2);
        }

        @Override // androidx.activity.result.contract.ActivityResultContract
        public /* bridge */ /* synthetic */ AuthResult parseResult(int r1, Intent r2) {
            return parseResult(r1, r2);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // androidx.activity.result.contract.ActivityResultContract
        public AuthResult parseResult(int r2, Intent r3) {
            Uri r0 = null;
            if (r2 == (-1)) goto L10;
            if (r2 == 0) goto L13;
            if (r2 == 2) goto L13;
            if (r2 == 3) goto L13;
            r2 = -2;
        L13:
            return new AuthResult(r2, r0);
        L10:
            if (r3 == null) goto L13;
            r0 = r3.getData();
            goto L13
        }
    }

    public static final class Builder {
        private SparseArray<Bundle> mColorSchemeParamBundles;
        private final AuthTabColorSchemeParams.Builder mDefaultColorSchemeBuilder;
        private Bundle mDefaultColorSchemeBundle;
        private final Intent mIntent;
        private AuthTabSession.PendingSession mPendingSession;
        private AuthTabSession mSession;

        public Builder() {
            this.mIntent = new Intent("android.intent.action.VIEW");
            this.mDefaultColorSchemeBuilder = new AuthTabColorSchemeParams.Builder();
        }

        public Builder setSession(AuthTabSession r3) {
            this.mSession = r3;
            this.mIntent.setPackage(r3.getComponentName().getPackageName());
            setSessionParameters(r3.getBinder(), r3.getId());
            return this;
        }

        public Builder setPendingSession(AuthTabSession.PendingSession r2) {
            this.mPendingSession = r2;
            setSessionParameters(null, r2.getId());
            return this;
        }

        private void setSessionParameters(IBinder r3, PendingIntent r4) {
            Bundle r0 = new Bundle();
            r0.putBinder(CustomTabsIntent.EXTRA_SESSION, r3);
            if (r4 == null) goto L5;
            r0.putParcelable(CustomTabsIntent.EXTRA_SESSION_ID, r4);
        L5:
            this.mIntent.putExtras(r0);
        }

        public Builder setEphemeralBrowsingEnabled(boolean r3) {
            this.mIntent.putExtra(CustomTabsIntent.EXTRA_ENABLE_EPHEMERAL_BROWSING, r3);
            return this;
        }

        public Builder setColorScheme(int r3) {
            this.mIntent.putExtra(CustomTabsIntent.EXTRA_COLOR_SCHEME, r3);
            return this;
        }

        public Builder setColorSchemeParams(int r2, AuthTabColorSchemeParams r3) {
            if (this.mColorSchemeParamBundles != null) goto L5;
            this.mColorSchemeParamBundles = new SparseArray();
        L5:
            this.mColorSchemeParamBundles.put(r2, r3.toBundle());
            return this;
        }

        public Builder setDefaultColorSchemeParams(AuthTabColorSchemeParams r1) {
            this.mDefaultColorSchemeBundle = r1.toBundle();
            return this;
        }

        public Builder setCloseButtonIcon(Bitmap r3) {
            this.mIntent.putExtra(CustomTabsIntent.EXTRA_CLOSE_BUTTON_ICON, r3);
            return this;
        }

        public AuthTabIntent build() {
            this.mIntent.putExtra(AuthTabIntent.EXTRA_LAUNCH_AUTH_TAB, true);
            AnonymousClass1 r1 = null;
            if (this.mIntent.hasExtra(CustomTabsIntent.EXTRA_SESSION) == true) goto L5;
            setSessionParameters(null, null);
        L5:
            this.mIntent.putExtras(this.mDefaultColorSchemeBuilder.build().toBundle());
            Bundle r0 = this.mDefaultColorSchemeBundle;
            if (r0 == null) goto L9;
            this.mIntent.putExtras(r0);
        L9:
            if (this.mColorSchemeParamBundles == null) goto L12;
            Bundle r2 = new Bundle();
            r2.putSparseParcelableArray(CustomTabsIntent.EXTRA_COLOR_SCHEME_PARAMS, this.mColorSchemeParamBundles);
            this.mIntent.putExtras(r2);
        L12:
            return new AuthTabIntent(this.mIntent, this.mSession, this.mPendingSession, r1);
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface ResultCode {
    }

    /* synthetic */ AuthTabIntent(Intent r1, AuthTabSession r2, AuthTabSession.PendingSession r3, AnonymousClass1 r4) {
        this(r1, r2, r3);
    }

    public void launch(ActivityResultLauncher<Intent> r2, Uri r3, String r4) {
        this.intent.setData(r3);
        this.intent.putExtra(EXTRA_REDIRECT_SCHEME, r4);
        r2.launch(this.intent);
    }

    public void launch(ActivityResultLauncher<Intent> r2, Uri r3, String r4, String r5) {
        this.intent.setData(r3);
        this.intent.putExtra(EXTRA_HTTPS_REDIRECT_HOST, r4);
        this.intent.putExtra(EXTRA_HTTPS_REDIRECT_PATH, r5);
        r2.launch(this.intent);
    }

    public boolean isEphemeralBrowsingEnabled() {
        return this.intent.getBooleanExtra(CustomTabsIntent.EXTRA_ENABLE_EPHEMERAL_BROWSING, false);
    }

    public static AuthTabColorSchemeParams getColorSchemeParams(Intent r3, int r4) {
        Bundle r5 = r3.getExtras();
        if (r5 == null) goto L5;
        AuthTabColorSchemeParams r0 = AuthTabColorSchemeParams.fromBundle(r5);
        SparseArray r6 = BundleCompat.getSparseParcelableArray(r5, CustomTabsIntent.EXTRA_COLOR_SCHEME_PARAMS, Bundle.class);
        if (r6 == null) goto L12;
        Bundle r7 = (Bundle) r6.get(r4);
        if (r7 == null) goto L12;
        return AuthTabColorSchemeParams.fromBundle(r7).withDefaults(r0);
    L12:
        return r0;
    L5:
        return AuthTabColorSchemeParams.fromBundle(null);
    }

    public AuthTabSession getSession() {
        return this.mSession;
    }

    public AuthTabSession.PendingSession getPendingSession() {
        return this.mPendingSession;
    }

    public Bitmap getCloseButtonIcon() {
        return (Bitmap) IntentCompat.getParcelableExtra(this.intent, CustomTabsIntent.EXTRA_CLOSE_BUTTON_ICON, Bitmap.class);
    }

    private AuthTabIntent(Intent r1, AuthTabSession r2, AuthTabSession.PendingSession r3) {
        this.intent = r1;
        this.mSession = r2;
        this.mPendingSession = r3;
    }

    public static ActivityResultLauncher<Intent> registerActivityResultLauncher(ActivityResultCaller r1, ActivityResultCallback<AuthResult> r2) {
        return r1.registerForActivityResult(new AuthenticateUserResultContract(), r2);
    }
}
