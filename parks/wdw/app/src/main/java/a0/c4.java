package a0;

import a0.s;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B!\b\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nB)\b\u0016\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\t\u0010\fJ0\u0010\u0012\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00028\u00002\u0006\u0010\u0010\u001a\u00028\u00002\u0006\u0010\u0011\u001a\u00028\u0000H\u0096\u0001¢\u0006\u0004\b\u0012\u0010\u0013J0\u0010\u0014\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00028\u00002\u0006\u0010\u0010\u001a\u00028\u00002\u0006\u0010\u0011\u001a\u00028\u0000H\u0096\u0001¢\u0006\u0004\b\u0014\u0010\u0013J(\u0010\u0015\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00028\u00002\u0006\u0010\u0010\u001a\u00028\u00002\u0006\u0010\u0011\u001a\u00028\u0000H\u0096\u0001¢\u0006\u0004\b\u0015\u0010\u0016J(\u0010\u0017\u001a\u00028\u00002\u0006\u0010\u000f\u001a\u00028\u00002\u0006\u0010\u0010\u001a\u00028\u00002\u0006\u0010\u0011\u001a\u00028\u0000H\u0096\u0001¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0019\u001a\u0004\b\u001c\u0010\u001bR\u0014\u0010 \u001a\u00020\u001d8VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"La0/c4;", "La0/s;", "V", "La0/v3;", "", "dampingRatio", "stiffness", "La0/u;", "anims", "<init>", "(FFLa0/u;)V", "visibilityThreshold", "(FFLa0/s;)V", "", "playTimeNanos", "initialValue", "targetValue", "initialVelocity", "c", "(JLa0/s;La0/s;La0/s;)La0/s;", "d", "b", "(La0/s;La0/s;La0/s;)J", "e", "(La0/s;La0/s;La0/s;)La0/s;", "F", "getDampingRatio", "()F", "getStiffness", "", "a", "()Z", "isInfinite", "animation-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class c4<V extends s> implements v3<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ w3<V> f74a;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final float dampingRatio;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final float stiffness;

    private c4(float f6, float f7, u uVar) {
        this.f74a = new w3<>(uVar);
        this.dampingRatio = f6;
        this.stiffness = f7;
    }

    @Override // a0.v3, a0.r3
    public boolean a() {
        return this.f74a.a();
    }

    @Override // a0.r3
    public long b(@NotNull V initialValue, @NotNull V targetValue, @NotNull V initialVelocity) {
        return this.f74a.b(initialValue, targetValue, initialVelocity);
    }

    @Override // a0.r3
    @NotNull
    public V c(long playTimeNanos, @NotNull V initialValue, @NotNull V targetValue, @NotNull V initialVelocity) {
        return (V) this.f74a.c(playTimeNanos, initialValue, targetValue, initialVelocity);
    }

    @Override // a0.r3
    @NotNull
    public V d(long playTimeNanos, @NotNull V initialValue, @NotNull V targetValue, @NotNull V initialVelocity) {
        return (V) this.f74a.d(playTimeNanos, initialValue, targetValue, initialVelocity);
    }

    @Override // a0.r3
    @NotNull
    public V e(@NotNull V initialValue, @NotNull V targetValue, @NotNull V initialVelocity) {
        return (V) this.f74a.e(initialValue, targetValue, initialVelocity);
    }

    public c4(float f6, float f7, @Nullable V v5) {
        this(f6, f7, s3.f(v5, f6, f7));
    }
}
