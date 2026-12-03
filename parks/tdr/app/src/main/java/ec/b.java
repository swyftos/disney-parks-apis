package ec;

import Tb.d;
import rx.exceptions.OnErrorThrowable;

/* JADX INFO: compiled from: SerializedObserver.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public class b<T> implements d<T> {
    private final d<? super T> a;
    private boolean b;
    private volatile boolean c;
    private a d;
    private final Yb.b<T> e = Yb.b.e();

    /* JADX INFO: compiled from: SerializedObserver.java */
    static final class a {
        Object[] a;
        int b;

        a() {
        }

        public void a(Object obj) {
            int i = this.b;
            Object[] objArr = this.a;
            if (objArr == null) {
                objArr = new Object[16];
                this.a = objArr;
            } else if (i == objArr.length) {
                Object[] objArr2 = new Object[(i >> 2) + i];
                System.arraycopy(objArr, 0, objArr2, 0, i);
                this.a = objArr2;
                objArr = objArr2;
            }
            objArr[i] = obj;
            this.b = i + 1;
        }
    }

    public b(d<? super T> dVar) {
        this.a = dVar;
    }

    @Override // Tb.d
    public void a() {
        if (this.c) {
            return;
        }
        synchronized (this) {
            try {
                if (this.c) {
                    return;
                }
                this.c = true;
                if (!this.b) {
                    this.b = true;
                    this.a.a();
                    return;
                }
                a aVar = this.d;
                if (aVar == null) {
                    aVar = new a();
                    this.d = aVar;
                }
                aVar.a(this.e.b());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // Tb.d
    public void e(T t) {
        if (this.c) {
            return;
        }
        synchronized (this) {
            try {
                if (this.c) {
                    return;
                }
                if (this.b) {
                    a aVar = this.d;
                    if (aVar == null) {
                        aVar = new a();
                        this.d = aVar;
                    }
                    aVar.a(this.e.f(t));
                    return;
                }
                this.b = true;
                try {
                    this.a.e(t);
                    while (true) {
                        for (int i = 0; i < 1024; i++) {
                            synchronized (this) {
                                try {
                                    a aVar2 = this.d;
                                    if (aVar2 == null) {
                                        this.b = false;
                                        return;
                                    }
                                    this.d = null;
                                    for (Object obj : aVar2.a) {
                                        if (obj == null) {
                                            break;
                                        }
                                        try {
                                            if (this.e.a(this.a, obj)) {
                                                this.c = true;
                                                return;
                                            }
                                        } catch (Throwable th) {
                                            this.c = true;
                                            Wb.a.d(th);
                                            this.a.onError(OnErrorThrowable.a(th, t));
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
                    this.c = true;
                    Wb.a.f(th3, this.a, t);
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    @Override // Tb.d
    public void onError(Throwable th) {
        Wb.a.d(th);
        if (this.c) {
            return;
        }
        synchronized (this) {
            try {
                if (this.c) {
                    return;
                }
                this.c = true;
                if (!this.b) {
                    this.b = true;
                    this.a.onError(th);
                    return;
                }
                a aVar = this.d;
                if (aVar == null) {
                    aVar = new a();
                    this.d = aVar;
                }
                aVar.a(this.e.c(th));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
