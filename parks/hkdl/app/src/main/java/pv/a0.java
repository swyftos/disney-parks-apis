package pv;

import com.disney.hkdlprofile.hkdlauthentication.OAuthListener;
import com.disney.wdpro.httpclient.authentication.model.TrustLevel;
import com.disney.wdpro.ma.das.domain.repositories.eligibility.cache.FdsUserEligibilityCache;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Consumer;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.r0;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\b\u0001\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0017\u0010\u0015J\u000f\u0010\u0018\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0018\u0010\u0015J\u000f\u0010\u0019\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0019\u0010\u0015J#\u0010\u001e\u001a\u00020\u00132\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010 R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010!R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\"R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010#R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010$R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010%R\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010&R\u0014\u0010(\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006*"}, d2 = {"Lpv/a0;", "Lcom/disney/hkdlprofile/hkdlauthentication/OAuthListener;", "Lo60/a;", "analyticsCacheUiPreference", "Ljava/util/Optional;", "Lcom/disney/wdpro/dash/dash_secure/h;", "dashSecureManager", "Lr60/a;", "subscriptionListsManager", "Lkp/a;", "cbAuthNotifier", "Lkp/d;", "cbAuthStorage", "Lcom/disney/wdpro/ma/das/domain/repositories/eligibility/cache/FdsUserEligibilityCache;", "fdsUserEligibilityCache", "Lkotlinx/coroutines/l0;", "mainDispatcher", "<init>", "(Lo60/a;Ljava/util/Optional;Lr60/a;Lkp/a;Lkp/d;Lcom/disney/wdpro/ma/das/domain/repositories/eligibility/cache/FdsUserEligibilityCache;Lkotlinx/coroutines/l0;)V", "", "onNewUserData", "()V", "onLogin", "onLogout", "onLogoutFromCurrentApp", "showSignIn", "", "isLoggedIn", "Lcom/disney/wdpro/httpclient/authentication/model/TrustLevel;", "trustLevel", "onStartUp", "(Ljava/lang/Boolean;Lcom/disney/wdpro/httpclient/authentication/model/TrustLevel;)V", "Lo60/a;", "Ljava/util/Optional;", "Lr60/a;", "Lkp/a;", "Lkp/d;", "Lcom/disney/wdpro/ma/das/domain/repositories/eligibility/cache/FdsUserEligibilityCache;", "Lkotlinx/coroutines/l0;", "Lkotlinx/coroutines/p0;", "coroutineScope", "Lkotlinx/coroutines/p0;", "hkdl-bundle-8.26-unsigned_20261016.1_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a0 implements OAuthListener {
    private final o60.a analyticsCacheUiPreference;
    private final kp.a cbAuthNotifier;
    private final kp.d cbAuthStorage;
    private final p0 coroutineScope;
    private final Optional<com.disney.wdpro.dash.dash_secure.h> dashSecureManager;
    private final FdsUserEligibilityCache fdsUserEligibilityCache;
    private final l0 mainDispatcher;
    private final r60.a subscriptionListsManager;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hkdl.HKDLParkOAuthListener$onStartUp$1", f = "HKDLParkOAuthListener.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nHKDLParkOAuthListener.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HKDLParkOAuthListener.kt\ncom/disney/wdpro/hkdl/HKDLParkOAuthListener$onStartUp$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,81:1\n1#2:82\n*E\n"})
    static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Boolean $isLoggedIn;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Boolean bool, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$isLoggedIn = bool;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit d(Boolean bool, com.disney.wdpro.dash.dash_secure.h hVar) {
            if (bool != null) {
                hVar.c(bool.booleanValue());
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void e(Function1 function1, Object obj) {
            function1.invoke(obj);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return a0.this.new a(this.$isLoggedIn, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Optional optional = a0.this.dashSecureManager;
            final Boolean bool = this.$isLoggedIn;
            final Function1 function1 = new Function1() { // from class: pv.y
                public final Object invoke(Object obj2) {
                    return a0.a.d(bool, (com.disney.wdpro.dash.dash_secure.h) obj2);
                }
            };
            optional.ifPresent(new Consumer() { // from class: pv.z
                @Override // java.util.function.Consumer
                public final void accept(Object obj2) {
                    a0.a.e(function1, obj2);
                }
            });
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public a0(o60.a aVar, Optional<com.disney.wdpro.dash.dash_secure.h> optional, r60.a aVar2, kp.a aVar3, kp.d dVar, FdsUserEligibilityCache fdsUserEligibilityCache, @Named("mainDispatcher") l0 l0Var) {
        Intrinsics.checkNotNullParameter(aVar, "analyticsCacheUiPreference");
        Intrinsics.checkNotNullParameter(optional, "dashSecureManager");
        Intrinsics.checkNotNullParameter(aVar2, "subscriptionListsManager");
        Intrinsics.checkNotNullParameter(aVar3, "cbAuthNotifier");
        Intrinsics.checkNotNullParameter(dVar, "cbAuthStorage");
        Intrinsics.checkNotNullParameter(fdsUserEligibilityCache, "fdsUserEligibilityCache");
        Intrinsics.checkNotNullParameter(l0Var, "mainDispatcher");
        this.analyticsCacheUiPreference = aVar;
        this.dashSecureManager = optional;
        this.subscriptionListsManager = aVar2;
        this.cbAuthNotifier = aVar3;
        this.cbAuthStorage = dVar;
        this.fdsUserEligibilityCache = fdsUserEligibilityCache;
        this.mainDispatcher = l0Var;
        this.coroutineScope = q0.a(l0Var.plus(b3.b((f2) null, 1, (Object) null)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(com.disney.wdpro.dash.dash_secure.h hVar) {
        Intrinsics.checkNotNullParameter(hVar, "it");
        hVar.e();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(Function1 function1, Object obj) {
        function1.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(com.disney.wdpro.dash.dash_secure.h hVar) {
        Intrinsics.checkNotNullParameter(hVar, "it");
        hVar.d();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(Function1 function1, Object obj) {
        function1.invoke(obj);
    }

    @Override // com.disney.hkdlprofile.hkdlauthentication.OAuthListener
    public void onLogin() {
        this.cbAuthStorage.d();
        this.subscriptionListsManager.c();
        Optional<com.disney.wdpro.dash.dash_secure.h> optional = this.dashSecureManager;
        final Function1 function1 = new Function1() { // from class: pv.u
            public final Object invoke(Object obj) {
                return a0.f((com.disney.wdpro.dash.dash_secure.h) obj);
            }
        };
        optional.ifPresent(new Consumer() { // from class: pv.v
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                a0.g(function1, obj);
            }
        });
    }

    @Override // com.disney.hkdlprofile.hkdlauthentication.OAuthListener
    public void onLogout() {
        this.analyticsCacheUiPreference.e();
        this.subscriptionListsManager.c();
        Optional<com.disney.wdpro.dash.dash_secure.h> optional = this.dashSecureManager;
        final Function1 function1 = new Function1() { // from class: pv.w
            public final Object invoke(Object obj) {
                return a0.h((com.disney.wdpro.dash.dash_secure.h) obj);
            }
        };
        optional.ifPresent(new Consumer() { // from class: pv.x
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                a0.i(function1, obj);
            }
        });
        this.cbAuthNotifier.b();
        this.cbAuthStorage.c();
        this.fdsUserEligibilityCache.invalidate();
    }

    @Override // com.disney.hkdlprofile.hkdlauthentication.OAuthListener
    public void onLogoutFromCurrentApp() {
        this.analyticsCacheUiPreference.e();
        this.subscriptionListsManager.c();
        this.fdsUserEligibilityCache.invalidate();
    }

    @Override // com.disney.wdpro.httpclient.authentication.AuthenticatorListener
    public void onNewUserData() {
    }

    @Override // com.disney.hkdlprofile.hkdlauthentication.OAuthListener
    public void onStartUp(Boolean isLoggedIn, TrustLevel trustLevel) {
        Objects.toString(trustLevel);
        kotlinx.coroutines.i.d(this.coroutineScope, (CoroutineContext) null, (r0) null, new a(isLoggedIn, null), 3, (Object) null);
    }

    @Override // com.disney.wdpro.httpclient.authentication.AuthenticatorListener
    public void showSignIn() {
    }
}
