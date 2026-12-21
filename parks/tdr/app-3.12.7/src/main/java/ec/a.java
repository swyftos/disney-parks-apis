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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public class a<T> extends g<T> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final g<? super T> f33214e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f33215f;

    public a(g<? super T> gVar) {
        super(gVar);
        this.f33215f = false;
        this.f33214e = gVar;
    }

    @Override // Tb.d
    public void a() {
        if (this.f33215f) {
            return;
        }
        this.f33215f = true;
        try {
            this.f33214e.a();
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
    public void e(T t10) {
        try {
            if (this.f33215f) {
                return;
            }
            this.f33214e.e(t10);
        } catch (Throwable th) {
            Wb.a.e(th, this);
        }
    }

    protected void k(Throwable th) {
        f.a(th);
        try {
            this.f33214e.onError(th);
            try {
                d();
            } catch (RuntimeException e10) {
                f.a(e10);
                throw new OnErrorFailedException(e10);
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
        if (this.f33215f) {
            return;
        }
        this.f33215f = true;
        k(th);
    }
}
