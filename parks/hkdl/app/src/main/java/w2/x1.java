package w2;

import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J'\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH&¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\fJ\u000f\u0010\u0012\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0012\u0010\fR\u0014\u0010\u0016\u001a\u00020\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0017À\u0006\u0001"}, d2 = {"Lw2/x1;", "Lw2/j;", "Lq2/o;", "pointerEvent", "Lq2/q;", "pass", "Lu3/r;", "bounds", "", "U1", "(Lq2/o;Lq2/q;J)V", "w0", "()V", "", "R", "()Z", "d2", "F", "e2", "Lw2/h2;", "n0", "()J", "touchBoundsExpansion", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface x1 extends j {
    default void F() {
        w0();
    }

    default boolean R() {
        return false;
    }

    void U1(q2.o pointerEvent, q2.q pass, long bounds);

    default boolean d2() {
        return false;
    }

    default void e2() {
        w0();
    }

    default long n0() {
        return h2.INSTANCE.b();
    }

    void w0();
}
