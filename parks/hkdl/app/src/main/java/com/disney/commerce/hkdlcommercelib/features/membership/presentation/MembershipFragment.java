package com.disney.commerce.hkdlcommercelib.features.membership.presentation;

import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.d3;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.u1;
import androidx.lifecycle.w1;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.domain.viewmodel.ProductViewModel;
import com.disney.commerce.hkdlcommercelib.features.voucher.VoucherFragmentV2;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/membership/presentation/MembershipFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "_productViewModel", "Lcom/disney/commerce/hkdlcommercelib/domain/viewmodel/ProductViewModel;", "get_productViewModel", "()Lcom/disney/commerce/hkdlcommercelib/domain/viewmodel/ProductViewModel;", "_productViewModel$delegate", "Lkotlin/Lazy;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "Companion", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Instrumented
@SourceDebugExtension({"SMAP\nMembershipFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MembershipFragment.kt\ncom/disney/commerce/hkdlcommercelib/features/membership/presentation/MembershipFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n*L\n1#1,46:1\n172#2,9:47\n*S KotlinDebug\n*F\n+ 1 MembershipFragment.kt\ncom/disney/commerce/hkdlcommercelib/features/membership/presentation/MembershipFragment\n*L\n18#1:47,9\n*E\n"})
public final class MembershipFragment extends Fragment implements TraceFieldInterface {
    public static final String BUNDLE_KEY_IS_APPLIED_ENTITLEMENT = "isAppliedEntitlement";
    public Trace _nr_trace;

    /* JADX INFO: renamed from: _productViewModel$delegate, reason: from kotlin metadata */
    private final Lazy _productViewModel;
    public static final int $stable = 8;

    public MembershipFragment() {
        final Function0 function0 = null;
        this._productViewModel = androidx.fragment.app.r0.b(this, Reflection.getOrCreateKotlinClass(ProductViewModel.class), new Function0<w1>() { // from class: com.disney.commerce.hkdlcommercelib.features.membership.presentation.MembershipFragment$special$$inlined$activityViewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final w1 m176invoke() {
                w1 viewModelStore = this.requireActivity().getViewModelStore();
                Intrinsics.checkNotNullExpressionValue(viewModelStore, "requireActivity().viewModelStore");
                return viewModelStore;
            }
        }, new Function0<t5.a>() { // from class: com.disney.commerce.hkdlcommercelib.features.membership.presentation.MembershipFragment$special$$inlined$activityViewModels$default$2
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
        }, new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.membership.presentation.o
            public final Object invoke() {
                return MembershipFragment._productViewModel_delegate$lambda$0();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u1.c _productViewModel_delegate$lambda$0() {
        return ProductViewModel.INSTANCE.getFactory();
    }

    private final ProductViewModel get_productViewModel() {
        return (ProductViewModel) this._productViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit onCreateView$lambda$0$0(MembershipFragment membershipFragment, String str, boolean z, Composer composer, int i) throws NoWhenBranchMatchedException {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-521209728, i, -1, "com.disney.commerce.hkdlcommercelib.features.membership.presentation.MembershipFragment.onCreateView.<anonymous>.<anonymous> (MembershipFragment.kt:34)");
            }
            FragmentManager parentFragmentManager = membershipFragment.getParentFragmentManager();
            Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "getParentFragmentManager(...)");
            MembershipScreenKt.MembershipScreen(parentFragmentManager, androidx.navigation.fragment.c.a(membershipFragment), str, z, membershipFragment.get_productViewModel(), null, composer, 0, 32);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        final String string;
        try {
            TraceMachine.enterMethod(this._nr_trace, "MembershipFragment#onCreateView", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "MembershipFragment#onCreateView", (ArrayList) null);
        }
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        ComposeView composeView = new ComposeView(contextRequireContext, (AttributeSet) null, 0, 6, (DefaultConstructorMarker) null);
        composeView.setViewCompositionStrategy(d3.d.b);
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString(VoucherFragmentV2.BUNDLE_KEY_LISTING_ID)) == null) {
            string = C4Constants.LogDomain.DEFAULT;
        }
        Bundle arguments2 = getArguments();
        final boolean z = arguments2 != null ? arguments2.getBoolean(BUNDLE_KEY_IS_APPLIED_ENTITLEMENT) : false;
        composeView.setContent(s1.v.c(-521209728, true, new Function2() { // from class: com.disney.commerce.hkdlcommercelib.features.membership.presentation.n
            public final Object invoke(Object obj, Object obj2) {
                return MembershipFragment.onCreateView$lambda$0$0(this.a, string, z, (Composer) obj, ((Integer) obj2).intValue());
            }
        }));
        TraceMachine.exitMethod();
        return composeView;
    }

    protected void onStart() {
        super.onStart();
    }

    protected void onStop() {
        super.onStop();
    }
}
