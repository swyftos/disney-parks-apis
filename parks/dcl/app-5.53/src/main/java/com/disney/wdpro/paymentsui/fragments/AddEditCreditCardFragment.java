package com.disney.wdpro.paymentsui.fragments;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.graphics.Typeface;
import android.os.Bundle;
import android.telephony.PhoneNumberFormattingTextWatcher;
import android.telephony.PhoneNumberUtils;
import android.text.Editable;
import android.text.Html;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.text.method.LinkMovementMethod;
import android.text.method.PasswordTransformationMethod;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import com.disney.wdpro.R;
import com.disney.wdpro.commons.BaseFragment;
import com.disney.wdpro.payments.models.Address;
import com.disney.wdpro.payments.models.BaseCardDetails;
import com.disney.wdpro.payments.models.CardDetails;
import com.disney.wdpro.payments.models.ProcessedCards;
import com.disney.wdpro.payments.models.Session;
import com.disney.wdpro.payments.models.SubContent.ContentCopyData;
import com.disney.wdpro.payments.models.SubContent.Country;
import com.disney.wdpro.payments.models.SubContent.State;
import com.disney.wdpro.payments.models.enums.CardTypeEnum;
import com.disney.wdpro.payments.models.enums.IssuerNameEnum;
import com.disney.wdpro.paymentsui.constants.PaymentsAnalyticsEvent;
import com.disney.wdpro.paymentsui.di.PaymentsComponentProvider;
import com.disney.wdpro.paymentsui.model.BasicCardDetails;
import com.disney.wdpro.paymentsui.model.DisplayCard;
import com.disney.wdpro.paymentsui.model.DpayDeclineError;
import com.disney.wdpro.paymentsui.utils.CardHelperKt;
import com.disney.wdpro.paymentsui.utils.CardValidator;
import com.disney.wdpro.paymentsui.utils.ContentCopyHelperKt;
import com.disney.wdpro.paymentsui.utils.DpayAlertDialog;
import com.disney.wdpro.paymentsui.utils.DpayLayoutExtensionsKt;
import com.disney.wdpro.paymentsui.utils.EditTextExtensionsKt;
import com.disney.wdpro.paymentsui.utils.ErrorExentionsKt;
import com.disney.wdpro.paymentsui.utils.Event;
import com.disney.wdpro.paymentsui.utils.EventObserver;
import com.disney.wdpro.paymentsui.utils.ImageDownloaderUtilKt;
import com.disney.wdpro.paymentsui.utils.PaymentsAnalyticsExtensionsKt;
import com.disney.wdpro.paymentsui.utils.PhoneValidator;
import com.disney.wdpro.paymentsui.utils.UsCanadaPhoneValidator;
import com.disney.wdpro.paymentsui.view.input.DpayHyperionAbstractFloatLabelTextField;
import com.disney.wdpro.paymentsui.view.input.DpayHyperionCheckBox;
import com.disney.wdpro.paymentsui.view.input.DpayHyperionContentAwareTextField;
import com.disney.wdpro.paymentsui.view.input.DpayHyperionFloatLabelTextField;
import com.disney.wdpro.paymentsui.view.input.DpayHyperionInternationalPhoneNumberPicker;
import com.disney.wdpro.paymentsui.view.input.DpayHyperionPickerTextField;
import com.disney.wdpro.paymentsui.viewmodel.CreditCardEntryViewModel;
import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModel;
import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModelFactory;
import com.disney.wdpro.support.input.filter.LettersOnlyInputFilter;
import com.disney.wdpro.support.input.validation.AbstractValidator;
import com.disney.wdpro.support.input.validation.Validator;
import com.disney.wdpro.support.international_phone_numbers.UICountry;
import com.disney.wdpro.support.util.KeyboardUtil;
import com.microblink.blinkcard.entities.Entity;
import com.microblink.blinkcard.entities.recognizers.Recognizer;
import com.microblink.blinkcard.entities.recognizers.RecognizerBundle;
import com.microblink.blinkcard.entities.recognizers.blinkcard.BlinkCardRecognizer;
import com.microblink.blinkcard.intent.BaseIntentTransferable;
import com.microblink.blinkcard.uisettings.ActivityRunner;
import com.microblink.blinkcard.uisettings.BlinkCardUISettings;
import com.microblink.blinkcard.uisettings.UISettings;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import io.card.payment.CardIOActivity;
import io.card.payment.CreditCard;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.UninitializedPropertyAccessException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: AddEditCreditCardFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\u009a\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0005*\n\u0091\u0001\u0094\u0001\u009d\u0001 \u0001£\u0001\u0018\u00002\u00020\u0001:\u0002¦\u0001B\u001d\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0012\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0011\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0016\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0017\u0010\u0015J\u000f\u0010\u0018\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0018\u0010\u0015J\u000f\u0010\u0019\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0019\u0010\u0015J1\u0010\u001f\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u00042\b\b\u0002\u0010\u001e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\nH\u0002¢\u0006\u0004\b!\u0010\u0015J\u0019\u0010$\u001a\u00020\n2\b\u0010#\u001a\u0004\u0018\u00010\"H\u0002¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\nH\u0002¢\u0006\u0004\b&\u0010\u0015J\u0017\u0010)\u001a\u00020\n2\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b)\u0010*J\u0017\u0010-\u001a\u00020\n2\u0006\u0010,\u001a\u00020+H\u0002¢\u0006\u0004\b-\u0010.J\u0017\u00101\u001a\u00020\n2\u0006\u00100\u001a\u00020/H\u0002¢\u0006\u0004\b1\u00102J\u0017\u00103\u001a\u00020\n2\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b3\u0010*J\u000f\u00104\u001a\u00020/H\u0002¢\u0006\u0004\b4\u00105J\u0017\u00107\u001a\u0002062\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b7\u00108J\u0017\u00109\u001a\u0002062\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b9\u00108J\u0017\u0010;\u001a\u00020\n2\u0006\u0010:\u001a\u000206H\u0002¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u000206H\u0016¢\u0006\u0004\b=\u0010>J!\u0010B\u001a\u00020\n2\b\u0010?\u001a\u0004\u0018\u00010\b2\b\u0010A\u001a\u0004\u0018\u00010@¢\u0006\u0004\bB\u0010CJ\u0019\u0010F\u001a\u00020\n2\b\u0010E\u001a\u0004\u0018\u00010DH\u0016¢\u0006\u0004\bF\u0010GJ-\u0010L\u001a\u0004\u0018\u00010\r2\u0006\u0010I\u001a\u00020H2\b\u0010K\u001a\u0004\u0018\u00010J2\b\u0010E\u001a\u0004\u0018\u00010DH\u0016¢\u0006\u0004\bL\u0010MJ!\u0010N\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010E\u001a\u0004\u0018\u00010DH\u0016¢\u0006\u0004\bN\u0010OJ\u0017\u0010R\u001a\u00020\n2\u0006\u0010Q\u001a\u00020PH\u0016¢\u0006\u0004\bR\u0010SJ)\u0010Y\u001a\u00020\n2\u0006\u0010U\u001a\u00020T2\u0006\u0010V\u001a\u00020T2\b\u0010X\u001a\u0004\u0018\u00010WH\u0016¢\u0006\u0004\bY\u0010ZJ\u0015\u0010[\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b[\u0010\\R\u0016\u0010]\u001a\u00020T8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010^R\u0018\u0010_\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010`R\u0016\u0010b\u001a\u00020a8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bb\u0010cR\u0016\u0010e\u001a\u00020d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\be\u0010fR\u0016\u0010h\u001a\u00020g8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bh\u0010iR\u0016\u0010k\u001a\u00020j8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bk\u0010lR\u0016\u0010n\u001a\u00020m8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bn\u0010oR\u0018\u0010q\u001a\u0004\u0018\u00010p8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bq\u0010rR\"\u0010t\u001a\u00020s8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bt\u0010u\u001a\u0004\bv\u0010w\"\u0004\bx\u0010yR#\u0010{\u001a\u00020z8\u0006@\u0006X\u0087.¢\u0006\u0013\n\u0004\b{\u0010|\u001a\u0004\b}\u0010~\"\u0005\b\u007f\u0010\u0080\u0001R\u001b\u0010\u0081\u0001\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0081\u0001\u0010\u0082\u0001R\u0019\u0010\u0083\u0001\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0083\u0001\u0010\u0084\u0001R\u0019\u0010\u0085\u0001\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0085\u0001\u0010\u0084\u0001R\u0019\u0010\u0086\u0001\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0086\u0001\u0010\u0084\u0001R\u0019\u0010\u0087\u0001\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0087\u0001\u0010\u0084\u0001R&\u0010\u0089\u0001\u001a\u000f\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u0002060\u0088\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0089\u0001\u0010\u008a\u0001R\u001c\u0010\u008c\u0001\u001a\u0005\u0018\u00010\u008b\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008c\u0001\u0010\u008d\u0001R\u001a\u0010\u008f\u0001\u001a\u00030\u008e\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u008f\u0001\u0010\u0090\u0001R\u0018\u0010\u0092\u0001\u001a\u00030\u0091\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0092\u0001\u0010\u0093\u0001R\u0018\u0010\u0095\u0001\u001a\u00030\u0094\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0095\u0001\u0010\u0096\u0001R\u0018\u0010\u0098\u0001\u001a\u00030\u0097\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0098\u0001\u0010\u0099\u0001R\u0018\u0010\u009b\u0001\u001a\u00030\u009a\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009b\u0001\u0010\u009c\u0001R\u0018\u0010\u009e\u0001\u001a\u00030\u009d\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009e\u0001\u0010\u009f\u0001R\u0018\u0010¡\u0001\u001a\u00030 \u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¡\u0001\u0010¢\u0001R\u0018\u0010¤\u0001\u001a\u00030£\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¤\u0001\u0010¥\u0001¨\u0006§\u0001"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/AddEditCreditCardFragment;", "Lcom/disney/wdpro/commons/BaseFragment;", "Lcom/disney/wdpro/payments/models/Session;", "sessionGiven", "", "displayFormOnly", "<init>", "(Lcom/disney/wdpro/payments/models/Session;Z)V", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "card", "", "addCreditCard", "(Lcom/disney/wdpro/paymentsui/model/DisplayCard;)V", "Landroid/view/View;", "view", "createView", "(Landroid/view/View;)Landroid/view/View;", "loadingFomCamera", "viewCreated", "(Landroid/view/View;Z)V", "setIntroHeaders", "()V", "checkMicroBlinkCompat", "launchMicroBlinkActivity", "launchCardIOActivity", "removeCreditCard", "errorLabel", "Lcom/disney/wdpro/paymentsui/view/input/DpayHyperionAbstractFloatLabelTextField;", "inputView", "hasFocus", "clearInput", "dismissErrorOnFocus", "(Landroid/view/View;Lcom/disney/wdpro/paymentsui/view/input/DpayHyperionAbstractFloatLabelTextField;ZZ)V", "checkYearAndMonthValidity", "Lcom/disney/wdpro/payments/models/ProcessedCards;", "processedCards", "handleProcessedCards", "(Lcom/disney/wdpro/payments/models/ProcessedCards;)V", "updateCreditCardIcons", "Lcom/disney/wdpro/payments/models/SubContent/Country;", "country", "changeAddressCountry", "(Lcom/disney/wdpro/payments/models/SubContent/Country;)V", "Lcom/disney/wdpro/paymentsui/view/input/DpayHyperionFloatLabelTextField;", "input", "clearFloatingLabel", "(Lcom/disney/wdpro/paymentsui/view/input/DpayHyperionFloatLabelTextField;)V", "Lcom/disney/wdpro/payments/models/Address;", "address", "updateAddressFields", "(Lcom/disney/wdpro/payments/models/Address;)V", "loadStates", "fullAddress", "()Lcom/disney/wdpro/payments/models/Address;", "", "getStateLabel", "(Lcom/disney/wdpro/payments/models/SubContent/Country;)Ljava/lang/String;", "getStateError", "date", "exprTextWatcher", "(Ljava/lang/String;)V", "getAnalyticsPageName", "()Ljava/lang/String;", "displayCard", "Landroidx/fragment/app/FragmentActivity;", "activity", "loadData", "(Lcom/disney/wdpro/paymentsui/model/DisplayCard;Landroidx/fragment/app/FragmentActivity;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "showEditMode", "(Landroid/view/View;)V", "cameraVisibility", "I", "enableMicroBlink", "Ljava/lang/Boolean;", "Lcom/microblink/blinkcard/uisettings/BlinkCardUISettings;", "settings", "Lcom/microblink/blinkcard/uisettings/BlinkCardUISettings;", "Lcom/microblink/blinkcard/entities/recognizers/RecognizerBundle;", "mRecognizerBundle", "Lcom/microblink/blinkcard/entities/recognizers/RecognizerBundle;", "Lcom/microblink/blinkcard/entities/recognizers/blinkcard/BlinkCardRecognizer;", "mRecognizer", "Lcom/microblink/blinkcard/entities/recognizers/blinkcard/BlinkCardRecognizer;", "Lcom/disney/wdpro/paymentsui/fragments/AddEditCreditCardFragment$OnPaymentAddEditCreditNavigationListener;", "onPaymentAddEditCreditNavigationListener", "Lcom/disney/wdpro/paymentsui/fragments/AddEditCreditCardFragment$OnPaymentAddEditCreditNavigationListener;", "Lcom/disney/wdpro/paymentsui/viewmodel/CreditCardEntryViewModel;", "viewModel", "Lcom/disney/wdpro/paymentsui/viewmodel/CreditCardEntryViewModel;", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel;", "payViewModel", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel;", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "payViewModelFactory", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "getPayViewModelFactory", "()Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "setPayViewModelFactory", "(Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;)V", "Landroidx/lifecycle/ViewModelProvider$Factory;", "viewModelFactory", "Landroidx/lifecycle/ViewModelProvider$Factory;", "getViewModelFactory", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "setViewModelFactory", "(Landroidx/lifecycle/ViewModelProvider$Factory;)V", "session", "Lcom/disney/wdpro/payments/models/Session;", "inLineView", "Z", "dateKeyDel", "removingSlash", "formOnly", "", "analyticsContextMap", "Ljava/util/Map;", "Lcom/disney/wdpro/paymentsui/utils/DpayAlertDialog;", "deleteConfirmationAlertDialog", "Lcom/disney/wdpro/paymentsui/utils/DpayAlertDialog;", "Landroid/telephony/PhoneNumberFormattingTextWatcher;", "activePhoneFormatter", "Landroid/telephony/PhoneNumberFormattingTextWatcher;", "com/disney/wdpro/paymentsui/fragments/AddEditCreditCardFragment$nameFilter$1", "nameFilter", "Lcom/disney/wdpro/paymentsui/fragments/AddEditCreditCardFragment$nameFilter$1;", "com/disney/wdpro/paymentsui/fragments/AddEditCreditCardFragment$cityFilter$1", "cityFilter", "Lcom/disney/wdpro/paymentsui/fragments/AddEditCreditCardFragment$cityFilter$1;", "Lcom/disney/wdpro/paymentsui/utils/UsCanadaPhoneValidator;", "usCanPhoneValidator", "Lcom/disney/wdpro/paymentsui/utils/UsCanadaPhoneValidator;", "Lcom/disney/wdpro/paymentsui/utils/PhoneValidator;", "phoneValidator", "Lcom/disney/wdpro/paymentsui/utils/PhoneValidator;", "com/disney/wdpro/paymentsui/fragments/AddEditCreditCardFragment$canadaPostalCodeFormatter$1", "canadaPostalCodeFormatter", "Lcom/disney/wdpro/paymentsui/fragments/AddEditCreditCardFragment$canadaPostalCodeFormatter$1;", "com/disney/wdpro/paymentsui/fragments/AddEditCreditCardFragment$zipCodeFilter$1", "zipCodeFilter", "Lcom/disney/wdpro/paymentsui/fragments/AddEditCreditCardFragment$zipCodeFilter$1;", "com/disney/wdpro/paymentsui/fragments/AddEditCreditCardFragment$phoneNumberFilter$1", "phoneNumberFilter", "Lcom/disney/wdpro/paymentsui/fragments/AddEditCreditCardFragment$phoneNumberFilter$1;", "OnPaymentAddEditCreditNavigationListener", "dpay-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
@Instrumented
public final class AddEditCreditCardFragment extends BaseFragment {
    public Map<Integer, View> _$_findViewCache;
    private PhoneNumberFormattingTextWatcher activePhoneFormatter;
    private Map<String, String> analyticsContextMap;
    private int cameraVisibility;
    private final AddEditCreditCardFragment$canadaPostalCodeFormatter$1 canadaPostalCodeFormatter;
    private final AddEditCreditCardFragment$cityFilter$1 cityFilter;
    private boolean dateKeyDel;
    private DpayAlertDialog deleteConfirmationAlertDialog;
    private Boolean enableMicroBlink;
    private boolean formOnly;
    private boolean inLineView;
    private BlinkCardRecognizer mRecognizer;
    private RecognizerBundle mRecognizerBundle;
    private final AddEditCreditCardFragment$nameFilter$1 nameFilter;
    private OnPaymentAddEditCreditNavigationListener onPaymentAddEditCreditNavigationListener;
    private PaymentViewModel payViewModel;

    @Inject
    public PaymentViewModelFactory payViewModelFactory;
    private final AddEditCreditCardFragment$phoneNumberFilter$1 phoneNumberFilter;
    private final PhoneValidator phoneValidator;
    private boolean removingSlash;
    private Session session;
    private BlinkCardUISettings settings;
    private final UsCanadaPhoneValidator usCanPhoneValidator;
    private CreditCardEntryViewModel viewModel;

    @Inject
    public ViewModelProvider.Factory viewModelFactory;
    private final AddEditCreditCardFragment$zipCodeFilter$1 zipCodeFilter;

    /* JADX INFO: compiled from: AddEditCreditCardFragment.kt */
    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u001b\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\f\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tH&¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH&¢\u0006\u0004\b\u0011\u0010\u0012J+\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00132\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00160\u0015H&¢\u0006\u0004\b\u0018\u0010\u0019J3\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\u001b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u001c\u001a\u00020\u0007H&¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u0002H&¢\u0006\u0004\b \u0010\u0006¨\u0006!"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/AddEditCreditCardFragment$OnPaymentAddEditCreditNavigationListener;", "", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "displayCard", "", "onSaveCreditCard", "(Lcom/disney/wdpro/paymentsui/model/DisplayCard;)V", "", "ready", "", "Lcom/disney/wdpro/paymentsui/model/BasicCardDetails;", "cards", "onReadyToProcess", "(ZLjava/util/List;)V", "loaded", "", "error", "onSessionLoaded", "(ZLjava/lang/Throwable;)V", "Lcom/disney/wdpro/paymentsui/constants/PaymentsAnalyticsEvent;", "event", "", "", "contextMap", "trackAction", "(Lcom/disney/wdpro/paymentsui/constants/PaymentsAnalyticsEvent;Ljava/util/Map;)V", "processed", "Lcom/disney/wdpro/payments/models/ProcessedCards;", "canRetry", "onCardsProcessed", "(ZLcom/disney/wdpro/payments/models/ProcessedCards;Ljava/lang/Throwable;Z)V", "removed", "onCardsRemoved", "dpay-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public interface OnPaymentAddEditCreditNavigationListener {
        void onCardsProcessed(boolean processed, ProcessedCards cards, Throwable error, boolean canRetry);

        void onCardsRemoved(DisplayCard removed);

        void onReadyToProcess(boolean ready, List<BasicCardDetails> cards);

        void onSaveCreditCard(DisplayCard displayCard);

        void onSessionLoaded(boolean loaded, Throwable error);

