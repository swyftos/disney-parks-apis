package bo.app;

import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public final class o6 {
    public static final a b = new a(null);
    private static final Comparator c = new Comparator() { // from class: bo.app.o6$$ExternalSyntheticLambda0
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return o6.a((z2) obj, (z2) obj2);
        }
    };
    private final PriorityQueue a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public o6(List list) {
        Intrinsics.checkNotNullParameter(list, "fallbackActions");
        PriorityQueue priorityQueue = new PriorityQueue(12, c);
        this.a = priorityQueue;
        priorityQueue.addAll(list);
    }

    public final z2 a() {
        return (z2) this.a.poll();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int a(z2 z2Var, z2 z2Var2) {
        Intrinsics.checkNotNullParameter(z2Var, "actionA");
        Intrinsics.checkNotNullParameter(z2Var2, "actionB");
        int iJ = z2Var.n().j();
        int iJ2 = z2Var2.n().j();
        if (iJ > iJ2) {
            return -1;
        }
        if (iJ < iJ2) {
            return 1;
        }
        return z2Var.getId().compareTo(z2Var2.getId());
    }
}
