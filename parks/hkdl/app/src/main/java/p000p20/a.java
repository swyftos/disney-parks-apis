package p000p20;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.park.actionsheet.anim.ActionSheetAnimator;
import com.disney.wdpro.photopasslib.gallery.ui.model.PhotoPassVPWBadge;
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
import q70.t;
import q70.v;
import s70.i0;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Singleton
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B3\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\b\u0001\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0016R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0017R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0018R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0019R\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lp20/a;", "Lq70/v;", "Lp20/e;", "photoPassManager", "Lq70/t;", "badgeCounterViewModel", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Ls70/i0;", "navigationBarStrategy", "Lkotlinx/coroutines/l0;", "ioDispatcher", "<init>", "(Lp20/e;Lq70/t;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Ls70/i0;Lkotlinx/coroutines/l0;)V", "", "d", "()V", "", "badgeType", "a", "(Ljava/lang/String;)V", "Lp20/e;", "Lq70/t;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "Ls70/i0;", "Lkotlinx/coroutines/l0;", "Lkotlinx/coroutines/p0;", "scope", "Lkotlinx/coroutines/p0;", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class a implements v {
    private final AuthenticationManager authenticationManager;
    private final t badgeCounterViewModel;
    private final l0 ioDispatcher;
    private final i0 navigationBarStrategy;
    private final e photoPassManager;
    private final p0 scope;

    /* JADX INFO: renamed from: p20.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.park.morescreen.BadgeRefreshServiceImpl$refreshPhotoPassVPWBadge$1", f = "BadgeRefreshServiceImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
    static final class C0061a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        C0061a(Continuation<? super C0061a> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return a.this.new C0061a(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                Object objA = a.this.photoPassManager.a();
                if (objA != null) {
                    a aVar = a.this;
                    if (objA instanceof PhotoPassVPWBadge) {
                        aVar.badgeCounterViewModel.g0(new q70.a("BADGE_IN_VPW", ((PhotoPassVPWBadge) objA).getPhotoCount(), ((PhotoPassVPWBadge) objA).getMoreScreen()));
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
    public a(e eVar, t tVar, AuthenticationManager authenticationManager, i0 i0Var, @Named("ioDispatcher") l0 l0Var) {
        Intrinsics.checkNotNullParameter(eVar, "photoPassManager");
        Intrinsics.checkNotNullParameter(tVar, "badgeCounterViewModel");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(i0Var, "navigationBarStrategy");
        Intrinsics.checkNotNullParameter(l0Var, "ioDispatcher");
        this.photoPassManager = eVar;
        this.badgeCounterViewModel = tVar;
        this.authenticationManager = authenticationManager;
        this.navigationBarStrategy = i0Var;
        this.ioDispatcher = l0Var;
        this.scope = q0.a(l0Var.plus(b3.b((f2) null, 1, (Object) null)));
    }

    private final void d() {
        i.d(this.scope, (CoroutineContext) null, (r0) null, new C0061a(null), 3, (Object) null);
    }

    public void a(String badgeType) {
        Intrinsics.checkNotNullParameter(badgeType, "badgeType");
        if (this.navigationBarStrategy.getType() == i0.a.TRIP_EXPLORE && this.authenticationManager.isUserAuthenticated() && Intrinsics.areEqual(badgeType, "BADGE_IN_VPW")) {
            d();
        }
    }
}
