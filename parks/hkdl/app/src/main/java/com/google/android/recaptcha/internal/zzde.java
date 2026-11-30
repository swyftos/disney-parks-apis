package com.google.android.recaptcha.internal;

import java.util.concurrent.CancellationException;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.sequences.Sequence;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.i1;
import kotlinx.coroutines.u;
import kotlinx.coroutines.w;
import kotlinx.coroutines.w0;
import kotlinx.coroutines.x;
import qn0.e;
import qn0.g;

/* JADX INFO: loaded from: hkdl-dex\classes18.dex */
public final class zzde implements w0 {
    private final /* synthetic */ x zza;

    zzde(x xVar) {
        this.zza = xVar;
    }

    public final u attachChild(w wVar) {
        return this.zza.attachChild(wVar);
    }

    public final Object await(Continuation continuation) {
        return this.zza.await(continuation);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Since 1.2.0, binary compatibility with versions <= 1.1.x")
    public final /* synthetic */ void cancel() {
        this.zza.cancel();
    }

    public final Object fold(Object obj, Function2 function2) {
        return this.zza.fold(obj, function2);
    }

    public final CoroutineContext.Element get(CoroutineContext.Key key) {
        return this.zza.get(key);
    }

    public final CancellationException getCancellationException() {
        return this.zza.getCancellationException();
    }

    public final Sequence getChildren() {
        return this.zza.getChildren();
    }

    public final Object getCompleted() {
        return this.zza.getCompleted();
    }

    public final Throwable getCompletionExceptionOrNull() {
        return this.zza.getCompletionExceptionOrNull();
    }

    public final CoroutineContext.Key getKey() {
        return this.zza.getKey();
    }

    public final g getOnAwait() {
        return this.zza.getOnAwait();
    }

    public final e getOnJoin() {
        return this.zza.getOnJoin();
    }

    public final f2 getParent() {
        return this.zza.getParent();
    }

    public final i1 invokeOnCompletion(Function1 function1) {
        return this.zza.invokeOnCompletion(function1);
    }

    public final boolean isActive() {
        return this.zza.isActive();
    }

    public final boolean isCancelled() {
        return this.zza.isCancelled();
    }

    public final boolean isCompleted() {
        return this.zza.isCompleted();
    }

    public final Object join(Continuation continuation) {
        return this.zza.join(continuation);
    }

    public final CoroutineContext minusKey(CoroutineContext.Key key) {
        return this.zza.minusKey(key);
    }

    public final CoroutineContext plus(CoroutineContext coroutineContext) {
        return this.zza.plus(coroutineContext);
    }

    public final boolean start() {
        return this.zza.start();
    }

    public final void cancel(CancellationException cancellationException) {
        this.zza.cancel(cancellationException);
    }

    public final i1 invokeOnCompletion(boolean z, boolean z2, Function1 function1) {
        return this.zza.invokeOnCompletion(z, z2, function1);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Operator '+' on two Job objects is meaningless. Job is a coroutine context element and `+` is a set-sum operator for coroutine contexts. The job to the right of `+` just replaces the job the left of `+`.")
    public final f2 plus(f2 f2Var) {
        return this.zza.plus(f2Var);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Since 1.2.0, binary compatibility with versions <= 1.1.x")
    public final /* synthetic */ boolean cancel(Throwable th) {
        return this.zza.cancel(th);
    }
}
