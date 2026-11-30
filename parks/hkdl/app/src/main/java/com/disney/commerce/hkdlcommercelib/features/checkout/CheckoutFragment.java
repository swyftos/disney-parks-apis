package com.disney.commerce.hkdlcommercelib.features.checkout;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.compose.foundation.layout.b3;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.j3;
import androidx.compose.foundation.layout.o2;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.u1;
import androidx.lifecycle.w1;
import androidx.navigation.v1;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.R;
import com.disney.commerce.hkdlcommercelib.constants.AnalyticsAction;
import com.disney.commerce.hkdlcommercelib.constants.AutomationID;
import com.disney.commerce.hkdlcommercelib.constants.CommerceConstants;
import com.disney.commerce.hkdlcommercelib.databinding.CommerceCheckoutBinding;
import com.disney.commerce.hkdlcommercelib.domain.entity.response.PricesCalculateData;
import com.disney.commerce.hkdlcommercelib.domain.viewmodel.PaymentProfileViewModel;
import com.disney.commerce.hkdlcommercelib.domain.viewmodel.ProductViewModel;
import com.disney.commerce.hkdlcommercelib.entity.PreferencesSectionDisplayModel;
import com.disney.commerce.hkdlcommercelib.entity.PreferencesSectionErrorAlertDisplayModel;
import com.disney.commerce.hkdlcommercelib.entity.ServeMethodSectionDisplayModel;
import com.disney.commerce.hkdlcommercelib.entity.WebPaymentPrerequisite;
import com.disney.commerce.hkdlcommercelib.extensions.ViewXKt;
import com.disney.commerce.hkdlcommercelib.features.checkout.applyoffer.ApplyOfferSectionComposeKt;
import com.disney.commerce.hkdlcommercelib.features.checkout.applyoffer.ApplyOfferSectionDisplayModel;
import com.disney.commerce.hkdlcommercelib.features.checkout.applyoffer.ApplyOfferType;
import com.disney.commerce.hkdlcommercelib.features.checkout.payment.PaymentMethodHeaderDisplayModel;
import com.disney.commerce.hkdlcommercelib.features.checkout.payment.PaymentMethodListComposableKt;
import com.disney.commerce.hkdlcommercelib.features.checkout.payment.entity.PaymentProfileDisplayModel;
import com.disney.commerce.hkdlcommercelib.features.checkout.payment.webview.WebPaymentActivity;
import com.disney.commerce.hkdlcommercelib.features.checkout.recommended.compose.RecommendedListKt;
import com.disney.commerce.hkdlcommercelib.features.checkout.recommended.displaymodel.RecommendedListDisplayModel;
import com.disney.commerce.hkdlcommercelib.features.linktable.LinkTableComposableKt;
import com.disney.commerce.hkdlcommercelib.features.linktable.LinkTableDisplayModel;
import com.disney.commerce.hkdlcommercelib.features.linktable.LinkTableUiState;
import com.disney.commerce.hkdlcommercelib.features.linktable.LinkTableViewModel;
import com.disney.commerce.hkdlcommercelib.features.linktable.RouteToScannerRegexData;
import com.disney.commerce.hkdlcommercelib.features.membership.presentation.DiscountType;
import com.disney.commerce.hkdlcommercelib.features.membership.presentation.MembershipRoute;
import com.disney.commerce.hkdlcommercelib.features.membership.presentation.MembershipViewModel;
import com.disney.commerce.hkdlcommercelib.features.oneplatform.list.route.ProductDetailRoute;
import com.disney.commerce.hkdlcommercelib.features.scanner.ScannerTicketRoute;
import com.disney.commerce.hkdlcommercelib.features.voucher.VoucherFragmentV2;
import com.disney.commerce.hkdlcommercelib.features.voucher.VoucherRoute;
import com.disney.commerce.hkdlcommercelib.features.voucher.VoucherViewModelV2;
import com.disney.commerce.hkdlcommercelib.models.responses.WebPaymentMessage;
import com.disney.commerce.hkdlcommercelib.route.BaseRouter;
import com.disney.commerce.hkdlcommercelib.view.TextFieldDisplayModel;
import com.disney.commerce.hkdlcommercelib.view.TextFieldView;
import com.disney.commerce.hkdlcommercelib.view.WaitTimeBannerDisplayModel;
import com.disney.commerce.hkdlcommercelib.view.WaitTimeBannerKt;
import com.disney.commerce.hkdlcommercelib.view.genericpopup.GenericPopUpDialogDisplayModel;
import com.disney.commerce.hkdlcommercelib.view.genericpopup.GenericPopUpDialogFragment;
import com.disney.hkdlcore.data.datasource.entity.CustomError;
import com.disney.hkdlcore.databinding.EmptyViewBinding;
import com.disney.hkdlcore.domain.entity.MaintenanceDomain;
import com.disney.hkdlcore.extensions.LoadingXKt;
import com.disney.hkdlcore.extensions.MarginDecoration;
import com.disney.hkdlcore.extensions.ViewKt;
import com.disney.hkdlcore.models.ui.EmptyStatus;
import com.disney.hkdlcore.networks.HKDLCoreApiErrorHelper;
import com.disney.hkdlcore.views.bases.HKDLBaseFragment;
import com.disney.hkdlcore.views.bases.route.ErrorRoute;
import com.disney.hkdlcore.views.components.HKDLToolbar;
import com.disney.hkdlcore.views.components.NavbarType;
import com.disney.hkdlcore.views.loading.LoadingState;
import com.disney.hkdlcore.views.maintenance.MaintenanceActivity;
import com.disney.hkdlcore.views.textIconList.TextIconListFragment;
import com.disney.hkdlcore.views.textIconList.TextIconListRoute;
import com.disney.hkdlcore.views.textInstruction.TextInstructionRoute;
import com.disney.hkdlprofile.LightBoxNavigationEntry;
import com.disney.hkdlprofile.login.views.SignInActivity;
import com.disney.hkdlprofile.model.HKDLUserProfile;
import com.disney.hkdluilib.view.icontitle.IconTitleDisplayModel;
import com.disney.hkdluilib.view.icontitle.IconTitleKt;
import com.disney.hkdluilib.view.imagestyletextlayout.ImageStyleTextLayout;
import com.disney.hkdluilib.view.imagestyletextlayout.ImageStyleTextLayoutDisplayModel;
import com.disney.hkdluilib.view.labelcontent.LabelContentListDisplayModel;
import com.disney.hkdluilib.view.labelcontent.LabelContentListView;
import com.disney.hkdluilib.view.noticebar.NoticeBar;
import com.disney.hkdluilib.view.noticebar.NoticeBarDisplayModel;
import com.disney.hkdluilib.view.optionpickerrevamp.OptionPickerAccessibility;
import com.disney.hkdluilib.view.optionpickerrevamp.OptionPickerComposeDisplayModel;
import com.disney.hkdluilib.view.optionpickerrevamp.OptionPickerKt;
import com.disney.hkdluilib.view.selectorrow.CircleOptionSelectorRowComposeDisplayModel;
import com.disney.hkdluilib.view.selectorrow.SelectorRowKt;
import com.disney.hkdluilib.view.textbutton.TextIconButton;
import com.disney.hkdluilib.view.textbutton.TextIconButtonDisplayModel;
import com.disney.wdpro.support.views.HyperionButton;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.androidx.navigation.NavigationController;
import g1.af;
import g1.k7;
import g3.z2;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import k1.n3;
import k1.q3;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlinx.coroutines.flow.StateFlow;
import o0.i3;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u0017\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0013\u0010\u000f\u001a\u00020\u0005*\u00020\u0002H\u0017¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u000f\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0016\u0010\u0004J\u000f\u0010\u0017\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0017\u0010\u0004J\u000f\u0010\u0018\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0018\u0010\u0004J\u000f\u0010\u0019\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0019\u0010\u0004J\u001f\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\fH\u0016¢\u0006\u0004\b#\u0010\u000eR\u001b\u0010)\u001a\u00020$8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u001b\u0010/\u001a\u00020*8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u001b\u00104\u001a\u0002008BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b1\u0010,\u001a\u0004\b2\u00103R\u001b\u00109\u001a\u0002058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b6\u0010,\u001a\u0004\b7\u00108R\u001b\u0010>\u001a\u00020:8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b;\u0010,\u001a\u0004\b<\u0010=R\u001b\u0010C\u001a\u00020?8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b@\u0010,\u001a\u0004\bA\u0010BR\u0018\u0010E\u001a\u0004\u0018\u00010D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0018\u0010G\u001a\u0004\u0018\u00010D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010FR\u0018\u0010H\u001a\u0004\u0018\u00010D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010FR\"\u0010L\u001a\u0010\u0012\f\u0012\n K*\u0004\u0018\u00010J0J0I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010M¨\u0006P²\u0006\u000e\u0010O\u001a\u0004\u0018\u00010N8\nX\u008a\u0084\u0002"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/checkout/CheckoutFragment;", "Lcom/disney/hkdlcore/views/bases/HKDLBaseFragment;", "Lcom/disney/commerce/hkdlcommercelib/databinding/CommerceCheckoutBinding;", "<init>", "()V", C4Constants.LogDomain.DEFAULT, "openSignIn", "hideKeyboard", "Landroid/view/LayoutInflater;", "layoutInflater", "createViewBinding", "(Landroid/view/LayoutInflater;)Lcom/disney/commerce/hkdlcommercelib/databinding/CommerceCheckoutBinding;", C4Constants.LogDomain.DEFAULT, "getAnalyticsPageName", "()Ljava/lang/String;", "onViewCreated", "(Lcom/disney/commerce/hkdlcommercelib/databinding/CommerceCheckoutBinding;)V", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "(Landroid/view/View;Landroid/os/Bundle;)V", "onStart", "onPause", "onResume", "onDestroy", "Landroidx/activity/result/ActivityResult;", "result", C4Constants.LogDomain.DEFAULT, "requestCode", "onIntentLauncherResult", "(Landroidx/activity/result/ActivityResult;I)V", "Lcom/disney/hkdlcore/domain/entity/MaintenanceDomain;", "maintenanceDomainIfRequired", "()Lcom/disney/hkdlcore/domain/entity/MaintenanceDomain;", "maintenanceTitle", "Lcom/disney/commerce/hkdlcommercelib/features/checkout/CheckoutFragmentArgs;", "args$delegate", "Landroidx/navigation/z;", "getArgs", "()Lcom/disney/commerce/hkdlcommercelib/features/checkout/CheckoutFragmentArgs;", "args", "Lcom/disney/commerce/hkdlcommercelib/features/checkout/CheckOutViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/disney/commerce/hkdlcommercelib/features/checkout/CheckOutViewModel;", "viewModel", "Lcom/disney/commerce/hkdlcommercelib/domain/viewmodel/ProductViewModel;", "_productViewModel$delegate", "get_productViewModel", "()Lcom/disney/commerce/hkdlcommercelib/domain/viewmodel/ProductViewModel;", "_productViewModel", "Lcom/disney/commerce/hkdlcommercelib/domain/viewmodel/PaymentProfileViewModel;", "_paymentProfileViewModel$delegate", "get_paymentProfileViewModel", "()Lcom/disney/commerce/hkdlcommercelib/domain/viewmodel/PaymentProfileViewModel;", "_paymentProfileViewModel", "Lcom/disney/commerce/hkdlcommercelib/features/linktable/LinkTableViewModel;", "linkTableViewModel$delegate", "getLinkTableViewModel", "()Lcom/disney/commerce/hkdlcommercelib/features/linktable/LinkTableViewModel;", "linkTableViewModel", "Lcom/disney/commerce/hkdlcommercelib/route/BaseRouter;", "router$delegate", "getRouter", "()Lcom/disney/commerce/hkdlcommercelib/route/BaseRouter;", "router", "Lcom/disney/commerce/hkdlcommercelib/features/checkout/CheckoutItemAdapter;", "updatedItemAdapter", "Lcom/disney/commerce/hkdlcommercelib/features/checkout/CheckoutItemAdapter;", "availableItemAdapter", "unavailableItemAdapter", "Lg/b;", "Landroid/content/Intent;", "kotlin.jvm.PlatformType", "paymentActivityResult", "Lg/b;", "Lcom/disney/commerce/hkdlcommercelib/features/checkout/payment/entity/PaymentProfileDisplayModel;", "paymentSectionDisplayModel", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Instrumented
@SourceDebugExtension({"SMAP\nCheckoutFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CheckoutFragment.kt\ncom/disney/commerce/hkdlcommercelib/features/checkout/CheckoutFragment\n+ 2 FragmentNavArgsLazy.kt\nandroidx/navigation/fragment/FragmentNavArgsLazyKt\n+ 3 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 4 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,1513:1\n42#2,3:1514\n172#3,9:1517\n172#3,9:1526\n172#3,9:1535\n257#4,2:1544\n*S KotlinDebug\n*F\n+ 1 CheckoutFragment.kt\ncom/disney/commerce/hkdlcommercelib/features/checkout/CheckoutFragment\n*L\n121#1:1514,3\n137#1:1517,9\n138#1:1526,9\n140#1:1535,9\n1454#1:1544,2\n*E\n"})
public final class CheckoutFragment extends HKDLBaseFragment<CommerceCheckoutBinding> {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: _paymentProfileViewModel$delegate, reason: from kotlin metadata */
    private final Lazy _paymentProfileViewModel;

    /* JADX INFO: renamed from: _productViewModel$delegate, reason: from kotlin metadata */
    private final Lazy _productViewModel;

    /* JADX INFO: renamed from: linkTableViewModel$delegate, reason: from kotlin metadata */
    private final Lazy linkTableViewModel;
    private final g.b<Intent> paymentActivityResult;

