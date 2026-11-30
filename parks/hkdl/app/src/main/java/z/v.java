package z;

import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0087@\u0018\u0000 \u00062\u00020\u0001:\u0001\u0006B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u0007"}, d2 = {"Lz/v;", "", "", "value", "b", "(I)I", "a", "animation-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
@JvmInline
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f24428b = b(5);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f24429c = b(4);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f24430d = b(0);

    /* JADX INFO: renamed from: z.v$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lz/v$a;", "", "<init>", "()V", "Lz/v;", "ArcLinear", "I", "a", "()I", "animation-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int a() {
            return v.f24430d;
        }

        private Companion() {
        }
    }

    public static int b(int i6) {
        return i6;
    }

    public static final boolean c(int i6, int i7) {
        return i6 == i7;
    }

    public static int d(int i6) {
        return Integer.hashCode(i6);
    }

    public static String e(int i6) {
        return "ArcMode(value=" + i6 + ')';
    }
}
