package com.disney.wdpro.paymentsui.fragments;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.fragment.app.Fragment;
import com.disney.wdpro.payments.models.BaseCardDetails;
import com.disney.wdpro.payments.models.ProcessedCards;
import com.disney.wdpro.payments.models.Session;
import com.disney.wdpro.payments.models.enums.CardTypeEnum;
import com.disney.wdpro.payments.models.enums.IssuerNameEnum;
import com.disney.wdpro.paymentsui.activities.AddCreditCardActivity;
import com.disney.wdpro.paymentsui.constants.PaymentDisplayType;
import com.disney.wdpro.paymentsui.constants.PaymentNavigationState;
import com.disney.wdpro.paymentsui.constants.PaymentsAnalyticsEvent;
import com.disney.wdpro.paymentsui.constants.PaymentsAnalyticsEventKt;
import com.disney.wdpro.paymentsui.constants.PaymentsConstants;
import com.disney.wdpro.paymentsui.model.BasicCardDetails;
import com.disney.wdpro.paymentsui.model.DisplayCard;
import com.disney.wdpro.paymentsui.model.DpayDeclineError;
import com.disney.wdpro.paymentsui.utils.CardHelperKt;
import com.disney.wdpro.paymentsui.utils.CardValidator;
import com.disney.wdpro.paymentsui.utils.DisplayCardComparator;
import com.disney.wdpro.paymentsui.utils.DoubleExtensionsKt;
import com.disney.wdpro.paymentsui.utils.DpayListener;
import com.disney.wdpro.paymentsui.utils.ErrorExentionsKt;
import com.disney.wdpro.paymentsui.utils.EventObserver;
import com.disney.wdpro.paymentsui.utils.FragmentUtilsKt;
import com.disney.wdpro.paymentsui.utils.PaymentCopyTextKt;
import com.disney.wdpro.paymentsui.utils.PaymentsAnalyticsExtensionsKt;
import com.disney.wdpro.paymentsui.view.CardLineItem;
import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModel;
import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModelFactory;
import com.disney.wdpro.photopass_plus.analytics.PhotoPassAnalyticsConstants;
import com.disney.wdpro.support.widget.Loader;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000Æ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010%\n\u0002\b\f\u0018\u0000 \u0080\u00012\u00020\u0001:\u0004\u0081\u0001\u0080\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u0003J\u0017\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0003J\u0017\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0017\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0018\u0010\u0003J\u000f\u0010\u0019\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0019\u0010\u0003J'\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u001d\u0010\"\u001a\u00020\u001d2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00130 H\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020\u001d2\u0006\u0010$\u001a\u00020\u0013H\u0002¢\u0006\u0004\b%\u0010&J\u001f\u0010(\u001a\u00020\u001a2\u0006\u0010'\u001a\u00020\u001a2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u0006H\u0002¢\u0006\u0004\b*\u0010\u0003J\u000f\u0010,\u001a\u00020+H\u0016¢\u0006\u0004\b,\u0010-J\u0019\u00100\u001a\u00020\u00062\b\u0010/\u001a\u0004\u0018\u00010.H\u0016¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\u0006H\u0016¢\u0006\u0004\b2\u0010\u0003J-\u00108\u001a\u0004\u0018\u0001072\u0006\u00104\u001a\u0002032\b\u00106\u001a\u0004\u0018\u0001052\b\u0010/\u001a\u0004\u0018\u00010.H\u0016¢\u0006\u0004\b8\u00109J\u0017\u0010<\u001a\u00020\u00062\u0006\u0010;\u001a\u00020:H\u0016¢\u0006\u0004\b<\u0010=J\u000f\u0010>\u001a\u00020\u0006H\u0016¢\u0006\u0004\b>\u0010\u0003J\u000f\u0010?\u001a\u00020\u0006H\u0016¢\u0006\u0004\b?\u0010\u0003J)\u0010E\u001a\u00020\u00062\u0006\u0010A\u001a\u00020@2\u0006\u0010B\u001a\u00020@2\b\u0010D\u001a\u0004\u0018\u00010CH\u0016¢\u0006\u0004\bE\u0010FJ7\u0010L\u001a\u00020\u00062\u0006\u0010G\u001a\u00020+2\u0006\u0010H\u001a\u00020+2\u0006\u0010I\u001a\u00020+2\u0006\u0010J\u001a\u00020+2\b\b\u0002\u0010K\u001a\u00020+¢\u0006\u0004\bL\u0010MJ\u0015\u0010P\u001a\u00020\u00062\u0006\u0010O\u001a\u00020N¢\u0006\u0004\bP\u0010QJ\u0015\u0010P\u001a\u00020\u00062\u0006\u0010$\u001a\u00020\u0013¢\u0006\u0004\bP\u0010\u0016J\u0015\u0010R\u001a\u00020\u00062\u0006\u0010$\u001a\u00020\u0013¢\u0006\u0004\bR\u0010\u0016J\u0015\u0010S\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020@¢\u0006\u0004\bS\u0010TJ\u0015\u0010S\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\bS\u0010\bJ\u0015\u0010U\u001a\u00020\u00062\u0006\u0010I\u001a\u00020+¢\u0006\u0004\bU\u0010VJ\u000f\u0010X\u001a\u00020\u0006H\u0000¢\u0006\u0004\bW\u0010\u0003J\r\u0010Y\u001a\u00020\u0006¢\u0006\u0004\bY\u0010\u0003R\u0018\u0010[\u001a\u0004\u0018\u00010Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010\\R\u0016\u0010]\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010^R\"\u0010`\u001a\u000e\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020+0_8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b`\u0010aR\u0016\u0010c\u001a\u00020b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bc\u0010dR\u0016\u0010\u000f\u001a\u00020\u000e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000f\u0010eR\u0016\u0010g\u001a\u00020f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bg\u0010hR\u0016\u0010j\u001a\u00020i8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bj\u0010kR\"\u0010m\u001a\u00020l8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bm\u0010n\u001a\u0004\bo\u0010p\"\u0004\bq\u0010rR\u0016\u0010s\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bs\u0010^R\u0016\u0010t\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bt\u0010^R\u0016\u0010u\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bu\u0010^R\"\u0010w\u001a\u000e\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020+0v8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bw\u0010aR\"\u0010x\u001a\u00020N8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bx\u0010y\u001a\u0004\bz\u0010{\"\u0004\b|\u0010QR\u0016\u0010\u007f\u001a\u0004\u0018\u00010Z8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b}\u0010~¨\u0006\u0082\u0001"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/PaymentCompactFragment;", "Lcom/disney/wdpro/commons/f;", "<init>", "()V", "", PhotoPassAnalyticsConstants.PHOTO_PASS_KEY_PRICE, "", "internalUpdatePrice", "(D)V", "Lcom/disney/wdpro/payments/models/ProcessedCards;", "processedCards", "lockStoredValueFailures", "(Lcom/disney/wdpro/payments/models/ProcessedCards;)V", "loadCards", "Lcom/disney/wdpro/payments/models/Session;", PaymentsConstants.EXTRA_SESSION, "loadClientConfig", "(Lcom/disney/wdpro/payments/models/Session;)V", "resetCreditCardEntry", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "card", "openEditCreditCard", "(Lcom/disney/wdpro/paymentsui/model/DisplayCard;)V", "openEditStoredValueCard", "showPaymentDetails", "showReviewState", "", "rewardsCardPresent", "isSingleCredit", "Lcom/disney/wdpro/paymentsui/view/CardLineItem;", "buildCreditCardLineItem", "(Lcom/disney/wdpro/paymentsui/model/DisplayCard;ZZ)Lcom/disney/wdpro/paymentsui/view/CardLineItem;", "", "giftCardList", "buildGiftCardLineItem", "(Ljava/util/List;)Lcom/disney/wdpro/paymentsui/view/CardLineItem;", "displayCard", "buildRewardsCardLineItem", "(Lcom/disney/wdpro/paymentsui/model/DisplayCard;)Lcom/disney/wdpro/paymentsui/view/CardLineItem;", "cvvRequired", "shouldShowCvv", "(ZLcom/disney/wdpro/paymentsui/model/DisplayCard;)Z", "unReviewOrShowWallet", "", "getAnalyticsPageName", "()Ljava/lang/String;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onDestroyView", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "onPause", "onResume", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "token", "paymentClient", "authToken", "hmac", "hmacVersion", "reloadSession", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lcom/disney/wdpro/paymentsui/constants/PaymentNavigationState;", "newState", "updateView", "(Lcom/disney/wdpro/paymentsui/constants/PaymentNavigationState;)V", "replaceCreditCard", "updatePrice", "(I)V", "updateAuthzToken", "(Ljava/lang/String;)V", "unReview$dpay_ui_release", "unReview", "isReadyToPay", "Lrm/q;", "_binding", "Lrm/q;", "isLoggedInUser", "Z", "", "images", "Ljava/util/Map;", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel;", "viewModel", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel;", "Lcom/disney/wdpro/payments/models/Session;", "Lcom/disney/wdpro/paymentsui/fragments/PaymentCompactFragment$OnPaymentCheckoutNavigationListener;", "onPaymentCheckoutNavigationListener", "Lcom/disney/wdpro/paymentsui/fragments/PaymentCompactFragment$OnPaymentCheckoutNavigationListener;", "Lcom/disney/wdpro/support/util/u;", "keyboardUtil", "Lcom/disney/wdpro/support/util/u;", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "viewModelFactory", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "getViewModelFactory", "()Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "setViewModelFactory", "(Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;)V", "canModifyPrice", "isNestedFlow", "wasCreditDeclined", "", "analyticsContextMap", "currentState", "Lcom/disney/wdpro/paymentsui/constants/PaymentNavigationState;", "getCurrentState$dpay_ui_release", "()Lcom/disney/wdpro/paymentsui/constants/PaymentNavigationState;", "setCurrentState$dpay_ui_release", "getBinding", "()Lrm/q;", "binding", "Companion", "OnPaymentCheckoutNavigationListener", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nPaymentCompactFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PaymentCompactFragment.kt\ncom/disney/wdpro/paymentsui/fragments/PaymentCompactFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,699:1\n1#2:700\n536#3:701\n521#3,6:702\n1869#4,2:708\n1869#4,2:710\n1761#4,3:712\n774#4:715\n865#4,2:716\n3106#4,5:718\n*S KotlinDebug\n*F\n+ 1 PaymentCompactFragment.kt\ncom/disney/wdpro/paymentsui/fragments/PaymentCompactFragment\n*L\n321#1:701\n321#1:702,6\n443#1:708,2\n452#1:710,2\n545#1:712,3\n546#1:715\n546#1:716,2\n549#1:718,5\n*E\n"})
public final class PaymentCompactFragment extends com.disney.wdpro.commons.f {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private rm.q _binding;
    private boolean canModifyPrice;
    private Map<String, String> images;
    private boolean isLoggedInUser;
    private boolean isNestedFlow;
    private com.disney.wdpro.support.util.u keyboardUtil;
    private OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener;
    private Session session;
    private PaymentViewModel viewModel;