    /* JADX INFO: renamed from: args$delegate, reason: from kotlin metadata */
    private final androidx.navigation.z args = new androidx.navigation.z(Reflection.getOrCreateKotlinClass(CheckoutFragmentArgs.class), new Function0<Bundle>() { // from class: com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$special$$inlined$navArgs$1
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Bundle m152invoke() {
            Bundle arguments = this.getArguments();
            if (arguments != null) {
                return arguments;
            }
            throw new IllegalStateException("Fragment " + this + " has null arguments");
        }
    });

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel = LazyKt.lazy(new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.checkout.o
        public final Object invoke() {
            return CheckoutFragment.viewModel_delegate$lambda$0(this.a);
        }
    });

    /* JADX INFO: renamed from: router$delegate, reason: from kotlin metadata */
    private final Lazy router = LazyKt.lazy(new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.checkout.r
        public final Object invoke() {
            return CheckoutFragment.router_delegate$lambda$0();
        }
    });
    private CheckoutItemAdapter updatedItemAdapter = new CheckoutItemAdapter(null, null, null, null, 15, null);
    private CheckoutItemAdapter availableItemAdapter = new CheckoutItemAdapter(null, null, null, null, 15, null);
    private CheckoutItemAdapter unavailableItemAdapter = new CheckoutItemAdapter(null, null, null, null, 15, null);

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onStart$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onStart$1", f = "CheckoutFragment.kt", i = {}, l = {1434}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int label;

        /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onStart$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012*\u0010\u0002\u001a&\u0012\u0004\u0012\u00020\u0004\u0012\u001c\u0012\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00060\u00050\u0003H\n"}, d2 = {"<anonymous>", C4Constants.LogDomain.DEFAULT, "<destruct>", "Lkotlin/Pair;", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "Lkotlin/Triple;"}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onStart$1$1", f = "CheckoutFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class C00341 extends SuspendLambda implements Function2<Pair<? extends String, ? extends List<? extends Triple<? extends String, ? extends String, ? extends String>>>, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ CheckoutFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00341(CheckoutFragment checkoutFragment, Continuation<? super C00341> continuation) {
                super(2, continuation);
                this.this$0 = checkoutFragment;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C00341 c00341 = new C00341(this.this$0, continuation);
                c00341.L$0 = obj;
                return c00341;
            }

            public final Object invokeSuspend(Object obj) {
                Pair pair = (Pair) this.L$0;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                new CheckoutFragmentRouter().route(androidx.navigation.fragment.c.a(this.this$0), new TextIconListRoute((String) pair.component1(), TextIconListFragment.INSTANCE.getTitleContentArgValue((List) pair.component2()), MaintenanceDomain.COMMERCE.getDomainName()));
                return Unit.INSTANCE;
            }

            public final Object invoke(Pair<String, ? extends List<Triple<String, String, String>>> pair, Continuation<? super Unit> continuation) {
                return create(pair, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CheckoutFragment.this.new AnonymousClass1(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ln0.i<Pair<String, List<Triple<String, String, String>>>> routeToTextIconListPageEvent = CheckoutFragment.this.getViewModel().getRouteToTextIconListPageEvent();
                C00341 c00341 = new C00341(CheckoutFragment.this, null);
                this.label = 1;
                if (ln0.k.l(routeToTextIconListPageEvent, c00341, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$30, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$30", f = "CheckoutFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass30 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ CommerceCheckoutBinding $this_onViewCreated;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$30$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$30$1", f = "CheckoutFragment.kt", i = {}, l = {471}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class AnonymousClass1 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ CheckoutFragment this$0;

            /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$30$1$1, reason: invalid class name and collision with other inner class name */
            @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", C4Constants.LogDomain.DEFAULT, "it"}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
            @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$30$1$1", f = "CheckoutFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            static final class C00351 extends SuspendLambda implements Function2<Unit, Continuation<? super Unit>, Object> {
                int label;
                final /* synthetic */ CheckoutFragment this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C00351(CheckoutFragment checkoutFragment, Continuation<? super C00351> continuation) {
                    super(2, continuation);
                    this.this$0 = checkoutFragment;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C00351(this.this$0, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    NestedScrollView nestedScrollView = this.this$0.getBinding().nsv;
                    Intrinsics.checkNotNullExpressionValue(nestedScrollView, "nsv");
                    ComposeView composeView = this.this$0.getBinding().serveMethod;
                    Intrinsics.checkNotNullExpressionValue(composeView, "serveMethod");
                    ViewXKt.smoothScrollToTopOfView(nestedScrollView, composeView);
                    return Unit.INSTANCE;
                }

                public final Object invoke(Unit unit, Continuation<? super Unit> continuation) {
                    return create(unit, continuation).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(CheckoutFragment checkoutFragment, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = checkoutFragment;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    ln0.i<Unit> scrollToServeMethodEvent = this.this$0.getViewModel().getScrollToServeMethodEvent();
                    C00351 c00351 = new C00351(this.this$0, null);
                    this.label = 1;
                    if (ln0.k.l(scrollToServeMethodEvent, c00351, this) == coroutine_suspended) {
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

        /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$30$10, reason: invalid class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$30$10", f = "CheckoutFragment.kt", i = {}, l = {577}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class AnonymousClass10 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
            final /* synthetic */ CommerceCheckoutBinding $this_onViewCreated;
            int label;
            final /* synthetic */ CheckoutFragment this$0;

            /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$30$10$1, reason: invalid class name */
            @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", C4Constants.LogDomain.DEFAULT, "it", "Lcom/disney/hkdlcore/views/loading/LoadingState;"}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
            @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$30$10$1", f = "CheckoutFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            @SourceDebugExtension({"SMAP\nCheckoutFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CheckoutFragment.kt\ncom/disney/commerce/hkdlcommercelib/features/checkout/CheckoutFragment$onViewCreated$30$10$1\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,1513:1\n257#2,2:1514\n257#2,2:1516\n*S KotlinDebug\n*F\n+ 1 CheckoutFragment.kt\ncom/disney/commerce/hkdlcommercelib/features/checkout/CheckoutFragment$onViewCreated$30$10$1\n*L\n581#1:1514,2\n582#1:1516,2\n*E\n"})
            static final class AnonymousClass1 extends SuspendLambda implements Function2<LoadingState, Continuation<? super Unit>, Object> {
                final /* synthetic */ CommerceCheckoutBinding $this_onViewCreated;
                /* synthetic */ Object L$0;
                int label;
                final /* synthetic */ CheckoutFragment this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass1(CheckoutFragment checkoutFragment, CommerceCheckoutBinding commerceCheckoutBinding, Continuation<? super AnonymousClass1> continuation) {
                    super(2, continuation);
                    this.this$0 = checkoutFragment;
                    this.$this_onViewCreated = commerceCheckoutBinding;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$this_onViewCreated, continuation);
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
                    if (loadingState instanceof LoadingState.Completed) {
                        NestedScrollView nestedScrollView = this.$this_onViewCreated.nsv;
                        Intrinsics.checkNotNullExpressionValue(nestedScrollView, "nsv");
                        nestedScrollView.setVisibility(0);
                        LinearLayout linearLayout = this.$this_onViewCreated.stickyBottomContainer;
                        Intrinsics.checkNotNullExpressionValue(linearLayout, "stickyBottomContainer");
                        linearLayout.setVisibility(0);
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass10(CheckoutFragment checkoutFragment, CommerceCheckoutBinding commerceCheckoutBinding, Continuation<? super AnonymousClass10> continuation) {
                super(2, continuation);
                this.this$0 = checkoutFragment;
                this.$this_onViewCreated = commerceCheckoutBinding;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass10(this.this$0, this.$this_onViewCreated, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    StateFlow<LoadingState> loadingState = this.this$0.getViewModel().getLoadingState();
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$this_onViewCreated, null);
                    this.label = 1;
                    if (ln0.k.l(loadingState, anonymousClass1, this) == coroutine_suspended) {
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

        /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$30$11, reason: invalid class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$30$11", f = "CheckoutFragment.kt", i = {}, l = {588}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class AnonymousClass11 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ CheckoutFragment this$0;

            /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$30$11$1, reason: invalid class name */
            @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", C4Constants.LogDomain.DEFAULT, "it"}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
            @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$30$11$1", f = "CheckoutFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            static final class AnonymousClass1 extends SuspendLambda implements Function2<Unit, Continuation<? super Unit>, Object> {
                int label;
                final /* synthetic */ CheckoutFragment this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass1(CheckoutFragment checkoutFragment, Continuation<? super AnonymousClass1> continuation) {
                    super(2, continuation);
                    this.this$0 = checkoutFragment;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new AnonymousClass1(this.this$0, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    if (ViewXKt.isFragmentInBackStack(androidx.navigation.fragment.c.a(this.this$0), R.id.OnePlatformListFragment)) {
                        androidx.navigation.fragment.c.a(this.this$0).T(R.id.OnePlatformListFragment, false);
                    }
                    return Unit.INSTANCE;
                }

                public final Object invoke(Unit unit, Continuation<? super Unit> continuation) {
                    return create(unit, continuation).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass11(CheckoutFragment checkoutFragment, Continuation<? super AnonymousClass11> continuation) {
                super(2, continuation);
                this.this$0 = checkoutFragment;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass11(this.this$0, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    ln0.i<Unit> backEvent = this.this$0.getViewModel().getBackEvent();
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, null);
                    this.label = 1;
                    if (ln0.k.l(backEvent, anonymousClass1, this) == coroutine_suspended) {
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

        /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$30$12, reason: invalid class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$30$12", f = "CheckoutFragment.kt", i = {}, l = {599}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class AnonymousClass12 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ CheckoutFragment this$0;

            /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$30$12$1, reason: invalid class name */
            @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", C4Constants.LogDomain.DEFAULT, "it", "Lcom/disney/commerce/hkdlcommercelib/view/genericpopup/GenericPopUpDialogDisplayModel;"}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
            @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$30$12$1", f = "CheckoutFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            static final class AnonymousClass1 extends SuspendLambda implements Function2<GenericPopUpDialogDisplayModel, Continuation<? super Unit>, Object> {
                /* synthetic */ Object L$0;
                int label;
                final /* synthetic */ CheckoutFragment this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass1(CheckoutFragment checkoutFragment, Continuation<? super AnonymousClass1> continuation) {
                    super(2, continuation);
                    this.this$0 = checkoutFragment;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
                    anonymousClass1.L$0 = obj;
                    return anonymousClass1;
                }

                public final Object invoke(GenericPopUpDialogDisplayModel genericPopUpDialogDisplayModel, Continuation<? super Unit> continuation) {
                    return create(genericPopUpDialogDisplayModel, continuation).invokeSuspend(Unit.INSTANCE);
                }

                public final Object invokeSuspend(Object obj) {
                    GenericPopUpDialogDisplayModel genericPopUpDialogDisplayModel = (GenericPopUpDialogDisplayModel) this.L$0;
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    GenericPopUpDialogFragment.INSTANCE.newInstance(CheckOutViewModel.REQUEST_KEY_CHECK_OUT_POP_UP, genericPopUpDialogDisplayModel).show(this.this$0.getParentFragmentManager(), (String) null);
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass12(CheckoutFragment checkoutFragment, Continuation<? super AnonymousClass12> continuation) {
                super(2, continuation);
                this.this$0 = checkoutFragment;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass12(this.this$0, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    ln0.i<GenericPopUpDialogDisplayModel> showPopUpDialogEvent = this.this$0.getViewModel().getShowPopUpDialogEvent();
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, null);
                    this.label = 1;
                    if (ln0.k.l(showPopUpDialogEvent, anonymousClass1, this) == coroutine_suspended) {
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

        /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$30$13, reason: invalid class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$30$13", f = "CheckoutFragment.kt", i = {}, l = {608}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class AnonymousClass13 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ CheckoutFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass13(CheckoutFragment checkoutFragment, Continuation<? super AnonymousClass13> continuation) {
                super(2, continuation);
                this.this$0 = checkoutFragment;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass13(this.this$0, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    ln0.i<WebPaymentPrerequisite> routeToWebPayment = this.this$0.getViewModel().getRouteToWebPayment();
                    final CheckoutFragment checkoutFragment = this.this$0;
                    ln0.j jVar = new ln0.j() { // from class: com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment.onViewCreated.30.13.1
                        public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                            return emit((WebPaymentPrerequisite) obj2, (Continuation<? super Unit>) continuation);
                        }

                        public final Object emit(WebPaymentPrerequisite webPaymentPrerequisite, Continuation<? super Unit> continuation) {
                            String orderId = webPaymentPrerequisite.getOrderId();
                            String paymentMethod = webPaymentPrerequisite.getPaymentMethod();
                            Intent intent = new Intent(checkoutFragment.getContext(), (Class<?>) WebPaymentActivity.class);
                            intent.putExtra(WebPaymentActivity.INTENT_KEY_ORDER_ID, orderId);
                            intent.putExtra(WebPaymentActivity.INTENT_KEY_PAYMENT_METHOD, paymentMethod);
                            checkoutFragment.paymentActivityResult.a(intent);
                            return Unit.INSTANCE;
                        }
                    };
                    this.label = 1;
                    if (routeToWebPayment.collect(jVar, this) == coroutine_suspended) {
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

        /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$30$14, reason: invalid class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$30$14", f = "CheckoutFragment.kt", i = {}, l = {617}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class AnonymousClass14 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ CheckoutFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass14(CheckoutFragment checkoutFragment, Continuation<? super AnonymousClass14> continuation) {
                super(2, continuation);
                this.this$0 = checkoutFragment;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass14(this.this$0, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    ln0.i<Unit> hideKeyboard = this.this$0.getViewModel().getHideKeyboard();
                    final CheckoutFragment checkoutFragment = this.this$0;
                    ln0.j jVar = new ln0.j() { // from class: com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment.onViewCreated.30.14.1
                        public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                            return emit((Unit) obj2, (Continuation<? super Unit>) continuation);
                        }

                        public final Object emit(Unit unit, Continuation<? super Unit> continuation) {
                            checkoutFragment.hideKeyboard();
                            return Unit.INSTANCE;
                        }
                    };
                    this.label = 1;
                    if (hideKeyboard.collect(jVar, this) == coroutine_suspended) {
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

        /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$30$15, reason: invalid class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$30$15", f = "CheckoutFragment.kt", i = {}, l = {624}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class AnonymousClass15 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ CheckoutFragment this$0;

            /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$30$15$1, reason: invalid class name */
            @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", C4Constants.LogDomain.DEFAULT, "it", "Lcom/disney/commerce/hkdlcommercelib/features/linktable/LinkTableUiState;"}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
            @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$30$15$1", f = "CheckoutFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            static final class AnonymousClass1 extends SuspendLambda implements Function2<LinkTableUiState, Continuation<? super Unit>, Object> {
                /* synthetic */ Object L$0;
                int label;
                final /* synthetic */ CheckoutFragment this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass1(CheckoutFragment checkoutFragment, Continuation<? super AnonymousClass1> continuation) {
                    super(2, continuation);
                    this.this$0 = checkoutFragment;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
                    anonymousClass1.L$0 = obj;
                    return anonymousClass1;
                }

                public final Object invoke(LinkTableUiState linkTableUiState, Continuation<? super Unit> continuation) {
                    return create(linkTableUiState, continuation).invokeSuspend(Unit.INSTANCE);
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
                    LinkTableUiState linkTableUiState = (LinkTableUiState) this.L$0;
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    if (linkTableUiState instanceof LinkTableUiState.Linked) {
                        this.this$0.getViewModel().updateTableNumber(((LinkTableUiState.Linked) linkTableUiState).getTableNumber());
                    } else {
                        if (!(linkTableUiState instanceof LinkTableUiState.PendingToLink)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        this.this$0.getViewModel().updateTableNumber(null);
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass15(CheckoutFragment checkoutFragment, Continuation<? super AnonymousClass15> continuation) {
                super(2, continuation);
                this.this$0 = checkoutFragment;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass15(this.this$0, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    StateFlow<LinkTableUiState> linkTableUiState = this.this$0.getLinkTableViewModel().getLinkTableUiState();
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, null);
                    this.label = 1;
                    if (ln0.k.l(linkTableUiState, anonymousClass1, this) == coroutine_suspended) {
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

        /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$30$16, reason: invalid class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$30$16", f = "CheckoutFragment.kt", i = {}, l = {635}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class AnonymousClass16 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ CheckoutFragment this$0;

            /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$30$16$1, reason: invalid class name */
            @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", C4Constants.LogDomain.DEFAULT, "it"}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
            @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$30$16$1", f = "CheckoutFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            static final class AnonymousClass1 extends SuspendLambda implements Function2<Unit, Continuation<? super Unit>, Object> {
                int label;
                final /* synthetic */ CheckoutFragment this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass1(CheckoutFragment checkoutFragment, Continuation<? super AnonymousClass1> continuation) {
                    super(2, continuation);
                    this.this$0 = checkoutFragment;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new AnonymousClass1(this.this$0, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    this.this$0.getLinkTableViewModel().clearTableNumber();
                    return Unit.INSTANCE;
                }

                public final Object invoke(Unit unit, Continuation<? super Unit> continuation) {
                    return create(unit, continuation).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass16(CheckoutFragment checkoutFragment, Continuation<? super AnonymousClass16> continuation) {
                super(2, continuation);
                this.this$0 = checkoutFragment;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass16(this.this$0, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    ln0.i<Unit> clearLinkedTableNumberEvent = this.this$0.getViewModel().getClearLinkedTableNumberEvent();
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, null);
                    this.label = 1;
                    if (ln0.k.l(clearLinkedTableNumberEvent, anonymousClass1, this) == coroutine_suspended) {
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

        /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$30$2, reason: invalid class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$30$2", f = "CheckoutFragment.kt", i = {}, l = {477}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class AnonymousClass2 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ CheckoutFragment this$0;

            /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$30$2$1, reason: invalid class name */
            @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", C4Constants.LogDomain.DEFAULT, "it"}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
            @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$30$2$1", f = "CheckoutFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            static final class AnonymousClass1 extends SuspendLambda implements Function2<Unit, Continuation<? super Unit>, Object> {
                int label;
                final /* synthetic */ CheckoutFragment this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass1(CheckoutFragment checkoutFragment, Continuation<? super AnonymousClass1> continuation) {
                    super(2, continuation);
                    this.this$0 = checkoutFragment;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new AnonymousClass1(this.this$0, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    this.this$0.getLinkTableViewModel().showAlert();
                    NestedScrollView nestedScrollView = this.this$0.getBinding().nsv;
                    Intrinsics.checkNotNullExpressionValue(nestedScrollView, "nsv");
                    ComposeView composeView = this.this$0.getBinding().linkTableSection;
                    Intrinsics.checkNotNullExpressionValue(composeView, "linkTableSection");
                    ViewXKt.smoothScrollToTopOfView(nestedScrollView, composeView);
                    return Unit.INSTANCE;
                }

                public final Object invoke(Unit unit, Continuation<? super Unit> continuation) {
                    return create(unit, continuation).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass2(CheckoutFragment checkoutFragment, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.this$0 = checkoutFragment;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass2(this.this$0, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    ln0.i<Unit> scrollToLinkTableEvent = this.this$0.getViewModel().getScrollToLinkTableEvent();
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, null);
                    this.label = 1;
                    if (ln0.k.l(scrollToLinkTableEvent, anonymousClass1, this) == coroutine_suspended) {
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

        /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$30$3, reason: invalid class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$30$3", f = "CheckoutFragment.kt", i = {}, l = {483}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class AnonymousClass3 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ CheckoutFragment this$0;

            /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$30$3$1, reason: invalid class name */
            @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", C4Constants.LogDomain.DEFAULT, "url", C4Constants.LogDomain.DEFAULT}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
            @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$30$3$1", f = "CheckoutFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            static final class AnonymousClass1 extends SuspendLambda implements Function2<String, Continuation<? super Unit>, Object> {
                /* synthetic */ Object L$0;
                int label;
                final /* synthetic */ CheckoutFragment this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass1(CheckoutFragment checkoutFragment, Continuation<? super AnonymousClass1> continuation) {
                    super(2, continuation);
                    this.this$0 = checkoutFragment;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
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
                    this.this$0.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
                    return Unit.INSTANCE;
                }

                public final Object invoke(String str, Continuation<? super Unit> continuation) {
                    return create(str, continuation).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass3(CheckoutFragment checkoutFragment, Continuation<? super AnonymousClass3> continuation) {
                super(2, continuation);
                this.this$0 = checkoutFragment;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass3(this.this$0, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    ln0.i<String> routeToExternalBrowserEvent = this.this$0.getViewModel().getRouteToExternalBrowserEvent();
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, null);
                    this.label = 1;
                    if (ln0.k.l(routeToExternalBrowserEvent, anonymousClass1, this) == coroutine_suspended) {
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

        /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$30$4, reason: invalid class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$30$4", f = "CheckoutFragment.kt", i = {0}, l = {488}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"}, v = 1)
        static final class AnonymousClass4 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ CheckoutFragment this$0;

            /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$30$4$1, reason: invalid class name */
            @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", C4Constants.LogDomain.DEFAULT, WebPaymentActivity.INTENT_KEY_ORDER_ID, C4Constants.LogDomain.DEFAULT}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
            @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$30$4$1", f = "CheckoutFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            @SourceDebugExtension({"SMAP\nCheckoutFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CheckoutFragment.kt\ncom/disney/commerce/hkdlcommercelib/features/checkout/CheckoutFragment$onViewCreated$30$4$1\n+ 2 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,1513:1\n29#2:1514\n*S KotlinDebug\n*F\n+ 1 CheckoutFragment.kt\ncom/disney/commerce/hkdlcommercelib/features/checkout/CheckoutFragment$onViewCreated$30$4$1\n*L\n499#1:1514\n*E\n"})
            static final class AnonymousClass1 extends SuspendLambda implements Function2<String, Continuation<? super Unit>, Object> {
                final /* synthetic */ kotlinx.coroutines.p0 $$this$launch;
                /* synthetic */ Object L$0;
                int label;
                final /* synthetic */ CheckoutFragment this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass1(kotlinx.coroutines.p0 p0Var, CheckoutFragment checkoutFragment, Continuation<? super AnonymousClass1> continuation) {
                    super(2, continuation);
                    this.$$this$launch = p0Var;
                    this.this$0 = checkoutFragment;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$$this$launch, this.this$0, continuation);
                    anonymousClass1.L$0 = obj;
                    return anonymousClass1;
                }

                public final Object invokeSuspend(Object obj) {
                    Object obj2;
                    String str = (String) this.L$0;
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    CheckoutFragment checkoutFragment = this.this$0;
                    try {
                        Result.Companion companion = Result.Companion;
                        androidx.navigation.n0 n0VarA = androidx.navigation.fragment.c.a(checkoutFragment);
                        n0VarA.T(n0VarA.w().P(), false);
                        Intent intent = new Intent("android.intent.action.VIEW");
                        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                        String str2 = String.format(CommerceConstants.DEEPLINK_ORDER_HISTORY_DETAIL, Arrays.copyOf(new Object[]{str}, 1));
                        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                        intent.setData(Uri.parse(str2));
                        checkoutFragment.startActivity(intent);
                        obj2 = Result.constructor-impl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.Companion;
                        obj2 = Result.constructor-impl(ResultKt.createFailure(th));
                    }
                    Throwable th2 = Result.exceptionOrNull-impl(obj2);
                    if (th2 != null) {
                        th2.getMessage();
                    }
                    return Unit.INSTANCE;
                }

                public final Object invoke(String str, Continuation<? super Unit> continuation) {
                    return create(str, continuation).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass4(CheckoutFragment checkoutFragment, Continuation<? super AnonymousClass4> continuation) {
                super(2, continuation);
                this.this$0 = checkoutFragment;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass4 anonymousClass4 = new AnonymousClass4(this.this$0, continuation);
                anonymousClass4.L$0 = obj;
                return anonymousClass4;
            }

            public final Object invokeSuspend(Object obj) {
                kotlinx.coroutines.p0 p0Var = (kotlinx.coroutines.p0) this.L$0;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    ln0.i<String> routeToOrderHistoryDetailEvent = this.this$0.getViewModel().getRouteToOrderHistoryDetailEvent();
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(p0Var, this.this$0, null);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                    this.label = 1;
                    if (ln0.k.l(routeToOrderHistoryDetailEvent, anonymousClass1, this) == coroutine_suspended) {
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

        /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$30$5, reason: invalid class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$30$5", f = "CheckoutFragment.kt", i = {}, l = {509}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class AnonymousClass5 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ CheckoutFragment this$0;

            /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$30$5$1, reason: invalid class name */
            @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", C4Constants.LogDomain.DEFAULT, "it", C4Constants.LogDomain.DEFAULT}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
            @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$30$5$1", f = "CheckoutFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            static final class AnonymousClass1 extends SuspendLambda implements Function2<String, Continuation<? super Unit>, Object> {
                /* synthetic */ Object L$0;
                int label;
                final /* synthetic */ CheckoutFragment this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass1(CheckoutFragment checkoutFragment, Continuation<? super AnonymousClass1> continuation) {
                    super(2, continuation);
                    this.this$0 = checkoutFragment;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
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
                    new CheckoutFragmentRouter().route(androidx.navigation.fragment.c.a(this.this$0), new VoucherRoute(str, ((List) this.this$0.get_productViewModel().getStoredVoucher().getValue()).isEmpty(), VoucherFragmentV2.BUNDLE_VALUE_ENTRY_POINT_CHECKOUT));
                    return Unit.INSTANCE;
                }

                public final Object invoke(String str, Continuation<? super Unit> continuation) {
                    return create(str, continuation).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass5(CheckoutFragment checkoutFragment, Continuation<? super AnonymousClass5> continuation) {
                super(2, continuation);
                this.this$0 = checkoutFragment;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass5(this.this$0, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    ln0.i<String> routeToVoucherEvent = this.this$0.getViewModel().getRouteToVoucherEvent();
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, null);
                    this.label = 1;
                    if (ln0.k.l(routeToVoucherEvent, anonymousClass1, this) == coroutine_suspended) {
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

        /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$30$6, reason: invalid class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$30$6", f = "CheckoutFragment.kt", i = {}, l = {520}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class AnonymousClass6 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ CheckoutFragment this$0;

            /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$30$6$1, reason: invalid class name */
            @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\n"}, d2 = {"<anonymous>", C4Constants.LogDomain.DEFAULT, "<destruct>", "Lkotlin/Pair;", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
            @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$30$6$1", f = "CheckoutFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            static final class AnonymousClass1 extends SuspendLambda implements Function2<Pair<? extends String, ? extends Boolean>, Continuation<? super Unit>, Object> {
                /* synthetic */ Object L$0;
                int label;
                final /* synthetic */ CheckoutFragment this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass1(CheckoutFragment checkoutFragment, Continuation<? super AnonymousClass1> continuation) {
                    super(2, continuation);
                    this.this$0 = checkoutFragment;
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
                    new CheckoutFragmentRouter().route(androidx.navigation.fragment.c.a(this.this$0), new MembershipRoute((String) pair.component1(), ((Boolean) pair.component2()).booleanValue()));
                    return Unit.INSTANCE;
                }

                public final Object invoke(Pair<String, Boolean> pair, Continuation<? super Unit> continuation) {
                    return create(pair, continuation).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass6(CheckoutFragment checkoutFragment, Continuation<? super AnonymousClass6> continuation) {
                super(2, continuation);
                this.this$0 = checkoutFragment;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass6(this.this$0, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    ln0.i<Pair<String, Boolean>> routeToMembershipEvent = this.this$0.getViewModel().getRouteToMembershipEvent();
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, null);
                    this.label = 1;
                    if (ln0.k.l(routeToMembershipEvent, anonymousClass1, this) == coroutine_suspended) {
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

        /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$30$7, reason: invalid class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$30$7", f = "CheckoutFragment.kt", i = {}, l = {532}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class AnonymousClass7 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ CheckoutFragment this$0;

            /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$30$7$1, reason: invalid class name */
            @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", C4Constants.LogDomain.DEFAULT, "userProfile", "Lcom/disney/hkdlprofile/model/HKDLUserProfile;"}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
            @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$30$7$1", f = "CheckoutFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            static final class AnonymousClass1 extends SuspendLambda implements Function2<HKDLUserProfile, Continuation<? super Unit>, Object> {
                /* synthetic */ Object L$0;
                int label;
                final /* synthetic */ CheckoutFragment this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass1(CheckoutFragment checkoutFragment, Continuation<? super AnonymousClass1> continuation) {
                    super(2, continuation);
                    this.this$0 = checkoutFragment;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final void invokeSuspend$lambda$0(CheckoutFragment checkoutFragment, HKDLUserProfile hKDLUserProfile) {
                    String lastname;
                    TextFieldView textFieldView = checkoutFragment.getBinding().lastName;
                    if (hKDLUserProfile == null || (lastname = hKDLUserProfile.getLastname()) == null) {
                        lastname = C4Constants.LogDomain.DEFAULT;
                    }
                    textFieldView.setEditTextValue(lastname);
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final void invokeSuspend$lambda$1(CheckoutFragment checkoutFragment, HKDLUserProfile hKDLUserProfile) {
                    String firstname;
                    TextFieldView textFieldView = checkoutFragment.getBinding().firstName;
                    if (hKDLUserProfile == null || (firstname = hKDLUserProfile.getFirstname()) == null) {
                        firstname = C4Constants.LogDomain.DEFAULT;
                    }
                    textFieldView.setEditTextValue(firstname);
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final void invokeSuspend$lambda$2(CheckoutFragment checkoutFragment, HKDLUserProfile hKDLUserProfile) {
                    String email;
                    TextFieldView textFieldView = checkoutFragment.getBinding().email;
                    if (hKDLUserProfile == null || (email = hKDLUserProfile.getEmail()) == null) {
                        email = C4Constants.LogDomain.DEFAULT;
                    }
                    textFieldView.setEditTextValue(email);
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
                    anonymousClass1.L$0 = obj;
                    return anonymousClass1;
                }

                public final Object invoke(HKDLUserProfile hKDLUserProfile, Continuation<? super Unit> continuation) {
                    return create(hKDLUserProfile, continuation).invokeSuspend(Unit.INSTANCE);
                }

                public final Object invokeSuspend(Object obj) {
                    final HKDLUserProfile hKDLUserProfile = (HKDLUserProfile) this.L$0;
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    TextFieldView textFieldView = this.this$0.getBinding().lastName;
                    final CheckoutFragment checkoutFragment = this.this$0;
                    textFieldView.postDelayed(new Runnable() { // from class: com.disney.commerce.hkdlcommercelib.features.checkout.b0
                        @Override // java.lang.Runnable
                        public final void run() {
                            CheckoutFragment.AnonymousClass30.AnonymousClass7.AnonymousClass1.invokeSuspend$lambda$0(checkoutFragment, hKDLUserProfile);
                        }
                    }, 500L);
                    TextFieldView textFieldView2 = this.this$0.getBinding().firstName;
                    final CheckoutFragment checkoutFragment2 = this.this$0;
                    textFieldView2.postDelayed(new Runnable() { // from class: com.disney.commerce.hkdlcommercelib.features.checkout.c0
                        @Override // java.lang.Runnable
                        public final void run() {
                            CheckoutFragment.AnonymousClass30.AnonymousClass7.AnonymousClass1.invokeSuspend$lambda$1(checkoutFragment2, hKDLUserProfile);
                        }
                    }, 500L);
                    TextFieldView textFieldView3 = this.this$0.getBinding().email;
                    final CheckoutFragment checkoutFragment3 = this.this$0;
                    textFieldView3.postDelayed(new Runnable() { // from class: com.disney.commerce.hkdlcommercelib.features.checkout.d0
                        @Override // java.lang.Runnable
                        public final void run() {
                            CheckoutFragment.AnonymousClass30.AnonymousClass7.AnonymousClass1.invokeSuspend$lambda$2(checkoutFragment3, hKDLUserProfile);
                        }
                    }, 500L);
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass7(CheckoutFragment checkoutFragment, Continuation<? super AnonymousClass7> continuation) {
                super(2, continuation);
                this.this$0 = checkoutFragment;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass7(this.this$0, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    StateFlow<HKDLUserProfile> profile = this.this$0.getViewModel().getProfile();
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, null);
                    this.label = 1;
                    if (ln0.k.l(profile, anonymousClass1, this) == coroutine_suspended) {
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

        /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$30$8, reason: invalid class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$30$8", f = "CheckoutFragment.kt", i = {}, l = {553}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class AnonymousClass8 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ CheckoutFragment this$0;

            /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$30$8$1, reason: invalid class name */
            @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", C4Constants.LogDomain.DEFAULT, "it", "Lcom/disney/hkdlcore/data/datasource/entity/CustomError;"}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
            @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$30$8$1", f = "CheckoutFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            static final class AnonymousClass1 extends SuspendLambda implements Function2<CustomError, Continuation<? super Unit>, Object> {
                /* synthetic */ Object L$0;
                int label;
                final /* synthetic */ CheckoutFragment this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass1(CheckoutFragment checkoutFragment, Continuation<? super AnonymousClass1> continuation) {
                    super(2, continuation);
                    this.this$0 = checkoutFragment;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
                    anonymousClass1.L$0 = obj;
                    return anonymousClass1;
                }

                public final Object invoke(CustomError customError, Continuation<? super Unit> continuation) {
                    return create(customError, continuation).invokeSuspend(Unit.INSTANCE);
                }

                public final Object invokeSuspend(Object obj) {
                    CustomError customError = (CustomError) this.L$0;
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    this.this$0.getRouter().route(androidx.navigation.fragment.c.a(this.this$0), new ErrorRoute(customError, this.this$0.requireActivity(), this.this$0, false, 8, null));
                    this.this$0.getViewModel().consumeError();
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass8(CheckoutFragment checkoutFragment, Continuation<? super AnonymousClass8> continuation) {
                super(2, continuation);
                this.this$0 = checkoutFragment;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass8(this.this$0, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    ln0.i iVarA = ln0.k.A(this.this$0.getViewModel().getErrorForLoginOnly());
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, null);
                    this.label = 1;
                    if (ln0.k.l(iVarA, anonymousClass1, this) == coroutine_suspended) {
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

        /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$30$9, reason: invalid class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$30$9", f = "CheckoutFragment.kt", i = {}, l = {567}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class AnonymousClass9 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ CheckoutFragment this$0;

            /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$30$9$1, reason: invalid class name */
            @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003H\n"}, d2 = {"<anonymous>", C4Constants.LogDomain.DEFAULT, "<destruct>", "Lkotlin/Pair;", C4Constants.LogDomain.DEFAULT}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
            @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$30$9$1", f = "CheckoutFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            static final class AnonymousClass1 extends SuspendLambda implements Function2<Pair<? extends String, ? extends String>, Continuation<? super Unit>, Object> {
                /* synthetic */ Object L$0;
                int label;
                final /* synthetic */ CheckoutFragment this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass1(CheckoutFragment checkoutFragment, Continuation<? super AnonymousClass1> continuation) {
                    super(2, continuation);
                    this.this$0 = checkoutFragment;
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
                    String str = (String) pair.component1();
                    String str2 = (String) pair.component2();
                    HKDLCoreApiErrorHelper hKDLCoreApiErrorHelper = HKDLCoreApiErrorHelper.INSTANCE;
                    androidx.fragment.app.r rVarRequireActivity = this.this$0.requireActivity();
                    Intrinsics.checkNotNullExpressionValue(rVarRequireActivity, "requireActivity(...)");
                    hKDLCoreApiErrorHelper.showErrorDialog(rVarRequireActivity, str, str2);
                    return Unit.INSTANCE;
                }

                public final Object invoke(Pair<String, String> pair, Continuation<? super Unit> continuation) {
                    return create(pair, continuation).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass9(CheckoutFragment checkoutFragment, Continuation<? super AnonymousClass9> continuation) {
                super(2, continuation);
                this.this$0 = checkoutFragment;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass9(this.this$0, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    ln0.i<Pair<String, String>> showErrorBannerEvent = this.this$0.getViewModel().getShowErrorBannerEvent();
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, null);
                    this.label = 1;
                    if (ln0.k.l(showErrorBannerEvent, anonymousClass1, this) == coroutine_suspended) {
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass30(CommerceCheckoutBinding commerceCheckoutBinding, Continuation<? super AnonymousClass30> continuation) {
            super(2, continuation);
            this.$this_onViewCreated = commerceCheckoutBinding;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass30 anonymousClass30 = CheckoutFragment.this.new AnonymousClass30(this.$this_onViewCreated, continuation);
            anonymousClass30.L$0 = obj;
            return anonymousClass30;
        }

        public final Object invokeSuspend(Object obj) {
            kotlinx.coroutines.p0 p0Var = (kotlinx.coroutines.p0) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass1(CheckoutFragment.this, null), 3, (Object) null);
            kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass2(CheckoutFragment.this, null), 3, (Object) null);
            kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass3(CheckoutFragment.this, null), 3, (Object) null);
            kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass4(CheckoutFragment.this, null), 3, (Object) null);
            kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass5(CheckoutFragment.this, null), 3, (Object) null);
            kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass6(CheckoutFragment.this, null), 3, (Object) null);
            kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass7(CheckoutFragment.this, null), 3, (Object) null);
            kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass8(CheckoutFragment.this, null), 3, (Object) null);
            kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass9(CheckoutFragment.this, null), 3, (Object) null);
            kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass10(CheckoutFragment.this, this.$this_onViewCreated, null), 3, (Object) null);
            kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass11(CheckoutFragment.this, null), 3, (Object) null);
            kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass12(CheckoutFragment.this, null), 3, (Object) null);
            kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass13(CheckoutFragment.this, null), 3, (Object) null);
            kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass14(CheckoutFragment.this, null), 3, (Object) null);
            kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass15(CheckoutFragment.this, null), 3, (Object) null);
            kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass16(CheckoutFragment.this, null), 3, (Object) null);
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$31, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$31", f = "CheckoutFragment.kt", i = {}, l = {658}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass31 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int label;

        /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$31$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", C4Constants.LogDomain.DEFAULT, "displayModel", "Lcom/disney/commerce/hkdlcommercelib/entity/PreferencesSectionDisplayModel;"}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$31$1", f = "CheckoutFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        @SourceDebugExtension({"SMAP\nCheckoutFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CheckoutFragment.kt\ncom/disney/commerce/hkdlcommercelib/features/checkout/CheckoutFragment$onViewCreated$31$1\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 8 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 9 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,1513:1\n257#2,2:1514\n257#2,2:1516\n87#3:1518\n84#3,9:1519\n87#3:1601\n84#3,9:1602\n94#3:1653\n94#3:1663\n80#4,6:1528\n87#4,3:1543\n90#4,2:1552\n80#4,6:1568\n87#4,3:1583\n90#4,2:1592\n94#4:1598\n80#4,6:1611\n87#4,3:1626\n90#4,2:1635\n94#4:1652\n94#4:1662\n391#5,9:1534\n400#5:1554\n391#5,9:1574\n400#5:1594\n401#5,2:1596\n391#5,9:1617\n400#5:1637\n401#5,2:1650\n401#5,2:1660\n4360#6,6:1546\n4360#6,6:1586\n4360#6,6:1629\n113#7:1555\n113#7:1556\n113#7:1557\n113#7:1595\n113#7:1600\n99#8:1558\n96#8,9:1559\n106#8:1599\n1282#9,6:1638\n1282#9,6:1644\n1282#9,6:1654\n*S KotlinDebug\n*F\n+ 1 CheckoutFragment.kt\ncom/disney/commerce/hkdlcommercelib/features/checkout/CheckoutFragment$onViewCreated$31$1\n*L\n746#1:1514,2\n747#1:1516,2\n663#1:1518\n663#1:1519,9\n705#1:1601\n705#1:1602,9\n705#1:1653\n663#1:1663\n663#1:1528,6\n663#1:1543,3\n663#1:1552,2\n676#1:1568,6\n676#1:1583,3\n676#1:1592,2\n676#1:1598\n705#1:1611,6\n705#1:1626,3\n705#1:1635,2\n705#1:1652\n663#1:1662\n663#1:1534,9\n663#1:1554\n676#1:1574,9\n676#1:1594\n676#1:1596,2\n705#1:1617,9\n705#1:1637\n705#1:1650,2\n663#1:1660,2\n663#1:1546,6\n676#1:1586,6\n705#1:1629,6\n665#1:1555\n671#1:1556\n677#1:1557\n683#1:1595\n708#1:1600\n676#1:1558\n676#1:1559,9\n676#1:1599\n711#1:1638,6\n723#1:1644,6\n739#1:1654,6\n*E\n"})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<PreferencesSectionDisplayModel, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ CheckoutFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(CheckoutFragment checkoutFragment, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = checkoutFragment;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invokeSuspend$lambda$0$0(PreferencesSectionDisplayModel preferencesSectionDisplayModel, final CheckoutFragment checkoutFragment, Composer composer, int i) {
                int i2;
                float f;
                Object obj;
                Modifier modifier;
                Object obj2;
                int i3;
                float f2;
                Composer composer2 = composer;
                if (composer2.g((i & 3) != 2, i & 1)) {
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-1076104042, i, -1, "com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment.onViewCreated.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CheckoutFragment.kt:662)");
                    }
                    Modifier modifier2 = Modifier.a;
                    Modifier modifierH = g3.h(modifier2, BitmapDescriptorFactory.HUE_RED, 1, (Object) null);
                    androidx.compose.foundation.layout.i iVar = androidx.compose.foundation.layout.i.a;
                    androidx.compose.foundation.layout.i.m mVarK = iVar.k();
                    y1.e.a aVar = y1.e.a;
                    u2.d0 d0VarA = androidx.compose.foundation.layout.b0.a(mVarK, aVar.k(), composer2, 0);
                    int iHashCode = Long.hashCode(k1.g.b(composer2, 0));
                    k1.c0 c0VarI = composer2.i();
                    Modifier modifierE = androidx.compose.ui.c.e(composer2, modifierH);
                    w2.g.a aVar2 = w2.g.y0;
                    Function0 function0A = aVar2.a();
                    if (composer2.E() == null) {
                        k1.g.d();
                    }
                    composer2.n();
                    if (composer2.C()) {
                        composer2.V(function0A);
                    } else {
                        composer2.j();
                    }
                    Composer composerA = q3.a(composer2);
                    q3.b(composerA, d0VarA, aVar2.e());
                    q3.b(composerA, c0VarI, aVar2.g());
                    Function2 function2B = aVar2.b();
                    if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    }
                    q3.b(composerA, modifierE, aVar2.f());
                    androidx.compose.foundation.layout.f0 f0Var = androidx.compose.foundation.layout.f0.a;
                    float f3 = 16;
                    j3.a(g3.r(modifier2, u3.h.h(f3)), composer2, 6);
                    IconTitleKt.IconTitle(g3.h(modifier2, BitmapDescriptorFactory.HUE_RED, 1, (Object) null), preferencesSectionDisplayModel.getIconTitleDisplayModel(), composer2, 6);
                    j3.a(g3.r(modifier2, u3.h.h(f3)), composer2, 6);
                    PreferencesSectionErrorAlertDisplayModel errorAlertDisplayModel = preferencesSectionDisplayModel.getErrorAlertDisplayModel();
                    if (errorAlertDisplayModel == null) {
                        composer2.v(1702268789);
                        composer2.t();
                        f2 = 0.0f;
                        obj2 = null;
                        i2 = 16;
                        f = f3;
                        i3 = 1;
                        modifier = modifier2;
                    } else {
                        composer2.v(1702268790);
                        String errorLabel = errorAlertDisplayModel.getErrorLabel();
                        if (errorLabel == null) {
                            composer2.v(959448059);
                            composer2.t();
                            i2 = 16;
                            f = f3;
                            modifier = modifier2;
                        } else {
                            composer2.v(959448060);
                            Modifier modifierR = o2.r(modifier2, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, u3.h.h(f3), 7, (Object) null);
                            u2.d0 d0VarB = b3.b(iVar.j(), aVar.l(), composer2, 0);
                            int iHashCode2 = Long.hashCode(k1.g.b(composer2, 0));
                            k1.c0 c0VarI2 = composer2.i();
                            Modifier modifierE2 = androidx.compose.ui.c.e(composer2, modifierR);
                            Function0 function0A2 = aVar2.a();
                            if (composer2.E() == null) {
                                k1.g.d();
                            }
                            composer2.n();
                            if (composer2.C()) {
                                composer2.V(function0A2);
                            } else {
                                composer2.j();
                            }
                            Composer composerA2 = q3.a(composer2);
                            q3.b(composerA2, d0VarB, aVar2.e());
                            q3.b(composerA2, c0VarI2, aVar2.g());
                            Function2 function2B2 = aVar2.b();
                            if (composerA2.C() || !Intrinsics.areEqual(composerA2.O(), Integer.valueOf(iHashCode2))) {
                                composerA2.I(Integer.valueOf(iHashCode2));
                                composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                            }
                            q3.b(composerA2, modifierE2, aVar2.f());
                            f3 f3Var = f3.a;
                            Integer errorLabelIconRes = errorAlertDisplayModel.getErrorLabelIconRes();
                            if (errorLabelIconRes == null) {
                                composer2.v(-1854618537);
                                composer2.t();
                                obj = null;
                                i2 = 16;
                                f = f3;
                            } else {
                                composer2.v(-1854618536);
                                i2 = 16;
                                f = f3;
                                obj = null;
                                androidx.compose.foundation.d1.c(b3.d.c(errorLabelIconRes.intValue(), composer2, 0), C4Constants.LogDomain.DEFAULT, g3.r(o2.r(f3Var.b(modifier2, aVar.l()), BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, u3.h.h(4), BitmapDescriptorFactory.HUE_RED, 11, (Object) null), errorAlertDisplayModel.m133getErrorLabelIconSizeD9Ej5fM()), (y1.e) null, (u2.h) null, BitmapDescriptorFactory.HUE_RED, (androidx.compose.ui.graphics.j0) null, composer, 48, 120);
                                composer2 = composer;
                                Unit unit = Unit.INSTANCE;
                                composer2.t();
                            }
                            modifier = modifier2;
                            af.g(errorLabel, g3.h(modifier2, (float) r1, 1, obj), b3.a.a(errorAlertDisplayModel.getErrorLabelErrorColor(), composer2, 0), (i3) null, errorAlertDisplayModel.m132getErrorLabelFontSizeXSAIIZE(), (k3.y) null, errorAlertDisplayModel.getErrorLabelFontType(), k3.m.b(new k3.k[]{k3.s.b(errorAlertDisplayModel.getErrorLabelFontFamily(), (k3.d0) null, 0, 0, 14, (Object) null)}), 0L, (r3.k) null, r3.j.h(r3.j.b.f()), u3.w.f(21), 0, false, 0, 0, (Function1) null, (z2) null, composer, 48, 48, 258856);
                            composer2 = composer;
                            composer2.l();
                            Unit unit2 = Unit.INSTANCE;
                            composer2.t();
                        }
                        composer2.t();
                        obj2 = null;
                        i3 = 1;
                        f2 = BitmapDescriptorFactory.HUE_RED;
                    }
                    Modifier modifierR2 = o2.r(g3.h(modifier, f2, i3, obj2), BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, u3.h.h(f), 7, (Object) null);
                    u2.d0 d0VarA2 = androidx.compose.foundation.layout.b0.a(iVar.k(), aVar.k(), composer2, 0);
                    int iHashCode3 = Long.hashCode(k1.g.b(composer2, 0));
                    k1.c0 c0VarI3 = composer2.i();
                    Modifier modifierE3 = androidx.compose.ui.c.e(composer2, modifierR2);
                    Function0 function0A3 = aVar2.a();
                    if (composer2.E() == null) {
                        k1.g.d();
                    }
                    composer2.n();
                    if (composer2.C()) {
                        composer2.V(function0A3);
                    } else {
                        composer2.j();
                    }
                    Composer composerA3 = q3.a(composer2);
                    q3.b(composerA3, d0VarA2, aVar2.e());
                    q3.b(composerA3, c0VarI3, aVar2.g());
                    Function2 function2B3 = aVar2.b();
                    if (composerA3.C() || !Intrinsics.areEqual(composerA3.O(), Integer.valueOf(iHashCode3))) {
                        composerA3.I(Integer.valueOf(iHashCode3));
                        composerA3.e(Integer.valueOf(iHashCode3), function2B3);
                    }
                    q3.b(composerA3, modifierE3, aVar2.f());
                    Object objO = composer2.O();
                    Composer.a aVar3 = Composer.a;
                    if (objO == aVar3.a()) {
                        objO = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.checkout.f0
                            public final Object invoke(Object obj3) {
                                return CheckoutFragment.AnonymousClass31.AnonymousClass1.invokeSuspend$lambda$0$0$0$1$0$0((d3.f0) obj3);
                            }
                        };
                        composer2.I(objO);
                    }
                    Modifier modifierF = d3.u.f(modifier, false, (Function1) objO, i3, obj2);
                    String strLocalize = ViewKt.localize((Fragment) checkoutFragment, "other_preferences.title.number_of_guests.text");
                    k3.k[] kVarArr = new k3.k[i3];
                    kVarArr[0] = k3.s.b(R.font.inspiretwdc_heavy, (k3.d0) null, 0, 0, 14, (Object) null);
                    k3.l lVarB = k3.m.b(kVarArr);
                    k3.d0.a aVar4 = k3.d0.b;
                    af.g(strLocalize, modifierF, b3.a.a(R.color.hyperion_slate_900, composer2, 0), (i3) null, u3.w.f(i2), (k3.y) null, aVar4.b(), lVarB, 0L, (r3.k) null, (r3.j) null, u3.w.f(24), 0, false, 0, 0, (Function1) null, (z2) null, composer, 1597440, 48, 259880);
                    Object objO2 = composer.O();
                    if (objO2 == aVar3.a()) {
                        objO2 = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.checkout.g0
                            public final Object invoke(Object obj3) {
                                return CheckoutFragment.AnonymousClass31.AnonymousClass1.invokeSuspend$lambda$0$0$0$1$1$0((d3.f0) obj3);
                            }
                        };
                        composer.I(objO2);
                    }
                    Modifier modifier3 = modifier;
                    af.g(ViewKt.localize((Fragment) checkoutFragment, "other_preferences.description.number_of_guests.text"), d3.u.f(modifier, false, (Function1) objO2, 1, (Object) null), b3.a.a(R.color.hyperion_slate_900, composer, 0), (i3) null, u3.w.f(14), (k3.y) null, aVar4.f(), k3.m.b(new k3.k[]{k3.s.b(R.font.inspiretwdc_roman, (k3.d0) null, 0, 0, 14, (Object) null)}), 0L, (r3.k) null, (r3.j) null, u3.w.f(21), 0, false, 0, 0, (Function1) null, (z2) null, composer, 1597440, 48, 259880);
                    composer.l();
                    CircleOptionSelectorRowComposeDisplayModel circleOptionSelectorComposeDisplayModel = preferencesSectionDisplayModel.getCircleOptionSelectorComposeDisplayModel();
                    boolean zR = composer.R(checkoutFragment);
                    Object objO3 = composer.O();
                    if (zR || objO3 == aVar3.a()) {
                        objO3 = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.checkout.h0
                            public final Object invoke(Object obj3) {
                                return CheckoutFragment.AnonymousClass31.AnonymousClass1.invokeSuspend$lambda$0$0$0$2$0(checkoutFragment, (String) obj3);
                            }
                        };
                        composer.I(objO3);
                    }
                    SelectorRowKt.OptionSelectorRow(modifier3, circleOptionSelectorComposeDisplayModel, (Function1) objO3, composer, (CircleOptionSelectorRowComposeDisplayModel.$stable << 3) | 6, 0);
                    composer.l();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                } else {
                    composer.r();
                }
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invokeSuspend$lambda$0$0$0$1$0$0(d3.f0 f0Var) {
                d3.d0.d0(f0Var, AutomationID.CHECKOUT_TEXT_OTHER_PREFERENCES_NUMBER_OF_GUESTS_DESCRIPTION.getValue());
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invokeSuspend$lambda$0$0$0$1$1$0(d3.f0 f0Var) {
                d3.d0.d0(f0Var, AutomationID.CHECKOUT_TEXT_OTHER_PREFERENCES_NUMBER_OF_GUESTS_DESCRIPTION.getValue());
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invokeSuspend$lambda$0$0$0$2$0(CheckoutFragment checkoutFragment, String str) {
                checkoutFragment.getViewModel().onClickPreferences(str);
                return Unit.INSTANCE;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            public final Object invoke(PreferencesSectionDisplayModel preferencesSectionDisplayModel, Continuation<? super Unit> continuation) {
                return create(preferencesSectionDisplayModel, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object obj) {
                final PreferencesSectionDisplayModel preferencesSectionDisplayModel = (PreferencesSectionDisplayModel) this.L$0;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                if (preferencesSectionDisplayModel != null) {
                    final CheckoutFragment checkoutFragment = this.this$0;
                    ComposeView composeView = checkoutFragment.getBinding().preferencesCompose;
                    Intrinsics.checkNotNullExpressionValue(composeView, "preferencesCompose");
                    ViewXKt.setContentDesc$default(composeView, AutomationID.CHECKOUT_CONTAINER_OTHER_PREFERENCES, null, 2, null);
                    checkoutFragment.getBinding().preferencesCompose.setContent(s1.v.c(-1076104042, true, new Function2() { // from class: com.disney.commerce.hkdlcommercelib.features.checkout.e0
                        public final Object invoke(Object obj2, Object obj3) {
                            return CheckoutFragment.AnonymousClass31.AnonymousClass1.invokeSuspend$lambda$0$0(preferencesSectionDisplayModel, checkoutFragment, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }));
                }
                View view = this.this$0.getBinding().preferencesDivider;
                Intrinsics.checkNotNullExpressionValue(view, "preferencesDivider");
                view.setVisibility(preferencesSectionDisplayModel != null ? 0 : 8);
                ComposeView composeView2 = this.this$0.getBinding().preferencesCompose;
                Intrinsics.checkNotNullExpressionValue(composeView2, "preferencesCompose");
                composeView2.setVisibility(preferencesSectionDisplayModel != null ? 0 : 8);
                return Unit.INSTANCE;
            }
        }

        AnonymousClass31(Continuation<? super AnonymousClass31> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CheckoutFragment.this.new AnonymousClass31(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<PreferencesSectionDisplayModel> preferencesDisplayModel = CheckoutFragment.this.getViewModel().getPreferencesDisplayModel();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(CheckoutFragment.this, null);
                this.label = 1;
                if (ln0.k.l(preferencesDisplayModel, anonymousClass1, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$32, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$32", f = "CheckoutFragment.kt", i = {}, l = {752}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass32 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int label;

        /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$32$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", C4Constants.LogDomain.DEFAULT, "displayModel", "Lcom/disney/commerce/hkdlcommercelib/features/checkout/applyoffer/ApplyOfferSectionDisplayModel;"}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$32$1", f = "CheckoutFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        @SourceDebugExtension({"SMAP\nCheckoutFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CheckoutFragment.kt\ncom/disney/commerce/hkdlcommercelib/features/checkout/CheckoutFragment$onViewCreated$32$1\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,1513:1\n257#2,2:1514\n1282#3,6:1516\n1282#3,6:1522\n*S KotlinDebug\n*F\n+ 1 CheckoutFragment.kt\ncom/disney/commerce/hkdlcommercelib/features/checkout/CheckoutFragment$onViewCreated$32$1\n*L\n753#1:1514,2\n757#1:1516,6\n760#1:1522,6\n*E\n"})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<ApplyOfferSectionDisplayModel, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ CheckoutFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(CheckoutFragment checkoutFragment, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = checkoutFragment;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invokeSuspend$lambda$0(ApplyOfferSectionDisplayModel applyOfferSectionDisplayModel, final CheckoutFragment checkoutFragment, Composer composer, int i) {
                if (composer.g((i & 3) != 2, i & 1)) {
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(331317208, i, -1, "com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment.onViewCreated.<anonymous>.<anonymous>.<anonymous> (CheckoutFragment.kt:754)");
                    }
                    if (applyOfferSectionDisplayModel != null) {
                        composer.v(436159725);
                        boolean zR = composer.R(checkoutFragment);
                        Object objO = composer.O();
                        if (zR || objO == Composer.a.a()) {
                            objO = new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.checkout.i0
                                public final Object invoke() {
                                    return CheckoutFragment.AnonymousClass32.AnonymousClass1.invokeSuspend$lambda$0$0$0(checkoutFragment);
                                }
                            };
                            composer.I(objO);
                        }
                        Function0 function0 = (Function0) objO;
                        boolean zR2 = composer.R(checkoutFragment);
                        Object objO2 = composer.O();
                        if (zR2 || objO2 == Composer.a.a()) {
                            objO2 = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.checkout.j0
                                public final Object invoke(Object obj) {
                                    return CheckoutFragment.AnonymousClass32.AnonymousClass1.invokeSuspend$lambda$0$1$0(checkoutFragment, (ApplyOfferType) obj);
                                }
                            };
                            composer.I(objO2);
                        }
                        ApplyOfferSectionComposeKt.ApplyOfferSectionCompose(function0, (Function1) objO2, applyOfferSectionDisplayModel, composer, 0);
                    } else {
                        composer.v(403060746);
                    }
                    composer.t();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                } else {
                    composer.r();
                }
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invokeSuspend$lambda$0$0$0(CheckoutFragment checkoutFragment) {
                checkoutFragment.getViewModel().onClickApplyOfferEditLabel();
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invokeSuspend$lambda$0$1$0(CheckoutFragment checkoutFragment, ApplyOfferType applyOfferType) {
                checkoutFragment.getViewModel().onClickApplyOffer(applyOfferType);
                return Unit.INSTANCE;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            public final Object invoke(ApplyOfferSectionDisplayModel applyOfferSectionDisplayModel, Continuation<? super Unit> continuation) {
                return create(applyOfferSectionDisplayModel, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object obj) {
                final ApplyOfferSectionDisplayModel applyOfferSectionDisplayModel = (ApplyOfferSectionDisplayModel) this.L$0;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                ComposeView composeView = this.this$0.getBinding().applyOffer;
                Intrinsics.checkNotNullExpressionValue(composeView, "applyOffer");
                composeView.setVisibility(applyOfferSectionDisplayModel != null ? 0 : 8);
                ComposeView composeView2 = this.this$0.getBinding().applyOffer;
                final CheckoutFragment checkoutFragment = this.this$0;
                composeView2.setContent(s1.v.c(331317208, true, new Function2() { // from class: com.disney.commerce.hkdlcommercelib.features.checkout.k0
                    public final Object invoke(Object obj2, Object obj3) {
                        return CheckoutFragment.AnonymousClass32.AnonymousClass1.invokeSuspend$lambda$0(applyOfferSectionDisplayModel, checkoutFragment, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }));
                return Unit.INSTANCE;
            }
        }

        AnonymousClass32(Continuation<? super AnonymousClass32> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CheckoutFragment.this.new AnonymousClass32(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<ApplyOfferSectionDisplayModel> applyOfferSectionDisplayModel = CheckoutFragment.this.getViewModel().getApplyOfferSectionDisplayModel();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(CheckoutFragment.this, null);
                this.label = 1;
                if (ln0.k.l(applyOfferSectionDisplayModel, anonymousClass1, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$33, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$33", f = "CheckoutFragment.kt", i = {}, l = {771}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass33 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int label;

        /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$33$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", C4Constants.LogDomain.DEFAULT, "displayModel", "Lcom/disney/commerce/hkdlcommercelib/view/WaitTimeBannerDisplayModel;"}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$33$1", f = "CheckoutFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class AnonymousClass1 extends SuspendLambda implements Function2<WaitTimeBannerDisplayModel, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ CheckoutFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(CheckoutFragment checkoutFragment, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = checkoutFragment;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invokeSuspend$lambda$0$0(WaitTimeBannerDisplayModel waitTimeBannerDisplayModel, Composer composer, int i) {
                if (composer.g((i & 3) != 2, i & 1)) {
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-1820483714, i, -1, "com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment.onViewCreated.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CheckoutFragment.kt:773)");
                    }
                    WaitTimeBannerKt.WaitTimeBanner(Modifier.a, waitTimeBannerDisplayModel, composer, 6, 0);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                } else {
                    composer.r();
                }
                return Unit.INSTANCE;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            public final Object invoke(WaitTimeBannerDisplayModel waitTimeBannerDisplayModel, Continuation<? super Unit> continuation) {
                return create(waitTimeBannerDisplayModel, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object obj) {
                final WaitTimeBannerDisplayModel waitTimeBannerDisplayModel = (WaitTimeBannerDisplayModel) this.L$0;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                if (waitTimeBannerDisplayModel != null) {
                    this.this$0.getBinding().waitTimeBanner.setContent(s1.v.c(-1820483714, true, new Function2() { // from class: com.disney.commerce.hkdlcommercelib.features.checkout.l0
                        public final Object invoke(Object obj2, Object obj3) {
                            return CheckoutFragment.AnonymousClass33.AnonymousClass1.invokeSuspend$lambda$0$0(waitTimeBannerDisplayModel, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }));
                }
                return Unit.INSTANCE;
            }
        }

        AnonymousClass33(Continuation<? super AnonymousClass33> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CheckoutFragment.this.new AnonymousClass33(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<WaitTimeBannerDisplayModel> waitTimeBannerDisplayModel = CheckoutFragment.this.getViewModel().getWaitTimeBannerDisplayModel();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(CheckoutFragment.this, null);
                this.label = 1;
                if (ln0.k.l(waitTimeBannerDisplayModel, anonymousClass1, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$34, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$34", f = "CheckoutFragment.kt", i = {}, l = {784}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass34 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int label;

        /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$34$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", C4Constants.LogDomain.DEFAULT, "displayModel", "Lcom/disney/commerce/hkdlcommercelib/features/checkout/recommended/displaymodel/RecommendedListDisplayModel;"}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$34$1", f = "CheckoutFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        @SourceDebugExtension({"SMAP\nCheckoutFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CheckoutFragment.kt\ncom/disney/commerce/hkdlcommercelib/features/checkout/CheckoutFragment$onViewCreated$34$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,1513:1\n1282#2,6:1514\n1282#2,6:1520\n1282#2,6:1526\n*S KotlinDebug\n*F\n+ 1 CheckoutFragment.kt\ncom/disney/commerce/hkdlcommercelib/features/checkout/CheckoutFragment$onViewCreated$34$1\n*L\n794#1:1514,6\n797#1:1520,6\n800#1:1526,6\n*E\n"})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<RecommendedListDisplayModel, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ CheckoutFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(CheckoutFragment checkoutFragment, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = checkoutFragment;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invokeSuspend$lambda$0$0(RecommendedListDisplayModel recommendedListDisplayModel, final CheckoutFragment checkoutFragment, Composer composer, int i) {
                if (composer.g((i & 3) != 2, i & 1)) {
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(806806901, i, -1, "com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment.onViewCreated.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CheckoutFragment.kt:789)");
                    }
                    if (recommendedListDisplayModel == null) {
                        composer.v(947462423);
                        composer.t();
                    } else {
                        composer.v(947462424);
                        Modifier.a aVar = Modifier.a;
                        boolean zR = composer.R(checkoutFragment);
                        Object objO = composer.O();
                        if (zR || objO == Composer.a.a()) {
                            objO = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.checkout.m0
                                public final Object invoke(Object obj) {
                                    return CheckoutFragment.AnonymousClass34.AnonymousClass1.invokeSuspend$lambda$0$0$0$0$0(checkoutFragment, (String) obj);
                                }
                            };
                            composer.I(objO);
                        }
                        Function1 function1 = (Function1) objO;
                        boolean zR2 = composer.R(checkoutFragment);
                        Object objO2 = composer.O();
                        if (zR2 || objO2 == Composer.a.a()) {
                            objO2 = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.checkout.n0
                                public final Object invoke(Object obj) {
                                    return CheckoutFragment.AnonymousClass34.AnonymousClass1.invokeSuspend$lambda$0$0$0$1$0(checkoutFragment, (String) obj);
                                }
                            };
                            composer.I(objO2);
                        }
                        Function1 function2 = (Function1) objO2;
                        boolean zR3 = composer.R(checkoutFragment);
                        Object objO3 = composer.O();
                        if (zR3 || objO3 == Composer.a.a()) {
                            objO3 = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.checkout.o0
                                public final Object invoke(Object obj) {
                                    return CheckoutFragment.AnonymousClass34.AnonymousClass1.invokeSuspend$lambda$0$0$0$2$0(checkoutFragment, (String) obj);
                                }
                            };
                            composer.I(objO3);
                        }
                        RecommendedListKt.RecommendedList(aVar, recommendedListDisplayModel, function1, function2, (Function1) objO3, composer, 6);
                        composer.t();
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                } else {
                    composer.r();
                }
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invokeSuspend$lambda$0$0$0$0$0(CheckoutFragment checkoutFragment, String str) {
                checkoutFragment.getViewModel().onClickRecommendedItem(str);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invokeSuspend$lambda$0$0$0$1$0(CheckoutFragment checkoutFragment, String str) {
                checkoutFragment.getViewModel().onClickRecommendedItemPlusButton(str);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invokeSuspend$lambda$0$0$0$2$0(CheckoutFragment checkoutFragment, String str) {
                checkoutFragment.getViewModel().onClickRecommendedItemSelectButton(str);
                return Unit.INSTANCE;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            public final Object invoke(RecommendedListDisplayModel recommendedListDisplayModel, Continuation<? super Unit> continuation) {
                return create(recommendedListDisplayModel, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object obj) {
                final RecommendedListDisplayModel recommendedListDisplayModel = (RecommendedListDisplayModel) this.L$0;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                ComposeView composeView = this.this$0.getBinding().recommendedList;
                final CheckoutFragment checkoutFragment = this.this$0;
                composeView.setContentDescription(AutomationID.CHECKOUT_CONTAINER_RECOMMENDED_PRODUCT.getValue());
                composeView.setContent(s1.v.c(806806901, true, new Function2() { // from class: com.disney.commerce.hkdlcommercelib.features.checkout.p0
                    public final Object invoke(Object obj2, Object obj3) {
                        return CheckoutFragment.AnonymousClass34.AnonymousClass1.invokeSuspend$lambda$0$0(recommendedListDisplayModel, checkoutFragment, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }));
                return Unit.INSTANCE;
            }
        }

        AnonymousClass34(Continuation<? super AnonymousClass34> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CheckoutFragment.this.new AnonymousClass34(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<RecommendedListDisplayModel> recommendedListDisplayModel = CheckoutFragment.this.getViewModel().getRecommendedListDisplayModel();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(CheckoutFragment.this, null);
                this.label = 1;
                if (ln0.k.l(recommendedListDisplayModel, anonymousClass1, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$35, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$35", f = "CheckoutFragment.kt", i = {}, l = {810}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass35 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int label;

        /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$35$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", C4Constants.LogDomain.DEFAULT, "displayModel", "Lcom/disney/commerce/hkdlcommercelib/entity/ServeMethodSectionDisplayModel;"}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$35$1", f = "CheckoutFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        @SourceDebugExtension({"SMAP\nCheckoutFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CheckoutFragment.kt\ncom/disney/commerce/hkdlcommercelib/features/checkout/CheckoutFragment$onViewCreated$35$1\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 8 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 9 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,1513:1\n257#2,2:1514\n257#2,2:1516\n87#3:1518\n84#3,9:1519\n94#3:1750\n80#4,6:1528\n87#4,3:1543\n90#4,2:1552\n80#4,6:1570\n87#4,3:1585\n90#4,2:1594\n94#4:1600\n80#4,6:1627\n87#4,3:1642\n90#4,2:1651\n94#4:1663\n80#4,6:1701\n87#4,3:1716\n90#4,2:1725\n94#4:1737\n94#4:1749\n391#5,9:1534\n400#5:1554\n391#5,9:1576\n400#5:1596\n401#5,2:1598\n391#5,9:1633\n400#5:1653\n401#5,2:1661\n391#5,9:1707\n400#5:1727\n401#5,2:1735\n401#5,2:1747\n4360#6,6:1546\n4360#6,6:1588\n4360#6,6:1645\n4360#6,6:1719\n113#7:1555\n113#7:1556\n113#7:1557\n113#7:1558\n113#7:1559\n113#7:1597\n113#7:1602\n113#7:1615\n113#7:1654\n113#7:1665\n113#7:1672\n113#7:1673\n113#7:1674\n113#7:1675\n113#7:1676\n113#7:1689\n113#7:1728\n113#7:1739\n113#7:1746\n99#8:1560\n96#8,9:1561\n106#8:1601\n99#8:1616\n95#8,10:1617\n106#8:1664\n99#8:1690\n95#8,10:1691\n106#8:1738\n1282#9,6:1603\n1282#9,6:1609\n1282#9,6:1655\n1282#9,6:1666\n1282#9,6:1677\n1282#9,6:1683\n1282#9,6:1729\n1282#9,6:1740\n*S KotlinDebug\n*F\n+ 1 CheckoutFragment.kt\ncom/disney/commerce/hkdlcommercelib/features/checkout/CheckoutFragment$onViewCreated$35$1\n*L\n1038#1:1514,2\n1039#1:1516,2\n814#1:1518\n814#1:1519,9\n814#1:1750\n814#1:1528,6\n814#1:1543,3\n814#1:1552,2\n832#1:1570,6\n832#1:1585,3\n832#1:1594,2\n832#1:1600\n887#1:1627,6\n887#1:1642,3\n887#1:1651,2\n887#1:1663\n978#1:1701,6\n978#1:1716,3\n978#1:1725,2\n978#1:1737\n814#1:1749\n814#1:1534,9\n814#1:1554\n832#1:1576,9\n832#1:1596\n832#1:1598,2\n887#1:1633,9\n887#1:1653\n887#1:1661,2\n978#1:1707,9\n978#1:1727\n978#1:1735,2\n814#1:1747,2\n814#1:1546,6\n832#1:1588,6\n887#1:1645,6\n978#1:1719,6\n822#1:1555\n823#1:1556\n824#1:1557\n825#1:1558\n835#1:1559\n845#1:1597\n864#1:1602\n885#1:1615\n892#1:1654\n919#1:1665\n942#1:1672\n952#1:1673\n953#1:1674\n954#1:1675\n955#1:1676\n976#1:1689\n983#1:1728\n1010#1:1739\n1033#1:1746\n832#1:1560\n832#1:1561,9\n832#1:1601\n887#1:1616\n887#1:1617,10\n887#1:1664\n978#1:1690\n978#1:1691,10\n978#1:1738\n866#1:1603,6\n881#1:1609,6\n901#1:1655,6\n928#1:1666,6\n957#1:1677,6\n972#1:1683,6\n992#1:1729,6\n1018#1:1740,6\n*E\n"})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<ServeMethodSectionDisplayModel, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ CheckoutFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(CheckoutFragment checkoutFragment, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = checkoutFragment;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r14v5 */
            /* JADX WARN: Type inference failed for: r14v6, types: [boolean, int] */
            /* JADX WARN: Type inference failed for: r14v8 */
            /* JADX WARN: Type inference failed for: r43v2 */
            public static final Unit invokeSuspend$lambda$0$0(final ServeMethodSectionDisplayModel serveMethodSectionDisplayModel, final CheckoutFragment checkoutFragment, Composer composer, int i) {
                float f;
                Modifier modifier;
                float f2;
                androidx.compose.foundation.layout.e0 e0Var;
                int i2;
                androidx.compose.foundation.layout.e0 e0Var2;
                ?? r14;
                long jA;
                char c;
                int i3;
                androidx.compose.foundation.layout.e0 e0Var3;
                androidx.compose.foundation.layout.e0 e0Var4;
                int i4;
                long jA2;
                char c2;
                char c3;
                char c4;
                Composer composer2 = composer;
                if (composer2.g((i & 3) != 2, i & 1)) {
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-414231268, i, -1, "com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment.onViewCreated.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CheckoutFragment.kt:813)");
                    }
                    Modifier modifier2 = Modifier.a;
                    Modifier modifierH = g3.h(modifier2, BitmapDescriptorFactory.HUE_RED, 1, (Object) null);
                    androidx.compose.foundation.layout.i iVar = androidx.compose.foundation.layout.i.a;
                    androidx.compose.foundation.layout.i.m mVarK = iVar.k();
                    y1.e.a aVar = y1.e.a;
                    u2.d0 d0VarA = androidx.compose.foundation.layout.b0.a(mVarK, aVar.k(), composer2, 0);
                    int iHashCode = Long.hashCode(k1.g.b(composer2, 0));
                    k1.c0 c0VarI = composer2.i();
                    Modifier modifierE = androidx.compose.ui.c.e(composer2, modifierH);
                    w2.g.a aVar2 = w2.g.y0;
                    Function0 function0A = aVar2.a();
                    if (composer2.E() == null) {
                        k1.g.d();
                    }
                    composer2.n();
                    if (composer2.C()) {
                        composer2.V(function0A);
                    } else {
                        composer2.j();
                    }
                    Composer composerA = q3.a(composer2);
                    q3.b(composerA, d0VarA, aVar2.e());
                    q3.b(composerA, c0VarI, aVar2.g());
                    Function2 function2B = aVar2.b();
                    if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    }
                    q3.b(composerA, modifierE, aVar2.f());
                    androidx.compose.foundation.layout.e0 e0Var5 = androidx.compose.foundation.layout.f0.a;
                    float f3 = 0;
                    float f4 = 16;
                    IconTitleKt.IconTitle(o2.q(g3.h(modifier2, BitmapDescriptorFactory.HUE_RED, 1, (Object) null), u3.h.h(f3), u3.h.h(f4), u3.h.h(f3), u3.h.h(f4)), serveMethodSectionDisplayModel.getIconTitleDisplayModel(), composer2, 6);
                    if (!serveMethodSectionDisplayModel.isError() || serveMethodSectionDisplayModel.getSubtitle() == null) {
                        f = f3;
                        f4 = f4;
                        modifier = modifier2;
                        f2 = 0.0f;
                        e0Var = e0Var5;
                        i2 = 16;
                        composer2.v(929468752);
                    } else {
                        composer2.v(965931076);
                        float f5 = 4;
                        Modifier modifierR = o2.r(g3.h(modifier2, BitmapDescriptorFactory.HUE_RED, 1, (Object) null), BitmapDescriptorFactory.HUE_RED, u3.h.h(f5), BitmapDescriptorFactory.HUE_RED, u3.h.h(f5), 5, (Object) null);
                        u2.d0 d0VarB = b3.b(iVar.j(), aVar.i(), composer2, 48);
                        int iHashCode2 = Long.hashCode(k1.g.b(composer2, 0));
                        k1.c0 c0VarI2 = composer2.i();
                        Modifier modifierE2 = androidx.compose.ui.c.e(composer2, modifierR);
                        Function0 function0A2 = aVar2.a();
                        if (composer2.E() == null) {
                            k1.g.d();
                        }
                        composer2.n();
                        if (composer2.C()) {
                            composer2.V(function0A2);
                        } else {
                            composer2.j();
                        }
                        Composer composerA2 = q3.a(composer2);
                        q3.b(composerA2, d0VarB, aVar2.e());
                        q3.b(composerA2, c0VarI2, aVar2.g());
                        Function2 function2B2 = aVar2.b();
                        if (composerA2.C() || !Intrinsics.areEqual(composerA2.O(), Integer.valueOf(iHashCode2))) {
                            composerA2.I(Integer.valueOf(iHashCode2));
                            composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                        }
                        q3.b(composerA2, modifierE2, aVar2.f());
                        f3 f3Var = f3.a;
                        Integer subtitleIconRes = serveMethodSectionDisplayModel.getSubtitleIconRes();
                        if (subtitleIconRes == null) {
                            composer2.v(-456167381);
                            composer2.t();
                            f = f3;
                            c3 = 6;
                            c4 = 4;
                            i2 = 16;
                        } else {
                            composer2.v(-456167380);
                            f = f3;
                            c3 = 6;
                            c4 = 4;
                            i2 = 16;
                            k7.d(b3.d.c(subtitleIconRes.intValue(), composer2, 0), (String) null, g3.r(modifier2, serveMethodSectionDisplayModel.m139getSubtitleIconSizeD9Ej5fM()), b3.a.a(serveMethodSectionDisplayModel.getSubtitleErrorColor(), composer2, 0), composer, 48, 0);
                            composer2 = composer;
                            j3.a(g3.r(modifier2, u3.h.h(f5)), composer2, 6);
                            Unit unit = Unit.INSTANCE;
                            composer2.t();
                        }
                        e0Var = e0Var5;
                        f2 = 0.0f;
                        modifier = modifier2;
                        af.g(serveMethodSectionDisplayModel.getSubtitle(), (Modifier) null, b3.a.a(serveMethodSectionDisplayModel.getSubtitleErrorColor(), composer2, 0), (i3) null, serveMethodSectionDisplayModel.m138getSubtitleFontSizeXSAIIZE(), (k3.y) null, serveMethodSectionDisplayModel.getSubtitleFontType(), k3.m.b(new k3.k[]{k3.s.b(R.font.inspiretwdc_heavy, (k3.d0) null, 0, 0, 14, (Object) null)}), 0L, (r3.k) null, (r3.j) null, 0L, 0, false, 0, 0, (Function1) null, (z2) null, composer, 0, 0, 261930);
                        composer2 = composer;
                        composer2.l();
                    }
                    composer2.t();
                    final OptionPickerComposeDisplayModel pickupMethodOptionPickerDisplayModel = serveMethodSectionDisplayModel.getPickupMethodOptionPickerDisplayModel();
                    if (pickupMethodOptionPickerDisplayModel == null) {
                        composer2.v(967722534);
                        composer2.t();
                        e0Var2 = e0Var;
                        c = 6;
                    } else {
                        composer2.v(967722535);
                        androidx.compose.foundation.layout.e0 e0Var6 = e0Var;
                        Modifier modifierP = o2.p(e0Var6.b(g3.h(modifier, f2, 1, (Object) null), aVar.k()), f2, u3.h.h(8), 1, (Object) null);
                        boolean zChanged = composer2.changed(pickupMethodOptionPickerDisplayModel);
                        Object objO = composer2.O();
                        if (zChanged || objO == Composer.a.a()) {
                            objO = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.checkout.r0
                                public final Object invoke(Object obj) {
                                    return CheckoutFragment.AnonymousClass35.AnonymousClass1.invokeSuspend$lambda$0$0$0$1$0$0(pickupMethodOptionPickerDisplayModel, (d3.f0) obj);
                                }
                            };
                            composer2.I(objO);
                        }
                        Modifier modifierF = d3.u.f(modifierP, false, (Function1) objO, 1, (Object) null);
                        r3.j.a aVar3 = r3.j.b;
                        e0Var2 = e0Var6;
                        af.g(ViewKt.localize((Fragment) checkoutFragment, "serve_method.title.pickup_method.text"), modifierF, b3.a.a(R.color.hyperion_slate_900, composer2, 0), (i3) null, u3.w.f(18), (k3.y) null, k3.d0.b.b(), k3.m.b(new k3.k[]{k3.s.b(R.font.inspiretwdc_heavy, (k3.d0) null, 0, 0, 14, (Object) null)}), 0L, (r3.k) null, r3.j.h(aVar3.f()), u3.w.f(27), 0, false, 0, 0, (Function1) null, (z2) null, composer, 1597440, 48, 258856);
                        Modifier modifierH2 = g3.h(modifier, f2, 1, (Object) null);
                        boolean zR = composer.R(checkoutFragment);
                        Object objO2 = composer.O();
                        if (zR || objO2 == Composer.a.a()) {
                            objO2 = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.checkout.s0
                                public final Object invoke(Object obj) {
                                    return CheckoutFragment.AnonymousClass35.AnonymousClass1.invokeSuspend$lambda$0$0$0$1$1$0(checkoutFragment, (String) obj);
                                }
                            };
                            composer.I(objO2);
                        }
                        OptionPickerKt.OptionPicker(modifierH2, pickupMethodOptionPickerDisplayModel, (Function1) objO2, (Function1) null, composer, 6, 8);
                        composer2 = composer;
                        j3.a(g3.r(modifier, u3.h.h(12)), composer2, 6);
                        String pickupMethodErrorMessage = serveMethodSectionDisplayModel.getPickupMethodErrorMessage();
                        if (pickupMethodErrorMessage == null) {
                            composer2.v(2144704799);
                            composer2.t();
                            c = 6;
                        } else {
                            composer2.v(2144704800);
                            u2.d0 d0VarB2 = b3.b(iVar.j(), aVar.l(), composer2, 0);
                            int iHashCode3 = Long.hashCode(k1.g.b(composer2, 0));
                            k1.c0 c0VarI3 = composer2.i();
                            Modifier modifierE3 = androidx.compose.ui.c.e(composer2, modifier);
                            Function0 function0A3 = aVar2.a();
                            if (composer2.E() == null) {
                                k1.g.d();
                            }
                            composer2.n();
                            if (composer2.C()) {
                                composer2.V(function0A3);
                            } else {
                                composer2.j();
                            }
                            Composer composerA3 = q3.a(composer2);
                            q3.b(composerA3, d0VarB2, aVar2.e());
                            q3.b(composerA3, c0VarI3, aVar2.g());
                            Function2 function2B3 = aVar2.b();
                            if (composerA3.C() || !Intrinsics.areEqual(composerA3.O(), Integer.valueOf(iHashCode3))) {
                                composerA3.I(Integer.valueOf(iHashCode3));
                                composerA3.e(Integer.valueOf(iHashCode3), function2B3);
                            }
                            q3.b(composerA3, modifierE3, aVar2.f());
                            f3 f3Var2 = f3.a;
                            Integer subtitleIconRes2 = pickupMethodOptionPickerDisplayModel.getSubtitleIconRes();
                            if (subtitleIconRes2 == null) {
                                composer2.v(1941827551);
                                composer2.t();
                                r14 = 0;
                            } else {
                                composer2.v(1941827552);
                                r14 = 0;
                                androidx.compose.foundation.d1.c(b3.d.c(subtitleIconRes2.intValue(), composer2, 0), C4Constants.LogDomain.DEFAULT, g3.r(o2.r(f3Var2.b(modifier, aVar.i()), BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, u3.h.h(4), BitmapDescriptorFactory.HUE_RED, 11, (Object) null), pickupMethodOptionPickerDisplayModel.getSubtitleIconSize-D9Ej5fM()), (y1.e) null, (u2.h) null, BitmapDescriptorFactory.HUE_RED, (androidx.compose.ui.graphics.j0) null, composer, 48, 120);
                                composer2 = composer;
                                Unit unit2 = Unit.INSTANCE;
                                composer2.t();
                            }
                            Modifier modifierH3 = g3.h(modifier, f2, 1, (Object) null);
                            boolean zChanged2 = composer2.changed(pickupMethodOptionPickerDisplayModel);
                            Object objO3 = composer2.O();
                            if (zChanged2 || objO3 == Composer.a.a()) {
                                objO3 = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.checkout.t0
                                    public final Object invoke(Object obj) {
                                        return CheckoutFragment.AnonymousClass35.AnonymousClass1.invokeSuspend$lambda$0$0$0$1$2$0$1$0(pickupMethodOptionPickerDisplayModel, (d3.f0) obj);
                                    }
                                };
                                composer2.I(objO3);
                            }
                            Modifier modifierF2 = d3.u.f(modifierH3, (boolean) r14, (Function1) objO3, 1, (Object) null);
                            int iF = aVar3.f();
                            if (pickupMethodOptionPickerDisplayModel.isError()) {
                                composer2.v(1943207207);
                                jA = b3.a.a(pickupMethodOptionPickerDisplayModel.getSubtitleErrorColor(), composer2, (int) r14);
                                composer2.t();
                            } else {
                                composer2.v(1943365927);
                                jA = b3.a.a(pickupMethodOptionPickerDisplayModel.getSubtitleValidColor(), composer2, (int) r14);
                                composer2.t();
                            }
                            k3.k[] kVarArr = new k3.k[1];
                            kVarArr[r14] = k3.s.b(R.font.twdc_font_medium, (k3.d0) null, 0, 0, 14, (Object) null);
                            af.g(pickupMethodErrorMessage, modifierF2, jA, (i3) null, pickupMethodOptionPickerDisplayModel.getSubtitleFontSize-XSAIIZE(), (k3.y) null, pickupMethodOptionPickerDisplayModel.getSubtitleFontType(), k3.m.b(kVarArr), 0L, (r3.k) null, r3.j.h(iF), u3.w.f(21), 0, false, 0, 0, (Function1) null, (z2) null, composer, 0, 48, 258856);
                            composer2 = composer;
                            composer2.l();
                            c = 6;
                            j3.a(g3.r(modifier, u3.h.h(f4)), composer2, 6);
                            Unit unit3 = Unit.INSTANCE;
                            composer2.t();
                        }
                        composer2.t();
                    }
                    if (serveMethodSectionDisplayModel.getPickupMethodContent() == null) {
                        composer2.v(971862863);
                        composer2.t();
                        i3 = 24;
                        e0Var3 = e0Var2;
                    } else {
                        composer2.v(971862864);
                        androidx.compose.foundation.layout.e0 e0Var7 = e0Var2;
                        Modifier modifierB = e0Var7.b(g3.h(modifier, f2, 1, (Object) null), aVar.g());
                        boolean zChanged3 = composer2.changed(serveMethodSectionDisplayModel);
                        Object objO4 = composer2.O();
                        if (zChanged3 || objO4 == Composer.a.a()) {
                            objO4 = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.checkout.u0
                                public final Object invoke(Object obj) {
                                    return CheckoutFragment.AnonymousClass35.AnonymousClass1.invokeSuspend$lambda$0$0$0$2$0$0(serveMethodSectionDisplayModel, (d3.f0) obj);
                                }
                            };
                            composer2.I(objO4);
                        }
                        i3 = 24;
                        e0Var3 = e0Var7;
                        af.g(serveMethodSectionDisplayModel.getPickupMethodContent(), d3.u.f(modifierB, false, (Function1) objO4, 1, (Object) null), b3.a.a(R.color.hyperion_slate_900, composer2, 0), (i3) null, u3.w.f(i2), (k3.y) null, k3.d0.b.f(), k3.m.b(new k3.k[]{k3.s.b(R.font.twdc_font_medium, (k3.d0) null, 0, 0, 14, (Object) null)}), 0L, (r3.k) null, r3.j.h(r3.j.b.f()), u3.w.f(24), 0, false, 0, 0, (Function1) null, (z2) null, composer, 1597440, 48, 258856);
                        composer2 = composer;
                        c = 6;
                        j3.a(g3.r(modifier, u3.h.h(24)), composer2, 6);
                        Unit unit4 = Unit.INSTANCE;
                        composer2.t();
                    }
                    final OptionPickerComposeDisplayModel serveMethodComposeDisplayModel = serveMethodSectionDisplayModel.getServeMethodComposeDisplayModel();
                    if (serveMethodComposeDisplayModel == null) {
                        composer2.v(973357776);
                        composer2.t();
                        i4 = i3;
                        c2 = c;
                        e0Var4 = e0Var3;
                    } else {
                        composer2.v(973357777);
                        androidx.compose.foundation.layout.e0 e0Var8 = e0Var3;
                        float f6 = 8;
                        Modifier modifierQ = o2.q(e0Var8.b(g3.h(modifier, BitmapDescriptorFactory.HUE_RED, 1, (Object) null), aVar.k()), u3.h.h(f), u3.h.h(f6), u3.h.h(f), u3.h.h(f6));
                        boolean zChanged4 = composer2.changed(serveMethodComposeDisplayModel);
                        Object objO5 = composer2.O();
                        if (zChanged4 || objO5 == Composer.a.a()) {
                            objO5 = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.checkout.v0
                                public final Object invoke(Object obj) {
                                    return CheckoutFragment.AnonymousClass35.AnonymousClass1.invokeSuspend$lambda$0$0$0$3$0$0(serveMethodComposeDisplayModel, (d3.f0) obj);
                                }
                            };
                            composer2.I(objO5);
                        }
                        Modifier modifierF3 = d3.u.f(modifierQ, false, (Function1) objO5, 1, (Object) null);
                        r3.j.a aVar4 = r3.j.b;
                        e0Var4 = e0Var8;
                        af.g(ViewKt.localize((Fragment) checkoutFragment, "serve_method.title.serve_method.text"), modifierF3, b3.a.a(R.color.hyperion_slate_900, composer2, 0), (i3) null, u3.w.f(18), (k3.y) null, k3.d0.b.b(), k3.m.b(new k3.k[]{k3.s.b(R.font.inspiretwdc_heavy, (k3.d0) null, 0, 0, 14, (Object) null)}), 0L, (r3.k) null, r3.j.h(aVar4.f()), u3.w.f(27), 0, false, 0, 0, (Function1) null, (z2) null, composer, 1597440, 48, 258856);
                        composer2 = composer;
                        Modifier modifierH4 = g3.h(modifier, BitmapDescriptorFactory.HUE_RED, 1, (Object) null);
                        boolean zR2 = composer2.R(checkoutFragment);
                        Object objO6 = composer2.O();
                        if (zR2 || objO6 == Composer.a.a()) {
                            objO6 = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.checkout.w0
                                public final Object invoke(Object obj) {
                                    return CheckoutFragment.AnonymousClass35.AnonymousClass1.invokeSuspend$lambda$0$0$0$3$1$0(checkoutFragment, (String) obj);
                                }
                            };
                            composer2.I(objO6);
                        }
                        i4 = 24;
                        OptionPickerKt.OptionPicker(modifierH4, serveMethodComposeDisplayModel, (Function1) objO6, (Function1) null, composer2, 6, 8);
                        j3.a(g3.r(modifier, u3.h.h(12)), composer2, 6);
                        String serveMethodErrorMessage = serveMethodSectionDisplayModel.getServeMethodErrorMessage();
                        if (serveMethodErrorMessage == null) {
                            composer2.v(-447677225);
                            composer2.t();
                            c2 = 6;
                        } else {
                            composer2.v(-447677224);
                            u2.d0 d0VarB3 = b3.b(iVar.j(), aVar.l(), composer2, 0);
                            int iHashCode4 = Long.hashCode(k1.g.b(composer2, 0));
                            k1.c0 c0VarI4 = composer2.i();
                            Modifier modifierE4 = androidx.compose.ui.c.e(composer2, modifier);
                            Function0 function0A4 = aVar2.a();
                            if (composer2.E() == null) {
                                k1.g.d();
                            }
                            composer2.n();
                            if (composer2.C()) {
                                composer2.V(function0A4);
                            } else {
                                composer2.j();
                            }
                            Composer composerA4 = q3.a(composer2);
                            q3.b(composerA4, d0VarB3, aVar2.e());
                            q3.b(composerA4, c0VarI4, aVar2.g());
                            Function2 function2B4 = aVar2.b();
                            if (composerA4.C() || !Intrinsics.areEqual(composerA4.O(), Integer.valueOf(iHashCode4))) {
                                composerA4.I(Integer.valueOf(iHashCode4));
                                composerA4.e(Integer.valueOf(iHashCode4), function2B4);
                            }
                            q3.b(composerA4, modifierE4, aVar2.f());
                            f3 f3Var3 = f3.a;
                            Integer subtitleIconRes3 = serveMethodComposeDisplayModel.getSubtitleIconRes();
                            if (subtitleIconRes3 == null) {
                                composer2.v(-483276732);
                            } else {
                                composer2.v(-483276731);
                                androidx.compose.foundation.d1.c(b3.d.c(subtitleIconRes3.intValue(), composer2, 0), C4Constants.LogDomain.DEFAULT, g3.r(o2.r(f3Var3.b(modifier, aVar.i()), BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, u3.h.h(4), BitmapDescriptorFactory.HUE_RED, 11, (Object) null), serveMethodComposeDisplayModel.getSubtitleIconSize-D9Ej5fM()), (y1.e) null, (u2.h) null, BitmapDescriptorFactory.HUE_RED, (androidx.compose.ui.graphics.j0) null, composer, 48, 120);
                                composer2 = composer;
                                Unit unit5 = Unit.INSTANCE;
                            }
                            composer2.t();
                            Modifier modifierH5 = g3.h(modifier, BitmapDescriptorFactory.HUE_RED, 1, (Object) null);
                            boolean zChanged5 = composer2.changed(serveMethodComposeDisplayModel);
                            Object objO7 = composer2.O();
                            if (zChanged5 || objO7 == Composer.a.a()) {
                                objO7 = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.checkout.x0
                                    public final Object invoke(Object obj) {
                                        return CheckoutFragment.AnonymousClass35.AnonymousClass1.invokeSuspend$lambda$0$0$0$3$2$0$1$0(serveMethodComposeDisplayModel, (d3.f0) obj);
                                    }
                                };
                                composer2.I(objO7);
                            }
                            Modifier modifierF4 = d3.u.f(modifierH5, false, (Function1) objO7, 1, (Object) null);
                            int iF2 = aVar4.f();
                            if (serveMethodComposeDisplayModel.isError()) {
                                composer2.v(-481967260);
                                jA2 = b3.a.a(serveMethodComposeDisplayModel.getSubtitleErrorColor(), composer2, 0);
                                composer2.t();
                            } else {
                                composer2.v(-481829372);
                                jA2 = b3.a.a(serveMethodComposeDisplayModel.getSubtitleValidColor(), composer2, 0);
                                composer2.t();
                            }
                            af.g(serveMethodErrorMessage, modifierF4, jA2, (i3) null, serveMethodComposeDisplayModel.getSubtitleFontSize-XSAIIZE(), (k3.y) null, serveMethodComposeDisplayModel.getSubtitleFontType(), k3.m.b(new k3.k[]{k3.s.b(R.font.twdc_font_medium, (k3.d0) null, 0, 0, 14, (Object) null)}), 0L, (r3.k) null, r3.j.h(iF2), u3.w.f(21), 0, false, 0, 0, (Function1) null, (z2) null, composer, 0, 48, 258856);
                            composer2 = composer;
                            composer2.l();
                            c2 = 6;
                            j3.a(g3.r(modifier, u3.h.h(f4)), composer2, 6);
                            Unit unit6 = Unit.INSTANCE;
                            composer2.t();
                        }
                        composer2.t();
                    }
                    if (serveMethodSectionDisplayModel.getServeMethodContent() == null) {
                        composer2.v(977426309);
                    } else {
                        composer2.v(977426310);
                        Modifier modifierB2 = e0Var4.b(g3.h(modifier, BitmapDescriptorFactory.HUE_RED, 1, (Object) null), aVar.g());
                        boolean zChanged6 = composer2.changed(serveMethodSectionDisplayModel);
                        Object objO8 = composer2.O();
                        if (zChanged6 || objO8 == Composer.a.a()) {
                            objO8 = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.checkout.y0
                                public final Object invoke(Object obj) {
                                    return CheckoutFragment.AnonymousClass35.AnonymousClass1.invokeSuspend$lambda$0$0$0$4$0$0(serveMethodSectionDisplayModel, (d3.f0) obj);
                                }
                            };
                            composer2.I(objO8);
                        }
                        af.g(serveMethodSectionDisplayModel.getServeMethodContent(), d3.u.f(modifierB2, false, (Function1) objO8, 1, (Object) null), b3.a.a(R.color.hyperion_slate_900, composer2, 0), (i3) null, u3.w.f(i2), (k3.y) null, k3.d0.b.f(), k3.m.b(new k3.k[]{k3.s.b(R.font.twdc_font_medium, (k3.d0) null, 0, 0, 14, (Object) null)}), 0L, (r3.k) null, r3.j.h(r3.j.b.f()), u3.w.f(i4), 0, false, 0, 0, (Function1) null, (z2) null, composer, 1597440, 48, 258856);
                        composer2 = composer;
                        j3.a(g3.r(modifier, u3.h.h(f4)), composer2, 6);
                        Unit unit7 = Unit.INSTANCE;
                    }
                    composer2.t();
                    composer2.l();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                } else {
                    composer2.r();
                }
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invokeSuspend$lambda$0$0$0$1$0$0(OptionPickerComposeDisplayModel optionPickerComposeDisplayModel, d3.f0 f0Var) {
                OptionPickerAccessibility accessibility = optionPickerComposeDisplayModel.getAccessibility();
                String titleContentDescription = accessibility != null ? accessibility.getTitleContentDescription() : null;
                if (titleContentDescription == null) {
                    titleContentDescription = C4Constants.LogDomain.DEFAULT;
                }
                d3.d0.d0(f0Var, titleContentDescription);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invokeSuspend$lambda$0$0$0$1$1$0(CheckoutFragment checkoutFragment, String str) {
                checkoutFragment.getViewModel().onClickPickupMethod(str);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invokeSuspend$lambda$0$0$0$1$2$0$1$0(OptionPickerComposeDisplayModel optionPickerComposeDisplayModel, d3.f0 f0Var) {
                String subtitleContentDescription;
                OptionPickerAccessibility accessibility = optionPickerComposeDisplayModel.getAccessibility();
                if (accessibility == null || (subtitleContentDescription = accessibility.getSubtitleContentDescription()) == null) {
                    subtitleContentDescription = C4Constants.LogDomain.DEFAULT;
                }
                d3.d0.d0(f0Var, subtitleContentDescription);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invokeSuspend$lambda$0$0$0$2$0$0(ServeMethodSectionDisplayModel serveMethodSectionDisplayModel, d3.f0 f0Var) {
                OptionPickerAccessibility accessibility;
                OptionPickerComposeDisplayModel pickupMethodOptionPickerDisplayModel = serveMethodSectionDisplayModel.getPickupMethodOptionPickerDisplayModel();
                String subtitleContentDescription = (pickupMethodOptionPickerDisplayModel == null || (accessibility = pickupMethodOptionPickerDisplayModel.getAccessibility()) == null) ? null : accessibility.getSubtitleContentDescription();
                if (subtitleContentDescription == null) {
                    subtitleContentDescription = C4Constants.LogDomain.DEFAULT;
                }
                d3.d0.d0(f0Var, subtitleContentDescription);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invokeSuspend$lambda$0$0$0$3$0$0(OptionPickerComposeDisplayModel optionPickerComposeDisplayModel, d3.f0 f0Var) {
                OptionPickerAccessibility accessibility = optionPickerComposeDisplayModel.getAccessibility();
                String titleContentDescription = accessibility != null ? accessibility.getTitleContentDescription() : null;
                if (titleContentDescription == null) {
                    titleContentDescription = C4Constants.LogDomain.DEFAULT;
                }
                d3.d0.d0(f0Var, titleContentDescription);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invokeSuspend$lambda$0$0$0$3$1$0(CheckoutFragment checkoutFragment, String str) {
                checkoutFragment.getViewModel().onClickServeMethod(str);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invokeSuspend$lambda$0$0$0$3$2$0$1$0(OptionPickerComposeDisplayModel optionPickerComposeDisplayModel, d3.f0 f0Var) {
                String subtitleContentDescription;
                OptionPickerAccessibility accessibility = optionPickerComposeDisplayModel.getAccessibility();
                if (accessibility == null || (subtitleContentDescription = accessibility.getSubtitleContentDescription()) == null) {
                    subtitleContentDescription = C4Constants.LogDomain.DEFAULT;
                }
                d3.d0.d0(f0Var, subtitleContentDescription);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invokeSuspend$lambda$0$0$0$4$0$0(ServeMethodSectionDisplayModel serveMethodSectionDisplayModel, d3.f0 f0Var) {
                OptionPickerAccessibility accessibility;
                OptionPickerComposeDisplayModel serveMethodComposeDisplayModel = serveMethodSectionDisplayModel.getServeMethodComposeDisplayModel();
                String subtitleContentDescription = (serveMethodComposeDisplayModel == null || (accessibility = serveMethodComposeDisplayModel.getAccessibility()) == null) ? null : accessibility.getSubtitleContentDescription();
                if (subtitleContentDescription == null) {
                    subtitleContentDescription = C4Constants.LogDomain.DEFAULT;
                }
                d3.d0.d0(f0Var, subtitleContentDescription);
                return Unit.INSTANCE;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            public final Object invoke(ServeMethodSectionDisplayModel serveMethodSectionDisplayModel, Continuation<? super Unit> continuation) {
                return create(serveMethodSectionDisplayModel, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object obj) {
                final ServeMethodSectionDisplayModel serveMethodSectionDisplayModel = (ServeMethodSectionDisplayModel) this.L$0;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                if (serveMethodSectionDisplayModel != null) {
                    final CheckoutFragment checkoutFragment = this.this$0;
                    checkoutFragment.getBinding().serveMethod.setContent(s1.v.c(-414231268, true, new Function2() { // from class: com.disney.commerce.hkdlcommercelib.features.checkout.q0
                        public final Object invoke(Object obj2, Object obj3) {
                            return CheckoutFragment.AnonymousClass35.AnonymousClass1.invokeSuspend$lambda$0$0(serveMethodSectionDisplayModel, checkoutFragment, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }));
                }
                View view = this.this$0.getBinding().serveMethodDivider;
                Intrinsics.checkNotNullExpressionValue(view, "serveMethodDivider");
                view.setVisibility(serveMethodSectionDisplayModel != null ? 0 : 8);
                ComposeView composeView = this.this$0.getBinding().serveMethod;
                Intrinsics.checkNotNullExpressionValue(composeView, "serveMethod");
                composeView.setVisibility(serveMethodSectionDisplayModel != null ? 0 : 8);
                return Unit.INSTANCE;
            }
        }

        AnonymousClass35(Continuation<? super AnonymousClass35> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CheckoutFragment.this.new AnonymousClass35(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<ServeMethodSectionDisplayModel> serveMethodDisplayModel = CheckoutFragment.this.getViewModel().getServeMethodDisplayModel();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(CheckoutFragment.this, null);
                this.label = 1;
                if (ln0.k.l(serveMethodDisplayModel, anonymousClass1, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$36, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$36", f = "CheckoutFragment.kt", i = {0}, l = {1044}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"}, v = 1)
    static final class AnonymousClass36 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        AnonymousClass36(Continuation<? super AnonymousClass36> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass36 anonymousClass36 = CheckoutFragment.this.new AnonymousClass36(continuation);
            anonymousClass36.L$0 = obj;
            return anonymousClass36;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        public final Object invokeSuspend(Object obj) throws KotlinNothingValueException {
            final kotlinx.coroutines.p0 p0Var = (kotlinx.coroutines.p0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<Integer> itemCountIconRes = CheckoutFragment.this.getViewModel().getItemCountIconRes();
                final CheckoutFragment checkoutFragment = CheckoutFragment.this;
                ln0.j jVar = new ln0.j() { // from class: com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment.onViewCreated.36.1
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((Integer) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(Integer num, Continuation<? super Unit> continuation) {
                        ImageView imageView = checkoutFragment.getBinding().itemCountIcon;
                        Intrinsics.checkNotNullExpressionValue(imageView, "itemCountIcon");
                        imageView.setVisibility(num != null ? 0 : 8);
                        if (num == null) {
                            return Unit.INSTANCE;
                        }
                        CheckoutFragment checkoutFragment2 = checkoutFragment;
                        try {
                            Result.Companion companion = Result.Companion;
                            checkoutFragment2.getBinding().itemCountIcon.setImageResource(num.intValue());
                            Result.constructor-impl(Unit.INSTANCE);
                        } catch (Throwable th) {
                            Result.Companion companion2 = Result.Companion;
                            Result.constructor-impl(ResultKt.createFailure(th));
                        }
                        return Unit.INSTANCE;
                    }
                };
                this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                this.label = 1;
                if (itemCountIconRes.collect(jVar, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$37, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$37", f = "CheckoutFragment.kt", i = {}, l = {1054}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass37 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass37(Continuation<? super AnonymousClass37> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CheckoutFragment.this.new AnonymousClass37(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        public final Object invokeSuspend(Object obj) throws KotlinNothingValueException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<CharSequence> itemCount = CheckoutFragment.this.getViewModel().getItemCount();
                final CheckoutFragment checkoutFragment = CheckoutFragment.this;
                ln0.j jVar = new ln0.j() { // from class: com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment.onViewCreated.37.1
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((CharSequence) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(CharSequence charSequence, Continuation<? super Unit> continuation) {
                        TextView textView = checkoutFragment.getBinding().itemCount;
                        Intrinsics.checkNotNullExpressionValue(textView, "itemCount");
                        textView.setVisibility(charSequence != null ? 0 : 8);
                        if (charSequence == null) {
                            return Unit.INSTANCE;
                        }
                        checkoutFragment.getBinding().itemCount.setText(charSequence);
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (itemCount.collect(jVar, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$38, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$38", f = "CheckoutFragment.kt", i = {}, l = {1062}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass38 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass38(Continuation<? super AnonymousClass38> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CheckoutFragment.this.new AnonymousClass38(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        public final Object invokeSuspend(Object obj) throws KotlinNothingValueException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<CharSequence> clearAllButtonText = CheckoutFragment.this.getViewModel().getClearAllButtonText();
                final CheckoutFragment checkoutFragment = CheckoutFragment.this;
                ln0.j jVar = new ln0.j() { // from class: com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment.onViewCreated.38.1
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((CharSequence) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(CharSequence charSequence, Continuation<? super Unit> continuation) {
                        HyperionButton hyperionButton = checkoutFragment.getBinding().cleaAllButton;
                        Intrinsics.checkNotNullExpressionValue(hyperionButton, "cleaAllButton");
                        hyperionButton.setVisibility(charSequence != null ? 0 : 8);
                        if (charSequence == null) {
                            return Unit.INSTANCE;
                        }
                        checkoutFragment.getBinding().cleaAllButton.setText(charSequence);
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (clearAllButtonText.collect(jVar, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$39, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$39", f = "CheckoutFragment.kt", i = {}, l = {1070}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass39 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass39(Continuation<? super AnonymousClass39> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CheckoutFragment.this.new AnonymousClass39(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        public final Object invokeSuspend(Object obj) throws KotlinNothingValueException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<Boolean> stateFlowIsClearAllButtonEnable = CheckoutFragment.this.getViewModel().isClearAllButtonEnable();
                final CheckoutFragment checkoutFragment = CheckoutFragment.this;
                ln0.j jVar = new ln0.j() { // from class: com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment.onViewCreated.39.1
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit(((Boolean) obj2).booleanValue(), (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(boolean z, Continuation<? super Unit> continuation) {
                        checkoutFragment.getBinding().cleaAllButton.setEnabled(z);
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (stateFlowIsClearAllButtonEnable.collect(jVar, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$40, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$40", f = "CheckoutFragment.kt", i = {}, l = {1076}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass40 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass40(Continuation<? super AnonymousClass40> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CheckoutFragment.this.new AnonymousClass40(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        public final Object invokeSuspend(Object obj) throws KotlinNothingValueException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<NoticeBarDisplayModel> errorNoticeBar = CheckoutFragment.this.getViewModel().getErrorNoticeBar();
                final CheckoutFragment checkoutFragment = CheckoutFragment.this;
                ln0.j jVar = new ln0.j() { // from class: com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment.onViewCreated.40.1
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((NoticeBarDisplayModel) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(NoticeBarDisplayModel noticeBarDisplayModel, Continuation<? super Unit> continuation) {
                        NoticeBar noticeBar = checkoutFragment.getBinding().errorNoticeBar;
                        Intrinsics.checkNotNullExpressionValue(noticeBar, "errorNoticeBar");
                        noticeBar.setVisibility(noticeBarDisplayModel != null ? 0 : 8);
                        if (noticeBarDisplayModel == null) {
                            return Unit.INSTANCE;
                        }
                        NestedScrollView nestedScrollView = checkoutFragment.getBinding().nsv;
                        Intrinsics.checkNotNullExpressionValue(nestedScrollView, "nsv");
                        NoticeBar noticeBar2 = checkoutFragment.getBinding().errorNoticeBar;
                        Intrinsics.checkNotNullExpressionValue(noticeBar2, "errorNoticeBar");
                        ViewXKt.smoothScrollToTopOfView(nestedScrollView, noticeBar2);
                        checkoutFragment.getBinding().errorNoticeBar.bind(noticeBarDisplayModel);
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (errorNoticeBar.collect(jVar, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$41, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$41", f = "CheckoutFragment.kt", i = {}, l = {1085}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass41 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass41(Continuation<? super AnonymousClass41> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CheckoutFragment.this.new AnonymousClass41(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        public final Object invokeSuspend(Object obj) throws KotlinNothingValueException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<CharSequence> emptyListText = CheckoutFragment.this.getViewModel().getEmptyListText();
                final CheckoutFragment checkoutFragment = CheckoutFragment.this;
                ln0.j jVar = new ln0.j() { // from class: com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment.onViewCreated.41.1
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((CharSequence) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(CharSequence charSequence, Continuation<? super Unit> continuation) {
                        TextView textView = checkoutFragment.getBinding().emptyItemListText;
                        Intrinsics.checkNotNullExpressionValue(textView, "emptyItemListText");
                        textView.setVisibility(charSequence != null ? 0 : 8);
                        if (charSequence == null) {
                            return Unit.INSTANCE;
                        }
                        checkoutFragment.getBinding().emptyItemListText.setText(charSequence);
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (emptyListText.collect(jVar, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$42, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$42", f = "CheckoutFragment.kt", i = {}, l = {1093}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass42 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int label;

        /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$42$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\r\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", C4Constants.LogDomain.DEFAULT, "it", C4Constants.LogDomain.DEFAULT}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$42$1", f = "CheckoutFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        @SourceDebugExtension({"SMAP\nCheckoutFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CheckoutFragment.kt\ncom/disney/commerce/hkdlcommercelib/features/checkout/CheckoutFragment$onViewCreated$42$1\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,1513:1\n257#2,2:1514\n*S KotlinDebug\n*F\n+ 1 CheckoutFragment.kt\ncom/disney/commerce/hkdlcommercelib/features/checkout/CheckoutFragment$onViewCreated$42$1\n*L\n1094#1:1514,2\n*E\n"})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CharSequence, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ CheckoutFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(CheckoutFragment checkoutFragment, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = checkoutFragment;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            public final Object invoke(CharSequence charSequence, Continuation<? super Unit> continuation) {
                return create(charSequence, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object obj) {
                CharSequence charSequence = (CharSequence) this.L$0;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                TextView textView = this.this$0.getBinding().subtitle;
                Intrinsics.checkNotNullExpressionValue(textView, "subtitle");
                textView.setVisibility(charSequence != null ? 0 : 8);
                if (charSequence == null) {
                    return Unit.INSTANCE;
                }
                this.this$0.getBinding().subtitle.setText(charSequence);
                return Unit.INSTANCE;
            }
        }

        AnonymousClass42(Continuation<? super AnonymousClass42> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CheckoutFragment.this.new AnonymousClass42(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<CharSequence> subtitle = CheckoutFragment.this.getViewModel().getSubtitle();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(CheckoutFragment.this, null);
                this.label = 1;
                if (ln0.k.l(subtitle, anonymousClass1, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$43, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$43", f = "CheckoutFragment.kt", i = {}, l = {1100}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass43 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int label;

        /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$43$1, reason: invalid class name */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        @SourceDebugExtension({"SMAP\nCheckoutFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CheckoutFragment.kt\ncom/disney/commerce/hkdlcommercelib/features/checkout/CheckoutFragment$onViewCreated$43$1\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,1513:1\n257#2,2:1514\n*S KotlinDebug\n*F\n+ 1 CheckoutFragment.kt\ncom/disney/commerce/hkdlcommercelib/features/checkout/CheckoutFragment$onViewCreated$43$1\n*L\n1102#1:1514,2\n*E\n"})
        static final class AnonymousClass1<T> implements ln0.j {
            final /* synthetic */ CheckoutFragment this$0;

            /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$43$1$WhenMappings */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
            public static final /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[EmptyStatus.values().length];
                    try {
                        iArr[EmptyStatus.CheckoutEmpty.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[EmptyStatus.RoleBenefitError.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            AnonymousClass1(CheckoutFragment checkoutFragment) {
                this.this$0 = checkoutFragment;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void emit$lambda$0$0(EmptyStatus emptyStatus, CheckoutFragment checkoutFragment, View view) {
                int i = WhenMappings.$EnumSwitchMapping$0[emptyStatus.ordinal()];
                if (i == 1) {
                    if (ViewXKt.isFragmentInBackStack(androidx.navigation.fragment.c.a(checkoutFragment), R.id.OnePlatformListFragment)) {
                        androidx.navigation.fragment.c.a(checkoutFragment).T(R.id.OnePlatformListFragment, false);
                    }
                } else {
                    if (i != 2) {
                        CheckOutViewModel viewModel = checkoutFragment.getViewModel();
                        String listingsId = checkoutFragment.getArgs().getListingsId();
                        Intrinsics.checkNotNullExpressionValue(listingsId, "getListingsId(...)");
                        CheckOutViewModel.startRefresh$default(viewModel, listingsId, (PricesCalculateData) ((Map) checkoutFragment.get_productViewModel().getPriceCalculateResponses().getValue()).get(checkoutFragment.getArgs().getListingsId()), null, false, null, 28, null);
                        return;
                    }
                    CheckOutViewModel viewModel2 = checkoutFragment.getViewModel();
                    String listingsId2 = checkoutFragment.getArgs().getListingsId();
                    Intrinsics.checkNotNullExpressionValue(listingsId2, "getListingsId(...)");
                    viewModel2.resetToDefaultDiscountCardAndRefresh(listingsId2);
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void emit$lambda$0$1$0(CheckoutFragment checkoutFragment, View view) {
                checkoutFragment.getViewModel().clearBasketDirectly();
            }

            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return emit((EmptyStatus) obj, (Continuation<? super Unit>) continuation);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public final Object emit(final EmptyStatus emptyStatus, Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException {
                EmptyViewBinding emptyViewBindingBind = EmptyViewBinding.bind(this.this$0.getBinding().emptyView);
                Intrinsics.checkNotNullExpressionValue(emptyViewBindingBind, "bind(...)");
                LinearLayout linearLayout = emptyViewBindingBind.viewContainer;
                Intrinsics.checkNotNullExpressionValue(linearLayout, "viewContainer");
                linearLayout.setVisibility(emptyStatus != null ? 0 : 8);
                if (emptyStatus == null) {
                    return Unit.INSTANCE;
                }
                final CheckoutFragment checkoutFragment = this.this$0;
                ViewKt.set(emptyViewBindingBind, emptyStatus);
                emptyViewBindingBind.btnAction.setOnClickListener(new View.OnClickListener() { // from class: com.disney.commerce.hkdlcommercelib.features.checkout.z0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        CheckoutFragment.AnonymousClass43.AnonymousClass1.emit$lambda$0$0(emptyStatus, checkoutFragment, view);
                    }
                });
                HyperionButton hyperionButton = emptyViewBindingBind.btn2Action;
                hyperionButton.setContentDescription(AutomationID.CHECKOUT_CTA_ERROR_CLEAR_BASKET.getValue());
                hyperionButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.commerce.hkdlcommercelib.features.checkout.a1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        CheckoutFragment.AnonymousClass43.AnonymousClass1.emit$lambda$0$1$0(checkoutFragment, view);
                    }
                });
                return Unit.INSTANCE;
            }
        }

        AnonymousClass43(Continuation<? super AnonymousClass43> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CheckoutFragment.this.new AnonymousClass43(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        public final Object invokeSuspend(Object obj) throws KotlinNothingValueException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<EmptyStatus> emptyViewStatus = CheckoutFragment.this.getViewModel().getEmptyViewStatus();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(CheckoutFragment.this);
                this.label = 1;
                if (emptyViewStatus.collect(anonymousClass1, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$44, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$44", f = "CheckoutFragment.kt", i = {}, l = {1141}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass44 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass44(Continuation<? super AnonymousClass44> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CheckoutFragment.this.new AnonymousClass44(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        public final Object invokeSuspend(Object obj) throws KotlinNothingValueException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<NoticeBarDisplayModel> updatedItemNoticeBar = CheckoutFragment.this.getViewModel().getUpdatedItemNoticeBar();
                final CheckoutFragment checkoutFragment = CheckoutFragment.this;
                ln0.j jVar = new ln0.j() { // from class: com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment.onViewCreated.44.1
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((NoticeBarDisplayModel) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(NoticeBarDisplayModel noticeBarDisplayModel, Continuation<? super Unit> continuation) {
                        NoticeBar noticeBar = checkoutFragment.getBinding().updatedItemNoticeBar;
                        Intrinsics.checkNotNullExpressionValue(noticeBar, "updatedItemNoticeBar");
                        noticeBar.setVisibility(noticeBarDisplayModel != null ? 0 : 8);
                        if (noticeBarDisplayModel == null) {
                            return Unit.INSTANCE;
                        }
                        checkoutFragment.getBinding().updatedItemNoticeBar.bind(noticeBarDisplayModel);
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (updatedItemNoticeBar.collect(jVar, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$45, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$45", f = "CheckoutFragment.kt", i = {}, l = {1149}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass45 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass45(Continuation<? super AnonymousClass45> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CheckoutFragment.this.new AnonymousClass45(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        public final Object invokeSuspend(Object obj) throws KotlinNothingValueException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<List<CheckOutItemDisplayModel>> updatedItemList = CheckoutFragment.this.getViewModel().getUpdatedItemList();
                final CheckoutFragment checkoutFragment = CheckoutFragment.this;
                ln0.j jVar = new ln0.j() { // from class: com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment.onViewCreated.45.1
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((List<CheckOutItemDisplayModel>) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(List<CheckOutItemDisplayModel> list, Continuation<? super Unit> continuation) {
                        RecyclerView recyclerView = checkoutFragment.getBinding().updatedItemRecyclerView;
                        Intrinsics.checkNotNullExpressionValue(recyclerView, "updatedItemRecyclerView");
                        List<CheckOutItemDisplayModel> list2 = list;
                        recyclerView.setVisibility(list2 == null || list2.isEmpty() ? 8 : 0);
                        if (list == null) {
                            return Unit.INSTANCE;
                        }
                        CheckoutItemAdapter checkoutItemAdapter = checkoutFragment.updatedItemAdapter;
                        if (checkoutItemAdapter != null) {
                            checkoutItemAdapter.submitList(list);
                        }
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (updatedItemList.collect(jVar, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$46, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$46", f = "CheckoutFragment.kt", i = {}, l = {1159}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass46 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass46(Continuation<? super AnonymousClass46> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CheckoutFragment.this.new AnonymousClass46(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        public final Object invokeSuspend(Object obj) throws KotlinNothingValueException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<List<CheckOutItemDisplayModel>> availableItemList = CheckoutFragment.this.getViewModel().getAvailableItemList();
                final CheckoutFragment checkoutFragment = CheckoutFragment.this;
                ln0.j jVar = new ln0.j() { // from class: com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment.onViewCreated.46.1
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((List<CheckOutItemDisplayModel>) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(List<CheckOutItemDisplayModel> list, Continuation<? super Unit> continuation) {
                        RecyclerView recyclerView = checkoutFragment.getBinding().availableItemRecyclerView;
                        Intrinsics.checkNotNullExpressionValue(recyclerView, "availableItemRecyclerView");
                        List<CheckOutItemDisplayModel> list2 = list;
                        recyclerView.setVisibility(list2 == null || list2.isEmpty() ? 8 : 0);
                        if (list == null) {
                            return Unit.INSTANCE;
                        }
                        CheckoutItemAdapter checkoutItemAdapter = checkoutFragment.availableItemAdapter;
                        if (checkoutItemAdapter != null) {
                            checkoutItemAdapter.submitList(list);
                        }
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (availableItemList.collect(jVar, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$47, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$47", f = "CheckoutFragment.kt", i = {}, l = {1169}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass47 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass47(Continuation<? super AnonymousClass47> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CheckoutFragment.this.new AnonymousClass47(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        public final Object invokeSuspend(Object obj) throws KotlinNothingValueException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<LabelContentListDisplayModel> amountCalColumnDisplayModel = CheckoutFragment.this.getViewModel().getAmountCalColumnDisplayModel();
                final CheckoutFragment checkoutFragment = CheckoutFragment.this;
                ln0.j jVar = new ln0.j() { // from class: com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment.onViewCreated.47.1
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((LabelContentListDisplayModel) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(LabelContentListDisplayModel labelContentListDisplayModel, Continuation<? super Unit> continuation) {
                        View view = checkoutFragment.getBinding().amountCalColumnDivider;
                        Intrinsics.checkNotNullExpressionValue(view, "amountCalColumnDivider");
                        view.setVisibility(labelContentListDisplayModel != null ? 0 : 8);
                        LabelContentListView labelContentListView = checkoutFragment.getBinding().amountCalColumn;
                        Intrinsics.checkNotNullExpressionValue(labelContentListView, "amountCalColumn");
                        labelContentListView.setVisibility(labelContentListDisplayModel != null ? 0 : 8);
                        if (labelContentListDisplayModel == null) {
                            return Unit.INSTANCE;
                        }
                        checkoutFragment.getBinding().amountCalColumn.bind(labelContentListDisplayModel);
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (amountCalColumnDisplayModel.collect(jVar, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$48, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$48", f = "CheckoutFragment.kt", i = {}, l = {1178}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass48 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass48(Continuation<? super AnonymousClass48> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CheckoutFragment.this.new AnonymousClass48(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        public final Object invokeSuspend(Object obj) throws KotlinNothingValueException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<NoticeBarDisplayModel> unavailableItemNoticeBar = CheckoutFragment.this.getViewModel().getUnavailableItemNoticeBar();
                final CheckoutFragment checkoutFragment = CheckoutFragment.this;
                ln0.j jVar = new ln0.j() { // from class: com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment.onViewCreated.48.1
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((NoticeBarDisplayModel) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(NoticeBarDisplayModel noticeBarDisplayModel, Continuation<? super Unit> continuation) {
                        NoticeBar noticeBar = checkoutFragment.getBinding().unavailableItemNoticeBar;
                        Intrinsics.checkNotNullExpressionValue(noticeBar, "unavailableItemNoticeBar");
                        noticeBar.setVisibility(noticeBarDisplayModel != null ? 0 : 8);
                        if (noticeBarDisplayModel == null) {
                            return Unit.INSTANCE;
                        }
                        checkoutFragment.getBinding().unavailableItemNoticeBar.bind(noticeBarDisplayModel);
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (unavailableItemNoticeBar.collect(jVar, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$49, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$49", f = "CheckoutFragment.kt", i = {}, l = {1186}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass49 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass49(Continuation<? super AnonymousClass49> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CheckoutFragment.this.new AnonymousClass49(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        public final Object invokeSuspend(Object obj) throws KotlinNothingValueException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<List<CheckOutItemDisplayModel>> unavailableItemList = CheckoutFragment.this.getViewModel().getUnavailableItemList();
                final CheckoutFragment checkoutFragment = CheckoutFragment.this;
                ln0.j jVar = new ln0.j() { // from class: com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment.onViewCreated.49.1
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((List<CheckOutItemDisplayModel>) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(List<CheckOutItemDisplayModel> list, Continuation<? super Unit> continuation) {
                        RecyclerView recyclerView = checkoutFragment.getBinding().unavailableItemRecyclerView;
                        Intrinsics.checkNotNullExpressionValue(recyclerView, "unavailableItemRecyclerView");
                        List<CheckOutItemDisplayModel> list2 = list;
                        recyclerView.setVisibility(list2 == null || list2.isEmpty() ? 8 : 0);
                        if (list == null) {
                            return Unit.INSTANCE;
                        }
                        CheckoutItemAdapter checkoutItemAdapter = checkoutFragment.unavailableItemAdapter;
                        if (checkoutItemAdapter != null) {
                            checkoutItemAdapter.submitList(list);
                        }
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (unavailableItemList.collect(jVar, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$50, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$50", f = "CheckoutFragment.kt", i = {}, l = {1196}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass50 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int label;

        /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$50$1, reason: invalid class name */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        @SourceDebugExtension({"SMAP\nCheckoutFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CheckoutFragment.kt\ncom/disney/commerce/hkdlcommercelib/features/checkout/CheckoutFragment$onViewCreated$50$1\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,1513:1\n257#2,2:1514\n*S KotlinDebug\n*F\n+ 1 CheckoutFragment.kt\ncom/disney/commerce/hkdlcommercelib/features/checkout/CheckoutFragment$onViewCreated$50$1\n*L\n1197#1:1514,2\n*E\n"})
        static final class AnonymousClass1<T> implements ln0.j {
            final /* synthetic */ CheckoutFragment this$0;

            AnonymousClass1(CheckoutFragment checkoutFragment) {
                this.this$0 = checkoutFragment;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit emit$lambda$0(PaymentMethodHeaderDisplayModel paymentMethodHeaderDisplayModel, Composer composer, int i) {
                if (composer.g((i & 3) != 2, i & 1)) {
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(47983209, i, -1, "com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment.onViewCreated.<anonymous>.<anonymous>.<anonymous> (CheckoutFragment.kt:1200)");
                    }
                    IconTitleKt.IconTitle(g3.h(Modifier.a, BitmapDescriptorFactory.HUE_RED, 1, (Object) null), new IconTitleDisplayModel(paymentMethodHeaderDisplayModel.getTitle(), 0, 0, Integer.valueOf(paymentMethodHeaderDisplayModel.getIconRes()), 0, paymentMethodHeaderDisplayModel.getTitleContentDescription(), (String) null, 86, (DefaultConstructorMarker) null), composer, 6);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                } else {
                    composer.r();
                }
                return Unit.INSTANCE;
            }

            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return emit((PaymentMethodHeaderDisplayModel) obj, (Continuation<? super Unit>) continuation);
            }

            public final Object emit(final PaymentMethodHeaderDisplayModel paymentMethodHeaderDisplayModel, Continuation<? super Unit> continuation) {
                ComposeView composeView = this.this$0.getBinding().paymentMethodTitleContainer;
                Intrinsics.checkNotNullExpressionValue(composeView, "paymentMethodTitleContainer");
                composeView.setVisibility(paymentMethodHeaderDisplayModel != null ? 0 : 8);
                if (paymentMethodHeaderDisplayModel == null) {
                    return Unit.INSTANCE;
                }
                this.this$0.getBinding().paymentMethodTitleContainer.setContent(s1.v.c(47983209, true, new Function2() { // from class: com.disney.commerce.hkdlcommercelib.features.checkout.b1
                    public final Object invoke(Object obj, Object obj2) {
                        return CheckoutFragment.AnonymousClass50.AnonymousClass1.emit$lambda$0(paymentMethodHeaderDisplayModel, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }));
                return Unit.INSTANCE;
            }
        }

        AnonymousClass50(Continuation<? super AnonymousClass50> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CheckoutFragment.this.new AnonymousClass50(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        public final Object invokeSuspend(Object obj) throws KotlinNothingValueException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<PaymentMethodHeaderDisplayModel> paymentMethodHeaderDisplayModel = CheckoutFragment.this.getViewModel().getPaymentMethodHeaderDisplayModel();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(CheckoutFragment.this);
                this.label = 1;
                if (paymentMethodHeaderDisplayModel.collect(anonymousClass1, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$51, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$51", f = "CheckoutFragment.kt", i = {}, l = {1214}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass51 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass51(Continuation<? super AnonymousClass51> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CheckoutFragment.this.new AnonymousClass51(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        public final Object invokeSuspend(Object obj) throws KotlinNothingValueException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<ImageStyleTextLayoutDisplayModel> paymentMethodError = CheckoutFragment.this.getViewModel().getPaymentMethodError();
                final CheckoutFragment checkoutFragment = CheckoutFragment.this;
                ln0.j jVar = new ln0.j() { // from class: com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment.onViewCreated.51.1
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((ImageStyleTextLayoutDisplayModel) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(ImageStyleTextLayoutDisplayModel imageStyleTextLayoutDisplayModel, Continuation<? super Unit> continuation) {
                        Context context = checkoutFragment.getContext();
                        if (context == null) {
                            return Unit.INSTANCE;
                        }
                        androidx.core.content.a.getColor(context, imageStyleTextLayoutDisplayModel != null ? R.color.hyperion_orange_700 : R.color.hyperion_slate_900);
                        ImageStyleTextLayout imageStyleTextLayout = checkoutFragment.getBinding().paymentMethodError;
                        Intrinsics.checkNotNullExpressionValue(imageStyleTextLayout, "paymentMethodError");
                        imageStyleTextLayout.setVisibility(imageStyleTextLayoutDisplayModel != null ? 0 : 8);
                        if (imageStyleTextLayoutDisplayModel == null) {
                            return Unit.INSTANCE;
                        }
                        NestedScrollView nestedScrollView = checkoutFragment.getBinding().nsv;
                        Intrinsics.checkNotNullExpressionValue(nestedScrollView, "nsv");
                        ImageStyleTextLayout imageStyleTextLayout2 = checkoutFragment.getBinding().paymentMethodError;
                        Intrinsics.checkNotNullExpressionValue(imageStyleTextLayout2, "paymentMethodError");
                        ViewXKt.smoothScrollToTopOfView(nestedScrollView, imageStyleTextLayout2);
                        checkoutFragment.getBinding().paymentMethodError.bind(imageStyleTextLayoutDisplayModel);
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (paymentMethodError.collect(jVar, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$52, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$52", f = "CheckoutFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nCheckoutFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CheckoutFragment.kt\ncom/disney/commerce/hkdlcommercelib/features/checkout/CheckoutFragment$onViewCreated$52\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,1513:1\n113#2:1514\n113#2:1515\n1282#3,6:1516\n85#4:1522\n*S KotlinDebug\n*F\n+ 1 CheckoutFragment.kt\ncom/disney/commerce/hkdlcommercelib/features/checkout/CheckoutFragment$onViewCreated$52\n*L\n1238#1:1514\n1239#1:1515\n1241#1:1516,6\n1233#1:1522\n*E\n"})
    static final class AnonymousClass52 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass52(Continuation<? super AnonymousClass52> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0(final CheckoutFragment checkoutFragment, Composer composer, int i) {
            if (composer.g((i & 3) != 2, i & 1)) {
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(1628777526, i, -1, "com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment.onViewCreated.<anonymous>.<anonymous> (CheckoutFragment.kt:1232)");
                }
                PaymentProfileDisplayModel paymentProfileDisplayModelInvokeSuspend$lambda$0$0 = invokeSuspend$lambda$0$0(androidx.compose.runtime.d0.a(checkoutFragment.getViewModel().getPaymentMethodDisplayModelList(), (CoroutineContext) null, composer, 0, 1));
                if (paymentProfileDisplayModelInvokeSuspend$lambda$0$0 == null) {
                    composer.v(-1629066175);
                    composer.t();
                } else {
                    composer.v(-1629066174);
                    float f = 16;
                    Modifier modifierR = o2.r(o2.p(Modifier.a, u3.h.h(f), BitmapDescriptorFactory.HUE_RED, 2, (Object) null), BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, u3.h.h(f), 7, (Object) null);
                    boolean zR = composer.R(checkoutFragment);
                    Object objO = composer.O();
                    if (zR || objO == Composer.a.a()) {
                        objO = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.checkout.c1
                            public final Object invoke(Object obj) {
                                return CheckoutFragment.AnonymousClass52.invokeSuspend$lambda$0$1$0$0(checkoutFragment, (String) obj);
                            }
                        };
                        composer.I(objO);
                    }
                    PaymentMethodListComposableKt.PaymentMethodListComposable(modifierR, paymentProfileDisplayModelInvokeSuspend$lambda$0$0, (Function1) objO, composer, 6, 0);
                    composer.t();
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
            } else {
                composer.r();
            }
            return Unit.INSTANCE;
        }

        private static final PaymentProfileDisplayModel invokeSuspend$lambda$0$0(n3<PaymentProfileDisplayModel> n3Var) {
            return (PaymentProfileDisplayModel) n3Var.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0$1$0$0(CheckoutFragment checkoutFragment, String str) {
            checkoutFragment.getViewModel().onClickPaymentMethod(str);
            return Unit.INSTANCE;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CheckoutFragment.this.new AnonymousClass52(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ComposeView composeView = CheckoutFragment.this.getBinding().paymentMethod;
            final CheckoutFragment checkoutFragment = CheckoutFragment.this;
            composeView.setContent(s1.v.c(1628777526, true, new Function2() { // from class: com.disney.commerce.hkdlcommercelib.features.checkout.d1
                public final Object invoke(Object obj2, Object obj3) {
                    return CheckoutFragment.AnonymousClass52.invokeSuspend$lambda$0(checkoutFragment, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }));
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$53, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$53", f = "CheckoutFragment.kt", i = {0}, l = {1250}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"}, v = 1)
    static final class AnonymousClass53 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        AnonymousClass53(Continuation<? super AnonymousClass53> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass53 anonymousClass53 = CheckoutFragment.this.new AnonymousClass53(continuation);
            anonymousClass53.L$0 = obj;
            return anonymousClass53;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        public final Object invokeSuspend(Object obj) throws KotlinNothingValueException {
            final kotlinx.coroutines.p0 p0Var = (kotlinx.coroutines.p0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<Integer> contactInfoIcon = CheckoutFragment.this.getViewModel().getContactInfoIcon();
                final CheckoutFragment checkoutFragment = CheckoutFragment.this;
                ln0.j jVar = new ln0.j() { // from class: com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment.onViewCreated.53.1
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((Integer) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(Integer num, Continuation<? super Unit> continuation) {
                        ImageView imageView = checkoutFragment.getBinding().contactInfoIcon;
                        Intrinsics.checkNotNullExpressionValue(imageView, "contactInfoIcon");
                        imageView.setVisibility(num != null ? 0 : 8);
                        if (num == null) {
                            return Unit.INSTANCE;
                        }
                        CheckoutFragment checkoutFragment2 = checkoutFragment;
                        try {
                            Result.Companion companion = Result.Companion;
                            checkoutFragment2.getBinding().contactInfoIcon.setImageResource(num.intValue());
                            Result.constructor-impl(Unit.INSTANCE);
                        } catch (Throwable th) {
                            Result.Companion companion2 = Result.Companion;
                            Result.constructor-impl(ResultKt.createFailure(th));
                        }
                        return Unit.INSTANCE;
                    }
                };
                this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                this.label = 1;
                if (contactInfoIcon.collect(jVar, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$54, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$54", f = "CheckoutFragment.kt", i = {}, l = {1258}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass54 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass54(Continuation<? super AnonymousClass54> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CheckoutFragment.this.new AnonymousClass54(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        public final Object invokeSuspend(Object obj) throws KotlinNothingValueException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<CharSequence> contactInfoTitle = CheckoutFragment.this.getViewModel().getContactInfoTitle();
                final CheckoutFragment checkoutFragment = CheckoutFragment.this;
                ln0.j jVar = new ln0.j() { // from class: com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment.onViewCreated.54.1
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((CharSequence) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(CharSequence charSequence, Continuation<? super Unit> continuation) {
                        LinearLayout linearLayout = checkoutFragment.getBinding().contactInfoTitleContainer;
                        Intrinsics.checkNotNullExpressionValue(linearLayout, "contactInfoTitleContainer");
                        linearLayout.setVisibility(charSequence != null ? 0 : 8);
                        if (charSequence == null) {
                            return Unit.INSTANCE;
                        }
                        checkoutFragment.getBinding().contactInfoTitle.setText(charSequence);
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (contactInfoTitle.collect(jVar, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$55, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$55", f = "CheckoutFragment.kt", i = {}, l = {1266}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass55 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass55(Continuation<? super AnonymousClass55> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CheckoutFragment.this.new AnonymousClass55(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        public final Object invokeSuspend(Object obj) throws KotlinNothingValueException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<CharSequence> contactInfoSubtitle = CheckoutFragment.this.getViewModel().getContactInfoSubtitle();
                final CheckoutFragment checkoutFragment = CheckoutFragment.this;
                ln0.j jVar = new ln0.j() { // from class: com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment.onViewCreated.55.1
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((CharSequence) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(CharSequence charSequence, Continuation<? super Unit> continuation) {
                        TextView textView = checkoutFragment.getBinding().contactInfoSubtitle;
                        Intrinsics.checkNotNullExpressionValue(textView, "contactInfoSubtitle");
                        textView.setVisibility(charSequence != null ? 0 : 8);
                        if (charSequence == null) {
                            return Unit.INSTANCE;
                        }
                        checkoutFragment.getBinding().contactInfoSubtitle.setText(charSequence);
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (contactInfoSubtitle.collect(jVar, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$56, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$56", f = "CheckoutFragment.kt", i = {}, l = {1274}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass56 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass56(Continuation<? super AnonymousClass56> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CheckoutFragment.this.new AnonymousClass56(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        public final Object invokeSuspend(Object obj) throws KotlinNothingValueException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<CharSequence> contactInfoRequiredLabel = CheckoutFragment.this.getViewModel().getContactInfoRequiredLabel();
                final CheckoutFragment checkoutFragment = CheckoutFragment.this;
                ln0.j jVar = new ln0.j() { // from class: com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment.onViewCreated.56.1
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((CharSequence) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(CharSequence charSequence, Continuation<? super Unit> continuation) {
                        TextView textView = checkoutFragment.getBinding().contactInfoLabel;
                        Intrinsics.checkNotNullExpressionValue(textView, "contactInfoLabel");
                        textView.setVisibility(charSequence != null ? 0 : 8);
                        if (charSequence == null) {
                            return Unit.INSTANCE;
                        }
                        checkoutFragment.getBinding().contactInfoLabel.setText(charSequence);
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (contactInfoRequiredLabel.collect(jVar, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$57, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$57", f = "CheckoutFragment.kt", i = {}, l = {1282}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass57 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass57(Continuation<? super AnonymousClass57> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CheckoutFragment.this.new AnonymousClass57(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        public final Object invokeSuspend(Object obj) throws KotlinNothingValueException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<TextFieldDisplayModel> contactInfoLastName = CheckoutFragment.this.getViewModel().getContactInfoLastName();
                final CheckoutFragment checkoutFragment = CheckoutFragment.this;
                ln0.j jVar = new ln0.j() { // from class: com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment.onViewCreated.57.1
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((TextFieldDisplayModel) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(TextFieldDisplayModel textFieldDisplayModel, Continuation<? super Unit> continuation) {
                        TextFieldView textFieldView = checkoutFragment.getBinding().lastName;
                        Intrinsics.checkNotNullExpressionValue(textFieldView, "lastName");
                        textFieldView.setVisibility(textFieldDisplayModel != null ? 0 : 8);
                        if (textFieldDisplayModel == null) {
                            return Unit.INSTANCE;
                        }
                        checkoutFragment.getBinding().lastName.bind(textFieldDisplayModel);
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (contactInfoLastName.collect(jVar, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$58, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$58", f = "CheckoutFragment.kt", i = {}, l = {1289}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass58 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass58(Continuation<? super AnonymousClass58> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CheckoutFragment.this.new AnonymousClass58(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        public final Object invokeSuspend(Object obj) throws KotlinNothingValueException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<TextFieldDisplayModel> contactInfoFirstName = CheckoutFragment.this.getViewModel().getContactInfoFirstName();
                final CheckoutFragment checkoutFragment = CheckoutFragment.this;
                ln0.j jVar = new ln0.j() { // from class: com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment.onViewCreated.58.1
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((TextFieldDisplayModel) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(TextFieldDisplayModel textFieldDisplayModel, Continuation<? super Unit> continuation) {
                        TextFieldView textFieldView = checkoutFragment.getBinding().firstName;
                        Intrinsics.checkNotNullExpressionValue(textFieldView, "firstName");
                        textFieldView.setVisibility(textFieldDisplayModel != null ? 0 : 8);
                        if (textFieldDisplayModel == null) {
                            return Unit.INSTANCE;
                        }
                        checkoutFragment.getBinding().firstName.bind(textFieldDisplayModel);
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (contactInfoFirstName.collect(jVar, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$59, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$59", f = "CheckoutFragment.kt", i = {}, l = {1297}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass59 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass59(Continuation<? super AnonymousClass59> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CheckoutFragment.this.new AnonymousClass59(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        public final Object invokeSuspend(Object obj) throws KotlinNothingValueException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<TextFieldDisplayModel> contactInfoEmail = CheckoutFragment.this.getViewModel().getContactInfoEmail();
                final CheckoutFragment checkoutFragment = CheckoutFragment.this;
                ln0.j jVar = new ln0.j() { // from class: com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment.onViewCreated.59.1
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((TextFieldDisplayModel) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(TextFieldDisplayModel textFieldDisplayModel, Continuation<? super Unit> continuation) {
                        TextFieldView textFieldView = checkoutFragment.getBinding().email;
                        Intrinsics.checkNotNullExpressionValue(textFieldView, "email");
                        textFieldView.setVisibility(textFieldDisplayModel != null ? 0 : 8);
                        if (textFieldDisplayModel == null) {
                            return Unit.INSTANCE;
                        }
                        checkoutFragment.getBinding().email.bind(textFieldDisplayModel);
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (contactInfoEmail.collect(jVar, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$60, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$60", f = "CheckoutFragment.kt", i = {}, l = {1305}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass60 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass60(Continuation<? super AnonymousClass60> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CheckoutFragment.this.new AnonymousClass60(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        public final Object invokeSuspend(Object obj) throws KotlinNothingValueException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<CharSequence> contactInfoTNCLabel = CheckoutFragment.this.getViewModel().getContactInfoTNCLabel();
                final CheckoutFragment checkoutFragment = CheckoutFragment.this;
                ln0.j jVar = new ln0.j() { // from class: com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment.onViewCreated.60.1
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((CharSequence) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(CharSequence charSequence, Continuation<? super Unit> continuation) {
                        TextView textView = checkoutFragment.getBinding().contactInfoTnc;
                        Intrinsics.checkNotNullExpressionValue(textView, "contactInfoTnc");
                        textView.setVisibility(charSequence != null ? 0 : 8);
                        checkoutFragment.getBinding().contactInfoTnc.setText(charSequence);
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (contactInfoTNCLabel.collect(jVar, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$61, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$61", f = "CheckoutFragment.kt", i = {}, l = {1312}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass61 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int label;

        /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$61$1, reason: invalid class name */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        @SourceDebugExtension({"SMAP\nCheckoutFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CheckoutFragment.kt\ncom/disney/commerce/hkdlcommercelib/features/checkout/CheckoutFragment$onViewCreated$61$1\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1513:1\n257#2,2:1514\n1573#3:1516\n1604#3,4:1517\n*S KotlinDebug\n*F\n+ 1 CheckoutFragment.kt\ncom/disney/commerce/hkdlcommercelib/features/checkout/CheckoutFragment$onViewCreated$61$1\n*L\n1313#1:1514,2\n1317#1:1516\n1317#1:1517,4\n*E\n"})
        static final class AnonymousClass1<T> implements ln0.j {
            final /* synthetic */ CheckoutFragment this$0;

            AnonymousClass1(CheckoutFragment checkoutFragment) {
                this.this$0 = checkoutFragment;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void emit$lambda$0$0$0$0(CheckoutFragment checkoutFragment, int i, View view) {
                checkoutFragment.getViewModel().onTextIconButtonClick(i);
            }

            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return emit((List<TextIconButtonDisplayModel>) obj, (Continuation<? super Unit>) continuation);
            }

            public final Object emit(List<TextIconButtonDisplayModel> list, Continuation<? super Unit> continuation) {
                ImageView imageView = this.this$0.getBinding().itemCountIcon;
                Intrinsics.checkNotNullExpressionValue(imageView, "itemCountIcon");
                final int i = 0;
                imageView.setVisibility(list != null ? 0 : 8);
                if (list == null) {
                    return Unit.INSTANCE;
                }
                LinearLayout linearLayout = this.this$0.getBinding().tncContainer;
                final CheckoutFragment checkoutFragment = this.this$0;
                linearLayout.removeAllViews();
                List<TextIconButtonDisplayModel> list2 = list;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                for (T t : list2) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    Context context = linearLayout.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    TextIconButton textIconButton = new TextIconButton(context, (AttributeSet) null, 0, 6, (DefaultConstructorMarker) null);
                    textIconButton.bind((TextIconButtonDisplayModel) t);
                    textIconButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.commerce.hkdlcommercelib.features.checkout.e1
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            CheckoutFragment.AnonymousClass61.AnonymousClass1.emit$lambda$0$0$0$0(checkoutFragment, i, view);
                        }
                    });
                    linearLayout.addView(textIconButton);
                    if (i != CollectionsKt.getLastIndex(list)) {
                        View view = new View(linearLayout.getContext());
                        view.setLayoutParams(new ViewGroup.LayoutParams(-1, view.getContext().getResources().getDimensionPixelSize(R.dimen.tip_board_seperator_width)));
                        view.setBackgroundResource(j70.c.hyperion_cool_gray_300);
                        linearLayout.addView(view);
                    }
                    arrayList.add(Unit.INSTANCE);
                    i = i2;
                }
                return Unit.INSTANCE;
            }
        }

        AnonymousClass61(Continuation<? super AnonymousClass61> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CheckoutFragment.this.new AnonymousClass61(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        public final Object invokeSuspend(Object obj) throws KotlinNothingValueException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<List<TextIconButtonDisplayModel>> textIconButtonList = CheckoutFragment.this.getViewModel().getTextIconButtonList();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(CheckoutFragment.this);
                this.label = 1;
                if (textIconButtonList.collect(anonymousClass1, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$62, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$62", f = "CheckoutFragment.kt", i = {}, l = {1341}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass62 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass62(Continuation<? super AnonymousClass62> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CheckoutFragment.this.new AnonymousClass62(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        public final Object invokeSuspend(Object obj) throws KotlinNothingValueException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<CharSequence> totalSumLabel = CheckoutFragment.this.getViewModel().getTotalSumLabel();
                final CheckoutFragment checkoutFragment = CheckoutFragment.this;
                ln0.j jVar = new ln0.j() { // from class: com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment.onViewCreated.62.1
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((CharSequence) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(CharSequence charSequence, Continuation<? super Unit> continuation) {
                        checkoutFragment.getBinding().totalSumLabel.setText(charSequence);
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (totalSumLabel.collect(jVar, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$63, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$63", f = "CheckoutFragment.kt", i = {}, l = {1347}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass63 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass63(Continuation<? super AnonymousClass63> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CheckoutFragment.this.new AnonymousClass63(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        public final Object invokeSuspend(Object obj) throws KotlinNothingValueException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<CharSequence> totalSum = CheckoutFragment.this.getViewModel().getTotalSum();
                final CheckoutFragment checkoutFragment = CheckoutFragment.this;
                ln0.j jVar = new ln0.j() { // from class: com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment.onViewCreated.63.1
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((CharSequence) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(CharSequence charSequence, Continuation<? super Unit> continuation) {
                        checkoutFragment.getBinding().totalSum.setText(charSequence);
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (totalSum.collect(jVar, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$64, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$64", f = "CheckoutFragment.kt", i = {}, l = {1353}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass64 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass64(Continuation<? super AnonymousClass64> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CheckoutFragment.this.new AnonymousClass64(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        public final Object invokeSuspend(Object obj) throws KotlinNothingValueException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<CharSequence> checkoutButtonText = CheckoutFragment.this.getViewModel().getCheckoutButtonText();
                final CheckoutFragment checkoutFragment = CheckoutFragment.this;
                ln0.j jVar = new ln0.j() { // from class: com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment.onViewCreated.64.1
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((CharSequence) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(CharSequence charSequence, Continuation<? super Unit> continuation) {
                        checkoutFragment.getBinding().checkoutButton.setText(charSequence);
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (checkoutButtonText.collect(jVar, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$65, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$65", f = "CheckoutFragment.kt", i = {}, l = {1359}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass65 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int label;

        /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$65$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003H\n"}, d2 = {"<anonymous>", C4Constants.LogDomain.DEFAULT, "<destruct>", "Lkotlin/Pair;", C4Constants.LogDomain.DEFAULT}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$65$1", f = "CheckoutFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class AnonymousClass1 extends SuspendLambda implements Function2<Pair<? extends String, ? extends String>, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ CheckoutFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(CheckoutFragment checkoutFragment, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = checkoutFragment;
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
                new CheckoutFragmentRouter().route(androidx.navigation.fragment.c.a(this.this$0), new TextInstructionRoute((String) pair.component1(), (String) pair.component2(), MaintenanceDomain.COMMERCE.getDomainName()));
                return Unit.INSTANCE;
            }

            public final Object invoke(Pair<String, String> pair, Continuation<? super Unit> continuation) {
                return create(pair, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        AnonymousClass65(Continuation<? super AnonymousClass65> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CheckoutFragment.this.new AnonymousClass65(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ln0.i<Pair<String, String>> routeToTextInstructionPageEvent = CheckoutFragment.this.getViewModel().getRouteToTextInstructionPageEvent();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(CheckoutFragment.this, null);
                this.label = 1;
                if (ln0.k.l(routeToTextInstructionPageEvent, anonymousClass1, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$66, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$66", f = "CheckoutFragment.kt", i = {}, l = {1372}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass66 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int label;

        /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$66$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0010\b\u0010\u0000\u001a\u00020\u00012\u001e\u0010\u0002\u001a\u001a\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0003H\n"}, d2 = {"<anonymous>", C4Constants.LogDomain.DEFAULT, "it", "Lkotlin/Triple;", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$66$1", f = "CheckoutFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class AnonymousClass1 extends SuspendLambda implements Function2<Triple<? extends String, ? extends String, ? extends List<? extends Integer>>, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ CheckoutFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(CheckoutFragment checkoutFragment, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = checkoutFragment;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            public final Object invokeSuspend(Object obj) {
                Triple triple = (Triple) this.L$0;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                new CheckoutFragmentRouter().route(androidx.navigation.fragment.c.a(this.this$0), new ProductDetailRoute((String) triple.getFirst(), (String) triple.getSecond(), true, false, CollectionsKt.joinToString$default((Iterable) triple.getThird(), ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.checkout.f1
                    public final Object invoke(Object obj2) {
                        return String.valueOf(((Integer) obj2).intValue());
                    }
                }, 30, (Object) null), 8, null));
                return Unit.INSTANCE;
            }

            public final Object invoke(Triple<String, String, ? extends List<Integer>> triple, Continuation<? super Unit> continuation) {
                return create(triple, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        AnonymousClass66(Continuation<? super AnonymousClass66> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CheckoutFragment.this.new AnonymousClass66(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ln0.i<Triple<String, String, List<Integer>>> routeToProductDetail = CheckoutFragment.this.getViewModel().getRouteToProductDetail();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(CheckoutFragment.this, null);
                this.label = 1;
                if (ln0.k.l(routeToProductDetail, anonymousClass1, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$67, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$67", f = "CheckoutFragment.kt", i = {}, l = {1386}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass67 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int label;

        /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$67$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", C4Constants.LogDomain.DEFAULT, "it", "Lcom/disney/commerce/hkdlcommercelib/features/linktable/LinkTableDisplayModel;"}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$67$1", f = "CheckoutFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        @SourceDebugExtension({"SMAP\nCheckoutFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CheckoutFragment.kt\ncom/disney/commerce/hkdlcommercelib/features/checkout/CheckoutFragment$onViewCreated$67$1\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,1513:1\n257#2,2:1514\n257#2,2:1516\n1282#3,6:1518\n1282#3,6:1524\n*S KotlinDebug\n*F\n+ 1 CheckoutFragment.kt\ncom/disney/commerce/hkdlcommercelib/features/checkout/CheckoutFragment$onViewCreated$67$1\n*L\n1388#1:1514,2\n1391#1:1516,2\n1395#1:1518,6\n1405#1:1524,6\n*E\n"})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<LinkTableDisplayModel, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ CheckoutFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(CheckoutFragment checkoutFragment, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = checkoutFragment;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public static final Unit invokeSuspend$lambda$0$0(final LinkTableDisplayModel linkTableDisplayModel, final CheckoutFragment checkoutFragment, Composer composer, int i) throws NoWhenBranchMatchedException {
                Composer composer2;
                if (composer.g((i & 3) != 2, i & 1)) {
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-1092948374, i, -1, "com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment.onViewCreated.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CheckoutFragment.kt:1393)");
                    }
                    if (linkTableDisplayModel.isShowLinkTableSection()) {
                        composer.v(122146177);
                        boolean zR = composer.R(checkoutFragment) | composer.changed(linkTableDisplayModel);
                        Object objO = composer.O();
                        if (zR || objO == Composer.a.a()) {
                            objO = new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.checkout.g1
                                public final Object invoke() {
                                    return CheckoutFragment.AnonymousClass67.AnonymousClass1.invokeSuspend$lambda$0$0$0$0(checkoutFragment, linkTableDisplayModel);
                                }
                            };
                            composer.I(objO);
                        }
                        final Function0 function0 = (Function0) objO;
                        LinkTableViewModel linkTableViewModel = checkoutFragment.getLinkTableViewModel();
                        boolean zR2 = composer.R(checkoutFragment) | composer.changed(function0);
                        Object objO2 = composer.O();
                        if (zR2 || objO2 == Composer.a.a()) {
                            objO2 = new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.checkout.h1
                                public final Object invoke() {
                                    return CheckoutFragment.AnonymousClass67.AnonymousClass1.invokeSuspend$lambda$0$0$1$0(checkoutFragment, function0);
                                }
                            };
                            composer.I(objO2);
                        }
                        composer2 = composer;
                        LinkTableComposableKt.LinkTableComposable(null, linkTableViewModel, (Function0) objO2, function0, composer2, 0, 1);
                    } else {
                        composer2 = composer;
                        composer2.v(59657400);
                    }
                    composer2.t();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                } else {
                    composer.r();
                }
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invokeSuspend$lambda$0$0$0$0(CheckoutFragment checkoutFragment, LinkTableDisplayModel linkTableDisplayModel) {
                checkoutFragment.getLinkTableViewModel().routeToScannerTicket(linkTableDisplayModel.getScannerRegex(), linkTableDisplayModel.getManualInputRegex(), linkTableDisplayModel.getPoiLocationConfigUrl());
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invokeSuspend$lambda$0$0$1$0(CheckoutFragment checkoutFragment, Function0 function0) {
                checkoutFragment.getViewModel().trackAnalyticsAction(AnalyticsAction.LinkTableNow.INSTANCE);
                function0.invoke();
                return Unit.INSTANCE;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            public final Object invoke(LinkTableDisplayModel linkTableDisplayModel, Continuation<? super Unit> continuation) {
                return create(linkTableDisplayModel, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object obj) {
                final LinkTableDisplayModel linkTableDisplayModel = (LinkTableDisplayModel) this.L$0;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                boolean zIsShowLinkTableSection = linkTableDisplayModel.isShowLinkTableSection();
                View view = this.this$0.getBinding().linkTableDivider;
                Intrinsics.checkNotNullExpressionValue(view, "linkTableDivider");
                view.setVisibility(zIsShowLinkTableSection ? 0 : 8);
                ComposeView composeView = this.this$0.getBinding().linkTableSection;
                final CheckoutFragment checkoutFragment = this.this$0;
                Intrinsics.checkNotNull(composeView);
                composeView.setVisibility(zIsShowLinkTableSection ? 0 : 8);
                composeView.setContentDescription(AutomationID.CHECKOUT_CONTAINER_FULFILLMENT_LOCATION.getValue());
                composeView.setContent(s1.v.c(-1092948374, true, new Function2() { // from class: com.disney.commerce.hkdlcommercelib.features.checkout.i1
                    public final Object invoke(Object obj2, Object obj3) {
                        return CheckoutFragment.AnonymousClass67.AnonymousClass1.invokeSuspend$lambda$0$0(linkTableDisplayModel, checkoutFragment, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }));
                return Unit.INSTANCE;
            }
        }

        AnonymousClass67(Continuation<? super AnonymousClass67> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CheckoutFragment.this.new AnonymousClass67(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<LinkTableDisplayModel> linkTableDisplayModel = CheckoutFragment.this.getViewModel().getLinkTableDisplayModel();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(CheckoutFragment.this, null);
                this.label = 1;
                if (ln0.k.l(linkTableDisplayModel, anonymousClass1, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$68, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$68", f = "CheckoutFragment.kt", i = {}, l = {1418}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass68 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int label;

        /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$68$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", C4Constants.LogDomain.DEFAULT, "it", "Lcom/disney/commerce/hkdlcommercelib/features/linktable/RouteToScannerRegexData;"}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$68$1", f = "CheckoutFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class AnonymousClass1 extends SuspendLambda implements Function2<RouteToScannerRegexData, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ CheckoutFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(CheckoutFragment checkoutFragment, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = checkoutFragment;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            public final Object invoke(RouteToScannerRegexData routeToScannerRegexData, Continuation<? super Unit> continuation) {
                return create(routeToScannerRegexData, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object obj) {
                RouteToScannerRegexData routeToScannerRegexData = (RouteToScannerRegexData) this.L$0;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                new CheckoutFragmentRouter().route(androidx.navigation.fragment.c.a(this.this$0), new ScannerTicketRoute(routeToScannerRegexData.getScannerRegex(), routeToScannerRegexData.getManualInputRegex(), routeToScannerRegexData.getPoiLocationConfigUrl()));
                return Unit.INSTANCE;
            }
        }

        AnonymousClass68(Continuation<? super AnonymousClass68> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CheckoutFragment.this.new AnonymousClass68(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ln0.i<RouteToScannerRegexData> routeToScannerTicket = CheckoutFragment.this.getLinkTableViewModel().getRouteToScannerTicket();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(CheckoutFragment.this, null);
                this.label = 1;
                if (ln0.k.l(routeToScannerTicket, anonymousClass1, this) == coroutine_suspended) {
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

    public CheckoutFragment() {
        final Function0 function0 = null;
        this._productViewModel = androidx.fragment.app.r0.b(this, Reflection.getOrCreateKotlinClass(ProductViewModel.class), new Function0<w1>() { // from class: com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$special$$inlined$activityViewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final w1 m143invoke() {
                w1 viewModelStore = this.requireActivity().getViewModelStore();
                Intrinsics.checkNotNullExpressionValue(viewModelStore, "requireActivity().viewModelStore");
                return viewModelStore;
            }
        }, new Function0<t5.a>() { // from class: com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$special$$inlined$activityViewModels$default$2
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
        }, new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.checkout.p
            public final Object invoke() {
                return CheckoutFragment._productViewModel_delegate$lambda$0();
            }
        });
        this._paymentProfileViewModel = androidx.fragment.app.r0.b(this, Reflection.getOrCreateKotlinClass(PaymentProfileViewModel.class), new Function0<w1>() { // from class: com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$special$$inlined$activityViewModels$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final w1 m146invoke() {
                w1 viewModelStore = this.requireActivity().getViewModelStore();
                Intrinsics.checkNotNullExpressionValue(viewModelStore, "requireActivity().viewModelStore");
                return viewModelStore;
            }
        }, new Function0<t5.a>() { // from class: com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$special$$inlined$activityViewModels$default$5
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
        }, new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.checkout.q
            public final Object invoke() {
                return CheckoutFragment._paymentProfileViewModel_delegate$lambda$0();
            }
        });
        this.linkTableViewModel = androidx.fragment.app.r0.b(this, Reflection.getOrCreateKotlinClass(LinkTableViewModel.class), new Function0<w1>() { // from class: com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$special$$inlined$activityViewModels$default$7
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final w1 m149invoke() {
                w1 viewModelStore = this.requireActivity().getViewModelStore();
                Intrinsics.checkNotNullExpressionValue(viewModelStore, "requireActivity().viewModelStore");
                return viewModelStore;
            }
        }, new Function0<t5.a>() { // from class: com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$special$$inlined$activityViewModels$default$8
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
        }, new Function0<u1.c>() { // from class: com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$special$$inlined$activityViewModels$default$9
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final u1.c m151invoke() {
                u1.c defaultViewModelProviderFactory = this.requireActivity().getDefaultViewModelProviderFactory();
                Intrinsics.checkNotNullExpressionValue(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
                return defaultViewModelProviderFactory;
            }
        });
        g.b<Intent> bVarRegisterForActivityResult = registerForActivityResult(new h.i(), new g.a() { // from class: com.disney.commerce.hkdlcommercelib.features.checkout.s
            public final void a(Object obj) {
                CheckoutFragment.paymentActivityResult$lambda$0(this.a, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(bVarRegisterForActivityResult, "registerForActivityResult(...)");
        this.paymentActivityResult = bVarRegisterForActivityResult;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u1.c _paymentProfileViewModel_delegate$lambda$0() {
        return PaymentProfileViewModel.INSTANCE.getFactory();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u1.c _productViewModel_delegate$lambda$0() {
        return ProductViewModel.INSTANCE.getFactory();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CheckoutFragmentArgs getArgs() {
        return (CheckoutFragmentArgs) this.args.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LinkTableViewModel getLinkTableViewModel() {
        return (LinkTableViewModel) this.linkTableViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final BaseRouter getRouter() {
        return (BaseRouter) this.router.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CheckOutViewModel getViewModel() {
        return (CheckOutViewModel) this.viewModel.getValue();
    }

    private final PaymentProfileViewModel get_paymentProfileViewModel() {
        return (PaymentProfileViewModel) this._paymentProfileViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ProductViewModel get_productViewModel() {
        return (ProductViewModel) this._productViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void hideKeyboard() {
        View currentFocus = requireActivity().getCurrentFocus();
        if (currentFocus != null) {
            Object systemService = requireActivity().getSystemService("input_method");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            ((InputMethodManager) systemService).hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$17(CheckoutFragment checkoutFragment, String str, Bundle bundle) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Parcelable parcelable = bundle.getParcelable(GenericPopUpDialogFragment.RESULT_KEY_POP_UP_TYPE);
        CheckoutPopUpType checkoutPopUpType = parcelable instanceof CheckoutPopUpType ? (CheckoutPopUpType) parcelable : null;
        boolean z = bundle.getBoolean(GenericPopUpDialogFragment.RESULT_KEY_CLICK_CONFIRM);
        if (checkoutPopUpType != null) {
            checkoutFragment.getViewModel().onPopUpResult(z, checkoutPopUpType);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$18(CheckoutFragment checkoutFragment, String str, Bundle bundle) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        checkoutFragment.getViewModel().onDiscountSelectionCompleted(DiscountType.Membership.INSTANCE, bundle.getBoolean(MembershipViewModel.BUNDLE_KEY_IS_ROUTE_TO_APPLY_VOUCHER));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$19(CheckoutFragment checkoutFragment, String str, Bundle bundle) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        checkoutFragment.getViewModel().onDiscountSelectionCompleted(DiscountType.Voucher.INSTANCE, bundle.getBoolean(VoucherViewModelV2.BUNDLE_KEY_IS_ROUTE_TO_APPLY_MEMBERSHIP));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$20$0(CheckoutFragment checkoutFragment) {
        checkoutFragment.getViewModel().onClickBackButton();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$21$0(CheckoutFragment checkoutFragment, String str) {
        CheckOutViewModel viewModel = checkoutFragment.getViewModel();
        if (str == null) {
            str = C4Constants.LogDomain.DEFAULT;
        }
        viewModel.onLastNameChange(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$22$0(CheckoutFragment checkoutFragment, String str) {
        CheckOutViewModel viewModel = checkoutFragment.getViewModel();
        if (str == null) {
            str = C4Constants.LogDomain.DEFAULT;
        }
        viewModel.onFirstNameChange(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$23$0(CheckoutFragment checkoutFragment, String str) {
        CheckOutViewModel viewModel = checkoutFragment.getViewModel();
        if (str == null) {
            str = C4Constants.LogDomain.DEFAULT;
        }
        viewModel.onEmailChange(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$24(CheckoutFragment checkoutFragment, View view) {
        checkoutFragment.getViewModel().onClickClearAll();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$25(CheckoutFragment checkoutFragment, View view) {
        checkoutFragment.getViewModel().onClickCheckout();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$26$0$0(CheckoutFragment checkoutFragment, int i) {
        checkoutFragment.getViewModel().onClickItemUpdate(CheckoutItemType.UPDATED, i);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$26$0$1(CheckoutFragment checkoutFragment, int i) {
        checkoutFragment.getViewModel().onClickItemRubbishBin(CheckoutItemType.UPDATED, i);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$26$0$2(CheckoutFragment checkoutFragment, Pair pair) {
        Intrinsics.checkNotNullParameter(pair, "<destruct>");
        checkoutFragment.getViewModel().onClickMinus(CheckoutItemType.UPDATED, ((Number) pair.component1()).intValue(), ((Number) pair.component2()).intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$26$0$3(CheckoutFragment checkoutFragment, Pair pair) {
        Intrinsics.checkNotNullParameter(pair, "<destruct>");
        checkoutFragment.getViewModel().onClickPlus(CheckoutItemType.UPDATED, ((Number) pair.component1()).intValue(), ((Number) pair.component2()).intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$27$0$0(CheckoutFragment checkoutFragment, int i) {
        checkoutFragment.getViewModel().onClickItemUpdate(CheckoutItemType.AVAILABLE, i);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$27$0$1(CheckoutFragment checkoutFragment, int i) {
        checkoutFragment.getViewModel().onClickItemRubbishBin(CheckoutItemType.AVAILABLE, i);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$27$0$2(CheckoutFragment checkoutFragment, Pair pair) {
        Intrinsics.checkNotNullParameter(pair, "<destruct>");
        checkoutFragment.getViewModel().onClickMinus(CheckoutItemType.AVAILABLE, ((Number) pair.component1()).intValue(), ((Number) pair.component2()).intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$27$0$3(CheckoutFragment checkoutFragment, Pair pair) {
        Intrinsics.checkNotNullParameter(pair, "<destruct>");
        checkoutFragment.getViewModel().onClickPlus(CheckoutItemType.AVAILABLE, ((Number) pair.component1()).intValue(), ((Number) pair.component2()).intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$28$0$0(CheckoutFragment checkoutFragment, int i) {
        checkoutFragment.getViewModel().onClickItemUpdate(CheckoutItemType.UNAVAILABLE, i);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$28$0$1(CheckoutFragment checkoutFragment, int i) {
        checkoutFragment.getViewModel().onClickItemRubbishBin(CheckoutItemType.UNAVAILABLE, i);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$28$0$2(CheckoutFragment checkoutFragment, Pair pair) {
        Intrinsics.checkNotNullParameter(pair, "<destruct>");
        checkoutFragment.getViewModel().onClickMinus(CheckoutItemType.UNAVAILABLE, ((Number) pair.component1()).intValue(), ((Number) pair.component2()).intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$28$0$3(CheckoutFragment checkoutFragment, Pair pair) {
        Intrinsics.checkNotNullParameter(pair, "<destruct>");
        checkoutFragment.getViewModel().onClickPlus(CheckoutItemType.UNAVAILABLE, ((Number) pair.component1()).intValue(), ((Number) pair.component2()).intValue());
        return Unit.INSTANCE;
    }

    private final void openSignIn() {
        Intent intent = (Intent) SignInActivity.Companion.createNavigationEntry(requireContext(), (LightBoxNavigationEntry) null).getTarget();
        intent.putExtra("KEY_LOGIN_CHANNEL", CommerceConstants.CHANNEL_CODE_ONE_PLATFORM);
        intent.putExtra(MaintenanceActivity.KEY_MAINTENANCE_DOMAIN, MaintenanceDomain.COMMERCE);
        Intrinsics.checkNotNull(intent);
        launchForResult(intent, 100001);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void paymentActivityResult$lambda$0(CheckoutFragment checkoutFragment, ActivityResult activityResult) {
        Intrinsics.checkNotNullParameter(activityResult, "result");
        if (activityResult.b() == -1) {
            Intent intentA = activityResult.a();
            Serializable serializableExtra = intentA != null ? intentA.getSerializableExtra(WebPaymentActivity.RESULT_INTENT) : null;
            WebPaymentMessage webPaymentMessage = serializableExtra instanceof WebPaymentMessage ? (WebPaymentMessage) serializableExtra : null;
            if (webPaymentMessage != null) {
                checkoutFragment.getViewModel().onPaymentResult(webPaymentMessage);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BaseRouter router_delegate$lambda$0() {
        return new BaseRouter();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CheckOutViewModel viewModel_delegate$lambda$0(CheckoutFragment checkoutFragment) {
        t5.d dVar = new t5.d((t5.a) null, 1, (DefaultConstructorMarker) null);
        dVar.c(u1.a.e, checkoutFragment.requireActivity().getApplication());
        return (CheckOutViewModel) CheckOutViewModel.INSTANCE.getFactory().create(CheckOutViewModel.class, dVar);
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
        return ViewKt.localize((Fragment) this, "page_intro.title.pagetitle.text");
    }

    public void onDestroy() {
        super/*androidx.fragment.app.Fragment*/.onDestroy();
        this.updatedItemAdapter = null;
        this.availableItemAdapter = null;
        this.unavailableItemAdapter = null;
    }

    @Override // com.disney.hkdlcore.views.bases.HKDLBaseFragment
    public void onIntentLauncherResult(ActivityResult result, int requestCode) {
        Intrinsics.checkNotNullParameter(result, "result");
        super.onIntentLauncherResult(result, requestCode);
        if (requestCode == 100001) {
            if (result.b() == -1) {
                CheckOutViewModel viewModel = getViewModel();
                String listingsId = getArgs().getListingsId();
                Intrinsics.checkNotNullExpressionValue(listingsId, "getListingsId(...)");
                viewModel.postLoginSuccess(listingsId);
                return;
            }
            v1 v1VarA = androidx.navigation.fragment.c.a(this);
            if (v1VarA instanceof v1) {
                NavigationController.popBackStack(v1VarA);
            } else {
                v1VarA.S();
            }
        }
    }

    public void onPause() {
        super.onPause();
        getViewModel().stopPollingWaitTimeProperty();
    }

    public void onResume() {
        super.onResume();
        ConstraintLayout constraintLayout = getBinding().container;
        Intrinsics.checkNotNullExpressionValue(constraintLayout, "container");
        constraintLayout.setVisibility(0);
        CheckOutViewModel viewModel = getViewModel();
        String listingsId = getArgs().getListingsId();
        Intrinsics.checkNotNullExpressionValue(listingsId, "getListingsId(...)");
        CheckOutViewModel.startRefresh$default(viewModel, listingsId, (PricesCalculateData) ((Map) get_productViewModel().getPriceCalculateResponses().getValue()).get(getArgs().getListingsId()), null, false, null, 28, null);
    }

    public void onStart() {
        super.onStart();
        kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass1(null), 3, (Object) null);
    }

    @Override // com.disney.hkdlcore.views.interfaces.ViewBindingOwner
    public CommerceCheckoutBinding createViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
        CommerceCheckoutBinding commerceCheckoutBindingInflate = CommerceCheckoutBinding.inflate(layoutInflater);
        Intrinsics.checkNotNullExpressionValue(commerceCheckoutBindingInflate, "inflate(...)");
        return commerceCheckoutBindingInflate;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.hkdlcore.views.bases.HKDLBaseFragment
    @SuppressLint({"UseKtx"})
    public void onViewCreated(CommerceCheckoutBinding commerceCheckoutBinding) throws NoWhenBranchMatchedException {
        androidx.activity.t0 onBackPressedDispatcher;
        Intrinsics.checkNotNullParameter(commerceCheckoutBinding, "<this>");
        LoadingXKt.setLoading(this, LoadingState.FullScreenLoadingEnableToolbar.INSTANCE);
        LinearLayout linearLayout = commerceCheckoutBinding.checkoutInfoContainer;
        linearLayout.setContentDescription(AutomationID.GENERAL_CON_CHECKOUT_INFO.getValue());
        linearLayout.setImportantForAccessibility(1);
        TextView textView = commerceCheckoutBinding.itemCount;
        textView.setContentDescription(AutomationID.GENERAL_CON_CHECKOUT_INFO_LBL_NO_OF_ITEMS.getValue());
        textView.setImportantForAccessibility(1);
        HyperionButton hyperionButton = commerceCheckoutBinding.cleaAllButton;
        hyperionButton.setContentDescription(AutomationID.GENERAL_CON_CHECKOUT_INFO_BTN_CLEAR.getValue());
        hyperionButton.setImportantForAccessibility(1);
        LinearLayout linearLayout2 = commerceCheckoutBinding.paymentMethodContainer;
        linearLayout2.setContentDescription(AutomationID.GENERAL_CON_PAYMENT_METHOD.getValue());
        linearLayout2.setImportantForAccessibility(1);
        ComposeView composeView = commerceCheckoutBinding.paymentMethodTitleContainer;
        composeView.setContentDescription(AutomationID.GENERAL_CON_PAYMENT_METHOD_LBL_TITLE.getValue());
        composeView.setImportantForAccessibility(1);
        LinearLayout linearLayout3 = commerceCheckoutBinding.contactInfoContainer;
        linearLayout3.setContentDescription(AutomationID.GENERAL_CON_CONTACT_INFO.getValue());
        linearLayout3.setImportantForAccessibility(1);
        LinearLayout linearLayout4 = commerceCheckoutBinding.contactInfoTitleContainer;
        linearLayout4.setContentDescription(AutomationID.GENERAL_CON_CONTACT_INFO_LBL_TITLE.getValue());
        linearLayout4.setImportantForAccessibility(1);
        TextView textView2 = commerceCheckoutBinding.contactInfoSubtitle;
        textView2.setContentDescription(AutomationID.GENERAL_CON_CONTACT_INFO_LBL_DESCR.getValue());
        textView2.setImportantForAccessibility(1);
        TextView textView3 = commerceCheckoutBinding.contactInfoLabel;
        textView3.setContentDescription(AutomationID.GENERAL_CON_CONTACT_INFO_LBL_REQUIRED.getValue());
        textView3.setImportantForAccessibility(1);
        TextFieldView textFieldView = commerceCheckoutBinding.firstName;
        AutomationID automationID = AutomationID.GENERAL_CON_CONTACT_INFO_CON_TEXT_FIELD_TYPE;
        textFieldView.setContentDescription(ViewXKt.applyValue(automationID, MapsKt.mapOf(TuplesKt.to("{type}", "FirstName"))));
        textFieldView.setImportantForAccessibility(1);
        TextFieldView textFieldView2 = commerceCheckoutBinding.lastName;
        textFieldView2.setContentDescription(ViewXKt.applyValue(automationID, MapsKt.mapOf(TuplesKt.to("{type}", "LastName"))));
        textFieldView2.setImportantForAccessibility(1);
        TextFieldView textFieldView3 = commerceCheckoutBinding.email;
        textFieldView3.setContentDescription(ViewXKt.applyValue(automationID, MapsKt.mapOf(TuplesKt.to("{type}", "Email"))));
        textFieldView3.setImportantForAccessibility(1);
        TextView textView4 = commerceCheckoutBinding.contactInfoTnc;
        textView4.setContentDescription(AutomationID.GENERAL_CON_CONTACT_INFO_LBL_AGREEMENT.getValue());
        textView4.setImportantForAccessibility(1);
        LinearLayout linearLayout5 = commerceCheckoutBinding.stickyBottomContainer;
        linearLayout5.setContentDescription(AutomationID.GENERAL_CON_CHECKOUT_SUMMARY.getValue());
        linearLayout5.setImportantForAccessibility(1);
        TextView textView5 = commerceCheckoutBinding.totalSumLabel;
        textView5.setContentDescription(AutomationID.GENERAL_CON_CHECKOUT_SUMMARY_LBL_TOTAL.getValue());
        textView5.setImportantForAccessibility(1);
        TextView textView6 = commerceCheckoutBinding.totalSum;
        textView6.setContentDescription(AutomationID.GENERAL_CON_CHECKOUT_SUMMARY_LBL_TOTAL_VALUE.getValue());
        textView6.setImportantForAccessibility(1);
        commerceCheckoutBinding.checkoutButton.setContentDescription(AutomationID.GENERAL_CON_CHECKOUT_SUMMARY_BTN_CHECKOUT.getValue());
        getParentFragmentManager().K1(CheckOutViewModel.REQUEST_KEY_CHECK_OUT_POP_UP, this, new androidx.fragment.app.i0() { // from class: com.disney.commerce.hkdlcommercelib.features.checkout.b
            public final void a(String str, Bundle bundle) {
                CheckoutFragment.onViewCreated$lambda$17(this.a, str, bundle);
            }
        });
        getParentFragmentManager().K1(MembershipViewModel.REQUEST_KEY_MEMBERSHIP_FRAGMENT, this, new androidx.fragment.app.i0() { // from class: com.disney.commerce.hkdlcommercelib.features.checkout.d
            public final void a(String str, Bundle bundle) {
                CheckoutFragment.onViewCreated$lambda$18(this.a, str, bundle);
            }
        });
        getParentFragmentManager().K1(VoucherViewModelV2.REQUEST_KEY_VOUCHER_FRAGMENT, this, new androidx.fragment.app.i0() { // from class: com.disney.commerce.hkdlcommercelib.features.checkout.f
            public final void a(String str, Bundle bundle) {
                CheckoutFragment.onViewCreated$lambda$19(this.a, str, bundle);
            }
        });
        getViewModel().setProductViewModel(get_productViewModel());
        getViewModel().setPaymentProfileViewModel(get_paymentProfileViewModel());
        CheckOutViewModel viewModel = getViewModel();
        String listingsId = getArgs().getListingsId();
        Intrinsics.checkNotNullExpressionValue(listingsId, "getListingsId(...)");
        viewModel.updateUnavailable(listingsId);
        HKDLToolbar hKDLToolbar = commerceCheckoutBinding.toolbar;
        hKDLToolbar.setNavbarType(new NavbarType.Back(ViewKt.localize((Fragment) this, "page_intro.title.pagetitle.text"), false, new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.checkout.g
            public final Object invoke() {
                return CheckoutFragment.onViewCreated$lambda$20$0(this.a);
            }
        }, 2, null));
        FrameLayout root = hKDLToolbar.getBinding().getRoot();
        root.setImportantForAccessibility(1);
        root.setContentDescription(AutomationID.GENERAL_CON_HEADER.getValue());
        hKDLToolbar.getBinding().toolbarIconLeft.setContentDescription(AutomationID.GENERAL_CON_HEADER_BTN_BACK.getValue());
        TextView textView7 = hKDLToolbar.getBinding().toolbarTitle;
        hKDLToolbar.getBinding().toolbarTitle.setContentDescription(AutomationID.GENERAL_CON_HEADER_LBL_TITLE.getValue());
        textView7.setImportantForAccessibility(1);
        textView7.setTextColor(androidx.core.content.a.getColor(textView7.getContext(), R.color.hyperion_slate_900));
        TextFieldView textFieldView4 = getBinding().lastName;
        textFieldView4.setEditTextFilter(new InputFilter[]{new InputFilter.LengthFilter(100)});
        textFieldView4.setAfterTextChangeListener(new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.checkout.h
            public final Object invoke(Object obj) {
                return CheckoutFragment.onViewCreated$lambda$21$0(this.a, (String) obj);
            }
        });
        TextFieldView textFieldView5 = getBinding().firstName;
        textFieldView5.setEditTextFilter(new InputFilter[]{new InputFilter.LengthFilter(100)});
        textFieldView5.setAfterTextChangeListener(new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.checkout.i
            public final Object invoke(Object obj) {
                return CheckoutFragment.onViewCreated$lambda$22$0(this.a, (String) obj);
            }
        });
        TextFieldView textFieldView6 = getBinding().email;
        textFieldView6.setEditTextFilter(new InputFilter[]{new InputFilter.LengthFilter(100)});
        textFieldView6.setAfterTextChangeListener(new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.checkout.j
            public final Object invoke(Object obj) {
                return CheckoutFragment.onViewCreated$lambda$23$0(this.a, (String) obj);
            }
        });
        getBinding().cleaAllButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.commerce.hkdlcommercelib.features.checkout.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CheckoutFragment.onViewCreated$lambda$24(this.a, view);
            }
        });
        getBinding().checkoutButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.commerce.hkdlcommercelib.features.checkout.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CheckoutFragment.onViewCreated$lambda$25(this.a, view);
            }
        });
        RecyclerView recyclerView = getBinding().updatedItemRecyclerView;
        RecyclerView.h hVar = this.updatedItemAdapter;
        if (hVar != null) {
            hVar.setOnClick(new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.checkout.n
                public final Object invoke(Object obj) {
                    return CheckoutFragment.onViewCreated$lambda$26$0$0(this.a, ((Integer) obj).intValue());
                }
            }, new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.checkout.m
                public final Object invoke(Object obj) {
                    return CheckoutFragment.onViewCreated$lambda$26$0$1(this.a, ((Integer) obj).intValue());
                }
            }, new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.checkout.t
                public final Object invoke(Object obj) {
                    return CheckoutFragment.onViewCreated$lambda$26$0$2(this.a, (Pair) obj);
                }
            }, new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.checkout.u
                public final Object invoke(Object obj) {
                    return CheckoutFragment.onViewCreated$lambda$26$0$3(this.a, (Pair) obj);
                }
            });
        } else {
            hVar = null;
        }
        recyclerView.setAdapter(hVar);
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
        recyclerView.setNestedScrollingEnabled(false);
        recyclerView.setHasFixedSize(false);
        Intrinsics.checkNotNull(recyclerView);
        ViewKt.replaceItemDecorations(recyclerView, new MarginDecoration(0, 0, 0, recyclerView.getContext().getResources().getDimensionPixelSize(R.dimen.margin_normal), 7, null));
        RecyclerView recyclerView2 = getBinding().availableItemRecyclerView;
        RecyclerView.h hVar2 = this.availableItemAdapter;
        if (hVar2 != null) {
            hVar2.setOnClick(new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.checkout.v
                public final Object invoke(Object obj) {
                    return CheckoutFragment.onViewCreated$lambda$27$0$0(this.a, ((Integer) obj).intValue());
                }
            }, new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.checkout.w
                public final Object invoke(Object obj) {
                    return CheckoutFragment.onViewCreated$lambda$27$0$1(this.a, ((Integer) obj).intValue());
                }
            }, new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.checkout.x
                public final Object invoke(Object obj) {
                    return CheckoutFragment.onViewCreated$lambda$27$0$2(this.a, (Pair) obj);
                }
            }, new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.checkout.y
                public final Object invoke(Object obj) {
                    return CheckoutFragment.onViewCreated$lambda$27$0$3(this.a, (Pair) obj);
                }
            });
        } else {
            hVar2 = null;
        }
        recyclerView2.setAdapter(hVar2);
        recyclerView2.setLayoutManager(new LinearLayoutManager(recyclerView2.getContext()));
        recyclerView2.setNestedScrollingEnabled(false);
        recyclerView2.setHasFixedSize(false);
        Intrinsics.checkNotNull(recyclerView2);
        ViewKt.replaceItemDecorations(recyclerView2, new MarginDecoration(0, 0, 0, recyclerView2.getContext().getResources().getDimensionPixelSize(R.dimen.margin_normal), 7, null));
        RecyclerView recyclerView3 = getBinding().unavailableItemRecyclerView;
        RecyclerView.h hVar3 = this.unavailableItemAdapter;
        if (hVar3 != null) {
            hVar3.setOnClick(new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.checkout.z
                public final Object invoke(Object obj) {
                    return CheckoutFragment.onViewCreated$lambda$28$0$0(this.a, ((Integer) obj).intValue());
                }
            }, new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.checkout.a0
                public final Object invoke(Object obj) {
                    return CheckoutFragment.onViewCreated$lambda$28$0$1(this.a, ((Integer) obj).intValue());
                }
            }, new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.checkout.c
                public final Object invoke(Object obj) {
                    return CheckoutFragment.onViewCreated$lambda$28$0$2(this.a, (Pair) obj);
                }
            }, new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.checkout.e
                public final Object invoke(Object obj) {
                    return CheckoutFragment.onViewCreated$lambda$28$0$3(this.a, (Pair) obj);
                }
            });
        } else {
            hVar3 = null;
        }
        recyclerView3.setAdapter(hVar3);
        recyclerView3.setLayoutManager(new LinearLayoutManager(recyclerView3.getContext()));
        recyclerView3.setNestedScrollingEnabled(false);
        recyclerView3.setHasFixedSize(false);
        Intrinsics.checkNotNull(recyclerView3);
        ViewKt.replaceItemDecorations(recyclerView3, new MarginDecoration(0, 0, 0, recyclerView3.getContext().getResources().getDimensionPixelSize(R.dimen.margin_normal), 7, null));
        kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass30(commerceCheckoutBinding, null), 3, (Object) null);
        androidx.activity.o0 o0Var = new androidx.activity.o0() { // from class: com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutFragment$onViewCreated$callback$1
            {
                super(true);
            }

            public void handleOnBackPressed() {
                this.this$0.getViewModel().onClickBackButton();
            }
        };
        androidx.fragment.app.r activity = getActivity();
        if (activity == null || (onBackPressedDispatcher = activity.getOnBackPressedDispatcher()) == null) {
            return;
        }
        androidx.lifecycle.e0 viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        onBackPressedDispatcher.g(viewLifecycleOwner, o0Var);
    }

    @Override // com.disney.hkdlcore.views.bases.HKDLBaseFragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass31(null), 3, (Object) null);
        kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass32(null), 3, (Object) null);
        kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass33(null), 3, (Object) null);
        kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass34(null), 3, (Object) null);
        kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass35(null), 3, (Object) null);
        kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass36(null), 3, (Object) null);
        kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass37(null), 3, (Object) null);
        kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass38(null), 3, (Object) null);
        kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass39(null), 3, (Object) null);
        kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass40(null), 3, (Object) null);
        kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass41(null), 3, (Object) null);
        kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass42(null), 3, (Object) null);
        kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass43(null), 3, (Object) null);
        kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass44(null), 3, (Object) null);
        kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass45(null), 3, (Object) null);
        kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass46(null), 3, (Object) null);
        kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass47(null), 3, (Object) null);
        kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass48(null), 3, (Object) null);
        kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass49(null), 3, (Object) null);
        kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass50(null), 3, (Object) null);
        kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass51(null), 3, (Object) null);
        kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass52(null), 3, (Object) null);
        kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass53(null), 3, (Object) null);
        kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass54(null), 3, (Object) null);
        kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass55(null), 3, (Object) null);
        kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass56(null), 3, (Object) null);
        kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass57(null), 3, (Object) null);
        kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass58(null), 3, (Object) null);
        kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass59(null), 3, (Object) null);
        kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass60(null), 3, (Object) null);
        kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass61(null), 3, (Object) null);
        kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass62(null), 3, (Object) null);
        kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass63(null), 3, (Object) null);
        kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass64(null), 3, (Object) null);
        kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass65(null), 3, (Object) null);
        kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass66(null), 3, (Object) null);
        kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass67(null), 3, (Object) null);
        kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass68(null), 3, (Object) null);
    }
}
