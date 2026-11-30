package com.disney.wdpro.sag.checkout;

import android.animation.LayoutTransition;
import android.content.Context;
import android.os.Bundle;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.n0;
import androidx.fragment.app.r;
import androidx.lifecycle.s0;
import androidx.lifecycle.v1;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.fnb.commons.views.DisneyVisaDiscountDisclaimerView;
import com.disney.wdpro.fnb.commons.views.ViewExtKt;
import com.disney.wdpro.payments.models.FraudParameter;
import com.disney.wdpro.payments.models.ProcessedCards;
import com.disney.wdpro.payments.models.enums.CardTypeEnum;
import com.disney.wdpro.paymentsui.constants.PaymentDisplayType;
import com.disney.wdpro.paymentsui.constants.PaymentsAnalyticsEvent;
import com.disney.wdpro.paymentsui.fragments.PaymentFragment;
import com.disney.wdpro.paymentsui.model.BasicCardDetails;
import com.disney.wdpro.paymentsui.model.DisplayCard;
import com.disney.wdpro.sag.R;
import com.disney.wdpro.sag.analytics.payments.DPayAnalyticsServiceImpl;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.base.CheckoutConfirmationFragment;
import com.disney.wdpro.sag.checkout.di.CheckoutModule;
import com.disney.wdpro.sag.checkout.model.CheckoutItem;
import com.disney.wdpro.sag.checkout.model.ErrorMessageCopies;
import com.disney.wdpro.sag.checkout.model.InitCopiesCheckout;
import com.disney.wdpro.sag.checkout.model.OrderTotal;
import com.disney.wdpro.sag.checkout.model.PaymentSession;
import com.disney.wdpro.sag.checkout.model.StoredValueCard;
import com.disney.wdpro.sag.checkout.model.TermsAndConditionsCopy;
import com.disney.wdpro.sag.common.OnBackButtonPressedListener;
import com.disney.wdpro.sag.common.custom.StoredValueCardView;
import com.disney.wdpro.sag.common.ext.FacilityExtensionsKt;
import com.disney.wdpro.sag.common.ext.ViewExtensionsKt;
import com.disney.wdpro.sag.common.header.HeaderManager;
import com.disney.wdpro.sag.confirmation.OrderConfirmationFragment;
import com.disney.wdpro.sag.databinding.FragmentCheckoutBinding;
import com.disney.wdpro.sag.find_merchandise.hybrid.FindMerchHybridPlugin;
import com.disney.wdpro.sag.util.BannerUtils;
import com.disney.wdpro.sag.util.DialogUtils;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.disney.wdpro.sag.webpage.WebViewFragment;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000´\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 ¼\u00012\u00020\u00012\u00020\u00022\u00020\u0003:\u0004½\u0001¼\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001b\u0010\r\u001a\u00020\u00062\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\r\u0010\u000bJ\u0017\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0016\u0010\u0005J\u0017\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020#H\u0002¢\u0006\u0004\b$\u0010%J\u0017\u0010'\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\bH\u0002¢\u0006\u0004\b'\u0010\u000bJ\u0017\u0010(\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\bH\u0002¢\u0006\u0004\b(\u0010\u000bJ\u000f\u0010)\u001a\u00020\u0006H\u0002¢\u0006\u0004\b)\u0010\u0005J\u000f\u0010*\u001a\u00020\u0006H\u0002¢\u0006\u0004\b*\u0010\u0005J\u0017\u0010,\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020+H\u0002¢\u0006\u0004\b,\u0010-J\u001f\u00102\u001a\u00020\u00062\u0006\u0010/\u001a\u00020.2\u0006\u00101\u001a\u000200H\u0002¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\u0006H\u0002¢\u0006\u0004\b4\u0010\u0005J\u0017\u00105\u001a\u00020\u00062\u0006\u00101\u001a\u000200H\u0002¢\u0006\u0004\b5\u00106J1\u0010=\u001a\u00020\u00062\u0006\u00107\u001a\u00020.2\u000e\u0010:\u001a\n\u0012\u0004\u0012\u000209\u0018\u0001082\b\u0010<\u001a\u0004\u0018\u00010;H\u0002¢\u0006\u0004\b=\u0010>J\u001f\u0010?\u001a\u00020\u00062\u000e\u0010:\u001a\n\u0012\u0004\u0012\u000209\u0018\u000108H\u0002¢\u0006\u0004\b?\u0010@J\u0017\u0010C\u001a\u00020B2\u0006\u0010A\u001a\u000209H\u0002¢\u0006\u0004\bC\u0010DJ\u001f\u0010G\u001a\u00020\u00062\u0006\u0010E\u001a\u00020\b2\u0006\u0010F\u001a\u00020\bH\u0002¢\u0006\u0004\bG\u0010HJ\u0017\u0010I\u001a\u00020\u00062\u0006\u00101\u001a\u000200H\u0002¢\u0006\u0004\bI\u00106J\u001f\u0010J\u001a\u00020\u00062\u0006\u0010E\u001a\u00020\b2\u0006\u0010F\u001a\u00020\bH\u0002¢\u0006\u0004\bJ\u0010HJ\u001f\u0010K\u001a\u00020\u00062\u0006\u00101\u001a\u0002002\u0006\u0010F\u001a\u00020\bH\u0002¢\u0006\u0004\bK\u0010LJ\u000f\u0010M\u001a\u00020\u0006H\u0002¢\u0006\u0004\bM\u0010\u0005J\u001f\u0010N\u001a\u00020\u00062\u0006\u0010E\u001a\u00020\b2\u0006\u0010F\u001a\u00020\bH\u0002¢\u0006\u0004\bN\u0010HJ\u000f\u0010O\u001a\u00020\u0006H\u0002¢\u0006\u0004\bO\u0010\u0005J\u001f\u0010Q\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010P\u001a\u00020\bH\u0002¢\u0006\u0004\bQ\u0010HJ\u001f\u0010U\u001a\u00020\u00062\u0006\u0010R\u001a\u00020\b2\u0006\u0010T\u001a\u00020SH\u0002¢\u0006\u0004\bU\u0010VJ\u0017\u0010Y\u001a\u00020\u00062\u0006\u0010X\u001a\u00020WH\u0002¢\u0006\u0004\bY\u0010ZJ\u0017\u0010\\\u001a\u00020\u00062\u0006\u0010[\u001a\u000200H\u0002¢\u0006\u0004\b\\\u00106J=\u0010b\u001a\u0004\u0018\u00010a2\u0006\u0010F\u001a\u00020\b2\u0006\u0010&\u001a\u00020\b2\b\b\u0002\u0010^\u001a\u00020]2\u0010\b\u0002\u0010`\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010_H\u0002¢\u0006\u0004\bb\u0010cJ\u000f\u0010d\u001a\u00020\u0006H\u0002¢\u0006\u0004\bd\u0010\u0005J\u000f\u0010f\u001a\u00020eH\u0016¢\u0006\u0004\bf\u0010gJ+\u0010n\u001a\u00020e2\u0006\u0010i\u001a\u00020h2\b\u0010k\u001a\u0004\u0018\u00010j2\b\u0010m\u001a\u0004\u0018\u00010lH\u0016¢\u0006\u0004\bn\u0010oJ\u0019\u0010p\u001a\u00020\u00062\b\u0010m\u001a\u0004\u0018\u00010lH\u0016¢\u0006\u0004\bp\u0010qJ)\u0010u\u001a\u00020\u00062\u0006\u0010r\u001a\u00020.2\u0010\u0010t\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010s\u0018\u000108H\u0016¢\u0006\u0004\bu\u0010vJ+\u0010|\u001a\u00020\u00062\u0006\u0010w\u001a\u00020.2\b\u0010y\u001a\u0004\u0018\u00010x2\b\u0010{\u001a\u0004\u0018\u00010zH\u0016¢\u0006\u0004\b|\u0010}J!\u0010~\u001a\u00020\u00062\u0006\u0010/\u001a\u00020.2\b\u0010{\u001a\u0004\u0018\u00010zH\u0016¢\u0006\u0004\b~\u0010\u007fJ\u001a\u0010\u0080\u0001\u001a\u00020\u00062\u0006\u0010r\u001a\u00020.H\u0016¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001J\u001c\u0010\u0084\u0001\u001a\u00020\u00062\b\u0010\u0083\u0001\u001a\u00030\u0082\u0001H\u0016¢\u0006\u0006\b\u0084\u0001\u0010\u0085\u0001J\u001b\u0010\u0087\u0001\u001a\u00020\u00062\u0007\u0010 \u001a\u00030\u0086\u0001H\u0016¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001J1\u0010\u008b\u0001\u001a\u00020\u00062\u0007\u0010 \u001a\u00030\u0086\u00012\u0014\u0010\u008a\u0001\u001a\u000f\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0089\u0001H\u0016¢\u0006\u0006\b\u008b\u0001\u0010\u008c\u0001J\u0011\u0010\u008d\u0001\u001a\u00020\u0006H\u0016¢\u0006\u0005\b\u008d\u0001\u0010\u0005R\u001a\u0010\u008f\u0001\u001a\u00030\u008e\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u008f\u0001\u0010\u0090\u0001R1\u0010\u0093\u0001\u001a\n\u0012\u0005\u0012\u00030\u0092\u00010\u0091\u00018\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\b\u0093\u0001\u0010\u0094\u0001\u001a\u0006\b\u0095\u0001\u0010\u0096\u0001\"\u0006\b\u0097\u0001\u0010\u0098\u0001R*\u0010\u009a\u0001\u001a\u00030\u0099\u00018\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\b\u009a\u0001\u0010\u009b\u0001\u001a\u0006\b\u009c\u0001\u0010\u009d\u0001\"\u0006\b\u009e\u0001\u0010\u009f\u0001R\u001a\u0010¡\u0001\u001a\u00030 \u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b¡\u0001\u0010¢\u0001R\u001a\u0010¤\u0001\u001a\u00030£\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b¤\u0001\u0010¥\u0001R*\u0010§\u0001\u001a\u00030¦\u00018\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\b§\u0001\u0010¨\u0001\u001a\u0006\b©\u0001\u0010ª\u0001\"\u0006\b«\u0001\u0010¬\u0001R!\u0010±\u0001\u001a\u00030\u0092\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u00ad\u0001\u0010®\u0001\u001a\u0006\b¯\u0001\u0010°\u0001R!\u0010¶\u0001\u001a\u00030²\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b³\u0001\u0010®\u0001\u001a\u0006\b´\u0001\u0010µ\u0001R!\u0010»\u0001\u001a\u00030·\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b¸\u0001\u0010®\u0001\u001a\u0006\b¹\u0001\u0010º\u0001¨\u0006¾\u0001"}, d2 = {"Lcom/disney/wdpro/sag/checkout/CheckoutFragment;", "Lcom/disney/wdpro/sag/base/CheckoutConfirmationFragment;", "Lcom/disney/wdpro/sag/checkout/PaymentWidgetHandler$PaymentWidgetListener;", "Lcom/disney/wdpro/sag/common/OnBackButtonPressedListener;", "<init>", "()V", "", "initStoreHeader", "", "title", "initHeader", "(Ljava/lang/String;)V", "discountTitle", "initViews", "Lcom/disney/wdpro/sag/checkout/model/InitCopiesCheckout;", "checkoutCopies", "initCopiesCheckout", "(Lcom/disney/wdpro/sag/checkout/model/InitCopiesCheckout;)V", "Lcom/disney/wdpro/sag/checkout/model/TermsAndConditionsCopy;", "tycModel", "initTermsAndConditionsCTA", "(Lcom/disney/wdpro/sag/checkout/model/TermsAndConditionsCopy;)V", "initObservers", "Lcom/disney/wdpro/facility/model/Facility;", "store", "setStoreHeaderInfo", "(Lcom/disney/wdpro/facility/model/Facility;)V", "Lcom/disney/wdpro/sag/checkout/CheckoutViewModel$States;", "state", "handleStateChanges", "(Lcom/disney/wdpro/sag/checkout/CheckoutViewModel$States;)V", "Lcom/disney/wdpro/sag/checkout/CheckoutViewModel$Events;", "event", "handleCheckoutEvents", "(Lcom/disney/wdpro/sag/checkout/CheckoutViewModel$Events;)V", "Lcom/disney/wdpro/sag/checkout/CheckoutViewModel$DisneyVisaDiscountDisclaimerState;", "handleDisneyVisaDiscountStates", "(Lcom/disney/wdpro/sag/checkout/CheckoutViewModel$DisneyVisaDiscountDisclaimerState;)V", "message", "displayDisneyVisaDiscountRemovedDisclaimer", "displayDisneyVisaDiscountReminderDisclaimer", "hideDisneyVisaDiscountDisclaimers", "startProcessingPayment", "Lcom/disney/wdpro/sag/checkout/CheckoutViewModel$States$SuccessfullyInitialized;", "initializeViewsWithData", "(Lcom/disney/wdpro/sag/checkout/CheckoutViewModel$States$SuccessfullyInitialized;)V", "", "loaded", "Lcom/disney/wdpro/sag/checkout/model/ErrorMessageCopies;", "copies", "handleAppWidgetLoaded", "(ZLcom/disney/wdpro/sag/checkout/model/ErrorMessageCopies;)V", "prepareViewsToShowData", "showInitializeAppError", "(Lcom/disney/wdpro/sag/checkout/model/ErrorMessageCopies;)V", "readyToCheckout", "", "Lcom/disney/wdpro/sag/checkout/model/StoredValueCard;", "storedValueCards", "", "newTotal", "showReadyForCheckout", "(ZLjava/util/List;Ljava/lang/Float;)V", "showStoredValueCard", "(Ljava/util/List;)V", "storedValueCard", "Lcom/disney/wdpro/sag/common/custom/StoredValueCardView;", "buildStoreValueCardView", "(Lcom/disney/wdpro/sag/checkout/model/StoredValueCard;)Lcom/disney/wdpro/sag/common/custom/StoredValueCardView;", "errorMessage", "errorTitle", "showCheckoutServiceError", "(Ljava/lang/String;Ljava/lang/String;)V", "showCheckoutCartExpiredError", "showCalculateServiceError", "showOrderTotalError", "(Lcom/disney/wdpro/sag/checkout/model/ErrorMessageCopies;Ljava/lang/String;)V", "retryLoadCalculatedCart", "showProcessingCardsError", "showInitialLoading", "url", "openUrlInApp", "localOrderId", "", OrderConfirmationFragment.PURCHASE_DATE, "navigateToOrderConfirmation", "(Ljava/lang/String;J)V", "Lcom/disney/wdpro/sag/checkout/model/PaymentSession;", "paymentSession", "handlePaymentInformationChange", "(Lcom/disney/wdpro/sag/checkout/model/PaymentSession;)V", "errorCopy", "handleSessionTokenChanged", "Lcom/disney/wdpro/support/dialog/c$c;", "hierarchy", "Lkotlin/Function0;", "onRetry", "Lcom/disney/wdpro/support/dialog/ErrorBannerFragment;", FindMerchHybridPlugin.KEY_NAME_SHOW_ERROR_BANNER, "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/dialog/c$c;Lkotlin/jvm/functions/Function0;)Lcom/disney/wdpro/support/dialog/ErrorBannerFragment;", "goBackToBag", "Landroid/view/View;", "getRootView", "()Landroid/view/View;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onActivityCreated", "(Landroid/os/Bundle;)V", "ready", "Lcom/disney/wdpro/paymentsui/model/BasicCardDetails;", "basicCardDetailsList", "onReadyToProcess", "(ZLjava/util/List;)V", "processed", "Lcom/disney/wdpro/payments/models/ProcessedCards;", "processedCards", "", "throwable", "onCardsProcessed", "(ZLcom/disney/wdpro/payments/models/ProcessedCards;Ljava/lang/Throwable;)V", "onSessionLoaded", "(ZLjava/lang/Throwable;)V", "onCanModifyAmount", "(Z)V", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "card", "onAppliedAmountChange", "(Lcom/disney/wdpro/paymentsui/model/DisplayCard;)V", "Lcom/disney/wdpro/paymentsui/constants/PaymentsAnalyticsEvent;", "onUserEvent", "(Lcom/disney/wdpro/paymentsui/constants/PaymentsAnalyticsEvent;)V", "", "contextMap", "trackAction", "(Lcom/disney/wdpro/paymentsui/constants/PaymentsAnalyticsEvent;Ljava/util/Map;)V", "onBackPressed", "Lcom/disney/wdpro/sag/databinding/FragmentCheckoutBinding;", "binding", "Lcom/disney/wdpro/sag/databinding/FragmentCheckoutBinding;", "Lcom/disney/wdpro/fnb/commons/k;", "Lcom/disney/wdpro/sag/checkout/CheckoutViewModel;", "viewModelFactory", "Lcom/disney/wdpro/fnb/commons/k;", "getViewModelFactory$scan_and_go_lib_release", "()Lcom/disney/wdpro/fnb/commons/k;", "setViewModelFactory$scan_and_go_lib_release", "(Lcom/disney/wdpro/fnb/commons/k;)V", "Lcom/disney/wdpro/sag/checkout/PaymentWidgetHandler;", "paymentWidgetHandler", "Lcom/disney/wdpro/sag/checkout/PaymentWidgetHandler;", "getPaymentWidgetHandler$scan_and_go_lib_release", "()Lcom/disney/wdpro/sag/checkout/PaymentWidgetHandler;", "setPaymentWidgetHandler$scan_and_go_lib_release", "(Lcom/disney/wdpro/sag/checkout/PaymentWidgetHandler;)V", "Lcom/disney/wdpro/paymentsui/fragments/PaymentFragment;", "paymentFragment", "Lcom/disney/wdpro/paymentsui/fragments/PaymentFragment;", "Lcom/disney/wdpro/sag/checkout/CheckoutFragment$ConfirmAndPurchaseFragmentListener;", "listener", "Lcom/disney/wdpro/sag/checkout/CheckoutFragment$ConfirmAndPurchaseFragmentListener;", "Lcom/disney/wdpro/sag/analytics/payments/DPayAnalyticsServiceImpl;", "dPayAnalyticsServiceImpl", "Lcom/disney/wdpro/sag/analytics/payments/DPayAnalyticsServiceImpl;", "getDPayAnalyticsServiceImpl$scan_and_go_lib_release", "()Lcom/disney/wdpro/sag/analytics/payments/DPayAnalyticsServiceImpl;", "setDPayAnalyticsServiceImpl$scan_and_go_lib_release", "(Lcom/disney/wdpro/sag/analytics/payments/DPayAnalyticsServiceImpl;)V", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/disney/wdpro/sag/checkout/CheckoutViewModel;", "viewModel", "", "fullScreenErrorMarginTop$delegate", "getFullScreenErrorMarginTop", "()I", "fullScreenErrorMarginTop", "Landroid/animation/LayoutTransition;", "layoutTransition$delegate", "getLayoutTransition", "()Landroid/animation/LayoutTransition;", "layoutTransition", "Companion", "ConfirmAndPurchaseFragmentListener", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCheckoutFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CheckoutFragment.kt\ncom/disney/wdpro/sag/checkout/CheckoutFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,623:1\n1#2:624\n1869#3,2:625\n*S KotlinDebug\n*F\n+ 1 CheckoutFragment.kt\ncom/disney/wdpro/sag/checkout/CheckoutFragment\n*L\n359#1:625,2\n*E\n"})
public final class CheckoutFragment extends CheckoutConfirmationFragment implements PaymentWidgetHandler.PaymentWidgetListener, OnBackButtonPressedListener {
    private static final long DISNEY_VISA_DISCLAIMER_ANIMATION_DURATION = 500;

