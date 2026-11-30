package com.disney.wdpro.hawkeye.domain.media.mbp.usecase;

import com.disney.wdpro.analytics.o;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0010R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0011R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/hawkeye/domain/media/mbp/usecase/l;", "Lcom/disney/wdpro/hawkeye/domain/media/mbp/usecase/k;", "Lcom/disney/wdpro/hawkeye/headless/api/c;", "headless", "Lhs/b;", "mbpTokensRepository", "Lhs/a;", "mbpConfigRepo", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Los/b;", "reporter", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/api/c;Lhs/b;Lhs/a;Lcom/disney/wdpro/analytics/o;Los/b;)V", "Lcom/disney/wdpro/hawkeye/headless/api/c;", "Lhs/b;", "Lhs/a;", "Lcom/disney/wdpro/analytics/o;", "Los/b;", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeUpdateTokenCacheUseCase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeUpdateTokenCacheUseCase.kt\ncom/disney/wdpro/hawkeye/domain/media/mbp/usecase/HawkeyeUpdateTokenDatabaseUseCase\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Result.kt\ncom/disney/wdpro/ma/support/core/result/ResultKt\n*L\n1#1,84:1\n1617#2,9:85\n1869#2:94\n1870#2:96\n1626#2:97\n1#3:95\n62#4,2:98\n71#4,2:100\n*S KotlinDebug\n*F\n+ 1 HawkeyeUpdateTokenCacheUseCase.kt\ncom/disney/wdpro/hawkeye/domain/media/mbp/usecase/HawkeyeUpdateTokenDatabaseUseCase\n*L\n58#1:85,9\n58#1:94\n58#1:96\n58#1:97\n58#1:95\n62#1:98,2\n63#1:100,2\n*E\n"})
public final class l implements k {

    @NotNull
    private final o crashHelper;

    @NotNull
    private final com.disney.wdpro.hawkeye.headless.api.c headless;

    @NotNull
    private final hs.a mbpConfigRepo;

    @NotNull
    private final hs.b mbpTokensRepository;

    @NotNull
    private final os.b reporter;

    public l(@NotNull com.disney.wdpro.hawkeye.headless.api.c cVar, @NotNull hs.b bVar, @NotNull hs.a aVar, @NotNull o oVar, @NotNull os.b bVar2) {
        Intrinsics.checkNotNullParameter(cVar, "headless");
        Intrinsics.checkNotNullParameter(bVar, "mbpTokensRepository");
        Intrinsics.checkNotNullParameter(aVar, "mbpConfigRepo");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(bVar2, "reporter");
        this.headless = cVar;
        this.mbpTokensRepository = bVar;
        this.mbpConfigRepo = aVar;
        this.crashHelper = oVar;
        this.reporter = bVar2;
    }
}
