package q2;

import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0087@\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\b\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\n"}, d2 = {"Lq2/o0;", "", "", "value", "f", "(I)I", "", "i", "(I)Ljava/lang/String;", "a", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@JvmInline
public final class o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f21031b = f(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f21032c = f(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f21033d = f(2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f21034e = f(3);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f21035f = f(4);

    /* JADX INFO: renamed from: q2.o0$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\bR\u0017\u0010\r\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\bR\u0017\u0010\u000f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0006\u001a\u0004\b\u0010\u0010\b¨\u0006\u0011"}, d2 = {"Lq2/o0$a;", "", "<init>", "()V", "Lq2/o0;", "Unknown", "I", "e", "()I", "Touch", "d", "Mouse", "b", "Stylus", "c", "Eraser", "a", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int a() {
            return o0.f21035f;
        }

        public final int b() {
            return o0.f21033d;
        }

        public final int c() {
            return o0.f21034e;
        }

        public final int d() {
            return o0.f21032c;
        }

        public final int e() {
            return o0.f21031b;
        }

        private Companion() {
        }
    }

    private static int f(int i6) {
        return i6;
    }

    public static final boolean g(int i6, int i7) {
        return i6 == i7;
    }

    public static int h(int i6) {
        return Integer.hashCode(i6);
    }

    public static String i(int i6) {
        if (i6 == 1) {
            return "Touch";
        }
        if (i6 == 2) {
            return "Mouse";
        }
        if (i6 != 3) {
            return i6 != 4 ? "Unknown" : "Eraser";
        }
        return "Stylus";
    }
}
