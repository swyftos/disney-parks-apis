package com.disney.wdpro.ma.orion.ui.pam;

import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\b\u001a\u00020\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006J\u0006\u0010\n\u001a\u00020\u0007J\u0006\u0010\u000b\u001a\u00020\u0007R\u001c\u0010\u0004\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/CheckoutSucceededEvent;", "", "<init>", "()V", "callback", "Ljava/util/concurrent/atomic/AtomicReference;", "Lkotlin/Function0;", "", "register", "onSuccess", "invoke", "clear", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CheckoutSucceededEvent {

    @NotNull
    public static final CheckoutSucceededEvent INSTANCE = new CheckoutSucceededEvent();

    @NotNull
    private static final AtomicReference<Function0<Unit>> callback = new AtomicReference<>(null);
    public static final int $stable = 8;

    private CheckoutSucceededEvent() {
    }

    public final void clear() {
        callback.set(null);
    }

    public final void invoke() {
        Function0<Unit> andSet = callback.getAndSet(null);
        if (andSet != null) {
            andSet.invoke();
        }
    }

    public final void register(@NotNull Function0<Unit> onSuccess) {
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        callback.set(onSuccess);
    }
}
