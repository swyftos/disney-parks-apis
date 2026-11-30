package z;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import z.s;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0013\b\u0007\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0011\b\u0000\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0011\b\u0016\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0006\u0010\nJ/\u0010\u0010\u001a\u00028\u00002\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00028\u00002\u0006\u0010\u000f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J/\u0010\u0012\u001a\u00028\u00002\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00028\u00002\u0006\u0010\u000f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0012\u0010\u0011J'\u0010\u0013\u001a\u00028\u00002\u0006\u0010\r\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00028\u00002\u0006\u0010\u000f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00028\u00002\u0006\u0010\u000f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001a\u001a\u00028\u00008\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0015\u0010\u0019R\u0016\u0010\u001c\u001a\u00028\u00008\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001b\u0010\u0019R\u0016\u0010\u001d\u001a\u00028\u00008\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0013\u0010\u0019¨\u0006\u001e"}, d2 = {"Lz/v3;", "Lz/s;", "V", "Lz/u3;", "Lz/u;", "anims", "<init>", "(Lz/u;)V", "Lz/i0;", "anim", "(Lz/i0;)V", "", "playTimeNanos", "initialValue", "targetValue", "initialVelocity", "e", "(JLz/s;Lz/s;Lz/s;)Lz/s;", "g", "d", "(Lz/s;Lz/s;Lz/s;)Lz/s;", "b", "(Lz/s;Lz/s;Lz/s;)J", "a", "Lz/u;", "Lz/s;", "valueVector", "c", "velocityVector", "endVelocityVector", "animation-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class v3<V extends s> implements u3<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final u anims;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private V valueVector;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private V velocityVector;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private V endVelocityVector;

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"z/v3$a", "Lz/u;", "", "index", "Lz/i0;", "get", "(I)Lz/i0;", "animation-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a implements u {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ i0 f24438a;

        a(i0 i0Var) {
            this.f24438a = i0Var;
        }

        @Override // z.u
        public i0 get(int index) {
            return this.f24438a;
        }
    }

    public v3(u uVar) {
        this.anims = uVar;
    }

    @Override // z.q3
    public long b(V initialValue, V targetValue, V initialVelocity) {
        int size = initialValue.getSize();
        long jMax = 0;
        for (int i6 = 0; i6 < size; i6++) {
            jMax = Math.max(jMax, this.anims.get(i6).c(initialValue.a(i6), targetValue.a(i6), initialVelocity.a(i6)));
        }
        return jMax;
    }

    @Override // z.q3
    public V d(V initialValue, V targetValue, V initialVelocity) {
        if (this.endVelocityVector == null) {
            this.endVelocityVector = (V) t.g(initialVelocity);
        }
        V v6 = this.endVelocityVector;
        if (v6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("endVelocityVector");
            v6 = null;
        }
        int size = v6.getSize();
        for (int i6 = 0; i6 < size; i6++) {
            V v7 = this.endVelocityVector;
            if (v7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("endVelocityVector");
                v7 = null;
            }
            v7.e(i6, this.anims.get(i6).d(initialValue.a(i6), targetValue.a(i6), initialVelocity.a(i6)));
        }
        V v8 = this.endVelocityVector;
        if (v8 != null) {
            return v8;
        }
        Intrinsics.throwUninitializedPropertyAccessException("endVelocityVector");
        return null;
    }

    @Override // z.q3
    public V e(long playTimeNanos, V initialValue, V targetValue, V initialVelocity) {
        if (this.valueVector == null) {
            this.valueVector = (V) t.g(initialValue);
        }
        V v6 = this.valueVector;
        if (v6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("valueVector");
            v6 = null;
        }
        int size = v6.getSize();
        for (int i6 = 0; i6 < size; i6++) {
            V v7 = this.valueVector;
            if (v7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("valueVector");
                v7 = null;
            }
            v7.e(i6, this.anims.get(i6).e(playTimeNanos, initialValue.a(i6), targetValue.a(i6), initialVelocity.a(i6)));
        }
        V v8 = this.valueVector;
        if (v8 != null) {
            return v8;
        }
        Intrinsics.throwUninitializedPropertyAccessException("valueVector");
        return null;
    }

    @Override // z.q3
    public V g(long playTimeNanos, V initialValue, V targetValue, V initialVelocity) {
        if (this.velocityVector == null) {
            this.velocityVector = (V) t.g(initialVelocity);
        }
        V v6 = this.velocityVector;
        if (v6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("velocityVector");
            v6 = null;
        }
        int size = v6.getSize();
        for (int i6 = 0; i6 < size; i6++) {
            V v7 = this.velocityVector;
            if (v7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("velocityVector");
                v7 = null;
            }
            v7.e(i6, this.anims.get(i6).b(playTimeNanos, initialValue.a(i6), targetValue.a(i6), initialVelocity.a(i6)));
        }
        V v8 = this.velocityVector;
        if (v8 != null) {
            return v8;
        }
        Intrinsics.throwUninitializedPropertyAccessException("velocityVector");
        return null;
    }

    public v3(i0 i0Var) {
        this(new a(i0Var));
    }
}
