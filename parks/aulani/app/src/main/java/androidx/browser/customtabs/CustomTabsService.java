package androidx.browser.customtabs;

import android.app.PendingIntent;
import android.app.Service;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.support.customtabs.IAuthTabCallback;
import android.support.customtabs.ICustomTabsCallback;
import android.support.customtabs.ICustomTabsService;
import androidx.browser.auth.AuthTabSessionToken;
import androidx.collection.SimpleArrayMap;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
public abstract class CustomTabsService extends Service {
    public static final String ACTION_CUSTOM_TABS_CONNECTION = "android.support.customtabs.action.CustomTabsService";
    public static final String CATEGORY_AUTH_TAB = "androidx.browser.auth.category.AuthTab";
    public static final String CATEGORY_COLOR_SCHEME_CUSTOMIZATION = "androidx.browser.customtabs.category.ColorSchemeCustomization";
    public static final String CATEGORY_EPHEMERAL_BROWSING = "androidx.browser.customtabs.category.EphemeralBrowsing";
    public static final String CATEGORY_NAVBAR_COLOR_CUSTOMIZATION = "androidx.browser.customtabs.category.NavBarColorCustomization";
    public static final String CATEGORY_SET_NETWORK = "androidx.browser.customtabs.category.SetNetwork";
    public static final String CATEGORY_TRUSTED_WEB_ACTIVITY_IMMERSIVE_MODE = "androidx.browser.trusted.category.ImmersiveMode";
    public static final String CATEGORY_WEB_SHARE_TARGET_V2 = "androidx.browser.trusted.category.WebShareTargetV2";
    public static final int FILE_PURPOSE_TRUSTED_WEB_ACTIVITY_SPLASH_IMAGE = 1;
    public static final String KEY_SUCCESS = "androidx.browser.customtabs.SUCCESS";
    public static final String KEY_URL = "android.support.customtabs.otherurls.URL";
    public static final int RELATION_HANDLE_ALL_URLS = 2;
    public static final int RELATION_USE_AS_ORIGIN = 1;
    public static final int RESULT_FAILURE_DISALLOWED = -1;
    public static final int RESULT_FAILURE_MESSAGING_ERROR = -3;
    public static final int RESULT_FAILURE_REMOTE_ERROR = -2;
    public static final int RESULT_SUCCESS = 0;
    private static final String TAG = "CustomTabsService";
    public static final String TRUSTED_WEB_ACTIVITY_CATEGORY = "androidx.browser.trusted.category.TrustedWebActivities";
    private ICustomTabsService.Stub mBinder;
    final SimpleArrayMap<IBinder, IBinder.DeathRecipient> mDeathRecipientMap;

    /* JADX INFO: renamed from: androidx.browser.customtabs.CustomTabsService$1, reason: invalid class name */
    class AnonymousClass1 extends ICustomTabsService.Stub {
        final /* synthetic */ CustomTabsService this$0;

        AnonymousClass1(CustomTabsService r1) {
            this.this$0 = r1;
        }

        @Override // android.support.customtabs.ICustomTabsService
        public boolean warmup(long r1) {
            return this.this$0.warmup(r1);
        }

        @Override // android.support.customtabs.ICustomTabsService
        public boolean newSession(ICustomTabsCallback r2) {
            return newSessionInternal(r2, null);
        }

        @Override // android.support.customtabs.ICustomTabsService
        public boolean newSessionWithExtras(ICustomTabsCallback r1, Bundle r2) {
            return newSessionInternal(r1, getSessionIdFromBundle(r2));
        }

        private boolean newSessionInternal(ICustomTabsCallback r5, PendingIntent r6) {
            final CustomTabsSessionToken r0 = new CustomTabsSessionToken(r5, r6);
            IBinder.DeathRecipient r1 = new CustomTabsService$1$$ExternalSyntheticLambda0(this, r0);     // Catch: RemoteException -> L12
            SimpleArrayMap<IBinder, IBinder.DeathRecipient> r2 = this.this$0.mDeathRecipientMap;     // Catch: RemoteException -> L12
            monitor-enter(r2);     // Catch: RemoteException -> L12
            r5.asBinder().linkToDeath(r1, 0);     // Catch: Throwable -> L9
            this.this$0.mDeathRecipientMap.put(r5.asBinder(), r1);     // Catch: Throwable -> L9
            monitor-exit(r2);     // Catch: Throwable -> L9
        L8:
            return this.this$0.newSession(r0);
        L9:
            th = move-exception;
            throw th;     // Catch: RemoteException -> L12
        L12:
            return false;
        }

        /* JADX INFO: renamed from: lambda$newSessionInternal$0$androidx-browser-customtabs-CustomTabsService$1, reason: not valid java name */
        /* synthetic */ void m64x67c68af6(CustomTabsSessionToken r1) {
            this.this$0.cleanUpSession(r1);
        }

