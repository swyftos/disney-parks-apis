package p010z;

import a0.i2;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p008n1.b2;
import p008n1.q4;
import x3.r;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u0017\b\u0000\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006R(\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\u0006R \u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0007\u0010\u0010¨\u0006\u0012"}, d2 = {"Lz/f;", "Lz/e;", "La0/i2;", "Lz/k;", "transition", "<init>", "(La0/i2;)V", "a", "La0/i2;", "getTransition", "()La0/i2;", "setTransition", "Ln1/b2;", "Lx3/r;", "b", "Ln1/b2;", "()Ln1/b2;", "targetSize", "animation"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class f implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private i2<k> transition;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final b2<r> targetSize = q4.d(r.b(r.INSTANCE.a()), null, 2, null);

    public f(@NotNull i2<k> i2Var) {
        this.transition = i2Var;
    }

    @NotNull
    public final b2<r> a() {
        return this.targetSize;
    }
}
