package com.disney.wdpro.opp.dine.mvvm.wasabi.presentation;

import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u0000 \u00052\u00020\u0001:\u0001\u0005J\u000e\u0010\u0002\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\u0004ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/wasabi/presentation/WasabiFoodPodGeofenceGate;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "validateGuestLocationForAutomaticRetry", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface WasabiFoodPodGeofenceGate {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/wasabi/presentation/WasabiFoodPodGeofenceGate$Companion;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "()V", "PASS_THROUGH", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/presentation/WasabiFoodPodGeofenceGate;", "getPASS_THROUGH", "()Lcom/disney/wdpro/opp/dine/mvvm/wasabi/presentation/WasabiFoodPodGeofenceGate;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        @NotNull
        private static final WasabiFoodPodGeofenceGate PASS_THROUGH = new WasabiFoodPodGeofenceGate() { // from class: com.disney.wdpro.opp.dine.mvvm.wasabi.presentation.WasabiFoodPodGeofenceGate$Companion$PASS_THROUGH$1
            @Override // com.disney.wdpro.opp.dine.mvvm.wasabi.presentation.WasabiFoodPodGeofenceGate
            public final Object validateGuestLocationForAutomaticRetry(Continuation<? super Boolean> continuation) {
                return Boxing.boxBoolean(true);
            }
        };

        private Companion() {
        }

        @NotNull
        public final WasabiFoodPodGeofenceGate getPASS_THROUGH() {
            return PASS_THROUGH;
        }
    }

    @Nullable
    Object validateGuestLocationForAutomaticRetry(@NotNull Continuation<? super Boolean> continuation);
}
