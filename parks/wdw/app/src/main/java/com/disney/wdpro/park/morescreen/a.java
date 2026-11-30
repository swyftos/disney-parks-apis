package com.disney.wdpro.park.morescreen;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.photopasslib.gallery.ui.model.PhotoPassVPWBadge;
import com.disney.wdpro.support.badging.u;
import com.disney.wdpro.support.badging.w;
import com.disney.wdpro.support.bottombar.i0;
import javax.inject.Inject;
import javax.inject.Named;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes22.dex */
@Singleton
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B3\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\b\u0001\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0016R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0017R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0018R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0019R\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/park/morescreen/a;", "Lcom/disney/wdpro/support/badging/w;", "Lcom/disney/wdpro/park/morescreen/e;", "photoPassManager", "Lcom/disney/wdpro/support/badging/u;", "badgeCounterViewModel", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lcom/disney/wdpro/support/bottombar/i0;", "navigationBarStrategy", "Lkotlinx/coroutines/l0;", "ioDispatcher", "<init>", "(Lcom/disney/wdpro/park/morescreen/e;Lcom/disney/wdpro/support/badging/u;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/support/bottombar/i0;Lkotlinx/coroutines/l0;)V", "", "d", "()V", "", "badgeType", "a", "(Ljava/lang/String;)V", "Lcom/disney/wdpro/park/morescreen/e;", "Lcom/disney/wdpro/support/badging/u;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "Lcom/disney/wdpro/support/bottombar/i0;", "Lkotlinx/coroutines/l0;", "Lkotlinx/coroutines/p0;", "scope", "Lkotlinx/coroutines/p0;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a implements w {
    public static final int $stable = 8;

    @NotNull
    private final AuthenticationManager authenticationManager;

    @NotNull
    private final u badgeCounterViewModel;

    @NotNull
    private final l0 ioDispatcher;

    @NotNull
    private final i0 navigationBarStrategy;

    @NotNull
    private final e photoPassManager;

    @NotNull
    private final p0 scope;

    /* JADX INFO: renamed from: com.disney.wdpro.park.morescreen.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.park.morescreen.BadgeRefreshServiceImpl$refreshPhotoPassVPWBadge$1", f = "BadgeRefreshServiceImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C0020a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        C0020a(Continuation<? super C0020a> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return a.this.new C0020a(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                Object objFetchPhotoPassVPWBadge = a.this.photoPassManager.fetchPhotoPassVPWBadge();
                if (objFetchPhotoPassVPWBadge != null) {
                    a aVar = a.this;
                    if (objFetchPhotoPassVPWBadge instanceof PhotoPassVPWBadge) {
                        aVar.badgeCounterViewModel.T(new com.disney.wdpro.support.badging.a("BADGE_IN_VPW", ((PhotoPassVPWBadge) objFetchPhotoPassVPWBadge).getPhotoCount(), ((PhotoPassVPWBadge) objFetchPhotoPassVPWBadge).getMoreScreen()));
                    }
                }
            } catch (Exception e) {
                e.getCause();
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public a(@NotNull e eVar, @NotNull u uVar, @NotNull AuthenticationManager authenticationManager, @NotNull i0 i0Var, @Named("ioDispatcher") @NotNull l0 l0Var) {
        Intrinsics.checkNotNullParameter(eVar, "photoPassManager");
        Intrinsics.checkNotNullParameter(uVar, "badgeCounterViewModel");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(i0Var, "navigationBarStrategy");
        Intrinsics.checkNotNullParameter(l0Var, "ioDispatcher");
        this.photoPassManager = eVar;
        this.badgeCounterViewModel = uVar;
        this.authenticationManager = authenticationManager;
        this.navigationBarStrategy = i0Var;
        this.ioDispatcher = l0Var;
        this.scope = q0.a(l0Var.plus(b3.b((f2) null, 1, (Object) null)));
    }

    private final void d() {
        i.d(this.scope, (CoroutineContext) null, (r0) null, new C0020a(null), 3, (Object) null);
    }

    public void a(@NotNull String badgeType) {
        Intrinsics.checkNotNullParameter(badgeType, "badgeType");
        if (this.navigationBarStrategy.getType() == i0.a.TRIP_EXPLORE && this.authenticationManager.isUserAuthenticated() && Intrinsics.areEqual(badgeType, "BADGE_IN_VPW")) {
            d();
        }
    }
}
