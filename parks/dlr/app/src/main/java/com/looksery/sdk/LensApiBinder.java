package com.looksery.sdk;

import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class LensApiBinder {
    private final SafeNativeBridge mNativeBridge;
    private final ConcurrentLinkedQueue<CallableTask> callableQueue = new ConcurrentLinkedQueue<>();
    private boolean canPushCallables = true;
    private final long mThreadId = Thread.currentThread().getId();

    public LensApiBinder(long j) {
        this.mNativeBridge = new SafeNativeBridge(j, new Runnable() { // from class: com.looksery.sdk.LensApiBinder.1
            @Override // java.lang.Runnable
            public void run() {
                LensApiBinder.this.checkThreading();
                LensApiBinder lensApiBinder = LensApiBinder.this;
                lensApiBinder.nativeRelease(lensApiBinder.getNativeHandle());
            }
        });
    }

    private void cancelPendingCallables() {
        while (true) {
            CallableTask callableTaskPoll = this.callableQueue.poll();
            if (callableTaskPoll == null) {
                return;
            }
            FutureTask futureTask = callableTaskPoll.futureTask;
            if (futureTask != null) {
                futureTask.cancel(false);
            }
            nativeDisposeDanglingCallableInternal(callableTaskPoll.callableHandle);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkThreading() {
        if (this.mThreadId != Thread.currentThread().getId()) {
            throw new IllegalStateException("This method must be called only from the Core Thread");
        }
    }

    private CallableTask createCallableTask(long j, final int i, final Object[] objArr, boolean z) {
        final long jNativeCopyCallableHandle = nativeCopyCallableHandle(j);
        Callable callable = new Callable() { // from class: com.looksery.sdk.LensApiBinder.2
            @Override // java.util.concurrent.Callable
            public Object call() {
                LensApiBinder lensApiBinder = LensApiBinder.this;
                return lensApiBinder.nativeCallMethodInternal(lensApiBinder.getNativeHandle(), jNativeCopyCallableHandle, i, objArr);
            }
        };
        return z ? new CallableTask(jNativeCopyCallableHandle, new FutureTask(callable)) : new CallableTask(jNativeCopyCallableHandle, callable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long getNativeHandle() {
        return this.mNativeBridge.getNativeHandle();
    }

    private native void nativeAddValue(long j, Object obj, String str);

    private native void nativeBindClass(long j, Class cls);

    private void nativeCallChecks() {
        if (this.mNativeBridge.isClosed()) {
            throw new IllegalStateException("LensApiBinder is already released");
        }
        checkThreading();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public native Object nativeCallMethodInternal(long j, long j2, int i, Object[] objArr);

    private native long nativeCopyCallableHandle(long j);

    private native void nativeDisposeDanglingCallableInternal(long j);

    /* JADX INFO: Access modifiers changed from: private */
    public native void nativeRelease(long j);

    private void processPendingCallables() throws Exception {
        while (true) {
            CallableTask callableTaskPoll = this.callableQueue.poll();
            if (callableTaskPoll == null) {
                return;
            }
            FutureTask futureTask = callableTaskPoll.futureTask;
            if (futureTask != null) {
                futureTask.run();
            } else {
                callableTaskPoll.callable.call();
            }
            nativeDisposeDanglingCallableInternal(callableTaskPoll.callableHandle);
        }
    }

    private void release() {
        synchronized (LensApiBinder.class) {
            this.canPushCallables = false;
        }
        cancelPendingCallables();
        this.mNativeBridge.close();
    }

    public void addValue(Object obj, String str) {
        nativeCallChecks();
        nativeAddValue(getNativeHandle(), obj, str);
    }

    public void bindClass(Class cls) {
        nativeCallChecks();
        nativeBindClass(getNativeHandle(), cls);
    }

    public void callMethodInternal(long j, int i, Object[] objArr) {
        synchronized (LensApiBinder.class) {
            try {
                if (this.canPushCallables) {
                    this.callableQueue.add(createCallableTask(j, i, objArr, false));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public Future callMethodWithFutureInternal(long j, int i, Object[] objArr) {
        synchronized (LensApiBinder.class) {
            try {
                if (!this.canPushCallables) {
                    FutureTask futureTask = new FutureTask(new Callable() { // from class: com.looksery.sdk.LensApiBinder.3
                        @Override // java.util.concurrent.Callable
                        public Object call() {
                            return null;
                        }
                    });
                    futureTask.cancel(false);
                    return futureTask;
                }
                CallableTask callableTaskCreateCallableTask = createCallableTask(j, i, objArr, true);
                this.callableQueue.add(callableTaskCreateCallableTask);
                return callableTaskCreateCallableTask.futureTask;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void disposeDanglingCallableInternal(long j) {
        checkThreading();
        nativeDisposeDanglingCallableInternal(j);
    }

    public static final class CallableTask {
        final Callable callable;
        final long callableHandle;
        final FutureTask futureTask;

        public CallableTask(long j, Callable callable) {
            this.callableHandle = j;
            this.callable = callable;
            this.futureTask = null;
        }

        public CallableTask(long j, FutureTask futureTask) {
            this.callableHandle = j;
            this.callable = null;
            this.futureTask = futureTask;
        }
    }
}
