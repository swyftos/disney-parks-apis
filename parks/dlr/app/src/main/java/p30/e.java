package p30;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u00070\u0006¢\u0006\u0004\b\u000f\u0010\nJ\u0019\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u00070\u0006¢\u0006\u0004\b\u0011\u0010\nJ\u0019\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00070\u0006¢\u0006\u0004\b\u0013\u0010\nJ\u0015\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u000e¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001d¨\u0006\u001e"}, d2 = {"Lp30/e;", "", "Lp30/a;", "repo", "<init>", "(Lp30/a;)V", "Lzm0/i;", "Lkotlin/Result;", "Lp30/k;", "f", "()Lzm0/i;", "", "e", "()Z", "Lp30/f;", "a", "Lp30/i;", "c", "Lp30/s;", "g", "data", "h", "(Lp30/f;)Z", "", "b", "()V", "", "d", "()Ljava/lang/String;", "Lp30/a;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class e {
    public static final int $stable = 8;

    @NotNull
    private final a repo;

    public e(@NotNull a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "repo");
        this.repo = aVar;
    }

    @NotNull
    public final zm0.i<Result<CompletedItemsDto>> a() {
        return new com.disney.wdpro.park.dashsecure.g().b(this.repo.b());
    }

    public final void b() {
        this.repo.a();
    }

    @NotNull
    public final zm0.i<Result<ExploreListDto>> c() {
        return new com.disney.wdpro.park.dashsecure.g().b(this.repo.c());
    }

    @NotNull
    public final String d() {
        return this.repo.getSampleId();
    }

    public final boolean e() {
        return this.repo.g();
    }

    @NotNull
    public final zm0.i<Result<ItemsDto>> f() {
        return new com.disney.wdpro.park.dashsecure.g().b(this.repo.d());
    }

    @NotNull
    public final zm0.i<Result<UiDto>> g() {
        return new com.disney.wdpro.park.dashsecure.g().b(this.repo.f());
    }

    public final boolean h(@NotNull CompletedItemsDto data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return this.repo.h(data);
    }
}
