package androidx.browser.auth;

import android.app.PendingIntent;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.support.customtabs.IAuthTabCallback;
import androidx.browser.customtabs.CustomTabsIntent;
import androidx.core.content.IntentCompat;

/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
public final class AuthTabSessionToken {
    private static final String TAG = "AuthTabSessionToken";
    private final AuthTabCallback mCallback;
    private final IAuthTabCallback mCallbackBinder;
    private final PendingIntent mSessionId;

    static class MockCallback extends IAuthTabCallback.Stub {
        @Override // android.support.customtabs.IAuthTabCallback
        public void onExtraCallback(String r1, Bundle r2) throws RemoteException {
        }

        @Override // android.support.customtabs.IAuthTabCallback
        public void onNavigationEvent(int r1, Bundle r2) throws RemoteException {
        }

        @Override // android.support.customtabs.IAuthTabCallback
        public void onWarmupCompleted(Bundle r1) throws RemoteException {
        }

        MockCallback() {
        }

        @Override // android.support.customtabs.IAuthTabCallback
        public Bundle onExtraCallbackWithResult(String r1, Bundle r2) throws RemoteException {
            return Bundle.EMPTY;
        }
    }

    static /* synthetic */ IAuthTabCallback access$000(AuthTabSessionToken r0) {
        return r0.mCallbackBinder;
    }

    public AuthTabSessionToken(IAuthTabCallback r1, PendingIntent r2) {
        if (r1 != null) goto L8;
        if (r2 != null) goto L8;
        throw new IllegalStateException("AuthTabSessionToken must have either a session id or a callback (or both).");
    L8:
        this.mCallbackBinder = r1;
        this.mSessionId = r2;
        if (r1 != null) goto L11;
        AuthTabCallback r3 = null;
    L12:
        this.mCallback = r3;
        return;
    L11:
        r3 = new AnonymousClass1(this);
        goto L12
    }

    public static AuthTabSessionToken createSessionTokenFromIntent(Intent r4) {
        Bundle r0 = r4.getExtras();
        IAuthTabCallback r1 = null;
        if (r0 != null) goto L5;
        return null;
    L5:
        IBinder r2 = r0.getBinder(CustomTabsIntent.EXTRA_SESSION);
        PendingIntent r5 = (PendingIntent) IntentCompat.getParcelableExtra(r4, CustomTabsIntent.EXTRA_SESSION_ID, PendingIntent.class);
        if (r2 != null) goto L9;
        if (r5 != null) goto L9;
        return null;
    L9:
        if (r2 == null) goto L13;
        r1 = IAuthTabCallback.Stub.asInterface(r2);
    L13:
        return new AuthTabSessionToken(r1, r5);
    }

    public AuthTabCallback getCallback() {
        return this.mCallback;
    }

    public IBinder getCallbackBinder() {
        IAuthTabCallback r0 = this.mCallbackBinder;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.asBinder();
    }

    public PendingIntent getId() {
        return this.mSessionId;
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
        if ((r6 instanceof AuthTabSessionToken) == true) goto L5;
        return false;
    L5:
        AuthTabSessionToken r7 = (AuthTabSessionToken) r6;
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

    private IBinder getCallbackBinderAssertNotNull() {
        IAuthTabCallback r1 = this.mCallbackBinder;
        if (r1 == null) goto L7;
        return r1.asBinder();
    L7:
        throw new IllegalStateException("AuthTabSessionToken must have valid binder or pending session");
    }

    public boolean isAssociatedWith(AuthTabSession r1) {
        return r1.getBinder().equals(this.mCallbackBinder);
    }
}
