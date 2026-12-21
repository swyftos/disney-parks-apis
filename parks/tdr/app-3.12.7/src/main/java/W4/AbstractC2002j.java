package W4;

import android.app.Activity;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: W4.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class AbstractC2002j<TResult> {
    public AbstractC2002j<TResult> a(Executor executor, InterfaceC1996d interfaceC1996d) {
        throw new UnsupportedOperationException("addOnCanceledListener is not implemented");
    }

    public AbstractC2002j<TResult> b(InterfaceC1997e<TResult> interfaceC1997e) {
        throw new UnsupportedOperationException("addOnCompleteListener is not implemented");
    }

    public AbstractC2002j<TResult> c(Executor executor, InterfaceC1997e<TResult> interfaceC1997e) {
        throw new UnsupportedOperationException("addOnCompleteListener is not implemented");
    }

    public abstract AbstractC2002j<TResult> d(InterfaceC1998f interfaceC1998f);

    public abstract AbstractC2002j<TResult> e(Activity activity, InterfaceC1998f interfaceC1998f);

    public abstract AbstractC2002j<TResult> f(Executor executor, InterfaceC1998f interfaceC1998f);

    public abstract AbstractC2002j<TResult> g(InterfaceC1999g<? super TResult> interfaceC1999g);

    public abstract AbstractC2002j<TResult> h(Activity activity, InterfaceC1999g<? super TResult> interfaceC1999g);

    public abstract AbstractC2002j<TResult> i(Executor executor, InterfaceC1999g<? super TResult> interfaceC1999g);

    public <TContinuationResult> AbstractC2002j<TContinuationResult> j(InterfaceC1995c<TResult, TContinuationResult> interfaceC1995c) {
        throw new UnsupportedOperationException("continueWith is not implemented");
    }

    public <TContinuationResult> AbstractC2002j<TContinuationResult> k(Executor executor, InterfaceC1995c<TResult, TContinuationResult> interfaceC1995c) {
        throw new UnsupportedOperationException("continueWith is not implemented");
    }

    public <TContinuationResult> AbstractC2002j<TContinuationResult> l(Executor executor, InterfaceC1995c<TResult, AbstractC2002j<TContinuationResult>> interfaceC1995c) {
        throw new UnsupportedOperationException("continueWithTask is not implemented");
    }

    public abstract Exception m();

    public abstract TResult n();

    public abstract <X extends Throwable> TResult o(Class<X> cls) throws Throwable;

    public abstract boolean p();

    public abstract boolean q();

    public abstract boolean r();

    public <TContinuationResult> AbstractC2002j<TContinuationResult> s(InterfaceC2001i<TResult, TContinuationResult> interfaceC2001i) {
        throw new UnsupportedOperationException("onSuccessTask is not implemented");
    }

    public <TContinuationResult> AbstractC2002j<TContinuationResult> t(Executor executor, InterfaceC2001i<TResult, TContinuationResult> interfaceC2001i) {
        throw new UnsupportedOperationException("onSuccessTask is not implemented");
    }
}
