package cs;

import java.time.LocalDateTime;
import java.time.chrono.ChronoLocalDateTime;
import java.util.concurrent.ConcurrentHashMap;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0001\u0014B\u0011\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J \u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00028\u0000H\u0096@¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\r\u001a\u0004\u0018\u00018\u00002\u0006\u0010\b\u001a\u00020\u0007H\u0096@¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u000fR&\u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00110\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcs/b;", "T", "Lcs/a;", StringUtils.EMPTY, "ttlInSeconds", "<init>", "(J)V", StringUtils.EMPTY, "key", "value", StringUtils.EMPTY, "store", "(Ljava/lang/String;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "get", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "J", "Ljava/util/concurrent/ConcurrentHashMap;", "Lcs/b$a;", "cache", "Ljava/util/concurrent/ConcurrentHashMap;", "a", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class b<T> implements a<T> {

    @NotNull
    private final ConcurrentHashMap<String, CacheEntry<T>> cache = new ConcurrentHashMap<>();
    private final long ttlInSeconds;

    /* JADX INFO: renamed from: cs.b$a, reason: from toString */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0080\b\u0018\u0000*\u0004\b\u0001\u0010\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00028\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0005\u001a\u00028\u00018\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcs/b$a;", "T", StringUtils.EMPTY, "Ljava/time/LocalDateTime;", "lastUpdated", "value", "<init>", "(Ljava/time/LocalDateTime;Ljava/lang/Object;)V", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Ljava/time/LocalDateTime;", "a", "()Ljava/time/LocalDateTime;", "Ljava/lang/Object;", "b", "()Ljava/lang/Object;", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class CacheEntry<T> {

        @NotNull
        private final LocalDateTime lastUpdated;
        private final T value;

        public CacheEntry(@NotNull LocalDateTime localDateTime, T t) {
            Intrinsics.checkNotNullParameter(localDateTime, "lastUpdated");
            this.lastUpdated = localDateTime;
            this.value = t;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final LocalDateTime getLastUpdated() {
            return this.lastUpdated;
        }

        public final T b() {
            return this.value;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CacheEntry)) {
                return false;
            }
            CacheEntry cacheEntry = (CacheEntry) other;
            return Intrinsics.areEqual(this.lastUpdated, cacheEntry.lastUpdated) && Intrinsics.areEqual(this.value, cacheEntry.value);
        }

        public int hashCode() {
            int iHashCode = this.lastUpdated.hashCode() * 31;
            T t = this.value;
            return iHashCode + (t == null ? 0 : t.hashCode());
        }

        @NotNull
        public String toString() {
            return "CacheEntry(lastUpdated=" + this.lastUpdated + ", value=" + this.value + ")";
        }
    }

    @Inject
    public b(long j) {
        this.ttlInSeconds = j;
    }

    @Override // cs.a
    @Nullable
    public Object get(@NotNull String str, @NotNull Continuation<? super T> continuation) {
        this.cache.size();
        CacheEntry<T> cacheEntry = this.cache.get(str);
        if (cacheEntry == null) {
            return null;
        }
        if (LocalDateTime.now().compareTo((ChronoLocalDateTime<?>) cacheEntry.getLastUpdated().plusSeconds(this.ttlInSeconds)) <= 0) {
            return cacheEntry.b();
        }
        this.cache.remove(str);
        return null;
    }

    @Override // cs.a
    @Nullable
    public Object store(@NotNull String str, T t, @NotNull Continuation<? super Unit> continuation) {
        this.cache.size();
        ConcurrentHashMap<String, CacheEntry<T>> concurrentHashMap = this.cache;
        LocalDateTime localDateTimeNow = LocalDateTime.now();
        Intrinsics.checkNotNullExpressionValue(localDateTimeNow, "now(...)");
        concurrentHashMap.put(str, new CacheEntry<>(localDateTimeNow, t));
        return Unit.INSTANCE;
    }
}
