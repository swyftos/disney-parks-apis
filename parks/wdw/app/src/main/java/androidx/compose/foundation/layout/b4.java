package androidx.compose.foundation.layout;

import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0087@\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0000H\u0086\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u000e\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u0011"}, d2 = {"Landroidx/compose/foundation/layout/b4;", "", "", "value", "h", "(I)I", "sides", "l", "(II)I", "", "j", "(II)Z", "", "m", "(I)Ljava/lang/String;", "n", "a", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
@JvmInline
public final class b4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f3488b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f3489c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f3490d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f3491e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f3492f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f3493g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f3494h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f3495i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f3496j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f3497k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int f3498l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int f3499m;

    /* JADX INFO: renamed from: androidx.compose.foundation.layout.b4$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u001a\u0010\u000b\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\bR\u001a\u0010\r\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\bR\u0017\u0010\u000f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0006\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0011\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0006\u001a\u0004\b\u0012\u0010\bR\u0017\u0010\u0013\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0006\u001a\u0004\b\u0014\u0010\b¨\u0006\u0015"}, d2 = {"Landroidx/compose/foundation/layout/b4$a;", "", "<init>", "()V", "Landroidx/compose/foundation/layout/b4;", "AllowLeftInLtr", "I", "a", "()I", "AllowRightInLtr", "c", "AllowLeftInRtl", "b", "AllowRightInRtl", "d", "Top", "g", "Bottom", "e", "Horizontal", "f", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int a() {
            return b4.f3488b;
        }

        public final int b() {
            return b4.f3490d;
        }

        public final int c() {
            return b4.f3489c;
        }

        public final int d() {
            return b4.f3491e;
        }

        public final int e() {
            return b4.f3495i;
        }

        public final int f() {
            return b4.f3498l;
        }

        public final int g() {
            return b4.f3494h;
        }

        private Companion() {
        }
    }

    static {
        int iH = h(8);
        f3488b = iH;
        int iH2 = h(4);
        f3489c = iH2;
        int iH3 = h(2);
        f3490d = iH3;
        int iH4 = h(1);
        f3491e = iH4;
        f3492f = l(iH, iH4);
        f3493g = l(iH2, iH3);
        int iH5 = h(16);
        f3494h = iH5;
        int iH6 = h(32);
        f3495i = iH6;
        int iL = l(iH, iH3);
        f3496j = iL;
        int iL2 = l(iH2, iH4);
        f3497k = iL2;
        f3498l = l(iL, iL2);
        f3499m = l(iH5, iH6);
    }

    private static int h(int i6) {
        return i6;
    }

    public static final boolean i(int i6, int i7) {
        return i6 == i7;
    }

    public static final boolean j(int i6, int i7) {
        return (i6 & i7) != 0;
    }

    public static int k(int i6) {
        return Integer.hashCode(i6);
    }

    public static final int l(int i6, int i7) {
        return h(i6 | i7);
    }

    @NotNull
    public static String m(int i6) {
        return "WindowInsetsSides(" + n(i6) + ')';
    }

    private static final String n(int i6) {
        StringBuilder sb = new StringBuilder();
        int i7 = f3492f;
        if ((i6 & i7) == i7) {
            o(sb, "Start");
        }
        int i8 = f3496j;
        if ((i6 & i8) == i8) {
            o(sb, "Left");
        }
        int i9 = f3494h;
        if ((i6 & i9) == i9) {
            o(sb, "Top");
        }
        int i10 = f3493g;
        if ((i6 & i10) == i10) {
            o(sb, "End");
        }
        int i11 = f3497k;
        if ((i6 & i11) == i11) {
            o(sb, "Right");
        }
        int i12 = f3495i;
        if ((i6 & i12) == i12) {
            o(sb, "Bottom");
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    private static final void o(StringBuilder sb, String str) {
        if (sb.length() > 0) {
            sb.append('+');
        }
        sb.append(str);
    }
}
