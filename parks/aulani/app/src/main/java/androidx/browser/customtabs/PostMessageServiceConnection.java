package androidx.browser.customtabs;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.support.customtabs.ICustomTabsCallback;
import android.support.customtabs.IPostMessageService;
import android.util.Log;

/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
public abstract class PostMessageServiceConnection implements PostMessageBackend, ServiceConnection {
    private static final String TAG = "PostMessageServConn";
    private final Object mLock;
    private boolean mMessageChannelCreated;
    private String mPackageName;
    private IPostMessageService mService;
    private final ICustomTabsCallback mSessionBinder;

    public void onPostMessageServiceDisconnected() {
    }

    public PostMessageServiceConnection(CustomTabsSessionToken r2) {
        this.mLock = new Object();
        IBinder r3 = r2.getCallbackBinder();
        if (r3 == null) goto L7;
        this.mSessionBinder = ICustomTabsCallback.Stub.asInterface(r3);
        return;
    L7:
        throw new IllegalArgumentException("Provided session must have binder.");
    }

    public void setPackageName(String r1) {
        this.mPackageName = r1;
    }

    public boolean bindSessionToPostMessageService(Context r3, String r4) {
        Intent r0 = new Intent();
        r0.setClassName(r4, PostMessageService.class.getName());
        boolean r2 = r3.bindService(r0, this, 1);
        if (r2 == true) goto L5;
        Log.w(TAG, "Could not bind to PostMessageService in client.");
    L5:
        return r2;
    }

    public boolean bindSessionToPostMessageService(Context r2) {
        String r0 = this.mPackageName;
        if (r0 == null) goto L7;
        return bindSessionToPostMessageService(r2, r0);
    L7:
        throw new IllegalStateException("setPackageName must be called before bindSessionToPostMessageService.");
    }

    private boolean isBoundToService() {
        if (this.mService == null) goto L6;
        return true;
    L6:
        return false;
    }

    public void unbindFromContext(Context r2) {
        if (isBoundToService() == false) goto L6;
        r2.unbindService(this);
        this.mService = null;
        return;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName r1, IBinder r2) {
        this.mService = IPostMessageService.Stub.asInterface(r2);
        onPostMessageServiceConnected();
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName r1) {
        this.mService = null;
        onPostMessageServiceDisconnected();
    }

    @Override // androidx.browser.customtabs.PostMessageBackend
    public final boolean onNotifyMessageChannelReady(Bundle r1) {
        return notifyMessageChannelReady(r1);
    }

    public final boolean notifyMessageChannelReady(Bundle r2) {
        this.mMessageChannelCreated = true;
        return notifyMessageChannelReadyInternal(r2);
    }

    private boolean notifyMessageChannelReadyInternal(Bundle r4) {
        if (this.mService != null) goto L5;
        return false;
    L5:
        Object r0 = this.mLock;
        monitor-enter(r0);
        this.mService.onMessageChannelReady(this.mSessionBinder, r4);     // Catch: Throwable -> L11 RemoteException -> L13
        monitor-exit(r0);     // Catch: Throwable -> L11
        return true;
    L11:
        th = move-exception;
        throw th;
    L14:
        return false;
    }

    @Override // androidx.browser.customtabs.PostMessageBackend
    public final boolean onPostMessage(String r1, Bundle r2) {
        return postMessage(r1, r2);
    }

    public final boolean postMessage(String r4, Bundle r5) {
        if (this.mService != null) goto L5;
        return false;
    L5:
        Object r0 = this.mLock;
        monitor-enter(r0);
        this.mService.onPostMessage(this.mSessionBinder, r4, r5);     // Catch: Throwable -> L11 RemoteException -> L13
        monitor-exit(r0);     // Catch: Throwable -> L11
        return true;
    L11:
        th = move-exception;
        throw th;
    L14:
        return false;
    }

    @Override // androidx.browser.customtabs.PostMessageBackend
    public void onDisconnectChannel(Context r1) {
        unbindFromContext(r1);
    }

    public void onPostMessageServiceConnected() {
        if (this.mMessageChannelCreated == false) goto L6;
        notifyMessageChannelReadyInternal(null);
        return;
    }

    public void cleanup(Context r2) {
        if (isBoundToService() == false) goto L6;
        unbindFromContext(r2);
        return;
    }
}
