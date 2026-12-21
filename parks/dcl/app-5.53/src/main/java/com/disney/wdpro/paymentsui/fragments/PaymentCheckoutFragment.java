package com.disney.wdpro.paymentsui.fragments;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.disney.wdpro.R;
import com.disney.wdpro.commons.BaseFragment;
import com.disney.wdpro.payments.models.BaseCardDetails;
import com.disney.wdpro.payments.models.CardDetails;
import com.disney.wdpro.payments.models.Phone;
import com.disney.wdpro.payments.models.ProcessedCards;
import com.disney.wdpro.payments.models.Session;
import com.disney.wdpro.payments.models.enums.CardTypeEnum;
import com.disney.wdpro.payments.models.enums.IssuerNameEnum;
import com.disney.wdpro.paymentsui.activities.AddCreditCardActivity;
import com.disney.wdpro.paymentsui.activities.AddStoredValueActivity;
import com.disney.wdpro.paymentsui.activities.DpayOpenWalletActivity;
import com.disney.wdpro.paymentsui.constants.PaymentDisplayType;
import com.disney.wdpro.paymentsui.constants.PaymentsAnalyticsEvent;
import com.disney.wdpro.paymentsui.di.PaymentsComponentProvider;
import com.disney.wdpro.paymentsui.model.BasicCardDetails;
import com.disney.wdpro.paymentsui.model.DisplayCard;
import com.disney.wdpro.paymentsui.model.DpayDeclineError;
import com.disney.wdpro.paymentsui.service.DpayAnalyticsService;
import com.disney.wdpro.paymentsui.utils.CardHelperKt;
import com.disney.wdpro.paymentsui.utils.CardValidator;
import com.disney.wdpro.paymentsui.utils.ContentCopyHelperKt;
import com.disney.wdpro.paymentsui.utils.DisplayCardExtensionsKt;
import com.disney.wdpro.paymentsui.utils.DoubleExtensionsKt;
import com.disney.wdpro.paymentsui.utils.DpayAlertDialog;
import com.disney.wdpro.paymentsui.utils.DpayLayoutExtensionsKt;
import com.disney.wdpro.paymentsui.utils.DpayListener;
import com.disney.wdpro.paymentsui.utils.ErrorExentionsKt;
import com.disney.wdpro.paymentsui.utils.EventObserver;
import com.disney.wdpro.paymentsui.utils.ImageDownloaderUtil;
import com.disney.wdpro.paymentsui.utils.ImageDownloaderUtilKt;
import com.disney.wdpro.paymentsui.utils.PaymentsAnalyticsExtensionsKt;
import com.disney.wdpro.paymentsui.view.CreditCardSummaryView;
import com.disney.wdpro.paymentsui.view.StoredValueSummaryView;
import com.disney.wdpro.paymentsui.view.input.DpayHyperionCheckBox;
import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModel;
import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModelFactory;
import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModelKt;
import com.disney.wdpro.support.util.KeyboardUtil;
import com.newrelic.agent.android.instrumentation.AsyncTaskInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.UninitializedPropertyAccessException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: compiled from: PaymentCheckoutFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000ð\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0006*\u0004\u008c\u0001\u008f\u0001\u0018\u0000 \u0092\u00012\u00020\u0001:\u0004\u0092\u0001\u0093\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003J\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\u0003J\u000f\u0010\r\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u0003J!\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J)\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ!\u0010 \u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u001f\u001a\u00020\u0016H\u0002¢\u0006\u0004\b \u0010!J'\u0010$\u001a\u00020\u00042\u000e\u0010#\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\"2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b$\u0010%J1\u0010'\u001a\u00020\u00042\u000e\u0010#\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\"2\u0006\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010&\u001a\u00020\u0016H\u0002¢\u0006\u0004\b'\u0010(J/\u0010+\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010*\u001a\u00020)2\u000e\u0010#\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\"H\u0002¢\u0006\u0004\b+\u0010,J\u001f\u0010/\u001a\u00020\u00042\u0006\u0010.\u001a\u00020-2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\u0004H\u0002¢\u0006\u0004\b1\u0010\u0003J\u0017\u00103\u001a\u00020\u00042\u0006\u00102\u001a\u00020\u0016H\u0002¢\u0006\u0004\b3\u0010\u001cJ\u0017\u00104\u001a\u00020\u00042\u0006\u00102\u001a\u00020\u0016H\u0002¢\u0006\u0004\b4\u0010\u001cJ\u0017\u00105\u001a\u00020\u00042\u0006\u00102\u001a\u00020\u0016H\u0002¢\u0006\u0004\b5\u0010\u001cJ\u0017\u00108\u001a\u00020\u00042\u0006\u00107\u001a\u000206H\u0002¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u00020\u0004H\u0002¢\u0006\u0004\b:\u0010\u0003J\u000f\u0010;\u001a\u00020\u0004H\u0002¢\u0006\u0004\b;\u0010\u0003J\u000f\u0010<\u001a\u00020\u0004H\u0002¢\u0006\u0004\b<\u0010\u0003J\u000f\u0010=\u001a\u000206H\u0016¢\u0006\u0004\b=\u0010>J\u0019\u0010A\u001a\u00020\u00042\b\u0010@\u001a\u0004\u0018\u00010?H\u0016¢\u0006\u0004\bA\u0010BJ-\u0010G\u001a\u0004\u0018\u00010\u000e2\u0006\u0010D\u001a\u00020C2\b\u0010F\u001a\u0004\u0018\u00010E2\b\u0010@\u001a\u0004\u0018\u00010?H\u0016¢\u0006\u0004\bG\u0010HJ\u0017\u0010K\u001a\u00020\u00042\u0006\u0010J\u001a\u00020IH\u0016¢\u0006\u0004\bK\u0010LJ\u000f\u0010M\u001a\u00020\u0004H\u0016¢\u0006\u0004\bM\u0010\u0003J)\u0010S\u001a\u00020\u00042\u0006\u0010O\u001a\u00020N2\u0006\u0010P\u001a\u00020N2\b\u0010R\u001a\u0004\u0018\u00010QH\u0016¢\u0006\u0004\bS\u0010TJ\u0015\u0010V\u001a\u00020\u00042\u0006\u0010U\u001a\u00020\u0014¢\u0006\u0004\bV\u0010WJ\r\u0010X\u001a\u00020\u0004¢\u0006\u0004\bX\u0010\u0003J!\u0010^\u001a\u00020\u00042\u0006\u0010Z\u001a\u00020Y2\b\b\u0002\u0010[\u001a\u00020\u0016H\u0000¢\u0006\u0004\b\\\u0010]R\u0016\u0010_\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010`R\u0016\u0010a\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010`R\u0016\u0010b\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010`R\u001c\u0010d\u001a\b\u0012\u0004\u0012\u00020c0\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010eR\u0016\u0010g\u001a\u00020f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010hR\"\u0010j\u001a\u000e\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u0002060i8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bj\u0010kR\u0016\u0010m\u001a\u00020l8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bm\u0010nR\u0016\u0010.\u001a\u00020-8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b.\u0010oR\u0016\u0010q\u001a\u00020p8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bq\u0010rR\u001e\u0010u\u001a\n\u0012\u0004\u0012\u00020t\u0018\u00010s8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bu\u0010vR\u0016\u0010x\u001a\u00020w8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bx\u0010yR#\u0010{\u001a\u00020z8\u0006@\u0006X\u0087.¢\u0006\u0013\n\u0004\b{\u0010|\u001a\u0004\b}\u0010~\"\u0005\b\u007f\u0010\u0080\u0001R\u001a\u0010\u0082\u0001\u001a\u00030\u0081\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0082\u0001\u0010\u0083\u0001R\u0018\u0010\u0084\u0001\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0084\u0001\u0010`R\u0018\u0010\u0085\u0001\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0085\u0001\u0010`R\u0018\u0010\u0086\u0001\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0086\u0001\u0010`R\u0018\u0010\u0087\u0001\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0087\u0001\u0010`R%\u0010\u0089\u0001\u001a\u000f\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u0002060\u0088\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0089\u0001\u0010kR\u001b\u0010\u008a\u0001\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008a\u0001\u0010\u008b\u0001R\u0018\u0010\u008d\u0001\u001a\u00030\u008c\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u008e\u0001R\u0018\u0010\u0090\u0001\u001a\u00030\u008f\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0090\u0001\u0010\u0091\u0001¨\u0006\u0094\u0001"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/PaymentCheckoutFragment;", "Lcom/disney/wdpro/commons/BaseFragment;", "<init>", "()V", "", "canUseNavLink", "updateCreditCardIcons", "maxLimitAnalytics", "", "price", "internalUpdatePrice", "(D)V", "removeFocusFromPayments", "validateStoredValueCards", "Landroid/view/View;", "view", "Lcom/disney/wdpro/payments/models/ProcessedCards;", "processedCards", "lockStoredValueDeclines", "(Landroid/view/View;Lcom/disney/wdpro/payments/models/ProcessedCards;)V", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "card", "", "loadDvic", "loadInstantCardData", "(Lcom/disney/wdpro/paymentsui/model/DisplayCard;Landroid/view/View;Z)V", "isChecked", "saveDvicToProfile", "(Z)V", "populateCmsContentSaveToProfile", "(Landroid/view/View;)V", "reloadCards", "toggleDvicSelection", "(Landroid/view/View;Z)V", "", "cards", "loadCreditCardData", "(Ljava/util/List;Landroid/view/View;)V", "shouldRerunPrice", "loadStoredValueData", "(Ljava/util/List;Landroid/view/View;Z)V", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel$CardCount;", "cardCount", "toggleAddingMoreSV", "(Landroid/view/View;Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel$CardCount;Ljava/util/List;)V", "Lcom/disney/wdpro/payments/models/Session;", "session", "loadClientConfig", "(Lcom/disney/wdpro/payments/models/Session;Landroid/view/View;)V", "adjustRemainingBalanceHeader", "shouldEnable", "toggleCreditCardSection", "toggleStoredValueSection", "enableCheckoutPageOnError", "", "token", "resetStoredValueCardEntry", "(Ljava/lang/String;)V", "openWallet", "openAddCreditCard", "openAddStoredValueCard", "getAnalyticsPageName", "()Ljava/lang/String;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "onResume", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "displayCard", "updateView", "(Lcom/disney/wdpro/paymentsui/model/DisplayCard;)V", "hideKeyboard", "Lcom/disney/wdpro/payments/models/enums/CardTypeEnum;", "cardType", "lock", "openPreSelectedStoredValueCard$dpay_ui_release", "(Lcom/disney/wdpro/payments/models/enums/CardTypeEnum;Z)V", "openPreSelectedStoredValueCard", "shouldLoadDvic", "Z", "dvicRadioSelected", "prevReadyState", "Lcom/disney/wdpro/paymentsui/model/BasicCardDetails;", "previousCards", "Ljava/util/List;", "Lcom/disney/wdpro/paymentsui/constants/PaymentDisplayType;", "displayStyle", "Lcom/disney/wdpro/paymentsui/constants/PaymentDisplayType;", "", "images", "Ljava/util/Map;", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel;", "viewModel", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel;", "Lcom/disney/wdpro/payments/models/Session;", "Lcom/disney/wdpro/paymentsui/fragments/PaymentCheckoutFragment$OnPaymentCheckoutNavigationListener;", "onPaymentCheckoutNavigationListener", "Lcom/disney/wdpro/paymentsui/fragments/PaymentCheckoutFragment$OnPaymentCheckoutNavigationListener;", "Ljava/lang/Class;", "Lcom/disney/wdpro/paymentsui/service/DpayAnalyticsService;", "analyticsService", "Ljava/lang/Class;", "Lcom/disney/wdpro/support/util/KeyboardUtil;", "keyboardUtil", "Lcom/disney/wdpro/support/util/KeyboardUtil;", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "viewModelFactory", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "getViewModelFactory", "()Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "setViewModelFactory", "(Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;)V", "Lcom/disney/wdpro/paymentsui/utils/DpayAlertDialog;", "deleteWarning", "Lcom/disney/wdpro/paymentsui/utils/DpayAlertDialog;", "canModifyPrice", "wasPriceUpdated", "wasCreditDeclined", "isNestedFlow", "", "analyticsContextMap", "lastStagedCard", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "com/disney/wdpro/paymentsui/fragments/PaymentCheckoutFragment$creditSummaryViewListener$1", "creditSummaryViewListener", "Lcom/disney/wdpro/paymentsui/fragments/PaymentCheckoutFragment$creditSummaryViewListener$1;", "com/disney/wdpro/paymentsui/fragments/PaymentCheckoutFragment$storedValueSummaryViewListener$1", "storedValueSummaryViewListener", "Lcom/disney/wdpro/paymentsui/fragments/PaymentCheckoutFragment$storedValueSummaryViewListener$1;", "Companion", "OnPaymentCheckoutNavigationListener", "dpay-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
@Instrumented
public final class PaymentCheckoutFragment extends BaseFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private Class<DpayAnalyticsService> analyticsService;
    private boolean canModifyPrice;
    private DpayAlertDialog deleteWarning;
    private boolean dvicRadioSelected;
    private Map<String, String> images;
    private boolean isNestedFlow;
    private KeyboardUtil keyboardUtil;
    private DisplayCard lastStagedCard;
    private OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener;
    private Session session;
    private PaymentViewModel viewModel;

    @Inject
    public PaymentViewModelFactory viewModelFactory;
    private boolean wasCreditDeclined;
    private boolean wasPriceUpdated;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private boolean shouldLoadDvic = true;
    private boolean prevReadyState = true;
    private List<BasicCardDetails> previousCards = CollectionsKt.emptyList();
    private PaymentDisplayType displayStyle = PaymentDisplayType.HYPERION;
    private Map<String, String> analyticsContextMap = new LinkedHashMap();
    private final PaymentCheckoutFragment$creditSummaryViewListener$1 creditSummaryViewListener = new CreditCardSummaryView.SummaryViewListener() { // from class: com.disney.wdpro.paymentsui.fragments.PaymentCheckoutFragment$creditSummaryViewListener$1
        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
        @Override // com.disney.wdpro.paymentsui.view.CreditCardSummaryView.SummaryViewListener
        public void onCvvEntered(DisplayCard card) throws UninitializedPropertyAccessException {
            Intrinsics.checkNotNullParameter(card, "card");
            PaymentViewModel paymentViewModel = this.this$0.viewModel;
            if (paymentViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                paymentViewModel = null;
            }
            paymentViewModel.validateCreditCard(card);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
        @Override // com.disney.wdpro.paymentsui.view.CreditCardSummaryView.SummaryViewListener
        public void onCvvValidated() throws UninitializedPropertyAccessException, IOException {
            this.this$0.hideKeyboard();
            this.this$0.adjustRemainingBalanceHeader();
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
        @Override // com.disney.wdpro.paymentsui.view.CreditCardSummaryView.SummaryViewListener
        public void onPhoneUpdated(DisplayCard card) throws UninitializedPropertyAccessException {
            Intrinsics.checkNotNullParameter(card, "card");
            PaymentViewModel paymentViewModel = this.this$0.viewModel;
            if (paymentViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                paymentViewModel = null;
            }
            paymentViewModel.validateCreditCard(card);
        }
    };
    private final PaymentCheckoutFragment$storedValueSummaryViewListener$1 storedValueSummaryViewListener = new StoredValueSummaryView.StoredValueViewListener() { // from class: com.disney.wdpro.paymentsui.fragments.PaymentCheckoutFragment$storedValueSummaryViewListener$1
        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
        @Override // com.disney.wdpro.paymentsui.view.StoredValueSummaryView.StoredValueViewListener
        public void onAppliedAmountValidated(DisplayCard card) throws UninitializedPropertyAccessException {
            Intrinsics.checkNotNullParameter(card, "card");
            PaymentCheckoutFragment.OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener = this.this$0.onPaymentCheckoutNavigationListener;
            if (onPaymentCheckoutNavigationListener == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                onPaymentCheckoutNavigationListener = null;
            }
            onPaymentCheckoutNavigationListener.onAppliedAmountChange(card);
            this.this$0.wasPriceUpdated = true;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
        @Override // com.disney.wdpro.paymentsui.view.StoredValueSummaryView.StoredValueViewListener
        public void onAppliedAmountEntered(DisplayCard card) throws UninitializedPropertyAccessException, IOException {
            Intrinsics.checkNotNullParameter(card, "card");
            PaymentViewModel paymentViewModel = this.this$0.viewModel;
            if (paymentViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                paymentViewModel = null;
            }
            paymentViewModel.validateStoredValueCard(card);
            this.this$0.adjustRemainingBalanceHeader();
        }
    };

    /* JADX INFO: compiled from: PaymentCheckoutFragment.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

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
        }
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    public View _$_findCachedViewById(int i) {
        View viewFindViewById;
        Map<Integer, View> map = this._$_findViewCache;
        View view = map.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null || (viewFindViewById = view2.findViewById(i)) == null) {
            return null;
        }
        map.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public final PaymentViewModelFactory getViewModelFactory() throws UninitializedPropertyAccessException {
        PaymentViewModelFactory paymentViewModelFactory = this.viewModelFactory;
        if (paymentViewModelFactory != null) {
            return paymentViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public String getAnalyticsPageName() {
        return "ignore";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public void onCreate(Bundle savedInstanceState) throws UninitializedPropertyAccessException {
        PaymentViewModel paymentViewModel;
        super.onCreate(savedInstanceState);
        ComponentCallbacks2 application = requireActivity().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.paymentsui.di.PaymentsComponentProvider");
        ((PaymentsComponentProvider) application).getPaymentsComponent().inject(this);
        this.viewModel = (PaymentViewModel) ViewModelProviders.of(requireActivity(), getViewModelFactory()).get(PaymentViewModel.class);
        Bundle arguments = getArguments();
        if (arguments != null) {
            PaymentViewModel paymentViewModel2 = this.viewModel;
            if (paymentViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                paymentViewModel2 = null;
            }
            paymentViewModel2.setDisplayExpiredCard(true);
            PaymentViewModel paymentViewModel3 = this.viewModel;
            if (paymentViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                paymentViewModel = null;
            } else {
                paymentViewModel = paymentViewModel3;
            }
            String string = arguments.getString("token");
            String str = string == null ? "" : string;
            Intrinsics.checkNotNullExpressionValue(str, "args.getString(SESSION_TOKEN) ?: \"\"");
            String string2 = arguments.getString("clientId");
            String str2 = string2 == null ? "" : string2;
            Intrinsics.checkNotNullExpressionValue(str2, "args.getString(CLIENT_ID) ?: \"\"");
            String string3 = arguments.getString("authToken");
            String str3 = string3 == null ? "" : string3;
            Intrinsics.checkNotNullExpressionValue(str3, "args.getString(AUTH_TOKEN) ?: \"\"");
            String string4 = arguments.getString("hmacToken");
            String str4 = string4 == null ? "" : string4;
            Intrinsics.checkNotNullExpressionValue(str4, "args.getString(HMAC_TOKEN) ?: \"\"");
            String string5 = arguments.getString("hmacVersion");
            if (string5 == null) {
                string5 = "1";
            }
            String str5 = string5;
            Intrinsics.checkNotNullExpressionValue(str5, "args.getString(HMAC_VERSION) ?: \"1\"");
            paymentViewModel.loadSession(str, str2, str3, str4, str5);
            Serializable serializable = arguments.getSerializable("clientInterface");
            Class<DpayAnalyticsService> cls = serializable instanceof Class ? (Class) serializable : null;
            if (cls != null) {
                this.analyticsService = cls;
            }
        }
        this.keyboardUtil = new KeyboardUtil(requireActivity(), new KeyboardUtil.OnKeyboardVisibilityChangedListener() { // from class: com.disney.wdpro.paymentsui.fragments.PaymentCheckoutFragment$$ExternalSyntheticLambda15
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            public final void onKeyboardVisibilityChanged(boolean z) throws UninitializedPropertyAccessException {
                PaymentCheckoutFragment.onCreate$lambda$2(this.f$0, z);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public static final void onCreate$lambda$2(PaymentCheckoutFragment this$0, boolean z) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (z) {
            return;
        }
        this$0.removeFocusFromPayments();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Bundle arguments = getArguments();
        PaymentViewModel paymentViewModel = null;
        Serializable serializable = arguments != null ? arguments.getSerializable("displayStlye") : null;
        Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type com.disney.wdpro.paymentsui.constants.PaymentDisplayType");
        this.displayStyle = (PaymentDisplayType) serializable;
        final View viewInflate = inflater.inflate(R.layout.fragment_payment, container, false);
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            this.isNestedFlow = arguments2.getBoolean("displayAsNested");
            boolean z = arguments2.getBoolean("useLoader");
            if (z) {
                viewInflate.findViewById(R.id.loadingCardSpinner).setVisibility(0);
            } else if (!z) {
                viewInflate.findViewById(R.id.loadingCardSpinner).setVisibility(4);
            }
        }
        PaymentViewModel paymentViewModel2 = this.viewModel;
        if (paymentViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel2 = null;
        }
        paymentViewModel2.getProcessedCards().observe(getViewLifecycleOwner(), new EventObserver(new Function1<ProcessedCards, Unit>() { // from class: com.disney.wdpro.paymentsui.fragments.PaymentCheckoutFragment.onCreateView.3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ProcessedCards processedCards) throws UninitializedPropertyAccessException {
                invoke2(processedCards);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            /* JADX WARN: Code duplicated, block: B:24:0x0065  */
            /* JADX WARN: Code duplicated, block: B:26:0x006b  */
            /* JADX WARN: Code duplicated, block: B:61:0x010b  */
            /* JADX WARN: Code duplicated, block: B:65:0x011d  */
            /* JADX WARN: Code duplicated, block: B:67:0x012c  */
            /* JADX WARN: Code duplicated, block: B:71:0x0142  */
            /* JADX WARN: Code duplicated, block: B:73:0x0148  */
            /* JADX WARN: Code duplicated, block: B:74:0x014d  */
            /* JADX WARN: Code duplicated, block: B:77:0x0154  */
            /* JADX WARN: Code duplicated, block: B:80:0x0166  */
            /* JADX WARN: Code duplicated, block: B:84:0x0175  */
            /* JADX WARN: Code duplicated, block: B:87:0x017f  */
            /* JADX WARN: Code duplicated, block: B:88:0x0183  */
            /* JADX WARN: Code restructure failed: missing block: B:27:0x0078, code lost:
            
                if (r4.isEmpty() == false) goto L28;
             */
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void invoke2(ProcessedCards processedCards) throws UninitializedPropertyAccessException {
                Map<String, BaseCardDetails> failed;
                Error suggestedErrorMessage;
                OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener;
                String message;
                PaymentViewModel paymentViewModel3;
                PaymentViewModel paymentViewModel4;
                OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener2;
                PaymentViewModel paymentViewModel5;
                OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener3;
                Map<String, BaseCardDetails> declined;
                if (processedCards != null) {
                    PaymentCheckoutFragment paymentCheckoutFragment = PaymentCheckoutFragment.this;
                    View view = viewInflate;
                    Object obj = processedCards.getErrors().get("code");
                    boolean zAreEqual = obj != null ? Intrinsics.areEqual(obj, Double.valueOf(1.0d)) : false;
                    paymentCheckoutFragment.enableCheckoutPageOnError(true);
                    OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener4 = null;
                    if ((processedCards.getDeclined() == null || (declined = processedCards.getDeclined()) == null || declined.isEmpty()) && (processedCards.getFailed() == null || (failed = processedCards.getFailed()) == null || failed.isEmpty())) {
                        ((Button) view.findViewById(R.id.useDiffCreditCardButton)).setVisibility(8);
                        OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener5 = paymentCheckoutFragment.onPaymentCheckoutNavigationListener;
                        if (onPaymentCheckoutNavigationListener5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                            onPaymentCheckoutNavigationListener5 = null;
                        }
                        onPaymentCheckoutNavigationListener5.onCardsProcessed(true, processedCards, null, !zAreEqual);
                        Map map = paymentCheckoutFragment.analyticsContextMap;
                        PaymentViewModel paymentViewModel6 = paymentCheckoutFragment.viewModel;
                        if (paymentViewModel6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            paymentViewModel6 = null;
                        }
                        int size = paymentViewModel6.getPayWithCards().size();
                        OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener6 = paymentCheckoutFragment.onPaymentCheckoutNavigationListener;
                        if (onPaymentCheckoutNavigationListener6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                        } else {
                            onPaymentCheckoutNavigationListener4 = onPaymentCheckoutNavigationListener6;
                        }
                        PaymentsAnalyticsExtensionsKt.trackAnalyticsPurchase((Map<String, String>) map, size, onPaymentCheckoutNavigationListener4);
                        return;
                    }
                    if (processedCards.getDeclined() == null) {
                        if (processedCards.getFailed() != null) {
                            Map<String, BaseCardDetails> failed2 = processedCards.getFailed();
                            Intrinsics.checkNotNullExpressionValue(failed2, "pCards.failed");
                        }
                        if (!zAreEqual) {
                            paymentCheckoutFragment.canModifyPrice = false;
                            onPaymentCheckoutNavigationListener3 = paymentCheckoutFragment.onPaymentCheckoutNavigationListener;
                            if (onPaymentCheckoutNavigationListener3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                                onPaymentCheckoutNavigationListener3 = null;
                            }
                            onPaymentCheckoutNavigationListener3.onCanModifyAmount(false);
                        }
                        suggestedErrorMessage = ErrorExentionsKt.getSuggestedErrorMessage(new DpayDeclineError(null, null, 3, null), processedCards, null);
                        if (suggestedErrorMessage == null) {
                            DpayDeclineError dpayDeclineError = new DpayDeclineError(null, null, 3, null);
                            Context context = paymentCheckoutFragment.getContext();
                            paymentViewModel5 = paymentCheckoutFragment.viewModel;
                            if (paymentViewModel5 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                paymentViewModel5 = null;
                            }
                            suggestedErrorMessage = ErrorExentionsKt.getDeclinedCardError(dpayDeclineError, context, processedCards, paymentViewModel5.getPayWithCards(), null);
                        }
                        Map map2 = paymentCheckoutFragment.analyticsContextMap;
                        onPaymentCheckoutNavigationListener = paymentCheckoutFragment.onPaymentCheckoutNavigationListener;
                        if (onPaymentCheckoutNavigationListener == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                            onPaymentCheckoutNavigationListener = null;
                        }
                        if (suggestedErrorMessage != null) {
                            message = suggestedErrorMessage.getMessage();
                        } else {
                            message = null;
                        }
                        paymentViewModel3 = paymentCheckoutFragment.viewModel;
                        if (paymentViewModel3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            paymentViewModel3 = null;
                        }
                        int size2 = paymentViewModel3.getPayWithCards().size();
                        paymentViewModel4 = paymentCheckoutFragment.viewModel;
                        if (paymentViewModel4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            paymentViewModel4 = null;
                        }
                        String paymentErrorCode = paymentViewModel4.getPaymentErrorCode(zAreEqual, paymentCheckoutFragment.wasCreditDeclined);
                        PaymentsAnalyticsExtensionsKt.trackAnalyticsUnsuccessfulPayment((Map<String, String>) map2, onPaymentCheckoutNavigationListener, message, size2, paymentErrorCode != null ? paymentErrorCode : "500");
                        onPaymentCheckoutNavigationListener2 = paymentCheckoutFragment.onPaymentCheckoutNavigationListener;
                        if (onPaymentCheckoutNavigationListener2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                        } else {
                            onPaymentCheckoutNavigationListener4 = onPaymentCheckoutNavigationListener2;
                        }
                        onPaymentCheckoutNavigationListener4.onCardsProcessed(false, processedCards, suggestedErrorMessage, !zAreEqual);
                        return;
                    }
                    Map<String, BaseCardDetails> declined2 = processedCards.getDeclined();
                    Intrinsics.checkNotNullExpressionValue(declined2, "pCards.declined");
                    if (declined2.isEmpty()) {
                        if (processedCards.getFailed() != null) {
                            Map<String, BaseCardDetails> failed3 = processedCards.getFailed();
                            Intrinsics.checkNotNullExpressionValue(failed3, "pCards.failed");
                        }
                        if (!zAreEqual && processedCards.getErrors() != null) {
                            paymentCheckoutFragment.canModifyPrice = false;
                            onPaymentCheckoutNavigationListener3 = paymentCheckoutFragment.onPaymentCheckoutNavigationListener;
                            if (onPaymentCheckoutNavigationListener3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                                onPaymentCheckoutNavigationListener3 = null;
                            }
                            onPaymentCheckoutNavigationListener3.onCanModifyAmount(false);
                        }
                        suggestedErrorMessage = ErrorExentionsKt.getSuggestedErrorMessage(new DpayDeclineError(null, null, 3, null), processedCards, null);
                        if (suggestedErrorMessage == null) {
                            DpayDeclineError dpayDeclineError2 = new DpayDeclineError(null, null, 3, null);
                            Context context2 = paymentCheckoutFragment.getContext();
                            paymentViewModel5 = paymentCheckoutFragment.viewModel;
                            if (paymentViewModel5 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                paymentViewModel5 = null;
                            }
                            suggestedErrorMessage = ErrorExentionsKt.getDeclinedCardError(dpayDeclineError2, context2, processedCards, paymentViewModel5.getPayWithCards(), null);
                        }
                        Map map3 = paymentCheckoutFragment.analyticsContextMap;
                        onPaymentCheckoutNavigationListener = paymentCheckoutFragment.onPaymentCheckoutNavigationListener;
                        if (onPaymentCheckoutNavigationListener == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                            onPaymentCheckoutNavigationListener = null;
                        }
                        if (suggestedErrorMessage != null) {
                            message = suggestedErrorMessage.getMessage();
                        } else {
                            message = null;
                        }
                        paymentViewModel3 = paymentCheckoutFragment.viewModel;
                        if (paymentViewModel3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            paymentViewModel3 = null;
                        }
                        int size3 = paymentViewModel3.getPayWithCards().size();
                        paymentViewModel4 = paymentCheckoutFragment.viewModel;
                        if (paymentViewModel4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            paymentViewModel4 = null;
                        }
                        String paymentErrorCode2 = paymentViewModel4.getPaymentErrorCode(zAreEqual, paymentCheckoutFragment.wasCreditDeclined);
                        PaymentsAnalyticsExtensionsKt.trackAnalyticsUnsuccessfulPayment((Map<String, String>) map3, onPaymentCheckoutNavigationListener, message, size3, paymentErrorCode2 != null ? paymentErrorCode2 : "500");
                        onPaymentCheckoutNavigationListener2 = paymentCheckoutFragment.onPaymentCheckoutNavigationListener;
                        if (onPaymentCheckoutNavigationListener2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                        } else {
                            onPaymentCheckoutNavigationListener4 = onPaymentCheckoutNavigationListener2;
                        }
                        onPaymentCheckoutNavigationListener4.onCardsProcessed(false, processedCards, suggestedErrorMessage, !zAreEqual);
                        return;
                    }
                    Intrinsics.checkNotNullExpressionValue(view, "view");
                    paymentCheckoutFragment.lockStoredValueDeclines(view, processedCards);
                    Error suggestedErrorMessage2 = ErrorExentionsKt.getSuggestedErrorMessage(new DpayDeclineError(null, null, 3, null), processedCards, null);
                    if (suggestedErrorMessage2 == null) {
                        DpayDeclineError dpayDeclineError3 = new DpayDeclineError(null, null, 3, null);
                        Context context3 = paymentCheckoutFragment.getContext();
                        PaymentViewModel paymentViewModel7 = paymentCheckoutFragment.viewModel;
                        if (paymentViewModel7 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            paymentViewModel7 = null;
                        }
                        suggestedErrorMessage2 = ErrorExentionsKt.getDeclinedCardError(dpayDeclineError3, context3, processedCards, paymentViewModel7.getPayWithCards(), null);
                    }
                    Map map4 = paymentCheckoutFragment.analyticsContextMap;
                    OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener7 = paymentCheckoutFragment.onPaymentCheckoutNavigationListener;
                    if (onPaymentCheckoutNavigationListener7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                        onPaymentCheckoutNavigationListener7 = null;
                    }
                    String message2 = suggestedErrorMessage2 != null ? suggestedErrorMessage2.getMessage() : null;
                    PaymentViewModel paymentViewModel8 = paymentCheckoutFragment.viewModel;
                    if (paymentViewModel8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        paymentViewModel8 = null;
                    }
                    int size4 = paymentViewModel8.getPayWithCards().size();
                    PaymentViewModel paymentViewModel9 = paymentCheckoutFragment.viewModel;
                    if (paymentViewModel9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        paymentViewModel9 = null;
                    }
                    String paymentErrorCode3 = paymentViewModel9.getPaymentErrorCode(zAreEqual, paymentCheckoutFragment.wasCreditDeclined);
                    PaymentsAnalyticsExtensionsKt.trackAnalyticsUnsuccessfulPayment((Map<String, String>) map4, onPaymentCheckoutNavigationListener7, message2, size4, paymentErrorCode3 != null ? paymentErrorCode3 : "500");
                    OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener8 = paymentCheckoutFragment.onPaymentCheckoutNavigationListener;
                    if (onPaymentCheckoutNavigationListener8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                    } else {
                        onPaymentCheckoutNavigationListener4 = onPaymentCheckoutNavigationListener8;
                    }
                    onPaymentCheckoutNavigationListener4.onCardsProcessed(false, processedCards, suggestedErrorMessage2, !zAreEqual);
                }
            }
        }));
        PaymentViewModel paymentViewModel3 = this.viewModel;
        if (paymentViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel3 = null;
        }
        paymentViewModel3.getProcessError().observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.wdpro.paymentsui.fragments.PaymentCheckoutFragment$$ExternalSyntheticLambda0
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            public final void onChanged(Object obj) throws UninitializedPropertyAccessException {
                PaymentCheckoutFragment.onCreateView$lambda$8(this.f$0, (Throwable) obj);
            }
        });
        CardValidator.INSTANCE.setYearLength(4);
        PaymentViewModel paymentViewModel4 = this.viewModel;
        if (paymentViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel4 = null;
        }
        paymentViewModel4.getSession().observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.wdpro.paymentsui.fragments.PaymentCheckoutFragment$$ExternalSyntheticLambda2
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            public final void onChanged(Object obj) throws UninitializedPropertyAccessException {
                PaymentCheckoutFragment.onCreateView$lambda$9(this.f$0, viewInflate, (Session) obj);
            }
        });
        PaymentViewModel paymentViewModel5 = this.viewModel;
        if (paymentViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel5 = null;
        }
        MutableLiveData<Double> mutableLiveDataRemainingAmountToPay = paymentViewModel5.remainingAmountToPay();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        final Function1<Double, Unit> function1 = new Function1<Double, Unit>() { // from class: com.disney.wdpro.paymentsui.fragments.PaymentCheckoutFragment.onCreateView.6
            {
                super(1);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Double d) throws UninitializedPropertyAccessException, IOException {
                invoke2(d);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Double d) throws UninitializedPropertyAccessException, IOException {
                PaymentViewModel paymentViewModel6 = PaymentCheckoutFragment.this.viewModel;
                PaymentViewModel paymentViewModel7 = null;
                if (paymentViewModel6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    paymentViewModel6 = null;
                }
                if (paymentViewModel6.getSessionLoaded()) {
                    PaymentViewModel paymentViewModel8 = PaymentCheckoutFragment.this.viewModel;
                    if (paymentViewModel8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    } else {
                        paymentViewModel7 = paymentViewModel8;
                    }
                    if (paymentViewModel7.getReadyStatus().getValue() != null) {
                        PaymentCheckoutFragment.this.wasPriceUpdated = true;
                        PaymentCheckoutFragment.this.adjustRemainingBalanceHeader();
                    }
                }
            }
        };
        mutableLiveDataRemainingAmountToPay.observe(viewLifecycleOwner, new Observer() { // from class: com.disney.wdpro.paymentsui.fragments.PaymentCheckoutFragment$$ExternalSyntheticLambda3
            public final void onChanged(Object obj) {
                PaymentCheckoutFragment.onCreateView$lambda$10(function1, obj);
            }
        });
        PaymentViewModel paymentViewModel6 = this.viewModel;
        if (paymentViewModel6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel6 = null;
        }
        LiveData<List<DisplayCard>> displayCreditCards = paymentViewModel6.getDisplayCreditCards();
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        final Function1<List<? extends DisplayCard>, Unit> function2 = new Function1<List<? extends DisplayCard>, Unit>() { // from class: com.disney.wdpro.paymentsui.fragments.PaymentCheckoutFragment.onCreateView.7
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<? extends DisplayCard> list) throws UninitializedPropertyAccessException {
                invoke2((List<DisplayCard>) list);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<DisplayCard> list) throws UninitializedPropertyAccessException {
                PaymentViewModel paymentViewModel7 = PaymentCheckoutFragment.this.viewModel;
                if (paymentViewModel7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    paymentViewModel7 = null;
                }
                if (paymentViewModel7.getSessionLoaded()) {
                    PaymentCheckoutFragment paymentCheckoutFragment = PaymentCheckoutFragment.this;
                    View view = viewInflate;
                    Intrinsics.checkNotNullExpressionValue(view, "view");
                    paymentCheckoutFragment.loadCreditCardData(list, view);
                }
            }
        };
        displayCreditCards.observe(viewLifecycleOwner2, new Observer() { // from class: com.disney.wdpro.paymentsui.fragments.PaymentCheckoutFragment$$ExternalSyntheticLambda4
            public final void onChanged(Object obj) {
                PaymentCheckoutFragment.onCreateView$lambda$11(function2, obj);
            }
        });
        PaymentViewModel paymentViewModel7 = this.viewModel;
        if (paymentViewModel7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel7 = null;
        }
        MutableLiveData<List<DisplayCard>> displayStoredValue = paymentViewModel7.getDisplayStoredValue();
        LifecycleOwner viewLifecycleOwner3 = getViewLifecycleOwner();
        final Function1<List<? extends DisplayCard>, Unit> function3 = new Function1<List<? extends DisplayCard>, Unit>() { // from class: com.disney.wdpro.paymentsui.fragments.PaymentCheckoutFragment.onCreateView.8
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<? extends DisplayCard> list) throws UninitializedPropertyAccessException, IOException {
                invoke2((List<DisplayCard>) list);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<DisplayCard> list) throws UninitializedPropertyAccessException, IOException {
                PaymentViewModel paymentViewModel8 = PaymentCheckoutFragment.this.viewModel;
                if (paymentViewModel8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    paymentViewModel8 = null;
                }
                if (paymentViewModel8.getSessionLoaded()) {
                    PaymentCheckoutFragment paymentCheckoutFragment = PaymentCheckoutFragment.this;
                    View view = viewInflate;
                    Intrinsics.checkNotNullExpressionValue(view, "view");
                    PaymentCheckoutFragment.loadStoredValueData$default(paymentCheckoutFragment, list, view, false, 4, null);
                }
            }
        };
        displayStoredValue.observe(viewLifecycleOwner3, new Observer() { // from class: com.disney.wdpro.paymentsui.fragments.PaymentCheckoutFragment$$ExternalSyntheticLambda5
            public final void onChanged(Object obj) {
                PaymentCheckoutFragment.onCreateView$lambda$12(function3, obj);
            }
        });
        PaymentViewModel paymentViewModel8 = this.viewModel;
        if (paymentViewModel8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel8 = null;
        }
        LiveData<DisplayCard> dvicCard = paymentViewModel8.getDvicCard();
        LifecycleOwner viewLifecycleOwner4 = getViewLifecycleOwner();
        final Function1<DisplayCard, Unit> function4 = new Function1<DisplayCard, Unit>() { // from class: com.disney.wdpro.paymentsui.fragments.PaymentCheckoutFragment.onCreateView.9
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DisplayCard displayCard) throws UninitializedPropertyAccessException {
                invoke2(displayCard);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(DisplayCard displayCard) throws UninitializedPropertyAccessException {
                if (displayCard != null) {
                    PaymentCheckoutFragment paymentCheckoutFragment = PaymentCheckoutFragment.this;
                    View view = viewInflate;
                    PaymentViewModel paymentViewModel9 = paymentCheckoutFragment.viewModel;
                    if (paymentViewModel9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        paymentViewModel9 = null;
                    }
                    if (paymentViewModel9.getSessionLoaded() && CardValidator.INSTANCE.getFinancialSettingsHelper().getDvicEnabled()) {
                        Intrinsics.checkNotNullExpressionValue(view, "view");
                        PaymentCheckoutFragment.loadInstantCardData$default(paymentCheckoutFragment, displayCard, view, false, 4, null);
                    }
                }
            }
        };
        dvicCard.observe(viewLifecycleOwner4, new Observer() { // from class: com.disney.wdpro.paymentsui.fragments.PaymentCheckoutFragment$$ExternalSyntheticLambda6
            public final void onChanged(Object obj) {
                PaymentCheckoutFragment.onCreateView$lambda$13(function4, obj);
            }
        });
        PaymentViewModel paymentViewModel9 = this.viewModel;
        if (paymentViewModel9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel9 = null;
        }
        MutableLiveData<Throwable> sessionError = paymentViewModel9.getSessionError();
        LifecycleOwner viewLifecycleOwner5 = getViewLifecycleOwner();
        final Function1<Throwable, Unit> function5 = new Function1<Throwable, Unit>() { // from class: com.disney.wdpro.paymentsui.fragments.PaymentCheckoutFragment.onCreateView.10
            {
                super(1);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) throws UninitializedPropertyAccessException {
                invoke2(th);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th) throws UninitializedPropertyAccessException {
                if (th != null) {
                    PaymentCheckoutFragment paymentCheckoutFragment = PaymentCheckoutFragment.this;
                    LogInstrumentation.e("Payment Loading", "Error setting up the payment sheet", th);
                    paymentCheckoutFragment._$_findCachedViewById(R.id.loadingCardSpinner).setVisibility(8);
                    OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener = paymentCheckoutFragment.onPaymentCheckoutNavigationListener;
                    if (onPaymentCheckoutNavigationListener == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                        onPaymentCheckoutNavigationListener = null;
                    }
                    onPaymentCheckoutNavigationListener.onSessionLoaded(false, th);
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    Bundle arguments3 = paymentCheckoutFragment.getArguments();
                    linkedHashMap.put("SESSION_TOKEN", arguments3 != null ? arguments3.getString("token") : null);
                    Bundle arguments4 = paymentCheckoutFragment.getArguments();
                    linkedHashMap.put("CLIENT_ID", arguments4 != null ? arguments4.getString("clientId") : null);
                    ((BaseFragment) paymentCheckoutFragment).crashHelper.recordCustomEvent("Failed to Initialize", "getSession failure", linkedHashMap);
                }
            }
        };
        sessionError.observe(viewLifecycleOwner5, new Observer() { // from class: com.disney.wdpro.paymentsui.fragments.PaymentCheckoutFragment$$ExternalSyntheticLambda7
            public final void onChanged(Object obj) {
                PaymentCheckoutFragment.onCreateView$lambda$14(function5, obj);
            }
        });
        PaymentViewModel paymentViewModel10 = this.viewModel;
        if (paymentViewModel10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            paymentViewModel = paymentViewModel10;
        }
        MutableLiveData<Boolean> readyStatus = paymentViewModel.getReadyStatus();
        LifecycleOwner viewLifecycleOwner6 = getViewLifecycleOwner();
        final Function1<Boolean, Unit> function6 = new Function1<Boolean, Unit>() { // from class: com.disney.wdpro.paymentsui.fragments.PaymentCheckoutFragment.onCreateView.11
            {
                super(1);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) throws UninitializedPropertyAccessException {
                invoke2(bool);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean bool) throws UninitializedPropertyAccessException {
                if (bool != null) {
                    PaymentCheckoutFragment paymentCheckoutFragment = PaymentCheckoutFragment.this;
                    PaymentViewModel paymentViewModel11 = paymentCheckoutFragment.viewModel;
                    OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener = null;
                    if (paymentViewModel11 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        paymentViewModel11 = null;
                    }
                    List<BasicCardDetails> listBasicCardDetails = paymentViewModel11.basicCardDetails();
                    if (!Intrinsics.areEqual(bool, Boolean.valueOf(paymentCheckoutFragment.prevReadyState)) || !Intrinsics.areEqual(listBasicCardDetails, paymentCheckoutFragment.previousCards) || paymentCheckoutFragment.wasPriceUpdated) {
                        paymentCheckoutFragment.wasPriceUpdated = false;
                        OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener2 = paymentCheckoutFragment.onPaymentCheckoutNavigationListener;
                        if (onPaymentCheckoutNavigationListener2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                        } else {
                            onPaymentCheckoutNavigationListener = onPaymentCheckoutNavigationListener2;
                        }
                        onPaymentCheckoutNavigationListener.onReadyToProcess(bool.booleanValue(), listBasicCardDetails);
                    }
                    paymentCheckoutFragment.prevReadyState = bool.booleanValue();
                    paymentCheckoutFragment.previousCards = listBasicCardDetails;
                }
            }
        };
        readyStatus.observe(viewLifecycleOwner6, new Observer() { // from class: com.disney.wdpro.paymentsui.fragments.PaymentCheckoutFragment$$ExternalSyntheticLambda8
            public final void onChanged(Object obj) {
                PaymentCheckoutFragment.onCreateView$lambda$15(function6, obj);
            }
        });
        ((Button) viewInflate.findViewById(R.id.addCreditCardButton)).setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.fragments.PaymentCheckoutFragment$$ExternalSyntheticLambda9
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws UninitializedPropertyAccessException {
                PaymentCheckoutFragment.onCreateView$lambda$16(this.f$0, viewInflate, view);
            }
        });
        ((Button) viewInflate.findViewById(R.id.useDiffCreditCardButton)).setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.fragments.PaymentCheckoutFragment$$ExternalSyntheticLambda10
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws UninitializedPropertyAccessException {
                PaymentCheckoutFragment.onCreateView$lambda$17(this.f$0, view);
            }
        });
        ((Button) viewInflate.findViewById(R.id.addStoredValueCardButton)).setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.fragments.PaymentCheckoutFragment$$ExternalSyntheticLambda1
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws UninitializedPropertyAccessException {
                PaymentCheckoutFragment.onCreateView$lambda$18(this.f$0, view);
            }
        });
        FragmentActivity activity = getActivity();
        if (activity != null) {
            this.deleteWarning = new DpayAlertDialog(activity);
        }
        return viewInflate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public static final void onCreateView$lambda$8(PaymentCheckoutFragment this$0, Throwable th) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (th != null) {
            PaymentViewModel paymentViewModel = this$0.viewModel;
            if (paymentViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                paymentViewModel = null;
            }
            paymentViewModel.setRetry(true);
            this$0.enableCheckoutPageOnError(false);
            this$0.canModifyPrice = false;
            OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener = this$0.onPaymentCheckoutNavigationListener;
            if (onPaymentCheckoutNavigationListener == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                onPaymentCheckoutNavigationListener = null;
            }
            onPaymentCheckoutNavigationListener.onCanModifyAmount(false);
            Map<String, String> map = this$0.analyticsContextMap;
            OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener2 = this$0.onPaymentCheckoutNavigationListener;
            if (onPaymentCheckoutNavigationListener2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                onPaymentCheckoutNavigationListener2 = null;
            }
            Error error = new Error();
            Context context = this$0.getContext();
            ProcessedCards processedCards = (ProcessedCards) new MutableLiveData().getValue();
            PaymentViewModel paymentViewModel2 = this$0.viewModel;
            if (paymentViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                paymentViewModel2 = null;
            }
            Error declinedCardError = ErrorExentionsKt.getDeclinedCardError(error, context, processedCards, paymentViewModel2.getPayWithCards(), th);
            String message = declinedCardError != null ? declinedCardError.getMessage() : null;
            PaymentViewModel paymentViewModel3 = this$0.viewModel;
            if (paymentViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                paymentViewModel3 = null;
            }
            int size = paymentViewModel3.getPayWithCards().size();
            PaymentViewModel paymentViewModel4 = this$0.viewModel;
            if (paymentViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                paymentViewModel4 = null;
            }
            PaymentsAnalyticsExtensionsKt.trackAnalyticsUnsuccessfulPayment(map, onPaymentCheckoutNavigationListener2, message, size, paymentViewModel4.getErrorCodeFromBackend());
            OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener3 = this$0.onPaymentCheckoutNavigationListener;
            if (onPaymentCheckoutNavigationListener3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                onPaymentCheckoutNavigationListener3 = null;
            }
            Error error2 = new Error();
            Context context2 = this$0.getContext();
            ProcessedCards processedCards2 = (ProcessedCards) new MutableLiveData().getValue();
            PaymentViewModel paymentViewModel5 = this$0.viewModel;
            if (paymentViewModel5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                paymentViewModel5 = null;
            }
            onPaymentCheckoutNavigationListener3.onCardsProcessed(false, null, ErrorExentionsKt.getDeclinedCardError(error2, context2, processedCards2, paymentViewModel5.getPayWithCards(), th), true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public static final void onCreateView$lambda$9(PaymentCheckoutFragment this$0, View view, Session session) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        PaymentViewModel paymentViewModel = this$0.viewModel;
        OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener = null;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel = null;
        }
        if (paymentViewModel.getSessionLoaded()) {
            Intrinsics.checkNotNullExpressionValue(session, "session");
            Intrinsics.checkNotNullExpressionValue(view, "view");
            this$0.loadClientConfig(session, view);
            this$0.updateCreditCardIcons();
            this$0.canModifyPrice = true;
            OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener2 = this$0.onPaymentCheckoutNavigationListener;
            if (onPaymentCheckoutNavigationListener2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                onPaymentCheckoutNavigationListener2 = null;
            }
            onPaymentCheckoutNavigationListener2.onSessionLoaded(true, null);
            OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener3 = this$0.onPaymentCheckoutNavigationListener;
            if (onPaymentCheckoutNavigationListener3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
            } else {
                onPaymentCheckoutNavigationListener = onPaymentCheckoutNavigationListener3;
            }
            onPaymentCheckoutNavigationListener.onCanModifyAmount(this$0.canModifyPrice);
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Bundle arguments = this$0.getArguments();
        linkedHashMap.put("SESSION_TOKEN", arguments != null ? arguments.getString("token") : null);
        Bundle arguments2 = this$0.getArguments();
        linkedHashMap.put("CLIENT_ID", arguments2 != null ? arguments2.getString("clientId") : null);
        ((BaseFragment) this$0).crashHelper.recordCustomEvent("Failed to Initialize", "getSession failure", linkedHashMap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$10(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$11(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$12(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$13(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$14(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$15(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public static final void onCreateView$lambda$16(PaymentCheckoutFragment this$0, View view, View view2) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener = this$0.onPaymentCheckoutNavigationListener;
        PaymentViewModel paymentViewModel = null;
        if (onPaymentCheckoutNavigationListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
            onPaymentCheckoutNavigationListener = null;
        }
        onPaymentCheckoutNavigationListener.onUserEvent(PaymentsAnalyticsEvent.AddCardManually);
        this$0.dvicRadioSelected = false;
        Intrinsics.checkNotNullExpressionValue(view, "view");
        this$0.toggleDvicSelection(view, true);
        PaymentViewModel paymentViewModel2 = this$0.viewModel;
        if (paymentViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            paymentViewModel = paymentViewModel2;
        }
        List list = (List) paymentViewModel.getWalletCards().getValue();
        if ((list != null ? list.size() : 0) > 0) {
            this$0.openWallet();
        } else {
            this$0.openAddCreditCard();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public static final void onCreateView$lambda$17(PaymentCheckoutFragment this$0, View view) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener = this$0.onPaymentCheckoutNavigationListener;
        PaymentViewModel paymentViewModel = null;
        if (onPaymentCheckoutNavigationListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
            onPaymentCheckoutNavigationListener = null;
        }
        onPaymentCheckoutNavigationListener.onUserEvent(PaymentsAnalyticsEvent.UseDifferentCard);
        this$0.dvicRadioSelected = false;
        PaymentViewModel paymentViewModel2 = this$0.viewModel;
        if (paymentViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel2 = null;
        }
        this$0.lastStagedCard = (DisplayCard) CollectionsKt.firstOrNull((List) paymentViewModel2.getCreditCards());
        PaymentViewModel paymentViewModel3 = this$0.viewModel;
        if (paymentViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel3 = null;
        }
        List list = (List) paymentViewModel3.getWalletCards().getValue();
        if ((list != null ? list.size() : 0) <= 0) {
            PaymentViewModel paymentViewModel4 = this$0.viewModel;
            if (paymentViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                paymentViewModel = paymentViewModel4;
            }
            List list2 = (List) paymentViewModel.getDisplayCreditCards().getValue();
            if ((list2 != null ? list2.size() : 0) <= 0) {
                this$0.openAddCreditCard();
                return;
            }
        }
        this$0.openWallet();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public static final void onCreateView$lambda$18(PaymentCheckoutFragment this$0, View view) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener = this$0.onPaymentCheckoutNavigationListener;
        PaymentViewModel paymentViewModel = null;
        if (onPaymentCheckoutNavigationListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
            onPaymentCheckoutNavigationListener = null;
        }
        onPaymentCheckoutNavigationListener.onUserEvent(PaymentsAnalyticsEvent.AddDisneyCard);
        PaymentViewModel paymentViewModel2 = this$0.viewModel;
        if (paymentViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel2 = null;
        }
        if (!PaymentViewModelKt.canAddMoreGiftCards(paymentViewModel2)) {
            this$0.openPreSelectedStoredValueCard$dpay_ui_release(CardTypeEnum.REWARDS_CARD, true);
            return;
        }
        PaymentViewModel paymentViewModel3 = this$0.viewModel;
        if (paymentViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            paymentViewModel = paymentViewModel3;
        }
        if (!PaymentViewModelKt.canAddMoreRewardsCards(paymentViewModel)) {
            this$0.openPreSelectedStoredValueCard$dpay_ui_release(CardTypeEnum.GIFT_CARD, true);
        } else {
            this$0.openAddStoredValueCard();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    private final void canUseNavLink() throws UninitializedPropertyAccessException {
        Unit unit;
        PaymentViewModel paymentViewModel = this.viewModel;
        OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener = null;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel = null;
        }
        if (paymentViewModel.getSession().getValue() != null) {
            PaymentViewModel paymentViewModel2 = this.viewModel;
            if (paymentViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                paymentViewModel2 = null;
            }
            List list = (List) paymentViewModel2.getDisplayStoredValue().getValue();
            if (list != null) {
                PaymentViewModel paymentViewModel3 = this.viewModel;
                if (paymentViewModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    paymentViewModel3 = null;
                }
                PaymentViewModel paymentViewModel4 = this.viewModel;
                if (paymentViewModel4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    paymentViewModel4 = null;
                }
                if (DisplayCardExtensionsKt.hasNotExceededMaxNumberOfGifCards(paymentViewModel3, list, paymentViewModel4.getCardCountLimit())) {
                    OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener2 = this.onPaymentCheckoutNavigationListener;
                    if (onPaymentCheckoutNavigationListener2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                        onPaymentCheckoutNavigationListener2 = null;
                    }
                    onPaymentCheckoutNavigationListener2.canUseNavLink(true, CardTypeEnum.GIFT_CARD);
                } else {
                    PaymentViewModel paymentViewModel5 = this.viewModel;
                    if (paymentViewModel5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        paymentViewModel5 = null;
                    }
                    PaymentViewModel paymentViewModel6 = this.viewModel;
                    if (paymentViewModel6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        paymentViewModel6 = null;
                    }
                    if (DisplayCardExtensionsKt.hasNotExceededMaxNumberOfRewardsCards(paymentViewModel5, list, paymentViewModel6.getCardCountLimit())) {
                        OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener3 = this.onPaymentCheckoutNavigationListener;
                        if (onPaymentCheckoutNavigationListener3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                            onPaymentCheckoutNavigationListener3 = null;
                        }
                        onPaymentCheckoutNavigationListener3.canUseNavLink(true, CardTypeEnum.REWARDS_CARD);
                    } else {
                        OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener4 = this.onPaymentCheckoutNavigationListener;
                        if (onPaymentCheckoutNavigationListener4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                            onPaymentCheckoutNavigationListener4 = null;
                        }
                        onPaymentCheckoutNavigationListener4.canUseNavLink(false, null);
                    }
                }
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                CardValidator cardValidator = CardValidator.INSTANCE;
                if (cardValidator.getCardCountLimits().getGift() > 0) {
                    OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener5 = this.onPaymentCheckoutNavigationListener;
                    if (onPaymentCheckoutNavigationListener5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                    } else {
                        onPaymentCheckoutNavigationListener = onPaymentCheckoutNavigationListener5;
                    }
                    onPaymentCheckoutNavigationListener.canUseNavLink(true, CardTypeEnum.GIFT_CARD);
                    return;
                }
                if (cardValidator.getCardCountLimits().getRewards() > 0) {
                    OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener6 = this.onPaymentCheckoutNavigationListener;
                    if (onPaymentCheckoutNavigationListener6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                    } else {
                        onPaymentCheckoutNavigationListener = onPaymentCheckoutNavigationListener6;
                    }
                    onPaymentCheckoutNavigationListener.canUseNavLink(true, CardTypeEnum.REWARDS_CARD);
                    return;
                }
                OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener7 = this.onPaymentCheckoutNavigationListener;
                if (onPaymentCheckoutNavigationListener7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                    onPaymentCheckoutNavigationListener7 = null;
                }
                onPaymentCheckoutNavigationListener7.canUseNavLink(false, null);
            }
        }
    }

    public void onAttach(Context context) {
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

    private final void updateCreditCardIcons() {
        ImageView imageView;
        CardValidator cardValidator = CardValidator.INSTANCE;
        if (cardValidator.getClientSettingsHelper().isIssuerRestricted()) {
            LinearLayout linearLayout = (LinearLayout) _$_findCachedViewById(R.id.issuerIconLayout);
            List<String> acceptedIssuers = cardValidator.getClientSettingsHelper().getAcceptedIssuers();
            int childCount = linearLayout.getChildCount();
            if (childCount < 0) {
                return;
            }
            int i = 0;
            while (true) {
                if (i < acceptedIssuers.size()) {
                    View childAt = linearLayout.getChildAt(i);
                    imageView = childAt instanceof ImageView ? (ImageView) childAt : null;
                    if (imageView != null) {
                        ImageDownloaderUtilKt.getIcon(imageView, CardValidator.INSTANCE.getCardImages("m").get(acceptedIssuers.get(i)));
                    }
                } else {
                    View childAt2 = linearLayout.getChildAt(i);
                    ImageView imageView2 = childAt2 instanceof ImageView ? (ImageView) childAt2 : null;
                    if (imageView2 != null) {
                        ImageDownloaderUtilKt.getIcon(imageView2, CardValidator.INSTANCE.getCardImages("m").get(acceptedIssuers.get(0)));
                    }
                    View childAt3 = linearLayout.getChildAt(i);
                    imageView = childAt3 instanceof ImageView ? (ImageView) childAt3 : null;
                    if (imageView != null) {
                        imageView.setVisibility(4);
                    }
                }
                if (i == childCount) {
                    return;
                } else {
                    i++;
                }
            }
        } else {
            ImageView disVisaCardIconView = (ImageView) _$_findCachedViewById(R.id.disVisaCardIconView);
            Intrinsics.checkNotNullExpressionValue(disVisaCardIconView, "disVisaCardIconView");
            ImageDownloaderUtilKt.getIcon(disVisaCardIconView, cardValidator.getCardImages("m").get("dvis"));
            ImageView visaCardIconView = (ImageView) _$_findCachedViewById(R.id.visaCardIconView);
            Intrinsics.checkNotNullExpressionValue(visaCardIconView, "visaCardIconView");
            ImageDownloaderUtilKt.getIcon(visaCardIconView, cardValidator.getCardImages("m").get("vis"));
            ImageView amxCardIconView = (ImageView) _$_findCachedViewById(R.id.amxCardIconView);
            Intrinsics.checkNotNullExpressionValue(amxCardIconView, "amxCardIconView");
            ImageDownloaderUtilKt.getIcon(amxCardIconView, cardValidator.getCardImages("m").get("amx"));
            ImageView masCardIconView = (ImageView) _$_findCachedViewById(R.id.masCardIconView);
            Intrinsics.checkNotNullExpressionValue(masCardIconView, "masCardIconView");
            ImageDownloaderUtilKt.getIcon(masCardIconView, cardValidator.getCardImages("m").get("mas"));
            ImageView discoverCardIconView = (ImageView) _$_findCachedViewById(R.id.discoverCardIconView);
            Intrinsics.checkNotNullExpressionValue(discoverCardIconView, "discoverCardIconView");
            ImageDownloaderUtilKt.getIcon(discoverCardIconView, cardValidator.getCardImages("m").get("dnn"));
            ImageView dinersCardIconView = (ImageView) _$_findCachedViewById(R.id.dinersCardIconView);
            Intrinsics.checkNotNullExpressionValue(dinersCardIconView, "dinersCardIconView");
            ImageDownloaderUtilKt.getIcon(dinersCardIconView, cardValidator.getCardImages("m").get("din"));
            ImageView jpCtyBnkCardIconView = (ImageView) _$_findCachedViewById(R.id.jpCtyBnkCardIconView);
            Intrinsics.checkNotNullExpressionValue(jpCtyBnkCardIconView, "jpCtyBnkCardIconView");
            ImageDownloaderUtilKt.getIcon(jpCtyBnkCardIconView, cardValidator.getCardImages("m").get("jcb"));
            ImageView chnaUnPyCardIconView = (ImageView) _$_findCachedViewById(R.id.chnaUnPyCardIconView);
            Intrinsics.checkNotNullExpressionValue(chnaUnPyCardIconView, "chnaUnPyCardIconView");
            ImageDownloaderUtilKt.getIcon(chnaUnPyCardIconView, cardValidator.getCardImages("m").get("cup"));
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public void onResume() throws UninitializedPropertyAccessException {
        View it;
        super.onResume();
        KeyboardUtil keyboardUtil = this.keyboardUtil;
        PaymentViewModel paymentViewModel = null;
        if (keyboardUtil == null) {
            Intrinsics.throwUninitializedPropertyAccessException("keyboardUtil");
            keyboardUtil = null;
        }
        keyboardUtil.register();
        PaymentViewModel paymentViewModel2 = this.viewModel;
        if (paymentViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel2 = null;
        }
        paymentViewModel2.resumeListener();
        canUseNavLink();
        maxLimitAnalytics();
        PaymentViewModel paymentViewModel3 = this.viewModel;
        if (paymentViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel3 = null;
        }
        DisplayCard displayCard = (DisplayCard) paymentViewModel3.getDvicCard().getValue();
        if (displayCard == null || (it = getView()) == null) {
            return;
        }
        PaymentViewModel paymentViewModel4 = this.viewModel;
        if (paymentViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            paymentViewModel = paymentViewModel4;
        }
        if (paymentViewModel.getSessionLoaded() && CardValidator.INSTANCE.getFinancialSettingsHelper().getDvicEnabled()) {
            Intrinsics.checkNotNullExpressionValue(it, "it");
            loadInstantCardData(displayCard, it, this.shouldLoadDvic);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    private final void maxLimitAnalytics() throws UninitializedPropertyAccessException {
        PaymentViewModel paymentViewModel = this.viewModel;
        OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener = null;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel = null;
        }
        if (paymentViewModel.getSession().getValue() != null) {
            PaymentViewModel paymentViewModel2 = this.viewModel;
            if (paymentViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                paymentViewModel2 = null;
            }
            if (((List) paymentViewModel2.getDisplayStoredValue().getValue()) != null) {
                PaymentViewModel paymentViewModel3 = this.viewModel;
                if (paymentViewModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    paymentViewModel3 = null;
                }
                if (!PaymentViewModelKt.canAddMoreGiftCards(paymentViewModel3)) {
                    Map<String, String> map = this.analyticsContextMap;
                    OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener2 = this.onPaymentCheckoutNavigationListener;
                    if (onPaymentCheckoutNavigationListener2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                        onPaymentCheckoutNavigationListener2 = null;
                    }
                    PaymentsAnalyticsExtensionsKt.trackAnalyticsStoredValueLimit(map, onPaymentCheckoutNavigationListener2, "GC");
                }
                PaymentViewModel paymentViewModel4 = this.viewModel;
                if (paymentViewModel4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    paymentViewModel4 = null;
                }
                if (PaymentViewModelKt.canAddMoreRewardsCards(paymentViewModel4)) {
                    return;
                }
                Map<String, String> map2 = this.analyticsContextMap;
                OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener3 = this.onPaymentCheckoutNavigationListener;
                if (onPaymentCheckoutNavigationListener3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                } else {
                    onPaymentCheckoutNavigationListener = onPaymentCheckoutNavigationListener3;
                }
                PaymentsAnalyticsExtensionsKt.trackAnalyticsStoredValueLimit(map2, onPaymentCheckoutNavigationListener, "RC");
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public void onActivityResult(int requestCode, int resultCode, Intent data) throws UninitializedPropertyAccessException {
        super/*androidx.fragment.app.Fragment*/.onActivityResult(requestCode, resultCode, data);
        PaymentViewModel paymentViewModel = null;
        if (requestCode != 626) {
            if (requestCode == 929) {
                this.shouldLoadDvic = false;
                return;
            }
            if (requestCode == 2319 && data != null) {
                Serializable serializableExtra = data.getSerializableExtra("paymentCard");
                DisplayCard displayCard = serializableExtra instanceof DisplayCard ? (DisplayCard) serializableExtra : null;
                if (displayCard != null) {
                    updateView(displayCard);
                    return;
                }
                return;
            }
            return;
        }
        PaymentViewModel paymentViewModel2 = this.viewModel;
        if (paymentViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel2 = null;
        }
        paymentViewModel2.removeCreditCards();
        if (data != null) {
            Serializable serializableExtra2 = data.getSerializableExtra("paymentCard");
            DisplayCard displayCard2 = serializableExtra2 instanceof DisplayCard ? (DisplayCard) serializableExtra2 : null;
            if (displayCard2 != null) {
                this.shouldLoadDvic = false;
                PaymentViewModel paymentViewModel3 = this.viewModel;
                if (paymentViewModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                } else {
                    paymentViewModel = paymentViewModel3;
                }
                paymentViewModel.addCreditCard(displayCard2, true, true);
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public final void updateView(DisplayCard displayCard) throws UninitializedPropertyAccessException {
        PaymentViewModel paymentViewModel;
        Intrinsics.checkNotNullParameter(displayCard, "displayCard");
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
        if (i == 2) {
            PaymentViewModel paymentViewModel4 = this.viewModel;
            if (paymentViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                paymentViewModel2 = paymentViewModel4;
            }
            paymentViewModel2.addStoredValueCard(displayCard);
            return;
        }
        PaymentViewModel paymentViewModel5 = this.viewModel;
        if (paymentViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel = null;
        } else {
            paymentViewModel = paymentViewModel5;
        }
        PaymentViewModel.addCreditCard$default(paymentViewModel, displayCard, false, false, 6, null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    private final void internalUpdatePrice(double price) throws UninitializedPropertyAccessException {
        this.wasPriceUpdated = true;
        CardValidator.INSTANCE.setOrderTotal(DoubleExtensionsKt.round(price, 2));
        PaymentViewModel paymentViewModel = this.viewModel;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel = null;
        }
        paymentViewModel.updatePrice(price);
        validateStoredValueCards();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    private final void removeFocusFromPayments() throws UninitializedPropertyAccessException {
        View focusedChild;
        View focusedChild2;
        LinearLayout linearLayout = (LinearLayout) _$_findCachedViewById(R.id.creditCardContainer);
        if (linearLayout != null && (focusedChild2 = linearLayout.getFocusedChild()) != null) {
            CreditCardSummaryView creditCardSummaryView = focusedChild2 instanceof CreditCardSummaryView ? (CreditCardSummaryView) focusedChild2 : null;
            if (creditCardSummaryView != null) {
                creditCardSummaryView.removeFocus();
            }
        }
        LinearLayout linearLayout2 = (LinearLayout) _$_findCachedViewById(R.id.storedValueCardContainer);
        if (linearLayout2 == null || (focusedChild = linearLayout2.getFocusedChild()) == null) {
            return;
        }
        StoredValueSummaryView storedValueSummaryView = focusedChild instanceof StoredValueSummaryView ? (StoredValueSummaryView) focusedChild : null;
        if (storedValueSummaryView != null) {
            storedValueSummaryView.removeFocus();
        }
    }

    private final void validateStoredValueCards() {
        LinearLayout linearLayout = (LinearLayout) _$_findCachedViewById(R.id.storedValueCardContainer);
        if (linearLayout != null) {
            int childCount = linearLayout.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = linearLayout.getChildAt(i);
                StoredValueSummaryView storedValueSummaryView = childAt instanceof StoredValueSummaryView ? (StoredValueSummaryView) childAt : null;
                if (storedValueSummaryView != null) {
                    storedValueSummaryView.validate();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public final void lockStoredValueDeclines(View view, ProcessedCards processedCards) throws UninitializedPropertyAccessException {
        DisplayCard displayCard;
        Map<String, BaseCardDetails> declined;
        DisplayCard card;
        Map<String, BaseCardDetails> failed;
        PaymentViewModel paymentViewModel = this.viewModel;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel = null;
        }
        double orderAmount = paymentViewModel.getOrderAmount();
        int childCount = ((LinearLayout) view.findViewById(R.id.storedValueCardContainer)).getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = ((LinearLayout) view.findViewById(R.id.storedValueCardContainer)).getChildAt(i);
            StoredValueSummaryView storedValueSummaryView = childAt instanceof StoredValueSummaryView ? (StoredValueSummaryView) childAt : null;
            if (processedCards != null) {
                if (storedValueSummaryView != null && (card = storedValueSummaryView.getCard()) != null) {
                    Map<String, BaseCardDetails> approved = processedCards.getApproved();
                    if (approved != null && approved.containsKey(card.getDetails().getCardToken())) {
                        orderAmount = DoubleExtensionsKt.round(orderAmount - card.getAppliedAmount(), 2);
                        storedValueSummaryView.lockCard();
                        card.setDeclined(false);
                        PaymentViewModel paymentViewModel2 = this.viewModel;
                        if (paymentViewModel2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            paymentViewModel2 = null;
                        }
                        paymentViewModel2.invalidateStoredValueCard(card);
                        PaymentViewModel paymentViewModel3 = this.viewModel;
                        if (paymentViewModel3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            paymentViewModel3 = null;
                        }
                        paymentViewModel3.addToApprovedList(card);
                        this.canModifyPrice = false;
                        OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener = this.onPaymentCheckoutNavigationListener;
                        if (onPaymentCheckoutNavigationListener == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                            onPaymentCheckoutNavigationListener = null;
                        }
                        onPaymentCheckoutNavigationListener.onCanModifyAmount(this.canModifyPrice);
                        this.wasCreditDeclined = false;
                    } else {
                        Map<String, BaseCardDetails> declined2 = processedCards.getDeclined();
                        if ((declined2 != null && declined2.containsKey(card.getDetails().getCardToken())) || ((failed = processedCards.getFailed()) != null && failed.containsKey(card.getDetails().getCardToken()))) {
                            card.setDeclined(true);
                            storedValueSummaryView.showDeclineState(card.getIssuer());
                        }
                    }
                }
                PaymentViewModel paymentViewModel4 = this.viewModel;
                if (paymentViewModel4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    paymentViewModel4 = null;
                }
                PaymentViewModel.Companion cardCountLimit = paymentViewModel4.getCardCountLimit();
                PaymentViewModel paymentViewModel5 = this.viewModel;
                if (paymentViewModel5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    paymentViewModel5 = null;
                }
                toggleAddingMoreSV(view, cardCountLimit, (List) paymentViewModel5.getDisplayStoredValue().getValue());
            }
        }
        int childCount2 = ((LinearLayout) view.findViewById(R.id.creditCardContainer)).getChildCount();
        for (int i2 = 0; i2 < childCount2; i2++) {
            if (processedCards != null) {
                View childAt2 = ((LinearLayout) view.findViewById(R.id.creditCardContainer)).getChildAt(i2);
                CreditCardSummaryView creditCardSummaryView = childAt2 instanceof CreditCardSummaryView ? (CreditCardSummaryView) childAt2 : null;
                if (creditCardSummaryView != null && (displayCard = creditCardSummaryView.getCard()) != null && (declined = processedCards.getDeclined()) != null && declined.containsKey(displayCard.getDetails().getCardToken())) {
                    displayCard.setDeclined(true);
                    this.wasCreditDeclined = true;
                }
            }
        }
        internalUpdatePrice(orderAmount);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    static /* synthetic */ void loadInstantCardData$default(PaymentCheckoutFragment paymentCheckoutFragment, DisplayCard displayCard, View view, boolean z, int i, Object obj) throws UninitializedPropertyAccessException {
        if ((i & 4) != 0) {
            z = true;
        }
        paymentCheckoutFragment.loadInstantCardData(displayCard, view, z);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    private final void loadInstantCardData(DisplayCard card, final View view, boolean loadDvic) throws UninitializedPropertyAccessException {
        List mutableList;
        this.shouldLoadDvic = true;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext()");
        Unit unit = null;
        CreditCardSummaryView creditCardSummaryView = new CreditCardSummaryView(contextRequireContext, null);
        creditCardSummaryView.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        creditCardSummaryView.updateViewWithDvic(card);
        creditCardSummaryView.setSummaryViewListener(this.creditSummaryViewListener);
        ((LinearLayout) view.findViewById(R.id.dvicCardContainer)).removeAllViews();
        ((LinearLayout) view.findViewById(R.id.dvicCardContainer)).addView(creditCardSummaryView);
        ((LinearLayout) view.findViewById(R.id.dvicGraySpace)).setVisibility(0);
        int i = 8;
        ((TextView) view.findViewById(R.id.creditCardSummaryDescription)).setVisibility(8);
        RadioButton radioButton = (RadioButton) view.findViewById(R.id.dvicRadioButton);
        radioButton.setText(Html.fromHtml(getString(R.string.payment_save_dvic_hmtl_header), 0));
        radioButton.setVisibility(0);
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.dvicCardOuterLayout);
        linearLayout.setVisibility(0);
        linearLayout.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.fragments.PaymentCheckoutFragment$$ExternalSyntheticLambda11
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws UninitializedPropertyAccessException {
                PaymentCheckoutFragment.loadInstantCardData$lambda$40$lambda$39(view, this, view2);
            }
        });
        final RadioButton radioButton2 = (RadioButton) view.findViewById(R.id.creditRadioButton);
        radioButton2.setVisibility(0);
        radioButton2.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.fragments.PaymentCheckoutFragment$$ExternalSyntheticLambda12
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws UninitializedPropertyAccessException {
                PaymentCheckoutFragment.loadInstantCardData$lambda$42$lambda$41(radioButton2, this, view, view2);
            }
        });
        final RadioButton radioButton3 = (RadioButton) view.findViewById(R.id.dvicRadioButton);
        radioButton3.setVisibility(0);
        radioButton3.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.fragments.PaymentCheckoutFragment$$ExternalSyntheticLambda13
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws UninitializedPropertyAccessException {
                PaymentCheckoutFragment.loadInstantCardData$lambda$44$lambda$43(radioButton3, this, view, view2);
            }
        });
        CardValidator cardValidator = CardValidator.INSTANCE;
        if (cardValidator.getFinancialSettingsHelper().getShowWallet()) {
            ((DpayHyperionCheckBox) view.findViewById(R.id.dvicSaveToProfile)).setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.disney.wdpro.paymentsui.fragments.PaymentCheckoutFragment$$ExternalSyntheticLambda14
                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z) throws UninitializedPropertyAccessException {
                    PaymentCheckoutFragment.loadInstantCardData$lambda$45(this.f$0, compoundButton, z);
                }
            });
            PaymentViewModel paymentViewModel = this.viewModel;
            if (paymentViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                paymentViewModel = null;
            }
            List list = (List) paymentViewModel.getWalletCards().getValue();
            if (list != null && (mutableList = CollectionsKt.toMutableList((Collection) list)) != null) {
                String cardToken = card.getDetails().getCardToken();
                Intrinsics.checkNotNullExpressionValue(cardToken, "card.details.cardToken");
                boolean zIsCardInList = CardHelperKt.isCardInList(mutableList, cardToken);
                LinearLayout linearLayout2 = (LinearLayout) view.findViewById(R.id.saveToProfileLayout);
                if (!zIsCardInList) {
                    PaymentViewModel paymentViewModel2 = this.viewModel;
                    if (paymentViewModel2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        paymentViewModel2 = null;
                    }
                    if (CardHelperKt.cannotAddCCToWallet(paymentViewModel2)) {
                        TextView textView = (TextView) view.findViewById(R.id.walletLimitPrompt);
                        textView.setText(ContentCopyHelperKt.getWalletLimitLabel(cardValidator.getContentCopyData()));
                        textView.setVisibility(0);
                        ((TextView) view.findViewById(R.id.dvicSaveCardToProfileHint)).setVisibility(8);
                        ((TextView) view.findViewById(R.id.dvicSaveCardToProfileDisclaimer)).setVisibility(8);
                    } else {
                        ((TextView) view.findViewById(R.id.walletLimitPrompt)).setVisibility(8);
                        ((TextView) view.findViewById(R.id.dvicSaveCardToProfileHint)).setVisibility(0);
                        ((TextView) view.findViewById(R.id.dvicSaveCardToProfileDisclaimer)).setVisibility(0);
                        populateCmsContentSaveToProfile(view);
                    }
                    i = 0;
                }
                linearLayout2.setVisibility(i);
            }
        }
        String cardArtName = card.getCardArtName();
        if (cardArtName != null) {
            ImageView dvicIconView = (ImageView) _$_findCachedViewById(R.id.dvicIconView);
            Intrinsics.checkNotNullExpressionValue(dvicIconView, "dvicIconView");
            String creditCardImageUrlForDvicCard = CardHelperKt.getCreditCardImageUrlForDvicCard(cardArtName);
            if (creditCardImageUrlForDvicCard == null) {
                creditCardImageUrlForDvicCard = cardValidator.getCardImages("m").get("dvis");
            }
            ImageDownloaderUtilKt.getIcon(dvicIconView, creditCardImageUrlForDvicCard);
            unit = Unit.INSTANCE;
        }
        if (unit == null) {
            ImageView dvicIconView2 = (ImageView) _$_findCachedViewById(R.id.dvicIconView);
            Intrinsics.checkNotNullExpressionValue(dvicIconView2, "dvicIconView");
            ImageDownloaderUtilKt.getIcon(dvicIconView2, cardValidator.getCardImages("m").get("dvis"));
        }
        String dvicCongratsLabel = ContentCopyHelperKt.getDvicCongratsLabel(cardValidator.getContentCopyData());
        if (dvicCongratsLabel != null) {
            TextView textView2 = (TextView) view.findViewById(R.id.dvicUsageHeader);
            if (dvicCongratsLabel.length() > 0) {
                textView2.setVisibility(0);
                textView2.setText(dvicCongratsLabel);
            }
        }
        String dvicExplainLabel = ContentCopyHelperKt.getDvicExplainLabel(cardValidator.getContentCopyData());
        if (dvicExplainLabel != null && dvicExplainLabel.length() > 0) {
            TextView textView3 = (TextView) view.findViewById(R.id.dvicExplanationLabel);
            textView3.setVisibility(0);
            textView3.setText(dvicExplainLabel);
        }
        this.dvicRadioSelected = loadDvic;
        toggleDvicSelection(view, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public static final void loadInstantCardData$lambda$40$lambda$39(View view, PaymentCheckoutFragment this$0, View view2) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(view, "$view");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (((RadioButton) view.findViewById(R.id.dvicRadioButton)).isSelected()) {
            return;
        }
        OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener = this$0.onPaymentCheckoutNavigationListener;
        if (onPaymentCheckoutNavigationListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
            onPaymentCheckoutNavigationListener = null;
        }
        onPaymentCheckoutNavigationListener.trackAction(PaymentsAnalyticsEvent.DvicSelected, MapsKt.emptyMap());
        this$0.dvicRadioSelected = true;
        this$0.toggleDvicSelection(view, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public static final void loadInstantCardData$lambda$42$lambda$41(RadioButton radioButton, PaymentCheckoutFragment this$0, View view, View view2) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(view, "$view");
        if (radioButton.isSelected()) {
            return;
        }
        OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener = this$0.onPaymentCheckoutNavigationListener;
        if (onPaymentCheckoutNavigationListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
            onPaymentCheckoutNavigationListener = null;
        }
        onPaymentCheckoutNavigationListener.trackAction(PaymentsAnalyticsEvent.CreditCardSelected, MapsKt.emptyMap());
        this$0.dvicRadioSelected = false;
        this$0.toggleDvicSelection(view, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public static final void loadInstantCardData$lambda$44$lambda$43(RadioButton radioButton, PaymentCheckoutFragment this$0, View view, View view2) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(view, "$view");
        if (radioButton.isSelected()) {
            return;
        }
        OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener = this$0.onPaymentCheckoutNavigationListener;
        if (onPaymentCheckoutNavigationListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
            onPaymentCheckoutNavigationListener = null;
        }
        onPaymentCheckoutNavigationListener.trackAction(PaymentsAnalyticsEvent.DvicSelected, MapsKt.emptyMap());
        this$0.dvicRadioSelected = true;
        this$0.toggleDvicSelection(view, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public static final void loadInstantCardData$lambda$45(PaymentCheckoutFragment this$0, CompoundButton compoundButton, boolean z) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.saveDvicToProfile(compoundButton.isEnabled() && z);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    private final void saveDvicToProfile(boolean isChecked) throws UninitializedPropertyAccessException {
        if (isChecked) {
            OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener = this.onPaymentCheckoutNavigationListener;
            if (onPaymentCheckoutNavigationListener == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                onPaymentCheckoutNavigationListener = null;
            }
            onPaymentCheckoutNavigationListener.trackAction(PaymentsAnalyticsEvent.SaveDvicToProfileCheck, MapsKt.emptyMap());
        } else {
            OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener2 = this.onPaymentCheckoutNavigationListener;
            if (onPaymentCheckoutNavigationListener2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                onPaymentCheckoutNavigationListener2 = null;
            }
            onPaymentCheckoutNavigationListener2.trackAction(PaymentsAnalyticsEvent.SaveDvicToProfileUncheck, MapsKt.emptyMap());
        }
        PaymentViewModel paymentViewModel = this.viewModel;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel = null;
        }
        DisplayCard displayCard = (DisplayCard) paymentViewModel.getDvicCard().getValue();
        CardDetails details = displayCard != null ? displayCard.getDetails() : null;
        if (details == null) {
            return;
        }
        details.setSaveToProfile(isChecked);
    }

    private final void populateCmsContentSaveToProfile(View view) {
        DpayHyperionCheckBox dpayHyperionCheckBox = (DpayHyperionCheckBox) view.findViewById(R.id.dvicSaveToProfile);
        CardValidator cardValidator = CardValidator.INSTANCE;
        dpayHyperionCheckBox.setText(ContentCopyHelperKt.getDvicSaveLabel(cardValidator.getContentCopyData()));
        ((TextView) view.findViewById(R.id.dvicSaveCardToProfileHint)).setText(ContentCopyHelperKt.getDvicSaveHint(cardValidator.getContentCopyData()));
        ((TextView) view.findViewById(R.id.dvicSaveCardToProfileDisclaimer)).setText(ContentCopyHelperKt.getDvicSaveDisclaimer(cardValidator.getContentCopyData()));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    static /* synthetic */ void toggleDvicSelection$default(PaymentCheckoutFragment paymentCheckoutFragment, View view, boolean z, int i, Object obj) throws UninitializedPropertyAccessException {
        if ((i & 2) != 0) {
            z = false;
        }
        paymentCheckoutFragment.toggleDvicSelection(view, z);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    /* JADX WARN: Code duplicated, block: B:15:0x0051  */
    private final void toggleDvicSelection(View view, boolean reloadCards) throws UninitializedPropertyAccessException {
        Boolean boolValueOf;
        DisplayCard displayCard;
        DisplayCard displayCard2;
        PaymentViewModel paymentViewModel = this.viewModel;
        PaymentViewModel paymentViewModel2 = null;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel = null;
        }
        DisplayCard displayCard3 = (DisplayCard) paymentViewModel.getDvicCard().getValue();
        if (displayCard3 == null) {
            boolValueOf = null;
        } else {
            PaymentViewModel paymentViewModel3 = this.viewModel;
            if (paymentViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                paymentViewModel3 = null;
            }
            List value = (List) paymentViewModel3.getDisplayCreditCards().getValue();
            if (value != null) {
                Intrinsics.checkNotNullExpressionValue(value, "value");
                DisplayCard displayCard4 = (DisplayCard) CollectionsKt.firstOrNull(value);
                if (displayCard4 != null) {
                    boolValueOf = Boolean.valueOf(Intrinsics.areEqual(displayCard3.getDetails().getCardToken(), displayCard4.getDetails().getCardToken()));
                } else {
                    boolValueOf = null;
                }
            } else {
                boolValueOf = null;
            }
        }
        TextView textView = (TextView) view.findViewById(R.id.creditDvicMatchWarning);
        textView.setText(Html.fromHtml(getString(R.string.payment_dvic_wallet_match_warning_text), 0));
        textView.setVisibility((this.dvicRadioSelected || Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) ? 0 : 8);
        PaymentViewModel paymentViewModel4 = this.viewModel;
        if (paymentViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel4 = null;
        }
        if (CardHelperKt.cannotAddCCToWallet(paymentViewModel4)) {
            LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.saveToProfileLayout);
            Intrinsics.checkNotNullExpressionValue(linearLayout, "view.saveToProfileLayout");
            DpayLayoutExtensionsKt.disableAllChildren$default(linearLayout, false, false, 2, (Object) null);
            ((DpayHyperionCheckBox) view.findViewById(R.id.dvicSaveToProfile)).enableCheckBox(Boolean.FALSE);
        }
        ((LinearLayout) view.findViewById(R.id.displayCreditCardLayout)).setVisibility(this.dvicRadioSelected ? 8 : 0);
        ((LinearLayout) view.findViewById(R.id.issuerIconLayout)).setVisibility((this.dvicRadioSelected || ((LinearLayout) view.findViewById(R.id.creditCardContainer)).getChildCount() == 0) ? 0 : 8);
        ((LinearLayout) view.findViewById(R.id.dvicDisplayLayout)).setVisibility(this.dvicRadioSelected ? 0 : 8);
        ((RadioButton) view.findViewById(R.id.creditRadioButton)).setChecked(!this.dvicRadioSelected);
        ((RadioButton) view.findViewById(R.id.dvicRadioButton)).setChecked(this.dvicRadioSelected);
        if (reloadCards) {
            if (this.dvicRadioSelected) {
                PaymentViewModel paymentViewModel5 = this.viewModel;
                if (paymentViewModel5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    paymentViewModel5 = null;
                }
                List list = (List) paymentViewModel5.getDisplayCreditCards().getValue();
                if (list != null && (displayCard2 = (DisplayCard) CollectionsKt.firstOrNull(list)) != null) {
                    PaymentViewModel paymentViewModel6 = this.viewModel;
                    if (paymentViewModel6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        paymentViewModel6 = null;
                    }
                    paymentViewModel6.invalidateCreditCard(displayCard2);
                }
                PaymentViewModel paymentViewModel7 = this.viewModel;
                if (paymentViewModel7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    paymentViewModel7 = null;
                }
                DisplayCard displayCard5 = (DisplayCard) paymentViewModel7.getDvicCard().getValue();
                if (displayCard5 != null) {
                    PaymentViewModel paymentViewModel8 = this.viewModel;
                    if (paymentViewModel8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    } else {
                        paymentViewModel2 = paymentViewModel8;
                    }
                    paymentViewModel2.validateCreditCard(displayCard5);
                    return;
                }
                return;
            }
            PaymentViewModel paymentViewModel9 = this.viewModel;
            if (paymentViewModel9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                paymentViewModel9 = null;
            }
            DisplayCard displayCard6 = (DisplayCard) paymentViewModel9.getDvicCard().getValue();
            if (displayCard6 != null) {
                PaymentViewModel paymentViewModel10 = this.viewModel;
                if (paymentViewModel10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    paymentViewModel10 = null;
                }
                paymentViewModel10.invalidateCreditCard(displayCard6);
            }
            PaymentViewModel paymentViewModel11 = this.viewModel;
            if (paymentViewModel11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                paymentViewModel11 = null;
            }
            List list2 = (List) paymentViewModel11.getDisplayCreditCards().getValue();
            if (list2 == null || (displayCard = (DisplayCard) CollectionsKt.firstOrNull(list2)) == null) {
                return;
            }
            PaymentViewModel paymentViewModel12 = this.viewModel;
            if (paymentViewModel12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                paymentViewModel2 = paymentViewModel12;
            }
            paymentViewModel2.validateCreditCard(displayCard);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    /* JADX WARN: Code duplicated, block: B:21:0x0063  */
    public final void loadCreditCardData(List<DisplayCard> cards, View view) throws UninitializedPropertyAccessException {
        final CreditCardSummaryView creditCardSummaryView;
        boolean cvvRequired;
        ((LinearLayout) view.findViewById(R.id.creditCardContainer)).removeAllViews();
        PaymentViewModel paymentViewModel = null;
        if (cards != null && !cards.isEmpty()) {
            DisplayCard displayCard = (DisplayCard) CollectionsKt.firstOrNull((List) cards);
            if (displayCard != null) {
                CardValidator cardValidator = CardValidator.INSTANCE;
                if (cardValidator.getFinancialSettingsHelper().getPhoneNumberRequired()) {
                    Phone profilePhone = displayCard.getDetails().getProfilePhone();
                    String phoneNumber = profilePhone != null ? profilePhone.getPhoneNumber() : null;
                    if (phoneNumber == null || phoneNumber.length() == 0) {
                        Context contextRequireContext = requireContext();
                        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext()");
                        PaymentViewModel paymentViewModel2 = this.viewModel;
                        if (paymentViewModel2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            paymentViewModel2 = null;
                        }
                        creditCardSummaryView = new CreditCardSummaryView(contextRequireContext, null, paymentViewModel2.getCountryCodes());
                    } else {
                        Context contextRequireContext2 = requireContext();
                        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext()");
                        creditCardSummaryView = new CreditCardSummaryView(contextRequireContext2, null);
                    }
                } else {
                    Context contextRequireContext3 = requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext3, "requireContext()");
                    creditCardSummaryView = new CreditCardSummaryView(contextRequireContext3, null);
                }
                ((RelativeLayout) creditCardSummaryView._$_findCachedViewById(R.id.cvvLayout)).setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.fragments.PaymentCheckoutFragment$$ExternalSyntheticLambda16
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        PaymentCheckoutFragment.loadCreditCardData$lambda$65$lambda$64(creditCardSummaryView, view2);
                    }
                });
                creditCardSummaryView.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
                if (displayCard.getIsCardOnFile()) {
                    cvvRequired = cardValidator.getFinancialSettingsHelper().getStoredCvvRequired();
                } else {
                    PaymentViewModel paymentViewModel3 = this.viewModel;
                    if (paymentViewModel3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        paymentViewModel3 = null;
                    }
                    cvvRequired = paymentViewModel3.getCvvRequired();
                }
                creditCardSummaryView.updateView(displayCard, cvvRequired);
                creditCardSummaryView.setSummaryViewListener(this.creditSummaryViewListener);
                ((LinearLayout) view.findViewById(R.id.creditCardContainer)).addView(creditCardSummaryView);
            }
            ((LinearLayout) view.findViewById(R.id.issuerIconLayout)).setVisibility(8);
            ((Button) view.findViewById(R.id.addCreditCardButton)).setVisibility(8);
            Button button = (Button) view.findViewById(R.id.useDiffCreditCardButton);
            PaymentViewModel paymentViewModel4 = this.viewModel;
            if (paymentViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                paymentViewModel4 = null;
            }
            button.setVisibility(paymentViewModel4.getIsOrderCompleted() ? 8 : 0);
        } else {
            ((LinearLayout) view.findViewById(R.id.issuerIconLayout)).setVisibility(0);
            Button button2 = (Button) view.findViewById(R.id.addCreditCardButton);
            PaymentViewModel paymentViewModel5 = this.viewModel;
            if (paymentViewModel5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                paymentViewModel5 = null;
            }
            button2.setVisibility(paymentViewModel5.getIsOrderCompleted() ? 8 : 0);
            ((Button) view.findViewById(R.id.useDiffCreditCardButton)).setVisibility(8);
        }
        PaymentViewModel paymentViewModel6 = this.viewModel;
        if (paymentViewModel6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            paymentViewModel = paymentViewModel6;
        }
        paymentViewModel.isReadyToPay();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadCreditCardData$lambda$65$lambda$64(CreditCardSummaryView cardSummary, View view) {
        Intrinsics.checkNotNullParameter(cardSummary, "$cardSummary");
        cardSummary.focusOnCvvInput();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    static /* synthetic */ void loadStoredValueData$default(PaymentCheckoutFragment paymentCheckoutFragment, List list, View view, boolean z, int i, Object obj) throws UninitializedPropertyAccessException, IOException {
        if ((i & 4) != 0) {
            z = true;
        }
        paymentCheckoutFragment.loadStoredValueData(list, view, z);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    private final void loadStoredValueData(List<DisplayCard> cards, View view, boolean shouldRerunPrice) throws UninitializedPropertyAccessException, IOException {
        ((LinearLayout) view.findViewById(R.id.storedValueCardContainer)).removeAllViews();
        PaymentViewModel paymentViewModel = this.viewModel;
        PaymentViewModel paymentViewModel2 = null;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel = null;
        }
        PaymentViewModel.Companion cardCountLimit = paymentViewModel.getCardCountLimit();
        if (cards == null || cards.isEmpty()) {
            ((Button) view.findViewById(R.id.addStoredValueCardButton)).setVisibility(0);
        } else {
            for (final DisplayCard displayCard : cards) {
                IssuerNameEnum issuer = displayCard.getIssuer();
                IssuerNameEnum issuerNameEnum = IssuerNameEnum.GC;
                if (issuer == issuerNameEnum) {
                    Context contextRequireContext = requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext()");
                    final StoredValueSummaryView storedValueSummaryView = new StoredValueSummaryView(contextRequireContext, null);
                    ((RelativeLayout) storedValueSummaryView._$_findCachedViewById(R.id.appliedAmountLayout)).setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.fragments.PaymentCheckoutFragment$$ExternalSyntheticLambda17
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            PaymentCheckoutFragment.loadStoredValueData$lambda$72$lambda$66(storedValueSummaryView, view2);
                        }
                    });
                    storedValueSummaryView.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
                    Map<String, String> map = this.images;
                    if (map == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("images");
                        map = null;
                    }
                    String str = map.get("GIFT_CARD");
                    if (str != null) {
                        StoredValueSummaryView.updateView$default(storedValueSummaryView, displayCard, str, false, 4, null);
                    }
                    storedValueSummaryView.setSummaryViewListener(this.storedValueSummaryViewListener);
                    ((TextView) storedValueSummaryView._$_findCachedViewById(R.id.giftCardTokenLabel)).setVisibility(0);
                    ((TextView) storedValueSummaryView._$_findCachedViewById(R.id.rewardsCardTokenLabel)).setVisibility(8);
                    if (displayCard.getIsDeclined()) {
                        storedValueSummaryView.showDeclineState(issuerNameEnum);
                    }
                    ((LinearLayout) view.findViewById(R.id.storedValueCardContainer)).addView(storedValueSummaryView);
                    ((ImageButton) storedValueSummaryView._$_findCachedViewById(R.id.cardSummaryDeleteButton)).setVisibility(displayCard.getValidated() ? 8 : 0);
                    ((ImageButton) storedValueSummaryView._$_findCachedViewById(R.id.cardSummaryDeleteButton)).setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.fragments.PaymentCheckoutFragment$$ExternalSyntheticLambda18
                        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) throws UninitializedPropertyAccessException {
                            PaymentCheckoutFragment.loadStoredValueData$lambda$72$lambda$68(this.f$0, displayCard, view2);
                        }
                    });
                } else {
                    Context contextRequireContext2 = requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext()");
                    final StoredValueSummaryView storedValueSummaryView2 = new StoredValueSummaryView(contextRequireContext2, null);
                    ((RelativeLayout) storedValueSummaryView2._$_findCachedViewById(R.id.appliedAmountLayout)).setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.fragments.PaymentCheckoutFragment$$ExternalSyntheticLambda19
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            PaymentCheckoutFragment.loadStoredValueData$lambda$72$lambda$69(storedValueSummaryView2, view2);
                        }
                    });
                    storedValueSummaryView2.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
                    Map<String, String> map2 = this.images;
                    if (map2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("images");
                        map2 = null;
                    }
                    String str2 = map2.get("REWARDS_CARD");
                    if (str2 != null) {
                        StoredValueSummaryView.updateView$default(storedValueSummaryView2, displayCard, str2, false, 4, null);
                    }
                    storedValueSummaryView2.setSummaryViewListener(this.storedValueSummaryViewListener);
                    ((TextView) storedValueSummaryView2._$_findCachedViewById(R.id.giftCardTokenLabel)).setVisibility(8);
                    ((TextView) storedValueSummaryView2._$_findCachedViewById(R.id.rewardsCardTokenLabel)).setVisibility(0);
                    if (displayCard.getIsDeclined()) {
                        storedValueSummaryView2.showDeclineState(IssuerNameEnum.SV);
                    }
                    ((LinearLayout) view.findViewById(R.id.storedValueCardContainer)).addView(storedValueSummaryView2);
                    ((ImageButton) storedValueSummaryView2._$_findCachedViewById(R.id.cardSummaryDeleteButton)).setVisibility(displayCard.getValidated() ? 8 : 0);
                    ((ImageButton) storedValueSummaryView2._$_findCachedViewById(R.id.cardSummaryDeleteButton)).setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.fragments.PaymentCheckoutFragment$$ExternalSyntheticLambda20
                        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) throws UninitializedPropertyAccessException {
                            PaymentCheckoutFragment.loadStoredValueData$lambda$72$lambda$71(this.f$0, displayCard, view2);
                        }
                    });
                }
            }
            ((LinearLayout) view.findViewById(R.id.svCardImageLayout)).setVisibility(8);
            toggleAddingMoreSV(view, cardCountLimit, cards);
        }
        if (shouldRerunPrice) {
            PaymentViewModel paymentViewModel3 = this.viewModel;
            if (paymentViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                paymentViewModel2 = paymentViewModel3;
            }
            paymentViewModel2.isReadyToPay();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadStoredValueData$lambda$72$lambda$66(StoredValueSummaryView cardSummary, View view) {
        Intrinsics.checkNotNullParameter(cardSummary, "$cardSummary");
        cardSummary.focusOnAmountInput();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public static final void loadStoredValueData$lambda$72$lambda$68(PaymentCheckoutFragment this$0, DisplayCard card, View view) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(card, "$card");
        String cardToken = card.getDetails().getCardToken();
        Intrinsics.checkNotNullExpressionValue(cardToken, "card.details.cardToken");
        this$0.resetStoredValueCardEntry(cardToken);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadStoredValueData$lambda$72$lambda$69(StoredValueSummaryView cardSummary, View view) {
        Intrinsics.checkNotNullParameter(cardSummary, "$cardSummary");
        cardSummary.focusOnAmountInput();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public static final void loadStoredValueData$lambda$72$lambda$71(PaymentCheckoutFragment this$0, DisplayCard card, View view) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(card, "$card");
        String cardToken = card.getDetails().getCardToken();
        Intrinsics.checkNotNullExpressionValue(cardToken, "card.details.cardToken");
        this$0.resetStoredValueCardEntry(cardToken);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    private final void toggleAddingMoreSV(View view, PaymentViewModel.Companion cardCount, List<DisplayCard> cards) throws UninitializedPropertyAccessException {
        Unit unit = null;
        if (cards != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : cards) {
                if (((DisplayCard) obj).getValidated()) {
                    arrayList.add(obj);
                }
            }
            int size = arrayList.size();
            if (cardCount.getSvTotal() == 1 && size == 0 && !cards.isEmpty()) {
                ((Button) view.findViewById(R.id.addStoredValueCardButton)).setVisibility(8);
            } else {
                Unit unit2 = this.viewModel;
                if (unit2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                } else {
                    unit = unit2;
                }
                if (DisplayCardExtensionsKt.hasNotExceededMaxNumberOfSVCards(unit, cards, cardCount)) {
                    ((Button) view.findViewById(R.id.addStoredValueCardButton)).setVisibility(0);
                } else {
                    ((Button) view.findViewById(R.id.addStoredValueCardButton)).setVisibility(8);
                }
            }
            unit = Unit.INSTANCE;
        }
        if (unit == null) {
            ((Button) view.findViewById(R.id.addStoredValueCardButton)).setVisibility(0);
        }
        canUseNavLink();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    private final void loadClientConfig(Session session, View view) throws UninitializedPropertyAccessException {
        this.session = session;
        PaymentViewModel paymentViewModel = this.viewModel;
        Map<String, String> map = null;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel = null;
        }
        PaymentViewModel.Companion cardCountLimit = paymentViewModel.getCardCountLimit();
        if (session != null) {
            session.getUser();
        }
        if (cardCountLimit.getGift() >= 1 || cardCountLimit.getRewards() >= 1) {
            try {
                this.images = CardValidator.INSTANCE.getCardImages("m");
                ImageView imageView = (ImageView) view.findViewById(R.id.disneyGiftCardIcon);
                Intrinsics.checkNotNullExpressionValue(imageView, "view.disneyGiftCardIcon");
                ImageDownloaderUtil imageDownloaderUtil = new ImageDownloaderUtil(imageView);
                Map<String, String> map2 = this.images;
                if (map2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("images");
                    map2 = null;
                }
                AsyncTaskInstrumentation.execute(imageDownloaderUtil, new String[]{map2.get("GIFT_CARD")});
                ImageView imageView2 = (ImageView) view.findViewById(R.id.disneyRewardsCardIcon);
                Intrinsics.checkNotNullExpressionValue(imageView2, "view.disneyRewardsCardIcon");
                ImageDownloaderUtil imageDownloaderUtil2 = new ImageDownloaderUtil(imageView2);
                Map<String, String> map3 = this.images;
                if (map3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("images");
                } else {
                    map = map3;
                }
                AsyncTaskInstrumentation.execute(imageDownloaderUtil2, new String[]{map.get("REWARDS_CARD")});
            } catch (NullPointerException e) {
                ((BaseFragment) this).crashHelper.recordHandledException(e);
            }
            ((LinearLayout) view.findViewById(R.id.storedValueLayout)).setVisibility(0);
            ((LinearLayout) view.findViewById(R.id.storedValueCardContainer)).setVisibility(0);
            ((Button) view.findViewById(R.id.addStoredValueCardButton)).setVisibility(0);
            ((LinearLayout) view.findViewById(R.id.graySpace)).setVisibility(0);
        }
        ((TextView) view.findViewById(R.id.creditCardSummaryDescription)).setVisibility(0);
        view.findViewById(R.id.loadingCardSpinner).setVisibility(8);
    }

    public final void hideKeyboard() {
        Object systemService = requireActivity().getSystemService("input_method");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        InputMethodManager inputMethodManager = (InputMethodManager) systemService;
        View view = getView();
        inputMethodManager.hideSoftInputFromWindow(view != null ? view.getWindowToken() : null, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    /* JADX WARN: Code duplicated, block: B:53:0x013f  */
    /* JADX WARN: Code duplicated, block: B:55:0x014b  */
    /* JADX WARN: Code duplicated, block: B:57:0x014f  */
    /* JADX WARN: Code duplicated, block: B:60:0x015f  */
    /* JADX WARN: Code duplicated, block: B:62:0x0165  */
    /* JADX WARN: Code duplicated, block: B:65:0x016f  */
    /* JADX WARN: Code duplicated, block: B:68:0x0179  */
    /* JADX WARN: Code duplicated, block: B:72:0x019e  */
    /* JADX WARN: Code duplicated, block: B:75:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:76:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:79:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:95:0x01dc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:96:0x0187 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:97:? A[LOOP:1: B:66:0x0173->B:97:?, LOOP_END, SYNTHETIC] */
    public final void adjustRemainingBalanceHeader() throws UninitializedPropertyAccessException, IOException {
        PaymentViewModel paymentViewModel;
        List list;
        List list2;
        Iterator it;
        PaymentViewModel paymentViewModel2;
        CharSequence text;
        View view;
        hideKeyboard();
        PaymentViewModel paymentViewModel3 = this.viewModel;
        if (paymentViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel3 = null;
        }
        PaymentViewModel.Companion cardCountLimit = paymentViewModel3.getCardCountLimit();
        if (cardCountLimit.getGift() > 0 || cardCountLimit.getRewards() > 0) {
            PaymentViewModel paymentViewModel4 = this.viewModel;
            if (paymentViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                paymentViewModel4 = null;
            }
            Object value = paymentViewModel4.getDisplayStoredValue().getValue();
            Collection collection = (Collection) value;
            if (collection == null || collection.isEmpty()) {
                ((LinearLayout) _$_findCachedViewById(R.id.remainingBalanceSummaryLayout)).setVisibility(8);
                toggleCreditCardSection(true);
                View view2 = getView();
                if (view2 != null) {
                    toggleDvicSelection$default(this, view2, false, 2, null);
                }
            } else {
                PaymentViewModel paymentViewModel5 = this.viewModel;
                if (paymentViewModel5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    paymentViewModel5 = null;
                }
                if (!DoubleExtensionsKt.isNotPositive((Double) paymentViewModel5.remainingAmountToPay().getValue())) {
                    ((LinearLayout) _$_findCachedViewById(R.id.remainingBalanceSummaryLayout)).setVisibility(0);
                    ((TextView) _$_findCachedViewById(R.id.remainingBalanceSummaryText)).setText(requireContext().getText(R.string.payment_remaining_balance_required));
                    ((TextView) _$_findCachedViewById(R.id.remainingBalanceAmountText)).setVisibility(0);
                    TextView textView = (TextView) _$_findCachedViewById(R.id.remainingBalanceAmountText);
                    StringBuilder sb = new StringBuilder();
                    sb.append('$');
                    StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                    PaymentViewModel paymentViewModel6 = this.viewModel;
                    if (paymentViewModel6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        paymentViewModel6 = null;
                    }
                    Double dValueOf = (Double) paymentViewModel6.remainingAmountToPay().getValue();
                    if (dValueOf == null) {
                        dValueOf = Double.valueOf(0.0d);
                    }
                    String str = String.format("%.2f", Arrays.copyOf(new Object[]{dValueOf}, 1));
                    Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
                    sb.append(str);
                    textView.setText(sb.toString());
                    toggleCreditCardSection(true);
                    View view3 = getView();
                    if (view3 != null) {
                        toggleDvicSelection$default(this, view3, false, 2, null);
                    }
                } else if (!CardValidator.INSTANCE.getFinancialSettingsHelper().getGiftCardBackUpRequired()) {
                    if (CardValidator.INSTANCE.getFinancialSettingsHelper().getPayOnFulfillment()) {
                        paymentViewModel = this.viewModel;
                        if (paymentViewModel == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            paymentViewModel = null;
                        }
                        list = (List) paymentViewModel.getDisplayStoredValue().getValue();
                        if (list != null) {
                            list2 = list;
                            if ((list2 instanceof Collection) || !list2.isEmpty()) {
                                it = list2.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        if (((DisplayCard) it.next()).getIssuer() == IssuerNameEnum.SV) {
                                        }
                                    }
                                }
                            }
                        }
                        ((LinearLayout) _$_findCachedViewById(R.id.remainingBalanceSummaryLayout)).setVisibility(0);
                        TextView textView2 = (TextView) _$_findCachedViewById(R.id.remainingBalanceSummaryText);
                        paymentViewModel2 = this.viewModel;
                        if (paymentViewModel2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            paymentViewModel2 = null;
                        }
                        if (paymentViewModel2.getPayWithCcCards().isEmpty()) {
                            text = requireContext().getText(R.string.payment_remaining_balance_backup_required);
                        } else {
                            text = requireContext().getText(R.string.payment_remaining_balance_none_required);
                        }
                        textView2.setText(text);
                        ((TextView) _$_findCachedViewById(R.id.remainingBalanceAmountText)).setVisibility(8);
                        toggleCreditCardSection(true);
                        view = getView();
                        if (view != null) {
                            toggleDvicSelection$default(this, view, false, 2, null);
                        }
                    }
                    ((LinearLayout) _$_findCachedViewById(R.id.remainingBalanceSummaryLayout)).setVisibility(0);
                    ((TextView) _$_findCachedViewById(R.id.remainingBalanceSummaryText)).setText(requireContext().getText(R.string.payment_remaining_balance_none_required));
                    ((TextView) _$_findCachedViewById(R.id.remainingBalanceAmountText)).setVisibility(8);
                    toggleCreditCardSection(false);
                } else {
                    PaymentViewModel paymentViewModel7 = this.viewModel;
                    if (paymentViewModel7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        paymentViewModel7 = null;
                    }
                    List list3 = (List) paymentViewModel7.getDisplayStoredValue().getValue();
                    if (list3 != null) {
                        List list4 = list3;
                        if ((list4 instanceof Collection) && list4.isEmpty()) {
                            if (CardValidator.INSTANCE.getFinancialSettingsHelper().getPayOnFulfillment()) {
                                paymentViewModel = this.viewModel;
                                if (paymentViewModel == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                    paymentViewModel = null;
                                }
                                list = (List) paymentViewModel.getDisplayStoredValue().getValue();
                                if (list != null) {
                                    list2 = list;
                                    if (list2 instanceof Collection) {
                                        it = list2.iterator();
                                        while (true) {
                                            if (it.hasNext()) {
                                                if (((DisplayCard) it.next()).getIssuer() == IssuerNameEnum.SV) {
                                                }
                                            }
                                        }
                                    } else {
                                        it = list2.iterator();
                                        while (true) {
                                            if (it.hasNext()) {
                                                if (((DisplayCard) it.next()).getIssuer() == IssuerNameEnum.SV) {
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            ((LinearLayout) _$_findCachedViewById(R.id.remainingBalanceSummaryLayout)).setVisibility(0);
                            ((TextView) _$_findCachedViewById(R.id.remainingBalanceSummaryText)).setText(requireContext().getText(R.string.payment_remaining_balance_none_required));
                            ((TextView) _$_findCachedViewById(R.id.remainingBalanceAmountText)).setVisibility(8);
                            toggleCreditCardSection(false);
                        } else {
                            Iterator it2 = list4.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    if (((DisplayCard) it2.next()).getIssuer() == IssuerNameEnum.GC) {
                                    }
                                } else {
                                    if (CardValidator.INSTANCE.getFinancialSettingsHelper().getPayOnFulfillment()) {
                                        paymentViewModel = this.viewModel;
                                        if (paymentViewModel == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                            paymentViewModel = null;
                                        }
                                        list = (List) paymentViewModel.getDisplayStoredValue().getValue();
                                        if (list != null) {
                                            list2 = list;
                                            if (list2 instanceof Collection) {
                                                it = list2.iterator();
                                                while (true) {
                                                    if (it.hasNext()) {
                                                        if (((DisplayCard) it.next()).getIssuer() == IssuerNameEnum.SV) {
                                                        }
                                                    }
                                                }
                                            } else {
                                                it = list2.iterator();
                                                while (true) {
                                                    if (it.hasNext()) {
                                                        if (((DisplayCard) it.next()).getIssuer() == IssuerNameEnum.SV) {
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    ((LinearLayout) _$_findCachedViewById(R.id.remainingBalanceSummaryLayout)).setVisibility(0);
                                    ((TextView) _$_findCachedViewById(R.id.remainingBalanceSummaryText)).setText(requireContext().getText(R.string.payment_remaining_balance_none_required));
                                    ((TextView) _$_findCachedViewById(R.id.remainingBalanceAmountText)).setVisibility(8);
                                    toggleCreditCardSection(false);
                                }
                            }
                        }
                    }
                    ((LinearLayout) _$_findCachedViewById(R.id.remainingBalanceSummaryLayout)).setVisibility(0);
                    TextView textView3 = (TextView) _$_findCachedViewById(R.id.remainingBalanceSummaryText);
                    paymentViewModel2 = this.viewModel;
                    if (paymentViewModel2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        paymentViewModel2 = null;
                    }
                    if (paymentViewModel2.getPayWithCcCards().isEmpty()) {
                        text = requireContext().getText(R.string.payment_remaining_balance_backup_required);
                    } else {
                        text = requireContext().getText(R.string.payment_remaining_balance_none_required);
                    }
                    textView3.setText(text);
                    ((TextView) _$_findCachedViewById(R.id.remainingBalanceAmountText)).setVisibility(8);
                    toggleCreditCardSection(true);
                    view = getView();
                    if (view != null) {
                        toggleDvicSelection$default(this, view, false, 2, null);
                    }
                }
            }
            View view4 = getView();
            if (view4 != null) {
                List<DisplayCard> listEmptyList = (List) value;
                if (listEmptyList == null) {
                    listEmptyList = CollectionsKt.emptyList();
                }
                loadStoredValueData(listEmptyList, view4, false);
            }
        } else {
            ((LinearLayout) _$_findCachedViewById(R.id.remainingBalanceSummaryLayout)).setVisibility(8);
            toggleCreditCardSection(true);
            View view5 = getView();
            if (view5 != null) {
                toggleDvicSelection$default(this, view5, false, 2, null);
            }
        }
        canUseNavLink();
    }

    private final void toggleCreditCardSection(boolean shouldEnable) {
        LinearLayout dvicCardOuterLayout = (LinearLayout) _$_findCachedViewById(R.id.dvicCardOuterLayout);
        Intrinsics.checkNotNullExpressionValue(dvicCardOuterLayout, "dvicCardOuterLayout");
        DpayLayoutExtensionsKt.disableAllChildren$default(dvicCardOuterLayout, shouldEnable, false, 2, (Object) null);
        LinearLayout creditCardOuterLayout = (LinearLayout) _$_findCachedViewById(R.id.creditCardOuterLayout);
        Intrinsics.checkNotNullExpressionValue(creditCardOuterLayout, "creditCardOuterLayout");
        DpayLayoutExtensionsKt.disableAllChildren$default(creditCardOuterLayout, shouldEnable, false, 2, (Object) null);
    }

    private final void toggleStoredValueSection(boolean shouldEnable) {
        LinearLayout storedValueLayout = (LinearLayout) _$_findCachedViewById(R.id.storedValueLayout);
        Intrinsics.checkNotNullExpressionValue(storedValueLayout, "storedValueLayout");
        DpayLayoutExtensionsKt.disableAllChildren$default(storedValueLayout, shouldEnable, false, 2, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void enableCheckoutPageOnError(boolean shouldEnable) {
        toggleCreditCardSection(shouldEnable);
        toggleStoredValueSection(shouldEnable);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    private final void resetStoredValueCardEntry(final String token) throws UninitializedPropertyAccessException {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            DpayAlertDialog dpayAlertDialog = this.deleteWarning;
            if (dpayAlertDialog == null) {
                Intrinsics.throwUninitializedPropertyAccessException("deleteWarning");
                dpayAlertDialog = null;
            }
            String string = activity.getString(R.string.payment_delete_sv_alert_title);
            Intrinsics.checkNotNullExpressionValue(string, "it.getString(R.string.pa…nt_delete_sv_alert_title)");
            dpayAlertDialog.setTitle(string);
            String string2 = activity.getString(R.string.payment_delete_sv_alert_message);
            Intrinsics.checkNotNullExpressionValue(string2, "it.getString(R.string.pa…_delete_sv_alert_message)");
            dpayAlertDialog.setMessage(string2);
            dpayAlertDialog.onClickPositiveBtn(new Function0<Unit>() { // from class: com.disney.wdpro.paymentsui.fragments.PaymentCheckoutFragment$resetStoredValueCardEntry$1$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() throws UninitializedPropertyAccessException {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() throws UninitializedPropertyAccessException {
                    PaymentCheckoutFragment.OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener = this.this$0.onPaymentCheckoutNavigationListener;
                    PaymentViewModel paymentViewModel = null;
                    if (onPaymentCheckoutNavigationListener == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                        onPaymentCheckoutNavigationListener = null;
                    }
                    onPaymentCheckoutNavigationListener.onUserEvent(PaymentsAnalyticsEvent.UseDifferentPaymentMethod);
                    PaymentViewModel paymentViewModel2 = this.this$0.viewModel;
                    if (paymentViewModel2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    } else {
                        paymentViewModel = paymentViewModel2;
                    }
                    paymentViewModel.removeStoredValueCard(token);
                    ((LinearLayout) this.this$0._$_findCachedViewById(R.id.svCardImageLayout)).setVisibility(0);
                    ((Button) this.this$0._$_findCachedViewById(R.id.addStoredValueCardButton)).setVisibility(0);
                    this.this$0.wasPriceUpdated = true;
                }
            });
            DpayAlertDialog.createAlertDialog$default(dpayAlertDialog, false, 1, null);
            dpayAlertDialog.show();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    private final void openWallet() throws UninitializedPropertyAccessException {
        OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener = null;
        if (this.isNestedFlow) {
            PaymentViewModel paymentViewModel = this.viewModel;
            if (paymentViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                paymentViewModel = null;
            }
            if (((Session) paymentViewModel.getSession().getValue()) != null) {
                OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener2 = this.onPaymentCheckoutNavigationListener;
                if (onPaymentCheckoutNavigationListener2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                } else {
                    onPaymentCheckoutNavigationListener = onPaymentCheckoutNavigationListener2;
                }
                onPaymentCheckoutNavigationListener.navigateToWalletFragment();
                return;
            }
            return;
        }
        DpayOpenWalletActivity.Companion companion = DpayOpenWalletActivity.INSTANCE;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext()");
        PaymentViewModel paymentViewModel2 = this.viewModel;
        if (paymentViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel2 = null;
        }
        startActivityForResult(companion.createWalletIntent(contextRequireContext, (DisplayCard) CollectionsKt.firstOrNull((List) paymentViewModel2.getCreditCards())), 929, (Bundle) null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    private final void openAddCreditCard() throws UninitializedPropertyAccessException {
        if (this.isNestedFlow) {
            PaymentViewModel paymentViewModel = this.viewModel;
            if (paymentViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                paymentViewModel = null;
            }
            Session session = (Session) paymentViewModel.getSession().getValue();
            if (session != null) {
                OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener = this.onPaymentCheckoutNavigationListener;
                if (onPaymentCheckoutNavigationListener == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                    onPaymentCheckoutNavigationListener = null;
                }
                OnPaymentCheckoutNavigationListener.DefaultImpls.onLaunchCreditFragmentFromCheckOut$default(onPaymentCheckoutNavigationListener, session, null, 2, null);
                return;
            }
            return;
        }
        PaymentViewModel paymentViewModel2 = this.viewModel;
        if (paymentViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel2 = null;
        }
        Session session2 = (Session) paymentViewModel2.getSession().getValue();
        if (session2 != null) {
            AddCreditCardActivity.Companion companion = AddCreditCardActivity.INSTANCE;
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext()");
            startActivityForResult(companion.createAddCreditCardIntent(contextRequireContext, session2), 626, (Bundle) null);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public final void openPreSelectedStoredValueCard$dpay_ui_release(CardTypeEnum cardType, boolean lock) throws UninitializedPropertyAccessException {
        CardTypeEnum cardTypeEnum;
        boolean z;
        Map<String, String> map;
        Intrinsics.checkNotNullParameter(cardType, "cardType");
        PaymentViewModel paymentViewModel = this.viewModel;
        OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener = null;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel = null;
        }
        List list = (List) paymentViewModel.getDisplayStoredValue().getValue();
        if (list == null) {
            return;
        }
        PaymentViewModel paymentViewModel2 = this.viewModel;
        if (paymentViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel2 = null;
        }
        PaymentViewModel paymentViewModel3 = this.viewModel;
        if (paymentViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel3 = null;
        }
        if (!DisplayCardExtensionsKt.hasNotExceededMaxNumberOfSVCards(paymentViewModel2, list, paymentViewModel3.getCardCountLimit())) {
            return;
        }
        if (this.isNestedFlow) {
            OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener2 = this.onPaymentCheckoutNavigationListener;
            if (onPaymentCheckoutNavigationListener2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                onPaymentCheckoutNavigationListener2 = null;
            }
            Map<String, String> map2 = this.images;
            if (map2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("images");
                map2 = null;
            }
            onPaymentCheckoutNavigationListener2.onLaunchStoredValueFragment(map2);
            Map<String, String> map3 = this.analyticsContextMap;
            PaymentsAnalyticsEvent paymentsAnalyticsEvent = PaymentsAnalyticsEvent.disneycardadd;
            OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener3 = this.onPaymentCheckoutNavigationListener;
            if (onPaymentCheckoutNavigationListener3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
            } else {
                onPaymentCheckoutNavigationListener = onPaymentCheckoutNavigationListener3;
            }
            PaymentsAnalyticsExtensionsKt.trackActionPaymentFragment(map3, paymentsAnalyticsEvent, onPaymentCheckoutNavigationListener);
            return;
        }
        Map<String, String> map4 = this.analyticsContextMap;
        PaymentsAnalyticsEvent paymentsAnalyticsEvent2 = PaymentsAnalyticsEvent.disneycardadd;
        OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener4 = this.onPaymentCheckoutNavigationListener;
        if (onPaymentCheckoutNavigationListener4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
            onPaymentCheckoutNavigationListener4 = null;
        }
        PaymentsAnalyticsExtensionsKt.trackActionPaymentFragment(map4, paymentsAnalyticsEvent2, onPaymentCheckoutNavigationListener4);
        try {
            AddStoredValueActivity.Companion companion = AddStoredValueActivity.INSTANCE;
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext()");
            Map<String, String> map5 = this.images;
            if (map5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("images");
                map5 = null;
            }
            cardTypeEnum = cardType;
            z = lock;
            try {
                startActivityForResult(companion.createPreSelectedStoredValueIntent(contextRequireContext, map5, this.analyticsService, cardTypeEnum, z), 2319, (Bundle) null);
            } catch (Exception unused) {
                AddStoredValueActivity.Companion companion2 = AddStoredValueActivity.INSTANCE;
                Context contextRequireContext2 = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext()");
                Map<String, String> map6 = this.images;
                if (map6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("images");
                    map = null;
                } else {
                    map = map6;
                }
                startActivityForResult(companion2.createPreSelectedStoredValueIntent(contextRequireContext2, map, null, cardTypeEnum, z), 2319, (Bundle) null);
            }
        } catch (Exception unused2) {
            cardTypeEnum = cardType;
            z = lock;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    private final void openAddStoredValueCard() throws UninitializedPropertyAccessException {
        OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener = null;
        if (this.isNestedFlow) {
            OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener2 = this.onPaymentCheckoutNavigationListener;
            if (onPaymentCheckoutNavigationListener2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                onPaymentCheckoutNavigationListener2 = null;
            }
            Map<String, String> map = this.images;
            if (map == null) {
                Intrinsics.throwUninitializedPropertyAccessException("images");
                map = null;
            }
            onPaymentCheckoutNavigationListener2.onLaunchStoredValueFragment(map);
            Map<String, String> map2 = this.analyticsContextMap;
            PaymentsAnalyticsEvent paymentsAnalyticsEvent = PaymentsAnalyticsEvent.disneycardadd;
            OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener3 = this.onPaymentCheckoutNavigationListener;
            if (onPaymentCheckoutNavigationListener3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
            } else {
                onPaymentCheckoutNavigationListener = onPaymentCheckoutNavigationListener3;
            }
            PaymentsAnalyticsExtensionsKt.trackActionPaymentFragment(map2, paymentsAnalyticsEvent, onPaymentCheckoutNavigationListener);
            return;
        }
        Map<String, String> map3 = this.analyticsContextMap;
        PaymentsAnalyticsEvent paymentsAnalyticsEvent2 = PaymentsAnalyticsEvent.disneycardadd;
        OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener4 = this.onPaymentCheckoutNavigationListener;
        if (onPaymentCheckoutNavigationListener4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
            onPaymentCheckoutNavigationListener4 = null;
        }
        PaymentsAnalyticsExtensionsKt.trackActionPaymentFragment(map3, paymentsAnalyticsEvent2, onPaymentCheckoutNavigationListener4);
        AddStoredValueActivity.Companion companion = AddStoredValueActivity.INSTANCE;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext()");
        Map<String, String> map4 = this.images;
        if (map4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("images");
            map4 = null;
        }
        startActivityForResult(companion.createAddStoredValueIntent(contextRequireContext, map4, this.analyticsService), 2319, (Bundle) null);
    }

    /* JADX INFO: compiled from: PaymentCheckoutFragment.kt */
    @Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&J\b\u0010\b\u001a\u00020\u0003H&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH&J\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u0005H&J,\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\u0005H&J\u001c\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u000bH&J\u001c\u0010\u0019\u001a\u00020\u00032\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001c0\u001bH&J \u0010\u001d\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u00052\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001eH&J\u001a\u0010 \u001a\u00020\u00032\u0006\u0010!\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H&J\u0010\u0010\"\u001a\u00020\u00032\u0006\u0010#\u001a\u00020$H\u0016J$\u0010%\u001a\u00020\u00032\u0006\u0010#\u001a\u00020$2\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001c0\u001bH\u0016¨\u0006'"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/PaymentCheckoutFragment$OnPaymentCheckoutNavigationListener;", "Lcom/disney/wdpro/paymentsui/utils/DpayListener;", "canUseNavLink", "", "isAvailable", "", "cardTypeToPreSelect", "Lcom/disney/wdpro/payments/models/enums/CardTypeEnum;", "navigateToWalletFragment", "onAppliedAmountChange", "card", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "onCanModifyAmount", "ready", "onCardsProcessed", "processed", "cards", "Lcom/disney/wdpro/payments/models/ProcessedCards;", "error", "", "canRetry", "onLaunchCreditFragmentFromCheckOut", "session", "Lcom/disney/wdpro/payments/models/Session;", "displayCard", "onLaunchStoredValueFragment", "images", "", "", "onReadyToProcess", "", "Lcom/disney/wdpro/paymentsui/model/BasicCardDetails;", "onSessionLoaded", "loaded", "onUserEvent", "event", "Lcom/disney/wdpro/paymentsui/constants/PaymentsAnalyticsEvent;", "trackAction", "contextMap", "dpay-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public interface OnPaymentCheckoutNavigationListener extends DpayListener {
        void canUseNavLink(boolean isAvailable, CardTypeEnum cardTypeToPreSelect);

        void navigateToWalletFragment();

        void onAppliedAmountChange(DisplayCard card);

        void onCanModifyAmount(boolean ready);

        void onCardsProcessed(boolean processed, ProcessedCards cards, Throwable error, boolean canRetry);

        void onLaunchCreditFragmentFromCheckOut(Session session, DisplayCard displayCard);

        void onLaunchStoredValueFragment(Map<String, String> images);

        void onReadyToProcess(boolean ready, List<BasicCardDetails> cards);

        void onSessionLoaded(boolean loaded, Throwable error);

        void onUserEvent(PaymentsAnalyticsEvent event);

        void trackAction(PaymentsAnalyticsEvent event, Map<String, String> contextMap);

        /* JADX INFO: compiled from: PaymentCheckoutFragment.kt */
        @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
        public static final class DefaultImpls {
            public static /* synthetic */ void onLaunchCreditFragmentFromCheckOut$default(OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener, Session session, DisplayCard displayCard, int i, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onLaunchCreditFragmentFromCheckOut");
                }
                if ((i & 2) != 0) {
                    displayCard = null;
                }
                onPaymentCheckoutNavigationListener.onLaunchCreditFragmentFromCheckOut(session, displayCard);
            }
        }
    }

    /* JADX INFO: compiled from: PaymentCheckoutFragment.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\\\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00062\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011H\u0007¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/PaymentCheckoutFragment$Companion;", "", "()V", "newInstance", "Lcom/disney/wdpro/paymentsui/fragments/PaymentCheckoutFragment;", "sessionToken", "", "paymentClient", "authToken", "hmac", "useLoader", "", "displayAsNested", "displayStyle", "Lcom/disney/wdpro/paymentsui/constants/PaymentDisplayType;", "hmacVersion", "analyticsService", "Ljava/lang/Class;", "Lcom/disney/wdpro/paymentsui/service/DpayAnalyticsService;", "dpay-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        @JvmOverloads
        public final PaymentCheckoutFragment newInstance(String sessionToken, String paymentClient, String authToken, String hmac, boolean useLoader, boolean displayAsNested, PaymentDisplayType displayStyle, String hmacVersion, Class<DpayAnalyticsService> analyticsService) {
            Intrinsics.checkNotNullParameter(sessionToken, "sessionToken");
            Intrinsics.checkNotNullParameter(paymentClient, "paymentClient");
            Intrinsics.checkNotNullParameter(authToken, "authToken");
            Intrinsics.checkNotNullParameter(hmac, "hmac");
            Intrinsics.checkNotNullParameter(displayStyle, "displayStyle");
            Intrinsics.checkNotNullParameter(hmacVersion, "hmacVersion");
            PaymentCheckoutFragment paymentCheckoutFragment = new PaymentCheckoutFragment();
            Bundle bundle = new Bundle();
            bundle.putString("token", sessionToken);
            bundle.putString("clientId", paymentClient);
            bundle.putString("authToken", authToken);
            bundle.putString("hmacToken", hmac);
            bundle.putBoolean("useLoader", useLoader);
            bundle.putBoolean("displayAsNested", displayAsNested);
            bundle.putSerializable("displayStlye", displayStyle);
            bundle.putString("hmacVersion", hmacVersion);
            bundle.putSerializable("clientInterface", analyticsService);
            paymentCheckoutFragment.setArguments(bundle);
            return paymentCheckoutFragment;
        }
    }
}