    @NotNull
    private static final String PAYMENT_FRAGMENT_HMAC_VERSION = "3";
    private FragmentCheckoutBinding binding;

    @Inject
    public DPayAnalyticsServiceImpl dPayAnalyticsServiceImpl;
    private ConfirmAndPurchaseFragmentListener listener;
    private PaymentFragment paymentFragment;

    @Inject
    public PaymentWidgetHandler paymentWidgetHandler;

    @Inject
    public com.disney.wdpro.fnb.commons.k<CheckoutViewModel> viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel = LazyKt.lazy(LazyThreadSafetyMode.NONE, new Function0() { // from class: com.disney.wdpro.sag.checkout.n
        public final Object invoke() {
            return CheckoutFragment.viewModel_delegate$lambda$0(this.a);
        }
    });

    /* JADX INFO: renamed from: fullScreenErrorMarginTop$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy fullScreenErrorMarginTop = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.sag.checkout.o
        public final Object invoke() {
            return Integer.valueOf(CheckoutFragment.fullScreenErrorMarginTop_delegate$lambda$0(this.a));
        }
    });

    /* JADX INFO: renamed from: layoutTransition$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy layoutTransition = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.sag.checkout.b
        public final Object invoke() {
            return CheckoutFragment.layoutTransition_delegate$lambda$0();
        }
    });

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/sag/checkout/CheckoutFragment$Companion;", "", "<init>", "()V", "DISNEY_VISA_DISCLAIMER_ANIMATION_DURATION", "", "PAYMENT_FRAGMENT_HMAC_VERSION", "", "createNavigationEntry", "Lcom/disney/wdpro/aligator/FragmentNavigationEntry;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final FragmentNavigationEntry createNavigationEntry() {
            FragmentNavigationEntry fragmentNavigationEntryK = new FragmentNavigationEntry.b(new CheckoutFragment()).withAnimations(new com.disney.wdpro.support.anim.e()).m().k();
            Intrinsics.checkNotNullExpressionValue(fragmentNavigationEntryK, "build(...)");
            return fragmentNavigationEntryK;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0004À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/sag/checkout/CheckoutFragment$ConfirmAndPurchaseFragmentListener;", "", "successfulCheckout", "", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public interface ConfirmAndPurchaseFragmentListener {
        void successfulCheckout();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [android.view.View, com.disney.wdpro.sag.common.custom.StoredValueCardView] */
    private final StoredValueCardView buildStoreValueCardView(StoredValueCard storedValueCard) {
        String string;
        String string2;
        String string3;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        ?? storedValueCardView = new StoredValueCardView(contextRequireContext);
        CardTypeEnum cardType = storedValueCard.getCardType();
        CardTypeEnum cardTypeEnum = CardTypeEnum.GIFT_CARD;
        if (cardType == cardTypeEnum) {
            string = getString(R.string.review_disney_gift_card_label, new Object[]{storedValueCard.getMaskNumber()});
            Intrinsics.checkNotNull(string);
        } else {
            string = getString(R.string.review_disney_rewards_card_label, new Object[]{storedValueCard.getMaskNumber()});
            Intrinsics.checkNotNull(string);
        }
        if (storedValueCard.getCardType() == cardTypeEnum) {
            string2 = getString(R.string.scanngo_negative_price_format, new Object[]{Float.valueOf(storedValueCard.getChargedAmount())});
            Intrinsics.checkNotNull(string2);
        } else {
            string2 = getString(R.string.scanngo_negative_price_format_no_dollar_sign, new Object[]{Float.valueOf(storedValueCard.getChargedAmount())});
            Intrinsics.checkNotNull(string2);
        }
        storedValueCardView.setData(string, string2, storedValueCard.getCardType(), storedValueCard.getRemainingBalance());
        if (storedValueCard.getCardType() == cardTypeEnum) {
            string3 = getString(R.string.payment_disney_gift_card);
            Intrinsics.checkNotNull(string3);
        } else {
            string3 = getString(R.string.payment_rewards_card);
            Intrinsics.checkNotNull(string3);
        }
        String string4 = getString(R.string.scanngo_price_format, new Object[]{Float.valueOf(storedValueCard.getChargedAmount())});
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        String string5 = getString(R.string.scanngo_price_format, new Object[]{Float.valueOf(storedValueCard.getRemainingBalance())});
        Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
        storedValueCardView.setContentDescription(getString(R.string.scanngo_accessibility_card_name_charged_and_remaining, new Object[]{string3, string4, string5}));
        return storedValueCardView;
    }

