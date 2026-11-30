package hk0;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class d8 extends g {
    public final p5 a;

    public d8(p5 action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.a = action;
    }

    public static final void p(Function0 run) {
        Intrinsics.checkNotNullParameter(run, "$run");
        run.invoke();
    }

    @Override // hk0.g
    public final void n(ck observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        qn qnVarA = p4.a();
        Intrinsics.checkNotNullExpressionValue(qnVarA, "empty()");
        observer.a(qnVarA);
        try {
            this.a.run();
            if (qnVarA.c()) {
                return;
            }
            observer.onComplete();
        } catch (Throwable th) {
            if (qnVarA.c()) {
                return;
            }
            observer.onError(th);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public d8(final Function0 run) {
        this(new p5() { // from class: hk0.c8
            @Override // hk0.p5
            public final void run() {
                d8.p(run);
            }
        });
        Intrinsics.checkNotNullParameter(run, "run");
    }
}
