package ec;

import Tb.g;
import bc.f;
import java.util.Arrays;
import rx.exceptions.CompositeException;
import rx.exceptions.OnCompletedFailedException;
import rx.exceptions.OnErrorFailedException;
import rx.exceptions.OnErrorNotImplementedException;
import rx.exceptions.UnsubscribeFailedException;

/* JADX INFO: compiled from: SafeSubscriber.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public class a<T> extends g<T> {
    private final g<? super T> e;
    boolean f;

    public a(g<? super T> gVar) {
        super(gVar);
        this.f = false;
        this.e = gVar;
    }

    @Override // Tb.d
    public void a() {
        if (this.f) {
            return;
        }
        this.f = true;
        try {
            this.e.a();
            try {
                d();
            } catch (Throwable th) {
                f.a(th);
                throw new UnsubscribeFailedException(th.getMessage(), th);
            }
        } catch (Throwable th2) {
            try {
                Wb.a.d(th2);
                f.a(th2);
                throw new OnCompletedFailedException(th2.getMessage(), th2);
            } catch (Throwable th3) {
                try {
                    d();
                    throw th3;
                } catch (Throwable th4) {
                    f.a(th4);
                    throw new UnsubscribeFailedException(th4.getMessage(), th4);
                }
            }
        }
    }

    @Override // Tb.d
    public void e(T t) {
        try {
            if (this.f) {
                return;
            }
            this.e.e(t);
        } catch (Throwable th) {
            Wb.a.e(th, this);
        }
    }

    protected void k(Throwable th) {
        f.a(th);
        try {
            this.e.onError(th);
            try {
                d();
            } catch (RuntimeException e) {
                f.a(e);
                throw new OnErrorFailedException(e);
            }
        } catch (Throwable th2) {
            if (th2 instanceof OnErrorNotImplementedException) {
                try {
                    d();
                    throw th2;
                } catch (Throwable th3) {
                    f.a(th3);
                    throw new RuntimeException("Observer.onError not implemented and error while unsubscribing.", new CompositeException(Arrays.asList(th, th3)));
                }
            }
            f.a(th2);
            try {
                d();
                throw new OnErrorFailedException("Error occurred when trying to propagate error to Observer.onError", new CompositeException(Arrays.asList(th, th2)));
            } catch (Throwable th4) {
                f.a(th4);
                throw new OnErrorFailedException("Error occurred when trying to propagate error to Observer.onError and during unsubscription.", new CompositeException(Arrays.asList(th, th2, th4)));
            }
        }
    }

    @Override // Tb.d
    public void onError(Throwable th) {
        Wb.a.d(th);
        if (this.f) {
            return;
        }
        this.f = true;
        k(th);
    }
}
