package androidx.compose.ui.focus;

import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087@\u0018\u0000 \u00112\u00020\u0001:\u0001\u000fB\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u0012"}, d2 = {"Landroidx/compose/ui/focus/d;", "", "", "value", "j", "(I)I", "", "n", "(I)Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "b", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@JvmInline
public final class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f4992c = j(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f4993d = j(2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f4994e = j(3);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f4995f = j(4);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f4996g = j(5);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f4997h = j(6);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f4998i = j(7);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f4999j = j(8);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final int value;

    /* JADX INFO: renamed from: androidx.compose.ui.focus.d$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\bR\u0017\u0010\r\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\bR\u0017\u0010\u000f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0006\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0011\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0006\u001a\u0004\b\u0012\u0010\bR\u0017\u0010\u0013\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0006\u001a\u0004\b\u0014\u0010\bR\u0017\u0010\u0015\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0006\u001a\u0004\b\u0016\u0010\b¨\u0006\u0017"}, d2 = {"Landroidx/compose/ui/focus/d$a;", "", "<init>", "()V", "Landroidx/compose/ui/focus/d;", "Next", "I", "e", "()I", "Previous", "f", "Left", "d", "Right", "g", "Up", "h", "Down", "a", "Enter", "b", "Exit", "c", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int a() {
            return d.f4997h;
        }

        public final int b() {
            return d.f4998i;
        }

        public final int c() {
            return d.f4999j;
        }

        public final int d() {
            return d.f4994e;
        }

        public final int e() {
            return d.f4992c;
        }

        public final int f() {
            return d.f4993d;
        }

        public final int g() {
            return d.f4995f;
        }

        public final int h() {
            return d.f4996g;
        }

        private Companion() {
        }
    }

    private /* synthetic */ d(int i6) {
        this.value = i6;
    }

    public static final /* synthetic */ d i(int i6) {
        return new d(i6);
    }

    public static int j(int i6) {
        return i6;
    }

    public static boolean k(int i6, Object obj) {
        return (obj instanceof d) && i6 == ((d) obj).getValue();
    }

    public static final boolean l(int i6, int i7) {
        return i6 == i7;
    }

    public static int m(int i6) {
        return Integer.hashCode(i6);
    }

    @NotNull
    public static String n(int i6) {
        if (l(i6, f4992c)) {
            return "Next";
        }
        if (l(i6, f4993d)) {
            return "Previous";
        }
        if (l(i6, f4994e)) {
            return "Left";
        }
        if (l(i6, f4995f)) {
            return "Right";
        }
        if (l(i6, f4996g)) {
            return "Up";
        }
        if (l(i6, f4997h)) {
            return "Down";
        }
        if (l(i6, f4998i)) {
            return "Enter";
        }
        return l(i6, f4999j) ? "Exit" : "Invalid FocusDirection";
    }

    public boolean equals(Object other) {
        return k(this.value, other);
    }

    public int hashCode() {
        return m(this.value);
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final /* synthetic */ int getValue() {
        return this.value;
    }

    @NotNull
    public String toString() {
        return n(this.value);
    }
}
