package androidx.browser.customtabs;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.RemoteException;
import android.support.customtabs.IAuthTabCallback;
import android.support.customtabs.ICustomTabsCallback;
import android.support.customtabs.ICustomTabsService;
import android.support.customtabs.IEngagementSignalsCallback;
import android.widget.RemoteViews;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
public final class CustomTabsSession {
    private static final String TAG = "CustomTabsSession";
    static final String TARGET_ORIGIN_KEY = "target_origin";
    private final ICustomTabsCallback mCallback;
    private final ComponentName mComponentName;
    private final PendingIntent mId;
    private final Object mLock;
    private final ICustomTabsService mService;

    /* JADX INFO: renamed from: androidx.browser.customtabs.CustomTabsSession$1, reason: invalid class name */
    class AnonymousClass1 extends IEngagementSignalsCallback.Stub {
        private final Handler mHandler;
        final /* synthetic */ CustomTabsSession this$0;
        final /* synthetic */ EngagementSignalsCallback val$callback;

        AnonymousClass1(CustomTabsSession r1, EngagementSignalsCallback r2) {
            this.this$0 = r1;
            this.val$callback = r2;
            this.mHandler = new Handler(Looper.getMainLooper());
        }

        static /* synthetic */ void lambda$onVerticalScrollEvent$0(EngagementSignalsCallback r0, boolean r1, Bundle r2) {
            r0.onVerticalScrollEvent(r1, r2);
        }

        @Override // android.support.customtabs.IEngagementSignalsCallback
        public void onVerticalScrollEvent(final boolean r3, final Bundle r4) {
            Handler r0 = this.mHandler;
            final EngagementSignalsCallback r2 = this.val$callback;
            r0.post(new CustomTabsSession$1$$ExternalSyntheticLambda2(r2, r3, r4));
        }

        static /* synthetic */ void lambda$onGreatestScrollPercentageIncreased$1(EngagementSignalsCallback r0, int r1, Bundle r2) {
            r0.onGreatestScrollPercentageIncreased(r1, r2);
        }

        @Override // android.support.customtabs.IEngagementSignalsCallback
        public void onGreatestScrollPercentageIncreased(final int r3, final Bundle r4) {
            Handler r0 = this.mHandler;
            final EngagementSignalsCallback r2 = this.val$callback;
            r0.post(new CustomTabsSession$1$$ExternalSyntheticLambda1(r2, r3, r4));
        }

        static /* synthetic */ void lambda$onSessionEnded$2(EngagementSignalsCallback r0, boolean r1, Bundle r2) {
            r0.onSessionEnded(r1, r2);
        }

        @Override // android.support.customtabs.IEngagementSignalsCallback
        public void onSessionEnded(final boolean r3, final Bundle r4) {
            Handler r0 = this.mHandler;
            final EngagementSignalsCallback r2 = this.val$callback;
            r0.post(new CustomTabsSession$1$$ExternalSyntheticLambda0(r2, r3, r4));
        }
    }

    /* JADX INFO: renamed from: androidx.browser.customtabs.CustomTabsSession$2, reason: invalid class name */
    class AnonymousClass2 extends IEngagementSignalsCallback.Stub {
        private final Executor mExecutor;
        final /* synthetic */ CustomTabsSession this$0;
        final /* synthetic */ EngagementSignalsCallback val$callback;
        final /* synthetic */ Executor val$executor;

        AnonymousClass2(CustomTabsSession r1, Executor r2, EngagementSignalsCallback r3) {
            this.this$0 = r1;
            this.val$executor = r2;
            this.val$callback = r3;
            this.mExecutor = r2;
        }

        @Override // android.support.customtabs.IEngagementSignalsCallback
        public void onVerticalScrollEvent(final boolean r5, final Bundle r6) {
            long r0 = Binder.clearCallingIdentity();
            Executor r2 = this.mExecutor;     // Catch: Throwable -> L6
            final EngagementSignalsCallback r4 = this.val$callback;     // Catch: Throwable -> L6
            r2.execute(new CustomTabsSession$2$$ExternalSyntheticLambda0(r4, r5, r6));     // Catch: Throwable -> L6
            Binder.restoreCallingIdentity(r0);
            return;
        L6:
            th = move-exception;
            Binder.restoreCallingIdentity(r0);
            throw th;
        }

        static /* synthetic */ void lambda$onVerticalScrollEvent$0(EngagementSignalsCallback r0, boolean r1, Bundle r2) {
            r0.onVerticalScrollEvent(r1, r2);
        }

