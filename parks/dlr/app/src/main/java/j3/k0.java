package j3;

import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0087@\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\b\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\n"}, d2 = {"Lj3/k0;", "", "", "value", "h", "(I)I", "", "k", "(I)Ljava/lang/String;", "a", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = 48)
@JvmInline
public final class k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f17009b = h(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f17010c = h(2);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f17011d = h(3);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f17012e = h(4);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f17013f = h(5);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f17014g = h(6);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f17015h = h(7);

    /* JADX INFO: renamed from: j3.k0$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\bR\u0017\u0010\r\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\bR\u0017\u0010\u000f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0006\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0011\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0006\u001a\u0004\b\u0012\u0010\bR\u0017\u0010\u0013\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0006\u001a\u0004\b\u0014\u0010\b¨\u0006\u0015"}, d2 = {"Lj3/k0$a;", "", "<init>", "()V", "Lj3/k0;", "AboveBaseline", "I", "a", "()I", "Top", "g", "Bottom", "b", "Center", "c", "TextTop", "f", "TextBottom", "d", "TextCenter", "e", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int a() {
            return k0.f17009b;
        }

        public final int b() {
            return k0.f17011d;
        }

        public final int c() {
            return k0.f17012e;
        }

        public final int d() {
            return k0.f17014g;
        }

        public final int e() {
            return k0.f17015h;
        }

        public final int f() {
            return k0.f17013f;
        }

        public final int g() {
            return k0.f17010c;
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

    @NotNull
    public static String k(int i6) {
        if (i(i6, f17009b)) {
            return "AboveBaseline";
        }
        if (i(i6, f17010c)) {
            return "Top";
        }
        if (i(i6, f17011d)) {
            return "Bottom";
        }
        if (i(i6, f17012e)) {
            return "Center";
        }
        if (i(i6, f17013f)) {
            return "TextTop";
        }
        if (i(i6, f17014g)) {
            return "TextBottom";
        }
        return i(i6, f17015h) ? "TextCenter" : "Invalid";
    }
}
