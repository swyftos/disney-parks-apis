package hs;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.hawkeye.domain.media.mbp.db.HawkeyeMagicBandPlusTokens;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import cu.m;
import fu.GetBleTokensResponse;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u001a\u0010\n\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0012\f\u0012\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b0\u0006\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010R(\u0010\n\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0012\f\u0012\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0011R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0012¨\u0006\u0013"}, d2 = {"Lhs/c;", "Lhs/b;", "Lcom/disney/wdpro/hawkeye/domain/media/mbp/db/b;", "tokenDAO", "Lcu/m;", "productsResource", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lfu/k;", StringUtils.EMPTY, "Lcom/disney/wdpro/hawkeye/domain/media/mbp/db/a;", "tokensResponseToMbpTokensMapper", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Lcom/disney/wdpro/hawkeye/domain/media/mbp/db/b;Lcu/m;Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;Lcom/disney/wdpro/analytics/o;)V", "Lcom/disney/wdpro/hawkeye/domain/media/mbp/db/b;", "Lcu/m;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/analytics/o;", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeMagicBandPlusTokensRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeMagicBandPlusTokensRepository.kt\ncom/disney/wdpro/hawkeye/domain/media/mbp/repository/HawkeyeMagicBandPlusTokensRepositoryImpl\n+ 2 MAResultExtensions.kt\ncom/disney/wdpro/ma/support/core/result/MAResultExtensionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,79:1\n27#2,2:80\n29#2,3:83\n1#3:82\n*S KotlinDebug\n*F\n+ 1 HawkeyeMagicBandPlusTokensRepository.kt\ncom/disney/wdpro/hawkeye/domain/media/mbp/repository/HawkeyeMagicBandPlusTokensRepositoryImpl\n*L\n72#1:80,2\n72#1:83,3\n*E\n"})
public final class c implements b {

    @NotNull
    private final o crashHelper;

    @NotNull
    private final m productsResource;

    @NotNull
    private final com.disney.wdpro.hawkeye.domain.media.mbp.db.b tokenDAO;

    @NotNull
    private final ModelMapper<GetBleTokensResponse, List<HawkeyeMagicBandPlusTokens>> tokensResponseToMbpTokensMapper;

    public c(@NotNull com.disney.wdpro.hawkeye.domain.media.mbp.db.b bVar, @NotNull m mVar, @NotNull ModelMapper<GetBleTokensResponse, List<HawkeyeMagicBandPlusTokens>> modelMapper, @NotNull o oVar) {
        Intrinsics.checkNotNullParameter(bVar, "tokenDAO");
        Intrinsics.checkNotNullParameter(mVar, "productsResource");
        Intrinsics.checkNotNullParameter(modelMapper, "tokensResponseToMbpTokensMapper");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.tokenDAO = bVar;
        this.productsResource = mVar;
        this.tokensResponseToMbpTokensMapper = modelMapper;
        this.crashHelper = oVar;
    }
}
