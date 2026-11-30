package com.disney.commerce.hkdlcommercelib.features.voucher;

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
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.domain.viewmodel.ProductViewModel;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/voucher/VoucherFragmentV2;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "_productViewModel", "Lcom/disney/commerce/hkdlcommercelib/domain/viewmodel/ProductViewModel;", "get_productViewModel", "()Lcom/disney/commerce/hkdlcommercelib/domain/viewmodel/ProductViewModel;", "_productViewModel$delegate", "Lkotlin/Lazy;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "Companion", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Instrumented
@SourceDebugExtension({"SMAP\nVoucherFragmentV2.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VoucherFragmentV2.kt\ncom/disney/commerce/hkdlcommercelib/features/voucher/VoucherFragmentV2\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n*L\n1#1,55:1\n172#2,9:56\n*S KotlinDebug\n*F\n+ 1 VoucherFragmentV2.kt\ncom/disney/commerce/hkdlcommercelib/features/voucher/VoucherFragmentV2\n*L\n26#1:56,9\n*E\n"})
public final class VoucherFragmentV2 extends Fragment implements TraceFieldInterface {
    public static final String BUNDLE_KEY_ENTRY_POINT = "entryPoint";
    public static final String BUNDLE_KEY_IS_MANUAL = "isManual";
    public static final String BUNDLE_KEY_LISTING_ID = "listingId";
    public static final String BUNDLE_KEY_SCAN_CODE = "scanCode";
    public static final String BUNDLE_VALUE_ENTRY_POINT_CHECKOUT = "ENTRY_POINT_CHECKOUT";
    public static final String BUNDLE_VALUE_ENTRY_POINT_SCAN = "ENTRY_POINT_SCAN";
    public static final String BUNDLE_VALUE_ENTRY_POINT_VOUCHER_SELECTION = "BUNDLE_VALUE_ENTRY_POINT_VOUCHER_SELECTION";
    public Trace _nr_trace;

    /* JADX INFO: renamed from: _productViewModel$delegate, reason: from kotlin metadata */
    private final Lazy _productViewModel;
    public static final int $stable = 8;

    public VoucherFragmentV2() {
        final Function0 function0 = null;
        this._productViewModel = androidx.fragment.app.r0.b(this, Reflection.getOrCreateKotlinClass(ProductViewModel.class), new Function0<androidx.lifecycle.w1>() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.VoucherFragmentV2$special$$inlined$activityViewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final androidx.lifecycle.w1 m228invoke() {
                androidx.lifecycle.w1 viewModelStore = this.requireActivity().getViewModelStore();
                Intrinsics.checkNotNullExpressionValue(viewModelStore, "requireActivity().viewModelStore");
                return viewModelStore;
            }
        }, new Function0<t5.a>() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.VoucherFragmentV2$special$$inlined$activityViewModels$default$2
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
        }, new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.s0
            public final Object invoke() {
                return VoucherFragmentV2._productViewModel_delegate$lambda$0();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.lifecycle.u1.c _productViewModel_delegate$lambda$0() {
        return ProductViewModel.INSTANCE.getFactory();
    }

    private final ProductViewModel get_productViewModel() {
        return (ProductViewModel) this._productViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit onCreateView$lambda$0$1(VoucherFragmentV2 voucherFragmentV2, String str, String str2, String str3, boolean z, Composer composer, int i) throws NoWhenBranchMatchedException {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1834044968, i, -1, "com.disney.commerce.hkdlcommercelib.features.voucher.VoucherFragmentV2.onCreateView.<anonymous>.<anonymous> (VoucherFragmentV2.kt:42)");
            }
            FragmentManager parentFragmentManager = voucherFragmentV2.getParentFragmentManager();
            Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "getParentFragmentManager(...)");
            VoucherSelectionScreenKt.VoucherSelectionScreen(parentFragmentManager, androidx.navigation.fragment.c.a(voucherFragmentV2), str, str2, str3, z, null, voucherFragmentV2.get_productViewModel(), composer, 0, 64);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        String string;
        String string2;
        String string3;
        Unit unit = null;
        try {
            TraceMachine.enterMethod(this._nr_trace, "VoucherFragmentV2#onCreateView", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "VoucherFragmentV2#onCreateView", (ArrayList) null);
        }
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        ComposeView composeView = new ComposeView(contextRequireContext, (AttributeSet) null, 0, 6, (DefaultConstructorMarker) null);
        composeView.setViewCompositionStrategy(d3.d.b);
        Bundle arguments = getArguments();
        final String str = (arguments == null || (string3 = arguments.getString(BUNDLE_KEY_SCAN_CODE)) == null) ? C4Constants.LogDomain.DEFAULT : string3;
        Bundle arguments2 = getArguments();
        final String str2 = (arguments2 == null || (string2 = arguments2.getString(BUNDLE_KEY_LISTING_ID)) == null) ? C4Constants.LogDomain.DEFAULT : string2;
        Bundle arguments3 = getArguments();
        final String str3 = (arguments3 == null || (string = arguments3.getString(BUNDLE_KEY_ENTRY_POINT)) == null) ? C4Constants.LogDomain.DEFAULT : string;
        Bundle arguments4 = getArguments();
        final boolean z = arguments4 != null ? arguments4.getBoolean(BUNDLE_KEY_IS_MANUAL, false) : false;
        try {
            Result.Companion companion = Result.Companion;
            Bundle arguments5 = getArguments();
            if (arguments5 != null) {
                arguments5.remove(BUNDLE_KEY_SCAN_CODE);
                unit = Unit.INSTANCE;
            }
            Result.constructor-impl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
        composeView.setContent(s1.v.c(-1834044968, true, new Function2() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.t0
            public final Object invoke(Object obj, Object obj2) {
                return VoucherFragmentV2.onCreateView$lambda$0$1(this.a, str2, str, str3, z, (Composer) obj, ((Integer) obj2).intValue());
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
