package androidx.p000work;

import androidx.concurrent.futures.c;
import androidx.view.r0;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.google.common.util.concurrent.p;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a5\u0010\n\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0000¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Landroidx/work/p0;", "tracer", ResidentOffersDataFactory.EMPTY_STRING, "label", "Ljava/util/concurrent/Executor;", "executor", "Lkotlin/Function0;", ResidentOffersDataFactory.EMPTY_STRING, "block", "Landroidx/work/e0;", "c", "(Landroidx/work/p0;Ljava/lang/String;Ljava/util/concurrent/Executor;Lkotlin/jvm/functions/Function0;)Landroidx/work/e0;", "work-runtime_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/work/OperationKt\n+ 2 Tracer.kt\nandroidx/work/TracerKt\n*L\n1#1,71:1\n53#2,9:72\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/work/OperationKt\n*L\n48#1:72,9\n*E\n"})
public final class i0 {
    @NotNull
    public static final e0 c(@NotNull final p0 p0Var, @NotNull final String str, @NotNull final Executor executor, @NotNull final Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(p0Var, "tracer");
        Intrinsics.checkNotNullParameter(str, "label");
        Intrinsics.checkNotNullParameter(executor, "executor");
        Intrinsics.checkNotNullParameter(function0, "block");
        final r0 r0Var = new r0(e0.b);
        p pVarA = c.a(new c.c() { // from class: androidx.work.g0
            public final Object attachCompleter(c.a aVar) {
                return i0.d(executor, p0Var, str, function0, r0Var, aVar);
            }
        });
        Intrinsics.checkNotNullExpressionValue(pVarA, "getFuture { completer ->…}\n            }\n        }");
        return new f0(r0Var, pVarA);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d(Executor executor, final p0 p0Var, final String str, final Function0 function0, final r0 r0Var, final c.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "completer");
        executor.execute(new Runnable() { // from class: androidx.work.h0
            @Override // java.lang.Runnable
            public final void run() {
                i0.e(p0Var, str, function0, r0Var, aVar);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(p0 p0Var, String str, Function0 function0, r0 r0Var, c.a aVar) {
        boolean zIsEnabled = p0Var.isEnabled();
        if (zIsEnabled) {
            try {
                p0Var.beginSection(str);
            } catch (Throwable th2) {
                if (zIsEnabled) {
                    p0Var.c();
                }
                throw th2;
            }
        }
        try {
            function0.invoke();
            e0.b.c cVar = e0.a;
            r0Var.postValue(cVar);
            aVar.c(cVar);
        } catch (Throwable th3) {
            r0Var.postValue(new e0.b.a(th3));
            aVar.f(th3);
        }
        Unit unit = Unit.INSTANCE;
        if (zIsEnabled) {
            p0Var.c();
        }
    }
}
