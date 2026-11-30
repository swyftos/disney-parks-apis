package bo.app;

import com.braze.support.BrazeLogger;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes2.dex */
public final class n0 {
    public static final a e = new a(null);
    public final b a;
    public final x1 b;
    public final p5 c;
    public final a2 d;

    public static final class a {

        /* JADX INFO: renamed from: bo.app.n0$a$a, reason: collision with other inner class name */
        static final class C0079a extends Lambda implements Function0 {
            public static final C0079a b = new C0079a();

            C0079a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "There should be a session ID here";
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final n0 a(x1 event) {
            Intrinsics.checkNotNullParameter(event, "event");
            return new n0(b.ADD_BRAZE_EVENT, event, null, null, 12, null);
        }

        public final n0 b(x1 event) {
            Intrinsics.checkNotNullParameter(event, "event");
            return new n0(b.ADD_PENDING_BRAZE_EVENT, event, null, null, 12, null);
        }

        private a() {
        }

        public final n0 a(p5 p5Var) {
            if (p5Var == null) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, (BrazeLogger.Priority) null, (Throwable) null, C0079a.b, 3, (Object) null);
            }
            return new n0(b.FLUSH_PENDING_BRAZE_EVENTS, null, p5Var, null, 10, null);
        }

        public final n0 a(a2 request) {
            Intrinsics.checkNotNullParameter(request, "request");
            return new n0(b.ADD_REQUEST, null, null, request, 6, null);
        }
    }

    public enum b {
        ADD_PENDING_BRAZE_EVENT,
        ADD_BRAZE_EVENT,
        FLUSH_PENDING_BRAZE_EVENTS,
        ADD_REQUEST
    }

    private n0(b bVar, x1 x1Var, p5 p5Var, a2 a2Var) {
        this.a = bVar;
        this.b = x1Var;
        this.c = p5Var;
        this.d = a2Var;
    }

    public final b a() {
        return this.a;
    }

    public final x1 b() {
        return this.b;
    }

    public final p5 c() {
        return this.c;
    }

    public final a2 d() {
        return this.d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n0)) {
            return false;
        }
        n0 n0Var = (n0) obj;
        return this.a == n0Var.a && Intrinsics.areEqual(this.b, n0Var.b) && Intrinsics.areEqual(this.c, n0Var.c) && Intrinsics.areEqual(this.d, n0Var.d);
    }

    public int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        x1 x1Var = this.b;
        int iHashCode2 = (iHashCode + (x1Var == null ? 0 : x1Var.hashCode())) * 31;
        p5 p5Var = this.c;
        int iHashCode3 = (iHashCode2 + (p5Var == null ? 0 : p5Var.hashCode())) * 31;
        a2 a2Var = this.d;
        return iHashCode3 + (a2Var != null ? a2Var.hashCode() : 0);
    }

    public String toString() {
        return StringsKt.trimIndent("\n            commandType = " + this.a + "\n            brazeEvent = " + this.b + "\n            sessionId = " + this.c + "\n            brazeRequest = " + this.d + "\n        ");
    }

    /* synthetic */ n0(b bVar, x1 x1Var, p5 p5Var, a2 a2Var, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(bVar, (i & 2) != 0 ? null : x1Var, (i & 4) != 0 ? null : p5Var, (i & 8) != 0 ? null : a2Var);
    }
}
