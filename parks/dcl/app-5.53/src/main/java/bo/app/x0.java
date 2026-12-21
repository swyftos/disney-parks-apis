package bo.app;

import com.braze.support.BrazeLogger;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public final class x0 implements o2 {
    private final i2 a;
    private boolean b;
    private final List c;

    static final class a extends Lambda implements Function0 {
        public static final a b = new a();

        a() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Short circuiting execution of network request and immediately marking it as succeeded.";
        }
    }

    public x0(i2 i2Var, boolean z) {
        Intrinsics.checkNotNullParameter(i2Var, "internalEventPublisher");
        this.a = i2Var;
        this.b = z;
        this.c = new ArrayList();
    }

    private final void c(n2 n2Var) {
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, (BrazeLogger.Priority) null, (Throwable) null, a.b, 3, (Object) null);
        i2 i2Var = this.a;
        n2Var.a(i2Var, i2Var, (d) null);
        n2Var.b(this.a);
        if (n2Var instanceof a2) {
            this.a.a(new q0((a2) n2Var), q0.class);
        }
    }

    @Override // bo.app.o2
    public void a(n2 n2Var) {
        Intrinsics.checkNotNullParameter(n2Var, "request");
        c(n2Var);
    }

    @Override // bo.app.o2
    public void b(n2 n2Var) {
        Intrinsics.checkNotNullParameter(n2Var, "request");
        c(n2Var);
    }
}
