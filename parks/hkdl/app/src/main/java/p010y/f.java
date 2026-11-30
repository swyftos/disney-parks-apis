package p010y;

import androidx.compose.runtime.k0;
import kotlin.Metadata;
import p008k1.o1;
import u3.r;
import z.h2;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u0017\b\u0000\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006R(\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\u0006R \u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0007\u0010\u0010¨\u0006\u0012"}, d2 = {"Ly/f;", "Ly/e;", "Lz/h2;", "Ly/k;", "transition", "<init>", "(Lz/h2;)V", "a", "Lz/h2;", "getTransition", "()Lz/h2;", "setTransition", "Lk1/o1;", "Lu3/r;", "b", "Lk1/o1;", "()Lk1/o1;", "targetSize", "animation"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class f implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private h2<k> transition;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final o1<r> targetSize = k0.d(r.b(r.INSTANCE.a()), null, 2, null);

    public f(h2<k> h2Var) {
        this.transition = h2Var;
    }

    public final o1<r> a() {
        return this.targetSize;
    }
}
