package com.disney.wdpro.ma.orion.domain.repositories.park;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H¦@¢\u0006\u0002\u0010\u0006J\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u0005H¦@¢\u0006\u0002\u0010\bJ\u0010\u0010\t\u001a\u0004\u0018\u00010\u0005H¦@¢\u0006\u0002\u0010\b¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/park/OrionParkPreselectionChannel;", "", "put", "", "parkId", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "consume", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "peek", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface OrionParkPreselectionChannel {
    @Nullable
    Object consume(@NotNull Continuation<? super String> continuation);

    @Nullable
    Object peek(@NotNull Continuation<? super String> continuation);

    @Nullable
    Object put(@Nullable String str, @NotNull Continuation<? super Unit> continuation);
}
