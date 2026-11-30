package com.disney.commerce.hkdlcommercelib.features.voucher;

import android.app.Application;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.constants.AutomationID;
import com.disney.commerce.hkdlcommercelib.databinding.CommerceVoucherBinding;
import com.disney.commerce.hkdlcommercelib.extensions.ViewXKt;
import com.disney.hkdlcore.domain.entity.MaintenanceDomain;
import com.disney.hkdlcore.extensions.ViewKt;
import com.disney.hkdlcore.views.bases.HKDLBaseFragment;
import com.disney.hkdlcore.views.components.HKDLToolbar;
import com.disney.hkdlcore.views.components.NavbarType;
import com.disney.wdpro.support.views.HyperionButton;
import com.google.android.material.tabs.TabLayout;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.androidx.navigation.NavigationController;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\f\u0010\u0011\u001a\u00020\u0012*\u00020\u0002H\u0016J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\b\u0010\u0015\u001a\u00020\u000fH\u0016R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\u0010\u001a\u00020\u000fX\u0082D¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/voucher/VoucherFragment;", "Lcom/disney/hkdlcore/views/bases/HKDLBaseFragment;", "Lcom/disney/commerce/hkdlcommercelib/databinding/CommerceVoucherBinding;", "<init>", "()V", "viewModel", "Lcom/disney/commerce/hkdlcommercelib/features/voucher/VoucherViewModel;", "getViewModel", "()Lcom/disney/commerce/hkdlcommercelib/features/voucher/VoucherViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "createViewBinding", "layoutInflater", "Landroid/view/LayoutInflater;", "getAnalyticsPageName", C4Constants.LogDomain.DEFAULT, "titleKey", "onViewCreated", C4Constants.LogDomain.DEFAULT, "maintenanceDomainIfRequired", "Lcom/disney/hkdlcore/domain/entity/MaintenanceDomain;", "maintenanceTitle", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Instrumented
@SourceDebugExtension({"SMAP\nVoucherFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VoucherFragment.kt\ncom/disney/commerce/hkdlcommercelib/features/voucher/VoucherFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n*L\n1#1,158:1\n172#2,9:159\n*S KotlinDebug\n*F\n+ 1 VoucherFragment.kt\ncom/disney/commerce/hkdlcommercelib/features/voucher/VoucherFragment\n*L\n28#1:159,9\n*E\n"})
public final class VoucherFragment extends HKDLBaseFragment<CommerceVoucherBinding> {
    public static final int $stable = 8;
    private final String titleKey = "page_header.title.use_voucher.text";

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel;

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.voucher.VoucherFragment$onViewCreated$6, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.voucher.VoucherFragment$onViewCreated$6", f = "VoucherFragment.kt", i = {}, l = {119}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass6 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ CommerceVoucherBinding $this_onViewCreated;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass6(CommerceVoucherBinding commerceVoucherBinding, Continuation<? super AnonymousClass6> continuation) {
            super(2, continuation);
            this.$this_onViewCreated = commerceVoucherBinding;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VoucherFragment.this.new AnonymousClass6(this.$this_onViewCreated, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        public final Object invokeSuspend(Object obj) throws KotlinNothingValueException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<String> selectedVoucherText = VoucherFragment.this.getViewModel().getSelectedVoucherText();
                final CommerceVoucherBinding commerceVoucherBinding = this.$this_onViewCreated;
                ln0.j jVar = new ln0.j() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.VoucherFragment.onViewCreated.6.1
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((String) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(String str, Continuation<? super Unit> continuation) {
                        TextView textView = commerceVoucherBinding.selectedVoucherLabel;
                        Intrinsics.checkNotNullExpressionValue(textView, "selectedVoucherLabel");
                        textView.setVisibility(str != null ? 0 : 8);
                        if (str == null) {
                            return Unit.INSTANCE;
                        }
                        commerceVoucherBinding.selectedVoucherLabel.setText(str);
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (selectedVoucherText.collect(jVar, this) == coroutine_suspended) {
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

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.voucher.VoucherFragment$onViewCreated$7, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.voucher.VoucherFragment$onViewCreated$7", f = "VoucherFragment.kt", i = {}, l = {127}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass7 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ CommerceVoucherBinding $this_onViewCreated;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass7(CommerceVoucherBinding commerceVoucherBinding, Continuation<? super AnonymousClass7> continuation) {
            super(2, continuation);
            this.$this_onViewCreated = commerceVoucherBinding;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VoucherFragment.this.new AnonymousClass7(this.$this_onViewCreated, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        public final Object invokeSuspend(Object obj) throws KotlinNothingValueException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<String> applyVoucherText = VoucherFragment.this.getViewModel().getApplyVoucherText();
                final CommerceVoucherBinding commerceVoucherBinding = this.$this_onViewCreated;
                ln0.j jVar = new ln0.j() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.VoucherFragment.onViewCreated.7.1
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((String) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(String str, Continuation<? super Unit> continuation) {
                        HyperionButton hyperionButton = commerceVoucherBinding.applyVoucher;
                        Intrinsics.checkNotNullExpressionValue(hyperionButton, "applyVoucher");
                        hyperionButton.setVisibility(str != null ? 0 : 8);
                        if (str == null) {
                            return Unit.INSTANCE;
                        }
                        commerceVoucherBinding.applyVoucher.setText(str);
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (applyVoucherText.collect(jVar, this) == coroutine_suspended) {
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

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.voucher.VoucherFragment$onViewCreated$8, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.voucher.VoucherFragment$onViewCreated$8", f = "VoucherFragment.kt", i = {}, l = {135}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass8 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass8(Continuation<? super AnonymousClass8> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VoucherFragment.this.new AnonymousClass8(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ln0.i<Unit> routeToApplyVoucherEvent = VoucherFragment.this.getViewModel().getRouteToApplyVoucherEvent();
                ln0.j jVar = new ln0.j() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.VoucherFragment.onViewCreated.8.1
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((Unit) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(Unit unit, Continuation<? super Unit> continuation) {
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (routeToApplyVoucherEvent.collect(jVar, this) == coroutine_suspended) {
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

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public VoucherFragment() {
        final Function0 function0 = null;
        this.viewModel = androidx.fragment.app.r0.b(this, Reflection.getOrCreateKotlinClass(VoucherViewModel.class), new Function0<androidx.lifecycle.w1>() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.VoucherFragment$special$$inlined$activityViewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final androidx.lifecycle.w1 m225invoke() {
                androidx.lifecycle.w1 viewModelStore = this.requireActivity().getViewModelStore();
                Intrinsics.checkNotNullExpressionValue(viewModelStore, "requireActivity().viewModelStore");
                return viewModelStore;
            }
        }, new Function0<t5.a>() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.VoucherFragment$special$$inlined$activityViewModels$default$2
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
        }, new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.o0
            public final Object invoke() {
                return VoucherFragment.viewModel_delegate$lambda$0(this.a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final VoucherViewModel getViewModel() {
        return (VoucherViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$0$0(VoucherFragment voucherFragment) {
        androidx.navigation.v1 v1VarA = androidx.navigation.fragment.c.a(voucherFragment);
        if (v1VarA instanceof androidx.navigation.v1) {
            NavigationController.popBackStack(v1VarA);
        } else {
            v1VarA.S();
        }
        voucherFragment.getViewModel().onClickBack();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$1(VoucherFragment voucherFragment, TabLayout.f fVar, int i) {
        String value;
        Intrinsics.checkNotNullParameter(fVar, "tab");
        String strLocalize = null;
        if (i != 0) {
            value = i != 1 ? null : AutomationID.GENERAL_CON_INPUT_BTN_MANUAL.getValue();
        } else {
            value = AutomationID.GENERAL_CON_INPUT_BTN_SCAN.getValue();
        }
        fVar.n(value);
        if (i == 0) {
            strLocalize = ViewKt.localize((Fragment) voucherFragment, "page_detail.label.scan_code.text");
        } else if (i == 1) {
            strLocalize = ViewKt.localize((Fragment) voucherFragment, "page_detail.label.manual_input.text");
        }
        fVar.u(strLocalize);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$2(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.lifecycle.u1.c viewModel_delegate$lambda$0(VoucherFragment voucherFragment) {
        Application application = voucherFragment.requireActivity().getApplication();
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
        return ViewKt.localize((Fragment) this, this.titleKey);
    }

    @Override // com.disney.hkdlcore.views.interfaces.ViewBindingOwner
    public CommerceVoucherBinding createViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
        CommerceVoucherBinding commerceVoucherBindingInflate = CommerceVoucherBinding.inflate(layoutInflater);
        Intrinsics.checkNotNullExpressionValue(commerceVoucherBindingInflate, "inflate(...)");
        return commerceVoucherBindingInflate;
    }

    @Override // com.disney.hkdlcore.views.bases.HKDLBaseFragment
    public void onViewCreated(CommerceVoucherBinding commerceVoucherBinding) {
        Intrinsics.checkNotNullParameter(commerceVoucherBinding, "<this>");
        TabLayout tabLayout = commerceVoucherBinding.tabLayout;
        Intrinsics.checkNotNullExpressionValue(tabLayout, "tabLayout");
        ViewXKt.setContentDesc$default(tabLayout, AutomationID.GENERAL_CON_INPUT, null, 2, null);
        LinearLayout linearLayout = commerceVoucherBinding.stickyBottomContainer;
        Intrinsics.checkNotNullExpressionValue(linearLayout, "stickyBottomContainer");
        ViewXKt.setContentDesc$default(linearLayout, AutomationID.GENERAL_CON_FOOTER, null, 2, null);
        TextView textView = commerceVoucherBinding.selectedVoucherLabel;
        Intrinsics.checkNotNullExpressionValue(textView, "selectedVoucherLabel");
        ViewXKt.setContentDesc$default(textView, AutomationID.GENERAL_CON_FOOTER_NUMBER_OF_VOUCHER_LBL_DESCR, null, 2, null);
        HyperionButton hyperionButton = commerceVoucherBinding.applyVoucher;
        Intrinsics.checkNotNullExpressionValue(hyperionButton, "applyVoucher");
        ViewXKt.setContentDesc$default(hyperionButton, AutomationID.GENERAL_CON_FOOTER_BTN_CONFIRM, null, 2, null);
        androidx.activity.t0 onBackPressedDispatcher = requireActivity().getOnBackPressedDispatcher();
        androidx.lifecycle.e0 viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        onBackPressedDispatcher.g(viewLifecycleOwner, new androidx.activity.o0() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.VoucherFragment.onViewCreated.1
            {
                super(true);
            }

            public void handleOnBackPressed() {
                androidx.navigation.v1 v1VarA = androidx.navigation.fragment.c.a(VoucherFragment.this);
                if (v1VarA instanceof androidx.navigation.v1) {
                    NavigationController.popBackStack(v1VarA);
                } else {
                    v1VarA.S();
                }
                VoucherFragment.this.getViewModel().onClickBack();
            }
        });
        HKDLToolbar hKDLToolbar = commerceVoucherBinding.toolBar;
        hKDLToolbar.setNavbarType(new NavbarType.Back(ViewKt.localize((Fragment) this, this.titleKey), false, new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.p0
            public final Object invoke() {
                return VoucherFragment.onViewCreated$lambda$0$0(this.a);
            }
        }, 2, null));
        FrameLayout root = hKDLToolbar.getBinding().getRoot();
        root.setImportantForAccessibility(1);
        root.setContentDescription(AutomationID.GENERAL_CON_HEADER.getValue());
        hKDLToolbar.getBinding().toolbarIconLeft.setContentDescription(AutomationID.GENERAL_CON_HEADER_BTN_BACK.getValue());
        TextView textView2 = hKDLToolbar.getBinding().toolbarTitle;
        hKDLToolbar.getBinding().toolbarTitle.setContentDescription(AutomationID.GENERAL_CON_HEADER_LBL_TITLE.getValue());
        textView2.setImportantForAccessibility(1);
        commerceVoucherBinding.viewPager.setAdapter(new VoucherFragmentAdapter(this));
        new com.google.android.material.tabs.d(commerceVoucherBinding.tabLayout, commerceVoucherBinding.viewPager, new com.google.android.material.tabs.d.b() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.q0
            public final void F0(TabLayout.f fVar, int i) {
                VoucherFragment.onViewCreated$lambda$1(this.a, fVar, i);
            }
        }).a();
        commerceVoucherBinding.tabLayout.h(new TabLayout.d() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.VoucherFragment.onViewCreated.4
            public void onTabReselected(TabLayout.f tab) {
            }

            public void onTabSelected(TabLayout.f tab) {
                VoucherFragment.this.getViewModel().onChangeTab(tab != null ? Integer.valueOf(tab.g()) : null);
            }

            public void onTabUnselected(TabLayout.f tab) {
            }
        });
        TabLayout tabLayout2 = commerceVoucherBinding.tabLayout;
        Intrinsics.checkNotNullExpressionValue(tabLayout2, "tabLayout");
        ViewKt.applyDisneyStyle(tabLayout2);
        commerceVoucherBinding.applyVoucher.setOnClickListener(new View.OnClickListener() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.r0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VoucherFragment.onViewCreated$lambda$2(view);
            }
        });
        kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass6(commerceVoucherBinding, null), 3, (Object) null);
        kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass7(commerceVoucherBinding, null), 3, (Object) null);
        kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass8(null), 3, (Object) null);
    }
}
