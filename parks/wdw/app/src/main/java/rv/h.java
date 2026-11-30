package rv;

import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import java.util.List;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import su.GetBleTokensResponse;

/* JADX INFO: loaded from: classes37.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J0\u0010\u000b\u001a\u001b\u0012\u0004\u0012\u00020\u0007\u0012\u0011\u0012\u000f\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0002\b\n0\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lrv/h;", "", "<init>", "()V", "Lcom/disney/wdpro/hawkeye/domain/media/mbp/mapper/c;", "mbpTokensMapper", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lsu/k;", "", "Lcom/disney/wdpro/hawkeye/domain/media/mbp/db/a;", "Lkotlin/jvm/JvmSuppressWildcards;", "a", "(Lcom/disney/wdpro/hawkeye/domain/media/mbp/mapper/c;)Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class h {
    public static final int $stable = 0;

    @Singleton
    @NotNull
    public final ModelMapper<GetBleTokensResponse, List<com.disney.wdpro.hawkeye.domain.media.mbp.db.a>> a(@NotNull com.disney.wdpro.hawkeye.domain.media.mbp.mapper.c mbpTokensMapper) {
        Intrinsics.checkNotNullParameter(mbpTokensMapper, "mbpTokensMapper");
        return mbpTokensMapper;
    }
}
