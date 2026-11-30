package com.disney.wdpro.hawkeye.domain.media.mbp.dlr.usecase;

import com.disney.wdpro.ma.support.core.result.Result;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J4\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\f2\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bH\u0086B¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/hawkeye/domain/media/mbp/dlr/usecase/f;", StringUtils.EMPTY, "Lcom/disney/wdpro/hawkeye/domain/media/mbp/dlr/repository/c;", "unlinkRepository", "<init>", "(Lcom/disney/wdpro/hawkeye/domain/media/mbp/dlr/repository/c;)V", StringUtils.EMPTY, "externalNumber", StringUtils.EMPTY, "transferPhotosWithBand", "Lcom/disney/wdpro/ma/support/core/result/Result;", StringUtils.EMPTY, "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "a", "(Ljava/lang/String;Ljava/lang/Boolean;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/hawkeye/domain/media/mbp/dlr/repository/c;", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class f {

    @NotNull
    private final com.disney.wdpro.hawkeye.domain.media.mbp.dlr.repository.c unlinkRepository;

    @Inject
    public f(@NotNull com.disney.wdpro.hawkeye.domain.media.mbp.dlr.repository.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "unlinkRepository");
        this.unlinkRepository = cVar;
    }

    public static /* synthetic */ Object b(f fVar, String str, Boolean bool, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            bool = null;
        }
        return fVar.a(str, bool, continuation);
    }

    @Nullable
    public final Object a(@NotNull String str, @Nullable Boolean bool, @NotNull Continuation<? super Result<Unit>> continuation) {
        return this.unlinkRepository.a(str, bool, continuation);
    }
}
