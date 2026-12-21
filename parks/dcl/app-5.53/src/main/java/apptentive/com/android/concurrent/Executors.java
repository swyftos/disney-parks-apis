package apptentive.com.android.concurrent;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Executors.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0011\u001a\u0004\b\u0014\u0010\u0013¨\u0006\u0015"}, d2 = {"Lapptentive/com/android/concurrent/Executors;", "", "Lapptentive/com/android/concurrent/Executor;", "state", "main", "<init>", "(Lapptentive/com/android/concurrent/Executor;Lapptentive/com/android/concurrent/Executor;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lapptentive/com/android/concurrent/Executor;", "getState", "()Lapptentive/com/android/concurrent/Executor;", "getMain", "apptentive-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class Executors {
    private final Executor main;
    private final Executor state;

    public boolean equals(Object other) {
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

    public String toString() {
        return "Executors(state=" + this.state + ", main=" + this.main + ')';
    }

    public Executors(Executor executor, Executor executor2) {
        Intrinsics.checkNotNullParameter(executor, "state");
        Intrinsics.checkNotNullParameter(executor2, "main");
        this.state = executor;
        this.main = executor2;
    }

    public final Executor getState() {
        return this.state;
    }

    public final Executor getMain() {
        return this.main;
    }
}
