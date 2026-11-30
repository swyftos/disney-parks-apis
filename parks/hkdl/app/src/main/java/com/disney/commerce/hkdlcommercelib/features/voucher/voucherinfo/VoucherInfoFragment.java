package com.disney.commerce.hkdlcommercelib.features.voucher.voucherinfo;

import android.app.Application;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.activity.o0;
import androidx.activity.result.ActivityResult;
import androidx.activity.t0;
import androidx.fragment.app.r0;
import androidx.fragment.app.x;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import androidx.lifecycle.u1;
import androidx.lifecycle.w1;
import androidx.navigation.v1;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.R;
import com.disney.commerce.hkdlcommercelib.constants.AutomationID;
import com.disney.commerce.hkdlcommercelib.databinding.CommerceVoucherInfoBinding;
import com.disney.commerce.hkdlcommercelib.domain.entity.VoucherEntity;
import com.disney.commerce.hkdlcommercelib.extensions.ViewXKt;
import com.disney.commerce.hkdlcommercelib.features.voucher.VoucherViewModel;
import com.disney.hkdlcore.data.datasource.entity.CustomError;
import com.disney.hkdlcore.databinding.EmptyViewBinding;
import com.disney.hkdlcore.domain.entity.MaintenanceDomain;
import com.disney.hkdlcore.extensions.LoadingXKt;
import com.disney.hkdlcore.extensions.MarginDecoration;
import com.disney.hkdlcore.extensions.ViewKt;
import com.disney.hkdlcore.models.ui.EmptyStatus;
import com.disney.hkdlcore.views.bases.HKDLBaseFragment;
import com.disney.hkdlcore.views.components.HKDLToolbar;
import com.disney.hkdlcore.views.components.NavbarType;
import com.disney.hkdlcore.views.loading.LoadingState;
import com.disney.wdpro.support.views.HyperionButton;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.androidx.navigation.NavigationController;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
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
import ln0.k;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u001a2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001aB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\f\u0010\u0010\u001a\u00020\u0011*\u00020\u0002H\u0016J\u0018\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\b\u0010\u0017\u001a\u00020\u0018H\u0016J\n\u0010\u0019\u001a\u0004\u0018\u00010\u000fH\u0016R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\b¨\u0006\u001b"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/voucher/voucherinfo/VoucherInfoFragment;", "Lcom/disney/hkdlcore/views/bases/HKDLBaseFragment;", "Lcom/disney/commerce/hkdlcommercelib/databinding/CommerceVoucherInfoBinding;", "<init>", "()V", "viewModel", "Lcom/disney/commerce/hkdlcommercelib/features/voucher/VoucherViewModel;", "getViewModel", "()Lcom/disney/commerce/hkdlcommercelib/features/voucher/VoucherViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "createViewBinding", "layoutInflater", "Landroid/view/LayoutInflater;", "getAnalyticsPageName", C4Constants.LogDomain.DEFAULT, "onViewCreated", C4Constants.LogDomain.DEFAULT, "onIntentLauncherResult", "result", "Landroidx/activity/result/ActivityResult;", "requestCode", C4Constants.LogDomain.DEFAULT, "maintenanceDomainIfRequired", "Lcom/disney/hkdlcore/domain/entity/MaintenanceDomain;", "maintenanceTitle", "Companion", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nVoucherInfoFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VoucherInfoFragment.kt\ncom/disney/commerce/hkdlcommercelib/features/voucher/voucherinfo/VoucherInfoFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n*L\n1#1,247:1\n172#2,9:248\n*S KotlinDebug\n*F\n+ 1 VoucherInfoFragment.kt\ncom/disney/commerce/hkdlcommercelib/features/voucher/voucherinfo/VoucherInfoFragment\n*L\n42#1:248,9\n*E\n"})
public final class VoucherInfoFragment extends HKDLBaseFragment<CommerceVoucherInfoBinding> {
    public static final String REQUEST_KEY_VOUCHER_INFO_FRAGMENT = "REQUEST_KEY_VOUCHER_INFO_FRAGMENT";
    public static final String RESULT_KEY_ENTRY_POINT = "RESULT_KEY_ENTRY_POINT";
    public static final String RESULT_KEY_VOUCHER_ENTITY_LIST = "RESULT_KEY_VOUCHER_ENTITY_LIST";

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel;
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.voucher.voucherinfo.VoucherInfoFragment$onIntentLauncherResult$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.voucher.voucherinfo.VoucherInfoFragment$onIntentLauncherResult$1", f = "VoucherInfoFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @Instrumented
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $requestCode;
        final /* synthetic */ ActivityResult $result;
        int label;
        final /* synthetic */ VoucherInfoFragment this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(int i, ActivityResult activityResult, VoucherInfoFragment voucherInfoFragment, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$requestCode = i;
            this.$result = activityResult;
            this.this$0 = voucherInfoFragment;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$requestCode, this.$result, this.this$0, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (this.$requestCode == 100001) {
                if (this.$result.b() == -1) {
                    this.this$0.getViewModel().initVoucherInfo(null);
                } else {
                    LoadingXKt.setLoading(this.this$0, LoadingState.Completed.INSTANCE);
                    v1 v1VarA = androidx.navigation.fragment.c.a(this.this$0);
                    Boxing.boxBoolean(!(v1VarA instanceof v1) ? v1VarA.S() : NavigationController.popBackStack(v1VarA));
                }
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.voucher.voucherinfo.VoucherInfoFragment$onViewCreated$10, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.voucher.voucherinfo.VoucherInfoFragment$onViewCreated$10", f = "VoucherInfoFragment.kt", i = {}, l = {164}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass10 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ CommerceVoucherInfoBinding $this_onViewCreated;
        int label;

        /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.voucher.voucherinfo.VoucherInfoFragment$onViewCreated$10$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", C4Constants.LogDomain.DEFAULT, "it", C4Constants.LogDomain.DEFAULT}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.voucher.voucherinfo.VoucherInfoFragment$onViewCreated$10$1", f = "VoucherInfoFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        @SourceDebugExtension({"SMAP\nVoucherInfoFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VoucherInfoFragment.kt\ncom/disney/commerce/hkdlcommercelib/features/voucher/voucherinfo/VoucherInfoFragment$onViewCreated$10$1\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,247:1\n257#2,2:248\n*S KotlinDebug\n*F\n+ 1 VoucherInfoFragment.kt\ncom/disney/commerce/hkdlcommercelib/features/voucher/voucherinfo/VoucherInfoFragment$onViewCreated$10$1\n*L\n165#1:248,2\n*E\n"})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<String, Continuation<? super Unit>, Object> {
            final /* synthetic */ CommerceVoucherInfoBinding $this_onViewCreated;
            /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(CommerceVoucherInfoBinding commerceVoucherInfoBinding, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$this_onViewCreated = commerceVoucherInfoBinding;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$this_onViewCreated, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            public final Object invokeSuspend(Object obj) {
                String str = (String) this.L$0;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                HyperionButton hyperionButton = this.$this_onViewCreated.confirmButton;
                Intrinsics.checkNotNullExpressionValue(hyperionButton, "confirmButton");
                hyperionButton.setVisibility(str != null ? 0 : 8);
                if (str == null) {
                    return Unit.INSTANCE;
                }
                this.$this_onViewCreated.confirmButton.setText(str);
                return Unit.INSTANCE;
            }

            public final Object invoke(String str, Continuation<? super Unit> continuation) {
                return create(str, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass10(CommerceVoucherInfoBinding commerceVoucherInfoBinding, Continuation<? super AnonymousClass10> continuation) {
            super(2, continuation);
            this.$this_onViewCreated = commerceVoucherInfoBinding;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VoucherInfoFragment.this.new AnonymousClass10(this.$this_onViewCreated, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<String> voucherInfoConfirmButtonText = VoucherInfoFragment.this.getViewModel().getVoucherInfoConfirmButtonText();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$this_onViewCreated, null);
                this.label = 1;
                if (k.l(voucherInfoConfirmButtonText, anonymousClass1, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.voucher.voucherinfo.VoucherInfoFragment$onViewCreated$11, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.voucher.voucherinfo.VoucherInfoFragment$onViewCreated$11", f = "VoucherInfoFragment.kt", i = {}, l = {172}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass11 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ CommerceVoucherInfoBinding $this_onViewCreated;
        int label;

        /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.voucher.voucherinfo.VoucherInfoFragment$onViewCreated$11$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u001a\u0010\u0002\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", C4Constants.LogDomain.DEFAULT, "it", C4Constants.LogDomain.DEFAULT, "Lkotlin/Pair;", C4Constants.LogDomain.DEFAULT}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.voucher.voucherinfo.VoucherInfoFragment$onViewCreated$11$1", f = "VoucherInfoFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        @SourceDebugExtension({"SMAP\nVoucherInfoFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VoucherInfoFragment.kt\ncom/disney/commerce/hkdlcommercelib/features/voucher/voucherinfo/VoucherInfoFragment$onViewCreated$11$1\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,247:1\n257#2,2:248\n257#2,2:250\n*S KotlinDebug\n*F\n+ 1 VoucherInfoFragment.kt\ncom/disney/commerce/hkdlcommercelib/features/voucher/voucherinfo/VoucherInfoFragment$onViewCreated$11$1\n*L\n173#1:248,2\n174#1:250,2\n*E\n"})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<List<? extends Pair<? extends String, ? extends String>>, Continuation<? super Unit>, Object> {
            final /* synthetic */ CommerceVoucherInfoBinding $this_onViewCreated;
            /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(CommerceVoucherInfoBinding commerceVoucherInfoBinding, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$this_onViewCreated = commerceVoucherInfoBinding;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$this_onViewCreated, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            public final Object invokeSuspend(Object obj) {
                List<Pair<String, String>> list = (List) this.L$0;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                TextView textView = this.$this_onViewCreated.notEligibleVoucherSubtitle;
                Intrinsics.checkNotNullExpressionValue(textView, "notEligibleVoucherSubtitle");
                textView.setVisibility(list != null ? 0 : 8);
                RecyclerView recyclerView = this.$this_onViewCreated.notEligibleVoucherRecyclerView;
                Intrinsics.checkNotNullExpressionValue(recyclerView, "notEligibleVoucherRecyclerView");
                recyclerView.setVisibility(list != null ? 0 : 8);
                if (list == null) {
                    return Unit.INSTANCE;
                }
                RecyclerView.h adapter = this.$this_onViewCreated.notEligibleVoucherRecyclerView.getAdapter();
                Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type com.disney.commerce.hkdlcommercelib.features.voucher.voucherinfo.BulletPointAdapter");
                ((BulletPointAdapter) adapter).setItemList(list);
                return Unit.INSTANCE;
            }

            public final Object invoke(List<Pair<String, String>> list, Continuation<? super Unit> continuation) {
                return create(list, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass11(CommerceVoucherInfoBinding commerceVoucherInfoBinding, Continuation<? super AnonymousClass11> continuation) {
            super(2, continuation);
            this.$this_onViewCreated = commerceVoucherInfoBinding;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VoucherInfoFragment.this.new AnonymousClass11(this.$this_onViewCreated, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<List<Pair<String, String>>> voucherInfoNotEligibleDisplayModelList = VoucherInfoFragment.this.getViewModel().getVoucherInfoNotEligibleDisplayModelList();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$this_onViewCreated, null);
                this.label = 1;
                if (k.l(voucherInfoNotEligibleDisplayModelList, anonymousClass1, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.voucher.voucherinfo.VoucherInfoFragment$onViewCreated$12, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.voucher.voucherinfo.VoucherInfoFragment$onViewCreated$12", f = "VoucherInfoFragment.kt", i = {}, l = {181}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass12 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.voucher.voucherinfo.VoucherInfoFragment$onViewCreated$12$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", C4Constants.LogDomain.DEFAULT, "it", "Lcom/disney/hkdlcore/views/loading/LoadingState;"}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.voucher.voucherinfo.VoucherInfoFragment$onViewCreated$12$1", f = "VoucherInfoFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class AnonymousClass1 extends SuspendLambda implements Function2<LoadingState, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ VoucherInfoFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(VoucherInfoFragment voucherInfoFragment, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = voucherInfoFragment;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            public final Object invoke(LoadingState loadingState, Continuation<? super Unit> continuation) {
                return create(loadingState, continuation).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
                LoadingState loadingState = (LoadingState) this.L$0;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                LoadingXKt.setLoading(this.this$0, loadingState);
                return Unit.INSTANCE;
            }
        }

        AnonymousClass12(Continuation<? super AnonymousClass12> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VoucherInfoFragment.this.new AnonymousClass12(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<LoadingState> loadingState = VoucherInfoFragment.this.getViewModel().getLoadingState();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(VoucherInfoFragment.this, null);
                this.label = 1;
                if (k.l(loadingState, anonymousClass1, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.voucher.voucherinfo.VoucherInfoFragment$onViewCreated$13, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.voucher.voucherinfo.VoucherInfoFragment$onViewCreated$13", f = "VoucherInfoFragment.kt", i = {}, l = {187}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass13 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.voucher.voucherinfo.VoucherInfoFragment$onViewCreated$13$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", C4Constants.LogDomain.DEFAULT, "it", "Lcom/disney/hkdlcore/data/datasource/entity/CustomError;"}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.voucher.voucherinfo.VoucherInfoFragment$onViewCreated$13$1", f = "VoucherInfoFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CustomError, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;

            AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            public final Object invoke(CustomError customError, Continuation<? super Unit> continuation) {
                return create(customError, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
        }

        AnonymousClass13(Continuation<? super AnonymousClass13> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VoucherInfoFragment.this.new AnonymousClass13(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                i<CustomError> errorEvent = VoucherInfoFragment.this.getViewModel().getErrorEvent();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(null);
                this.label = 1;
                if (k.l(errorEvent, anonymousClass1, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.voucher.voucherinfo.VoucherInfoFragment$onViewCreated$14, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.voucher.voucherinfo.VoucherInfoFragment$onViewCreated$14", f = "VoucherInfoFragment.kt", i = {}, l = {202}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass14 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ CommerceVoucherInfoBinding $this_onViewCreated;
        int label;

        /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.voucher.voucherinfo.VoucherInfoFragment$onViewCreated$14$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", C4Constants.LogDomain.DEFAULT, "it", C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/features/voucher/voucherinfo/VoucherInfoItemDisplayModel;"}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.voucher.voucherinfo.VoucherInfoFragment$onViewCreated$14$1", f = "VoucherInfoFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class AnonymousClass1 extends SuspendLambda implements Function2<List<? extends VoucherInfoItemDisplayModel>, Continuation<? super Unit>, Object> {
            final /* synthetic */ CommerceVoucherInfoBinding $this_onViewCreated;
            /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(CommerceVoucherInfoBinding commerceVoucherInfoBinding, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$this_onViewCreated = commerceVoucherInfoBinding;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$this_onViewCreated, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            public final Object invokeSuspend(Object obj) {
                List<VoucherInfoItemDisplayModel> list = (List) this.L$0;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                if (list == null) {
                    return Unit.INSTANCE;
                }
                RecyclerView.h adapter = this.$this_onViewCreated.recyclerView.getAdapter();
                Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type com.disney.commerce.hkdlcommercelib.features.voucher.voucherinfo.VoucherInfoAdapter");
                ((VoucherInfoAdapter) adapter).setItemList(list);
                return Unit.INSTANCE;
            }

            public final Object invoke(List<VoucherInfoItemDisplayModel> list, Continuation<? super Unit> continuation) {
                return create(list, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass14(CommerceVoucherInfoBinding commerceVoucherInfoBinding, Continuation<? super AnonymousClass14> continuation) {
            super(2, continuation);
            this.$this_onViewCreated = commerceVoucherInfoBinding;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VoucherInfoFragment.this.new AnonymousClass14(this.$this_onViewCreated, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<List<VoucherInfoItemDisplayModel>> voucherInfoDisplayModelList = VoucherInfoFragment.this.getViewModel().getVoucherInfoDisplayModelList();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$this_onViewCreated, null);
                this.label = 1;
                if (k.l(voucherInfoDisplayModelList, anonymousClass1, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.voucher.voucherinfo.VoucherInfoFragment$onViewCreated$15, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.voucher.voucherinfo.VoucherInfoFragment$onViewCreated$15", f = "VoucherInfoFragment.kt", i = {}, l = {209}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass15 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.voucher.voucherinfo.VoucherInfoFragment$onViewCreated$15$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0018\u0010\u0002\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00020\u00060\u0003H\n"}, d2 = {"<anonymous>", C4Constants.LogDomain.DEFAULT, "<destruct>", "Lkotlin/Pair;", C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/domain/entity/VoucherEntity;", C4Constants.LogDomain.DEFAULT}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.voucher.voucherinfo.VoucherInfoFragment$onViewCreated$15$1", f = "VoucherInfoFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class AnonymousClass1 extends SuspendLambda implements Function2<Pair<? extends List<? extends VoucherEntity>, ? extends String>, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ VoucherInfoFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(VoucherInfoFragment voucherInfoFragment, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = voucherInfoFragment;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            public final Object invokeSuspend(Object obj) {
                Pair pair = (Pair) this.L$0;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                x.a(this.this$0, VoucherInfoFragment.REQUEST_KEY_VOUCHER_INFO_FRAGMENT, p4.e.a(new Pair[]{TuplesKt.to(VoucherInfoFragment.RESULT_KEY_VOUCHER_ENTITY_LIST, (List) pair.component1()), TuplesKt.to(VoucherInfoFragment.RESULT_KEY_ENTRY_POINT, (String) pair.component2())}));
                if (ViewXKt.isFragmentInBackStack(androidx.navigation.fragment.c.a(this.this$0), R.id.CheckoutFragment)) {
                    androidx.navigation.fragment.c.a(this.this$0).T(R.id.CheckoutFragment, false);
                }
                return Unit.INSTANCE;
            }

            public final Object invoke(Pair<? extends List<VoucherEntity>, String> pair, Continuation<? super Unit> continuation) {
                return create(pair, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        AnonymousClass15(Continuation<? super AnonymousClass15> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VoucherInfoFragment.this.new AnonymousClass15(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                i<Pair<List<VoucherEntity>, String>> backToCheckoutPageEvent = VoucherInfoFragment.this.getViewModel().getBackToCheckoutPageEvent();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(VoucherInfoFragment.this, null);
                this.label = 1;
                if (k.l(backToCheckoutPageEvent, anonymousClass1, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.voucher.voucherinfo.VoucherInfoFragment$onViewCreated$5, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.voucher.voucherinfo.VoucherInfoFragment$onViewCreated$5", f = "VoucherInfoFragment.kt", i = {}, l = {100}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass5 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ CommerceVoucherInfoBinding $this_onViewCreated;
        int label;

        /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.voucher.voucherinfo.VoucherInfoFragment$onViewCreated$5$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", C4Constants.LogDomain.DEFAULT, "it", C4Constants.LogDomain.DEFAULT}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.voucher.voucherinfo.VoucherInfoFragment$onViewCreated$5$1", f = "VoucherInfoFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        @SourceDebugExtension({"SMAP\nVoucherInfoFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VoucherInfoFragment.kt\ncom/disney/commerce/hkdlcommercelib/features/voucher/voucherinfo/VoucherInfoFragment$onViewCreated$5$1\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,247:1\n257#2,2:248\n*S KotlinDebug\n*F\n+ 1 VoucherInfoFragment.kt\ncom/disney/commerce/hkdlcommercelib/features/voucher/voucherinfo/VoucherInfoFragment$onViewCreated$5$1\n*L\n101#1:248,2\n*E\n"})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<String, Continuation<? super Unit>, Object> {
            final /* synthetic */ CommerceVoucherInfoBinding $this_onViewCreated;
            /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(CommerceVoucherInfoBinding commerceVoucherInfoBinding, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$this_onViewCreated = commerceVoucherInfoBinding;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$this_onViewCreated, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            public final Object invokeSuspend(Object obj) {
                String str = (String) this.L$0;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                TextView textView = this.$this_onViewCreated.notEligibleVoucherTitle;
                Intrinsics.checkNotNullExpressionValue(textView, "notEligibleVoucherTitle");
                textView.setVisibility(str != null ? 0 : 8);
                this.$this_onViewCreated.notEligibleVoucherTitle.setText(str);
                return Unit.INSTANCE;
            }

            public final Object invoke(String str, Continuation<? super Unit> continuation) {
                return create(str, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass5(CommerceVoucherInfoBinding commerceVoucherInfoBinding, Continuation<? super AnonymousClass5> continuation) {
            super(2, continuation);
            this.$this_onViewCreated = commerceVoucherInfoBinding;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VoucherInfoFragment.this.new AnonymousClass5(this.$this_onViewCreated, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<String> voucherInfoNotEligibleVoucherTitle = VoucherInfoFragment.this.getViewModel().getVoucherInfoNotEligibleVoucherTitle();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$this_onViewCreated, null);
                this.label = 1;
                if (k.l(voucherInfoNotEligibleVoucherTitle, anonymousClass1, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.voucher.voucherinfo.VoucherInfoFragment$onViewCreated$6, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.voucher.voucherinfo.VoucherInfoFragment$onViewCreated$6", f = "VoucherInfoFragment.kt", i = {}, l = {107}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass6 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ CommerceVoucherInfoBinding $this_onViewCreated;
        int label;

        /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.voucher.voucherinfo.VoucherInfoFragment$onViewCreated$6$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", C4Constants.LogDomain.DEFAULT, "it", C4Constants.LogDomain.DEFAULT}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.voucher.voucherinfo.VoucherInfoFragment$onViewCreated$6$1", f = "VoucherInfoFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        @SourceDebugExtension({"SMAP\nVoucherInfoFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VoucherInfoFragment.kt\ncom/disney/commerce/hkdlcommercelib/features/voucher/voucherinfo/VoucherInfoFragment$onViewCreated$6$1\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,247:1\n257#2,2:248\n*S KotlinDebug\n*F\n+ 1 VoucherInfoFragment.kt\ncom/disney/commerce/hkdlcommercelib/features/voucher/voucherinfo/VoucherInfoFragment$onViewCreated$6$1\n*L\n108#1:248,2\n*E\n"})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<String, Continuation<? super Unit>, Object> {
            final /* synthetic */ CommerceVoucherInfoBinding $this_onViewCreated;
            /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(CommerceVoucherInfoBinding commerceVoucherInfoBinding, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$this_onViewCreated = commerceVoucherInfoBinding;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$this_onViewCreated, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            public final Object invokeSuspend(Object obj) {
                String str = (String) this.L$0;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                TextView textView = this.$this_onViewCreated.notEligibleVoucherSubtitle;
                Intrinsics.checkNotNullExpressionValue(textView, "notEligibleVoucherSubtitle");
                textView.setVisibility(str != null ? 0 : 8);
                this.$this_onViewCreated.notEligibleVoucherSubtitle.setText(str);
                return Unit.INSTANCE;
            }

            public final Object invoke(String str, Continuation<? super Unit> continuation) {
                return create(str, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass6(CommerceVoucherInfoBinding commerceVoucherInfoBinding, Continuation<? super AnonymousClass6> continuation) {
            super(2, continuation);
            this.$this_onViewCreated = commerceVoucherInfoBinding;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VoucherInfoFragment.this.new AnonymousClass6(this.$this_onViewCreated, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<String> voucherInfoNotEligibleVoucherSubtitle = VoucherInfoFragment.this.getViewModel().getVoucherInfoNotEligibleVoucherSubtitle();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$this_onViewCreated, null);
                this.label = 1;
                if (k.l(voucherInfoNotEligibleVoucherSubtitle, anonymousClass1, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.voucher.voucherinfo.VoucherInfoFragment$onViewCreated$7, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.voucher.voucherinfo.VoucherInfoFragment$onViewCreated$7", f = "VoucherInfoFragment.kt", i = {}, l = {114}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass7 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ CommerceVoucherInfoBinding $this_onViewCreated;
        int label;

        /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.voucher.voucherinfo.VoucherInfoFragment$onViewCreated$7$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", C4Constants.LogDomain.DEFAULT, "it", C4Constants.LogDomain.DEFAULT}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.voucher.voucherinfo.VoucherInfoFragment$onViewCreated$7$1", f = "VoucherInfoFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        @SourceDebugExtension({"SMAP\nVoucherInfoFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VoucherInfoFragment.kt\ncom/disney/commerce/hkdlcommercelib/features/voucher/voucherinfo/VoucherInfoFragment$onViewCreated$7$1\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,247:1\n257#2,2:248\n*S KotlinDebug\n*F\n+ 1 VoucherInfoFragment.kt\ncom/disney/commerce/hkdlcommercelib/features/voucher/voucherinfo/VoucherInfoFragment$onViewCreated$7$1\n*L\n115#1:248,2\n*E\n"})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<String, Continuation<? super Unit>, Object> {
            final /* synthetic */ CommerceVoucherInfoBinding $this_onViewCreated;
            /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(CommerceVoucherInfoBinding commerceVoucherInfoBinding, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$this_onViewCreated = commerceVoucherInfoBinding;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$this_onViewCreated, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            public final Object invokeSuspend(Object obj) {
                String str = (String) this.L$0;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                TextView textView = this.$this_onViewCreated.label;
                Intrinsics.checkNotNullExpressionValue(textView, "label");
                textView.setVisibility(str != null ? 0 : 8);
                if (str == null) {
                    return Unit.INSTANCE;
                }
                this.$this_onViewCreated.label.setText(str);
                return Unit.INSTANCE;
            }

            public final Object invoke(String str, Continuation<? super Unit> continuation) {
                return create(str, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass7(CommerceVoucherInfoBinding commerceVoucherInfoBinding, Continuation<? super AnonymousClass7> continuation) {
            super(2, continuation);
            this.$this_onViewCreated = commerceVoucherInfoBinding;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VoucherInfoFragment.this.new AnonymousClass7(this.$this_onViewCreated, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<String> voucherInfoLabel = VoucherInfoFragment.this.getViewModel().getVoucherInfoLabel();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$this_onViewCreated, null);
                this.label = 1;
                if (k.l(voucherInfoLabel, anonymousClass1, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.voucher.voucherinfo.VoucherInfoFragment$onViewCreated$8, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.voucher.voucherinfo.VoucherInfoFragment$onViewCreated$8", f = "VoucherInfoFragment.kt", i = {}, l = {122}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass8 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ CommerceVoucherInfoBinding $this_onViewCreated;
        int label;

        /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.voucher.voucherinfo.VoucherInfoFragment$onViewCreated$8$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", C4Constants.LogDomain.DEFAULT, "it", "Lcom/disney/hkdlcore/models/ui/EmptyStatus;"}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.voucher.voucherinfo.VoucherInfoFragment$onViewCreated$8$1", f = "VoucherInfoFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        @SourceDebugExtension({"SMAP\nVoucherInfoFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VoucherInfoFragment.kt\ncom/disney/commerce/hkdlcommercelib/features/voucher/voucherinfo/VoucherInfoFragment$onViewCreated$8$1\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,247:1\n257#2,2:248\n*S KotlinDebug\n*F\n+ 1 VoucherInfoFragment.kt\ncom/disney/commerce/hkdlcommercelib/features/voucher/voucherinfo/VoucherInfoFragment$onViewCreated$8$1\n*L\n123#1:248,2\n*E\n"})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<EmptyStatus, Continuation<? super Unit>, Object> {
            final /* synthetic */ CommerceVoucherInfoBinding $this_onViewCreated;
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ VoucherInfoFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(CommerceVoucherInfoBinding commerceVoucherInfoBinding, VoucherInfoFragment voucherInfoFragment, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$this_onViewCreated = commerceVoucherInfoBinding;
                this.this$0 = voucherInfoFragment;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void invokeSuspend$lambda$0$0(VoucherInfoFragment voucherInfoFragment, View view) {
                voucherInfoFragment.getViewModel().initVoucherInfo(null);
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$this_onViewCreated, this.this$0, continuation);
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
                LinearLayout linearLayout = this.$this_onViewCreated.emptyViewContainer;
                Intrinsics.checkNotNullExpressionValue(linearLayout, "emptyViewContainer");
                linearLayout.setVisibility(emptyStatus != null ? 0 : 8);
                if (emptyStatus == null) {
                    return Unit.INSTANCE;
                }
                EmptyViewBinding emptyViewBindingBind = EmptyViewBinding.bind(this.this$0.getBinding().emptyView);
                Intrinsics.checkNotNullExpressionValue(emptyViewBindingBind, "bind(...)");
                final VoucherInfoFragment voucherInfoFragment = this.this$0;
                ViewKt.set(emptyViewBindingBind, emptyStatus);
                emptyViewBindingBind.btnAction.setOnClickListener(new View.OnClickListener() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.voucherinfo.f
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        VoucherInfoFragment.AnonymousClass8.AnonymousClass1.invokeSuspend$lambda$0$0(voucherInfoFragment, view);
                    }
                });
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass8(CommerceVoucherInfoBinding commerceVoucherInfoBinding, Continuation<? super AnonymousClass8> continuation) {
            super(2, continuation);
            this.$this_onViewCreated = commerceVoucherInfoBinding;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VoucherInfoFragment.this.new AnonymousClass8(this.$this_onViewCreated, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<EmptyStatus> emptyPage = VoucherInfoFragment.this.getViewModel().getEmptyPage();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$this_onViewCreated, VoucherInfoFragment.this, null);
                this.label = 1;
                if (k.l(emptyPage, anonymousClass1, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.voucher.voucherinfo.VoucherInfoFragment$onViewCreated$9, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.voucher.voucherinfo.VoucherInfoFragment$onViewCreated$9", f = "VoucherInfoFragment.kt", i = {}, l = {138}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass9 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ CommerceVoucherInfoBinding $this_onViewCreated;
        int label;

        /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.voucher.voucherinfo.VoucherInfoFragment$onViewCreated$9$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", C4Constants.LogDomain.DEFAULT, "it", C4Constants.LogDomain.DEFAULT}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.voucher.voucherinfo.VoucherInfoFragment$onViewCreated$9$1", f = "VoucherInfoFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        @Instrumented
        static final class AnonymousClass1 extends SuspendLambda implements Function2<String, Continuation<? super Unit>, Object> {
            final /* synthetic */ CommerceVoucherInfoBinding $this_onViewCreated;
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ VoucherInfoFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(CommerceVoucherInfoBinding commerceVoucherInfoBinding, VoucherInfoFragment voucherInfoFragment, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$this_onViewCreated = commerceVoucherInfoBinding;
                this.this$0 = voucherInfoFragment;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public static final Unit invokeSuspend$lambda$0$0(VoucherInfoFragment voucherInfoFragment) throws NoWhenBranchMatchedException {
                v1 v1VarA = androidx.navigation.fragment.c.a(voucherInfoFragment);
                if (v1VarA instanceof v1) {
                    NavigationController.popBackStack(v1VarA);
                } else {
                    v1VarA.S();
                }
                LoadingXKt.setLoading(voucherInfoFragment, LoadingState.Completed.INSTANCE);
                voucherInfoFragment.getViewModel().onClickBack();
                return Unit.INSTANCE;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$this_onViewCreated, this.this$0, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            public final Object invokeSuspend(Object obj) {
                String str = (String) this.L$0;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                if (str == null) {
                    return Unit.INSTANCE;
                }
                HKDLToolbar hKDLToolbar = this.$this_onViewCreated.toolBar;
                final VoucherInfoFragment voucherInfoFragment = this.this$0;
                hKDLToolbar.setNavbarType(new NavbarType.Back(str, false, new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.voucherinfo.g
                    public final Object invoke() {
                        return VoucherInfoFragment.AnonymousClass9.AnonymousClass1.invokeSuspend$lambda$0$0(voucherInfoFragment);
                    }
                }, 2, null));
                FrameLayout root = hKDLToolbar.getBinding().getRoot();
                root.setImportantForAccessibility(1);
                root.setContentDescription(AutomationID.GENERAL_CON_HEADER.getValue());
                hKDLToolbar.getBinding().toolbarIconLeft.setContentDescription(AutomationID.GENERAL_CON_HEADER_BTN_BACK.getValue());
                TextView textView = hKDLToolbar.getBinding().toolbarTitle;
                hKDLToolbar.getBinding().toolbarTitle.setContentDescription(AutomationID.GENERAL_CON_HEADER_LBL_TITLE.getValue());
                textView.setImportantForAccessibility(1);
                return Unit.INSTANCE;
            }

            public final Object invoke(String str, Continuation<? super Unit> continuation) {
                return create(str, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass9(CommerceVoucherInfoBinding commerceVoucherInfoBinding, Continuation<? super AnonymousClass9> continuation) {
            super(2, continuation);
            this.$this_onViewCreated = commerceVoucherInfoBinding;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VoucherInfoFragment.this.new AnonymousClass9(this.$this_onViewCreated, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<String> voucherInfoToolbarText = VoucherInfoFragment.this.getViewModel().getVoucherInfoToolbarText();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$this_onViewCreated, VoucherInfoFragment.this, null);
                this.label = 1;
                if (k.l(voucherInfoToolbarText, anonymousClass1, this) == coroutine_suspended) {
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

    public VoucherInfoFragment() {
        final Function0 function0 = null;
        this.viewModel = r0.b(this, Reflection.getOrCreateKotlinClass(VoucherViewModel.class), new Function0<w1>() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.voucherinfo.VoucherInfoFragment$special$$inlined$activityViewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final w1 m240invoke() {
                w1 viewModelStore = this.requireActivity().getViewModelStore();
                Intrinsics.checkNotNullExpressionValue(viewModelStore, "requireActivity().viewModelStore");
                return viewModelStore;
            }
        }, new Function0<t5.a>() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.voucherinfo.VoucherInfoFragment$special$$inlined$activityViewModels$default$2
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
        }, new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.voucherinfo.c
            public final Object invoke() {
                return VoucherInfoFragment.viewModel_delegate$lambda$0(this.a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final VoucherViewModel getViewModel() {
        return (VoucherViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$1$0(VoucherInfoFragment voucherInfoFragment, Pair pair) {
        Intrinsics.checkNotNullParameter(pair, "<destruct>");
        voucherInfoFragment.getViewModel().onClickEligibilityItem((String) pair.component2());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$2(VoucherInfoFragment voucherInfoFragment, View view) {
        voucherInfoFragment.getViewModel().onClickConfirm();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u1.c viewModel_delegate$lambda$0(VoucherInfoFragment voucherInfoFragment) {
        Application application = voucherInfoFragment.requireActivity().getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
        return new VoucherViewModel.VoucherViewModelFactory(application);
    }

    public String getAnalyticsPageName() {
        return C4Constants.LogDomain.DEFAULT;
    }

    @Override // com.disney.hkdlcore.views.bases.HKDLBaseFragment, com.disney.hkdlcore.views.maintenance.IMaintenance
    public MaintenanceDomain maintenanceDomainIfRequired() {
        return MaintenanceDomain.COMMERCE;
    }

    @Override // com.disney.hkdlcore.views.bases.HKDLBaseFragment, com.disney.hkdlcore.views.maintenance.IMaintenance
    public String maintenanceTitle() {
        return (String) getViewModel().getVoucherInfoToolbarText().getValue();
    }

    @Override // com.disney.hkdlcore.views.bases.HKDLBaseFragment
    public void onIntentLauncherResult(ActivityResult result, int requestCode) {
        Intrinsics.checkNotNullParameter(result, "result");
        super.onIntentLauncherResult(result, requestCode);
        kotlinx.coroutines.i.d(f0.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass1(requestCode, result, this, null), 3, (Object) null);
    }

    @Override // com.disney.hkdlcore.views.interfaces.ViewBindingOwner
    public CommerceVoucherInfoBinding createViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
        CommerceVoucherInfoBinding commerceVoucherInfoBindingInflate = CommerceVoucherInfoBinding.inflate(layoutInflater);
        Intrinsics.checkNotNullExpressionValue(commerceVoucherInfoBindingInflate, "inflate(...)");
        return commerceVoucherInfoBindingInflate;
    }

    @Override // com.disney.hkdlcore.views.bases.HKDLBaseFragment
    public void onViewCreated(CommerceVoucherInfoBinding commerceVoucherInfoBinding) {
        Intrinsics.checkNotNullParameter(commerceVoucherInfoBinding, "<this>");
        TextView textView = commerceVoucherInfoBinding.label;
        Intrinsics.checkNotNullExpressionValue(textView, "label");
        ViewXKt.setContentDesc$default(textView, AutomationID.GENERAL_CON_MAIN_LBL_DESCR, null, 2, null);
        RecyclerView recyclerView = commerceVoucherInfoBinding.recyclerView;
        Intrinsics.checkNotNullExpressionValue(recyclerView, "recyclerView");
        ViewXKt.setContentDesc$default(recyclerView, AutomationID.GENERAL_CON_USABLE_VOUCHER_VOUCHER_CODE, null, 2, null);
        RecyclerView recyclerView2 = commerceVoucherInfoBinding.notEligibleVoucherRecyclerView;
        Intrinsics.checkNotNullExpressionValue(recyclerView2, "notEligibleVoucherRecyclerView");
        ViewXKt.setContentDesc$default(recyclerView2, AutomationID.GENERAL_CON_NON_USABLE_VOUCHER, null, 2, null);
        TextView textView2 = commerceVoucherInfoBinding.notEligibleVoucherTitle;
        Intrinsics.checkNotNullExpressionValue(textView2, "notEligibleVoucherTitle");
        ViewXKt.setContentDesc$default(textView2, AutomationID.GENERAL_CON_NON_USABLE_VOUCHER_CON_LBL_TITLE, null, 2, null);
        TextView textView3 = commerceVoucherInfoBinding.notEligibleVoucherSubtitle;
        Intrinsics.checkNotNullExpressionValue(textView3, "notEligibleVoucherSubtitle");
        ViewXKt.setContentDesc$default(textView3, AutomationID.GENERAL_CON_NON_USABLE_VOUCHER_CON_LBL_DESCR, null, 2, null);
        HyperionButton hyperionButton = commerceVoucherInfoBinding.confirmButton;
        Intrinsics.checkNotNullExpressionValue(hyperionButton, "confirmButton");
        ViewXKt.setContentDesc$default(hyperionButton, AutomationID.GENERAL_CON_BTN_CONFIRM, null, 2, null);
        t0 onBackPressedDispatcher = requireActivity().getOnBackPressedDispatcher();
        e0 viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        onBackPressedDispatcher.g(viewLifecycleOwner, new o0() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.voucherinfo.VoucherInfoFragment.onViewCreated.1
            {
                super(true);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public void handleOnBackPressed() throws NoWhenBranchMatchedException {
                v1 v1VarA = androidx.navigation.fragment.c.a(VoucherInfoFragment.this);
                if (v1VarA instanceof v1) {
                    NavigationController.popBackStack(v1VarA);
                } else {
                    v1VarA.S();
                }
                LoadingXKt.setLoading(VoucherInfoFragment.this, LoadingState.Completed.INSTANCE);
                VoucherInfoFragment.this.getViewModel().onClickBack();
            }
        });
        RecyclerView recyclerView3 = commerceVoucherInfoBinding.notEligibleVoucherRecyclerView;
        recyclerView3.setLayoutManager(new LinearLayoutManager(recyclerView3.getContext()));
        recyclerView3.setAdapter(new BulletPointAdapter());
        RecyclerView recyclerView4 = commerceVoucherInfoBinding.recyclerView;
        Intrinsics.checkNotNull(recyclerView4);
        ViewXKt.setContentDesc$default(recyclerView4, AutomationID.GENERAL_CON_USABLE_VOUCHER, null, 2, null);
        recyclerView4.setLayoutManager(new LinearLayoutManager(recyclerView4.getContext()));
        ViewKt.replaceItemDecorations(recyclerView4, new MarginDecoration(0, 0, 0, commerceVoucherInfoBinding.getRoot().getResources().getDimensionPixelSize(j70.d.margin_normal), 7, null));
        recyclerView4.setAdapter(new VoucherInfoAdapter(new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.voucherinfo.d
            public final Object invoke(Object obj) {
                return VoucherInfoFragment.onViewCreated$lambda$1$0(this.a, (Pair) obj);
            }
        }));
        commerceVoucherInfoBinding.confirmButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.voucherinfo.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VoucherInfoFragment.onViewCreated$lambda$2(this.a, view);
            }
        });
        kotlinx.coroutines.i.d(f0.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass5(commerceVoucherInfoBinding, null), 3, (Object) null);
        kotlinx.coroutines.i.d(f0.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass6(commerceVoucherInfoBinding, null), 3, (Object) null);
        kotlinx.coroutines.i.d(f0.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass7(commerceVoucherInfoBinding, null), 3, (Object) null);
        kotlinx.coroutines.i.d(f0.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass8(commerceVoucherInfoBinding, null), 3, (Object) null);
        kotlinx.coroutines.i.d(f0.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass9(commerceVoucherInfoBinding, null), 3, (Object) null);
        kotlinx.coroutines.i.d(f0.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass10(commerceVoucherInfoBinding, null), 3, (Object) null);
        kotlinx.coroutines.i.d(f0.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass11(commerceVoucherInfoBinding, null), 3, (Object) null);
        kotlinx.coroutines.i.d(f0.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass12(null), 3, (Object) null);
        kotlinx.coroutines.i.d(f0.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass13(null), 3, (Object) null);
        kotlinx.coroutines.i.d(f0.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass14(commerceVoucherInfoBinding, null), 3, (Object) null);
        kotlinx.coroutines.i.d(f0.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass15(null), 3, (Object) null);
    }
}
