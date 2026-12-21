package com.couchbase.lite.internal.exec;

import com.couchbase.lite.CouchbaseLiteError;
import com.couchbase.lite.LogDomain;
import com.couchbase.lite.internal.logging.Log;
import com.couchbase.lite.internal.utils.ClassUtils;
import com.couchbase.lite.internal.utils.Fn;
import java.lang.ref.PhantomReference;
import java.lang.ref.ReferenceQueue;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: Cleaner.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
class CleanerImpl {
    private static final LogDomain LOG = LogDomain.DATABASE;
    private final String cleanerName;
    private CleanerThread cleanerThread;
    private int maxSize;
    private int minSize;
    private int threadId;
    private final int timeoutMs;
    private final Object lock = new Object();
    private final AtomicBoolean shouldStop = new AtomicBoolean();
    private final Set<CleanableRef> alive = new HashSet();
    private final ReferenceQueue<Object> zombies = new ReferenceQueue<>();

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: Cleaner.java */
    final class CleanerThread extends Thread {
        private final AtomicLong runtime;

        CleanerThread(String str) {
            super(str);
            this.runtime = new AtomicLong();
            setPriority(8);
            setDaemon(true);
        }

        @Override // java.lang.Thread
        public Thread.UncaughtExceptionHandler getUncaughtExceptionHandler() {
            return new Thread.UncaughtExceptionHandler() { // from class: com.couchbase.lite.internal.exec.CleanerImpl$CleanerThread$$ExternalSyntheticLambda0
                @Override // java.lang.Thread.UncaughtExceptionHandler
                public final void uncaughtException(Thread thread, Throwable th) {
                    CleanerImpl.CleanerThread.m474$r8$lambda$TIXw7EYm90NZjVkD6fr8qCBN88(this.f$0, thread, th);
                }
            };
        }

