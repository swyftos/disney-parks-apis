package tp;

import a0.e0;
import a0.g0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: tp.a, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0014\u0010\rR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Ltp/a;", StringUtils.EMPTY, StringUtils.EMPTY, "delay", "duration", "La0/e0;", "easing", "<init>", "(IILa0/e0;)V", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "I", "a", "b", "La0/e0;", "c", "()La0/e0;", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class FnbAnimationValues {
    public static final int $stable = 0;
    private final int delay;
    private final int duration;

    @NotNull
    private final e0 easing;

    public FnbAnimationValues(int i, int i2, @NotNull e0 e0Var) {
        Intrinsics.checkNotNullParameter(e0Var, "easing");
        this.delay = i;
        this.duration = i2;
        this.easing = e0Var;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getDelay() {
        return this.delay;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getDuration() {
        return this.duration;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final e0 getEasing() {
        return this.easing;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FnbAnimationValues)) {
            return false;
        }
        FnbAnimationValues fnbAnimationValues = (FnbAnimationValues) other;
        return this.delay == fnbAnimationValues.delay && this.duration == fnbAnimationValues.duration && Intrinsics.areEqual(this.easing, fnbAnimationValues.easing);
    }

    public int hashCode() {
        return (((Integer.hashCode(this.delay) * 31) + Integer.hashCode(this.duration)) * 31) + this.easing.hashCode();
    }

    @NotNull
    public String toString() {
        return "FnbAnimationValues(delay=" + this.delay + ", duration=" + this.duration + ", easing=" + this.easing + ")";
    }

    public /* synthetic */ FnbAnimationValues(int i, int i2, e0 e0Var, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, (i3 & 4) != 0 ? g0.e() : e0Var);
    }
}