    @Inject
    public PaymentViewModelFactory viewModelFactory;
    private boolean wasCreditDeclined;

    @NotNull
    private Map<String, String> analyticsContextMap = new LinkedHashMap();

    @NotNull
    private PaymentNavigationState currentState = PaymentNavigationState.Loading;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JL\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0007H\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/PaymentCompactFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/disney/wdpro/paymentsui/fragments/PaymentCompactFragment;", "sessionToken", "", "paymentClient", "authToken", "hmac", "useLoader", "", "displayAsNested", "displayStyle", "Lcom/disney/wdpro/paymentsui/constants/PaymentDisplayType;", "hmacVersion", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ PaymentCompactFragment newInstance$default(Companion companion, String str, String str2, String str3, String str4, boolean z, boolean z2, PaymentDisplayType paymentDisplayType, String str5, int i, Object obj) {
            if ((i & 16) != 0) {
                z = false;
            }
            if ((i & 32) != 0) {
                z2 = false;
            }
            return companion.newInstance(str, str2, str3, str4, z, z2, paymentDisplayType, str5);
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final PaymentCompactFragment newInstance(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull PaymentDisplayType paymentDisplayType, @NotNull String str5) {
            Intrinsics.checkNotNullParameter(str, "sessionToken");
            Intrinsics.checkNotNullParameter(str2, "paymentClient");
            Intrinsics.checkNotNullParameter(str3, "authToken");
            Intrinsics.checkNotNullParameter(str4, "hmac");
            Intrinsics.checkNotNullParameter(paymentDisplayType, "displayStyle");
            Intrinsics.checkNotNullParameter(str5, "hmacVersion");
            return newInstance$default(this, str, str2, str3, str4, false, false, paymentDisplayType, str5, 48, null);
        }

        private Companion() {
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final PaymentCompactFragment newInstance(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, boolean z, @NotNull PaymentDisplayType paymentDisplayType, @NotNull String str5) {
            Intrinsics.checkNotNullParameter(str, "sessionToken");
            Intrinsics.checkNotNullParameter(str2, "paymentClient");
            Intrinsics.checkNotNullParameter(str3, "authToken");
            Intrinsics.checkNotNullParameter(str4, "hmac");
            Intrinsics.checkNotNullParameter(paymentDisplayType, "displayStyle");
            Intrinsics.checkNotNullParameter(str5, "hmacVersion");
            return newInstance$default(this, str, str2, str3, str4, z, false, paymentDisplayType, str5, 32, null);
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final PaymentCompactFragment newInstance(@NotNull String sessionToken, @NotNull String paymentClient, @NotNull String authToken, @NotNull String hmac, boolean useLoader, boolean displayAsNested, @NotNull PaymentDisplayType displayStyle, @NotNull String hmacVersion) {
            Intrinsics.checkNotNullParameter(sessionToken, "sessionToken");
            Intrinsics.checkNotNullParameter(paymentClient, "paymentClient");
            Intrinsics.checkNotNullParameter(authToken, "authToken");
            Intrinsics.checkNotNullParameter(hmac, "hmac");
            Intrinsics.checkNotNullParameter(displayStyle, "displayStyle");
            Intrinsics.checkNotNullParameter(hmacVersion, "hmacVersion");
            PaymentCompactFragment paymentCompactFragment = new PaymentCompactFragment();
            Bundle bundle = new Bundle();
            bundle.putString("token", sessionToken);
            bundle.putString("clientId", paymentClient);
            bundle.putString("authToken", authToken);
            bundle.putString("hmacToken", hmac);
            bundle.putBoolean("useLoader", useLoader);
            bundle.putBoolean("displayAsNested", displayAsNested);
            bundle.putSerializable(PaymentsConstants.DISPLAY_STYLE, displayStyle);
            bundle.putString("hmacVersion", hmacVersion);
            paymentCompactFragment.setArguments(bundle);
            return paymentCompactFragment;
        }
    }

    @Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&J\u001c\u0010\b\u001a\u00020\u00032\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\nH&J\u001c\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u000eH&J \u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u000e2\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013H&J\u0010\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u000eH&J\u0010\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0007H&J\u001a\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u000e2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH&J,\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u001e2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001f\u001a\u00020\u000eH&J\u0010\u0010 \u001a\u00020\u00032\u0006\u0010!\u001a\u00020\"H\u0016J$\u0010#\u001a\u00020\u00032\u0006\u0010!\u001a\u00020\"2\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\nH\u0016J\u0010\u0010%\u001a\u00020\u00032\u0006\u0010&\u001a\u00020\u000bH\u0016J\b\u0010'\u001a\u00020\u0003H&J\b\u0010(\u001a\u00020\u0003H&J\b\u0010)\u001a\u00020\u0003H&J\b\u0010*\u001a\u00020\u0003H&J\u0010\u0010+\u001a\u00020\u00032\u0006\u0010,\u001a\u00020\u000eH&J\b\u0010-\u001a\u00020\u0003H&¨\u0006.À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/PaymentCompactFragment$OnPaymentCheckoutNavigationListener;", "Lcom/disney/wdpro/paymentsui/utils/DpayListener;", "onLaunchCreditFragmentFromCompact", "", PaymentsConstants.EXTRA_SESSION, "Lcom/disney/wdpro/payments/models/Session;", "displayCard", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "onLaunchStoredValueFragment", "images", "", "", "navigateToSaveDvicFragment", "isEditMode", "", "isFromLanding", "onReadyToProcess", "ready", "cards", "", "Lcom/disney/wdpro/paymentsui/model/BasicCardDetails;", "onCanModifyAmount", "onAppliedAmountChange", "card", "onSessionLoaded", "loaded", "error", "", "onCardsProcessed", "processed", "Lcom/disney/wdpro/payments/models/ProcessedCards;", "canRetry", "onUserEvent", "event", "Lcom/disney/wdpro/paymentsui/constants/PaymentsAnalyticsEvent;", "trackAction", "contextMap", "updatePaymentHeader", "title", "onLaunchPaymentDetails", "navigateToPaymentOptionsFragment", "navigateToWalletFragmentAndCleanStack", "navigateToWalletFragment", "isViewCompact", "compact", "launchWalletConsentFlow", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface OnPaymentCheckoutNavigationListener extends DpayListener {

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class DefaultImpls {
            @Deprecated
            public static void onError(@NotNull OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener, @NotNull String str, @NotNull String str2, @Nullable Throwable th) {
                Intrinsics.checkNotNullParameter(str, "title");
                Intrinsics.checkNotNullParameter(str2, "subtitle");
                OnPaymentCheckoutNavigationListener.super.onError(str, str2, th);
            }

            @Deprecated
            public static void onUserEvent(@NotNull OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener, @NotNull PaymentsAnalyticsEvent paymentsAnalyticsEvent) {
                Intrinsics.checkNotNullParameter(paymentsAnalyticsEvent, "event");
                OnPaymentCheckoutNavigationListener.super.onUserEvent(paymentsAnalyticsEvent);
            }

            @Deprecated
            public static void trackAction(@NotNull OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener, @NotNull PaymentsAnalyticsEvent paymentsAnalyticsEvent, @NotNull Map<String, String> map) {
                Intrinsics.checkNotNullParameter(paymentsAnalyticsEvent, "event");
                Intrinsics.checkNotNullParameter(map, "contextMap");
                OnPaymentCheckoutNavigationListener.super.trackAction(paymentsAnalyticsEvent, map);
            }

            @Deprecated
            public static void updatePaymentHeader(@NotNull OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener, @NotNull String str) {
                Intrinsics.checkNotNullParameter(str, "title");
                OnPaymentCheckoutNavigationListener.super.updatePaymentHeader(str);
            }
        }

        static /* synthetic */ void navigateToSaveDvicFragment$default(OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener, boolean z, boolean z2, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: navigateToSaveDvicFragment");
            }
            if ((i & 1) != 0) {
                z = false;
            }
            if ((i & 2) != 0) {
                z2 = false;
            }
            onPaymentCheckoutNavigationListener.navigateToSaveDvicFragment(z, z2);
        }

        static /* synthetic */ void onLaunchCreditFragmentFromCompact$default(OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener, Session session, DisplayCard displayCard, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onLaunchCreditFragmentFromCompact");
            }
            if ((i & 2) != 0) {
                displayCard = null;
            }
            onPaymentCheckoutNavigationListener.onLaunchCreditFragmentFromCompact(session, displayCard);
        }

        void isViewCompact(boolean compact);

        void launchWalletConsentFlow();

        void navigateToPaymentOptionsFragment();

        void navigateToSaveDvicFragment(boolean isEditMode, boolean isFromLanding);

        void navigateToWalletFragment();

        void navigateToWalletFragmentAndCleanStack();

        void onAppliedAmountChange(@NotNull DisplayCard card);

        void onCanModifyAmount(boolean ready);

        void onCardsProcessed(boolean processed, @Nullable ProcessedCards cards, @Nullable Throwable error, boolean canRetry);

