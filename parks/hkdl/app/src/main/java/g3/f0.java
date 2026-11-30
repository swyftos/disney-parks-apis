package g3;

import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0087@\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\b\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\n"}, d2 = {"Lg3/f0;", "", "", "value", "h", "(I)I", "", "k", "(I)Ljava/lang/String;", "a", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = 48)
@JvmInline
public final class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f15746b = h(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f15747c = h(2);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f15748d = h(3);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f15749e = h(4);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f15750f = h(5);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f15751g = h(6);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f15752h = h(7);

    /* JADX INFO: renamed from: g3.f0$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\bR\u0017\u0010\r\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\bR\u0017\u0010\u000f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0006\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0011\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0006\u001a\u0004\b\u0012\u0010\bR\u0017\u0010\u0013\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0006\u001a\u0004\b\u0014\u0010\b¨\u0006\u0015"}, d2 = {"Lg3/f0$a;", "", "<init>", "()V", "Lg3/f0;", "AboveBaseline", "I", "a", "()I", "Top", "g", "Bottom", "b", "Center", "c", "TextTop", "f", "TextBottom", "d", "TextCenter", "e", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int a() {
            return f0.f15746b;
        }

        public final int b() {
            return f0.f15748d;
        }

        public final int c() {
            return f0.f15749e;
        }

        public final int d() {
            return f0.f15751g;
        }

        public final int e() {
            return f0.f15752h;
        }

        public final int f() {
            return f0.f15750f;
        }

        public final int g() {
            return f0.f15747c;
        }

        private Companion() {
        }
    }

    public static int h(int i6) {
        return i6;
    }

    public static final boolean i(int i6, int i7) {
        return i6 == i7;
    }

    public static int j(int i6) {
        return Integer.hashCode(i6);
    }

    public static String k(int i6) {
        if (i(i6, f15746b)) {
            return "AboveBaseline";
        }
        if (i(i6, f15747c)) {
            return "Top";
        }
        if (i(i6, f15748d)) {
            return "Bottom";
        }
        if (i(i6, f15749e)) {
            return "Center";
        }
        if (i(i6, f15750f)) {
            return "TextTop";
        }
        if (i(i6, f15751g)) {
            return "TextBottom";
        }
        return i(i6, f15752h) ? "TextCenter" : "Invalid";
    }
}
