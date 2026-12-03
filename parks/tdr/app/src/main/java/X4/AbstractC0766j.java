package X4;

import android.app.Activity;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: X4.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class AbstractC0766j<TResult> {
    public AbstractC0766j<TResult> a(Executor executor, InterfaceC0760d interfaceC0760d) {
        throw new UnsupportedOperationException("addOnCanceledListener is not implemented");
    }

    public AbstractC0766j<TResult> b(InterfaceC0761e<TResult> interfaceC0761e) {
        throw new UnsupportedOperationException("addOnCompleteListener is not implemented");
    }

    public AbstractC0766j<TResult> c(Executor executor, InterfaceC0761e<TResult> interfaceC0761e) {
        throw new UnsupportedOperationException("addOnCompleteListener is not implemented");
    }

    public abstract AbstractC0766j<TResult> d(InterfaceC0762f interfaceC0762f);

    public abstract AbstractC0766j<TResult> e(Activity activity, InterfaceC0762f interfaceC0762f);

    public abstract AbstractC0766j<TResult> f(Executor executor, InterfaceC0762f interfaceC0762f);

    public abstract AbstractC0766j<TResult> g(InterfaceC0763g<? super TResult> interfaceC0763g);

    public abstract AbstractC0766j<TResult> h(Activity activity, InterfaceC0763g<? super TResult> interfaceC0763g);

    public abstract AbstractC0766j<TResult> i(Executor executor, InterfaceC0763g<? super TResult> interfaceC0763g);

    public <TContinuationResult> AbstractC0766j<TContinuationResult> j(InterfaceC0759c<TResult, TContinuationResult> interfaceC0759c) {
        throw new UnsupportedOperationException("continueWith is not implemented");
    }

    public <TContinuationResult> AbstractC0766j<TContinuationResult> k(Executor executor, InterfaceC0759c<TResult, TContinuationResult> interfaceC0759c) {
        throw new UnsupportedOperationException("continueWith is not implemented");
    }

    public <TContinuationResult> AbstractC0766j<TContinuationResult> l(Executor executor, InterfaceC0759c<TResult, AbstractC0766j<TContinuationResult>> interfaceC0759c) {
        throw new UnsupportedOperationException("continueWithTask is not implemented");
    }

    public abstract Exception m();

    public abstract TResult n();

    public abstract <X extends Throwable> TResult o(Class<X> cls) throws Throwable;

    public abstract boolean p();

    public abstract boolean q();

    public abstract boolean r();

    public <TContinuationResult> AbstractC0766j<TContinuationResult> s(InterfaceC0765i<TResult, TContinuationResult> interfaceC0765i) {
        throw new UnsupportedOperationException("onSuccessTask is not implemented");
    }

    public <TContinuationResult> AbstractC0766j<TContinuationResult> t(Executor executor, InterfaceC0765i<TResult, TContinuationResult> interfaceC0765i) {
        throw new UnsupportedOperationException("onSuccessTask is not implemented");
    }
}
