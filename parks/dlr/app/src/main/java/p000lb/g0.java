package p000lb;

import apptentive.com.android.feedback.Apptentive;
import kotlin.Metadata;
import okio.BufferedSource;
import okio.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: lb.t, reason: from Kotlin metadata */
/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aG\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0010\b\u0002\u0010\b\u001a\n\u0018\u00010\u0006j\u0004\u0018\u0001`\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\f\u0010\r\u001a)\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lokio/g0;", "file", "Lokio/k;", "fileSystem", "", "diskCacheKey", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "closeable", "Llb/s$a;", "metadata", "Llb/s;", "b", "(Lokio/g0;Lokio/k;Ljava/lang/String;Ljava/lang/AutoCloseable;Llb/s$a;)Llb/s;", "Lokio/BufferedSource;", "source", "a", "(Lokio/BufferedSource;Lokio/k;Llb/s$a;)Llb/s;", "coil-core_release"}, k = 2, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
public final class g0 {
    @NotNull
    public static final s a(@NotNull BufferedSource bufferedSource, @NotNull k kVar, @Nullable s.a aVar) {
        return new v(bufferedSource, kVar, aVar);
    }

    @NotNull
    public static final s b(@NotNull okio.g0 g0Var, @NotNull k kVar, @Nullable String str, @Nullable AutoCloseable autoCloseable, @Nullable s.a aVar) {
        return new r(g0Var, kVar, str, autoCloseable, aVar);
    }

    public static /* synthetic */ s c(BufferedSource bufferedSource, k kVar, s.a aVar, int i, Object obj) {
        if ((i & 4) != 0) {
            aVar = null;
        }
        return a(bufferedSource, kVar, aVar);
    }

    public static /* synthetic */ s d(okio.g0 g0Var, k kVar, String str, AutoCloseable autoCloseable, s.a aVar, int i, Object obj) {
        if ((i & 4) != 0) {
            str = null;
        }
        if ((i & 8) != 0) {
            autoCloseable = null;
        }
        if ((i & 16) != 0) {
            aVar = null;
        }
        return b(g0Var, kVar, str, autoCloseable, aVar);
    }
}
