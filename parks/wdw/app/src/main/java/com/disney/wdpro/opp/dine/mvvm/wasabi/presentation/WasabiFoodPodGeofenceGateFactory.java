package com.disney.wdpro.opp.dine.mvvm.wasabi.presentation;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import java.util.function.Consumer;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.p;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u0004\u001a\u00020\u00052\u0018\u0010\u0006\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0004\u0012\u00020\n0\u0007H\u0007¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/wasabi/presentation/WasabiFoodPodGeofenceGateFactory;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "()V", "fromCallback", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/presentation/WasabiFoodPodGeofenceGate;", "validate", "Lkotlin/Function1;", "Ljava/util/function/Consumer;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class WasabiFoodPodGeofenceGateFactory {
    public static final int $stable = 0;

    @NotNull
    public static final WasabiFoodPodGeofenceGateFactory INSTANCE = new WasabiFoodPodGeofenceGateFactory();

    private WasabiFoodPodGeofenceGateFactory() {
    }

    @JvmStatic
    @NotNull
    public static final WasabiFoodPodGeofenceGate fromCallback(@NotNull final Function1<? super Consumer<Boolean>, Unit> validate) {
        Intrinsics.checkNotNullParameter(validate, "validate");
        return new WasabiFoodPodGeofenceGate() { // from class: com.disney.wdpro.opp.dine.mvvm.wasabi.presentation.WasabiFoodPodGeofenceGateFactory.fromCallback.1
            @Override // com.disney.wdpro.opp.dine.mvvm.wasabi.presentation.WasabiFoodPodGeofenceGate
            public final Object validateGuestLocationForAutomaticRetry(Continuation<? super Boolean> continuation) {
                Function1<Consumer<Boolean>, Unit> function1 = validate;
                final p pVar = new p(IntrinsicsKt.intercepted(continuation), 1);
                pVar.C();
                function1.invoke(new Consumer() { // from class: com.disney.wdpro.opp.dine.mvvm.wasabi.presentation.WasabiFoodPodGeofenceGateFactory$fromCallback$1$1$1
                    @Override // java.util.function.Consumer
                    public final void accept(Boolean bool) {
                        Intrinsics.checkNotNullParameter(bool, "passed");
                        if (pVar.isActive()) {
                            pVar.resumeWith(Result.constructor-impl(bool));
                        }
                    }
                });
                Object objU = pVar.u();
                if (objU == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended(continuation);
                }
                return objU;
            }
        };
    }
}
