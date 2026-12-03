package bc;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: BackpressureDrainManager.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class b extends AtomicLong implements Tb.e {
    protected boolean a;
    protected volatile boolean b;
    protected Throwable c;
    protected final a d;

    /* JADX INFO: compiled from: BackpressureDrainManager.java */
    public interface a {
        boolean accept(Object obj);

        void c(Throwable th);

        Object peek();

        Object poll();
    }

    public b(a aVar) {
        this.d = aVar;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0037 A[Catch: all -> 0x0034, TRY_ENTER, TryCatch #1 {all -> 0x0034, blocks: (B:12:0x0015, B:30:0x003d, B:18:0x0022, B:28:0x0037, B:63:0x007f), top: B:80:0x0015 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x007f A[Catch: all -> 0x0034, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0034, blocks: (B:12:0x0015, B:30:0x003d, B:18:0x0022, B:28:0x0037, B:63:0x007f), top: B:80:0x0015 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x0086 A[LOOP:1: B:14:0x0018->B:66:0x0086, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:87:0x0085 A[SYNTHETIC] */
    public final void a() throws Throwable {
        Object objPoll;
        synchronized (this) {
            try {
                if (this.a) {
                    return;
                }
                boolean z = true;
                this.a = true;
                boolean z2 = this.b;
                long j = get();
                try {
                    a aVar = this.d;
                    while (true) {
                        int i = 0;
                        while (true) {
                            try {
                                if (j <= 0 && !z2) {
                                    break;
                                }
                                if (!z2) {
                                    objPoll = aVar.poll();
                                    if (objPoll != null) {
                                        break;
                                    }
                                    if (aVar.accept(objPoll)) {
                                        return;
                                    }
                                    j--;
                                    i++;
                                } else if (aVar.peek() != null) {
                                    if (j == 0) {
                                        break;
                                    }
                                    objPoll = aVar.poll();
                                    if (objPoll != null) {
                                        break;
                                    }
                                    if (aVar.accept(objPoll)) {
                                        return;
                                    }
                                    j--;
                                    i++;
                                } else {
                                    aVar.c(this.c);
                                    return;
                                }
                            } catch (Throwable th) {
                                th = th;
                                if (!z) {
                                    synchronized (this) {
                                        this.a = false;
                                    }
                                }
                                throw th;
                            }
                        }
                        try {
                            synchronized (this) {
                                try {
                                    z2 = this.b;
                                    boolean z3 = aVar.peek() != null;
                                    if (get() != Long.MAX_VALUE) {
                                        long jAddAndGet = addAndGet(-i);
                                        if ((jAddAndGet != 0 && z3) || (z2 && !z3)) {
                                            j = jAddAndGet;
                                        }
                                        this.a = false;
                                        return;
                                    }
                                    if (!z3 && !z2) {
                                        this.a = false;
                                        return;
                                    }
                                    j = Long.MAX_VALUE;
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
                    z = false;
                }
            } catch (Throwable th5) {
                throw th5;
            }
        }
    }

    public final void b() throws Throwable {
        this.b = true;
        a();
    }

    public final void c(Throwable th) throws Throwable {
        if (this.b) {
            return;
        }
        this.c = th;
        this.b = true;
        a();
    }

    @Override // Tb.e
    public final void f(long j) throws Throwable {
        boolean z;
        long j2;
        if (j == 0) {
            return;
        }
        while (true) {
            long j3 = get();
            boolean z2 = true;
            z = j3 == 0;
            if (j3 == Long.MAX_VALUE) {
                break;
            }
            if (j == Long.MAX_VALUE) {
                j2 = j;
            } else {
                j2 = j3 <= Long.MAX_VALUE - j ? j3 + j : Long.MAX_VALUE;
                z2 = z;
            }
            if (compareAndSet(j3, j2)) {
                z = z2;
                break;
            }
        }
        if (z) {
            a();
        }
    }
}
