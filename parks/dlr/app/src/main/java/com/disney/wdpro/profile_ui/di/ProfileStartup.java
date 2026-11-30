package com.disney.wdpro.profile_ui.di;

import com.disney.wdpro.profile_ui.identity.IdentityManager;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001e\u0010\u0006\u001a\u00020\u00072\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00070\tH\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/profile_ui/di/ProfileStartup;", "", "identityManager", "Lcom/disney/wdpro/profile_ui/identity/IdentityManager;", "<init>", "(Lcom/disney/wdpro/profile_ui/identity/IdentityManager;)V", "initialize", "", "postInitializationCallback", "Lkotlin/Function1;", "", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ProfileStartup {

    @NotNull
    private final IdentityManager identityManager;

    /* JADX INFO: renamed from: com.disney.wdpro.profile_ui.di.ProfileStartup$initialize$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.profile_ui.di.ProfileStartup$initialize$2", f = "ProfileStartup.kt", i = {}, l = {31}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<Boolean, Unit> $postInitializationCallback;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(Function1<? super Boolean, Unit> function1, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$postInitializationCallback = function1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$0(Function1 function1, boolean z) {
            function1.invoke(Boolean.valueOf(z));
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ProfileStartup.this.new AnonymousClass2(this.$postInitializationCallback, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                IdentityManager identityManager = ProfileStartup.this.identityManager;
                final Function1<Boolean, Unit> function1 = this.$postInitializationCallback;
                IdentityManager.IdentityInitializationListener identityInitializationListener = new IdentityManager.IdentityInitializationListener() { // from class: com.disney.wdpro.profile_ui.di.c
                    @Override // com.disney.wdpro.profile_ui.identity.IdentityManager.IdentityInitializationListener
                    public final void onInitialized(boolean z) {
                        ProfileStartup.AnonymousClass2.invokeSuspend$lambda$0(function1, z);
                    }
                };
                this.label = 1;
                if (identityManager.initialize(identityInitializationListener, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public ProfileStartup(@NotNull IdentityManager identityManager) {
        Intrinsics.checkNotNullParameter(identityManager, "identityManager");
        this.identityManager = identityManager;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void initialize$default(ProfileStartup profileStartup, Function1 function1, int i, Object obj) {
        if ((i & 1) != 0) {
            function1 = new Function1() { // from class: com.disney.wdpro.profile_ui.di.b
                public final Object invoke(Object obj2) {
                    return ProfileStartup.initialize$lambda$0(((Boolean) obj2).booleanValue());
                }
            };
        }
        profileStartup.initialize(function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initialize$lambda$0(boolean z) {
        return Unit.INSTANCE;
    }

    @JvmOverloads
    public final void initialize() {
        initialize$default(this, null, 1, null);
    }

    @JvmOverloads
    public final void initialize(@NotNull Function1<? super Boolean, Unit> postInitializationCallback) {
        Intrinsics.checkNotNullParameter(postInitializationCallback, "postInitializationCallback");
        try {
            i.f((CoroutineContext) null, new AnonymousClass2(postInitializationCallback, null), 1, (Object) null);
        } catch (Exception e) {
            e.getMessage();
            postInitializationCallback.invoke(Boolean.FALSE);
        }
    }
}
