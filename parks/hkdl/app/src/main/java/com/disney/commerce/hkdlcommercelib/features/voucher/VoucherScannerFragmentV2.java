package com.disney.commerce.hkdlcommercelib.features.voucher;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.d3;
import androidx.fragment.app.Fragment;
import androidx.navigation.v2;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.constants.AutomationID;
import com.disney.commerce.hkdlcommercelib.di.HKDLCommerceComponent;
import com.disney.commerce.hkdlcommercelib.di.HKDLCommerceComponentProvider;
import com.disney.commerce.hkdlcommercelib.utilities.AnalyticsActionHelper;
import com.disney.hkdlcore.analytics.AnalyticsTracker;
import com.disney.hkdlcore.di.managers.HKDLCommonResourceManager;
import com.disney.hkdlcore.di.managers.StandardRegexKey;
import com.disney.hkdlcore.extensions.ViewKt;
import com.disney.hkdlcore.models.ui.ManualInputAccessibility;
import com.disney.hkdlcore.models.ui.ManualInputDisplayModel;
import com.disney.hkdlcore.models.ui.ValidateTextResult;
import com.disney.hkdlcore.viewmodels.ScannerCameraViewModel;
import com.disney.hkdlcore.views.scanner.ManualInputBottomSheetKt;
import com.disney.hkdlcore.views.scanner.ScannerCameraComposableKt;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.androidx.navigation.NavigationController;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016J\u001a\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u0011H\u0002J\u000e\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011¨\u0006\u0014"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/voucher/VoucherScannerFragmentV2;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "sendScanResult", C4Constants.LogDomain.DEFAULT, "code", C4Constants.LogDomain.DEFAULT, "isManualInput", C4Constants.LogDomain.DEFAULT, "getVoucherRegex", "Companion", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Instrumented
@SourceDebugExtension({"SMAP\nVoucherScannerFragmentV2.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VoucherScannerFragmentV2.kt\ncom/disney/commerce/hkdlcommercelib/features/voucher/VoucherScannerFragmentV2\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,164:1\n1282#2,6:165\n1282#2,6:171\n1282#2,6:177\n1282#2,6:183\n1282#2,6:189\n1282#2,6:195\n29#3:201\n*S KotlinDebug\n*F\n+ 1 VoucherScannerFragmentV2.kt\ncom/disney/commerce/hkdlcommercelib/features/voucher/VoucherScannerFragmentV2\n*L\n64#1:165,6\n71#1:171,6\n67#1:177,6\n93#1:183,6\n104#1:189,6\n105#1:195,6\n99#1:201\n*E\n"})
public final class VoucherScannerFragmentV2 extends Fragment implements TraceFieldInterface {
    public static final String BUNDLE_KEY_IS_FROM_MANUAL = "BUNDLE_KEY_IS_FROM_MANUAL";
    public static final String BUNDLE_KEY_VALID_CODE = "BUNDLE_KEY_VALID_CODE";
    public Trace _nr_trace;
    public static final int $stable = 8;

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$0$0(final ComposeView composeView, final ScannerCameraViewModel scannerCameraViewModel, final VoucherScannerFragmentV2 voucherScannerFragmentV2, final AnalyticsTracker analyticsTracker, Composer composer, int i) {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-935030204, i, -1, "com.disney.commerce.hkdlcommercelib.features.voucher.VoucherScannerFragmentV2.onCreateView.<anonymous>.<anonymous> (VoucherScannerFragmentV2.kt:59)");
            }
            Context context = composeView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            String strLocalize = ViewKt.localize(context, "scanner.title.scanner.text");
            Context context2 = composeView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            String strLocalize2 = ViewKt.localize(context2, "scanner.btn.manual_input.text");
            boolean zR = composer.R(composeView);
            Object objO = composer.O();
            if (zR || objO == Composer.a.a()) {
                objO = new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.a1
                    public final Object invoke() {
                        return VoucherScannerFragmentV2.onCreateView$lambda$0$0$0$0(composeView);
                    }
                };
                composer.I(objO);
            }
            Function0 function0 = (Function0) objO;
            boolean zR2 = composer.R(voucherScannerFragmentV2);
            Object objO2 = composer.O();
            if (zR2 || objO2 == Composer.a.a()) {
                objO2 = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.b1
                    public final Object invoke(Object obj) {
                        return VoucherScannerFragmentV2.onCreateView$lambda$0$0$1$0(this.a, (List) obj);
                    }
                };
                composer.I(objO2);
            }
            Function1 function1 = (Function1) objO2;
            boolean zR3 = composer.R(analyticsTracker) | composer.R(scannerCameraViewModel);
            Object objO3 = composer.O();
            if (zR3 || objO3 == Composer.a.a()) {
                objO3 = new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.c1
                    public final Object invoke() {
                        return VoucherScannerFragmentV2.onCreateView$lambda$0$0$2$0(analyticsTracker, scannerCameraViewModel);
                    }
                };
                composer.I(objO3);
            }
            ScannerCameraComposableKt.ScannerCameraComposable(strLocalize, scannerCameraViewModel, function0, function1, strLocalize2, (Function0) objO3, s1.v.e(-184959293, true, new Function2() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.d1
                public final Object invoke(Object obj, Object obj2) {
                    return VoucherScannerFragmentV2.onCreateView$lambda$0$0$3(scannerCameraViewModel, composeView, voucherScannerFragmentV2, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), composer, (ScannerCameraViewModel.$stable << 3) | 1572864, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$0$0$0$0(ComposeView composeView) {
        androidx.navigation.v1 v1VarA = v2.a(composeView);
        if (v1VarA instanceof androidx.navigation.v1) {
            NavigationController.popBackStack(v1VarA);
        } else {
            v1VarA.S();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$0$0$1$0(VoucherScannerFragmentV2 voucherScannerFragmentV2, List list) {
        Intrinsics.checkNotNullParameter(list, "it");
        String str = (String) CollectionsKt.firstOrNull(list);
        if (str == null) {
            return Unit.INSTANCE;
        }
        voucherScannerFragmentV2.sendScanResult(str, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$0$0$2$0(AnalyticsTracker analyticsTracker, ScannerCameraViewModel scannerCameraViewModel) {
        AnalyticsActionHelper.INSTANCE.trackActionOnClickVoucherManualInput(analyticsTracker);
        scannerCameraViewModel.toggleManualInput();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$0$0$3(ScannerCameraViewModel scannerCameraViewModel, final ComposeView composeView, final VoucherScannerFragmentV2 voucherScannerFragmentV2, Composer composer, int i) {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-184959293, i, -1, "com.disney.commerce.hkdlcommercelib.features.voucher.VoucherScannerFragmentV2.onCreateView.<anonymous>.<anonymous>.<anonymous> (VoucherScannerFragmentV2.kt:75)");
            }
            Context context = composeView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            String strLocalize = ViewKt.localize(context, "scanner.title.manual_input.text");
            Context context2 = composeView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            String strLocalize2 = ViewKt.localize(context2, "scanner.description.manual_input.text");
            Context context3 = composeView.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            String strLocalize3 = ViewKt.localize(context3, "scanner.label.manual_input_field.text");
            Context context4 = composeView.getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
            String strLocalize4 = ViewKt.localize(context4, "scanner.label.manual_input_invalid.text");
            Context context5 = composeView.getContext();
            Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
            String strLocalize5 = ViewKt.localize(context5, "page_detail.btn.where_is_voucher_code.text");
            Context context6 = composeView.getContext();
            Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
            ManualInputDisplayModel manualInputDisplayModel = new ManualInputDisplayModel(strLocalize, strLocalize2, strLocalize3, strLocalize4, strLocalize5, ViewKt.localize(context6, "scanner.cta.manual_input.text"), 2, new ManualInputAccessibility(AutomationID.SCANNER_TEXT_MANUAL_INPUT_TITLE.getValue(), AutomationID.SCANNER_TEXT_MANUAL_INPUT_DESCRIPTION.getValue(), AutomationID.SCANNER_MANUAL_INPUT_TEXT_INPUT_BOX_INPUT.getValue(), null, AutomationID.SCANNER_BUTTON_MANUAL_INPUT_WHERE_IS_THE_NUMBER.getValue(), null, 40, null));
            boolean zR = composer.R(composeView) | composer.R(voucherScannerFragmentV2);
            Object objO = composer.O();
            if (zR || objO == Composer.a.a()) {
                objO = new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.x0
                    public final Object invoke() {
                        return VoucherScannerFragmentV2.onCreateView$lambda$0$0$3$0$0(composeView, voucherScannerFragmentV2);
                    }
                };
                composer.I(objO);
            }
            Function0 function0 = (Function0) objO;
            Object objO2 = composer.O();
            Composer.a aVar = Composer.a;
            if (objO2 == aVar.a()) {
                objO2 = new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.y0
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                composer.I(objO2);
            }
            Function0 function1 = (Function0) objO2;
            boolean zR2 = composer.R(voucherScannerFragmentV2);
            Object objO3 = composer.O();
            if (zR2 || objO3 == aVar.a()) {
                objO3 = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.z0
                    public final Object invoke(Object obj) {
                        return VoucherScannerFragmentV2.onCreateView$lambda$0$0$3$2$0(this.a, (ValidateTextResult) obj);
                    }
                };
                composer.I(objO3);
            }
            ManualInputBottomSheetKt.ManualInputBottomSheet(scannerCameraViewModel, manualInputDisplayModel, function0, function1, (Function1) objO3, composer, ScannerCameraViewModel.$stable | 3072 | (ManualInputDisplayModel.$stable << 3), 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$0$0$3$0$0(ComposeView composeView, VoucherScannerFragmentV2 voucherScannerFragmentV2) {
        try {
            Result.Companion companion = Result.Companion;
            Context context = composeView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            voucherScannerFragmentV2.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(ViewKt.localize(context, "page_detail.btn.where_is_voucher_code.url"))));
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$0$0$3$2$0(VoucherScannerFragmentV2 voucherScannerFragmentV2, ValidateTextResult validateTextResult) {
        Intrinsics.checkNotNullParameter(validateTextResult, "it");
        if (validateTextResult.isValid()) {
            voucherScannerFragmentV2.sendScanResult(validateTextResult.getValidatedText(), true);
        }
        return Unit.INSTANCE;
    }

    private final void sendScanResult(String code, boolean isManualInput) {
        String listingId = VoucherScannerFragmentV2Args.fromBundle(requireArguments()).getListingId();
        Intrinsics.checkNotNullExpressionValue(listingId, "getListingId(...)");
        String entryPoint = VoucherScannerFragmentV2Args.fromBundle(requireArguments()).getEntryPoint();
        Intrinsics.checkNotNullExpressionValue(entryPoint, "getEntryPoint(...)");
        if (Intrinsics.areEqual(entryPoint, VoucherFragmentV2.BUNDLE_VALUE_ENTRY_POINT_CHECKOUT)) {
            androidx.navigation.n0 n0VarA = androidx.navigation.fragment.c.a(this);
            VoucherScannerFragmentV2Directions.ActionVoucherScanFragmentV2ToVoucherFragmentV2 actionVoucherScanFragmentV2ToVoucherFragmentV2 = VoucherScannerFragmentV2Directions.actionVoucherScanFragmentV2ToVoucherFragmentV2(listingId, code, VoucherFragmentV2.BUNDLE_VALUE_ENTRY_POINT_SCAN, isManualInput);
            Intrinsics.checkNotNullExpressionValue(actionVoucherScanFragmentV2ToVoucherFragmentV2, "actionVoucherScanFragmen…2ToVoucherFragmentV2(...)");
            n0VarA.M(actionVoucherScanFragmentV2ToVoucherFragmentV2);
            return;
        }
        androidx.fragment.app.x.a(this, VoucherViewModelV2.REQUEST_KEY_VOUCHER_SCAN, p4.e.a(new Pair[]{TuplesKt.to(BUNDLE_KEY_VALID_CODE, code), TuplesKt.to(BUNDLE_KEY_IS_FROM_MANUAL, Boolean.valueOf(isManualInput))}));
        androidx.navigation.v1 v1VarA = androidx.navigation.fragment.c.a(this);
        if (v1VarA instanceof androidx.navigation.v1) {
            NavigationController.popBackStack(v1VarA);
        } else {
            v1VarA.S();
        }
    }

    static /* synthetic */ void sendScanResult$default(VoucherScannerFragmentV2 voucherScannerFragmentV2, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        voucherScannerFragmentV2.sendScanResult(str, z);
    }

    public final String getVoucherRegex(boolean isManualInput) {
        String standardRegex;
        String standardRegex2;
        HKDLCommerceComponent hKDLCommerceComponent;
        Context context = getContext();
        HKDLCommonResourceManager commonResourceManager = null;
        Object applicationContext = context != null ? context.getApplicationContext() : null;
        HKDLCommerceComponentProvider hKDLCommerceComponentProvider = applicationContext instanceof HKDLCommerceComponentProvider ? (HKDLCommerceComponentProvider) applicationContext : null;
        if (hKDLCommerceComponentProvider != null && (hKDLCommerceComponent = hKDLCommerceComponentProvider.getHKDLCommerceComponent()) != null) {
            commonResourceManager = hKDLCommerceComponent.getCommonResourceManager();
        }
        if (isManualInput) {
            return (commonResourceManager == null || (standardRegex2 = commonResourceManager.getStandardRegex(StandardRegexKey.ManualInputVoucher.INSTANCE)) == null) ? VoucherViewModelV2.VOUCHER_REGEX : standardRegex2;
        }
        return (commonResourceManager == null || (standardRegex = commonResourceManager.getStandardRegex(StandardRegexKey.ScannedVoucher.INSTANCE)) == null) ? VoucherViewModelV2.VOUCHER_REGEX : standardRegex;
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        try {
            TraceMachine.enterMethod(this._nr_trace, "VoucherScannerFragmentV2#onCreateView", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "VoucherScannerFragmentV2#onCreateView", (ArrayList) null);
        }
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        final ScannerCameraViewModel scannerCameraViewModel = new ScannerCameraViewModel(getVoucherRegex(false), null, getVoucherRegex(true), null, 10, null);
        po.b application = requireActivity().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.commons.di.CommonsComponentProvider");
        final AnalyticsTracker analyticsTracker = new AnalyticsTracker(application.s().c());
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        final ComposeView composeView = new ComposeView(contextRequireContext, (AttributeSet) null, 0, 6, (DefaultConstructorMarker) null);
        composeView.setViewCompositionStrategy(d3.d.b);
        composeView.setContent(s1.v.c(-935030204, true, new Function2() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.w0
            public final Object invoke(Object obj, Object obj2) {
                return VoucherScannerFragmentV2.onCreateView$lambda$0$0(composeView, scannerCameraViewModel, this, analyticsTracker, (Composer) obj, ((Integer) obj2).intValue());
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
