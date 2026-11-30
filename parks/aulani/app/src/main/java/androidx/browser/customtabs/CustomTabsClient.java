package androidx.browser.customtabs;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.RemoteException;
import android.support.customtabs.IAuthTabCallback;
import android.support.customtabs.ICustomTabsCallback;
import android.support.customtabs.ICustomTabsService;
import android.util.Log;
import androidx.browser.auth.AuthTabCallback;
import androidx.browser.auth.AuthTabSession;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
public class CustomTabsClient {
    private static final String TAG = "CustomTabsClient";
    private final Context mApplicationContext;
    private final ICustomTabsService mService;
    private final ComponentName mServiceComponentName;

    /* JADX INFO: renamed from: androidx.browser.customtabs.CustomTabsClient$2, reason: invalid class name */
    class AnonymousClass2 extends IAuthTabCallback.Stub {
        private final Executor mExecutor;
        final /* synthetic */ CustomTabsClient this$0;
        final /* synthetic */ AuthTabCallback val$callback;
        final /* synthetic */ Executor val$executor;

        public static /* synthetic */ boolean $r8$lambda$mCEi04OcFi8gu0FD463twzV2nG8(Handler r0, Runnable r1) {
            return r0.post(r1);
        }

        AnonymousClass2(CustomTabsClient r1, Executor r2, AuthTabCallback r3) {
            this.this$0 = r1;
            this.val$executor = r2;
            this.val$callback = r3;
            if (r2 != null) goto L6;
            final Handler r4 = new Handler(Looper.getMainLooper());
            r2 = new CustomTabsClient$2$$ExternalSyntheticLambda3(r4);
        L6:
            this.mExecutor = r2;
        }

        @Override // android.support.customtabs.IAuthTabCallback
        public void onNavigationEvent(final int r5, final Bundle r6) throws RemoteException {
            if (this.val$callback != null) goto L5;
            return;
        L5:
            long r0 = Binder.clearCallingIdentity();
            Executor r2 = this.mExecutor;     // Catch: Throwable -> L9
            final AuthTabCallback r4 = this.val$callback;     // Catch: Throwable -> L9
            r2.execute(new CustomTabsClient$2$$ExternalSyntheticLambda1(r4, r5, r6));     // Catch: Throwable -> L9
            Binder.restoreCallingIdentity(r0);
            return;
        L9:
            th = move-exception;
            Binder.restoreCallingIdentity(r0);
            throw th;
        }

        static /* synthetic */ void lambda$onNavigationEvent$0(AuthTabCallback r0, int r1, Bundle r2) {
            r0.onNavigationEvent(r1, r2);
        }

        @Override // android.support.customtabs.IAuthTabCallback
        public void onExtraCallback(final String r5, final Bundle r6) throws RemoteException {
            if (this.val$callback != null) goto L5;
            return;
        L5:
            long r0 = Binder.clearCallingIdentity();
            Executor r2 = this.mExecutor;     // Catch: Throwable -> L9
            final AuthTabCallback r4 = this.val$callback;     // Catch: Throwable -> L9
            r2.execute(new CustomTabsClient$2$$ExternalSyntheticLambda0(r4, r5, r6));     // Catch: Throwable -> L9
            Binder.restoreCallingIdentity(r0);
            return;
        L9:
            th = move-exception;
            Binder.restoreCallingIdentity(r0);
            throw th;
        }

        static /* synthetic */ void lambda$onExtraCallback$1(AuthTabCallback r0, String r1, Bundle r2) {
            r0.onExtraCallback(r1, r2);
        }

        @Override // android.support.customtabs.IAuthTabCallback
        public Bundle onExtraCallbackWithResult(String r3, Bundle r4) throws RemoteException {
            if (this.val$callback == null) goto L5;
            long r0 = Binder.clearCallingIdentity();
            Bundle r2 = this.val$callback.onExtraCallbackWithResult(r3, r4);     // Catch: Throwable -> L10
            Binder.restoreCallingIdentity(r0);
            return r2;
        L10:
            th = move-exception;
            Binder.restoreCallingIdentity(r0);
            throw th;
        L5:
            return Bundle.EMPTY;
        }

