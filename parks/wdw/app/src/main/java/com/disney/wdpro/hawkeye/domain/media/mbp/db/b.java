package com.disney.wdpro.hawkeye.domain.media.mbp.db;

import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H§@¢\u0006\u0004\b\u0004\u0010\u0005J$\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H§@¢\u0006\u0004\b\b\u0010\tø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\nÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/hawkeye/domain/media/mbp/db/b;", "", "", "Lcom/disney/wdpro/hawkeye/domain/media/mbp/db/a;", "getAll", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "mbpTokens", "", "a", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface b {
    @Nullable
    Object a(@NotNull List<HawkeyeMagicBandPlusTokens> list, @NotNull Continuation<? super List<Long>> continuation);

    @Nullable
    Object getAll(@NotNull Continuation<? super List<HawkeyeMagicBandPlusTokens>> continuation);
}
