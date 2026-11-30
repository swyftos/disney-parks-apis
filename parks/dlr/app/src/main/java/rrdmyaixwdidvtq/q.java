package rrdmyaixwdidvtq;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000eB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0000¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\f\u001a\u0004\b\r\u0010\u0007¨\u0006\u000f"}, d2 = {"Lcom/inmobile/InMobileFlavor;", "", "", "slug", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "toString", "()Ljava/lang/String;", "compareTo", "", "isAtLeast", "(Lcom/inmobile/InMobileFlavor;)Z", "Ljava/lang/String;", "getSlug", "Companion", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nInMobileFlavor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InMobileFlavor.kt\ncom/inmobile/InMobileFlavor\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,21:1\n1#2:22\n*E\n"})
public enum q {
    f46040E040E040E040E("st"),
    f48040E040E040E040E("stl"),
    f45040E040E040E040E040E("full"),
    f51040E("preview");


    /* JADX INFO: renamed from: ЎЎ040EЎ040E040EЎ, reason: contains not printable characters */
    @NotNull
    public static final a f49040E040E040E;

    /* JADX INFO: renamed from: ЎЎЎ040E040E040EЎ, reason: contains not printable characters */
    @NotNull
    private static final q f50040E040E040E;

    /* JADX INFO: renamed from: Ў040E040EЎ040E040EЎ, reason: contains not printable characters */
    @NotNull
    private final String f52040E040E040E040E;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/inmobile/InMobileFlavor$Companion;", "", "<init>", "()V", "Lcom/inmobile/InMobileFlavor;", "compareTo", "", "isAtLeast", "(Lcom/inmobile/InMobileFlavor;)Z", "current", "Lcom/inmobile/InMobileFlavor;", "getCurrent", "()Lcom/inmobile/InMobileFlavor;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a {
        public static int a = 55;
        public static int b = 0;
        public static int c = 1;
        public static int d = 2;

        private a() {
        }

        public static int c() {
            return 12;
        }

        @NotNull
        public final q a() {
            int i = a;
            if (((c + i) * i) % d != b) {
                a = 95;
                b = 7;
            }
            q qVarM1336040004000400 = q.m1336040004000400();
            int i2 = a;
            if (((c + i2) * i2) % d != b) {
                a = 64;
                b = 89;
            }
            return qVarM1336040004000400;
        }

        public final boolean b(@NotNull q qVar) {
            int i = a;
            if (((c + i) * i) % d != b) {
                a = c();
                b = 44;
            }
            int i2 = a;
            if (((c + i2) * i2) % d != b) {
                a = c();
                b = 83;
            }
            Intrinsics.checkNotNullParameter(qVar, "compareTo");
            return a().m13420400(qVar);
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        q qVar = null;
        a aVar = new a(qVar);
        int iM1337043A043A043A043A = m1337043A043A043A043A();
        int iM1338043A043A043A043A = (iM1337043A043A043A043A * (m1338043A043A043A043A() + iM1337043A043A043A043A)) % m1339043A043A043A043A();
        f49040E040E040E = aVar;
        for (q qVar2 : valuesCustom()) {
            if (Intrinsics.areEqual(qVar2.f52040E040E040E040E, "st")) {
                qVar = qVar2;
                break;
            }
        }
        if (qVar == null) {
            throw new Error("Unrecognized InMobile flavor");
        }
        int iM1337043A043A043A043A2 = m1337043A043A043A043A();
        int iM1338043A043A043A043A2 = (iM1337043A043A043A043A2 * (m1338043A043A043A043A() + iM1337043A043A043A043A2)) % m1339043A043A043A043A();
        f50040E040E040E = qVar;
    }

    q(String str) {
        this.f52040E040E040E040E = str;
    }

    /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
    public static q[] valuesCustom() {
        q[] qVarArrValuesCustom = values();
        int iM1337043A043A043A043A = m1337043A043A043A043A();
        int iM1338043A043A043A043A = iM1337043A043A043A043A * (m1338043A043A043A043A() + iM1337043A043A043A043A);
        int iM1337043A043A043A043A2 = ((m1337043A043A043A043A() + m1338043A043A043A043A()) * m1337043A043A043A043A()) % m1339043A043A043A043A();
        m1340043A043A043A();
        int iM1339043A043A043A043A = iM1338043A043A043A043A % m1339043A043A043A043A();
        return (q[]) qVarArrValuesCustom.clone();
    }

    /* JADX INFO: renamed from: Ѐ0400ЀЀЀ0400Ѐ, reason: contains not printable characters */
    public static q m133504000400(String str) {
        int iM1337043A043A043A043A = m1337043A043A043A043A();
        if ((iM1337043A043A043A043A * (m1338043A043A043A043A() + iM1337043A043A043A043A)) % m1339043A043A043A043A() != 0) {
            int iM1337043A043A043A043A2 = m1337043A043A043A043A();
            int iM1338043A043A043A043A = (iM1337043A043A043A043A2 * (m1338043A043A043A043A() + iM1337043A043A043A043A2)) % m1339043A043A043A043A();
        }
        return (q) C0026.m1348041F041F041F041F(q.class, str);
    }

    /* JADX INFO: renamed from: ЀЀ040004000400ЀЀ, reason: contains not printable characters */
    public static final /* synthetic */ q m1336040004000400() {
        int iM1337043A043A043A043A = m1337043A043A043A043A();
        int iM1338043A043A043A043A = (iM1337043A043A043A043A * (m1338043A043A043A043A() + iM1337043A043A043A043A)) % m1339043A043A043A043A();
        q qVar = f50040E040E040E;
        int iM1337043A043A043A043A2 = m1337043A043A043A043A();
        int iM1338043A043A043A043A2 = (iM1337043A043A043A043A2 * (m1338043A043A043A043A() + iM1337043A043A043A043A2)) % m1339043A043A043A043A();
        return qVar;
    }

    /* JADX INFO: renamed from: к043A043Aкк043A043A, reason: contains not printable characters */
    public static int m1337043A043A043A043A() {
        return 36;
    }

    /* JADX INFO: renamed from: к043Aк043Aк043A043A, reason: contains not printable characters */
    public static int m1338043A043A043A043A() {
        return 1;
    }

    /* JADX INFO: renamed from: кк043A043Aк043A043A, reason: contains not printable characters */
    public static int m1339043A043A043A043A() {
        return 2;
    }

    /* JADX INFO: renamed from: ккк043Aк043A043A, reason: contains not printable characters */
    public static int m1340043A043A043A() {
        return 0;
    }

    @Override // java.lang.Enum
    @NotNull
    public String toString() {
        if (((m1337043A043A043A043A() + m1338043A043A043A043A()) * m1337043A043A043A043A()) % m1339043A043A043A043A() != m1340043A043A043A()) {
            int iM1337043A043A043A043A = m1337043A043A043A043A();
            int iM1338043A043A043A043A = (iM1337043A043A043A043A * (m1338043A043A043A043A() + iM1337043A043A043A043A)) % m1339043A043A043A043A();
        }
        return this.f52040E040E040E040E;
    }

    @NotNull
    /* JADX INFO: renamed from: Ѐ0400040004000400ЀЀ, reason: contains not printable characters */
    public final String m13410400040004000400() {
        int iM1337043A043A043A043A = ((m1337043A043A043A043A() + m1338043A043A043A043A()) * m1337043A043A043A043A()) % m1339043A043A043A043A();
        m1340043A043A043A();
        return this.f52040E040E040E040E;
    }

    /* JADX INFO: renamed from: ЀЀЀЀЀ0400Ѐ, reason: contains not printable characters */
    public final boolean m13420400(@NotNull q qVar) {
        Intrinsics.checkNotNullParameter(qVar, "compareTo");
        int iM1337043A043A043A043A = m1337043A043A043A043A();
        if ((iM1337043A043A043A043A * (m1338043A043A043A043A() + iM1337043A043A043A043A)) % m1339043A043A043A043A() != 0) {
            int iM1337043A043A043A043A2 = m1337043A043A043A043A();
            int iM1338043A043A043A043A = (iM1337043A043A043A043A2 * (m1338043A043A043A043A() + iM1337043A043A043A043A2)) % m1339043A043A043A043A();
        }
        return ordinal() >= qVar.ordinal();
    }
}
