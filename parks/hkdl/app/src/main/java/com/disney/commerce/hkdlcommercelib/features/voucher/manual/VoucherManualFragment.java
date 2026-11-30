package com.disney.commerce.hkdlcommercelib.features.voucher.manual;

import android.app.Application;
import android.content.Intent;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.r0;
import androidx.lifecycle.f0;
import androidx.lifecycle.u1;
import androidx.lifecycle.w1;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.constants.AutomationID;
import com.disney.commerce.hkdlcommercelib.constants.DeeplinkConstants;
import com.disney.commerce.hkdlcommercelib.databinding.CommerceVoucherManualBinding;
import com.disney.commerce.hkdlcommercelib.extensions.ViewXKt;
import com.disney.commerce.hkdlcommercelib.features.voucher.VoucherViewModel;
import com.disney.commerce.hkdlcommercelib.view.HyperionTextFieldAdapter;
import com.disney.hkdlcore.extensions.MarginDecoration;
import com.disney.hkdlcore.extensions.ViewKt;
import com.disney.hkdlcore.views.bases.HKDLBaseFragment;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.p0;
import ln0.i;
import ln0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\f\u0010\u0010\u001a\u00020\u0011*\u00020\u0002H\u0016J\b\u0010\u0012\u001a\u00020\u0011H\u0016R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/voucher/manual/VoucherManualFragment;", "Lcom/disney/hkdlcore/views/bases/HKDLBaseFragment;", "Lcom/disney/commerce/hkdlcommercelib/databinding/CommerceVoucherManualBinding;", "<init>", "()V", "viewModel", "Lcom/disney/commerce/hkdlcommercelib/features/voucher/VoucherViewModel;", "getViewModel", "()Lcom/disney/commerce/hkdlcommercelib/features/voucher/VoucherViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "createViewBinding", "layoutInflater", "Landroid/view/LayoutInflater;", "getAnalyticsPageName", C4Constants.LogDomain.DEFAULT, "onViewCreated", C4Constants.LogDomain.DEFAULT, "onResume", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nVoucherManualFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VoucherManualFragment.kt\ncom/disney/commerce/hkdlcommercelib/features/voucher/manual/VoucherManualFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n*L\n1#1,110:1\n172#2,9:111\n*S KotlinDebug\n*F\n+ 1 VoucherManualFragment.kt\ncom/disney/commerce/hkdlcommercelib/features/voucher/manual/VoucherManualFragment\n*L\n25#1:111,9\n*E\n"})
public final class VoucherManualFragment extends HKDLBaseFragment<CommerceVoucherManualBinding> {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel;

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.voucher.manual.VoucherManualFragment$onViewCreated$3, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.voucher.manual.VoucherManualFragment$onViewCreated$3", f = "VoucherManualFragment.kt", i = {}, l = {75}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass3 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ CommerceVoucherManualBinding $this_onViewCreated;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(CommerceVoucherManualBinding commerceVoucherManualBinding, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$this_onViewCreated = commerceVoucherManualBinding;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VoucherManualFragment.this.new AnonymousClass3(this.$this_onViewCreated, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                i<List<String>> updateManualFieldEvent = VoucherManualFragment.this.getViewModel().getUpdateManualFieldEvent();
                final CommerceVoucherManualBinding commerceVoucherManualBinding = this.$this_onViewCreated;
                j jVar = new j() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.manual.VoucherManualFragment.onViewCreated.3.1
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((List<String>) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(List<String> list, Continuation<? super Unit> continuation) {
                        RecyclerView.h adapter = commerceVoucherManualBinding.recyclerView.getAdapter();
                        Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type com.disney.commerce.hkdlcommercelib.view.HyperionTextFieldAdapter");
                        ((HyperionTextFieldAdapter) adapter).updateList(list);
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (updateManualFieldEvent.collect(jVar, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.voucher.manual.VoucherManualFragment$onViewCreated$4, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.voucher.manual.VoucherManualFragment$onViewCreated$4", f = "VoucherManualFragment.kt", i = {}, l = {80}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass4 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ CommerceVoucherManualBinding $this_onViewCreated;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass4(CommerceVoucherManualBinding commerceVoucherManualBinding, Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
            this.$this_onViewCreated = commerceVoucherManualBinding;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VoucherManualFragment.this.new AnonymousClass4(this.$this_onViewCreated, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        public final Object invokeSuspend(Object obj) throws KotlinNothingValueException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<String> manualTitleText = VoucherManualFragment.this.getViewModel().getManualTitleText();
                final CommerceVoucherManualBinding commerceVoucherManualBinding = this.$this_onViewCreated;
                j jVar = new j() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.manual.VoucherManualFragment.onViewCreated.4.1
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((String) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(String str, Continuation<? super Unit> continuation) {
                        TextView textView = commerceVoucherManualBinding.title;
                        Intrinsics.checkNotNullExpressionValue(textView, "title");
                        textView.setVisibility(str != null ? 0 : 8);
                        if (str == null) {
                            return Unit.INSTANCE;
                        }
                        commerceVoucherManualBinding.title.setText(str);
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (manualTitleText.collect(jVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.voucher.manual.VoucherManualFragment$onViewCreated$5, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.voucher.manual.VoucherManualFragment$onViewCreated$5", f = "VoucherManualFragment.kt", i = {}, l = {88}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass5 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ CommerceVoucherManualBinding $this_onViewCreated;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass5(CommerceVoucherManualBinding commerceVoucherManualBinding, Continuation<? super AnonymousClass5> continuation) {
            super(2, continuation);
            this.$this_onViewCreated = commerceVoucherManualBinding;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VoucherManualFragment.this.new AnonymousClass5(this.$this_onViewCreated, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        public final Object invokeSuspend(Object obj) throws KotlinNothingValueException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<String> manualSubtitleText = VoucherManualFragment.this.getViewModel().getManualSubtitleText();
                final CommerceVoucherManualBinding commerceVoucherManualBinding = this.$this_onViewCreated;
                j jVar = new j() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.manual.VoucherManualFragment.onViewCreated.5.1
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((String) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(String str, Continuation<? super Unit> continuation) {
                        TextView textView = commerceVoucherManualBinding.subtitle;
                        Intrinsics.checkNotNullExpressionValue(textView, "subtitle");
                        textView.setVisibility(str != null ? 0 : 8);
                        if (str == null) {
                            return Unit.INSTANCE;
                        }
                        commerceVoucherManualBinding.subtitle.setText(str);
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (manualSubtitleText.collect(jVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.voucher.manual.VoucherManualFragment$onViewCreated$6, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.voucher.manual.VoucherManualFragment$onViewCreated$6", f = "VoucherManualFragment.kt", i = {}, l = {96}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass6 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ CommerceVoucherManualBinding $this_onViewCreated;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass6(CommerceVoucherManualBinding commerceVoucherManualBinding, Continuation<? super AnonymousClass6> continuation) {
            super(2, continuation);
            this.$this_onViewCreated = commerceVoucherManualBinding;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VoucherManualFragment.this.new AnonymousClass6(this.$this_onViewCreated, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        public final Object invokeSuspend(Object obj) throws KotlinNothingValueException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<String> helpLinkText = VoucherManualFragment.this.getViewModel().getHelpLinkText();
                final CommerceVoucherManualBinding commerceVoucherManualBinding = this.$this_onViewCreated;
                j jVar = new j() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.manual.VoucherManualFragment.onViewCreated.6.1
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((String) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(String str, Continuation<? super Unit> continuation) {
                        LinearLayout linearLayout = commerceVoucherManualBinding.helpLinkContainer;
                        Intrinsics.checkNotNullExpressionValue(linearLayout, "helpLinkContainer");
                        linearLayout.setVisibility(str == null || str.length() == 0 ? 8 : 0);
                        if (str == null) {
                            return Unit.INSTANCE;
                        }
                        commerceVoucherManualBinding.helpLinkLabel.setText(str);
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (helpLinkText.collect(jVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public VoucherManualFragment() {
        final Function0 function0 = null;
        this.viewModel = r0.b(this, Reflection.getOrCreateKotlinClass(VoucherViewModel.class), new Function0<w1>() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.manual.VoucherManualFragment$special$$inlined$activityViewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final w1 m234invoke() {
                w1 viewModelStore = this.requireActivity().getViewModelStore();
                Intrinsics.checkNotNullExpressionValue(viewModelStore, "requireActivity().viewModelStore");
                return viewModelStore;
            }
        }, new Function0<t5.a>() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.manual.VoucherManualFragment$special$$inlined$activityViewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final t5.a invoke() {
                t5.a aVar;
                Function0 function1 = function0;
                if (function1 != null && (aVar = (t5.a) function1.invoke()) != null) {
                    return aVar;
                }
                t5.a defaultViewModelCreationExtras = this.requireActivity().getDefaultViewModelCreationExtras();
                Intrinsics.checkNotNullExpressionValue(defaultViewModelCreationExtras, "requireActivity().defaultViewModelCreationExtras");
                return defaultViewModelCreationExtras;
            }
        }, new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.manual.d
            public final Object invoke() {
                return VoucherManualFragment.viewModel_delegate$lambda$0(this.a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final VoucherViewModel getViewModel() {
        return (VoucherViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$0$0(VoucherManualFragment voucherManualFragment, Pair pair) {
        Intrinsics.checkNotNullParameter(pair, "<destruct>");
        voucherManualFragment.getViewModel().onManualInputCode(true, ((Number) pair.component1()).intValue(), (String) pair.component2());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$0$1(VoucherManualFragment voucherManualFragment, Pair pair) {
        Intrinsics.checkNotNullParameter(pair, "<destruct>");
        voucherManualFragment.getViewModel().onManualInputCode(false, ((Number) pair.component1()).intValue(), (String) pair.component2());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$1(CommerceVoucherManualBinding commerceVoucherManualBinding, VoucherManualFragment voucherManualFragment, View view) {
        try {
            Result.Companion companion = Result.Companion;
            voucherManualFragment.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(DeeplinkConstants.WHERE_IS_THE_VOUCHER_CODE_URI)));
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u1.c viewModel_delegate$lambda$0(VoucherManualFragment voucherManualFragment) {
        Application application = voucherManualFragment.requireActivity().getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
        return new VoucherViewModel.VoucherViewModelFactory(application);
    }

    public String getAnalyticsPageName() {
        return C4Constants.LogDomain.DEFAULT;
    }

    public void onResume() {
        super.onResume();
        getViewModel().updateManualField();
    }

    @Override // com.disney.hkdlcore.views.interfaces.ViewBindingOwner
    public CommerceVoucherManualBinding createViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
        CommerceVoucherManualBinding commerceVoucherManualBindingInflate = CommerceVoucherManualBinding.inflate(layoutInflater);
        Intrinsics.checkNotNullExpressionValue(commerceVoucherManualBindingInflate, "inflate(...)");
        return commerceVoucherManualBindingInflate;
    }

    @Override // com.disney.hkdlcore.views.bases.HKDLBaseFragment
    public void onViewCreated(final CommerceVoucherManualBinding commerceVoucherManualBinding) {
        Intrinsics.checkNotNullParameter(commerceVoucherManualBinding, "<this>");
        LinearLayout linearLayout = commerceVoucherManualBinding.manualInputContainer;
        Intrinsics.checkNotNullExpressionValue(linearLayout, "manualInputContainer");
        ViewXKt.setContentDesc$default(linearLayout, AutomationID.GENERAL_CON_INPUT_CON_MANUAL, null, 2, null);
        TextView textView = commerceVoucherManualBinding.title;
        Intrinsics.checkNotNullExpressionValue(textView, "title");
        ViewXKt.setContentDesc$default(textView, AutomationID.GENERAL_CON_INPUT_CON_MANUAL_LBL_TITLE, null, 2, null);
        TextView textView2 = commerceVoucherManualBinding.subtitle;
        Intrinsics.checkNotNullExpressionValue(textView2, "subtitle");
        AutomationID automationID = AutomationID.GENERAL_CON_INPUT_CON_MANUAL_LBL_DESCR;
        ViewXKt.setContentDesc$default(textView2, automationID, null, 2, null);
        TextView textView3 = commerceVoucherManualBinding.title;
        Intrinsics.checkNotNullExpressionValue(textView3, "title");
        ViewXKt.setContentDesc$default(textView3, automationID, null, 2, null);
        LinearLayout linearLayout2 = commerceVoucherManualBinding.helpLinkContainer;
        Intrinsics.checkNotNullExpressionValue(linearLayout2, "helpLinkContainer");
        ViewXKt.setContentDesc$default(linearLayout2, AutomationID.GENERAL_CON_INPUT_CON_MANUAL_BTN_WHERE_IS_VOUCHER_CODE, null, 2, null);
        RecyclerView recyclerView = commerceVoucherManualBinding.recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
        Intrinsics.checkNotNull(recyclerView);
        ViewKt.replaceItemDecorations(recyclerView, new MarginDecoration(0, 0, 0, commerceVoucherManualBinding.getRoot().getResources().getDimensionPixelSize(j70.d.margin_normal), 7, null));
        HyperionTextFieldAdapter hyperionTextFieldAdapter = new HyperionTextFieldAdapter(new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.manual.a
            public final Object invoke(Object obj) {
                return VoucherManualFragment.onViewCreated$lambda$0$0(this.a, (Pair) obj);
            }
        }, new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.manual.b
            public final Object invoke(Object obj) {
                return VoucherManualFragment.onViewCreated$lambda$0$1(this.a, (Pair) obj);
            }
        });
        hyperionTextFieldAdapter.setItemList(getViewModel().getInitManualTextFieldDisplayModelList());
        recyclerView.setAdapter(hyperionTextFieldAdapter);
        commerceVoucherManualBinding.helpLinkContainer.setOnClickListener(new View.OnClickListener() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.manual.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VoucherManualFragment.onViewCreated$lambda$1(commerceVoucherManualBinding, this, view);
            }
        });
        kotlinx.coroutines.i.d(f0.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass3(commerceVoucherManualBinding, null), 3, (Object) null);
        kotlinx.coroutines.i.d(f0.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass4(commerceVoucherManualBinding, null), 3, (Object) null);
        kotlinx.coroutines.i.d(f0.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass5(commerceVoucherManualBinding, null), 3, (Object) null);
        kotlinx.coroutines.i.d(f0.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass6(commerceVoucherManualBinding, null), 3, (Object) null);
    }
}