        @Override // android.support.customtabs.ICustomTabsService
        public boolean mayLaunchUrl(ICustomTabsCallback r3, Uri r4, Bundle r5, List<Bundle> r6) {
            return this.this$0.mayLaunchUrl(new CustomTabsSessionToken(r3, getSessionIdFromBundle(r5)), r4, r5, r6);
        }

        @Override // android.support.customtabs.ICustomTabsService
        public void prefetch(ICustomTabsCallback r3, Uri r4, Bundle r5) {
            this.this$0.prefetch(new CustomTabsSessionToken(r3, getSessionIdFromBundle(r5)), List.of(r4), PrefetchOptions.fromBundle(r5));
        }

        @Override // android.support.customtabs.ICustomTabsService
        public void prefetchWithMultipleUrls(ICustomTabsCallback r3, List<Uri> r4, Bundle r5) {
            this.this$0.prefetch(new CustomTabsSessionToken(r3, getSessionIdFromBundle(r5)), r4, PrefetchOptions.fromBundle(r5));
        }

        @Override // android.support.customtabs.ICustomTabsService
        public Bundle extraCommand(String r1, Bundle r2) {
            return this.this$0.extraCommand(r1, r2);
        }

        @Override // android.support.customtabs.ICustomTabsService
        public boolean updateVisuals(ICustomTabsCallback r3, Bundle r4) {
            return this.this$0.updateVisuals(new CustomTabsSessionToken(r3, getSessionIdFromBundle(r4)), r4);
        }

        @Override // android.support.customtabs.ICustomTabsService
        public boolean requestPostMessageChannel(ICustomTabsCallback r3, Uri r4) {
            return this.this$0.requestPostMessageChannel(new CustomTabsSessionToken(r3, null), r4, null, new Bundle());
        }

        @Override // android.support.customtabs.ICustomTabsService
        public boolean requestPostMessageChannelWithExtras(ICustomTabsCallback r4, Uri r5, Bundle r6) {
            return this.this$0.requestPostMessageChannel(new CustomTabsSessionToken(r4, getSessionIdFromBundle(r6)), r5, getTargetOriginFromBundle(r6), r6);
        }

        @Override // android.support.customtabs.ICustomTabsService
        public int postMessage(ICustomTabsCallback r3, String r4, Bundle r5) {
            return this.this$0.postMessage(new CustomTabsSessionToken(r3, getSessionIdFromBundle(r5)), r4, r5);
        }

        @Override // android.support.customtabs.ICustomTabsService
        public boolean validateRelationship(ICustomTabsCallback r3, int r4, Uri r5, Bundle r6) {
            return this.this$0.validateRelationship(new CustomTabsSessionToken(r3, getSessionIdFromBundle(r6)), r4, r5, r6);
        }

        @Override // android.support.customtabs.ICustomTabsService
        public boolean receiveFile(ICustomTabsCallback r3, Uri r4, int r5, Bundle r6) {
            return this.this$0.receiveFile(new CustomTabsSessionToken(r3, getSessionIdFromBundle(r6)), r4, r5, r6);
        }

        @Override // android.support.customtabs.ICustomTabsService
        public boolean isEngagementSignalsApiAvailable(ICustomTabsCallback r3, Bundle r4) {
            return this.this$0.isEngagementSignalsApiAvailable(new CustomTabsSessionToken(r3, getSessionIdFromBundle(r4)), r4);
        }

        @Override // android.support.customtabs.ICustomTabsService
        public boolean setEngagementSignalsCallback(ICustomTabsCallback r3, IBinder r4, Bundle r5) {
            EngagementSignalsCallbackRemote r6 = EngagementSignalsCallbackRemote.fromBinder(r4);
            return this.this$0.setEngagementSignalsCallback(new CustomTabsSessionToken(r3, getSessionIdFromBundle(r5)), r6, r5);
        }

        private PendingIntent getSessionIdFromBundle(Bundle r2) {
            if (r2 != null) goto L5;
            return null;
        L5:
            PendingIntent r0 = (PendingIntent) r2.getParcelable(CustomTabsIntent.EXTRA_SESSION_ID);
            r2.remove(CustomTabsIntent.EXTRA_SESSION_ID);
            return r0;
        }

        private Uri getTargetOriginFromBundle(Bundle r3) {
            if (r3 != null) goto L6;
            return null;
        L6:
            if (Build.VERSION.SDK_INT < 33) goto L10;
            return (Uri) Api33Impl.getParcelable(r3, "target_origin", Uri.class);
        L10:
            return (Uri) r3.getParcelable("target_origin");
        }

