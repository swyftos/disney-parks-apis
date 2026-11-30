package ab;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: ab.g, reason: from toString */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0011\u0010\u0014¨\u0006\u0015"}, d2 = {"Lab/g;", "", "Lab/e;", "state", "main", "<init>", "(Lab/e;Lab/e;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lab/e;", "b", "()Lab/e;", "apptentive-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class Executors {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    @NotNull
    private final e state;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    @NotNull
    private final e main;

    public Executors(@NotNull e eVar, @NotNull e eVar2) {
        Intrinsics.checkNotNullParameter(eVar, "state");
        Intrinsics.checkNotNullParameter(eVar2, "main");
        this.state = eVar;
        this.main = eVar2;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final e getMain() {
        return this.main;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final e getState() {
        return this.state;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Executors)) {
            return false;
        }
        Executors executors = (Executors) other;
        return Intrinsics.areEqual(this.state, executors.state) && Intrinsics.areEqual(this.main, executors.main);
    }

    public int hashCode() {
        return (this.state.hashCode() * 31) + this.main.hashCode();
    }

    @NotNull
    public String toString() {
        return "Executors(state=" + this.state + ", main=" + this.main + ')';
    }
}
