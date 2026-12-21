package Xa;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import p144kotlin.Metadata;

/* JADX INFO: renamed from: Xa.r0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Executors.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0011\u0010\b\u001a\u00020\u0004*\u00020\u0005¢\u0006\u0004\b\b\u0010\t*\f\b\u0007\u0010\n\"\u00020\u00012\u00020\u0001¨\u0006\u000b"}, d2 = {"Ljava/util/concurrent/ExecutorService;", "LXa/p0;", "c", "(Ljava/util/concurrent/ExecutorService;)LXa/p0;", "Ljava/util/concurrent/Executor;", "LXa/K;", "b", "(Ljava/util/concurrent/Executor;)LXa/K;", "a", "(LXa/K;)Ljava/util/concurrent/Executor;", "CloseableCoroutineDispatcher", "kotlinx-coroutines-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class C2071r0 {
    public static final Executor a(K k10) {
        Executor executor;
        AbstractC2068p0 abstractC2068p0 = k10 instanceof AbstractC2068p0 ? (AbstractC2068p0) k10 : null;
        return (abstractC2068p0 == null || (executor = abstractC2068p0.getExecutor()) == null) ? new ExecutorC2040b0(k10) : executor;
    }

    public static final K b(Executor executor) {
        K k10;
        ExecutorC2040b0 executorC2040b0 = executor instanceof ExecutorC2040b0 ? (ExecutorC2040b0) executor : null;
        return (executorC2040b0 == null || (k10 = executorC2040b0.dispatcher) == null) ? new C2070q0(executor) : k10;
    }

    public static final AbstractC2068p0 c(ExecutorService executorService) {
        return new C2070q0(executorService);
    }
}
