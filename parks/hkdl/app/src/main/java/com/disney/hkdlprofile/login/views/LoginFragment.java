package com.disney.hkdlprofile.login.views;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.r;
import androidx.lifecycle.f0;
import androidx.lifecycle.s;
import androidx.lifecycle.u;
import androidx.lifecycle.u1;
import androidx.lifecycle.w1;
import androidx.lifecycle.x1;
import androidx.lifecycle.z0;
import com.disney.hkdlcore.databinding.HkdlToolbarBinding;
import com.disney.hkdlcore.di.managers.CommonResourceStatus;
import com.disney.hkdlcore.views.components.EmailMobileTextField;
import com.disney.hkdlcore.views.components.HKDLToolbar;
import com.disney.hkdlcore.views.components.NavbarType;
import com.disney.hkdlprofile.analytics.AnalyticsConstants;
import com.disney.hkdlprofile.common.HKDLBaseActivity;
import com.disney.hkdlprofile.common.HKDLBaseFragment;
import com.disney.hkdlprofile.databinding.FragmentLoginBinding;
import com.disney.hkdlprofile.databinding.ProfileEmptyViewBinding;
import com.disney.hkdlprofile.extension.ViewXKt;
import com.disney.hkdlprofile.login.viewmodels.AuthLoginViewModel;
import com.disney.hkdlprofile.login.viewmodels.LoginViewModel;
import com.disney.hkdlprofile.login.viewmodels.entity.LoginResult;
import com.disney.hkdlprofile.model.HKDLProfileEnvironmentKt;
import com.disney.hkdlprofile.utils.BiometricUtils;
import com.disney.hkdlprofile.utils.ExtensionsKt;
import com.disney.hkdlprofile.weblogin.EmptyStatus;
import com.disney.id.android.core.migration.IdentityMigrationHandler;
import com.disney.wdpro.support.views.HyperionButton;
import com.google.android.material.textfield.TextInputEditText;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 '2\u00020\u0001:\u0001'B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0016\u001a\u00020\u0017H\u0016J\b\u0010\u0018\u001a\u00020\u0019H\u0002J&\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\u0010 \u001a\u0004\u0018\u00010!H\u0016J\b\u0010\"\u001a\u00020\u0019H\u0016J\b\u0010#\u001a\u00020\u0019H\u0016J\u001a\u0010$\u001a\u00020\u00192\u0006\u0010%\u001a\u00020\u001b2\b\u0010 \u001a\u0004\u0018\u00010!H\u0016J\b\u0010&\u001a\u00020\u0019H\u0016R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\f\u0010\rR\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\u00020\u00108BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lcom/disney/hkdlprofile/login/views/LoginFragment;", "Lcom/disney/hkdlprofile/common/HKDLBaseFragment;", "<init>", "()V", "viewModel", "Lcom/disney/hkdlprofile/login/viewmodels/LoginViewModel;", "getViewModel", "()Lcom/disney/hkdlprofile/login/viewmodels/LoginViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "authLoginViewModel", "Lcom/disney/hkdlprofile/login/viewmodels/AuthLoginViewModel;", "getAuthLoginViewModel", "()Lcom/disney/hkdlprofile/login/viewmodels/AuthLoginViewModel;", "authLoginViewModel$delegate", "_binding", "Lcom/disney/hkdlprofile/databinding/FragmentLoginBinding;", "binding", "getBinding", "()Lcom/disney/hkdlprofile/databinding/FragmentLoginBinding;", "isBiometricLogin", "", "getNavbarType", "Lcom/disney/hkdlcore/views/components/NavbarType$Back;", "setAutomatedTestingTags", "", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "setStringResources", "observeViewModel", "onViewCreated", "view", "onDestroyView", "Companion", "hkdlprofile_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLoginFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LoginFragment.kt\ncom/disney/hkdlprofile/login/views/LoginFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 4 TextView.kt\nandroidx/core/widget/TextViewKt\n*L\n1#1,307:1\n106#2,15:308\n106#2,15:323\n216#3,2:338\n48#4,19:340\n84#4,3:359\n*S KotlinDebug\n*F\n+ 1 LoginFragment.kt\ncom/disney/hkdlprofile/login/views/LoginFragment\n*L\n36#1:308,15\n37#1:323,15\n68#1:338,2\n107#1:340,19\n107#1:359,3\n*E\n"})
public final class LoginFragment extends HKDLBaseFragment {
    public static final String FORGET_PASSWORD_URL = "/forget-password";
    private FragmentLoginBinding _binding;

    /* JADX INFO: renamed from: authLoginViewModel$delegate, reason: from kotlin metadata */
    private final Lazy authLoginViewModel;
    private boolean isBiometricLogin;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel;

