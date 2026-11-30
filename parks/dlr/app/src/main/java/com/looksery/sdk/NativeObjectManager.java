package com.looksery.sdk;

import android.os.Process;
import java.io.Closeable;
import java.lang.ref.PhantomReference;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
final class NativeObjectManager {
    private static final long LOCK_TIMEOUT_SECONDS = 5;
    private static final String THREAD_NAME = "LookseryNativeObjectManager";
    private static final int THREAD_PRIORITY_OBJECT_TRACKING = 12;
    private final ReentrantLock lock;
    private final ReferenceQueue<Object> referenceQueue;
    private final ConcurrentHashMap<NativeObjectWrapper, Boolean> references;
    private final ConcurrentHashMap<String, Integer> subscribedTags;
    private Thread thread;

    public static class Holder {
        static final NativeObjectManager INSTANCE = new NativeObjectManager();

        private Holder() {
        }
    }

    public static class NativeObjectWrapper extends PhantomReference<Object> {
        private final Runnable release;

        public NativeObjectWrapper(Object obj, Runnable runnable, ReferenceQueue<? super Object> referenceQueue) {
            super(obj, referenceQueue);
            this.release = runnable;
        }

        public void cleanup() {
            this.release.run();
        }
    }

    public static void register(String str, Object obj, Runnable runnable) {
        NativeObjectManager nativeObjectManager = Holder.INSTANCE;
        if (nativeObjectManager.subscribedTags.containsKey(str)) {
            nativeObjectManager.references.put(new NativeObjectWrapper(obj, runnable, nativeObjectManager.referenceQueue), Boolean.TRUE);
        } else {
            throw new IllegalStateException("Please call NativeObjectManager#startTrackingFor before registering objects with tag = " + str);
        }
    }

    private void start(String str) {
        try {
            if (this.lock.tryLock(LOCK_TIMEOUT_SECONDS, TimeUnit.SECONDS)) {
                try {
                    Integer num = this.subscribedTags.get(str);
                    if (num == null) {
                        this.subscribedTags.put(str, 1);
                    } else {
                        this.subscribedTags.put(str, Integer.valueOf(num.intValue() + 1));
                    }
                    startThreadIfNeeded();
                } finally {
                    this.lock.unlock();
                }
            }
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
    }

    private void startThreadIfNeeded() {
        Thread thread = this.thread;
        if (thread == null || thread.isInterrupted()) {
            Thread thread2 = new Thread(THREAD_NAME) { // from class: com.looksery.sdk.NativeObjectManager.1
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    Process.setThreadPriority(12);
                    while (true) {
                        try {
                            Reference referenceRemove = NativeObjectManager.this.referenceQueue.remove();
                            if (referenceRemove == null) {
                                return;
                            }
                            NativeObjectWrapper nativeObjectWrapper = (NativeObjectWrapper) referenceRemove;
                            if (((Boolean) NativeObjectManager.this.references.remove(nativeObjectWrapper)).booleanValue()) {
                                try {
                                    nativeObjectWrapper.cleanup();
                                } catch (Exception unused) {
                                }
                            }
                            if (NativeObjectManager.this.references.isEmpty() && NativeObjectManager.this.lock.tryLock(NativeObjectManager.LOCK_TIMEOUT_SECONDS, TimeUnit.SECONDS)) {
                                try {
                                    if (NativeObjectManager.this.subscribedTags.isEmpty()) {
                                        Thread.currentThread().interrupt();
                                        NativeObjectManager.this.thread = null;
                                        NativeObjectManager.this.lock.unlock();
                                        return;
                                    }
                                    NativeObjectManager.this.lock.unlock();
                                } catch (Throwable th) {
                                    NativeObjectManager.this.lock.unlock();
                                    throw th;
                                }
                            }
                        } catch (InterruptedException unused2) {
                            Thread.currentThread().interrupt();
                            return;
                        }
                    }
                }
            };
            this.thread = thread2;
            thread2.start();
        }
    }

    public static Closeable startTrackingFor(final String str) {
        Holder.INSTANCE.start(str);
        return new Closeable() { // from class: com.looksery.sdk.NativeObjectManager.2
            private volatile boolean closed = false;

            @Override // java.io.Closeable, java.lang.AutoCloseable
            public void close() {
                boolean z = this.closed;
                this.closed = true;
                if (z) {
                    return;
                }
                Holder.INSTANCE.stop(str);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void stop(String str) {
        try {
            if (this.lock.tryLock(LOCK_TIMEOUT_SECONDS, TimeUnit.SECONDS)) {
                try {
                    int iIntValue = this.subscribedTags.get(str).intValue() - 1;
                    if (iIntValue == 0) {
                        this.subscribedTags.remove(str);
                    } else {
                        this.subscribedTags.put(str, Integer.valueOf(iIntValue));
                    }
                } finally {
                    this.lock.unlock();
                }
            }
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
    }

    private NativeObjectManager() {
        this.referenceQueue = new ReferenceQueue<>();
        this.references = new ConcurrentHashMap<>();
        this.subscribedTags = new ConcurrentHashMap<>();
        this.lock = new ReentrantLock();
    }
}
