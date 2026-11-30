package p008k1;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.i2;
import kotlinx.coroutines.m0;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.r0;
import x1.h;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0003\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B8\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012'\u0010\u000b\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0005¢\u0006\u0002\b\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\u000fJ\u001f\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R5\u0010\u000b\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0005¢\u0006\u0002\b\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u001bR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u001eR\u0018\u0010#\u001a\u0006\u0012\u0002\b\u00030 8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Lk1/a1;", "Lk1/x2;", "Lkotlinx/coroutines/m0;", "Lkotlin/coroutines/CoroutineContext;", "parentCoroutineContext", "Lkotlin/Function2;", "Lkotlinx/coroutines/p0;", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "task", "<init>", "(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;)V", "c", "()V", "e", "d", "context", "", "exception", "handleException", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Throwable;)V", "a", "Lkotlin/coroutines/CoroutineContext;", "b", "Lkotlin/jvm/functions/Function2;", "Lkotlinx/coroutines/p0;", "scope", "Lkotlinx/coroutines/f2;", "Lkotlinx/coroutines/f2;", "job", "Lkotlin/coroutines/CoroutineContext$Key;", "getKey", "()Lkotlin/coroutines/CoroutineContext$Key;", "key", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class a1 implements x2, m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final CoroutineContext parentCoroutineContext;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final Function2<p0, Continuation<? super Unit>, Object> task;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final p0 scope;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private f2 job;

    public a1(CoroutineContext coroutineContext, Function2<? super p0, ? super Continuation<? super Unit>, ? extends Object> function2) {
        this.parentCoroutineContext = coroutineContext;
        this.task = function2;
        this.scope = q0.a(coroutineContext.plus(coroutineContext.get(h.INSTANCE) != null ? this : EmptyCoroutineContext.INSTANCE));
    }

    @Override // p008k1.x2
    public void c() {
        f2 f2Var = this.job;
        if (f2Var != null) {
            i2.f(f2Var, "Old job was still running!", (Throwable) null, 2, (Object) null);
        }
        this.job = i.d(this.scope, (CoroutineContext) null, (r0) null, this.task, 3, (Object) null);
    }

    @Override // p008k1.x2
    public void d() {
        f2 f2Var = this.job;
        if (f2Var != null) {
            f2Var.cancel(new c1());
        }
        this.job = null;
    }

    @Override // p008k1.x2
    public void e() {
        f2 f2Var = this.job;
        if (f2Var != null) {
            f2Var.cancel(new c1());
        }
        this.job = null;
    }

    public <R> R fold(R r6, Function2<? super R, ? super CoroutineContext.Element, ? extends R> function2) {
        return (R) m0.a.a(this, r6, function2);
    }

    public <E extends CoroutineContext.Element> E get(CoroutineContext.Key<E> key) {
        return (E) m0.a.b(this, key);
    }

    public CoroutineContext.Key<?> getKey() {
        return m0.w0;
    }

    public void handleException(CoroutineContext context, Throwable exception) throws Throwable {
        h hVar = (h) context.get(h.INSTANCE);
        if (hVar != null) {
            hVar.c(exception, this);
        }
        m0 m0Var = this.parentCoroutineContext.get(m0.w0);
        if (m0Var == null) {
            throw exception;
        }
        m0Var.handleException(context, exception);
    }

    public CoroutineContext minusKey(CoroutineContext.Key<?> key) {
        return m0.a.c(this, key);
    }

    public CoroutineContext plus(CoroutineContext coroutineContext) {
        return m0.a.d(this, coroutineContext);
    }
}
