package com.disney.wdpro.paymentsui.fragments;

import android.content.Context;
import android.content.Intent;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.Html;
import android.text.InputFilter;
import android.text.method.LinkMovementMethod;
import android.text.method.PasswordTransformationMethod;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.disney.wdpro.payments.models.Address;
import com.disney.wdpro.payments.models.CardDetails;
import com.disney.wdpro.payments.models.Content;
import com.disney.wdpro.payments.models.FraudParameter;
import com.disney.wdpro.payments.models.Guest;
import com.disney.wdpro.payments.models.Session;
import com.disney.wdpro.payments.models.SubContent.ContentCopyData;
import com.disney.wdpro.payments.models.enums.CardTypeEnum;
import com.disney.wdpro.payments.models.enums.IssuerNameEnum;
import com.disney.wdpro.paymentsui.constants.PaymentsAnalyticsEvent;
import com.disney.wdpro.paymentsui.constants.PaymentsAnalyticsEventKt;
import com.disney.wdpro.paymentsui.constants.PaymentsConstants;
import com.disney.wdpro.paymentsui.model.DisplayCard;
import com.disney.wdpro.paymentsui.utils.CardHelperKt;
import com.disney.wdpro.paymentsui.utils.CardValidator;
import com.disney.wdpro.paymentsui.utils.ContentCopyHelperKt;
import com.disney.wdpro.paymentsui.utils.DpayAlertDialog;
import com.disney.wdpro.paymentsui.utils.DpayLayoutExtensionsKt;
import com.disney.wdpro.paymentsui.utils.DpayListener;
import com.disney.wdpro.paymentsui.utils.EditTextExtensionsKt;
import com.disney.wdpro.paymentsui.utils.ErrorExentionsKt;
import com.disney.wdpro.paymentsui.utils.EventObserver;
import com.disney.wdpro.paymentsui.utils.ImageDownloaderUtilKt;
import com.disney.wdpro.paymentsui.utils.PaymentCopyTextKt;
import com.disney.wdpro.paymentsui.utils.PaymentsAnalyticsExtensionsKt;
import com.disney.wdpro.paymentsui.utils.TextViewExtensionsKt;
import com.disney.wdpro.paymentsui.view.input.ShopDisneyContentAwareTextField;
import com.disney.wdpro.paymentsui.view.input.ShopDisneyFloatLabelTextField;
import com.disney.wdpro.paymentsui.viewmodel.CreditCardEntryViewModel;
import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModel;
import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModelFactory;
import com.microblink.blinkcard.entities.Entity;
import com.microblink.blinkcard.entities.recognizers.Recognizer;
import com.microblink.blinkcard.entities.recognizers.RecognizerBundle;
import com.microblink.blinkcard.entities.recognizers.blinkcard.BlinkCardRecognizer;
import com.microblink.blinkcard.intent.BaseIntentTransferable;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.IOException;
import java.io.Serializable;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000Ç\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\b\t*\u0001r\u0018\u0000 x2\u00020\u0001:\u0002xyB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u000e\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000e\u0010\u0003J\u000f\u0010\u000f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000f\u0010\u0003J\u0013\u0010\u0011\u001a\u00020\u0007*\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0013\u0010\u0003J\u000f\u0010\u0014\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0014\u0010\u0003J\u000f\u0010\u0015\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0015\u0010\u0003J\u000f\u0010\u0016\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0016\u0010\u0003J\u000f\u0010\u0017\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0017\u0010\u0003J\u000f\u0010\u0018\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0018\u0010\u0003J\u0017\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\u00020\u00072\u0006\u0010%\u001a\u00020!H\u0002¢\u0006\u0004\b&\u0010$J\u000f\u0010'\u001a\u00020!H\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u0007H\u0016¢\u0006\u0004\b)\u0010\u0003J-\u00101\u001a\u0004\u0018\u0001002\u0006\u0010+\u001a\u00020*2\b\u0010-\u001a\u0004\u0018\u00010,2\b\u0010/\u001a\u0004\u0018\u00010.H\u0016¢\u0006\u0004\b1\u00102J\u0019\u00103\u001a\u00020\u00072\b\u0010/\u001a\u0004\u0018\u00010.H\u0016¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\u0007H\u0016¢\u0006\u0004\b5\u0010\u0003J\u000f\u00106\u001a\u00020\u0007H\u0016¢\u0006\u0004\b6\u0010\u0003J\r\u00107\u001a\u00020\u0007¢\u0006\u0004\b7\u0010\u0003J)\u0010=\u001a\u00020\u00072\u0006\u00109\u001a\u0002082\u0006\u0010:\u001a\u0002082\b\u0010<\u001a\u0004\u0018\u00010;H\u0016¢\u0006\u0004\b=\u0010>R\u0018\u0010?\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u0016\u0010A\u001a\u0002088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u0018\u0010D\u001a\u0004\u0018\u00010C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\u0016\u0010G\u001a\u00020F8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bG\u0010HR\u0016\u0010J\u001a\u00020I8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bJ\u0010KR\u0016\u0010M\u001a\u00020L8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bM\u0010NR\u0016\u0010P\u001a\u00020O8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bP\u0010QR\u0016\u0010S\u001a\u00020R8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bS\u0010TR\u0016\u0010V\u001a\u00020U8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bV\u0010WR\u0016\u0010Y\u001a\u00020X8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bY\u0010ZR\"\u0010\\\u001a\u00020[8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_\"\u0004\b`\u0010aR\"\u0010c\u001a\u00020b8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bc\u0010d\u001a\u0004\be\u0010f\"\u0004\bg\u0010hR\u0016\u0010i\u001a\u00020C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010jR\u0016\u0010k\u001a\u00020C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010jR\u0016\u0010l\u001a\u00020C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bl\u0010jR\u0016\u0010m\u001a\u00020C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010jR\u0016\u0010n\u001a\u00020C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010jR\u0016\u0010o\u001a\u00020C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bo\u0010jR\u0018\u0010p\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bp\u0010qR\u0014\u0010s\u001a\u00020r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bs\u0010tR\u0016\u0010w\u001a\u0004\u0018\u00010\u00108BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bu\u0010v¨\u0006z"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/AddEditCreditCompactFragment;", "Lcom/disney/wdpro/commons/f;", "<init>", "()V", "", "Lcom/disney/wdpro/payments/models/FraudParameter;", "newParameters", "", "updateWalletViewModel", "([Lcom/disney/wdpro/payments/models/FraudParameter;)V", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "card", "addCreditCard", "(Lcom/disney/wdpro/paymentsui/model/DisplayCard;)V", "initializeCreditCardEntryViewModel", "inject", "Lrm/h;", "applyPaymentCopyStaticTextsCompact", "(Lrm/h;)V", "setUpView", "checkMicroBlinkCompat", "populateData", "launchMicroBlinkActivity", "removeCreditCard", "checkYearAndMonthValidity", "Lcom/disney/wdpro/paymentsui/view/input/ShopDisneyFloatLabelTextField;", "input", "clearFloatingLabel", "(Lcom/disney/wdpro/paymentsui/view/input/ShopDisneyFloatLabelTextField;)V", "Lcom/disney/wdpro/payments/models/Address;", "address", "updateAddressFields", "(Lcom/disney/wdpro/payments/models/Address;)V", "", "pan", "ccCardTextWatcher", "(Ljava/lang/String;)V", "date", "exprTextWatcher", "getAnalyticsPageName", "()Ljava/lang/String;", "onDestroyView", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onActivityCreated", "(Landroid/os/Bundle;)V", "onDestroy", "onResume", "launchCardIo", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "_binding", "Lrm/h;", "cameraVisibility", "I", "", "enableMicroBlink", "Ljava/lang/Boolean;", "Leg0/b;", "settings", "Leg0/b;", "Lcom/microblink/blinkcard/entities/recognizers/RecognizerBundle;", "mRecognizerBundle", "Lcom/microblink/blinkcard/entities/recognizers/RecognizerBundle;", "Lcom/microblink/blinkcard/entities/recognizers/blinkcard/BlinkCardRecognizer;", "mRecognizer", "Lcom/microblink/blinkcard/entities/recognizers/blinkcard/BlinkCardRecognizer;", "Lcom/disney/wdpro/paymentsui/fragments/AddEditCreditCompactFragment$OnPaymentAddEditCreditNavigationListener;", "onPaymentAddEditCreditNavigationListener", "Lcom/disney/wdpro/paymentsui/fragments/AddEditCreditCompactFragment$OnPaymentAddEditCreditNavigationListener;", "Lcom/disney/wdpro/paymentsui/viewmodel/CreditCardEntryViewModel;", "creditCardEntryViewModel", "Lcom/disney/wdpro/paymentsui/viewmodel/CreditCardEntryViewModel;", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel;", PaymentsConstants.EXTRA_PAY_VIEWM, "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel;", "Lcom/disney/wdpro/paymentsui/utils/DpayAlertDialog;", "navigationWarning", "Lcom/disney/wdpro/paymentsui/utils/DpayAlertDialog;", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "payViewModelFactory", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "getPayViewModelFactory", "()Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "setPayViewModelFactory", "(Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;)V", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "keyDel", "Z", "dateKeyDel", "removingSpace", "removingSlash", "inLineView", "initialized", "tempCard", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "com/disney/wdpro/paymentsui/fragments/AddEditCreditCompactFragment$nameFilter$1", "nameFilter", "Lcom/disney/wdpro/paymentsui/fragments/AddEditCreditCompactFragment$nameFilter$1;", "getBinding", "()Lrm/h;", "binding", "Companion", "OnPaymentAddEditCreditNavigationListener", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nAddEditCreditCompactFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AddEditCreditCompactFragment.kt\ncom/disney/wdpro/paymentsui/fragments/AddEditCreditCompactFragment\n+ 2 FragmentUtils.kt\ncom/disney/wdpro/paymentsui/utils/FragmentUtilsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1021:1\n25#2,11:1022\n52#2:1033\n52#2:1034\n1#3:1035\n*S KotlinDebug\n*F\n+ 1 AddEditCreditCompactFragment.kt\ncom/disney/wdpro/paymentsui/fragments/AddEditCreditCompactFragment\n*L\n224#1:1022,11\n225#1:1033\n226#1:1034\n*E\n"})
public final class AddEditCreditCompactFragment extends com.disney.wdpro.commons.f {

    @NotNull
    private static final String CARD_TO_EDIT_KEY = "CARD_TO_EDIT_KEY";

    @NotNull
    private static final String CUSTOM_TITLE_KEY = "CUSTOM_TITLE_KEY";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String PENDING_NEW_REWARDS_CARD_KEY = "PENDING_NEW_REWARDS_CARD_KEY";

    @Nullable
    private rm.h _binding;
    private int cameraVisibility;
    private CreditCardEntryViewModel creditCardEntryViewModel;
    private boolean dateKeyDel;

    @Nullable
    private Boolean enableMicroBlink;
    private boolean inLineView;
    private boolean initialized;
    private boolean keyDel;
    private BlinkCardRecognizer mRecognizer;
    private RecognizerBundle mRecognizerBundle;