        @Override // android.support.customtabs.IEngagementSignalsCallback
        public void onGreatestScrollPercentageIncreased(final int r5, final Bundle r6) {
            long r0 = Binder.clearCallingIdentity();
            Executor r2 = this.mExecutor;     // Catch: Throwable -> L6
            final EngagementSignalsCallback r4 = this.val$callback;     // Catch: Throwable -> L6
            r2.execute(new CustomTabsSession$2$$ExternalSyntheticLambda1(r4, r5, r6));     // Catch: Throwable -> L6
            Binder.restoreCallingIdentity(r0);
            return;
        L6:
            th = move-exception;
            Binder.restoreCallingIdentity(r0);
            throw th;
        }

        static /* synthetic */ void lambda$onGreatestScrollPercentageIncreased$1(EngagementSignalsCallback r0, int r1, Bundle r2) {
            r0.onGreatestScrollPercentageIncreased(r1, r2);
        }

        @Override // android.support.customtabs.IEngagementSignalsCallback
        public void onSessionEnded(final boolean r5, final Bundle r6) {
            long r0 = Binder.clearCallingIdentity();
            Executor r2 = this.mExecutor;     // Catch: Throwable -> L6
            final EngagementSignalsCallback r4 = this.val$callback;     // Catch: Throwable -> L6
            r2.execute(new CustomTabsSession$2$$ExternalSyntheticLambda2(r4, r5, r6));     // Catch: Throwable -> L6
            Binder.restoreCallingIdentity(r0);
            return;
        L6:
            th = move-exception;
            Binder.restoreCallingIdentity(r0);
            throw th;
        }

        static /* synthetic */ void lambda$onSessionEnded$2(EngagementSignalsCallback r0, boolean r1, Bundle r2) {
            r0.onSessionEnded(r1, r2);
        }
    }

    static class MockSession extends ICustomTabsService.Stub {
        @Override // android.support.customtabs.ICustomTabsService
        public Bundle extraCommand(String r1, Bundle r2) throws RemoteException {
            return null;
        }

        @Override // android.support.customtabs.ICustomTabsService
        public boolean isEngagementSignalsApiAvailable(ICustomTabsCallback r1, Bundle r2) throws RemoteException {
            return false;
        }

        @Override // android.support.customtabs.ICustomTabsService
        public boolean mayLaunchUrl(ICustomTabsCallback r1, Uri r2, Bundle r3, List<Bundle> r4) throws RemoteException {
            return false;
        }

        @Override // android.support.customtabs.ICustomTabsService
        public boolean newAuthTabSession(IAuthTabCallback r1, Bundle r2) throws RemoteException {
            return false;
        }

        @Override // android.support.customtabs.ICustomTabsService
        public boolean newSession(ICustomTabsCallback r1) throws RemoteException {
            return false;
        }

        @Override // android.support.customtabs.ICustomTabsService
        public boolean newSessionWithExtras(ICustomTabsCallback r1, Bundle r2) throws RemoteException {
            return false;
        }

        @Override // android.support.customtabs.ICustomTabsService
        public int postMessage(ICustomTabsCallback r1, String r2, Bundle r3) throws RemoteException {
            return 0;
        }

        @Override // android.support.customtabs.ICustomTabsService
        public void prefetch(ICustomTabsCallback r1, Uri r2, Bundle r3) throws RemoteException {
        }

        @Override // android.support.customtabs.ICustomTabsService
        public void prefetchWithMultipleUrls(ICustomTabsCallback r1, List<Uri> r2, Bundle r3) throws RemoteException {
        }

        @Override // android.support.customtabs.ICustomTabsService
        public boolean receiveFile(ICustomTabsCallback r1, Uri r2, int r3, Bundle r4) throws RemoteException {
            return false;
        }

        @Override // android.support.customtabs.ICustomTabsService
        public boolean requestPostMessageChannel(ICustomTabsCallback r1, Uri r2) throws RemoteException {
            return false;
        }

        @Override // android.support.customtabs.ICustomTabsService
        public boolean requestPostMessageChannelWithExtras(ICustomTabsCallback r1, Uri r2, Bundle r3) throws RemoteException {
            return false;
        }

        @Override // android.support.customtabs.ICustomTabsService
        public boolean setEngagementSignalsCallback(ICustomTabsCallback r1, IBinder r2, Bundle r3) throws RemoteException {
            return false;
        }