    /* JADX INFO: renamed from: com.disney.hkdlprofile.login.views.LoginFragment$observeViewModel$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.hkdlprofile.login.views.LoginFragment$observeViewModel$1", f = "LoginFragment.kt", i = {}, l = {211}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        /* JADX INFO: renamed from: com.disney.hkdlprofile.login.views.LoginFragment$observeViewModel$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.hkdlprofile.login.views.LoginFragment$observeViewModel$1$1", f = "LoginFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class C00051 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ LoginFragment this$0;

            /* JADX INFO: renamed from: com.disney.hkdlprofile.login.views.LoginFragment$observeViewModel$1$1$1, reason: invalid class name and collision with other inner class name */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
            @DebugMetadata(c = "com.disney.hkdlprofile.login.views.LoginFragment$observeViewModel$1$1$1", f = "LoginFragment.kt", i = {}, l = {213}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            static final class C00061 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
                int label;
                final /* synthetic */ LoginFragment this$0;

                /* JADX INFO: renamed from: com.disney.hkdlprofile.login.views.LoginFragment$observeViewModel$1$1$1$1, reason: invalid class name and collision with other inner class name */
                @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/disney/hkdlcore/di/managers/CommonResourceStatus;", "kotlin.jvm.PlatformType"}, k = 3, mv = {2, 2, 0}, xi = 48)
                @DebugMetadata(c = "com.disney.hkdlprofile.login.views.LoginFragment$observeViewModel$1$1$1$1", f = "LoginFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
                static final class C00071 extends SuspendLambda implements Function2<CommonResourceStatus, Continuation<? super Unit>, Object> {
                    /* synthetic */ Object L$0;
                    int label;
                    final /* synthetic */ LoginFragment this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    C00071(LoginFragment loginFragment, Continuation<? super C00071> continuation) {
                        super(2, continuation);
                        this.this$0 = loginFragment;
                    }

                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        C00071 c00071 = new C00071(this.this$0, continuation);
                        c00071.L$0 = obj;
                        return c00071;
                    }

                    public final Object invoke(CommonResourceStatus commonResourceStatus, Continuation<? super Unit> continuation) {
                        return create(commonResourceStatus, continuation).invokeSuspend(Unit.INSTANCE);
                    }

                    public final Object invokeSuspend(Object obj) {
                        CommonResourceStatus commonResourceStatus = (CommonResourceStatus) this.L$0;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        if (this.label != 0) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        AuthLoginViewModel authLoginViewModel = this.this$0.getAuthLoginViewModel();
                        Intrinsics.checkNotNull(commonResourceStatus);
                        authLoginViewModel.onResourceStateChanged(commonResourceStatus);
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C00061(LoginFragment loginFragment, Continuation<? super C00061> continuation) {
                    super(2, continuation);
                    this.this$0 = loginFragment;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C00061(this.this$0, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        ln0.i<CommonResourceStatus> iVarIsResourceUpdated = this.this$0.getAuthLoginViewModel().isResourceUpdated();
                        C00071 c00071 = new C00071(this.this$0, null);
                        this.label = 1;
                        if (ln0.k.l(iVarIsResourceUpdated, c00071, this) == coroutine_suspended) {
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

            /* JADX INFO: renamed from: com.disney.hkdlprofile.login.views.LoginFragment$observeViewModel$1$1$2, reason: invalid class name */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
            @DebugMetadata(c = "com.disney.hkdlprofile.login.views.LoginFragment$observeViewModel$1$1$2", f = "LoginFragment.kt", i = {}, l = {219}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
                int label;
                final /* synthetic */ LoginFragment this$0;

                /* JADX INFO: renamed from: com.disney.hkdlprofile.login.views.LoginFragment$observeViewModel$1$1$2$1, reason: invalid class name and collision with other inner class name */
                @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
                static final class C00081<T> implements ln0.j {
                    final /* synthetic */ LoginFragment this$0;

                    /* JADX INFO: renamed from: com.disney.hkdlprofile.login.views.LoginFragment$observeViewModel$1$1$2$1$WhenMappings */
                    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
                    public static final /* synthetic */ class WhenMappings {
                        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                        static {
                            int[] iArr = new int[LoginResult.values().length];
                            try {
                                iArr[LoginResult.SUCCESS.ordinal()] = 1;
                            } catch (NoSuchFieldError unused) {
                            }
                            try {
                                iArr[LoginResult.FAILED.ordinal()] = 2;
                            } catch (NoSuchFieldError unused2) {
                            }
                            $EnumSwitchMapping$0 = iArr;
                        }
                    }

                    C00081(LoginFragment loginFragment) {
                        this.this$0 = loginFragment;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit emit$lambda$0(LoginFragment loginFragment, boolean z, boolean z2) {
                        SignInActivity signInActivityRequireActivity = loginFragment.requireActivity();
                        Intrinsics.checkNotNull(signInActivityRequireActivity, "null cannot be cast to non-null type com.disney.hkdlprofile.login.views.SignInActivity");
                        signInActivityRequireActivity.onLoginSucceeded(z);
                        return Unit.INSTANCE;
                    }

                    public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                        return emit((LoginResult) obj, (Continuation<? super Unit>) continuation);
                    }

                    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                    public final Object emit(LoginResult loginResult, Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException {
                        int i = WhenMappings.$EnumSwitchMapping$0[loginResult.ordinal()];
                        if (i == 1) {
                            final boolean needCleanUpOldToken = loginResult.getNeedCleanUpOldToken();
                            BiometricUtils biometricUtils = BiometricUtils.INSTANCE;
                            Context contextRequireContext = this.this$0.requireContext();
                            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                            if (biometricUtils.existIsBiometricAuthenticated(contextRequireContext)) {
                                SignInActivity signInActivityRequireActivity = this.this$0.requireActivity();
                                Intrinsics.checkNotNull(signInActivityRequireActivity, "null cannot be cast to non-null type com.disney.hkdlprofile.login.views.SignInActivity");
                                signInActivityRequireActivity.onLoginSucceeded(needCleanUpOldToken);
                            } else {
                                r rVarRequireActivity = this.this$0.requireActivity();
                                Intrinsics.checkNotNullExpressionValue(rVarRequireActivity, "requireActivity(...)");
                                String username = this.this$0.getViewModel().getUsername();
                                String password = this.this$0.getViewModel().getPassword();
                                final LoginFragment loginFragment = this.this$0;
                                biometricUtils.storeCredential(rVarRequireActivity, true, username, password, new Function1() { // from class: com.disney.hkdlprofile.login.views.j
                                    public final Object invoke(Object obj) {
                                        return LoginFragment.AnonymousClass1.C00051.AnonymousClass2.C00081.emit$lambda$0(loginFragment, needCleanUpOldToken, ((Boolean) obj).booleanValue());
                                    }
                                });
                            }
                        } else {
                            if (i != 2) {
                                throw new NoWhenBranchMatchedException();
                            }
                            boolean needCleanUpOldToken2 = loginResult.getNeedCleanUpOldToken();
                            this.this$0.getBinding().passwordTextField.clearUserInput();
                            if (this.this$0.isBiometricLogin && StringsKt.contentEquals(loginResult.getErrorMessage(), this.this$0.getViewModel().localizedString("backend_service.com.hongkongdisneyland.profile.error.badRequest"))) {
                                Context contextRequireContext2 = this.this$0.requireContext();
                                Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
                                BiometricUtils.toggleOff(contextRequireContext2);
                                this.this$0.getBinding().biometricButton.setVisibility(8);
                            }
                            SignInActivity signInActivityRequireActivity2 = this.this$0.requireActivity();
                            Intrinsics.checkNotNull(signInActivityRequireActivity2, "null cannot be cast to non-null type com.disney.hkdlprofile.login.views.SignInActivity");
                            signInActivityRequireActivity2.onLoginFailed(needCleanUpOldToken2);
                        }
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass2(LoginFragment loginFragment, Continuation<? super AnonymousClass2> continuation) {
                    super(2, continuation);
                    this.this$0 = loginFragment;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new AnonymousClass2(this.this$0, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        ln0.i iVarW = ln0.k.W(this.this$0.getAuthLoginViewModel().getLoginResultChannel());
                        C00081 c00081 = new C00081(this.this$0);
                        this.label = 1;
                        if (iVarW.collect(c00081, this) == coroutine_suspended) {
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

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00051(LoginFragment loginFragment, Continuation<? super C00051> continuation) {
                super(2, continuation);
                this.this$0 = loginFragment;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C00051 c00051 = new C00051(this.this$0, continuation);
                c00051.L$0 = obj;
                return c00051;
            }

            public final Object invokeSuspend(Object obj) {
                p0 p0Var = (p0) this.L$0;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (r0) null, new C00061(this.this$0, null), 3, (Object) null);
                kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (r0) null, new AnonymousClass2(this.this$0, null), 3, (Object) null);
                return Unit.INSTANCE;
            }

            public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LoginFragment.this.new AnonymousClass1(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                LoginFragment loginFragment = LoginFragment.this;
                u.b bVar = u.b.CREATED;
                C00051 c00051 = new C00051(loginFragment, null);
                this.label = 1;
                if (z0.b(loginFragment, bVar, c00051, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.hkdlprofile.login.views.LoginFragment$observeViewModel$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.hkdlprofile.login.views.LoginFragment$observeViewModel$2", f = "LoginFragment.kt", i = {}, l = {253}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        /* JADX INFO: renamed from: com.disney.hkdlprofile.login.views.LoginFragment$observeViewModel$2$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.hkdlprofile.login.views.LoginFragment$observeViewModel$2$1", f = "LoginFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ LoginFragment this$0;

            /* JADX INFO: renamed from: com.disney.hkdlprofile.login.views.LoginFragment$observeViewModel$2$1$1, reason: invalid class name and collision with other inner class name */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
            @DebugMetadata(c = "com.disney.hkdlprofile.login.views.LoginFragment$observeViewModel$2$1$1", f = "LoginFragment.kt", i = {}, l = {255}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            static final class C00091 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
                int label;
                final /* synthetic */ LoginFragment this$0;

                /* JADX INFO: renamed from: com.disney.hkdlprofile.login.views.LoginFragment$observeViewModel$2$1$1$1, reason: invalid class name and collision with other inner class name */
                @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {2, 2, 0}, xi = 48)
                @DebugMetadata(c = "com.disney.hkdlprofile.login.views.LoginFragment$observeViewModel$2$1$1$1", f = "LoginFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
                static final class C00101 extends SuspendLambda implements Function2<Integer, Continuation<? super Unit>, Object> {
                    /* synthetic */ int I$0;
                    int label;
                    final /* synthetic */ LoginFragment this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    C00101(LoginFragment loginFragment, Continuation<? super C00101> continuation) {
                        super(2, continuation);
                        this.this$0 = loginFragment;
                    }

                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        C00101 c00101 = new C00101(this.this$0, continuation);
                        c00101.I$0 = ((Number) obj).intValue();
                        return c00101;
                    }

                    public final Object invoke(int i, Continuation<? super Unit> continuation) {
                        return create(Integer.valueOf(i), continuation).invokeSuspend(Unit.INSTANCE);
                    }

                    public final Object invokeSuspend(Object obj) {
                        int i = this.I$0;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        if (this.label != 0) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        this.this$0.getLoadingView().setVisibility(i);
                        return Unit.INSTANCE;
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        return invoke(((Number) obj).intValue(), (Continuation<? super Unit>) obj2);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C00091(LoginFragment loginFragment, Continuation<? super C00091> continuation) {
                    super(2, continuation);
                    this.this$0 = loginFragment;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C00091(this.this$0, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        StateFlow<Integer> stateFlowIsLoading = this.this$0.getAuthLoginViewModel().isLoading();
                        C00101 c00101 = new C00101(this.this$0, null);
                        this.label = 1;
                        if (ln0.k.l(stateFlowIsLoading, c00101, this) == coroutine_suspended) {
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

            /* JADX INFO: renamed from: com.disney.hkdlprofile.login.views.LoginFragment$observeViewModel$2$1$2, reason: invalid class name and collision with other inner class name */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
            @DebugMetadata(c = "com.disney.hkdlprofile.login.views.LoginFragment$observeViewModel$2$1$2", f = "LoginFragment.kt", i = {}, l = {261}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            static final class C00112 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
                int label;
                final /* synthetic */ LoginFragment this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C00112(LoginFragment loginFragment, Continuation<? super C00112> continuation) {
                    super(2, continuation);
                    this.this$0 = loginFragment;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C00112(this.this$0, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        ln0.i iVarW = ln0.k.W(this.this$0.getAuthLoginViewModel().getErrorBannerChannel());
                        final LoginFragment loginFragment = this.this$0;
                        ln0.j jVar = new ln0.j() { // from class: com.disney.hkdlprofile.login.views.LoginFragment.observeViewModel.2.1.2.1
                            public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                                return emit((String) obj2, (Continuation<? super Unit>) continuation);
                            }

                            public final Object emit(String str, Continuation<? super Unit> continuation) {
                                HKDLBaseFragment.showErrorBanner$default(loginFragment, null, str, 1, null);
                                return Unit.INSTANCE;
                            }
                        };
                        this.label = 1;
                        if (iVarW.collect(jVar, this) == coroutine_suspended) {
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

            /* JADX INFO: renamed from: com.disney.hkdlprofile.login.views.LoginFragment$observeViewModel$2$1$3, reason: invalid class name */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
            @DebugMetadata(c = "com.disney.hkdlprofile.login.views.LoginFragment$observeViewModel$2$1$3", f = "LoginFragment.kt", i = {}, l = {267}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            static final class AnonymousClass3 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
                int label;
                final /* synthetic */ LoginFragment this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass3(LoginFragment loginFragment, Continuation<? super AnonymousClass3> continuation) {
                    super(2, continuation);
                    this.this$0 = loginFragment;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new AnonymousClass3(this.this$0, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        ln0.i iVarW = ln0.k.W(this.this$0.getAuthLoginViewModel().getOnConfigurationFailed());
                        final LoginFragment loginFragment = this.this$0;
                        ln0.j jVar = new ln0.j() { // from class: com.disney.hkdlprofile.login.views.LoginFragment.observeViewModel.2.1.3.1
                            public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                                return emit((LoginResult) obj2, (Continuation<? super Unit>) continuation);
                            }

                            public final Object emit(LoginResult loginResult, Continuation<? super Unit> continuation) {
                                SignInActivity signInActivityRequireActivity = loginFragment.requireActivity();
                                Intrinsics.checkNotNull(signInActivityRequireActivity, "null cannot be cast to non-null type com.disney.hkdlprofile.login.views.SignInActivity");
                                signInActivityRequireActivity.onLoginFailed(loginResult.getNeedCleanUpOldToken());
                                return Unit.INSTANCE;
                            }
                        };
                        this.label = 1;
                        if (iVarW.collect(jVar, this) == coroutine_suspended) {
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

            /* JADX INFO: renamed from: com.disney.hkdlprofile.login.views.LoginFragment$observeViewModel$2$1$4, reason: invalid class name */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
            @DebugMetadata(c = "com.disney.hkdlprofile.login.views.LoginFragment$observeViewModel$2$1$4", f = "LoginFragment.kt", i = {}, l = {273}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            static final class AnonymousClass4 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
                int label;
                final /* synthetic */ LoginFragment this$0;

                /* JADX INFO: renamed from: com.disney.hkdlprofile.login.views.LoginFragment$observeViewModel$2$1$4$1, reason: invalid class name and collision with other inner class name */
                @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/disney/hkdlprofile/weblogin/EmptyStatus;"}, k = 3, mv = {2, 2, 0}, xi = 48)
                @DebugMetadata(c = "com.disney.hkdlprofile.login.views.LoginFragment$observeViewModel$2$1$4$1", f = "LoginFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
                @SourceDebugExtension({"SMAP\nLoginFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LoginFragment.kt\ncom/disney/hkdlprofile/login/views/LoginFragment$observeViewModel$2$1$4$1\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,307:1\n257#2,2:308\n*S KotlinDebug\n*F\n+ 1 LoginFragment.kt\ncom/disney/hkdlprofile/login/views/LoginFragment$observeViewModel$2$1$4$1\n*L\n274#1:308,2\n*E\n"})
                static final class C00141 extends SuspendLambda implements Function2<EmptyStatus, Continuation<? super Unit>, Object> {
                    /* synthetic */ Object L$0;
                    int label;
                    final /* synthetic */ LoginFragment this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    C00141(LoginFragment loginFragment, Continuation<? super C00141> continuation) {
                        super(2, continuation);
                        this.this$0 = loginFragment;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final void invokeSuspend$lambda$0$0(LoginFragment loginFragment, View view) {
                        AuthLoginViewModel.configure$default(loginFragment.getAuthLoginViewModel(), null, 1, null);
                    }

                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        C00141 c00141 = new C00141(this.this$0, continuation);
                        c00141.L$0 = obj;
                        return c00141;
                    }

                    public final Object invoke(EmptyStatus emptyStatus, Continuation<? super Unit> continuation) {
                        return create(emptyStatus, continuation).invokeSuspend(Unit.INSTANCE);
                    }

                    public final Object invokeSuspend(Object obj) {
                        EmptyStatus emptyStatus = (EmptyStatus) this.L$0;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        if (this.label != 0) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        LinearLayout linearLayout = this.this$0.getBinding().emptyView.viewContainer;
                        Intrinsics.checkNotNullExpressionValue(linearLayout, "viewContainer");
                        linearLayout.setVisibility(emptyStatus != null ? 0 : 8);
                        if (emptyStatus == null) {
                            return Unit.INSTANCE;
                        }
                        ProfileEmptyViewBinding profileEmptyViewBinding = this.this$0.getBinding().emptyView;
                        final LoginFragment loginFragment = this.this$0;
                        Intrinsics.checkNotNull(profileEmptyViewBinding);
                        ViewXKt.set(profileEmptyViewBinding, emptyStatus);
                        profileEmptyViewBinding.btnAction.setOnClickListener(new View.OnClickListener() { // from class: com.disney.hkdlprofile.login.views.k
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                LoginFragment.AnonymousClass2.AnonymousClass1.AnonymousClass4.C00141.invokeSuspend$lambda$0$0(loginFragment, view);
                            }
                        });
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass4(LoginFragment loginFragment, Continuation<? super AnonymousClass4> continuation) {
                    super(2, continuation);
                    this.this$0 = loginFragment;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new AnonymousClass4(this.this$0, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        StateFlow<EmptyStatus> emptyViewStatus = this.this$0.getAuthLoginViewModel().getEmptyViewStatus();
                        C00141 c00141 = new C00141(this.this$0, null);
                        this.label = 1;
                        if (ln0.k.l(emptyViewStatus, c00141, this) == coroutine_suspended) {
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

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(LoginFragment loginFragment, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = loginFragment;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            public final Object invokeSuspend(Object obj) {
                p0 p0Var = (p0) this.L$0;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (r0) null, new C00091(this.this$0, null), 3, (Object) null);
                kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (r0) null, new C00112(this.this$0, null), 3, (Object) null);
                kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (r0) null, new AnonymousClass3(this.this$0, null), 3, (Object) null);
                kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (r0) null, new AnonymousClass4(this.this$0, null), 3, (Object) null);
                return Unit.INSTANCE;
            }

            public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LoginFragment.this.new AnonymousClass2(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                LoginFragment loginFragment = LoginFragment.this;
                u.b bVar = u.b.RESUMED;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(loginFragment, null);
                this.label = 1;
                if (z0.b(loginFragment, bVar, anonymousClass1, this) == coroutine_suspended) {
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

    public LoginFragment() {
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: com.disney.hkdlprofile.login.views.LoginFragment$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final Fragment m45invoke() {
                return this;
            }
        };
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        final Lazy lazy = LazyKt.lazy(lazyThreadSafetyMode, new Function0<x1>() { // from class: com.disney.hkdlprofile.login.views.LoginFragment$special$$inlined$viewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final x1 m47invoke() {
                return (x1) function0.invoke();
            }
        });
        final Function0 function1 = null;
        this.viewModel = androidx.fragment.app.r0.b(this, Reflection.getOrCreateKotlinClass(LoginViewModel.class), new Function0<w1>() { // from class: com.disney.hkdlprofile.login.views.LoginFragment$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final w1 m48invoke() {
                return androidx.fragment.app.r0.a(lazy).getViewModelStore();
            }
        }, new Function0<t5.a>() { // from class: com.disney.hkdlprofile.login.views.LoginFragment$special$$inlined$viewModels$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final t5.a invoke() {
                t5.a aVar;
                Function0 function2 = function1;
                if (function2 != null && (aVar = (t5.a) function2.invoke()) != null) {
                    return aVar;
                }
                s sVarA = androidx.fragment.app.r0.a(lazy);
                s sVar = sVarA instanceof s ? sVarA : null;
                return sVar != null ? sVar.getDefaultViewModelCreationExtras() : t5.a.b.c;
            }
        }, new Function0<u1.c>() { // from class: com.disney.hkdlprofile.login.views.LoginFragment$special$$inlined$viewModels$default$5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final u1.c m50invoke() {
                u1.c defaultViewModelProviderFactory;
                s sVarA = androidx.fragment.app.r0.a(lazy);
                s sVar = sVarA instanceof s ? sVarA : null;
                if (sVar != null && (defaultViewModelProviderFactory = sVar.getDefaultViewModelProviderFactory()) != null) {
                    return defaultViewModelProviderFactory;
                }
                u1.c defaultViewModelProviderFactory2 = this.getDefaultViewModelProviderFactory();
                Intrinsics.checkNotNullExpressionValue(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
                return defaultViewModelProviderFactory2;
            }
        });
        Function0 function2 = new Function0() { // from class: com.disney.hkdlprofile.login.views.g
            public final Object invoke() {
                return LoginFragment.authLoginViewModel_delegate$lambda$0(this.a);
            }
        };
        final Function0<Fragment> function3 = new Function0<Fragment>() { // from class: com.disney.hkdlprofile.login.views.LoginFragment$special$$inlined$viewModels$default$6
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final Fragment m51invoke() {
                return this;
            }
        };
        final Lazy lazy2 = LazyKt.lazy(lazyThreadSafetyMode, new Function0<x1>() { // from class: com.disney.hkdlprofile.login.views.LoginFragment$special$$inlined$viewModels$default$7
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final x1 m52invoke() {
                return (x1) function3.invoke();
            }
        });
        this.authLoginViewModel = androidx.fragment.app.r0.b(this, Reflection.getOrCreateKotlinClass(AuthLoginViewModel.class), new Function0<w1>() { // from class: com.disney.hkdlprofile.login.views.LoginFragment$special$$inlined$viewModels$default$8
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final w1 m53invoke() {
                return androidx.fragment.app.r0.a(lazy2).getViewModelStore();
            }
        }, new Function0<t5.a>() { // from class: com.disney.hkdlprofile.login.views.LoginFragment$special$$inlined$viewModels$default$9
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final t5.a invoke() {
                t5.a aVar;
                Function0 function4 = function1;
                if (function4 != null && (aVar = (t5.a) function4.invoke()) != null) {
                    return aVar;
                }
                s sVarA = androidx.fragment.app.r0.a(lazy2);
                s sVar = sVarA instanceof s ? sVarA : null;
                return sVar != null ? sVar.getDefaultViewModelCreationExtras() : t5.a.b.c;
            }
        }, function2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u1.c authLoginViewModel_delegate$lambda$0(LoginFragment loginFragment) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.constructor-impl(Boolean.valueOf(loginFragment.requireActivity().getIntent().getBooleanExtra(SignInActivity.KEY_SIGN_OUT_IF_NEEDED, false)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        Boolean bool = Boolean.FALSE;
        if (Result.isFailure-impl(obj)) {
            obj = bool;
        }
        return AuthLoginViewModel.INSTANCE.provideFactory(((Boolean) obj).booleanValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AuthLoginViewModel getAuthLoginViewModel() {
        return (AuthLoginViewModel) this.authLoginViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FragmentLoginBinding getBinding() {
        FragmentLoginBinding fragmentLoginBinding = this._binding;
        Intrinsics.checkNotNull(fragmentLoginBinding);
        return fragmentLoginBinding;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LoginViewModel getViewModel() {
        return (LoginViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeViewModel$lambda$0(LoginFragment loginFragment, Pair pair) {
        loginFragment.getBinding().emailPhoneTextField.setErrorState(!((Boolean) pair.component1()).booleanValue(), (String) pair.component2());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeViewModel$lambda$1(LoginFragment loginFragment, Boolean bool) {
        HyperionButton hyperionButton = loginFragment.getBinding().signInButton;
        Intrinsics.checkNotNull(bool);
        hyperionButton.setEnabled(bool.booleanValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$0(LoginFragment loginFragment, View view) {
        View view2 = loginFragment.getView();
        if (view2 != null) {
            ExtensionsKt.hideKeyboard(view2);
        }
        loginFragment.getViewModel().trackAction(AnalyticsConstants.category.SIGN_IN, AnalyticsConstants.action.NEED_HELP_SIGNING_IN, MapsKt.mapOf(TuplesKt.to(AnalyticsConstants.tag.PAGENAME, "tools/login")));
        Context contextRequireContext = loginFragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        String hKDLProfileWebViewBaseUrl = HKDLProfileEnvironmentKt.hkdlProfileEnvironment(contextRequireContext).getHKDLProfileWebViewBaseUrl();
        Context contextRequireContext2 = loginFragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
        loginFragment.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(hKDLProfileWebViewBaseUrl + "/" + HKDLProfileEnvironmentKt.hkdlProfileEnvironment(contextRequireContext2).getLanguageCode() + FORGET_PASSWORD_URL)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$1(LoginFragment loginFragment, String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "areaCode");
        Intrinsics.checkNotNullParameter(str2, "userInput");
        loginFragment.getViewModel().setAreaCode(str);
        loginFragment.getViewModel().setUserInput(str2);
        loginFragment.getViewModel().validateInput();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$3(LoginFragment loginFragment, View view) {
        View view2 = loginFragment.getView();
        if (view2 != null) {
            ExtensionsKt.hideKeyboard(view2);
        }
        loginFragment.getViewModel().setAreaCode(loginFragment.getBinding().emailPhoneTextField.getAreaCode());
        loginFragment.getViewModel().setUserInput(loginFragment.getBinding().emailPhoneTextField.getUserInput());
        loginFragment.getViewModel().validateInput();
        loginFragment.getViewModel().trackAction(AnalyticsConstants.category.SIGN_IN, AnalyticsConstants.action.SIGN_IN, MapsKt.mapOf(TuplesKt.to(AnalyticsConstants.tag.PAGENAME, "tools/login")));
        loginFragment.isBiometricLogin = false;
        AuthLoginViewModel.login$default(loginFragment.getAuthLoginViewModel(), loginFragment.getViewModel().getUsername(), loginFragment.getViewModel().getPassword(), null, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$4(final LoginFragment loginFragment, View view) {
        View view2 = loginFragment.getView();
        if (view2 != null) {
            ExtensionsKt.hideKeyboard(view2);
        }
        loginFragment.getViewModel().trackAction(AnalyticsConstants.category.SIGN_IN, AnalyticsConstants.action.USE_BIOMETRIC_LOGIN, MapsKt.mapOf(new Pair[]{TuplesKt.to(AnalyticsConstants.tag.PAGENAME, "tools/login"), TuplesKt.to(AnalyticsConstants.tag.EVAR12, AnalyticsConstants.action.USE_BIOMETRIC_LOGIN)}));
        r rVarRequireActivity = loginFragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(rVarRequireActivity, "requireActivity(...)");
        BiometricUtils.readFromBiometric(rVarRequireActivity, new Function5() { // from class: com.disney.hkdlprofile.login.views.a
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
                return LoginFragment.onCreateView$lambda$4$0(this.a, ((Boolean) obj).booleanValue(), ((Integer) obj2).intValue(), (s.f.b) obj3, (String) obj4, (String) obj5);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:13:0x002e  */
    public static final Unit onCreateView$lambda$4$0(LoginFragment loginFragment, boolean z, int i, s.f.b bVar, String str, String str2) {
        String str3;
        Intrinsics.checkNotNullParameter(str, IdentityMigrationHandler.LEGACY_USERNAME_KEY);
        Intrinsics.checkNotNullParameter(str2, "password");
        if (z) {
            loginFragment.isBiometricLogin = true;
            AuthLoginViewModel.login$default(loginFragment.getAuthLoginViewModel(), str, str2, null, 4, null);
        } else {
            if (i == 1) {
                str3 = AnalyticsConstants.actionSignInError.NO_BIOMETRIC;
            } else if (i == 11) {
                str3 = AnalyticsConstants.actionSignInError.BIOMETRIC_NOT_ENROLLED;
            } else if (i != 12) {
                str3 = AnalyticsConstants.actionSignInError.BIO_AUTH_FAILED;
            } else {
                str3 = AnalyticsConstants.actionSignInError.NO_BIOMETRIC;
            }
            String str4 = str3;
            loginFragment.getViewModel().trackAction(AnalyticsConstants.tag.PROP27, str3, MapsKt.mapOf(TuplesKt.to(AnalyticsConstants.tag.PAGENAME, "tools/login")));
            loginFragment.getViewModel().trackAction(AnalyticsConstants.tag.EVAR22, str4, MapsKt.mapOf(TuplesKt.to(AnalyticsConstants.tag.PAGENAME, "tools/login")));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$5(LoginFragment loginFragment, View view) {
        View view2 = loginFragment.getView();
        if (view2 != null) {
            ExtensionsKt.hideKeyboard(view2);
        }
        if (loginFragment.requireActivity() instanceof SignInActivity) {
            loginFragment.getViewModel().trackAction(AnalyticsConstants.category.SIGN_IN, AnalyticsConstants.action.SIGN_UP, MapsKt.mapOf(TuplesKt.to(AnalyticsConstants.tag.PAGENAME, "tools/login")));
            SignInActivity signInActivityRequireActivity = loginFragment.requireActivity();
            Intrinsics.checkNotNull(signInActivityRequireActivity, "null cannot be cast to non-null type com.disney.hkdlprofile.login.views.SignInActivity");
            signInActivityRequireActivity.navigateToCreateAccountHybrid();
        }
    }

    private final void setAutomatedTestingTags() {
        HKDLBaseActivity hKDLBaseActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNull(hKDLBaseActivityRequireActivity, "null cannot be cast to non-null type com.disney.hkdlprofile.common.HKDLBaseActivity");
        HKDLToolbar toolbar = hKDLBaseActivityRequireActivity.getToolbar();
        HkdlToolbarBinding binding = toolbar != null ? toolbar.getBinding() : null;
        for (Map.Entry entry : MapsKt.mapOf(new Pair[]{TuplesKt.to(binding != null ? binding.toolbarTitle : null, "Pro_navBar"), TuplesKt.to(binding != null ? binding.toolbarIconLeft : null, "Pro_btnClose"), TuplesKt.to(getBinding().emailPhoneTextField, "ProSignin_txtUser"), TuplesKt.to(getBinding().passwordTextField.getBinding().etContent, "ProSignin_txtPw"), TuplesKt.to(getBinding().passwordTextField.getBinding().tvHideShow, "ProSignin_btnDis"), TuplesKt.to(getBinding().signInButton, "ProSignin_btn"), TuplesKt.to(getBinding().forgotPasswordButton, "ProSignin_btnForg"), TuplesKt.to(getBinding().createAccButton, "ProSignin_btnCrea")}).entrySet()) {
            View view = (View) entry.getKey();
            String str = (String) entry.getValue();
            if (view != null) {
                view.setContentDescription(str);
            }
        }
    }

    @Override // com.disney.hkdlprofile.common.HKDLBaseFragment
    public void observeViewModel() {
        kotlinx.coroutines.i.d(f0.a(this), (CoroutineContext) null, (r0) null, new AnonymousClass1(null), 3, (Object) null);
        kotlinx.coroutines.i.d(f0.a(this), (CoroutineContext) null, (r0) null, new AnonymousClass2(null), 3, (Object) null);
        getViewModel().isValidUserInput().observe(getViewLifecycleOwner(), new LoginFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.hkdlprofile.login.views.h
            public final Object invoke(Object obj) {
                return LoginFragment.observeViewModel$lambda$0(this.a, (Pair) obj);
            }
        }));
        getViewModel().isValid().observe(getViewLifecycleOwner(), new LoginFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.hkdlprofile.login.views.i
            public final Object invoke(Object obj) {
                return LoginFragment.observeViewModel$lambda$1(this.a, (Boolean) obj);
            }
        }));
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0090  */
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this._binding = FragmentLoginBinding.inflate(inflater, container, false);
        getViewModel().trackPage("tools/login");
        getBinding().forgotPasswordButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.hkdlprofile.login.views.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LoginFragment.onCreateView$lambda$0(this.a, view);
            }
        });
        getBinding().emailPhoneTextField.setOnEditEndListener(new EmailMobileTextField.OnEditEndListener() { // from class: com.disney.hkdlprofile.login.views.c
            public final void onEditEnd(String str, String str2) {
                LoginFragment.onCreateView$lambda$1(this.a, str, str2);
            }
        });
        TextInputEditText textInputEditText = getBinding().passwordTextField.getBinding().etContent;
        Intrinsics.checkNotNullExpressionValue(textInputEditText, "etContent");
        textInputEditText.addTextChangedListener(new TextWatcher() { // from class: com.disney.hkdlprofile.login.views.LoginFragment$onCreateView$$inlined$doAfterTextChanged$1
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s) {
                this.this$0.getViewModel().setPassword(String.valueOf(s));
                this.this$0.getViewModel().validateInput();
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence text, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence text, int start, int before, int count) {
            }
        });
        getBinding().signInButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.hkdlprofile.login.views.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LoginFragment.onCreateView$lambda$3(this.a, view);
            }
        });
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        if (BiometricUtils.getIsBiometricAuthenticated(contextRequireContext)) {
            BiometricUtils biometricUtils = BiometricUtils.INSTANCE;
            Context contextRequireContext2 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
            if (biometricUtils.deviceCanAuthenticate(contextRequireContext2)) {
                Context contextRequireContext3 = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext3, "requireContext(...)");
                if (biometricUtils.isBiometricChanged(contextRequireContext3)) {
                    r rVarRequireActivity = requireActivity();
                    Intrinsics.checkNotNullExpressionValue(rVarRequireActivity, "requireActivity(...)");
                    BiometricUtils.toggleOff(rVarRequireActivity);
                    getBinding().biometricButton.setVisibility(8);
                } else {
                    getBinding().biometricButton.setVisibility(0);
                }
            } else {
                r rVarRequireActivity2 = requireActivity();
                Intrinsics.checkNotNullExpressionValue(rVarRequireActivity2, "requireActivity(...)");
                BiometricUtils.toggleOff(rVarRequireActivity2);
                getBinding().biometricButton.setVisibility(8);
            }
        } else {
            getBinding().biometricButton.setVisibility(8);
        }
        getBinding().biometricButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.hkdlprofile.login.views.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LoginFragment.onCreateView$lambda$4(this.a, view);
            }
        });
        getBinding().createAccButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.hkdlprofile.login.views.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LoginFragment.onCreateView$lambda$5(this.a, view);
            }
        });
        setAutomatedTestingTags();
        return getBinding().getRoot();
    }

    public void onDestroyView() {
        super/*androidx.fragment.app.Fragment*/.onDestroyView();
        this._binding = null;
    }

    @Override // com.disney.hkdlprofile.common.HKDLBaseFragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        if (BiometricUtils.getIsBiometricAuthenticated(contextRequireContext)) {
            getBinding().biometricButton.performClick();
        }
    }

    @Override // com.disney.hkdlprofile.common.HKDLBaseFragment
    public void setStringResources() {
        FragmentLoginBinding binding = getBinding();
        binding.passwordTextField.setHints(getViewModel().localizedString("login_form.password.label"));
        binding.forgotPasswordButton.setText(getViewModel().localizedString("login_form_need_help_label"));
        binding.signInButton.setText(getViewModel().localizedString("login_form.submit.label"));
        binding.biometricButton.setText(getViewModel().localizedString("login_form_biometrics_label"));
        binding.tvCreateAccDesc.setText(getViewModel().localizedString("login_form_dont_have_account_label"));
        binding.createAccButton.setText(getViewModel().localizedString("login_form_sign_up_label"));
        TextView textView = binding.forgotPasswordButton;
        Intrinsics.checkNotNullExpressionValue(textView, "forgotPasswordButton");
        ExtensionsKt.setAutoBold(textView);
        HyperionButton hyperionButton = binding.signInButton;
        Intrinsics.checkNotNullExpressionValue(hyperionButton, "signInButton");
        ExtensionsKt.setAutoBold(hyperionButton);
        TextView textView2 = binding.createAccButton;
        Intrinsics.checkNotNullExpressionValue(textView2, "createAccButton");
        ExtensionsKt.setAutoBold(textView2);
    }

    @Override // com.disney.hkdlprofile.common.HKDLBaseFragment
    /* JADX INFO: renamed from: getNavbarType, reason: merged with bridge method [inline-methods] */
    public NavbarType.Back mo44getNavbarType() {
        return new NavbarType.Back(getViewModel().localizedString("login_form.submit.label"), false, (Function0) null, 6, (DefaultConstructorMarker) null);
    }
}
