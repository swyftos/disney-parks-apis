package ts;

import com.disney.wdpro.ma.support.core.result.Result;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ss.HawkeyeMbpThemeCategory;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J4\u0010\f\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\bj\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t`\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0096B¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000e¨\u0006\u000f"}, d2 = {"Lts/b;", "Lts/a;", "Lcom/disney/wdpro/hawkeye/domain/theme/repository/a;", "repository", "<init>", "(Lcom/disney/wdpro/hawkeye/domain/theme/repository/a;)V", StringUtils.EMPTY, "publicId", "Lcom/disney/wdpro/ma/support/core/result/Result;", StringUtils.EMPTY, "Lss/a;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "invoke", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/hawkeye/domain/theme/repository/a;", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class b implements a {

    @NotNull
    private final com.disney.wdpro.hawkeye.domain.theme.repository.a repository;

    public b(@NotNull com.disney.wdpro.hawkeye.domain.theme.repository.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "repository");
        this.repository = aVar;
    }

    @Override // ts.a
    @Nullable
    public Object invoke(@NotNull String str, @NotNull Continuation<? super Result<? extends List<HawkeyeMbpThemeCategory>>> continuation) {
        return this.repository.a(str, continuation);
    }
}
