package com.disney.hkdlcore.views.textInstruction;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.f0;
import androidx.lifecycle.u1;
import androidx.navigation.z;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlcore.constants.AutomationID;
import com.disney.hkdlcore.databinding.EmptyViewBinding;
import com.disney.hkdlcore.databinding.TermsAndConditionsFragmentBinding;
import com.disney.hkdlcore.domain.entity.MaintenanceDomain;
import com.disney.hkdlcore.extensions.LoadingXKt;
import com.disney.hkdlcore.extensions.ViewKt;
import com.disney.hkdlcore.models.ui.EmptyStatus;
import com.disney.hkdlcore.viewmodels.TextInstructionViewModel;
import com.disney.hkdlcore.views.bases.HKDLBaseFragment;
import com.disney.hkdlcore.views.components.HKDLToolbar;
import com.disney.hkdlcore.views.components.NavbarType;
import com.disney.hkdlcore.views.loading.LoadingState;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import ln0.k;
import t5.d;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0013\u0010\r\u001a\u00020\f*\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0011\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0012\u0010\u000bR\u001b\u0010\u0018\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001b\u0010\u001e\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"Lcom/disney/hkdlcore/views/textInstruction/TextInstructionFragment;", "Lcom/disney/hkdlcore/views/bases/HKDLBaseFragment;", "Lcom/disney/hkdlcore/databinding/TermsAndConditionsFragmentBinding;", "<init>", "()V", "Landroid/view/LayoutInflater;", "layoutInflater", "createViewBinding", "(Landroid/view/LayoutInflater;)Lcom/disney/hkdlcore/databinding/TermsAndConditionsFragmentBinding;", C4Constants.LogDomain.DEFAULT, "getAnalyticsPageName", "()Ljava/lang/String;", C4Constants.LogDomain.DEFAULT, "onViewCreated", "(Lcom/disney/hkdlcore/databinding/TermsAndConditionsFragmentBinding;)V", "Lcom/disney/hkdlcore/domain/entity/MaintenanceDomain;", "maintenanceDomainIfRequired", "()Lcom/disney/hkdlcore/domain/entity/MaintenanceDomain;", "maintenanceTitle", "Lcom/disney/hkdlcore/views/textInstruction/TextInstructionFragmentArgs;", "args$delegate", "Landroidx/navigation/z;", "getArgs", "()Lcom/disney/hkdlcore/views/textInstruction/TextInstructionFragmentArgs;", "args", "Lcom/disney/hkdlcore/viewmodels/TextInstructionViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/disney/hkdlcore/viewmodels/TextInstructionViewModel;", "viewModel", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nTextInstructionFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextInstructionFragment.kt\ncom/disney/hkdlcore/views/textInstruction/TextInstructionFragment\n+ 2 FragmentNavArgsLazy.kt\nandroidx/navigation/fragment/FragmentNavArgsLazyKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,104:1\n42#2,3:105\n1#3:108\n*S KotlinDebug\n*F\n+ 1 TextInstructionFragment.kt\ncom/disney/hkdlcore/views/textInstruction/TextInstructionFragment\n*L\n23#1:105,3\n*E\n"})
public final class TextInstructionFragment extends HKDLBaseFragment<TermsAndConditionsFragmentBinding> {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: args$delegate, reason: from kotlin metadata */
    private final z args = new z(Reflection.getOrCreateKotlinClass(TextInstructionFragmentArgs.class), new Function0<Bundle>() { // from class: com.disney.hkdlcore.views.textInstruction.TextInstructionFragment$special$$inlined$navArgs$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Bundle m342invoke() {
            Bundle arguments = this.getArguments();
            if (arguments != null) {
                return arguments;
            }
            throw new IllegalStateException("Fragment " + this + " has null arguments");
        }
    });

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel = LazyKt.lazy(new Function0() { // from class: com.disney.hkdlcore.views.textInstruction.a
        public final Object invoke() {
            return TextInstructionFragment.viewModel_delegate$lambda$0(this.a);
        }
    });

    /* JADX INFO: renamed from: com.disney.hkdlcore.views.textInstruction.TextInstructionFragment$onViewCreated$3, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.hkdlcore.views.textInstruction.TextInstructionFragment$onViewCreated$3", f = "TextInstructionFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass3 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.disney.hkdlcore.views.textInstruction.TextInstructionFragment$onViewCreated$3$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.hkdlcore.views.textInstruction.TextInstructionFragment$onViewCreated$3$1", f = "TextInstructionFragment.kt", i = {}, l = {60}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ TextInstructionFragment this$0;

            /* JADX INFO: renamed from: com.disney.hkdlcore.views.textInstruction.TextInstructionFragment$onViewCreated$3$1$1, reason: invalid class name and collision with other inner class name */
            @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", C4Constants.LogDomain.DEFAULT, "it", C4Constants.LogDomain.DEFAULT}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
            @DebugMetadata(c = "com.disney.hkdlcore.views.textInstruction.TextInstructionFragment$onViewCreated$3$1$1", f = "TextInstructionFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            static final class C00931 extends SuspendLambda implements Function2<String, Continuation<? super Unit>, Object> {
                /* synthetic */ Object L$0;
                int label;
                final /* synthetic */ TextInstructionFragment this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C00931(TextInstructionFragment textInstructionFragment, Continuation<? super C00931> continuation) {
                    super(2, continuation);
                    this.this$0 = textInstructionFragment;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C00931 c00931 = new C00931(this.this$0, continuation);
                    c00931.L$0 = obj;
                    return c00931;
                }

                public final Object invokeSuspend(Object obj) {
                    String str = (String) this.L$0;
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    this.this$0.getBinding().content.setText(str);
                    return Unit.INSTANCE;
                }

                public final Object invoke(String str, Continuation<? super Unit> continuation) {
                    return create(str, continuation).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(TextInstructionFragment textInstructionFragment, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = textInstructionFragment;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    StateFlow<String> content = this.this$0.getViewModel().getContent();
                    C00931 c00931 = new C00931(this.this$0, null);
                    this.label = 1;
                    if (k.l(content, c00931, this) == coroutine_suspended) {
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

        /* JADX INFO: renamed from: com.disney.hkdlcore.views.textInstruction.TextInstructionFragment$onViewCreated$3$2, reason: invalid class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.hkdlcore.views.textInstruction.TextInstructionFragment$onViewCreated$3$2", f = "TextInstructionFragment.kt", i = {}, l = {66}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ TextInstructionFragment this$0;

            /* JADX INFO: renamed from: com.disney.hkdlcore.views.textInstruction.TextInstructionFragment$onViewCreated$3$2$1, reason: invalid class name */
            @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", C4Constants.LogDomain.DEFAULT, "it", C4Constants.LogDomain.DEFAULT}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
            @DebugMetadata(c = "com.disney.hkdlcore.views.textInstruction.TextInstructionFragment$onViewCreated$3$2$1", f = "TextInstructionFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            static final class AnonymousClass1 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
                /* synthetic */ boolean Z$0;
                int label;
                final /* synthetic */ TextInstructionFragment this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass1(TextInstructionFragment textInstructionFragment, Continuation<? super AnonymousClass1> continuation) {
                    super(2, continuation);
                    this.this$0 = textInstructionFragment;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
                    anonymousClass1.Z$0 = ((Boolean) obj).booleanValue();
                    return anonymousClass1;
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    return invoke(((Boolean) obj).booleanValue(), (Continuation<? super Unit>) obj2);
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
                    boolean z = this.Z$0;
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    LoadingXKt.setLoading(this.this$0, z ? LoadingState.FullScreenLoadingEnableToolbar.INSTANCE : LoadingState.Completed.INSTANCE);
                    return Unit.INSTANCE;
                }

                public final Object invoke(boolean z, Continuation<? super Unit> continuation) {
                    return create(Boolean.valueOf(z), continuation).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass2(TextInstructionFragment textInstructionFragment, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.this$0 = textInstructionFragment;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass2(this.this$0, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    StateFlow<Boolean> stateFlowIsLoading = this.this$0.getViewModel().isLoading();
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, null);
                    this.label = 1;
                    if (k.l(stateFlowIsLoading, anonymousClass1, this) == coroutine_suspended) {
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

        /* JADX INFO: renamed from: com.disney.hkdlcore.views.textInstruction.TextInstructionFragment$onViewCreated$3$3, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.hkdlcore.views.textInstruction.TextInstructionFragment$onViewCreated$3$3", f = "TextInstructionFragment.kt", i = {}, l = {78}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class C00943 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ TextInstructionFragment this$0;

            /* JADX INFO: renamed from: com.disney.hkdlcore.views.textInstruction.TextInstructionFragment$onViewCreated$3$3$1, reason: invalid class name */
            @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", C4Constants.LogDomain.DEFAULT, "it", "Lcom/disney/hkdlcore/models/ui/EmptyStatus;"}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
            @DebugMetadata(c = "com.disney.hkdlcore.views.textInstruction.TextInstructionFragment$onViewCreated$3$3$1", f = "TextInstructionFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            @SourceDebugExtension({"SMAP\nTextInstructionFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextInstructionFragment.kt\ncom/disney/hkdlcore/views/textInstruction/TextInstructionFragment$onViewCreated$3$3$1\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,104:1\n257#2,2:105\n*S KotlinDebug\n*F\n+ 1 TextInstructionFragment.kt\ncom/disney/hkdlcore/views/textInstruction/TextInstructionFragment$onViewCreated$3$3$1\n*L\n79#1:105,2\n*E\n"})
            static final class AnonymousClass1 extends SuspendLambda implements Function2<EmptyStatus, Continuation<? super Unit>, Object> {
                /* synthetic */ Object L$0;
                int label;
                final /* synthetic */ TextInstructionFragment this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass1(TextInstructionFragment textInstructionFragment, Continuation<? super AnonymousClass1> continuation) {
                    super(2, continuation);
                    this.this$0 = textInstructionFragment;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final void invokeSuspend$lambda$0$0(TextInstructionFragment textInstructionFragment, View view) {
                    TextInstructionViewModel viewModel = textInstructionFragment.getViewModel();
                    String contentUrl = textInstructionFragment.getArgs().getContentUrl();
                    Intrinsics.checkNotNullExpressionValue(contentUrl, "getContentUrl(...)");
                    viewModel.getTextFromUrl(contentUrl);
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
                    anonymousClass1.L$0 = obj;
                    return anonymousClass1;
                }

                public final Object invoke(EmptyStatus emptyStatus, Continuation<? super Unit> continuation) {
                    return create(emptyStatus, continuation).invokeSuspend(Unit.INSTANCE);
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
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
                    EmptyViewBinding emptyViewBinding = this.this$0.getBinding().emptyView;
                    final TextInstructionFragment textInstructionFragment = this.this$0;
                    Intrinsics.checkNotNull(emptyViewBinding);
                    ViewKt.set(emptyViewBinding, emptyStatus);
                    emptyViewBinding.btnAction.setOnClickListener(new View.OnClickListener() { // from class: com.disney.hkdlcore.views.textInstruction.b
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            TextInstructionFragment.AnonymousClass3.C00943.AnonymousClass1.invokeSuspend$lambda$0$0(textInstructionFragment, view);
                        }
                    });
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00943(TextInstructionFragment textInstructionFragment, Continuation<? super C00943> continuation) {
                super(2, continuation);
                this.this$0 = textInstructionFragment;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C00943(this.this$0, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    StateFlow<EmptyStatus> emptyViewStatus = this.this$0.getViewModel().getEmptyViewStatus();
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, null);
                    this.label = 1;
                    if (k.l(emptyViewStatus, anonymousClass1, this) == coroutine_suspended) {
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

        AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass3 anonymousClass3 = TextInstructionFragment.this.new AnonymousClass3(continuation);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
        }

        public final Object invokeSuspend(Object obj) {
            p0 p0Var = (p0) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            i.d(p0Var, (CoroutineContext) null, (r0) null, new AnonymousClass1(TextInstructionFragment.this, null), 3, (Object) null);
            i.d(p0Var, (CoroutineContext) null, (r0) null, new AnonymousClass2(TextInstructionFragment.this, null), 3, (Object) null);
            i.d(p0Var, (CoroutineContext) null, (r0) null, new C00943(TextInstructionFragment.this, null), 3, (Object) null);
            TextInstructionViewModel viewModel = TextInstructionFragment.this.getViewModel();
            String contentUrl = TextInstructionFragment.this.getArgs().getContentUrl();
            Intrinsics.checkNotNullExpressionValue(contentUrl, "getContentUrl(...)");
            viewModel.getTextFromUrl(contentUrl);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TextInstructionFragmentArgs getArgs() {
        return (TextInstructionFragmentArgs) this.args.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TextInstructionViewModel getViewModel() {
        return (TextInstructionViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextInstructionViewModel viewModel_delegate$lambda$0(TextInstructionFragment textInstructionFragment) {
        d dVar = new d((t5.a) null, 1, (DefaultConstructorMarker) null);
        dVar.c(u1.a.e, textInstructionFragment.requireActivity().getApplication());
        return (TextInstructionViewModel) TextInstructionViewModel.INSTANCE.getFactory().create(TextInstructionViewModel.class, dVar);
    }

    public String getAnalyticsPageName() {
        return C4Constants.LogDomain.DEFAULT;
    }

    @Override // com.disney.hkdlcore.views.bases.HKDLBaseFragment, com.disney.hkdlcore.views.maintenance.IMaintenance
    public MaintenanceDomain maintenanceDomainIfRequired() {
        Object obj;
        String maintenanceDomain = getArgs().getMaintenanceDomain();
        if (maintenanceDomain == null) {
            return null;
        }
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.constructor-impl(MaintenanceDomain.valueOf(maintenanceDomain));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        return (MaintenanceDomain) (Result.isFailure-impl(obj) ? null : obj);
    }

    @Override // com.disney.hkdlcore.views.bases.HKDLBaseFragment, com.disney.hkdlcore.views.maintenance.IMaintenance
    public String maintenanceTitle() {
        String title = getArgs().getTitle();
        Intrinsics.checkNotNullExpressionValue(title, "getTitle(...)");
        return title;
    }

    @Override // com.disney.hkdlcore.views.interfaces.ViewBindingOwner
    public TermsAndConditionsFragmentBinding createViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
        TermsAndConditionsFragmentBinding termsAndConditionsFragmentBindingInflate = TermsAndConditionsFragmentBinding.inflate(layoutInflater);
        Intrinsics.checkNotNullExpressionValue(termsAndConditionsFragmentBindingInflate, "inflate(...)");
        return termsAndConditionsFragmentBindingInflate;
    }

    @Override // com.disney.hkdlcore.views.bases.HKDLBaseFragment
    public void onViewCreated(TermsAndConditionsFragmentBinding termsAndConditionsFragmentBinding) {
        Intrinsics.checkNotNullParameter(termsAndConditionsFragmentBinding, "<this>");
        HKDLToolbar hKDLToolbar = termsAndConditionsFragmentBinding.toolBar;
        String title = getArgs().getTitle();
        Intrinsics.checkNotNullExpressionValue(title, "getTitle(...)");
        hKDLToolbar.setNavbarType(new NavbarType.Back(title, false, null, 6, null));
        FrameLayout root = hKDLToolbar.getBinding().getRoot();
        root.setImportantForAccessibility(1);
        root.setContentDescription(AutomationID.GENERAL_CON_HEADER.getValue());
        hKDLToolbar.getBinding().toolbarIconLeft.setContentDescription(AutomationID.GENERAL_CON_HEADER_BTN_BACK.getValue());
        TextView textView = hKDLToolbar.getBinding().toolbarTitle;
        hKDLToolbar.getBinding().toolbarTitle.setContentDescription(AutomationID.GENERAL_CON_HEADER_LBL_TITLE.getValue());
        textView.setImportantForAccessibility(1);
        TextView textView2 = getBinding().content;
        textView2.setContentDescription(AutomationID.GENERAL_CON_TNC_LBL_TNC.getValue());
        textView2.setImportantForAccessibility(1);
        i.d(f0.a(this), (CoroutineContext) null, (r0) null, new AnonymousClass3(null), 3, (Object) null);
    }
}
