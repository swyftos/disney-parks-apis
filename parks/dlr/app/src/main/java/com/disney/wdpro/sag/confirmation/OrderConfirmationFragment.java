package com.disney.wdpro.sag.confirmation;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.r;
import androidx.lifecycle.v1;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.fnb.commons.k;
import com.disney.wdpro.fnb.commons.util.h;
import com.disney.wdpro.payments.models.enums.CardTypeEnum;
import com.disney.wdpro.payments.models.enums.IssuerNameEnum;
import com.disney.wdpro.profile_ui.R;
import com.disney.wdpro.sag.ScanAndGoActivity;
import com.disney.wdpro.sag.base.CheckoutConfirmationFragment;
import com.disney.wdpro.sag.checkout.model.CheckoutItem;
import com.disney.wdpro.sag.checkout.model.Discount;
import com.disney.wdpro.sag.checkout.model.Fee;
import com.disney.wdpro.sag.checkout.model.OrderTotal;
import com.disney.wdpro.sag.common.custom.ConfirmationLabelValueView;
import com.disney.wdpro.sag.common.custom.DisneyUnevenPriceView;
import com.disney.wdpro.sag.common.custom.PaymentMethodView;
import com.disney.wdpro.sag.common.custom.StoredValueCardView;
import com.disney.wdpro.sag.common.ext.BagItemsExtKt;
import com.disney.wdpro.sag.common.ext.BitmapExtensionsKt;
import com.disney.wdpro.sag.common.ext.FragmentExtensionsKt;
import com.disney.wdpro.sag.common.ext.ScanAndGoExtensionsKt;
import com.disney.wdpro.sag.common.ext.ViewExtensionsKt;
import com.disney.wdpro.sag.common.header.HeaderManager;
import com.disney.wdpro.sag.confirmation.di.OrderConfirmationModule;
import com.disney.wdpro.sag.confirmation.model.PaymentSummaryModel;
import com.disney.wdpro.sag.confirmation.view.OrderConfirmationDvicBannerView;
import com.disney.wdpro.sag.data.datasource.database.orders.OrderPaymentMethod;
import com.disney.wdpro.sag.data.datasource.database.orders.OrderStore;
import com.disney.wdpro.sag.data.service.ScanAndGoApiPathConstants;
import com.disney.wdpro.sag.data.service.model.DvicBannerContent;
import com.disney.wdpro.sag.databinding.FragmentScanandgoOrderConfirmationBinding;
import com.disney.wdpro.sag.find_merchandise.hybrid.FindMerchHybridPlugin;
import com.disney.wdpro.sag.util.BannerUtils;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.disney.wdpro.support.views.HyperionButton;
import com.google.zxing.l;
import com.google.zxing.w;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000Ú\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\t\b\u0007\u0018\u0000 \u0081\u00012\u00020\u00012\u00020\u0002:\u0002\u0081\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u0004J\u0017\u0010\r\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000f\u0010\u0004J\u0017\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0010\u0010\tJ\u0017\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0018\u001a\u00020\u00072\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0017\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J/\u0010\u001e\u001a\u00020\u00072\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u001a2\u0006\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ'\u0010\"\u001a\u00020!2\u0006\u0010 \u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\"\u0010#J'\u0010%\u001a\u00020$2\u0006\u0010 \u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u000bH\u0002¢\u0006\u0004\b%\u0010&J\u001f\u0010(\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010'\u001a\u00020\u000bH\u0002¢\u0006\u0004\b(\u0010)JW\u00104\u001a\u00020\u00072\u0006\u0010+\u001a\u00020*2\u000e\u0010-\u001a\n\u0012\u0004\u0012\u00020,\u0018\u00010\u001a2\u000e\u0010.\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u001a2\u0006\u0010/\u001a\u00020\u000b2\u0006\u00101\u001a\u0002002\u000e\u00103\u001a\n\u0012\u0004\u0012\u000202\u0018\u00010\u001aH\u0002¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\u0007H\u0002¢\u0006\u0004\b6\u0010\u0004J\u0017\u00109\u001a\u00020\u00072\u0006\u00108\u001a\u000207H\u0002¢\u0006\u0004\b9\u0010:J\u0017\u0010<\u001a\u00020\u00072\u0006\u00108\u001a\u00020;H\u0002¢\u0006\u0004\b<\u0010=J\u001f\u0010@\u001a\u00020\u00072\u0006\u0010>\u001a\u00020\u000b2\u0006\u0010?\u001a\u00020\u000bH\u0002¢\u0006\u0004\b@\u0010)J%\u0010D\u001a\u00020\u00072\f\u0010B\u001a\b\u0012\u0004\u0012\u00020A0\u001a2\u0006\u0010C\u001a\u00020\u000bH\u0002¢\u0006\u0004\bD\u0010EJ\u0017\u0010F\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\bF\u0010\u000eJ\u000f\u0010G\u001a\u00020\u0007H\u0002¢\u0006\u0004\bG\u0010\u0004J\u0019\u0010J\u001a\u00020\u000b2\b\u0010I\u001a\u0004\u0018\u00010HH\u0002¢\u0006\u0004\bJ\u0010KJ\u000f\u0010L\u001a\u00020\u0007H\u0002¢\u0006\u0004\bL\u0010\u0004J\u000f\u0010M\u001a\u00020\u0007H\u0002¢\u0006\u0004\bM\u0010\u0004J\u0019\u0010P\u001a\u00020\u00072\b\u0010O\u001a\u0004\u0018\u00010NH\u0002¢\u0006\u0004\bP\u0010QJ\u000f\u0010S\u001a\u00020RH\u0016¢\u0006\u0004\bS\u0010TJ+\u0010[\u001a\u00020R2\u0006\u0010V\u001a\u00020U2\b\u0010X\u001a\u0004\u0018\u00010W2\b\u0010Z\u001a\u0004\u0018\u00010YH\u0016¢\u0006\u0004\b[\u0010\\J\u0019\u0010]\u001a\u00020\u00072\b\u0010Z\u001a\u0004\u0018\u00010YH\u0016¢\u0006\u0004\b]\u0010^J\u000f\u0010_\u001a\u00020\u0007H\u0016¢\u0006\u0004\b_\u0010\u0004J\u001f\u0010b\u001a\u00020\u00072\u0006\u0010`\u001a\u00020\u000b2\u0006\u0010a\u001a\u00020\u000bH\u0016¢\u0006\u0004\bb\u0010)R\u0016\u0010d\u001a\u00020c8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bd\u0010eR(\u0010h\u001a\b\u0012\u0004\u0012\u00020g0f8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bh\u0010i\u001a\u0004\bj\u0010k\"\u0004\bl\u0010mR\"\u0010o\u001a\u00020n8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bo\u0010p\u001a\u0004\bq\u0010r\"\u0004\bs\u0010tR\u0016\u0010\u0006\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010uR\u0016\u0010w\u001a\u00020v8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bw\u0010xR\u0016\u0010z\u001a\u00020y8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bz\u0010{R\u001c\u0010\u0080\u0001\u001a\u00020g8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b|\u0010}\u001a\u0004\b~\u0010\u007f¨\u0006\u0082\u0001"}, d2 = {"Lcom/disney/wdpro/sag/confirmation/OrderConfirmationFragment;", "Lcom/disney/wdpro/sag/base/CheckoutConfirmationFragment;", "Lcom/disney/wdpro/sag/confirmation/view/OrderConfirmationDvicBannerView$Listener;", "<init>", "()V", "", "isPurchase", "", "initHeader", "(Z)V", "exitScanAndGoFlow", "", OrderConfirmationFragment.PARAM_LOCAL_ORDER_ID, "initViews", "(Ljava/lang/String;)V", "checkForLowDensityScreensOrBigFontText", "setMyPurchasesButton", "Lcom/disney/wdpro/sag/data/datasource/database/orders/OrderStore;", ScanAndGoApiPathConstants.PATH_FACILITY, "initStoreInfo", "(Lcom/disney/wdpro/sag/data/datasource/database/orders/OrderStore;)V", "Lcom/disney/wdpro/sag/data/datasource/database/orders/OrderPaymentMethod;", "paymentMethod", "cardNumberLabel", "initCreditCardInfo", "(Lcom/disney/wdpro/sag/data/datasource/database/orders/OrderPaymentMethod;Ljava/lang/String;)V", "", "paymentMethods", "lblGiftCard", "lblRewardCard", "initGiftOrRewardsCardInfo", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "orderPaymentMethod", "Lcom/disney/wdpro/sag/common/custom/StoredValueCardView;", "buildStoredValueCardView", "(Lcom/disney/wdpro/sag/data/datasource/database/orders/OrderPaymentMethod;Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/sag/common/custom/StoredValueCardView;", "Lcom/disney/wdpro/sag/common/custom/PaymentMethodView;", "buildPaymentMethodView", "(Lcom/disney/wdpro/sag/data/datasource/database/orders/OrderPaymentMethod;Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/sag/common/custom/PaymentMethodView;", "lblOrderId", "initOrderConfirmationLabel", "(Ljava/lang/String;Ljava/lang/String;)V", "Lcom/disney/wdpro/sag/checkout/model/OrderTotal;", "orderTotal", "Lcom/disney/wdpro/sag/checkout/model/Discount;", "discounts", "storedValueCards", "lblTotalPrice", "Lcom/disney/wdpro/sag/confirmation/model/PaymentSummaryModel;", "paymentSummaryModel", "Lcom/disney/wdpro/sag/checkout/model/Fee;", "miscFees", "handleOrderTotalChange", "(Lcom/disney/wdpro/sag/checkout/model/OrderTotal;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Lcom/disney/wdpro/sag/confirmation/model/PaymentSummaryModel;Ljava/util/List;)V", "initObservers", "Lcom/disney/wdpro/sag/confirmation/OrderConfirmationViewModel$OrderConfirmationStates;", "state", "handleStateChange", "(Lcom/disney/wdpro/sag/confirmation/OrderConfirmationViewModel$OrderConfirmationStates;)V", "Lcom/disney/wdpro/sag/confirmation/OrderConfirmationViewModel$OrderConfirmationStates$LoadedState;", "showOrderConfirmationData", "(Lcom/disney/wdpro/sag/confirmation/OrderConfirmationViewModel$OrderConfirmationStates$LoadedState;)V", "errorTitle", "errorMessage", FindMerchHybridPlugin.KEY_NAME_SHOW_ERROR_BANNER, "Lcom/disney/wdpro/sag/checkout/model/CheckoutItem;", "items", "lblTotalItems", "setItemsData", "(Ljava/util/List;Ljava/lang/String;)V", "drawLocalOrderIdIntoQRCode", "goToMyPurchases", "Lcom/disney/wdpro/payments/models/enums/IssuerNameEnum;", "cardIssuer", "getContentDescriptionCardNameForCards", "(Lcom/disney/wdpro/payments/models/enums/IssuerNameEnum;)Ljava/lang/String;", "setBrightnessToMaxIfIsPurchase", "restoreBrightnessIfIsPurchase", "Lcom/disney/wdpro/sag/data/service/model/DvicBannerContent;", "model", "hideOrShowDvicBanner", "(Lcom/disney/wdpro/sag/data/service/model/DvicBannerContent;)V", "Landroid/view/View;", "getRootView", "()Landroid/view/View;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onActivityCreated", "(Landroid/os/Bundle;)V", "onDestroy", "url", "analytics", "onDvicBannerClick", "Lcom/disney/wdpro/sag/databinding/FragmentScanandgoOrderConfirmationBinding;", "binding", "Lcom/disney/wdpro/sag/databinding/FragmentScanandgoOrderConfirmationBinding;", "Lcom/disney/wdpro/fnb/commons/k;", "Lcom/disney/wdpro/sag/confirmation/OrderConfirmationViewModel;", "viewModelFactory", "Lcom/disney/wdpro/fnb/commons/k;", "getViewModelFactory$scan_and_go_lib_release", "()Lcom/disney/wdpro/fnb/commons/k;", "setViewModelFactory$scan_and_go_lib_release", "(Lcom/disney/wdpro/fnb/commons/k;)V", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/commons/x;", "getTime", "()Lcom/disney/wdpro/commons/x;", "setTime", "(Lcom/disney/wdpro/commons/x;)V", "Z", "", OrderConfirmationFragment.PURCHASE_DATE, "J", "", "previousBrightness", "F", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/disney/wdpro/sag/confirmation/OrderConfirmationViewModel;", "viewModel", "Companion", "scan-and-go-lib_release"}, k = 1, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrderConfirmationFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrderConfirmationFragment.kt\ncom/disney/wdpro/sag/confirmation/OrderConfirmationFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,476:1\n1869#2,2:477\n3106#2,5:479\n*S KotlinDebug\n*F\n+ 1 OrderConfirmationFragment.kt\ncom/disney/wdpro/sag/confirmation/OrderConfirmationFragment\n*L\n199#1:477,2\n269#1:479,5\n*E\n"})
public final class OrderConfirmationFragment extends CheckoutConfirmationFragment implements OrderConfirmationDvicBannerView.Listener {
    public static final double BARCODE_MARGIN_OFFSET = 0.12d;

    @NotNull
    private static final String DISNEY_VISA_CARD_BRAND_NAME = "DISNEY_VISA";

    @NotNull
    private static final String FRAGMENT_TAG = "OrderConfirmationFragmentTag";
    private static final float GUIDE_PERCENTAGE_FOR_LOW_DENSITIES = 0.6f;
    public static final double INITIAL_MARGIN_EXTENSION = 1.12d;
    private static final float MAX_BRIGHTNESS = 1.0f;
    private static final long NO_DATE_AVAILABLE = 0;

    @NotNull
    private static final String PARAM_LOCAL_ORDER_ID = "localOrderId";

    @NotNull
    public static final String PAST_ORDER = "pastOrder";

    @NotNull
    public static final String PURCHASE_DATE = "purchaseDate";
    private static final int SYSTEM_FONT_SIZE_NORMAL = 1;
    private FragmentScanandgoOrderConfirmationBinding binding;
    private long purchaseDate;

    @Inject
    public x time;

    @Inject
    public k<OrderConfirmationViewModel> viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private boolean isPurchase = true;
    private float previousBrightness = MAX_BRIGHTNESS;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel = LazyKt.lazy(LazyThreadSafetyMode.NONE, new Function0() { // from class: com.disney.wdpro.sag.confirmation.a
        public final Object invoke() {
            return OrderConfirmationFragment.viewModel_delegate$lambda$0(this.a);
        }
    });

    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0014\u001a\u00020\u0015H\u0002J(\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\u001bJ\u001c\u0010\u001d\u001a\u00020\f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/disney/wdpro/sag/confirmation/OrderConfirmationFragment$Companion;", "", "<init>", "()V", "PARAM_LOCAL_ORDER_ID", "", "FRAGMENT_TAG", "NO_DATE_AVAILABLE", "", "GUIDE_PERCENTAGE_FOR_LOW_DENSITIES", "", "SYSTEM_FONT_SIZE_NORMAL", "", "BARCODE_MARGIN_OFFSET", "", "INITIAL_MARGIN_EXTENSION", "PAST_ORDER", "PURCHASE_DATE", "MAX_BRIGHTNESS", "DISNEY_VISA_CARD_BRAND_NAME", "createInstance", "Lcom/disney/wdpro/sag/confirmation/OrderConfirmationFragment;", "createNavigationEntry", "Lcom/disney/wdpro/aligator/FragmentNavigationEntry;", OrderConfirmationFragment.PARAM_LOCAL_ORDER_ID, OrderConfirmationFragment.PURCHASE_DATE, "push", "", "isPurchase", "getImageCCFromIssuer", "cardIssuer", "Lcom/disney/wdpro/payments/models/enums/IssuerNameEnum;", "cardName", "scan-and-go-lib_release"}, k = 1, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class Companion {

        @Metadata(k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[IssuerNameEnum.values().length];
                try {
                    iArr[IssuerNameEnum.AMX.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[IssuerNameEnum.MAS.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[IssuerNameEnum.VIS.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[IssuerNameEnum.DNN.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[IssuerNameEnum.JCB.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[IssuerNameEnum.DIN.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[IssuerNameEnum.GC.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                try {
                    iArr[IssuerNameEnum.SV.ordinal()] = 8;
                } catch (NoSuchFieldError unused8) {
                }
                try {
                    iArr[IssuerNameEnum.CUP.ordinal()] = 9;
                } catch (NoSuchFieldError unused9) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final OrderConfirmationFragment createInstance() {
            return new OrderConfirmationFragment();
        }

        public static /* synthetic */ FragmentNavigationEntry createNavigationEntry$default(Companion companion, String str, long j, boolean z, boolean z2, int i, Object obj) {
            if ((i & 8) != 0) {
                z2 = false;
            }
            return companion.createNavigationEntry(str, j, z, z2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int getImageCCFromIssuer(IssuerNameEnum cardIssuer, String cardName) {
            switch (cardIssuer == null ? -1 : WhenMappings.$EnumSwitchMapping$0[cardIssuer.ordinal()]) {
                case 1:
                    return R.drawable.amex_icon;
                case ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS /* 2 */:
                    return R.drawable.mc_icon;
                case 3:
                    return Intrinsics.areEqual(cardName, OrderConfirmationFragment.DISNEY_VISA_CARD_BRAND_NAME) ? R.drawable.disneyvisa_icon_new : R.drawable.visa_icon;
                case 4:
                    return R.drawable.discover_icon;
                case ScanAndGoConstantsKt.TOTAL_COLONS_IN_PAYMENT_METHODS_ANALYTICS /* 5 */:
                    return R.drawable.jcb_icon;
                case 6:
                    return R.drawable.diners_icon;
                case 7:
                    return com.disney.wdpro.sag.R.drawable.disney_gift_card;
                case 8:
                    return com.disney.wdpro.sag.R.drawable.disney_reward_card;
                case 9:
                    return com.disney.wdpro.d.credit_card_union;
                default:
                    return 0;
            }
        }

        @NotNull
        public final FragmentNavigationEntry createNavigationEntry(@NotNull String localOrderId, long purchaseDate, boolean push, boolean isPurchase) {
            Intrinsics.checkNotNullParameter(localOrderId, OrderConfirmationFragment.PARAM_LOCAL_ORDER_ID);
            OrderConfirmationFragment orderConfirmationFragmentCreateInstance = createInstance();
            Bundle bundle = new Bundle();
            bundle.putString(OrderConfirmationFragment.PARAM_LOCAL_ORDER_ID, localOrderId);
            bundle.putBoolean(OrderConfirmationFragment.PAST_ORDER, isPurchase);
            bundle.putLong(OrderConfirmationFragment.PURCHASE_DATE, purchaseDate);
            orderConfirmationFragmentCreateInstance.setArguments(bundle);
            FragmentNavigationEntry.b bVarP = new FragmentNavigationEntry.b(orderConfirmationFragmentCreateInstance).withAnimations(new com.disney.wdpro.support.anim.e()).p(OrderConfirmationFragment.FRAGMENT_TAG);
            if (!push) {
                bVarP.m();
            }
            FragmentNavigationEntry fragmentNavigationEntryK = bVarP.k();
            Intrinsics.checkNotNullExpressionValue(fragmentNavigationEntryK, "build(...)");
            return fragmentNavigationEntryK;
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[IssuerNameEnum.values().length];
            try {
                iArr[IssuerNameEnum.AMX.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[IssuerNameEnum.MAS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[IssuerNameEnum.VIS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[IssuerNameEnum.DNN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[IssuerNameEnum.JCB.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[IssuerNameEnum.DIN.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[IssuerNameEnum.GC.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[IssuerNameEnum.SV.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[IssuerNameEnum.CUP.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [android.view.View, com.disney.wdpro.sag.common.custom.PaymentMethodView] */
    private final PaymentMethodView buildPaymentMethodView(OrderPaymentMethod orderPaymentMethod, String lblGiftCard, String lblRewardCard) {
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        ?? paymentMethodView = new PaymentMethodView(contextRequireContext, null, 0, 6, null);
        paymentMethodView.setCardNumber(orderPaymentMethod.getCardNumber());
        if (Intrinsics.areEqual(orderPaymentMethod.getCardType(), CardTypeEnum.GIFT_CARD.toString())) {
            paymentMethodView.setCardLabel(lblGiftCard);
            paymentMethodView.setCardImage(com.disney.wdpro.sag.R.drawable.disney_gift_card);
        } else {
            paymentMethodView.setCardLabel(lblRewardCard);
            paymentMethodView.setCardImage(com.disney.wdpro.sag.R.drawable.disney_reward_card);
        }
        paymentMethodView.setContentDescription(getString(com.disney.wdpro.sag.R.string.scanngo_accessibility_card_name_card_number, new Object[]{getContentDescriptionCardNameForCards(orderPaymentMethod.getCardIssuer()), paymentMethodView.getCardNumber()}));
        return paymentMethodView;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [android.view.View, com.disney.wdpro.sag.common.custom.StoredValueCardView] */
    private final StoredValueCardView buildStoredValueCardView(OrderPaymentMethod orderPaymentMethod, String lblGiftCard, String lblRewardCard) {
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        ?? storedValueCardView = new StoredValueCardView(contextRequireContext);
        storedValueCardView.setSubtitle(orderPaymentMethod.getCardNumber());
        if (Intrinsics.areEqual(orderPaymentMethod.getCardType(), CardTypeEnum.GIFT_CARD.toString())) {
            storedValueCardView.setTitle(lblGiftCard);
            String string = getString(com.disney.wdpro.sag.R.string.scanngo_negative_price_format, new Object[]{Float.valueOf(orderPaymentMethod.getAmount())});
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            storedValueCardView.setAmount(string);
        } else {
            storedValueCardView.setTitle(lblRewardCard);
            String string2 = getString(com.disney.wdpro.sag.R.string.scanngo_negative_price_format_no_dollar_sign, new Object[]{Float.valueOf(orderPaymentMethod.getAmount())});
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            storedValueCardView.setAmount(string2);
        }
        String string3 = getString(com.disney.wdpro.sag.R.string.scanngo_price_format, new Object[]{Float.valueOf(orderPaymentMethod.getAmount())});
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        storedValueCardView.setContentDescription(getString(com.disney.wdpro.sag.R.string.scanngo_accessibility_card_name_charged_dollars, new Object[]{storedValueCardView.getTitle(), string3}));
        return storedValueCardView;
    }

    private final void checkForLowDensityScreensOrBigFontText() {
        int i = getResources().getDisplayMetrics().densityDpi;
        float f = getResources().getConfiguration().fontScale;
        if (i <= 160 || f > MAX_BRIGHTNESS) {
            FragmentScanandgoOrderConfirmationBinding fragmentScanandgoOrderConfirmationBinding = this.binding;
            FragmentScanandgoOrderConfirmationBinding fragmentScanandgoOrderConfirmationBinding2 = null;
            if (fragmentScanandgoOrderConfirmationBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentScanandgoOrderConfirmationBinding = null;
            }
            fragmentScanandgoOrderConfirmationBinding.guideline.setGuidelinePercent(GUIDE_PERCENTAGE_FOR_LOW_DENSITIES);
            FragmentScanandgoOrderConfirmationBinding fragmentScanandgoOrderConfirmationBinding3 = this.binding;
            if (fragmentScanandgoOrderConfirmationBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentScanandgoOrderConfirmationBinding3 = null;
            }
            fragmentScanandgoOrderConfirmationBinding3.linearCurrentTime.setOrientation(1);
            FragmentScanandgoOrderConfirmationBinding fragmentScanandgoOrderConfirmationBinding4 = this.binding;
            if (fragmentScanandgoOrderConfirmationBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                fragmentScanandgoOrderConfirmationBinding2 = fragmentScanandgoOrderConfirmationBinding4;
            }
            fragmentScanandgoOrderConfirmationBinding2.linearCurrentTime.setGravity(1);
        }
    }

    private final void drawLocalOrderIdIntoQRCode(String localOrderId) {
        l lVar = new l();
        try {
            int iRoundToInt = MathKt.roundToInt(((double) FragmentExtensionsKt.getScreenWidth(this)) * 1.12d);
            id0.b bVarB = lVar.b(localOrderId, com.google.zxing.a.QR_CODE, iRoundToInt, iRoundToInt);
            Intrinsics.checkNotNullExpressionValue(bVarB, "encode(...)");
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iRoundToInt, iRoundToInt, Bitmap.Config.RGB_565);
            Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
            for (int i = 0; i < iRoundToInt; i++) {
                for (int i2 = 0; i2 < iRoundToInt; i2++) {
                    bitmapCreateBitmap.setPixel(i, i2, bVarB.f(i, i2) ? -16777216 : -1);
                }
            }
            Bitmap bitmapCrop = BitmapExtensionsKt.crop(bitmapCreateBitmap, 0.12d, 0.12d);
            FragmentScanandgoOrderConfirmationBinding fragmentScanandgoOrderConfirmationBinding = this.binding;
            if (fragmentScanandgoOrderConfirmationBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentScanandgoOrderConfirmationBinding = null;
            }
            fragmentScanandgoOrderConfirmationBinding.orderConfirmationBarcode.setImageBitmap(bitmapCrop);
        } catch (w e) {
            String message = e.getMessage();
            StringBuilder sb = new StringBuilder();
            sb.append("Exception occurred:  ");
            sb.append(message);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void exitScanAndGoFlow() {
        r activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    private final String getContentDescriptionCardNameForCards(IssuerNameEnum cardIssuer) {
        int i;
        switch (cardIssuer == null ? -1 : WhenMappings.$EnumSwitchMapping$0[cardIssuer.ordinal()]) {
            case 1:
                i = com.disney.wdpro.sag.R.string.payment_amex_card;
                break;
            case ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS /* 2 */:
                i = com.disney.wdpro.sag.R.string.payment_master_card;
                break;
            case 3:
                i = com.disney.wdpro.sag.R.string.payment_visa_card;
                break;
            case 4:
                i = com.disney.wdpro.sag.R.string.payment_discover_card;
                break;
            case ScanAndGoConstantsKt.TOTAL_COLONS_IN_PAYMENT_METHODS_ANALYTICS /* 5 */:
                i = com.disney.wdpro.sag.R.string.payment_jcb_card;
                break;
            case 6:
                i = com.disney.wdpro.sag.R.string.payment_diners_club_card;
                break;
            case 7:
                i = com.disney.wdpro.sag.R.string.payment_disney_gift_card;
                break;
            case 8:
                i = com.disney.wdpro.sag.R.string.payment_rewards_card;
                break;
            case 9:
                i = com.disney.wdpro.sag.R.string.payment_credit_china_union_pay;
                break;
            default:
                i = com.disney.wdpro.sag.R.string.empty_string;
                break;
        }
        String string = getString(i);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    private final OrderConfirmationViewModel getViewModel() {
        return (OrderConfirmationViewModel) this.viewModel.getValue();
    }

    private final void goToMyPurchases() {
        r activity = getActivity();
        if (activity != null) {
            activity.setResult(ScanAndGoActivity.BACK_TO_MY_PURCHASES);
        }
        r activity2 = getActivity();
        if (activity2 != null) {
            activity2.finish();
        }
    }

    private final void handleOrderTotalChange(OrderTotal orderTotal, List<Discount> discounts, List<OrderPaymentMethod> storedValueCards, String lblTotalPrice, PaymentSummaryModel paymentSummaryModel, List<Fee> miscFees) {
        float f;
        FragmentScanandgoOrderConfirmationBinding fragmentScanandgoOrderConfirmationBinding = this.binding;
        FragmentScanandgoOrderConfirmationBinding fragmentScanandgoOrderConfirmationBinding2 = null;
        if (fragmentScanandgoOrderConfirmationBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentScanandgoOrderConfirmationBinding = null;
        }
        DisneyUnevenPriceView disneyUnevenPriceView = fragmentScanandgoOrderConfirmationBinding.orderConfirmationPaymentBreakdown.totalDue;
        Intrinsics.checkNotNullExpressionValue(disneyUnevenPriceView, "totalDue");
        setOrderTotal(orderTotal, discounts, paymentSummaryModel, miscFees);
        if (storedValueCards != null) {
            Iterator<T> it = storedValueCards.iterator();
            double amount = 0.0d;
            while (it.hasNext()) {
                amount += (double) ((OrderPaymentMethod) it.next()).getAmount();
            }
            f = (float) amount;
        } else {
            f = 0.0f;
        }
        disneyUnevenPriceView.setPrice(Math.max(orderTotal.getTotal() - f, 0.0f));
        FragmentScanandgoOrderConfirmationBinding fragmentScanandgoOrderConfirmationBinding3 = this.binding;
        if (fragmentScanandgoOrderConfirmationBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentScanandgoOrderConfirmationBinding3 = null;
        }
        fragmentScanandgoOrderConfirmationBinding3.confirmationLabelValueTotalPrice.setLabelText(lblTotalPrice);
        FragmentScanandgoOrderConfirmationBinding fragmentScanandgoOrderConfirmationBinding4 = this.binding;
        if (fragmentScanandgoOrderConfirmationBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentScanandgoOrderConfirmationBinding4 = null;
        }
        ConfirmationLabelValueView confirmationLabelValueView = fragmentScanandgoOrderConfirmationBinding4.confirmationLabelValueTotalPrice;
        String string = getString(com.disney.wdpro.sag.R.string.scanngo_price_format, new Object[]{Float.valueOf(orderTotal.getTotal())});
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        confirmationLabelValueView.setValueText(string);
        FragmentScanandgoOrderConfirmationBinding fragmentScanandgoOrderConfirmationBinding5 = this.binding;
        if (fragmentScanandgoOrderConfirmationBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentScanandgoOrderConfirmationBinding5 = null;
        }
        ConstraintLayout constraintLayout = fragmentScanandgoOrderConfirmationBinding5.orderConfirmationPaymentBreakdown.totalPaymentDue;
        int i = com.disney.wdpro.sag.R.string.scanngo_accessibility_prices_are_in_us_dollar;
        FragmentScanandgoOrderConfirmationBinding fragmentScanandgoOrderConfirmationBinding6 = this.binding;
        if (fragmentScanandgoOrderConfirmationBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentScanandgoOrderConfirmationBinding2 = fragmentScanandgoOrderConfirmationBinding6;
        }
        constraintLayout.setContentDescription(getString(i, new Object[]{fragmentScanandgoOrderConfirmationBinding2.orderConfirmationPaymentBreakdown.labelTotalPaymentDue.getText(), disneyUnevenPriceView.getText()}));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void handleStateChange(OrderConfirmationViewModel.OrderConfirmationStates state) throws NoWhenBranchMatchedException {
        if (state instanceof OrderConfirmationViewModel.OrderConfirmationStates.LoadedState) {
            showOrderConfirmationData((OrderConfirmationViewModel.OrderConfirmationStates.LoadedState) state);
            return;
        }
        if (state instanceof OrderConfirmationViewModel.OrderConfirmationStates.ErrorState) {
            OrderConfirmationViewModel.OrderConfirmationStates.ErrorState errorState = (OrderConfirmationViewModel.OrderConfirmationStates.ErrorState) state;
            showErrorBanner(errorState.getErrorTitle(), errorState.getErrorMessage());
        } else {
            if (!(state instanceof OrderConfirmationViewModel.OrderConfirmationStates.DvicBanner)) {
                throw new NoWhenBranchMatchedException();
            }
            hideOrShowDvicBanner(((OrderConfirmationViewModel.OrderConfirmationStates.DvicBanner) state).getModel());
        }
    }

    private final void hideOrShowDvicBanner(DvicBannerContent model) {
        FragmentScanandgoOrderConfirmationBinding fragmentScanandgoOrderConfirmationBinding = this.binding;
        if (fragmentScanandgoOrderConfirmationBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentScanandgoOrderConfirmationBinding = null;
        }
        OrderConfirmationDvicBannerView orderConfirmationDvicBannerView = fragmentScanandgoOrderConfirmationBinding.confirmationDvicBanner;
        orderConfirmationDvicBannerView.setListener(this);
        orderConfirmationDvicBannerView.initViews(model);
    }

    private final void initCreditCardInfo(OrderPaymentMethod paymentMethod, String cardNumberLabel) {
        FragmentScanandgoOrderConfirmationBinding fragmentScanandgoOrderConfirmationBinding = null;
        if (paymentMethod == null) {
            FragmentScanandgoOrderConfirmationBinding fragmentScanandgoOrderConfirmationBinding2 = this.binding;
            if (fragmentScanandgoOrderConfirmationBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                fragmentScanandgoOrderConfirmationBinding = fragmentScanandgoOrderConfirmationBinding2;
            }
            ConstraintLayout constraintLayout = fragmentScanandgoOrderConfirmationBinding.orderConfirmationCreditCard;
            Intrinsics.checkNotNullExpressionValue(constraintLayout, "orderConfirmationCreditCard");
            ViewExtensionsKt.makeGone(constraintLayout);
            return;
        }
        FragmentScanandgoOrderConfirmationBinding fragmentScanandgoOrderConfirmationBinding3 = this.binding;
        if (fragmentScanandgoOrderConfirmationBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentScanandgoOrderConfirmationBinding3 = null;
        }
        fragmentScanandgoOrderConfirmationBinding3.orderConfirmationCreditCard.hideCardLabel();
        FragmentScanandgoOrderConfirmationBinding fragmentScanandgoOrderConfirmationBinding4 = this.binding;
        if (fragmentScanandgoOrderConfirmationBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentScanandgoOrderConfirmationBinding4 = null;
        }
        fragmentScanandgoOrderConfirmationBinding4.orderConfirmationCreditCard.setCardNumber(cardNumberLabel);
        FragmentScanandgoOrderConfirmationBinding fragmentScanandgoOrderConfirmationBinding5 = this.binding;
        if (fragmentScanandgoOrderConfirmationBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentScanandgoOrderConfirmationBinding5 = null;
        }
        fragmentScanandgoOrderConfirmationBinding5.orderConfirmationCreditCard.setCardImage(INSTANCE.getImageCCFromIssuer(paymentMethod.getCardIssuer(), paymentMethod.getCardName()));
        FragmentScanandgoOrderConfirmationBinding fragmentScanandgoOrderConfirmationBinding6 = this.binding;
        if (fragmentScanandgoOrderConfirmationBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentScanandgoOrderConfirmationBinding = fragmentScanandgoOrderConfirmationBinding6;
        }
        fragmentScanandgoOrderConfirmationBinding.orderConfirmationCreditCard.setContentDescription(getString(com.disney.wdpro.sag.R.string.scanngo_accessibility_card_name_on_file, new Object[]{getContentDescriptionCardNameForCards(paymentMethod.getCardIssuer()), cardNumberLabel}));
    }

    private final void initGiftOrRewardsCardInfo(List<OrderPaymentMethod> paymentMethods, String lblGiftCard, String lblRewardCard) {
        FragmentScanandgoOrderConfirmationBinding fragmentScanandgoOrderConfirmationBinding = this.binding;
        FragmentScanandgoOrderConfirmationBinding fragmentScanandgoOrderConfirmationBinding2 = null;
        if (fragmentScanandgoOrderConfirmationBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentScanandgoOrderConfirmationBinding = null;
        }
        LinearLayout linearLayout = fragmentScanandgoOrderConfirmationBinding.orderConfirmationPaymentBreakdown.linearStoredValueCards;
        Intrinsics.checkNotNullExpressionValue(linearLayout, "linearStoredValueCards");
        linearLayout.removeAllViews();
        FragmentScanandgoOrderConfirmationBinding fragmentScanandgoOrderConfirmationBinding3 = this.binding;
        if (fragmentScanandgoOrderConfirmationBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentScanandgoOrderConfirmationBinding3 = null;
        }
        fragmentScanandgoOrderConfirmationBinding3.linearOrderConfirmationGiftCards.removeAllViews();
        List<OrderPaymentMethod> list = paymentMethods;
        if (list == null || list.isEmpty()) {
            ViewExtensionsKt.makeGone(linearLayout);
            FragmentScanandgoOrderConfirmationBinding fragmentScanandgoOrderConfirmationBinding4 = this.binding;
            if (fragmentScanandgoOrderConfirmationBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                fragmentScanandgoOrderConfirmationBinding2 = fragmentScanandgoOrderConfirmationBinding4;
            }
            LinearLayout linearLayout2 = fragmentScanandgoOrderConfirmationBinding2.linearOrderConfirmationGiftCards;
            Intrinsics.checkNotNullExpressionValue(linearLayout2, "linearOrderConfirmationGiftCards");
            ViewExtensionsKt.makeGone(linearLayout2);
            return;
        }
        ViewExtensionsKt.makeVisible(linearLayout);
        FragmentScanandgoOrderConfirmationBinding fragmentScanandgoOrderConfirmationBinding5 = this.binding;
        if (fragmentScanandgoOrderConfirmationBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentScanandgoOrderConfirmationBinding5 = null;
        }
        LinearLayout linearLayout3 = fragmentScanandgoOrderConfirmationBinding5.linearOrderConfirmationGiftCards;
        Intrinsics.checkNotNullExpressionValue(linearLayout3, "linearOrderConfirmationGiftCards");
        ViewExtensionsKt.makeVisible(linearLayout3);
        for (OrderPaymentMethod orderPaymentMethod : paymentMethods) {
            linearLayout.addView(buildStoredValueCardView(orderPaymentMethod, lblGiftCard, lblRewardCard));
            ConstraintLayout constraintLayoutBuildPaymentMethodView = buildPaymentMethodView(orderPaymentMethod, lblGiftCard, lblRewardCard);
            FragmentScanandgoOrderConfirmationBinding fragmentScanandgoOrderConfirmationBinding6 = this.binding;
            if (fragmentScanandgoOrderConfirmationBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentScanandgoOrderConfirmationBinding6 = null;
            }
            fragmentScanandgoOrderConfirmationBinding6.linearOrderConfirmationGiftCards.addView(constraintLayoutBuildPaymentMethodView);
            ViewGroup.LayoutParams layoutParams = constraintLayoutBuildPaymentMethodView.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            ((LinearLayout.LayoutParams) layoutParams).bottomMargin = getResources().getDimensionPixelSize(com.disney.wdpro.sag.R.dimen.margin_small);
        }
    }

    private final void initHeader(boolean isPurchase) {
        HeaderManager headerManager = getHeaderManager();
        headerManager.showActionBarHeader();
        headerManager.showDismissNavigation();
        if (isPurchase) {
            headerManager.updateTitle(getString(com.disney.wdpro.sag.R.string.scanandgo_order_confirmation_screen_title));
            headerManager.setNavigationBehavior(new OrderConfirmationFragment$initHeader$1$1(this));
        } else {
            headerManager.updateTitle(getString(com.disney.wdpro.sag.R.string.scanngo_purchase_detail_screen_title));
            headerManager.hideDismissNavigation();
        }
        headerManager.modifyHeaderRightView(null);
    }

    private final void initObservers() {
        OrderConfirmationViewModel viewModel = getViewModel();
        viewModel.getOrderConfirmationStatesLiveData().removeObservers(getViewLifecycleOwner());
        viewModel.getOrderConfirmationStatesLiveData().observe(getViewLifecycleOwner(), new OrderConfirmationFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.sag.confirmation.c
            public final Object invoke(Object obj) {
                return OrderConfirmationFragment.initObservers$lambda$0$0(this.a, (OrderConfirmationViewModel.OrderConfirmationStates) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit initObservers$lambda$0$0(OrderConfirmationFragment orderConfirmationFragment, OrderConfirmationViewModel.OrderConfirmationStates orderConfirmationStates) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNull(orderConfirmationStates);
        orderConfirmationFragment.handleStateChange(orderConfirmationStates);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [android.view.View, com.disney.wdpro.sag.common.custom.ConfirmationLabelValueView] */
    private final void initOrderConfirmationLabel(String localOrderId, String lblOrderId) {
        FragmentScanandgoOrderConfirmationBinding fragmentScanandgoOrderConfirmationBinding = this.binding;
        if (fragmentScanandgoOrderConfirmationBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentScanandgoOrderConfirmationBinding = null;
        }
        ?? r1 = fragmentScanandgoOrderConfirmationBinding.confirmationLabelValueConfirmationId;
        r1.setLabelText(lblOrderId);
        r1.setValueText(localOrderId);
        r1.setContentDescription(r1.getLabelText() + ", " + ScanAndGoExtensionsKt.separateCharsBySpace(r1.getValueText()));
    }

    private final void initStoreInfo(OrderStore facility) {
        FragmentScanandgoOrderConfirmationBinding fragmentScanandgoOrderConfirmationBinding = this.binding;
        FragmentScanandgoOrderConfirmationBinding fragmentScanandgoOrderConfirmationBinding2 = null;
        if (fragmentScanandgoOrderConfirmationBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentScanandgoOrderConfirmationBinding = null;
        }
        fragmentScanandgoOrderConfirmationBinding.headerStore.storeName.setText(facility.getName());
        String ancestorName = facility.getAncestorName();
        FragmentScanandgoOrderConfirmationBinding fragmentScanandgoOrderConfirmationBinding3 = this.binding;
        if (fragmentScanandgoOrderConfirmationBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentScanandgoOrderConfirmationBinding2 = fragmentScanandgoOrderConfirmationBinding3;
        }
        TextView textView = fragmentScanandgoOrderConfirmationBinding2.headerStore.storeLocation;
        String ancestorLand = facility.getAncestorLand();
        if (ancestorLand != null && ancestorLand.length() != 0) {
            ancestorName = getResources().getString(com.disney.wdpro.sag.R.string.scanngo_store_location, facility.getAncestorLand(), ancestorName);
        }
        textView.setText(ancestorName);
    }

    private final void initViews(String localOrderId) {
        checkForLowDensityScreensOrBigFontText();
        FragmentScanandgoOrderConfirmationBinding fragmentScanandgoOrderConfirmationBinding = null;
        if (this.isPurchase) {
            FragmentScanandgoOrderConfirmationBinding fragmentScanandgoOrderConfirmationBinding2 = this.binding;
            if (fragmentScanandgoOrderConfirmationBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentScanandgoOrderConfirmationBinding2 = null;
            }
            LinearLayout linearLayout = fragmentScanandgoOrderConfirmationBinding2.linearContentPurchase;
            Intrinsics.checkNotNullExpressionValue(linearLayout, "linearContentPurchase");
            ViewExtensionsKt.makeVisible(linearLayout);
            FragmentScanandgoOrderConfirmationBinding fragmentScanandgoOrderConfirmationBinding3 = this.binding;
            if (fragmentScanandgoOrderConfirmationBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentScanandgoOrderConfirmationBinding3 = null;
            }
            LinearLayout linearLayout2 = fragmentScanandgoOrderConfirmationBinding3.linearContentPurchase;
            FragmentScanandgoOrderConfirmationBinding fragmentScanandgoOrderConfirmationBinding4 = this.binding;
            if (fragmentScanandgoOrderConfirmationBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentScanandgoOrderConfirmationBinding4 = null;
            }
            CharSequence text = fragmentScanandgoOrderConfirmationBinding4.orderConfirmationReceiptTitle.getText();
            FragmentScanandgoOrderConfirmationBinding fragmentScanandgoOrderConfirmationBinding5 = this.binding;
            if (fragmentScanandgoOrderConfirmationBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentScanandgoOrderConfirmationBinding5 = null;
            }
            linearLayout2.setContentDescription(((Object) text) + " " + ((Object) fragmentScanandgoOrderConfirmationBinding5.orderConfirmationReceipt.getText()));
        } else {
            FragmentScanandgoOrderConfirmationBinding fragmentScanandgoOrderConfirmationBinding6 = this.binding;
            if (fragmentScanandgoOrderConfirmationBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentScanandgoOrderConfirmationBinding6 = null;
            }
            LinearLayout linearLayout3 = fragmentScanandgoOrderConfirmationBinding6.linearContentPurchase;
            Intrinsics.checkNotNullExpressionValue(linearLayout3, "linearContentPurchase");
            ViewExtensionsKt.makeGone(linearLayout3);
        }
        FragmentScanandgoOrderConfirmationBinding fragmentScanandgoOrderConfirmationBinding7 = this.binding;
        if (fragmentScanandgoOrderConfirmationBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentScanandgoOrderConfirmationBinding7 = null;
        }
        fragmentScanandgoOrderConfirmationBinding7.linearCurrentTime.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.disney.wdpro.sag.confirmation.OrderConfirmationFragment.initViews.1
            @Override // android.view.View.AccessibilityDelegate
            public boolean onRequestSendAccessibilityEvent(ViewGroup host, View child, AccessibilityEvent event) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(child, "child");
                Intrinsics.checkNotNullParameter(event, "event");
                FragmentScanandgoOrderConfirmationBinding fragmentScanandgoOrderConfirmationBinding8 = OrderConfirmationFragment.this.binding;
                FragmentScanandgoOrderConfirmationBinding fragmentScanandgoOrderConfirmationBinding9 = null;
                if (fragmentScanandgoOrderConfirmationBinding8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentScanandgoOrderConfirmationBinding8 = null;
                }
                LinearLayout linearLayout4 = fragmentScanandgoOrderConfirmationBinding8.linearCurrentTime;
                FragmentScanandgoOrderConfirmationBinding fragmentScanandgoOrderConfirmationBinding10 = OrderConfirmationFragment.this.binding;
                if (fragmentScanandgoOrderConfirmationBinding10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentScanandgoOrderConfirmationBinding10 = null;
                }
                CharSequence text2 = fragmentScanandgoOrderConfirmationBinding10.textLabelCurrentTime.getText();
                FragmentScanandgoOrderConfirmationBinding fragmentScanandgoOrderConfirmationBinding11 = OrderConfirmationFragment.this.binding;
                if (fragmentScanandgoOrderConfirmationBinding11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    fragmentScanandgoOrderConfirmationBinding9 = fragmentScanandgoOrderConfirmationBinding11;
                }
                linearLayout4.setContentDescription(((Object) text2) + " " + ((Object) fragmentScanandgoOrderConfirmationBinding9.orderConfirmationCurrentTime.getText()));
                return super.onRequestSendAccessibilityEvent(host, child, event);
            }
        });
        drawLocalOrderIdIntoQRCode(localOrderId);
        setMyPurchasesButton(this.isPurchase);
        FragmentScanandgoOrderConfirmationBinding fragmentScanandgoOrderConfirmationBinding8 = this.binding;
        if (fragmentScanandgoOrderConfirmationBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentScanandgoOrderConfirmationBinding = fragmentScanandgoOrderConfirmationBinding8;
        }
        TextView textView = fragmentScanandgoOrderConfirmationBinding.orderConfirmationPaymentBreakdown.textTitlePaymentSummary;
        Intrinsics.checkNotNullExpressionValue(textView, "textTitlePaymentSummary");
        ViewExtensionsKt.makeVisible(textView);
    }

    private final void restoreBrightnessIfIsPurchase() {
        if (this.isPurchase) {
            FragmentExtensionsKt.setBrightness(this, this.previousBrightness);
        }
    }

    private final void setBrightnessToMaxIfIsPurchase() {
        if (this.isPurchase) {
            Float brightness = FragmentExtensionsKt.getBrightness(this);
            this.previousBrightness = brightness != null ? brightness.floatValue() : 1.0f;
            FragmentExtensionsKt.setBrightness(this, MAX_BRIGHTNESS);
        }
    }

    private final void setItemsData(List<CheckoutItem> items, String lblTotalItems) {
        FragmentScanandgoOrderConfirmationBinding fragmentScanandgoOrderConfirmationBinding = this.binding;
        FragmentScanandgoOrderConfirmationBinding fragmentScanandgoOrderConfirmationBinding2 = null;
        if (fragmentScanandgoOrderConfirmationBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentScanandgoOrderConfirmationBinding = null;
        }
        fragmentScanandgoOrderConfirmationBinding.confirmationLabelValueTotalItems.setLabelText(lblTotalItems);
        FragmentScanandgoOrderConfirmationBinding fragmentScanandgoOrderConfirmationBinding3 = this.binding;
        if (fragmentScanandgoOrderConfirmationBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentScanandgoOrderConfirmationBinding3 = null;
        }
        fragmentScanandgoOrderConfirmationBinding3.confirmationLabelValueTotalItems.setValueText(String.valueOf(BagItemsExtKt.getTotalQuantity(items)));
        FragmentScanandgoOrderConfirmationBinding fragmentScanandgoOrderConfirmationBinding4 = this.binding;
        if (fragmentScanandgoOrderConfirmationBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentScanandgoOrderConfirmationBinding2 = fragmentScanandgoOrderConfirmationBinding4;
        }
        fragmentScanandgoOrderConfirmationBinding2.orderItemConfirmationList.setOrderItemList(items);
    }

    private final void setMyPurchasesButton(boolean isPurchase) {
        FragmentScanandgoOrderConfirmationBinding fragmentScanandgoOrderConfirmationBinding = this.binding;
        FragmentScanandgoOrderConfirmationBinding fragmentScanandgoOrderConfirmationBinding2 = null;
        if (fragmentScanandgoOrderConfirmationBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentScanandgoOrderConfirmationBinding = null;
        }
        HyperionButton hyperionButton = fragmentScanandgoOrderConfirmationBinding.myPurchasesBtn;
        Intrinsics.checkNotNullExpressionValue(hyperionButton, "myPurchasesBtn");
        ViewExtensionsKt.makeVisibleElseGone(hyperionButton, isPurchase);
        if (isPurchase) {
            FragmentScanandgoOrderConfirmationBinding fragmentScanandgoOrderConfirmationBinding3 = this.binding;
            if (fragmentScanandgoOrderConfirmationBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                fragmentScanandgoOrderConfirmationBinding2 = fragmentScanandgoOrderConfirmationBinding3;
            }
            fragmentScanandgoOrderConfirmationBinding2.myPurchasesBtn.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.sag.confirmation.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    OrderConfirmationFragment.setMyPurchasesButton$lambda$0(this.a, view);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setMyPurchasesButton$lambda$0(OrderConfirmationFragment orderConfirmationFragment, View view) {
        orderConfirmationFragment.getViewModel().trackActionDoneShopping();
        orderConfirmationFragment.goToMyPurchases();
    }

    private final void showErrorBanner(String errorTitle, String errorMessage) {
        BannerUtils.showBanner$default(BannerUtils.INSTANCE, getActivity(), errorTitle, errorMessage, null, null, null, null, 120, null);
    }

    private final void showOrderConfirmationData(OrderConfirmationViewModel.OrderConfirmationStates.LoadedState state) {
        FragmentScanandgoOrderConfirmationBinding fragmentScanandgoOrderConfirmationBinding = this.binding;
        FragmentScanandgoOrderConfirmationBinding fragmentScanandgoOrderConfirmationBinding2 = null;
        if (fragmentScanandgoOrderConfirmationBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentScanandgoOrderConfirmationBinding = null;
        }
        LinearLayout linearLayout = fragmentScanandgoOrderConfirmationBinding.linearContentConfirmation;
        Intrinsics.checkNotNullExpressionValue(linearLayout, "linearContentConfirmation");
        ViewExtensionsKt.makeVisible(linearLayout);
        FragmentScanandgoOrderConfirmationBinding fragmentScanandgoOrderConfirmationBinding3 = this.binding;
        if (fragmentScanandgoOrderConfirmationBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentScanandgoOrderConfirmationBinding3 = null;
        }
        LinearLayout linearLayout2 = fragmentScanandgoOrderConfirmationBinding3.linearCurrentTime;
        Intrinsics.checkNotNullExpressionValue(linearLayout2, "linearCurrentTime");
        ViewExtensionsKt.makeVisibleElseGone(linearLayout2, state.getShowRollingTime());
        initStoreInfo(state.getOrderStore());
        setItemsData(state.getCheckoutItems(), state.getContentModel().getLabelTotalItems());
        handleOrderTotalChange(state.getOrderTotal(), state.getDiscounts(), state.getGiftOrRewardsCardPaymentMethods(), state.getContentModel().getLabelTotalPrice(), state.getContentModel().getPaymentSummaryModel(), state.getMiscFees());
        initCreditCardInfo(state.getCreditCardPaymentMethod(), state.getContentModel().getLabelCardFormat());
        initGiftOrRewardsCardInfo(state.getGiftOrRewardsCardPaymentMethods(), state.getContentModel().getLabelGift(), state.getContentModel().getLabelReward());
        initOrderConfirmationLabel(state.getConfirmationId(), state.getContentModel().getLabelOrderId());
        FragmentScanandgoOrderConfirmationBinding fragmentScanandgoOrderConfirmationBinding4 = this.binding;
        if (fragmentScanandgoOrderConfirmationBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentScanandgoOrderConfirmationBinding4 = null;
        }
        fragmentScanandgoOrderConfirmationBinding4.confirmationLabelValuePurchasedDate.setLabelText(state.getContentModel().getLabelPurchased());
        FragmentScanandgoOrderConfirmationBinding fragmentScanandgoOrderConfirmationBinding5 = this.binding;
        if (fragmentScanandgoOrderConfirmationBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentScanandgoOrderConfirmationBinding5 = null;
        }
        ConfirmationLabelValueView confirmationLabelValueView = fragmentScanandgoOrderConfirmationBinding5.confirmationLabelValuePurchasedDate;
        String strH = getTime().h(new Date(this.purchaseDate), getString(com.disney.wdpro.sag.R.string.scanngo_month_text_day_year_date_format));
        Intrinsics.checkNotNullExpressionValue(strH, "formatDate(...)");
        confirmationLabelValueView.setValueText(strH);
        getHeaderManager().updateTitle(state.getContentModel().getTitle());
        FragmentScanandgoOrderConfirmationBinding fragmentScanandgoOrderConfirmationBinding6 = this.binding;
        if (fragmentScanandgoOrderConfirmationBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentScanandgoOrderConfirmationBinding6 = null;
        }
        fragmentScanandgoOrderConfirmationBinding6.orderConfirmationReceiptTitle.setText(state.getContentModel().getHeaderThankYou());
        FragmentScanandgoOrderConfirmationBinding fragmentScanandgoOrderConfirmationBinding7 = this.binding;
        if (fragmentScanandgoOrderConfirmationBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentScanandgoOrderConfirmationBinding7 = null;
        }
        fragmentScanandgoOrderConfirmationBinding7.orderConfirmationReceipt.setText(state.getContentModel().getHeaderShowThisCode());
        FragmentScanandgoOrderConfirmationBinding fragmentScanandgoOrderConfirmationBinding8 = this.binding;
        if (fragmentScanandgoOrderConfirmationBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentScanandgoOrderConfirmationBinding8 = null;
        }
        fragmentScanandgoOrderConfirmationBinding8.orderConfirmationReceiptMessage.setText(state.getContentModel().getHeaderDisclaimer());
        FragmentScanandgoOrderConfirmationBinding fragmentScanandgoOrderConfirmationBinding9 = this.binding;
        if (fragmentScanandgoOrderConfirmationBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentScanandgoOrderConfirmationBinding9 = null;
        }
        fragmentScanandgoOrderConfirmationBinding9.textLabelCurrentTime.setText(state.getContentModel().getLabelCurrentTime());
        FragmentScanandgoOrderConfirmationBinding fragmentScanandgoOrderConfirmationBinding10 = this.binding;
        if (fragmentScanandgoOrderConfirmationBinding10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentScanandgoOrderConfirmationBinding10 = null;
        }
        fragmentScanandgoOrderConfirmationBinding10.orderPlacedDate.setText(state.getContentModel().getLabelPlacedOn());
        FragmentScanandgoOrderConfirmationBinding fragmentScanandgoOrderConfirmationBinding11 = this.binding;
        if (fragmentScanandgoOrderConfirmationBinding11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentScanandgoOrderConfirmationBinding2 = fragmentScanandgoOrderConfirmationBinding11;
        }
        fragmentScanandgoOrderConfirmationBinding2.myPurchasesBtn.setText(state.getContentModel().getButtonImDone());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OrderConfirmationViewModel viewModel_delegate$lambda$0(OrderConfirmationFragment orderConfirmationFragment) {
        return (OrderConfirmationViewModel) v1.d(orderConfirmationFragment, orderConfirmationFragment.getViewModelFactory$scan_and_go_lib_release()).a(OrderConfirmationViewModel.class);
    }

    @Override // com.disney.wdpro.sag.base.CheckoutConfirmationFragment
    @NotNull
    public View getRootView() {
        FragmentScanandgoOrderConfirmationBinding fragmentScanandgoOrderConfirmationBinding = this.binding;
        if (fragmentScanandgoOrderConfirmationBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentScanandgoOrderConfirmationBinding = null;
        }
        NestedScrollView nestedScrollViewM203getRoot = fragmentScanandgoOrderConfirmationBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(nestedScrollViewM203getRoot, "getRoot(...)");
        return nestedScrollViewM203getRoot;
    }

    @NotNull
    public final x getTime() {
        x xVar = this.time;
        if (xVar != null) {
            return xVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("time");
        return null;
    }

    @NotNull
    public final k<OrderConfirmationViewModel> getViewModelFactory$scan_and_go_lib_release() {
        k<OrderConfirmationViewModel> kVar = this.viewModelFactory;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        String string;
        super.onActivityCreated(savedInstanceState);
        getScanAndGoComponent().getOrderConfirmationSubcomponentBuilder().orderConfirmationModule(new OrderConfirmationModule(this)).build().inject(this);
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString(PARAM_LOCAL_ORDER_ID)) == null) {
            string = "";
        }
        Bundle arguments2 = getArguments();
        this.isPurchase = arguments2 != null ? arguments2.getBoolean(PAST_ORDER) : true;
        Bundle arguments3 = getArguments();
        this.purchaseDate = arguments3 != null ? arguments3.getLong(PURCHASE_DATE) : NO_DATE_AVAILABLE;
        initViews(string);
        initObservers();
        getViewModel().loadOrderItems(string, this.isPurchase);
        initHeader(this.isPurchase);
        setBrightnessToMaxIfIsPurchase();
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        FragmentExtensionsKt.enableScreenCapture(this);
        FragmentScanandgoOrderConfirmationBinding fragmentScanandgoOrderConfirmationBindingInflate = FragmentScanandgoOrderConfirmationBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(fragmentScanandgoOrderConfirmationBindingInflate, "inflate(...)");
        this.binding = fragmentScanandgoOrderConfirmationBindingInflate;
        if (fragmentScanandgoOrderConfirmationBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentScanandgoOrderConfirmationBindingInflate = null;
        }
        NestedScrollView nestedScrollViewM203getRoot = fragmentScanandgoOrderConfirmationBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(nestedScrollViewM203getRoot, "getRoot(...)");
        return nestedScrollViewM203getRoot;
    }

    public void onDestroy() {
        restoreBrightnessIfIsPurchase();
        super.onDestroy();
    }

    @Override // com.disney.wdpro.sag.confirmation.view.OrderConfirmationDvicBannerView.Listener
    public void onDvicBannerClick(@NotNull String url, @NotNull String analytics) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        getViewModel().trackActionDvicConfirmationBannerClick(analytics, this.isPurchase);
        h.f(getContext(), url);
    }

    public final void setTime(@NotNull x xVar) {
        Intrinsics.checkNotNullParameter(xVar, "<set-?>");
        this.time = xVar;
    }

    public final void setViewModelFactory$scan_and_go_lib_release(@NotNull k<OrderConfirmationViewModel> kVar) {
        Intrinsics.checkNotNullParameter(kVar, "<set-?>");
        this.viewModelFactory = kVar;
    }
}
