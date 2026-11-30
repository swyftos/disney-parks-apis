package androidx.p000work;

import androidx.concurrent.futures.c;
import com.google.common.util.concurrent.p;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a-\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"T", "Ljava/util/concurrent/Executor;", "Lkotlin/Function0;", "block", "Lcom/google/common/util/concurrent/p;", "e", "(Ljava/util/concurrent/Executor;Lkotlin/jvm/functions/Function0;)Lcom/google/common/util/concurrent/p;", "work-runtime_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class b1 {
    /* JADX INFO: Access modifiers changed from: private */
    public static final <T> p<T> e(final Executor executor, final Function0<? extends T> function0) {
        p<T> pVarA = c.a(new c.c() { // from class: androidx.work.y0
            public final Object attachCompleter(c.a aVar) {
                return b1.f(executor, function0, aVar);
            }
        });
        Intrinsics.checkNotNullExpressionValue(pVarA, "getFuture {\n        val …        }\n        }\n    }");
        return pVarA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(Executor executor, final Function0 function0, final c.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "it");
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        aVar.a(new Runnable() { // from class: androidx.work.z0
            @Override // java.lang.Runnable
            public final void run() {
                b1.g(atomicBoolean);
            }
        }, k.INSTANCE);
        executor.execute(new Runnable() { // from class: androidx.work.a1
            @Override // java.lang.Runnable
            public final void run() {
                b1.h(atomicBoolean, aVar, function0);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(AtomicBoolean atomicBoolean) {
        atomicBoolean.set(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(AtomicBoolean atomicBoolean, c.a aVar, Function0 function0) {
        if (atomicBoolean.get()) {
            return;
        }
        try {
            aVar.c(function0.invoke());
        } catch (Throwable th2) {
            aVar.f(th2);
        }
    }
}