    @NotNull
    private final AddEditCreditCompactFragment$nameFilter$1 nameFilter = new com.disney.wdpro.support.input.filter.d() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCompactFragment$nameFilter$1
        protected boolean isCharAllowed(char c) {
            return Character.isLetter(c) || c == ' ' || c == '\'' || c == '-';
        }
    };
    private DpayAlertDialog navigationWarning;
    private OnPaymentAddEditCreditNavigationListener onPaymentAddEditCreditNavigationListener;

    @Inject
    public PaymentViewModelFactory payViewModelFactory;
    private PaymentViewModel paymentViewModel;
    private boolean removingSlash;
    private boolean removingSpace;
    private eg0.b settings;

    @Nullable
    private DisplayCard tempCard;

    @Inject
    public androidx.lifecycle.u1.c viewModelFactory;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/AddEditCreditCompactFragment$Companion;", "", "<init>", "()V", AddEditCreditCompactFragment.CARD_TO_EDIT_KEY, "", AddEditCreditCompactFragment.PENDING_NEW_REWARDS_CARD_KEY, AddEditCreditCompactFragment.CUSTOM_TITLE_KEY, "newInstance", "Lcom/disney/wdpro/paymentsui/fragments/AddEditCreditCompactFragment;", "displayCard", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "pendingNewRewardsCard", "title", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ AddEditCreditCompactFragment newInstance$default(Companion companion, DisplayCard displayCard, DisplayCard displayCard2, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                displayCard = null;
            }
            if ((i & 2) != 0) {
                displayCard2 = null;
            }
            if ((i & 4) != 0) {
                str = null;
            }
            return companion.newInstance(displayCard, displayCard2, str);
        }

        @NotNull
        public final AddEditCreditCompactFragment newInstance(@Nullable DisplayCard displayCard, @Nullable DisplayCard pendingNewRewardsCard, @Nullable String title) {
            AddEditCreditCompactFragment addEditCreditCompactFragment = new AddEditCreditCompactFragment();
            Bundle bundle = new Bundle();
            bundle.putSerializable(AddEditCreditCompactFragment.CARD_TO_EDIT_KEY, displayCard);
            bundle.putSerializable(AddEditCreditCompactFragment.PENDING_NEW_REWARDS_CARD_KEY, pendingNewRewardsCard);
            bundle.putString(AddEditCreditCompactFragment.CUSTOM_TITLE_KEY, title);
            addEditCreditCompactFragment.setArguments(bundle);
            return addEditCreditCompactFragment;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0014\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH\u0016J\u0012\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\fH&J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u0003H&J\b\u0010\u0011\u001a\u00020\u0003H&J\b\u0010\u0012\u001a\u00020\u0003H&J\u0010\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J$\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u000f2\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u0019H&J\b\u0010\u001a\u001a\u00020\u0003H\u0016J\b\u0010\u001b\u001a\u00020\u0003H\u0016J\u0010\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u001eH&¨\u0006\u001fÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/AddEditCreditCompactFragment$OnPaymentAddEditCreditNavigationListener;", "Lcom/disney/wdpro/paymentsui/utils/DpayListener;", "onSaveCreditCompact", "", "displayCard", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "onOverrideCreditCompact", "updatePaymentHeader", "title", "", "addNewAddressOrEdit", "address", "Lcom/disney/wdpro/payments/models/Address;", "onUserEvent", "scanCreditCard", "Lcom/disney/wdpro/paymentsui/constants/PaymentsAnalyticsEvent;", "navigateToAddressList", "navigateBack", "doublePopBack", "onLoading", "loading", "", "trackAction", "event", "contextMap", "", "onCameraRequest", "launchWalletConsentFlow", "scrollToInputField", "height", "", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface OnPaymentAddEditCreditNavigationListener extends DpayListener {

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class DefaultImpls {
            @Deprecated
            public static void launchWalletConsentFlow(@NotNull OnPaymentAddEditCreditNavigationListener onPaymentAddEditCreditNavigationListener) {
                OnPaymentAddEditCreditNavigationListener.super.launchWalletConsentFlow();
            }

            @Deprecated
            public static void onCameraRequest(@NotNull OnPaymentAddEditCreditNavigationListener onPaymentAddEditCreditNavigationListener) {
                OnPaymentAddEditCreditNavigationListener.super.onCameraRequest();
            }

            @Deprecated
            public static void onError(@NotNull OnPaymentAddEditCreditNavigationListener onPaymentAddEditCreditNavigationListener, @NotNull String str, @NotNull String str2, @Nullable Throwable th) {
                Intrinsics.checkNotNullParameter(str, "title");
                Intrinsics.checkNotNullParameter(str2, "subtitle");
                OnPaymentAddEditCreditNavigationListener.super.onError(str, str2, th);
            }

            @Deprecated
            public static void onLoading(@NotNull OnPaymentAddEditCreditNavigationListener onPaymentAddEditCreditNavigationListener, boolean z) {
                OnPaymentAddEditCreditNavigationListener.super.onLoading(z);
            }

            @Deprecated
            public static void onUserEvent(@NotNull OnPaymentAddEditCreditNavigationListener onPaymentAddEditCreditNavigationListener, @NotNull PaymentsAnalyticsEvent paymentsAnalyticsEvent) {
                Intrinsics.checkNotNullParameter(paymentsAnalyticsEvent, "scanCreditCard");
                OnPaymentAddEditCreditNavigationListener.super.onUserEvent(paymentsAnalyticsEvent);
            }

            @Deprecated
            public static void updatePaymentHeader(@NotNull OnPaymentAddEditCreditNavigationListener onPaymentAddEditCreditNavigationListener, @NotNull String str) {
                Intrinsics.checkNotNullParameter(str, "title");
                OnPaymentAddEditCreditNavigationListener.super.updatePaymentHeader(str);
            }
        }

        static /* synthetic */ void onOverrideCreditCompact$default(OnPaymentAddEditCreditNavigationListener onPaymentAddEditCreditNavigationListener, DisplayCard displayCard, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onOverrideCreditCompact");
            }
            if ((i & 1) != 0) {
                displayCard = null;
            }
            onPaymentAddEditCreditNavigationListener.onOverrideCreditCompact(displayCard);
        }

        static /* synthetic */ void onSaveCreditCompact$default(OnPaymentAddEditCreditNavigationListener onPaymentAddEditCreditNavigationListener, DisplayCard displayCard, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onSaveCreditCompact");
            }
            if ((i & 1) != 0) {
                displayCard = null;
            }
            onPaymentAddEditCreditNavigationListener.onSaveCreditCompact(displayCard);
        }

        void addNewAddressOrEdit(@Nullable Address address);

        void doublePopBack();

        default void launchWalletConsentFlow() {
        }

        void navigateBack();

        void navigateToAddressList();

        default void onCameraRequest() {
        }

        default void onLoading(boolean loading) {
        }

        void onOverrideCreditCompact(@Nullable DisplayCard displayCard);

        void onSaveCreditCompact(@Nullable DisplayCard displayCard);

        default void onUserEvent(@NotNull PaymentsAnalyticsEvent scanCreditCard) {
            Intrinsics.checkNotNullParameter(scanCreditCard, "scanCreditCard");
        }

        void scrollToInputField(int height);

        void trackAction(@NotNull PaymentsAnalyticsEvent event, @NotNull Map<String, String> contextMap);

        default void updatePaymentHeader(@NotNull String title) {
            Intrinsics.checkNotNullParameter(title, "title");
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.paymentsui.fragments.AddEditCreditCompactFragment$addCreditCard$3, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.paymentsui.fragments.AddEditCreditCompactFragment$addCreditCard$3", f = "AddEditCreditCompactFragment.kt", i = {}, l = {141}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass3 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int label;

        /* JADX INFO: renamed from: com.disney.wdpro.paymentsui.fragments.AddEditCreditCompactFragment$addCreditCard$3$1, reason: invalid class name */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<FraudParameter[], Unit> {
            AnonymousClass1(Object obj) {
                super(1, obj, AddEditCreditCompactFragment.class, "updateWalletViewModel", "updateWalletViewModel([Lcom/disney/wdpro/payments/models/FraudParameter;)V", 0);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((FraudParameter[]) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(FraudParameter[] fraudParameterArr) {
                Intrinsics.checkNotNullParameter(fraudParameterArr, "p0");
                ((AddEditCreditCompactFragment) ((CallableReference) this).receiver).updateWalletViewModel(fraudParameterArr);
            }
        }

        AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AddEditCreditCompactFragment.this.new AnonymousClass3(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CardValidator cardValidator = CardValidator.INSTANCE;
                androidx.lifecycle.x xVarA = androidx.lifecycle.f0.a(AddEditCreditCompactFragment.this);
                PaymentViewModel paymentViewModel = AddEditCreditCompactFragment.this.paymentViewModel;
                if (paymentViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
                    paymentViewModel = null;
                }
                this.label = 1;
                if (cardValidator.provideDeviceInfo(xVarA, paymentViewModel.getSessionToken(), new AnonymousClass1(AddEditCreditCompactFragment.this), new FraudParameter[0], this) == coroutine_suspended) {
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

    private final void addCreditCard(DisplayCard card) {
        Bundle arguments = getArguments();
        OnPaymentAddEditCreditNavigationListener onPaymentAddEditCreditNavigationListener = null;
        Serializable serializable = arguments != null ? arguments.getSerializable(PENDING_NEW_REWARDS_CARD_KEY) : null;
        DisplayCard displayCard = serializable instanceof DisplayCard ? (DisplayCard) serializable : null;
        if (displayCard != null) {
            PaymentViewModel paymentViewModel = this.paymentViewModel;
            if (paymentViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
                paymentViewModel = null;
            }
            paymentViewModel.removeAllRewardsCards();
            PaymentViewModel paymentViewModel2 = this.paymentViewModel;
            if (paymentViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
                paymentViewModel2 = null;
            }
            paymentViewModel2.addStoredValueCard(displayCard);
        }
        boolean z = false;
        if (card.isCardOnFile()) {
            CardDetails details = card.getDetails();
            details.setWalletEdit(true);
            details.setSaveToProfile(true);
            details.setIssuer(card.getIssuer());
            details.setCardDisplayNumber(card.getDisplayNumber());
            String exprDate = card.getDetails().getExprDate();
            Intrinsics.checkNotNullExpressionValue(exprDate, "getExprDate(...)");
            details.setExprDate(StringsKt.replace$default(CardHelperKt.formatExpiryDateCompact(exprDate), "/", "", false, 4, (Object) null));
            this.tempCard = card;
            if (CardValidator.INSTANCE.getFinancialSettingsHelper().isDeviceIDEnabled()) {
                kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass3(null), 3, (Object) null);
                return;
            } else {
                updateWalletViewModel(new FraudParameter[0]);
                return;
            }
        }
        PaymentViewModel paymentViewModel3 = this.paymentViewModel;
        if (paymentViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
            paymentViewModel3 = null;
        }
        if (!paymentViewModel3.isUserLoggedIn()) {
            OnPaymentAddEditCreditNavigationListener onPaymentAddEditCreditNavigationListener2 = this.onPaymentAddEditCreditNavigationListener;
            if (onPaymentAddEditCreditNavigationListener2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
            } else {
                onPaymentAddEditCreditNavigationListener = onPaymentAddEditCreditNavigationListener2;
            }
            onPaymentAddEditCreditNavigationListener.onSaveCreditCompact(card);
            return;
        }
        if (card.getDetails().isSaveToProfile()) {
            CardDetails details2 = card.getDetails();
            details2.setWalletEdit(false);
            PaymentViewModel paymentViewModel4 = this.paymentViewModel;
            if (paymentViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
                paymentViewModel4 = null;
            }
            List list = (List) paymentViewModel4.getWalletCards().getValue();
            if (list != null && list.size() == 0) {
                z = true;
            }
            details2.setWalletDefault(z);
            details2.setSaveToProfile(true);
            details2.setIssuer(card.getIssuer());
            details2.setCardDisplayNumber(card.getDisplayNumber());
            String exprDate2 = card.getDetails().getExprDate();
            Intrinsics.checkNotNullExpressionValue(exprDate2, "getExprDate(...)");
            details2.setExprDate(StringsKt.replace$default(CardHelperKt.formatExpiryDateCompact(exprDate2), "/", "", false, 4, (Object) null));
            details2.setTerms(CardValidator.INSTANCE.getCurrentTermsObj());
        }
        OnPaymentAddEditCreditNavigationListener onPaymentAddEditCreditNavigationListener3 = this.onPaymentAddEditCreditNavigationListener;
        if (onPaymentAddEditCreditNavigationListener3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
        } else {
            onPaymentAddEditCreditNavigationListener = onPaymentAddEditCreditNavigationListener3;
        }
        onPaymentAddEditCreditNavigationListener.onOverrideCreditCompact(card);
    }

    private final void applyPaymentCopyStaticTextsCompact(rm.h hVar) {
        hVar.cardMergeErrorLabel.setText(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_wallet_merge_error"));
        hVar.addNewAddressText.setText(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_add_new_address"));
        hVar.creditSaveCardToProfile.setText(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_save_to_profile_compact"));
        hVar.creditSaveCardToProfileDisclaimer.setText(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_stored_card_disclaimer"));
        hVar.creditSaveCardToProfileHint.setText(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_save_card_info"));
        hVar.storedCardTandcError.setText(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_stored_card_error"));
        hVar.walletLimitPrompt.setText(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_wallet_limit_error"));
        hVar.creditSavePaymentCard.setText(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_continue_button"));
        hVar.removeCardButton.setText(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_remove_card_label"));
        hVar.walletDeletePrompt.setText(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_item_wallet_card_removable_warning_message"));
        hVar.creditCardNumberField.setLabel(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_card_num_label"));
        hVar.creditCardNumberField.setErrorMessage(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_credit_card_num_error"));
        hVar.expDateField.setLabel(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_exp_date_compact_label"));
        hVar.expDateField.setErrorMessage(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_exp_date_error"));
        hVar.creditSecurityCodeField.setLabel(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_cvv_compact_label"));
        hVar.creditSecurityCodeField.setErrorMessage(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_cvv_error"));
        hVar.cardHolderNameField.setLabel(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_cardholder_possessive_label"));
        hVar.cardHolderNameField.setErrorMessage(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_cardholder_error"));
        hVar.addNewAddressButton.setContentDescription(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_add_new_address_button"));
        hVar.addressSlideRightButton.setContentDescription(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_edit_address_button_content"));
    }

    private final void ccCardTextWatcher(String pan) {
        rm.h hVar = get_binding();
        if (hVar != null) {
            if (this.keyDel) {
                if (this.removingSpace) {
                    return;
                }
                if (StringsKt.endsWith$default(pan, " ", false, 2, (Object) null) || pan.length() == 5 || pan.length() == 10 || pan.length() == 15) {
                    String strSubstring = pan.substring(0, pan.length() - 1);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    hVar.creditCardNumberField.getEditText().setText(strSubstring);
                    hVar.creditCardNumberField.getEditText().setSelection(strSubstring.length());
                }
                this.removingSpace = true;
                this.keyDel = false;
                return;
            }
            if (!StringsKt.endsWith$default(pan, " ", false, 2, (Object) null) && (pan.length() == 4 || pan.length() == 9 || pan.length() == 14)) {
                String str = pan + " ";
                hVar.creditCardNumberField.getEditText().setText(str);
                hVar.creditCardNumberField.getEditText().setSelection(str.length());
                return;
            }
            if (StringsKt.endsWith$default(pan, " ", false, 2, (Object) null) || !(pan.length() == 5 || pan.length() == 10 || pan.length() == 15)) {
                if (pan.length() != 16 || StringsKt.contains$default(pan, " ", false, 2, (Object) null)) {
                    return;
                }
                String strAddSpacesToNumber = CardValidator.INSTANCE.addSpacesToNumber(pan);
                hVar.creditCardNumberField.getEditText().setText(strAddSpacesToNumber);
                hVar.creditCardNumberField.getEditText().setSelection(strAddSpacesToNumber.length());
                return;
            }
            String strSubstring2 = pan.substring(0, pan.length() - 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            String strSubstring3 = pan.substring(pan.length() - 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
            String str2 = strSubstring2 + " " + strSubstring3;
            hVar.creditCardNumberField.getEditText().setText(str2);
            hVar.creditCardNumberField.getEditText().setSelection(str2.length());
        }
    }

    private final void checkMicroBlinkCompat() {
        CardValidator cardValidator = CardValidator.INSTANCE;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        PaymentViewModel paymentViewModel = this.paymentViewModel;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
            paymentViewModel = null;
        }
        Boolean boolValueOf = Boolean.valueOf(cardValidator.checkMicroBlinkCompat(contextRequireContext, paymentViewModel));
        this.enableMicroBlink = boolValueOf;
        this.cameraVisibility = Intrinsics.areEqual(boolValueOf, Boolean.TRUE) ? 0 : 8;
    }

    private final void checkYearAndMonthValidity() {
        rm.h hVar = get_binding();
        if (hVar != null) {
            if (hVar.expDateField.isValid()) {
                CreditCardEntryViewModel creditCardEntryViewModel = this.creditCardEntryViewModel;
                if (creditCardEntryViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                    creditCardEntryViewModel = null;
                }
                if (!creditCardEntryViewModel.checkExpirationDate()) {
                    hVar.expDateField.setErrorMessage(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_exp_date_error"));
                    hVar.expDateField.showNotValid(true);
                    return;
                }
            }
            if (hVar.expDateField.validate()) {
                String text = hVar.expDateField.getText();
                Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
                if (StringsKt.isBlank(text)) {
                    return;
                }
                hVar.expDateField.setErrorMessage(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_four_digit_year_error"));
                hVar.expDateField.displayValidationStatus();
            }
        }
    }

    private final void clearFloatingLabel(ShopDisneyFloatLabelTextField input) {
        boolean zIsEmptyAllowed = input.isEmptyAllowed();
        input.setEmptyAllowed(true);
        input.clearWithoutAnnouncingAccessibilityError();
        input.displayValidationStatus();
        input.setEmptyAllowed(zIsEmptyAllowed);
        input.setHelperText(null);
    }

    private final void exprTextWatcher(String date) {
        rm.h hVar = get_binding();
        if (hVar != null) {
            if (this.dateKeyDel || this.removingSlash) {
                if (this.removingSlash) {
                    return;
                }
                if (StringsKt.endsWith$default(date, "/", false, 2, (Object) null)) {
                    String strSubstring = date.substring(0, date.length() - 1);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    hVar.expDateField.getEditText().setText(strSubstring);
                    try {
                        hVar.expDateField.getEditText().setSelection(strSubstring.length());
                    } catch (IndexOutOfBoundsException unused) {
                        hVar.expDateField.getEditText().setSelection(hVar.expDateField.getEditText().getText().length());
                    }
                }
                this.removingSlash = true;
                this.dateKeyDel = false;
                return;
            }
            if (!StringsKt.endsWith$default(date, "/", false, 2, (Object) null) && date.length() == 2) {
                String str = date + "/";
                hVar.expDateField.getEditText().setText(str);
                hVar.expDateField.getEditText().setSelection(str.length());
                return;
            }
            if (StringsKt.endsWith$default(date, "/", false, 2, (Object) null) || date.length() != 3 || StringsKt.contains$default(date, "/", false, 2, (Object) null)) {
                if (date.length() != 6 || StringsKt.contains$default(date, "/", false, 2, (Object) null)) {
                    return;
                }
                String strAddSlashToDate = CardValidator.INSTANCE.addSlashToDate(date);
                hVar.expDateField.getEditText().setText(strAddSlashToDate);
                hVar.expDateField.getEditText().setSelection(strAddSlashToDate.length());
                return;
            }
            String strSubstring2 = date.substring(0, date.length() - 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            String strSubstring3 = date.substring(date.length() - 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
            String str2 = strSubstring2 + "/" + strSubstring3;
            hVar.expDateField.getEditText().setText(str2);
            hVar.expDateField.getEditText().setSelection(str2.length());
        }
    }

    /* JADX INFO: renamed from: getBinding, reason: from getter */
    private final rm.h get_binding() {
        return this._binding;
    }

    private final void initializeCreditCardEntryViewModel() throws IOException {
        CreditCardEntryViewModel creditCardEntryViewModel = this.creditCardEntryViewModel;
        CreditCardEntryViewModel creditCardEntryViewModel2 = null;
        if (creditCardEntryViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
            creditCardEntryViewModel = null;
        }
        creditCardEntryViewModel.removeCard();
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable(CARD_TO_EDIT_KEY) : null;
        DisplayCard displayCard = serializable instanceof DisplayCard ? (DisplayCard) serializable : null;
        PaymentViewModel paymentViewModel = this.paymentViewModel;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
            paymentViewModel = null;
        }
        Session session = (Session) paymentViewModel.getSession().getValue();
        if (session != null) {
            boolean z = true;
            if (displayCard != null) {
                CreditCardEntryViewModel creditCardEntryViewModel3 = this.creditCardEntryViewModel;
                if (creditCardEntryViewModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                    creditCardEntryViewModel3 = null;
                }
                creditCardEntryViewModel3.setEditMode(true);
                CreditCardEntryViewModel creditCardEntryViewModel4 = this.creditCardEntryViewModel;
                if (creditCardEntryViewModel4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                    creditCardEntryViewModel4 = null;
                }
                Guest user = session.getUser();
                Intrinsics.checkNotNullExpressionValue(user, "getUser(...)");
                creditCardEntryViewModel4.loadData(user, session.getContent(), displayCard);
            } else {
                CreditCardEntryViewModel creditCardEntryViewModel5 = this.creditCardEntryViewModel;
                if (creditCardEntryViewModel5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                    creditCardEntryViewModel5 = null;
                }
                Guest user2 = session.getUser();
                Intrinsics.checkNotNullExpressionValue(user2, "getUser(...)");
                creditCardEntryViewModel5.loadData(user2, session.getContent());
            }
            CreditCardEntryViewModel creditCardEntryViewModel6 = this.creditCardEntryViewModel;
            if (creditCardEntryViewModel6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                creditCardEntryViewModel6 = null;
            }
            CardValidator cardValidator = CardValidator.INSTANCE;
            if (!cardValidator.getFinancialSettingsHelper().getShowCardOnFile() && !cardValidator.getFinancialSettingsHelper().getShowWallet()) {
                z = false;
            }
            creditCardEntryViewModel6.setShowSaveCardOption(z);
            CreditCardEntryViewModel creditCardEntryViewModel7 = this.creditCardEntryViewModel;
            if (creditCardEntryViewModel7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
            } else {
                creditCardEntryViewModel2 = creditCardEntryViewModel7;
            }
            creditCardEntryViewModel2.setShowSecurityCode(cardValidator.getFinancialSettingsHelper().getCvvRequired());
        }
    }

    private final void inject() {
        OnPaymentAddEditCreditNavigationListener parentFragment = getParentFragment();
        if (parentFragment != null) {
            if (!(parentFragment instanceof OnPaymentAddEditCreditNavigationListener)) {
                throw new RuntimeException("Parent fragment must implement " + OnPaymentAddEditCreditNavigationListener.class.getSimpleName());
            }
        } else {
            if (!(requireActivity() instanceof OnPaymentAddEditCreditNavigationListener)) {
                throw new RuntimeException(getContext() + " must implement " + OnPaymentAddEditCreditNavigationListener.class.getSimpleName());
            }
            OnPaymentAddEditCreditNavigationListener onPaymentAddEditCreditNavigationListenerRequireActivity = requireActivity();
            if (onPaymentAddEditCreditNavigationListenerRequireActivity == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.disney.wdpro.paymentsui.fragments.AddEditCreditCompactFragment.OnPaymentAddEditCreditNavigationListener");
            }
            parentFragment = onPaymentAddEditCreditNavigationListenerRequireActivity;
        }
        this.onPaymentAddEditCreditNavigationListener = parentFragment;
        this.creditCardEntryViewModel = (CreditCardEntryViewModel) androidx.lifecycle.v1.f(requireActivity(), getViewModelFactory()).a(CreditCardEntryViewModel.class);
        this.paymentViewModel = (PaymentViewModel) androidx.lifecycle.v1.f(requireActivity(), getPayViewModelFactory()).a(PaymentViewModel.class);
    }

    private final void launchMicroBlinkActivity() {
        this.mRecognizer = new BlinkCardRecognizer();
        BlinkCardRecognizer blinkCardRecognizer = this.mRecognizer;
        eg0.c cVar = null;
        if (blinkCardRecognizer == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecognizer");
            blinkCardRecognizer = null;
        }
        this.mRecognizerBundle = new RecognizerBundle(new Recognizer[]{blinkCardRecognizer});
        RecognizerBundle recognizerBundle = this.mRecognizerBundle;
        if (recognizerBundle == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecognizerBundle");
            recognizerBundle = null;
        }
        eg0.b bVar = new eg0.b(recognizerBundle);
        this.settings = bVar;
        bVar.y(false);
        eg0.b bVar2 = this.settings;
        if (bVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("settings");
            bVar2 = null;
        }
        bVar2.z(false);
        eg0.b bVar3 = this.settings;
        if (bVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("settings");
            bVar3 = null;
        }
        bVar3.x(com.disney.wdpro.k.dpayMicroBlinkStyle);
        eg0.c cVar2 = this.settings;
        if (cVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("settings");
        } else {
            cVar = cVar2;
        }
        eg0.a.a(this, PaymentsConstants.ACTION_MICRO_BLINK_SCAN_CARD, cVar);
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00d5  */
    private final void populateData() {
        int i;
        int i2;
        String saveToProfileSubLabel;
        String saveToProfileDisclaimer;
        String mobileContentByKey;
        Map<String, ?> credit_card;
        final rm.h hVar = get_binding();
        if (hVar != null) {
            CardValidator cardValidator = CardValidator.INSTANCE;
            CreditCardEntryViewModel creditCardEntryViewModel = null;
            if (cardValidator.getWalletLookupError()) {
                TextView textView = hVar.cardMergeErrorLabel;
                ContentCopyData contentCopyData = cardValidator.getContentCopyData();
                textView.setText(contentCopyData != null ? ContentCopyHelperKt.getWalletMergeLabel(contentCopyData, PaymentsConstants.WALLET_INLINE_ERROR) : null);
                hVar.cardMergeErrorLabel.setVisibility(0);
            }
            CreditCardEntryViewModel creditCardEntryViewModel2 = this.creditCardEntryViewModel;
            if (creditCardEntryViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                creditCardEntryViewModel2 = null;
            }
            String securityCode = creditCardEntryViewModel2.getSecurityCode();
            if (securityCode != null) {
                hVar.creditSecurityCodeField.getValidators().clear();
                hVar.creditSecurityCodeField.setText(securityCode);
            }
            CreditCardEntryViewModel creditCardEntryViewModel3 = this.creditCardEntryViewModel;
            if (creditCardEntryViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                creditCardEntryViewModel3 = null;
            }
            String cardHolderName = creditCardEntryViewModel3.getCardHolderName();
            if (cardHolderName != null) {
                hVar.cardHolderNameField.setText(cardHolderName);
            }
            CreditCardEntryViewModel creditCardEntryViewModel4 = this.creditCardEntryViewModel;
            if (creditCardEntryViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                creditCardEntryViewModel4 = null;
            }
            creditCardEntryViewModel4.getSelectedBillingAddress().observe(getViewLifecycleOwner(), new androidx.lifecycle.s0() { // from class: com.disney.wdpro.paymentsui.fragments.b2
                public final void onChanged(Object obj) {
                    AddEditCreditCompactFragment.populateData$lambda$0$2(this.a, (Address) obj);
                }
            });
            ShopDisneyContentAwareTextField shopDisneyContentAwareTextField = hVar.creditCardNumberField;
            if (shopDisneyContentAwareTextField != null) {
                shopDisneyContentAwareTextField.addOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.disney.wdpro.paymentsui.fragments.s2
                    @Override // android.view.View.OnFocusChangeListener
                    public final void onFocusChange(View view, boolean z) {
                        AddEditCreditCompactFragment.populateData$lambda$0$3(hVar, this, view, z);
                    }
                });
            }
            ShopDisneyContentAwareTextField shopDisneyContentAwareTextField2 = hVar.creditSecurityCodeField;
            CreditCardEntryViewModel creditCardEntryViewModel5 = this.creditCardEntryViewModel;
            if (creditCardEntryViewModel5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                creditCardEntryViewModel5 = null;
            }
            if (creditCardEntryViewModel5.getShowSecurityCode()) {
                i = 0;
            } else {
                CreditCardEntryViewModel creditCardEntryViewModel6 = this.creditCardEntryViewModel;
                if (creditCardEntryViewModel6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                    creditCardEntryViewModel6 = null;
                }
                creditCardEntryViewModel6.checkFormValidity$dpay_ui_release();
                i = 8;
            }
            shopDisneyContentAwareTextField2.setVisibility(i);
            hVar.creditSecurityCodeField.addOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.disney.wdpro.paymentsui.fragments.t2
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z) {
                    AddEditCreditCompactFragment.populateData$lambda$0$4(this.a, hVar, view, z);
                }
            });
            LinearLayout linearLayout = hVar.creditCardSaveToProfileLayout;
            CreditCardEntryViewModel creditCardEntryViewModel7 = this.creditCardEntryViewModel;
            if (creditCardEntryViewModel7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                creditCardEntryViewModel7 = null;
            }
            if (creditCardEntryViewModel7.getShowSaveCardOption()) {
                CreditCardEntryViewModel creditCardEntryViewModel8 = this.creditCardEntryViewModel;
                if (creditCardEntryViewModel8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                    creditCardEntryViewModel8 = null;
                }
                if (creditCardEntryViewModel8.getEditMode() && cardValidator.getFinancialSettingsHelper().getShowWallet()) {
                    i2 = 8;
                } else {
                    i2 = 0;
                }
            } else {
                i2 = 8;
            }
            linearLayout.setVisibility(i2);
            hVar.storedCardTandC.setText(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_stored_card_disclaimer"));
            ContentCopyData contentCopyData2 = cardValidator.getContentCopyData();
            Object obj = (contentCopyData2 == null || (credit_card = contentCopyData2.getCREDIT_CARD()) == null) ? null : credit_card.get(PaymentsConstants.STORED_CARD_CHECKBOX_TERMS_LINK);
            CharSequence charSequenceFromHtml = "";
            if ((obj instanceof String ? (String) obj : null) != null) {
                TextView textView2 = hVar.storedCardTandC;
                Intrinsics.checkNotNullExpressionValue(textView2, "storedCardTandC");
                ContentCopyData contentCopyData3 = cardValidator.getContentCopyData();
                TextViewExtensionsKt.setTextWithLearnMoreSupport$default(textView2, (contentCopyData3 == null || (mobileContentByKey = ContentCopyHelperKt.getMobileContentByKey(contentCopyData3, "storedCardDisclaimer")) == null) ? "" : mobileContentByKey, new Function0() { // from class: com.disney.wdpro.paymentsui.fragments.u2
                    public final Object invoke() {
                        return AddEditCreditCompactFragment.populateData$lambda$0$5$0(this.a, hVar);
                    }
                }, false, 4, null);
            }
            TextView textView3 = hVar.creditSaveCardToProfileHint;
            CreditCardEntryViewModel creditCardEntryViewModel9 = this.creditCardEntryViewModel;
            if (creditCardEntryViewModel9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                creditCardEntryViewModel9 = null;
            }
            if (creditCardEntryViewModel9.getEditMode()) {
                saveToProfileSubLabel = "";
            } else {
                saveToProfileSubLabel = cardValidator.getSaveToProfileSubLabel();
                if (saveToProfileSubLabel == null) {
                    saveToProfileSubLabel = PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_save_card_info");
                }
            }
            textView3.setText(saveToProfileSubLabel);
            TextView textView4 = hVar.creditSaveCardToProfileDisclaimer;
            CreditCardEntryViewModel creditCardEntryViewModel10 = this.creditCardEntryViewModel;
            if (creditCardEntryViewModel10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                creditCardEntryViewModel10 = null;
            }
            if (creditCardEntryViewModel10.getEditMode() || (saveToProfileDisclaimer = cardValidator.getSaveToProfileDisclaimer()) == null) {
                saveToProfileDisclaimer = "";
            }
            textView4.setText(saveToProfileDisclaimer);
            String saveToProfileTnC = cardValidator.getSaveToProfileTnC();
            if (saveToProfileTnC != null) {
                TextView textView5 = hVar.creditSaveCardToProfileTnC;
                CreditCardEntryViewModel creditCardEntryViewModel11 = this.creditCardEntryViewModel;
                if (creditCardEntryViewModel11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                    creditCardEntryViewModel11 = null;
                }
                if (!creditCardEntryViewModel11.getEditMode() || !cardValidator.getFinancialSettingsHelper().getShowWallet()) {
                    charSequenceFromHtml = hVar.creditSaveCardToProfile.getVisibility() == 0 ? Html.fromHtml(saveToProfileTnC, 0) : Html.fromHtml(saveToProfileTnC, 0);
                }
                textView5.setText(charSequenceFromHtml);
                textView5.setMovementMethod(LinkMovementMethod.getInstance());
                textView5.setVisibility(hVar.creditSaveCardToProfile.getVisibility());
            }
            CheckBox checkBox = hVar.creditSaveCardToProfile;
            CreditCardEntryViewModel creditCardEntryViewModel12 = this.creditCardEntryViewModel;
            if (creditCardEntryViewModel12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                creditCardEntryViewModel12 = null;
            }
            checkBox.setChecked(creditCardEntryViewModel12.isSaveToProfile());
            hVar.creditSaveCardToProfile.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.disney.wdpro.paymentsui.fragments.v2
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    AddEditCreditCompactFragment.populateData$lambda$0$7(this.a, compoundButton, z);
                }
            });
            PaymentViewModel paymentViewModel = this.paymentViewModel;
            if (paymentViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
                paymentViewModel = null;
            }
            if (CardHelperKt.cannotAddCCToWallet(paymentViewModel) && cardValidator.getFinancialSettingsHelper().getShowWallet()) {
                LinearLayout linearLayout2 = hVar.creditCardSaveToProfileLayout;
                Intrinsics.checkNotNullExpressionValue(linearLayout2, "creditCardSaveToProfileLayout");
                DpayLayoutExtensionsKt.disableAllChildren$default(linearLayout2, false, false, 2, (Object) null);
                hVar.walletLimitPrompt.setVisibility(0);
                hVar.creditSaveCardToProfileDisclaimer.setVisibility(8);
            } else {
                LinearLayout linearLayout3 = hVar.creditCardSaveToProfileLayout;
                Intrinsics.checkNotNullExpressionValue(linearLayout3, "creditCardSaveToProfileLayout");
                DpayLayoutExtensionsKt.disableAllChildren$default(linearLayout3, true, false, 2, (Object) null);
                hVar.walletLimitPrompt.setVisibility(8);
            }
            EditText editText = hVar.cardHolderNameField.getEditText();
            Intrinsics.checkNotNullExpressionValue(editText, "getEditText(...)");
            EditTextExtensionsKt.afterTextChanged(editText, new Function1() { // from class: com.disney.wdpro.paymentsui.fragments.r1
                public final Object invoke(Object obj2) {
                    return AddEditCreditCompactFragment.populateData$lambda$0$8(this.a, (String) obj2);
                }
            });
            EditText editText2 = hVar.creditSecurityCodeField.getEditText();
            Intrinsics.checkNotNullExpressionValue(editText2, "getEditText(...)");
            EditTextExtensionsKt.afterTextChanged(editText2, new Function1() { // from class: com.disney.wdpro.paymentsui.fragments.s1
                public final Object invoke(Object obj2) {
                    return AddEditCreditCompactFragment.populateData$lambda$0$9(this.a, (String) obj2);
                }
            });
            hVar.creditCardNumberField.getEditText().setOnKeyListener(new View.OnKeyListener() { // from class: com.disney.wdpro.paymentsui.fragments.t1
                @Override // android.view.View.OnKeyListener
                public final boolean onKey(View view, int i3, KeyEvent keyEvent) {
                    return AddEditCreditCompactFragment.populateData$lambda$0$10(this.a, view, i3, keyEvent);
                }
            });
            EditText editText3 = hVar.creditCardNumberField.getEditText();
            Intrinsics.checkNotNullExpressionValue(editText3, "getEditText(...)");
            EditTextExtensionsKt.afterTextChanged(editText3, new Function1() { // from class: com.disney.wdpro.paymentsui.fragments.u1
                public final Object invoke(Object obj2) {
                    return AddEditCreditCompactFragment.populateData$lambda$0$11(this.a, (String) obj2);
                }
            });
            hVar.expDateField.getEditText().setOnKeyListener(new View.OnKeyListener() { // from class: com.disney.wdpro.paymentsui.fragments.v1
                @Override // android.view.View.OnKeyListener
                public final boolean onKey(View view, int i3, KeyEvent keyEvent) {
                    return AddEditCreditCompactFragment.populateData$lambda$0$12(this.a, view, i3, keyEvent);
                }
            });
            EditText editText4 = hVar.expDateField.getEditText();
            Intrinsics.checkNotNullExpressionValue(editText4, "getEditText(...)");
            EditTextExtensionsKt.afterTextChanged(editText4, new Function1() { // from class: com.disney.wdpro.paymentsui.fragments.m2
                public final Object invoke(Object obj2) {
                    return AddEditCreditCompactFragment.populateData$lambda$0$13(this.a, hVar, (String) obj2);
                }
            });
            hVar.expDateField.addOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.disney.wdpro.paymentsui.fragments.p2
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z) {
                    AddEditCreditCompactFragment.populateData$lambda$0$14(hVar, this, view, z);
                }
            });
            hVar.creditCardNumberField.getEditText().setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.disney.wdpro.paymentsui.fragments.q2
                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView6, int i3, KeyEvent keyEvent) {
                    return AddEditCreditCompactFragment.populateData$lambda$0$15(hVar, textView6, i3, keyEvent);
                }
            });
            hVar.expDateField.getEditText().setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.disney.wdpro.paymentsui.fragments.r2
                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView6, int i3, KeyEvent keyEvent) {
                    return AddEditCreditCompactFragment.populateData$lambda$0$16(hVar, textView6, i3, keyEvent);
                }
            });
            CreditCardEntryViewModel creditCardEntryViewModel13 = this.creditCardEntryViewModel;
            if (creditCardEntryViewModel13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
            } else {
                creditCardEntryViewModel = creditCardEntryViewModel13;
            }
            String expirationDate = creditCardEntryViewModel.getExpirationDate();
            if (expirationDate != null) {
                hVar.expDateField.setText(cardValidator.addSlashToFourDigitDate(expirationDate));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean populateData$lambda$0$10(AddEditCreditCompactFragment addEditCreditCompactFragment, View view, int i, KeyEvent keyEvent) {
        addEditCreditCompactFragment.keyDel = i == 67;
        addEditCreditCompactFragment.removingSpace = false;
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit populateData$lambda$0$11(AddEditCreditCompactFragment addEditCreditCompactFragment, String str) {
        Intrinsics.checkNotNullParameter(str, "pan");
        addEditCreditCompactFragment.ccCardTextWatcher(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean populateData$lambda$0$12(AddEditCreditCompactFragment addEditCreditCompactFragment, View view, int i, KeyEvent keyEvent) {
        addEditCreditCompactFragment.dateKeyDel = i == 67;
        addEditCreditCompactFragment.removingSlash = false;
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit populateData$lambda$0$13(AddEditCreditCompactFragment addEditCreditCompactFragment, rm.h hVar, String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        addEditCreditCompactFragment.exprTextWatcher(str);
        String text = hVar.expDateField.getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        List listSplit$default = StringsKt.split$default(text, new String[]{"/"}, false, 0, 6, (Object) null);
        CreditCardEntryViewModel creditCardEntryViewModel = null;
        if (listSplit$default.size() > 1) {
            CreditCardEntryViewModel creditCardEntryViewModel2 = addEditCreditCompactFragment.creditCardEntryViewModel;
            if (creditCardEntryViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                creditCardEntryViewModel2 = null;
            }
            creditCardEntryViewModel2.updateExpDate((String) listSplit$default.get(0), (String) listSplit$default.get(1), true);
            addEditCreditCompactFragment.checkYearAndMonthValidity();
        } else {
            CreditCardEntryViewModel creditCardEntryViewModel3 = addEditCreditCompactFragment.creditCardEntryViewModel;
            if (creditCardEntryViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                creditCardEntryViewModel3 = null;
            }
            creditCardEntryViewModel3.updateExpDate((String) listSplit$default.get(0), "", true);
        }
        CreditCardEntryViewModel creditCardEntryViewModel4 = addEditCreditCompactFragment.creditCardEntryViewModel;
        if (creditCardEntryViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
        } else {
            creditCardEntryViewModel = creditCardEntryViewModel4;
        }
        creditCardEntryViewModel.checkFormValidity$dpay_ui_release();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void populateData$lambda$0$14(rm.h hVar, AddEditCreditCompactFragment addEditCreditCompactFragment, View view, boolean z) {
        OnPaymentAddEditCreditNavigationListener onPaymentAddEditCreditNavigationListener = null;
        CreditCardEntryViewModel creditCardEntryViewModel = null;
        if (z) {
            ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextField = hVar.expDateField;
            Intrinsics.checkNotNullExpressionValue(shopDisneyFloatLabelTextField, "expDateField");
            addEditCreditCompactFragment.clearFloatingLabel(shopDisneyFloatLabelTextField);
            OnPaymentAddEditCreditNavigationListener onPaymentAddEditCreditNavigationListener2 = addEditCreditCompactFragment.onPaymentAddEditCreditNavigationListener;
            if (onPaymentAddEditCreditNavigationListener2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
            } else {
                onPaymentAddEditCreditNavigationListener = onPaymentAddEditCreditNavigationListener2;
            }
            onPaymentAddEditCreditNavigationListener.scrollToInputField((int) view.getY());
            return;
        }
        String text = hVar.expDateField.getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        List listSplit$default = StringsKt.split$default(text, new String[]{"/"}, false, 0, 6, (Object) null);
        if (listSplit$default.size() <= 1) {
            hVar.expDateField.setHelperText(PaymentCopyTextKt.paymentCopy((Fragment) addEditCreditCompactFragment, "payment_exp_date_error"));
            hVar.expDateField.showNotValid(true);
            return;
        }
        CreditCardEntryViewModel creditCardEntryViewModel2 = addEditCreditCompactFragment.creditCardEntryViewModel;
        if (creditCardEntryViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
        } else {
            creditCardEntryViewModel = creditCardEntryViewModel2;
        }
        creditCardEntryViewModel.updateExpDate((String) listSplit$default.get(0), (String) listSplit$default.get(1), true);
        if (hVar.expDateField.isValid()) {
            return;
        }
        hVar.expDateField.setHelperText(PaymentCopyTextKt.paymentCopy((Fragment) addEditCreditCompactFragment, "payment_exp_date_error"));
        hVar.expDateField.showNotValid(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean populateData$lambda$0$15(rm.h hVar, TextView textView, int i, KeyEvent keyEvent) {
        if (i != 5) {
            return false;
        }
        hVar.expDateField.getEditText().requestFocus();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean populateData$lambda$0$16(rm.h hVar, TextView textView, int i, KeyEvent keyEvent) {
        if (i != 5) {
            return false;
        }
        hVar.creditSecurityCodeField.getEditText().requestFocus();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void populateData$lambda$0$2(AddEditCreditCompactFragment addEditCreditCompactFragment, Address address) {
        Intrinsics.checkNotNull(address);
        addEditCreditCompactFragment.updateAddressFields(address);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void populateData$lambda$0$3(rm.h hVar, AddEditCreditCompactFragment addEditCreditCompactFragment, View view, boolean z) {
        OnPaymentAddEditCreditNavigationListener onPaymentAddEditCreditNavigationListener = null;
        if (!z) {
            String text = hVar.creditCardNumberField.getText();
            Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
            String strReplace = new Regex("\\s").replace(text, "");
            CreditCardEntryViewModel creditCardEntryViewModel = addEditCreditCompactFragment.creditCardEntryViewModel;
            if (creditCardEntryViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                creditCardEntryViewModel = null;
            }
            CreditCardEntryViewModel.getTokenizedCard$default(creditCardEntryViewModel, strReplace, null, 2, null);
            return;
        }
        com.disney.wdpro.support.util.u.i(hVar.creditCardNumberField.getEditText());
        hVar.creditCardNumberField.clear();
        OnPaymentAddEditCreditNavigationListener onPaymentAddEditCreditNavigationListener2 = addEditCreditCompactFragment.onPaymentAddEditCreditNavigationListener;
        if (onPaymentAddEditCreditNavigationListener2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
        } else {
            onPaymentAddEditCreditNavigationListener = onPaymentAddEditCreditNavigationListener2;
        }
        onPaymentAddEditCreditNavigationListener.scrollToInputField((int) view.getY());
        hVar.creditSecurityCodeField.clear();
        ShopDisneyContentAwareTextField shopDisneyContentAwareTextField = hVar.creditSecurityCodeField;
        Intrinsics.checkNotNullExpressionValue(shopDisneyContentAwareTextField, "creditSecurityCodeField");
        addEditCreditCompactFragment.clearFloatingLabel(shopDisneyContentAwareTextField);
        hVar.cardIssuerImage.setVisibility(8);
        hVar.scanCardImage.setVisibility(addEditCreditCompactFragment.cameraVisibility);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void populateData$lambda$0$4(AddEditCreditCompactFragment addEditCreditCompactFragment, rm.h hVar, View view, boolean z) {
        if (!z) {
            hVar.creditSecurityCodeField.getEditText().setTransformationMethod(new PasswordTransformationMethod());
            return;
        }
        OnPaymentAddEditCreditNavigationListener onPaymentAddEditCreditNavigationListener = addEditCreditCompactFragment.onPaymentAddEditCreditNavigationListener;
        if (onPaymentAddEditCreditNavigationListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
            onPaymentAddEditCreditNavigationListener = null;
        }
        onPaymentAddEditCreditNavigationListener.scrollToInputField((int) view.getY());
        hVar.creditSecurityCodeField.getEditText().setTransformationMethod(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:24:0x006f  */
    /* JADX WARN: Code duplicated, block: B:57:0x00fe  */
    public static final Unit populateData$lambda$0$5$0(AddEditCreditCompactFragment addEditCreditCompactFragment, rm.h hVar) {
        String strPaymentCopy;
        String strTakeLast;
        Map<String, ?> credit_card;
        Map<String, ?> credit_card2;
        CreditCardEntryViewModel creditCardEntryViewModel = addEditCreditCompactFragment.creditCardEntryViewModel;
        if (creditCardEntryViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
            creditCardEntryViewModel = null;
        }
        if (creditCardEntryViewModel.getIssuer().getValue() == null) {
            hVar.storedCardTandcError.setVisibility(0);
        } else {
            CreditCardEntryViewModel creditCardEntryViewModel2 = addEditCreditCompactFragment.creditCardEntryViewModel;
            if (creditCardEntryViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                creditCardEntryViewModel2 = null;
            }
            if (creditCardEntryViewModel2.getEncryptedCardNumber().getValue() == null) {
                hVar.storedCardTandcError.setVisibility(0);
            } else {
                androidx.fragment.app.r rVarRequireActivity = addEditCreditCompactFragment.requireActivity();
                Intrinsics.checkNotNullExpressionValue(rVarRequireActivity, "requireActivity(...)");
                CreditCardEntryViewModel creditCardEntryViewModel3 = addEditCreditCompactFragment.creditCardEntryViewModel;
                if (creditCardEntryViewModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                    creditCardEntryViewModel3 = null;
                }
                IssuerNameEnum issuerNameEnum = (IssuerNameEnum) creditCardEntryViewModel3.getIssuer().getValue();
                CreditCardEntryViewModel creditCardEntryViewModel4 = addEditCreditCompactFragment.creditCardEntryViewModel;
                if (creditCardEntryViewModel4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                    creditCardEntryViewModel4 = null;
                }
                String creditCardIssuer = CardHelperKt.getCreditCardIssuer(issuerNameEnum, (Boolean) creditCardEntryViewModel4.isDisneyVisa().getValue());
                if (creditCardIssuer != null) {
                    Context contextRequireContext = addEditCreditCompactFragment.requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                    strPaymentCopy = PaymentCopyTextKt.paymentCopy(contextRequireContext, creditCardIssuer);
                    if (strPaymentCopy == null) {
                        strPaymentCopy = "";
                    }
                } else {
                    strPaymentCopy = "";
                }
                DpayAlertDialog dpayAlertDialog = new DpayAlertDialog(rVarRequireActivity);
                CardValidator cardValidator = CardValidator.INSTANCE;
                ContentCopyData contentCopyData = cardValidator.getContentCopyData();
                Object obj = (contentCopyData == null || (credit_card2 = contentCopyData.getCREDIT_CARD()) == null) ? null : credit_card2.get(PaymentsConstants.STORED_CARD_CHECKBOX_TERMS_LINK);
                String str = obj instanceof String ? (String) obj : null;
                if (str == null) {
                    str = "";
                }
                String strReplaceFirst = StringsKt.replaceFirst(str, PaymentsConstants.ARG_TWO_REPLACE, strPaymentCopy, true);
                CreditCardEntryViewModel creditCardEntryViewModel5 = addEditCreditCompactFragment.creditCardEntryViewModel;
                if (creditCardEntryViewModel5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                    creditCardEntryViewModel5 = null;
                }
                String str2 = (String) creditCardEntryViewModel5.getEncryptedCardNumber().getValue();
                if (str2 == null || (strTakeLast = StringsKt.takeLast(str2, 4)) == null) {
                    strTakeLast = "";
                }
                String strReplaceFirst2 = StringsKt.replaceFirst(strReplaceFirst, PaymentsConstants.ARG_TWO_REPLACE, strTakeLast, true);
                ContentCopyData contentCopyData2 = cardValidator.getContentCopyData();
                Object obj2 = (contentCopyData2 == null || (credit_card = contentCopyData2.getCREDIT_CARD()) == null) ? null : credit_card.get("storedCardTermsHeader");
                String str3 = obj2 instanceof String ? (String) obj2 : null;
                if (str3 == null) {
                    str3 = "";
                }
                dpayAlertDialog.setTitle(str3);
                dpayAlertDialog.setMessage(strReplaceFirst2);
                dpayAlertDialog.setCancelBtn("");
                dpayAlertDialog.setPositiveBtn(PaymentCopyTextKt.paymentCopy((Context) rVarRequireActivity, "payment_delete_alert_ok_btn"));
                dpayAlertDialog.onClickPositiveBtn(new Function0() { // from class: com.disney.wdpro.paymentsui.fragments.q1
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                });
                dpayAlertDialog.createAlertDialog(false);
                dpayAlertDialog.show();
                addEditCreditCompactFragment.navigationWarning = dpayAlertDialog;
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void populateData$lambda$0$7(AddEditCreditCompactFragment addEditCreditCompactFragment, CompoundButton compoundButton, boolean z) {
        Intrinsics.checkNotNullParameter(compoundButton, "<unused var>");
        CreditCardEntryViewModel creditCardEntryViewModel = addEditCreditCompactFragment.creditCardEntryViewModel;
        OnPaymentAddEditCreditNavigationListener onPaymentAddEditCreditNavigationListener = null;
        if (creditCardEntryViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
            creditCardEntryViewModel = null;
        }
        creditCardEntryViewModel.doSaveToProfile(z);
        if (z) {
            OnPaymentAddEditCreditNavigationListener onPaymentAddEditCreditNavigationListener2 = addEditCreditCompactFragment.onPaymentAddEditCreditNavigationListener;
            if (onPaymentAddEditCreditNavigationListener2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
            } else {
                onPaymentAddEditCreditNavigationListener = onPaymentAddEditCreditNavigationListener2;
            }
            onPaymentAddEditCreditNavigationListener.trackAction(PaymentsAnalyticsEvent.saveToProfileSelected, MapsKt.emptyMap());
            return;
        }
        OnPaymentAddEditCreditNavigationListener onPaymentAddEditCreditNavigationListener3 = addEditCreditCompactFragment.onPaymentAddEditCreditNavigationListener;
        if (onPaymentAddEditCreditNavigationListener3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
        } else {
            onPaymentAddEditCreditNavigationListener = onPaymentAddEditCreditNavigationListener3;
        }
        onPaymentAddEditCreditNavigationListener.trackAction(PaymentsAnalyticsEvent.saveToProfileDeselected, MapsKt.emptyMap());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit populateData$lambda$0$8(AddEditCreditCompactFragment addEditCreditCompactFragment, String str) {
        Intrinsics.checkNotNullParameter(str, "cardHolderName");
        CreditCardEntryViewModel creditCardEntryViewModel = addEditCreditCompactFragment.creditCardEntryViewModel;
        if (creditCardEntryViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
            creditCardEntryViewModel = null;
        }
        creditCardEntryViewModel.updateCardHolderName(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit populateData$lambda$0$9(AddEditCreditCompactFragment addEditCreditCompactFragment, String str) {
        Intrinsics.checkNotNullParameter(str, "securityCode");
        CreditCardEntryViewModel creditCardEntryViewModel = addEditCreditCompactFragment.creditCardEntryViewModel;
        if (creditCardEntryViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
            creditCardEntryViewModel = null;
        }
        creditCardEntryViewModel.updateSecurityCode(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void removeCreditCard() {
        CreditCardEntryViewModel creditCardEntryViewModel = this.creditCardEntryViewModel;
        OnPaymentAddEditCreditNavigationListener onPaymentAddEditCreditNavigationListener = null;
        CreditCardEntryViewModel creditCardEntryViewModel2 = null;
        if (creditCardEntryViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
            creditCardEntryViewModel = null;
        }
        if (creditCardEntryViewModel.getIsUserLoggedIn()) {
            CreditCardEntryViewModel creditCardEntryViewModel3 = this.creditCardEntryViewModel;
            if (creditCardEntryViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                creditCardEntryViewModel3 = null;
            }
            if (creditCardEntryViewModel3.getCardOnFile()) {
                PaymentViewModel paymentViewModel = this.paymentViewModel;
                if (paymentViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
                    paymentViewModel = null;
                }
                CreditCardEntryViewModel creditCardEntryViewModel4 = this.creditCardEntryViewModel;
                if (creditCardEntryViewModel4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                } else {
                    creditCardEntryViewModel2 = creditCardEntryViewModel4;
                }
                String cardToken = creditCardEntryViewModel2.getPaymentCard().getCardToken();
                Intrinsics.checkNotNullExpressionValue(cardToken, "getCardToken(...)");
                paymentViewModel.processRemoveWalletCard(cardToken);
                return;
            }
        }
        CreditCardEntryViewModel creditCardEntryViewModel5 = this.creditCardEntryViewModel;
        if (creditCardEntryViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
            creditCardEntryViewModel5 = null;
        }
        creditCardEntryViewModel5.removeCard();
        PaymentViewModel paymentViewModel2 = this.paymentViewModel;
        if (paymentViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
            paymentViewModel2 = null;
        }
        paymentViewModel2.removeCreditCards();
        OnPaymentAddEditCreditNavigationListener onPaymentAddEditCreditNavigationListener2 = this.onPaymentAddEditCreditNavigationListener;
        if (onPaymentAddEditCreditNavigationListener2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
        } else {
            onPaymentAddEditCreditNavigationListener = onPaymentAddEditCreditNavigationListener2;
        }
        onPaymentAddEditCreditNavigationListener.navigateBack();
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0122  */
    /* JADX WARN: Code duplicated, block: B:44:0x0126  */
    /* JADX WARN: Code duplicated, block: B:47:0x0138  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private final void setUpView() {
        CreditCardEntryViewModel creditCardEntryViewModel;
        ContentCopyData contentCopyData;
        String creditContentByKey;
        String walletLogo;
        ImageView imageView;
        final rm.h hVar = get_binding();
        if (hVar != null) {
            applyPaymentCopyStaticTextsCompact(hVar);
            CardValidator cardValidator = CardValidator.INSTANCE;
            ContentCopyData contentCopyData2 = cardValidator.getContentCopyData();
            if (contentCopyData2 != null && (walletLogo = ContentCopyHelperKt.getWalletLogo(contentCopyData2)) != null && cardValidator.getFinancialSettingsHelper().getShowWallet() && (imageView = hVar.walletLogo) != null) {
                ImageDownloaderUtilKt.getIcon(imageView, walletLogo);
            }
            PaymentViewModel paymentViewModel = this.paymentViewModel;
            OnPaymentAddEditCreditNavigationListener onPaymentAddEditCreditNavigationListener = null;
            if (paymentViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
                paymentViewModel = null;
            }
            paymentViewModel.isLoading().observe(getViewLifecycleOwner(), new androidx.lifecycle.s0() { // from class: com.disney.wdpro.paymentsui.fragments.w1
                public final void onChanged(Object obj) {
                    AddEditCreditCompactFragment.setUpView$lambda$0$1(hVar, this, (Boolean) obj);
                }
            });
            PaymentViewModel paymentViewModel2 = this.paymentViewModel;
            if (paymentViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
                paymentViewModel2 = null;
            }
            paymentViewModel2.getOnWalletUpdated().observe(getViewLifecycleOwner(), new EventObserver(new Function1() { // from class: com.disney.wdpro.paymentsui.fragments.f2
                public final Object invoke(Object obj) {
                    return AddEditCreditCompactFragment.setUpView$lambda$0$2(this.a, (Unit) obj);
                }
            }));
            PaymentViewModel paymentViewModel3 = this.paymentViewModel;
            if (paymentViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
                paymentViewModel3 = null;
            }
            paymentViewModel3.getOnWalletUpdateError().observe(getViewLifecycleOwner(), new EventObserver(new Function1() { // from class: com.disney.wdpro.paymentsui.fragments.g2
                public final Object invoke(Object obj) {
                    return AddEditCreditCompactFragment.setUpView$lambda$0$3(this.a, (Throwable) obj);
                }
            }));
            PaymentViewModel paymentViewModel4 = this.paymentViewModel;
            if (paymentViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
                paymentViewModel4 = null;
            }
            paymentViewModel4.getOnRemoveWalletCardProcessed().observe(getViewLifecycleOwner(), new EventObserver(new Function1() { // from class: com.disney.wdpro.paymentsui.fragments.h2
                public final Object invoke(Object obj) {
                    return AddEditCreditCompactFragment.setUpView$lambda$0$4(this.a, (Unit) obj);
                }
            }));
            if (this.inLineView) {
                CreditCardEntryViewModel creditCardEntryViewModel2 = this.creditCardEntryViewModel;
                if (creditCardEntryViewModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                    creditCardEntryViewModel2 = null;
                }
                creditCardEntryViewModel2.getCardToSave().observe(getViewLifecycleOwner(), new androidx.lifecycle.s0() { // from class: com.disney.wdpro.paymentsui.fragments.i2
                    public final void onChanged(Object obj) {
                        AddEditCreditCompactFragment.setUpView$lambda$0$5(this.a, (DisplayCard) obj);
                    }
                });
            }
            final Function1 function1 = new Function1() { // from class: com.disney.wdpro.paymentsui.fragments.j2
                public final Object invoke(Object obj) {
                    return AddEditCreditCompactFragment.setUpView$lambda$0$6(this.a, (View) obj);
                }
            };
            hVar.addNewAddressButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.fragments.k2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    function1.invoke(view);
                }
            });
            hVar.addBillingAddressLayout.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.fragments.l2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    function1.invoke(view);
                }
            });
            hVar.addressSlideRightButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.fragments.n2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    function1.invoke(view);
                }
            });
            hVar.creditSavePaymentCard.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.fragments.o2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AddEditCreditCompactFragment.setUpView$lambda$0$10(this.a, view);
                }
            });
            CreditCardEntryViewModel creditCardEntryViewModel3 = this.creditCardEntryViewModel;
            if (creditCardEntryViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                creditCardEntryViewModel3 = null;
            }
            if (creditCardEntryViewModel3.getEditMode()) {
                CreditCardEntryViewModel creditCardEntryViewModel4 = this.creditCardEntryViewModel;
                if (creditCardEntryViewModel4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                    creditCardEntryViewModel4 = null;
                }
                if (creditCardEntryViewModel4.getPaymentCard().getRemovable().booleanValue()) {
                    hVar.creditCardNumberField.setFocusable(false);
                    hVar.creditCardNumberField.setEnabled(false);
                    TextView textView = hVar.removeCardButton;
                    textView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.fragments.x1
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            this.a.removeCreditCard();
                        }
                    });
                    textView.setVisibility(0);
                } else {
                    creditCardEntryViewModel = this.creditCardEntryViewModel;
                    if (creditCardEntryViewModel == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                        creditCardEntryViewModel = null;
                    }
                    if (!creditCardEntryViewModel.getPaymentCard().getRemovable().booleanValue()) {
                        contentCopyData = cardValidator.getContentCopyData();
                        if (contentCopyData != null) {
                            hVar.walletDeletePrompt.setText(creditContentByKey);
                        }
                        hVar.walletDeletePrompt.setVisibility(0);
                    }
                }
            } else {
                creditCardEntryViewModel = this.creditCardEntryViewModel;
                if (creditCardEntryViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                    creditCardEntryViewModel = null;
                }
                if (!creditCardEntryViewModel.getPaymentCard().getRemovable().booleanValue()) {
                    contentCopyData = cardValidator.getContentCopyData();
                    if (contentCopyData != null && (creditContentByKey = ContentCopyHelperKt.getCreditContentByKey(contentCopyData, PaymentsConstants.DELETE_WALLET_WARNING)) != null) {
                        hVar.walletDeletePrompt.setText(creditContentByKey);
                    }
                    hVar.walletDeletePrompt.setVisibility(0);
                }
            }
            hVar.addCreditCardInputLayout.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.fragments.y1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AddEditCreditCompactFragment.setUpView$lambda$0$13(hVar, view);
                }
            });
            List<com.disney.wdpro.support.input.validation.e> validators = hVar.creditCardNumberField.getValidators();
            CreditCardEntryViewModel creditCardEntryViewModel5 = this.creditCardEntryViewModel;
            if (creditCardEntryViewModel5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                creditCardEntryViewModel5 = null;
            }
            validators.add(creditCardEntryViewModel5.getCreditCardValidator());
            hVar.creditCardNumberField.addFilter(new InputFilter.LengthFilter(19));
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -1);
            layoutParams.topMargin = 5;
            hVar.creditCardNumberField.getEditText().setLayoutParams(layoutParams);
            hVar.creditCardNumberField.getEditText().setTextSize(14.0f);
            hVar.expDateField.getEditText().setTextSize(16.0f);
            hVar.creditSecurityCodeField.getEditText().setImeOptions(6);
            hVar.creditSecurityCodeField.getEditText().setTextSize(14.0f);
            hVar.cardHolderNameField.getEditText().setTextSize(14.0f);
            hVar.cardHolderNameField.getEditText().setImeOptions(6);
            hVar.cardHolderNameField.addFilter((InputFilter) this.nameFilter);
            hVar.cardHolderNameField.addFilter(new InputFilter.LengthFilter(cardValidator.getMaxLengthCardholderName()));
            ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextField = hVar.cardHolderNameField;
            final String errorFromCopy = cardValidator.getErrorFromCopy(PaymentsConstants.CARDHOLDER_NAME, PaymentsConstants.MIN_LENGTH);
            if (errorFromCopy == null) {
                errorFromCopy = PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_cardholder_error");
            }
            shopDisneyFloatLabelTextField.addValidator(new com.disney.wdpro.support.input.validation.a(errorFromCopy) { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCompactFragment$setUpView$1$11
                public boolean validate(String input) {
                    return CardValidator.INSTANCE.validateCardHolderNameMinLength(input);
                }
            });
            ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextField2 = hVar.cardHolderNameField;
            final String errorFromCopy2 = cardValidator.getErrorFromCopy(PaymentsConstants.CARDHOLDER_NAME, PaymentsConstants.MAX_LENGTH);
            if (errorFromCopy2 == null) {
                errorFromCopy2 = PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_cardholder_error");
            }
            shopDisneyFloatLabelTextField2.addValidator(new com.disney.wdpro.support.input.validation.a(errorFromCopy2) { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCompactFragment$setUpView$1$12
                public boolean validate(String input) {
                    return CardValidator.INSTANCE.validateCardHolderNameMaxLength(input);
                }
            });
            ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextField3 = hVar.cardHolderNameField;
            final String errorFromCopy3 = cardValidator.getErrorFromCopy(PaymentsConstants.CARDHOLDER_NAME, PaymentsConstants.PATTERN);
            if (errorFromCopy3 == null) {
                errorFromCopy3 = PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_cardholder_error");
            }
            shopDisneyFloatLabelTextField3.addValidator(new com.disney.wdpro.support.input.validation.a(errorFromCopy3) { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCompactFragment$setUpView$1$13
                public boolean validate(String input) {
                    return CardValidator.INSTANCE.validateCardHolderNameCharacters(input);
                }
            });
            ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextField4 = hVar.cardHolderNameField;
            final String errorFromCopy4 = cardValidator.getErrorFromCopy(PaymentsConstants.CARDHOLDER_NAME, PaymentsConstants.REQUIRED);
            if (errorFromCopy4 == null) {
                errorFromCopy4 = PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_cardholder_error");
            }
            shopDisneyFloatLabelTextField4.addValidator(new com.disney.wdpro.support.input.validation.a(errorFromCopy4) { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCompactFragment$setUpView$1$14
                public boolean validate(String input) {
                    String strReplace$default;
                    return (input == null || (strReplace$default = StringsKt.replace$default(input, " ", "", false, 4, (Object) null)) == null || strReplace$default.length() <= 0) ? false : true;
                }
            });
            hVar.creditSecurityCodeField.getEditText().setTypeface(Typeface.DEFAULT);
            hVar.creditSecurityCodeField.getEditText().setTransformationMethod(new PasswordTransformationMethod());
            hVar.creditSecurityCodeField.getEditText().setInputType(2);
            hVar.creditSecurityCodeField.getEditText().setFilters(new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(4)});
            List<com.disney.wdpro.support.input.validation.e> validators2 = hVar.creditSecurityCodeField.getValidators();
            CreditCardEntryViewModel creditCardEntryViewModel6 = this.creditCardEntryViewModel;
            if (creditCardEntryViewModel6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                creditCardEntryViewModel6 = null;
            }
            validators2.add(creditCardEntryViewModel6.getSecurityCodeValidator());
            hVar.expDateField.getEditText().setFilters(new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(7)});
            ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextField5 = hVar.expDateField;
            final String strPaymentCopy = PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_exp_month_error");
            shopDisneyFloatLabelTextField5.addValidator(new com.disney.wdpro.support.input.validation.a(strPaymentCopy) { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCompactFragment$setUpView$1$15
                public boolean validate(String input) {
                    return CardValidator.INSTANCE.validateMonth(input);
                }
            });
            ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextField6 = hVar.expDateField;
            final String strPaymentCopy2 = PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_four_digit_year_error");
            shopDisneyFloatLabelTextField6.addValidator(new com.disney.wdpro.support.input.validation.a(strPaymentCopy2) { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCompactFragment$setUpView$1$16
                public boolean validate(String input) {
                    boolean z = false;
                    if (input == null) {
                        return false;
                    }
                    int length = input.length();
                    if (4 <= length && length < 7) {
                        z = true;
                    }
                    return !z;
                }
            });
            CreditCardEntryViewModel creditCardEntryViewModel7 = this.creditCardEntryViewModel;
            if (creditCardEntryViewModel7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                creditCardEntryViewModel7 = null;
            }
            creditCardEntryViewModel7.getTokenizeError().observe(getViewLifecycleOwner(), new androidx.lifecycle.s0() { // from class: com.disney.wdpro.paymentsui.fragments.z1
                public final void onChanged(Object obj) {
                    AddEditCreditCompactFragment.setUpView$lambda$0$14(hVar, this, (Throwable) obj);
                }
            });
            CreditCardEntryViewModel creditCardEntryViewModel8 = this.creditCardEntryViewModel;
            if (creditCardEntryViewModel8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                creditCardEntryViewModel8 = null;
            }
            creditCardEntryViewModel8.getEncryptedCardNumber().observe(getViewLifecycleOwner(), new androidx.lifecycle.s0() { // from class: com.disney.wdpro.paymentsui.fragments.a2
                public final void onChanged(Object obj) {
                    AddEditCreditCompactFragment.setUpView$lambda$0$15(hVar, this, (String) obj);
                }
            });
            CreditCardEntryViewModel creditCardEntryViewModel9 = this.creditCardEntryViewModel;
            if (creditCardEntryViewModel9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                creditCardEntryViewModel9 = null;
            }
            creditCardEntryViewModel9.getIssuer().observe(getViewLifecycleOwner(), new androidx.lifecycle.s0() { // from class: com.disney.wdpro.paymentsui.fragments.c2
                public final void onChanged(Object obj) {
                    AddEditCreditCompactFragment.setUpView$lambda$0$16(hVar, this, (IssuerNameEnum) obj);
                }
            });
            CreditCardEntryViewModel creditCardEntryViewModel10 = this.creditCardEntryViewModel;
            if (creditCardEntryViewModel10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                creditCardEntryViewModel10 = null;
            }
            creditCardEntryViewModel10.getReadyToAdd().observe(getViewLifecycleOwner(), new androidx.lifecycle.s0() { // from class: com.disney.wdpro.paymentsui.fragments.d2
                public final void onChanged(Object obj) {
                    AddEditCreditCompactFragment.setUpView$lambda$0$17(hVar, (Boolean) obj);
                }
            });
            ImageView imageView2 = hVar.scanCardImage;
            checkMicroBlinkCompat();
            imageView2.setVisibility(this.cameraVisibility);
            imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.fragments.e2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AddEditCreditCompactFragment.setUpView$lambda$0$18$0(this.a, view);
                }
            });
            Bundle arguments = getArguments();
            String string = arguments != null ? arguments.getString(CUSTOM_TITLE_KEY) : null;
            if (string == null || string.length() == 0) {
                CreditCardEntryViewModel creditCardEntryViewModel11 = this.creditCardEntryViewModel;
                if (creditCardEntryViewModel11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                    creditCardEntryViewModel11 = null;
                }
                string = creditCardEntryViewModel11.getEditMode() ? PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_edit_credit_card_title") : PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_add_a_credit_card_title");
            }
            OnPaymentAddEditCreditNavigationListener onPaymentAddEditCreditNavigationListener2 = this.onPaymentAddEditCreditNavigationListener;
            if (onPaymentAddEditCreditNavigationListener2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
            } else {
                onPaymentAddEditCreditNavigationListener = onPaymentAddEditCreditNavigationListener2;
            }
            onPaymentAddEditCreditNavigationListener.updatePaymentHeader(string);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUpView$lambda$0$1(rm.h hVar, AddEditCreditCompactFragment addEditCreditCompactFragment, Boolean bool) {
        hVar.creditSavePaymentCard.setEnabled(!bool.booleanValue());
        OnPaymentAddEditCreditNavigationListener onPaymentAddEditCreditNavigationListener = addEditCreditCompactFragment.onPaymentAddEditCreditNavigationListener;
        if (onPaymentAddEditCreditNavigationListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
            onPaymentAddEditCreditNavigationListener = null;
        }
        Intrinsics.checkNotNull(bool);
        onPaymentAddEditCreditNavigationListener.onLoading(bool.booleanValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUpView$lambda$0$10(AddEditCreditCompactFragment addEditCreditCompactFragment, View view) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        OnPaymentAddEditCreditNavigationListener onPaymentAddEditCreditNavigationListener = addEditCreditCompactFragment.onPaymentAddEditCreditNavigationListener;
        CreditCardEntryViewModel creditCardEntryViewModel = null;
        if (onPaymentAddEditCreditNavigationListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
            onPaymentAddEditCreditNavigationListener = null;
        }
        CreditCardEntryViewModel creditCardEntryViewModel2 = addEditCreditCompactFragment.creditCardEntryViewModel;
        if (creditCardEntryViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
            creditCardEntryViewModel2 = null;
        }
        PaymentsAnalyticsExtensionsKt.analyticsTrackActionWithSaveToProfileDetails(linkedHashMap, onPaymentAddEditCreditNavigationListener, creditCardEntryViewModel2.isSaveToProfile());
        CreditCardEntryViewModel creditCardEntryViewModel3 = addEditCreditCompactFragment.creditCardEntryViewModel;
        if (creditCardEntryViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
        } else {
            creditCardEntryViewModel = creditCardEntryViewModel3;
        }
        creditCardEntryViewModel.saveCard();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUpView$lambda$0$13(rm.h hVar, View view) {
        hVar.creditCardNumberField.requestFocus();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUpView$lambda$0$14(rm.h hVar, AddEditCreditCompactFragment addEditCreditCompactFragment, Throwable th) {
        if (th != null) {
            hVar.cardIssuerImage.setVisibility(8);
            hVar.scanCardImage.setVisibility(addEditCreditCompactFragment.cameraVisibility);
            CreditCardEntryViewModel creditCardEntryViewModel = addEditCreditCompactFragment.creditCardEntryViewModel;
            OnPaymentAddEditCreditNavigationListener onPaymentAddEditCreditNavigationListener = null;
            if (creditCardEntryViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                creditCardEntryViewModel = null;
            }
            if (!Intrinsics.areEqual(creditCardEntryViewModel.getErrorCodeFromBackend(), PaymentsAnalyticsEventKt.E400)) {
                OnPaymentAddEditCreditNavigationListener onPaymentAddEditCreditNavigationListener2 = addEditCreditCompactFragment.onPaymentAddEditCreditNavigationListener;
                if (onPaymentAddEditCreditNavigationListener2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
                } else {
                    onPaymentAddEditCreditNavigationListener = onPaymentAddEditCreditNavigationListener2;
                }
                onPaymentAddEditCreditNavigationListener.onError("", "", th);
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("ERROR", th);
            ((com.disney.wdpro.commons.f) addEditCreditCompactFragment).crashHelper.recordCustomEvent("Failed to Tokenize CC", "Tokenize failure", linkedHashMap);
            ShopDisneyContentAwareTextField shopDisneyContentAwareTextField = hVar.creditCardNumberField;
            shopDisneyContentAwareTextField.showNotValid(true);
            Context contextRequireContext = addEditCreditCompactFragment.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            shopDisneyContentAwareTextField.setErrorMessage(PaymentCopyTextKt.paymentCopy(contextRequireContext, "payment_credit_card_num_error"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUpView$lambda$0$15(rm.h hVar, AddEditCreditCompactFragment addEditCreditCompactFragment, String str) {
        String strPaymentCopy;
        hVar.storedCardTandcError.setVisibility(8);
        hVar.creditCardNumberField.setText(str);
        CreditCardEntryViewModel creditCardEntryViewModel = addEditCreditCompactFragment.creditCardEntryViewModel;
        CreditCardEntryViewModel creditCardEntryViewModel2 = null;
        if (creditCardEntryViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
            creditCardEntryViewModel = null;
        }
        if (!creditCardEntryViewModel.getEditMode()) {
            PaymentViewModel paymentViewModel = addEditCreditCompactFragment.paymentViewModel;
            if (paymentViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
                paymentViewModel = null;
            }
            CreditCardEntryViewModel creditCardEntryViewModel3 = addEditCreditCompactFragment.creditCardEntryViewModel;
            if (creditCardEntryViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                creditCardEntryViewModel3 = null;
            }
            if (ErrorExentionsKt.isCardInWalletOrOrder(paymentViewModel, creditCardEntryViewModel3)) {
                CreditCardEntryViewModel creditCardEntryViewModel4 = addEditCreditCompactFragment.creditCardEntryViewModel;
                if (creditCardEntryViewModel4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                } else {
                    creditCardEntryViewModel2 = creditCardEntryViewModel4;
                }
                creditCardEntryViewModel2.setDuplicate(true);
                hVar.cardIssuerImage.setVisibility(8);
                ShopDisneyContentAwareTextField shopDisneyContentAwareTextField = hVar.creditCardNumberField;
                ContentCopyData contentCopyData = CardValidator.INSTANCE.getContentCopyData();
                if (contentCopyData == null || (strPaymentCopy = ContentCopyHelperKt.getDuplicateCardLabel(contentCopyData)) == null) {
                    Context contextRequireContext = addEditCreditCompactFragment.requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                    strPaymentCopy = PaymentCopyTextKt.paymentCopy(contextRequireContext, "payment_duplicate_error");
                }
                shopDisneyContentAwareTextField.setErrorMessage(strPaymentCopy);
                shopDisneyContentAwareTextField.showNotValid(true);
                return;
            }
        }
        CreditCardEntryViewModel creditCardEntryViewModel5 = addEditCreditCompactFragment.creditCardEntryViewModel;
        if (creditCardEntryViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
            creditCardEntryViewModel5 = null;
        }
        creditCardEntryViewModel5.setDuplicate(false);
        hVar.creditCardNumberField.setHelperText(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUpView$lambda$0$16(rm.h hVar, AddEditCreditCompactFragment addEditCreditCompactFragment, IssuerNameEnum issuerNameEnum) {
        String str;
        Map<String, ?> validationErrors;
        String str2;
        Map<String, ?> validationErrors2;
        if (issuerNameEnum == null) {
            hVar.cardIssuerImage.setVisibility(8);
            hVar.scanCardImage.setVisibility(addEditCreditCompactFragment.cameraVisibility);
            return;
        }
        String lowerCase = issuerNameEnum.name().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        CardValidator cardValidator = CardValidator.INSTANCE;
        Map<String, String> cardImages = cardValidator.getCardImages("s");
        CreditCardEntryViewModel creditCardEntryViewModel = addEditCreditCompactFragment.creditCardEntryViewModel;
        CreditCardEntryViewModel creditCardEntryViewModel2 = null;
        if (creditCardEntryViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
            creditCardEntryViewModel = null;
        }
        Boolean bool = (Boolean) creditCardEntryViewModel.isDisneyVisa().getValue();
        boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
        if (!Intrinsics.areEqual(lowerCase, PaymentsConstants.VIS)) {
            ImageView imageView = hVar.cardIssuerImage;
            Intrinsics.checkNotNullExpressionValue(imageView, "cardIssuerImage");
            ImageDownloaderUtilKt.getIcon(imageView, cardImages.get(lowerCase));
            hVar.cardIssuerImage.setVisibility(0);
            hVar.scanCardImage.setVisibility(8);
        } else if (Intrinsics.areEqual(lowerCase, PaymentsConstants.VIS)) {
            if (zBooleanValue) {
                ImageView imageView2 = hVar.cardIssuerImage;
                Intrinsics.checkNotNullExpressionValue(imageView2, "cardIssuerImage");
                ImageDownloaderUtilKt.getIcon(imageView2, cardImages.get(PaymentsConstants.DVIS));
            } else {
                ImageView imageView3 = hVar.cardIssuerImage;
                Intrinsics.checkNotNullExpressionValue(imageView3, "cardIssuerImage");
                ImageDownloaderUtilKt.getIcon(imageView3, cardImages.get(PaymentsConstants.VIS));
            }
            hVar.cardIssuerImage.setVisibility(0);
            hVar.scanCardImage.setVisibility(8);
        } else {
            hVar.cardIssuerImage.setVisibility(8);
            hVar.scanCardImage.setVisibility(addEditCreditCompactFragment.cameraVisibility);
        }
        if (issuerNameEnum == IssuerNameEnum.AMX) {
            hVar.creditSecurityCodeField.getEditText().setFilters(new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(4)});
        } else {
            hVar.creditSecurityCodeField.getEditText().setFilters(new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(3)});
        }
        if (zBooleanValue ? cardValidator.validateIssuer(PaymentsConstants.DVIS) : cardValidator.validateIssuer(lowerCase)) {
            CreditCardEntryViewModel creditCardEntryViewModel3 = addEditCreditCompactFragment.creditCardEntryViewModel;
            if (creditCardEntryViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
            } else {
                creditCardEntryViewModel2 = creditCardEntryViewModel3;
            }
            creditCardEntryViewModel2.checkFormValidity$dpay_ui_release();
            return;
        }
        boolean zValidateIssuer = cardValidator.validateIssuer(PaymentsConstants.DVIS);
        int iHowManyIssuersAllowed = cardValidator.getClientSettingsHelper().howManyIssuersAllowed();
        String str3 = "";
        if (zValidateIssuer && iHowManyIssuersAllowed == 1) {
            OnPaymentAddEditCreditNavigationListener onPaymentAddEditCreditNavigationListener = addEditCreditCompactFragment.onPaymentAddEditCreditNavigationListener;
            if (onPaymentAddEditCreditNavigationListener == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
                onPaymentAddEditCreditNavigationListener = null;
            }
            Context contextRequireContext = addEditCreditCompactFragment.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            String strPaymentCopy = PaymentCopyTextKt.paymentCopy(contextRequireContext, "payment_issuer_error");
            ContentCopyData contentCopyData = cardValidator.getContentCopyData();
            Object obj = (contentCopyData == null || (validationErrors2 = contentCopyData.getValidationErrors()) == null) ? null : validationErrors2.get(PaymentsConstants.CARD_NUMBER);
            Map map = obj instanceof Map ? (Map) obj : null;
            if (map != null && (str2 = (String) map.get("issuerNotPermittedDVIS")) != null) {
                str3 = str2;
            }
            onPaymentAddEditCreditNavigationListener.onError(strPaymentCopy, str3, null);
            return;
        }
        OnPaymentAddEditCreditNavigationListener onPaymentAddEditCreditNavigationListener2 = addEditCreditCompactFragment.onPaymentAddEditCreditNavigationListener;
        if (onPaymentAddEditCreditNavigationListener2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
            onPaymentAddEditCreditNavigationListener2 = null;
        }
        Context contextRequireContext2 = addEditCreditCompactFragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
        String strPaymentCopy2 = PaymentCopyTextKt.paymentCopy(contextRequireContext2, "payment_issuer_error");
        ContentCopyData contentCopyData2 = cardValidator.getContentCopyData();
        Object obj2 = (contentCopyData2 == null || (validationErrors = contentCopyData2.getValidationErrors()) == null) ? null : validationErrors.get(PaymentsConstants.CARD_NUMBER);
        Map map2 = obj2 instanceof Map ? (Map) obj2 : null;
        if (map2 != null && (str = (String) map2.get("issuerNotPermitted")) != null) {
            str3 = str;
        }
        onPaymentAddEditCreditNavigationListener2.onError(strPaymentCopy2, str3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUpView$lambda$0$17(rm.h hVar, Boolean bool) {
        if (bool != null) {
            hVar.creditSavePaymentCard.setEnabled(bool.booleanValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUpView$lambda$0$18$0(AddEditCreditCompactFragment addEditCreditCompactFragment, View view) {
        OnPaymentAddEditCreditNavigationListener onPaymentAddEditCreditNavigationListener = addEditCreditCompactFragment.onPaymentAddEditCreditNavigationListener;
        OnPaymentAddEditCreditNavigationListener onPaymentAddEditCreditNavigationListener2 = null;
        if (onPaymentAddEditCreditNavigationListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
            onPaymentAddEditCreditNavigationListener = null;
        }
        onPaymentAddEditCreditNavigationListener.trackAction(PaymentsAnalyticsEvent.AddCard_Scan, MapsKt.emptyMap());
        OnPaymentAddEditCreditNavigationListener onPaymentAddEditCreditNavigationListener3 = addEditCreditCompactFragment.onPaymentAddEditCreditNavigationListener;
        if (onPaymentAddEditCreditNavigationListener3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
        } else {
            onPaymentAddEditCreditNavigationListener2 = onPaymentAddEditCreditNavigationListener3;
        }
        onPaymentAddEditCreditNavigationListener2.onCameraRequest();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setUpView$lambda$0$2(AddEditCreditCompactFragment addEditCreditCompactFragment, Unit unit) {
        Intrinsics.checkNotNullParameter(unit, "it");
        OnPaymentAddEditCreditNavigationListener onPaymentAddEditCreditNavigationListener = addEditCreditCompactFragment.onPaymentAddEditCreditNavigationListener;
        if (onPaymentAddEditCreditNavigationListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
            onPaymentAddEditCreditNavigationListener = null;
        }
        onPaymentAddEditCreditNavigationListener.navigateBack();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setUpView$lambda$0$3(AddEditCreditCompactFragment addEditCreditCompactFragment, Throwable th) {
        Intrinsics.checkNotNullParameter(th, "it");
        OnPaymentAddEditCreditNavigationListener onPaymentAddEditCreditNavigationListener = addEditCreditCompactFragment.onPaymentAddEditCreditNavigationListener;
        if (onPaymentAddEditCreditNavigationListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
            onPaymentAddEditCreditNavigationListener = null;
        }
        onPaymentAddEditCreditNavigationListener.onError(PaymentCopyTextKt.paymentCopy((Fragment) addEditCreditCompactFragment, "payment_failure_to_save"), PaymentCopyTextKt.paymentCopy((Fragment) addEditCreditCompactFragment, "pleaseReviewFields"), th);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setUpView$lambda$0$4(AddEditCreditCompactFragment addEditCreditCompactFragment, Unit unit) {
        Intrinsics.checkNotNullParameter(unit, "it");
        OnPaymentAddEditCreditNavigationListener onPaymentAddEditCreditNavigationListener = addEditCreditCompactFragment.onPaymentAddEditCreditNavigationListener;
        if (onPaymentAddEditCreditNavigationListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
            onPaymentAddEditCreditNavigationListener = null;
        }
        onPaymentAddEditCreditNavigationListener.navigateBack();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUpView$lambda$0$5(AddEditCreditCompactFragment addEditCreditCompactFragment, DisplayCard displayCard) {
        if (displayCard != null) {
            addEditCreditCompactFragment.addCreditCard(displayCard);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:20:0x0046  */
    /* JADX WARN: Code duplicated, block: B:22:0x004a  */
    /* JADX WARN: Code duplicated, block: B:25:0x0052  */
    /* JADX WARN: Code duplicated, block: B:26:0x0056  */
    public static final Unit setUpView$lambda$0$6(AddEditCreditCompactFragment addEditCreditCompactFragment, View view) {
        OnPaymentAddEditCreditNavigationListener onPaymentAddEditCreditNavigationListener;
        CreditCardEntryViewModel creditCardEntryViewModel;
        Intrinsics.checkNotNullParameter(view, "it");
        OnPaymentAddEditCreditNavigationListener onPaymentAddEditCreditNavigationListener2 = addEditCreditCompactFragment.onPaymentAddEditCreditNavigationListener;
        CreditCardEntryViewModel creditCardEntryViewModel2 = null;
        OnPaymentAddEditCreditNavigationListener onPaymentAddEditCreditNavigationListener3 = null;
        if (onPaymentAddEditCreditNavigationListener2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
            onPaymentAddEditCreditNavigationListener2 = null;
        }
        onPaymentAddEditCreditNavigationListener2.trackAction(PaymentsAnalyticsEvent.EditBillingAddress, MapsKt.emptyMap());
        PaymentViewModel paymentViewModel = addEditCreditCompactFragment.paymentViewModel;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
            paymentViewModel = null;
        }
        if (paymentViewModel.isUserLoggedIn()) {
            CreditCardEntryViewModel creditCardEntryViewModel3 = addEditCreditCompactFragment.creditCardEntryViewModel;
            if (creditCardEntryViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                creditCardEntryViewModel3 = null;
            }
            if (creditCardEntryViewModel3.getEditMode()) {
                onPaymentAddEditCreditNavigationListener = addEditCreditCompactFragment.onPaymentAddEditCreditNavigationListener;
                if (onPaymentAddEditCreditNavigationListener == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
                    onPaymentAddEditCreditNavigationListener = null;
                }
                creditCardEntryViewModel = addEditCreditCompactFragment.creditCardEntryViewModel;
                if (creditCardEntryViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                } else {
                    creditCardEntryViewModel2 = creditCardEntryViewModel;
                }
                onPaymentAddEditCreditNavigationListener.addNewAddressOrEdit((Address) creditCardEntryViewModel2.getSelectedBillingAddress().getValue());
            } else {
                OnPaymentAddEditCreditNavigationListener onPaymentAddEditCreditNavigationListener4 = addEditCreditCompactFragment.onPaymentAddEditCreditNavigationListener;
                if (onPaymentAddEditCreditNavigationListener4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
                } else {
                    onPaymentAddEditCreditNavigationListener3 = onPaymentAddEditCreditNavigationListener4;
                }
                onPaymentAddEditCreditNavigationListener3.navigateToAddressList();
            }
        } else {
            onPaymentAddEditCreditNavigationListener = addEditCreditCompactFragment.onPaymentAddEditCreditNavigationListener;
            if (onPaymentAddEditCreditNavigationListener == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
                onPaymentAddEditCreditNavigationListener = null;
            }
            creditCardEntryViewModel = addEditCreditCompactFragment.creditCardEntryViewModel;
            if (creditCardEntryViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
            } else {
                creditCardEntryViewModel2 = creditCardEntryViewModel;
            }
            onPaymentAddEditCreditNavigationListener.addNewAddressOrEdit((Address) creditCardEntryViewModel2.getSelectedBillingAddress().getValue());
        }
        return Unit.INSTANCE;
    }

    private final void updateAddressFields(Address address) {
        rm.h hVar = get_binding();
        if (hVar == null || address.isEmpty()) {
            return;
        }
        hVar.displayBillingAddressLayout.setVisibility(0);
        hVar.addNewAddressButton.setVisibility(8);
        TextView textView = hVar.billingButtonLineOne;
        if (textView != null) {
            textView.setText(address.getAddressLine1());
        }
        TextView textView2 = hVar.billingButtonLineTwo;
        if (textView2 != null) {
            textView2.setText(address.getCity() + ", " + address.getStateProvince() + " " + address.getPostalCode());
        }
        LinearLayout linearLayout = hVar.addBillingAddressLayout;
        if (linearLayout != null) {
            String addressLine1 = address.getAddressLine1();
            if (addressLine1 == null) {
                addressLine1 = "";
            }
            linearLayout.setContentDescription(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_billing_address_content", new Regex("[0-9](?!$)").replace(addressLine1, "$0 "), address.getCity() + ", " + address.getStateProvince() + " " + address.getPostalCode()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateWalletViewModel(FraudParameter[] newParameters) {
        DisplayCard displayCard = this.tempCard;
        if (displayCard != null) {
            PaymentViewModel paymentViewModel = this.paymentViewModel;
            if (paymentViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
                paymentViewModel = null;
            }
            paymentViewModel.updateWalletCard(displayCard, Long.valueOf(CardValidator.INSTANCE.getTtp()), (FraudParameter[]) Arrays.copyOf(newParameters, newParameters.length));
        }
    }

    @NotNull
    public String getAnalyticsPageName() {
        return "ignore";
    }

    @NotNull
    public final PaymentViewModelFactory getPayViewModelFactory() {
        PaymentViewModelFactory paymentViewModelFactory = this.payViewModelFactory;
        if (paymentViewModelFactory != null) {
            return paymentViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("payViewModelFactory");
        return null;
    }

    @NotNull
    public final androidx.lifecycle.u1.c getViewModelFactory() {
        androidx.lifecycle.u1.c cVar = this.viewModelFactory;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public final void launchCardIo() {
        OnPaymentAddEditCreditNavigationListener onPaymentAddEditCreditNavigationListener = this.onPaymentAddEditCreditNavigationListener;
        if (onPaymentAddEditCreditNavigationListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
            onPaymentAddEditCreditNavigationListener = null;
        }
        onPaymentAddEditCreditNavigationListener.trackAction(PaymentsAnalyticsEvent.AddCard_Scan, MapsKt.emptyMap());
        if (this.enableMicroBlink == null) {
            checkMicroBlinkCompat();
        }
        if (Intrinsics.areEqual(this.enableMicroBlink, Boolean.TRUE)) {
            LogInstrumentation.d("MicroBlink", "BlinkCard is supported!");
            launchMicroBlinkActivity();
        }
    }

    public void onActivityCreated(@Nullable Bundle savedInstanceState) throws IOException {
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(savedInstanceState);
        inject();
        this.inLineView = true;
        if (!this.initialized) {
            this.initialized = true;
            initializeCreditCardEntryViewModel();
        }
        setUpView();
        populateData();
        CreditCardEntryViewModel creditCardEntryViewModel = this.creditCardEntryViewModel;
        OnPaymentAddEditCreditNavigationListener onPaymentAddEditCreditNavigationListener = null;
        if (creditCardEntryViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
            creditCardEntryViewModel = null;
        }
        if (creditCardEntryViewModel.getEditMode()) {
            OnPaymentAddEditCreditNavigationListener onPaymentAddEditCreditNavigationListener2 = this.onPaymentAddEditCreditNavigationListener;
            if (onPaymentAddEditCreditNavigationListener2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
                onPaymentAddEditCreditNavigationListener2 = null;
            }
            onPaymentAddEditCreditNavigationListener2.trackAction(PaymentsAnalyticsEvent.checkoutpayment_editcard, MapsKt.emptyMap());
        } else {
            OnPaymentAddEditCreditNavigationListener onPaymentAddEditCreditNavigationListener3 = this.onPaymentAddEditCreditNavigationListener;
            if (onPaymentAddEditCreditNavigationListener3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
                onPaymentAddEditCreditNavigationListener3 = null;
            }
            onPaymentAddEditCreditNavigationListener3.trackAction(PaymentsAnalyticsEvent.checkoutpayment_addcard, MapsKt.emptyMap());
        }
        if (CardValidator.INSTANCE.getShouldShowWalletMerge()) {
            OnPaymentAddEditCreditNavigationListener onPaymentAddEditCreditNavigationListener4 = this.onPaymentAddEditCreditNavigationListener;
            if (onPaymentAddEditCreditNavigationListener4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
            } else {
                onPaymentAddEditCreditNavigationListener = onPaymentAddEditCreditNavigationListener4;
            }
            onPaymentAddEditCreditNavigationListener.launchWalletConsentFlow();
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) throws IOException {
        String strValueOf;
        ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextField;
        EditText editText;
        Session session;
        super/*androidx.fragment.app.Fragment*/.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 303 && resultCode == -1 && data != null) {
            BaseIntentTransferable baseIntentTransferable = this.mRecognizerBundle;
            PaymentViewModel paymentViewModel = null;
            CreditCardEntryViewModel creditCardEntryViewModel = null;
            if (baseIntentTransferable == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRecognizerBundle");
                baseIntentTransferable = null;
            }
            baseIntentTransferable.f(data);
            Entity entity = this.mRecognizer;
            if (entity == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRecognizer");
                entity = null;
            }
            BlinkCardRecognizer.Result resultE = entity.e();
            Intrinsics.checkNotNullExpressionValue(resultE, "getResult(...)");
            BlinkCardRecognizer.Result result = resultE;
            if (result.h() != Recognizer.Result.a.Valid) {
                PaymentViewModel paymentViewModel2 = this.paymentViewModel;
                if (paymentViewModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
                } else {
                    paymentViewModel = paymentViewModel2;
                }
                CardValidator.INSTANCE.sendMicroBlinkErrorLogs(paymentViewModel, result.h().name());
                LogInstrumentation.e("microBlink-result", "Invalid Results: " + result);
                return;
            }
            CardValidator cardValidator = CardValidator.INSTANCE;
            PaymentViewModel paymentViewModel3 = this.paymentViewModel;
            if (paymentViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
                paymentViewModel3 = null;
            }
            cardValidator.sendMicroBlinkLogs(paymentViewModel3, result);
            String strB = result.m().b();
            Intrinsics.checkNotNullExpressionValue(strB, "getOriginalDateString(...)");
            String strAddSlashToFourDigitDate = cardValidator.addSlashToFourDigitDate(strB);
            boolean zValidateExpirationDate = cardValidator.validateExpirationDate(strAddSlashToFourDigitDate);
            String strO = result.o();
            if (strO == null || strO.length() == 0) {
                rm.h hVar = get_binding();
                strValueOf = String.valueOf((hVar == null || (shopDisneyFloatLabelTextField = hVar.cardHolderNameField) == null || (editText = shopDisneyFloatLabelTextField.getEditText()) == null) ? null : editText.getText());
            } else {
                strValueOf = result.o();
            }
            Intrinsics.checkNotNull(strValueOf);
            CardDetails.CardDetailsBuilder cardholderName = new CardDetails.CardDetailsBuilder().setCardholderName(strValueOf);
            if (!zValidateExpirationDate) {
                strAddSlashToFourDigitDate = "";
            }
            CardDetails.CardDetailsBuilder obtainedFromCamera = cardholderName.setExprDate(strAddSlashToFourDigitDate).setSecurityCode(result.l()).setType(CardTypeEnum.CREDIT_CARD).setObtainedFromCamera(true);
            PaymentViewModel paymentViewModel4 = this.paymentViewModel;
            if (paymentViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
                paymentViewModel4 = null;
            }
            androidx.lifecycle.r0<Session> session2 = paymentViewModel4.getSession();
            if (session2 == null || (session = (Session) session2.getValue()) == null) {
                return;
            }
            CreditCardEntryViewModel creditCardEntryViewModel2 = this.creditCardEntryViewModel;
            if (creditCardEntryViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
            } else {
                creditCardEntryViewModel = creditCardEntryViewModel2;
            }
            Guest user = session.getUser();
            Intrinsics.checkNotNullExpressionValue(user, "getUser(...)");
            Content content = session.getContent();
            String strK = result.k();
            Intrinsics.checkNotNullExpressionValue(strK, "getCardNumber(...)");
            String strReplace$default = StringsKt.replace$default(strK, " ", "", false, 4, (Object) null);
            CardDetails cardDetailsBuild = obtainedFromCamera.build();
            Intrinsics.checkNotNullExpressionValue(cardDetailsBuild, "build(...)");
            creditCardEntryViewModel.loadData(user, content, new DisplayCard(strReplace$default, null, cardDetailsBuild, false, false, false, null, null, 0.0d, 0.0d, 0L, null, false, false, false, false, 0.0d, false, false, false, false, 2097136, null));
            populateData();
        }
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        LogInstrumentation.d("AddEditCCFrag", AddEditCreditCompactFragment.class.getName());
        this._binding = rm.h.c(inflater, container, false);
        rm.h hVar = get_binding();
        if (hVar != null) {
            return hVar.b();
        }
        return null;
    }

    public void onDestroy() {
        CardValidator.INSTANCE.setWalletLookupError(false);
        super/*androidx.fragment.app.Fragment*/.onDestroy();
    }

    public void onDestroyView() {
        super.onDestroyView();
        this._binding = null;
    }

    public void onResume() {
        super.onResume();
        populateData();
    }

    public final void setPayViewModelFactory(@NotNull PaymentViewModelFactory paymentViewModelFactory) {
        Intrinsics.checkNotNullParameter(paymentViewModelFactory, "<set-?>");
        this.payViewModelFactory = paymentViewModelFactory;
    }

    public final void setViewModelFactory(@NotNull androidx.lifecycle.u1.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.viewModelFactory = cVar;
    }
}
