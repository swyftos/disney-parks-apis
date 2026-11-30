package k3;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u000f\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J/\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0012\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0013\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0018\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0017R\u0016\u0010\u001a\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0019¨\u0006\u001b"}, d2 = {"Lk3/o;", "", "Lk3/j0;", "layout", "<init>", "(Lk3/j0;)V", "", "offset", "", "upstream", "cache", "primary", "", "a", "(IZZZ)F", "b", "(I)F", "c", "d", "e", "Lk3/j0;", "getLayout", "()Lk3/j0;", "I", "cachedKey", "F", "cachedValue", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final j0 layout;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private int cachedKey = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private float cachedValue;

    public o(@NotNull j0 j0Var) {
        this.layout = j0Var;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001f  */
    private final float a(int offset, boolean upstream, boolean cache, boolean primary) {
        boolean z5;
        int i6 = 1;
        if (upstream) {
            int iA = q.a(this.layout.getLayout(), offset, upstream);
            int iV = this.layout.v(iA);
            int iP = this.layout.p(iA);
            if (offset == iV || offset == iP) {
                z5 = true;
            } else {
                z5 = false;
            }
        } else {
            z5 = false;
        }
        int i7 = offset * 4;
        if (!primary) {
            i6 = z5 ? 2 : 3;
        } else if (z5) {
            i6 = 0;
        }
        int i8 = i7 + i6;
        if (this.cachedKey == i8) {
            return this.cachedValue;
        }
        float fA = primary ? this.layout.A(offset, upstream) : this.layout.D(offset, upstream);
        if (cache) {
            this.cachedKey = i8;
            this.cachedValue = fA;
        }
        return fA;
    }

    public final float b(int offset) {
        return a(offset, false, false, true);
    }

    public final float c(int offset) {
        return a(offset, true, true, true);
    }

    public final float d(int offset) {
        return a(offset, false, false, false);
    }

    public final float e(int offset) {
        return a(offset, true, true, false);
    }
}
