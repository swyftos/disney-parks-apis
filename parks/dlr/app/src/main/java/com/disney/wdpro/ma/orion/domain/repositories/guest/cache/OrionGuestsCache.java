package com.disney.wdpro.ma.orion.domain.repositories.guest.cache;

import com.disney.wdpro.ma.orion.domain.repositories.guest.model.OrionGuests;
import com.disney.wdpro.ma.orion.pam.payments.ui.one_click.analytics.OrionPamPaymentAnalyticsConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\bJ\u0018\u0010\t\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0004\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\n¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/guest/cache/OrionGuestsCache;", "", OrionPamPaymentAnalyticsConstants.STORE_KEY, "", "key", "", "guests", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/model/OrionGuests;", "(Ljava/lang/String;Lcom/disney/wdpro/ma/orion/domain/repositories/guest/model/OrionGuests;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "get", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface OrionGuestsCache {
    @Nullable
    Object get(@NotNull String str, @NotNull Continuation<? super OrionGuests> continuation);

    @Nullable
    Object store(@NotNull String str, @NotNull OrionGuests orionGuests, @NotNull Continuation<? super Unit> continuation);
}
