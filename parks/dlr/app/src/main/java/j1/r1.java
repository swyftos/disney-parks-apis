package j1;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\bÁ\u0002\u0018\u00002\u00020\u0001:\u0002\u0014\u0010B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\bJ\u0017\u0010\f\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\bJ\u0017\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\r2\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\r2\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\r2\b\b\u0002\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\r2\b\b\u0002\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\u0013\u0010\u000f¨\u0006\u0015"}, d2 = {"Lj1/r1;", "", "<init>", "()V", "", "offset", "Lj1/r1$a;", "k", "(I)Lj1/r1$a;", "e", "margin", "g", "i", "Lj1/r1$b;", "m", "(I)Lj1/r1$b;", "a", "d", "o", "c", "b", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class r1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final r1 f16759a = new r1();

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bç\u0080\u0001\u0018\u00002\u00020\u0001J/\u0010\n\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\n\u0010\u000bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\fÀ\u0006\u0001"}, d2 = {"Lj1/r1$a;", "", "Lx3/p;", "anchorBounds", "Lx3/r;", "windowSize", "", "menuWidth", "Lx3/t;", "layoutDirection", "a", "(Lx3/p;JILx3/t;)I", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface a {
        int a(@NotNull x3.p anchorBounds, long windowSize, int menuWidth, @NotNull x3.t layoutDirection);
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\bç\u0080\u0001\u0018\u00002\u00020\u0001J'\u0010\b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\b\u0010\tø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\nÀ\u0006\u0001"}, d2 = {"Lj1/r1$b;", "", "Lx3/p;", "anchorBounds", "Lx3/r;", "windowSize", "", "menuHeight", "a", "(Lx3/p;JI)I", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface b {
        int a(@NotNull x3.p anchorBounds, long windowSize, int menuHeight);
    }

    private r1() {
    }

    public static /* synthetic */ b b(r1 r1Var, int i6, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            i6 = 0;
        }
        return r1Var.a(i6);
    }

    public static /* synthetic */ a f(r1 r1Var, int i6, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            i6 = 0;
        }
        return r1Var.e(i6);
    }

    public static /* synthetic */ a h(r1 r1Var, int i6, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            i6 = 0;
        }
        return r1Var.g(i6);
    }

    public static /* synthetic */ a j(r1 r1Var, int i6, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            i6 = 0;
        }
        return r1Var.i(i6);
    }

    public static /* synthetic */ a l(r1 r1Var, int i6, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            i6 = 0;
        }
        return r1Var.k(i6);
    }

    public static /* synthetic */ b n(r1 r1Var, int i6, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            i6 = 0;
        }
        return r1Var.m(i6);
    }

    @NotNull
    public final b a(int offset) {
        b2.e.Companion companion = b2.e.INSTANCE;
        return new Vertical(companion.a(), companion.l(), offset);
    }

    @NotNull
    public final b c(int margin) {
        return new Vertical(b2.e.INSTANCE.a(), margin);
    }

    @NotNull
    public final b d(int offset) {
        b2.e.Companion companion = b2.e.INSTANCE;
        return new Vertical(companion.i(), companion.l(), offset);
    }

    @NotNull
    public final a e(int offset) {
        b2.e.Companion companion = b2.e.INSTANCE;
        return new Horizontal(companion.j(), companion.j(), offset);
    }

    @NotNull
    public final a g(int margin) {
        return new Horizontal(b2.a.f8345a.a(), margin);
    }

    @NotNull
    public final a i(int margin) {
        return new Horizontal(b2.a.f8345a.b(), margin);
    }

    @NotNull
    public final a k(int offset) {
        b2.e.Companion companion = b2.e.INSTANCE;
        return new Horizontal(companion.k(), companion.k(), offset);
    }

    @NotNull
    public final b m(int offset) {
        b2.e.Companion companion = b2.e.INSTANCE;
        return new Vertical(companion.l(), companion.a(), offset);
    }

    @NotNull
    public final b o(int margin) {
        return new Vertical(b2.e.INSTANCE.l(), margin);
    }
}
