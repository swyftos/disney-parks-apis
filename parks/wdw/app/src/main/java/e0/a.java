package e0;

import a0.AnimationState;
import a0.s;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u0001*\b\b\u0001\u0010\u0003*\u00020\u00022\u00020\u0004B#\u0012\u0006\u0010\u0005\u001a\u00028\u0000\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001c\u0010\f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0006H\u0086\u0002¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0005\u001a\u00028\u00008\u0006¢\u0006\f\n\u0004\b\n\u0010\u000e\u001a\u0004\b\u000f\u0010\u000bR#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00068\u0006¢\u0006\f\n\u0004\b\f\u0010\u0010\u001a\u0004\b\u0011\u0010\r¨\u0006\u0012"}, d2 = {"Le0/a;", "T", "La0/s;", "V", "", "remainingOffset", "La0/m;", "currentAnimationState", "<init>", "(Ljava/lang/Object;La0/m;)V", "a", "()Ljava/lang/Object;", "b", "()La0/m;", "Ljava/lang/Object;", "getRemainingOffset", "La0/m;", "c", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class a<T, V extends s> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final T remainingOffset;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final AnimationState<T, V> currentAnimationState;

    public a(T t5, @NotNull AnimationState<T, V> animationState) {
        this.remainingOffset = t5;
        this.currentAnimationState = animationState;
    }

    public final T a() {
        return this.remainingOffset;
    }

    @NotNull
    public final AnimationState<T, V> b() {
        return this.currentAnimationState;
    }

    @NotNull
    public final AnimationState<T, V> c() {
        return this.currentAnimationState;
    }
}
