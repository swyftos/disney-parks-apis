package r30;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: r30.d, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0012\u001a\u0004\b\u0015\u0010\u0014¨\u0006\u0016"}, d2 = {"Lr30/d;", "", "", "Lr30/b;", "include", "exclude", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "b", "()Ljava/util/List;", "a", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class SessionSyncFilterConfig {
    public static final int $stable = 8;

    @NotNull
    private final List<Rule> exclude;

    @NotNull
    private final List<Rule> include;

    /* JADX WARN: Illegal instructions before constructor call */
    public SessionSyncFilterConfig() {
        List list = null;
        this(list, list, 3, list);
    }

    @NotNull
    public final List<Rule> a() {
        return this.exclude;
    }

    @NotNull
    public final List<Rule> b() {
        return this.include;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SessionSyncFilterConfig)) {
            return false;
        }
        SessionSyncFilterConfig sessionSyncFilterConfig = (SessionSyncFilterConfig) other;
        return Intrinsics.areEqual(this.include, sessionSyncFilterConfig.include) && Intrinsics.areEqual(this.exclude, sessionSyncFilterConfig.exclude);
    }

    public int hashCode() {
        return (this.include.hashCode() * 31) + this.exclude.hashCode();
    }

    @NotNull
    public String toString() {
        return "SessionSyncFilterConfig(include=" + this.include + ", exclude=" + this.exclude + ")";
    }

    public SessionSyncFilterConfig(@NotNull List<Rule> list, @NotNull List<Rule> list2) {
        Intrinsics.checkNotNullParameter(list, "include");
        Intrinsics.checkNotNullParameter(list2, "exclude");
        this.include = list;
        this.exclude = list2;
    }

    public /* synthetic */ SessionSyncFilterConfig(List list, List list2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? CollectionsKt.emptyList() : list, (i & 2) != 0 ? CollectionsKt.emptyList() : list2);
    }
}
