package ps;

import com.disney.wdpro.ma.support.core.result.Result;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a-\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00028\u00000\u0002j\b\u0012\u0004\u0012\u00028\u0000`\u0003\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"T", "Lwt/a;", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "a", "(Lwt/a;)Lcom/disney/wdpro/ma/support/core/result/Result;", "hawkeye-domain_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class a {
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public static final <T> Result<T> a(@NotNull wt.a<? extends T> aVar) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        if (aVar instanceof wt.a.Success) {
            return new Result.Success(((wt.a.Success) aVar).a());
        }
        if (aVar instanceof wt.a.Failure) {
            return new Result.Failure(((wt.a.Failure) aVar).getException());
        }
        throw new NoWhenBranchMatchedException();
    }
}
