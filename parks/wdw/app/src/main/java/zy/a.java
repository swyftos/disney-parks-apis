package zy;

import com.disney.wdpro.ma.support.core.result.Result;
import hr.b;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\tH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\f¨\u0006\r"}, d2 = {"Lzy/a;", "Lcom/disney/wdpro/hawkeye/domain/media/mbp/repository/a;", "Lhr/b;", "Llr/a$b$a;", "mbpConfigurationRepository", "<init>", "(Lhr/b;)V", "Lcom/disney/wdpro/ma/support/core/result/Result;", "", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "a", "()Lcom/disney/wdpro/ma/support/core/result/Result;", "Lhr/b;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a implements com.disney.wdpro.hawkeye.domain.media.mbp.repository.a {
    public static final int $stable = 8;

    @NotNull
    private final b<lr.a.b.a> mbpConfigurationRepository;

    public a(@NotNull b<lr.a.b.a> bVar) {
        Intrinsics.checkNotNullParameter(bVar, "mbpConfigurationRepository");
        this.mbpConfigurationRepository = bVar;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public Result<Integer> a() throws NoWhenBranchMatchedException {
        Result.Success content = this.mbpConfigurationRepository.getContent();
        if (content instanceof Result.Failure) {
            return content;
        }
        if (content instanceof Result.Success) {
            return new Result.Success(Integer.valueOf(((lr.a.b.a) content.getData()).f().b()));
        }
        throw new NoWhenBranchMatchedException();
    }
}