        /* JADX INFO: renamed from: $r8$lambda$TIXw7EYm90NZjVkD6fr8qC-BN88, reason: not valid java name */
        public static /* synthetic */ void m474$r8$lambda$TIXw7EYm90NZjVkD6fr8qCBN88(CleanerThread cleanerThread, Thread thread, Throwable th) {
            cleanerThread.getClass();
            Log.w(CleanerImpl.LOG, "Cleaner thread %s-%s crashed", th, CleanerImpl.this.cleanerName, thread.getName());
            Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
            if (defaultUncaughtExceptionHandler != null) {
                defaultUncaughtExceptionHandler.uncaughtException(thread, th);
            }
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            Log.i(CleanerImpl.LOG, "Cleaner thread %s started", getName());
            boolean z = CleanerImpl.this.shouldStop.get();
            while (!z) {
                try {
                    Cleaner.Cleanable nextZombie = CleanerImpl.this.getNextZombie();
                    z = CleanerImpl.this.shouldStop.get();
                    if (nextZombie != null) {
                        long jNanoTime = System.nanoTime();
                        nextZombie.clean(true);
                        this.runtime.getAndAdd(System.nanoTime() - jNanoTime);
                    }
                } catch (Exception e) {
                    synchronized (CleanerImpl.this.lock) {
                        try {
                            if (equals(CleanerImpl.this.cleanerThread)) {
                                if (z) {
                                    CleanerImpl.this.cleanerThread = null;
                                } else {
                                    CleanerImpl.this.startCleaner();
                                }
                            }
                            Log.w(CleanerImpl.LOG, "Cleaner thread exiting: %s", e, getName());
                            return;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    synchronized (CleanerImpl.this.lock) {
                        try {
                            if (equals(CleanerImpl.this.cleanerThread)) {
                                if (z) {
                                    CleanerImpl.this.cleanerThread = null;
                                } else {
                                    CleanerImpl.this.startCleaner();
                                }
                            }
                            Log.w(CleanerImpl.LOG, "Cleaner thread exiting: %s", null, getName());
                            throw th2;
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                }
            }
            synchronized (CleanerImpl.this.lock) {
                try {
                    if (equals(CleanerImpl.this.cleanerThread)) {
                        if (z) {
                            CleanerImpl.this.cleanerThread = null;
                        } else {
                            CleanerImpl.this.startCleaner();
                        }
                    }
                } catch (Throwable th4) {
                    throw th4;
                }
            }
            Log.w(CleanerImpl.LOG, "Cleaner thread exiting: %s", null, getName());
        }

        public long getRuntimeNanos() {
            return this.runtime.getAndSet(0L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: Cleaner.java */
    final class CleanableRef extends PhantomReference<Object> implements Cleaner.Cleanable {
        private final Cleaner.Cleanable cleanable;
        private final String name;
        private final long ts;

        CleanableRef(Object obj, Cleaner.Cleanable cleanable) {
            super(obj, CleanerImpl.this.zombies);
            this.cleanable = cleanable;
            this.name = obj.getClass().getSimpleName() + ClassUtils.objId(obj);
            this.ts = System.currentTimeMillis();
        }

        @Override // com.couchbase.lite.internal.exec.Cleaner.Cleanable
        public void clean(boolean z) {
            boolean zRemove;
            clear();
            synchronized (CleanerImpl.this.alive) {
                try {
                    zRemove = CleanerImpl.this.alive.remove(this);
                    int size = CleanerImpl.this.alive.size();
                    if (size < CleanerImpl.this.minSize) {
                        CleanerImpl.this.minSize = size;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (!zRemove) {
                Log.w(CleanerImpl.LOG, "%s was not alive at attempt to clean", this);
            }
            try {
                this.cleanable.clean(z);
            } catch (Exception e) {
                Log.w(CleanerImpl.LOG, "Failed cleaning: %s%s", e, this.name, z ? "!" : "");
            }
        }

        public int hashCode() {
            return this.cleanable.hashCode();
        }

        public boolean equals(Object obj) {
            if (this != obj) {
                return (obj instanceof CleanableRef) && ((CleanableRef) obj).cleanable.equals(this.cleanable);
            }
            return true;
        }

        public String toString() {
            return "CleanableRef{" + this.name + ", " + this.cleanable + "}";
        }
    }

    CleanerImpl(String str, int i) {
        this.cleanerName = str;
        this.timeoutMs = i;
    }

    final Cleaner.Cleanable register(Object obj, Cleaner.Cleanable cleanable) {
        if (this.shouldStop.get()) {
            throw new CouchbaseLiteError("Attempt to register with a closed cleaner");
        }
        CleanableRef cleanableRef = new CleanableRef(obj, cleanable);
        synchronized (this.alive) {
            try {
                if (!this.alive.add(cleanableRef)) {
                    throw new CouchbaseLiteError("Attempt to register a duplicate CleanableRef");
                }
                int size = this.alive.size();
                if (size > this.maxSize) {
                    this.maxSize = size;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (this.lock) {
            try {
                if (this.cleanerThread == null) {
                    startCleaner();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return cleanableRef;
    }

    final void startCleaner() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.cleanerName);
        sb.append("-thread-");
        int i = this.threadId + 1;
        this.threadId = i;
        sb.append(i);
        CleanerThread cleanerThread = new CleanerThread(sb.toString());
        this.cleanerThread = cleanerThread;
        cleanerThread.start();
    }

    Cleaner.Cleanable getNextZombie() {
        try {
            return (Cleaner.Cleanable) this.zombies.remove(this.timeoutMs);
        } catch (InterruptedException unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void stopCleaner() {
        this.shouldStop.set(true);
    }

    final boolean isStopped() {
        boolean z;
        synchronized (this.lock) {
            try {
                z = this.shouldStop.get() && this.cleanerThread == null;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    Cleaner.Stats getStats() {
        Cleaner.Stats stats;
        synchronized (this.alive) {
            CleanerThread cleanerThread = this.cleanerThread;
            stats = new Cleaner.Stats(cleanerThread == null ? 0L : cleanerThread.getRuntimeNanos(), this.minSize, this.maxSize, Fn.mapToList(this.alive, new Fn.NonNullFunctionThrows() { // from class: com.couchbase.lite.internal.exec.CleanerImpl$$ExternalSyntheticLambda0
                @Override // com.couchbase.lite.internal.utils.Fn.NonNullFunctionThrows
                public final Object apply(Object obj) {
                    return Long.valueOf(((CleanerImpl.CleanableRef) obj).ts);
                }
            }));
            int size = this.alive.size();
            this.minSize = size;
            this.maxSize = size;
        }
        return stats;
    }
}
