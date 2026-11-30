package zd;

import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\b\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007R\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\u0007¨\u0006\f"}, d2 = {"Lzd/b;", "", "<init>", "()V", "", "b", "[I", "()[I", "RECOVERABLE_ERROR_CODES", "c", "a", "HTTP_SUCCESS_CODES", "signal_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class b {

    @NotNull
    public static final b a = new b();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private static final int[] RECOVERABLE_ERROR_CODES = {408, 504, 503};

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private static final int[] HTTP_SUCCESS_CODES = CollectionsKt.toIntArray(CollectionsKt.toList(new IntRange(200, 299)));

    private b() {
    }

    @NotNull
    public final int[] a() {
        return HTTP_SUCCESS_CODES;
    }

    @NotNull
    public final int[] b() {
        return RECOVERABLE_ERROR_CODES;
    }
}
