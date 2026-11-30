package r30;

import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: r30.f, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R%\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lr30/f;", "", "", "", "Lr30/d;", "filters", "<init>", "(Ljava/util/Map;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/Map;", "a", "()Ljava/util/Map;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class SessionSyncFiltersConfig {
    public static final int $stable = 8;

    @NotNull
    private final Map<String, SessionSyncFilterConfig> filters;

    public SessionSyncFiltersConfig(@NotNull Map<String, SessionSyncFilterConfig> map) {
        Intrinsics.checkNotNullParameter(map, "filters");
        this.filters = map;
    }

    @NotNull
    public final Map<String, SessionSyncFilterConfig> a() {
        return this.filters;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof SessionSyncFiltersConfig) && Intrinsics.areEqual(this.filters, ((SessionSyncFiltersConfig) other).filters);
    }

    public int hashCode() {
        return this.filters.hashCode();
    }

    @NotNull
    public String toString() {
        return "SessionSyncFiltersConfig(filters=" + this.filters + ")";
    }
}