    private final void displayDisneyVisaDiscountReminderDisclaimer(String message) {
        FragmentCheckoutBinding fragmentCheckoutBinding = this.binding;
        if (fragmentCheckoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentCheckoutBinding = null;
        }
        fragmentCheckoutBinding.linearMainContainer.setLayoutTransition(null);
        fragmentCheckoutBinding.disneyVisaDiscountDisclaimerReminder.setTextDisclaimer(message);
        fragmentCheckoutBinding.disneyVisaDiscountDisclaimerReminder.b();
        DisneyVisaDiscountDisclaimerView disneyVisaDiscountDisclaimerView = fragmentCheckoutBinding.disneyVisaDiscountDisclaimerReminder;
        Intrinsics.checkNotNullExpressionValue(disneyVisaDiscountDisclaimerView, "disneyVisaDiscountDisclaimerReminder");
        ViewExtensionsKt.makeVisible(disneyVisaDiscountDisclaimerView);
        View view = fragmentCheckoutBinding.dividerDisneyVisaDisclaimerReminder;
        Intrinsics.checkNotNullExpressionValue(view, "dividerDisneyVisaDisclaimerReminder");
        ViewExtensionsKt.makeVisible(view);
        fragmentCheckoutBinding.disneyVisaDiscountDisclaimerRemoved.a();
        View view2 = fragmentCheckoutBinding.dividerDisneyVisaDisclaimerRemoved;
        Intrinsics.checkNotNullExpressionValue(view2, "dividerDisneyVisaDisclaimerRemoved");
        ViewExtensionsKt.makeGone(view2);
    }

