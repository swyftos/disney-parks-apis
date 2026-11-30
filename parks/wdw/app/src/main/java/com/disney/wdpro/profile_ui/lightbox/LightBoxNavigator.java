package com.disney.wdpro.profile_ui.lightbox;

import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.aligator.c;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.identity.IdentityManager;
import com.disney.wdpro.profile_ui.identity.events.IdentityEvent;
import com.disney.wdpro.profile_ui.identity.model.IdentityException;
import com.disney.wdpro.profile_ui.utils.NewRelicLogger;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\u0018\u00002\u00020\u0001B+\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ \u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0082@¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0017\u0010\u0018J+\u0010\u001d\u001a\u00020\u001b2\u000e\b\u0002\u0010\u001a\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00192\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0007¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010%\u001a\u0004\b&\u0010'R\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010%\u001a\u0004\b(\u0010'¨\u0006)"}, d2 = {"Lcom/disney/wdpro/profile_ui/lightbox/LightBoxNavigator;", "", "Lcom/disney/wdpro/profile_ui/identity/IdentityManager;", "identityManager", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lkotlinx/coroutines/l0;", "defaultDispatcher", "mainDispatcher", "<init>", "(Lcom/disney/wdpro/profile_ui/identity/IdentityManager;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lkotlinx/coroutines/l0;Lkotlinx/coroutines/l0;)V", "Lcom/disney/wdpro/profile_ui/lightbox/LightBoxNavigatorAction;", "lightBoxNavigatorAction", "Lcom/disney/wdpro/profile_ui/utils/NewRelicLogger$EventData;", "eventData", "Lcom/disney/wdpro/profile_ui/identity/events/IdentityEvent;", "navigateWithLightBox", "(Lcom/disney/wdpro/profile_ui/lightbox/LightBoxNavigatorAction;Lcom/disney/wdpro/profile_ui/utils/NewRelicLogger$EventData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/profile_ui/lightbox/LightBoxNavigationEntry;", "lightBoxNavigationEntry", "Lcom/disney/wdpro/aligator/c;", "navigator", "", "navigate", "(Lcom/disney/wdpro/profile_ui/lightbox/LightBoxNavigationEntry;Lcom/disney/wdpro/aligator/c;)V", "Lcom/disney/wdpro/aligator/NavigationEntry;", "navigationEntry", "", "requiresHighTrust", "requiresAuthentication", "(Lcom/disney/wdpro/aligator/NavigationEntry;Ljava/lang/Boolean;)Z", "Lcom/disney/wdpro/profile_ui/identity/IdentityManager;", "getIdentityManager", "()Lcom/disney/wdpro/profile_ui/identity/IdentityManager;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "getAuthenticationManager", "()Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "Lkotlinx/coroutines/l0;", "getDefaultDispatcher", "()Lkotlinx/coroutines/l0;", "getMainDispatcher", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class LightBoxNavigator {

    @NotNull
    private final AuthenticationManager authenticationManager;

    @NotNull
    private final l0 defaultDispatcher;

    @NotNull
    private final IdentityManager identityManager;

    @NotNull
    private final l0 mainDispatcher;

    /* JADX INFO: renamed from: com.disney.wdpro.profile_ui.lightbox.LightBoxNavigator$navigateWithLightBox$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/profile_ui/identity/events/IdentityEvent;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/profile_ui/identity/events/IdentityEvent;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.profile_ui.lightbox.LightBoxNavigator$navigateWithLightBox$2", f = "LightBoxNavigator.kt", i = {}, l = {78, 82, 87, 91, 95}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super IdentityEvent>, Object> {
        final /* synthetic */ NewRelicLogger.EventData $eventData;
        final /* synthetic */ LightBoxNavigatorAction $lightBoxNavigatorAction;
        int label;
        final /* synthetic */ LightBoxNavigator this$0;

        /* JADX INFO: renamed from: com.disney.wdpro.profile_ui.lightbox.LightBoxNavigator$navigateWithLightBox$2$WhenMappings */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[LightBoxNavigatorAction.values().length];
                try {
                    iArr[LightBoxNavigatorAction.SIGN_IN.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[LightBoxNavigatorAction.REAUTH.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[LightBoxNavigatorAction.CREATE_ACCOUNT.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[LightBoxNavigatorAction.UPDATE_PROFILE.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[LightBoxNavigatorAction.SECONDARY_SIGN_IN.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(LightBoxNavigatorAction lightBoxNavigatorAction, LightBoxNavigator lightBoxNavigator, NewRelicLogger.EventData eventData, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$lightBoxNavigatorAction = lightBoxNavigatorAction;
            this.this$0 = lightBoxNavigator;
            this.$eventData = eventData;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$lightBoxNavigatorAction, this.this$0, this.$eventData, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x0062, code lost:
        
            if (r8 == r0) goto L46;
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x0082, code lost:
        
            if (r8 == r0) goto L46;
         */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x00a2, code lost:
        
            if (r8 == r0) goto L46;
         */
        /* JADX WARN: Code restructure failed: missing block: B:40:0x00bd, code lost:
        
            if (r8 == r0) goto L46;
         */
        /* JADX WARN: Code restructure failed: missing block: B:45:0x00d8, code lost:
        
            if (r8 == r0) goto L46;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException, IdentityException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                    return (IdentityEvent) obj;
                }
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    return (IdentityEvent) obj;
                }
                if (i == 3) {
                    ResultKt.throwOnFailure(obj);
                    return (IdentityEvent) obj;
                }
                if (i == 4) {
                    ResultKt.throwOnFailure(obj);
                    return (IdentityEvent) obj;
                }
                if (i != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return (IdentityEvent) obj;
            }
            ResultKt.throwOnFailure(obj);
            int i2 = WhenMappings.$EnumSwitchMapping$0[this.$lightBoxNavigatorAction.ordinal()];
            if (i2 == 1) {
                Thread.currentThread().getName();
                IdentityManager identityManager = this.this$0.getIdentityManager();
                NewRelicLogger.EventData eventData = this.$eventData;
                this.label = 1;
                obj = identityManager.launchIdentityFlow(eventData, this);
            } else if (i2 == 2) {
                Thread.currentThread().getName();
                IdentityManager identityManager2 = this.this$0.getIdentityManager();
                NewRelicLogger.EventData eventData2 = this.$eventData;
                this.label = 2;
                obj = identityManager2.launchReauth(eventData2, this);
            } else if (i2 == 3) {
                Thread.currentThread().getName();
                this.$eventData.setCreateAccount(true);
                IdentityManager identityManager3 = this.this$0.getIdentityManager();
                NewRelicLogger.EventData eventData3 = this.$eventData;
                this.label = 3;
                obj = identityManager3.launchIdentityFlow(eventData3, this);
            } else if (i2 == 4) {
                Thread.currentThread().getName();
                IdentityManager identityManager4 = this.this$0.getIdentityManager();
                this.label = 4;
                obj = identityManager4.launchProfile(this);
            } else {
                if (i2 != 5) {
                    throw new NoWhenBranchMatchedException();
                }
                Thread.currentThread().getName();
                IdentityManager identityManager5 = this.this$0.getIdentityManager();
                NewRelicLogger.EventData eventData4 = this.$eventData;
                this.label = 5;
                obj = identityManager5.launchSecondarySignIn(eventData4, this);
            }
            return coroutine_suspended;
        }

        public final Object invoke(p0 p0Var, Continuation<? super IdentityEvent> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public LightBoxNavigator(@NotNull IdentityManager identityManager, @NotNull AuthenticationManager authenticationManager, @NotNull l0 l0Var, @Named("mainDispatcher") @NotNull l0 l0Var2) {
        Intrinsics.checkNotNullParameter(identityManager, "identityManager");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(l0Var, "defaultDispatcher");
        Intrinsics.checkNotNullParameter(l0Var2, "mainDispatcher");
        this.identityManager = identityManager;
        this.authenticationManager = authenticationManager;
        this.defaultDispatcher = l0Var;
        this.mainDispatcher = l0Var2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object navigateWithLightBox(LightBoxNavigatorAction lightBoxNavigatorAction, NewRelicLogger.EventData eventData, Continuation<? super IdentityEvent> continuation) {
        return i.g(this.defaultDispatcher, new AnonymousClass2(lightBoxNavigatorAction, this, eventData, null), continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ boolean requiresAuthentication$default(LightBoxNavigator lightBoxNavigator, NavigationEntry navigationEntry, Boolean bool, int i, Object obj) {
        if ((i & 1) != 0) {
            navigationEntry = null;
        }
        if ((i & 2) != 0) {
            bool = Boolean.FALSE;
        }
        return lightBoxNavigator.requiresAuthentication(navigationEntry, bool);
    }

    @NotNull
    public final AuthenticationManager getAuthenticationManager() {
        return this.authenticationManager;
    }

    @NotNull
    public final l0 getDefaultDispatcher() {
        return this.defaultDispatcher;
    }

    @NotNull
    public final IdentityManager getIdentityManager() {
        return this.identityManager;
    }

    @NotNull
    public final l0 getMainDispatcher() {
        return this.mainDispatcher;
    }

    public final void navigate(@NotNull LightBoxNavigationEntry lightBoxNavigationEntry, @NotNull c navigator) {
        Intrinsics.checkNotNullParameter(lightBoxNavigationEntry, "lightBoxNavigationEntry");
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        Thread.currentThread().getName();
        this.identityManager.setStickyEventListenerIds(lightBoxNavigationEntry.getStickyEventListenerIds());
        LightBoxNavigatorAction lightBoxNavigatorAction = (LightBoxNavigatorAction) lightBoxNavigationEntry.getTarget();
        if (lightBoxNavigatorAction != null) {
            i.d(q0.a(this.mainDispatcher), (CoroutineContext) null, (r0) null, new LightBoxNavigator$navigate$1$1(this, lightBoxNavigatorAction, lightBoxNavigationEntry, navigator, null), 3, (Object) null);
        }
    }

    @JvmOverloads
    public final boolean requiresAuthentication() {
        return requiresAuthentication$default(this, null, null, 3, null);
    }

    @JvmOverloads
    public final boolean requiresAuthentication(@Nullable NavigationEntry<?> navigationEntry) {
        return requiresAuthentication$default(this, navigationEntry, null, 2, null);
    }

    @JvmOverloads
    public final boolean requiresAuthentication(@Nullable NavigationEntry<?> navigationEntry, @Nullable Boolean requiresHighTrust) {
        if (navigationEntry == null || !navigationEntry.isLoginRequired()) {
            return false;
        }
        if (this.authenticationManager.isUserAuthenticated()) {
            return Intrinsics.areEqual(requiresHighTrust, Boolean.TRUE) && this.identityManager.getTrustLevel().isNotHigh();
        }
        return true;
    }
}
