package androidx.browser.customtabs;

import android.app.PendingIntent;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.support.customtabs.ICustomTabsCallback;

/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
public class CustomTabsSessionToken {
    private static final String TAG = "CustomTabsSessionToken";
    private final CustomTabsCallback mCallback;
    final ICustomTabsCallback mCallbackBinder;
    private final PendingIntent mSessionId;

    static class MockCallback extends ICustomTabsCallback.Stub {
        @Override // android.support.customtabs.ICustomTabsCallback.Stub, android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.support.customtabs.ICustomTabsCallback
        public void extraCallback(String r1, Bundle r2) {
        }

        @Override // android.support.customtabs.ICustomTabsCallback
        public Bundle extraCallbackWithResult(String r1, Bundle r2) {
            return null;
        }

        @Override // android.support.customtabs.ICustomTabsCallback
        public void onActivityLayout(int r1, int r2, int r3, int r4, int r5, Bundle r6) {
        }

        @Override // android.support.customtabs.ICustomTabsCallback
        public void onActivityResized(int r1, int r2, Bundle r3) {
        }

        @Override // android.support.customtabs.ICustomTabsCallback
        public void onMessageChannelReady(Bundle r1) {
        }

        @Override // android.support.customtabs.ICustomTabsCallback
        public void onMinimized(Bundle r1) {
        }

        @Override // android.support.customtabs.ICustomTabsCallback
        public void onNavigationEvent(int r1, Bundle r2) {
        }

        @Override // android.support.customtabs.ICustomTabsCallback
        public void onPostMessage(String r1, Bundle r2) {
        }

        @Override // android.support.customtabs.ICustomTabsCallback
        public void onRelationshipValidationResult(int r1, Uri r2, boolean r3, Bundle r4) {
        }

        @Override // android.support.customtabs.ICustomTabsCallback
        public void onUnminimized(Bundle r1) {
        }

        @Override // android.support.customtabs.ICustomTabsCallback
        public void onWarmupCompleted(Bundle r1) {
        }

        MockCallback() {
        }
    }

    public static CustomTabsSessionToken getSessionTokenFromIntent(Intent r3) {
        Bundle r0 = r3.getExtras();
        ICustomTabsCallback r1 = null;
        if (r0 != null) goto L5;
        return null;
    L5:
        IBinder r2 = r0.getBinder(CustomTabsIntent.EXTRA_SESSION);
        PendingIntent r4 = (PendingIntent) r3.getParcelableExtra(CustomTabsIntent.EXTRA_SESSION_ID);
        if (r2 != null) goto L9;
        if (r4 != null) goto L9;
        return null;
    L9:
        if (r2 == null) goto L13;
        r1 = ICustomTabsCallback.Stub.asInterface(r2);
    L13:
        return new CustomTabsSessionToken(r1, r4);
    }

    public static CustomTabsSessionToken createMockSessionTokenForTesting() {
        return new CustomTabsSessionToken(new MockCallback(), null);
    }

    CustomTabsSessionToken(ICustomTabsCallback r1, PendingIntent r2) {
        if (r1 != null) goto L8;
        if (r2 != null) goto L8;
        throw new IllegalStateException("CustomTabsSessionToken must have either a session id or a callback (or both).");
    L8:
        this.mCallbackBinder = r1;
        this.mSessionId = r2;
        if (r1 != null) goto L11;
        CustomTabsCallback r3 = null;
    L12:
        this.mCallback = r3;
        return;
    L11:
        r3 = new AnonymousClass1(this);
        goto L12
    }

    IBinder getCallbackBinder() {
        ICustomTabsCallback r0 = this.mCallbackBinder;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.asBinder();
    }

    private IBinder getCallbackBinderAssertNotNull() {
        ICustomTabsCallback r1 = this.mCallbackBinder;
        if (r1 == null) goto L7;
        return r1.asBinder();
    L7:
        throw new IllegalStateException("CustomTabSessionToken must have valid binder or pending session");
    }

    PendingIntent getId() {
        return this.mSessionId;
    }

    public boolean hasCallback() {
        if (this.mCallbackBinder == null) goto L6;
        return true;
    L6:
        return false;
    }

    public boolean hasId() {
        if (this.mSessionId == null) goto L6;
        return true;
    L6:
        return false;
    }

    public int hashCode() {
        PendingIntent r0 = this.mSessionId;
        if (r0 == null) goto L7;
        return r0.hashCode();
    L7:
        return getCallbackBinderAssertNotNull().hashCode();
    }

    public boolean equals(Object r6) {
        if ((r6 instanceof CustomTabsSessionToken) == true) goto L5;
        return false;
    L5:
        CustomTabsSessionToken r7 = (CustomTabsSessionToken) r6;
        PendingIntent r0 = r7.getId();
        PendingIntent r2 = this.mSessionId;
        boolean r3 = true;
        if (r2 != null) goto L8;
        boolean r4 = true;
    L9:
        if (r0 == null) goto L12;
        r3 = false;
    L12:
        if (r4 == r3) goto L14;
        return false;
    L14:
        if (r2 == null) goto L18;
        return r2.equals(r0);
    L18:
        return getCallbackBinderAssertNotNull().equals(r7.getCallbackBinderAssertNotNull());
    L8:
        r4 = false;
        goto L9
    }

    public CustomTabsCallback getCallback() {
        return this.mCallback;
    }

    public boolean isAssociatedWith(CustomTabsSession r1) {
        return r1.getBinder().equals(this.mCallbackBinder);
    }
}