        void onLaunchCreditFragmentFromCompact(@NotNull Session session, @Nullable DisplayCard displayCard);

        void onLaunchPaymentDetails();

        void onLaunchStoredValueFragment(@NotNull Map<String, String> images);

        void onReadyToProcess(boolean ready, @Nullable List<BasicCardDetails> cards);

        void onSessionLoaded(boolean loaded, @Nullable Throwable error);

        default void onUserEvent(@NotNull PaymentsAnalyticsEvent event) {
            Intrinsics.checkNotNullParameter(event, "event");
        }

        default void trackAction(@NotNull PaymentsAnalyticsEvent event, @NotNull Map<String, String> contextMap) {
            Intrinsics.checkNotNullParameter(event, "event");
            Intrinsics.checkNotNullParameter(contextMap, "contextMap");
        }

        default void updatePaymentHeader(@NotNull String title) {
            Intrinsics.checkNotNullParameter(title, "title");
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[IssuerNameEnum.values().length];
            try {
                iArr[IssuerNameEnum.SV.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[IssuerNameEnum.GC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[PaymentNavigationState.values().length];
            try {
                iArr2[PaymentNavigationState.Loading.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[PaymentNavigationState.Review.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[PaymentNavigationState.UnReview.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    private final CardLineItem buildCreditCardLineItem(final DisplayCard card, boolean rewardsCardPresent, boolean isSingleCredit) {
        boolean cvvRequired;
        androidx.fragment.app.r rVarRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(rVarRequireActivity, "requireActivity(...)");
        final CardLineItem cardLineItem = new CardLineItem(rVarRequireActivity);
        PaymentViewModel paymentViewModel = this.viewModel;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel = null;
        }
        cardLineItem.setCreditCard(card, paymentViewModel.isUserLoggedIn(), rewardsCardPresent && CardValidator.INSTANCE.getFinancialSettingsHelper().getPayOnFulfillment(), isSingleCredit);
        PaymentViewModel paymentViewModel2 = this.viewModel;
        if (paymentViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel2 = null;
        }
        if (!paymentViewModel2.isUserLoggedIn()) {
            cardLineItem.hideCardHolderName();
        }
        if (card.isCardOnFile()) {
            cvvRequired = CardValidator.INSTANCE.getFinancialSettingsHelper().getStoredCvvRequired();
        } else {
            PaymentViewModel paymentViewModel3 = this.viewModel;
            if (paymentViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                paymentViewModel3 = null;
            }
            cvvRequired = paymentViewModel3.getCvvRequired();
        }
        if (shouldShowCvv(cvvRequired, card)) {
            cardLineItem.showCvvInput();
            cardLineItem.setOnCvvTextChange(new Function1() { // from class: com.disney.wdpro.paymentsui.fragments.v7
                public final Object invoke(Object obj) {
                    return PaymentCompactFragment.buildCreditCardLineItem$lambda$0$0(cardLineItem, card, this, (String) obj);
                }
            });
        }
        PaymentViewModel paymentViewModel4 = this.viewModel;
        if (paymentViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel4 = null;
        }
        PaymentViewModel.validateCreditCard$default(paymentViewModel4, card, false, 2, null);
        cardLineItem.setOnCardClickListener(new Function0() { // from class: com.disney.wdpro.paymentsui.fragments.j7
            public final Object invoke() {
                return PaymentCompactFragment.buildCreditCardLineItem$lambda$0$1(this.a);
            }
        });
        return cardLineItem;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildCreditCardLineItem$lambda$0$0(CardLineItem cardLineItem, DisplayCard displayCard, PaymentCompactFragment paymentCompactFragment, String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        cardLineItem.hideCvvError();
        if (str.length() == 0) {
            cardLineItem.showCvvEmptyError();
        }
        PaymentViewModel paymentViewModel = null;
        if (CardValidator.INSTANCE.validateSecurityCode(str, displayCard.getIssuer())) {
            FragmentUtilsKt.hideSoftKeyboard(paymentCompactFragment);
            displayCard.getDetails().setSecurityCode(str);
            PaymentViewModel paymentViewModel2 = paymentCompactFragment.viewModel;
            if (paymentViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                paymentViewModel2 = null;
            }
            PaymentViewModel.validateCreditCard$default(paymentViewModel2, displayCard, false, 2, null);
        } else {
            PaymentViewModel paymentViewModel3 = paymentCompactFragment.viewModel;
            if (paymentViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                paymentViewModel = paymentViewModel3;
            }
            paymentViewModel.invalidateCreditCard(displayCard);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildCreditCardLineItem$lambda$0$1(PaymentCompactFragment paymentCompactFragment) {
        OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener = paymentCompactFragment.onPaymentCheckoutNavigationListener;
        if (onPaymentCheckoutNavigationListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
            onPaymentCheckoutNavigationListener = null;
        }
        onPaymentCheckoutNavigationListener.trackAction(PaymentsAnalyticsEvent.EditPayment, MapsKt.emptyMap());
        paymentCompactFragment.unReviewOrShowWallet();
        return Unit.INSTANCE;
    }

    private final CardLineItem buildGiftCardLineItem(List<DisplayCard> giftCardList) {
        List<DisplayCard> list = giftCardList;
        boolean z = false;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            for (DisplayCard displayCard : list) {
                if (displayCard.isLocked() || DoubleExtensionsKt.isNotPositive(Double.valueOf(displayCard.getBalance()))) {
                    z = true;
                    break;
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!DoubleExtensionsKt.isNotPositive(Double.valueOf(((DisplayCard) obj).getBalance()))) {
                arrayList.add(obj);
            }
        }
        if (arrayList.size() <= 1) {
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            CardLineItem cardLineItem = new CardLineItem(contextRequireContext);
            cardLineItem.setGiftCard((DisplayCard) CollectionsKt.first(arrayList));
            cardLineItem.setOnCardClickListener(new PaymentCompactFragment$buildGiftCardLineItem$2$1(this));
            if (z) {
                cardLineItem.lockCard();
            }
            return cardLineItem;
        }
        Context contextRequireContext2 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
        CardLineItem cardLineItem2 = new CardLineItem(contextRequireContext2);
        int size = arrayList.size();
        Iterator<T> it = list.iterator();
        double appliedAmount = 0.0d;
        while (it.hasNext()) {
            appliedAmount += ((DisplayCard) it.next()).getAppliedAmount();
        }
        cardLineItem2.populateMultiGiftCard(size, appliedAmount);
        cardLineItem2.setOnCardClickListener(new Function0() { // from class: com.disney.wdpro.paymentsui.fragments.m7
            public final Object invoke() {
                return PaymentCompactFragment.buildGiftCardLineItem$lambda$2$1(this.a);
            }
        });
        if (z) {
            cardLineItem2.lockCard();
        }
        return cardLineItem2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildGiftCardLineItem$lambda$2$1(PaymentCompactFragment paymentCompactFragment) {
        OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener = paymentCompactFragment.onPaymentCheckoutNavigationListener;
        if (onPaymentCheckoutNavigationListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
            onPaymentCheckoutNavigationListener = null;
        }
        onPaymentCheckoutNavigationListener.trackAction(PaymentsAnalyticsEvent.EditPayment, MapsKt.emptyMap());
        paymentCompactFragment.unReviewOrShowWallet();
        return Unit.INSTANCE;
    }

    private final CardLineItem buildRewardsCardLineItem(DisplayCard displayCard) {
        androidx.fragment.app.r rVarRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(rVarRequireActivity, "requireActivity(...)");
        CardLineItem cardLineItem = new CardLineItem(rVarRequireActivity);
        cardLineItem.setRewardsCard(displayCard);
        cardLineItem.setOnCardClickListener(new Function0() { // from class: com.disney.wdpro.paymentsui.fragments.u7
            public final Object invoke() {
                return PaymentCompactFragment.buildRewardsCardLineItem$lambda$0$0(this.a);
            }
        });
        return cardLineItem;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildRewardsCardLineItem$lambda$0$0(PaymentCompactFragment paymentCompactFragment) {
        OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener = paymentCompactFragment.onPaymentCheckoutNavigationListener;
        if (onPaymentCheckoutNavigationListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
            onPaymentCheckoutNavigationListener = null;
        }
        onPaymentCheckoutNavigationListener.trackAction(PaymentsAnalyticsEvent.EditPayment, MapsKt.emptyMap());
        paymentCompactFragment.unReviewOrShowWallet();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: getBinding, reason: from getter */
    private final rm.q get_binding() {
        return this._binding;
    }

    private final void internalUpdatePrice(double price) {
        CardValidator.INSTANCE.setOrderTotal(DoubleExtensionsKt.round(price, 2));
        PaymentViewModel paymentViewModel = this.viewModel;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel = null;
        }
        paymentViewModel.updatePrice(price);
    }

    private final void loadCards() {
        int i = WhenMappings.$EnumSwitchMapping$1[this.currentState.ordinal()];
        if (i == 1 || i == 2) {
            this.currentState = PaymentNavigationState.Review;
            CardValidator.INSTANCE.markOneClickReady();
            showReviewState();
        } else if (i == 3) {
            showPaymentDetails();
        }
        PaymentViewModel paymentViewModel = this.viewModel;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel = null;
        }
        paymentViewModel.isReadyToPay();
    }

    private final void loadClientConfig(Session session) {
        Loader loader;
        this.session = session;
        PaymentViewModel paymentViewModel = null;
        if (session == null) {
            Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_SESSION);
            session = null;
        }
        String swid = session.getUser().getSwid();
        this.isLoggedInUser = !(swid == null || StringsKt.isBlank(swid));
        PaymentViewModel paymentViewModel2 = this.viewModel;
        if (paymentViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            paymentViewModel = paymentViewModel2;
        }
        PaymentViewModel.Companion cardCountLimit = paymentViewModel.getCardCountLimit();
        if (cardCountLimit.getGift() >= 1 || cardCountLimit.getRewards() >= 1) {
            try {
                this.images = CardValidator.INSTANCE.getCardImages("m");
            } catch (NullPointerException e) {
                ((com.disney.wdpro.commons.f) this).crashHelper.recordHandledException(e);
            }
        }
        rm.q qVar = get_binding();
        if (qVar == null || (loader = qVar.loadingCardSpinner) == null) {
            return;
        }
        loader.setVisibility(8);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x008e  */
    /* JADX WARN: Code duplicated, block: B:68:0x010f  */
    private final void lockStoredValueFailures(ProcessedCards processedCards) {
        DisplayCard lineCard;
        LinkedHashMap linkedHashMap;
        BaseCardDetails baseCardDetails;
        boolean z;
        LinearLayout linearLayout;
        LinearLayout linearLayout2;
        rm.q qVar = get_binding();
        int childCount = (qVar == null || (linearLayout2 = qVar.creditCardReviewContainer) == null) ? 0 : linearLayout2.getChildCount();
        boolean z2 = false;
        for (int i = 0; i < childCount; i++) {
            rm.q qVar2 = get_binding();
            OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener = null;
            View childAt = (qVar2 == null || (linearLayout = qVar2.creditCardReviewContainer) == null) ? null : linearLayout.getChildAt(i);
            CardLineItem cardLineItem = childAt instanceof CardLineItem ? (CardLineItem) childAt : null;
            if (processedCards != null && cardLineItem != null && (lineCard = cardLineItem.getLineCard()) != null) {
                Map<String, BaseCardDetails> approved = processedCards.getApproved();
                if (approved != null) {
                    linkedHashMap = new LinkedHashMap();
                    for (Map.Entry<String, BaseCardDetails> entry : approved.entrySet()) {
                        if (Intrinsics.areEqual(entry.getKey(), lineCard.getDetails().getCardToken())) {
                            Boolean boolFailedToUnlock = entry.getValue().failedToUnlock();
                            if ((boolFailedToUnlock != null ? boolFailedToUnlock.booleanValue() : false) && entry.getValue().getType() == CardTypeEnum.GIFT_CARD) {
                                z = true;
                            } else {
                                z = false;
                            }
                        } else {
                            z = false;
                        }
                        if (z) {
                            linkedHashMap.put(entry.getKey(), entry.getValue());
                        }
                    }
                } else {
                    linkedHashMap = null;
                }
                if (linkedHashMap != null && (baseCardDetails = (BaseCardDetails) linkedHashMap.get(lineCard.getDetails().getCardToken())) != null) {
                    cardLineItem.lockCard();
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    Map<String, String> confirmation = baseCardDetails.getConfirmation();
                    if (confirmation != null) {
                        linkedHashMap2.putAll(confirmation);
                    }
                    lineCard.getDetails().setConfirmation(linkedHashMap2);
                    this.canModifyPrice = false;
                    this.wasCreditDeclined = false;
                    OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener2 = this.onPaymentCheckoutNavigationListener;
                    if (onPaymentCheckoutNavigationListener2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                    } else {
                        onPaymentCheckoutNavigationListener = onPaymentCheckoutNavigationListener2;
                    }
                    onPaymentCheckoutNavigationListener.onCanModifyAmount(this.canModifyPrice);
                    z2 = true;
                }
                Map<String, BaseCardDetails> declined = processedCards.getDeclined();
                if (declined != null && declined.containsKey(lineCard.getDetails().getCardToken())) {
                    lineCard.setDeclined(true);
                } else {
                    Map<String, BaseCardDetails> failed = processedCards.getFailed();
                    if (failed != null && failed.containsKey(lineCard.getDetails().getCardToken())) {
                        lineCard.setDeclined(true);
                    }
                }
            }
        }
        if (z2) {
            return;
        }
        showReviewState();
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final PaymentCompactFragment newInstance(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull PaymentDisplayType paymentDisplayType, @NotNull String str5) {
        return INSTANCE.newInstance(str, str2, str3, str4, paymentDisplayType, str5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:24:0x005c  */
    /* JADX WARN: Code duplicated, block: B:26:0x0062  */
    /* JADX WARN: Code duplicated, block: B:28:0x0071  */
    /* JADX WARN: Code duplicated, block: B:30:0x007f  */
    /* JADX WARN: Code duplicated, block: B:32:0x008c  */
    /* JADX WARN: Code duplicated, block: B:36:0x009e  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:45:0x00be  */
    /* JADX WARN: Code duplicated, block: B:49:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:52:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:53:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:60:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:66:0x010c  */
    /* JADX WARN: Code duplicated, block: B:70:0x011e  */
    /* JADX WARN: Code duplicated, block: B:72:0x0124  */
    /* JADX WARN: Code duplicated, block: B:73:0x0129  */
    /* JADX WARN: Code duplicated, block: B:76:0x012e  */
    /* JADX WARN: Code duplicated, block: B:79:0x013e  */
    /* JADX WARN: Code duplicated, block: B:83:0x014b  */
    /* JADX WARN: Code duplicated, block: B:86:0x0153  */
    /* JADX WARN: Code duplicated, block: B:87:0x0157  */
    public static final Unit onCreateView$lambda$1(PaymentCompactFragment paymentCompactFragment, ProcessedCards processedCards) {
        Map<String, BaseCardDetails> failed;
        Error suggestedErrorMessage;
        OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener;
        String message;
        PaymentViewModel paymentViewModel;
        PaymentViewModel paymentViewModel2;
        String paymentErrorCode;
        OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener2;
        PaymentViewModel paymentViewModel3;
        OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener3;
        Map<String, BaseCardDetails> failed2;
        Error suggestedErrorMessage2;
        OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener4;
        String message2;
        PaymentViewModel paymentViewModel4;
        PaymentViewModel paymentViewModel5;
        String paymentErrorCode2;
        OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener5;
        PaymentViewModel paymentViewModel6;
        Map<String, BaseCardDetails> declined;
        if (processedCards != null) {
            Object obj = processedCards.getErrors().get("code");
            boolean zAreEqual = obj != null ? Intrinsics.areEqual(obj, 1) : false;
            OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener6 = null;
            if ((processedCards.getDeclined() == null || (declined = processedCards.getDeclined()) == null || declined.isEmpty()) && (processedCards.getFailed() == null || (failed = processedCards.getFailed()) == null || failed.isEmpty())) {
                OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener7 = paymentCompactFragment.onPaymentCheckoutNavigationListener;
                if (onPaymentCheckoutNavigationListener7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                    onPaymentCheckoutNavigationListener7 = null;
                }
                onPaymentCheckoutNavigationListener7.onCardsProcessed(true, processedCards, null, !zAreEqual);
                Map<String, String> map = paymentCompactFragment.analyticsContextMap;
                PaymentViewModel paymentViewModel7 = paymentCompactFragment.viewModel;
                if (paymentViewModel7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    paymentViewModel7 = null;
                }
                int size = paymentViewModel7.getPayWithCards().size();
                OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener8 = paymentCompactFragment.onPaymentCheckoutNavigationListener;
                if (onPaymentCheckoutNavigationListener8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                } else {
                    onPaymentCheckoutNavigationListener6 = onPaymentCheckoutNavigationListener8;
                }
                PaymentsAnalyticsExtensionsKt.trackAnalyticsPurchase(map, size, onPaymentCheckoutNavigationListener6);
            } else {
                Map<String, BaseCardDetails> declined2 = processedCards.getDeclined();
                String str = PaymentsAnalyticsEventKt.E500;
                if (declined2 != null) {
                    Map<String, BaseCardDetails> declined3 = processedCards.getDeclined();
                    Intrinsics.checkNotNullExpressionValue(declined3, "getDeclined(...)");
                    if (declined3.isEmpty()) {
                        if (processedCards.getFailed() != null) {
                            failed2 = processedCards.getFailed();
                            Intrinsics.checkNotNullExpressionValue(failed2, "getFailed(...)");
                            if (!failed2.isEmpty()) {
                                paymentCompactFragment.lockStoredValueFailures(processedCards);
                                suggestedErrorMessage2 = ErrorExentionsKt.getSuggestedErrorMessage(new DpayDeclineError(null, null, 3, null), processedCards, null);
                                if (suggestedErrorMessage2 == null) {
                                    DpayDeclineError dpayDeclineError = new DpayDeclineError(null, null, 3, null);
                                    Context context = paymentCompactFragment.getContext();
                                    paymentViewModel6 = paymentCompactFragment.viewModel;
                                    if (paymentViewModel6 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                        paymentViewModel6 = null;
                                    }
                                    suggestedErrorMessage2 = ErrorExentionsKt.getDeclinedCardError(dpayDeclineError, context, processedCards, paymentViewModel6.getPayWithCards(), null);
                                }
                                Map<String, String> map2 = paymentCompactFragment.analyticsContextMap;
                                onPaymentCheckoutNavigationListener4 = paymentCompactFragment.onPaymentCheckoutNavigationListener;
                                if (onPaymentCheckoutNavigationListener4 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                                    onPaymentCheckoutNavigationListener4 = null;
                                }
                                if (suggestedErrorMessage2 != null) {
                                    message2 = suggestedErrorMessage2.getMessage();
                                } else {
                                    message2 = null;
                                }
                                paymentViewModel4 = paymentCompactFragment.viewModel;
                                if (paymentViewModel4 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                    paymentViewModel4 = null;
                                }
                                int size2 = paymentViewModel4.getPayWithCards().size();
                                paymentViewModel5 = paymentCompactFragment.viewModel;
                                if (paymentViewModel5 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                    paymentViewModel5 = null;
                                }
                                paymentErrorCode2 = paymentViewModel5.getPaymentErrorCode(zAreEqual, paymentCompactFragment.wasCreditDeclined);
                                if (paymentErrorCode2 != null) {
                                    str = paymentErrorCode2;
                                }
                                PaymentsAnalyticsExtensionsKt.trackAnalyticsUnsuccessfulPayment(map2, onPaymentCheckoutNavigationListener4, message2, size2, str);
                                onPaymentCheckoutNavigationListener5 = paymentCompactFragment.onPaymentCheckoutNavigationListener;
                                if (onPaymentCheckoutNavigationListener5 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                                } else {
                                    onPaymentCheckoutNavigationListener6 = onPaymentCheckoutNavigationListener5;
                                }
                                onPaymentCheckoutNavigationListener6.onCardsProcessed(false, processedCards, suggestedErrorMessage2, !zAreEqual);
                            }
                        }
                        if (!zAreEqual && processedCards.getErrors() != null) {
                            paymentCompactFragment.canModifyPrice = false;
                            onPaymentCheckoutNavigationListener3 = paymentCompactFragment.onPaymentCheckoutNavigationListener;
                            if (onPaymentCheckoutNavigationListener3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                                onPaymentCheckoutNavigationListener3 = null;
                            }
                            onPaymentCheckoutNavigationListener3.onCanModifyAmount(false);
                        }
                        suggestedErrorMessage = ErrorExentionsKt.getSuggestedErrorMessage(new DpayDeclineError(null, null, 3, null), processedCards, null);
                        if (suggestedErrorMessage == null) {
                            DpayDeclineError dpayDeclineError2 = new DpayDeclineError(null, null, 3, null);
                            Context context2 = paymentCompactFragment.getContext();
                            paymentViewModel3 = paymentCompactFragment.viewModel;
                            if (paymentViewModel3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                paymentViewModel3 = null;
                            }
                            suggestedErrorMessage = ErrorExentionsKt.getDeclinedCardError(dpayDeclineError2, context2, processedCards, paymentViewModel3.getPayWithCards(), null);
                        }
                        Map<String, String> map3 = paymentCompactFragment.analyticsContextMap;
                        onPaymentCheckoutNavigationListener = paymentCompactFragment.onPaymentCheckoutNavigationListener;
                        if (onPaymentCheckoutNavigationListener == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                            onPaymentCheckoutNavigationListener = null;
                        }
                        if (suggestedErrorMessage != null) {
                            message = suggestedErrorMessage.getMessage();
                        } else {
                            message = null;
                        }
                        paymentViewModel = paymentCompactFragment.viewModel;
                        if (paymentViewModel == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            paymentViewModel = null;
                        }
                        int size3 = paymentViewModel.getPayWithCards().size();
                        paymentViewModel2 = paymentCompactFragment.viewModel;
                        if (paymentViewModel2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            paymentViewModel2 = null;
                        }
                        paymentErrorCode = paymentViewModel2.getPaymentErrorCode(zAreEqual, paymentCompactFragment.wasCreditDeclined);
                        if (paymentErrorCode != null) {
                            str = paymentErrorCode;
                        }
                        PaymentsAnalyticsExtensionsKt.trackAnalyticsUnsuccessfulPayment(map3, onPaymentCheckoutNavigationListener, message, size3, str);
                        onPaymentCheckoutNavigationListener2 = paymentCompactFragment.onPaymentCheckoutNavigationListener;
                        if (onPaymentCheckoutNavigationListener2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                        } else {
                            onPaymentCheckoutNavigationListener6 = onPaymentCheckoutNavigationListener2;
                        }
                        onPaymentCheckoutNavigationListener6.onCardsProcessed(false, processedCards, suggestedErrorMessage, !zAreEqual);
                    } else {
                        paymentCompactFragment.lockStoredValueFailures(processedCards);
                        suggestedErrorMessage2 = ErrorExentionsKt.getSuggestedErrorMessage(new DpayDeclineError(null, null, 3, null), processedCards, null);
                        if (suggestedErrorMessage2 == null) {
                            DpayDeclineError dpayDeclineError3 = new DpayDeclineError(null, null, 3, null);
                            Context context3 = paymentCompactFragment.getContext();
                            paymentViewModel6 = paymentCompactFragment.viewModel;
                            if (paymentViewModel6 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                paymentViewModel6 = null;
                            }
                            suggestedErrorMessage2 = ErrorExentionsKt.getDeclinedCardError(dpayDeclineError3, context3, processedCards, paymentViewModel6.getPayWithCards(), null);
                        }
                        Map<String, String> map4 = paymentCompactFragment.analyticsContextMap;
                        onPaymentCheckoutNavigationListener4 = paymentCompactFragment.onPaymentCheckoutNavigationListener;
                        if (onPaymentCheckoutNavigationListener4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                            onPaymentCheckoutNavigationListener4 = null;
                        }
                        if (suggestedErrorMessage2 != null) {
                            message2 = suggestedErrorMessage2.getMessage();
                        } else {
                            message2 = null;
                        }
                        paymentViewModel4 = paymentCompactFragment.viewModel;
                        if (paymentViewModel4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            paymentViewModel4 = null;
                        }
                        int size4 = paymentViewModel4.getPayWithCards().size();
                        paymentViewModel5 = paymentCompactFragment.viewModel;
                        if (paymentViewModel5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            paymentViewModel5 = null;
                        }
                        paymentErrorCode2 = paymentViewModel5.getPaymentErrorCode(zAreEqual, paymentCompactFragment.wasCreditDeclined);
                        if (paymentErrorCode2 != null) {
                            str = paymentErrorCode2;
                        }
                        PaymentsAnalyticsExtensionsKt.trackAnalyticsUnsuccessfulPayment(map4, onPaymentCheckoutNavigationListener4, message2, size4, str);
                        onPaymentCheckoutNavigationListener5 = paymentCompactFragment.onPaymentCheckoutNavigationListener;
                        if (onPaymentCheckoutNavigationListener5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                        } else {
                            onPaymentCheckoutNavigationListener6 = onPaymentCheckoutNavigationListener5;
                        }
                        onPaymentCheckoutNavigationListener6.onCardsProcessed(false, processedCards, suggestedErrorMessage2, !zAreEqual);
                    }
                } else {
                    if (processedCards.getFailed() != null) {
                        failed2 = processedCards.getFailed();
                        Intrinsics.checkNotNullExpressionValue(failed2, "getFailed(...)");
                        if (!failed2.isEmpty()) {
                            paymentCompactFragment.lockStoredValueFailures(processedCards);
                            suggestedErrorMessage2 = ErrorExentionsKt.getSuggestedErrorMessage(new DpayDeclineError(null, null, 3, null), processedCards, null);
                            if (suggestedErrorMessage2 == null) {
                                DpayDeclineError dpayDeclineError4 = new DpayDeclineError(null, null, 3, null);
                                Context context4 = paymentCompactFragment.getContext();
                                paymentViewModel6 = paymentCompactFragment.viewModel;
                                if (paymentViewModel6 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                    paymentViewModel6 = null;
                                }
                                suggestedErrorMessage2 = ErrorExentionsKt.getDeclinedCardError(dpayDeclineError4, context4, processedCards, paymentViewModel6.getPayWithCards(), null);
                            }
                            Map<String, String> map5 = paymentCompactFragment.analyticsContextMap;
                            onPaymentCheckoutNavigationListener4 = paymentCompactFragment.onPaymentCheckoutNavigationListener;
                            if (onPaymentCheckoutNavigationListener4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                                onPaymentCheckoutNavigationListener4 = null;
                            }
                            if (suggestedErrorMessage2 != null) {
                                message2 = suggestedErrorMessage2.getMessage();
                            } else {
                                message2 = null;
                            }
                            paymentViewModel4 = paymentCompactFragment.viewModel;
                            if (paymentViewModel4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                paymentViewModel4 = null;
                            }
                            int size5 = paymentViewModel4.getPayWithCards().size();
                            paymentViewModel5 = paymentCompactFragment.viewModel;
                            if (paymentViewModel5 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                paymentViewModel5 = null;
                            }
                            paymentErrorCode2 = paymentViewModel5.getPaymentErrorCode(zAreEqual, paymentCompactFragment.wasCreditDeclined);
                            if (paymentErrorCode2 != null) {
                                str = paymentErrorCode2;
                            }
                            PaymentsAnalyticsExtensionsKt.trackAnalyticsUnsuccessfulPayment(map5, onPaymentCheckoutNavigationListener4, message2, size5, str);
                            onPaymentCheckoutNavigationListener5 = paymentCompactFragment.onPaymentCheckoutNavigationListener;
                            if (onPaymentCheckoutNavigationListener5 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                            } else {
                                onPaymentCheckoutNavigationListener6 = onPaymentCheckoutNavigationListener5;
                            }
                            onPaymentCheckoutNavigationListener6.onCardsProcessed(false, processedCards, suggestedErrorMessage2, !zAreEqual);
                        }
                    }
                    if (!zAreEqual) {
                        paymentCompactFragment.canModifyPrice = false;
                        onPaymentCheckoutNavigationListener3 = paymentCompactFragment.onPaymentCheckoutNavigationListener;
                        if (onPaymentCheckoutNavigationListener3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                            onPaymentCheckoutNavigationListener3 = null;
                        }
                        onPaymentCheckoutNavigationListener3.onCanModifyAmount(false);
                    }
                    suggestedErrorMessage = ErrorExentionsKt.getSuggestedErrorMessage(new DpayDeclineError(null, null, 3, null), processedCards, null);
                    if (suggestedErrorMessage == null) {
                        DpayDeclineError dpayDeclineError5 = new DpayDeclineError(null, null, 3, null);
                        Context context5 = paymentCompactFragment.getContext();
                        paymentViewModel3 = paymentCompactFragment.viewModel;
                        if (paymentViewModel3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            paymentViewModel3 = null;
                        }
                        suggestedErrorMessage = ErrorExentionsKt.getDeclinedCardError(dpayDeclineError5, context5, processedCards, paymentViewModel3.getPayWithCards(), null);
                    }
                    Map<String, String> map6 = paymentCompactFragment.analyticsContextMap;
                    onPaymentCheckoutNavigationListener = paymentCompactFragment.onPaymentCheckoutNavigationListener;
                    if (onPaymentCheckoutNavigationListener == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                        onPaymentCheckoutNavigationListener = null;
                    }
                    if (suggestedErrorMessage != null) {
                        message = suggestedErrorMessage.getMessage();
                    } else {
                        message = null;
                    }
                    paymentViewModel = paymentCompactFragment.viewModel;
                    if (paymentViewModel == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        paymentViewModel = null;
                    }
                    int size6 = paymentViewModel.getPayWithCards().size();
                    paymentViewModel2 = paymentCompactFragment.viewModel;
                    if (paymentViewModel2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        paymentViewModel2 = null;
                    }
                    paymentErrorCode = paymentViewModel2.getPaymentErrorCode(zAreEqual, paymentCompactFragment.wasCreditDeclined);
                    if (paymentErrorCode != null) {
                        str = paymentErrorCode;
                    }
                    PaymentsAnalyticsExtensionsKt.trackAnalyticsUnsuccessfulPayment(map6, onPaymentCheckoutNavigationListener, message, size6, str);
                    onPaymentCheckoutNavigationListener2 = paymentCompactFragment.onPaymentCheckoutNavigationListener;
                    if (onPaymentCheckoutNavigationListener2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                    } else {
                        onPaymentCheckoutNavigationListener6 = onPaymentCheckoutNavigationListener2;
                    }
                    onPaymentCheckoutNavigationListener6.onCardsProcessed(false, processedCards, suggestedErrorMessage, !zAreEqual);
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$2(PaymentCompactFragment paymentCompactFragment, Throwable th) {
        if (th != null) {
            PaymentViewModel paymentViewModel = paymentCompactFragment.viewModel;
            if (paymentViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                paymentViewModel = null;
            }
            paymentViewModel.setRetry(true);
            paymentCompactFragment.canModifyPrice = false;
            OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener = paymentCompactFragment.onPaymentCheckoutNavigationListener;
            if (onPaymentCheckoutNavigationListener == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                onPaymentCheckoutNavigationListener = null;
            }
            onPaymentCheckoutNavigationListener.onCanModifyAmount(false);
            Map<String, String> map = paymentCompactFragment.analyticsContextMap;
            OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener2 = paymentCompactFragment.onPaymentCheckoutNavigationListener;
            if (onPaymentCheckoutNavigationListener2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                onPaymentCheckoutNavigationListener2 = null;
            }
            Error error = new Error();
            Context context = paymentCompactFragment.getContext();
            ProcessedCards processedCards = (ProcessedCards) new androidx.lifecycle.r0().getValue();
            PaymentViewModel paymentViewModel2 = paymentCompactFragment.viewModel;
            if (paymentViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                paymentViewModel2 = null;
            }
            Error declinedCardError = ErrorExentionsKt.getDeclinedCardError(error, context, processedCards, paymentViewModel2.getPayWithCards(), th);
            String message = declinedCardError != null ? declinedCardError.getMessage() : null;
            PaymentViewModel paymentViewModel3 = paymentCompactFragment.viewModel;
            if (paymentViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                paymentViewModel3 = null;
            }
            int size = paymentViewModel3.getPayWithCards().size();
            PaymentViewModel paymentViewModel4 = paymentCompactFragment.viewModel;
            if (paymentViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                paymentViewModel4 = null;
            }
            PaymentsAnalyticsExtensionsKt.trackAnalyticsUnsuccessfulPayment(map, onPaymentCheckoutNavigationListener2, message, size, paymentViewModel4.getErrorCodeFromBackend());
            OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener3 = paymentCompactFragment.onPaymentCheckoutNavigationListener;
            if (onPaymentCheckoutNavigationListener3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                onPaymentCheckoutNavigationListener3 = null;
            }
            Error error2 = new Error();
            Context context2 = paymentCompactFragment.getContext();
            ProcessedCards processedCards2 = (ProcessedCards) new androidx.lifecycle.r0().getValue();
            PaymentViewModel paymentViewModel5 = paymentCompactFragment.viewModel;
            if (paymentViewModel5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                paymentViewModel5 = null;
            }
            onPaymentCheckoutNavigationListener3.onCardsProcessed(false, null, ErrorExentionsKt.getDeclinedCardError(error2, context2, processedCards2, paymentViewModel5.getPayWithCards(), th), true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$3(PaymentCompactFragment paymentCompactFragment, Session session) {
        PaymentViewModel paymentViewModel = paymentCompactFragment.viewModel;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel = null;
        }
        if (!paymentViewModel.getSessionLoaded()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Bundle arguments = paymentCompactFragment.getArguments();
            linkedHashMap.put("SESSION_TOKEN", arguments != null ? arguments.getString("token") : null);
            Bundle arguments2 = paymentCompactFragment.getArguments();
            linkedHashMap.put("CLIENT_ID", arguments2 != null ? arguments2.getString("clientId") : null);
            ((com.disney.wdpro.commons.f) paymentCompactFragment).crashHelper.recordCustomEvent("Failed to Initialize", "getSession failure", linkedHashMap);
            return;
        }
        Intrinsics.checkNotNull(session);
        paymentCompactFragment.loadClientConfig(session);
        paymentCompactFragment.canModifyPrice = true;
        if (CardValidator.INSTANCE.getShouldShowWalletMerge()) {
            paymentCompactFragment.showPaymentDetails();
        }
        OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener = paymentCompactFragment.onPaymentCheckoutNavigationListener;
        if (onPaymentCheckoutNavigationListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
            onPaymentCheckoutNavigationListener = null;
        }
        onPaymentCheckoutNavigationListener.onCanModifyAmount(paymentCompactFragment.canModifyPrice);
        OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener2 = paymentCompactFragment.onPaymentCheckoutNavigationListener;
        if (onPaymentCheckoutNavigationListener2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
            onPaymentCheckoutNavigationListener2 = null;
        }
        onPaymentCheckoutNavigationListener2.onSessionLoaded(true, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$4(PaymentCompactFragment paymentCompactFragment, Double d) {
        PaymentViewModel paymentViewModel = paymentCompactFragment.viewModel;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel = null;
        }
        if (paymentViewModel.getSessionLoaded()) {
            paymentCompactFragment.loadCards();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$5(PaymentCompactFragment paymentCompactFragment, List list) {
        PaymentViewModel paymentViewModel = paymentCompactFragment.viewModel;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel = null;
        }
        if (paymentViewModel.getSessionLoaded()) {
            paymentCompactFragment.loadCards();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$6(PaymentCompactFragment paymentCompactFragment, List list) {
        PaymentViewModel paymentViewModel = paymentCompactFragment.viewModel;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel = null;
        }
        if (paymentViewModel.getSessionLoaded()) {
            paymentCompactFragment.loadCards();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$7(PaymentCompactFragment paymentCompactFragment, Throwable th) {
        Loader loader;
        if (th != null) {
            LogInstrumentation.e("Payment Loading", "Error setting up the payment sheet", th);
            rm.q qVar = paymentCompactFragment.get_binding();
            if (qVar != null && (loader = qVar.loadingCardSpinner) != null) {
                loader.setVisibility(8);
            }
            OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener = paymentCompactFragment.onPaymentCheckoutNavigationListener;
            if (onPaymentCheckoutNavigationListener == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                onPaymentCheckoutNavigationListener = null;
            }
            onPaymentCheckoutNavigationListener.onSessionLoaded(false, th);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Bundle arguments = paymentCompactFragment.getArguments();
            linkedHashMap.put("SESSION_TOKEN", arguments != null ? arguments.getString("token") : null);
            Bundle arguments2 = paymentCompactFragment.getArguments();
            linkedHashMap.put("CLIENT_ID", arguments2 != null ? arguments2.getString("clientId") : null);
            ((com.disney.wdpro.commons.f) paymentCompactFragment).crashHelper.recordCustomEvent("Failed to Initialize", "getSession failure", linkedHashMap);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$8(PaymentCompactFragment paymentCompactFragment, Boolean bool) {
        if (bool != null) {
            OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener = paymentCompactFragment.onPaymentCheckoutNavigationListener;
            PaymentViewModel paymentViewModel = null;
            if (onPaymentCheckoutNavigationListener == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                onPaymentCheckoutNavigationListener = null;
            }
            boolean zBooleanValue = bool.booleanValue();
            PaymentViewModel paymentViewModel2 = paymentCompactFragment.viewModel;
            if (paymentViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                paymentViewModel = paymentViewModel2;
            }
            onPaymentCheckoutNavigationListener.onReadyToProcess(zBooleanValue, paymentViewModel.basicCardDetails());
        }
    }

    private final void openEditCreditCard(DisplayCard card) {
        OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener = null;
        if (!this.isNestedFlow) {
            card.getDetails().setSaveToProfile(card.isCardOnFile() || card.getDetails().isSaveToProfile());
            AddCreditCardActivity.Companion companion = AddCreditCardActivity.INSTANCE;
            androidx.fragment.app.r rVarRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(rVarRequireActivity, "requireActivity(...)");
            startActivityForResult(AddCreditCardActivity.Companion.createEditCardIntent$default(companion, rVarRequireActivity, card, false, 4, null), PaymentsConstants.ACTION_ADD_CREDIT_CARD, (Bundle) null);
            return;
        }
        PaymentViewModel paymentViewModel = this.viewModel;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel = null;
        }
        Session session = (Session) paymentViewModel.getSession().getValue();
        if (session != null) {
            OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener2 = this.onPaymentCheckoutNavigationListener;
            if (onPaymentCheckoutNavigationListener2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
            } else {
                onPaymentCheckoutNavigationListener = onPaymentCheckoutNavigationListener2;
            }
            onPaymentCheckoutNavigationListener.onLaunchCreditFragmentFromCompact(session, card);
        }
    }

    private final void openEditStoredValueCard(DisplayCard card) {
        if (this.isNestedFlow) {
            OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener = this.onPaymentCheckoutNavigationListener;
            Map<String, String> map = null;
            if (onPaymentCheckoutNavigationListener == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                onPaymentCheckoutNavigationListener = null;
            }
            Map<String, String> map2 = this.images;
            if (map2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("images");
            } else {
                map = map2;
            }
            onPaymentCheckoutNavigationListener.onLaunchStoredValueFragment(map);
        }
    }

    public static /* synthetic */ void reloadSession$default(PaymentCompactFragment paymentCompactFragment, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 16) != 0) {
            str5 = "1";
        }
        paymentCompactFragment.reloadSession(str, str2, str3, str4, str5);
    }

    private final void resetCreditCardEntry() {
        PaymentViewModel paymentViewModel = this.viewModel;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel = null;
        }
        paymentViewModel.removeCreditCards();
    }

    private final boolean shouldShowCvv(boolean cvvRequired, DisplayCard card) {
        if (!cvvRequired) {
            return false;
        }
        String securityCode = card.getDetails().getSecurityCode();
        return (securityCode == null || securityCode.length() == 0) && card.getDetails().getType() != CardTypeEnum.DVIC;
    }

    private final void showPaymentDetails() {
        OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener = this.onPaymentCheckoutNavigationListener;
        OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener2 = null;
        if (onPaymentCheckoutNavigationListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
            onPaymentCheckoutNavigationListener = null;
        }
        onPaymentCheckoutNavigationListener.updatePaymentHeader("Payment Details");
        OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener3 = this.onPaymentCheckoutNavigationListener;
        if (onPaymentCheckoutNavigationListener3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
        } else {
            onPaymentCheckoutNavigationListener2 = onPaymentCheckoutNavigationListener3;
        }
        onPaymentCheckoutNavigationListener2.onLaunchPaymentDetails();
    }

    private final void showReviewState() {
        List listSortedWith;
        PaymentViewModel paymentViewModel = this.viewModel;
        OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener = null;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel = null;
        }
        List<DisplayCard> rewardsCards = paymentViewModel.getRewardsCards();
        PaymentViewModel paymentViewModel2 = this.viewModel;
        if (paymentViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel2 = null;
        }
        List<DisplayCard> giftCards = paymentViewModel2.getGiftCards();
        PaymentViewModel paymentViewModel3 = this.viewModel;
        if (paymentViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel3 = null;
        }
        List list = (List) paymentViewModel3.getDisplayCreditCards().getValue();
        List listListOf = CollectionsKt.listOf((list == null || (listSortedWith = CollectionsKt.sortedWith(list, new DisplayCardComparator(false, 1, null))) == null) ? null : (DisplayCard) CollectionsKt.firstOrNull(listSortedWith));
        List<DisplayCard> list2 = rewardsCards;
        List<DisplayCard> list3 = listListOf;
        List listPlus = CollectionsKt.plus(CollectionsKt.plus(list2, giftCards), list3);
        boolean zIsEmpty = giftCards.isEmpty();
        boolean z = zIsEmpty && rewardsCards.isEmpty() && !listListOf.isEmpty();
        rm.q qVar = get_binding();
        if (qVar != null) {
            if (listPlus.isEmpty()) {
                CardValidator.INSTANCE.markNoLongerClean();
                if (this.isLoggedInUser) {
                    PaymentViewModel paymentViewModel4 = this.viewModel;
                    if (paymentViewModel4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        paymentViewModel4 = null;
                    }
                    List list4 = (List) paymentViewModel4.getWalletCards().getValue();
                    if (list4 != null && (!list4.isEmpty())) {
                        OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener2 = this.onPaymentCheckoutNavigationListener;
                        if (onPaymentCheckoutNavigationListener2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                        } else {
                            onPaymentCheckoutNavigationListener = onPaymentCheckoutNavigationListener2;
                        }
                        onPaymentCheckoutNavigationListener.navigateToWalletFragmentAndCleanStack();
                        return;
                    }
                }
                OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener3 = this.onPaymentCheckoutNavigationListener;
                if (onPaymentCheckoutNavigationListener3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                } else {
                    onPaymentCheckoutNavigationListener = onPaymentCheckoutNavigationListener3;
                }
                onPaymentCheckoutNavigationListener.navigateToPaymentOptionsFragment();
                return;
            }
            qVar.creditCardReviewContainer.removeAllViews();
            Iterator<T> it = rewardsCards.iterator();
            while (it.hasNext()) {
                qVar.creditCardReviewContainer.addView(buildRewardsCardLineItem((DisplayCard) it.next()));
            }
            if (!zIsEmpty) {
                qVar.creditCardReviewContainer.addView(buildGiftCardLineItem(giftCards));
            }
            boolean z2 = false;
            for (DisplayCard displayCard : list3) {
                if (displayCard != null) {
                    if (CardHelperKt.isExpired(displayCard)) {
                        z2 = true;
                    }
                    if (!(DoubleExtensionsKt.isNotPositive(Double.valueOf(displayCard.getAppliedAmount())) || zIsEmpty) || CardValidator.INSTANCE.getFinancialSettingsHelper().getGiftCardBackUpRequired()) {
                        qVar.creditCardReviewContainer.addView(buildCreditCardLineItem(displayCard, !list2.isEmpty(), false));
                    } else if (zIsEmpty) {
                        qVar.creditCardReviewContainer.addView(buildCreditCardLineItem(displayCard, !list2.isEmpty(), z));
                    }
                }
            }
            qVar.creditCardReviewSlideRightButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.fragments.k7
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PaymentCompactFragment.showReviewState$lambda$0$2(this.a, view);
                }
            });
            RelativeLayout relativeLayout = qVar.creditCardReviewLayout;
            qVar.paymentSectionTitle.setText(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_payment_section_title"));
            qVar.paymentSectionTitle.setContentDescription(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_edit_pay_method"));
            relativeLayout.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.fragments.l7
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.a.unReview$dpay_ui_release();
                }
            });
            relativeLayout.setVisibility(0);
            OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener4 = this.onPaymentCheckoutNavigationListener;
            if (onPaymentCheckoutNavigationListener4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                onPaymentCheckoutNavigationListener4 = null;
            }
            onPaymentCheckoutNavigationListener4.isViewCompact(true);
            if (z2) {
                OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener5 = this.onPaymentCheckoutNavigationListener;
                if (onPaymentCheckoutNavigationListener5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                } else {
                    onPaymentCheckoutNavigationListener = onPaymentCheckoutNavigationListener5;
                }
                onPaymentCheckoutNavigationListener.trackAction(PaymentsAnalyticsEvent.CheckoutReviewExpired, MapsKt.emptyMap());
                return;
            }
            OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener6 = this.onPaymentCheckoutNavigationListener;
            if (onPaymentCheckoutNavigationListener6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
            } else {
                onPaymentCheckoutNavigationListener = onPaymentCheckoutNavigationListener6;
            }
            onPaymentCheckoutNavigationListener.trackAction(PaymentsAnalyticsEvent.CheckoutReview, MapsKt.emptyMap());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showReviewState$lambda$0$2(PaymentCompactFragment paymentCompactFragment, View view) {
        paymentCompactFragment.unReviewOrShowWallet();
        OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener = paymentCompactFragment.onPaymentCheckoutNavigationListener;
        if (onPaymentCheckoutNavigationListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
            onPaymentCheckoutNavigationListener = null;
        }
        onPaymentCheckoutNavigationListener.trackAction(PaymentsAnalyticsEvent.EditPayment, MapsKt.emptyMap());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void unReviewOrShowWallet() {
        CardValidator.INSTANCE.markNoLongerClean();
        PaymentViewModel paymentViewModel = this.viewModel;
        OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener = null;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel = null;
        }
        if (!paymentViewModel.shouldDisplayWalletFromReviewAndPurchase()) {
            updateView(PaymentNavigationState.UnReview);
            return;
        }
        OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener2 = this.onPaymentCheckoutNavigationListener;
        if (onPaymentCheckoutNavigationListener2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
        } else {
            onPaymentCheckoutNavigationListener = onPaymentCheckoutNavigationListener2;
        }
        onPaymentCheckoutNavigationListener.navigateToWalletFragment();
    }

    @NotNull
    public String getAnalyticsPageName() {
        return "ignore";
    }

    @NotNull
    /* JADX INFO: renamed from: getCurrentState$dpay_ui_release, reason: from getter */
    public final PaymentNavigationState getCurrentState() {
        return this.currentState;
    }

    @NotNull
    public final PaymentViewModelFactory getViewModelFactory() {
        PaymentViewModelFactory paymentViewModelFactory = this.viewModelFactory;
        if (paymentViewModelFactory != null) {
            return paymentViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public final void isReadyToPay() {
        PaymentViewModel paymentViewModel = this.viewModel;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel = null;
        }
        paymentViewModel.isReadyToPay();
    }

    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super/*androidx.fragment.app.Fragment*/.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 626) {
            if (data != null) {
                Serializable serializableExtra = data.getSerializableExtra(PaymentsConstants.EXTRA_PAY_WITH_CARD);
                Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type com.disney.wdpro.paymentsui.model.DisplayCard");
                updateView((DisplayCard) serializableExtra);
                return;
            }
            return;
        }
        if (requestCode == 2319 && data != null) {
            Serializable serializableExtra2 = data.getSerializableExtra(PaymentsConstants.EXTRA_PAY_WITH_CARD);
            Intrinsics.checkNotNull(serializableExtra2, "null cannot be cast to non-null type com.disney.wdpro.paymentsui.model.DisplayCard");
            updateView((DisplayCard) serializableExtra2);
        }
    }

    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        OnPaymentCheckoutNavigationListener parentFragment = getParentFragment();
        if (parentFragment != null) {
            if (parentFragment instanceof OnPaymentCheckoutNavigationListener) {
                this.onPaymentCheckoutNavigationListener = parentFragment;
                return;
            }
            throw new RuntimeException(context + " must implement onPaymentCheckoutNavigationListener");
        }
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        String string;
        String string2;
        String string3;
        String string4;
        String string5;
        super.onCreate(savedInstanceState);
        PaymentViewModel paymentViewModel = (PaymentViewModel) androidx.lifecycle.v1.f(requireActivity(), getViewModelFactory()).a(PaymentViewModel.class);
        this.viewModel = paymentViewModel;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel = null;
        }
        PaymentViewModel paymentViewModel2 = paymentViewModel;
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString("token")) == null) {
            string = "";
        }
        Bundle arguments2 = getArguments();
        if (arguments2 == null || (string2 = arguments2.getString("clientId")) == null) {
            string2 = "";
        }
        Bundle arguments3 = getArguments();
        if (arguments3 == null || (string3 = arguments3.getString("authToken")) == null) {
            string3 = "";
        }
        Bundle arguments4 = getArguments();
        if (arguments4 == null || (string4 = arguments4.getString("hmacToken")) == null) {
            string4 = "";
        }
        Bundle arguments5 = getArguments();
        if (arguments5 == null || (string5 = arguments5.getString("hmacVersion")) == null) {
            string5 = "1";
        }
        paymentViewModel2.loadSession(string, string2, string3, string4, string5);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) throws NoWhenBranchMatchedException {
        Loader loader;
        Loader loader2;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this._binding = rm.q.c(inflater, container, false);
        rm.q qVar = get_binding();
        PaymentViewModel paymentViewModel = null;
        LinearLayout linearLayoutB = qVar != null ? qVar.b() : null;
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.isNestedFlow = arguments.getBoolean("displayAsNested");
            boolean z = arguments.getBoolean("useLoader");
            if (z) {
                rm.q qVar2 = get_binding();
                if (qVar2 != null && (loader2 = qVar2.loadingCardSpinner) != null) {
                    loader2.setVisibility(0);
                }
            } else {
                if (z) {
                    throw new NoWhenBranchMatchedException();
                }
                rm.q qVar3 = get_binding();
                if (qVar3 != null && (loader = qVar3.loadingCardSpinner) != null) {
                    loader.setVisibility(4);
                }
            }
        }
        PaymentViewModel paymentViewModel2 = this.viewModel;
        if (paymentViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel2 = null;
        }
        paymentViewModel2.getProcessedCards().observe(getViewLifecycleOwner(), new EventObserver(new Function1() { // from class: com.disney.wdpro.paymentsui.fragments.i7
            public final Object invoke(Object obj) {
                return PaymentCompactFragment.onCreateView$lambda$1(this.a, (ProcessedCards) obj);
            }
        }));
        PaymentViewModel paymentViewModel3 = this.viewModel;
        if (paymentViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel3 = null;
        }
        paymentViewModel3.getProcessError().observe(getViewLifecycleOwner(), new androidx.lifecycle.s0() { // from class: com.disney.wdpro.paymentsui.fragments.n7
            public final void onChanged(Object obj) {
                PaymentCompactFragment.onCreateView$lambda$2(this.a, (Throwable) obj);
            }
        });
        CardValidator.INSTANCE.setYearLength(4);
        PaymentViewModel paymentViewModel4 = this.viewModel;
        if (paymentViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel4 = null;
        }
        paymentViewModel4.getSession().observe(getViewLifecycleOwner(), new androidx.lifecycle.s0() { // from class: com.disney.wdpro.paymentsui.fragments.o7
            public final void onChanged(Object obj) {
                PaymentCompactFragment.onCreateView$lambda$3(this.a, (Session) obj);
            }
        });
        PaymentViewModel paymentViewModel5 = this.viewModel;
        if (paymentViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel5 = null;
        }
        paymentViewModel5.getOrderTotalRemainingAmount().observe(getViewLifecycleOwner(), new androidx.lifecycle.s0() { // from class: com.disney.wdpro.paymentsui.fragments.p7
            public final void onChanged(Object obj) {
                PaymentCompactFragment.onCreateView$lambda$4(this.a, (Double) obj);
            }
        });
        PaymentViewModel paymentViewModel6 = this.viewModel;
        if (paymentViewModel6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel6 = null;
        }
        paymentViewModel6.getDisplayCreditCards().observe(getViewLifecycleOwner(), new androidx.lifecycle.s0() { // from class: com.disney.wdpro.paymentsui.fragments.q7
            public final void onChanged(Object obj) {
                PaymentCompactFragment.onCreateView$lambda$5(this.a, (List) obj);
            }
        });
        PaymentViewModel paymentViewModel7 = this.viewModel;
        if (paymentViewModel7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel7 = null;
        }
        paymentViewModel7.getDisplayStoredValue().observe(getViewLifecycleOwner(), new androidx.lifecycle.s0() { // from class: com.disney.wdpro.paymentsui.fragments.r7
            public final void onChanged(Object obj) {
                PaymentCompactFragment.onCreateView$lambda$6(this.a, (List) obj);
            }
        });
        PaymentViewModel paymentViewModel8 = this.viewModel;
        if (paymentViewModel8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel8 = null;
        }
        paymentViewModel8.getSessionError().observe(getViewLifecycleOwner(), new androidx.lifecycle.s0() { // from class: com.disney.wdpro.paymentsui.fragments.s7
            public final void onChanged(Object obj) {
                PaymentCompactFragment.onCreateView$lambda$7(this.a, (Throwable) obj);
            }
        });
        PaymentViewModel paymentViewModel9 = this.viewModel;
        if (paymentViewModel9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            paymentViewModel = paymentViewModel9;
        }
        paymentViewModel.getReadyStatus().observe(getViewLifecycleOwner(), new androidx.lifecycle.s0() { // from class: com.disney.wdpro.paymentsui.fragments.t7
            public final void onChanged(Object obj) {
                PaymentCompactFragment.onCreateView$lambda$8(this.a, (Boolean) obj);
            }
        });
        return linearLayoutB;
    }

    public void onDestroyView() {
        super.onDestroyView();
        this._binding = null;
    }

    public void onPause() {
        super.onPause();
        com.disney.wdpro.support.util.u uVar = this.keyboardUtil;
        if (uVar != null) {
            if (uVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("keyboardUtil");
                uVar = null;
            }
            uVar.j();
        }
    }

    public void onResume() {
        super.onResume();
        com.disney.wdpro.support.util.u uVar = this.keyboardUtil;
        if (uVar != null) {
            if (uVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("keyboardUtil");
                uVar = null;
            }
            uVar.f();
        }
    }

    public final void reloadSession(@NotNull String token, @NotNull String paymentClient, @NotNull String authToken, @NotNull String hmac, @NotNull String hmacVersion) {
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(paymentClient, "paymentClient");
        Intrinsics.checkNotNullParameter(authToken, "authToken");
        Intrinsics.checkNotNullParameter(hmac, "hmac");
        Intrinsics.checkNotNullParameter(hmacVersion, "hmacVersion");
        PaymentViewModel paymentViewModel = this.viewModel;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel = null;
        }
        paymentViewModel.loadSession(token, paymentClient, authToken, hmac, hmacVersion);
    }

    public final void replaceCreditCard(@NotNull DisplayCard displayCard) {
        Intrinsics.checkNotNullParameter(displayCard, "displayCard");
        PaymentViewModel paymentViewModel = this.viewModel;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel = null;
        }
        paymentViewModel.removeCreditCards();
        updateView(displayCard);
    }

    public final void setCurrentState$dpay_ui_release(@NotNull PaymentNavigationState paymentNavigationState) {
        Intrinsics.checkNotNullParameter(paymentNavigationState, "<set-?>");
        this.currentState = paymentNavigationState;
    }

    public final void setViewModelFactory(@NotNull PaymentViewModelFactory paymentViewModelFactory) {
        Intrinsics.checkNotNullParameter(paymentViewModelFactory, "<set-?>");
        this.viewModelFactory = paymentViewModelFactory;
    }

    public final void unReview$dpay_ui_release() {
        unReviewOrShowWallet();
    }

    public final void updateAuthzToken(@NotNull String authToken) {
        Intrinsics.checkNotNullParameter(authToken, "authToken");
        PaymentViewModel paymentViewModel = this.viewModel;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel = null;
        }
        paymentViewModel.updateAuthzToken(authToken);
    }

    public final void updatePrice(int price) {
        updatePrice(DoubleExtensionsKt.toDoubleAndShift(price));
    }

    public final void updateView(@NotNull PaymentNavigationState newState) {
        Intrinsics.checkNotNullParameter(newState, "newState");
        this.currentState = newState;
        if (getView() != null) {
            loadCards();
        }
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final PaymentCompactFragment newInstance(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, boolean z, @NotNull PaymentDisplayType paymentDisplayType, @NotNull String str5) {
        return INSTANCE.newInstance(str, str2, str3, str4, z, paymentDisplayType, str5);
    }

    public final void updatePrice(double price) {
        if (this.canModifyPrice) {
            internalUpdatePrice(price);
        }
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final PaymentCompactFragment newInstance(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, boolean z, boolean z2, @NotNull PaymentDisplayType paymentDisplayType, @NotNull String str5) {
        return INSTANCE.newInstance(str, str2, str3, str4, z, z2, paymentDisplayType, str5);
    }

    public final void updateView(@NotNull DisplayCard displayCard) {
        PaymentViewModel paymentViewModel;
        Intrinsics.checkNotNullParameter(displayCard, "displayCard");
        this.currentState = PaymentNavigationState.UnReview;
        IssuerNameEnum issuer = displayCard.getIssuer();
        int i = issuer == null ? -1 : WhenMappings.$EnumSwitchMapping$0[issuer.ordinal()];
        PaymentViewModel paymentViewModel2 = null;
        if (i == 1) {
            PaymentViewModel paymentViewModel3 = this.viewModel;
            if (paymentViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                paymentViewModel2 = paymentViewModel3;
            }
            paymentViewModel2.addStoredValueCard(displayCard);
            return;
        }
        if (i != 2) {
            PaymentViewModel paymentViewModel4 = this.viewModel;
            if (paymentViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                paymentViewModel = null;
            } else {
                paymentViewModel = paymentViewModel4;
            }
            PaymentViewModel.addCreditCard$default(paymentViewModel, displayCard, false, false, 6, null);
            return;
        }
        PaymentViewModel paymentViewModel5 = this.viewModel;
        if (paymentViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            paymentViewModel2 = paymentViewModel5;
        }
        paymentViewModel2.addStoredValueCard(displayCard);
    }
}