        @Override // android.support.customtabs.ICustomTabsService
        public boolean newAuthTabSession(IAuthTabCallback r5, Bundle r6) {
            final AuthTabSessionToken r0 = new AuthTabSessionToken(r5, getSessionIdFromBundle(r6));
            IBinder.DeathRecipient r1 = new CustomTabsService$1$$ExternalSyntheticLambda1(this, r0);     // Catch: RemoteException -> L12
            SimpleArrayMap<IBinder, IBinder.DeathRecipient> r2 = this.this$0.mDeathRecipientMap;     // Catch: RemoteException -> L12
            monitor-enter(r2);     // Catch: RemoteException -> L12
            r5.asBinder().linkToDeath(r1, 0);     // Catch: Throwable -> L9
            this.this$0.mDeathRecipientMap.put(r5.asBinder(), r1);     // Catch: Throwable -> L9
            monitor-exit(r2);     // Catch: Throwable -> L9
        L8:
            return this.this$0.registerAuthTabSession(r0);
        L9:
            th = move-exception;
            throw th;     // Catch: RemoteException -> L12
        L12:
            return false;
        }

        /* JADX INFO: renamed from: lambda$newAuthTabSession$1$androidx-browser-customtabs-CustomTabsService$1, reason: not valid java name */
        /* synthetic */ void m63x3d26a773(AuthTabSessionToken r1) {
            this.this$0.cleanUpSession(r1);
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface FilePurpose {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface Relation {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface Result {
    }

    protected abstract Bundle extraCommand(String r1, Bundle r2);

    protected boolean isEngagementSignalsApiAvailable(CustomTabsSessionToken r1, Bundle r2) {
        return false;
    }

    protected abstract boolean mayLaunchUrl(CustomTabsSessionToken r1, Uri r2, Bundle r3, List<Bundle> r4);

    protected abstract boolean newSession(CustomTabsSessionToken r1);

    protected abstract int postMessage(CustomTabsSessionToken r1, String r2, Bundle r3);

    protected void prefetch(CustomTabsSessionToken r1, Uri r2, PrefetchOptions r3) {
    }

    protected void prefetch(CustomTabsSessionToken r1, List<Uri> r2, PrefetchOptions r3) {
    }

    protected abstract boolean receiveFile(CustomTabsSessionToken r1, Uri r2, int r3, Bundle r4);

    protected boolean registerAuthTabSession(AuthTabSessionToken r1) {
        return false;
    }

    protected abstract boolean requestPostMessageChannel(CustomTabsSessionToken r1, Uri r2);

    protected boolean setEngagementSignalsCallback(CustomTabsSessionToken r1, EngagementSignalsCallback r2, Bundle r3) {
        return false;
    }

    protected abstract boolean updateVisuals(CustomTabsSessionToken r1, Bundle r2);

    protected abstract boolean validateRelationship(CustomTabsSessionToken r1, int r2, Uri r3, Bundle r4);

    protected abstract boolean warmup(long r1);

    public CustomTabsService() {
        this.mDeathRecipientMap = new SimpleArrayMap();
        this.mBinder = new AnonymousClass1(this);
    }

    @Override // android.app.Service
    public IBinder onBind(Intent r1) {
        return this.mBinder;
    }

    protected boolean cleanUpSession(CustomTabsSessionToken r4) {
        SimpleArrayMap<IBinder, IBinder.DeathRecipient> r1 = this.mDeathRecipientMap;     // Catch: NoSuchElementException -> L16
        monitor-enter(r1);     // Catch: NoSuchElementException -> L16
        IBinder r5 = r4.getCallbackBinder();     // Catch: Throwable -> L13
        if (r5 != null) goto L9;
        monitor-exit(r1);     // Catch: Throwable -> L13
        return false;
    L9:
        r5.unlinkToDeath(this.mDeathRecipientMap.get(r5), 0);     // Catch: Throwable -> L13
        this.mDeathRecipientMap.remove(r5);     // Catch: Throwable -> L13
        monitor-exit(r1);     // Catch: Throwable -> L13
        return true;
    L13:
        th = move-exception;
        throw th;     // Catch: NoSuchElementException -> L16
    L16:
        return false;
    }

    protected boolean cleanUpSession(AuthTabSessionToken r4) {
        SimpleArrayMap<IBinder, IBinder.DeathRecipient> r1 = this.mDeathRecipientMap;     // Catch: NoSuchElementException -> L16
        monitor-enter(r1);     // Catch: NoSuchElementException -> L16
        IBinder r5 = r4.getCallbackBinder();     // Catch: Throwable -> L13
        if (r5 != null) goto L9;
        monitor-exit(r1);     // Catch: Throwable -> L13
        return false;
    L9:
        r5.unlinkToDeath(this.mDeathRecipientMap.get(r5), 0);     // Catch: Throwable -> L13
        this.mDeathRecipientMap.remove(r5);     // Catch: Throwable -> L13
        monitor-exit(r1);     // Catch: Throwable -> L13
        return true;
    L13:
        th = move-exception;
        throw th;     // Catch: NoSuchElementException -> L16
    L16:
        return false;
    }

    protected boolean requestPostMessageChannel(CustomTabsSessionToken r1, Uri r2, Uri r3, Bundle r4) {
        return requestPostMessageChannel(r1, r2);
    }
}
