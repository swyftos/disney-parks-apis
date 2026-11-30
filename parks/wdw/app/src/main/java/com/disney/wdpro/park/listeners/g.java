package com.disney.wdpro.park.listeners;

import com.disney.wdpro.httpclient.authentication.model.TrustLevel;
import com.disney.wdpro.profile_ui.authentication.OAuthListener;
import com.disney.wdpro.support.badging.w;
import com.disney.wdpro.support.badging.x;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Consumer;
import javax.inject.Named;
import javax.inject.Provider;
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
import kotlinx.coroutines.b3;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001Bk\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014\u0012\b\b\u0001\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001e\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001f\u0010\u001dJ\u000f\u0010 \u001a\u00020\u001bH\u0016¢\u0006\u0004\b \u0010\u001dJ\u000f\u0010!\u001a\u00020\u001bH\u0016¢\u0006\u0004\b!\u0010\u001dJ\u001f\u0010&\u001a\u00020\u001b2\u0006\u0010#\u001a\u00020\"2\u0006\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b&\u0010'R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010(R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010)R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010*R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010+R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010,R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010-R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010.R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010/R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u00100R\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u00101R\u0014\u00103\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104¨\u00065"}, d2 = {"Lcom/disney/wdpro/park/listeners/g;", "Lcom/disney/wdpro/profile_ui/authentication/OAuthListener;", "Lm60/a;", "analyticsCacheUiPreference", "", "Lcom/disney/wdpro/support/badging/x;", "pushHandlers", "Ljava/util/Optional;", "Lcom/disney/wdpro/dash/dash_secure/k;", "dashSecureManager", "Lcom/disney/wdpro/ref_unify_messaging/manager/a;", "subscriptionListsManager", "Lcom/disney/wdpro/dash/util/a;", "cbAuthNotifier", "Lcom/disney/wdpro/park/domain/interactors/e;", "validateGuestMapPermissionInteractor", "Lcom/disney/wdpro/park/onetrust/e;", "oneTrustManager", "Lcom/disney/wdpro/dash/util/d;", "cbAuthStorage", "Ljavax/inject/Provider;", "Lcom/disney/wdpro/support/badging/w;", "badgeRefreshServiceProvider", "Lkotlinx/coroutines/l0;", "mainDispatcher", "<init>", "(Lm60/a;Ljava/util/List;Ljava/util/Optional;Lcom/disney/wdpro/ref_unify_messaging/manager/a;Lcom/disney/wdpro/dash/util/a;Lcom/disney/wdpro/park/domain/interactors/e;Lcom/disney/wdpro/park/onetrust/e;Lcom/disney/wdpro/dash/util/d;Ljavax/inject/Provider;Lkotlinx/coroutines/l0;)V", "", "onNewUserData", "()V", "onLogin", "onLogout", "onLogoutFromCurrentApp", "showSignIn", "", "isLoggedIn", "Lcom/disney/wdpro/httpclient/authentication/model/TrustLevel;", "trustLevel", "onStartup", "(ZLcom/disney/wdpro/httpclient/authentication/model/TrustLevel;)V", "Lm60/a;", "Ljava/util/List;", "Ljava/util/Optional;", "Lcom/disney/wdpro/ref_unify_messaging/manager/a;", "Lcom/disney/wdpro/dash/util/a;", "Lcom/disney/wdpro/park/domain/interactors/e;", "Lcom/disney/wdpro/park/onetrust/e;", "Lcom/disney/wdpro/dash/util/d;", "Ljavax/inject/Provider;", "Lkotlinx/coroutines/l0;", "Lkotlinx/coroutines/p0;", "coroutineScope", "Lkotlinx/coroutines/p0;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class g implements OAuthListener {
    public static final int $stable = 8;

    @NotNull
    private final m60.a analyticsCacheUiPreference;

    @NotNull
    private final Provider<w> badgeRefreshServiceProvider;

    @NotNull
    private final com.disney.wdpro.dash.util.a cbAuthNotifier;

    @NotNull
    private final com.disney.wdpro.dash.util.d cbAuthStorage;

    @NotNull
    private final p0 coroutineScope;

    @NotNull
    private final Optional<com.disney.wdpro.dash.dash_secure.k> dashSecureManager;

    @NotNull
    private final l0 mainDispatcher;

    @NotNull
    private final com.disney.wdpro.park.onetrust.e oneTrustManager;

    @NotNull
    private final List<x> pushHandlers;

    @NotNull
    private final com.disney.wdpro.ref_unify_messaging.manager.a subscriptionListsManager;

    @NotNull
    private final com.disney.wdpro.park.domain.interactors.e validateGuestMapPermissionInteractor;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.park.listeners.ParkOAuthListener$onLogin$2", f = "ParkOAuthListener.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return g.this.new a(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ((w) g.this.badgeRefreshServiceProvider.get()).a("BADGE_IN_VPW");
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.park.listeners.ParkOAuthListener$onStartup$1", f = "ParkOAuthListener.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $isLoggedIn;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(boolean z, Continuation<? super b> continuation) {
            super(2, continuation);
            this.$isLoggedIn = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit d(boolean z, com.disney.wdpro.dash.dash_secure.k kVar) {
            kVar.b(z);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void e(Function1 function1, Object obj) {
            function1.invoke(obj);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return g.this.new b(this.$isLoggedIn, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Optional optional = g.this.dashSecureManager;
            final boolean z = this.$isLoggedIn;
            final Function1 function1 = new Function1() { // from class: com.disney.wdpro.park.listeners.h
                public final Object invoke(Object obj2) {
                    return g.b.d(z, (com.disney.wdpro.dash.dash_secure.k) obj2);
                }
            };
            optional.ifPresent(new Consumer() { // from class: com.disney.wdpro.park.listeners.i
                @Override // java.util.function.Consumer
                public final void accept(Object obj2) {
                    g.b.e(function1, obj2);
                }
            });
            Iterator it = g.this.pushHandlers.iterator();
            while (it.hasNext()) {
                ((x) it.next()).b(this.$isLoggedIn);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public g(@NotNull m60.a aVar, @NotNull List<? extends x> list, @NotNull Optional<com.disney.wdpro.dash.dash_secure.k> optional, @NotNull com.disney.wdpro.ref_unify_messaging.manager.a aVar2, @NotNull com.disney.wdpro.dash.util.a aVar3, @NotNull com.disney.wdpro.park.domain.interactors.e eVar, @NotNull com.disney.wdpro.park.onetrust.e eVar2, @NotNull com.disney.wdpro.dash.util.d dVar, @NotNull Provider<w> provider, @Named("mainDispatcher") @NotNull l0 l0Var) {
        Intrinsics.checkNotNullParameter(aVar, "analyticsCacheUiPreference");
        Intrinsics.checkNotNullParameter(list, "pushHandlers");
        Intrinsics.checkNotNullParameter(optional, "dashSecureManager");
        Intrinsics.checkNotNullParameter(aVar2, "subscriptionListsManager");
        Intrinsics.checkNotNullParameter(aVar3, "cbAuthNotifier");
        Intrinsics.checkNotNullParameter(eVar, "validateGuestMapPermissionInteractor");
        Intrinsics.checkNotNullParameter(eVar2, "oneTrustManager");
        Intrinsics.checkNotNullParameter(dVar, "cbAuthStorage");
        Intrinsics.checkNotNullParameter(provider, "badgeRefreshServiceProvider");
        Intrinsics.checkNotNullParameter(l0Var, "mainDispatcher");
        this.analyticsCacheUiPreference = aVar;
        this.pushHandlers = list;
        this.dashSecureManager = optional;
        this.subscriptionListsManager = aVar2;
        this.cbAuthNotifier = aVar3;
        this.validateGuestMapPermissionInteractor = eVar;
        this.oneTrustManager = eVar2;
        this.cbAuthStorage = dVar;
        this.badgeRefreshServiceProvider = provider;
        this.mainDispatcher = l0Var;
        this.coroutineScope = q0.a(l0Var.plus(b3.b((f2) null, 1, (Object) null)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(com.disney.wdpro.dash.dash_secure.k kVar) {
        Intrinsics.checkNotNullParameter(kVar, "it");
        kVar.e();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(Function1 function1, Object obj) {
        function1.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(com.disney.wdpro.dash.dash_secure.k kVar) {
        Intrinsics.checkNotNullParameter(kVar, "it");
        kVar.d();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k(Function1 function1, Object obj) {
        function1.invoke(obj);
    }

    public void onLogin() {
        this.cbAuthStorage.d();
        this.oneTrustManager.a();
        this.validateGuestMapPermissionInteractor.execute();
        Iterator<x> it = this.pushHandlers.iterator();
        while (it.hasNext()) {
            it.next().a();
        }
        this.subscriptionListsManager.d();
        Optional<com.disney.wdpro.dash.dash_secure.k> optional = this.dashSecureManager;
        final Function1 function1 = new Function1() { // from class: com.disney.wdpro.park.listeners.c
            public final Object invoke(Object obj) {
                return g.h((com.disney.wdpro.dash.dash_secure.k) obj);
            }
        };
        optional.ifPresent(new Consumer() { // from class: com.disney.wdpro.park.listeners.d
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                g.i(function1, obj);
            }
        });
        kotlinx.coroutines.i.d(this.coroutineScope, (CoroutineContext) null, (r0) null, new a(null), 3, (Object) null);
        this.oneTrustManager.b();
    }

    public void onLogout() {
        Iterator<x> it = this.pushHandlers.iterator();
        while (it.hasNext()) {
            it.next().unregister();
        }
        this.analyticsCacheUiPreference.e();
        this.subscriptionListsManager.d();
        Optional<com.disney.wdpro.dash.dash_secure.k> optional = this.dashSecureManager;
        final Function1 function1 = new Function1() { // from class: com.disney.wdpro.park.listeners.e
            public final Object invoke(Object obj) {
                return g.j((com.disney.wdpro.dash.dash_secure.k) obj);
            }
        };
        optional.ifPresent(new Consumer() { // from class: com.disney.wdpro.park.listeners.f
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                g.k(function1, obj);
            }
        });
        this.cbAuthNotifier.b();
        this.cbAuthStorage.c();
        this.oneTrustManager.e();
    }

    public void onLogoutFromCurrentApp() {
        this.analyticsCacheUiPreference.e();
    }

    public void onNewUserData() {
    }

    public void onStartup(boolean isLoggedIn, @NotNull TrustLevel trustLevel) {
        Intrinsics.checkNotNullParameter(trustLevel, "trustLevel");
        Objects.toString(trustLevel);
        kotlinx.coroutines.i.d(this.coroutineScope, (CoroutineContext) null, (r0) null, new b(isLoggedIn, null), 3, (Object) null);
    }

    public void showSignIn() {
    }
}
