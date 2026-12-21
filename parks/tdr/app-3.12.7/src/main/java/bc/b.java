package bc;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: BackpressureDrainManager.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class b extends AtomicLong implements Tb.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected boolean f22908a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected volatile boolean f22909b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected Throwable f22910c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final a f22911d;

    /* JADX INFO: compiled from: BackpressureDrainManager.java */
    public interface a {
        boolean accept(Object obj);

        void c(Throwable th);

        Object peek();

        Object poll();
    }

    public b(a aVar) {
        this.f22911d = aVar;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0037 A[Catch: all -> 0x0034, TRY_ENTER, TryCatch #1 {all -> 0x0034, blocks: (B:12:0x0015, B:30:0x003d, B:18:0x0022, B:28:0x0037, B:63:0x007f), top: B:80:0x0015 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x007f A[Catch: all -> 0x0034, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0034, blocks: (B:12:0x0015, B:30:0x003d, B:18:0x0022, B:28:0x0037, B:63:0x007f), top: B:80:0x0015 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x0086 A[LOOP:1: B:14:0x0018->B:66:0x0086, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:87:0x0085 A[SYNTHETIC] */
    public final void a() throws Throwable {
        Object objPoll;
        synchronized (this) {
            try {
                if (this.f22908a) {
                    return;
                }
                boolean z10 = true;
                this.f22908a = true;
                boolean z11 = this.f22909b;
                long j10 = get();
                try {
                    a aVar = this.f22911d;
                    while (true) {
                        int i10 = 0;
                        while (true) {
                            try {
                                if (j10 <= 0 && !z11) {
                                    break;
                                }
                                if (!z11) {
                                    objPoll = aVar.poll();
                                    if (objPoll != null) {
                                        break;
                                    }
                                    if (aVar.accept(objPoll)) {
                                        return;
                                    }
                                    j10--;
                                    i10++;
                                } else if (aVar.peek() != null) {
                                    if (j10 == 0) {
                                        break;
                                    }
                                    objPoll = aVar.poll();
                                    if (objPoll != null) {
                                        break;
                                    }
                                    if (aVar.accept(objPoll)) {
                                        return;
                                    }
                                    j10--;
                                    i10++;
                                } else {
                                    aVar.c(this.f22910c);
                                    return;
                                }
                            } catch (Throwable th) {
                                th = th;
                                if (!z10) {
                                    synchronized (this) {
                                        this.f22908a = false;
                                    }
                                }
                                throw th;
                            }
                        }
                        try {
                            synchronized (this) {
                                try {
                                    z11 = this.f22909b;
                                    boolean z12 = aVar.peek() != null;
                                    if (get() != Long.MAX_VALUE) {
                                        long jAddAndGet = addAndGet(-i10);
                                        if ((jAddAndGet != 0 && z12) || (z11 && !z12)) {
                                            j10 = jAddAndGet;
                                        }
                                        this.f22908a = false;
                                        return;
                                    }
                                    if (!z12 && !z11) {
                                        this.f22908a = false;
                                        return;
                                    }
                                    j10 = Long.MAX_VALUE;
                                } catch (Throwable th2) {
                                    th = th2;
                                    throw th;
                                }
                            }
                        } catch (Throwable th3) {
                            th = th3;
                        }
                    }
                } catch (Throwable th4) {
                    th = th4;
                    z10 = false;
                }
            } catch (Throwable th5) {
                throw th5;
            }
        }
    }

    public final void b() throws Throwable {
        this.f22909b = true;
        a();
    }

    public final void c(Throwable th) throws Throwable {
        if (this.f22909b) {
            return;
        }
        this.f22910c = th;
        this.f22909b = true;
        a();
    }

    @Override // Tb.e
    public final void f(long j10) throws Throwable {
        boolean z10;
        long j11;
        if (j10 == 0) {
            return;
        }
        while (true) {
            long j12 = get();
            boolean z11 = true;
            z10 = j12 == 0;
            if (j12 == Long.MAX_VALUE) {
                break;
            }
            if (j10 == Long.MAX_VALUE) {
                j11 = j10;
            } else {
                j11 = j12 <= Long.MAX_VALUE - j10 ? j12 + j10 : Long.MAX_VALUE;
                z11 = z10;
            }
            if (compareAndSet(j12, j11)) {
                z10 = z11;
                break;
            }
        }
        if (z10) {
            a();
        }
    }
}