    private final void displayDisneyVisaDiscountRemovedDisclaimer(String message) {
        FragmentCheckoutBinding fragmentCheckoutBinding = this.binding;
        if (fragmentCheckoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentCheckoutBinding = null;
        }
        fragmentCheckoutBinding.linearMainContainer.setLayoutTransition(getLayoutTransition());
        fragmentCheckoutBinding.disneyVisaDiscountDisclaimerRemoved.setTextDisclaimer(message);
        DisneyVisaDiscountDisclaimerView disneyVisaDiscountDisclaimerView = fragmentCheckoutBinding.disneyVisaDiscountDisclaimerReminder;
        Intrinsics.checkNotNullExpressionValue(disneyVisaDiscountDisclaimerView, "disneyVisaDiscountDisclaimerReminder");
        ViewExtensionsKt.makeGone(disneyVisaDiscountDisclaimerView);
        View view = fragmentCheckoutBinding.dividerDisneyVisaDisclaimerReminder;
        Intrinsics.checkNotNullExpressionValue(view, "dividerDisneyVisaDisclaimerReminder");
        ViewExtensionsKt.makeGone(view);
        fragmentCheckoutBinding.disneyVisaDiscountDisclaimerRemoved.b();
        DisneyVisaDiscountDisclaimerView disneyVisaDiscountDisclaimerView2 = fragmentCheckoutBinding.disneyVisaDiscountDisclaimerRemoved;
        Intrinsics.checkNotNullExpressionValue(disneyVisaDiscountDisclaimerView2, "disneyVisaDiscountDisclaimerRemoved");
        ViewExtensionsKt.makeVisible(disneyVisaDiscountDisclaimerView2);
        View view2 = fragmentCheckoutBinding.dividerDisneyVisaDisclaimerRemoved;
        Intrinsics.checkNotNullExpressionValue(view2, "dividerDisneyVisaDisclaimerRemoved");
        ViewExtensionsKt.makeVisible(view2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int fullScreenErrorMarginTop_delegate$lambda$0(CheckoutFragment checkoutFragment) {
        return (int) checkoutFragment.getResources().getDimension(R.dimen.full_screen_error_margin_top_image_big);
    }

    private final int getFullScreenErrorMarginTop() {
        return ((Number) this.fullScreenErrorMarginTop.getValue()).intValue();
    }

    private final LayoutTransition getLayoutTransition() {
        return (LayoutTransition) this.layoutTransition.getValue();
    }

    private final CheckoutViewModel getViewModel() {
        return (CheckoutViewModel) this.viewModel.getValue();
    }

    private final void goBackToBag() {
        getViewModel().handleAnalytics(CheckoutViewModel.AnalyticsStatesAndActions.EXIT_CHECKOUT);
        getViewModel().cancelOrder();
        r activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    private final void handleAppWidgetLoaded(boolean loaded, ErrorMessageCopies copies) {
        if (loaded) {
            prepareViewsToShowData();
        } else {
            showInitializeAppError(copies);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void handleCheckoutEvents(CheckoutViewModel.Events event) throws NoWhenBranchMatchedException {
        if (event instanceof CheckoutViewModel.Events.CheckoutLoading) {
            FragmentCheckoutBinding fragmentCheckoutBinding = this.binding;
            if (fragmentCheckoutBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentCheckoutBinding = null;
            }
            FrameLayout frameLayout = fragmentCheckoutBinding.loader;
            Intrinsics.checkNotNullExpressionValue(frameLayout, "loader");
            ViewExtensionsKt.makeVisible(frameLayout);
            return;
        }
        if (event instanceof CheckoutViewModel.Events.CheckoutSuccessful) {
            CheckoutViewModel.Events.CheckoutSuccessful checkoutSuccessful = (CheckoutViewModel.Events.CheckoutSuccessful) event;
            navigateToOrderConfirmation(checkoutSuccessful.getOrderId(), checkoutSuccessful.getPurchaseDate());
            return;
        }
        if (event instanceof CheckoutViewModel.Events.CheckoutFailed) {
            CheckoutViewModel.Events.CheckoutFailed checkoutFailed = (CheckoutViewModel.Events.CheckoutFailed) event;
            showCheckoutServiceError(checkoutFailed.getErrorMessage(), checkoutFailed.getErrorTitle());
            return;
        }
        if (event instanceof CheckoutViewModel.Events.CheckoutFailedCartExpired) {
            showCheckoutCartExpiredError(((CheckoutViewModel.Events.CheckoutFailedCartExpired) event).getErrorTexts());
            return;
        }
        if (event instanceof CheckoutViewModel.Events.ProcessingPayment) {
            startProcessingPayment();
            return;
        }
        if (event instanceof CheckoutViewModel.Events.UpdateTotal) {
            CheckoutViewModel.Events.UpdateTotal updateTotal = (CheckoutViewModel.Events.UpdateTotal) event;
            showReadyForCheckout(updateTotal.getReadyForCheckout(), updateTotal.getStoredValueCards(), updateTotal.getNewTotal());
            return;
        }
        if (event instanceof CheckoutViewModel.Events.CheckoutFailedProcessingCards) {
            CheckoutViewModel.Events.CheckoutFailedProcessingCards checkoutFailedProcessingCards = (CheckoutViewModel.Events.CheckoutFailedProcessingCards) event;
            showProcessingCardsError(checkoutFailedProcessingCards.getErrorKey(), checkoutFailedProcessingCards.getErrorTitle());
        } else if (event instanceof CheckoutViewModel.Events.OpenLink) {
            CheckoutViewModel.Events.OpenLink openLink = (CheckoutViewModel.Events.OpenLink) event;
            openUrlInApp(openLink.getTitle(), openLink.getUrl());
        } else {
            if (!(event instanceof CheckoutViewModel.Events.AppWidgetLoaded)) {
                throw new NoWhenBranchMatchedException();
            }
            CheckoutViewModel.Events.AppWidgetLoaded appWidgetLoaded = (CheckoutViewModel.Events.AppWidgetLoaded) event;
            handleAppWidgetLoaded(appWidgetLoaded.getLoaded(), appWidgetLoaded.getErrorTexts());
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void handleDisneyVisaDiscountStates(CheckoutViewModel.DisneyVisaDiscountDisclaimerState state) throws NoWhenBranchMatchedException {
        if (state instanceof CheckoutViewModel.DisneyVisaDiscountDisclaimerState.DiscountRemoved) {
            displayDisneyVisaDiscountRemovedDisclaimer(((CheckoutViewModel.DisneyVisaDiscountDisclaimerState.DiscountRemoved) state).getMessage());
            return;
        }
        if (state instanceof CheckoutViewModel.DisneyVisaDiscountDisclaimerState.DiscountReminder) {
            displayDisneyVisaDiscountReminderDisclaimer(((CheckoutViewModel.DisneyVisaDiscountDisclaimerState.DiscountReminder) state).getMessage());
        } else if (state instanceof CheckoutViewModel.DisneyVisaDiscountDisclaimerState.Hide) {
            hideDisneyVisaDiscountDisclaimers();
        } else if (!(state instanceof CheckoutViewModel.DisneyVisaDiscountDisclaimerState.NoAction)) {
            throw new NoWhenBranchMatchedException();
        }
    }

    private final void handlePaymentInformationChange(PaymentSession paymentSession) {
        getPaymentWidgetHandler$scan_and_go_lib_release().setListener(this);
        this.paymentFragment = PaymentFragment.Companion.newInstance$default(PaymentFragment.Companion, paymentSession.getSessionToken(), paymentSession.getAppClientId(), paymentSession.getAccessToken(), paymentSession.getHmacHash(), false, false, (PaymentDisplayType) null, false, PAYMENT_FRAGMENT_HMAC_VERSION, getDPayAnalyticsServiceImpl$scan_and_go_lib_release(), false, 1248, (Object) null);
        n0 n0VarR = getChildFragmentManager().r();
        int i = R.id.paymentFragmentContainer;
        Fragment fragment = this.paymentFragment;
        if (fragment == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentFragment");
            fragment = null;
        }
        n0VarR.v(i, fragment).k();
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [android.view.View, com.disney.wdpro.sag.common.custom.FullScreenErrorView, java.lang.Object] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private final void handleSessionTokenChanged(ErrorMessageCopies errorCopy) {
        FragmentCheckoutBinding fragmentCheckoutBinding = this.binding;
        FragmentCheckoutBinding fragmentCheckoutBinding2 = null;
        if (fragmentCheckoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentCheckoutBinding = null;
        }
        FrameLayout frameLayout = fragmentCheckoutBinding.loader;
        Intrinsics.checkNotNullExpressionValue(frameLayout, "loader");
        ViewExtensionsKt.makeGone(frameLayout);
        FragmentCheckoutBinding fragmentCheckoutBinding3 = this.binding;
        if (fragmentCheckoutBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentCheckoutBinding3 = null;
        }
        NestedScrollView nestedScrollView = fragmentCheckoutBinding3.mainLayout;
        Intrinsics.checkNotNullExpressionValue(nestedScrollView, "mainLayout");
        ViewExtensionsKt.makeGone(nestedScrollView);
        String title = errorCopy.getTitle();
        String message = errorCopy.getMessage();
        FragmentCheckoutBinding fragmentCheckoutBinding4 = this.binding;
        if (fragmentCheckoutBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentCheckoutBinding2 = fragmentCheckoutBinding4;
        }
        ?? r1 = fragmentCheckoutBinding2.errorView;
        Intrinsics.checkNotNull((Object) r1);
        ViewExtensionsKt.makeVisible(r1);
        r1.hideStoreInformation();
        r1.setSecondaryButtonLabel(errorCopy.getSecondaryButton());
        r1.setTitle(title);
        r1.setMessage(message);
        r1.setMarginTop(getFullScreenErrorMarginTop());
        r1.setSecondaryButtonBehavior(new Function0() { // from class: com.disney.wdpro.sag.checkout.a
            public final Object invoke() {
                return CheckoutFragment.handleSessionTokenChanged$lambda$0$0(this.a);
            }
        });
        String string = getString(R.string.scanngo_accessibility_alert_message, new Object[]{title + " " + message});
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        r1.setTitleContentDescription(string);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleSessionTokenChanged$lambda$0$0(CheckoutFragment checkoutFragment) {
        checkoutFragment.goBackToBag();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void handleStateChanges(CheckoutViewModel.States state) throws NoWhenBranchMatchedException {
        if (state instanceof CheckoutViewModel.States.LoadingCheckoutData) {
            showInitialLoading();
            return;
        }
        if (state instanceof CheckoutViewModel.States.Error) {
            CheckoutViewModel.States.Error error = (CheckoutViewModel.States.Error) state;
            showCalculateServiceError(error.getErrorMessage(), error.getErrorTitle());
        } else if (state instanceof CheckoutViewModel.States.OrderTotalError) {
            CheckoutViewModel.States.OrderTotalError orderTotalError = (CheckoutViewModel.States.OrderTotalError) state;
            showOrderTotalError(orderTotalError.getErrorMessages(), orderTotalError.getErrorTitle());
        } else if (state instanceof CheckoutViewModel.States.SuccessfullyInitialized) {
            initializeViewsWithData((CheckoutViewModel.States.SuccessfullyInitialized) state);
        } else {
            if (!(state instanceof CheckoutViewModel.States.SessionTokenChanged)) {
                throw new NoWhenBranchMatchedException();
            }
            handleSessionTokenChanged(((CheckoutViewModel.States.SessionTokenChanged) state).getSessionChangeErrorCopy());
        }
    }

    private final void hideDisneyVisaDiscountDisclaimers() {
        FragmentCheckoutBinding fragmentCheckoutBinding = this.binding;
        if (fragmentCheckoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentCheckoutBinding = null;
        }
        fragmentCheckoutBinding.linearMainContainer.setLayoutTransition(null);
        DisneyVisaDiscountDisclaimerView disneyVisaDiscountDisclaimerView = fragmentCheckoutBinding.disneyVisaDiscountDisclaimerReminder;
        Intrinsics.checkNotNullExpressionValue(disneyVisaDiscountDisclaimerView, "disneyVisaDiscountDisclaimerReminder");
        ViewExtensionsKt.makeGone(disneyVisaDiscountDisclaimerView);
        View view = fragmentCheckoutBinding.dividerDisneyVisaDisclaimerReminder;
        Intrinsics.checkNotNullExpressionValue(view, "dividerDisneyVisaDisclaimerReminder");
        ViewExtensionsKt.makeGone(view);
        fragmentCheckoutBinding.disneyVisaDiscountDisclaimerRemoved.a();
        View view2 = fragmentCheckoutBinding.dividerDisneyVisaDisclaimerRemoved;
        Intrinsics.checkNotNullExpressionValue(view2, "dividerDisneyVisaDisclaimerRemoved");
        ViewExtensionsKt.makeGone(view2);
    }

    private final void initCopiesCheckout(InitCopiesCheckout checkoutCopies) {
        initHeader(checkoutCopies.getTitleScreen());
        FragmentCheckoutBinding fragmentCheckoutBinding = this.binding;
        FragmentCheckoutBinding fragmentCheckoutBinding2 = null;
        if (fragmentCheckoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentCheckoutBinding = null;
        }
        fragmentCheckoutBinding.purchaseBtn.setText(checkoutCopies.getPurchaseButton());
        FragmentCheckoutBinding fragmentCheckoutBinding3 = this.binding;
        if (fragmentCheckoutBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentCheckoutBinding3 = null;
        }
        fragmentCheckoutBinding3.paymentMethodTitleText.setText(checkoutCopies.getPaymentHeaderTitle());
        FragmentCheckoutBinding fragmentCheckoutBinding4 = this.binding;
        if (fragmentCheckoutBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentCheckoutBinding2 = fragmentCheckoutBinding4;
        }
        fragmentCheckoutBinding2.labelTextVisaOfficialCard.setText(checkoutCopies.getOfficialCardTitle());
    }

    private final void initHeader(String title) {
        HeaderManager headerManager = getHeaderManager();
        headerManager.updateTitle(title);
        headerManager.modifyHeaderRightView(null);
        headerManager.hideDismissNavigation();
    }

    private final void initObservers() {
        CheckoutViewModel viewModel = getViewModel();
        viewModel.getStoreLiveData().removeObservers(getViewLifecycleOwner());
        viewModel.getCheckoutStatesLiveData().removeObservers(getViewLifecycleOwner());
        viewModel.getCheckoutEventsLiveData().removeObservers(getViewLifecycleOwner());
        viewModel.getCheckoutStatesLiveData().observe(getViewLifecycleOwner(), new s0() { // from class: com.disney.wdpro.sag.checkout.k
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public final void onChanged(Object obj) throws NoWhenBranchMatchedException {
                CheckoutFragment.initObservers$lambda$0$0(this.a, (CheckoutViewModel.States) obj);
            }
        });
        viewModel.getCheckoutEventsLiveData().observe(getViewLifecycleOwner(), new s0() { // from class: com.disney.wdpro.sag.checkout.l
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public final void onChanged(Object obj) throws NoWhenBranchMatchedException {
                CheckoutFragment.initObservers$lambda$0$1(this.a, (CheckoutViewModel.Events) obj);
            }
        });
        viewModel.getStoreLiveData().observe(getViewLifecycleOwner(), new s0() { // from class: com.disney.wdpro.sag.checkout.m
            public final void onChanged(Object obj) {
                CheckoutFragment.initObservers$lambda$0$2(this.a, (Facility) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void initObservers$lambda$0$0(CheckoutFragment checkoutFragment, CheckoutViewModel.States states) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNull(states);
        checkoutFragment.handleStateChanges(states);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void initObservers$lambda$0$1(CheckoutFragment checkoutFragment, CheckoutViewModel.Events events) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNull(events);
        checkoutFragment.handleCheckoutEvents(events);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initObservers$lambda$0$2(CheckoutFragment checkoutFragment, Facility facility) {
        Intrinsics.checkNotNull(facility);
        checkoutFragment.setStoreHeaderInfo(facility);
    }

    private final void initStoreHeader() {
        getViewModel().updateStoreHeader();
    }

    private final void initTermsAndConditionsCTA(TermsAndConditionsCopy tycModel) {
        initViews(tycModel.getTitle());
        String termsOfUse = tycModel.getTermsOfUse();
        String termsAndConditions = tycModel.getTermsAndConditions();
        SpannableString spannableString = new SpannableString(termsAndConditions + termsOfUse + ScanAndGoConstantsKt.PERIOD_CHARACTER);
        spannableString.setSpan(new ForegroundColorSpan(getResources().getColor(R.color.hiperlink)), termsAndConditions.length(), termsAndConditions.length() + termsOfUse.length(), 33);
        FragmentCheckoutBinding fragmentCheckoutBinding = this.binding;
        FragmentCheckoutBinding fragmentCheckoutBinding2 = null;
        if (fragmentCheckoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentCheckoutBinding = null;
        }
        fragmentCheckoutBinding.checkoutTermsAndConditions.setText(spannableString);
        FragmentCheckoutBinding fragmentCheckoutBinding3 = this.binding;
        if (fragmentCheckoutBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentCheckoutBinding3 = null;
        }
        fragmentCheckoutBinding3.checkoutTermsAndConditions.setMovementMethod(LinkMovementMethod.getInstance());
        FragmentCheckoutBinding fragmentCheckoutBinding4 = this.binding;
        if (fragmentCheckoutBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentCheckoutBinding2 = fragmentCheckoutBinding4;
        }
        fragmentCheckoutBinding2.checkoutTermsAndConditions.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.sag.checkout.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CheckoutFragment.initTermsAndConditionsCTA$lambda$0(this.a, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initTermsAndConditionsCTA$lambda$0(CheckoutFragment checkoutFragment, View view) {
        checkoutFragment.getViewModel().openTermsAndConditions();
    }

    private final void initViews(String discountTitle) {
        FragmentCheckoutBinding fragmentCheckoutBinding = this.binding;
        FragmentCheckoutBinding fragmentCheckoutBinding2 = null;
        if (fragmentCheckoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentCheckoutBinding = null;
        }
        fragmentCheckoutBinding.purchaseBtn.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.sag.checkout.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CheckoutFragment.initViews$lambda$0(this.a, view);
            }
        });
        FragmentCheckoutBinding fragmentCheckoutBinding3 = this.binding;
        if (fragmentCheckoutBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentCheckoutBinding3 = null;
        }
        fragmentCheckoutBinding3.checkoutDiscountTitle.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.sag.checkout.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CheckoutFragment.initViews$lambda$1(this.a, view);
            }
        });
        FragmentCheckoutBinding fragmentCheckoutBinding4 = this.binding;
        if (fragmentCheckoutBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentCheckoutBinding4 = null;
        }
        LinearLayout linearLayout = fragmentCheckoutBinding4.linearVisaOfficialCard;
        int i = R.string.scanngo_accessibility_visa_official_card;
        FragmentCheckoutBinding fragmentCheckoutBinding5 = this.binding;
        if (fragmentCheckoutBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentCheckoutBinding5 = null;
        }
        linearLayout.setContentDescription(getString(i, new Object[]{fragmentCheckoutBinding5.labelTextVisaOfficialCard.getText()}));
        FragmentCheckoutBinding fragmentCheckoutBinding6 = this.binding;
        if (fragmentCheckoutBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentCheckoutBinding6 = null;
        }
        fragmentCheckoutBinding6.checkoutDiscountTitle.setText(discountTitle);
        FragmentCheckoutBinding fragmentCheckoutBinding7 = this.binding;
        if (fragmentCheckoutBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentCheckoutBinding7 = null;
        }
        TextView textView = fragmentCheckoutBinding7.checkoutDiscountTitle;
        int i2 = R.string.scanngo_accessibility_link;
        FragmentCheckoutBinding fragmentCheckoutBinding8 = this.binding;
        if (fragmentCheckoutBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentCheckoutBinding2 = fragmentCheckoutBinding8;
        }
        textView.setContentDescription(getString(i2, new Object[]{fragmentCheckoutBinding2.checkoutDiscountTitle.getText()}));
    }

    static /* synthetic */ void initViews$default(CheckoutFragment checkoutFragment, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        checkoutFragment.initViews(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initViews$lambda$0(CheckoutFragment checkoutFragment, View view) {
        checkoutFragment.getViewModel().handleAnalytics(CheckoutViewModel.AnalyticsStatesAndActions.PURCHASE_BUTTON_CLICKED);
        checkoutFragment.getViewModel().startCheckout();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initViews$lambda$1(CheckoutFragment checkoutFragment, View view) {
        checkoutFragment.getViewModel().handleAnalytics(CheckoutViewModel.AnalyticsStatesAndActions.DISCOUNT_HELP);
        checkoutFragment.getViewModel().openFAQDiscountsLink();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void initializeViewsWithData(CheckoutViewModel.States.SuccessfullyInitialized state) throws NoWhenBranchMatchedException {
        handleDisneyVisaDiscountStates(state.getDisneyVisaDiscountState());
        PaymentSession paymentSession = state.getPaymentSession();
        if (paymentSession != null) {
            handlePaymentInformationChange(paymentSession);
        } else {
            prepareViewsToShowData();
        }
        List<CheckoutItem> checkoutItems = state.getCheckoutItems();
        if (checkoutItems != null) {
            FragmentCheckoutBinding fragmentCheckoutBinding = this.binding;
            PaymentFragment paymentFragment = null;
            if (fragmentCheckoutBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentCheckoutBinding = null;
            }
            fragmentCheckoutBinding.orderListView.setOrderItemList(checkoutItems);
            OrderTotal total = state.getTotal();
            if (total != null) {
                setOrderTotal(total, state.getDiscounts(), state.getSummaryCopies(), state.getMiscFees());
                PaymentFragment paymentFragment2 = this.paymentFragment;
                if (paymentFragment2 != null) {
                    if (paymentFragment2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("paymentFragment");
                    } else {
                        paymentFragment = paymentFragment2;
                    }
                    paymentFragment.updatePrice(total.getTotal());
                }
            }
        }
        initCopiesCheckout(state.getInitializedCopy());
        initTermsAndConditionsCTA(state.getTermsAndConditionsCopies());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LayoutTransition layoutTransition_delegate$lambda$0() {
        LayoutTransition layoutTransition = new LayoutTransition();
        layoutTransition.enableTransitionType(4);
        layoutTransition.setDuration(500L);
        return layoutTransition;
    }

    private final void navigateToOrderConfirmation(String localOrderId, long purchaseDate) {
        Vibrator vibrator = getVibrator();
        if (vibrator != null) {
            vibrator.vibrate(VibrationEffect.createWaveform(ScanAndGoConstantsKt.getVIBRATION_HEAVY(), -1));
        }
        ConfirmAndPurchaseFragmentListener confirmAndPurchaseFragmentListener = this.listener;
        if (confirmAndPurchaseFragmentListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("listener");
            confirmAndPurchaseFragmentListener = null;
        }
        confirmAndPurchaseFragmentListener.successfulCheckout();
        getNavigator().o(OrderConfirmationFragment.INSTANCE.createNavigationEntry(localOrderId, purchaseDate, false, true));
    }

    private final void openUrlInApp(String title, String url) {
        getNavigator().o(WebViewFragment.Companion.createNavigationEntry$default(WebViewFragment.INSTANCE, title, url, null, 4, null));
    }

    private final void prepareViewsToShowData() {
        FragmentCheckoutBinding fragmentCheckoutBinding = this.binding;
        if (fragmentCheckoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentCheckoutBinding = null;
        }
        FrameLayout frameLayout = fragmentCheckoutBinding.loader;
        Intrinsics.checkNotNullExpressionValue(frameLayout, "loader");
        ViewExtensionsKt.makeGone(frameLayout);
        ConstraintLayout constraintLayout = fragmentCheckoutBinding.errorView;
        Intrinsics.checkNotNullExpressionValue(constraintLayout, "errorView");
        ViewExtensionsKt.makeGone(constraintLayout);
        NestedScrollView nestedScrollView = fragmentCheckoutBinding.mainLayout;
        Intrinsics.checkNotNullExpressionValue(nestedScrollView, "mainLayout");
        ViewExtensionsKt.makeVisible(nestedScrollView);
    }

    private final void retryLoadCalculatedCart() {
        FragmentCheckoutBinding fragmentCheckoutBinding = this.binding;
        if (fragmentCheckoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentCheckoutBinding = null;
        }
        FrameLayout frameLayout = fragmentCheckoutBinding.loader;
        Intrinsics.checkNotNullExpressionValue(frameLayout, "loader");
        ViewExtensionsKt.makeVisible(frameLayout);
        getViewModel().loadCalculatedCart();
    }

    private final void setStoreHeaderInfo(Facility store) {
        FragmentCheckoutBinding fragmentCheckoutBinding = this.binding;
        FragmentCheckoutBinding fragmentCheckoutBinding2 = null;
        if (fragmentCheckoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentCheckoutBinding = null;
        }
        fragmentCheckoutBinding.headerEmptyBag.storeName.setText(store.getName());
        String ancestorName = FacilityExtensionsKt.getAncestorName(store);
        FragmentCheckoutBinding fragmentCheckoutBinding3 = this.binding;
        if (fragmentCheckoutBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentCheckoutBinding2 = fragmentCheckoutBinding3;
        }
        TextView textView = fragmentCheckoutBinding2.headerEmptyBag.storeLocation;
        String ancestorLand = store.getAncestorLand();
        if (ancestorLand != null && ancestorLand.length() != 0) {
            ancestorName = getResources().getString(R.string.scanngo_store_location, store.getAncestorLand(), ancestorName);
        }
        textView.setText(ancestorName);
    }

    private final void showCalculateServiceError(String errorMessage, String errorTitle) {
        FragmentCheckoutBinding fragmentCheckoutBinding = this.binding;
        FragmentCheckoutBinding fragmentCheckoutBinding2 = null;
        if (fragmentCheckoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentCheckoutBinding = null;
        }
        FrameLayout frameLayout = fragmentCheckoutBinding.loader;
        Intrinsics.checkNotNullExpressionValue(frameLayout, "loader");
        ViewExtensionsKt.makeGone(frameLayout);
        FragmentCheckoutBinding fragmentCheckoutBinding3 = this.binding;
        if (fragmentCheckoutBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentCheckoutBinding2 = fragmentCheckoutBinding3;
        }
        ConstraintLayout constraintLayout = fragmentCheckoutBinding2.errorView;
        Intrinsics.checkNotNullExpressionValue(constraintLayout, "errorView");
        ViewExtensionsKt.makeGone(constraintLayout);
        showErrorBanner$default(this, errorTitle, errorMessage, null, new Function0() { // from class: com.disney.wdpro.sag.checkout.c
            public final Object invoke() {
                return CheckoutFragment.showCalculateServiceError$lambda$0(this.a);
            }
        }, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showCalculateServiceError$lambda$0(CheckoutFragment checkoutFragment) {
        FragmentCheckoutBinding fragmentCheckoutBinding = checkoutFragment.binding;
        if (fragmentCheckoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentCheckoutBinding = null;
        }
        FrameLayout frameLayout = fragmentCheckoutBinding.loader;
        Intrinsics.checkNotNullExpressionValue(frameLayout, "loader");
        ViewExtensionsKt.makeVisible(frameLayout);
        checkoutFragment.getViewModel().loadCalculatedCart();
        return Unit.INSTANCE;
    }

    private final void showCheckoutCartExpiredError(ErrorMessageCopies copies) {
        FragmentCheckoutBinding fragmentCheckoutBinding = this.binding;
        if (fragmentCheckoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentCheckoutBinding = null;
        }
        FrameLayout frameLayout = fragmentCheckoutBinding.loader;
        Intrinsics.checkNotNullExpressionValue(frameLayout, "loader");
        ViewExtensionsKt.makeGone(frameLayout);
        DialogUtils.showDialog$default(DialogUtils.INSTANCE, getContext(), copies.getTitle(), copies.getMessage(), copies.getSecondaryButton(), new Function0() { // from class: com.disney.wdpro.sag.checkout.f
            public final Object invoke() {
                return CheckoutFragment.showCheckoutCartExpiredError$lambda$0(this.a);
            }
        }, null, null, false, 0, 0, 992, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showCheckoutCartExpiredError$lambda$0(CheckoutFragment checkoutFragment) {
        checkoutFragment.onBackPressed();
        return Unit.INSTANCE;
    }

    private final void showCheckoutServiceError(String errorMessage, String errorTitle) {
        FragmentCheckoutBinding fragmentCheckoutBinding = this.binding;
        if (fragmentCheckoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentCheckoutBinding = null;
        }
        FrameLayout frameLayout = fragmentCheckoutBinding.loader;
        Intrinsics.checkNotNullExpressionValue(frameLayout, "loader");
        ViewExtensionsKt.makeGone(frameLayout);
        showErrorBanner$default(this, errorTitle, errorMessage, null, null, 12, null);
    }

    private final ErrorBannerFragment showErrorBanner(String errorTitle, String message, com.disney.wdpro.support.dialog.c.c hierarchy, Function0<Unit> onRetry) {
        return BannerUtils.showBanner$default(BannerUtils.INSTANCE, getActivity(), errorTitle, message, null, hierarchy, onRetry, null, 72, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ ErrorBannerFragment showErrorBanner$default(CheckoutFragment checkoutFragment, String str, String str2, com.disney.wdpro.support.dialog.c.c cVar, Function0 function0, int i, Object obj) {
        if ((i & 4) != 0) {
            cVar = com.disney.wdpro.support.dialog.c.c.SERVICE_ERROR;
        }
        if ((i & 8) != 0) {
            function0 = null;
        }
        return checkoutFragment.showErrorBanner(str, str2, cVar, function0);
    }

    private final void showInitialLoading() {
        FragmentCheckoutBinding fragmentCheckoutBinding = this.binding;
        if (fragmentCheckoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentCheckoutBinding = null;
        }
        FrameLayout frameLayout = fragmentCheckoutBinding.loader;
        Intrinsics.checkNotNullExpressionValue(frameLayout, "loader");
        ViewExtensionsKt.makeVisible(frameLayout);
        NestedScrollView nestedScrollView = fragmentCheckoutBinding.mainLayout;
        Intrinsics.checkNotNullExpressionValue(nestedScrollView, "mainLayout");
        ViewExtensionsKt.makeGone(nestedScrollView);
        ConstraintLayout constraintLayout = fragmentCheckoutBinding.errorView;
        Intrinsics.checkNotNullExpressionValue(constraintLayout, "errorView");
        ViewExtensionsKt.makeGone(constraintLayout);
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [android.view.View, com.disney.wdpro.sag.common.custom.FullScreenErrorView, java.lang.Object] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private final void showInitializeAppError(ErrorMessageCopies copies) {
        FragmentCheckoutBinding fragmentCheckoutBinding = this.binding;
        FragmentCheckoutBinding fragmentCheckoutBinding2 = null;
        if (fragmentCheckoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentCheckoutBinding = null;
        }
        FrameLayout frameLayout = fragmentCheckoutBinding.loader;
        Intrinsics.checkNotNullExpressionValue(frameLayout, "loader");
        ViewExtensionsKt.makeGone(frameLayout);
        FragmentCheckoutBinding fragmentCheckoutBinding3 = this.binding;
        if (fragmentCheckoutBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentCheckoutBinding3 = null;
        }
        NestedScrollView nestedScrollView = fragmentCheckoutBinding3.mainLayout;
        Intrinsics.checkNotNullExpressionValue(nestedScrollView, "mainLayout");
        ViewExtensionsKt.makeGone(nestedScrollView);
        String title = copies.getTitle();
        String message = copies.getMessage();
        FragmentCheckoutBinding fragmentCheckoutBinding4 = this.binding;
        if (fragmentCheckoutBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentCheckoutBinding2 = fragmentCheckoutBinding4;
        }
        ?? r1 = fragmentCheckoutBinding2.errorView;
        Intrinsics.checkNotNull((Object) r1);
        ViewExtensionsKt.makeVisible(r1);
        r1.hideStoreInformation();
        r1.setSecondaryButtonLabel(copies.getSecondaryButton());
        r1.setTitle(title);
        r1.setMessage(message);
        r1.setMarginTop(getFullScreenErrorMarginTop());
        r1.setSecondaryButtonBehavior(new Function0() { // from class: com.disney.wdpro.sag.checkout.j
            public final Object invoke() {
                return CheckoutFragment.showInitializeAppError$lambda$0$0(this.a);
            }
        });
        String string = getString(R.string.scanngo_accessibility_alert_message, new Object[]{title + " " + message});
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        r1.setTitleContentDescription(string);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showInitializeAppError$lambda$0$0(CheckoutFragment checkoutFragment) {
        checkoutFragment.getViewModel().loadCalculatedCart();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r12v2, types: [android.view.View, com.disney.wdpro.sag.common.custom.FullScreenErrorView, java.lang.Object] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private final void showOrderTotalError(ErrorMessageCopies copies, String errorTitle) {
        String secondaryButton = copies.getSecondaryButton();
        String title = copies.getTitle();
        String message = copies.getMessage();
        FragmentCheckoutBinding fragmentCheckoutBinding = this.binding;
        FragmentCheckoutBinding fragmentCheckoutBinding2 = null;
        if (fragmentCheckoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentCheckoutBinding = null;
        }
        FrameLayout frameLayout = fragmentCheckoutBinding.loader;
        Intrinsics.checkNotNullExpressionValue(frameLayout, "loader");
        ViewExtensionsKt.makeGone(frameLayout);
        FragmentCheckoutBinding fragmentCheckoutBinding3 = this.binding;
        if (fragmentCheckoutBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentCheckoutBinding3 = null;
        }
        NestedScrollView nestedScrollView = fragmentCheckoutBinding3.mainLayout;
        Intrinsics.checkNotNullExpressionValue(nestedScrollView, "mainLayout");
        ViewExtensionsKt.makeGone(nestedScrollView);
        final ErrorBannerFragment errorBannerFragmentShowErrorBanner$default = showErrorBanner$default(this, errorTitle, secondaryButton, null, new Function0() { // from class: com.disney.wdpro.sag.checkout.h
            public final Object invoke() {
                return CheckoutFragment.showOrderTotalError$lambda$0(this.a);
            }
        }, 4, null);
        FragmentCheckoutBinding fragmentCheckoutBinding4 = this.binding;
        if (fragmentCheckoutBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentCheckoutBinding2 = fragmentCheckoutBinding4;
        }
        ?? r12 = fragmentCheckoutBinding2.errorView;
        Intrinsics.checkNotNull((Object) r12);
        ViewExtensionsKt.makeVisible(r12);
        r12.hideStoreInformation();
        r12.setTitle(title);
        r12.setMessage(message);
        r12.setMarginTop(getFullScreenErrorMarginTop());
        r12.setSecondaryButtonLabel(secondaryButton);
        r12.setSecondaryButtonBehavior(new Function0() { // from class: com.disney.wdpro.sag.checkout.i
            public final Object invoke() {
                return CheckoutFragment.showOrderTotalError$lambda$1$0(errorBannerFragmentShowErrorBanner$default, this);
            }
        });
        String string = getString(R.string.scanngo_accessibility_alert_message, new Object[]{title + " " + message});
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        r12.setTitleContentDescription(string);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showOrderTotalError$lambda$0(CheckoutFragment checkoutFragment) {
        checkoutFragment.retryLoadCalculatedCart();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showOrderTotalError$lambda$1$0(ErrorBannerFragment errorBannerFragment, CheckoutFragment checkoutFragment) {
        if (errorBannerFragment != null) {
            errorBannerFragment.dismiss();
        }
        checkoutFragment.retryLoadCalculatedCart();
        return Unit.INSTANCE;
    }

    private final void showProcessingCardsError(String errorMessage, String errorTitle) {
        FragmentCheckoutBinding fragmentCheckoutBinding = this.binding;
        if (fragmentCheckoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentCheckoutBinding = null;
        }
        FrameLayout frameLayout = fragmentCheckoutBinding.loader;
        Intrinsics.checkNotNullExpressionValue(frameLayout, "loader");
        ViewExtensionsKt.makeGone(frameLayout);
        showErrorBanner$default(this, errorTitle, errorMessage, com.disney.wdpro.support.dialog.c.c.TRANSACTIONAL, null, 8, null);
    }

    private final void showReadyForCheckout(boolean readyToCheckout, List<StoredValueCard> storedValueCards, Float newTotal) {
        FragmentCheckoutBinding fragmentCheckoutBinding = this.binding;
        FragmentCheckoutBinding fragmentCheckoutBinding2 = null;
        if (fragmentCheckoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentCheckoutBinding = null;
        }
        fragmentCheckoutBinding.purchaseBtn.setEnabled(readyToCheckout);
        showStoredValueCard(storedValueCards);
        FragmentCheckoutBinding fragmentCheckoutBinding3 = this.binding;
        if (fragmentCheckoutBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentCheckoutBinding2 = fragmentCheckoutBinding3;
        }
        fragmentCheckoutBinding2.checkoutPaymentBreakdown.totalDue.setPrice(newTotal != null ? newTotal.floatValue() : 0.0f);
    }

    private final void showStoredValueCard(List<StoredValueCard> storedValueCards) {
        FragmentCheckoutBinding fragmentCheckoutBinding = this.binding;
        if (fragmentCheckoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentCheckoutBinding = null;
        }
        LinearLayout linearLayout = fragmentCheckoutBinding.checkoutPaymentBreakdown.linearStoredValueCards;
        Intrinsics.checkNotNullExpressionValue(linearLayout, "linearStoredValueCards");
        List<StoredValueCard> list = storedValueCards;
        if (list == null || list.isEmpty()) {
            ViewExtKt.i(linearLayout);
        } else {
            ViewExtKt.j(linearLayout);
        }
        linearLayout.removeAllViews();
        if (storedValueCards != null) {
            Iterator<T> it = storedValueCards.iterator();
            while (it.hasNext()) {
                linearLayout.addView(buildStoreValueCardView((StoredValueCard) it.next()));
            }
        }
    }

    private final void startProcessingPayment() {
        FragmentCheckoutBinding fragmentCheckoutBinding = this.binding;
        PaymentFragment paymentFragment = null;
        if (fragmentCheckoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentCheckoutBinding = null;
        }
        FrameLayout frameLayout = fragmentCheckoutBinding.loader;
        Intrinsics.checkNotNullExpressionValue(frameLayout, "loader");
        ViewExtensionsKt.makeVisible(frameLayout);
        PaymentFragment paymentFragment2 = this.paymentFragment;
        if (paymentFragment2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentFragment");
        } else {
            paymentFragment = paymentFragment2;
        }
        paymentFragment.processCards(new FraudParameter[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CheckoutViewModel viewModel_delegate$lambda$0(CheckoutFragment checkoutFragment) {
        return (CheckoutViewModel) v1.d(checkoutFragment, checkoutFragment.getViewModelFactory$scan_and_go_lib_release()).a(CheckoutViewModel.class);
    }

    @NotNull
    public final DPayAnalyticsServiceImpl getDPayAnalyticsServiceImpl$scan_and_go_lib_release() {
        DPayAnalyticsServiceImpl dPayAnalyticsServiceImpl = this.dPayAnalyticsServiceImpl;
        if (dPayAnalyticsServiceImpl != null) {
            return dPayAnalyticsServiceImpl;
        }
        Intrinsics.throwUninitializedPropertyAccessException("dPayAnalyticsServiceImpl");
        return null;
    }

    @NotNull
    public final PaymentWidgetHandler getPaymentWidgetHandler$scan_and_go_lib_release() {
        PaymentWidgetHandler paymentWidgetHandler = this.paymentWidgetHandler;
        if (paymentWidgetHandler != null) {
            return paymentWidgetHandler;
        }
        Intrinsics.throwUninitializedPropertyAccessException("paymentWidgetHandler");
        return null;
    }

    @Override // com.disney.wdpro.sag.base.CheckoutConfirmationFragment
    @NotNull
    public View getRootView() {
        FragmentCheckoutBinding fragmentCheckoutBinding = this.binding;
        if (fragmentCheckoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentCheckoutBinding = null;
        }
        FrameLayout frameLayoutM200getRoot = fragmentCheckoutBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(frameLayoutM200getRoot, "getRoot(...)");
        return frameLayoutM200getRoot;
    }

    @NotNull
    public final com.disney.wdpro.fnb.commons.k<CheckoutViewModel> getViewModelFactory$scan_and_go_lib_release() {
        com.disney.wdpro.fnb.commons.k<CheckoutViewModel> kVar = this.viewModelFactory;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        getScanAndGoComponent().getCheckoutSubcomponentBuilder().checkoutModule(new CheckoutModule(this)).build().inject(this);
        ConfirmAndPurchaseFragmentListener activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.sag.checkout.CheckoutFragment.ConfirmAndPurchaseFragmentListener");
        this.listener = activity;
        initObservers();
        initStoreHeader();
        getViewModel().initializeCheckoutItems();
    }

    @Override // com.disney.wdpro.sag.checkout.PaymentWidgetHandler.PaymentWidgetListener
    public void onAppliedAmountChange(@NotNull DisplayCard card) {
        Intrinsics.checkNotNullParameter(card, "card");
        getViewModel().onAppliedAmountChange(card);
    }

    @Override // com.disney.wdpro.sag.common.OnBackButtonPressedListener
    public void onBackPressed() {
        if (getViewModel().disableBackButton()) {
            return;
        }
        goBackToBag();
    }

    @Override // com.disney.wdpro.sag.checkout.PaymentWidgetHandler.PaymentWidgetListener
    public void onCanModifyAmount(boolean ready) {
        getViewModel().onCanModifyAmount(ready);
    }

    @Override // com.disney.wdpro.sag.checkout.PaymentWidgetHandler.PaymentWidgetListener
    public void onCardsProcessed(boolean processed, @Nullable ProcessedCards processedCards, @Nullable Throwable throwable) {
        getViewModel().checkoutWithCards(processed, processedCards, throwable);
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        FragmentCheckoutBinding fragmentCheckoutBindingInflate = FragmentCheckoutBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(fragmentCheckoutBindingInflate, "inflate(...)");
        this.binding = fragmentCheckoutBindingInflate;
        if (fragmentCheckoutBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentCheckoutBindingInflate = null;
        }
        FrameLayout frameLayoutM200getRoot = fragmentCheckoutBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(frameLayoutM200getRoot, "getRoot(...)");
        return frameLayoutM200getRoot;
    }

    @Override // com.disney.wdpro.sag.checkout.PaymentWidgetHandler.PaymentWidgetListener
    public void onReadyToProcess(boolean ready, @Nullable List<BasicCardDetails> basicCardDetailsList) {
        getViewModel().cardsAreReadyToBeProcessed(ready, basicCardDetailsList);
    }

    @Override // com.disney.wdpro.sag.checkout.PaymentWidgetHandler.PaymentWidgetListener
    public void onSessionLoaded(boolean loaded, @Nullable Throwable throwable) {
        getViewModel().onSessionLoaded(loaded, throwable);
    }

    @Override // com.disney.wdpro.sag.checkout.PaymentWidgetHandler.PaymentWidgetListener
    public void onUserEvent(@NotNull PaymentsAnalyticsEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        getViewModel().onUserPaymentSheetEvent(event);
    }

    public final void setDPayAnalyticsServiceImpl$scan_and_go_lib_release(@NotNull DPayAnalyticsServiceImpl dPayAnalyticsServiceImpl) {
        Intrinsics.checkNotNullParameter(dPayAnalyticsServiceImpl, "<set-?>");
        this.dPayAnalyticsServiceImpl = dPayAnalyticsServiceImpl;
    }

    public final void setPaymentWidgetHandler$scan_and_go_lib_release(@NotNull PaymentWidgetHandler paymentWidgetHandler) {
        Intrinsics.checkNotNullParameter(paymentWidgetHandler, "<set-?>");
        this.paymentWidgetHandler = paymentWidgetHandler;
    }

    public final void setViewModelFactory$scan_and_go_lib_release(@NotNull com.disney.wdpro.fnb.commons.k<CheckoutViewModel> kVar) {
        Intrinsics.checkNotNullParameter(kVar, "<set-?>");
        this.viewModelFactory = kVar;
    }

    @Override // com.disney.wdpro.sag.checkout.PaymentWidgetHandler.PaymentWidgetListener
    public void trackAction(@NotNull PaymentsAnalyticsEvent event, @NotNull Map<String, String> contextMap) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(contextMap, "contextMap");
        getViewModel().trackPaymentSheetAction(event, contextMap);
    }
}
