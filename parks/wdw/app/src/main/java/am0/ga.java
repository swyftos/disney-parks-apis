package am0;

/* JADX INFO: loaded from: classes31.dex */
public final class ga implements ee {
    @Override // am0.ee
    public final void accept(Object obj) {
        Throwable th = (Throwable) obj;
        w.f(new pn("The exception was not handled due to missing onError handler in the subscribe() method call. Further reading: https://github.com/ReactiveX/RxJava/wiki/Error-Handling | " + th, th));
    }
}
