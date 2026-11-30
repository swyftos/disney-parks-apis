package apptentive.com.android.core;

import android.os.Looper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ!\u0010\r\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lapptentive/com/android/core/b;", "Lapptentive/com/android/core/m;", "<init>", "()V", "Lab/f;", "c", "()Lab/f;", "", "name", "b", "(Ljava/lang/String;)Lab/f;", "", "maxConcurrentTasks", "a", "(Ljava/lang/String;Ljava/lang/Integer;)Lab/f;", "apptentive-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
final class b implements m {
    @Override // apptentive.com.android.core.m
    @NotNull
    public ab.f a(@NotNull String name, @Nullable Integer maxConcurrentTasks) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new ab.d(name, maxConcurrentTasks);
    }

    @Override // apptentive.com.android.core.m
    @NotNull
    public ab.f b(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new ab.j(name);
    }

    @Override // apptentive.com.android.core.m
    @NotNull
    public ab.f c() {
        Looper mainLooper = Looper.getMainLooper();
        Intrinsics.checkNotNullExpressionValue(mainLooper, "getMainLooper()");
        return new ab.j(mainLooper, "main");
    }
}
