package x2;

import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.math.MathKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a#\u0010\u0004\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\"\u0017\u0010\n\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\t\"\u0017\u0010\f\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u000b\u0010\b\u001a\u0004\b\u000b\u0010\t¨\u0006\r"}, d2 = {"Lx2/a;", "", "position1", "position2", "c", "(Lx2/a;II)I", "Lx2/m;", "a", "Lx2/m;", "()Lx2/m;", "FirstBaseline", "b", "LastBaseline", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private static final m f22734a = new m(a.f22736l);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private static final m f22735b = new m(C0280b.f22737l);

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    /* synthetic */ class a extends FunctionReferenceImpl implements Function2<Integer, Integer, Integer> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final a f22736l = new a();

        a() {
            super(2, MathKt.class, "min", "min(II)I", 1);
        }

        public final Integer c(int i6, int i7) {
            return Integer.valueOf(Math.min(i6, i7));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return c(((Number) obj).intValue(), ((Number) obj2).intValue());
        }
    }

    /* JADX INFO: renamed from: x2.b$b, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    /* synthetic */ class C0280b extends FunctionReferenceImpl implements Function2<Integer, Integer, Integer> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final C0280b f22737l = new C0280b();

        C0280b() {
            super(2, MathKt.class, "max", "max(II)I", 1);
        }

        public final Integer c(int i6, int i7) {
            return Integer.valueOf(Math.max(i6, i7));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return c(((Number) obj).intValue(), ((Number) obj2).intValue());
        }
    }

    @NotNull
    public static final m a() {
        return f22734a;
    }

    @NotNull
    public static final m b() {
        return f22735b;
    }

    public static final int c(@NotNull x2.a aVar, int i6, int i7) {
        return ((Number) aVar.a().invoke(Integer.valueOf(i6), Integer.valueOf(i7))).intValue();
    }
}