        @Override // android.support.customtabs.IAuthTabCallback
        public void onWarmupCompleted(final Bundle r5) throws RemoteException {
            if (this.val$callback != null) goto L5;
            return;
        L5:
            long r0 = Binder.clearCallingIdentity();
            Executor r2 = this.mExecutor;     // Catch: Throwable -> L9
            final AuthTabCallback r4 = this.val$callback;     // Catch: Throwable -> L9
            r2.execute(new CustomTabsClient$2$$ExternalSyntheticLambda2(r4, r5));     // Catch: Throwable -> L9
            Binder.restoreCallingIdentity(r0);
            return;
        L9:
            th = move-exception;
            Binder.restoreCallingIdentity(r0);
            throw th;
        }

        static /* synthetic */ void lambda$onWarmupCompleted$2(AuthTabCallback r0, Bundle r1) {
            r0.onWarmupCompleted(r1);
        }
    }

    CustomTabsClient(ICustomTabsService r1, ComponentName r2, Context r3) {
        this.mService = r1;
        this.mServiceComponentName = r2;
        this.mApplicationContext = r3;
    }

    public static boolean bindCustomTabsService(Context r2, String r3, CustomTabsServiceConnection r4) {
        r4.setApplicationContext(r2.getApplicationContext());
        Intent r0 = new Intent(CustomTabsService.ACTION_CUSTOM_TABS_CONNECTION);
        if (r3.isEmpty() == true) goto L7;
        r0.setPackage(r3);
        return r2.bindService(r0, r4, 33);
    L7:
        throw new IllegalArgumentException("Service Intents must be explicit");
    }

    public static boolean bindCustomTabsServicePreservePriority(Context r2, String r3, CustomTabsServiceConnection r4) {
        r4.setApplicationContext(r2.getApplicationContext());
        Intent r0 = new Intent(CustomTabsService.ACTION_CUSTOM_TABS_CONNECTION);
        if (r3.isEmpty() == true) goto L7;
        r0.setPackage(r3);
        return r2.bindService(r0, r4, 1);
    L7:
        throw new IllegalArgumentException("Service Intents must be explicit");
    }

    public static String getPackageName(Context r1, List<String> r2) {
        return getPackageName(r1, r2, false);
    }

    public static String getPackageName(Context r4, List<String> r5, boolean r6) {
        PackageManager r7 = r4.getPackageManager();
        if (r5 != null) goto L5;
        List<String> r0 = new ArrayList();
    L6:
        Intent r1 = new Intent("android.intent.action.VIEW", Uri.parse("http://"));
        if (r6 == true) goto L14;
        ResolveInfo r8 = r7.resolveActivity(r1, 0);
        if (r8 == null) goto L14;
        String r9 = r8.activityInfo.packageName;
        ArrayList r2 = new ArrayList(r0.size() + 1);
        r2.add(r9);
        if (r5 == null) goto L13;
        r2.addAll(r5);
    L13:
        r0 = r2;
    L14:
        Intent r10 = new Intent(CustomTabsService.ACTION_CUSTOM_TABS_CONNECTION);
        Iterator<String> r11 = r0.iterator();
    L16:
        if (r11.hasNext() == false) goto L20;
        String r3 = r11.next();
        r10.setPackage(r3);
        if (r7.resolveService(r10, 0) == null) goto L16;
        return r3;
    L20:
        Log.w(TAG, "Unable to find any Custom Tabs packages, you may need to add a <queries> element to your manifest. See the docs for CustomTabsClient#getPackageName.");
        return null;
    L5:
        r0 = r5;
        goto L6
    }

    public static boolean connectAndInitialize(Context r2, String r3) {
        if (r3 != null) goto L5;
        return false;
    L5:
        final Context r4 = r2.getApplicationContext();
        return bindCustomTabsService(r4, r3, new AnonymousClass1(r4));
    L8:
        return false;
    }

    public boolean warmup(long r1) {
        return this.mService.warmup(r1);
    L4:
        return false;
    }

    private static PendingIntent createSessionId(Context r2, int r3) {
        return PendingIntent.getActivity(r2, r3, new Intent(), AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL);
    }

    public CustomTabsSession newSession(CustomTabsCallback r2) {
        return newSessionInternal(r2, null);
    }

    public CustomTabsSession newSession(CustomTabsCallback r2, int r3) {
        return newSessionInternal(r2, createSessionId(this.mApplicationContext, r3));
    }

    public static CustomTabsSession.PendingSession newPendingSession(Context r0, CustomTabsCallback r1, int r2) {
        return new CustomTabsSession.PendingSession(r1, createSessionId(r0, r2));
    }

