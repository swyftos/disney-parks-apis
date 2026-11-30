package com.disney.wdpro.eservices_ui.olci.data;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import zm0.h0;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/PaymentManager;", "", "Lcom/disney/wdpro/eservices_ui/olci/data/PaymentManagerImpl$PaymentEvent;", "paymentEvent", "", "sendEvent", "(Lcom/disney/wdpro/eservices_ui/olci/data/PaymentManagerImpl$PaymentEvent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lzm0/h0;", "getPaymentEvents", "()Lzm0/h0;", "paymentEvents", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface PaymentManager {
    @NotNull
    h0<PaymentManagerImpl.PaymentEvent> getPaymentEvents();

    @Nullable
    Object sendEvent(@NotNull PaymentManagerImpl.PaymentEvent paymentEvent, @NotNull Continuation<? super Unit> continuation);
}
