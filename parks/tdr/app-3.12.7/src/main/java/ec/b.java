package ec;

import Tb.d;
import rx.exceptions.OnErrorThrowable;

/* JADX INFO: compiled from: SerializedObserver.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public class b<T> implements d<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d<? super T> f33216a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f33217b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile boolean f33218c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private a f33219d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Yb.b<T> f33220e = Yb.b.e();

    /* JADX INFO: compiled from: SerializedObserver.java */
    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object[] f33221a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f33222b;

        a() {
        }

        public void a(Object obj) {
            int i10 = this.f33222b;
            Object[] objArr = this.f33221a;
            if (objArr == null) {
                objArr = new Object[16];
                this.f33221a = objArr;
            } else if (i10 == objArr.length) {
                Object[] objArr2 = new Object[(i10 >> 2) + i10];
                System.arraycopy(objArr, 0, objArr2, 0, i10);
                this.f33221a = objArr2;
                objArr = objArr2;
            }
            objArr[i10] = obj;
            this.f33222b = i10 + 1;
        }
    }

    public b(d<? super T> dVar) {
        this.f33216a = dVar;
    }

    @Override // Tb.d
    public void a() {
        if (this.f33218c) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f33218c) {
                    return;
                }
                this.f33218c = true;
                if (!this.f33217b) {
                    this.f33217b = true;
                    this.f33216a.a();
                    return;
                }
                a aVar = this.f33219d;
                if (aVar == null) {
                    aVar = new a();
                    this.f33219d = aVar;
                }
                aVar.a(this.f33220e.b());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // Tb.d
    public void e(T t10) {
        if (this.f33218c) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f33218c) {
                    return;
                }
                if (this.f33217b) {
                    a aVar = this.f33219d;
                    if (aVar == null) {
                        aVar = new a();
                        this.f33219d = aVar;
                    }
                    aVar.a(this.f33220e.f(t10));
                    return;
                }
                this.f33217b = true;
                try {
                    this.f33216a.e(t10);
                    while (true) {
                        for (int i10 = 0; i10 < 1024; i10++) {
                            synchronized (this) {
                                try {
                                    a aVar2 = this.f33219d;
                                    if (aVar2 == null) {
                                        this.f33217b = false;
                                        return;
                                    }
                                    this.f33219d = null;
                                    for (Object obj : aVar2.f33221a) {
                                        if (obj == null) {
                                            break;
                                        }
                                        try {
                                            if (this.f33220e.a(this.f33216a, obj)) {
                                                this.f33218c = true;
                                                return;
                                            }
                                        } catch (Throwable th) {
                                            this.f33218c = true;
                                            Wb.a.d(th);
                                            this.f33216a.onError(OnErrorThrowable.a(th, t10));
                                            return;
                                        }
                                    }
                                } catch (Throwable th2) {
                                    throw th2;
                                }
                            }
                        }
                    }
                } catch (Throwable th3) {
                    this.f33218c = true;
                    Wb.a.f(th3, this.f33216a, t10);
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    @Override // Tb.d
    public void onError(Throwable th) {
        Wb.a.d(th);
        if (this.f33218c) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f33218c) {
                    return;
                }
                this.f33218c = true;
                if (!this.f33217b) {
                    this.f33217b = true;
                    this.f33216a.onError(th);
                    return;
                }
                a aVar = this.f33219d;
                if (aVar == null) {
                    aVar = new a();
                    this.f33219d = aVar;
                }
                aVar.a(this.f33220e.c(th));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
