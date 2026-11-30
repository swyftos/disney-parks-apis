package androidx.browser.trusted;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.support.customtabs.trusted.ITrustedWebActivityService;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
class ConnectionHolder implements ServiceConnection {
    private static final int STATE_AWAITING_CONNECTION = 0;
    private static final int STATE_CANCELLED = 3;
    private static final int STATE_CONNECTED = 1;
    private static final int STATE_DISCONNECTED = 2;
    private Exception mCancellationException;
    private final Runnable mCloseRunnable;
    private List<CallbackToFutureAdapter.Completer<TrustedWebActivityServiceConnection>> mCompleters;
    private TrustedWebActivityServiceConnection mService;
    private int mState;
    private final WrapperFactory mWrapperFactory;

    static class WrapperFactory {
        WrapperFactory() {
        }

        TrustedWebActivityServiceConnection create(ComponentName r1, IBinder r2) {
            return new TrustedWebActivityServiceConnection(ITrustedWebActivityService.Stub.asInterface(r2), r1);
        }
    }

    ConnectionHolder(Runnable r2) {
        this(r2, new WrapperFactory());
    }

    ConnectionHolder(Runnable r2, WrapperFactory r3) {
        this.mState = 0;
        this.mCompleters = new ArrayList();
        this.mCloseRunnable = r2;
        this.mWrapperFactory = r3;
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName r2, IBinder r3) {
        this.mService = this.mWrapperFactory.create(r2, r3);
        Iterator<CallbackToFutureAdapter.Completer<TrustedWebActivityServiceConnection>> r4 = this.mCompleters.iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        r4.next().set(this.mService);
        goto L4
    L6:
        this.mCompleters.clear();
        this.mState = 1;
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName r1) {
        this.mService = null;
        this.mCloseRunnable.run();
        this.mState = 2;
    }

    public void cancel(Exception r3) {
        Iterator<CallbackToFutureAdapter.Completer<TrustedWebActivityServiceConnection>> r0 = this.mCompleters.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().setException(r3);
        goto L4
    L6:
        this.mCompleters.clear();
        this.mCloseRunnable.run();
        this.mState = 3;
        this.mCancellationException = r3;
    }

    public ListenableFuture<TrustedWebActivityServiceConnection> getServiceWrapper() {
        return CallbackToFutureAdapter.getFuture(new ConnectionHolder$$ExternalSyntheticLambda0(this));
    }

    /* JADX INFO: renamed from: lambda$getServiceWrapper$0$androidx-browser-trusted-ConnectionHolder, reason: not valid java name */
    /* synthetic */ Object m65xa48efda8(CallbackToFutureAdapter.Completer r3) throws Exception {
        int r0 = this.mState;
        if (r0 != 0) goto L5;
        this.mCompleters.add(r3);
    L23:
        return "ConnectionHolder, state = " + this.mState;
    L5:
        if (r0 != 1) goto L7;
        TrustedWebActivityServiceConnection r1 = this.mService;
        if (r1 == null) goto L20;
        r3.set(r1);
        goto L23
    L20:
        throw new IllegalStateException("ConnectionHolder state is incorrect.");
    L7:
        if (r0 == 2) goto L15;
        if (r0 == 3) goto L13;
        throw new IllegalStateException("Connection state is invalid");
    L13:
        throw this.mCancellationException;
    L15:
        throw new IllegalStateException("Service has been disconnected.");
    }
}
