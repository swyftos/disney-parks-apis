package rrdmyaixwdidvtq;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000eB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0000¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\f\u001a\u0004\b\r\u0010\u0007¨\u0006\u000f"}, d2 = {"Lcom/inmobile/InMobileFlavor;", "", "", "slug", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "toString", "()Ljava/lang/String;", "compareTo", "", "isAtLeast", "(Lcom/inmobile/InMobileFlavor;)Z", "Ljava/lang/String;", "getSlug", "Companion", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nInMobileFlavor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InMobileFlavor.kt\ncom/inmobile/InMobileFlavor\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,21:1\n1#2:22\n*E\n"})
public enum q {
    f47040E040E040E040E("st"),
    f49040E040E040E040E("stl"),
    f46040E040E040E040E040E("full"),
    f52040E("preview");


    /* JADX INFO: renamed from: ЎЎ040EЎ040E040EЎ, reason: contains not printable characters */
    public static final a f50040E040E040E;

    /* JADX INFO: renamed from: ЎЎЎ040E040E040EЎ, reason: contains not printable characters */
    private static final q f51040E040E040E;

    /* JADX INFO: renamed from: Ў040E040EЎ040E040EЎ, reason: contains not printable characters */
    private final String f53040E040E040E040E;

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

        public final q a() {
            int i = a;
            if (((c + i) * i) % d != b) {
                a = 95;
                b = 7;
            }
            q qVarM1733040004000400 = q.m1733040004000400();
            int i2 = a;
            if (((c + i2) * i2) % d != b) {
                a = 64;
                b = 89;
            }
            return qVarM1733040004000400;
        }

        public final boolean b(q compareTo) {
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
            Intrinsics.checkNotNullParameter(compareTo, "compareTo");
            return a().m17390400(compareTo);
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        q qVar = null;
        a aVar = new a(0 == true ? 1 : 0);
        int iM1734043A043A043A043A = m1734043A043A043A043A();
        int iM1735043A043A043A043A = (iM1734043A043A043A043A * (m1735043A043A043A043A() + iM1734043A043A043A043A)) % m1736043A043A043A043A();
        f50040E040E040E = aVar;
        for (q qVar2 : valuesCustom()) {
            if (Intrinsics.areEqual(qVar2.f53040E040E040E040E, "st")) {
                qVar = qVar2;
                break;
            }
        }
        if (qVar == null) {
            throw new Error("Unrecognized InMobile flavor");
        }
        int iM1734043A043A043A043A2 = m1734043A043A043A043A();
        int iM1735043A043A043A043A2 = (iM1734043A043A043A043A2 * (m1735043A043A043A043A() + iM1734043A043A043A043A2)) % m1736043A043A043A043A();
        f51040E040E040E = qVar;
    }

    q(String str) {
        this.f53040E040E040E040E = str;
    }

    /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
    public static q[] valuesCustom() {
        q[] qVarArrValuesCustom = values();
        int iM1734043A043A043A043A = m1734043A043A043A043A();
        int iM1735043A043A043A043A = iM1734043A043A043A043A * (m1735043A043A043A043A() + iM1734043A043A043A043A);
        int iM1734043A043A043A043A2 = ((m1734043A043A043A043A() + m1735043A043A043A043A()) * m1734043A043A043A043A()) % m1736043A043A043A043A();
        m1737043A043A043A();
        int iM1736043A043A043A043A = iM1735043A043A043A043A % m1736043A043A043A043A();
        return (q[]) qVarArrValuesCustom.clone();
    }

    /* JADX INFO: renamed from: Ѐ0400ЀЀЀ0400Ѐ, reason: contains not printable characters */
    public static q m173204000400(String str) {
        int iM1734043A043A043A043A = m1734043A043A043A043A();
        if ((iM1734043A043A043A043A * (m1735043A043A043A043A() + iM1734043A043A043A043A)) % m1736043A043A043A043A() != 0) {
            int iM1734043A043A043A043A2 = m1734043A043A043A043A();
            int iM1735043A043A043A043A = (iM1734043A043A043A043A2 * (m1735043A043A043A043A() + iM1734043A043A043A043A2)) % m1736043A043A043A043A();
        }
        return (q) C0113.m1745041F041F041F041F(q.class, str);
    }

    /* JADX INFO: renamed from: ЀЀ040004000400ЀЀ, reason: contains not printable characters */
    public static final /* synthetic */ q m1733040004000400() {
        int iM1734043A043A043A043A = m1734043A043A043A043A();
        int iM1735043A043A043A043A = (iM1734043A043A043A043A * (m1735043A043A043A043A() + iM1734043A043A043A043A)) % m1736043A043A043A043A();
        q qVar = f51040E040E040E;
        int iM1734043A043A043A043A2 = m1734043A043A043A043A();
        int iM1735043A043A043A043A2 = (iM1734043A043A043A043A2 * (m1735043A043A043A043A() + iM1734043A043A043A043A2)) % m1736043A043A043A043A();
        return qVar;
    }

    /* JADX INFO: renamed from: к043A043Aкк043A043A, reason: contains not printable characters */
    public static int m1734043A043A043A043A() {
        return 36;
    }

    /* JADX INFO: renamed from: к043Aк043Aк043A043A, reason: contains not printable characters */
    public static int m1735043A043A043A043A() {
        return 1;
    }

    /* JADX INFO: renamed from: кк043A043Aк043A043A, reason: contains not printable characters */
    public static int m1736043A043A043A043A() {
        return 2;
    }

    /* JADX INFO: renamed from: ккк043Aк043A043A, reason: contains not printable characters */
    public static int m1737043A043A043A() {
        return 0;
    }

    @Override // java.lang.Enum
    public String toString() {
        if (((m1734043A043A043A043A() + m1735043A043A043A043A()) * m1734043A043A043A043A()) % m1736043A043A043A043A() != m1737043A043A043A()) {
            int iM1734043A043A043A043A = m1734043A043A043A043A();
            int iM1735043A043A043A043A = (iM1734043A043A043A043A * (m1735043A043A043A043A() + iM1734043A043A043A043A)) % m1736043A043A043A043A();
        }
        return this.f53040E040E040E040E;
    }

    /* JADX INFO: renamed from: Ѐ0400040004000400ЀЀ, reason: contains not printable characters */
    public final String m17380400040004000400() {
        int iM1734043A043A043A043A = ((m1734043A043A043A043A() + m1735043A043A043A043A()) * m1734043A043A043A043A()) % m1736043A043A043A043A();
        m1737043A043A043A();
        return this.f53040E040E040E040E;
    }

    /* JADX INFO: renamed from: ЀЀЀЀЀ0400Ѐ, reason: contains not printable characters */
    public final boolean m17390400(q compareTo) {
        Intrinsics.checkNotNullParameter(compareTo, "compareTo");
        int iM1734043A043A043A043A = m1734043A043A043A043A();
        if ((iM1734043A043A043A043A * (m1735043A043A043A043A() + iM1734043A043A043A043A)) % m1736043A043A043A043A() != 0) {
            int iM1734043A043A043A043A2 = m1734043A043A043A043A();
            int iM1735043A043A043A043A = (iM1734043A043A043A043A2 * (m1735043A043A043A043A() + iM1734043A043A043A043A2)) % m1736043A043A043A043A();
        }
        return ordinal() >= compareTo.ordinal();
    }
}