    public static AuthTabSession.PendingSession createPendingAuthTabSession(Context r0, int r1, Executor r2, AuthTabCallback r3) {
        return new AuthTabSession.PendingSession(createSessionId(r0, r1), r2, r3);
    }

    public static AuthTabSession.PendingSession createPendingAuthTabSession(Context r1, int r2) {
        return new AuthTabSession.PendingSession(createSessionId(r1, r2), null, null);
    }

    public AuthTabSession newAuthTabSession(AuthTabCallback r2, Executor r3) {
        return newAuthTabSessionInternal(r2, r3, null);
    }

    public AuthTabSession newAuthTabSession(AuthTabCallback r2, Executor r3, int r4) {
        return newAuthTabSessionInternal(r2, r3, createSessionId(this.mApplicationContext, r4));
    }

    private AuthTabSession newAuthTabSessionInternal(AuthTabCallback r3, Executor r4, PendingIntent r5) {
        IAuthTabCallback.Stub r6 = createAuthTabCallbackWrapper(r3, r4);
        Bundle r0 = new Bundle();     // Catch: RemoteException -> L8
        r0.putParcelable(CustomTabsIntent.EXTRA_SESSION_ID, r5);     // Catch: RemoteException -> L8
        if (this.mService.newAuthTabSession(r6, r0) == true) goto L7;
        return null;
    L7:
        return new AuthTabSession(r6, this.mServiceComponentName, r5);
    L11:
        return null;
    }

    private IAuthTabCallback.Stub createAuthTabCallbackWrapper(AuthTabCallback r2, Executor r3) {
        return new AnonymousClass2(this, r3, r2);
    }

    public AuthTabSession attachAuthTabSession(AuthTabSession.PendingSession r3) {
        return newAuthTabSessionInternal(r3.getCallback(), r3.getExecutor(), r3.getId());
    }

    private CustomTabsSession newSessionInternal(CustomTabsCallback r4, PendingIntent r5) {
        ICustomTabsCallback.Stub r6 = createCallbackWrapper(r4);
        if (r5 == null) goto L5;
        Bundle r1 = new Bundle();     // Catch: RemoteException -> L10
        r1.putParcelable(CustomTabsIntent.EXTRA_SESSION_ID, r5);     // Catch: RemoteException -> L10
        boolean r2 = this.mService.newSessionWithExtras(r6, r1);     // Catch: RemoteException -> L10
    L6:
        if (r2 == true) goto L9;
        return null;
    L9:
        return new CustomTabsSession(this.mService, r6, this.mServiceComponentName, r5);
    L5:
        r2 = this.mService.newSession(r6);     // Catch: RemoteException -> L10
    L13:
        return null;
    }

    public Bundle extraCommand(String r1, Bundle r2) {
        return this.mService.extraCommand(r1, r2);
    L4:
        return null;
    }

    private ICustomTabsCallback.Stub createCallbackWrapper(final CustomTabsCallback r2) {
        return new AnonymousClass3(this, r2);
    }

    public CustomTabsSession attachSession(CustomTabsSession.PendingSession r2) {
        return newSessionInternal(r2.getCallback(), r2.getId());
    }

    public static boolean isSetNetworkSupported(Context r1, String r2) {
        return packageHasCategory(r1, r2, CustomTabsService.CATEGORY_SET_NETWORK);
    }

    public static boolean isAuthTabSupported(Context r1, String r2) {
        return packageHasCategory(r1, r2, CustomTabsService.CATEGORY_AUTH_TAB);
    }

    public static boolean isEphemeralBrowsingSupported(Context r1, String r2) {
        return packageHasCategory(r1, r2, CustomTabsService.CATEGORY_EPHEMERAL_BROWSING);
    }

    private static boolean packageHasCategory(Context r2, String r3, String r4) {
        Iterator<ResolveInfo> r5 = r2.getPackageManager().queryIntentServices(new Intent(CustomTabsService.ACTION_CUSTOM_TABS_CONNECTION), 64).iterator();
    L4:
        if (r5.hasNext() == false) goto L15;
        ResolveInfo r0 = r5.next();
        ServiceInfo r1 = r0.serviceInfo;
        if (r1 == null) goto L4;
        if (r3.equals(r1.packageName) == false) goto L4;
        IntentFilter r6 = r0.filter;
        if (r6 == null) goto L4;
        if (r6.hasCategory(r4) == false) goto L4;
        return true;
    L15:
        return false;
    }
}
