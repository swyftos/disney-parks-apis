package androidx.concurrent.futures;

import com.google.common.util.concurrent.p;
import java.util.concurrent.ExecutionException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlinx.coroutines.n;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B#\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00058\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Landroidx/concurrent/futures/g;", "T", "Ljava/lang/Runnable;", "Lcom/google/common/util/concurrent/p;", "futureToObserve", "Lkotlinx/coroutines/n;", "continuation", "<init>", "(Lcom/google/common/util/concurrent/p;Lkotlinx/coroutines/n;)V", "", "run", "()V", "a", "Lcom/google/common/util/concurrent/p;", "getFutureToObserve", "()Lcom/google/common/util/concurrent/p;", "b", "Lkotlinx/coroutines/n;", "getContinuation", "()Lkotlinx/coroutines/n;", "concurrent-futures-ktx"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class g<T> implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final p<T> futureToObserve;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final n<T> continuation;

    /* JADX WARN: Multi-variable type inference failed */
    public g(@NotNull p<T> pVar, @NotNull n<? super T> nVar) {
        this.futureToObserve = pVar;
        this.continuation = nVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.futureToObserve.isCancelled()) {
            n.a.a(this.continuation, (Throwable) null, 1, (Object) null);
            return;
        }
        try {
            n<T> nVar = this.continuation;
            Result.Companion companion = Result.Companion;
            nVar.resumeWith(Result.constructor-impl(a.k(this.futureToObserve)));
        } catch (ExecutionException e6) {
            n<T> nVar2 = this.continuation;
            Result.Companion companion2 = Result.Companion;
            nVar2.resumeWith(Result.constructor-impl(ResultKt.createFailure(e.b(e6))));
        }
    }
}