        @Override // android.support.customtabs.ICustomTabsService
        public boolean updateVisuals(ICustomTabsCallback r1, Bundle r2) throws RemoteException {
            return false;
        }

        @Override // android.support.customtabs.ICustomTabsService
        public boolean validateRelationship(ICustomTabsCallback r1, int r2, Uri r3, Bundle r4) throws RemoteException {
            return false;
        }

        @Override // android.support.customtabs.ICustomTabsService
        public boolean warmup(long r1) throws RemoteException {
            return false;
        }

        MockSession() {
        }
    }

    public static class PendingSession {
        private final CustomTabsCallback mCallback;
        private final PendingIntent mId;

        PendingSession(CustomTabsCallback r1, PendingIntent r2) {
            this.mCallback = r1;
            this.mId = r2;
        }

        PendingIntent getId() {
            return this.mId;
        }

        CustomTabsCallback getCallback() {
            return this.mCallback;
        }
    }

    public static CustomTabsSession createMockSessionForTesting(ComponentName r4) {
        return new CustomTabsSession(new MockSession(), new CustomTabsSessionToken.MockCallback(), r4, null);
    }

    CustomTabsSession(ICustomTabsService r2, ICustomTabsCallback r3, ComponentName r4, PendingIntent r5) {
        this.mLock = new Object();
        this.mService = r2;
        this.mCallback = r3;
        this.mComponentName = r4;
        this.mId = r5;
    }

    public boolean mayLaunchUrl(Uri r2, Bundle r3, List<Bundle> r4) {
        Bundle r5 = createBundleWithId(r3);
        return this.mService.mayLaunchUrl(this.mCallback, r2, r5, r4);
    L5:
        return false;
    }

    public void prefetch(Uri r2, PrefetchOptions r3) {
        Bundle r4 = createBundleWithId(r3.toBundle());
        this.mService.prefetch(this.mCallback, r2, r4);     // Catch: RemoteException -> L5
        return;
    }

    public void prefetch(List<Uri> r2, PrefetchOptions r3) {
        Bundle r4 = createBundleWithId(r3.toBundle());
        this.mService.prefetchWithMultipleUrls(this.mCallback, r2, r4);     // Catch: RemoteException -> L5
        return;
    }

    public boolean setActionButton(Bitmap r3, String r4) {
        Bundle r0 = new Bundle();
        r0.putParcelable(CustomTabsIntent.KEY_ICON, r3);
        r0.putString(CustomTabsIntent.KEY_DESCRIPTION, r4);
        Bundle r5 = new Bundle();
        r5.putBundle(CustomTabsIntent.EXTRA_ACTION_BUTTON_BUNDLE, r0);
        addIdToBundle(r0);
        return this.mService.updateVisuals(this.mCallback, r5);
    L5:
        return false;
    }

    public boolean setSecondaryToolbarViews(RemoteViews r3, int[] r4, PendingIntent r5) {
        Bundle r0 = new Bundle();
        r0.putParcelable(CustomTabsIntent.EXTRA_REMOTEVIEWS, r3);
        r0.putIntArray(CustomTabsIntent.EXTRA_REMOTEVIEWS_VIEW_IDS, r4);
        r0.putParcelable(CustomTabsIntent.EXTRA_REMOTEVIEWS_PENDINGINTENT, r5);
        addIdToBundle(r0);
        return this.mService.updateVisuals(this.mCallback, r0);
    L5:
        return false;
    }

    public boolean setSecondaryToolbarSwipeUpGesture(PendingIntent r3) {
        Bundle r0 = new Bundle();
        r0.putParcelable(CustomTabsIntent.EXTRA_SECONDARY_TOOLBAR_SWIPE_UP_GESTURE, r3);
        addIdToBundle(r0);
        return this.mService.updateVisuals(this.mCallback, r0);
    L5:
        return false;
    }

    @Deprecated
    public boolean setToolbarItem(int r3, Bitmap r4, String r5) {
        Bundle r0 = new Bundle();
        r0.putInt(CustomTabsIntent.KEY_ID, r3);
        r0.putParcelable(CustomTabsIntent.KEY_ICON, r4);
        r0.putString(CustomTabsIntent.KEY_DESCRIPTION, r5);
        Bundle r6 = new Bundle();
        r6.putBundle(CustomTabsIntent.EXTRA_ACTION_BUTTON_BUNDLE, r0);
        addIdToBundle(r6);
        return this.mService.updateVisuals(this.mCallback, r6);
    L5:
        return false;
    }

    public boolean requestPostMessageChannel(Uri r3) {
        return requestPostMessageChannel(r3, null, new Bundle());
    }

