package com.disney.wdpro.ma.support.authentication;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.service.model.OppVnInitErrorType;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.squareup.otto.StickyEventBus;
import com.squareup.otto.Subscribe;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.n;
import kotlinx.coroutines.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0096@¢\u0006\u0002\u0010\u0006¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/support/authentication/MAOnLoginListener;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "suspendUntilLogin", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "bus", "Lcom/squareup/otto/StickyEventBus;", "(Lcom/squareup/otto/StickyEventBus;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ma-authentication_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMAOnLoginListener.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MAOnLoginListener.kt\ncom/disney/wdpro/ma/support/authentication/MAOnLoginListener\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,33:1\n426#2,11:34\n*S KotlinDebug\n*F\n+ 1 MAOnLoginListener.kt\ncom/disney/wdpro/ma/support/authentication/MAOnLoginListener\n*L\n17#1:34,11\n*E\n"})
public interface MAOnLoginListener {

    @Metadata(k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        @Nullable
        public static Object suspendUntilLogin(@NotNull MAOnLoginListener mAOnLoginListener, @NotNull StickyEventBus stickyEventBus, @NotNull Continuation<? super Unit> continuation) {
            return MAOnLoginListener.super.suspendUntilLogin(stickyEventBus, continuation);
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.disney.wdpro.ma.support.authentication.MAOnLoginListener$suspendUntilLogin$2$loginListener$1] */
    static /* synthetic */ Object suspendUntilLogin$suspendImpl(MAOnLoginListener mAOnLoginListener, final StickyEventBus stickyEventBus, Continuation<? super Unit> continuation) {
        final p pVar = new p(IntrinsicsKt.intercepted(continuation), 1);
        pVar.C();
        final ?? r0 = new Object(stickyEventBus, pVar) { // from class: com.disney.wdpro.ma.support.authentication.MAOnLoginListener$suspendUntilLogin$2$loginListener$1
            final /* synthetic */ StickyEventBus $bus;
            final /* synthetic */ n<Unit> $continuation;

            {
                this.$bus = stickyEventBus;
                this.$continuation = pVar;
                stickyEventBus.register(this);
            }

            @Subscribe
            public final void onLogin(ProfileManager.LoginDataEvent event) {
                Intrinsics.checkNotNullParameter(event, "event");
                this.$bus.unregister(this);
                n<Unit> nVar = this.$continuation;
                Result.Companion companion = Result.Companion;
                nVar.resumeWith(Result.constructor-impl(Unit.INSTANCE));
            }
        };
        pVar.v(new Function1<Throwable, Unit>() { // from class: com.disney.wdpro.ma.support.authentication.MAOnLoginListener$suspendUntilLogin$2$1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(Throwable th) {
                stickyEventBus.unregister(r0);
            }
        });
        Object objU = pVar.u();
        if (objU == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objU == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objU : Unit.INSTANCE;
    }

    @Nullable
    default Object suspendUntilLogin(@NotNull StickyEventBus stickyEventBus, @NotNull Continuation<? super Unit> continuation) {
        return suspendUntilLogin$suspendImpl(this, stickyEventBus, continuation);
    }
}