        void trackAction(PaymentsAnalyticsEvent event, Map<String, String> contextMap);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AddEditCreditCardFragment() {
        this(null, false, 3, 0 == true ? 1 : 0);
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

    /* JADX WARN: Type inference failed for: r2v2, types: [com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment$nameFilter$1] */
    /* JADX WARN: Type inference failed for: r2v3, types: [com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment$cityFilter$1] */
    /* JADX WARN: Type inference failed for: r2v6, types: [com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment$canadaPostalCodeFormatter$1] */
    /* JADX WARN: Type inference failed for: r2v7, types: [com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment$zipCodeFilter$1] */
    /* JADX WARN: Type inference failed for: r2v8, types: [com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment$phoneNumberFilter$1] */
    public AddEditCreditCardFragment(Session session, boolean z) {
        this._$_findViewCache = new LinkedHashMap();
        this.session = session;
        this.formOnly = z;
        this.analyticsContextMap = new LinkedHashMap();
        this.nameFilter = new LettersOnlyInputFilter() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment$nameFilter$1
            protected boolean isCharAllowed(char c) {
                return Character.isLetter(c) || c == ' ' || c == '\'' || c == '-';
            }
        };
        this.cityFilter = new LettersOnlyInputFilter() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment$cityFilter$1
            protected boolean isCharAllowed(char c) {
                return Character.isLetter(c) || c == ' ' || c == '\'' || c == '-' || c == '.';
            }
        };
        this.usCanPhoneValidator = new UsCanadaPhoneValidator();
        this.phoneValidator = new PhoneValidator();
        this.canadaPostalCodeFormatter = new TextWatcher() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment$canadaPostalCodeFormatter$1
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence s, int start, int before, int count) {
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s) {
                String strValueOf = String.valueOf(s);
                if (strValueOf.length() <= 3 || StringsKt.contains$default(strValueOf, " ", false, 2, (Object) null)) {
                    return;
                }
                ((DpayHyperionContentAwareTextField) this.this$0._$_findCachedViewById(R.id.creditPostalCodeField)).getEditText().getText().insert(3, " ");
            }
        };
        this.zipCodeFilter = new LettersOnlyInputFilter() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment$zipCodeFilter$1
            protected boolean isCharAllowed(char c) {
                return Character.isLetter(c) || Character.isDigit(c) || c == ' ' || c == '-';
            }
        };
        this.phoneNumberFilter = new LettersOnlyInputFilter() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment$phoneNumberFilter$1
            protected boolean isCharAllowed(char c) {
                return Character.isDigit(c) || c == ' ' || c == '-' || c == '(' || c == ')' || c == '+';
            }
        };
    }

    public /* synthetic */ AddEditCreditCardFragment(Session session, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : session, (i & 2) != 0 ? false : z);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public final PaymentViewModelFactory getPayViewModelFactory() throws UninitializedPropertyAccessException {
        PaymentViewModelFactory paymentViewModelFactory = this.payViewModelFactory;
        if (paymentViewModelFactory != null) {
            return paymentViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("payViewModelFactory");
        return null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public final ViewModelProvider.Factory getViewModelFactory() throws UninitializedPropertyAccessException {
        ViewModelProvider.Factory factory = this.viewModelFactory;
        if (factory != null) {
            return factory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public String getAnalyticsPageName() {
        return "ignore";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public final void loadData(DisplayCard displayCard, FragmentActivity activity) throws UninitializedPropertyAccessException {
        this.inLineView = true;
        if (activity != null) {
            ComponentCallbacks2 application = activity.getApplication();
            Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.paymentsui.di.PaymentsComponentProvider");
            ((PaymentsComponentProvider) application).getPaymentsComponent().inject(this);
            this.viewModel = (CreditCardEntryViewModel) ViewModelProviders.of(activity, getViewModelFactory()).get(CreditCardEntryViewModel.class);
            this.payViewModel = (PaymentViewModel) ViewModelProviders.of(activity, getPayViewModelFactory()).get(PaymentViewModel.class);
            CreditCardEntryViewModel creditCardEntryViewModel = this.viewModel;
            if (creditCardEntryViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                creditCardEntryViewModel = null;
            }
            creditCardEntryViewModel.removeCard();
        }
        if (displayCard != null) {
            CreditCardEntryViewModel creditCardEntryViewModel2 = this.viewModel;
            if (creditCardEntryViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                creditCardEntryViewModel2 = null;
            }
            creditCardEntryViewModel2.setEditMode(true);
        }
        Session session = this.session;
        if (session != null) {
            CreditCardEntryViewModel creditCardEntryViewModel3 = this.viewModel;
            if (creditCardEntryViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                creditCardEntryViewModel3 = null;
            }
            session.getUser();
            Intrinsics.checkNotNullExpressionValue(null, "it.user");
            session.getContent();
            Intrinsics.checkNotNullExpressionValue(null, "it.content");
            creditCardEntryViewModel3.loadData(null, null, displayCard);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    private final void addCreditCard(DisplayCard card) throws UninitializedPropertyAccessException {
        OnPaymentAddEditCreditNavigationListener onPaymentAddEditCreditNavigationListener = this.onPaymentAddEditCreditNavigationListener;
        if (onPaymentAddEditCreditNavigationListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
            onPaymentAddEditCreditNavigationListener = null;
        }
        onPaymentAddEditCreditNavigationListener.onSaveCreditCard(card);
    }

    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (this.viewModel == null) {
            ComponentCallbacks2 application = requireActivity().getApplication();
            Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.paymentsui.di.PaymentsComponentProvider");
            ((PaymentsComponentProvider) application).getPaymentsComponent().inject(this);
            this.viewModel = (CreditCardEntryViewModel) ViewModelProviders.of(requireActivity(), getViewModelFactory()).get(CreditCardEntryViewModel.class);
        }
        if ((this.payViewModel != null ? Unit.INSTANCE : null) == null) {
            this.payViewModel = (PaymentViewModel) ViewModelProviders.of(requireActivity(), getPayViewModelFactory()).get(PaymentViewModel.class);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) throws UninitializedPropertyAccessException {
        MutableLiveData<Event<ProcessedCards>> processedCards;
        MutableLiveData<Throwable> sessionError;
        MutableLiveData<Session> session;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        LogInstrumentation.d("AddEditCCFrag", AddEditCreditCardFragment.class.getName());
        final View view = inflater.inflate(R.layout.fragment_add_edit_credit_card, container, false);
        if (this.formOnly) {
            PaymentViewModel paymentViewModel = this.payViewModel;
            if (paymentViewModel != null && (session = paymentViewModel.getSession()) != null) {
                session.observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment$$ExternalSyntheticLambda21
                    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
                    public final void onChanged(Object obj) throws UninitializedPropertyAccessException {
                        AddEditCreditCardFragment.onCreateView$lambda$5(this.f$0, view, (Session) obj);
                    }
                });
            }
            PaymentViewModel paymentViewModel2 = this.payViewModel;
            if (paymentViewModel2 != null && (sessionError = paymentViewModel2.getSessionError()) != null) {
                sessionError.observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment$$ExternalSyntheticLambda22
                    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
                    public final void onChanged(Object obj) throws UninitializedPropertyAccessException {
                        AddEditCreditCardFragment.onCreateView$lambda$7(this.f$0, (Throwable) obj);
                    }
                });
            }
            PaymentViewModel paymentViewModel3 = this.payViewModel;
            if (paymentViewModel3 != null && (processedCards = paymentViewModel3.getProcessedCards()) != null) {
                processedCards.observe(getViewLifecycleOwner(), new EventObserver(new Function1<ProcessedCards, Unit>() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment.onCreateView.3
                    {
                        super(1);
                    }

                    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(ProcessedCards processedCards2) throws UninitializedPropertyAccessException {
                        invoke2(processedCards2);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(ProcessedCards processedCards2) throws UninitializedPropertyAccessException {
                        AddEditCreditCardFragment.this.handleProcessedCards(processedCards2);
                    }
                }));
            }
            return view;
        }
        Intrinsics.checkNotNullExpressionValue(view, "view");
        createView(view);
        showEditMode(view);
        return view;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public static final void onCreateView$lambda$5(AddEditCreditCardFragment this$0, View view, Session session) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        PaymentViewModel paymentViewModel = this$0.payViewModel;
        if (paymentViewModel == null || !paymentViewModel.getSessionLoaded()) {
            return;
        }
        CreditCardEntryViewModel creditCardEntryViewModel = this$0.viewModel;
        if (creditCardEntryViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            creditCardEntryViewModel = null;
        }
        session.getUser();
        Intrinsics.checkNotNullExpressionValue(null, "session.user");
        session.getContent();
        Intrinsics.checkNotNullExpressionValue(null, "session.content");
        creditCardEntryViewModel.loadData(null, null);
        Intrinsics.checkNotNullExpressionValue(view, "view");
        this$0.createView(view);
        OnPaymentAddEditCreditNavigationListener onPaymentAddEditCreditNavigationListener = this$0.onPaymentAddEditCreditNavigationListener;
        if (onPaymentAddEditCreditNavigationListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
            onPaymentAddEditCreditNavigationListener = null;
        }
        onPaymentAddEditCreditNavigationListener.onSessionLoaded(true, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public static final void onCreateView$lambda$7(AddEditCreditCardFragment this$0, Throwable th) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (th != null) {
            LogInstrumentation.e("Payment Loading", "Error setting up the payment sheet", th);
            OnPaymentAddEditCreditNavigationListener onPaymentAddEditCreditNavigationListener = this$0.onPaymentAddEditCreditNavigationListener;
            if (onPaymentAddEditCreditNavigationListener == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
                onPaymentAddEditCreditNavigationListener = null;
            }
            onPaymentAddEditCreditNavigationListener.onSessionLoaded(false, th);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            PaymentViewModel paymentViewModel = this$0.payViewModel;
            linkedHashMap.put("SESSION_TOKEN", paymentViewModel != null ? paymentViewModel.getSessionToken() : null);
            PaymentViewModel paymentViewModel2 = this$0.payViewModel;
            linkedHashMap.put("CLIENT_ID", paymentViewModel2 != null ? paymentViewModel2.getClientId() : null);
            ((BaseFragment) this$0).crashHelper.recordCustomEvent("Failed to Initialize", "getSession failure", linkedHashMap);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public void onViewCreated(final View view, Bundle savedInstanceState) throws UninitializedPropertyAccessException {
        MutableLiveData<Session> session;
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        if (this.formOnly) {
            PaymentViewModel paymentViewModel = this.payViewModel;
            if (paymentViewModel == null || (session = paymentViewModel.getSession()) == null) {
                return;
            }
            session.observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment$$ExternalSyntheticLambda0
                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
                public final void onChanged(Object obj) throws UninitializedPropertyAccessException {
                    AddEditCreditCardFragment.onViewCreated$lambda$8(this.f$0, view, (Session) obj);
                }
            });
            return;
        }
        viewCreated$default(this, view, false, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public static final void onViewCreated$lambda$8(AddEditCreditCardFragment this$0, View view, Session session) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(view, "$view");
        PaymentViewModel paymentViewModel = this$0.payViewModel;
        if (paymentViewModel == null || !paymentViewModel.getSessionLoaded()) {
            return;
        }
        viewCreated$default(this$0, view, false, 2, null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    /* JADX WARN: Code duplicated, block: B:74:0x04cd  */
    /* JADX WARN: Multi-variable type inference failed */
    private final View createView(final View view) throws UninitializedPropertyAccessException {
        CreditCardEntryViewModel creditCardEntryViewModel = null;
        Object[] objArr = 0;
        if (this.inLineView) {
            CreditCardEntryViewModel creditCardEntryViewModel2 = this.viewModel;
            if (creditCardEntryViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                creditCardEntryViewModel2 = null;
            }
            creditCardEntryViewModel2.getCardToSave().observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment$$ExternalSyntheticLambda23
                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
                public final void onChanged(Object obj) throws UninitializedPropertyAccessException {
                    AddEditCreditCardFragment.createView$lambda$14(this.f$0, (DisplayCard) obj);
                }
            });
        }
        CardValidator cardValidator = CardValidator.INSTANCE;
        cardValidator.setYearLength(4);
        ((Button) view.findViewById(R.id.creditSavePaymentCard)).setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment$$ExternalSyntheticLambda34
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws UninitializedPropertyAccessException {
                AddEditCreditCardFragment.createView$lambda$15(this.f$0, view2);
            }
        });
        if (this.formOnly) {
            ((Button) view.findViewById(R.id.creditSavePaymentCard)).setVisibility(8);
            PaymentViewModel paymentViewModel = this.payViewModel;
            if (paymentViewModel != null) {
                paymentViewModel.removeCreditCards();
            }
        }
        List<Validator> validators = ((DpayHyperionContentAwareTextField) view.findViewById(R.id.creditCardNumberField)).getValidators();
        CreditCardEntryViewModel creditCardEntryViewModel3 = this.viewModel;
        if (creditCardEntryViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            creditCardEntryViewModel3 = null;
        }
        validators.add(creditCardEntryViewModel3.getCreditCardValidator());
        ((DpayHyperionContentAwareTextField) view.findViewById(R.id.creditCardNumberField)).addFilter(new InputFilter.LengthFilter(19));
        ((DpayHyperionContentAwareTextField) view.findViewById(R.id.creditCardNumberField)).setValidationFieldListener(new DpayHyperionAbstractFloatLabelTextField.ValidationFieldListener() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment$$ExternalSyntheticLambda37
            @Override // com.disney.wdpro.paymentsui.view.input.DpayHyperionAbstractFloatLabelTextField.ValidationFieldListener
            public final void onValidationErrorFired() {
                AddEditCreditCardFragment.createView$lambda$16(view);
            }
        });
        ((DpayHyperionContentAwareTextField) view.findViewById(R.id.cardHolderNameField)).addFilter(this.nameFilter);
        ((DpayHyperionContentAwareTextField) view.findViewById(R.id.cardHolderNameField)).addFilter(new InputFilter.LengthFilter(100));
        DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField = (DpayHyperionContentAwareTextField) view.findViewById(R.id.cardHolderNameField);
        String errorFromCopy = cardValidator.getErrorFromCopy("cardholderName", "minlength");
        if (errorFromCopy == null) {
            errorFromCopy = getString(R.string.payment_cardholder_error);
            Intrinsics.checkNotNullExpressionValue(errorFromCopy, "getString(R.string.payment_cardholder_error)");
        }
        dpayHyperionContentAwareTextField.addValidator(new AbstractValidator(errorFromCopy) { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment.createView.4
            public boolean validate(String input) {
                ((TextView) view.findViewById(R.id.cardHolderNameErrorLabel)).setText(((AbstractValidator) this).errorMessage);
                return CardValidator.INSTANCE.validateCardHolderNameMinLength(input);
            }
        });
        DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField2 = (DpayHyperionContentAwareTextField) view.findViewById(R.id.cardHolderNameField);
        if (cardValidator.getErrorFromCopy("cardholderName", "maxLengthDynamic") != null) {
            cardValidator.getValidatorRules();
            throw null;
        }
        String string = getString(R.string.payment_cardholder_error);
        Intrinsics.checkNotNullExpressionValue(string, "getString(R.string.payment_cardholder_error)");
        dpayHyperionContentAwareTextField2.addValidator(new AbstractValidator(string) { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment.createView.5
            public boolean validate(String input) {
                ((TextView) view.findViewById(R.id.cardHolderNameErrorLabel)).setText(((AbstractValidator) this).errorMessage);
                return CardValidator.INSTANCE.validateCardHolderNameMaxLength(input);
            }
        });
        DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField3 = (DpayHyperionContentAwareTextField) view.findViewById(R.id.cardHolderNameField);
        String errorFromCopy2 = cardValidator.getErrorFromCopy("cardholderName", "pattern");
        if (errorFromCopy2 == null) {
            errorFromCopy2 = getString(R.string.payment_cardholder_error);
            Intrinsics.checkNotNullExpressionValue(errorFromCopy2, "getString(R.string.payment_cardholder_error)");
        }
        dpayHyperionContentAwareTextField3.addValidator(new AbstractValidator(errorFromCopy2) { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment.createView.6
            public boolean validate(String input) {
                ((TextView) view.findViewById(R.id.cardHolderNameErrorLabel)).setText(((AbstractValidator) this).errorMessage);
                return CardValidator.INSTANCE.validateCardHolderNameCharacters(input);
            }
        });
        DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField4 = (DpayHyperionContentAwareTextField) view.findViewById(R.id.cardHolderNameField);
        String errorFromCopy3 = cardValidator.getErrorFromCopy("cardholderName", "required");
        if (errorFromCopy3 == null) {
            errorFromCopy3 = getString(R.string.payment_cardholder_error);
            Intrinsics.checkNotNullExpressionValue(errorFromCopy3, "getString(R.string.payment_cardholder_error)");
        }
        dpayHyperionContentAwareTextField4.addValidator(new AbstractValidator(errorFromCopy3) { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment.createView.7
            public boolean validate(String input) {
                String strReplace$default;
                ((TextView) view.findViewById(R.id.cardHolderNameErrorLabel)).setText(((AbstractValidator) this).errorMessage);
                return (input == null || (strReplace$default = StringsKt.replace$default(input, " ", "", false, 4, (Object) null)) == null || strReplace$default.length() <= 0) ? false : true;
            }
        });
        ((DpayHyperionContentAwareTextField) view.findViewById(R.id.cardHolderNameField)).setValidationFieldListener(new DpayHyperionAbstractFloatLabelTextField.ValidationFieldListener() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment$$ExternalSyntheticLambda38
            @Override // com.disney.wdpro.paymentsui.view.input.DpayHyperionAbstractFloatLabelTextField.ValidationFieldListener
            public final void onValidationErrorFired() {
                AddEditCreditCardFragment.createView$lambda$17(view);
            }
        });
        ((DpayHyperionContentAwareTextField) view.findViewById(R.id.creditSecurityCodeField)).getEditText().setTypeface(Typeface.DEFAULT);
        ((DpayHyperionContentAwareTextField) view.findViewById(R.id.creditSecurityCodeField)).getEditText().setTransformationMethod(new PasswordTransformationMethod());
        ((DpayHyperionContentAwareTextField) view.findViewById(R.id.creditSecurityCodeField)).getEditText().setInputType(2);
        ((DpayHyperionContentAwareTextField) view.findViewById(R.id.creditSecurityCodeField)).getEditText().setFilters(new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(4)});
        List<Validator> validators2 = ((DpayHyperionContentAwareTextField) view.findViewById(R.id.creditSecurityCodeField)).getValidators();
        CreditCardEntryViewModel creditCardEntryViewModel4 = this.viewModel;
        if (creditCardEntryViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            creditCardEntryViewModel4 = null;
        }
        validators2.add(creditCardEntryViewModel4.getSecurityCodeValidator());
        ((DpayHyperionContentAwareTextField) view.findViewById(R.id.creditSecurityCodeField)).setValidationFieldListener(new DpayHyperionAbstractFloatLabelTextField.ValidationFieldListener() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment$$ExternalSyntheticLambda39
            @Override // com.disney.wdpro.paymentsui.view.input.DpayHyperionAbstractFloatLabelTextField.ValidationFieldListener
            public final void onValidationErrorFired() {
                AddEditCreditCardFragment.createView$lambda$18(view);
            }
        });
        List<Validator> validators3 = ((DpayHyperionContentAwareTextField) view.findViewById(R.id.creditStateField)).getValidators();
        CreditCardEntryViewModel creditCardEntryViewModel5 = this.viewModel;
        if (creditCardEntryViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            creditCardEntryViewModel5 = null;
        }
        validators3.add(creditCardEntryViewModel5.getStateValidator());
        DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField5 = (DpayHyperionContentAwareTextField) view.findViewById(R.id.creditStateField);
        if (cardValidator.getErrorFromCopy("state", "maxLengthDynamic") == null) {
            dpayHyperionContentAwareTextField5.addValidator(new AbstractValidator(objArr == true ? 1 : 0) { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment.createView.10
                public boolean validate(String input) {
                    ((TextView) AddEditCreditCardFragment.this._$_findCachedViewById(R.id.creditStateErrorLabel)).setText(((AbstractValidator) this).errorMessage);
                    if (input == null) {
                        return false;
                    }
                    CardValidator.INSTANCE.getValidatorRules();
                    throw null;
                }
            });
            Context activity = getActivity();
            if (activity != null) {
                DpayHyperionPickerTextField dpayHyperionPickerTextField = (DpayHyperionPickerTextField) view.findViewById(R.id.creditCountryPickerField);
                Intrinsics.checkNotNull(dpayHyperionPickerTextField, "null cannot be cast to non-null type com.disney.wdpro.paymentsui.view.input.DpayHyperionPickerTextField<com.disney.wdpro.payments.models.SubContent.Country>");
                CreditCardEntryViewModel creditCardEntryViewModel6 = this.viewModel;
                if (creditCardEntryViewModel6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    creditCardEntryViewModel6 = null;
                }
                dpayHyperionPickerTextField.loadContent(creditCardEntryViewModel6.getCountryList(), getString(R.string.payment_country), activity);
                DpayHyperionInternationalPhoneNumberPicker dpayHyperionInternationalPhoneNumberPicker = (DpayHyperionInternationalPhoneNumberPicker) view.findViewById(R.id.creditCountryCodePicker);
                Intrinsics.checkNotNull(dpayHyperionInternationalPhoneNumberPicker, "null cannot be cast to non-null type com.disney.wdpro.paymentsui.view.input.DpayHyperionInternationalPhoneNumberPicker");
                CreditCardEntryViewModel creditCardEntryViewModel7 = this.viewModel;
                if (creditCardEntryViewModel7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    creditCardEntryViewModel7 = null;
                }
                dpayHyperionInternationalPhoneNumberPicker.loadContent(creditCardEntryViewModel7.getCountryCodeList(), getString(R.string.payment_country_code));
            }
            ((DpayHyperionPickerTextField) view.findViewById(R.id.creditCountryPickerField)).setValidationFieldListener(new DpayHyperionAbstractFloatLabelTextField.ValidationFieldListener() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment$$ExternalSyntheticLambda40
                @Override // com.disney.wdpro.paymentsui.view.input.DpayHyperionAbstractFloatLabelTextField.ValidationFieldListener
                public final void onValidationErrorFired() {
                    AddEditCreditCardFragment.createView$lambda$20(view);
                }
            });
            if (!cardValidator.getFinancialSettingsHelper().getPhoneNumberRequired()) {
                ((LinearLayout) view.findViewById(R.id.creditContainer_home_phone_number)).setVisibility(8);
            }
            ((DpayHyperionContentAwareTextField) view.findViewById(R.id.creditPhoneNumberField)).getEditText().setInputType(3);
            ((DpayHyperionContentAwareTextField) view.findViewById(R.id.creditPhoneNumberField)).addFilter(this.phoneNumberFilter);
            CreditCardEntryViewModel creditCardEntryViewModel8 = this.viewModel;
            if (creditCardEntryViewModel8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                creditCardEntryViewModel8 = null;
            }
            this.activePhoneFormatter = new PhoneNumberFormattingTextWatcher(creditCardEntryViewModel8.getPhoneCountry());
            EditText editText = ((DpayHyperionContentAwareTextField) view.findViewById(R.id.creditPhoneNumberField)).getEditText();
            PhoneNumberFormattingTextWatcher phoneNumberFormattingTextWatcher = this.activePhoneFormatter;
            if (phoneNumberFormattingTextWatcher == null) {
                Intrinsics.throwUninitializedPropertyAccessException("activePhoneFormatter");
                phoneNumberFormattingTextWatcher = null;
            }
            editText.addTextChangedListener(phoneNumberFormattingTextWatcher);
            ((DpayHyperionContentAwareTextField) view.findViewById(R.id.creditPhoneNumberField)).addOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment$$ExternalSyntheticLambda41
                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view2, boolean z) throws UninitializedPropertyAccessException {
                    AddEditCreditCardFragment.createView$lambda$21(view, this, view2, z);
                }
            });
            ((DpayHyperionContentAwareTextField) view.findViewById(R.id.expDateField)).getEditText().setFilters(new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(7)});
            ((DpayHyperionContentAwareTextField) view.findViewById(R.id.expDateField)).addValidator(new AbstractValidator(getString(R.string.payment_exp_month_error)) { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment.createView.14
                public boolean validate(String input) {
                    ((TextView) view.findViewById(R.id.expDateErrorLabel)).setText(((AbstractValidator) this).errorMessage);
                    return CardValidator.INSTANCE.validateMonth(input);
                }
            });
            ((DpayHyperionContentAwareTextField) view.findViewById(R.id.expDateField)).addValidator(new AbstractValidator(getString(R.string.payment_four_digit_year_error)) { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment.createView.15
                public boolean validate(String input) {
                    ((TextView) view.findViewById(R.id.expDateErrorLabel)).setText(((AbstractValidator) this).errorMessage);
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
            ((DpayHyperionContentAwareTextField) view.findViewById(R.id.creditAddressLineOneField)).addFilter(new InputFilter.LengthFilter(30));
            ((DpayHyperionContentAwareTextField) view.findViewById(R.id.creditAddressLineTwoField)).addFilter(new InputFilter.LengthFilter(30));
            ((DpayHyperionContentAwareTextField) view.findViewById(R.id.creditAddressLineOneField)).addValidator(new Validator() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment$$ExternalSyntheticLambda42
                public final boolean validate(String str) {
                    return AddEditCreditCardFragment.createView$lambda$22(str);
                }
            });
            ((DpayHyperionContentAwareTextField) view.findViewById(R.id.creditAddressLineTwoField)).addValidator(new Validator() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment$$ExternalSyntheticLambda43
                public final boolean validate(String str) {
                    return AddEditCreditCardFragment.createView$lambda$23(str);
                }
            });
            ((DpayHyperionContentAwareTextField) view.findViewById(R.id.creditAddressLineOneField)).setValidationFieldListener(new DpayHyperionAbstractFloatLabelTextField.ValidationFieldListener() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment$$ExternalSyntheticLambda44
                @Override // com.disney.wdpro.paymentsui.view.input.DpayHyperionAbstractFloatLabelTextField.ValidationFieldListener
                public final void onValidationErrorFired() {
                    AddEditCreditCardFragment.createView$lambda$24(view);
                }
            });
            ((DpayHyperionContentAwareTextField) view.findViewById(R.id.creditAddressLineTwoField)).setValidationFieldListener(new DpayHyperionAbstractFloatLabelTextField.ValidationFieldListener() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment$$ExternalSyntheticLambda24
                @Override // com.disney.wdpro.paymentsui.view.input.DpayHyperionAbstractFloatLabelTextField.ValidationFieldListener
                public final void onValidationErrorFired() {
                    AddEditCreditCardFragment.createView$lambda$25(view);
                }
            });
            ((DpayHyperionContentAwareTextField) view.findViewById(R.id.creditCityField)).setValidationFieldListener(new DpayHyperionAbstractFloatLabelTextField.ValidationFieldListener() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment$$ExternalSyntheticLambda25
                @Override // com.disney.wdpro.paymentsui.view.input.DpayHyperionAbstractFloatLabelTextField.ValidationFieldListener
                public final void onValidationErrorFired() {
                    AddEditCreditCardFragment.createView$lambda$26(view);
                }
            });
            ((DpayHyperionContentAwareTextField) view.findViewById(R.id.creditStateField)).setValidationFieldListener(new DpayHyperionAbstractFloatLabelTextField.ValidationFieldListener() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment$$ExternalSyntheticLambda26
                @Override // com.disney.wdpro.paymentsui.view.input.DpayHyperionAbstractFloatLabelTextField.ValidationFieldListener
                public final void onValidationErrorFired() {
                    AddEditCreditCardFragment.createView$lambda$27(view);
                }
            });
            ((DpayHyperionPickerTextField) view.findViewById(R.id.creditStatePickerField)).setValidationFieldListener(new DpayHyperionAbstractFloatLabelTextField.ValidationFieldListener() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment$$ExternalSyntheticLambda27
                @Override // com.disney.wdpro.paymentsui.view.input.DpayHyperionAbstractFloatLabelTextField.ValidationFieldListener
                public final void onValidationErrorFired() {
                    AddEditCreditCardFragment.createView$lambda$28(view);
                }
            });
            ((DpayHyperionContentAwareTextField) view.findViewById(R.id.creditPhoneNumberField)).setValidationFieldListener(new DpayHyperionAbstractFloatLabelTextField.ValidationFieldListener() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment$$ExternalSyntheticLambda28
                @Override // com.disney.wdpro.paymentsui.view.input.DpayHyperionAbstractFloatLabelTextField.ValidationFieldListener
                public final void onValidationErrorFired() {
                    AddEditCreditCardFragment.createView$lambda$29(view);
                }
            });
            ((DpayHyperionContentAwareTextField) view.findViewById(R.id.creditPostalCodeField)).setValidationFieldListener(new DpayHyperionAbstractFloatLabelTextField.ValidationFieldListener() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment$$ExternalSyntheticLambda29
                @Override // com.disney.wdpro.paymentsui.view.input.DpayHyperionAbstractFloatLabelTextField.ValidationFieldListener
                public final void onValidationErrorFired() {
                    AddEditCreditCardFragment.createView$lambda$30(view);
                }
            });
            ((DpayHyperionContentAwareTextField) view.findViewById(R.id.expDateField)).setValidationFieldListener(new DpayHyperionAbstractFloatLabelTextField.ValidationFieldListener() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment$$ExternalSyntheticLambda30
                @Override // com.disney.wdpro.paymentsui.view.input.DpayHyperionAbstractFloatLabelTextField.ValidationFieldListener
                public final void onValidationErrorFired() {
                    AddEditCreditCardFragment.createView$lambda$31(view);
                }
            });
            ((DpayHyperionContentAwareTextField) view.findViewById(R.id.creditCityField)).addFilter(new InputFilter.LengthFilter(28));
            ((DpayHyperionContentAwareTextField) view.findViewById(R.id.creditCityField)).addFilter(this.cityFilter);
            DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField6 = (DpayHyperionContentAwareTextField) view.findViewById(R.id.creditCityField);
            String errorFromCopy4 = cardValidator.getErrorFromCopy("city", "minlength");
            if (errorFromCopy4 == null) {
                errorFromCopy4 = getString(R.string.payment_city_length_error);
                Intrinsics.checkNotNullExpressionValue(errorFromCopy4, "getString(R.string.payment_city_length_error)");
            }
            dpayHyperionContentAwareTextField6.addValidator(new AbstractValidator(errorFromCopy4) { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment.createView.26
                public boolean validate(String input) {
                    ((TextView) AddEditCreditCardFragment.this._$_findCachedViewById(R.id.creditCityErrorLabel)).setText(((AbstractValidator) this).errorMessage);
                    if (input == null) {
                        return false;
                    }
                    CardValidator.INSTANCE.getValidatorRules();
                    throw null;
                }
            });
            DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField7 = (DpayHyperionContentAwareTextField) view.findViewById(R.id.creditCityField);
            String errorFromCopy5 = cardValidator.getErrorFromCopy("city", "required");
            if (errorFromCopy5 == null) {
                errorFromCopy5 = getString(R.string.payment_city_error);
                Intrinsics.checkNotNullExpressionValue(errorFromCopy5, "getString(R.string.payment_city_error)");
            }
            dpayHyperionContentAwareTextField7.addValidator(new AbstractValidator(errorFromCopy5) { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment.createView.27
                public boolean validate(String input) {
                    ((TextView) AddEditCreditCardFragment.this._$_findCachedViewById(R.id.creditCityErrorLabel)).setText(((AbstractValidator) this).errorMessage);
                    if (input != null) {
                        return CardValidator.INSTANCE.validateCity(input);
                    }
                    return false;
                }
            });
            List<Validator> validators4 = ((DpayHyperionContentAwareTextField) view.findViewById(R.id.creditPostalCodeField)).getValidators();
            CreditCardEntryViewModel creditCardEntryViewModel9 = this.viewModel;
            if (creditCardEntryViewModel9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                creditCardEntryViewModel9 = null;
            }
            validators4.add(creditCardEntryViewModel9.getPostalCodeValidator());
            ((DpayHyperionContentAwareTextField) view.findViewById(R.id.creditPostalCodeField)).addFilter(new InputFilter.LengthFilter(10));
            ((DpayHyperionPickerTextField) view.findViewById(R.id.creditCountryPickerField)).setClearButtonEnable(false);
            this.usCanPhoneValidator.setErrorMessage(getResources().getString(R.string.payment_phone_num_error_us_can));
            this.phoneValidator.setErrorMessage(getResources().getString(R.string.payment_phone_num_error));
            CreditCardEntryViewModel creditCardEntryViewModel10 = this.viewModel;
            if (creditCardEntryViewModel10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                creditCardEntryViewModel10 = null;
            }
            if (Intrinsics.areEqual(creditCardEntryViewModel10.getPhoneCountry(), Locale.US.getCountry())) {
                ((DpayHyperionContentAwareTextField) view.findViewById(R.id.creditPhoneNumberField)).getValidators().add(this.usCanPhoneValidator);
                ((DpayHyperionContentAwareTextField) view.findViewById(R.id.creditPhoneNumberField)).setErrorMessage(this.usCanPhoneValidator.getErrorMessage());
            } else {
                CreditCardEntryViewModel creditCardEntryViewModel11 = this.viewModel;
                if (creditCardEntryViewModel11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    creditCardEntryViewModel11 = null;
                }
                if (Intrinsics.areEqual(creditCardEntryViewModel11.getPhoneCountry(), Locale.CANADA.getCountry())) {
                    ((DpayHyperionContentAwareTextField) view.findViewById(R.id.creditPhoneNumberField)).getValidators().add(this.usCanPhoneValidator);
                    ((DpayHyperionContentAwareTextField) view.findViewById(R.id.creditPhoneNumberField)).setErrorMessage(this.usCanPhoneValidator.getErrorMessage());
                } else {
                    ((DpayHyperionContentAwareTextField) view.findViewById(R.id.creditPhoneNumberField)).getValidators().add(this.phoneValidator);
                    ((DpayHyperionContentAwareTextField) view.findViewById(R.id.creditPhoneNumberField)).setErrorMessage(this.phoneValidator.getErrorMessage());
                }
            }
            CreditCardEntryViewModel creditCardEntryViewModel12 = this.viewModel;
            if (creditCardEntryViewModel12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                creditCardEntryViewModel12 = null;
            }
            creditCardEntryViewModel12.getTokenizeError().observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment$$ExternalSyntheticLambda31
                public final void onChanged(Object obj) {
                    AddEditCreditCardFragment.createView$lambda$33(view, this, (Throwable) obj);
                }
            });
            CreditCardEntryViewModel creditCardEntryViewModel13 = this.viewModel;
            if (creditCardEntryViewModel13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                creditCardEntryViewModel13 = null;
            }
            creditCardEntryViewModel13.getEncryptedCardNumber().observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment$$ExternalSyntheticLambda32
                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
                public final void onChanged(Object obj) throws UninitializedPropertyAccessException {
                    AddEditCreditCardFragment.createView$lambda$36(view, this, (String) obj);
                }
            });
            CreditCardEntryViewModel creditCardEntryViewModel14 = this.viewModel;
            if (creditCardEntryViewModel14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                creditCardEntryViewModel14 = null;
            }
            creditCardEntryViewModel14.getIssuer().observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment$$ExternalSyntheticLambda33
                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
                public final void onChanged(Object obj) throws UninitializedPropertyAccessException {
                    AddEditCreditCardFragment.createView$lambda$39(this.f$0, view, (IssuerNameEnum) obj);
                }
            });
            CreditCardEntryViewModel creditCardEntryViewModel15 = this.viewModel;
            if (creditCardEntryViewModel15 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                creditCardEntryViewModel = creditCardEntryViewModel15;
            }
            creditCardEntryViewModel.getReadyToAdd().observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment$$ExternalSyntheticLambda35
                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
                public final void onChanged(Object obj) throws UninitializedPropertyAccessException {
                    AddEditCreditCardFragment.createView$lambda$41(this.f$0, view, (Boolean) obj);
                }
            });
            LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.scanCardImage);
            linearLayout.setVisibility(this.cameraVisibility);
            linearLayout.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment$$ExternalSyntheticLambda36
                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) throws UninitializedPropertyAccessException {
                    AddEditCreditCardFragment.createView$lambda$43$lambda$42(this.f$0, view2);
                }
            });
            return view;
        }
        cardValidator.getValidatorRules();
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public static final void createView$lambda$14(final AddEditCreditCardFragment this$0, DisplayCard displayCard) throws UninitializedPropertyAccessException {
        DisplayCard displayCard2;
        Unit unit;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (displayCard != null) {
            final PaymentViewModel paymentViewModel = this$0.payViewModel;
            if (paymentViewModel != null) {
                paymentViewModel.removeCreditCards();
                paymentViewModel.getReadyStatus().observe(this$0.getViewLifecycleOwner(), new Observer() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment$$ExternalSyntheticLambda46
                    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
                    public final void onChanged(Object obj) throws UninitializedPropertyAccessException {
                        AddEditCreditCardFragment.createView$lambda$14$lambda$13$lambda$11$lambda$10(this.f$0, paymentViewModel, (Boolean) obj);
                    }
                });
                displayCard2 = displayCard;
                PaymentViewModel.addCreditCard$default(paymentViewModel, displayCard2, false, false, 6, null);
                unit = Unit.INSTANCE;
            } else {
                displayCard2 = displayCard;
                unit = null;
            }
            if (unit == null) {
                this$0.addCreditCard(displayCard2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public static final void createView$lambda$14$lambda$13$lambda$11$lambda$10(AddEditCreditCardFragment this$0, PaymentViewModel vm, Boolean bool) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(vm, "$vm");
        if (bool != null) {
            OnPaymentAddEditCreditNavigationListener onPaymentAddEditCreditNavigationListener = this$0.onPaymentAddEditCreditNavigationListener;
            if (onPaymentAddEditCreditNavigationListener == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
                onPaymentAddEditCreditNavigationListener = null;
            }
            onPaymentAddEditCreditNavigationListener.onReadyToProcess(bool.booleanValue(), vm.basicCardDetails());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public static final void createView$lambda$15(AddEditCreditCardFragment this$0, View view) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        CreditCardEntryViewModel creditCardEntryViewModel = this$0.viewModel;
        if (creditCardEntryViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            creditCardEntryViewModel = null;
        }
        creditCardEntryViewModel.saveCard();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createView$lambda$16(View view) {
        Intrinsics.checkNotNullParameter(view, "$view");
        ((TextView) view.findViewById(R.id.creditCardNumberErrorLabel)).setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createView$lambda$17(View view) {
        Intrinsics.checkNotNullParameter(view, "$view");
        ((TextView) view.findViewById(R.id.cardHolderNameErrorLabel)).setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createView$lambda$18(View view) {
        Intrinsics.checkNotNullParameter(view, "$view");
        ((TextView) view.findViewById(R.id.creditSecurityCodeErrorLabel)).setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createView$lambda$20(View view) {
        Intrinsics.checkNotNullParameter(view, "$view");
        ((TextView) view.findViewById(R.id.creditCountryErrorLabel)).setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    /* JADX WARN: Code duplicated, block: B:19:0x006b  */
    public static final void createView$lambda$21(View view, AddEditCreditCardFragment this$0, View view2, boolean z) throws UninitializedPropertyAccessException {
        Editable phoneNumber;
        Intrinsics.checkNotNullParameter(view, "$view");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (z || (phoneNumber = ((DpayHyperionContentAwareTextField) view.findViewById(R.id.creditPhoneNumberField)).getEditText().getText()) == null || phoneNumber.length() == 0) {
            return;
        }
        Intrinsics.checkNotNullExpressionValue(phoneNumber, "phoneNumber");
        String strReplace = new Regex("[^\\d]").replace(phoneNumber, "");
        CreditCardEntryViewModel creditCardEntryViewModel = this$0.viewModel;
        PhoneNumberFormattingTextWatcher phoneNumberFormattingTextWatcher = null;
        if (creditCardEntryViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            creditCardEntryViewModel = null;
        }
        if (Intrinsics.areEqual(creditCardEntryViewModel.getPhoneCountry(), Locale.US.getCountry())) {
            strReplace = new Regex("^[01]+").replaceFirst(strReplace, "");
        } else {
            CreditCardEntryViewModel creditCardEntryViewModel2 = this$0.viewModel;
            if (creditCardEntryViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                creditCardEntryViewModel2 = null;
            }
            if (Intrinsics.areEqual(creditCardEntryViewModel2.getPhoneCountry(), Locale.CANADA.getCountry())) {
                strReplace = new Regex("^[01]+").replaceFirst(strReplace, "");
            }
        }
        ((DpayHyperionContentAwareTextField) view.findViewById(R.id.creditPhoneNumberField)).getEditText().setText(strReplace);
        EditText editText = ((DpayHyperionContentAwareTextField) view.findViewById(R.id.creditPhoneNumberField)).getEditText();
        PhoneNumberFormattingTextWatcher phoneNumberFormattingTextWatcher2 = this$0.activePhoneFormatter;
        if (phoneNumberFormattingTextWatcher2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("activePhoneFormatter");
            phoneNumberFormattingTextWatcher2 = null;
        }
        editText.removeTextChangedListener(phoneNumberFormattingTextWatcher2);
        CreditCardEntryViewModel creditCardEntryViewModel3 = this$0.viewModel;
        if (creditCardEntryViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            creditCardEntryViewModel3 = null;
        }
        this$0.activePhoneFormatter = new PhoneNumberFormattingTextWatcher(creditCardEntryViewModel3.getPhoneCountry());
        EditText editText2 = ((DpayHyperionContentAwareTextField) view.findViewById(R.id.creditPhoneNumberField)).getEditText();
        PhoneNumberFormattingTextWatcher phoneNumberFormattingTextWatcher3 = this$0.activePhoneFormatter;
        if (phoneNumberFormattingTextWatcher3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("activePhoneFormatter");
            phoneNumberFormattingTextWatcher3 = null;
        }
        editText2.addTextChangedListener(phoneNumberFormattingTextWatcher3);
        PhoneNumberFormattingTextWatcher phoneNumberFormattingTextWatcher4 = this$0.activePhoneFormatter;
        if (phoneNumberFormattingTextWatcher4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("activePhoneFormatter");
        } else {
            phoneNumberFormattingTextWatcher = phoneNumberFormattingTextWatcher4;
        }
        phoneNumberFormattingTextWatcher.afterTextChanged(((DpayHyperionContentAwareTextField) view.findViewById(R.id.creditPhoneNumberField)).getEditText().getText());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean createView$lambda$22(String str) {
        return CardValidator.INSTANCE.validateAddressLine(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean createView$lambda$23(String str) {
        return CardValidator.INSTANCE.validateOtherAddressLine(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createView$lambda$24(View view) {
        Intrinsics.checkNotNullParameter(view, "$view");
        ((TextView) view.findViewById(R.id.creditAddressLineOneErrorLabel)).setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createView$lambda$25(View view) {
        Intrinsics.checkNotNullParameter(view, "$view");
        ((TextView) view.findViewById(R.id.creditAddressLineTwoErrorLabel)).setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createView$lambda$26(View view) {
        Intrinsics.checkNotNullParameter(view, "$view");
        ((TextView) view.findViewById(R.id.creditCityErrorLabel)).setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createView$lambda$27(View view) {
        Intrinsics.checkNotNullParameter(view, "$view");
        ((TextView) view.findViewById(R.id.creditStateErrorLabel)).setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createView$lambda$28(View view) {
        Intrinsics.checkNotNullParameter(view, "$view");
        ((TextView) view.findViewById(R.id.creditStateErrorLabel)).setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createView$lambda$29(View view) {
        Intrinsics.checkNotNullParameter(view, "$view");
        ((TextView) view.findViewById(R.id.creditPhoneNumberErrorLabel)).setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createView$lambda$30(View view) {
        Intrinsics.checkNotNullParameter(view, "$view");
        ((TextView) view.findViewById(R.id.creditPostalCodeErrorLabel)).setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createView$lambda$31(View view) {
        Intrinsics.checkNotNullParameter(view, "$view");
        ((TextView) view.findViewById(R.id.expDateErrorLabel)).setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createView$lambda$33(View view, AddEditCreditCardFragment this$0, Throwable th) {
        Intrinsics.checkNotNullParameter(view, "$view");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (th != null) {
            ((LinearLayout) view.findViewById(R.id.scanCardImage)).setVisibility(this$0.cameraVisibility);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("ERROR", th);
            ((BaseFragment) this$0).crashHelper.recordCustomEvent("Failed to Tokenize CC", "Tokenize failure", linkedHashMap);
            ((DpayHyperionContentAwareTextField) view.findViewById(R.id.creditCardNumberField)).showNotValid(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public static final void createView$lambda$36(View view, AddEditCreditCardFragment this$0, String str) throws UninitializedPropertyAccessException {
        PaymentViewModel paymentViewModel;
        Intrinsics.checkNotNullParameter(view, "$view");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (str != null) {
            ((DpayHyperionContentAwareTextField) view.findViewById(R.id.creditCardNumberField)).setText(str);
            ((DpayHyperionContentAwareTextField) view.findViewById(R.id.creditCardNumberField)).getEditText().setSelection(str.length());
            CreditCardEntryViewModel creditCardEntryViewModel = this$0.viewModel;
            CreditCardEntryViewModel creditCardEntryViewModel2 = null;
            if (creditCardEntryViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                creditCardEntryViewModel = null;
            }
            if (!creditCardEntryViewModel.getEditMode() && (paymentViewModel = this$0.payViewModel) != null) {
                CreditCardEntryViewModel creditCardEntryViewModel3 = this$0.viewModel;
                if (creditCardEntryViewModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    creditCardEntryViewModel3 = null;
                }
                if (ErrorExentionsKt.isCardInWalletOrOrder(paymentViewModel, creditCardEntryViewModel3)) {
                    CreditCardEntryViewModel creditCardEntryViewModel4 = this$0.viewModel;
                    if (creditCardEntryViewModel4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    } else {
                        creditCardEntryViewModel2 = creditCardEntryViewModel4;
                    }
                    creditCardEntryViewModel2.setDuplicate(true);
                    DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField = (DpayHyperionContentAwareTextField) view.findViewById(R.id.creditCardNumberField);
                    TextView textView = (TextView) view.findViewById(R.id.creditCardNumberErrorLabel);
                    String duplicateCardLabel = ContentCopyHelperKt.getDuplicateCardLabel(CardValidator.INSTANCE.getContentCopyData());
                    if (duplicateCardLabel == null) {
                        duplicateCardLabel = dpayHyperionContentAwareTextField.getResources().getString(R.string.payment_duplicate_error);
                    }
                    textView.setText(duplicateCardLabel);
                    dpayHyperionContentAwareTextField.showNotValid(true);
                    return;
                }
            }
            CreditCardEntryViewModel creditCardEntryViewModel5 = this$0.viewModel;
            if (creditCardEntryViewModel5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                creditCardEntryViewModel5 = null;
            }
            creditCardEntryViewModel5.setDuplicate(false);
            ((DpayHyperionContentAwareTextField) view.findViewById(R.id.creditCardNumberField)).setHelperText(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public static final void createView$lambda$39(AddEditCreditCardFragment this$0, View view, IssuerNameEnum issuerNameEnum) throws UninitializedPropertyAccessException {
        InputFilter.LengthFilter[] lengthFilterArr;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(view, "$view");
        Unit unit = null;
        if (issuerNameEnum != null) {
            ((LinearLayout) view.findViewById(R.id.scanCardImage)).setVisibility(8);
            EditText editText = ((DpayHyperionContentAwareTextField) view.findViewById(R.id.creditSecurityCodeField)).getEditText();
            if (issuerNameEnum == IssuerNameEnum.AMX) {
                lengthFilterArr = new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(4)};
            } else {
                lengthFilterArr = new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(3)};
            }
            editText.setFilters(lengthFilterArr);
            this$0.updateAddressFields(this$0.fullAddress());
            Unit unit2 = this$0.viewModel;
            if (unit2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                unit = unit2;
            }
            unit.checkFormValidity$dpay_ui_release();
            unit = Unit.INSTANCE;
        }
        if (unit == null) {
            ((LinearLayout) view.findViewById(R.id.scanCardImage)).setVisibility(this$0.cameraVisibility);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public static final void createView$lambda$41(AddEditCreditCardFragment this$0, View view, Boolean bool) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(view, "$view");
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            if (!this$0.formOnly) {
                ((Button) view.findViewById(R.id.creditSavePaymentCard)).setEnabled(zBooleanValue);
                return;
            }
            OnPaymentAddEditCreditNavigationListener onPaymentAddEditCreditNavigationListener = null;
            CreditCardEntryViewModel creditCardEntryViewModel = null;
            if (zBooleanValue) {
                CreditCardEntryViewModel creditCardEntryViewModel2 = this$0.viewModel;
                if (creditCardEntryViewModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                } else {
                    creditCardEntryViewModel = creditCardEntryViewModel2;
                }
                creditCardEntryViewModel.saveCard();
                return;
            }
            OnPaymentAddEditCreditNavigationListener onPaymentAddEditCreditNavigationListener2 = this$0.onPaymentAddEditCreditNavigationListener;
            if (onPaymentAddEditCreditNavigationListener2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
            } else {
                onPaymentAddEditCreditNavigationListener = onPaymentAddEditCreditNavigationListener2;
            }
            onPaymentAddEditCreditNavigationListener.onReadyToProcess(false, CollectionsKt.emptyList());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public static final void createView$lambda$43$lambda$42(AddEditCreditCardFragment this$0, View view) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        OnPaymentAddEditCreditNavigationListener onPaymentAddEditCreditNavigationListener = this$0.onPaymentAddEditCreditNavigationListener;
        if (onPaymentAddEditCreditNavigationListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
            onPaymentAddEditCreditNavigationListener = null;
        }
        onPaymentAddEditCreditNavigationListener.trackAction(PaymentsAnalyticsEvent.AddCard_Scan, MapsKt.emptyMap());
        if (this$0.enableMicroBlink == null) {
            this$0.checkMicroBlinkCompat();
        }
        if (Intrinsics.areEqual(this$0.enableMicroBlink, Boolean.TRUE)) {
            LogInstrumentation.d("MicroBlink", "BlinkCard is supported!");
            this$0.launchMicroBlinkActivity();
        } else {
            this$0.launchCardIOActivity();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    static /* synthetic */ void viewCreated$default(AddEditCreditCardFragment addEditCreditCardFragment, View view, boolean z, int i, Object obj) throws UninitializedPropertyAccessException {
        if ((i & 2) != 0) {
            z = false;
        }
        addEditCreditCardFragment.viewCreated(view, z);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    /* JADX WARN: Code duplicated, block: B:112:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:183:0x0120 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:184:0x0121 A[EDGE_INSN: B:184:0x0121->B:67:0x0121 BREAK  A[LOOP:1: B:61:0x0108->B:65:0x011d], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:59:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:62:0x010a  */
    /* JADX WARN: Code duplicated, block: B:65:0x011d A[LOOP:1: B:61:0x0108->B:65:0x011d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:68:0x0123  */
    private final void viewCreated(final View view, boolean loadingFomCamera) throws UninitializedPropertyAccessException {
        CreditCardEntryViewModel creditCardEntryViewModel;
        Country[] countryList;
        int length;
        int i;
        Country country;
        int i2;
        String saveToProfileLabel;
        String saveToProfileSubLabel;
        String saveToProfileDisclaimer;
        PaymentViewModel paymentViewModel;
        Country country2;
        int i3;
        CreditCardEntryViewModel creditCardEntryViewModel2 = null;
        if (!loadingFomCamera) {
            DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField = (DpayHyperionContentAwareTextField) view.findViewById(R.id.creditSecurityCodeField);
            CreditCardEntryViewModel creditCardEntryViewModel3 = this.viewModel;
            if (creditCardEntryViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                creditCardEntryViewModel3 = null;
            }
            if (creditCardEntryViewModel3.getShowSecurityCode()) {
                CreditCardEntryViewModel creditCardEntryViewModel4 = this.viewModel;
                if (creditCardEntryViewModel4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    creditCardEntryViewModel4 = null;
                }
                creditCardEntryViewModel4.checkFormValidity$dpay_ui_release();
                DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField2 = (DpayHyperionContentAwareTextField) view.findViewById(R.id.creditSecurityCodeField);
                Intrinsics.checkNotNullExpressionValue(dpayHyperionContentAwareTextField2, "view.creditSecurityCodeField");
                clearFloatingLabel(dpayHyperionContentAwareTextField2);
                ((DpayHyperionContentAwareTextField) view.findViewById(R.id.creditSecurityCodeField)).hideLabel();
                i3 = 0;
            } else {
                CreditCardEntryViewModel creditCardEntryViewModel5 = this.viewModel;
                if (creditCardEntryViewModel5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    creditCardEntryViewModel5 = null;
                }
                creditCardEntryViewModel5.checkFormValidity$dpay_ui_release();
                i3 = 8;
            }
            dpayHyperionContentAwareTextField.setVisibility(i3);
        }
        CreditCardEntryViewModel creditCardEntryViewModel6 = this.viewModel;
        if (creditCardEntryViewModel6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            creditCardEntryViewModel6 = null;
        }
        String securityCode = creditCardEntryViewModel6.getSecurityCode();
        if (securityCode != null && !StringsKt.isBlank(securityCode)) {
            ((DpayHyperionContentAwareTextField) view.findViewById(R.id.creditSecurityCodeField)).setText(securityCode);
        }
        CreditCardEntryViewModel creditCardEntryViewModel7 = this.viewModel;
        if (creditCardEntryViewModel7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            creditCardEntryViewModel7 = null;
        }
        String expirationDate = creditCardEntryViewModel7.getExpirationDate();
        if (expirationDate != null) {
            ((DpayHyperionContentAwareTextField) view.findViewById(R.id.expDateField)).setText(CardValidator.INSTANCE.addSlashToFourDigitDate(expirationDate));
            checkYearAndMonthValidity();
        }
        CreditCardEntryViewModel creditCardEntryViewModel8 = this.viewModel;
        if (creditCardEntryViewModel8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            creditCardEntryViewModel8 = null;
        }
        String cardHolderName = creditCardEntryViewModel8.getCardHolderName();
        if (cardHolderName != null) {
            ((DpayHyperionContentAwareTextField) view.findViewById(R.id.cardHolderNameField)).setText(cardHolderName);
        }
        CreditCardEntryViewModel creditCardEntryViewModel9 = this.viewModel;
        if (creditCardEntryViewModel9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            creditCardEntryViewModel9 = null;
        }
        Address billingAddress = creditCardEntryViewModel9.getBillingAddress();
        if (billingAddress != null) {
            String country3 = billingAddress.getCountry();
            Intrinsics.checkNotNullExpressionValue(country3, "address.country");
            if (!StringsKt.isBlank(country3)) {
                CreditCardEntryViewModel creditCardEntryViewModel10 = this.viewModel;
                if (creditCardEntryViewModel10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    creditCardEntryViewModel10 = null;
                }
                Country[] countryList2 = creditCardEntryViewModel10.getCountryList();
                int length2 = countryList2.length;
                int i4 = 0;
                while (true) {
                    if (i4 >= length2) {
                        country2 = null;
                        break;
                    }
                    country2 = countryList2[i4];
                    if (Intrinsics.areEqual(country2.getIso2(), billingAddress.getCountry())) {
                        break;
                    } else {
                        i4++;
                    }
                }
                if (country2 != null) {
                    changeAddressCountry(country2);
                    updateAddressFields(billingAddress);
                }
            } else {
                creditCardEntryViewModel = this.viewModel;
                if (creditCardEntryViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    creditCardEntryViewModel = null;
                }
                countryList = creditCardEntryViewModel.getCountryList();
                length = countryList.length;
                i = 0;
                while (true) {
                    if (i < length) {
                        country = null;
                        break;
                    }
                    country = countryList[i];
                    if (Intrinsics.areEqual(country.getIso2(), Locale.US.getCountry())) {
                        break;
                    } else {
                        i++;
                    }
                }
                if (country != null) {
                    ((DpayHyperionPickerTextField) view.findViewById(R.id.creditCountryPickerField)).setSelectedEntry(country);
                    changeAddressCountry(country);
                }
            }
        } else {
            creditCardEntryViewModel = this.viewModel;
            if (creditCardEntryViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                creditCardEntryViewModel = null;
            }
            countryList = creditCardEntryViewModel.getCountryList();
            length = countryList.length;
            i = 0;
            while (true) {
                if (i < length) {
                    country = null;
                    break;
                }
                country = countryList[i];
                if (Intrinsics.areEqual(country.getIso2(), Locale.US.getCountry())) {
                    break;
                    break;
                }
                i++;
            }
            if (country != null) {
                ((DpayHyperionPickerTextField) view.findViewById(R.id.creditCountryPickerField)).setSelectedEntry(country);
                changeAddressCountry(country);
            }
        }
        CreditCardEntryViewModel creditCardEntryViewModel11 = this.viewModel;
        if (creditCardEntryViewModel11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            creditCardEntryViewModel11 = null;
        }
        String countryCode = creditCardEntryViewModel11.getCountryCode();
        if (countryCode != null && !StringsKt.isBlank(countryCode)) {
            DpayHyperionInternationalPhoneNumberPicker dpayHyperionInternationalPhoneNumberPicker = (DpayHyperionInternationalPhoneNumberPicker) view.findViewById(R.id.creditCountryCodePicker);
            CreditCardEntryViewModel creditCardEntryViewModel12 = this.viewModel;
            if (creditCardEntryViewModel12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                creditCardEntryViewModel12 = null;
            }
            String countryCode2 = creditCardEntryViewModel12.getCountryCode();
            dpayHyperionInternationalPhoneNumberPicker.setSelectedCountryByDialCode(countryCode2 != null ? StringsKt.replace$default(countryCode2, "+", "", false, 4, (Object) null) : null);
        } else {
            ((DpayHyperionInternationalPhoneNumberPicker) view.findViewById(R.id.creditCountryCodePicker)).setSelectedCountryByCountryCode(Locale.US.getCountry());
        }
        CreditCardEntryViewModel creditCardEntryViewModel13 = this.viewModel;
        if (creditCardEntryViewModel13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            creditCardEntryViewModel13 = null;
        }
        String phoneNumber = creditCardEntryViewModel13.getPhoneNumber();
        if (phoneNumber != null) {
            DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField3 = (DpayHyperionContentAwareTextField) view.findViewById(R.id.creditPhoneNumberField);
            CreditCardEntryViewModel creditCardEntryViewModel14 = this.viewModel;
            if (creditCardEntryViewModel14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                creditCardEntryViewModel14 = null;
            }
            dpayHyperionContentAwareTextField3.setText(PhoneNumberUtils.formatNumber(phoneNumber, creditCardEntryViewModel14.getPhoneCountry()));
            EditText editText = ((DpayHyperionContentAwareTextField) view.findViewById(R.id.creditPhoneNumberField)).getEditText();
            String text = ((DpayHyperionContentAwareTextField) view.findViewById(R.id.creditPhoneNumberField)).getText();
            Intrinsics.checkNotNullExpressionValue(text, "view.creditPhoneNumberField.text");
            editText.setContentDescription(new Regex("[0-9](?!$)").replace(text, "$0 "));
        }
        DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField4 = (DpayHyperionContentAwareTextField) view.findViewById(R.id.creditCardNumberField);
        if (dpayHyperionContentAwareTextField4 != null) {
            dpayHyperionContentAwareTextField4.addOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment$$ExternalSyntheticLambda1
                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view2, boolean z) throws UninitializedPropertyAccessException {
                    AddEditCreditCardFragment.viewCreated$lambda$52(view, this, view2, z);
                }
            });
        }
        ((DpayHyperionContentAwareTextField) view.findViewById(R.id.creditSecurityCodeField)).addOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment$$ExternalSyntheticLambda12
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view2, boolean z) {
                AddEditCreditCardFragment.viewCreated$lambda$53(this.f$0, view, view2, z);
            }
        });
        ((DpayHyperionContentAwareTextField) view.findViewById(R.id.cardHolderNameField)).addOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment$$ExternalSyntheticLambda13
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view2, boolean z) {
                AddEditCreditCardFragment.viewCreated$lambda$55(this.f$0, view, view2, z);
            }
        });
        ((DpayHyperionPickerTextField) view.findViewById(R.id.creditCountryPickerField)).addOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment$$ExternalSyntheticLambda14
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view2, boolean z) {
                AddEditCreditCardFragment.viewCreated$lambda$56(this.f$0, view, view2, z);
            }
        });
        ((DpayHyperionContentAwareTextField) view.findViewById(R.id.expDateField)).addOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment$$ExternalSyntheticLambda15
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view2, boolean z) throws UninitializedPropertyAccessException {
                AddEditCreditCardFragment.viewCreated$lambda$57(this.f$0, view2, z);
            }
        });
        DpayHyperionCheckBox dpayHyperionCheckBox = (DpayHyperionCheckBox) view.findViewById(R.id.creditSaveCardToProfile);
        CreditCardEntryViewModel creditCardEntryViewModel15 = this.viewModel;
        if (creditCardEntryViewModel15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            creditCardEntryViewModel15 = null;
        }
        if (creditCardEntryViewModel15.getShowSaveCardOption()) {
            CreditCardEntryViewModel creditCardEntryViewModel16 = this.viewModel;
            if (creditCardEntryViewModel16 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                creditCardEntryViewModel16 = null;
            }
            if (creditCardEntryViewModel16.getEditMode() && CardValidator.INSTANCE.getFinancialSettingsHelper().getShowWallet()) {
                ((TextView) view.findViewById(R.id.creditSaveCardToProfileHint)).setPadding(getResources().getDimensionPixelOffset(R.dimen.zero_dimen), getResources().getDimensionPixelOffset(R.dimen.margin_xxlarge), ((TextView) view.findViewById(R.id.creditSaveCardToProfileHint)).getPaddingRight(), ((TextView) view.findViewById(R.id.creditSaveCardToProfileHint)).getPaddingBottom());
                ((TextView) view.findViewById(R.id.creditSaveCardToProfileHint)).setVisibility(8);
                ((TextView) view.findViewById(R.id.creditSaveCardToProfileDisclaimer)).setVisibility(8);
                i2 = 8;
            } else {
                ((TextView) view.findViewById(R.id.creditSaveCardToProfileHint)).setPadding(getResources().getDimensionPixelOffset(R.dimen.margin_xxxlarge), ((TextView) view.findViewById(R.id.creditSaveCardToProfileHint)).getPaddingTop(), ((TextView) view.findViewById(R.id.creditSaveCardToProfileHint)).getPaddingRight(), ((TextView) view.findViewById(R.id.creditSaveCardToProfileHint)).getPaddingBottom());
                ((TextView) view.findViewById(R.id.creditSaveCardToProfileHint)).setVisibility(0);
                ((TextView) view.findViewById(R.id.creditSaveCardToProfileDisclaimer)).setVisibility(0);
                i2 = 0;
            }
        } else {
            ((TextView) view.findViewById(R.id.creditSaveCardToProfileHint)).setPadding(getResources().getDimensionPixelOffset(R.dimen.zero_dimen), getResources().getDimensionPixelOffset(R.dimen.margin_xxlarge), ((TextView) view.findViewById(R.id.creditSaveCardToProfileHint)).getPaddingRight(), ((TextView) view.findViewById(R.id.creditSaveCardToProfileHint)).getPaddingBottom());
            ((TextView) view.findViewById(R.id.creditSaveCardToProfileHint)).setVisibility(8);
            ((TextView) view.findViewById(R.id.creditSaveCardToProfileDisclaimer)).setVisibility(8);
            i2 = 8;
        }
        dpayHyperionCheckBox.setVisibility(i2);
        DpayHyperionCheckBox dpayHyperionCheckBox2 = (DpayHyperionCheckBox) view.findViewById(R.id.creditSaveCardToProfile);
        CreditCardEntryViewModel creditCardEntryViewModel17 = this.viewModel;
        if (creditCardEntryViewModel17 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            creditCardEntryViewModel17 = null;
        }
        if (creditCardEntryViewModel17.getReplacingCardOnFile()) {
            saveToProfileLabel = CardValidator.INSTANCE.getSaveToProfileLabel();
            if (saveToProfileLabel == null) {
                saveToProfileLabel = getString(R.string.payment_replace_card);
                Intrinsics.checkNotNullExpressionValue(saveToProfileLabel, "getString(R.string.payment_replace_card)");
            }
        } else {
            saveToProfileLabel = CardValidator.INSTANCE.getSaveToProfileLabel();
            if (saveToProfileLabel == null) {
                saveToProfileLabel = getString(R.string.payment_save_to_profile);
                Intrinsics.checkNotNullExpressionValue(saveToProfileLabel, "getString(R.string.payment_save_to_profile)");
            }
        }
        dpayHyperionCheckBox2.setText(saveToProfileLabel);
        TextView textView = (TextView) view.findViewById(R.id.creditSaveCardToProfileHint);
        CreditCardEntryViewModel creditCardEntryViewModel18 = this.viewModel;
        if (creditCardEntryViewModel18 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            creditCardEntryViewModel18 = null;
        }
        String str = "";
        if (creditCardEntryViewModel18.getEditMode() && CardValidator.INSTANCE.getFinancialSettingsHelper().getShowWallet()) {
            saveToProfileSubLabel = "";
        } else if (((DpayHyperionCheckBox) view.findViewById(R.id.creditSaveCardToProfile)).getVisibility() == 0) {
            saveToProfileSubLabel = CardValidator.INSTANCE.getSaveToProfileSubLabel();
            if (saveToProfileSubLabel == null) {
                saveToProfileSubLabel = getString(R.string.payment_save_card_info);
                Intrinsics.checkNotNullExpressionValue(saveToProfileSubLabel, "getString(R.string.payment_save_card_info)");
            }
        } else {
            saveToProfileSubLabel = CardValidator.INSTANCE.getSaveToProfileSubLabel();
            if (saveToProfileSubLabel == null) {
                saveToProfileSubLabel = getString(R.string.payment_save_card_info);
                Intrinsics.checkNotNullExpressionValue(saveToProfileSubLabel, "getString(R.string.payment_save_card_info)");
            }
        }
        textView.setText(saveToProfileSubLabel);
        TextView textView2 = (TextView) view.findViewById(R.id.creditSaveCardToProfileDisclaimer);
        CreditCardEntryViewModel creditCardEntryViewModel19 = this.viewModel;
        if (creditCardEntryViewModel19 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            creditCardEntryViewModel19 = null;
        }
        if ((!creditCardEntryViewModel19.getEditMode() || !CardValidator.INSTANCE.getFinancialSettingsHelper().getShowWallet()) && (((DpayHyperionCheckBox) view.findViewById(R.id.creditSaveCardToProfile)).getVisibility() != 0 ? (saveToProfileDisclaimer = CardValidator.INSTANCE.getSaveToProfileDisclaimer()) != null : (saveToProfileDisclaimer = CardValidator.INSTANCE.getSaveToProfileDisclaimer()) != null)) {
            str = saveToProfileDisclaimer;
        }
        textView2.setText(str);
        DpayHyperionCheckBox dpayHyperionCheckBox3 = (DpayHyperionCheckBox) view.findViewById(R.id.creditSaveCardToProfile);
        CreditCardEntryViewModel creditCardEntryViewModel20 = this.viewModel;
        if (creditCardEntryViewModel20 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            creditCardEntryViewModel20 = null;
        }
        dpayHyperionCheckBox3.setChecked(creditCardEntryViewModel20.isSaveToProfile());
        ((DpayHyperionCheckBox) view.findViewById(R.id.creditSaveCardToProfile)).setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment$$ExternalSyntheticLambda16
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) throws UninitializedPropertyAccessException {
                AddEditCreditCardFragment.viewCreated$lambda$58(this.f$0, compoundButton, z);
            }
        });
        CardValidator cardValidator = CardValidator.INSTANCE;
        if (cardValidator.getFinancialSettingsHelper().getShowWallet() && cardValidator.getFinancialSettingsHelper().getCreditWalletLimit() == 0) {
            ((LinearLayout) view.findViewById(R.id.saveToProfileLayout)).setVisibility(8);
        } else if (cardValidator.getFinancialSettingsHelper().getShowWallet() && (paymentViewModel = this.payViewModel) != null && CardHelperKt.cannotAddCCToWallet(paymentViewModel)) {
            ((TextView) view.findViewById(R.id.walletLimitPrompt)).setVisibility(0);
            LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.saveToProfileLayout);
            Intrinsics.checkNotNullExpressionValue(linearLayout, "view.saveToProfileLayout");
            DpayLayoutExtensionsKt.disableAllChildren$default(linearLayout, false, false, 2, (Object) null);
            ((TextView) view.findViewById(R.id.creditSaveCardToProfileDisclaimer)).setVisibility(8);
            ((TextView) view.findViewById(R.id.creditSaveCardToProfileHint)).setVisibility(8);
        } else {
            LinearLayout linearLayout2 = (LinearLayout) view.findViewById(R.id.saveToProfileLayout);
            Intrinsics.checkNotNullExpressionValue(linearLayout2, "view.saveToProfileLayout");
            DpayLayoutExtensionsKt.disableAllChildren$default(linearLayout2, true, false, 2, (Object) null);
            ((TextView) view.findViewById(R.id.walletLimitPrompt)).setVisibility(8);
        }
        EditText editText2 = ((DpayHyperionContentAwareTextField) view.findViewById(R.id.cardHolderNameField)).getEditText();
        Intrinsics.checkNotNullExpressionValue(editText2, "view.cardHolderNameField.editText");
        EditTextExtensionsKt.afterTextChanged(editText2, new Function1<String, Unit>() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment.viewCreated.13
            {
                super(1);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str2) throws UninitializedPropertyAccessException {
                invoke2(str2);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(String cardHolderName2) throws UninitializedPropertyAccessException {
                Intrinsics.checkNotNullParameter(cardHolderName2, "cardHolderName");
                CreditCardEntryViewModel creditCardEntryViewModel21 = AddEditCreditCardFragment.this.viewModel;
                if (creditCardEntryViewModel21 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    creditCardEntryViewModel21 = null;
                }
                creditCardEntryViewModel21.updateCardHolderName(cardHolderName2);
            }
        });
        EditText editText3 = ((DpayHyperionContentAwareTextField) view.findViewById(R.id.creditSecurityCodeField)).getEditText();
        Intrinsics.checkNotNullExpressionValue(editText3, "view.creditSecurityCodeField.editText");
        EditTextExtensionsKt.afterTextChanged(editText3, new Function1<String, Unit>() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment.viewCreated.14
            {
                super(1);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str2) throws UninitializedPropertyAccessException {
                invoke2(str2);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(String securityCode2) throws UninitializedPropertyAccessException {
                Intrinsics.checkNotNullParameter(securityCode2, "securityCode");
                CreditCardEntryViewModel creditCardEntryViewModel21 = AddEditCreditCardFragment.this.viewModel;
                if (creditCardEntryViewModel21 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    creditCardEntryViewModel21 = null;
                }
                creditCardEntryViewModel21.updateSecurityCode(securityCode2);
            }
        });
        EditText editText4 = ((DpayHyperionContentAwareTextField) view.findViewById(R.id.expDateField)).getEditText();
        Intrinsics.checkNotNullExpressionValue(editText4, "view.expDateField.editText");
        EditTextExtensionsKt.afterTextChanged(editText4, new Function1<String, Unit>() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment.viewCreated.15
            {
                super(1);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str2) throws UninitializedPropertyAccessException {
                invoke2(str2);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(String it) throws UninitializedPropertyAccessException {
                Intrinsics.checkNotNullParameter(it, "it");
                AddEditCreditCardFragment.this.exprTextWatcher(it);
                String text2 = ((DpayHyperionContentAwareTextField) AddEditCreditCardFragment.this._$_findCachedViewById(R.id.expDateField)).getText();
                Intrinsics.checkNotNullExpressionValue(text2, "expDateField.text");
                List listSplit$default = StringsKt.split$default(text2, new String[]{"/"}, false, 0, 6, (Object) null);
                CreditCardEntryViewModel creditCardEntryViewModel21 = null;
                if (listSplit$default.size() > 1) {
                    CreditCardEntryViewModel creditCardEntryViewModel22 = AddEditCreditCardFragment.this.viewModel;
                    if (creditCardEntryViewModel22 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        creditCardEntryViewModel22 = null;
                    }
                    creditCardEntryViewModel22.updateExpDate((String) listSplit$default.get(0), (String) listSplit$default.get(1), true);
                    AddEditCreditCardFragment.this.checkYearAndMonthValidity();
                } else {
                    CreditCardEntryViewModel creditCardEntryViewModel23 = AddEditCreditCardFragment.this.viewModel;
                    if (creditCardEntryViewModel23 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        creditCardEntryViewModel23 = null;
                    }
                    creditCardEntryViewModel23.updateExpDate((String) listSplit$default.get(0), "", true);
                }
                CreditCardEntryViewModel creditCardEntryViewModel24 = AddEditCreditCardFragment.this.viewModel;
                if (creditCardEntryViewModel24 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                } else {
                    creditCardEntryViewModel21 = creditCardEntryViewModel24;
                }
                creditCardEntryViewModel21.checkFormValidity$dpay_ui_release();
            }
        });
        ((DpayHyperionContentAwareTextField) view.findViewById(R.id.expDateField)).getEditText().setOnKeyListener(new View.OnKeyListener() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment$$ExternalSyntheticLambda17
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view2, int i5, KeyEvent keyEvent) {
                return AddEditCreditCardFragment.viewCreated$lambda$59(this.f$0, view2, i5, keyEvent);
            }
        });
        ((DpayHyperionContentAwareTextField) view.findViewById(R.id.creditAddressLineOneField)).addOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment$$ExternalSyntheticLambda18
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view2, boolean z) {
                AddEditCreditCardFragment.viewCreated$lambda$60(this.f$0, view, view2, z);
            }
        });
        ((DpayHyperionContentAwareTextField) view.findViewById(R.id.creditAddressLineTwoField)).addOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment$$ExternalSyntheticLambda19
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view2, boolean z) {
                AddEditCreditCardFragment.viewCreated$lambda$61(view, this, view2, z);
            }
        });
        ((DpayHyperionContentAwareTextField) view.findViewById(R.id.creditCityField)).addOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment$$ExternalSyntheticLambda20
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view2, boolean z) {
                AddEditCreditCardFragment.viewCreated$lambda$62(this.f$0, view, view2, z);
            }
        });
        ((DpayHyperionContentAwareTextField) view.findViewById(R.id.creditStateField)).addOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment$$ExternalSyntheticLambda2
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view2, boolean z) {
                AddEditCreditCardFragment.viewCreated$lambda$63(this.f$0, view, view2, z);
            }
        });
        ((DpayHyperionPickerTextField) view.findViewById(R.id.creditStatePickerField)).addOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment$$ExternalSyntheticLambda3
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view2, boolean z) {
                AddEditCreditCardFragment.viewCreated$lambda$64(this.f$0, view, view2, z);
            }
        });
        ((DpayHyperionContentAwareTextField) view.findViewById(R.id.creditPostalCodeField)).addOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment$$ExternalSyntheticLambda4
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view2, boolean z) {
                AddEditCreditCardFragment.viewCreated$lambda$65(this.f$0, view, view2, z);
            }
        });
        ((DpayHyperionContentAwareTextField) view.findViewById(R.id.creditPhoneNumberField)).addOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment$$ExternalSyntheticLambda5
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view2, boolean z) {
                AddEditCreditCardFragment.viewCreated$lambda$66(this.f$0, view, view2, z);
            }
        });
        EditText editText5 = ((DpayHyperionContentAwareTextField) view.findViewById(R.id.creditAddressLineOneField)).getEditText();
        Intrinsics.checkNotNullExpressionValue(editText5, "view.creditAddressLineOneField.editText");
        EditTextExtensionsKt.afterTextChanged(editText5, new Function1<String, Unit>() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment.viewCreated.24
            {
                super(1);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str2) throws UninitializedPropertyAccessException {
                invoke2(str2);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(String it) throws UninitializedPropertyAccessException {
                Intrinsics.checkNotNullParameter(it, "it");
                ((DpayHyperionContentAwareTextField) AddEditCreditCardFragment.this._$_findCachedViewById(R.id.creditAddressLineOneField)).setContentDescription(new Regex("[0-9](?!$)").replace(it, "$0 "));
                CreditCardEntryViewModel creditCardEntryViewModel21 = AddEditCreditCardFragment.this.viewModel;
                if (creditCardEntryViewModel21 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    creditCardEntryViewModel21 = null;
                }
                creditCardEntryViewModel21.updateAddress(AddEditCreditCardFragment.this.fullAddress());
            }
        });
        EditText editText6 = ((DpayHyperionContentAwareTextField) view.findViewById(R.id.creditAddressLineTwoField)).getEditText();
        Intrinsics.checkNotNullExpressionValue(editText6, "view.creditAddressLineTwoField.editText");
        EditTextExtensionsKt.afterTextChanged(editText6, new Function1<String, Unit>() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment.viewCreated.25
            {
                super(1);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str2) throws UninitializedPropertyAccessException {
                invoke2(str2);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(String it) throws UninitializedPropertyAccessException {
                Intrinsics.checkNotNullParameter(it, "it");
                CreditCardEntryViewModel creditCardEntryViewModel21 = AddEditCreditCardFragment.this.viewModel;
                if (creditCardEntryViewModel21 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    creditCardEntryViewModel21 = null;
                }
                creditCardEntryViewModel21.updateAddress(AddEditCreditCardFragment.this.fullAddress());
            }
        });
        EditText editText7 = ((DpayHyperionContentAwareTextField) view.findViewById(R.id.creditCityField)).getEditText();
        Intrinsics.checkNotNullExpressionValue(editText7, "view.creditCityField.editText");
        EditTextExtensionsKt.afterTextChanged(editText7, new Function1<String, Unit>() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment.viewCreated.26
            {
                super(1);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str2) throws UninitializedPropertyAccessException {
                invoke2(str2);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(String it) throws UninitializedPropertyAccessException {
                Intrinsics.checkNotNullParameter(it, "it");
                CreditCardEntryViewModel creditCardEntryViewModel21 = AddEditCreditCardFragment.this.viewModel;
                if (creditCardEntryViewModel21 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    creditCardEntryViewModel21 = null;
                }
                creditCardEntryViewModel21.updateAddress(AddEditCreditCardFragment.this.fullAddress());
            }
        });
        EditText editText8 = ((DpayHyperionContentAwareTextField) view.findViewById(R.id.creditStateField)).getEditText();
        Intrinsics.checkNotNullExpressionValue(editText8, "view.creditStateField.editText");
        EditTextExtensionsKt.afterTextChanged(editText8, new Function1<String, Unit>() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment.viewCreated.27
            {
                super(1);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str2) throws UninitializedPropertyAccessException {
                invoke2(str2);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(String it) throws UninitializedPropertyAccessException {
                Intrinsics.checkNotNullParameter(it, "it");
                CreditCardEntryViewModel creditCardEntryViewModel21 = AddEditCreditCardFragment.this.viewModel;
                if (creditCardEntryViewModel21 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    creditCardEntryViewModel21 = null;
                }
                creditCardEntryViewModel21.updateAddress(AddEditCreditCardFragment.this.fullAddress());
            }
        });
        EditText editText9 = ((DpayHyperionContentAwareTextField) view.findViewById(R.id.creditPostalCodeField)).getEditText();
        Intrinsics.checkNotNullExpressionValue(editText9, "view.creditPostalCodeField.editText");
        EditTextExtensionsKt.afterTextChanged(editText9, new Function1<String, Unit>() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment.viewCreated.28
            {
                super(1);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str2) throws UninitializedPropertyAccessException {
                invoke2(str2);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(String it) throws UninitializedPropertyAccessException {
                Intrinsics.checkNotNullParameter(it, "it");
                ((DpayHyperionContentAwareTextField) AddEditCreditCardFragment.this._$_findCachedViewById(R.id.creditPostalCodeField)).setContentDescription(new Regex("[0-9](?!$)").replace(it, "$0 "));
                CreditCardEntryViewModel creditCardEntryViewModel21 = AddEditCreditCardFragment.this.viewModel;
                if (creditCardEntryViewModel21 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    creditCardEntryViewModel21 = null;
                }
                creditCardEntryViewModel21.updateAddress(AddEditCreditCardFragment.this.fullAddress());
            }
        });
        ((DpayHyperionPickerTextField) view.findViewById(R.id.creditStatePickerField)).addOnEntryChangeListener(new DpayHyperionPickerTextField.OnSelectionChangeListener() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment$$ExternalSyntheticLambda6
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            @Override // com.disney.wdpro.paymentsui.view.input.DpayHyperionPickerTextField.OnSelectionChangeListener
            public final void onSelectionChanged(Object obj) throws UninitializedPropertyAccessException {
                AddEditCreditCardFragment.viewCreated$lambda$67(view, this, obj);
            }
        });
        ((DpayHyperionPickerTextField) view.findViewById(R.id.creditCountryPickerField)).addOnEntryChangeListener(new DpayHyperionPickerTextField.OnSelectionChangeListener() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment$$ExternalSyntheticLambda7
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            @Override // com.disney.wdpro.paymentsui.view.input.DpayHyperionPickerTextField.OnSelectionChangeListener
            public final void onSelectionChanged(Object obj) throws UninitializedPropertyAccessException {
                AddEditCreditCardFragment.viewCreated$lambda$69(this.f$0, view, obj);
            }
        });
        EditText editText10 = ((DpayHyperionContentAwareTextField) view.findViewById(R.id.creditPhoneNumberField)).getEditText();
        Intrinsics.checkNotNullExpressionValue(editText10, "view.creditPhoneNumberField.editText");
        EditTextExtensionsKt.afterTextChanged(editText10, new Function1<String, Unit>() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment.viewCreated.31
            {
                super(1);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str2) throws UninitializedPropertyAccessException, IOException {
                invoke2(str2);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(String it) throws UninitializedPropertyAccessException, IOException {
                Intrinsics.checkNotNullParameter(it, "it");
                ((DpayHyperionContentAwareTextField) AddEditCreditCardFragment.this._$_findCachedViewById(R.id.creditPhoneNumberField)).setContentDescription(new Regex("[0-9](?!$)").replace(it, "$0 "));
                CreditCardEntryViewModel creditCardEntryViewModel21 = AddEditCreditCardFragment.this.viewModel;
                if (creditCardEntryViewModel21 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    creditCardEntryViewModel21 = null;
                }
                creditCardEntryViewModel21.updatePhoneNumber(it);
            }
        });
        ((DpayHyperionInternationalPhoneNumberPicker) view.findViewById(R.id.creditCountryCodePicker)).addOnEntryChangeListener(new DpayHyperionInternationalPhoneNumberPicker.OnSelectionChangeListener() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment$$ExternalSyntheticLambda8
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            @Override // com.disney.wdpro.paymentsui.view.input.DpayHyperionInternationalPhoneNumberPicker.OnSelectionChangeListener
            public final void onSelectionChanged(Object obj) throws UninitializedPropertyAccessException {
                AddEditCreditCardFragment.viewCreated$lambda$70(this.f$0, obj);
            }
        });
        ((DpayHyperionContentAwareTextField) view.findViewById(R.id.creditCardNumberField)).getEditText().setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment$$ExternalSyntheticLambda9
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView3, int i5, KeyEvent keyEvent) {
                return AddEditCreditCardFragment.viewCreated$lambda$71(this.f$0, textView3, i5, keyEvent);
            }
        });
        ((DpayHyperionContentAwareTextField) view.findViewById(R.id.expDateField)).getEditText().setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment$$ExternalSyntheticLambda10
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView3, int i5, KeyEvent keyEvent) {
                return AddEditCreditCardFragment.viewCreated$lambda$72(this.f$0, textView3, i5, keyEvent);
            }
        });
        ((DpayHyperionContentAwareTextField) view.findViewById(R.id.creditPostalCodeField)).getEditText().setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment$$ExternalSyntheticLambda11
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView3, int i5, KeyEvent keyEvent) {
                return AddEditCreditCardFragment.viewCreated$lambda$73(this.f$0, textView3, i5, keyEvent);
            }
        });
        CreditCardEntryViewModel creditCardEntryViewModel21 = this.viewModel;
        if (creditCardEntryViewModel21 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            creditCardEntryViewModel2 = creditCardEntryViewModel21;
        }
        String expirationDate2 = creditCardEntryViewModel2.getExpirationDate();
        if (expirationDate2 != null) {
            ((DpayHyperionContentAwareTextField) view.findViewById(R.id.expDateField)).setText(cardValidator.addSlashToFourDigitDate(expirationDate2));
        }
        updateCreditCardIcons();
        setIntroHeaders();
        ((TextView) view.findViewById(R.id.creditCardUsage)).requestFocus();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public static final void viewCreated$lambda$52(View view, AddEditCreditCardFragment this$0, View view2, boolean z) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(view, "$view");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (!z) {
            String string = ((DpayHyperionContentAwareTextField) view.findViewById(R.id.creditCardNumberField)).getText().toString();
            CreditCardEntryViewModel creditCardEntryViewModel = this$0.viewModel;
            if (creditCardEntryViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                creditCardEntryViewModel = null;
            }
            CreditCardEntryViewModel.getTokenizedCard$default(creditCardEntryViewModel, string, null, null, 6, null);
            return;
        }
        KeyboardUtil.showKeyboard(((DpayHyperionContentAwareTextField) this$0._$_findCachedViewById(R.id.creditCardNumberField)).getEditText());
        ((DpayHyperionContentAwareTextField) this$0._$_findCachedViewById(R.id.creditCardNumberField)).clear();
        ((TextView) this$0._$_findCachedViewById(R.id.creditCardNumberErrorLabel)).setVisibility(4);
        ((DpayHyperionContentAwareTextField) this$0._$_findCachedViewById(R.id.creditSecurityCodeField)).clear();
        ((DpayHyperionContentAwareTextField) this$0._$_findCachedViewById(R.id.creditSecurityCodeField)).hideLabel();
        ((DpayHyperionContentAwareTextField) this$0._$_findCachedViewById(R.id.creditSecurityCodeField)).updateBackground();
        ((TextView) this$0._$_findCachedViewById(R.id.creditSecurityCodeErrorLabel)).setVisibility(4);
        ((LinearLayout) this$0._$_findCachedViewById(R.id.scanCardImage)).setVisibility(this$0.cameraVisibility);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void viewCreated$lambda$53(AddEditCreditCardFragment this$0, View view, View view2, boolean z) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(view, "$view");
        TextView textView = (TextView) view.findViewById(R.id.creditSecurityCodeErrorLabel);
        Intrinsics.checkNotNullExpressionValue(textView, "view.creditSecurityCodeErrorLabel");
        DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField = (DpayHyperionContentAwareTextField) view.findViewById(R.id.creditSecurityCodeField);
        Intrinsics.checkNotNullExpressionValue(dpayHyperionContentAwareTextField, "view.creditSecurityCodeField");
        this$0.dismissErrorOnFocus(textView, dpayHyperionContentAwareTextField, z, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void viewCreated$lambda$55(AddEditCreditCardFragment this$0, View view, View view2, boolean z) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(view, "$view");
        TextView textView = (TextView) view.findViewById(R.id.cardHolderNameErrorLabel);
        Intrinsics.checkNotNullExpressionValue(textView, "view.cardHolderNameErrorLabel");
        DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField = (DpayHyperionContentAwareTextField) view.findViewById(R.id.cardHolderNameField);
        Intrinsics.checkNotNullExpressionValue(dpayHyperionContentAwareTextField, "view.cardHolderNameField");
        dismissErrorOnFocus$default(this$0, textView, dpayHyperionContentAwareTextField, z, false, 8, null);
        if (z) {
            ((TextView) view.findViewById(R.id.cardHolderNameErrorLabel)).setText(this$0.getString(R.string.payment_cardholder_error));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void viewCreated$lambda$56(AddEditCreditCardFragment this$0, View view, View view2, boolean z) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(view, "$view");
        TextView textView = (TextView) view.findViewById(R.id.creditCountryErrorLabel);
        Intrinsics.checkNotNullExpressionValue(textView, "view.creditCountryErrorLabel");
        DpayHyperionPickerTextField dpayHyperionPickerTextField = (DpayHyperionPickerTextField) view.findViewById(R.id.creditCountryPickerField);
        Intrinsics.checkNotNullExpressionValue(dpayHyperionPickerTextField, "view.creditCountryPickerField");
        dismissErrorOnFocus$default(this$0, textView, dpayHyperionPickerTextField, z, false, 8, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public static final void viewCreated$lambda$57(AddEditCreditCardFragment this$0, View view, boolean z) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (z) {
            return;
        }
        String text = ((DpayHyperionContentAwareTextField) this$0._$_findCachedViewById(R.id.expDateField)).getText();
        Intrinsics.checkNotNullExpressionValue(text, "expDateField.text");
        List listSplit$default = StringsKt.split$default(text, new String[]{"/"}, false, 0, 6, (Object) null);
        if (listSplit$default.size() > 1) {
            CreditCardEntryViewModel creditCardEntryViewModel = this$0.viewModel;
            if (creditCardEntryViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                creditCardEntryViewModel = null;
            }
            creditCardEntryViewModel.updateExpDate((String) listSplit$default.get(0), (String) listSplit$default.get(1), true);
            if (((DpayHyperionContentAwareTextField) this$0._$_findCachedViewById(R.id.expDateField)).isValid()) {
                return;
            }
            ((DpayHyperionContentAwareTextField) this$0._$_findCachedViewById(R.id.expDateField)).setHelperText(this$0.getString(R.string.payment_exp_date_error));
            ((DpayHyperionContentAwareTextField) this$0._$_findCachedViewById(R.id.expDateField)).showNotValid(true);
            return;
        }
        ((DpayHyperionContentAwareTextField) this$0._$_findCachedViewById(R.id.expDateField)).setHelperText(this$0.getString(R.string.payment_exp_date_error));
        ((DpayHyperionContentAwareTextField) this$0._$_findCachedViewById(R.id.expDateField)).showNotValid(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public static final void viewCreated$lambda$58(AddEditCreditCardFragment this$0, CompoundButton compoundButton, boolean z) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        CreditCardEntryViewModel creditCardEntryViewModel = this$0.viewModel;
        if (creditCardEntryViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            creditCardEntryViewModel = null;
        }
        creditCardEntryViewModel.doSaveToProfile(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean viewCreated$lambda$59(AddEditCreditCardFragment this$0, View view, int i, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.dateKeyDel = i == 67;
        this$0.removingSlash = false;
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void viewCreated$lambda$60(AddEditCreditCardFragment this$0, View view, View view2, boolean z) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(view, "$view");
        TextView textView = (TextView) view.findViewById(R.id.creditAddressLineOneErrorLabel);
        Intrinsics.checkNotNullExpressionValue(textView, "view.creditAddressLineOneErrorLabel");
        DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField = (DpayHyperionContentAwareTextField) view.findViewById(R.id.creditAddressLineOneField);
        Intrinsics.checkNotNullExpressionValue(dpayHyperionContentAwareTextField, "view.creditAddressLineOneField");
        dismissErrorOnFocus$default(this$0, textView, dpayHyperionContentAwareTextField, z, false, 8, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void viewCreated$lambda$61(View view, AddEditCreditCardFragment this$0, View view2, boolean z) {
        Intrinsics.checkNotNullParameter(view, "$view");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (z) {
            ((TextView) view.findViewById(R.id.creditAddressLineTwoErrorLabel)).setVisibility(4);
            ((DpayHyperionContentAwareTextField) view.findViewById(R.id.creditAddressLineTwoField)).updateBackground();
            ((DpayHyperionContentAwareTextField) view.findViewById(R.id.creditAddressLineTwoField)).clearWithoutAnnouncingAccessibilityError();
        } else {
            ((DpayHyperionContentAwareTextField) view.findViewById(R.id.creditAddressLineTwoField)).displayValidationStatus();
        }
        if (z || ((DpayHyperionContentAwareTextField) this$0._$_findCachedViewById(R.id.creditAddressLineTwoField)).getEditText().getText().toString().length() != 0) {
            return;
        }
        ((DpayHyperionContentAwareTextField) this$0._$_findCachedViewById(R.id.creditAddressLineTwoField)).hideLabel();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void viewCreated$lambda$62(AddEditCreditCardFragment this$0, View view, View view2, boolean z) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(view, "$view");
        TextView textView = (TextView) view.findViewById(R.id.creditCityErrorLabel);
        Intrinsics.checkNotNullExpressionValue(textView, "view.creditCityErrorLabel");
        DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField = (DpayHyperionContentAwareTextField) view.findViewById(R.id.creditCityField);
        Intrinsics.checkNotNullExpressionValue(dpayHyperionContentAwareTextField, "view.creditCityField");
        dismissErrorOnFocus$default(this$0, textView, dpayHyperionContentAwareTextField, z, false, 8, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void viewCreated$lambda$63(AddEditCreditCardFragment this$0, View view, View view2, boolean z) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(view, "$view");
        TextView textView = (TextView) view.findViewById(R.id.creditStateErrorLabel);
        Intrinsics.checkNotNullExpressionValue(textView, "view.creditStateErrorLabel");
        DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField = (DpayHyperionContentAwareTextField) view.findViewById(R.id.creditStateField);
        Intrinsics.checkNotNullExpressionValue(dpayHyperionContentAwareTextField, "view.creditStateField");
        dismissErrorOnFocus$default(this$0, textView, dpayHyperionContentAwareTextField, z, false, 8, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void viewCreated$lambda$64(AddEditCreditCardFragment this$0, View view, View view2, boolean z) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(view, "$view");
        TextView textView = (TextView) view.findViewById(R.id.creditStateErrorLabel);
        Intrinsics.checkNotNullExpressionValue(textView, "view.creditStateErrorLabel");
        DpayHyperionPickerTextField dpayHyperionPickerTextField = (DpayHyperionPickerTextField) view.findViewById(R.id.creditStatePickerField);
        Intrinsics.checkNotNullExpressionValue(dpayHyperionPickerTextField, "view.creditStatePickerField");
        dismissErrorOnFocus$default(this$0, textView, dpayHyperionPickerTextField, z, false, 8, null);
        ((TextView) view.findViewById(R.id.creditStateErrorLabel)).setVisibility(4);
        ((DpayHyperionPickerTextField) this$0._$_findCachedViewById(R.id.creditStatePickerField)).setValidationColor(ContextCompat.getColor(this$0.requireContext(), R.color.payment_error));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void viewCreated$lambda$65(AddEditCreditCardFragment this$0, View view, View view2, boolean z) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(view, "$view");
        TextView textView = (TextView) view.findViewById(R.id.creditPostalCodeErrorLabel);
        Intrinsics.checkNotNullExpressionValue(textView, "view.creditPostalCodeErrorLabel");
        DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField = (DpayHyperionContentAwareTextField) view.findViewById(R.id.creditPostalCodeField);
        Intrinsics.checkNotNullExpressionValue(dpayHyperionContentAwareTextField, "view.creditPostalCodeField");
        dismissErrorOnFocus$default(this$0, textView, dpayHyperionContentAwareTextField, z, false, 8, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void viewCreated$lambda$66(AddEditCreditCardFragment this$0, View view, View view2, boolean z) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(view, "$view");
        TextView textView = (TextView) view.findViewById(R.id.creditPhoneNumberErrorLabel);
        Intrinsics.checkNotNullExpressionValue(textView, "view.creditPhoneNumberErrorLabel");
        DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField = (DpayHyperionContentAwareTextField) view.findViewById(R.id.creditPhoneNumberField);
        Intrinsics.checkNotNullExpressionValue(dpayHyperionContentAwareTextField, "view.creditPhoneNumberField");
        dismissErrorOnFocus$default(this$0, textView, dpayHyperionContentAwareTextField, z, false, 8, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public static final void viewCreated$lambda$67(View view, AddEditCreditCardFragment this$0, Object obj) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(view, "$view");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (obj != null) {
            ((TextView) view.findViewById(R.id.creditStateErrorLabel)).setVisibility(4);
            CreditCardEntryViewModel creditCardEntryViewModel = this$0.viewModel;
            if (creditCardEntryViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                creditCardEntryViewModel = null;
            }
            creditCardEntryViewModel.updateAddress(this$0.fullAddress());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public static final void viewCreated$lambda$69(AddEditCreditCardFragment this$0, View view, Object obj) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(view, "$view");
        if (obj != null) {
            this$0.changeAddressCountry((Country) obj);
            CreditCardEntryViewModel creditCardEntryViewModel = this$0.viewModel;
            if (creditCardEntryViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                creditCardEntryViewModel = null;
            }
            creditCardEntryViewModel.updateAddress(this$0.fullAddress());
            ((TextView) view.findViewById(R.id.creditAddressLineOneErrorLabel)).setVisibility(4);
            return;
        }
        ((TextView) view.findViewById(R.id.creditCountryErrorLabel)).setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public static final void viewCreated$lambda$70(AddEditCreditCardFragment this$0, Object obj) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (obj != null) {
            ((DpayHyperionContentAwareTextField) this$0._$_findCachedViewById(R.id.creditPhoneNumberField)).clearFocus();
            CreditCardEntryViewModel creditCardEntryViewModel = this$0.viewModel;
            PhoneNumberFormattingTextWatcher phoneNumberFormattingTextWatcher = null;
            if (creditCardEntryViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                creditCardEntryViewModel = null;
            }
            UICountry uICountry = (UICountry) obj;
            creditCardEntryViewModel.updateCountryCode(uICountry);
            String code = uICountry.getCode();
            Locale locale = Locale.US;
            if (Intrinsics.areEqual(code, locale.getCountry()) || Intrinsics.areEqual(uICountry.getCode(), Locale.CANADA.getCountry())) {
                ((DpayHyperionContentAwareTextField) this$0._$_findCachedViewById(R.id.creditPhoneNumberField)).clearValidators();
                ((DpayHyperionContentAwareTextField) this$0._$_findCachedViewById(R.id.creditPhoneNumberField)).getValidators().add(this$0.usCanPhoneValidator);
                ((DpayHyperionContentAwareTextField) this$0._$_findCachedViewById(R.id.creditPhoneNumberField)).setErrorMessage(this$0.usCanPhoneValidator.getErrorMessage());
            } else {
                ((DpayHyperionContentAwareTextField) this$0._$_findCachedViewById(R.id.creditPhoneNumberField)).clearValidators();
                ((DpayHyperionContentAwareTextField) this$0._$_findCachedViewById(R.id.creditPhoneNumberField)).getValidators().add(this$0.phoneValidator);
                ((DpayHyperionContentAwareTextField) this$0._$_findCachedViewById(R.id.creditPhoneNumberField)).setErrorMessage(this$0.phoneValidator.getErrorMessage());
            }
            Editable text = ((DpayHyperionContentAwareTextField) this$0._$_findCachedViewById(R.id.creditPhoneNumberField)).getEditText().getText();
            Intrinsics.checkNotNullExpressionValue(text, "creditPhoneNumberField.editText.text");
            String strReplace = new Regex("[^\\d]").replace(text, "");
            if (Intrinsics.areEqual(uICountry.getCode(), locale.getCountry()) || Intrinsics.areEqual(uICountry.getCode(), Locale.CANADA.getCountry())) {
                strReplace = new Regex("^[01]+").replaceFirst(strReplace, "");
            }
            ((DpayHyperionContentAwareTextField) this$0._$_findCachedViewById(R.id.creditPhoneNumberField)).getEditText().setText(strReplace);
            EditText editText = ((DpayHyperionContentAwareTextField) this$0._$_findCachedViewById(R.id.creditPhoneNumberField)).getEditText();
            PhoneNumberFormattingTextWatcher phoneNumberFormattingTextWatcher2 = this$0.activePhoneFormatter;
            if (phoneNumberFormattingTextWatcher2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("activePhoneFormatter");
                phoneNumberFormattingTextWatcher2 = null;
            }
            editText.removeTextChangedListener(phoneNumberFormattingTextWatcher2);
            CreditCardEntryViewModel creditCardEntryViewModel2 = this$0.viewModel;
            if (creditCardEntryViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                creditCardEntryViewModel2 = null;
            }
            this$0.activePhoneFormatter = new PhoneNumberFormattingTextWatcher(creditCardEntryViewModel2.getPhoneCountry());
            EditText editText2 = ((DpayHyperionContentAwareTextField) this$0._$_findCachedViewById(R.id.creditPhoneNumberField)).getEditText();
            PhoneNumberFormattingTextWatcher phoneNumberFormattingTextWatcher3 = this$0.activePhoneFormatter;
            if (phoneNumberFormattingTextWatcher3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("activePhoneFormatter");
                phoneNumberFormattingTextWatcher3 = null;
            }
            editText2.addTextChangedListener(phoneNumberFormattingTextWatcher3);
            PhoneNumberFormattingTextWatcher phoneNumberFormattingTextWatcher4 = this$0.activePhoneFormatter;
            if (phoneNumberFormattingTextWatcher4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("activePhoneFormatter");
            } else {
                phoneNumberFormattingTextWatcher = phoneNumberFormattingTextWatcher4;
            }
            phoneNumberFormattingTextWatcher.afterTextChanged(((DpayHyperionContentAwareTextField) this$0._$_findCachedViewById(R.id.creditPhoneNumberField)).getEditText().getText());
            ((DpayHyperionContentAwareTextField) this$0._$_findCachedViewById(R.id.creditPhoneNumberField)).refreshFloatingLabel();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean viewCreated$lambda$71(AddEditCreditCardFragment this$0, TextView textView, int i, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (i != 5 && i != 6) {
            return false;
        }
        ((DpayHyperionContentAwareTextField) this$0._$_findCachedViewById(R.id.expDateField)).getEditText().requestFocus();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean viewCreated$lambda$72(AddEditCreditCardFragment this$0, TextView textView, int i, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (i != 5 && i != 6) {
            return false;
        }
        ((DpayHyperionContentAwareTextField) this$0._$_findCachedViewById(R.id.creditSecurityCodeField)).getEditText().requestFocus();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean viewCreated$lambda$73(AddEditCreditCardFragment this$0, TextView textView, int i, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (i != 5 && i != 6) {
            return false;
        }
        ((DpayHyperionContentAwareTextField) this$0._$_findCachedViewById(R.id.creditPostalCodeField)).getEditText().clearFocus();
        return false;
    }

    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        OnPaymentAddEditCreditNavigationListener parentFragment = getParentFragment();
        if (parentFragment != null) {
            if (!(parentFragment instanceof OnPaymentAddEditCreditNavigationListener)) {
                throw new RuntimeException("Parent fragment must implement " + OnPaymentAddEditCreditNavigationListener.class.getSimpleName());
            }
        } else if (requireActivity() instanceof OnPaymentAddEditCreditNavigationListener) {
            OnPaymentAddEditCreditNavigationListener onPaymentAddEditCreditNavigationListenerRequireActivity = requireActivity();
            if (onPaymentAddEditCreditNavigationListenerRequireActivity == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment.OnPaymentAddEditCreditNavigationListener");
            }
            parentFragment = onPaymentAddEditCreditNavigationListenerRequireActivity;
        } else {
            throw new RuntimeException(getContext() + " must implement " + OnPaymentAddEditCreditNavigationListener.class.getSimpleName());
        }
        this.onPaymentAddEditCreditNavigationListener = parentFragment;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public void onActivityResult(int requestCode, int resultCode, Intent data) throws UninitializedPropertyAccessException {
        MutableLiveData<Session> session;
        Session session2;
        String str;
        String string;
        MutableLiveData<Session> session3;
        Session session4;
        super/*androidx.fragment.app.Fragment*/.onActivityResult(requestCode, resultCode, data);
        OnPaymentAddEditCreditNavigationListener onPaymentAddEditCreditNavigationListener = null;
        if (requestCode != 303) {
            if (requestCode == 300) {
                if (data != null && data.hasExtra("io.card.payment.scanResult")) {
                    CreditCard parcelableExtra = data.getParcelableExtra("io.card.payment.scanResult");
                    StringBuilder sb = new StringBuilder();
                    StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                    String str2 = String.format("%02d", Arrays.copyOf(new Object[]{parcelableExtra != null ? Integer.valueOf(parcelableExtra.expiryMonth) : ""}, 1));
                    Intrinsics.checkNotNullExpressionValue(str2, "format(format, *args)");
                    sb.append(str2);
                    sb.append((parcelableExtra == null || (string = Integer.valueOf(parcelableExtra.expiryYear).toString()) == null) ? null : StringsKt.takeLast(string, 2));
                    String string2 = sb.toString();
                    if (string2 == null) {
                        string2 = "";
                    }
                    CardDetails.CardDetailsBuilder cardDetailsBuilder = new CardDetails.CardDetailsBuilder();
                    String str3 = parcelableExtra != null ? parcelableExtra.cardholderName : null;
                    if (str3 == null) {
                        str3 = "";
                    }
                    CardDetails.CardDetailsBuilder exprDate = cardDetailsBuilder.setCardholderName(str3).setExprDate(string2);
                    String str4 = parcelableExtra != null ? parcelableExtra.cvv : null;
                    if (str4 == null) {
                        str4 = "";
                    }
                    CardDetails.CardDetailsBuilder obtainedFromCamera = exprDate.setSecurityCode(str4).setType(CardTypeEnum.CREDIT_CARD).setObtainedFromCamera(true);
                    Map<String, String> map = this.analyticsContextMap;
                    PaymentsAnalyticsEvent paymentsAnalyticsEvent = PaymentsAnalyticsEvent.PaymentCardCaptured;
                    OnPaymentAddEditCreditNavigationListener onPaymentAddEditCreditNavigationListener2 = this.onPaymentAddEditCreditNavigationListener;
                    if (onPaymentAddEditCreditNavigationListener2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
                        onPaymentAddEditCreditNavigationListener2 = null;
                    }
                    PaymentsAnalyticsExtensionsKt.analyticsTrackActionWithLinkCatModify(map, paymentsAnalyticsEvent, onPaymentAddEditCreditNavigationListener2);
                    PaymentViewModel paymentViewModel = this.payViewModel;
                    if (paymentViewModel == null || (session = paymentViewModel.getSession()) == null || (session2 = (Session) session.getValue()) == null) {
                        return;
                    }
                    CreditCardEntryViewModel creditCardEntryViewModel = this.viewModel;
                    if (creditCardEntryViewModel == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        creditCardEntryViewModel = null;
                    }
                    session2.getUser();
                    Intrinsics.checkNotNullExpressionValue(null, "it.user");
                    session2.getContent();
                    Intrinsics.checkNotNullExpressionValue(null, "it.content");
                    String str5 = parcelableExtra != null ? parcelableExtra.cardNumber : null;
                    if (str5 == null) {
                        str = "";
                    } else {
                        Intrinsics.checkNotNullExpressionValue(str5, "scanResult?.cardNumber ?: \"\"");
                        str = str5;
                    }
                    CardDetails cardDetailsBuild = obtainedFromCamera.build();
                    Intrinsics.checkNotNullExpressionValue(cardDetailsBuild, "details.build()");
                    creditCardEntryViewModel.loadData(null, null, new DisplayCard(str, null, cardDetailsBuild, false, false, false, null, null, 0.0d, 0.0d, 0L, null, false, false, false, false, 65520, null));
                    View v = getView();
                    if (v != null) {
                        Intrinsics.checkNotNullExpressionValue(v, "v");
                        viewCreated(v, true);
                        return;
                    }
                    return;
                }
                Map<String, String> map2 = this.analyticsContextMap;
                PaymentsAnalyticsEvent paymentsAnalyticsEvent2 = PaymentsAnalyticsEvent.CancelCameraScan;
                OnPaymentAddEditCreditNavigationListener onPaymentAddEditCreditNavigationListener3 = this.onPaymentAddEditCreditNavigationListener;
                if (onPaymentAddEditCreditNavigationListener3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
                } else {
                    onPaymentAddEditCreditNavigationListener = onPaymentAddEditCreditNavigationListener3;
                }
                PaymentsAnalyticsExtensionsKt.analyticsTrackActionWithLinkCatModify(map2, paymentsAnalyticsEvent2, onPaymentAddEditCreditNavigationListener);
                return;
            }
            return;
        }
        if (resultCode == -1 && data != null) {
            BaseIntentTransferable baseIntentTransferable = this.mRecognizerBundle;
            if (baseIntentTransferable == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRecognizerBundle");
                baseIntentTransferable = null;
            }
            baseIntentTransferable.loadFromIntent(data);
            Entity entity = this.mRecognizer;
            if (entity == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRecognizer");
                entity = null;
            }
            BlinkCardRecognizer.Result result = entity.getResult();
            Intrinsics.checkNotNullExpressionValue(result, "mRecognizer.result");
            BlinkCardRecognizer.Result result2 = result;
            if (result2.getResultState() == Recognizer.Result.State.Valid) {
                PaymentViewModel paymentViewModel2 = this.payViewModel;
                if (paymentViewModel2 != null) {
                    CardValidator.INSTANCE.sendMicroBlinkLogs(paymentViewModel2, result2);
                }
                String originalDateString = result2.getExpiryDate().getOriginalDateString();
                Intrinsics.checkNotNullExpressionValue(originalDateString, "result.expiryDate.originalDateString");
                boolean zValidateExpirationDate = CardValidator.INSTANCE.validateExpirationDate(originalDateString);
                String owner = result2.getOwner();
                String string3 = (owner == null || owner.length() == 0) ? ((DpayHyperionContentAwareTextField) _$_findCachedViewById(R.id.cardHolderNameField)).getEditText().getText().toString() : result2.getOwner();
                Intrinsics.checkNotNullExpressionValue(string3, "if (!result.owner.isNull…ditText.text.toString() }");
                CardDetails.CardDetailsBuilder obtainedFromCamera2 = new CardDetails.CardDetailsBuilder().setCardholderName(string3).setExprDate(zValidateExpirationDate ? originalDateString : "").setSecurityCode(result2.getCvv()).setType(CardTypeEnum.CREDIT_CARD).setObtainedFromCamera(true);
                Map<String, String> map3 = this.analyticsContextMap;
                PaymentsAnalyticsEvent paymentsAnalyticsEvent3 = PaymentsAnalyticsEvent.PaymentCardCaptured;
                OnPaymentAddEditCreditNavigationListener onPaymentAddEditCreditNavigationListener4 = this.onPaymentAddEditCreditNavigationListener;
                if (onPaymentAddEditCreditNavigationListener4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
                    onPaymentAddEditCreditNavigationListener4 = null;
                }
                PaymentsAnalyticsExtensionsKt.analyticsTrackActionWithLinkCatModify(map3, paymentsAnalyticsEvent3, onPaymentAddEditCreditNavigationListener4);
                PaymentViewModel paymentViewModel3 = this.payViewModel;
                if (paymentViewModel3 == null || (session3 = paymentViewModel3.getSession()) == null || (session4 = (Session) session3.getValue()) == null) {
                    return;
                }
                CreditCardEntryViewModel creditCardEntryViewModel2 = this.viewModel;
                if (creditCardEntryViewModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    creditCardEntryViewModel2 = null;
                }
                session4.getUser();
                Intrinsics.checkNotNullExpressionValue(null, "it.user");
                session4.getContent();
                Intrinsics.checkNotNullExpressionValue(null, "it.content");
                String cardNumber = result2.getCardNumber();
                Intrinsics.checkNotNullExpressionValue(cardNumber, "result.cardNumber");
                String strReplace$default = StringsKt.replace$default(cardNumber, " ", "", false, 4, (Object) null);
                CardDetails cardDetailsBuild2 = obtainedFromCamera2.build();
                Intrinsics.checkNotNullExpressionValue(cardDetailsBuild2, "details.build()");
                creditCardEntryViewModel2.loadData(null, null, new DisplayCard(strReplace$default, null, cardDetailsBuild2, false, false, false, null, null, 0.0d, 0.0d, 0L, null, false, false, false, false, 65520, null));
                View v2 = getView();
                if (v2 != null) {
                    Intrinsics.checkNotNullExpressionValue(v2, "v");
                    viewCreated(v2, true);
                    return;
                }
                return;
            }
            LogInstrumentation.e("microBlink-result", "Invalid Results: " + result2);
            PaymentViewModel paymentViewModel4 = this.payViewModel;
            if (paymentViewModel4 != null) {
                CardValidator.INSTANCE.sendMicroBlinkErrorLogs(paymentViewModel4, result2.getResultState().name());
                return;
            }
            return;
        }
        Map<String, String> map4 = this.analyticsContextMap;
        PaymentsAnalyticsEvent paymentsAnalyticsEvent4 = PaymentsAnalyticsEvent.CancelCameraScan;
        OnPaymentAddEditCreditNavigationListener onPaymentAddEditCreditNavigationListener5 = this.onPaymentAddEditCreditNavigationListener;
        if (onPaymentAddEditCreditNavigationListener5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
        } else {
            onPaymentAddEditCreditNavigationListener = onPaymentAddEditCreditNavigationListener5;
        }
        PaymentsAnalyticsExtensionsKt.analyticsTrackActionWithLinkCatModify(map4, paymentsAnalyticsEvent4, onPaymentAddEditCreditNavigationListener);
    }

    private final void setIntroHeaders() {
        Object obj = CardValidator.INSTANCE.getContentCopyData().getMobileSdk().get("creditCardIntro");
        String str = obj instanceof String ? (String) obj : null;
        if (str != null) {
            List listSplit$default = StringsKt.split$default(StringsKt.replace(str, "\\&quot;", "", true), new String[]{"{{br}}"}, false, 0, 6, (Object) null);
            if (!listSplit$default.isEmpty()) {
                ((TextView) _$_findCachedViewById(R.id.creditCardUsage)).setText(Html.fromHtml((String) listSplit$default.get(0), 0));
                ((TextView) _$_findCachedViewById(R.id.creditCardUsage)).setVisibility(0);
                ((TextView) _$_findCachedViewById(R.id.creditCardUsage)).setMovementMethod(LinkMovementMethod.getInstance());
            } else {
                ((TextView) _$_findCachedViewById(R.id.creditCardUsage)).setVisibility(8);
            }
            if (listSplit$default.size() > 1) {
                ((TextView) _$_findCachedViewById(R.id.creditCardUsageExtra)).setText((CharSequence) listSplit$default.get(1));
                ((TextView) _$_findCachedViewById(R.id.creditCardUsageExtra)).setVisibility(0);
                ((TextView) _$_findCachedViewById(R.id.creditCardUsageExtra)).setMovementMethod(LinkMovementMethod.getInstance());
                return;
            }
            ((TextView) _$_findCachedViewById(R.id.creditCardUsageExtra)).setVisibility(8);
        }
    }

    private final void checkMicroBlinkCompat() {
        Boolean boolValueOf;
        PaymentViewModel paymentViewModel = this.payViewModel;
        if (paymentViewModel != null) {
            CardValidator cardValidator = CardValidator.INSTANCE;
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext()");
            boolValueOf = Boolean.valueOf(cardValidator.checkMicroBlinkCompat(contextRequireContext, paymentViewModel));
        } else {
            boolValueOf = null;
        }
        this.enableMicroBlink = boolValueOf;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    private final void launchMicroBlinkActivity() throws UninitializedPropertyAccessException {
        this.mRecognizer = new BlinkCardRecognizer();
        BlinkCardRecognizer blinkCardRecognizer = this.mRecognizer;
        UISettings uISettings = null;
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
        BlinkCardUISettings blinkCardUISettings = new BlinkCardUISettings(recognizerBundle);
        this.settings = blinkCardUISettings;
        blinkCardUISettings.setShowIntroductionDialog(false);
        BlinkCardUISettings blinkCardUISettings2 = this.settings;
        if (blinkCardUISettings2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("settings");
            blinkCardUISettings2 = null;
        }
        blinkCardUISettings2.setShowOnboardingInfo(false);
        BlinkCardUISettings blinkCardUISettings3 = this.settings;
        if (blinkCardUISettings3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("settings");
            blinkCardUISettings3 = null;
        }
        blinkCardUISettings3.setOverlayViewStyle(R.style.dpayMicroBlinkStyle);
        UISettings uISettings2 = this.settings;
        if (uISettings2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("settings");
        } else {
            uISettings = uISettings2;
        }
        ActivityRunner.startActivityForResult(this, 303, uISettings);
    }

    private final void launchCardIOActivity() {
        Intent intent = new Intent((Context) getActivity(), (Class<?>) CardIOActivity.class);
        intent.putExtra("io.card.payment.requireCardholderName", true);
        intent.putExtra("io.card.payment.requireExpiry", true);
        intent.putExtra("io.card.payment.requireCVV", true);
        intent.putExtra("io.card.payment.hideLogo", true);
        intent.putExtra("io.card.payment.capturedCardImage", false);
        intent.putExtra("io.card.payment.returnCardImage", false);
        intent.putExtra("io.card.payment.intentSenderIsPayPal", false);
        intent.putExtra("io.card.payment.suppressManual", true);
        startActivityForResult(intent, 300);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public final void showEditMode(View view) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(view, "view");
        CreditCardEntryViewModel creditCardEntryViewModel = this.viewModel;
        if (creditCardEntryViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            creditCardEntryViewModel = null;
        }
        if (creditCardEntryViewModel.getEditMode()) {
            ((DpayHyperionContentAwareTextField) view.findViewById(R.id.creditCardNumberField)).setFocusable(false);
            ((DpayHyperionContentAwareTextField) view.findViewById(R.id.creditCardNumberField)).setEnabled(false);
            ((DpayHyperionContentAwareTextField) view.findViewById(R.id.creditCardNumberField)).setBackgroundResource(R.drawable.dpay_hyperion_input_box_disabled);
            ((DpayHyperionContentAwareTextField) view.findViewById(R.id.creditCardNumberField)).getEditText().setTextColor(ContextCompat.getColor(requireContext(), R.color.hyperion_slate_900));
            ((TextView) view.findViewById(R.id.creditSaveCardToProfileHint)).setVisibility(8);
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity()");
            this.deleteConfirmationAlertDialog = new DpayAlertDialog(fragmentActivityRequireActivity);
            if (CardValidator.INSTANCE.getFinancialSettingsHelper().getShowWallet()) {
                TextView textView = (TextView) view.findViewById(R.id.removeCardButton);
                textView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment$$ExternalSyntheticLambda45
                    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) throws UninitializedPropertyAccessException {
                        AddEditCreditCardFragment.showEditMode$lambda$82$lambda$81(this.f$0, view2);
                    }
                });
                textView.setVisibility(0);
                return;
            }
            ((TextView) view.findViewById(R.id.removeCardButton)).setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public static final void showEditMode$lambda$82$lambda$81(AddEditCreditCardFragment this$0, View view) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.removeCreditCard();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    /* JADX WARN: Multi-variable type inference failed */
    private final void removeCreditCard() throws UninitializedPropertyAccessException {
        T cardNameFromIssuer$default;
        String string;
        CreditCardEntryViewModel creditCardEntryViewModel = this.viewModel;
        CreditCardEntryViewModel creditCardEntryViewModel2 = null;
        if (creditCardEntryViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            creditCardEntryViewModel = null;
        }
        if (creditCardEntryViewModel.getCardOnFile()) {
            CardValidator cardValidator = CardValidator.INSTANCE;
            if (cardValidator.getShouldShowDeleteConfirmation()) {
                DpayAlertDialog dpayAlertDialog = this.deleteConfirmationAlertDialog;
                if (dpayAlertDialog != null) {
                    String deleteConfirmationMessage = cardValidator.getDeleteConfirmationMessage();
                    Ref.ObjectRef objectRef = new Ref.ObjectRef();
                    CreditCardEntryViewModel creditCardEntryViewModel3 = this.viewModel;
                    if (creditCardEntryViewModel3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        creditCardEntryViewModel3 = null;
                    }
                    if (((IssuerNameEnum) creditCardEntryViewModel3.getIssuer().getValue()) != null) {
                        ContentCopyData contentCopyData = cardValidator.getContentCopyData();
                        CreditCardEntryViewModel creditCardEntryViewModel4 = this.viewModel;
                        if (creditCardEntryViewModel4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            creditCardEntryViewModel4 = null;
                        }
                        IssuerNameEnum issuer = creditCardEntryViewModel4.getPaymentCard().getIssuer();
                        Intrinsics.checkNotNullExpressionValue(issuer, "viewModel.getPaymentCard().issuer");
                        cardNameFromIssuer$default = ContentCopyHelperKt.getCardNameFromIssuer$default(contentCopyData, issuer, false, 2, null);
                    } else {
                        cardNameFromIssuer$default = 0;
                    }
                    objectRef.element = cardNameFromIssuer$default;
                    String cardProductName = cardNameFromIssuer$default;
                    if (deleteConfirmationMessage != null) {
                        if (cardNameFromIssuer$default == 0) {
                            CreditCardEntryViewModel creditCardEntryViewModel5 = this.viewModel;
                            if (creditCardEntryViewModel5 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                creditCardEntryViewModel5 = null;
                            }
                            cardProductName = creditCardEntryViewModel5.getPaymentCard().getCardProductName();
                        }
                        Intrinsics.checkNotNullExpressionValue(cardProductName, "cardProduct ?: viewModel…entCard().cardProductName");
                        String strReplaceFirst$default = StringsKt.replaceFirst$default(deleteConfirmationMessage, "{{arg}}", cardProductName, false, 4, (Object) null);
                        CreditCardEntryViewModel creditCardEntryViewModel6 = this.viewModel;
                        if (creditCardEntryViewModel6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            creditCardEntryViewModel6 = null;
                        }
                        String cardDisplayNumber = creditCardEntryViewModel6.getPaymentCard().getCardDisplayNumber();
                        Intrinsics.checkNotNullExpressionValue(cardDisplayNumber, "viewModel.getPaymentCard().cardDisplayNumber");
                        string = StringsKt.replaceFirst$default(strReplaceFirst$default, "{{arg}}", StringsKt.replace$default(cardDisplayNumber, "*", "", false, 4, (Object) null), false, 4, (Object) null);
                    } else {
                        string = null;
                    }
                    String deleteConfirmationTitle = cardValidator.getDeleteConfirmationTitle();
                    if (deleteConfirmationTitle == null) {
                        deleteConfirmationTitle = requireActivity().getString(R.string.payment_delete_sv_alert_title);
                        Intrinsics.checkNotNullExpressionValue(deleteConfirmationTitle, "requireActivity().getStr…nt_delete_sv_alert_title)");
                    }
                    dpayAlertDialog.setTitle(deleteConfirmationTitle);
                    if (string == null) {
                        string = requireActivity().getString(R.string.payment_delete_sv_alert_message);
                        Intrinsics.checkNotNullExpressionValue(string, "requireActivity().getStr…_delete_sv_alert_message)");
                    }
                    dpayAlertDialog.setMessage(string);
                    dpayAlertDialog.onClickPositiveBtn(new Function0<Unit>() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment$removeCreditCard$1$2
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
                            PaymentViewModel paymentViewModel = this.this$0.payViewModel;
                            CreditCardEntryViewModel creditCardEntryViewModel7 = null;
                            if (paymentViewModel != null) {
                                CreditCardEntryViewModel creditCardEntryViewModel8 = this.this$0.viewModel;
                                if (creditCardEntryViewModel8 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                    creditCardEntryViewModel8 = null;
                                }
                                String cardToken = creditCardEntryViewModel8.getPaymentCard().getCardToken();
                                Intrinsics.checkNotNullExpressionValue(cardToken, "viewModel.getPaymentCard().cardToken");
                                paymentViewModel.processRemoveWalletCard(cardToken);
                            }
                            PaymentViewModel paymentViewModel2 = this.this$0.payViewModel;
                            if (paymentViewModel2 != null) {
                                CreditCardEntryViewModel creditCardEntryViewModel9 = this.this$0.viewModel;
                                if (creditCardEntryViewModel9 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                    creditCardEntryViewModel9 = null;
                                }
                                String cardToken2 = creditCardEntryViewModel9.getPaymentCard().getCardToken();
                                Intrinsics.checkNotNullExpressionValue(cardToken2, "viewModel.getPaymentCard().cardToken");
                                paymentViewModel2.removeWalletCard$dpay_ui_release(cardToken2);
                            }
                            AddEditCreditCardFragment.OnPaymentAddEditCreditNavigationListener onPaymentAddEditCreditNavigationListener = this.this$0.onPaymentAddEditCreditNavigationListener;
                            if (onPaymentAddEditCreditNavigationListener == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
                                onPaymentAddEditCreditNavigationListener = null;
                            }
                            CreditCardEntryViewModel creditCardEntryViewModel10 = this.this$0.viewModel;
                            if (creditCardEntryViewModel10 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            } else {
                                creditCardEntryViewModel7 = creditCardEntryViewModel10;
                            }
                            onPaymentAddEditCreditNavigationListener.onCardsRemoved(creditCardEntryViewModel7.makeDisplayCard$dpay_ui_release());
                        }
                    });
                    DpayAlertDialog.createAlertDialog$default(dpayAlertDialog, false, 1, null);
                    dpayAlertDialog.show();
                    return;
                }
                return;
            }
            PaymentViewModel paymentViewModel = this.payViewModel;
            if (paymentViewModel != null) {
                CreditCardEntryViewModel creditCardEntryViewModel7 = this.viewModel;
                if (creditCardEntryViewModel7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    creditCardEntryViewModel7 = null;
                }
                String cardToken = creditCardEntryViewModel7.getPaymentCard().getCardToken();
                Intrinsics.checkNotNullExpressionValue(cardToken, "viewModel.getPaymentCard().cardToken");
                paymentViewModel.processRemoveWalletCard(cardToken);
            }
            PaymentViewModel paymentViewModel2 = this.payViewModel;
            if (paymentViewModel2 != null) {
                CreditCardEntryViewModel creditCardEntryViewModel8 = this.viewModel;
                if (creditCardEntryViewModel8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    creditCardEntryViewModel8 = null;
                }
                String cardToken2 = creditCardEntryViewModel8.getPaymentCard().getCardToken();
                Intrinsics.checkNotNullExpressionValue(cardToken2, "viewModel.getPaymentCard().cardToken");
                paymentViewModel2.removeWalletCard$dpay_ui_release(cardToken2);
            }
            OnPaymentAddEditCreditNavigationListener onPaymentAddEditCreditNavigationListener = this.onPaymentAddEditCreditNavigationListener;
            if (onPaymentAddEditCreditNavigationListener == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
                onPaymentAddEditCreditNavigationListener = null;
            }
            CreditCardEntryViewModel creditCardEntryViewModel9 = this.viewModel;
            if (creditCardEntryViewModel9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                creditCardEntryViewModel2 = creditCardEntryViewModel9;
            }
            onPaymentAddEditCreditNavigationListener.onCardsRemoved(creditCardEntryViewModel2.makeDisplayCard$dpay_ui_release());
            return;
        }
        PaymentViewModel paymentViewModel3 = this.payViewModel;
        if (paymentViewModel3 != null) {
            CreditCardEntryViewModel creditCardEntryViewModel10 = this.viewModel;
            if (creditCardEntryViewModel10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                creditCardEntryViewModel10 = null;
            }
            String cardToken3 = creditCardEntryViewModel10.getPaymentCard().getCardToken();
            Intrinsics.checkNotNullExpressionValue(cardToken3, "viewModel.getPaymentCard().cardToken");
            paymentViewModel3.removeWalletCard$dpay_ui_release(cardToken3);
        }
        OnPaymentAddEditCreditNavigationListener onPaymentAddEditCreditNavigationListener2 = this.onPaymentAddEditCreditNavigationListener;
        if (onPaymentAddEditCreditNavigationListener2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
            onPaymentAddEditCreditNavigationListener2 = null;
        }
        CreditCardEntryViewModel creditCardEntryViewModel11 = this.viewModel;
        if (creditCardEntryViewModel11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            creditCardEntryViewModel2 = creditCardEntryViewModel11;
        }
        onPaymentAddEditCreditNavigationListener2.onCardsRemoved(creditCardEntryViewModel2.makeDisplayCard$dpay_ui_release());
    }

    static /* synthetic */ void dismissErrorOnFocus$default(AddEditCreditCardFragment addEditCreditCardFragment, View view, DpayHyperionAbstractFloatLabelTextField dpayHyperionAbstractFloatLabelTextField, boolean z, boolean z2, int i, Object obj) {
        if ((i & 8) != 0) {
            z2 = false;
        }
        addEditCreditCardFragment.dismissErrorOnFocus(view, dpayHyperionAbstractFloatLabelTextField, z, z2);
    }

    private final void dismissErrorOnFocus(View errorLabel, DpayHyperionAbstractFloatLabelTextField inputView, boolean hasFocus, boolean clearInput) {
        if (hasFocus) {
            errorLabel.setVisibility(4);
            inputView.updateBackground();
            if (clearInput) {
                inputView.clearWithoutAnnouncingAccessibilityError();
                return;
            }
            return;
        }
        inputView.displayValidationStatus();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public final void checkYearAndMonthValidity() throws UninitializedPropertyAccessException {
        if (((DpayHyperionContentAwareTextField) _$_findCachedViewById(R.id.expDateField)).isValid()) {
            CreditCardEntryViewModel creditCardEntryViewModel = this.viewModel;
            if (creditCardEntryViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                creditCardEntryViewModel = null;
            }
            if (!creditCardEntryViewModel.checkExpirationDate()) {
                ((TextView) _$_findCachedViewById(R.id.expDateErrorLabel)).setText(getString(R.string.payment_exp_date_error));
                ((DpayHyperionContentAwareTextField) _$_findCachedViewById(R.id.expDateField)).setErrorMessage(getString(R.string.payment_exp_date_error));
                ((DpayHyperionContentAwareTextField) _$_findCachedViewById(R.id.expDateField)).showNotValid(true);
                return;
            }
        }
        if (((DpayHyperionContentAwareTextField) _$_findCachedViewById(R.id.expDateField)).validate()) {
            String text = ((DpayHyperionContentAwareTextField) _$_findCachedViewById(R.id.expDateField)).getText();
            Intrinsics.checkNotNullExpressionValue(text, "expDateField.text");
            if (StringsKt.isBlank(text)) {
                return;
            }
            ((DpayHyperionContentAwareTextField) _$_findCachedViewById(R.id.expDateField)).setErrorMessage(getString(R.string.payment_four_digit_year_error));
            ((TextView) _$_findCachedViewById(R.id.expDateErrorLabel)).setText(getString(R.string.payment_four_digit_year_error));
            ((DpayHyperionContentAwareTextField) _$_findCachedViewById(R.id.expDateField)).displayValidationStatus();
            ((TextView) _$_findCachedViewById(R.id.expDateErrorLabel)).setVisibility(4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    /* JADX WARN: Code duplicated, block: B:24:0x005a  */
    /* JADX WARN: Code duplicated, block: B:26:0x0060  */
    /* JADX WARN: Code duplicated, block: B:63:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:67:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:71:0x0105  */
    /* JADX WARN: Code duplicated, block: B:73:0x010b  */
    /* JADX WARN: Code duplicated, block: B:74:0x0110  */
    /* JADX WARN: Code duplicated, block: B:80:0x0120  */
    /* JADX WARN: Code duplicated, block: B:83:0x0125  */
    /* JADX WARN: Code duplicated, block: B:84:0x012a  */
    /* JADX WARN: Code duplicated, block: B:87:0x012e  */
    /* JADX WARN: Code duplicated, block: B:90:0x0136  */
    /* JADX WARN: Code duplicated, block: B:91:0x013a  */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x006d, code lost:
    
        if (r3.isEmpty() == false) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void handleProcessedCards(ProcessedCards processedCards) throws UninitializedPropertyAccessException {
        List<DisplayCard> payWithCards;
        Map<String, BaseCardDetails> failed;
        Error suggestedErrorMessage;
        OnPaymentAddEditCreditNavigationListener onPaymentAddEditCreditNavigationListener;
        String message;
        PaymentViewModel paymentViewModel;
        int size;
        PaymentViewModel paymentViewModel2;
        String paymentErrorCode;
        OnPaymentAddEditCreditNavigationListener onPaymentAddEditCreditNavigationListener2;
        List<DisplayCard> payWithCards2;
        PaymentViewModel paymentViewModel3;
        List<DisplayCard> arrayList;
        List<DisplayCard> payWithCards3;
        List<DisplayCard> arrayList2;
        Map<String, BaseCardDetails> declined;
        if (processedCards != null) {
            Object obj = processedCards.getErrors().get("code");
            int size2 = 0;
            boolean zAreEqual = obj != null ? Intrinsics.areEqual(obj, (Object) 1) : false;
            OnPaymentAddEditCreditNavigationListener onPaymentAddEditCreditNavigationListener3 = null;
            if ((processedCards.getDeclined() == null || (declined = processedCards.getDeclined()) == null || declined.isEmpty()) && (processedCards.getFailed() == null || (failed = processedCards.getFailed()) == null || failed.isEmpty())) {
                OnPaymentAddEditCreditNavigationListener onPaymentAddEditCreditNavigationListener4 = this.onPaymentAddEditCreditNavigationListener;
                if (onPaymentAddEditCreditNavigationListener4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
                    onPaymentAddEditCreditNavigationListener4 = null;
                }
                onPaymentAddEditCreditNavigationListener4.onCardsProcessed(true, processedCards, null, !zAreEqual);
                Map<String, String> map = this.analyticsContextMap;
                PaymentViewModel paymentViewModel4 = this.payViewModel;
                if (paymentViewModel4 != null && (payWithCards = paymentViewModel4.getPayWithCards()) != null) {
                    size2 = payWithCards.size();
                }
                OnPaymentAddEditCreditNavigationListener onPaymentAddEditCreditNavigationListener5 = this.onPaymentAddEditCreditNavigationListener;
                if (onPaymentAddEditCreditNavigationListener5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
                } else {
                    onPaymentAddEditCreditNavigationListener3 = onPaymentAddEditCreditNavigationListener5;
                }
                PaymentsAnalyticsExtensionsKt.trackAnalyticsPurchase(map, size2, onPaymentAddEditCreditNavigationListener3);
                return;
            }
            if (processedCards.getDeclined() == null) {
                if (processedCards.getFailed() != null) {
                    Map<String, BaseCardDetails> failed2 = processedCards.getFailed();
                    Intrinsics.checkNotNullExpressionValue(failed2, "pCards.failed");
                }
                suggestedErrorMessage = ErrorExentionsKt.getSuggestedErrorMessage(new DpayDeclineError(null, null, 3, null), processedCards, null);
                if (suggestedErrorMessage == null) {
                    DpayDeclineError dpayDeclineError = new DpayDeclineError(null, null, 3, null);
                    Context context = getContext();
                    paymentViewModel3 = this.payViewModel;
                    if (paymentViewModel3 != null) {
                        arrayList = new ArrayList<>();
                    } else {
                        arrayList = new ArrayList<>();
                    }
                    suggestedErrorMessage = ErrorExentionsKt.getDeclinedCardError(dpayDeclineError, context, processedCards, arrayList, null);
                }
                Map<String, String> map2 = this.analyticsContextMap;
                onPaymentAddEditCreditNavigationListener = this.onPaymentAddEditCreditNavigationListener;
                if (onPaymentAddEditCreditNavigationListener == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
                    onPaymentAddEditCreditNavigationListener = null;
                }
                if (suggestedErrorMessage != null) {
                    message = suggestedErrorMessage.getMessage();
                } else {
                    message = null;
                }
                paymentViewModel = this.payViewModel;
                if (paymentViewModel != null) {
                    size = 0;
                } else {
                    size = 0;
                }
                paymentViewModel2 = this.payViewModel;
                if (paymentViewModel2 != null) {
                    paymentErrorCode = paymentViewModel2.getPaymentErrorCode(zAreEqual, true);
                } else {
                    paymentErrorCode = null;
                }
                PaymentsAnalyticsExtensionsKt.trackAnalyticsUnsuccessfulPayment(map2, onPaymentAddEditCreditNavigationListener, message, size, paymentErrorCode != null ? paymentErrorCode : "500");
                onPaymentAddEditCreditNavigationListener2 = this.onPaymentAddEditCreditNavigationListener;
                if (onPaymentAddEditCreditNavigationListener2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
                } else {
                    onPaymentAddEditCreditNavigationListener3 = onPaymentAddEditCreditNavigationListener2;
                }
                onPaymentAddEditCreditNavigationListener3.onCardsProcessed(false, processedCards, suggestedErrorMessage, !zAreEqual);
                return;
            }
            Map<String, BaseCardDetails> declined2 = processedCards.getDeclined();
            Intrinsics.checkNotNullExpressionValue(declined2, "pCards.declined");
            if (declined2.isEmpty()) {
                if (processedCards.getFailed() != null) {
                    Map<String, BaseCardDetails> failed3 = processedCards.getFailed();
                    Intrinsics.checkNotNullExpressionValue(failed3, "pCards.failed");
                }
                suggestedErrorMessage = ErrorExentionsKt.getSuggestedErrorMessage(new DpayDeclineError(null, null, 3, null), processedCards, null);
                if (suggestedErrorMessage == null) {
                    DpayDeclineError dpayDeclineError2 = new DpayDeclineError(null, null, 3, null);
                    Context context2 = getContext();
                    paymentViewModel3 = this.payViewModel;
                    if (paymentViewModel3 != null || (arrayList = paymentViewModel3.getPayWithCards()) == null) {
                        arrayList = new ArrayList<>();
                    }
                    suggestedErrorMessage = ErrorExentionsKt.getDeclinedCardError(dpayDeclineError2, context2, processedCards, arrayList, null);
                }
                Map<String, String> map3 = this.analyticsContextMap;
                onPaymentAddEditCreditNavigationListener = this.onPaymentAddEditCreditNavigationListener;
                if (onPaymentAddEditCreditNavigationListener == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
                    onPaymentAddEditCreditNavigationListener = null;
                }
                if (suggestedErrorMessage != null) {
                    message = suggestedErrorMessage.getMessage();
                } else {
                    message = null;
                }
                paymentViewModel = this.payViewModel;
                if (paymentViewModel != null || (payWithCards2 = paymentViewModel.getPayWithCards()) == null) {
                    size = 0;
                } else {
                    size = payWithCards2.size();
                }
                paymentViewModel2 = this.payViewModel;
                if (paymentViewModel2 != null) {
                    paymentErrorCode = paymentViewModel2.getPaymentErrorCode(zAreEqual, true);
                } else {
                    paymentErrorCode = null;
                }
                PaymentsAnalyticsExtensionsKt.trackAnalyticsUnsuccessfulPayment(map3, onPaymentAddEditCreditNavigationListener, message, size, paymentErrorCode != null ? paymentErrorCode : "500");
                onPaymentAddEditCreditNavigationListener2 = this.onPaymentAddEditCreditNavigationListener;
                if (onPaymentAddEditCreditNavigationListener2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
                } else {
                    onPaymentAddEditCreditNavigationListener3 = onPaymentAddEditCreditNavigationListener2;
                }
                onPaymentAddEditCreditNavigationListener3.onCardsProcessed(false, processedCards, suggestedErrorMessage, !zAreEqual);
                return;
            }
            Error suggestedErrorMessage2 = ErrorExentionsKt.getSuggestedErrorMessage(new DpayDeclineError(null, null, 3, null), processedCards, null);
            if (suggestedErrorMessage2 == null) {
                DpayDeclineError dpayDeclineError3 = new DpayDeclineError(null, null, 3, null);
                Context context3 = getContext();
                PaymentViewModel paymentViewModel5 = this.payViewModel;
                if (paymentViewModel5 == null || (arrayList2 = paymentViewModel5.getPayWithCards()) == null) {
                    arrayList2 = new ArrayList<>();
                }
                suggestedErrorMessage2 = ErrorExentionsKt.getDeclinedCardError(dpayDeclineError3, context3, processedCards, arrayList2, null);
            }
            Map<String, String> map4 = this.analyticsContextMap;
            OnPaymentAddEditCreditNavigationListener onPaymentAddEditCreditNavigationListener6 = this.onPaymentAddEditCreditNavigationListener;
            if (onPaymentAddEditCreditNavigationListener6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
                onPaymentAddEditCreditNavigationListener6 = null;
            }
            String message2 = suggestedErrorMessage2 != null ? suggestedErrorMessage2.getMessage() : null;
            PaymentViewModel paymentViewModel6 = this.payViewModel;
            int size3 = (paymentViewModel6 == null || (payWithCards3 = paymentViewModel6.getPayWithCards()) == null) ? 0 : payWithCards3.size();
            PaymentViewModel paymentViewModel7 = this.payViewModel;
            String paymentErrorCode2 = paymentViewModel7 != null ? paymentViewModel7.getPaymentErrorCode(zAreEqual, true) : null;
            PaymentsAnalyticsExtensionsKt.trackAnalyticsUnsuccessfulPayment(map4, onPaymentAddEditCreditNavigationListener6, message2, size3, paymentErrorCode2 != null ? paymentErrorCode2 : "500");
            OnPaymentAddEditCreditNavigationListener onPaymentAddEditCreditNavigationListener7 = this.onPaymentAddEditCreditNavigationListener;
            if (onPaymentAddEditCreditNavigationListener7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
            } else {
                onPaymentAddEditCreditNavigationListener3 = onPaymentAddEditCreditNavigationListener7;
            }
            onPaymentAddEditCreditNavigationListener3.onCardsProcessed(false, processedCards, suggestedErrorMessage2, !zAreEqual);
        }
    }

    private final void updateCreditCardIcons() {
        ImageView imageView;
        CardValidator cardValidator = CardValidator.INSTANCE;
        if (cardValidator.getClientSettingsHelper().isIssuerRestricted()) {
            LinearLayout linearLayout = (LinearLayout) _$_findCachedViewById(R.id.cardLogoLayout);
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
    private final void changeAddressCountry(Country country) throws UninitializedPropertyAccessException {
        CardValidator.INSTANCE.setCountry(country);
        DpayHyperionContentAwareTextField creditAddressLineOneField = (DpayHyperionContentAwareTextField) _$_findCachedViewById(R.id.creditAddressLineOneField);
        Intrinsics.checkNotNullExpressionValue(creditAddressLineOneField, "creditAddressLineOneField");
        clearFloatingLabel(creditAddressLineOneField);
        DpayHyperionContentAwareTextField creditAddressLineTwoField = (DpayHyperionContentAwareTextField) _$_findCachedViewById(R.id.creditAddressLineTwoField);
        Intrinsics.checkNotNullExpressionValue(creditAddressLineTwoField, "creditAddressLineTwoField");
        clearFloatingLabel(creditAddressLineTwoField);
        DpayHyperionContentAwareTextField creditCityField = (DpayHyperionContentAwareTextField) _$_findCachedViewById(R.id.creditCityField);
        Intrinsics.checkNotNullExpressionValue(creditCityField, "creditCityField");
        clearFloatingLabel(creditCityField);
        ((TextView) _$_findCachedViewById(R.id.creditCityErrorLabel)).setVisibility(4);
        DpayHyperionContentAwareTextField creditStateField = (DpayHyperionContentAwareTextField) _$_findCachedViewById(R.id.creditStateField);
        Intrinsics.checkNotNullExpressionValue(creditStateField, "creditStateField");
        clearFloatingLabel(creditStateField);
        DpayHyperionContentAwareTextField creditPostalCodeField = (DpayHyperionContentAwareTextField) _$_findCachedViewById(R.id.creditPostalCodeField);
        Intrinsics.checkNotNullExpressionValue(creditPostalCodeField, "creditPostalCodeField");
        clearFloatingLabel(creditPostalCodeField);
        ((DpayHyperionPickerTextField) _$_findCachedViewById(R.id.creditStatePickerField)).setEmptyAllowed(true);
        ((DpayHyperionPickerTextField) _$_findCachedViewById(R.id.creditStatePickerField)).clearWithoutAnnouncingAccessibilityError();
        ((DpayHyperionPickerTextField) _$_findCachedViewById(R.id.creditStatePickerField)).setEmptyAllowed(false);
        ((DpayHyperionContentAwareTextField) _$_findCachedViewById(R.id.creditPostalCodeField)).getEditText().removeTextChangedListener(this.canadaPostalCodeFormatter);
        ((DpayHyperionContentAwareTextField) _$_findCachedViewById(R.id.creditPostalCodeField)).clearFilters();
        String iso2 = country.getIso2();
        if (Intrinsics.areEqual(iso2, Locale.US.getCountry())) {
            ((DpayHyperionContentAwareTextField) _$_findCachedViewById(R.id.creditPostalCodeField)).setLabel(getString(R.string.payment_zip_code_label));
            ((DpayHyperionContentAwareTextField) _$_findCachedViewById(R.id.creditPostalCodeField)).addFilter(new InputFilter.LengthFilter(5));
            ((DpayHyperionContentAwareTextField) _$_findCachedViewById(R.id.creditPostalCodeField)).getEditText().setInputType(2);
            ((DpayHyperionContentAwareTextField) _$_findCachedViewById(R.id.creditPostalCodeField)).setErrorMessage(getString(R.string.payment_zip_code_empty_error));
        } else if (Intrinsics.areEqual(iso2, Locale.CANADA.getCountry())) {
            ((DpayHyperionContentAwareTextField) _$_findCachedViewById(R.id.creditPostalCodeField)).setLabel(getString(R.string.payment_postal_code_label));
            ((DpayHyperionContentAwareTextField) _$_findCachedViewById(R.id.creditPostalCodeField)).getEditText().setInputType(1);
            ((DpayHyperionContentAwareTextField) _$_findCachedViewById(R.id.creditPostalCodeField)).addFilter(new InputFilter.LengthFilter(8));
            ((DpayHyperionContentAwareTextField) _$_findCachedViewById(R.id.creditPostalCodeField)).addFilter(new InputFilter.AllCaps());
            ((DpayHyperionContentAwareTextField) _$_findCachedViewById(R.id.creditPostalCodeField)).addFilter(this.zipCodeFilter);
            ((DpayHyperionContentAwareTextField) _$_findCachedViewById(R.id.creditPostalCodeField)).setErrorMessage(getString(R.string.payment_postal_code_empty_error));
            ((DpayHyperionContentAwareTextField) _$_findCachedViewById(R.id.creditPostalCodeField)).getEditText().addTextChangedListener(this.canadaPostalCodeFormatter);
        } else if (Intrinsics.areEqual(iso2, Locale.UK.getCountry())) {
            ((DpayHyperionContentAwareTextField) _$_findCachedViewById(R.id.creditPostalCodeField)).setLabel(getString(R.string.payment_postal_code_label));
            ((DpayHyperionContentAwareTextField) _$_findCachedViewById(R.id.creditPostalCodeField)).getEditText().setInputType(1);
            ((DpayHyperionContentAwareTextField) _$_findCachedViewById(R.id.creditPostalCodeField)).addFilter(new InputFilter.LengthFilter(8));
            ((DpayHyperionContentAwareTextField) _$_findCachedViewById(R.id.creditPostalCodeField)).addFilter(new InputFilter.AllCaps());
            ((DpayHyperionContentAwareTextField) _$_findCachedViewById(R.id.creditPostalCodeField)).addFilter(this.zipCodeFilter);
            ((DpayHyperionContentAwareTextField) _$_findCachedViewById(R.id.creditPostalCodeField)).setErrorMessage(getString(R.string.payment_postal_code_empty_error));
        } else {
            ((DpayHyperionContentAwareTextField) _$_findCachedViewById(R.id.creditPostalCodeField)).setLabel(getString(R.string.payment_postal_code_label));
            ((DpayHyperionContentAwareTextField) _$_findCachedViewById(R.id.creditPostalCodeField)).addFilter(new InputFilter.LengthFilter(10));
            ((DpayHyperionContentAwareTextField) _$_findCachedViewById(R.id.creditPostalCodeField)).addFilter(this.zipCodeFilter);
            ((DpayHyperionContentAwareTextField) _$_findCachedViewById(R.id.creditPostalCodeField)).getEditText().setInputType(1);
            ((DpayHyperionContentAwareTextField) _$_findCachedViewById(R.id.creditPostalCodeField)).setErrorMessage(getString(R.string.payment_postal_code_empty_error));
        }
        loadStates(country);
    }

    private final void clearFloatingLabel(DpayHyperionFloatLabelTextField input) {
        boolean zIsEmptyAllowed = input.isEmptyAllowed();
        input.setEmptyAllowed(true);
        input.clearWithoutAnnouncingAccessibilityError();
        input.displayValidationStatus();
        input.setEmptyAllowed(zIsEmptyAllowed);
        input.hideLabel();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    private final void updateAddressFields(Address address) throws UninitializedPropertyAccessException {
        Country country;
        DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField;
        String addressLine1 = address.getAddressLine1();
        State state = null;
        if (addressLine1 != null && (!StringsKt.isBlank(addressLine1))) {
            DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField2 = (DpayHyperionContentAwareTextField) _$_findCachedViewById(R.id.creditAddressLineOneField);
            if (dpayHyperionContentAwareTextField2 != null) {
                dpayHyperionContentAwareTextField2.setText(address.getAddressLine1());
            }
            EditText editText = ((DpayHyperionContentAwareTextField) _$_findCachedViewById(R.id.creditAddressLineOneField)).getEditText();
            String addressLine2 = address.getAddressLine1();
            editText.setContentDescription(addressLine2 != null ? new Regex("[0-9](?!$)").replace(addressLine2, "$0 ") : null);
        }
        String addressLine3 = address.getAddressLine2();
        if (addressLine3 != null && (!StringsKt.isBlank(addressLine3))) {
            DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField3 = (DpayHyperionContentAwareTextField) _$_findCachedViewById(R.id.creditAddressLineTwoField);
            if (dpayHyperionContentAwareTextField3 != null) {
                dpayHyperionContentAwareTextField3.setText(address.getAddressLine2());
            }
            EditText editText2 = ((DpayHyperionContentAwareTextField) _$_findCachedViewById(R.id.creditAddressLineTwoField)).getEditText();
            String addressLine4 = address.getAddressLine2();
            editText2.setContentDescription(addressLine4 != null ? new Regex("[0-9](?!$)").replace(addressLine4, "$0 ") : null);
        }
        String city = address.getCity();
        if (city != null && (!StringsKt.isBlank(city)) && (dpayHyperionContentAwareTextField = (DpayHyperionContentAwareTextField) _$_findCachedViewById(R.id.creditCityField)) != null) {
            dpayHyperionContentAwareTextField.setText(address.getCity());
        }
        String postalCode = address.getPostalCode();
        if (postalCode != null && (!StringsKt.isBlank(postalCode))) {
            DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField4 = (DpayHyperionContentAwareTextField) _$_findCachedViewById(R.id.creditPostalCodeField);
            if (dpayHyperionContentAwareTextField4 != null) {
                dpayHyperionContentAwareTextField4.setText(address.getPostalCode());
            }
            EditText editText3 = ((DpayHyperionContentAwareTextField) _$_findCachedViewById(R.id.creditPostalCodeField)).getEditText();
            String postalCode2 = address.getPostalCode();
            editText3.setContentDescription(postalCode2 != null ? new Regex("[0-9](?!$)").replace(postalCode2, "$0 ") : null);
        }
        CreditCardEntryViewModel creditCardEntryViewModel = this.viewModel;
        if (creditCardEntryViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            creditCardEntryViewModel = null;
        }
        Country[] countryList = creditCardEntryViewModel.getCountryList();
        int length = countryList.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                country = null;
                break;
            }
            country = countryList[i];
            if (Intrinsics.areEqual(country.getName(), address.getCountry()) || Intrinsics.areEqual(country.getIso2(), address.getCountry())) {
                break;
            } else {
                i++;
            }
        }
        if (country != null) {
            ((DpayHyperionPickerTextField) _$_findCachedViewById(R.id.creditCountryPickerField)).setSelectedEntry(country);
            loadStates(country);
        }
        if (((DpayHyperionContentAwareTextField) _$_findCachedViewById(R.id.creditStateField)).getVisibility() == 0) {
            ((DpayHyperionContentAwareTextField) _$_findCachedViewById(R.id.creditStateField)).setText(address.getStateProvince());
            return;
        }
        if (country != null) {
            DpayHyperionPickerTextField dpayHyperionPickerTextField = (DpayHyperionPickerTextField) _$_findCachedViewById(R.id.creditStatePickerField);
            CreditCardEntryViewModel creditCardEntryViewModel2 = this.viewModel;
            if (creditCardEntryViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                creditCardEntryViewModel2 = null;
            }
            for (State state2 : creditCardEntryViewModel2.getStates(country)) {
                if (Intrinsics.areEqual(state2.getName(), address.getStateProvince()) || Intrinsics.areEqual(state2.getCode(), address.getStateProvince())) {
                    state = state2;
                    break;
                }
            }
            dpayHyperionPickerTextField.setSelectedEntry(state);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    private final void loadStates(Country country) throws UninitializedPropertyAccessException {
        String stateLabel = getStateLabel(country);
        String stateError = getStateError(country);
        CreditCardEntryViewModel creditCardEntryViewModel = this.viewModel;
        if (creditCardEntryViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            creditCardEntryViewModel = null;
        }
        State[] states = creditCardEntryViewModel.getStates(country);
        ((TextView) _$_findCachedViewById(R.id.creditStateErrorLabel)).setText(stateError);
        if (!(states.length == 0)) {
            ((DpayHyperionPickerTextField) _$_findCachedViewById(R.id.creditStatePickerField)).setLabel(stateLabel);
            ((DpayHyperionPickerTextField) _$_findCachedViewById(R.id.creditStatePickerField)).setErrorMessage(stateError);
            DpayHyperionPickerTextField dpayHyperionPickerTextField = (DpayHyperionPickerTextField) _$_findCachedViewById(R.id.creditStatePickerField);
            Intrinsics.checkNotNull(dpayHyperionPickerTextField, "null cannot be cast to non-null type com.disney.wdpro.paymentsui.view.input.DpayHyperionPickerTextField<com.disney.wdpro.payments.models.SubContent.State>");
            dpayHyperionPickerTextField.loadContent(states, stateLabel, requireContext());
            ((DpayHyperionPickerTextField) _$_findCachedViewById(R.id.creditStatePickerField)).setVisibility(0);
            ((DpayHyperionPickerTextField) _$_findCachedViewById(R.id.creditStatePickerField)).hideLabel();
            ((TextView) _$_findCachedViewById(R.id.creditStateErrorLabel)).setVisibility(4);
            ((DpayHyperionPickerTextField) _$_findCachedViewById(R.id.creditStatePickerField)).setValidationColor(ContextCompat.getColor(requireContext(), R.color.text_hint));
            ((DpayHyperionContentAwareTextField) _$_findCachedViewById(R.id.creditStateField)).setVisibility(8);
            return;
        }
        ((DpayHyperionPickerTextField) _$_findCachedViewById(R.id.creditStatePickerField)).setVisibility(8);
        ((TextView) _$_findCachedViewById(R.id.creditStateErrorLabel)).setVisibility(4);
        ((DpayHyperionContentAwareTextField) _$_findCachedViewById(R.id.creditStateField)).setLabel(stateLabel);
        ((DpayHyperionContentAwareTextField) _$_findCachedViewById(R.id.creditStateField)).setErrorMessage(stateError);
        ((DpayHyperionContentAwareTextField) _$_findCachedViewById(R.id.creditStateField)).setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Address fullAddress() {
        String code;
        String iso2;
        DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField = (DpayHyperionContentAwareTextField) _$_findCachedViewById(R.id.creditPostalCodeField);
        String strValueOf = String.valueOf(dpayHyperionContentAwareTextField != null ? dpayHyperionContentAwareTextField.getText() : null);
        if (((DpayHyperionContentAwareTextField) _$_findCachedViewById(R.id.creditStateField)).getVisibility() == 0) {
            DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField2 = (DpayHyperionContentAwareTextField) _$_findCachedViewById(R.id.creditStateField);
            code = String.valueOf(dpayHyperionContentAwareTextField2 != null ? dpayHyperionContentAwareTextField2.getText() : null);
        } else if (((DpayHyperionPickerTextField) _$_findCachedViewById(R.id.creditStatePickerField)).getSelectedEntry() == null) {
            code = null;
        } else {
            Object selectedEntry = ((DpayHyperionPickerTextField) _$_findCachedViewById(R.id.creditStatePickerField)).getSelectedEntry();
            Intrinsics.checkNotNull(selectedEntry, "null cannot be cast to non-null type com.disney.wdpro.payments.models.SubContent.State");
            code = ((State) selectedEntry).getCode();
        }
        DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField3 = (DpayHyperionContentAwareTextField) _$_findCachedViewById(R.id.creditAddressLineOneField);
        String strValueOf2 = String.valueOf(dpayHyperionContentAwareTextField3 != null ? dpayHyperionContentAwareTextField3.getText() : null);
        DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField4 = (DpayHyperionContentAwareTextField) _$_findCachedViewById(R.id.creditAddressLineTwoField);
        String strValueOf3 = String.valueOf(dpayHyperionContentAwareTextField4 != null ? dpayHyperionContentAwareTextField4.getText() : null);
        if (((DpayHyperionPickerTextField) _$_findCachedViewById(R.id.creditCountryPickerField)).getSelectedEntry() == null) {
            iso2 = null;
        } else {
            Object selectedEntry2 = ((DpayHyperionPickerTextField) _$_findCachedViewById(R.id.creditCountryPickerField)).getSelectedEntry();
            Intrinsics.checkNotNull(selectedEntry2, "null cannot be cast to non-null type com.disney.wdpro.payments.models.SubContent.Country");
            iso2 = ((Country) selectedEntry2).getIso2();
        }
        DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField5 = (DpayHyperionContentAwareTextField) _$_findCachedViewById(R.id.creditCityField);
        return new Address(strValueOf, code, strValueOf2, strValueOf3, iso2, String.valueOf(dpayHyperionContentAwareTextField5 != null ? dpayHyperionContentAwareTextField5.getText() : null));
    }

    private final String getStateLabel(Country country) {
        String iso2 = country.getIso2();
        if (Intrinsics.areEqual(iso2, Locale.US.getCountry())) {
            String string = getString(R.string.payment_state);
            Intrinsics.checkNotNullExpressionValue(string, "getString(R.string.payment_state)");
            return string;
        }
        if (Intrinsics.areEqual(iso2, Locale.CANADA.getCountry())) {
            String string2 = getString(R.string.payment_province);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(R.string.payment_province)");
            return string2;
        }
        if (Intrinsics.areEqual(iso2, Locale.UK.getCountry())) {
            String string3 = getString(R.string.payment_county);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(R.string.payment_county)");
            return string3;
        }
        String string4 = getString(R.string.payment_territory);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(R.string.payment_territory)");
        return string4;
    }

    private final String getStateError(Country country) {
        String iso2 = country.getIso2();
        if (Intrinsics.areEqual(iso2, Locale.US.getCountry())) {
            String string = getString(R.string.payment_state_error);
            Intrinsics.checkNotNullExpressionValue(string, "getString(R.string.payment_state_error)");
            return string;
        }
        if (Intrinsics.areEqual(iso2, Locale.CANADA.getCountry())) {
            String string2 = getString(R.string.payment_province_error);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(R.string.payment_province_error)");
            return string2;
        }
        Object obj = CardValidator.INSTANCE.getContentCopyData().getGlobalErrors().get("generic");
        String str = obj instanceof String ? (String) obj : null;
        if (str != null) {
            return str;
        }
        String string3 = getString(R.string.payment_addr_line_error);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(R.string.payment_addr_line_error)");
        return string3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void exprTextWatcher(String date) {
        if (!this.dateKeyDel && !this.removingSlash) {
            if (!StringsKt.endsWith$default(date, "/", false, 2, (Object) null) && date.length() == 2) {
                String str = date + '/';
                ((DpayHyperionContentAwareTextField) _$_findCachedViewById(R.id.expDateField)).getEditText().setText(str);
                ((DpayHyperionContentAwareTextField) _$_findCachedViewById(R.id.expDateField)).getEditText().setSelection(str.length());
                return;
            }
            if (!StringsKt.endsWith$default(date, "/", false, 2, (Object) null) && date.length() == 3 && !StringsKt.contains$default(date, "/", false, 2, (Object) null)) {
                StringBuilder sb = new StringBuilder();
                String strSubstring = date.substring(0, date.length() - 1);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                sb.append(strSubstring);
                sb.append('/');
                String strSubstring2 = date.substring(date.length() - 1);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "this as java.lang.String).substring(startIndex)");
                sb.append(strSubstring2);
                String string = sb.toString();
                ((DpayHyperionContentAwareTextField) _$_findCachedViewById(R.id.expDateField)).getEditText().setText(string);
                ((DpayHyperionContentAwareTextField) _$_findCachedViewById(R.id.expDateField)).getEditText().setSelection(string.length());
                return;
            }
            if (date.length() != 6 || StringsKt.contains$default(date, "/", false, 2, (Object) null)) {
                return;
            }
            String strAddSlashToDate = CardValidator.INSTANCE.addSlashToDate(date);
            ((DpayHyperionContentAwareTextField) _$_findCachedViewById(R.id.expDateField)).getEditText().setText(strAddSlashToDate);
            ((DpayHyperionContentAwareTextField) _$_findCachedViewById(R.id.expDateField)).getEditText().setSelection(strAddSlashToDate.length());
            return;
        }
        if (this.removingSlash) {
            return;
        }
        if (StringsKt.endsWith$default(date, "/", false, 2, (Object) null)) {
            String strSubstring3 = date.substring(0, date.length() - 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring3, "this as java.lang.String…ing(startIndex, endIndex)");
            ((DpayHyperionContentAwareTextField) _$_findCachedViewById(R.id.expDateField)).getEditText().setText(strSubstring3);
            try {
                ((DpayHyperionContentAwareTextField) _$_findCachedViewById(R.id.expDateField)).getEditText().setSelection(strSubstring3.length());
            } catch (IndexOutOfBoundsException unused) {
                ((DpayHyperionContentAwareTextField) _$_findCachedViewById(R.id.expDateField)).getEditText().setSelection(((DpayHyperionContentAwareTextField) _$_findCachedViewById(R.id.expDateField)).getEditText().getText().length());
            }
        }
        this.removingSlash = true;
        this.dateKeyDel = false;
    }
}