    public boolean requestPostMessageChannel(Uri r1, Uri r2, Bundle r3) {
        Bundle r4 = createPostMessageExtraBundle(r2);     // Catch: RemoteException -> L8
        if (r4 == null) goto L7;
        r3.putAll(r4);     // Catch: RemoteException -> L8
        return this.mService.requestPostMessageChannelWithExtras(this.mCallback, r1, r3);
    L7:
        return this.mService.requestPostMessageChannel(this.mCallback, r1);
    L8:
        return false;
    }

    public int postMessage(String r3, Bundle r4) {
        Bundle r5 = createBundleWithId(r4);
        Object r0 = this.mLock;
        monitor-enter(r0);
        int r2 = this.mService.postMessage(this.mCallback, r3, r5);     // Catch: Throwable -> L7 RemoteException -> L9
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r2;
    L7:
        th = move-exception;
        throw th;
    L10:
        return -2;
    }

    public boolean validateRelationship(int r3, Uri r4, Bundle r5) {
        if (r3 >= 1) goto L5;
    L10:
        return false;
    L5:
        if (r3 > 2) goto L10;
        Bundle r6 = createBundleWithId(r5);
        return this.mService.validateRelationship(this.mCallback, r3, r4, r6);
    }

    public boolean receiveFile(Uri r2, int r3, Bundle r4) {
        Bundle r5 = createBundleWithId(r4);
        return this.mService.receiveFile(this.mCallback, r2, r3, r5);
    L5:
        return false;
    }

    public boolean isEngagementSignalsApiAvailable(Bundle r2) throws RemoteException {
        Bundle r3 = createBundleWithId(r2);
        return this.mService.isEngagementSignalsApiAvailable(this.mCallback, r3);
    L5:
        e = move-exception;
        throw new UnsupportedOperationException("This method isn't supported by the Custom Tabs implementation.", e);
    }

    public boolean setEngagementSignalsCallback(EngagementSignalsCallback r2, Bundle r3) throws RemoteException {
        Bundle r4 = createBundleWithId(r3);
        IEngagementSignalsCallback.Stub r5 = createEngagementSignalsCallbackWrapper(r2);
        return this.mService.setEngagementSignalsCallback(this.mCallback, r5.asBinder(), r4);
    L5:
        e = move-exception;
        throw new UnsupportedOperationException("This method isn't supported by the Custom Tabs implementation.", e);
    }

    private IEngagementSignalsCallback.Stub createEngagementSignalsCallbackWrapper(EngagementSignalsCallback r2) {
        return new AnonymousClass1(this, r2);
    }

    public boolean setEngagementSignalsCallback(Executor r1, EngagementSignalsCallback r2, Bundle r3) throws RemoteException {
        Bundle r4 = createBundleWithId(r3);
        IEngagementSignalsCallback.Stub r5 = createEngagementSignalsCallbackWrapper(r2, r1);
        return this.mService.setEngagementSignalsCallback(this.mCallback, r5.asBinder(), r4);
    L5:
        e = move-exception;
        throw new UnsupportedOperationException("This method isn't supported by the Custom Tabs implementation.", e);
    }

    private IEngagementSignalsCallback.Stub createEngagementSignalsCallbackWrapper(EngagementSignalsCallback r2, Executor r3) {
        return new AnonymousClass2(this, r3, r2);
    }

    private Bundle createPostMessageExtraBundle(Uri r3) {
        Bundle r0 = new Bundle();
        if (r3 == null) goto L6;
        r0.putParcelable(TARGET_ORIGIN_KEY, r3);
    L6:
        if (this.mId == null) goto L9;
        addIdToBundle(r0);
    L9:
        if (r0.isEmpty() == false) goto L12;
        return null;
    L12:
        return r0;
    }

    private Bundle createBundleWithId(Bundle r2) {
        Bundle r0 = new Bundle();
        if (r2 == null) goto L5;
        r0.putAll(r2);
    L5:
        addIdToBundle(r0);
        return r0;
    }

    private void addIdToBundle(Bundle r2) {
        PendingIntent r1 = this.mId;
        if (r1 == null) goto L6;
        r2.putParcelable(CustomTabsIntent.EXTRA_SESSION_ID, r1);
        return;
    }

    IBinder getBinder() {
        return this.mCallback.asBinder();
    }

    ComponentName getComponentName() {
        return this.mComponentName;
    }

    PendingIntent getId() {
        return this.mId;
    }
}
