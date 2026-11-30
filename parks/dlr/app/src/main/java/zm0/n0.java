package zm0;

import kotlin.Metadata;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007J#\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lzm0/n0;", "", "Lkotlinx/coroutines/flow/StateFlow;", "", "subscriptionCount", "Lzm0/i;", "Lzm0/l0;", "a", "(Lkotlinx/coroutines/flow/StateFlow;)Lzm0/i;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface n0 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.a;

    /* JADX INFO: renamed from: zm0.n0$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u000e\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0010\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\f\u0010\u000b\u001a\u0004\b\u000f\u0010\r¨\u0006\u0011"}, d2 = {"Lzm0/n0$a;", "", "<init>", "()V", "", "stopTimeoutMillis", "replayExpirationMillis", "Lzm0/n0;", "a", "(JJ)Lzm0/n0;", "b", "Lzm0/n0;", "c", "()Lzm0/n0;", "Eagerly", "d", "Lazily", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion a = new Companion();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        private static final n0 Eagerly = new o0();

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @NotNull
        private static final n0 Lazily = new p0();

        private Companion() {
        }

        public static /* synthetic */ n0 b(Companion companion, long j, long j2, int i, Object obj) {
            if ((i & 1) != 0) {
                j = 0;
            }
            if ((i & 2) != 0) {
                j2 = Long.MAX_VALUE;
            }
            return companion.a(j, j2);
        }

        @NotNull
        public final n0 a(long stopTimeoutMillis, long replayExpirationMillis) {
            return new q0(stopTimeoutMillis, replayExpirationMillis);
        }

        @NotNull
        public final n0 c() {
            return Eagerly;
        }

        @NotNull
        public final n0 d() {
            return Lazily;
        }
    }

    @NotNull
    i<l0> a(@NotNull StateFlow<Integer> subscriptionCount);
}
